package org.ugreenresearch.t6sstudio;

import android.app.NotificationManager;
import android.content.*;
import android.media.session.*;
import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;
import org.json.*;

public final class MediaRelay {
    public interface Listener {void result(JSONObject data);}
    private final Context context;
    private final Listener listener;
    private final ExecutorService worker=Executors.newSingleThreadExecutor();
    private final Map<MediaSession.Token,String> ids=new HashMap<>();
    private volatile boolean busy;
    private volatile String token;
    public MediaRelay(Context context,Listener listener){
        this.context=context;this.listener=listener;
        token=context.getSharedPreferences("relay",0).getString("token","");
    }
    public boolean granted(){return context.getSystemService(NotificationManager.class)
            .isNotificationListenerAccessGranted(new ComponentName(context,MediaAccessService.class));}
    private List<MediaController> controllers(){
        if(!granted())return Collections.emptyList();
        return context.getSystemService(MediaSessionManager.class).getActiveSessions(
            new ComponentName(context,MediaAccessService.class));
    }
    public void configure(String value){
        if(value==null||!value.matches("[a-fA-F0-9]{32}"))throw new IllegalArgumentException("请输入 Windows 窗口中的 32 位配对码");
        token=value.toLowerCase(Locale.ROOT);
        context.getSharedPreferences("relay",0).edit().putString("token",token).apply();
        refresh();
    }
    public void refresh(){
        if(busy)return;
        worker.execute(()->publish(null));
    }
    private void publish(String message){
        JSONObject data=new JSONObject();
        try{
            data.put("granted",granted());data.put("busy",busy);data.put("paired",!token.isEmpty());
            JSONArray phone=new JSONArray();
            Set<MediaSession.Token> active=new HashSet<>();
            for(MediaController c:controllers()){
                active.add(c.getSessionToken());String id=ids.get(c.getSessionToken());
                if(id==null){id=UUID.randomUUID().toString();ids.put(c.getSessionToken(),id);}
                String name=c.getPackageName();
                try{name=context.getPackageManager().getApplicationLabel(
                    context.getPackageManager().getApplicationInfo(name,0)).toString();}catch(Exception ignored){}
                PlaybackState p=c.getPlaybackState();JSONObject row=new JSONObject();
                row.put("id",id);row.put("name",name);row.put("state",p==null?"未知":p.getState()==3?"播放中":"已暂停 / 停止");phone.put(row);
            }
            ids.keySet().retainAll(active);data.put("phoneSessions",phone);
            if(!token.isEmpty()){
                try{data.put("windowsSessions",request("/status",null).getJSONArray("sessions"));}
                catch(Exception e){data.put("windowsSessions",new JSONArray());data.put("error",e.getMessage());}
            }else data.put("windowsSessions",new JSONArray());
            if(message!=null)data.put("message",message);
        }catch(Exception e){BluetoothService.put(data,"error",e.getMessage());}
        listener.result(data);
    }
    private JSONObject request(String path,JSONObject body)throws Exception{
        if(Thread.currentThread().isInterrupted())throw new IOException("协作操作已结束");
        HttpURLConnection connection=(HttpURLConnection)new URL("http://127.0.0.1:8766"+path).openConnection();
        connection.setConnectTimeout(2500);connection.setReadTimeout(8000);
        connection.setInstanceFollowRedirects(false);connection.setRequestProperty("X-T6s-Token",token);
        try{
            if(body!=null){
                byte[] bytes=body.toString().getBytes("UTF-8");
                connection.setRequestMethod("POST");connection.setDoOutput(true);
                connection.setFixedLengthStreamingMode(bytes.length);connection.setRequestProperty("Content-Type","application/json");
                try(OutputStream out=connection.getOutputStream()){out.write(bytes);}
            }
            int status=connection.getResponseCode();
            InputStream raw=status>=400?connection.getErrorStream():connection.getInputStream();
            if(raw==null)throw new IOException("Windows 配套程序没有返回数据");
            ByteArrayOutputStream data=new ByteArrayOutputStream();
            try(InputStream in=raw){byte[] b=new byte[1024];int n;while((n=in.read(b))>=0){data.write(b,0,n);if(data.size()>128000)throw new IOException("回复过长");}}
            JSONObject result=new JSONObject(data.toString("UTF-8"));
            if(status!=200||!result.optBoolean("ok"))throw new IOException(result.optString("error","Windows 操作未确认"));
            return result;
        }catch(ConnectException e){throw new IOException("未连接 Windows 配套程序，请检查 USB 转发和程序窗口");}
        finally{connection.disconnect();}
    }
    private MediaController phone(String id)throws Exception{
        for(MediaController c:controllers())if(id.equals(ids.get(c.getSessionToken())))return c;
        throw new IOException("手机播放器已退出，请刷新并重新选择");
    }
    private final class PhoneEnd implements MediaHandoff.End {
        final String id;PhoneEnd(String id){this.id=id;}
        public void requireAvailable(boolean target)throws Exception{
            PlaybackState p=phone(id).getPlaybackState();if(p==null)throw new IOException("手机播放器没有报告状态");
            if(p.getState()==PlaybackState.STATE_BUFFERING||p.getState()==PlaybackState.STATE_CONNECTING)
                throw new IOException("请等待手机播放器准备好");
            long needed=target?PlaybackState.ACTION_PLAY:PlaybackState.ACTION_PAUSE;
            boolean operationNeeded=target?p.getState()!=PlaybackState.STATE_PLAYING:p.getState()==PlaybackState.STATE_PLAYING;
            if(operationNeeded&&(p.getActions()&(needed|PlaybackState.ACTION_PLAY_PAUSE))==0)
                throw new IOException("手机播放器未提供所需的播放控制");
        }
        private void control(boolean play)throws Exception{
            MediaController c=phone(id);PlaybackState before=c.getPlaybackState();
            if(before==null)throw new IOException("手机播放状态未知");
            if(play&&before.getState()!=3)c.getTransportControls().play();
            else if(!play&&before.getState()==3)c.getTransportControls().pause();
            long deadline=android.os.SystemClock.uptimeMillis()+2500;
            do{
                PlaybackState p=phone(id).getPlaybackState();
                if(p!=null&&(play?p.getState()==3:p.getState()==1||p.getState()==2||p.getState()==0))return;
                Thread.sleep(80);
            }while(android.os.SystemClock.uptimeMillis()<deadline);
            throw new IOException("手机播放器未确认状态，切换已停止");
        }
        public void pauseAndConfirm()throws Exception{control(false);}
        public void playAndConfirm()throws Exception{control(true);}
    }
    private final class WindowsEnd implements MediaHandoff.End {
        final String id;WindowsEnd(String id){this.id=id;}
        public void requireAvailable(boolean target)throws Exception{
            JSONArray list=request("/status",null).getJSONArray("sessions");
            for(int i=0;i<list.length();i++){
                JSONObject s=list.getJSONObject(i);if(!id.equals(s.getString("id")))continue;
                boolean playing="Playing".equals(s.optString("state"));
                if((target&&!playing&&!s.optBoolean("canPlay"))||(!target&&playing&&!s.optBoolean("canPause")))
                    throw new IOException("Windows 播放器未提供所需控制");
                return;
            }
            throw new IOException("Windows 播放器已退出，请刷新并重新选择");
        }
        private void control(String action)throws Exception{JSONObject body=new JSONObject();body.put("id",id);body.put("action",action);request("/control",body);}
        public void pauseAndConfirm()throws Exception{control("pause");}
        public void playAndConfirm()throws Exception{control("play");}
    }
    public synchronized void transfer(String target,String phone,String windows){
        if(busy)throw new IllegalStateException("上一项切换尚未结束");
        if(!target.equals("phone")&&!target.equals("windows"))throw new IllegalArgumentException("目标无效");
        if(phone.isEmpty()||windows.isEmpty())throw new IllegalArgumentException("请分别选择两端的播放器");
        busy=true;
        worker.execute(()->{
            String message;
            try{
                PhoneEnd local=new PhoneEnd(phone);WindowsEnd remote=new WindowsEnd(windows);
                if(target.equals("windows"))MediaHandoff.transfer(local,remote);else MediaHandoff.transfer(remote,local);
                message="两端播放器已确认暂停 / 播放；请确认耳机声音已交接";
            }catch(Exception e){message="切换停止："+e.getMessage()+"。已暂停的一端不会自动恢复。";}
            busy=false;publish(message);
        });
    }
    public void close(){worker.shutdownNow();}
}
