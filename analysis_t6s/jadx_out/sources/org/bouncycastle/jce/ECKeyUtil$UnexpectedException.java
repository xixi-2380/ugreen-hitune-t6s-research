package org.bouncycastle.jce;

/* JADX INFO: loaded from: classes5.dex */
class ECKeyUtil$UnexpectedException extends RuntimeException {
    private Throwable cause;

    public ECKeyUtil$UnexpectedException(Throwable th) {
        super(th.toString());
        this.cause = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
