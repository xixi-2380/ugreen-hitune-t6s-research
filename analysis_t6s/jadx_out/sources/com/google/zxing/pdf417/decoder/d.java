package com.google.zxing.pdf417.decoder;

import com.google.zxing.FormatException;
import java.math.BigInteger;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f22220a = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char[] f22221b = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();
    public static final BigInteger[] c;

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        c = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        bigIntegerArr[1] = bigIntegerValueOf;
        int i3 = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = c;
            if (i3 >= bigIntegerArr2.length) {
                return;
            }
            bigIntegerArr2[i3] = bigIntegerArr2[i3 - 1].multiply(bigIntegerValueOf);
            i3++;
        }
    }

    public static String a(int i3, int[] iArr) throws FormatException {
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        for (int i10 = 0; i10 < i3; i10++) {
            bigIntegerAdd = bigIntegerAdd.add(c[(i3 - i10) - 1].multiply(BigInteger.valueOf(iArr[i10])));
        }
        String string = bigIntegerAdd.toString();
        if (string.charAt(0) == '1') {
            return string.substring(1);
        }
        throw FormatException.getFormatInstance();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x0052 A[FALL_THROUGH, PHI: r3 r4
  0x0052: PHI (r3v10 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode) = 
  (r3v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v2 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v3 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v5 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v12 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
 binds: [B:70:0x00db, B:65:0x00ca, B:67:0x00ce, B:59:0x00b7, B:53:0x00a7, B:56:0x00ad, B:46:0x0093, B:40:0x0081, B:42:0x0085, B:23:0x0050] A[DONT_GENERATE, DONT_INLINE]
  0x0052: PHI (r4v13 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode) = 
  (r4v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v3 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v6 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v9 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
 binds: [B:70:0x00db, B:65:0x00ca, B:67:0x00ce, B:59:0x00b7, B:53:0x00a7, B:56:0x00ad, B:46:0x0093, B:40:0x0081, B:42:0x0085, B:23:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x009a  */
    public static DecodedBitStreamParser$Mode b(int[] iArr, int[] iArr2, int i3, J j, DecodedBitStreamParser$Mode decodedBitStreamParser$Mode) {
        int i10;
        char c10;
        DecodedBitStreamParser$Mode decodedBitStreamParser$Mode2;
        char c11;
        DecodedBitStreamParser$Mode decodedBitStreamParser$Mode3;
        DecodedBitStreamParser$Mode decodedBitStreamParser$Mode4 = decodedBitStreamParser$Mode;
        DecodedBitStreamParser$Mode decodedBitStreamParser$Mode5 = decodedBitStreamParser$Mode4;
        DecodedBitStreamParser$Mode decodedBitStreamParser$Mode6 = decodedBitStreamParser$Mode5;
        int i11 = 0;
        while (i11 < i3) {
            int i12 = iArr[i11];
            int i13 = c.f22219a[decodedBitStreamParser$Mode5.ordinal()];
            char[] cArr = f22220a;
            char c12 = ' ';
            switch (i13) {
                case 1:
                    if (i12 >= 26) {
                        if (i12 != 900) {
                            if (i12 != 913) {
                                switch (i12) {
                                    case 26:
                                        break;
                                    case 27:
                                        decodedBitStreamParser$Mode4 = DecodedBitStreamParser$Mode.LOWER;
                                        break;
                                    case 28:
                                        decodedBitStreamParser$Mode4 = DecodedBitStreamParser$Mode.MIXED;
                                        break;
                                    case 29:
                                        decodedBitStreamParser$Mode6 = decodedBitStreamParser$Mode5;
                                        decodedBitStreamParser$Mode5 = DecodedBitStreamParser$Mode.PUNCT_SHIFT;
                                    default:
                                        c12 = 0;
                                        break;
                                }
                                decodedBitStreamParser$Mode3 = decodedBitStreamParser$Mode6;
                                decodedBitStreamParser$Mode6 = decodedBitStreamParser$Mode5;
                                c11 = c12;
                            } else {
                                j.g((char) iArr2[i11]);
                            }
                            c12 = 0;
                            decodedBitStreamParser$Mode3 = decodedBitStreamParser$Mode6;
                            decodedBitStreamParser$Mode6 = decodedBitStreamParser$Mode5;
                            c11 = c12;
                        } else {
                            decodedBitStreamParser$Mode4 = DecodedBitStreamParser$Mode.ALPHA;
                        }
                        c12 = 0;
                        decodedBitStreamParser$Mode5 = decodedBitStreamParser$Mode4;
                        decodedBitStreamParser$Mode3 = decodedBitStreamParser$Mode6;
                        decodedBitStreamParser$Mode6 = decodedBitStreamParser$Mode5;
                        c11 = c12;
                    } else {
                        i10 = i12 + 65;
                        c10 = (char) i10;
                        DecodedBitStreamParser$Mode decodedBitStreamParser$Mode7 = decodedBitStreamParser$Mode6;
                        decodedBitStreamParser$Mode6 = decodedBitStreamParser$Mode5;
                        c11 = c10;
                        decodedBitStreamParser$Mode3 = decodedBitStreamParser$Mode7;
                    }
                    break;
                case 2:
                    if (i12 >= 26) {
                        if (i12 != 900) {
                            if (i12 != 913) {
                                switch (i12) {
                                    case 27:
                                        decodedBitStreamParser$Mode2 = DecodedBitStreamParser$Mode.ALPHA_SHIFT;
                                        DecodedBitStreamParser$Mode decodedBitStreamParser$Mode8 = decodedBitStreamParser$Mode2;
                                        decodedBitStreamParser$Mode6 = decodedBitStreamParser$Mode5;
                                        decodedBitStreamParser$Mode5 = decodedBitStreamParser$Mode8;
                                        break;
                                    case 28:
                                        decodedBitStreamParser$Mode4 = DecodedBitStreamParser$Mode.MIXED;
                                        break;
                                    case 29:
                                        decodedBitStreamParser$Mode2 = DecodedBitStreamParser$Mode.PUNCT_SHIFT;
                                        DecodedBitStreamParser$Mode decodedBitStreamParser$Mode9 = decodedBitStreamParser$Mode2;
                                        decodedBitStreamParser$Mode6 = decodedBitStreamParser$Mode5;
                                        decodedBitStreamParser$Mode5 = decodedBitStreamParser$Mode9;
                                        break;
                                }
                                decodedBitStreamParser$Mode3 = decodedBitStreamParser$Mode6;
                                decodedBitStreamParser$Mode6 = decodedBitStreamParser$Mode5;
                                c11 = c12;
                            } else {
                                j.g((char) iArr2[i11]);
                            }
                            c12 = 0;
                            decodedBitStreamParser$Mode3 = decodedBitStreamParser$Mode6;
                            decodedBitStreamParser$Mode6 = decodedBitStreamParser$Mode5;
                            c11 = c12;
                        } else {
                            decodedBitStreamParser$Mode4 = DecodedBitStreamParser$Mode.ALPHA;
                        }
                        c12 = 0;
                        decodedBitStreamParser$Mode5 = decodedBitStreamParser$Mode4;
                        decodedBitStreamParser$Mode3 = decodedBitStreamParser$Mode6;
                        decodedBitStreamParser$Mode6 = decodedBitStreamParser$Mode5;
                        c11 = c12;
                    } else {
                        i10 = i12 + 97;
                        c10 = (char) i10;
                        DecodedBitStreamParser$Mode decodedBitStreamParser$Mode10 = decodedBitStreamParser$Mode6;
                        decodedBitStreamParser$Mode6 = decodedBitStreamParser$Mode5;
                        c11 = c10;
                        decodedBitStreamParser$Mode3 = decodedBitStreamParser$Mode10;
                    }
                    break;
                case 3:
                    if (i12 >= 25) {
                        if (i12 == 900) {
                            decodedBitStreamParser$Mode4 = DecodedBitStreamParser$Mode.ALPHA;
                            c12 = 0;
                            decodedBitStreamParser$Mode5 = decodedBitStreamParser$Mode4;
                        } else {
                            if (i12 != 913) {
                                switch (i12) {
                                    case 25:
                                        decodedBitStreamParser$Mode4 = DecodedBitStreamParser$Mode.PUNCT;
                                        c12 = 0;
                                        decodedBitStreamParser$Mode5 = decodedBitStreamParser$Mode4;
                                        break;
                                    case 26:
                                        break;
                                    case 27:
                                        decodedBitStreamParser$Mode4 = DecodedBitStreamParser$Mode.LOWER;
                                        c12 = 0;
                                        decodedBitStreamParser$Mode5 = decodedBitStreamParser$Mode4;
                                        break;
                                    case 28:
                                        decodedBitStreamParser$Mode4 = DecodedBitStreamParser$Mode.ALPHA;
                                        c12 = 0;
                                        decodedBitStreamParser$Mode5 = decodedBitStreamParser$Mode4;
                                        break;
                                    case 29:
                                        decodedBitStreamParser$Mode6 = decodedBitStreamParser$Mode5;
                                        decodedBitStreamParser$Mode5 = DecodedBitStreamParser$Mode.PUNCT_SHIFT;
                                    default:
                                        c12 = 0;
                                        break;
                                }
                            } else {
                                j.g((char) iArr2[i11]);
                            }
                            c12 = 0;
                        }
                        decodedBitStreamParser$Mode3 = decodedBitStreamParser$Mode6;
                        decodedBitStreamParser$Mode6 = decodedBitStreamParser$Mode5;
                        c11 = c12;
                    } else {
                        c10 = f22221b[i12];
                        DecodedBitStreamParser$Mode decodedBitStreamParser$Mode11 = decodedBitStreamParser$Mode6;
                        decodedBitStreamParser$Mode6 = decodedBitStreamParser$Mode5;
                        c11 = c10;
                        decodedBitStreamParser$Mode3 = decodedBitStreamParser$Mode11;
                    }
                    break;
                case 4:
                    if (i12 >= 29) {
                        if (i12 == 29 || i12 == 900) {
                            decodedBitStreamParser$Mode4 = DecodedBitStreamParser$Mode.ALPHA;
                            decodedBitStreamParser$Mode5 = decodedBitStreamParser$Mode4;
                        } else if (i12 == 913) {
                            j.g((char) iArr2[i11]);
                        }
                        decodedBitStreamParser$Mode3 = decodedBitStreamParser$Mode6;
                        decodedBitStreamParser$Mode6 = decodedBitStreamParser$Mode5;
                        c11 = 0;
                    } else {
                        c10 = cArr[i12];
                        DecodedBitStreamParser$Mode decodedBitStreamParser$Mode12 = decodedBitStreamParser$Mode6;
                        decodedBitStreamParser$Mode6 = decodedBitStreamParser$Mode5;
                        c11 = c10;
                        decodedBitStreamParser$Mode3 = decodedBitStreamParser$Mode12;
                    }
                    break;
                case 5:
                    if (i12 >= 26) {
                        if (i12 != 26) {
                            if (i12 == 900) {
                                decodedBitStreamParser$Mode5 = DecodedBitStreamParser$Mode.ALPHA;
                                c12 = 0;
                                decodedBitStreamParser$Mode3 = decodedBitStreamParser$Mode6;
                                decodedBitStreamParser$Mode6 = decodedBitStreamParser$Mode5;
                                c11 = c12;
                            } else {
                                c12 = 0;
                            }
                        }
                        decodedBitStreamParser$Mode5 = decodedBitStreamParser$Mode6;
                        decodedBitStreamParser$Mode3 = decodedBitStreamParser$Mode6;
                        decodedBitStreamParser$Mode6 = decodedBitStreamParser$Mode5;
                        c11 = c12;
                    } else {
                        c11 = (char) (i12 + 65);
                        decodedBitStreamParser$Mode3 = decodedBitStreamParser$Mode6;
                    }
                    break;
                case 6:
                    if (i12 < 29) {
                        c11 = cArr[i12];
                    } else if (i12 == 29 || i12 == 900) {
                        decodedBitStreamParser$Mode5 = DecodedBitStreamParser$Mode.ALPHA;
                        decodedBitStreamParser$Mode3 = decodedBitStreamParser$Mode6;
                        decodedBitStreamParser$Mode6 = decodedBitStreamParser$Mode5;
                        c11 = 0;
                    } else {
                        if (i12 == 913) {
                            j.g((char) iArr2[i11]);
                        }
                        c11 = 0;
                    }
                    decodedBitStreamParser$Mode3 = decodedBitStreamParser$Mode6;
                    break;
                default:
                    decodedBitStreamParser$Mode3 = decodedBitStreamParser$Mode6;
                    decodedBitStreamParser$Mode6 = decodedBitStreamParser$Mode5;
                    c11 = 0;
                    break;
            }
            if (c11 != 0) {
                j.g(c11);
            }
            i11++;
            decodedBitStreamParser$Mode5 = decodedBitStreamParser$Mode6;
            decodedBitStreamParser$Mode6 = decodedBitStreamParser$Mode3;
        }
        return decodedBitStreamParser$Mode4;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x003e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0007 A[SYNTHETIC] */
    public static int c(int[] iArr, int i3, J j) throws FormatException {
        int[] iArr2 = new int[15];
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            int i11 = iArr[0];
            if (i3 < i11 && !z10) {
                int i12 = i3 + 1;
                int i13 = iArr[i3];
                if (i12 == i11) {
                    z10 = true;
                }
                if (i13 < 900) {
                    iArr2[i10] = i13;
                    i10++;
                } else {
                    if (i13 != 900 && i13 != 901 && i13 != 927 && i13 != 928) {
                        switch (i13) {
                            case 922:
                            case 923:
                            case 924:
                                z10 = true;
                                break;
                        }
                    } else {
                        z10 = true;
                    }
                    if (i10 % 15 != 0 || i13 == 902 || z10) {
                        if (i10 > 0) {
                            ((StringBuilder) j.f30880b).append(a(i10, iArr2));
                            i10 = 0;
                        }
                    }
                }
                i3 = i12;
                if (i10 % 15 != 0) {
                }
                if (i10 > 0) {
                    ((StringBuilder) j.f30880b).append(a(i10, iArr2));
                    i10 = 0;
                }
            }
        }
        return i3;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x0036. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x0039. Please report as an issue. */
    public static int d(int[] iArr, int i3, J j) throws FormatException {
        int i10 = (iArr[0] - i3) * 2;
        int[] iArr2 = new int[i10];
        int[] iArr3 = new int[i10];
        DecodedBitStreamParser$Mode decodedBitStreamParser$Mode = DecodedBitStreamParser$Mode.ALPHA;
        boolean z10 = false;
        int i11 = 0;
        while (i3 < iArr[0] && !z10) {
            int i12 = i3 + 1;
            int i13 = iArr[i3];
            if (i13 < 900) {
                iArr2[i11] = i13 / 30;
                iArr2[i11 + 1] = i13 % 30;
                i11 += 2;
            } else if (i13 == 913) {
                iArr2[i11] = 913;
                i3 += 2;
                iArr3[i11] = iArr[i12];
                i11++;
            } else if (i13 != 927) {
                if (i13 != 928) {
                    switch (i13) {
                        case EDITION_LEGACY_VALUE:
                            iArr2[i11] = 900;
                            i11++;
                            break;
                        case 901:
                        case 902:
                            break;
                        default:
                            switch (i13) {
                                case 922:
                                case 923:
                                case 924:
                                    break;
                                default:
                                    break;
                            }
                            break;
                    }
                }
                z10 = true;
            } else {
                DecodedBitStreamParser$Mode decodedBitStreamParser$ModeB = b(iArr2, iArr3, i11, j, decodedBitStreamParser$Mode);
                i3 += 2;
                j.h(iArr[i12]);
                int i14 = iArr[0];
                if (i3 > i14) {
                    throw FormatException.getFormatInstance();
                }
                int i15 = (i14 - i3) * 2;
                decodedBitStreamParser$Mode = decodedBitStreamParser$ModeB;
                iArr3 = new int[i15];
                iArr2 = new int[i15];
                i11 = 0;
            }
            i3 = i12;
        }
        b(iArr2, iArr3, i11, j, decodedBitStreamParser$Mode);
        return i3;
    }
}
