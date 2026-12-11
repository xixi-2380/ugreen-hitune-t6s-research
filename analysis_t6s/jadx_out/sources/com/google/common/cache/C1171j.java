package com.google.common.cache;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.common.cache.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1171j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f21599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f21600b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f21601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f21602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f21603f;

    public C1171j(long j, long j2, long j3, long j9, long j10, long j11) {
        com.google.common.base.y.f(j >= 0);
        com.google.common.base.y.f(j2 >= 0);
        com.google.common.base.y.f(j3 >= 0);
        com.google.common.base.y.f(j9 >= 0);
        com.google.common.base.y.f(j10 >= 0);
        com.google.common.base.y.f(j11 >= 0);
        this.f21599a = j;
        this.f21600b = j2;
        this.c = j3;
        this.f21601d = j9;
        this.f21602e = j10;
        this.f21603f = j11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1171j) {
            C1171j c1171j = (C1171j) obj;
            if (this.f21599a == c1171j.f21599a && this.f21600b == c1171j.f21600b && this.c == c1171j.c && this.f21601d == c1171j.f21601d && this.f21602e == c1171j.f21602e && this.f21603f == c1171j.f21603f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f21599a), Long.valueOf(this.f21600b), Long.valueOf(this.c), Long.valueOf(this.f21601d), Long.valueOf(this.f21602e), Long.valueOf(this.f21603f)});
    }

    public final String toString() {
        com.google.common.reflect.x xVarC = com.google.common.base.y.C(this);
        xVarC.k(this.f21599a, "hitCount");
        xVarC.k(this.f21600b, "missCount");
        xVarC.k(this.c, "loadSuccessCount");
        xVarC.k(this.f21601d, "loadExceptionCount");
        xVarC.k(this.f21602e, "totalLoadTime");
        xVarC.k(this.f21603f, "evictionCount");
        return xVarC.toString();
    }
}
