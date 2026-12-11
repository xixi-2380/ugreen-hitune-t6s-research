package com.google.zxing.oned;

import com.alibaba.fastjson.asm.Opcodes;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import com.realsil.sdk.dfu.DfuException;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class h implements com.google.zxing.e {
    public static float d(int[] iArr, int[] iArr2, float f10) {
        int length = iArr.length;
        int i3 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            i3 += iArr[i11];
            i10 += iArr2[i11];
        }
        if (i3 < i10) {
            return Float.POSITIVE_INFINITY;
        }
        float f11 = i3;
        float f12 = f11 / i10;
        float f13 = f10 * f12;
        float f14 = CropImageView.DEFAULT_ASPECT_RATIO;
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = iArr[i12];
            float f15 = iArr2[i12] * f12;
            float f16 = i13;
            float f17 = f16 > f15 ? f16 - f15 : f15 - f16;
            if (f17 > f13) {
                return Float.POSITIVE_INFINITY;
            }
            f14 += f17;
        }
        return f14 / f11;
    }

    public static void e(int i3, p208q5.a aVar, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int i10 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int i11 = aVar.f37400b;
        if (i3 >= i11) {
            throw NotFoundException.getNotFoundInstance();
        }
        boolean z10 = !aVar.b(i3);
        while (i3 < i11) {
            if (aVar.b(i3) != z10) {
                iArr[i10] = iArr[i10] + 1;
            } else {
                i10++;
                if (i10 == length) {
                    break;
                }
                iArr[i10] = 1;
                z10 = !z10;
            }
            i3++;
        }
        if (i10 != length) {
            if (i10 != length - 1 || i3 != i11) {
                throw NotFoundException.getNotFoundInstance();
            }
        }
    }

    public static void f(int i3, p208q5.a aVar, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        boolean zB = aVar.b(i3);
        while (i3 > 0 && length >= 0) {
            i3--;
            if (aVar.b(i3) != zB) {
                length--;
                zB = !zB;
            }
        }
        if (length >= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        e(i3 + 1, aVar, iArr);
    }

    @Override // com.google.zxing.e
    public com.google.zxing.f a(com.google.zxing.a aVar, Map map) throws NotFoundException {
        try {
            return c(aVar, map);
        } catch (NotFoundException e10) {
            if (map == null || !map.containsKey(DecodeHintType.TRY_HARDER) || !aVar.f22120a.f37413a.e()) {
                throw e10;
            }
            Dc.d dVarF = aVar.f22120a.f37413a.f();
            com.google.zxing.f fVarC = c(new com.google.zxing.a(new p208q5.d(dVarF)), map);
            Map map2 = fVarC.f22155e;
            int iIntValue = DfuException.ERROR_READ_DEVICE_INFO_ERROR;
            if (map2 != null) {
                ResultMetadataType resultMetadataType = ResultMetadataType.ORIENTATION;
                if (map2.containsKey(resultMetadataType)) {
                    iIntValue = (((Integer) map2.get(resultMetadataType)).intValue() + DfuException.ERROR_READ_DEVICE_INFO_ERROR) % 360;
                }
            }
            fVarC.b(ResultMetadataType.ORIENTATION, Integer.valueOf(iIntValue));
            com.google.zxing.g[] gVarArr = fVarC.c;
            if (gVarArr != null) {
                int i3 = dVarF.c;
                for (int i10 = 0; i10 < gVarArr.length; i10++) {
                    com.google.zxing.g gVar = gVarArr[i10];
                    gVarArr[i10] = new com.google.zxing.g((i3 - gVar.f22157b) - 1.0f, gVar.f22156a);
                }
            }
            return fVarC;
        }
    }

    public abstract com.google.zxing.f b(int i3, p208q5.a aVar, Map map);

    public final com.google.zxing.f c(com.google.zxing.a aVar, Map map) throws NotFoundException {
        int i3;
        com.google.zxing.a aVar2 = aVar;
        Map map2 = map;
        Dc.d dVar = aVar2.f22120a.f37413a;
        int i10 = dVar.f1058b;
        int i11 = dVar.c;
        p208q5.a aVar3 = new p208q5.a(i10);
        int i12 = 1;
        boolean z10 = map2 != null && map2.containsKey(DecodeHintType.TRY_HARDER);
        int iMax = Math.max(1, i11 >> (z10 ? 8 : 5));
        int i13 = z10 ? i11 : 15;
        int i14 = i11 / 2;
        int i15 = 0;
        while (i15 < i13) {
            int i16 = i15 + 1;
            int i17 = i16 / 2;
            if ((i15 & 1) != 0) {
                i17 = -i17;
            }
            int i18 = (i17 * iMax) + i14;
            if (i18 < 0 || i18 >= i11) {
                break;
            }
            try {
                aVar3 = aVar2.b(aVar3, i18);
                int i19 = 0;
                while (i19 < 2) {
                    if (i19 == i12) {
                        aVar3.f();
                        if (map2 != null) {
                            Object obj = DecodeHintType.NEED_RESULT_POINT_CALLBACK;
                            if (map2.containsKey(obj)) {
                                EnumMap enumMap = new EnumMap(DecodeHintType.class);
                                enumMap.putAll(map2);
                                enumMap.remove(obj);
                                map2 = enumMap;
                            }
                        }
                    }
                    try {
                        com.google.zxing.f fVarB = b(i18, aVar3, map2);
                        if (i19 == i12) {
                            try {
                                fVarB.b(ResultMetadataType.ORIENTATION, Integer.valueOf(Opcodes.GETFIELD));
                                com.google.zxing.g[] gVarArr = fVarB.c;
                                if (gVarArr != null) {
                                    i3 = i12;
                                    float f10 = i10;
                                    try {
                                        com.google.zxing.g gVar = gVarArr[0];
                                        try {
                                            gVarArr[0] = new com.google.zxing.g((f10 - gVar.f22156a) - 1.0f, gVar.f22157b);
                                            com.google.zxing.g gVar2 = gVarArr[i3];
                                            gVarArr[i3] = new com.google.zxing.g((f10 - gVar2.f22156a) - 1.0f, gVar2.f22157b);
                                        } catch (ReaderException unused) {
                                            continue;
                                            i19++;
                                            map2 = map2;
                                            i12 = i3;
                                        }
                                    } catch (ReaderException unused2) {
                                    }
                                }
                            } catch (ReaderException unused3) {
                                i3 = i12;
                            }
                        }
                        return fVarB;
                    } catch (ReaderException unused4) {
                        i3 = i12;
                    }
                }
            } catch (NotFoundException unused5) {
            }
            aVar2 = aVar;
            i15 = i16;
            i12 = i12;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.google.zxing.e
    public void reset() {
    }
}
