package com.aliyun.alink.linksdk.tmp.device.panel.listener;

import D0.c;
import androidx.media3.common.d;
import com.alibaba.fastjson.JSON;
import com.aliyun.alink.linksdk.cmp.core.base.AMessage;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class EventNotifyListener extends SubsListenerWrapper {
    private static final String TAG = "[Tmp]EventNotifyListener";

    public EventNotifyListener(String str, IPanelEventCallback iPanelEventCallback) {
        super(str, iPanelEventCallback);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.panel.listener.SubsListenerWrapper, com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
    public void onNotify(String str, String str2, AMessage aMessage) {
        IPanelEventCallback iPanelEventCallback = this.mSubListener;
        StringBuilder sb2 = new StringBuilder("onNotify mIotId:");
        c.C(sb2, this.mIotId, " s:", str, " s1:");
        sb2.append(str2);
        sb2.append(" panelEventCallback:");
        sb2.append(iPanelEventCallback);
        ALog.d(TAG, sb2.toString());
        if (iPanelEventCallback != null) {
            try {
                Object obj = aMessage.data;
                iPanelEventCallback.onNotify(this.mIotId, str2, JSON.parseObject(obj instanceof byte[] ? new String((byte[]) obj, "UTF-8") : obj.toString()).getJSONObject("params").toString());
            } catch (Exception e10) {
                d.w(e10, new StringBuilder("onNotify e:"), TAG);
            }
        }
    }
}
