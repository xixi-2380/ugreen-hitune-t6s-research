package com.realsil.sdk.bbpro.c;

import com.jieli.jl_rcsp.util.CHexConver;
import com.realsil.sdk.bbpro.authentication.AuthenticationConfigure;
import com.realsil.sdk.bbpro.authentication.BindKeyInfo;
import com.th3rdwave.safeareacontext.g;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.util.Arrays;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    public static BindKeyInfo a(AuthenticationConfigure authenticationConfigure, byte[] bArr) {
        int length;
        int i3 = 0;
        byte[] bArrCopyOfRange = new byte[0];
        byte[] bArrCopyOfRange2 = new byte[0];
        byte[] bArrCopyOfRange3 = new byte[0];
        if (bArr != null && (length = bArr.length) > 2) {
            do {
                int i10 = i3 + 1;
                byte b10 = bArr[i3];
                int i11 = i3 + 2;
                byte b11 = bArr[i10];
                int i12 = length - 2;
                if (b11 > i12) {
                    F6.b.k("invalidate authenticationKeyData");
                    break;
                }
                if (b10 == 0) {
                    bArrCopyOfRange = Arrays.copyOfRange(bArr, i11, i11 + b11);
                } else if (b10 == 1) {
                    bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i11, i11 + b11);
                } else if (b10 == 2) {
                    bArrCopyOfRange3 = Arrays.copyOfRange(bArr, i11, i11 + b11);
                }
                i3 = i11 + b11;
                length = i12 - b11;
            } while (length > 2);
        }
        BindKeyInfo bindKeyInfo = new BindKeyInfo(bArrCopyOfRange, bArrCopyOfRange2, new byte[24], bArrCopyOfRange3);
        if (authenticationConfigure.forceExchangeEnabled) {
            bindKeyInfo.deviceKeyStatus = (byte) 2;
        }
        return bindKeyInfo;
    }

    public static byte[] a(BindKeyInfo bindKeyInfo, byte[] bArr) {
        if (bindKeyInfo.deviceKeyStatus != 1) {
            return new byte[0];
        }
        byte[] bArr2 = bindKeyInfo.privateKey;
        int length = bArr2.length;
        int length2 = bindKeyInfo.publicKey.length;
        int length3 = bArr.length;
        int i3 = length + 4;
        int i10 = i3 + length2;
        int i11 = i10 + 2;
        byte[] bArr3 = new byte[i11 + length3];
        bArr3[0] = 0;
        bArr3[1] = (byte) (length & 255);
        System.arraycopy(bArr2, 0, bArr3, 2, length);
        bArr3[length + 2] = 1;
        bArr3[length + 3] = (byte) (length2 & 255);
        System.arraycopy(bindKeyInfo.publicKey, 0, bArr3, i3, length2);
        bArr3[i10] = 2;
        bArr3[i10 + 1] = (byte) (length3 & 255);
        System.arraycopy(bArr, 0, bArr3, i11, length3);
        return bArr3;
    }

    public static byte[] a() {
        byte[] bArr = new byte[24];
        bArr[0] = -83;
        bArr[1] = (byte) new Random().nextInt(254);
        byte[] bArrD = g.D(a(16));
        System.arraycopy(bArrD, 0, bArr, 2, 16);
        long jCurrentTimeMillis = System.currentTimeMillis();
        bArr[18] = (byte) (jCurrentTimeMillis & 255);
        bArr[19] = (byte) ((jCurrentTimeMillis >> 8) & 255);
        bArr[20] = (byte) ((jCurrentTimeMillis >> 16) & 255);
        bArr[21] = (byte) ((jCurrentTimeMillis >> 24) & 255);
        short sA = a(bArrD, 16);
        bArr[22] = (byte) (sA & Http2CodecUtil.MAX_UNSIGNED_BYTE);
        bArr[23] = (byte) ((sA >> 8) & 255);
        return bArr;
    }

    public static String a(int i3) {
        int i10 = i3 * 2;
        if (i10 <= 0) {
            return "";
        }
        Random random = new Random();
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append(CHexConver.f23459b.charAt(random.nextInt(16)));
        }
        return sb2.toString();
    }

    public static short a(byte[] bArr, int i3) {
        int i10 = i3 / 2;
        short s10 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = i11 * 2;
            s10 = (short) (s10 ^ ((short) ((bArr[i12] & Http2CodecUtil.MAX_UNSIGNED_BYTE) | (bArr[i12 + 1] << 8))));
        }
        return (short) (((s10 & Http2CodecUtil.MAX_UNSIGNED_BYTE) << 8) | ((65280 & s10) >> 8));
    }
}
