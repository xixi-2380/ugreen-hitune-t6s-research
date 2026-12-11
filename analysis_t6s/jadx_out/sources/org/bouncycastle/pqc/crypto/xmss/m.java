package org.bouncycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes5.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f36651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f36652b = 0;
    public long c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f36653d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f36654e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f36655f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f36656g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BDSStateMap f36657h = null;

    public m(l lVar) {
        this.f36651a = lVar;
    }

    public final void a(BDSStateMap bDSStateMap) {
        if (bDSStateMap.getMaxIndex() == 0) {
            this.f36657h = new BDSStateMap(bDSStateMap, (1 << this.f36651a.c) - 1);
        } else {
            this.f36657h = bDSStateMap;
        }
    }
}
