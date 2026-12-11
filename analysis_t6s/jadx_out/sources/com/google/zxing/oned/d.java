package com.google.zxing.oned;

import com.aliyun.alink.linksdk.tmp.utils.ErrorCode;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.realsil.sdk.dfu.DfuException;
import java.util.Arrays;
import java.util.Map;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends h {
    public static final char[] c = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".toCharArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f22173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f22174e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringBuilder f22175a = new StringBuilder(20);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f22176b = new int[6];

    static {
        int[] iArr = {DfuException.ERROR_REQUEST_MTU_NO_CALLBACK, 328, 324, 322, 296, 292, 290, 336, DfuException.ERROR_USER_NOT_ACTIVE_IMAGE_ERROR, DfuException.ERROR_WRITE_CHARAC_NOTIFY_ERROR, HttpStatusCodesKt.HTTP_FAILED_DEPENDENCY, HttpStatusCodesKt.HTTP_METHOD_FAILURE, 418, 404, 402, 394, 360, 356, 354, HttpStatusCodesKt.HTTP_PERM_REDIRECT, 282, 344, 332, 326, 300, 278, 436, 434, HttpStatusCodesKt.HTTP_PRECONDITION_REQUIRED, HttpStatusCodesKt.HTTP_UNPROCESSABLE_ENTITY, HttpStatusCodesKt.HTTP_NOT_ACCEPTABLE, 410, 364, 358, 310, 314, 302, 468, 466, 458, 366, 374, 430, 294, 474, 470, ErrorCode.ERROR_CODE_ONLINEFAIL, 350};
        f22173d = iArr;
        f22174e = iArr[47];
    }

    public static void g(int i3, int i10, CharSequence charSequence) throws ChecksumException {
        int iIndexOf = 0;
        int i11 = 1;
        for (int i12 = i3 - 1; i12 >= 0; i12--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(charSequence.charAt(i12)) * i11;
            i11++;
            if (i11 > i10) {
                i11 = 1;
            }
        }
        if (charSequence.charAt(i3) != c[iIndexOf % 47]) {
            throw ChecksumException.getChecksumInstance();
        }
    }

    public static int h(int[] iArr) {
        int i3 = 0;
        for (int i10 : iArr) {
            i3 += i10;
        }
        int length = iArr.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            int iRound = Math.round((iArr[i12] * 9.0f) / i3);
            if (iRound < 1 || iRound > 4) {
                return -1;
            }
            if ((i12 & 1) == 0) {
                for (int i13 = 0; i13 < iRound; i13++) {
                    i11 = (i11 << 1) | 1;
                }
            } else {
                i11 <<= iRound;
            }
        }
        return i11;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:42:0x00d1  */
    @Override // com.google.zxing.oned.h
    public final com.google.zxing.f b(int i3, p208q5.a aVar, Map map) throws NotFoundException, ChecksumException, FormatException {
        int i10;
        char c10;
        int i11 = aVar.f37400b;
        int iC = aVar.c(0);
        int[] iArr = this.f22176b;
        Arrays.fill(iArr, 0);
        int length = iArr.length;
        boolean z10 = false;
        int i12 = 0;
        int i13 = iC;
        while (iC < i11) {
            if (aVar.b(iC) != z10) {
                iArr[i12] = iArr[i12] + 1;
            } else {
                if (i12 != length - 1) {
                    i12++;
                } else if (h(iArr) == f22174e) {
                    int[] iArr2 = {i13, iC};
                    int iC2 = aVar.c(iArr2[1]);
                    Arrays.fill(iArr, 0);
                    StringBuilder sb2 = this.f22175a;
                    sb2.setLength(0);
                    while (true) {
                        h.e(iC2, aVar, iArr);
                        int iH = h(iArr);
                        if (iH < 0) {
                            throw NotFoundException.getNotFoundInstance();
                        }
                        int i14 = 0;
                        while (true) {
                            int[] iArr3 = f22173d;
                            if (i14 >= iArr3.length) {
                                throw NotFoundException.getNotFoundInstance();
                            }
                            if (iArr3[i14] == iH) {
                                break;
                            }
                            i14++;
                        }
                        char c11 = c[i14];
                        sb2.append(c11);
                        int i15 = iC2;
                        for (int i16 : iArr) {
                            i15 += i16;
                        }
                        int iC3 = aVar.c(i15);
                        if (c11 == '*') {
                            sb2.deleteCharAt(sb2.length() - 1);
                            int i17 = 0;
                            for (int i18 : iArr) {
                                i17 += i18;
                            }
                            if (iC3 == i11 || !aVar.b(iC3)) {
                                throw NotFoundException.getNotFoundInstance();
                            }
                            if (sb2.length() < 2) {
                                throw NotFoundException.getNotFoundInstance();
                            }
                            int length2 = sb2.length();
                            g(length2 - 2, 20, sb2);
                            g(length2 - 1, 15, sb2);
                            sb2.setLength(sb2.length() - 2);
                            int length3 = sb2.length();
                            StringBuilder sb3 = new StringBuilder(length3);
                            int i19 = 0;
                            while (i19 < length3) {
                                char cCharAt = sb2.charAt(i19);
                                if (cCharAt >= 'a' && cCharAt <= 'd') {
                                    if (i19 >= length3 - 1) {
                                        throw FormatException.getFormatInstance();
                                    }
                                    i19++;
                                    char cCharAt2 = sb2.charAt(i19);
                                    switch (cCharAt) {
                                        case 'a':
                                            if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                                                throw FormatException.getFormatInstance();
                                            }
                                            i10 = cCharAt2 - '@';
                                            c10 = (char) i10;
                                            sb3.append(c10);
                                            break;
                                            break;
                                        case 'b':
                                            if (cCharAt2 >= 'A' && cCharAt2 <= 'E') {
                                                i10 = cCharAt2 - '&';
                                            } else if (cCharAt2 >= 'F' && cCharAt2 <= 'J') {
                                                i10 = cCharAt2 - 11;
                                            } else if (cCharAt2 < 'K' || cCharAt2 > 'O') {
                                                if (cCharAt2 >= 'P' && cCharAt2 <= 'T') {
                                                    i10 = cCharAt2 + '+';
                                                } else if (cCharAt2 == 'U') {
                                                    c10 = 0;
                                                } else if (cCharAt2 == 'V') {
                                                    c10 = '@';
                                                } else if (cCharAt2 == 'W') {
                                                    c10 = '`';
                                                } else {
                                                    if (cCharAt2 < 'X' || cCharAt2 > 'Z') {
                                                        throw FormatException.getFormatInstance();
                                                    }
                                                    c10 = 127;
                                                }
                                                sb3.append(c10);
                                            } else {
                                                i10 = cCharAt2 + 16;
                                            }
                                            c10 = (char) i10;
                                            sb3.append(c10);
                                            break;
                                        case 'c':
                                            if (cCharAt2 >= 'A' && cCharAt2 <= 'O') {
                                                i10 = cCharAt2 - ' ';
                                                c10 = (char) i10;
                                            } else {
                                                if (cCharAt2 != 'Z') {
                                                    throw FormatException.getFormatInstance();
                                                }
                                                c10 = ':';
                                            }
                                            sb3.append(c10);
                                            break;
                                        case 'd':
                                            if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                                                throw FormatException.getFormatInstance();
                                            }
                                            i10 = cCharAt2 + ' ';
                                            c10 = (char) i10;
                                            sb3.append(c10);
                                            break;
                                            break;
                                        default:
                                            c10 = 0;
                                            sb3.append(c10);
                                            break;
                                    }
                                } else {
                                    sb3.append(cCharAt);
                                }
                                i19++;
                            }
                            float f10 = i3;
                            com.google.zxing.f fVar = new com.google.zxing.f(sb3.toString(), null, new com.google.zxing.g[]{new com.google.zxing.g((iArr2[1] + iArr2[0]) / 2.0f, f10), new com.google.zxing.g((i17 / 2.0f) + iC2, f10)}, BarcodeFormat.CODE_93);
                            fVar.b(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]G0");
                            return fVar;
                        }
                        iC2 = iC3;
                    }
                } else {
                    i13 += iArr[0] + iArr[1];
                    int i20 = i12 - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i20);
                    iArr[i20] = 0;
                    iArr[i12] = 0;
                    i12--;
                }
                iArr[i12] = 1;
                z10 = !z10;
            }
            iC++;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
