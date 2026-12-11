package org.ugreenresearch.t6sstudio;

import android.app.*;
import android.bluetooth.*;
import android.content.*;
import android.os.*;
import java.io.*;
import java.util.*;
import org.json.*;

public class BluetoothService extends Service {
    public interface Listener { void event(JSONObject event); }
    public final class LocalBinder extends Binder { public BluetoothService service(){return BluetoothService.this;} }
    private final LocalBinder binder=new LocalBinder();
    private final Handler main=new Handler(Looper.getMainLooper());
    private HandlerThread thread;
    private Handler worker;
    private volatile BluetoothSocket socket;
    private volatile Listener listener;
    private volatile String status="disconnected";
    private volatile String address="";
    private volatile long generation;
    private long nextSend;
    private volatile long eqQueryId;
    private final DeviceState state=new DeviceState();
    private final Map<Integer,Pending> pending=new HashMap<>();
    private final Map<RcspProbe, Integer> rcspPending = new EnumMap<>(RcspProbe.class);
    private RcspBleEq bleEq;
    private int rcspSequence;
    private final List<JSONObject> journal=new ArrayList<>();
    private static final class Pending {
        final long id=System.nanoTime();
        final int cmd;final Map<String,Object> expected;
        boolean readbackSent;
        Pending(int cmd,Map<String,Object> expected){this.cmd=cmd;this.expected=expected;}
        int readbackCommand(){return cmd==33?32:4;}
    }
    @Override public void onCreate(){
        super.onCreate();
        thread=new HandlerThread("T6sTransport");thread.start();worker=new Handler(thread.getLooper());
        NotificationChannel channel=new NotificationChannel("connection","耳机连接",NotificationManager.IMPORTANCE_LOW);
        getSystemService(NotificationManager.class).createNotificationChannel(channel);
    }
    @Override public IBinder onBind(Intent intent){return binder;}
    @Override public int onStartCommand(Intent intent,int flags,int id){
        if(intent!=null&&"stop".equals(intent.getAction())){disconnect();stopSelf();}
        return START_NOT_STICKY;
    }
    public void attach(Listener value){listener=value;emit("state",snapshot());}
    public void detach(Listener value){if(listener==value)listener=null;}
    public JSONObject snapshot(){
        JSONObject s=new JSONObject(state.snapshot());
        put(s,"connection",status);put(s,"address",address);return s;
    }
    public List<JSONObject> logs(){synchronized(journal){return new ArrayList<>(journal);}}
    private void foreground(){
        Intent open=new Intent(this,MainActivity.class);
        PendingIntent content=PendingIntent.getActivity(this,0,open,PendingIntent.FLAG_IMMUTABLE|PendingIntent.FLAG_UPDATE_CURRENT);
        PendingIntent stop=PendingIntent.getService(this,1,new Intent(this,BluetoothService.class).setAction("stop"),
            PendingIntent.FLAG_IMMUTABLE|PendingIntent.FLAG_UPDATE_CURRENT);
        Notification n=new Notification.Builder(this,"connection").setSmallIcon(android.R.drawable.stat_sys_data_bluetooth)
            .setContentTitle("T6s Studio").setContentText("耳机控制连接 · 点击返回")
            .setContentIntent(content).setOngoing(true).addAction(new Notification.Action.Builder(
                android.R.drawable.ic_menu_close_clear_cancel,"断开",stop).build()).build();
        if(Build.VERSION.SDK_INT>=29)startForeground(1,n,android.content.pm.ServiceInfo.FOREGROUND_SERVICE_TYPE_CONNECTED_DEVICE);
        else startForeground(1,n);
    }
    public void connect(String mac){
        if("connecting".equals(status)){message("正在连接，请稍候");return;}
        foreground();
        closeSocket();
        final long token=generation;
        status="connecting";
        worker.post(()->{
            if(token!=generation)return;
            closeBleEq();state.clear();pending.clear();rcspPending.clear();address=mac;changed();
            try {
                BluetoothAdapter adapter=getSystemService(BluetoothManager.class).getAdapter();
                if(adapter==null||!adapter.isEnabled())throw new IOException("请先开启蓝牙");
                BluetoothDevice device=adapter.getRemoteDevice(mac);
                if(device.getBondState()!=BluetoothDevice.BOND_BONDED)throw new IOException("请先在系统中配对 T6s");
                BluetoothSocket current=device.createRfcommSocketToServiceRecord(
                    UUID.fromString("00001101-0000-1000-8000-00805F9B34FB"));
                synchronized(this){
                    if(token!=generation){current.close();return;}
                    socket=current;
                }
                current.connect();
                if(socket!=current||token!=generation){current.close();return;}
                status="connected";nextSend=0;record("event","connected");changed();
                new Thread(()->readLoop(current),"T6sReader").start();
                refresh();
            }catch(Exception e){if(token==generation)failConnection(e.getMessage());}
        });
    }
    public void disconnect(){
        // Close immediately so a blocked connect/read can terminate.
        closeSocket();worker.post(()->{closeBleEq();pending.clear();rcspPending.clear();status="disconnected";state.clear();changed();stopForeground(true);});
    }
    private synchronized void closeSocket(){generation++;eqQueryId++;BluetoothSocket s=socket;socket=null;if(s!=null)try{s.close();}catch(IOException ignored){}}
    private void failConnection(String error){
        closeSocket();closeBleEq();status="disconnected";state.clear();pending.clear();rcspPending.clear();
        record("error",error==null?"蓝牙连接结束":error);changed();stopForeground(true);
    }
    private void readLoop(BluetoothSocket current){
        StreamDecoder decoder=new StreamDecoder(new StreamDecoder.Sink(){
            public void frame(String kind,byte[] bytes){worker.post(()->{if(socket==current)received(kind,bytes);});}
            public void discarded(int count){/* raw chunks remain in journal */}
        });
        try{
            byte[] b=new byte[4096];int n;
            while(current==socket&&(n=current.getInputStream().read(b))>=0){
                byte[] chunk=Arrays.copyOf(b,n);record("rx",Protocol.hex(chunk));decoder.feed(chunk);
            }
        }catch(IOException e){record("event","reader ended: "+e.getMessage());}
        finally{
            try{current.close();}catch(IOException ignored){}
            worker.post(()->{if(current==socket)failConnection("控制连接已结束");});
        }
    }
    public void refresh(){
        for(int cmd:new int[]{1,4,13})enqueue(Protocol.query(cmd),null);
    }
    private void enqueue(byte[] packet,Pending p){
        long token=generation;
        worker.post(()->{
            if(token!=generation)return;
            worker.postAtTime(()->{if(token==generation)send(packet,p);},reserveSendTime());
        });
    }
    private long reserveSendTime() {
        long at = Math.max(SystemClock.uptimeMillis(), nextSend);
        nextSend = at + 550;
        return at;
    }
    private boolean send(byte[] packet,Pending p){
        BluetoothSocket s=socket;
        if(s==null||!"connected".equals(status)){message("请先连接耳机");return false;}
        try{
            if(p!=null){
                Object raw=state.snapshot().get("readAt");
                long readAt=raw instanceof Number?((Number)raw).longValue():0;
                if(readAt==0||System.currentTimeMillis()-readAt>30000)
                    throw new IllegalStateException("状态已过期，请刷新后再设置");
                if(pending.containsKey(p.cmd))throw new IllegalStateException("同一设置正在等待回读");
                pending.put(p.cmd,p);transaction(p,"pending","已发送，等待耳机回读");
            }
            record("tx",Protocol.hex(packet));
            if((packet[3]&255)==13){state.clearPhones();changed();}
            s.getOutputStream().write(packet);s.getOutputStream().flush();
            if(p!=null){
                long token=generation;
                if(!p.expected.isEmpty())worker.postDelayed(()->scheduleReadback(p,token),650);
                worker.postDelayed(()->{
                    if(pending.get(p.cmd)==p){pending.remove(p.cmd);transaction(p,"timeout","未收到匹配回读，不能确认已保存");}
                },4500);
            }
            return true;
        }catch(Exception e){
            if(p!=null){pending.remove(p.cmd);transaction(p,"error",e.getMessage());}
            else message(e.getMessage());
            return false;
        }
    }
    private void scheduleReadback(Pending operation,long connectionToken) {
        if(connectionToken!=generation||pending.get(operation.cmd)!=operation)return;
        worker.postAtTime(()->{
            if(connectionToken==generation&&pending.get(operation.cmd)==operation) {
                operation.readbackSent=send(Protocol.query(operation.readbackCommand()),null);
            }
        },reserveSendTime());
    }
    private void received(String kind,byte[] bytes){
        if("notification".equals(kind)){state.notification(bytes,System.currentTimeMillis());changed();return;}
        if ("jieli".equals(kind)) {
            for (RcspProbe probe : RcspProbe.values()) {
                Integer sequence = rcspPending.get(probe);
                if (sequence != null && probe.matches(bytes, sequence)) {
                    finishRcspProbe(probe, probe.parse(bytes));
                    break;
                }
            }
            return;
        }
        if(!"response".equals(kind))return;
        int cmd=bytes[3]&255;
        boolean accepted=state.response(bytes,System.currentTimeMillis());
        if(cmd==1&&accepted&&bytes.length>=14&&!state.knownFirmware030())enqueue(Protocol.query(15),null);
        if(cmd==32){eqQueryId++;eqQuery(accepted?"received":"invalid",
                accepted?"已读到有效自定义 EQ 频段":"收到 EQ 回复，但其中没有有效频段");}
        Pending p=pending.get(cmd);
        if(p!=null){
            if(!accepted){pending.remove(cmd);transaction(p,"rejected","耳机拒绝或回复无效");}
            else if(p.expected.isEmpty()){pending.remove(cmd);transaction(p,"acknowledged","耳机已应答；断电持久性仍需验证");}
        }
        if((cmd==4||cmd==32)&&accepted){
            Map<String,Object> actual=state.snapshot();
            changed();
            for(Pending item:new ArrayList<>(pending.values())){
                if(item.expected.isEmpty()||!item.readbackSent||item.readbackCommand()!=cmd)continue;
                boolean matches=true;
                for(Map.Entry<String,Object> field:item.expected.entrySet()){
                    Object value=actual.get(field.getKey());
                    if(value instanceof int[]&&field.getValue() instanceof int[])
                        matches&=Arrays.equals((int[])value,(int[])field.getValue());
                    else matches&=Objects.equals(value,field.getValue());
                }
                if(matches){
                    pending.remove(item.cmd);
                    if(item.cmd==11)enqueue(Protocol.query(13),null);
                    transaction(item,"confirmed","耳机回读一致；断电持久性待验证");
                }
            }
            return;
        }
        if(cmd==6&&accepted)enqueue(Protocol.query(13),null);
        changed();
    }
    public void execute(String action,JSONObject args){
        worker.post(()->{
            try{
                byte[] packet;Map<String,Object> expected=new LinkedHashMap<>();
                int value=args.optInt("value",-1);boolean on=args.optBoolean("on",false);
                switch(action){
                    case "refresh":refresh();return;
                    case "refreshState":enqueue(Protocol.query(4),null);return;
                    case "probeRcspEq": queryRcsp(RcspProbe.EQ); return;
                    case "probeBleEq": queryBleEq(); return;
                    case "probeRcspKeys": queryRcsp(RcspProbe.KEYS); return;
                    case "queryEq":
                        if(!"connected".equals(status))throw new IllegalStateException("请先连接耳机");
                        if (state.knownFirmware030()) {
                            queryRcsp(RcspProbe.EQ);
                            return;
                        }
                        final long query=++eqQueryId,connectionToken=generation;
                        enqueue(Protocol.query(32),null);
                        eqQuery("pending","正在查询频段；电量通知不算 EQ 回复");
                        worker.postDelayed(()->{
                            if(query==eqQueryId&&connectionToken==generation)
                                eqQuery("timeout","10 秒内未收到有效 EQ 回复；可导出记录继续分析");
                        },10000);
                        return;
                    case "eq":packet=Protocol.eqPreset(value);expected.put("eq",value);break;
                    case "ancMode":
                        int current=state.number("noise",-1);if(current<0)throw new IllegalStateException("请先刷新降噪状态");
                        value=Protocol.ancMode(current,value);packet=Protocol.anc(value);expected.put("noise",value);break;
                    case "ancDepth":packet=Protocol.anc(value);expected.put("noise",value);break;
                    case "game":
                        if((on||state.knownFirmware030())&&state.number("highQuality",0)!=0)throw new IllegalStateException("请先关闭高音质解码");
                        packet=Protocol.game(on);expected.put("game",on?1:0);break;
                    case "spatial":packet=Protocol.spatial(on);expected.put("spatial",on?1:0);break;
                    case "dual":
                        if((on||state.knownFirmware030())&&state.number("highQuality",0)!=0)throw new IllegalStateException("请先关闭高音质解码");
                        packet=Protocol.dual(on);expected.put("dual",on?1:0);break;
                    case "disconnectPeer":
                        if(state.knownFirmware030()&&state.number("highQuality",0)!=0)
                            throw new IllegalStateException("请先关闭高音质解码");
                        String mac=args.getString("mac");
                        if(!mac.matches("[0-9A-Fa-f]{12}"))throw new IllegalArgumentException("地址无效");
                        byte[] addressBytes=new byte[6];
                        for(int i=0;i<6;i++)addressBytes[i]=(byte)Integer.parseInt(mac.substring(i*2,i*2+2),16);
                        packet=Protocol.closeDualDisconnect(args.getInt("slot"),addressBytes);expected.put("dual",0);break;
                    case "highQuality":packet=Protocol.highQuality(on);expected.put("highQuality",on?1:0);break;
                    case "language":packet=Protocol.promptLanguage(value);expected.put("language",value);break;
                    case "volume":packet=Protocol.promptVolume(value);expected.put("promptVolume",value);break;
                    case "gestures":
                        JSONArray array=args.getJSONArray("values");
                        int[] gesture=new int[array.length()];for(int i=0;i<gesture.length;i++)gesture[i]=array.getInt(i);
                        packet=Protocol.gestures(gesture,state.knownFirmware030());expected.put("gestures",gesture);break;
                    case "find":
                        int side=args.getInt("side");packet=Protocol.find(side,on);
                        long findToken=generation;
                        if(on)worker.postDelayed(()->{
                            if(findToken==generation)enqueue(Protocol.find(side,false),null);
                        },30000);
                        break;
                    case "findStop":
                        enqueue(Protocol.find(1,false),null);enqueue(Protocol.find(2,false),null);return;
                    case "customEq":
                        JSONArray bands=args.getJSONArray("bands");
                        int[] f=new int[bands.length()],g=new int[bands.length()];
                        List<Map<String,Object>> curve=new ArrayList<>();
                        for(int i=0;i<f.length;i++){
                            JSONObject band=bands.getJSONObject(i);
                            f[i]=band.getInt("fc");g[i]=band.getInt("gain");
                            curve.add(DeviceState.eqBand(f[i],g[i]));
                        }
                        packet=Protocol.customEq(f,g,state.customFrequencies());
                        expected.put("customEq",curve);break;
                    case "activateCustomEq":packet=Protocol.activateCustomEq(state.customFrequencies()!=null);expected.put("eq",160);break;
                    case "reset":
                        if(!"RESET".equals(args.optString("confirmation")))throw new IllegalArgumentException("需要确认恢复出厂");
                        if(state.number("leftBattery",255)==255||state.number("rightBattery",255)==255
                                ||state.number("leftBattery",0)==0||state.number("rightBattery",0)==0)
                            throw new IllegalStateException("请先取出双耳并读取有效电量，再恢复出厂");
                        packet=Protocol.factoryReset();break;
                    default:throw new IllegalArgumentException("没有定义的操作");
                }
                enqueue(packet,new Pending(packet[3]&255,expected));
            }catch(Exception e){
                JSONObject value=new JSONObject();put(value,"action",action);put(value,"message",e.getMessage());
                emit("operationError",value);
            }
        });
    }
    private void queryRcsp(RcspProbe probe) {
        if (!"connected".equals(status)) throw new IllegalStateException("请先连接耳机");
        if (probe == RcspProbe.EQ && bleEq != null) return;
        if (rcspPending.containsKey(probe)) return;
        int sequence = ++rcspSequence & 255;
        long connectionToken = generation;
        rcspPending.put(probe, sequence);
        state.rcspDiagnostic(probe, new RcspProbe.Result("正在等待 RCSP 回复"), true);
        changed();
        worker.postAtTime(() -> {
            if (connectionToken != generation) return;
            if (!send(probe.request(sequence), null)) {
                finishRcspProbe(probe, new RcspProbe.Result("RCSP 查询发送失败"));
                return;
            }
            worker.postDelayed(() -> {
                if (connectionToken == generation && Objects.equals(rcspPending.get(probe), sequence)) {
                    finishRcspProbe(probe, new RcspProbe.Result("10 秒内未收到匹配的 RCSP 回复"));
                }
            }, 10000);
        }, reserveSendTime());
    }
    private void queryBleEq() {
        BluetoothSocket current = socket;
        if (current == null || !"connected".equals(status)) throw new IllegalStateException("请先连接耳机");
        if (bleEq != null || rcspPending.containsKey(RcspProbe.EQ)) return;
        long token = generation;
        RcspProbe probe = RcspProbe.EQ;
        bleEq = new RcspBleEq(worker, ++rcspSequence & 255, this::record, result -> {
            bleEq = null;
            if (token != generation) return;
            state.rcspDiagnostic(probe, result, false);
            record("ble_eq", result.message);
            changed();
        });
        state.rcspDiagnostic(probe, new RcspProbe.Result("正在连接杰理 BLE 服务"), true);
        changed();
        try {
            bleEq.start(this, current.getRemoteDevice());
        } catch (RuntimeException e) {
            closeBleEq();
            state.rcspDiagnostic(probe, new RcspProbe.Result("无法连接杰理 BLE 服务"), false);
            changed();
            throw e;
        }
    }
    private void closeBleEq() {
        RcspBleEq current = bleEq;
        bleEq = null;
        if (current != null) current.close();
    }
    private void finishRcspProbe(RcspProbe probe, RcspProbe.Result result) {
        rcspPending.remove(probe);
        state.rcspDiagnostic(probe, result, false);
        record(probe.field, result.message);
        changed();
    }
    private void eqQuery(String status,String message){
        JSONObject value=new JSONObject();put(value,"status",status);put(value,"message",message);
        emit("eqQuery",value);
    }
    private void transaction(Pending p,String result,String text){
        JSONObject value=new JSONObject();put(value,"id",p.id);put(value,"command",p.cmd);put(value,"status",result);put(value,"message",text);
        emit("transaction",value);
    }
    private void changed(){emit("state",snapshot());}
    private void message(String text){JSONObject value=new JSONObject();put(value,"message",text);emit("message",value);}
    private void emit(String kind,JSONObject value){
        JSONObject event=new JSONObject();put(event,"type",kind);put(event,"data",value);
        Listener target=listener;if(target!=null)main.post(()->target.event(event));
    }
    private void record(String kind,String value){
        JSONObject row=new JSONObject();put(row,"time",System.currentTimeMillis());put(row,"kind",kind);put(row,"value",value);
        synchronized(journal){
            journal.add(row);if(journal.size()>2000)journal.remove(0);
            try{
                File log=new File(getFilesDir(),"capture.jsonl");
                if(log.length()>5_000_000)new FileOutputStream(log,false).close();
                try(FileOutputStream out=new FileOutputStream(log,true)){out.write((row.toString()+"\n").getBytes("UTF-8"));}
            }catch(IOException ignored){}
        }
        emit("log",row);
    }
    static void put(JSONObject object,String key,Object value){try{object.put(key,value);}catch(JSONException ignored){}}
    @Override public void onDestroy(){
        closeSocket();if(worker!=null){worker.removeCallbacksAndMessages(null);worker.post(this::closeBleEq);}
        if(thread!=null)thread.quitSafely();super.onDestroy();
    }
}
