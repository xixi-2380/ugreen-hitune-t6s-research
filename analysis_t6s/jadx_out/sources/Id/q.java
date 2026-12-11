package Id;

/* JADX INFO: loaded from: classes5.dex */
public final class q extends AbstractC0230b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f2818b;
    public r c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(byte[] bArr) {
        super(true);
        if (bArr.length != 32) {
            throw new IllegalArgumentException("'buf' must have length 32");
        }
        byte[] bArr2 = new byte[32];
        this.f2818b = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, 32);
    }

    public final r a() {
        r rVar;
        synchronized (this.f2818b) {
            try {
                if (this.c == null) {
                    byte[] bArr = new byte[32];
                    Wd.a.a(this.f2818b, bArr);
                    this.c = new r(bArr, 0);
                }
                rVar = this.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return rVar;
    }
}
