package com.jieli.jl_rcsp.util;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class CryptoUtil {
    static {
        System.loadLibrary("jl_crc");
    }

    public static short CRC16(byte[] bArr, short s10) {
        if (bArr == null) {
            return (short) 0;
        }
        return crc16(bArr, s10);
    }

    private static native short crc16(byte[] bArr, short s10);
}
