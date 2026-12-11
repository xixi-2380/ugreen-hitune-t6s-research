package com.quick.qt.analytics.pro;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class cw extends cx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f24251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24252b;
    private int c;

    public cw() {
    }

    @Override // com.quick.qt.analytics.pro.cx
    public boolean a() {
        return true;
    }

    @Override // com.quick.qt.analytics.pro.cx
    public void b() throws cy {
    }

    @Override // com.quick.qt.analytics.pro.cx
    public void c() {
    }

    public void e() {
        this.f24251a = null;
    }

    @Override // com.quick.qt.analytics.pro.cx
    public byte[] f() {
        return this.f24251a;
    }

    @Override // com.quick.qt.analytics.pro.cx
    public int g() {
        return this.f24252b;
    }

    @Override // com.quick.qt.analytics.pro.cx
    public int h() {
        return this.c - this.f24252b;
    }

    public cw(byte[] bArr) {
        a(bArr);
    }

    public void a(byte[] bArr) {
        c(bArr, 0, bArr.length);
    }

    @Override // com.quick.qt.analytics.pro.cx
    public void b(byte[] bArr, int i3, int i10) throws cy {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    public void c(byte[] bArr, int i3, int i10) {
        this.f24251a = bArr;
        this.f24252b = i3;
        this.c = i3 + i10;
    }

    @Override // com.quick.qt.analytics.pro.cx
    public int a(byte[] bArr, int i3, int i10) throws cy {
        int iH = h();
        if (i10 > iH) {
            i10 = iH;
        }
        if (i10 > 0) {
            System.arraycopy(this.f24251a, this.f24252b, bArr, i3, i10);
            a(i10);
        }
        return i10;
    }

    public cw(byte[] bArr, int i3, int i10) {
        c(bArr, i3, i10);
    }

    @Override // com.quick.qt.analytics.pro.cx
    public void a(int i3) {
        this.f24252b += i3;
    }
}
