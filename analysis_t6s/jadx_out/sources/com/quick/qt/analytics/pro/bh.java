package com.quick.qt.analytics.pro;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class bh {
    public static final boolean a(int i3, int i10) {
        return (i3 & (1 << i10)) != 0;
    }

    public static final int b(int i3, int i10) {
        return i3 & (~(1 << i10));
    }

    public static final boolean a(long j, int i3) {
        return (j & (1 << i3)) != 0;
    }

    public static final long b(long j, int i3) {
        return j & (~(1 << i3));
    }

    public static final void a(int i3, byte[] bArr) {
        a(i3, bArr, 0);
    }

    public static final byte b(byte b10, int i3) {
        return (byte) b((int) b10, i3);
    }

    public static final void a(int i3, byte[] bArr, int i10) {
        bArr[i10] = (byte) ((i3 >> 24) & 255);
        bArr[i10 + 1] = (byte) ((i3 >> 16) & 255);
        bArr[i10 + 2] = (byte) ((i3 >> 8) & 255);
        bArr[i10 + 3] = (byte) (i3 & 255);
    }

    public static final short b(short s10, int i3) {
        return (short) b((int) s10, i3);
    }

    public static final int a(byte[] bArr) {
        return a(bArr, 0);
    }

    public static final int a(byte[] bArr, int i3) {
        return (bArr[i3 + 3] & 255) | ((bArr[i3] & 255) << 24) | ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3 + 2] & 255) << 8);
    }

    public static final boolean a(byte b10, int i3) {
        return a((int) b10, i3);
    }

    public static final boolean a(short s10, int i3) {
        return a((int) s10, i3);
    }

    public static final byte a(byte b10, int i3, boolean z10) {
        return (byte) a((int) b10, i3, z10);
    }

    public static final short a(short s10, int i3, boolean z10) {
        return (short) a((int) s10, i3, z10);
    }

    public static final int a(int i3, int i10, boolean z10) {
        return z10 ? i3 | (1 << i10) : b(i3, i10);
    }

    public static final long a(long j, int i3, boolean z10) {
        return z10 ? j | (1 << i3) : b(j, i3);
    }
}
