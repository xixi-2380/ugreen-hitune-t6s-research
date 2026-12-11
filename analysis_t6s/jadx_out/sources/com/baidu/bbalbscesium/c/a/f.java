package com.baidu.bbalbscesium.c.a;

/* JADX INFO: loaded from: classes.dex */
abstract class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f15844b;
    final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    byte[] f15845d;

    public f(b bVar) {
        this.f15844b = bVar;
        this.c = bVar.a();
    }

    public abstract void a();

    public abstract void a(boolean z10, String str, byte[] bArr, byte[] bArr2);

    public abstract void a(byte[] bArr, int i3, int i10, byte[] bArr2, int i11);

    public abstract void b();

    public abstract void b(byte[] bArr, int i3, int i10, byte[] bArr2, int i11);

    public abstract void c();

    public void c(byte[] bArr, int i3, int i10, byte[] bArr2, int i11) {
        a(bArr, i3, i10, bArr2, i11);
    }

    public void d(byte[] bArr, int i3, int i10, byte[] bArr2, int i11) {
        b(bArr, i3, i10, bArr2, i11);
    }
}
