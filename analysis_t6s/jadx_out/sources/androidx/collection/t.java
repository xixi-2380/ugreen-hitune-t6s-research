package androidx.collection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class t extends z {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8086f;

    public t(int i3) {
        this.f8093a = A.f8026a;
        Object[] objArr = p239t.a.c;
        this.f8094b = objArr;
        this.c = objArr;
        if (i3 < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.");
        }
        f(A.d(i3));
    }

    public final void c() {
        this.f8096e = 0;
        long[] jArr = this.f8093a;
        if (jArr != A.f8026a) {
            kotlin.collections.p.r0(jArr);
            long[] jArr2 = this.f8093a;
            int i3 = this.f8095d;
            int i10 = i3 >> 3;
            long j = 255 << ((i3 & 7) << 3);
            jArr2[i10] = (jArr2[i10] & (~j)) | j;
        }
        kotlin.collections.p.p0(0, this.f8095d, null, this.c);
        kotlin.collections.p.p0(0, this.f8095d, null, this.f8094b);
        this.f8086f = A.a(this.f8095d) - this.f8096e;
    }

    public final int d(int i3) {
        int i10 = this.f8095d;
        int i11 = i3 & i10;
        int i12 = 0;
        while (true) {
            long[] jArr = this.f8093a;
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

    /* JADX WARN: Code duplicated, block: B:26:0x00b5  */
    public final int e(Object obj) {
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i10 = i3 >>> 7;
        int i11 = i3 & 127;
        int i12 = this.f8095d;
        int i13 = i10 & i12;
        int i14 = 0;
        while (true) {
            long[] jArr = this.f8093a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            long j = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j2 = i11;
            int i17 = i11;
            long j3 = j ^ (j2 * 72340172838076673L);
            for (long j9 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L); j9 != 0; j9 &= j9 - 1) {
                int iNumberOfTrailingZeros = (i13 + (Long.numberOfTrailingZeros(j9) >> 3)) & i12;
                if (kotlin.jvm.internal.h.b(this.f8094b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j) << 6) & j & (-9187201950435737472L)) != 0) {
                int iD = d(i10);
                if (this.f8086f == 0 && ((this.f8093a[iD >> 3] >> ((iD & 7) << 3)) & 255) != 254) {
                    int i18 = this.f8095d;
                    if (i18 <= 8) {
                        i(A.b(this.f8095d));
                    } else if (Long.compare((((long) this.f8096e) * 32) ^ Long.MIN_VALUE, (((long) i18) * 25) ^ Long.MIN_VALUE) <= 0) {
                        i(this.f8095d);
                    } else {
                        i(A.b(this.f8095d));
                    }
                    iD = d(i10);
                }
                this.f8096e++;
                int i19 = this.f8086f;
                long[] jArr2 = this.f8093a;
                int i20 = iD >> 3;
                long j10 = jArr2[i20];
                int i21 = (iD & 7) << 3;
                this.f8086f = i19 - (((j10 >> i21) & 255) == 128 ? 1 : 0);
                jArr2[i20] = (j10 & (~(255 << i21))) | (j2 << i21);
                int i22 = this.f8095d;
                int i23 = ((iD - 7) & i22) + (i22 & 7);
                int i24 = i23 >> 3;
                int i25 = (i23 & 7) << 3;
                jArr2[i24] = ((~(255 << i25)) & jArr2[i24]) | (j2 << i25);
                return ~iD;
            }
            i14 += 8;
            i13 = (i13 + i14) & i12;
            i11 = i17;
        }
    }

    public final void f(int i3) {
        long[] jArr;
        int iMax = i3 > 0 ? Math.max(7, A.c(i3)) : 0;
        this.f8095d = iMax;
        if (iMax == 0) {
            jArr = A.f8026a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            kotlin.collections.p.r0(jArr);
        }
        this.f8093a = jArr;
        int i10 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i10] = (jArr[i10] & (~j)) | j;
        this.f8086f = A.a(this.f8095d) - this.f8096e;
        this.f8094b = new Object[iMax];
        this.c = new Object[iMax];
    }

    public final Object g(Object obj) {
        int iNumberOfTrailingZeros;
        int i3 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 & 127;
        int i12 = this.f8095d;
        int i13 = i10 >>> 7;
        loop0: while (true) {
            int i14 = i13 & i12;
            long[] jArr = this.f8093a;
            int i15 = i14 >> 3;
            int i16 = (i14 & 7) << 3;
            long j = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j2 = (((long) i11) * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i14) & i12;
                if (kotlin.jvm.internal.h.b(this.f8094b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i3 += 8;
            i13 = i14 + i3;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return h(iNumberOfTrailingZeros);
        }
        return null;
    }

    public final Object h(int i3) {
        this.f8096e--;
        long[] jArr = this.f8093a;
        int i10 = i3 >> 3;
        int i11 = (i3 & 7) << 3;
        jArr[i10] = (jArr[i10] & (~(255 << i11))) | (254 << i11);
        int i12 = this.f8095d;
        int i13 = ((i3 - 7) & i12) + (i12 & 7);
        int i14 = i13 >> 3;
        int i15 = (i13 & 7) << 3;
        jArr[i14] = (jArr[i14] & (~(255 << i15))) | (254 << i15);
        this.f8094b[i3] = null;
        Object[] objArr = this.c;
        Object obj = objArr[i3];
        objArr[i3] = null;
        return obj;
    }

    public final void i(int i3) {
        int i10;
        long[] jArr = this.f8093a;
        Object[] objArr = this.f8094b;
        Object[] objArr2 = this.c;
        int i11 = this.f8095d;
        f(i3);
        Object[] objArr3 = this.f8094b;
        Object[] objArr4 = this.c;
        int i12 = 0;
        while (i12 < i11) {
            if (((jArr[i12 >> 3] >> ((i12 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i12];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i13 = iHashCode ^ (iHashCode << 16);
                int iD = d(i13 >>> 7);
                long j = i13 & 127;
                long[] jArr2 = this.f8093a;
                int i14 = iD >> 3;
                int i15 = (iD & 7) << 3;
                i10 = i12;
                jArr2[i14] = (jArr2[i14] & (~(255 << i15))) | (j << i15);
                int i16 = this.f8095d;
                int i17 = ((iD - 7) & i16) + (i16 & 7);
                int i18 = i17 >> 3;
                int i19 = (i17 & 7) << 3;
                jArr2[i18] = (jArr2[i18] & (~(255 << i19))) | (j << i19);
                objArr3[iD] = obj;
                objArr4[iD] = objArr2[i10];
            } else {
                i10 = i12;
            }
            i12 = i10 + 1;
        }
    }

    public final void j(Object obj, Object obj2) {
        int iE = e(obj);
        if (iE < 0) {
            iE = ~iE;
        }
        this.f8094b[iE] = obj;
        this.c[iE] = obj2;
    }

    public /* synthetic */ t() {
        this(6);
    }
}
