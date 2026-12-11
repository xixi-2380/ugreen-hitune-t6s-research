package com.google.android.exoplayer2;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f20695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20696b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f20698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f20699f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f20700g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f20701h;

    public U(Object obj, int i3, Object obj2, int i10, long j, long j2, int i11, int i12) {
        this.f20695a = obj;
        this.f20696b = i3;
        this.c = obj2;
        this.f20697d = i10;
        this.f20698e = j;
        this.f20699f = j2;
        this.f20700g = i11;
        this.f20701h = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && U.class == obj.getClass()) {
            U u3 = (U) obj;
            if (this.f20696b == u3.f20696b && this.f20697d == u3.f20697d && this.f20698e == u3.f20698e && this.f20699f == u3.f20699f && this.f20700g == u3.f20700g && this.f20701h == u3.f20701h && com.google.common.base.y.u(this.f20695a, u3.f20695a) && com.google.common.base.y.u(this.c, u3.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i3 = this.f20696b;
        return Arrays.hashCode(new Object[]{this.f20695a, Integer.valueOf(i3), this.c, Integer.valueOf(this.f20697d), Integer.valueOf(i3), Long.valueOf(this.f20698e), Long.valueOf(this.f20699f), Integer.valueOf(this.f20700g), Integer.valueOf(this.f20701h)});
    }
}
