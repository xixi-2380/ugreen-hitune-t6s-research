package com.aliyun.alink.linksdk.alcs.lpbs.data.ica;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ICASetupRequestPayload {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public String f15270id;
    public String method;
    public ICASetupData params;
    public String version;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ICAProvisionAuthData {
        public String accessKey;
        public String accessToken;
        public String authCode;
        public String authSecret;
        public String deviceName;
        public String productKey;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ICASetupData {
        public String configType;
        public List<ICAProvisionAuthData> configValue = new ArrayList();
    }
}
