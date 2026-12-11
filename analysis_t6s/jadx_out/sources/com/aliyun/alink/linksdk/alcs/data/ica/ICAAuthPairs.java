package com.aliyun.alink.linksdk.alcs.data.ica;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ICAAuthPairs {
    public ICAAuthParams authParams;
    public ICAAuthServerParams authServerParams;

    public ICAAuthPairs(String str, String str2, String str3, String str4) {
        ICAAuthParams iCAAuthParams = new ICAAuthParams();
        this.authParams = iCAAuthParams;
        iCAAuthParams.accessKey = str;
        iCAAuthParams.accessToken = str2;
        ICAAuthServerParams iCAAuthServerParams = new ICAAuthServerParams();
        this.authServerParams = iCAAuthServerParams;
        iCAAuthServerParams.authCode = str3;
        iCAAuthServerParams.authSecret = str4;
    }
}
