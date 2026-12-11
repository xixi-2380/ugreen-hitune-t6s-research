package com.baidu.mapsdkplatform.comapi.commonutils.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f18083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f18084b;
    private int c;

    public a(int i3, int i10, int i11) {
        this.f18083a = i3;
        this.f18084b = i10;
        this.c = i11;
    }

    public int a() {
        return this.f18084b;
    }

    public int b() {
        return this.c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DownloadThreadInfo{id=");
        sb2.append(this.f18083a);
        sb2.append(", start=");
        sb2.append(this.f18084b);
        sb2.append(", end=");
        return D0.c.m(sb2, this.c, '}');
    }

    public void a(int i3) {
        this.c = i3;
    }
}
