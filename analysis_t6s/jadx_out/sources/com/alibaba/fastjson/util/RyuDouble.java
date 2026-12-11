package com.alibaba.fastjson.util;

import androidx.appcompat.widget.d1;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import java.lang.reflect.Array;
import java.math.BigInteger;
import okhttp3.internal.connection.RealConnection;
import org.apache.commons.codec.language.Soundex;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class RyuDouble {
    private static final int[][] POW5_INV_SPLIT;
    private static final int[][] POW5_SPLIT;

    static {
        Class cls = Integer.TYPE;
        POW5_SPLIT = (int[][]) Array.newInstance((Class<?>) cls, 326, 4);
        POW5_INV_SPLIT = (int[][]) Array.newInstance((Class<?>) cls, 291, 4);
        BigInteger bigInteger = BigInteger.ONE;
        BigInteger bigIntegerSubtract = bigInteger.shiftLeft(31).subtract(bigInteger);
        BigInteger bigIntegerSubtract2 = bigInteger.shiftLeft(31).subtract(bigInteger);
        int i3 = 0;
        while (i3 < 326) {
            BigInteger bigIntegerPow = BigInteger.valueOf(5L).pow(i3);
            int iBitLength = bigIntegerPow.bitLength();
            int i10 = i3 == 0 ? 1 : (int) (((((long) i3) * 23219280) + 9999999) / 10000000);
            if (i10 != iBitLength) {
                throw new IllegalStateException(iBitLength + " != " + i10);
            }
            if (i3 < POW5_SPLIT.length) {
                for (int i11 = 0; i11 < 4; i11++) {
                    POW5_SPLIT[i3][i11] = bigIntegerPow.shiftRight(((3 - i11) * 31) + (iBitLength - 121)).and(bigIntegerSubtract).intValue();
                }
            }
            if (i3 < POW5_INV_SPLIT.length) {
                BigInteger bigInteger2 = BigInteger.ONE;
                BigInteger bigIntegerAdd = bigInteger2.shiftLeft(iBitLength + 121).divide(bigIntegerPow).add(bigInteger2);
                for (int i12 = 0; i12 < 4; i12++) {
                    if (i12 == 0) {
                        POW5_INV_SPLIT[i3][i12] = bigIntegerAdd.shiftRight((3 - i12) * 31).intValue();
                    } else {
                        POW5_INV_SPLIT[i3][i12] = bigIntegerAdd.shiftRight((3 - i12) * 31).and(bigIntegerSubtract2).intValue();
                    }
                }
            }
            i3++;
        }
    }

    public static String toString(double d10) {
        char[] cArr = new char[24];
        return new String(cArr, 0, toString(d10, cArr, 0));
    }

    public static int toString(double d10, char[] cArr, int i3) {
        int i10;
        char c;
        char c10;
        boolean z10;
        long j;
        int i11;
        boolean z11;
        long j2;
        long j3;
        long j9;
        int i12;
        boolean z12;
        boolean z13;
        long j10;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z14;
        int i17;
        int i18;
        int i19;
        int i20;
        if (Double.isNaN(d10)) {
            cArr[i3] = 'N';
            cArr[i3 + 1] = 'a';
            i20 = i3 + 3;
            cArr[i3 + 2] = 'N';
        } else {
            if (d10 == Double.POSITIVE_INFINITY) {
                cArr[i3] = 'I';
                cArr[i3 + 1] = 'n';
                cArr[i3 + 2] = 'f';
                cArr[i3 + 3] = 'i';
                cArr[i3 + 4] = 'n';
                cArr[i3 + 5] = 'i';
                cArr[i3 + 6] = 't';
                cArr[i3 + 7] = 'y';
                return (i3 + 8) - i3;
            }
            if (d10 == Double.NEGATIVE_INFINITY) {
                cArr[i3] = Soundex.SILENT_MARKER;
                cArr[i3 + 1] = 'I';
                cArr[i3 + 2] = 'n';
                cArr[i3 + 3] = 'f';
                cArr[i3 + 4] = 'i';
                cArr[i3 + 5] = 'n';
                cArr[i3 + 6] = 'i';
                cArr[i3 + 7] = 't';
                i20 = i3 + 9;
                cArr[i3 + 8] = 'y';
            } else {
                long jDoubleToLongBits = Double.doubleToLongBits(d10);
                if (jDoubleToLongBits != 0) {
                    if (jDoubleToLongBits == Long.MIN_VALUE) {
                        cArr[i3] = Soundex.SILENT_MARKER;
                        cArr[i3 + 1] = '0';
                        cArr[i3 + 2] = '.';
                        i16 = i3 + 4;
                        cArr[i3 + 3] = '0';
                    } else {
                        int i21 = (int) ((jDoubleToLongBits >>> 52) & 2047);
                        long j11 = jDoubleToLongBits & 4503599627370495L;
                        if (i21 == 0) {
                            i10 = -1074;
                        } else {
                            i10 = i21 - 1075;
                            j11 |= 4503599627370496L;
                        }
                        boolean z15 = jDoubleToLongBits < 0;
                        boolean z16 = (j11 & 1) == 0;
                        long j12 = 4 * j11;
                        long j13 = j12 + 2;
                        int i22 = (j11 != 4503599627370496L || i21 <= 1) ? 1 : 0;
                        long j14 = (j12 - 1) - ((long) i22);
                        int i23 = i10 - 2;
                        int i24 = 3;
                        if (i23 >= 0) {
                            j = 10000000;
                            int iMax = Math.max(0, ((int) ((((long) i23) * 3010299) / 10000000)) - 1);
                            int i25 = (((-i23) + iMax) + ((iMax == 0 ? 1 : (int) (((((long) iMax) * 23219280) + 9999999) / 10000000)) + 121)) - 114;
                            if (i25 >= 0) {
                                int[] iArr = POW5_INV_SPLIT[iMax];
                                long j15 = j12 >>> 31;
                                long j16 = j12 & 2147483647L;
                                int i26 = iArr[0];
                                c = '.';
                                c10 = '0';
                                int i27 = iArr[1];
                                int i28 = iArr[2];
                                z10 = z16;
                                i11 = 10;
                                int i29 = iArr[3];
                                long j17 = ((((((((((((j16 * ((long) i29)) >>> 31) + (((long) i28) * j16)) + (j15 * ((long) i29))) >>> 31) + (((long) i27) * j16)) + (((long) i28) * j15)) >>> 31) + (((long) i26) * j16)) + (((long) i27) * j15)) >>> 21) + ((((long) i26) * j15) << 10)) >>> i25;
                                long j18 = j13 >>> 31;
                                long j19 = j13 & 2147483647L;
                                z11 = z15;
                                long j20 = ((((((((((((j19 * ((long) i29)) >>> 31) + (((long) i28) * j19)) + (j18 * ((long) i29))) >>> 31) + (((long) i27) * j19)) + (((long) i28) * j18)) >>> 31) + (((long) i26) * j19)) + (((long) i27) * j18)) >>> 21) + ((((long) i26) * j18) << 10)) >>> i25;
                                long j21 = j14 >>> 31;
                                long j22 = j14 & 2147483647L;
                                j3 = j20;
                                j9 = ((((((((((((j22 * ((long) i29)) >>> 31) + (((long) i28) * j22)) + (j21 * ((long) i29))) >>> 31) + (((long) i27) * j22)) + (((long) i28) * j21)) >>> 31) + (((long) i26) * j22)) + (((long) i27) * j21)) >>> 21) + ((((long) i26) * j21) << 10)) >>> i25;
                                if (i12 <= 21) {
                                    long j23 = j12 % 5;
                                    if (j23 == 0) {
                                        if (j23 != 0) {
                                            i19 = 0;
                                        } else if (j12 % 25 != 0) {
                                            i19 = 1;
                                        } else if (j12 % 125 != 0) {
                                            i19 = 2;
                                        } else if (j12 % 625 != 0) {
                                            i19 = 3;
                                        } else {
                                            long j24 = j12 / 625;
                                            i19 = 4;
                                            while (j24 > 0 && j24 % 5 == 0) {
                                                j24 /= 5;
                                                i19++;
                                            }
                                        }
                                        z14 = i19 >= i12;
                                        z13 = false;
                                    } else if (z10) {
                                        if (j14 % 5 != 0) {
                                            i18 = 0;
                                        } else if (j14 % 25 != 0) {
                                            i18 = 1;
                                        } else if (j14 % 125 != 0) {
                                            i18 = 2;
                                        } else if (j14 % 625 != 0) {
                                            i18 = 3;
                                        } else {
                                            long j25 = j14 / 625;
                                            i18 = 4;
                                            while (j25 > 0 && j25 % 5 == 0) {
                                                j25 /= 5;
                                                i18++;
                                            }
                                        }
                                        z13 = i18 >= i12;
                                        z14 = false;
                                    } else {
                                        if (j13 % 5 != 0) {
                                            i17 = 0;
                                        } else if (j13 % 25 != 0) {
                                            i17 = 1;
                                        } else if (j13 % 125 != 0) {
                                            i17 = 2;
                                        } else if (j13 % 625 != 0) {
                                            i17 = 3;
                                        } else {
                                            long j26 = j13 / 625;
                                            i17 = 4;
                                            while (j26 > 0 && j26 % 5 == 0) {
                                                j26 /= 5;
                                                i17++;
                                            }
                                        }
                                        if (i17 >= i12) {
                                            j3--;
                                        }
                                    }
                                    i12 = iMax;
                                    z13 = false;
                                } else {
                                    i12 = iMax;
                                    z13 = false;
                                }
                                z12 = z14;
                                j2 = j17;
                            } else {
                                throw new IllegalArgumentException(B.b(i25, ""));
                            }
                        } else {
                            c = '.';
                            c10 = '0';
                            z10 = z16;
                            j = 10000000;
                            i11 = 10;
                            z11 = z15;
                            int i30 = -i23;
                            int iMax2 = Math.max(0, ((int) ((((long) i30) * 6989700) / 10000000)) - 1);
                            int i31 = i30 - iMax2;
                            int i32 = (iMax2 - ((i31 == 0 ? 1 : (int) (((((long) i31) * 23219280) + 9999999) / 10000000)) - 121)) - 114;
                            if (i32 >= 0) {
                                int[] iArr2 = POW5_SPLIT[i31];
                                long j27 = j12 >>> 31;
                                long j28 = j12 & 2147483647L;
                                int i33 = iArr2[0];
                                int i34 = iArr2[1];
                                int i35 = iArr2[2];
                                int i36 = iArr2[3];
                                long j29 = ((((((((((((j28 * ((long) i36)) >>> 31) + (((long) i35) * j28)) + (((long) i36) * j27)) >>> 31) + (((long) i34) * j28)) + (((long) i35) * j27)) >>> 31) + (((long) i33) * j28)) + (((long) i34) * j27)) >>> 21) + ((((long) i33) * j27) << 10)) >>> i32;
                                long j30 = j13 >>> 31;
                                long j31 = j13 & 2147483647L;
                                j2 = j29;
                                j3 = ((((((((((((j31 * ((long) i36)) >>> 31) + (((long) i35) * j31)) + (j30 * ((long) i36))) >>> 31) + (((long) i34) * j31)) + (((long) i35) * j30)) >>> 31) + (((long) i33) * j31)) + (((long) i34) * j30)) >>> 21) + ((((long) i33) * j30) << 10)) >>> i32;
                                long j32 = j14 >>> 31;
                                long j33 = j14 & 2147483647L;
                                j9 = ((((((((((((j33 * ((long) i36)) >>> 31) + (((long) i35) * j33)) + (((long) i36) * j32)) >>> 31) + (((long) i34) * j33)) + (((long) i35) * j32)) >>> 31) + (((long) i33) * j33)) + (((long) i34) * j32)) >>> 21) + ((((long) i33) * j32) << 10)) >>> i32;
                                i12 = iMax2 + i23;
                                z12 = true;
                                if (iMax2 > 1) {
                                    if (iMax2 < 63) {
                                        z12 = (((1 << (iMax2 - 1)) - 1) & j12) == 0;
                                    } else {
                                        i12 = i12;
                                        z12 = false;
                                    }
                                    z13 = false;
                                } else if (z10) {
                                    boolean z17 = i22 == 1;
                                    i12 = i12;
                                    j9 = j9;
                                    z13 = z17;
                                } else {
                                    j3--;
                                }
                                z13 = false;
                            } else {
                                throw new IllegalArgumentException(B.b(i32, ""));
                            }
                        }
                        if (j3 >= 1000000000000000000L) {
                            i24 = 19;
                        } else if (j3 >= 100000000000000000L) {
                            i24 = 18;
                        } else if (j3 >= 10000000000000000L) {
                            i24 = 17;
                        } else if (j3 >= 1000000000000000L) {
                            i24 = 16;
                        } else if (j3 >= 100000000000000L) {
                            i24 = 15;
                        } else if (j3 >= 10000000000000L) {
                            i24 = 14;
                        } else if (j3 >= 1000000000000L) {
                            i24 = 13;
                        } else if (j3 >= 100000000000L) {
                            i24 = 12;
                        } else if (j3 >= RealConnection.IDLE_CONNECTION_HEALTHY_NS) {
                            i24 = 11;
                        } else if (j3 >= 1000000000) {
                            i24 = i11;
                        } else if (j3 >= 100000000) {
                            i24 = 9;
                        } else if (j3 >= j) {
                            i24 = 8;
                        } else if (j3 >= 1000000) {
                            i24 = 7;
                        } else if (j3 >= 100000) {
                            i24 = 6;
                        } else if (j3 >= OkHttpUtils.DEFAULT_MILLISECONDS) {
                            i24 = 5;
                        } else if (j3 >= 1000) {
                            i24 = 4;
                        } else if (j3 < 100) {
                            i24 = j3 >= 10 ? 2 : 1;
                        }
                        int i37 = i12 + i24;
                        int i38 = i37 - 1;
                        boolean z18 = i38 < -3 || i38 >= 7;
                        if (z13 || z12) {
                            int i39 = 0;
                            int i40 = 0;
                            while (true) {
                                long j34 = j3 / 10;
                                long j35 = j9 / 10;
                                if (j34 <= j35 || (j3 < 100 && z18)) {
                                    break;
                                }
                                z13 &= j9 % 10 == 0;
                                z12 &= i39 == 0;
                                i39 = (int) (j2 % 10);
                                j2 /= 10;
                                i40++;
                                j3 = j34;
                                j9 = j35;
                            }
                            if (z13 && z10) {
                                while (j9 % 10 == 0 && (j3 >= 100 || !z18)) {
                                    z12 &= i39 == 0;
                                    i39 = (int) (j2 % 10);
                                    j3 /= 10;
                                    j2 /= 10;
                                    j9 /= 10;
                                    i40++;
                                }
                            }
                            if (z12 && i39 == 5 && j2 % 2 == 0) {
                                i39 = 4;
                            }
                            j10 = j2 + ((long) (((j2 != j9 || (z13 && z10)) && i39 < 5) ? 0 : 1));
                            i13 = i40;
                        } else {
                            i13 = 0;
                            int i41 = 0;
                            while (true) {
                                long j36 = j3 / 10;
                                long j37 = j9 / 10;
                                if (j36 <= j37 || (j3 < 100 && z18)) {
                                    break;
                                }
                                i41 = (int) (j2 % 10);
                                j2 /= 10;
                                i13++;
                                j3 = j36;
                                j9 = j37;
                            }
                            j10 = j2 + ((long) ((j2 == j9 || i41 >= 5) ? 1 : 0));
                        }
                        int i42 = i24 - i13;
                        if (z11) {
                            i14 = i3 + 1;
                            cArr[i3] = Soundex.SILENT_MARKER;
                        } else {
                            i14 = i3;
                        }
                        if (!z18) {
                            if (i38 < 0) {
                                int i43 = i14 + 1;
                                cArr[i14] = c10;
                                int i44 = i14 + 2;
                                cArr[i43] = c;
                                int i45 = -1;
                                while (i45 > i38) {
                                    cArr[i44] = c10;
                                    i45--;
                                    i44++;
                                }
                                i15 = i44;
                                for (int i46 = 0; i46 < i42; i46++) {
                                    cArr[d1.c(i44, i42, i46, 1)] = (char) ((j10 % 10) + 48);
                                    j10 /= 10;
                                    i15++;
                                }
                            } else if (i37 >= i42) {
                                for (int i47 = 0; i47 < i42; i47++) {
                                    cArr[d1.c(i14, i42, i47, 1)] = (char) ((j10 % 10) + 48);
                                    j10 /= 10;
                                }
                                int i48 = i14 + i42;
                                while (i42 < i37) {
                                    cArr[i48] = c10;
                                    i42++;
                                    i48++;
                                }
                                cArr[i48] = c;
                                i15 = i48 + 2;
                                cArr[i48 + 1] = c10;
                            } else {
                                int i49 = i14 + 1;
                                for (int i50 = 0; i50 < i42; i50++) {
                                    if ((i42 - i50) - 1 == i38) {
                                        cArr[d1.c(i49, i42, i50, 1)] = c;
                                        i49--;
                                    }
                                    cArr[d1.c(i49, i42, i50, 1)] = (char) ((j10 % 10) + 48);
                                    j10 /= 10;
                                }
                                i15 = i42 + 1 + i14;
                            }
                            return i15 - i3;
                        }
                        for (int i51 = 0; i51 < i42 - 1; i51++) {
                            int i52 = (int) (j10 % 10);
                            j10 /= 10;
                            cArr[(i14 + i42) - i51] = (char) (i52 + 48);
                        }
                        cArr[i14] = (char) ((j10 % 10) + 48);
                        cArr[i14 + 1] = c;
                        int i53 = i42 + 1 + i14;
                        if (i42 == 1) {
                            cArr[i53] = c10;
                            i53++;
                        }
                        int i54 = i53 + 1;
                        cArr[i53] = 'E';
                        if (i38 < 0) {
                            cArr[i54] = Soundex.SILENT_MARKER;
                            i38 = -i38;
                            i54 = i53 + 2;
                        }
                        if (i38 >= 100) {
                            int i55 = i54 + 1;
                            cArr[i54] = (char) ((i38 / 100) + 48);
                            i38 %= 100;
                            i54 += 2;
                            cArr[i55] = (char) ((i38 / 10) + 48);
                        } else if (i38 >= i11) {
                            cArr[i54] = (char) ((i38 / 10) + 48);
                            i54++;
                        }
                        i16 = i54 + 1;
                        cArr[i54] = (char) ((i38 % 10) + 48);
                    }
                    return i16 - i3;
                }
                cArr[i3] = '0';
                cArr[i3 + 1] = '.';
                i20 = i3 + 3;
                cArr[i3 + 2] = '0';
            }
        }
        return i20 - i3;
    }
}
