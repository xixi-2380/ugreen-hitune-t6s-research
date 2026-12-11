package com.jieli.bt.decryption;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class HashDecryption {
    static {
        System.loadLibrary("jl_enc");
    }

    public static void decrypt(byte[] bArr, int i3, byte[] bArr2, int i10, byte[] bArr3) {
        decryptData(bArr, i3, bArr2, i10, bArr3);
    }

    private static native void decryptData(byte[] bArr, int i3, byte[] bArr2, int i10, byte[] bArr3);
}
