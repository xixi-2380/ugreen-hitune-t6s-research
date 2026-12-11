package com.aliyun.alink.linksdk.tmp.connect.a;

import com.aliyun.alink.linksdk.tmp.device.payload.discovery.DevNotifyRequestPayload;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class g extends j<g, DevNotifyRequestPayload> {
    /* JADX WARN: Type inference failed for: r0v4, types: [Payload, com.aliyun.alink.linksdk.tmp.device.payload.discovery.DevNotifyRequestPayload] */
    public g() {
        this.f15419h = false;
        this.f15416e = "224.0.1.187";
        this.f15415d = TmpConstant.PATH_NOTIFY;
        b(true);
        this.f15421l = new DevNotifyRequestPayload();
    }

    public static g d() {
        return new g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g e(String str) {
        ((DevNotifyRequestPayload) this.f15421l).setDeviceModel(str);
        return this;
    }
}
