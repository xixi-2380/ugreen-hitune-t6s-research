package Cd;

import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.C1922q;
import p130jd.InterfaceC1911f;
import p130jd.W;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends AbstractC1919n implements InterfaceC1911f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1924t f745a;

    public g() {
        this.f745a = W.f33651a;
    }

    public static g h(Object obj) {
        if (obj == null || (obj instanceof g)) {
            return (g) obj;
        }
        if (obj instanceof AbstractC1924t) {
            return new g((AbstractC1924t) obj);
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("unknown object in getInstance()");
        }
        try {
            return new g(AbstractC1924t.p((byte[]) obj));
        } catch (Exception e10) {
            throw new IllegalArgumentException("unable to parse encoded data: " + e10.getMessage());
        }
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        return this.f745a;
    }

    public g(i iVar) {
        this.f745a = null;
        this.f745a = iVar.e();
    }

    public g(C1922q c1922q) {
        this.f745a = c1922q;
    }

    public g(AbstractC1924t abstractC1924t) {
        this.f745a = abstractC1924t;
    }
}
