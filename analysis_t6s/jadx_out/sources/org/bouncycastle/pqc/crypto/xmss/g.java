package org.bouncycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f36634f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f36635g;

    public g(f fVar) {
        super(fVar);
        this.f36633e = fVar.f36630e;
        this.f36634f = fVar.f36631f;
        this.f36635g = fVar.f36632g;
    }

    @Override // org.bouncycastle.pqc.crypto.xmss.k
    public final byte[] a() {
        byte[] bArrA = super.a();
        org.bouncycastle.util.d.n(this.f36633e, 16, bArrA);
        org.bouncycastle.util.d.n(this.f36634f, 20, bArrA);
        org.bouncycastle.util.d.n(this.f36635g, 24, bArrA);
        return bArrA;
    }
}
