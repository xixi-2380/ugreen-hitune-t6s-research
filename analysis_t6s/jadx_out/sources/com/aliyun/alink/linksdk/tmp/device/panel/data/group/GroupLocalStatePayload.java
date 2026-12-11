package com.aliyun.alink.linksdk.tmp.device.panel.data.group;

import com.aliyun.alink.linksdk.tmp.device.payload.CommonResponsePayload;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class GroupLocalStatePayload extends CommonResponsePayload<GroupLocalStateData> {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class DeviceLocalStatus {
        public String deviceName;
        public String iotId;
        public int localOnLineSubStatus;
        public String productKey;
        public int status;
        public long time;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class GroupLocalStateData {
        public List<DeviceLocalStatus> deviceLocalStatus = new ArrayList();
        public int groupLocalStatus;
    }
}
