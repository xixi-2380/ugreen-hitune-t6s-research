package org.bouncycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes5.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f36645b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36646d;

    public k(int i3) {
        this.c = 0;
        this.f36645b = 0L;
        this.f36646d = 0;
        this.f36644a = i3;
    }

    public byte[] a() {
        byte[] bArr = new byte[32];
        org.bouncycastle.util.d.n(this.f36644a, 0, bArr);
        org.bouncycastle.util.d.s(4, this.f36645b, bArr);
        org.bouncycastle.util.d.n(this.c, 12, bArr);
        org.bouncycastle.util.d.n(this.f36646d, 28, bArr);
        return bArr;
    }

    public k(k kVar) {
        this.f36644a = kVar.c;
        this.f36645b = kVar.f36645b;
        this.c = kVar.f36644a;
        this.f36646d = kVar.f36646d;
    }
}
