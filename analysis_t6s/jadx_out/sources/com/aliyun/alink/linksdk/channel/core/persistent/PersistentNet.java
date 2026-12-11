package com.aliyun.alink.linksdk.channel.core.persistent;

import android.content.Context;
import android.text.TextUtils;
import com.aliyun.alink.linksdk.channel.core.base.ARequest;
import com.aliyun.alink.linksdk.channel.core.base.ASend;
import com.aliyun.alink.linksdk.channel.core.base.IOnCallListener;
import com.aliyun.alink.linksdk.channel.core.persistent.a.a;
import com.aliyun.alink.linksdk.channel.core.persistent.mqtt.b;
import com.aliyun.alink.linksdk.channel.core.persistent.mqtt.request.PersisitentNetParams;
import javax.net.ssl.SSLSocketFactory;
import org.eclipse.paho.client.mqttv3.IMqttActionListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class PersistentNet implements IPersisitentNet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f15286a = "PersistentNet";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f15287b = "MQTT";
    private static String c = "ACCS";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f15288d = "0.7.7.5";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f15289e = f15287b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private IPersisitentNet f15290f = null;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class InstanceHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final PersistentNet f15291a = new PersistentNet();

        private InstanceHolder() {
        }
    }

    private IPersisitentNet a() {
        if (this.f15290f == null) {
            if (c.equals(this.f15289e)) {
                this.f15290f = a.a();
            } else {
                this.f15290f = b.a();
            }
        }
        return this.f15290f;
    }

    public static PersistentNet getInstance() {
        return InstanceHolder.f15291a;
    }

    @Override // com.aliyun.alink.linksdk.channel.core.base.INet
    public ASend asyncSend(ARequest aRequest, IOnCallListener iOnCallListener) {
        return a().asyncSend((PersistentRequest) aRequest, iOnCallListener);
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void destroy() {
        a().destroy();
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void disconnect(IMqttActionListener iMqttActionListener) {
        a().disconnect(iMqttActionListener);
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void dynamicRegister(Context context, PersistentInitParams persistentInitParams, IOnCallListener iOnCallListener) {
        a().dynamicRegister(context, persistentInitParams, iOnCallListener);
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public PersistentConnectState getConnectState() {
        return a().getConnectState();
    }

    public String getDefaultProtocol() {
        return this.f15289e;
    }

    public PersistentInitParams getInitParams() {
        IPersisitentNet iPersisitentNetA = a();
        if (iPersisitentNetA instanceof b) {
            return ((b) iPersisitentNetA).b();
        }
        return null;
    }

    public String getSDKVersion() {
        return f15288d;
    }

    public SSLSocketFactory getSSLFactory() {
        return b.a().f();
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void init(Context context, PersistentInitParams persistentInitParams) {
        com.aliyun.alink.linksdk.channel.core.b.a.a(f15286a, "init(), SDK Ver = " + f15288d);
        a().init(context, persistentInitParams);
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public boolean isDeiniting() {
        return a().isDeiniting();
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void openLog(boolean z10) {
        a().openLog(z10);
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void reconnect() {
        a().reconnect();
    }

    @Override // com.aliyun.alink.linksdk.channel.core.base.INet
    public void retry(ASend aSend) {
        a().retry(aSend);
    }

    public void setDefaultProtocol(String str) {
        if (str == null || str.equals(f15287b)) {
            this.f15289e = f15287b;
            this.f15290f = b.a();
        } else if (str.equals(c)) {
            this.f15289e = c;
            this.f15290f = a.a();
        }
    }

    public void setReportVersion(String str) {
        com.aliyun.alink.linksdk.channel.core.b.a.a(f15286a, "setReportVersion() called with: version = [" + str + "], moduleVersion=0.7.7.5-0724912");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f15288d = str;
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void subscribe(String str, IOnSubscribeListener iOnSubscribeListener) {
        a().subscribe(str, iOnSubscribeListener);
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void subscribeRrpc(String str, IOnSubscribeRrpcListener iOnSubscribeRrpcListener) {
        a().subscribeRrpc(str, iOnSubscribeRrpcListener);
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void unSubscribe(String str, IOnSubscribeListener iOnSubscribeListener) {
        a().unSubscribe(str, iOnSubscribeListener);
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void destroy(long j, Object obj, Object obj2) {
        if ((a() instanceof b) && com.aliyun.alink.linksdk.channel.core.b.b.a("org.eclipse.paho.client.mqttv3.IMqttActionListener")) {
            a().destroy(j, obj, obj2);
        }
    }

    @Override // com.aliyun.alink.linksdk.channel.core.persistent.IPersisitentNet
    public void subscribe(String str, PersisitentNetParams persisitentNetParams, IOnSubscribeListener iOnSubscribeListener) {
        a().subscribe(str, persisitentNetParams, iOnSubscribeListener);
    }
}
