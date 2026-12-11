package io.netty.util.internal;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class ConstantTimeUtils {
    private ConstantTimeUtils() {
    }

    public static int equalsConstantTime(int i3, int i10) {
        int i11 = (i3 ^ i10) ^ (-1);
        int i12 = i11 & (i11 >> 16);
        int i13 = i12 & (i12 >> 8);
        int i14 = i13 & (i13 >> 4);
        int i15 = i14 & (i14 >> 2);
        return i15 & (i15 >> 1) & 1;
    }

    public static int equalsConstantTime(long j, long j2) {
        long j3 = (j ^ j2) ^ (-1);
        long j9 = j3 & (j3 >> 32);
        long j10 = j9 & (j9 >> 16);
        long j11 = j10 & (j10 >> 8);
        long j12 = j11 & (j11 >> 4);
        long j13 = j12 & (j12 >> 2);
        return (int) (j13 & (j13 >> 1) & 1);
    }

    public static int equalsConstantTime(byte[] bArr, int i3, byte[] bArr2, int i10, int i11) {
        int i12 = i11 + i3;
        int i13 = 0;
        while (i3 < i12) {
            i13 |= bArr[i3] ^ bArr2[i10];
            i3++;
            i10++;
        }
        return equalsConstantTime(i13, 0);
    }

    public static int equalsConstantTime(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence.length() != charSequence2.length()) {
            return 0;
        }
        int iCharAt = 0;
        for (int i3 = 0; i3 < charSequence.length(); i3++) {
            iCharAt |= charSequence.charAt(i3) ^ charSequence2.charAt(i3);
        }
        return equalsConstantTime(iCharAt, 0);
    }
}
