package com.aliyun.alink.linksdk.alcs.lpbs.a.e;

import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalRspMessage;
import com.aliyun.alink.linksdk.alcs.lpbs.listener.PalMsgListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class h implements PalMsgListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f15199a = "[AlcsLPBS]PkDnChangeListener";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PalMsgListener f15200b;
    private PalDeviceInfo c;

    public h(PalDeviceInfo palDeviceInfo, PalMsgListener palMsgListener) {
        this.f15200b = palMsgListener;
        this.c = palDeviceInfo;
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.listener.PalMsgListener
    public void onLoad(PalRspMessage palRspMessage) {
        androidx.media3.common.d.C(new StringBuilder("onLoad response code:"), palRspMessage != null ? String.valueOf(palRspMessage.code) : " response null", f15199a);
        PalMsgListener palMsgListener = this.f15200b;
        if (palMsgListener != null) {
            palMsgListener.onLoad(palRspMessage);
        }
    }
}
