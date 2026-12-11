package com.aliyun.alink.linksdk.tmp.data.auth;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AuthenRegisterRspPayload {
    public int code;
    public List<AuthenRegisterRspData> data;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public int f15512id;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class AuthenRegisterRspData {
        public String deviceName;
        public String deviceSecret;
        public String productKey;
    }
}
