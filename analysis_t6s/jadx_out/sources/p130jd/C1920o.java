package p130jd;

import java.io.IOException;
import org.bouncycastle.util.d;
import p082g1.a;

/* JADX INFO: renamed from: jd.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1920o extends AbstractC1924t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U f33684a;

    static {
        new C1907b(C1920o.class, 12);
    }

    public C1920o(U u3) {
        this.f33684a = u3;
    }

    @Override // p130jd.AbstractC1924t
    public final boolean h(AbstractC1924t abstractC1924t) {
        if (abstractC1924t instanceof C1920o) {
            return this.f33684a.h(((C1920o) abstractC1924t).f33684a);
        }
        return false;
    }

    @Override // p130jd.AbstractC1924t, p130jd.AbstractC1919n
    public final int hashCode() {
        return ~d.h(this.f33684a.f33648a);
    }

    @Override // p130jd.AbstractC1924t
    public final void i(a aVar, boolean z10) throws IOException {
        aVar.s(7, z10);
        aVar.p(25, this.f33684a.f33648a, false);
    }

    @Override // p130jd.AbstractC1924t
    public final boolean j() {
        return false;
    }

    @Override // p130jd.AbstractC1924t
    public final int n(boolean z10) {
        return this.f33684a.n(z10);
    }

    @Override // p130jd.AbstractC1924t
    public final AbstractC1924t q() {
        this.f33684a.getClass();
        return this;
    }

    @Override // p130jd.AbstractC1924t
    public final AbstractC1924t r() {
        this.f33684a.getClass();
        return this;
    }
}
