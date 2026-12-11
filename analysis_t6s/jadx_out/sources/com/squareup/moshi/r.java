package com.squareup.moshi;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class r implements Closeable, Flushable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f26009b;
    public String[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f26010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f26011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f26012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f26013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f26014h;

    public abstract q a();

    public abstract q c();

    public abstract q d();

    public final String getPath() {
        return C.c(this.f26008a, this.f26009b, this.c, this.f26010d);
    }

    public abstract q l(String str);

    public abstract q m();

    public final int n() {
        int i3 = this.f26008a;
        if (i3 != 0) {
            return this.f26009b[i3 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public abstract q r(long j);

    public abstract q v(String str);
}
