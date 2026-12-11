package com.aliyun.alink.linksdk.alcs.lpbs.bridge.a;

import com.aliyun.alink.linksdk.alcs.api.ICAMsgListener;
import com.aliyun.alink.linksdk.alcs.data.ica.ICARspMessage;
import com.aliyun.alink.linksdk.alcs.lpbs.listener.PalMsgListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class k implements ICAMsgListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f15266b = "[AlcsLPBS]ICAMsgListenerWrapper";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected PalMsgListener f15267a;

    public k(PalMsgListener palMsgListener) {
        this.f15267a = palMsgListener;
    }

    @Override // com.aliyun.alink.linksdk.alcs.api.ICAMsgListener
    public void onLoad(ICARspMessage iCARspMessage) {
        androidx.media3.common.d.C(new StringBuilder("response code:"), iCARspMessage != null ? String.valueOf(iCARspMessage.code) : "response null", f15266b);
        PalMsgListener palMsgListener = this.f15267a;
        if (palMsgListener != null) {
            palMsgListener.onLoad(m.a(iCARspMessage));
        }
    }
}
