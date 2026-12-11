package Qd;

import com.realsil.sdk.bbpro.core.protocol.EventContract;
import io.netty.handler.codec.http2.Http2CodecUtil;

/* JADX INFO: loaded from: classes5.dex */
public final class s implements Cloneable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final short[] f4359b = {0, 1, 4, 5, 16, 17, 20, 21, 64, 65, 68, 69, 80, 81, 84, 85, Http2CodecUtil.MAX_WEIGHT, 257, EventContract.EVENT_LE_ADDR, 261, 272, 273, 276, 277, 320, 321, 324, 325, 336, 337, 340, 341, 1024, 1025, 1028, 1029, 1040, 1041, 1044, 1045, 1088, 1089, 1092, 1093, 1104, 1105, 1108, 1109, 1280, 1281, 1284, 1285, 1296, 1297, 1300, 1301, 1344, 1345, 1348, 1349, 1360, 1361, 1364, 1365, 4096, 4097, 4100, 4101, 4112, 4113, 4116, 4117, 4160, 4161, 4164, 4165, 4176, 4177, 4180, 4181, 4352, 4353, 4356, 4357, 4368, 4369, 4372, 4373, 4416, 4417, 4420, 4421, 4432, 4433, 4436, 4437, 5120, 5121, 5124, 5125, 5136, 5137, 5140, 5141, 5184, 5185, 5188, 5189, 5200, 5201, 5204, 5205, 5376, 5377, 5380, 5381, 5392, 5393, 5396, 5397, 5440, 5441, 5444, 5445, 5456, 5457, 5460, 5461, 16384, 16385, 16388, 16389, 16400, 16401, 16404, 16405, 16448, 16449, 16452, 16453, 16464, 16465, 16468, 16469, 16640, 16641, 16644, 16645, 16656, 16657, 16660, 16661, 16704, 16705, 16708, 16709, 16720, 16721, 16724, 16725, 17408, 17409, 17412, 17413, 17424, 17425, 17428, 17429, 17472, 17473, 17476, 17477, 17488, 17489, 17492, 17493, 17664, 17665, 17668, 17669, 17680, 17681, 17684, 17685, 17728, 17729, 17732, 17733, 17744, 17745, 17748, 17749, 20480, 20481, 20484, 20485, 20496, 20497, 20500, 20501, 20544, 20545, 20548, 20549, 20560, 20561, 20564, 20565, 20736, 20737, 20740, 20741, 20752, 20753, 20756, 20757, 20800, 20801, 20804, 20805, 20816, 20817, 20820, 20821, 21504, 21505, 21508, 21509, 21520, 21521, 21524, 21525, 21568, 21569, 21572, 21573, 21584, 21585, 21588, 21589, 21760, 21761, 21764, 21765, 21776, 21777, 21780, 21781, 21824, 21825, 21828, 21829, 21840, 21841, 21844, 21845};
    public static final byte[] c = {0, 1, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f4360a;

    public s(int i3) {
        this.f4360a = new long[i3];
    }

    public static void b(int i3, int i10, int i11, long[] jArr, long[] jArr2) {
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = i3 + i12;
            jArr[i13] = jArr[i13] ^ jArr2[i10 + i12];
        }
    }

    public static long e(long[] jArr, int i3, long[] jArr2, int i10, int i11, int i12) {
        int i13 = 64 - i12;
        long j = 0;
        for (int i14 = 0; i14 < i11; i14++) {
            long j2 = jArr2[i10 + i14];
            int i15 = i3 + i14;
            jArr[i15] = (j | (j2 << i12)) ^ jArr[i15];
            j = j2 >>> i13;
        }
        return j;
    }

    public static int f(long j) {
        int i3;
        int i10 = 32;
        int i11 = (int) (j >>> 32);
        if (i11 == 0) {
            i11 = (int) j;
            i10 = 0;
        }
        int i12 = i11 >>> 16;
        byte[] bArr = c;
        if (i12 == 0) {
            int i13 = i11 >>> 8;
            i3 = i13 == 0 ? bArr[i11] : bArr[i13] + 8;
        } else {
            int i14 = i11 >>> 24;
            i3 = i14 == 0 ? bArr[i12] + 16 : bArr[i14] + 24;
        }
        return i10 + i3;
    }

    public static void i(long[] jArr, int i3) {
        int i10 = i3 >>> 6;
        jArr[i10] = (1 << (i3 & 63)) ^ jArr[i10];
    }

    public static void j(int i3, int i10, int i11, long[] jArr, long[] jArr2) {
        int i12 = i11 >>> 6;
        int i13 = i11 & 63;
        int i14 = i10;
        if (i13 == 0) {
            b(i12, i3, i14, jArr, jArr2);
            return;
        }
        int i15 = i12 + 1;
        int i16 = 64 - i13;
        int i17 = 64 - i16;
        long j = 0;
        while (true) {
            i14--;
            if (i14 < 0) {
                jArr[i12] = jArr[i12] ^ j;
                return;
            }
            long j2 = jArr2[i3 + i14];
            int i18 = i15 + i14;
            jArr[i18] = (j | (j2 >>> i16)) ^ jArr[i18];
            j = j2 << i17;
        }
    }

    public static void k(long[] jArr, int i3, long j) {
        int i10 = i3 >>> 6;
        int i11 = i3 & 63;
        if (i11 == 0) {
            jArr[i10] = jArr[i10] ^ j;
            return;
        }
        jArr[i10] = jArr[i10] ^ (j << i11);
        long j2 = j >>> (64 - i11);
        if (j2 != 0) {
            int i12 = i10 + 1;
            jArr[i12] = j2 ^ jArr[i12];
        }
    }

    public static long m(int i3) {
        short[] sArr = f4359b;
        int i10 = sArr[i3 & 255] | (sArr[(i3 >>> 8) & 255] << 16);
        return ((((long) ((sArr[i3 >>> 24] << 16) | sArr[(i3 >>> 16) & 255])) & 4294967295L) << 32) | (4294967295L & ((long) i10));
    }

    public static void p(long j, long[] jArr, int i3, long[] jArr2) {
        int i10 = i3;
        long[] jArr3 = jArr2;
        if ((j & 1) != 0) {
            b(0, 0, i10, jArr3, jArr);
        }
        long j2 = j;
        int i11 = 1;
        while (true) {
            j2 >>>= 1;
            if (j2 == 0) {
                return;
            }
            if ((j2 & 1) != 0) {
                long jE = e(jArr3, 0, jArr, 0, i10, i11);
                if (jE != 0) {
                    jArr2[i3] = jArr2[i3] ^ jE;
                }
            }
            i11++;
            i10 = i3;
            jArr3 = jArr2;
        }
    }

    public static int q(long[] jArr, int i3, int i10, int[] iArr) {
        int i11 = (i10 + 63) >>> 6;
        if (i3 < i11) {
            return i3;
        }
        int i12 = i3 << 6;
        int iMin = Math.min(i12, (i10 << 1) - 1);
        int i13 = i12 - iMin;
        while (i13 >= 64) {
            i3--;
            i13 -= 64;
        }
        int length = iArr.length;
        int i14 = iArr[length - 1];
        int i15 = length > 1 ? iArr[length - 2] : 0;
        int iMax = Math.max(i10, i14 + 64);
        int iMin2 = (Math.min(iMin - iMax, i10 - i15) + i13) >> 6;
        if (iMin2 > 1) {
            int i16 = i3 - iMin2;
            iMin = i16 << 6;
            int i17 = iMin - i10;
            int length2 = iArr.length;
            while (true) {
                length2--;
                if (length2 < 0) {
                    break;
                }
                j(i16, i3 - i16, iArr[length2] + i17, jArr, jArr);
            }
            j(i16, i3 - i16, i17, jArr, jArr);
            while (i3 > i16) {
                i3--;
                jArr[i3] = 0;
            }
        }
        if (iMin > iMax) {
            int i18 = iMax >>> 6;
            while (true) {
                i3--;
                if (i3 <= i18) {
                    break;
                }
                long j = jArr[i3];
                if (j != 0) {
                    jArr[i3] = 0;
                    int i19 = (i3 << 6) - i10;
                    int length3 = iArr.length;
                    while (true) {
                        length3--;
                        if (length3 < 0) {
                            break;
                        }
                        k(jArr, iArr[length3] + i19, j);
                    }
                    k(jArr, i19, j);
                }
            }
            int i20 = iMax & 63;
            long j2 = jArr[i18];
            long j3 = j2 >>> i20;
            if (j3 != 0) {
                jArr[i18] = j2 ^ (j3 << i20);
                int i21 = iMax - i10;
                int length4 = iArr.length;
                while (true) {
                    length4--;
                    if (length4 < 0) {
                        break;
                    }
                    k(jArr, iArr[length4] + i21, j3);
                }
                k(jArr, i21, j3);
            }
        } else {
            iMax = iMin;
        }
        if (iMax > i10) {
            while (true) {
                iMax--;
                if (iMax < i10) {
                    break;
                }
                if (((1 << (iMax & 63)) & jArr[iMax >>> 6]) != 0) {
                    i(jArr, iMax);
                    int i22 = iMax - i10;
                    int length5 = iArr.length;
                    while (true) {
                        length5--;
                        if (length5 < 0) {
                            break;
                        }
                        i(jArr, iArr[length5] + i22);
                    }
                    i(jArr, i22);
                }
            }
        }
        return i11;
    }

    public static void r(long[] jArr, int i3, long[] jArr2, int i10, int i11, int i12) {
        int i13 = 64 - i12;
        long j = 0;
        for (int i14 = 0; i14 < i11; i14++) {
            long j2 = jArr[i3 + i14];
            jArr2[i10 + i14] = j | (j2 << i12);
            j = j2 >>> i13;
        }
    }

    public final void c(s sVar, int i3, int i10) {
        int i11 = (i3 + 63) >>> 6;
        int i12 = i10 >>> 6;
        int i13 = i10 & 63;
        if (i13 == 0) {
            b(i12, 0, i11, this.f4360a, sVar.f4360a);
            return;
        }
        long jE = e(this.f4360a, i12, sVar.f4360a, 0, i11, i13);
        if (jE != 0) {
            long[] jArr = this.f4360a;
            int i14 = i11 + i12;
            jArr[i14] = jE ^ jArr[i14];
        }
    }

    public final Object clone() {
        long[] jArr = this.f4360a;
        return new s(jArr == null ? null : (long[]) jArr.clone());
    }

    public final void d(s sVar) {
        int iL = sVar.l();
        if (iL == 0) {
            return;
        }
        long[] jArr = this.f4360a;
        if (iL > jArr.length) {
            long[] jArr2 = new long[iL];
            System.arraycopy(jArr, 0, jArr2, 0, Math.min(jArr.length, iL));
            this.f4360a = jArr2;
        }
        b(0, 0, iL, this.f4360a, sVar.f4360a);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        int iL = l();
        if (sVar.l() != iL) {
            return false;
        }
        for (int i3 = 0; i3 < iL; i3++) {
            if (this.f4360a[i3] != sVar.f4360a[i3]) {
                return false;
            }
        }
        return true;
    }

    public final int g() {
        int length = this.f4360a.length;
        while (length != 0) {
            length--;
            long j = this.f4360a[length];
            if (j != 0) {
                return f(j) + (length << 6);
            }
        }
        return 0;
    }

    public final int h(int i3) {
        int i10 = (i3 + 62) >>> 6;
        while (i10 != 0) {
            i10--;
            long j = this.f4360a[i10];
            if (j != 0) {
                return f(j) + (i10 << 6);
            }
        }
        return 0;
    }

    public final int hashCode() {
        int iL = l();
        int i3 = 1;
        for (int i10 = 0; i10 < iL; i10++) {
            long j = this.f4360a[i10];
            i3 = (((i3 * 31) ^ ((int) j)) * 31) ^ ((int) (j >>> 32));
        }
        return i3;
    }

    public final int l() {
        long[] jArr = this.f4360a;
        int iMin = Math.min(jArr.length, jArr.length);
        if (iMin >= 1) {
            if (jArr[0] != 0) {
                while (true) {
                    int i3 = iMin - 1;
                    if (jArr[i3] != 0) {
                        return iMin;
                    }
                    iMin = i3;
                }
            } else {
                while (true) {
                    int i10 = iMin - 1;
                    if (jArr[i10] != 0) {
                        return iMin;
                    }
                    if (i10 > 0) {
                        iMin = i10;
                    }
                }
            }
        }
        return 0;
    }

    public final boolean n() {
        long[] jArr = this.f4360a;
        if (jArr[0] != 1) {
            return false;
        }
        for (int i3 = 1; i3 < jArr.length; i3++) {
            if (jArr[i3] != 0) {
                return false;
            }
        }
        return true;
    }

    public final s o(s sVar) {
        int i3;
        int i10;
        s sVar2;
        s sVar3;
        long[] jArr;
        int iG = g();
        if (iG == 0) {
            return this;
        }
        int iG2 = sVar.g();
        if (iG2 == 0) {
            return sVar;
        }
        if (iG > iG2) {
            i10 = iG;
            i3 = iG2;
            sVar3 = this;
            sVar2 = sVar;
        } else {
            i3 = iG;
            i10 = iG2;
            sVar2 = this;
            sVar3 = sVar;
        }
        int i11 = (i3 + 63) >>> 6;
        int i12 = (i10 + 63) >>> 6;
        int i13 = ((i3 + i10) + 62) >>> 6;
        if (i11 == 1) {
            long j = sVar2.f4360a[0];
            if (j == 1) {
                return sVar3;
            }
            long[] jArr2 = new long[i13];
            p(j, sVar3.f4360a, i12, jArr2);
            return new s(jArr2, i13);
        }
        int i14 = (i10 + 70) >>> 6;
        int[] iArr = new int[16];
        int i15 = i14 << 4;
        long[] jArr3 = new long[i15];
        iArr[1] = i14;
        System.arraycopy(sVar3.f4360a, 0, jArr3, i14, i12);
        int i16 = 2;
        int i17 = i14;
        while (i16 < 16) {
            int i18 = i17 + i14;
            iArr[i16] = i18;
            if ((i16 & 1) == 0) {
                r(jArr3, i18 >>> 1, jArr3, i18, i14, 1);
                jArr = jArr3;
            } else {
                jArr = jArr3;
                int i19 = i18 - i14;
                for (int i20 = 0; i20 < i14; i20++) {
                    jArr[i18 + i20] = jArr[i14 + i20] ^ jArr[i19 + i20];
                }
            }
            i16++;
            i17 = i18;
            jArr3 = jArr;
        }
        long[] jArr4 = jArr3;
        long[] jArr5 = new long[i15];
        r(jArr4, 0, jArr5, 0, i15, 4);
        long[] jArr6 = sVar2.f4360a;
        int i21 = i13 << 3;
        long[] jArr7 = new long[i21];
        for (int i22 = 0; i22 < i11; i22++) {
            long j2 = jArr6[i22];
            int i23 = i22;
            while (true) {
                int i24 = iArr[((int) j2) & 15];
                int i25 = iArr[((int) (j2 >>> 4)) & 15];
                for (int i26 = 0; i26 < i14; i26++) {
                    int i27 = i23 + i26;
                    jArr7[i27] = jArr7[i27] ^ (jArr4[i24 + i26] ^ jArr5[i25 + i26]);
                }
                j2 >>>= 8;
                if (j2 == 0) {
                    break;
                }
                i23 += i13;
            }
        }
        while (true) {
            int i28 = i21 - i13;
            if (i28 == 0) {
                return new s(jArr7, i13);
            }
            e(jArr7, i28 - i13, jArr7, i28, i13, 8);
            i21 = i28;
        }
    }

    public final String toString() {
        int iL = l();
        if (iL == 0) {
            return "0";
        }
        int i3 = iL - 1;
        StringBuffer stringBuffer = new StringBuffer(Long.toBinaryString(this.f4360a[i3]));
        while (true) {
            i3--;
            if (i3 < 0) {
                return stringBuffer.toString();
            }
            String binaryString = Long.toBinaryString(this.f4360a[i3]);
            int length = binaryString.length();
            if (length < 64) {
                stringBuffer.append("0000000000000000000000000000000000000000000000000000000000000000".substring(length));
            }
            stringBuffer.append(binaryString);
        }
    }

    public s(long[] jArr) {
        this.f4360a = jArr;
    }

    public s(long[] jArr, int i3) {
        if (i3 == jArr.length) {
            this.f4360a = jArr;
            return;
        }
        long[] jArr2 = new long[i3];
        this.f4360a = jArr2;
        System.arraycopy(jArr, 0, jArr2, 0, i3);
    }
}
