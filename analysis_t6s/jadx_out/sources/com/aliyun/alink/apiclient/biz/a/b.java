package com.aliyun.alink.apiclient.biz.a;

import com.aliyun.alink.apiclient.biz.IApiClientResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b implements IApiClientResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f14783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14784b;
    private String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f14785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f14786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f14787f;

    public void a(String str) {
        this.f14783a = str;
    }

    public void b(String str) {
        this.c = str;
    }

    public void c(String str) {
        this.f14785d = str;
    }

    @Override // com.aliyun.alink.apiclient.biz.IApiClientResponse
    public int getCode() {
        return this.f14784b;
    }

    @Override // com.aliyun.alink.apiclient.biz.IApiClientResponse
    public Object getData() {
        return this.f14786e;
    }

    @Override // com.aliyun.alink.apiclient.biz.IApiClientResponse
    public String getId() {
        return this.f14783a;
    }

    @Override // com.aliyun.alink.apiclient.biz.IApiClientResponse
    public String getLocalizedMsg() {
        return this.f14785d;
    }

    @Override // com.aliyun.alink.apiclient.biz.IApiClientResponse
    public String getMessage() {
        return this.c;
    }

    @Override // com.aliyun.alink.apiclient.biz.IApiClientResponse
    public byte[] getRawData() {
        return this.f14787f;
    }

    public String toString() {
        return "{\"id\":\"" + this.f14783a + "\",\"code\":\"" + this.f14784b + "\",\"message\":\"" + this.c + "\",\"localizedMsg\":\"" + this.f14785d + "\",\"data\":\"" + this.f14786e + "\",\"rawData\":\"" + this.f14787f + "\"}";
    }

    public void a(int i3) {
        this.f14784b = i3;
    }

    public void a(Object obj) {
        this.f14786e = obj;
    }

    public void a(byte[] bArr) {
        this.f14787f = bArr;
    }
}
