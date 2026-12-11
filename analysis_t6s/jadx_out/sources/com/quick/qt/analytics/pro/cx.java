package com.quick.qt.analytics.pro;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class cx {
    public abstract int a(byte[] bArr, int i3, int i10) throws cy;

    public void a(int i3) {
    }

    public abstract boolean a();

    public abstract void b() throws cy;

    public void b(byte[] bArr) throws cy {
        b(bArr, 0, bArr.length);
    }

    public abstract void b(byte[] bArr, int i3, int i10) throws cy;

    public abstract void c();

    public void d() throws cy {
    }

    public byte[] f() {
        return null;
    }

    public int g() {
        return 0;
    }

    public int h() {
        return -1;
    }

    public boolean i() {
        return a();
    }

    public int d(byte[] bArr, int i3, int i10) throws cy {
        int i11 = 0;
        while (i11 < i10) {
            int iA = a(bArr, i3 + i11, i10 - i11);
            if (iA <= 0) {
                throw new cy(d1.l(i10, i11, "Cannot read. Remote side has closed. Tried to read ", " bytes, but only got ", " bytes. (This is often indicative of an internal error on the server side. Please check your server logs.)"));
            }
            i11 += iA;
        }
        return i11;
    }
}
