package org.ugreenresearch.t6sstudio;

import android.Manifest;
import android.app.*;
import android.bluetooth.*;
import android.content.*;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.*;
import android.webkit.*;
import java.io.*;
import org.json.*;

public class MainActivity extends Activity implements BluetoothService.Listener {
    private WebView web;
    private BluetoothService service;
    private boolean bound,loaded;
    private String permissionAction;
    private String exportContent;
    private MediaRelay relay;
    private final Handler ui=new Handler(Looper.getMainLooper());
    private final Runnable poll=new Runnable(){public void run(){
        if(service!=null&&"connected".equals(service.snapshot().optString("connection")))
            service.execute("refreshState",new JSONObject());
        ui.postDelayed(this,20000);
    }};
    private final ServiceConnection connection=new ServiceConnection(){
        public void onServiceConnected(ComponentName name,IBinder binder){
            service=((BluetoothService.LocalBinder)binder).service();bound=true;service.attach(MainActivity.this);
        }
        public void onServiceDisconnected(ComponentName name){service=null;bound=false;}
    };
    @Override public void onCreate(Bundle saved){
        super.onCreate(saved);
        relay=new MediaRelay(this,data->{
            JSONObject result=new JSONObject();BluetoothService.put(result,"type","relay");BluetoothService.put(result,"data",data);event(result);
        });
        getWindow().setStatusBarColor(0xfff5f7fb);getWindow().setNavigationBarColor(0xfff5f7fb);
        getWindow().getDecorView().setSystemUiVisibility(android.view.View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        web=new WebView(this);setContentView(web);
        WebSettings settings=web.getSettings();
        settings.setJavaScriptEnabled(true);settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);settings.setAllowContentAccess(false);
        web.addJavascriptInterface(new Bridge(),"Native");
        web.setWebChromeClient(new WebChromeClient());
        web.setWebViewClient(new WebViewClient(){
            @Override public boolean shouldOverrideUrlLoading(WebView view,WebResourceRequest request){return true;}
            @Override public void onPageFinished(WebView view,String url){
                loaded=true;
                if(service!=null)event(stateEvent(service.snapshot()));
                sendDevices();
            }
        });
        web.loadUrl("file:///android_asset/index.html");
        bindService(new Intent(this,BluetoothService.class),connection,BIND_AUTO_CREATE);
    }
    private static JSONObject stateEvent(JSONObject snapshot){
        JSONObject result=new JSONObject();BluetoothService.put(result,"type","state");BluetoothService.put(result,"data",snapshot);return result;
    }
    @Override public void event(JSONObject event){
        runOnUiThread(()->{if(loaded&&web!=null)web.evaluateJavascript(
            "window.NativeEvents&&window.NativeEvents.receive("+event.toString()+")",null);});
    }
    private void tell(String text){
        JSONObject data=new JSONObject();BluetoothService.put(data,"message",text);
        JSONObject result=new JSONObject();BluetoothService.put(result,"type","message");BluetoothService.put(result,"data",data);event(result);
    }
    private boolean bluetoothPermission(){
        return Build.VERSION.SDK_INT<31||checkSelfPermission(Manifest.permission.BLUETOOTH_CONNECT)==PackageManager.PERMISSION_GRANTED;
    }
    private void ensurePermission(String action){
        if(bluetoothPermission()){if("devices".equals(action))sendDevices();return;}
        permissionAction=action;requestPermissions(new String[]{Manifest.permission.BLUETOOTH_CONNECT},1);
    }
    private void sendDevices(){
        if(!bluetoothPermission())return;
        JSONArray list=new JSONArray();
        try{
            BluetoothAdapter adapter=getSystemService(BluetoothManager.class).getAdapter();
            if(adapter!=null)for(BluetoothDevice device:adapter.getBondedDevices()){
                String name=device.getName();
                // Explicit bonded selection permits a user-renamed T6s, with UI confirmation.
                JSONObject row=new JSONObject();row.put("name",name==null?"未命名设备":name);
                row.put("address",device.getAddress());row.put("knownT6s","UGREEN HiTune T6s".equals(name));list.put(row);
            }
        }catch(Exception e){tell(e.getMessage());}
        JSONObject data=new JSONObject();BluetoothService.put(data,"devices",list);
        JSONObject result=new JSONObject();BluetoothService.put(result,"type","devices");BluetoothService.put(result,"data",data);event(result);
    }
    public final class Bridge {
        @JavascriptInterface public void devices(){runOnUiThread(()->ensurePermission("devices"));}
        @JavascriptInterface public void connect(String address){
            runOnUiThread(()->{
                if(!bluetoothPermission()){ensurePermission("devices");tell("授权后重新选择耳机");return;}
                if(service==null){tell("连接服务尚未准备好");return;}
                if(Build.VERSION.SDK_INT>=33&&checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)!=PackageManager.PERMISSION_GRANTED)
                    requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS},2);
                try{
                    Intent intent=new Intent(MainActivity.this,BluetoothService.class);
                    startForegroundService(intent);service.connect(address);
                }catch(Exception e){tell(e.getMessage());}
            });
        }
        @JavascriptInterface public void disconnect(){if(service!=null)service.disconnect();}
        @JavascriptInterface public void command(String action,String json){
            try{if(service!=null)service.execute(action,new JSONObject(json));else tell("请先连接");}
            catch(Exception e){tell(e.getMessage());}
        }
        @JavascriptInterface public void snapshot(){if(service!=null)event(stateEvent(service.snapshot()));}
        @JavascriptInterface public void relayPermission(){runOnUiThread(()->{
            try{startActivity(new Intent(android.provider.Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS));}
            catch(Exception e){tell("请在系统设置中找到 T6s Studio 的通知使用权");}
        });}
        @JavascriptInterface public void relayRefresh(){relay.refresh();}
        @JavascriptInterface public void relayPair(String code){
            try{relay.configure(code.trim());}catch(Exception e){tell(e.getMessage());}
        }
        @JavascriptInterface public void relayTransfer(String target,String phone,String windows){
            try{
                if(service==null||service.snapshot().optInt("dual",-1)!=1)
                    throw new IllegalStateException("请先连接耳机并确认双连已开启");
                relay.transfer(target,phone,windows);
            }catch(Exception e){
                JSONObject data=new JSONObject();BluetoothService.put(data,"busy",false);BluetoothService.put(data,"message",e.getMessage());
                JSONObject result=new JSONObject();BluetoothService.put(result,"type","relay");BluetoothService.put(result,"data",data);event(result);
            }
        }
        @JavascriptInterface public void logs(){
            if(service==null)return;
            JSONObject data=new JSONObject();BluetoothService.put(data,"rows",new JSONArray(service.logs()));
            JSONObject result=new JSONObject();BluetoothService.put(result,"type","logs");BluetoothService.put(result,"data",data);event(result);
        }
        @JavascriptInterface public void exportJson(String content,String filename){
            if(content.length()>2_000_000){tell("导出内容过大");return;}
            runOnUiThread(()->{
                exportContent=content;
                Intent intent=new Intent(Intent.ACTION_CREATE_DOCUMENT).setType("application/json")
                    .addCategory(Intent.CATEGORY_OPENABLE).putExtra(Intent.EXTRA_TITLE,filename);
                startActivityForResult(intent,10);
            });
        }
        @JavascriptInterface public void importJson(){
            runOnUiThread(()->startActivityForResult(new Intent(Intent.ACTION_OPEN_DOCUMENT)
                .addCategory(Intent.CATEGORY_OPENABLE).setType("application/json"),11));
        }
    }
    @Override public void onRequestPermissionsResult(int request,String[] names,int[] results){
        super.onRequestPermissionsResult(request,names,results);
        if(request==1){if(bluetoothPermission())sendDevices();else tell("未获得附近设备权限");}
    }
    @Override protected void onActivityResult(int request,int result,Intent intent){
        super.onActivityResult(request,result,intent);
        if(result!=RESULT_OK||intent==null)return;
        Uri uri=intent.getData();
        try{
            if(request==10){
                try(OutputStream out=getContentResolver().openOutputStream(uri)){
                    if(out==null)throw new IOException("不能写入该位置");
                    out.write(exportContent.getBytes("UTF-8"));tell("已导出");
                }finally{exportContent=null;}
            }else if(request==11){
                ByteArrayOutputStream data=new ByteArrayOutputStream();
                try(InputStream in=getContentResolver().openInputStream(uri)){
                    if(in==null)throw new IOException("无法读取文件");
                    byte[] buffer=new byte[4096];int n;
                    while((n=in.read(buffer))>=0){data.write(buffer,0,n);if(data.size()>128000)throw new IOException("方案文件过大");}
                }
                JSONObject value=new JSONObject(data.toString("UTF-8"));
                JSONObject event=new JSONObject();event.put("type","import");event.put("data",value);event(event);
            }
        }catch(Exception e){tell("文件操作失败："+e.getMessage());}
    }
    @Override protected void onDestroy(){
        ui.removeCallbacks(poll);
        if(relay!=null)relay.close();
        if(service!=null)service.detach(this);
        if(bound)unbindService(connection);
        if(web!=null){web.removeJavascriptInterface("Native");web.destroy();web=null;}
        super.onDestroy();
    }
    @Override protected void onResume(){
        super.onResume();if(web!=null)web.onResume();ui.removeCallbacks(poll);ui.post(poll);
    }
    @Override protected void onPause(){
        ui.removeCallbacks(poll);if(web!=null)web.onPause();super.onPause();
    }
}
