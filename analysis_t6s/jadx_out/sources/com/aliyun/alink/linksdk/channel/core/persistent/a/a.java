package com.aliyun.alink.linksdk.channel.core.persistent.a;

import android.content.Context;
import com.aliyun.alink.linksdk.channel.core.base.ARequest;
import com.aliyun.alink.linksdk.channel.core.base.ASend;
import com.aliyun.alink.linksdk.channel.core.base.IOnCallListener;
import com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeListener;
import com.aliyun.alink.linksdk.channel.core.persistent.IOnSubscribeRrpcListener;
import com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet;
import com.aliyun.alink.linksdk.channel.core.persistent.PersistentConnectState;
import com.aliyun.alink.linksdk.channel.core.persistent.PersistentInitParams;
import com.aliyun.alink.linksdk.channel.core.persistent.event.PersistentEventDispatcher;
import com.aliyun.alink.linksdk.channel.core.persistent.mqtt.request.PersisitentNetParams;
import com.aliyun.alink.linksdk.tools.ALog;
import com.taobao.accs.ACCSClient;
import com.taobao.accs.AccsException;
import org.eclipse.paho.client.mqttv3.IMqttActionListener;
import we.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a implements IPersisitentNet {

    /* JADX INFO: renamed from: com.aliyun.alink.linksdk.channel.core.persistent.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class C0061a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f15292a = new a();
    }

    public static a a() {
        return C0061a.f15292a;
    }

    @Override // com.aliyun.alink.linksdk.channel.core.base.INet
    public ASend asyncSend(ARequest aRequest, IOnCallListener iOnCallListener) {
        com.aliyun.alink.linksdk.channel.core.b.a.a("AccsNet", "asyncSend unsupported with accs channel.");
        return null;
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void destroy() {
        com.aliyun.alink.linksdk.channel.core.b.a.a("AccsNet", "destroy() called");
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void disconnect(IMqttActionListener iMqttActionListener) {
        com.aliyun.alink.linksdk.channel.core.b.a.a("AccsNet", "disconnect unsupported with accs channel.");
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void dynamicRegister(Context context, PersistentInitParams persistentInitParams, IOnCallListener iOnCallListener) {
        com.aliyun.alink.linksdk.channel.core.b.a.a("AccsNet", "dynamicRegister unsupported with accs channel.");
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public PersistentConnectState getConnectState() {
        boolean zIsAccsConnected;
        com.aliyun.alink.linksdk.channel.core.b.a.a("ConnectSDK", "getConnectState()");
        try {
            zIsAccsConnected = ACCSClient.getAccsClient("default").isAccsConnected();
        } catch (AccsException e10) {
            e10.printStackTrace();
            com.aliyun.alink.linksdk.channel.core.b.a.c("AccsNet", "getConnectState getAccsClient AccsException=" + e10);
            zIsAccsConnected = false;
        } catch (Exception e11) {
            com.aliyun.alink.linksdk.channel.core.b.a.c("AccsNet", "getConnectState getAccsClient e=" + e11);
            zIsAccsConnected = false;
        }
        return zIsAccsConnected ? PersistentConnectState.CONNECTED : PersistentConnectState.DISCONNECTED;
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void init(Context context, PersistentInitParams persistentInitParams) {
        if (getConnectState() == PersistentConnectState.CONNECTED) {
            PersistentEventDispatcher.getInstance().broadcastMessage(1, null, null, 200, "is initing or inited.");
        } else {
            PersistentEventDispatcher.getInstance().broadcastMessage(7, null, null, 4300, "init tg_push sdk first or wait tg_push init done.");
        }
        d.b().i(this);
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public boolean isDeiniting() {
        return false;
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void openLog(boolean z10) {
        if (z10) {
            ALog.setLevel((byte) 1);
        } else {
            ALog.setLevel((byte) 4);
        }
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void reconnect() {
        com.aliyun.alink.linksdk.channel.core.b.a.a("AccsNet", "reconnect unsupported with accs channel.");
    }

    @Override // com.aliyun.alink.linksdk.channel.core.base.INet
    public void retry(ASend aSend) {
        com.aliyun.alink.linksdk.channel.core.b.a.a("AccsNet", "retry unsupported with accs channel.");
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void subscribe(String str, IOnSubscribeListener iOnSubscribeListener) {
        com.aliyun.alink.linksdk.channel.core.b.a.a("AccsNet", "subscribe unsupported with accs channel.");
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void subscribeRrpc(String str, IOnSubscribeRrpcListener iOnSubscribeRrpcListener) {
        com.aliyun.alink.linksdk.channel.core.b.a.a("AccsNet", "unSbscribeRrpc unsupported with accs channel.");
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void unSubscribe(String str, IOnSubscribeListener iOnSubscribeListener) {
        com.aliyun.alink.linksdk.channel.core.b.a.a("AccsNet", "unSubscribe unsupported with accs channel.");
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void destroy(long j, Object obj, Object obj2) {
        com.aliyun.alink.linksdk.channel.core.b.a.a("AccsNet", "destroy() called with: quiesceTimeout = [" + j + "], userContext = [" + obj + "], callback = [" + obj2 + "]");
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void subscribe(String str, PersisitentNetParams persisitentNetParams, IOnSubscribeListener iOnSubscribeListener) {
        com.aliyun.alink.linksdk.channel.core.b.a.a("AccsNet", "subscribe with params unsupported with accs channel.");
    }
}
