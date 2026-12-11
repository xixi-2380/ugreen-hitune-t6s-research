package com.aliyun.alink.linksdk.tmp.device.panel.data.group;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class DeviceLocalStatusChangePayload {
    public String method = "group.status";
    public DeviceLocalStatusChangeParams params;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class DeviceLocalStatus {
        public String deviceName;
        public String iotId;
        public String productKey;
        public Status status;

        public DeviceLocalStatus(String str, String str2, String str3, Status status) {
            this.iotId = str;
            this.productKey = str2;
            this.deviceName = str3;
            this.status = status;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class DeviceLocalStatusChangeParams {
        public List<DeviceLocalStatus> deviceLocalStatus;

        public DeviceLocalStatusChangeParams(List<DeviceLocalStatus> list) {
            this.deviceLocalStatus = list;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Status {
        public long time;
        public int value;

        public Status(long j, int i3) {
            this.time = j;
            this.value = i3;
        }
    }

    public DeviceLocalStatusChangePayload(DeviceLocalStatusChangeParams deviceLocalStatusChangeParams) {
        this.params = deviceLocalStatusChangeParams;
    }
}
