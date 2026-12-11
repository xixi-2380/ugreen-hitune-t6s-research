package com.aliyun.alink.linksdk.alcs.lpbs.data.breeze;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ComboAuthInfo {
    public AccessInfo accessInfo;
    public SyncAccessInfo syncAccessInfo;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class AccessInfo {
        public String accessKey;
        public String accessToken;

        public AccessInfo(String str, String str2) {
            this.accessKey = str;
            this.accessToken = str2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class SyncAccessInfo extends AccessInfo {
        public String authCode;

        public SyncAccessInfo(String str, String str2, String str3) {
            super(str, str2);
            this.authCode = str3;
        }
    }

    public ComboAuthInfo(String str, String str2, SyncAccessInfo syncAccessInfo) {
        this.accessInfo = new AccessInfo(str, str2);
        this.syncAccessInfo = syncAccessInfo;
    }
}
