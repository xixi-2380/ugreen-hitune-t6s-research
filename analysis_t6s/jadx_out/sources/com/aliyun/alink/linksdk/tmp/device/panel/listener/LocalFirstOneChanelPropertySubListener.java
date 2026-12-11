package com.aliyun.alink.linksdk.tmp.device.panel.listener;

import D0.c;
import android.text.TextUtils;
import com.aliyun.alink.linksdk.cmp.core.base.AMessage;
import com.aliyun.alink.linksdk.tmp.device.panel.linkselection.MultipleChannelDevice;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class LocalFirstOneChanelPropertySubListener extends SubsListenerWrapper {
    private static final String TAG = "[Tmp]LocalFirstOneChanelPropertySubListener";
    protected MultipleChannelDevice mMultipleChannelDevice;

    public LocalFirstOneChanelPropertySubListener(String str, IPanelEventCallback iPanelEventCallback, MultipleChannelDevice multipleChannelDevice) {
        super(str, iPanelEventCallback);
        this.mMultipleChannelDevice = multipleChannelDevice;
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.panel.listener.SubsListenerWrapper, com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
    public void onNotify(String str, String str2, AMessage aMessage) {
        MultipleChannelDevice multipleChannelDevice;
        IPanelEventCallback iPanelEventCallback = this.mSubListener;
        StringBuilder sb2 = new StringBuilder("onNotify mIotId:");
        c.C(sb2, this.mIotId, " s:", str, " s1:");
        sb2.append(str2);
        sb2.append(" panelEventCallback:");
        sb2.append(iPanelEventCallback);
        sb2.append(" mMultipleChannelDevice:");
        sb2.append(this.mMultipleChannelDevice);
        ALog.d(TAG, sb2.toString());
        if (TextUtils.isEmpty(str2) || !str2.contains(TmpConstant.MQTT_TOPIC_PROPERTIES) || (multipleChannelDevice = this.mMultipleChannelDevice) == null || !multipleChannelDevice.isLocalConnected()) {
            super.onNotify(str, str2, aMessage);
        } else {
            ALog.w(TAG, "mqtt onNotify property change not local connect . skip it");
        }
    }
}
