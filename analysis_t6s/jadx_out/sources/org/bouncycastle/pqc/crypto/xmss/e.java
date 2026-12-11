package org.bouncycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f36629f;

    public e(d dVar) {
        super(dVar);
        this.f36628e = dVar.f36626e;
        this.f36629f = dVar.f36627f;
    }

    @Override // org.bouncycastle.pqc.crypto.xmss.k
    public final byte[] a() {
        byte[] bArrA = super.a();
        org.bouncycastle.util.d.n(0, 16, bArrA);
        org.bouncycastle.util.d.n(this.f36628e, 20, bArrA);
        org.bouncycastle.util.d.n(this.f36629f, 24, bArrA);
        return bArrA;
    }
}
