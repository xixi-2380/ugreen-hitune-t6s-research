package com.aliyun.alink.linksdk.tmp.device.panel.data;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AccessInfoPayload {
    public int code;
    public List<AlcsDeviceInfo> data;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public String f15692id;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class AlcsDeviceInfo {
        public String accessKey;
        public String accessToken;
        public String deviceName;
        public String iotId;
        public String productKey;
    }
}
