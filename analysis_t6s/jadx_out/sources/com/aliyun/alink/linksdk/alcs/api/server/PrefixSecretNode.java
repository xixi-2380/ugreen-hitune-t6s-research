package com.aliyun.alink.linksdk.alcs.api.server;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class PrefixSecretNode {
    protected String mPrefix;
    protected String mSecret;

    public PrefixSecretNode(String str, String str2) {
        this.mPrefix = str;
        this.mSecret = str2;
    }

    public String getPrefix() {
        return this.mPrefix;
    }

    public String getSecret() {
        return this.mSecret;
    }

    public void setPrefix(String str) {
        this.mPrefix = str;
    }

    public void setSecret(String str) {
        this.mSecret = str;
    }
}
