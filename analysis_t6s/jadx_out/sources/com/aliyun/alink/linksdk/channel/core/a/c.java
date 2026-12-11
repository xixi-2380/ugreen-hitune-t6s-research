package com.aliyun.alink.linksdk.channel.core.a;

import com.aliyun.alink.linksdk.channel.core.persistent.mqtt.MqttConfigure;
import com.aliyun.alink.linksdk.id2.Id2Itls;
import com.aliyun.alink.linksdk.tools.ALog;
import com.startburst.sdk.req.WsAsrReq;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.atomic.AtomicBoolean;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.internal.NetworkModule;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c implements NetworkModule {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f15279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Id2Itls f15280b;
    private long c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f15281d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AtomicBoolean f15282e = new AtomicBoolean(false);

    public c(a aVar) {
        this.f15279a = null;
        this.f15280b = null;
        this.f15279a = aVar;
        this.f15280b = new Id2Itls();
        int i3 = MqttConfigure.itlsLogLevel;
        int level = (ALog.getLevel() & 255) + 2;
        com.aliyun.alink.linksdk.channel.core.b.a.a("ITLSNetworkModule", "itlsDebugLevel = " + i3 + "， jniLevel=" + level);
        this.f15280b.setItlsDebugLevel(i3);
        this.f15280b.setJniDebugLevel(level);
    }

    @Override // org.eclipse.paho.client.mqttv3.internal.NetworkModule
    public InputStream getInputStream() throws IOException {
        if (this.f15281d) {
            throw new IOException("ITLS Channel Closed.");
        }
        return new b(this.f15280b, this.c);
    }

    @Override // org.eclipse.paho.client.mqttv3.internal.NetworkModule
    public OutputStream getOutputStream() throws IOException {
        if (this.f15281d) {
            throw new IOException("ITLS Channel Closed.");
        }
        return new d(this.f15280b, this.c);
    }

    @Override // org.eclipse.paho.client.mqttv3.internal.NetworkModule
    public String getServerURI() {
        return "ssl://" + this.f15279a.f15271a + ":" + this.f15279a.f15272b;
    }

    @Override // org.eclipse.paho.client.mqttv3.internal.NetworkModule
    public void start() throws MqttException {
        com.aliyun.alink.linksdk.channel.core.b.a.b("ITLSNetworkModule", "start");
        this.f15281d = false;
        try {
            Id2Itls id2Itls = this.f15280b;
            a aVar = this.f15279a;
            this.c = id2Itls.establishItls(aVar.f15271a, aVar.f15272b, aVar.c, aVar.f15273d);
        } catch (Exception e10) {
            e10.printStackTrace();
            this.f15281d = true;
        }
        this.f15282e.set(true);
        com.aliyun.alink.linksdk.channel.core.b.a.a("ITLSNetworkModule", "handleId=" + this.c);
        if (this.c != 0) {
            return;
        }
        com.aliyun.alink.linksdk.channel.core.b.a.d("ITLSNetworkModule", "establishItls failed.");
        this.f15281d = true;
        throw new MqttException(this.f15280b.getAlertType());
    }

    @Override // org.eclipse.paho.client.mqttv3.internal.NetworkModule
    public void stop() {
        com.aliyun.alink.linksdk.channel.core.b.a.b("ITLSNetworkModule", WsAsrReq.TYPE_STOP);
        try {
            this.f15281d = true;
            if (!this.f15282e.compareAndSet(true, false)) {
                com.aliyun.alink.linksdk.channel.core.b.a.a("ITLSNetworkModule", "stop itls already destroyed.");
                return;
            }
            com.aliyun.alink.linksdk.channel.core.b.a.a("ITLSNetworkModule", "stop itls destroy.");
            this.f15280b.destroyItls(this.c);
            this.f15282e.set(false);
        } catch (Exception e10) {
            e10.printStackTrace();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
