package com.aliyun.alink.linksdk.tmp.data.cloud;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class EdgeGatewaysResponsePayload {
    public int code;
    public EdgeGatewaysData data;
    public String message;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class EdgeGatewaysData {
        public List<EdgeGateway> edgeGateways;
        public int pageNo;
        public int pageSize;
        public int total;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static class EdgeGateway {
            public String iotId;
            public List<Model> models;
            public String name;

            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            public static class Model {
                public String deviceName;
                public String modelName;
                public List<String> productKeys;
            }
        }
    }
}
