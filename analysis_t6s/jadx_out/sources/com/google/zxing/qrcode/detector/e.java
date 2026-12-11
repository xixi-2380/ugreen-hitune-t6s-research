package com.google.zxing.qrcode.detector;

import com.google.zxing.h;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final FinderPatternFinder$EstimatedModuleComparator f22251f = new FinderPatternFinder$EstimatedModuleComparator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p208q5.b f22252a;
    public boolean c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f22255e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f22253b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f22254d = new int[5];

    public e(p208q5.b bVar, h hVar) {
        this.f22252a = bVar;
        this.f22255e = hVar;
    }

    public static float a(int i3, int[] iArr) {
        return ((i3 - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static boolean b(int[] iArr) {
        int i3 = 0;
        for (int i10 = 0; i10 < 5; i10++) {
            int i11 = iArr[i10];
            if (i11 == 0) {
                return false;
            }
            i3 += i11;
        }
        if (i3 >= 7) {
            float f10 = i3 / 7.0f;
            float f11 = f10 / 2.0f;
            if (Math.abs(f10 - iArr[0]) < f11 && Math.abs(f10 - iArr[1]) < f11 && Math.abs((f10 * 3.0f) - iArr[2]) < 3.0f * f11 && Math.abs(f10 - iArr[3]) < f11 && Math.abs(f10 - iArr[4]) < f11) {
                return true;
            }
        }
        return false;
    }

    public static double e(c cVar, c cVar2) {
        double d10 = cVar.f22156a - cVar2.f22156a;
        double d11 = cVar.f22157b - cVar2.f22157b;
        return (d11 * d11) + (d10 * d10);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003c  */
    public final boolean c(int i3, int i10, int[] iArr) {
        float fA;
        char c;
        boolean z10;
        int i11;
        int i12;
        int i13;
        boolean z11 = false;
        char c10 = 3;
        int i14 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int iA = (int) a(i10, iArr);
        int i15 = iArr[2];
        p208q5.b bVar = this.f22252a;
        int i16 = bVar.f37402b;
        int[] iArr2 = this.f22254d;
        Arrays.fill(iArr2, 0);
        int i17 = i3;
        while (i17 >= 0 && bVar.c(iA, i17)) {
            iArr2[2] = iArr2[2] + 1;
            i17--;
        }
        float fA2 = Float.NaN;
        if (i17 < 0) {
            fA = Float.NaN;
        } else {
            while (i17 >= 0 && !bVar.c(iA, i17)) {
                int i18 = iArr2[1];
                if (i18 > i15) {
                    break;
                }
                iArr2[1] = i18 + 1;
                i17--;
            }
            if (i17 < 0 || iArr2[1] > i15) {
                fA = Float.NaN;
            } else {
                while (i17 >= 0 && bVar.c(iA, i17)) {
                    int i19 = iArr2[0];
                    if (i19 > i15) {
                        break;
                    }
                    iArr2[0] = i19 + 1;
                    i17--;
                }
                if (iArr2[0] > i15) {
                    fA = Float.NaN;
                } else {
                    int i20 = i3 + 1;
                    while (i20 < i16 && bVar.c(iA, i20)) {
                        iArr2[2] = iArr2[2] + 1;
                        i20++;
                    }
                    if (i20 == i16) {
                        fA = Float.NaN;
                    } else {
                        while (i20 < i16 && !bVar.c(iA, i20)) {
                            int i21 = iArr2[3];
                            if (i21 >= i15) {
                                break;
                            }
                            iArr2[3] = i21 + 1;
                            i20++;
                        }
                        if (i20 == i16 || iArr2[3] >= i15) {
                            fA = Float.NaN;
                        } else {
                            while (i20 < i16 && bVar.c(iA, i20)) {
                                int i22 = iArr2[4];
                                if (i22 >= i15) {
                                    break;
                                }
                                iArr2[4] = i22 + 1;
                                i20++;
                            }
                            int i23 = iArr2[4];
                            if (i23 < i15 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[2]) + iArr2[3]) + i23) - i14) * 5 < i14 * 2 && b(iArr2)) {
                                fA = a(i20, iArr2);
                            } else {
                                fA = Float.NaN;
                            }
                        }
                    }
                }
            }
        }
        if (!Float.isNaN(fA)) {
            int i24 = (int) fA;
            int i25 = iArr[2];
            int i26 = bVar.f37401a;
            Arrays.fill(iArr2, 0);
            int i27 = iA;
            while (i27 >= 0 && bVar.c(i27, i24)) {
                iArr2[2] = iArr2[2] + 1;
                i27--;
            }
            if (i27 < 0) {
                c = 3;
            } else {
                while (true) {
                    if (i27 >= 0 && !bVar.c(i27, i24)) {
                        c = c10;
                        int i28 = iArr2[1];
                        if (i28 > i25) {
                            break;
                        }
                        iArr2[1] = i28 + 1;
                        i27--;
                        c10 = c;
                    } else {
                        c = c10;
                        break;
                    }
                }
                if (i27 >= 0 && iArr2[1] <= i25) {
                    while (i27 >= 0 && bVar.c(i27, i24)) {
                        int i29 = iArr2[0];
                        if (i29 > i25) {
                            break;
                        }
                        iArr2[0] = i29 + 1;
                        i27--;
                    }
                    if (iArr2[0] <= i25) {
                        int i30 = iA + 1;
                        while (i30 < i26 && bVar.c(i30, i24)) {
                            iArr2[2] = iArr2[2] + 1;
                            i30++;
                        }
                        if (i30 != i26) {
                            while (i30 < i26 && !bVar.c(i30, i24)) {
                                int i31 = iArr2[c];
                                if (i31 >= i25) {
                                    break;
                                }
                                iArr2[c] = i31 + 1;
                                i30++;
                            }
                            if (i30 != i26 && iArr2[c] < i25) {
                                while (i30 < i26 && bVar.c(i30, i24)) {
                                    int i32 = iArr2[4];
                                    if (i32 >= i25) {
                                        break;
                                    }
                                    iArr2[4] = i32 + 1;
                                    i30++;
                                }
                                int i33 = iArr2[4];
                                if (i33 < i25 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[2]) + iArr2[c]) + i33) - i14) * 5 < i14 && b(iArr2)) {
                                    fA2 = a(i30, iArr2);
                                }
                            }
                        }
                    }
                }
            }
            if (!Float.isNaN(fA2)) {
                int i34 = (int) fA2;
                Arrays.fill(iArr2, 0);
                int i35 = 0;
                while (i24 >= i35 && i34 >= i35 && bVar.c(i34 - i35, i24 - i35)) {
                    iArr2[2] = iArr2[2] + 1;
                    i35++;
                }
                if (iArr2[2] != 0) {
                    while (i24 >= i35 && i34 >= i35 && !bVar.c(i34 - i35, i24 - i35)) {
                        iArr2[1] = iArr2[1] + 1;
                        i35++;
                    }
                    if (iArr2[1] != 0) {
                        while (i24 >= i35 && i34 >= i35 && bVar.c(i34 - i35, i24 - i35)) {
                            iArr2[0] = iArr2[0] + 1;
                            i35++;
                        }
                        if (iArr2[0] != 0) {
                            int i36 = bVar.f37402b;
                            int i37 = bVar.f37401a;
                            int i38 = 1;
                            while (true) {
                                int i39 = i24 + i38;
                                z10 = z11;
                                if (i39 >= i36 || (i13 = i34 + i38) >= i37 || !bVar.c(i13, i39)) {
                                    break;
                                }
                                iArr2[2] = iArr2[2] + 1;
                                i38++;
                                z11 = z10 ? 1 : 0;
                            }
                            while (true) {
                                int i40 = i24 + i38;
                                if (i40 >= i36 || (i12 = i34 + i38) >= i37 || bVar.c(i12, i40)) {
                                    break;
                                }
                                iArr2[c] = iArr2[c] + 1;
                                i38++;
                            }
                            if (iArr2[c] == 0) {
                                return z10;
                            }
                            while (true) {
                                int i41 = i24 + i38;
                                if (i41 >= i36 || (i11 = i34 + i38) >= i37 || !bVar.c(i11, i41)) {
                                    break;
                                }
                                iArr2[4] = iArr2[4] + 1;
                                i38++;
                            }
                            if (iArr2[4] == 0) {
                                return z10;
                            }
                            int i42 = z10 ? 1 : 0;
                            int i43 = i42;
                            while (i42 < 5) {
                                int i44 = iArr2[i42];
                                if (i44 == 0) {
                                    return z10;
                                }
                                i43 += i44;
                                i42++;
                            }
                            if (i43 < 7) {
                                return z10;
                            }
                            float f10 = i43 / 7.0f;
                            float f11 = f10 / 1.333f;
                            if (Math.abs(f10 - iArr2[z10 ? 1 : 0]) >= f11 || Math.abs(f10 - iArr2[1]) >= f11 || Math.abs((f10 * 3.0f) - iArr2[2]) >= 3.0f * f11 || Math.abs(f10 - iArr2[c]) >= f11 || Math.abs(f10 - iArr2[4]) >= f11) {
                                return z10;
                            }
                            float f12 = i14 / 7.0f;
                            int i45 = z10 ? 1 : 0;
                            while (true) {
                                ArrayList arrayList = this.f22253b;
                                if (i45 >= arrayList.size()) {
                                    c cVar = new c(fA2, fA, f12, 1);
                                    arrayList.add(cVar);
                                    h hVar = this.f22255e;
                                    if (hVar != null) {
                                        hVar.a(cVar);
                                    }
                                    return true;
                                }
                                c cVar2 = (c) arrayList.get(i45);
                                float f13 = cVar2.c;
                                float f14 = cVar2.f22156a;
                                float f15 = cVar2.f22157b;
                                if (Math.abs(fA - f15) <= f12 && Math.abs(fA2 - f14) <= f12) {
                                    float fAbs = Math.abs(f12 - f13);
                                    if (fAbs <= 1.0f || fAbs <= f13) {
                                        int i46 = cVar2.f22250d;
                                        int i47 = i46 + 1;
                                        float f16 = i46;
                                        float f17 = i47;
                                        arrayList.set(i45, new c(((f14 * f16) + fA2) / f17, ((f15 * f16) + fA) / f17, ((f16 * cVar2.c) + f12) / f17, i47));
                                        return true;
                                    }
                                }
                                i45++;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean d() {
        ArrayList<c> arrayList = this.f22253b;
        int size = arrayList.size();
        float fAbs = CropImageView.DEFAULT_ASPECT_RATIO;
        int i3 = 0;
        float f10 = 0.0f;
        for (c cVar : arrayList) {
            if (cVar.f22250d >= 2) {
                i3++;
                f10 += cVar.c;
            }
        }
        if (i3 >= 3) {
            float f11 = f10 / size;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                fAbs += Math.abs(((c) it.next()).c - f11);
            }
            if (fAbs <= f10 * 0.05f) {
                return true;
            }
        }
        return false;
    }
}
