package p130jd;

import p082g1.a;

/* JADX INFO: renamed from: jd.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1906a extends AbstractC1924t implements q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f33654a;

    public AbstractC1906a(K k) {
        if (64 != k.f33630b) {
            throw new IllegalArgumentException();
        }
        this.f33654a = k;
    }

    @Override // p130jd.AbstractC1924t
    public final boolean h(AbstractC1924t abstractC1924t) {
        K k;
        if (abstractC1924t instanceof AbstractC1906a) {
            k = ((AbstractC1906a) abstractC1924t).f33654a;
        } else {
            if (!(abstractC1924t instanceof K)) {
                return false;
            }
            k = (K) abstractC1924t;
        }
        return this.f33654a.o(k);
    }

    @Override // p130jd.AbstractC1924t, p130jd.AbstractC1919n
    public final int hashCode() {
        return this.f33654a.hashCode();
    }

    @Override // p130jd.AbstractC1924t
    public final void i(a aVar, boolean z10) {
        this.f33654a.i(aVar, z10);
    }

    @Override // p130jd.AbstractC1924t
    public final boolean j() {
        return this.f33654a.j();
    }

    @Override // p130jd.AbstractC1924t
    public final int n(boolean z10) {
        return this.f33654a.n(z10);
    }

    @Override // p130jd.AbstractC1924t
    public AbstractC1924t q() {
        return new A((K) this.f33654a.q(), 1);
    }

    @Override // p130jd.AbstractC1924t
    public AbstractC1924t r() {
        return new i0((K) this.f33654a.r());
    }

    @Override // p130jd.q0
    public final AbstractC1924t d() {
        return this;
    }
}
