package com.realsil.sdk.bbpro.d;

import com.th3rdwave.safeareacontext.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f25413b;
    public byte c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f25414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25415e;

    public byte a() {
        return this.f25413b;
    }

    public boolean b(byte[] bArr) {
        if (bArr == null || bArr.length < 3) {
            F6.b.k("invalid AudioEq:" + g.d(bArr));
            return false;
        }
        this.f25412a = bArr[0] & 255;
        this.f25413b = bArr[1];
        this.c = bArr[2];
        int length = bArr.length - 3;
        this.f25415e = length;
        if (length > 0) {
            byte[] bArr2 = new byte[length];
            this.f25414d = bArr2;
            System.arraycopy(bArr, 3, bArr2, 0, length);
        }
        return true;
    }

    public byte[] c() {
        return this.f25414d;
    }

    public static a a(byte[] bArr) {
        a aVar = new a();
        if (aVar.b(bArr)) {
            return aVar;
        }
        return null;
    }

    public byte[] c(byte[] bArr) {
        if (bArr == null) {
            return this.f25414d;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[this.f25415e + length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        System.arraycopy(this.f25414d, 0, bArr2, length, this.f25415e);
        return bArr2;
    }

    public byte b() {
        return this.c;
    }
}
