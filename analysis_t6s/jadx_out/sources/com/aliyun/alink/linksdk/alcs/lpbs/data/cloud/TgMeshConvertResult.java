package com.aliyun.alink.linksdk.alcs.lpbs.data.cloud;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class TgMeshConvertResult {
    public String deviceType;
    public boolean operateAll;
    public List<SigmeshInfo> sigmesh;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ActionIfo {
        public String opcode;
        public String parameters;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class DeviceInfo {
        public int appKeyIndex;
        public int destAddr;
        public int netKeyIndex;
        public int ttl;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class SigmeshInfo {
        public ActionIfo action;
        public boolean compareParameters;
        public DeviceInfo device;
    }
}
