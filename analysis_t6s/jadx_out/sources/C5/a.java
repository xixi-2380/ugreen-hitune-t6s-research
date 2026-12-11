package C5;

import androidx.appcompat.widget.d1;
import com.bumptech.glide.load.resource.bitmap.y;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.e;
import com.google.zxing.f;
import com.google.zxing.g;
import com.google.zxing.h;
import com.google.zxing.qrcode.decoder.d;
import com.google.zxing.qrcode.detector.c;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p208q5.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g[] f662b = new g[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f663a = new d();

    /* JADX WARN: Code duplicated, block: B:228:0x0455  */
    /* JADX WARN: Code duplicated, block: B:230:0x0462  */
    /* JADX WARN: Code duplicated, block: B:233:0x049b  */
    /* JADX WARN: Code duplicated, block: B:234:0x04ab  */
    @Override // com.google.zxing.e
    public final f a(com.google.zxing.a aVar, Map map) throws NotFoundException, FormatException {
        int i3;
        ArrayList arrayList;
        c cVar;
        c cVar2;
        c cVar3;
        float f10;
        float f11;
        com.google.zxing.qrcode.detector.a aVarR;
        float f12;
        float f13;
        float f14;
        float f15;
        int i10;
        g[] gVarArr;
        p208q5.c cVarB;
        double d10;
        int i11;
        int i12;
        int iAbs;
        int i13;
        int i14 = 3;
        d dVar = this.f663a;
        int i15 = 1;
        int i16 = 0;
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            b bVarA = aVar.a();
            y yVar = new y(bVarA);
            yVar.c = map == null ? null : (h) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
            com.google.zxing.qrcode.detector.e eVar = new com.google.zxing.qrcode.detector.e(bVarA, (h) yVar.c);
            boolean z10 = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
            int i17 = bVarA.f37402b;
            int i18 = bVarA.f37401a;
            int i19 = (i17 * 3) / 388;
            if (i19 < 3 || z10) {
                i19 = 3;
            }
            int[] iArr = new int[5];
            int i20 = i19 - 1;
            boolean zD = false;
            while (true) {
                i3 = i14;
                arrayList = eVar.f22253b;
                if (i20 >= i17 || zD) {
                    break;
                }
                Arrays.fill(iArr, i16);
                int i21 = i19;
                int i22 = i16;
                while (i16 < i18) {
                    if (bVarA.c(i16, i20)) {
                        if ((i22 & 1) == i15) {
                            i22++;
                        }
                        iArr[i22] = iArr[i22] + i15;
                    } else if ((i22 & 1) != 0) {
                        iArr[i22] = iArr[i22] + 1;
                    } else if (i22 == 4) {
                        if (!com.google.zxing.qrcode.detector.e.b(iArr)) {
                            int i23 = i15;
                            iArr[0] = iArr[2];
                            iArr[i23] = iArr[i3];
                            iArr[2] = iArr[4];
                            iArr[i3] = i23;
                            iArr[4] = 0;
                        } else if (eVar.c(i20, i16, iArr)) {
                            if (eVar.c) {
                                zD = eVar.d();
                                i12 = 2;
                            } else {
                                if (arrayList.size() > i15) {
                                    Iterator it = arrayList.iterator();
                                    c cVar4 = null;
                                    while (true) {
                                        if (!it.hasNext()) {
                                            i11 = i16;
                                            i12 = 2;
                                            iAbs = 0;
                                            break;
                                        }
                                        c cVar5 = (c) it.next();
                                        i11 = i16;
                                        if (cVar5.f22250d >= 2) {
                                            if (cVar4 != null) {
                                                eVar.c = true;
                                                i12 = 2;
                                                iAbs = ((int) (Math.abs(cVar4.f22156a - cVar5.f22156a) - Math.abs(cVar4.f22157b - cVar5.f22157b))) / 2;
                                                break;
                                            }
                                            cVar4 = cVar5;
                                        }
                                        i16 = i11;
                                    }
                                } else {
                                    i11 = i16;
                                    iAbs = 0;
                                    i12 = 2;
                                }
                                int i24 = iArr[i12];
                                if (iAbs > i24) {
                                    i20 += (iAbs - i24) - 2;
                                    i16 = i18 - 1;
                                } else {
                                    i16 = i11;
                                }
                            }
                            Arrays.fill(iArr, 0);
                            i22 = 0;
                            i21 = i12;
                        } else {
                            iArr[0] = iArr[2];
                            iArr[1] = iArr[i3];
                            iArr[2] = iArr[4];
                            iArr[i3] = 1;
                            iArr[4] = 0;
                        }
                        i22 = i3;
                    } else {
                        int i25 = i22 + 1;
                        iArr[i25] = iArr[i25] + 1;
                        i22 = i25;
                    }
                    i16++;
                    i15 = 1;
                }
                if (com.google.zxing.qrcode.detector.e.b(iArr) && eVar.c(i20, i18, iArr)) {
                    int i26 = iArr[0];
                    if (eVar.c) {
                        i19 = i26;
                        zD = eVar.d();
                    } else {
                        i19 = i26;
                    }
                } else {
                    i19 = i21;
                }
                i20 += i19;
                i14 = i3;
                i15 = 1;
                i16 = 0;
            }
            if (arrayList.size() < i3) {
                throw NotFoundException.getNotFoundInstance();
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (((c) it2.next()).f22250d < 2) {
                    it2.remove();
                }
            }
            Collections.sort(arrayList, com.google.zxing.qrcode.detector.e.f22251f);
            c[] cVarArr = new c[3];
            int i27 = 0;
            double d11 = Double.MAX_VALUE;
            for (int i28 = 2; i27 < arrayList.size() - i28; i28 = 2) {
                c cVar6 = (c) arrayList.get(i27);
                float f16 = cVar6.c;
                i27++;
                int i29 = i27;
                while (i29 < arrayList.size() - 1) {
                    c cVar7 = (c) arrayList.get(i29);
                    double dE = com.google.zxing.qrcode.detector.e.e(cVar6, cVar7);
                    i29++;
                    for (int i30 = i29; i30 < arrayList.size(); i30++) {
                        c cVar8 = (c) arrayList.get(i30);
                        if (cVar8.c <= 1.4f * f16) {
                            double dE2 = com.google.zxing.qrcode.detector.e.e(cVar7, cVar8);
                            double dE3 = com.google.zxing.qrcode.detector.e.e(cVar6, cVar8);
                            if (dE < dE2) {
                                if (dE2 <= dE3) {
                                    dE3 = dE2;
                                    dE2 = dE3;
                                } else if (dE >= dE3) {
                                    d10 = dE3;
                                    dE3 = dE;
                                }
                                d10 = dE;
                            } else {
                                if (dE2 >= dE3) {
                                    d10 = dE3;
                                    dE3 = dE2;
                                } else if (dE < dE3) {
                                    d10 = dE2;
                                    dE2 = dE3;
                                    dE3 = dE;
                                } else {
                                    d10 = dE2;
                                }
                                dE2 = dE;
                            }
                            double dAbs = Math.abs(dE2 - (d10 * 2.0d)) + Math.abs(dE2 - (dE3 * 2.0d));
                            if (dAbs < d11) {
                                cVarArr[0] = cVar6;
                                cVarArr[1] = cVar7;
                                cVarArr[2] = cVar8;
                                d11 = dAbs;
                            }
                        }
                    }
                }
            }
            if (d11 == Double.MAX_VALUE) {
                throw NotFoundException.getNotFoundInstance();
            }
            float fA = g.a(cVarArr[0], cVarArr[1]);
            float fA2 = g.a(cVarArr[1], cVarArr[2]);
            float fA3 = g.a(cVarArr[0], cVarArr[2]);
            if (fA2 >= fA && fA2 >= fA3) {
                cVar = cVarArr[0];
                cVar2 = cVarArr[1];
                cVar3 = cVarArr[2];
            } else if (fA3 < fA2 || fA3 < fA) {
                cVar = cVarArr[2];
                cVar2 = cVarArr[0];
                cVar3 = cVarArr[1];
            } else {
                cVar = cVarArr[1];
                cVar2 = cVarArr[0];
                cVar3 = cVarArr[2];
            }
            float f17 = cVar.f22156a;
            float f18 = cVar.f22157b;
            if (((cVar2.f22157b - f18) * (cVar3.f22156a - f17)) - ((cVar2.f22156a - f17) * (cVar3.f22157b - f18)) < CropImageView.DEFAULT_ASPECT_RATIO) {
                c cVar9 = cVar3;
                cVar3 = cVar2;
                cVar2 = cVar9;
            }
            cVarArr[0] = cVar2;
            cVarArr[1] = cVar;
            cVarArr[2] = cVar3;
            float fP = yVar.p(cVar, cVar3);
            float f19 = cVar.f22156a;
            float f20 = cVar3.f22157b;
            float f21 = cVar3.f22156a;
            float fP2 = yVar.p(cVar, cVar2);
            float f22 = cVar2.f22157b;
            float f23 = cVar2.f22156a;
            float f24 = (fP2 + fP) / 2.0f;
            if (f24 < 1.0f) {
                throw NotFoundException.getNotFoundInstance();
            }
            int iR = (ve.a.R(g.a(cVar, cVar2) / f24) + ve.a.R(g.a(cVar, cVar3) / f24)) / 2;
            int i31 = iR + 7;
            int i32 = i31 & 3;
            if (i32 == 0) {
                i31 = iR + 8;
            } else if (i32 == 2) {
                i31 = iR + 6;
            } else if (i32 == 3) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i33 = i31;
            int[] iArr2 = com.google.zxing.qrcode.decoder.g.f22237e;
            if (i33 % 4 != 1) {
                throw FormatException.getFormatInstance();
            }
            try {
                com.google.zxing.qrcode.decoder.g gVarC = com.google.zxing.qrcode.decoder.g.c((i33 - 17) / 4);
                int i34 = (gVarC.f22239a * 4) + 10;
                if (gVarC.f22240b.length > 0) {
                    float f25 = (f21 - f19) + f23;
                    f11 = f21;
                    float f26 = (f20 - f18) + f22;
                    float f27 = 1.0f - (3.0f / i34);
                    int iA = (int) d1.a(f25, f19, f27, f19);
                    int iA2 = (int) d1.a(f26, f18, f27, f18);
                    f10 = f19;
                    int i35 = 4;
                    while (true) {
                        if (i35 <= 16) {
                            try {
                                aVarR = yVar.r(f24, iA, i35, iA2);
                                break;
                            } catch (NotFoundException unused) {
                                i35 <<= 1;
                            }
                        }
                    }
                    f12 = i33 - 3.5f;
                    if (aVarR != null) {
                        f13 = aVarR.f22156a;
                        f14 = aVarR.f22157b;
                        f15 = f12 - 3.0f;
                    } else {
                        f13 = (f11 - f10) + f23;
                        f14 = (f20 - f18) + f22;
                        f15 = f12;
                    }
                    b bVarV = kotlin.reflect.full.a.V(bVarA, i33, i33, p208q5.e.a(3.5f, 3.5f, f12, 3.5f, f15, f15, 3.5f, f12, cVar.f22156a, cVar.f22157b, cVar3.f22156a, cVar3.f22157b, f13, f14, cVar2.f22156a, cVar2.f22157b));
                    if (aVarR == null) {
                        i10 = 3;
                        gVarArr = new g[]{cVar2, cVar, cVar3};
                    } else {
                        i10 = 3;
                        gVarArr = new g[]{cVar2, cVar, cVar3, aVarR};
                    }
                    cVarB = dVar.b(bVarV, map);
                } else {
                    f10 = f19;
                    f11 = f21;
                }
                aVarR = null;
                f12 = i33 - 3.5f;
                if (aVarR != null) {
                    f13 = aVarR.f22156a;
                    f14 = aVarR.f22157b;
                    f15 = f12 - 3.0f;
                } else {
                    f13 = (f11 - f10) + f23;
                    f14 = (f20 - f18) + f22;
                    f15 = f12;
                }
                b bVarV2 = kotlin.reflect.full.a.V(bVarA, i33, i33, p208q5.e.a(3.5f, 3.5f, f12, 3.5f, f15, f15, 3.5f, f12, cVar.f22156a, cVar.f22157b, cVar3.f22156a, cVar3.f22157b, f13, f14, cVar2.f22156a, cVar2.f22157b));
                if (aVarR == null) {
                    i10 = 3;
                    gVarArr = new g[]{cVar2, cVar, cVar3};
                } else {
                    i10 = 3;
                    gVarArr = new g[]{cVar2, cVar, cVar3, aVarR};
                }
                cVarB = dVar.b(bVarV2, map);
            } catch (IllegalArgumentException unused2) {
                throw FormatException.getFormatInstance();
            }
        } else {
            b bVarA2 = aVar.a();
            int[] iArrF = bVarA2.f();
            int[] iArrD = bVarA2.d();
            if (iArrF == null || iArrD == null) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i36 = bVarA2.f37402b;
            int i37 = bVarA2.f37401a;
            int i38 = iArrF[0];
            int i39 = iArrF[1];
            boolean z11 = true;
            int i40 = 0;
            while (i38 < i37 && i39 < i36) {
                if (z11 != bVarA2.c(i38, i39)) {
                    int i41 = i40 + 1;
                    if (i41 == 5) {
                        break;
                    }
                    z11 = !z11;
                    i40 = i41;
                }
                i38++;
                i39++;
            }
            if (i38 == i37 || i39 == i36) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i42 = iArrF[0];
            float f28 = (i38 - i42) / 7.0f;
            int i43 = iArrF[1];
            int i44 = iArrD[1];
            int i45 = iArrD[0];
            if (i42 >= i45 || i43 >= i44) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i46 = i44 - i43;
            if (i46 != i45 - i42 && (i45 = i42 + i46) >= bVarA2.f37401a) {
                throw NotFoundException.getNotFoundInstance();
            }
            int iRound = Math.round(((i45 - i42) + 1) / f28);
            int iRound2 = Math.round((i46 + 1) / f28);
            if (iRound <= 0 || iRound2 <= 0) {
                throw NotFoundException.getNotFoundInstance();
            }
            if (iRound2 != iRound) {
                throw NotFoundException.getNotFoundInstance();
            }
            int i47 = (int) (f28 / 2.0f);
            int i48 = i43 + i47;
            int i49 = i42 + i47;
            int i50 = (((int) ((iRound - 1) * f28)) + i49) - i45;
            if (i50 > 0) {
                if (i50 > i47) {
                    throw NotFoundException.getNotFoundInstance();
                }
                i49 -= i50;
            }
            int i51 = (((int) ((iRound2 - 1) * f28)) + i48) - i44;
            if (i51 > 0) {
                if (i51 > i47) {
                    throw NotFoundException.getNotFoundInstance();
                }
                i48 -= i51;
            }
            b bVar = new b(iRound, iRound2);
            for (int i52 = 0; i52 < iRound2; i52++) {
                int i53 = ((int) (i52 * f28)) + i48;
                for (int i54 = 0; i54 < iRound; i54++) {
                    if (bVarA2.c(((int) (i54 * f28)) + i49, i53)) {
                        bVar.i(i54, i52);
                    }
                }
            }
            cVarB = dVar.b(bVar, map);
            gVarArr = f662b;
            i10 = 3;
        }
        int i55 = cVarB.f37410h;
        if ((cVarB.f37409g instanceof com.google.zxing.qrcode.decoder.f) && gVarArr.length >= i10) {
            g gVar = gVarArr[0];
            gVarArr[0] = gVarArr[2];
            gVarArr[2] = gVar;
        }
        f fVar = new f(cVarB.f37405b, cVarB.f37404a, gVarArr, BarcodeFormat.QR_CODE);
        List list = cVarB.c;
        if (list != null) {
            fVar.b(ResultMetadataType.BYTE_SEGMENTS, list);
        }
        String str = cVarB.f37406d;
        if (str != null) {
            fVar.b(ResultMetadataType.ERROR_CORRECTION_LEVEL, str);
        }
        if (i55 >= 0 && (i13 = cVarB.f37411i) >= 0) {
            fVar.b(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(i13));
            fVar.b(ResultMetadataType.STRUCTURED_APPEND_PARITY, Integer.valueOf(i55));
        }
        fVar.b(ResultMetadataType.ERRORS_CORRECTED, cVarB.f37407e);
        fVar.b(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]Q" + cVarB.j);
        return fVar;
    }

    @Override // com.google.zxing.e
    public final void reset() {
    }
}
