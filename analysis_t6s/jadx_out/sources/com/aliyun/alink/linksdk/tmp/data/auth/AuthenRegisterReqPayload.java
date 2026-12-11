package com.aliyun.alink.linksdk.tmp.data.auth;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AuthenRegisterReqPayload {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public int f15511id;
    public String method;
    public List<AuthenRegisterParams> params;
    public String version;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class AuthenRegisterParams {
        public String deviceName;
        public String productKey;

        public AuthenRegisterParams(String str, String str2) {
            this.productKey = str;
            this.deviceName = str2;
        }
    }
}
