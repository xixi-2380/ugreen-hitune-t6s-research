package Id;

/* JADX INFO: loaded from: classes5.dex */
public final class s extends AbstractC0230b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f2820b;
    public t c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(byte[] bArr) {
        super(true);
        if (bArr.length != 57) {
            throw new IllegalArgumentException("'buf' must have length 57");
        }
        byte[] bArr2 = new byte[57];
        this.f2820b = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, 57);
    }

    public final t a() {
        t tVar;
        synchronized (this.f2820b) {
            try {
                if (this.c == null) {
                    byte[] bArr = new byte[57];
                    Wd.a.b(this.f2820b, bArr);
                    this.c = new t(bArr, 0);
                }
                tVar = this.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tVar;
    }
}
