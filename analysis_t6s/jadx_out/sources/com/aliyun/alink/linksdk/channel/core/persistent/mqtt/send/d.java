package com.aliyun.alink.linksdk.channel.core.persistent.mqtt.send;

import com.aliyun.alink.linksdk.channel.core.base.AError;
import com.aliyun.alink.linksdk.channel.core.persistent.mqtt.request.MqttSubscribeRequest;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f15341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte f15342b;
    private String c;

    public d(b bVar, byte b10, String str) {
        this.f15341a = bVar;
        this.f15342b = b10;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        b bVar = this.f15341a;
        if (bVar == null) {
            return;
        }
        switch (this.f15342b) {
            case 1:
                if (bVar.getListener() != null) {
                    this.f15341a.getListener().onSuccess(this.f15341a.getRequest(), this.f15341a.getResponse());
                    break;
                }
                break;
            case 2:
            case 3:
                if (bVar.getListener() != null) {
                    AError aError = new AError();
                    if (this.f15342b == 3) {
                        aError.setCode(4101);
                    } else {
                        aError.setCode(4201);
                    }
                    aError.setMsg(this.c);
                    this.f15341a.getListener().onFailed(this.f15341a.getRequest(), aError);
                    break;
                }
                break;
            case 4:
                if (bVar.b() != null) {
                    this.f15341a.b().onSuccess(((MqttSubscribeRequest) this.f15341a.getRequest()).topic);
                    break;
                }
                break;
            case 5:
            case 6:
                if (bVar.b() != null) {
                    AError aError2 = new AError();
                    if (this.f15342b == 3) {
                        aError2.setCode(4101);
                    } else {
                        aError2.setCode(4201);
                    }
                    aError2.setMsg(this.c);
                    this.f15341a.b().onFailed(((MqttSubscribeRequest) this.f15341a.getRequest()).topic, aError2);
                    break;
                }
                break;
        }
    }
}
