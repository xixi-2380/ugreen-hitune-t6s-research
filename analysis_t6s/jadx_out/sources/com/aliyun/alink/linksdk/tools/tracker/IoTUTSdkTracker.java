package com.aliyun.alink.linksdk.tools.tracker;

import com.alibaba.fastjson.JSON;
import com.aliyun.alink.business.ut.UTBusiness;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class IoTUTSdkTracker extends BaseSdkTrack {
    private static final String TAG = "IoTUTSdkTracker";

    @Override // com.aliyun.alink.linksdk.tools.tracker.BaseSdkTrack, com.aliyun.alink.linksdk.tools.tracker.IValidityChecker
    public boolean isSupport() {
        try {
            Class.forName("com.aliyun.alink.business.ut.UTBusiness");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @Override // com.aliyun.alink.linksdk.tools.tracker.BaseSdkTrack, com.aliyun.alink.linksdk.tools.tracker.ISDKTracker
    public void sendEvent(String str, Map<String, String> map) {
        try {
            super.sendEvent(str, map);
            if (this.isSupportTrack) {
                String jSONString = "{}";
                if (map != null && map.size() >= 0) {
                    try {
                        jSONString = JSON.toJSONString(map);
                    } catch (Exception unused) {
                    }
                }
                UTBusiness.sendUTEvent(str, (String) null, "0", jSONString);
            }
        } catch (Exception e10) {
            ALog.d(TAG, "sendEvent error," + e10.toString());
        }
    }
}
