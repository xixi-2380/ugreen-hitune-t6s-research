package com.aliyun.alink.linksdk.tools.tracker;

import androidx.media3.common.d;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class EmptySdkTracker extends BaseSdkTrack {
    private static final String TAG = "EmptySdkTracker";

    @Override // com.aliyun.alink.linksdk.tools.tracker.BaseSdkTrack, com.aliyun.alink.linksdk.tools.tracker.IValidityChecker
    public boolean isSupport() {
        return true;
    }

    @Override // com.aliyun.alink.linksdk.tools.tracker.BaseSdkTrack, com.aliyun.alink.linksdk.tools.tracker.ISDKTracker
    public void sendEvent(String str, Map<String, String> map) {
        super.sendEvent(str, map);
        if (this.isSupportTrack) {
            d.y("sendEvent(),name = ", str, TAG);
        }
    }
}
