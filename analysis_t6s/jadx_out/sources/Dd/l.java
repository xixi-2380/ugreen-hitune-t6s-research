package Dd;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends c implements org.bouncycastle.crypto.d {
    public l() {
        super(256);
    }

    @Override // org.bouncycastle.crypto.d
    public final String b() {
        return "SHAKE" + this.f1113e;
    }

    @Override // Dd.c, org.bouncycastle.crypto.d
    public final int c() {
        return this.f1113e / 4;
    }

    @Override // org.bouncycastle.crypto.d
    public final int d(int i3, byte[] bArr) {
        int i10 = this.f1113e / 4;
        k(i3, i10, bArr);
        return i10;
    }

    public final int k(int i3, int i10, byte[] bArr) {
        if (!this.f1114f) {
            h(15, 4);
        }
        j(i3, ((long) i10) * 8, bArr);
        reset();
        return i10;
    }
}
