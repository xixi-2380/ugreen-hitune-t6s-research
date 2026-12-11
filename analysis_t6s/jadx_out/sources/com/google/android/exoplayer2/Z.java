package com.google.android.exoplayer2;

import C4.AbstractC0166a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class Z {
    public static final Z c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f20719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f20720b;

    static {
        Z z10 = new Z(0L, 0L);
        new Z(Long.MAX_VALUE, Long.MAX_VALUE);
        new Z(Long.MAX_VALUE, 0L);
        new Z(0L, Long.MAX_VALUE);
        c = z10;
    }

    public Z(long j, long j2) {
        AbstractC0166a.e(j >= 0);
        AbstractC0166a.e(j2 >= 0);
        this.f20719a = j;
        this.f20720b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Z.class == obj.getClass()) {
            Z z10 = (Z) obj;
            if (this.f20719a == z10.f20719a && this.f20720b == z10.f20720b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f20719a) * 31) + ((int) this.f20720b);
    }
}
