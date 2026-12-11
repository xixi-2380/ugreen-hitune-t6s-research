package com.google.zxing;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p208q5.d f22120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p208q5.b f22121b;

    public a(p208q5.d dVar) {
        this.f22120a = dVar;
    }

    public final p208q5.b a() throws NotFoundException {
        if (this.f22121b == null) {
            p208q5.d dVar = this.f22120a;
            int[] iArr = dVar.c;
            p208q5.b bVar = dVar.f37415d;
            if (bVar == null) {
                Dc.d dVar2 = dVar.f37413a;
                int i3 = dVar2.f1058b;
                int i10 = dVar2.c;
                boolean z10 = true;
                int i11 = 0;
                if (i3 < 40 || i10 < 40) {
                    p208q5.b bVar2 = new p208q5.b(i3, i10);
                    if (dVar.f37414b.length < i3) {
                        dVar.f37414b = new byte[i3];
                    }
                    for (int i12 = 0; i12 < 32; i12++) {
                        iArr[i12] = 0;
                    }
                    for (int i13 = 1; i13 < 5; i13++) {
                        byte[] bArrD = dVar2.d((i10 * i13) / 5, dVar.f37414b);
                        int i14 = (i3 * 4) / 5;
                        for (int i15 = i3 / 5; i15 < i14; i15++) {
                            int i16 = (bArrD[i15] & 255) >> 3;
                            iArr[i16] = iArr[i16] + 1;
                        }
                    }
                    int iA = p208q5.d.a(iArr);
                    byte[] bArrC = dVar2.c();
                    for (int i17 = 0; i17 < i10; i17++) {
                        int i18 = i17 * i3;
                        for (int i19 = 0; i19 < i3; i19++) {
                            if ((bArrC[i18 + i19] & 255) < iA) {
                                bVar2.i(i19, i17);
                            }
                        }
                    }
                    dVar.f37415d = bVar2;
                } else {
                    byte[] bArrC2 = dVar2.c();
                    int i20 = i3 >> 3;
                    if ((i3 & 7) != 0) {
                        i20++;
                    }
                    int i21 = i10 >> 3;
                    if ((i10 & 7) != 0) {
                        i21++;
                    }
                    int i22 = i10 - 8;
                    int i23 = i3 - 8;
                    int i24 = 2;
                    int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i21, i20);
                    int i25 = 0;
                    while (true) {
                        int i26 = 8;
                        if (i25 >= i21) {
                            break;
                        }
                        boolean z11 = z10;
                        int i27 = i25 << 3;
                        if (i27 > i22) {
                            i27 = i22;
                        }
                        int i28 = i11;
                        while (i11 < i20) {
                            int i29 = i24;
                            int i30 = i11 << 3;
                            if (i30 > i23) {
                                i30 = i23;
                            }
                            int i31 = (i27 * i3) + i30;
                            int i32 = i28;
                            int i33 = i32;
                            int i34 = i33;
                            int i35 = 255;
                            while (i32 < i26) {
                                byte[] bArr = bArrC2;
                                int i36 = i27;
                                int i37 = i28;
                                int i38 = i34;
                                int i39 = i35;
                                while (i37 < i26) {
                                    int i40 = i37;
                                    int i41 = bArr[i31 + i37] & 255;
                                    i33 += i41;
                                    if (i41 < i39) {
                                        i39 = i41;
                                    }
                                    if (i41 > i38) {
                                        i38 = i41;
                                    }
                                    i37 = i40 + 1;
                                    i26 = 8;
                                }
                                if (i38 - i39 > 24) {
                                    while (true) {
                                        i32++;
                                        i31 += i3;
                                        if (i32 < 8) {
                                            int i42 = i28;
                                            for (int i43 = 8; i42 < i43; i43 = 8) {
                                                i33 += bArr[i31 + i42] & 255;
                                                i42++;
                                                i39 = i39;
                                            }
                                        }
                                    }
                                }
                                i32++;
                                i31 += i3;
                                i35 = i39;
                                bArrC2 = bArr;
                                i27 = i36;
                                i26 = 8;
                                i34 = i38;
                            }
                            byte[] bArr2 = bArrC2;
                            int i44 = i27;
                            int i45 = i33 >> 6;
                            int i46 = i35;
                            if (i34 - i46 <= 24) {
                                i45 = i46 / 2;
                                if (i25 > 0 && i11 > 0) {
                                    int[] iArr3 = iArr2[i25 - 1];
                                    int i47 = i11 - 1;
                                    int i48 = (((iArr2[i25][i47] * 2) + iArr3[i11]) + iArr3[i47]) / 4;
                                    if (i46 < i48) {
                                        i45 = i48;
                                    }
                                }
                            }
                            iArr2[i25][i11] = i45;
                            i11++;
                            i24 = i29;
                            bArrC2 = bArr2;
                            i27 = i44;
                            i26 = 8;
                        }
                        i25++;
                        z10 = z11;
                        i11 = i28;
                    }
                    byte[] bArr3 = bArrC2;
                    int i49 = i11;
                    int i50 = i24;
                    p208q5.b bVar3 = new p208q5.b(i3, i10);
                    int i51 = i49;
                    while (i51 < i21) {
                        int i52 = i51 << 3;
                        if (i52 > i22) {
                            i52 = i22;
                        }
                        int iMin = i51 < i50 ? 2 : Math.min(i51, i21 - 3);
                        int i53 = i49;
                        while (i53 < i20) {
                            int i54 = i53 << 3;
                            if (i54 > i23) {
                                i54 = i23;
                            }
                            int iMin2 = i53 < 2 ? 2 : Math.min(i53, i20 - 3);
                            int i55 = i20;
                            int i56 = -2;
                            int i57 = i49;
                            for (int i58 = 2; i56 <= i58; i58 = 2) {
                                int[] iArr4 = iArr2[iMin + i56];
                                i57 = iArr4[iMin2 - 2] + iArr4[iMin2 - 1] + iArr4[iMin2] + iArr4[iMin2 + 1] + iArr4[iMin2 + 2] + i57;
                                i56++;
                            }
                            int i59 = i57 / 25;
                            int i60 = (i52 * i3) + i54;
                            int i61 = i51;
                            int i62 = i49;
                            while (true) {
                                if (i62 < 8) {
                                    int i63 = i52;
                                    int i64 = i49;
                                    for (int i65 = 8; i64 < i65; i65 = 8) {
                                        int i66 = i64;
                                        if ((bArr3[i60 + i64] & 255) <= i59) {
                                            bVar3.i(i54 + i66, i63 + i62);
                                        }
                                        i64 = i66 + 1;
                                    }
                                    i62++;
                                    i60 += i3;
                                    i52 = i63;
                                }
                            }
                            i53++;
                            i51 = i61;
                            i20 = i55;
                        }
                        i50 = 2;
                        i51++;
                    }
                    dVar.f37415d = bVar3;
                }
                bVar = dVar.f37415d;
            }
            this.f22121b = bVar;
        }
        return this.f22121b;
    }

    public final p208q5.a b(p208q5.a aVar, int i3) throws NotFoundException {
        p208q5.d dVar = this.f22120a;
        int[] iArr = dVar.c;
        Dc.d dVar2 = dVar.f37413a;
        int i10 = dVar2.f1058b;
        if (aVar.f37400b < i10) {
            aVar = new p208q5.a(i10);
        } else {
            int length = aVar.f37399a.length;
            for (int i11 = 0; i11 < length; i11++) {
                aVar.f37399a[i11] = 0;
            }
        }
        if (dVar.f37414b.length < i10) {
            dVar.f37414b = new byte[i10];
        }
        for (int i12 = 0; i12 < 32; i12++) {
            iArr[i12] = 0;
        }
        byte[] bArrD = dVar2.d(i3, dVar.f37414b);
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = (bArrD[i13] & 255) >> 3;
            iArr[i14] = iArr[i14] + 1;
        }
        int iA = p208q5.d.a(iArr);
        if (i10 < 3) {
            for (int i15 = 0; i15 < i10; i15++) {
                if ((bArrD[i15] & 255) < iA) {
                    aVar.g(i15);
                }
            }
        } else {
            int i16 = bArrD[0] & 255;
            int i17 = bArrD[1] & 255;
            int i18 = 1;
            while (i18 < i10 - 1) {
                int i19 = i18 + 1;
                int i20 = bArrD[i19] & 255;
                if ((((i17 * 4) - i16) - i20) / 2 < iA) {
                    aVar.g(i18);
                }
                i16 = i17;
                i18 = i19;
                i17 = i20;
            }
        }
        return aVar;
    }

    public final String toString() {
        try {
            return a().toString();
        } catch (NotFoundException unused) {
            return "";
        }
    }
}
