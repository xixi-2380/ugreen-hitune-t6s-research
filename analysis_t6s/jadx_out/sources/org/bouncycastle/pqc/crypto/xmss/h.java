package org.bouncycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f36637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f36638g;

    public h(f fVar) {
        super(fVar);
        this.f36636e = fVar.f36630e;
        this.f36637f = fVar.f36631f;
        this.f36638g = fVar.f36632g;
    }

    @Override // org.bouncycastle.pqc.crypto.xmss.k
    public final byte[] a() {
        byte[] bArrA = super.a();
        org.bouncycastle.util.d.n(this.f36636e, 16, bArrA);
        org.bouncycastle.util.d.n(this.f36637f, 20, bArrA);
        org.bouncycastle.util.d.n(this.f36638g, 24, bArrA);
        return bArrA;
    }
}
