package com.aliyun.alink.linksdk.alcs.lpbs.a.e;

import com.aliyun.alink.linksdk.alcs.lpbs.bridge.IPalConnect;
import com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.IDataDownListener;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalReqMessage;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalRspMessage;
import com.aliyun.alink.linksdk.alcs.lpbs.listener.PalMsgListener;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b implements IDataDownListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f15172a = "[AlcsLPBS]DataDownListenerProxy";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IPalConnect f15173b;
    private PalDeviceInfo c;

    public b(IPalConnect iPalConnect, PalDeviceInfo palDeviceInfo) {
        this.f15173b = iPalConnect;
        this.c = palDeviceInfo;
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.component.cloud.IDataDownListener
    public void onDataDown(String str, byte[] bArr) {
        StringBuilder sb2 = new StringBuilder("onDataDown mConnect:");
        sb2.append(this.f15173b);
        sb2.append(" topic:");
        sb2.append(str);
        sb2.append(" payload:");
        sb2.append(bArr);
        sb2.append(" payloadstr:");
        androidx.media3.common.d.C(sb2, bArr == null ? " null" : new String(bArr), f15172a);
        if (this.f15173b != null) {
            PalReqMessage palReqMessage = new PalReqMessage();
            palReqMessage.topic = str;
            palReqMessage.payload = bArr;
            palReqMessage.deviceInfo = this.c;
            this.f15173b.asyncSendRequest(palReqMessage, new PalMsgListener() { // from class: com.aliyun.alink.linksdk.alcs.lpbs.a.e.b.1
                @Override // com.aliyun.alink.linksdk.alcs.lpbs.listener.PalMsgListener
                public void onLoad(PalRspMessage palRspMessage) {
                    StringBuilder sb3 = new StringBuilder("onDataDown asyncSendRequest onLoad code:");
                    sb3.append(palRspMessage == null ? com.quick.qt.analytics.pro.j.ai : Integer.valueOf(palRspMessage.code));
                    ALog.d(b.f15172a, sb3.toString());
                }
            });
        }
    }
}
