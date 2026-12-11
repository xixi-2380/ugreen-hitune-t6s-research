package com.aliyun.alink.linksdk.alcs.lpbs.bridge.a;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.alcs.lpbs.component.jsengine.IJSEngine;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalRspMessage;
import com.aliyun.alink.linksdk.alcs.lpbs.listener.PalMsgListener;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b implements PalMsgListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f15217d = "[AlcsLPBS]CustomFormatMsgListenerWrapper";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected PalMsgListener f15218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f15219b;
    protected IJSEngine c;

    public b(PalMsgListener palMsgListener, String str, IJSEngine iJSEngine) {
        this.f15218a = palMsgListener;
        this.f15219b = str;
        this.c = iJSEngine;
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.listener.PalMsgListener
    public void onLoad(PalRspMessage palRspMessage) {
        if (palRspMessage == null) {
            ALog.e(f15217d, "onLoad ioTRspMessage or paylod null");
        } else {
            ALog.d(f15217d, "onLoad response code:" + palRspMessage.code + "  mJsEngine:" + this.c);
            IJSEngine iJSEngine = this.c;
            String strRawDataToProtocol = iJSEngine != null ? iJSEngine.rawDataToProtocol(this.f15219b, palRspMessage.payload) : null;
            if (!TextUtils.isEmpty(strRawDataToProtocol)) {
                palRspMessage.payload = strRawDataToProtocol.getBytes();
            }
        }
        PalMsgListener palMsgListener = this.f15218a;
        if (palMsgListener != null) {
            palMsgListener.onLoad(palRspMessage);
        }
    }
}
