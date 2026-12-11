package androidx.collection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f8077a = A.f8026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f8078b = j.f8053a;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8080e;

    public q(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.");
        }
        c(A.d(i3));
    }

    public final boolean a(long j) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i10 = i3 & 127;
        int i11 = this.c;
        int i12 = (i3 >>> 7) & i11;
        int i13 = 0;
        loop0: while (true) {
            long[] jArr = this.f8077a;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            long j2 = ((jArr[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr[i14] >>> i15);
            long j3 = (((long) i10) * 72340172838076673L) ^ j2;
            for (long j9 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L); j9 != 0; j9 &= j9 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j9) >> 3) + i12) & i11;
                if (this.f8078b[iNumberOfTrailingZeros] == j) {
                    break loop0;
                }
            }
            if ((j2 & ((~j2) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i13 += 8;
            i12 = (i12 + i13) & i11;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    public final int b(int i3) {
        int i10 = this.c;
        int i11 = i3 & i10;
        int i12 = 0;
        while (true) {
            long[] jArr = this.f8077a;
            int i13 = i11 >> 3;
            int i14 = (i11 & 7) << 3;
            long j = ((jArr[i13 + 1] << (64 - i14)) & ((-i14) >> 63)) | (jArr[i13] >>> i14);
            long j2 = j & ((~j) << 7) & (-9187201950435737472L);
            if (j2 != 0) {
                return (i11 + (Long.numberOfTrailingZeros(j2) >> 3)) & i10;
            }
            i12 += 8;
            i11 = (i11 + i12) & i10;
        }
    }

    public final void c(int i3) {
        long[] jArr;
        int iMax = i3 > 0 ? Math.max(7, A.c(i3)) : 0;
        this.c = iMax;
        if (iMax == 0) {
            jArr = A.f8026a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            kotlin.collections.p.r0(jArr);
        }
        this.f8077a = jArr;
        int i10 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i10] = (jArr[i10] & (~j)) | j;
        this.f8080e = A.a(this.c) - this.f8079d;
        this.f8078b = new long[iMax];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x005a A[LOOP:0: B:14:0x0021->B:26:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x005d A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (qVar.f8079d != this.f8079d) {
            return false;
        }
        long[] jArr = this.f8078b;
        long[] jArr2 = this.f8077a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr2[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i10 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i11 = 0; i11 < i10; i11++) {
                        if ((255 & j) < 128 && !qVar.a(jArr[(i3 << 3) + i11])) {
                            return false;
                        }
                        j >>= 8;
                    }
                    if (i10 == 8) {
                        if (i3 != length) {
                            i3++;
                        }
                    }
                } else if (i3 != length) {
                    i3++;
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        long[] jArr = this.f8078b;
        long[] jArr2 = this.f8077a;
        int length = jArr2.length - 2;
        if (length < 0) {
            return 0;
        }
        int i3 = 0;
        int iHashCode = 0;
        while (true) {
            long j = jArr2[i3];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8 - ((~(i3 - length)) >>> 31);
                for (int i11 = 0; i11 < i10; i11++) {
                    if ((255 & j) < 128) {
                        iHashCode = Long.hashCode(jArr[(i3 << 3) + i11]) + iHashCode;
                    }
                    j >>= 8;
                }
                if (i10 != 8) {
                    return iHashCode;
                }
            }
            if (i3 == length) {
                return iHashCode;
            }
            i3++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005d A[DONT_INVERT, PHI: r7
  0x005d: PHI (r7v2 int) = (r7v1 int), (r7v3 int) binds: [B:6:0x0026, B:18:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x005f A[LOOP:0: B:5:0x0018->B:20:0x005f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0062 A[SYNTHETIC] */
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "[");
        long[] jArr = this.f8078b;
        long[] jArr2 = this.f8077a;
        int length = jArr2.length - 2;
        if (length < 0) {
            sb2.append((CharSequence) "]");
            break;
        }
        int i3 = 0;
        int i10 = 0;
        loop0: while (true) {
            long j = jArr2[i3];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i3 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j) < 128) {
                        long j2 = jArr[(i3 << 3) + i12];
                        if (i10 == -1) {
                            sb2.append((CharSequence) "...");
                            break loop0;
                        }
                        if (i10 != 0) {
                            sb2.append((CharSequence) ", ");
                        }
                        sb2.append(j2);
                        i10++;
                    }
                    j >>= 8;
                }
                if (i11 == 8) {
                    if (i3 == length) {
                        i3++;
                    }
                }
                sb2.append((CharSequence) "]");
                break;
            }
            if (i3 == length) {
                sb2.append((CharSequence) "]");
                break;
            }
            i3++;
        }
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
