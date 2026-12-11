package com.google.zxing.oned;

import com.alibaba.fastjson.asm.Opcodes;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.jieli.bluetooth_connect.constant.GattError;
import com.realsil.sdk.dfu.DfuException;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f22170d = {52, DfuException.ERROR_DFU_B2B_DISCONNECTED, 97, 352, 49, 304, 112, 37, 292, 100, 265, 73, 328, 25, DfuException.ERROR_ENTER_OTA_MODE_FAILED, 88, 13, DfuException.ERROR_SEND_COMMAND_REACH_MAX_RETRY_TIMES, 76, 28, 259, 67, 322, 19, DfuException.ERROR_USER_NOT_ACTIVE_IMAGE_ERROR, 82, 7, 262, 70, 22, 385, 193, 448, 145, 400, 208, GattError.GATT_ERROR, 388, 196, 168, 162, 138, 42};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f22171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StringBuilder f22172b = new StringBuilder(20);
    public final int[] c = new int[9];

    public c(boolean z10) {
        this.f22171a = z10;
    }

    public static int g(int[] iArr) {
        int length = iArr.length;
        int i3 = 0;
        while (true) {
            int i10 = Integer.MAX_VALUE;
            for (int i11 : iArr) {
                if (i11 < i10 && i11 > i3) {
                    i10 = i11;
                }
            }
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < length; i15++) {
                int i16 = iArr[i15];
                if (i16 > i10) {
                    i13 |= 1 << ((length - 1) - i15);
                    i12++;
                    i14 += i16;
                }
            }
            if (i12 == 3) {
                for (int i17 = 0; i17 < length && i12 > 0; i17++) {
                    int i18 = iArr[i17];
                    if (i18 > i10) {
                        i12--;
                        if (i18 * 2 >= i14) {
                            return -1;
                        }
                    }
                }
                return i13;
            }
            if (i12 <= 3) {
                return -1;
            }
            i3 = i10;
        }
    }

    @Override // com.google.zxing.oned.h
    public final com.google.zxing.f b(int i3, p208q5.a aVar, Map map) throws NotFoundException, ChecksumException {
        int i10;
        char c;
        char cCharAt;
        int[] iArr = this.c;
        Arrays.fill(iArr, 0);
        StringBuilder sb2 = this.f22172b;
        sb2.setLength(0);
        int i11 = aVar.f37400b;
        int iC = aVar.c(0);
        int length = iArr.length;
        boolean z10 = false;
        int i12 = 0;
        int i13 = iC;
        while (iC < i11) {
            char c10 = 1;
            if (aVar.b(iC) != z10) {
                iArr[i12] = iArr[i12] + 1;
            } else {
                if (i12 == length - 1) {
                    int iG = g(iArr);
                    int i14 = Opcodes.LCMP;
                    if (iG == 148 && aVar.e(Math.max(0, i13 - ((iC - i13) / 2)), i13)) {
                        int[] iArr2 = {i13, iC};
                        int iC2 = aVar.c(iArr2[1]);
                        while (true) {
                            h.e(iC2, aVar, iArr);
                            int iG2 = g(iArr);
                            if (iG2 < 0) {
                                throw NotFoundException.getNotFoundInstance();
                            }
                            int i15 = 0;
                            while (true) {
                                if (i15 >= 43) {
                                    c = c10;
                                    if (iG2 != i14) {
                                        throw NotFoundException.getNotFoundInstance();
                                    }
                                    cCharAt = '*';
                                    break;
                                }
                                c = c10;
                                if (f22170d[i15] == iG2) {
                                    cCharAt = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i15);
                                    break;
                                }
                                i15++;
                                c10 = c;
                            }
                            sb2.append(cCharAt);
                            int i16 = iC2;
                            for (int i17 : iArr) {
                                i16 += i17;
                            }
                            int iC3 = aVar.c(i16);
                            if (cCharAt == '*') {
                                sb2.setLength(sb2.length() - 1);
                                int i18 = 0;
                                for (int i19 : iArr) {
                                    i18 += i19;
                                }
                                int i20 = (iC3 - iC2) - i18;
                                if (iC3 != i11 && i20 * 2 < i18) {
                                    throw NotFoundException.getNotFoundInstance();
                                }
                                if (this.f22171a) {
                                    int length2 = sb2.length() - 1;
                                    int iIndexOf = 0;
                                    for (int i21 = 0; i21 < length2; i21++) {
                                        iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(sb2.charAt(i21));
                                    }
                                    if (sb2.charAt(length2) != "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(iIndexOf % 43)) {
                                        throw ChecksumException.getChecksumInstance();
                                    }
                                    sb2.setLength(length2);
                                }
                                if (sb2.length() == 0) {
                                    throw NotFoundException.getNotFoundInstance();
                                }
                                float f10 = i3;
                                com.google.zxing.f fVar = new com.google.zxing.f(sb2.toString(), null, new com.google.zxing.g[]{new com.google.zxing.g((iArr2[c] + iArr2[0]) / 2.0f, f10), new com.google.zxing.g((i18 / 2.0f) + iC2, f10)}, BarcodeFormat.CODE_39);
                                fVar.b(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]A0");
                                return fVar;
                            }
                            c10 = c;
                            iC2 = iC3;
                            i14 = Opcodes.LCMP;
                        }
                    } else {
                        i10 = 1;
                        i13 += iArr[0] + iArr[1];
                        int i22 = i12 - 1;
                        System.arraycopy(iArr, 2, iArr, 0, i22);
                        iArr[i22] = 0;
                        iArr[i12] = 0;
                        i12--;
                    }
                } else {
                    i10 = 1;
                    i12++;
                }
                iArr[i12] = i10;
                z10 = !z10;
            }
            iC++;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
