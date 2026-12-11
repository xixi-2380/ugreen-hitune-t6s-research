package p130jd;

import java.io.IOException;
import p082g1.a;

/* JADX INFO: renamed from: jd.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1910e extends AbstractC1924t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1910e f33662b;
    public static final C1910e c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f33663a;

    static {
        new C1907b(C1910e.class, 2);
        f33662b = new C1910e((byte) 0);
        c = new C1910e((byte) -1);
    }

    public C1910e(byte b10) {
        this.f33663a = b10;
    }

    public static C1910e s(byte[] bArr) {
        if (bArr.length != 1) {
            throw new IllegalArgumentException("BOOLEAN value should have 1 byte in it");
        }
        byte b10 = bArr[0];
        if (b10 != -1) {
            return b10 != 0 ? new C1910e(b10) : f33662b;
        }
        return c;
    }

    @Override // p130jd.AbstractC1924t
    public final boolean h(AbstractC1924t abstractC1924t) {
        return (abstractC1924t instanceof C1910e) && t() == ((C1910e) abstractC1924t).t();
    }

    @Override // p130jd.AbstractC1924t, p130jd.AbstractC1919n
    public final int hashCode() {
        return t() ? 1 : 0;
    }

    @Override // p130jd.AbstractC1924t
    public final void i(a aVar, boolean z10) throws IOException {
        aVar.s(1, z10);
        aVar.n(1);
        aVar.k(this.f33663a);
    }

    @Override // p130jd.AbstractC1924t
    public final boolean j() {
        return false;
    }

    @Override // p130jd.AbstractC1924t
    public final int n(boolean z10) {
        return a.i(1, z10);
    }

    @Override // p130jd.AbstractC1924t
    public final AbstractC1924t q() {
        return t() ? c : f33662b;
    }

    public final boolean t() {
        return this.f33663a != 0;
    }

    public final String toString() {
        return t() ? "TRUE" : "FALSE";
    }
}
