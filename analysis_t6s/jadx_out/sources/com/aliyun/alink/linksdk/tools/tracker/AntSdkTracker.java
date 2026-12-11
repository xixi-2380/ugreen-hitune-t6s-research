package com.aliyun.alink.linksdk.tools.tracker;

import androidx.media3.common.d;
import com.alipay.mobile.common.logging.api.LoggerFactory;
import com.alipay.mobile.common.logging.api.monitor.Performance;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AntSdkTracker extends BaseSdkTrack {
    private static final String TAG = "AntSdkTracker";

    @Override // com.aliyun.alink.linksdk.tools.tracker.BaseSdkTrack, com.aliyun.alink.linksdk.tools.tracker.IValidityChecker
    public boolean isSupport() {
        try {
            Class.forName("com.alipay.mobile.common.logging.api.monitor.Performance");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @Override // com.aliyun.alink.linksdk.tools.tracker.BaseSdkTrack, com.aliyun.alink.linksdk.tools.tracker.ISDKTracker
    public void sendEvent(String str, Map<String, String> map) {
        d.y("sendEvent(), name = ", str, TAG);
        super.sendEvent(str, map);
        if (this.isSupportTrack) {
            Performance performance = new Performance();
            performance.setSubType("IOT");
            performance.setParam1("IOT");
            performance.setParam2("FATAL");
            performance.setParam3(str);
            performance.getExtPramas().putAll(map);
            LoggerFactory.getMonitorLogger().performance("IOT", performance);
        }
    }
}
