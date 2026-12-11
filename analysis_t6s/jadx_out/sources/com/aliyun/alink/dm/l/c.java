package com.aliyun.alink.dm.l;

import com.google.android.exoplayer2.AbstractC1141j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f14882a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f14883b = -1;
    private boolean c = false;

    public String a() {
        return this.f14882a;
    }

    public long b() {
        return this.f14883b;
    }

    public boolean c() {
        return this.c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[ token=");
        sb2.append(this.f14882a);
        sb2.append(", generateTime=");
        sb2.append(this.f14883b);
        sb2.append(", isTokenValid=");
        return AbstractC1141j.q(sb2, this.c, "]");
    }

    public void a(String str) {
        this.f14882a = str;
    }

    public void a(long j) {
        this.f14883b = j;
    }

    public void a(boolean z10) {
        this.c = z10;
    }
}
