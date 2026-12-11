package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.EnumMap;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i {
    public static final int[] c = {24, 20, 18, 17, 12, 6, 3, 10, 9, 5};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f22187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StringBuilder f22188b;

    public i(int i3) {
        switch (i3) {
            case 1:
                this.f22187a = new int[4];
                this.f22188b = new StringBuilder();
                break;
            default:
                this.f22187a = new int[4];
                this.f22188b = new StringBuilder();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0094  */
    /* JADX WARN: Code duplicated, block: B:67:0x0119  */
    public com.google.zxing.f a(int i3, p208q5.a aVar, int[] iArr) throws NotFoundException {
        String str;
        String str2;
        EnumMap enumMap;
        StringBuilder sb2 = this.f22188b;
        sb2.setLength(0);
        int[] iArr2 = this.f22187a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        byte b10 = 2;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int i10 = aVar.f37400b;
        int iD = iArr[1];
        int i11 = 0;
        for (int i12 = 0; i12 < 5 && iD < i10; i12++) {
            int iH = k.h(aVar, iArr2, iD, k.f22194g);
            sb2.append((char) ((iH % 10) + 48));
            for (int i13 : iArr2) {
                iD += i13;
            }
            if (iH >= 10) {
                i11 |= 1 << (4 - i12);
            }
            if (i12 != 4) {
                iD = aVar.d(aVar.c(iD));
            }
        }
        if (sb2.length() != 5) {
            throw NotFoundException.getNotFoundInstance();
        }
        for (int i14 = 0; i14 < 10; i14++) {
            if (i11 == c[i14]) {
                String string = sb2.toString();
                int length = string.length();
                int iCharAt = 0;
                for (int i15 = length - 2; i15 >= 0; i15 -= 2) {
                    iCharAt += string.charAt(i15) - '0';
                }
                int iCharAt2 = iCharAt * 3;
                for (int i16 = length - 1; i16 >= 0; i16 -= 2) {
                    iCharAt2 += string.charAt(i16) - '0';
                }
                if ((iCharAt2 * 3) % 10 != i14) {
                    throw NotFoundException.getNotFoundInstance();
                }
                String string2 = sb2.toString();
                if (string2.length() == 5) {
                    char cCharAt = string2.charAt(0);
                    if (cCharAt == '0') {
                        str = "£";
                    } else if (cCharAt != '5') {
                        str = "";
                        if (cCharAt == '9') {
                            switch (string2.hashCode()) {
                                case 54118329:
                                    b10 = string2.equals("90000") ? (byte) 0 : (byte) -1;
                                    break;
                                case 54395376:
                                    b10 = string2.equals("99990") ? (byte) 1 : (byte) -1;
                                    break;
                                case 54395377:
                                    if (!string2.equals("99991")) {
                                        b10 = -1;
                                    }
                                    break;
                                default:
                                    b10 = -1;
                                    break;
                            }
                            switch (b10) {
                                case 0:
                                    str2 = null;
                                    break;
                                case 1:
                                    str2 = "Used";
                                    break;
                                case 2:
                                    str2 = "0.00";
                                    break;
                            }
                        }
                        if (str2 == null) {
                            enumMap = null;
                        } else {
                            enumMap = new EnumMap(ResultMetadataType.class);
                            enumMap.put(ResultMetadataType.SUGGESTED_PRICE, str2);
                        }
                    } else {
                        str = "$";
                    }
                    int i17 = Integer.parseInt(string2.substring(1));
                    String strValueOf = String.valueOf(i17 / 100);
                    int i18 = i17 % 100;
                    str2 = str + strValueOf + '.' + (i18 < 10 ? B.b(i18, "0") : String.valueOf(i18));
                    if (str2 == null) {
                        enumMap = null;
                    } else {
                        enumMap = new EnumMap(ResultMetadataType.class);
                        enumMap.put(ResultMetadataType.SUGGESTED_PRICE, str2);
                    }
                } else {
                    enumMap = null;
                }
                float f10 = i3;
                com.google.zxing.f fVar = new com.google.zxing.f(string2, null, new com.google.zxing.g[]{new com.google.zxing.g((iArr[0] + iArr[1]) / 2.0f, f10), new com.google.zxing.g(iD, f10)}, BarcodeFormat.UPC_EAN_EXTENSION);
                if (enumMap != null) {
                    fVar.a(enumMap);
                }
                return fVar;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
