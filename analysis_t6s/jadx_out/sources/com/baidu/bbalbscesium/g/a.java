package com.baidu.bbalbscesium.g;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f15890b;
    private boolean c;

    public a(String str, boolean z10, boolean z11) {
        this.f15889a = str;
        this.f15890b = z10;
        this.c = z11;
    }

    private static int a(int i3) {
        if (i3 == 1) {
            return 6;
        }
        if (i3 == 2) {
            return 4;
        }
        if (i3 == 3) {
            return 3;
        }
        if (i3 != 4) {
            return i3 != 5 ? -1 : 0;
        }
        return 1;
    }

    public String a(byte[] bArr) {
        int i3;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i10 = 0; i10 < (bArr.length + 4) / 5; i10++) {
            short[] sArr = new short[5];
            int i11 = 5;
            for (int i12 = 0; i12 < 5; i12++) {
                int i13 = (i10 * 5) + i12;
                if (i13 < bArr.length) {
                    sArr[i12] = (short) (bArr[i13] & 255);
                } else {
                    sArr[i12] = 0;
                    i11--;
                }
            }
            int iA = a(i11);
            short s10 = sArr[0];
            short s11 = sArr[1];
            short s12 = sArr[2];
            short s13 = sArr[3];
            short s14 = sArr[4];
            int[] iArr = {(byte) ((s10 >> 3) & 31), (byte) (((s10 & 7) << 2) | ((s11 >> 6) & 3)), (byte) ((s11 >> 1) & 31), (byte) (((s11 & 1) << 4) | ((s12 >> 4) & 15)), (byte) (((s12 & 15) << 1) | ((s13 >> 7) & 1)), (byte) ((s13 >> 2) & 31), (byte) (((s14 >> 5) & 7) | ((s13 & 3) << 3)), (byte) (s14 & 31)};
            int i14 = 0;
            while (true) {
                i3 = 8 - iA;
                if (i14 >= i3) {
                    break;
                }
                char cCharAt = this.f15889a.charAt(iArr[i14]);
                if (this.c) {
                    cCharAt = Character.toLowerCase(cCharAt);
                }
                byteArrayOutputStream.write(cCharAt);
                i14++;
            }
            if (this.f15890b) {
                while (i3 < 8) {
                    byteArrayOutputStream.write(61);
                    i3++;
                }
            }
        }
        return new String(byteArrayOutputStream.toByteArray());
    }
}
