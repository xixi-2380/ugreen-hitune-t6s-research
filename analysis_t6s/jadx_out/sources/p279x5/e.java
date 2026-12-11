package p279x5;

import com.bumptech.glide.d;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.f;
import com.google.zxing.g;
import com.google.zxing.oned.h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import p208q5.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f38411i = {1, 10, 34, 70, 126};
    public static final int[] j = {4, 20, 48, 81};
    public static final int[] k = {0, 161, 961, 2015, 2715};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f38412l = {0, 336, 1036, 1516};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f38413m = {8, 6, 4, 3, 1};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f38414n = {2, 4, 6, 8};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[][] f38415o = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f38416g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f38417h = new ArrayList();

    public static void j(ArrayList arrayList, d dVar) {
        if (dVar == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            d dVar2 = (d) it.next();
            if (dVar2.f38406a == dVar.f38406a) {
                dVar2.f38410d++;
                return;
            }
        }
        arrayList.add(dVar);
    }

    @Override // com.google.zxing.oned.h
    public final f b(int i3, a aVar, Map map) throws NotFoundException {
        d dVarL = l(aVar, false, i3, map);
        ArrayList<d> arrayList = this.f38416g;
        j(arrayList, dVarL);
        aVar.f();
        d dVarL2 = l(aVar, true, i3, map);
        ArrayList<d> arrayList2 = this.f38417h;
        j(arrayList2, dVarL2);
        aVar.f();
        for (d dVar : arrayList) {
            int i10 = dVar.f38410d;
            c cVar = dVar.c;
            if (i10 > 1) {
                for (d dVar2 : arrayList2) {
                    int i11 = dVar2.f38410d;
                    c cVar2 = dVar2.c;
                    if (i11 > 1) {
                        int i12 = ((dVar2.f38407b * 16) + dVar.f38407b) % 79;
                        int i13 = (cVar.f38408a * 9) + cVar2.f38408a;
                        if (i13 > 72) {
                            i13--;
                        }
                        if (i13 > 8) {
                            i13--;
                        }
                        if (i12 == i13) {
                            String strValueOf = String.valueOf((((long) dVar.f38406a) * 4537077) + ((long) dVar2.f38406a));
                            StringBuilder sb2 = new StringBuilder(14);
                            for (int length = 13 - strValueOf.length(); length > 0; length--) {
                                sb2.append('0');
                            }
                            sb2.append(strValueOf);
                            int i14 = 0;
                            for (int i15 = 0; i15 < 13; i15++) {
                                int iCharAt = sb2.charAt(i15) - '0';
                                if ((i15 & 1) == 0) {
                                    iCharAt *= 3;
                                }
                                i14 += iCharAt;
                            }
                            int i16 = 10 - (i14 % 10);
                            if (i16 == 10) {
                                i16 = 0;
                            }
                            sb2.append(i16);
                            g[] gVarArr = cVar.c;
                            g[] gVarArr2 = cVar2.c;
                            f fVar = new f(sb2.toString(), null, new g[]{gVarArr[0], gVarArr[1], gVarArr2[0], gVarArr2[1]}, BarcodeFormat.RSS_14);
                            fVar.b(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]e0");
                            return fVar;
                        }
                    }
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008e A[PHI: r14 r15
  0x008e: PHI (r14v12 boolean) = (r14v4 boolean), (r14v15 boolean) binds: [B:44:0x00ae, B:32:0x008c] A[DONT_GENERATE, DONT_INLINE]
  0x008e: PHI (r15v10 boolean) = (r15v2 boolean), (r15v13 boolean) binds: [B:44:0x00ae, B:32:0x008c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x0095 A[PHI: r14 r15
  0x0095: PHI (r14v7 boolean) = (r14v4 boolean), (r14v15 boolean) binds: [B:46:0x00b1, B:34:0x0093] A[DONT_GENERATE, DONT_INLINE]
  0x0095: PHI (r15v5 boolean) = (r15v2 boolean), (r15v13 boolean) binds: [B:46:0x00b1, B:34:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x009a A[PHI: r14 r15
  0x009a: PHI (r14v6 boolean) = (r14v4 boolean), (r14v15 boolean) binds: [B:46:0x00b1, B:34:0x0093] A[DONT_GENERATE, DONT_INLINE]
  0x009a: PHI (r15v4 boolean) = (r15v2 boolean), (r15v13 boolean) binds: [B:46:0x00b1, B:34:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    public final b k(a aVar, c cVar, boolean z10) throws NotFoundException {
        float[] fArr;
        float[] fArr2;
        int[] iArr;
        int[] iArr2;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        int[] iArr3 = cVar.f38409b;
        int[] iArr4 = this.f38402b;
        Arrays.fill(iArr4, 0);
        if (z10) {
            h.f(iArr3[0], aVar, iArr4);
        } else {
            h.e(iArr3[1], aVar, iArr4);
            int i3 = 0;
            for (int length = iArr4.length - 1; i3 < length; length--) {
                int i10 = iArr4[i3];
                iArr4[i3] = iArr4[length];
                iArr4[length] = i10;
                i3++;
            }
        }
        int i11 = z10 ? 16 : 15;
        float fU = ve.a.U(iArr4) / i11;
        int i12 = 0;
        while (true) {
            int length2 = iArr4.length;
            fArr = this.f38403d;
            fArr2 = this.c;
            iArr = this.f38405f;
            iArr2 = this.f38404e;
            if (i12 >= length2) {
                break;
            }
            float f10 = iArr4[i12] / fU;
            int i13 = (int) (0.5f + f10);
            if (i13 < 1) {
                i13 = 1;
            } else if (i13 > 8) {
                i13 = 8;
            }
            int i14 = i12 / 2;
            if ((i12 & 1) == 0) {
                iArr2[i14] = i13;
                fArr2[i14] = f10 - i13;
            } else {
                iArr[i14] = i13;
                fArr[i14] = f10 - i13;
            }
            i12++;
        }
        int iU = ve.a.U(iArr2);
        int iU2 = ve.a.U(iArr);
        if (z10) {
            if (iU > 12) {
                z11 = false;
                z12 = true;
            } else if (iU < 4) {
                z12 = false;
                z11 = true;
            } else {
                z11 = false;
                z12 = false;
            }
            if (iU2 > 12) {
                z13 = false;
                z14 = true;
            } else if (iU2 < 4) {
                z14 = false;
                z13 = true;
            } else {
                z13 = false;
                z14 = false;
            }
        } else {
            if (iU > 11) {
                z11 = false;
                z12 = true;
            } else if (iU < 5) {
                z12 = false;
                z11 = true;
            } else {
                z11 = false;
                z12 = false;
            }
            if (iU2 > 10) {
                z13 = false;
                z14 = true;
            } else if (iU2 < 4) {
                z14 = false;
                z13 = true;
            } else {
                z13 = false;
                z14 = false;
            }
        }
        int i15 = (iU + iU2) - i11;
        boolean z15 = (iU & 1) == z10;
        boolean z16 = (iU2 & 1) == 1;
        if (i15 != -1) {
            if (i15 != 0) {
                if (i15 != 1) {
                    throw NotFoundException.getNotFoundInstance();
                }
                if (z15) {
                    if (z16) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    z12 = true;
                } else {
                    if (!z16) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    z14 = true;
                }
            } else if (z15) {
                if (!z16) {
                    throw NotFoundException.getNotFoundInstance();
                }
                if (iU < iU2) {
                    z11 = true;
                    z14 = true;
                } else {
                    z12 = true;
                    z13 = true;
                }
            } else if (z16) {
                throw NotFoundException.getNotFoundInstance();
            }
        } else if (z15) {
            if (z16) {
                throw NotFoundException.getNotFoundInstance();
            }
            z11 = true;
        } else {
            if (!z16) {
                throw NotFoundException.getNotFoundInstance();
            }
            z13 = true;
        }
        if (z11) {
            if (z12) {
                throw NotFoundException.getNotFoundInstance();
            }
            a.h(iArr2, fArr2);
        }
        if (z12) {
            a.g(iArr2, fArr2);
        }
        if (z13) {
            if (z14) {
                throw NotFoundException.getNotFoundInstance();
            }
            a.h(iArr, fArr2);
        }
        if (z14) {
            a.g(iArr, fArr);
        }
        int i16 = 0;
        int i17 = 0;
        for (int length3 = iArr2.length - 1; length3 >= 0; length3--) {
            int i18 = iArr2[length3];
            i16 = (i16 * 9) + i18;
            i17 += i18;
        }
        int i19 = 0;
        int i20 = 0;
        for (int length4 = iArr.length - 1; length4 >= 0; length4--) {
            int i21 = iArr[length4];
            i19 = (i19 * 9) + i21;
            i20 += i21;
        }
        int i22 = (i19 * 3) + i16;
        if (!z10) {
            if ((i20 & 1) != 0 || i20 > 10 || i20 < 4) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i23 = (10 - i20) / 2;
            int i24 = f38414n[i23];
            return new b((d.K(iArr, 9 - i24, false) * j[i23]) + d.K(iArr2, i24, true) + f38412l[i23], i22);
        }
        if ((i17 & 1) != 0 || i17 > 12 || i17 < 4) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i25 = (12 - i17) / 2;
        int i26 = f38413m[i25];
        return new b((d.K(iArr2, i26, false) * f38411i[i25]) + d.K(iArr, 9 - i26, true) + k[i25], i22);
    }

    public final d l(a aVar, boolean z10, int i3, Map map) {
        try {
            c cVarN = n(aVar, i3, z10, m(aVar, z10));
            com.google.zxing.h hVar = map == null ? null : (com.google.zxing.h) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
            if (hVar != null) {
                int[] iArr = cVarN.f38409b;
                float f10 = ((iArr[0] + iArr[1]) - 1) / 2.0f;
                if (z10) {
                    f10 = (aVar.f37400b - 1) - f10;
                }
                hVar.a(new g(f10, i3));
            }
            b bVarK = k(aVar, cVarN, true);
            b bVarK2 = k(aVar, cVarN, false);
            return new d((bVarK.f38406a * 1597) + bVarK2.f38406a, (bVarK2.f38407b * 4) + bVarK.f38407b, cVarN);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    public final int[] m(a aVar, boolean z10) throws NotFoundException {
        int[] iArr = this.f38401a;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        int i3 = aVar.f37400b;
        int i10 = 0;
        boolean z11 = false;
        while (i10 < i3) {
            z11 = !aVar.b(i10);
            if (z10 == z11) {
                break;
            }
            i10++;
        }
        int i11 = 0;
        int i12 = i10;
        while (i10 < i3) {
            if (aVar.b(i10) != z11) {
                iArr[i11] = iArr[i11] + 1;
            } else {
                if (i11 != 3) {
                    i11++;
                } else {
                    if (a.i(iArr)) {
                        return new int[]{i12, i10};
                    }
                    i12 += iArr[0] + iArr[1];
                    iArr[0] = iArr[2];
                    iArr[1] = iArr[3];
                    iArr[2] = 0;
                    iArr[3] = 0;
                    i11--;
                }
                iArr[i11] = 1;
                z11 = !z11;
            }
            i10++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final c n(a aVar, int i3, boolean z10, int[] iArr) throws NotFoundException {
        int i10;
        int i11;
        boolean zB = aVar.b(iArr[0]);
        int i12 = iArr[0] - 1;
        while (i12 >= 0 && zB != aVar.b(i12)) {
            i12--;
        }
        int i13 = i12 + 1;
        int i14 = iArr[0] - i13;
        int[] iArr2 = this.f38401a;
        System.arraycopy(iArr2, 0, iArr2, 1, iArr2.length - 1);
        iArr2[0] = i14;
        for (int i15 = 0; i15 < 9; i15++) {
            if (h.d(iArr2, f38415o[i15], 0.45f) < 0.2f) {
                int i16 = iArr[1];
                if (z10) {
                    int i17 = aVar.f37400b - 1;
                    i10 = i17 - i16;
                    i11 = i17 - i13;
                } else {
                    i10 = i16;
                    i11 = i13;
                }
                return new c(i15, i11, i10, i3, new int[]{i13, i16});
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.google.zxing.oned.h, com.google.zxing.e
    public final void reset() {
        this.f38416g.clear();
        this.f38417h.clear();
    }
}
