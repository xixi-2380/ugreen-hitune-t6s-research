package com.aliyun.alink.linksdk.tools.tracker;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class BaseSdkTrack implements ISDKTracker, IValidityChecker {
    private boolean hasCheckSupport = false;
    protected boolean isSupportTrack = false;

    public boolean isSupport() {
        return false;
    }

    @Override // com.aliyun.alink.linksdk.tools.tracker.ISDKTracker
    public void sendEvent(String str, Map<String, String> map) {
        synchronized (this) {
            try {
                if (!this.hasCheckSupport) {
                    this.hasCheckSupport = true;
                    this.isSupportTrack = isSupport();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
