package com.facebook.cache.disk;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p181o2.a f19877b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f19878d;

    public a(String str, File file) {
        str.getClass();
        this.f19876a = str;
        this.f19877b = new p181o2.a(file);
        this.c = -1L;
        this.f19878d = -1L;
    }

    public final long a() {
        if (this.f19878d < 0) {
            this.f19878d = this.f19877b.f36233a.lastModified();
        }
        return this.f19878d;
    }
}
