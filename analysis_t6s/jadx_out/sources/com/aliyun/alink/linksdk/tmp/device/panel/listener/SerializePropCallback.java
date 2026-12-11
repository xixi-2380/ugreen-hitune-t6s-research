package com.aliyun.alink.linksdk.tmp.device.panel.listener;

import android.text.TextUtils;
import androidx.media3.common.d;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.aliyun.alink.linksdk.tmp.device.deviceshadow.DeviceShadowMgr;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.ALog;
import com.facebook.react.modules.dialog.AlertFragment;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class SerializePropCallback implements IPanelEventCallback {
    private static final String TAG = "[Tmp]SerializePropCallback";
    protected IPanelEventCallback mListener;

    public SerializePropCallback(IPanelEventCallback iPanelEventCallback) {
        this.mListener = iPanelEventCallback;
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.panel.listener.IPanelEventCallback
    public void onNotify(String str, String str2, Object obj) {
        if (this.mListener == null) {
            ALog.e(TAG, "onNotify listener empty return");
            return;
        }
        if (obj == null || TextUtils.isEmpty(str2) || !str2.endsWith(TmpConstant.MQTT_TOPIC_PROPERTIES)) {
            this.mListener.onNotify(str, str2, obj);
            return;
        }
        JSONObject object = JSON.parseObject(obj.toString());
        JSONObject jSONObject = object.getJSONObject(AlertFragment.ARG_ITEMS);
        String cachedProps = DeviceShadowMgr.getInstance().getCachedProps(str);
        boolean z10 = false;
        try {
            if (jSONObject != null) {
                JSONObject jSONObject2 = cachedProps == null ? new JSONObject() : JSON.parseObject(cachedProps);
                for (String str3 : jSONObject.keySet()) {
                    JSONObject jSONObject3 = jSONObject.getJSONObject(str3);
                    JSONObject jSONObject4 = jSONObject2.getJSONObject(str3);
                    if (!DeviceShadowMgr.getInstance().comparePropertyValue(jSONObject3, jSONObject4)) {
                        ALog.w(TAG, "onNotify new prop is older, key:" + str3 + " newPropertyValue:" + jSONObject3 + " oldPropertyValue:" + jSONObject4);
                        jSONObject.put(str3, (Object) jSONObject4);
                        z10 = true;
                    }
                }
            }
            if (z10) {
                object.put(AlertFragment.ARG_ITEMS, (Object) jSONObject);
            }
        } catch (Exception e10) {
            d.w(e10, new StringBuilder("onNotify error:"), TAG);
        }
        this.mListener.onNotify(str, str2, object.toString());
    }
}
