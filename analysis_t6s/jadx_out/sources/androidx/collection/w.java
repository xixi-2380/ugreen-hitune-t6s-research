package androidx.collection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class w extends B {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8091e;

    public w(int i3) {
        this.f8027a = A.f8026a;
        this.f8028b = p239t.a.c;
        if (i3 < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.");
        }
        h(A.d(i3));
    }

    public final boolean d(Object obj) {
        int i3 = this.f8029d;
        this.f8028b[f(obj)] = obj;
        return this.f8029d != i3;
    }

    public final void e() {
        this.f8029d = 0;
        long[] jArr = this.f8027a;
        if (jArr != A.f8026a) {
            kotlin.collections.p.r0(jArr);
            long[] jArr2 = this.f8027a;
            int i3 = this.c;
            int i10 = i3 >> 3;
            long j = 255 << ((i3 & 7) << 3);
            jArr2[i10] = (jArr2[i10] & (~j)) | j;
        }
        kotlin.collections.p.p0(0, this.c, null, this.f8028b);
        this.f8091e = A.a(this.c) - this.f8029d;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x011a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0132  */
    /* JADX WARN: Code duplicated, block: B:37:0x0141  */
    /* JADX WARN: Code duplicated, block: B:39:0x0145  */
    /* JADX WARN: Code duplicated, block: B:40:0x014a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0192  */
    public final int f(Object obj) {
        long j;
        long j2;
        long[] jArr;
        Object[] objArr;
        int i3;
        Object[] objArr2;
        int i10;
        Object[] objArr3;
        Object obj2;
        int iHashCode;
        long j3;
        int i11 = -862048943;
        int iHashCode2 = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i12 = iHashCode2 ^ (iHashCode2 << 16);
        int i13 = i12 >>> 7;
        int i14 = i12 & 127;
        int i15 = this.c;
        int i16 = i13 & i15;
        int i17 = 0;
        while (true) {
            long[] jArr2 = this.f8027a;
            int i18 = i16 >> 3;
            int i19 = (i16 & 7) << 3;
            long j9 = ((jArr2[i18 + 1] << (64 - i19)) & ((-i19) >> 63)) | (jArr2[i18] >>> i19);
            long j10 = i14;
            int i20 = i14;
            long j11 = j9 ^ (j10 * 72340172838076673L);
            long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L);
            while (j12 != 0) {
                int iNumberOfTrailingZeros = (i16 + (Long.numberOfTrailingZeros(j12) >> 3)) & i15;
                int i21 = i11;
                if (kotlin.jvm.internal.h.b(this.f8028b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
                j12 &= j12 - 1;
                i11 = i21;
            }
            int i22 = i11;
            if ((((~j9) << 6) & j9 & (-9187201950435737472L)) != 0) {
                int iG = g(i13);
                long j13 = 255;
                if (this.f8091e != 0 || ((this.f8027a[iG >> 3] >> ((iG & 7) << 3)) & 255) == 254) {
                    j = 255;
                    j2 = 128;
                } else {
                    int i23 = this.c;
                    if (i23 > 8) {
                        if (Long.compare((((long) this.f8029d) * 32) ^ Long.MIN_VALUE, (((long) i23) * 25) ^ Long.MIN_VALUE) <= 0) {
                            long[] jArr3 = this.f8027a;
                            int i24 = this.c;
                            int i25 = 0;
                            int i26 = 0;
                            while (i25 < i24) {
                                int i27 = i25 >> 3;
                                int i28 = (i25 & 7) << 3;
                                if (((jArr3[i27] >> i28) & j13) == 254) {
                                    long[] jArr4 = this.f8027a;
                                    jArr4[i27] = (jArr4[i27] & (~(j13 << i28))) | (128 << i28);
                                    int i29 = this.c;
                                    int i30 = ((i25 - 7) & i29) + (i29 & 7);
                                    int i31 = i30 >> 3;
                                    int i32 = (i30 & 7) << 3;
                                    j3 = j13;
                                    jArr4[i31] = (jArr4[i31] & (~(j3 << i32))) | (128 << i32);
                                    i26++;
                                } else {
                                    j3 = j13;
                                }
                                i25++;
                                j13 = j3;
                            }
                            j = j13;
                            j2 = 128;
                            this.f8091e += i26;
                        } else {
                            j = 255;
                            j2 = 128;
                            int iB = A.b(this.c);
                            jArr = this.f8027a;
                            objArr = this.f8028b;
                            i3 = this.c;
                            h(iB);
                            objArr2 = this.f8028b;
                            i10 = 0;
                            while (i10 < i3) {
                                if (((jArr[i10 >> 3] >> ((i10 & 7) << 3)) & 255) < 128) {
                                    obj2 = objArr[i10];
                                    if (obj2 != null) {
                                        iHashCode = obj2.hashCode();
                                    } else {
                                        iHashCode = 0;
                                    }
                                    int i33 = iHashCode * i22;
                                    int i34 = i33 ^ (i33 << 16);
                                    int iG2 = g(i34 >>> 7);
                                    long j14 = i34 & 127;
                                    long[] jArr5 = this.f8027a;
                                    int i35 = iG2 >> 3;
                                    int i36 = (iG2 & 7) << 3;
                                    objArr3 = objArr2;
                                    jArr5[i35] = (jArr5[i35] & (~(255 << i36))) | (j14 << i36);
                                    int i37 = this.c;
                                    int i38 = ((iG2 - 7) & i37) + (i37 & 7);
                                    int i39 = i38 >> 3;
                                    int i40 = (i38 & 7) << 3;
                                    jArr5[i39] = (jArr5[i39] & (~(255 << i40))) | (j14 << i40);
                                    objArr3[iG2] = obj2;
                                } else {
                                    objArr3 = objArr2;
                                }
                                i10++;
                                objArr2 = objArr3;
                                jArr = jArr;
                            }
                        }
                    } else {
                        j = 255;
                        j2 = 128;
                        int iB2 = A.b(this.c);
                        jArr = this.f8027a;
                        objArr = this.f8028b;
                        i3 = this.c;
                        h(iB2);
                        objArr2 = this.f8028b;
                        i10 = 0;
                        while (i10 < i3) {
                            if (((jArr[i10 >> 3] >> ((i10 & 7) << 3)) & 255) < 128) {
                                obj2 = objArr[i10];
                                if (obj2 != null) {
                                    iHashCode = obj2.hashCode();
                                } else {
                                    iHashCode = 0;
                                }
                                int i310 = iHashCode * i22;
                                int i311 = i310 ^ (i310 << 16);
                                int iG3 = g(i311 >>> 7);
                                long j15 = i311 & 127;
                                long[] jArr6 = this.f8027a;
                                int i312 = iG3 >> 3;
                                int i313 = (iG3 & 7) << 3;
                                objArr3 = objArr2;
                                jArr6[i312] = (jArr6[i312] & (~(255 << i313))) | (j15 << i313);
                                int i314 = this.c;
                                int i315 = ((iG3 - 7) & i314) + (i314 & 7);
                                int i316 = i315 >> 3;
                                int i41 = (i315 & 7) << 3;
                                jArr6[i316] = (jArr6[i316] & (~(255 << i41))) | (j15 << i41);
                                objArr3[iG3] = obj2;
                            } else {
                                objArr3 = objArr2;
                            }
                            i10++;
                            objArr2 = objArr3;
                            jArr = jArr;
                        }
                    }
                    iG = g(i13);
                }
                this.f8029d++;
                int i42 = this.f8091e;
                long[] jArr7 = this.f8027a;
                int i43 = iG >> 3;
                long j16 = jArr7[i43];
                int i44 = (iG & 7) << 3;
                this.f8091e = i42 - (((j16 >> i44) & j) == j2 ? 1 : 0);
                jArr7[i43] = (j16 & (~(j << i44))) | (j10 << i44);
                int i45 = this.c;
                int i46 = ((iG - 7) & i45) + (i45 & 7);
                int i47 = i46 >> 3;
                int i48 = (i46 & 7) << 3;
                jArr7[i47] = (jArr7[i47] & (~(j << i48))) | (j10 << i48);
                return iG;
            }
            i17 += 8;
            i16 = (i16 + i17) & i15;
            i14 = i20;
            i11 = i22;
        }
    }

    public final int g(int i3) {
        int i10 = this.c;
        int i11 = i3 & i10;
        int i12 = 0;
        while (true) {
            long[] jArr = this.f8027a;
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

    public final void h(int i3) {
        long[] jArr;
        int iMax = i3 > 0 ? Math.max(7, A.c(i3)) : 0;
        this.c = iMax;
        if (iMax == 0) {
            jArr = A.f8026a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            kotlin.collections.p.r0(jArr);
        }
        this.f8027a = jArr;
        int i10 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i10] = (jArr[i10] & (~j)) | j;
        this.f8091e = A.a(this.c) - this.f8029d;
        this.f8028b = new Object[iMax];
    }

    public final void i(B elements) {
        kotlin.jvm.internal.h.g(elements, "elements");
        Object[] objArr = elements.f8028b;
        long[] jArr = elements.f8027a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j = jArr[i3];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8 - ((~(i3 - length)) >>> 31);
                for (int i11 = 0; i11 < i10; i11++) {
                    if ((255 & j) < 128) {
                        Object obj = objArr[(i3 << 3) + i11];
                        this.f8028b[f(obj)] = obj;
                    }
                    j >>= 8;
                }
                if (i10 != 8) {
                    return;
                }
            }
            if (i3 == length) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final boolean j(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i10 = i3 & 127;
        int i11 = this.c;
        int i12 = (i3 >>> 7) & i11;
        int i13 = 0;
        loop0: while (true) {
            long[] jArr = this.f8027a;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            long j = ((jArr[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr[i14] >>> i15);
            long j2 = (((long) i10) * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i12) & i11;
                if (kotlin.jvm.internal.h.b(this.f8028b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i13 += 8;
            i12 = (i12 + i13) & i11;
        }
        boolean z10 = iNumberOfTrailingZeros >= 0;
        if (z10) {
            k(iNumberOfTrailingZeros);
        }
        return z10;
    }

    public final void k(int i3) {
        this.f8029d--;
        long[] jArr = this.f8027a;
        int i10 = i3 >> 3;
        int i11 = (i3 & 7) << 3;
        jArr[i10] = (jArr[i10] & (~(255 << i11))) | (254 << i11);
        int i12 = this.c;
        int i13 = ((i3 - 7) & i12) + (i12 & 7);
        int i14 = i13 >> 3;
        int i15 = (i13 & 7) << 3;
        jArr[i14] = (jArr[i14] & (~(255 << i15))) | (254 << i15);
        this.f8028b[i3] = null;
    }

    public /* synthetic */ w() {
        this(6);
    }
}
