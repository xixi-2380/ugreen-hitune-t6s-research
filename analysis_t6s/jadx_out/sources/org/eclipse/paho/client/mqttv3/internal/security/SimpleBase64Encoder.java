package org.eclipse.paho.client.mqttv3.internal.security;

import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class SimpleBase64Encoder {
    private static final String PWDCHARS_STRING = "./0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private static final char[] PWDCHARS_ARRAY = PWDCHARS_STRING.toCharArray();

    public static byte[] decode(String str) {
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        byte[] bArr = new byte[(length * 3) / 4];
        int i3 = 0;
        int i10 = 0;
        while (true) {
            if (length < 4) {
                break;
            }
            long jFrom64 = from64(bytes, i3, 4);
            length -= 4;
            i3 += 4;
            for (int i11 = 2; i11 >= 0; i11--) {
                bArr[i10 + i11] = (byte) (jFrom64 & 255);
                jFrom64 >>= 8;
            }
            i10 += 3;
        }
        if (length == 3) {
            long jFrom65 = from64(bytes, i3, 3);
            for (int i12 = 1; i12 >= 0; i12--) {
                bArr[i10 + i12] = (byte) (jFrom65 & 255);
                jFrom65 >>= 8;
            }
        }
        if (length == 2) {
            bArr[i10] = (byte) (from64(bytes, i3, 2) & 255);
        }
        return bArr;
    }

    public static String encode(byte[] bArr) {
        int length = bArr.length;
        StringBuffer stringBuffer = new StringBuffer(((length + 2) / 3) * 4);
        int i3 = 0;
        while (length >= 3) {
            stringBuffer.append(to64(((bArr[i3] & 255) << 16) | ((bArr[i3 + 1] & 255) << 8) | (bArr[i3 + 2] & 255), 4));
            i3 += 3;
            length -= 3;
        }
        if (length == 2) {
            stringBuffer.append(to64(((bArr[i3] & 255) << 8) | (bArr[i3 + 1] & 255), 3));
        }
        if (length == 1) {
            stringBuffer.append(to64(bArr[i3] & 255, 2));
        }
        return stringBuffer.toString();
    }

    private static final long from64(byte[] bArr, int i3, int i10) {
        int i11 = 0;
        long j = 0;
        while (i10 > 0) {
            i10--;
            int i12 = i3 + 1;
            byte b10 = bArr[i3];
            long j2 = b10 == 47 ? 1L : 0L;
            if (b10 >= 48 && b10 <= 57) {
                j2 = b10 + Mmi.AU_MMI_ANC_CYCLE;
            }
            if (b10 >= 65 && b10 <= 90) {
                j2 = b10 - 53;
            }
            if (b10 >= 97 && b10 <= 122) {
                j2 = b10 + Mmi.AU_MMI_SD_PLAYBACK_BWD_PLAYLIST;
            }
            j += j2 << i11;
            i11 += 6;
            i3 = i12;
        }
        return j;
    }

    private static final String to64(long j, int i3) {
        StringBuffer stringBuffer = new StringBuffer(i3);
        while (i3 > 0) {
            i3--;
            stringBuffer.append(PWDCHARS_ARRAY[(int) (63 & j)]);
            j >>= 6;
        }
        return stringBuffer.toString();
    }
}
