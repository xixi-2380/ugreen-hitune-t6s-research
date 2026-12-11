package androidx.collection;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f8081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f8082b;
    public int[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8085f;

    public r(int i3) {
        this.f8081a = A.f8026a;
        this.f8082b = p239t.a.c;
        this.c = i.f8052a;
        if (i3 < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.");
        }
        d(A.d(i3));
    }

    public final int a(int i3) {
        int i10 = this.f8083d;
        int i11 = i3 & i10;
        int i12 = 0;
        while (true) {
            long[] jArr = this.f8081a;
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

    /* JADX WARN: Code duplicated, block: B:33:0x011a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0136  */
    /* JADX WARN: Code duplicated, block: B:37:0x0145  */
    /* JADX WARN: Code duplicated, block: B:39:0x0149  */
    /* JADX WARN: Code duplicated, block: B:40:0x014e  */
    /* JADX WARN: Code duplicated, block: B:42:0x019d  */
    public final int b(Object obj) {
        long j;
        long j2;
        long[] jArr;
        Object[] objArr;
        int[] iArr;
        int i3;
        Object[] objArr2;
        int[] iArr2;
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
        int i15 = this.f8083d;
        int i16 = i13 & i15;
        int i17 = 0;
        while (true) {
            long[] jArr2 = this.f8081a;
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
                if (kotlin.jvm.internal.h.b(this.f8082b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
                j12 &= j12 - 1;
                i11 = i21;
            }
            int i22 = i11;
            if ((((~j9) << 6) & j9 & (-9187201950435737472L)) != 0) {
                int iA = a(i13);
                long j13 = 255;
                if (this.f8085f != 0 || ((this.f8081a[iA >> 3] >> ((iA & 7) << 3)) & 255) == 254) {
                    j = 255;
                    j2 = 128;
                } else {
                    int i23 = this.f8083d;
                    if (i23 > 8) {
                        if (Long.compare((((long) this.f8084e) * 32) ^ Long.MIN_VALUE, (((long) i23) * 25) ^ Long.MIN_VALUE) <= 0) {
                            long[] jArr3 = this.f8081a;
                            int i24 = this.f8083d;
                            int i25 = 0;
                            int i26 = 0;
                            while (i25 < i24) {
                                int i27 = i25 >> 3;
                                int i28 = (i25 & 7) << 3;
                                if (((jArr3[i27] >> i28) & j13) == 254) {
                                    long[] jArr4 = this.f8081a;
                                    jArr4[i27] = (jArr4[i27] & (~(j13 << i28))) | (128 << i28);
                                    int i29 = this.f8083d;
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
                            this.f8085f += i26;
                        } else {
                            j = 255;
                            j2 = 128;
                            int iB = A.b(this.f8083d);
                            jArr = this.f8081a;
                            objArr = this.f8082b;
                            iArr = this.c;
                            i3 = this.f8083d;
                            d(iB);
                            objArr2 = this.f8082b;
                            iArr2 = this.c;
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
                                    int iA2 = a(i34 >>> 7);
                                    objArr3 = objArr2;
                                    long j14 = i34 & 127;
                                    long[] jArr5 = this.f8081a;
                                    int i35 = iA2 >> 3;
                                    int i36 = (iA2 & 7) << 3;
                                    jArr5[i35] = (jArr5[i35] & (~(255 << i36))) | (j14 << i36);
                                    int i37 = this.f8083d;
                                    int i38 = ((iA2 - 7) & i37) + (i37 & 7);
                                    int i39 = i38 >> 3;
                                    int i40 = (i38 & 7) << 3;
                                    jArr5[i39] = (jArr5[i39] & (~(255 << i40))) | (j14 << i40);
                                    objArr3[iA2] = obj2;
                                    iArr2[iA2] = iArr[i10];
                                } else {
                                    objArr3 = objArr2;
                                }
                                i10++;
                                jArr = jArr;
                                objArr2 = objArr3;
                            }
                        }
                    } else {
                        j = 255;
                        j2 = 128;
                        int iB2 = A.b(this.f8083d);
                        jArr = this.f8081a;
                        objArr = this.f8082b;
                        iArr = this.c;
                        i3 = this.f8083d;
                        d(iB2);
                        objArr2 = this.f8082b;
                        iArr2 = this.c;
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
                                int iA3 = a(i311 >>> 7);
                                objArr3 = objArr2;
                                long j15 = i311 & 127;
                                long[] jArr6 = this.f8081a;
                                int i312 = iA3 >> 3;
                                int i313 = (iA3 & 7) << 3;
                                jArr6[i312] = (jArr6[i312] & (~(255 << i313))) | (j15 << i313);
                                int i314 = this.f8083d;
                                int i315 = ((iA3 - 7) & i314) + (i314 & 7);
                                int i316 = i315 >> 3;
                                int i41 = (i315 & 7) << 3;
                                jArr6[i316] = (jArr6[i316] & (~(255 << i41))) | (j15 << i41);
                                objArr3[iA3] = obj2;
                                iArr2[iA3] = iArr[i10];
                            } else {
                                objArr3 = objArr2;
                            }
                            i10++;
                            jArr = jArr;
                            objArr2 = objArr3;
                        }
                    }
                    iA = a(i13);
                }
                this.f8084e++;
                int i42 = this.f8085f;
                long[] jArr7 = this.f8081a;
                int i43 = iA >> 3;
                long j16 = jArr7[i43];
                int i44 = (iA & 7) << 3;
                this.f8085f = i42 - (((j16 >> i44) & j) == j2 ? 1 : 0);
                jArr7[i43] = (j16 & (~(j << i44))) | (j10 << i44);
                int i45 = this.f8083d;
                int i46 = ((iA - 7) & i45) + (i45 & 7);
                int i47 = i46 >> 3;
                int i48 = (i46 & 7) << 3;
                jArr7[i47] = (jArr7[i47] & (~(j << i48))) | (j10 << i48);
                return ~iA;
            }
            i17 += 8;
            i16 = (i16 + i17) & i15;
            i14 = i20;
            i11 = i22;
        }
    }

    public final int c(Object obj) {
        int i3 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 & 127;
        int i12 = this.f8083d;
        int i13 = i10 >>> 7;
        while (true) {
            int i14 = i13 & i12;
            long[] jArr = this.f8081a;
            int i15 = i14 >> 3;
            int i16 = (i14 & 7) << 3;
            long j = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j2 = (((long) i11) * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i14) & i12;
                if (kotlin.jvm.internal.h.b(this.f8082b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i3 += 8;
            i13 = i14 + i3;
        }
    }

    public final void d(int i3) {
        long[] jArr;
        int iMax = i3 > 0 ? Math.max(7, A.c(i3)) : 0;
        this.f8083d = iMax;
        if (iMax == 0) {
            jArr = A.f8026a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            kotlin.collections.p.r0(jArr);
        }
        this.f8081a = jArr;
        int i10 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i10] = (jArr[i10] & (~j)) | j;
        this.f8085f = A.a(this.f8083d) - this.f8084e;
        this.f8082b = new Object[iMax];
        this.c = new int[iMax];
    }

    public final void e(int i3) {
        this.f8084e--;
        long[] jArr = this.f8081a;
        int i10 = i3 >> 3;
        int i11 = (i3 & 7) << 3;
        jArr[i10] = (jArr[i10] & (~(255 << i11))) | (254 << i11);
        int i12 = this.f8083d;
        int i13 = ((i3 - 7) & i12) + (i12 & 7);
        int i14 = i13 >> 3;
        int i15 = (i13 & 7) << 3;
        jArr[i14] = (jArr[i14] & (~(255 << i15))) | (254 << i15);
        this.f8082b[i3] = null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x007d A[LOOP:0: B:14:0x0023->B:30:0x007d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0080 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (rVar.f8084e != this.f8084e) {
            return false;
        }
        Object[] objArr = this.f8082b;
        int[] iArr = this.c;
        long[] jArr = this.f8081a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i10 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i11 = 0; i11 < i10; i11++) {
                        if ((255 & j) < 128) {
                            int i12 = (i3 << 3) + i11;
                            Object obj2 = objArr[i12];
                            int i13 = iArr[i12];
                            int iC = rVar.c(obj2);
                            if (iC < 0) {
                                throw new NoSuchElementException("There is no key " + obj2 + " in the map");
                            }
                            if (i13 != rVar.c[iC]) {
                                return false;
                            }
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
        Object[] objArr = this.f8082b;
        int[] iArr = this.c;
        long[] jArr = this.f8081a;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i3 = 0;
        int iHashCode = 0;
        while (true) {
            long j = jArr[i3];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8 - ((~(i3 - length)) >>> 31);
                for (int i11 = 0; i11 < i10; i11++) {
                    if ((255 & j) < 128) {
                        int i12 = (i3 << 3) + i11;
                        Object obj = objArr[i12];
                        iHashCode += Integer.hashCode(iArr[i12]) ^ (obj != null ? obj.hashCode() : 0);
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

    /* JADX WARN: Code duplicated, block: B:23:0x006a A[DONT_INVERT, PHI: r8
  0x006a: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:22:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x006c A[LOOP:0: B:9:0x001e->B:24:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[EDGE_INSN: B:28:0x006f->B:25:0x006f BREAK  A[LOOP:0: B:9:0x001e->B:24:0x006c], SYNTHETIC] */
    public final String toString() {
        if (this.f8084e == 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder("{");
        Object[] objArr = this.f8082b;
        int[] iArr = this.c;
        long[] jArr = this.f8081a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            int i10 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i11 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j) < 128) {
                            int i13 = (i3 << 3) + i12;
                            Object obj = objArr[i13];
                            int i14 = iArr[i13];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb2.append(obj);
                            sb2.append("=");
                            sb2.append(i14);
                            i10++;
                            if (i10 < this.f8084e) {
                                sb2.append(", ");
                            }
                        }
                        j >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                    if (i3 != length) {
                        break;
                    }
                    i3++;
                }
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "s.append('}').toString()");
        return string;
    }

    public /* synthetic */ r() {
        this(6);
    }
}
