package com.aliyun.alink.linksdk.alcs.lpbs.bridge.a;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.alcs.lpbs.component.jsengine.IJSEngine;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalRspMessage;
import com.aliyun.alink.linksdk.alcs.lpbs.listener.PalMsgListener;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a implements PalMsgListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f15213d = "[AlcsLPBS]CustomEventRspMsglistenerWrapper";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected PalMsgListener f15214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f15215b;
    protected IJSEngine c;

    public a(PalMsgListener palMsgListener, String str, IJSEngine iJSEngine) {
        this.f15214a = palMsgListener;
        this.f15215b = str;
        this.c = iJSEngine;
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.listener.PalMsgListener
    public void onLoad(PalRspMessage palRspMessage) {
        if (palRspMessage == null) {
            ALog.e(f15213d, "onLoad ioTRspMessage or paylod null");
        } else {
            ALog.d(f15213d, "onLoad response code:" + palRspMessage.code + " mJsEngine:" + this.c + " mJsCode isempty:" + TextUtils.isEmpty(this.f15215b));
            String strRawDataToProtocol = (this.c == null || TextUtils.isEmpty(this.f15215b)) ? null : this.c.rawDataToProtocol(this.f15215b, palRspMessage.payload);
            if (!TextUtils.isEmpty(strRawDataToProtocol)) {
                palRspMessage.payload = strRawDataToProtocol.getBytes();
            }
        }
        PalMsgListener palMsgListener = this.f15214a;
        if (palMsgListener != null) {
            palMsgListener.onLoad(palRspMessage);
        }
    }
}
