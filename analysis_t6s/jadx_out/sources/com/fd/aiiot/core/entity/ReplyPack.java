package com.fd.aiiot.core.entity;

import Ub.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ReplyPack {
    private int code;
    private String data;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f20456id;
    private String message;
    private String method;
    private String version;

    public static ReplyPack getInstance() {
        ReplyPack replyPack = new ReplyPack();
        replyPack.setId(String.valueOf(a.f5269a.incrementAndGet()));
        replyPack.setVersion("1.0");
        replyPack.setCode(200);
        replyPack.setMessage("success");
        replyPack.setData("{}");
        return replyPack;
    }

    public int getCode() {
        return this.code;
    }

    public String getData() {
        return this.data;
    }

    public String getId() {
        return this.f20456id;
    }

    public String getMessage() {
        return this.message;
    }

    public String getMethod() {
        return this.method;
    }

    public String getVersion() {
        return this.version;
    }

    public void setCode(int i3) {
        this.code = i3;
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setId(String str) {
        this.f20456id = str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setMethod(String str) {
        this.method = str;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
