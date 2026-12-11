package com.aliyun.alink.linksdk.tmp.device.panel.data;

import com.aliyun.alink.linksdk.tmp.api.OutputParams;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class EventNotifyPayload {
    public String method;
    public EventParams params;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class EventParams {
        public String deviceName;
        public String identifier;
        public String iotId;
        public String name;
        public String productKey;
        public long time;
        public String type;
        public OutputParams value;
    }
}
