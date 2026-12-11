package com.aliyun.alink.linksdk.tmp.connect.b.a;

import com.aliyun.alink.linksdk.cmp.core.base.AResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class j extends com.aliyun.alink.linksdk.tmp.connect.e<AResponse> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f15468b;
    protected int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected String f15469d;

    public j(AResponse aResponse) {
        super(aResponse);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aliyun.alink.linksdk.tmp.connect.e
    public void a(String str) {
        T t3 = this.f15486a;
        if (t3 == 0) {
            return;
        }
        ((AResponse) t3).data = str;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.e
    public boolean b() {
        return true;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.e
    public String c() {
        return this.f15468b;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.e
    public int d() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aliyun.alink.linksdk.tmp.connect.e
    public String e() {
        T t3 = this.f15486a;
        if (t3 == 0 || ((AResponse) t3).data == null) {
            return null;
        }
        if (!(((AResponse) t3).data instanceof byte[])) {
            return ((AResponse) t3).data.toString();
        }
        try {
            return new String((byte[]) ((AResponse) t3).data, "UTF-8");
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aliyun.alink.linksdk.tmp.connect.e
    public byte[] f() {
        T t3 = this.f15486a;
        if (t3 == 0 || ((AResponse) t3).data == null || !(((AResponse) t3).data instanceof byte[])) {
            return null;
        }
        return (byte[]) ((AResponse) t3).data;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.e
    public String g() {
        return this.f15469d;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.e
    public void b(String str) {
        this.f15469d = str;
    }

    public void c(String str) {
        this.f15468b = str;
    }

    public void a(int i3) {
        this.c = i3;
    }
}
