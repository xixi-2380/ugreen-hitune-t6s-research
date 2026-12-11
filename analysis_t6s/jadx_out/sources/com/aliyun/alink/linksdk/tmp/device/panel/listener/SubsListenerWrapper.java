package com.aliyun.alink.linksdk.tmp.device.panel.listener;

import D0.c;
import android.text.TextUtils;
import androidx.media3.common.d;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.aliyun.alink.linksdk.cmp.core.base.AMessage;
import com.aliyun.alink.linksdk.cmp.core.base.ConnectState;
import com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class SubsListenerWrapper implements IConnectNotifyListener {
    private static final String TAG = "SubsListenerWrapper[Tmp]";
    protected String mIotId;
    protected IPanelEventCallback mSubListener;

    public SubsListenerWrapper(String str, IPanelEventCallback iPanelEventCallback) {
        this.mSubListener = iPanelEventCallback;
        this.mIotId = str;
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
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
                JSONObject jSONObject = JSON.parseObject(obj instanceof byte[] ? new String((byte[]) obj, "UTF-8") : obj.toString()).getJSONObject("params");
                String string = jSONObject.getString(TmpConstant.DEVICE_IOTID);
                if (TextUtils.isEmpty(string) || TextUtils.isEmpty(this.mIotId) || this.mIotId.equalsIgnoreCase(string)) {
                    iPanelEventCallback.onNotify(this.mIotId, str2, jSONObject.toString());
                }
            } catch (Exception e10) {
                d.w(e10, new StringBuilder("onNotify e:"), TAG);
            }
        }
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
    public boolean shouldHandle(String str, String str2) {
        return true;
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IConnectNotifyListener
    public void onConnectStateChange(String str, ConnectState connectState) {
    }
}
