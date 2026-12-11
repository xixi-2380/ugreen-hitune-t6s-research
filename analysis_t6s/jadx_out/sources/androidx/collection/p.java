package androidx.collection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f8072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f8073b;
    public Object[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8076f;

    public p(int i3) {
        this.f8072a = A.f8026a;
        this.f8073b = i.f8052a;
        this.c = p239t.a.c;
        if (i3 < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.");
        }
        c(A.d(i3));
    }

    public final int a(int i3) {
        int i10 = this.f8074d;
        int i11 = i3 & i10;
        int i12 = 0;
        while (true) {
            long[] jArr = this.f8072a;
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

    public final Object b(int i3) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i3) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 & 127;
        int i12 = this.f8074d;
        int i13 = (i10 >>> 7) & i12;
        int i14 = 0;
        loop0: while (true) {
            long[] jArr = this.f8072a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            long j = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j2 = (((long) i11) * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i13) & i12;
                if (this.f8073b[iNumberOfTrailingZeros] == i3) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i14 += 8;
            i13 = (i13 + i14) & i12;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return this.c[iNumberOfTrailingZeros];
        }
        return null;
    }

    public final void c(int i3) {
        long[] jArr;
        int iMax = i3 > 0 ? Math.max(7, A.c(i3)) : 0;
        this.f8074d = iMax;
        if (iMax == 0) {
            jArr = A.f8026a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            kotlin.collections.p.r0(jArr);
        }
        this.f8072a = jArr;
        int i10 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i10] = (jArr[i10] & (~j)) | j;
        this.f8076f = A.a(this.f8074d) - this.f8075e;
        this.f8073b = new int[iMax];
        this.c = new Object[iMax];
    }

    public final void d(int i3, Object obj) {
        long j;
        int i10;
        long j2;
        int iA;
        int[] iArr;
        long j3;
        int i11 = i3;
        int i12 = -862048943;
        int iHashCode = Integer.hashCode(i11) * (-862048943);
        int i13 = iHashCode ^ (iHashCode << 16);
        int i14 = i13 >>> 7;
        int i15 = i13 & 127;
        int i16 = this.f8074d;
        int i17 = i14 & i16;
        int i18 = 0;
        loop0: while (true) {
            long[] jArr = this.f8072a;
            int i19 = i17 >> 3;
            int i20 = (i17 & 7) << 3;
            int i21 = 1;
            int i22 = i18;
            long j9 = (((-i20) >> 63) & (jArr[i19 + 1] << (64 - i20))) | (jArr[i19] >>> i20);
            long j10 = i15;
            long j11 = j9 ^ (j10 * 72340172838076673L);
            long j12 = (j11 - 72340172838076673L) & (~j11) & (-9187201950435737472L);
            while (j12 != 0) {
                iA = ((Long.numberOfTrailingZeros(j12) >> 3) + i17) & i16;
                int i23 = i12;
                if (this.f8073b[iA] == i11) {
                    break loop0;
                }
                j12 &= j12 - 1;
                i12 = i23;
            }
            int i24 = i12;
            if ((j9 & ((~j9) << 6) & (-9187201950435737472L)) != 0) {
                int iA2 = a(i14);
                long j13 = 255;
                if (this.f8076f != 0 || ((this.f8072a[iA2 >> 3] >> ((iA2 & 7) << 3)) & 255) == 254) {
                    j = 255;
                    i10 = 1;
                    j2 = 128;
                    iA = iA2;
                } else {
                    int i25 = this.f8074d;
                    if (i25 <= 8 || Long.compare((((long) this.f8075e) * 32) ^ Long.MIN_VALUE, (((long) i25) * 25) ^ Long.MIN_VALUE) > 0) {
                        j = 255;
                        i10 = 1;
                        j2 = 128;
                        int iB = A.b(this.f8074d);
                        long[] jArr2 = this.f8072a;
                        int[] iArr2 = this.f8073b;
                        Object[] objArr = this.c;
                        int i26 = this.f8074d;
                        c(iB);
                        int[] iArr3 = this.f8073b;
                        Object[] objArr2 = this.c;
                        int i27 = 0;
                        while (i27 < i26) {
                            if (((jArr2[i27 >> 3] >> ((i27 & 7) << 3)) & 255) < 128) {
                                int i28 = iArr2[i27];
                                int iHashCode2 = Integer.hashCode(i28) * i24;
                                int i29 = iHashCode2 ^ (iHashCode2 << 16);
                                int iA3 = a(i29 >>> 7);
                                iArr = iArr3;
                                long j14 = i29 & 127;
                                long[] jArr3 = this.f8072a;
                                int i30 = iA3 >> 3;
                                int i31 = (iA3 & 7) << 3;
                                jArr3[i30] = (jArr3[i30] & (~(255 << i31))) | (j14 << i31);
                                int i32 = this.f8074d;
                                int i33 = ((iA3 - 7) & i32) + (i32 & 7);
                                int i34 = i33 >> 3;
                                int i35 = (i33 & 7) << 3;
                                jArr3[i34] = (jArr3[i34] & (~(255 << i35))) | (j14 << i35);
                                iArr[iA3] = i28;
                                objArr2[iA3] = objArr[i27];
                            } else {
                                iArr = iArr3;
                            }
                            i27++;
                            iArr3 = iArr;
                        }
                    } else {
                        long[] jArr4 = this.f8072a;
                        int i36 = this.f8074d;
                        int i37 = 0;
                        int i38 = 0;
                        while (i37 < i36) {
                            int i39 = i37 >> 3;
                            int i40 = (i37 & 7) << 3;
                            if (((jArr4[i39] >> i40) & j13) == 254) {
                                long[] jArr5 = this.f8072a;
                                j3 = j13;
                                jArr5[i39] = (jArr5[i39] & (~(j3 << i40))) | (128 << i40);
                                int i41 = this.f8074d;
                                int i42 = ((i37 - 7) & i41) + (i41 & 7);
                                int i43 = i42 >> 3;
                                int i44 = (i42 & 7) << 3;
                                jArr5[i43] = (jArr5[i43] & (~(j3 << i44))) | (128 << i44);
                                i38++;
                            } else {
                                j3 = j13;
                            }
                            i37++;
                            i21 = i21;
                            j13 = j3;
                        }
                        j = j13;
                        i10 = i21;
                        j2 = 128;
                        this.f8076f += i38;
                    }
                    iA = a(i14);
                }
                this.f8075e++;
                int i45 = this.f8076f;
                long[] jArr6 = this.f8072a;
                int i46 = iA >> 3;
                long j15 = jArr6[i46];
                int i47 = (iA & 7) << 3;
                this.f8076f = i45 - (((j15 >> i47) & j) == j2 ? i10 : 0);
                jArr6[i46] = (j15 & (~(j << i47))) | (j10 << i47);
                int i48 = this.f8074d;
                int i49 = ((iA - 7) & i48) + (i48 & 7);
                int i50 = i49 >> 3;
                int i51 = (i49 & 7) << 3;
                jArr6[i50] = (jArr6[i50] & (~(j << i51))) | (j10 << i51);
                break;
            }
            i18 = i22 + 8;
            i17 = (i17 + i18) & i16;
            i11 = i3;
            i12 = i24;
        }
        this.f8073b[iA] = i3;
        this.c[iA] = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8, types: [int] */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1, types: [int] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v5 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public final boolean equals(Object obj) {
        boolean z10;
        int[] iArr;
        boolean z11;
        Object[] objArr;
        long[] jArr;
        ?? r22;
        boolean z12;
        Object[] objArr2;
        long[] jArr2;
        char c;
        long j;
        int[] iArr2;
        int iNumberOfTrailingZeros;
        boolean z13 = true;
        if (obj == this) {
            return true;
        }
        boolean z14 = false;
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        if (pVar.f8075e != this.f8075e) {
            return false;
        }
        int[] iArr3 = this.f8073b;
        Object[] objArr3 = this.c;
        long[] jArr3 = this.f8072a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return true;
        }
        int i3 = 0;
        loop0: while (true) {
            long j2 = jArr3[i3];
            char c10 = 7;
            long j3 = -9187201950435737472L;
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8;
                int i11 = 8 - ((~(i3 - length)) >>> 31);
                z10 = z13;
                ?? r3 = z14;
                while (r3 < i11) {
                    if ((j2 & 255) < 128) {
                        int i12 = (i3 << 3) + (r3 == true ? 1 : 0);
                        z12 = z14;
                        int i13 = iArr3[i12];
                        c = c10;
                        Object obj2 = objArr3[i12];
                        if (obj2 != null) {
                            r22 = r3 == true ? 1 : 0;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            j = j3;
                            iArr2 = iArr3;
                            if (!obj2.equals(pVar.b(i13))) {
                                return z12;
                            }
                        } else {
                            if (pVar.b(i13) != null) {
                                break loop0;
                            }
                            int iHashCode = Integer.hashCode(i13) * (-862048943);
                            int i14 = iHashCode ^ (iHashCode << 16);
                            j = j3;
                            int i15 = i14 & 127;
                            int i16 = pVar.f8074d;
                            int i17 = (i14 >>> 7) & i16;
                            ?? r17 = z12;
                            ?? r5 = r3;
                            while (true) {
                                long[] jArr4 = pVar.f8072a;
                                int i18 = i17 >> 3;
                                int i19 = (i17 & 7) << 3;
                                long j9 = jArr4[i18] >>> i19;
                                long j10 = jArr4[i18 + 1] << (64 - i19);
                                r22 = r5;
                                iArr2 = iArr3;
                                long j11 = j9 | (j10 & ((-i19) >> 63));
                                Object[] objArr4 = objArr3;
                                jArr2 = jArr3;
                                long j12 = (((long) i15) * 72340172838076673L) ^ j11;
                                long j13 = (j12 - 72340172838076673L) & (~j12) & j;
                                while (j13 != 0) {
                                    iNumberOfTrailingZeros = (i17 + (Long.numberOfTrailingZeros(j13) >> 3)) & i16;
                                    objArr2 = objArr4;
                                    if (pVar.f8073b[iNumberOfTrailingZeros] == i13) {
                                        break;
                                    }
                                    j13 &= j13 - 1;
                                    objArr4 = objArr2;
                                }
                                objArr2 = objArr4;
                                if ((j11 & ((~j11) << 6) & j) != 0) {
                                    iNumberOfTrailingZeros = -1;
                                    break;
                                }
                                int i20 = r17 + 8;
                                i17 = (i17 + i20) & i16;
                                iArr3 = iArr2;
                                r5 = r22 == true ? 1 : 0;
                                jArr3 = jArr2;
                                objArr3 = objArr2;
                                r17 = i20;
                            }
                            if (!(iNumberOfTrailingZeros >= 0 ? z10 : z12)) {
                                break loop0;
                            }
                        }
                    } else {
                        r22 = r3 == true ? 1 : 0;
                        z12 = z14;
                        objArr2 = objArr3;
                        jArr2 = jArr3;
                        c = c10;
                        j = j3;
                        iArr2 = iArr3;
                    }
                    j2 >>= i10;
                    c10 = c;
                    iArr3 = iArr2;
                    z14 = z12;
                    j3 = j;
                    i10 = i10;
                    jArr3 = jArr2;
                    objArr3 = objArr2;
                    r3 = r22 + 1;
                }
                z11 = z14;
                objArr = objArr3;
                jArr = jArr3;
                int i21 = i10;
                iArr = iArr3;
                if (i11 != i21) {
                    return z10;
                }
            } else {
                z10 = z13;
                iArr = iArr3;
                z11 = z14;
                objArr = objArr3;
                jArr = jArr3;
            }
            if (i3 == length) {
                return z10;
            }
            i3++;
            iArr3 = iArr;
            z13 = z10;
            z14 = z11;
            jArr3 = jArr;
            objArr3 = objArr;
        }
        return z12;
    }

    public final int hashCode() {
        int[] iArr = this.f8073b;
        Object[] objArr = this.c;
        long[] jArr = this.f8072a;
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
                        int i13 = iArr[i12];
                        Object obj = objArr[i12];
                        iHashCode += (obj != null ? obj.hashCode() : 0) ^ Integer.hashCode(i13);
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
        if (this.f8075e == 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder("{");
        int[] iArr = this.f8073b;
        Object[] objArr = this.c;
        long[] jArr = this.f8072a;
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
                            int i14 = iArr[i13];
                            Object obj = objArr[i13];
                            sb2.append(i14);
                            sb2.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb2.append(obj);
                            i10++;
                            if (i10 < this.f8075e) {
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

    public /* synthetic */ p() {
        this(6);
    }
}
