package com.google.common.hash;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class SipHashFunction extends b implements Serializable {
    static final h SIP_HASH_24 = new SipHashFunction(2, 4, 506097522914230528L, 1084818905618843912L);
    private static final long serialVersionUID = 0;
    private final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f21998d;
    private final long k0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private final long f21999k1;

    public SipHashFunction(int i3, int i10, long j, long j2) {
        com.google.common.base.y.e(i3, "The number of SipRound iterations (c=%s) during Compression must be positive.", i3 > 0);
        com.google.common.base.y.e(i10, "The number of SipRound iterations (d=%s) during Finalization must be positive.", i10 > 0);
        this.c = i3;
        this.f21998d = i10;
        this.k0 = j;
        this.f21999k1 = j2;
    }

    public int bits() {
        return 64;
    }

    public boolean equals(Object obj) {
        if (obj instanceof SipHashFunction) {
            SipHashFunction sipHashFunction = (SipHashFunction) obj;
            if (this.c == sipHashFunction.c && this.f21998d == sipHashFunction.f21998d && this.k0 == sipHashFunction.k0 && this.f21999k1 == sipHashFunction.f21999k1) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (int) ((((long) ((SipHashFunction.class.hashCode() ^ this.c) ^ this.f21998d)) ^ this.k0) ^ this.f21999k1);
    }

    @Override // com.google.common.hash.h
    public i newHasher() {
        return new x(this.c, this.f21998d, this.k0, this.f21999k1);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Hashing.sipHash");
        sb2.append(this.c);
        sb2.append("");
        sb2.append(this.f21998d);
        sb2.append("(");
        sb2.append(this.k0);
        sb2.append(", ");
        return D0.c.n(sb2, ")", this.f21999k1);
    }
}
