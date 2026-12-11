package com.aliyun.alink.linksdk.alcs.coap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IAuthHandler {
    public static final int AUTH_ACCESS_TOKEN_INVALID = 502;
    public static final int AUTH_ACCESS_TOKEN_REVOKE = 501;
    public static final int AUTH_AUTH_ILLEGALSIGN = 506;
    public static final int AUTH_SUCCESS = 200;

    void onAuthResult(String str, int i3, int i10);
}
