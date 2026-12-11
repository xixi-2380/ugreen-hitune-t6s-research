package p130jd;

import Ac.c;

/* JADX INFO: renamed from: jd.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1907b extends c {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1907b(Class cls, int i3) {
        super(cls, 12);
        this.c = i3;
    }

    @Override // Ac.c
    public AbstractC1924t Z0(AbstractC1927w abstractC1927w) {
        switch (this.c) {
            case 1:
                return abstractC1927w.x();
            case 4:
                return abstractC1927w.y();
            case 12:
                throw new IllegalStateException("unexpected implicit constructed encoding");
            case 14:
                return abstractC1927w.z();
            case 17:
                return abstractC1927w;
            case 18:
                return abstractC1927w.A();
            default:
                return super.Z0(abstractC1927w);
        }
    }

    @Override // Ac.c
    public AbstractC1924t a1(Y y6) {
        switch (this.c) {
            case 0:
                return new O(y6.f33694a);
            case 1:
                return AbstractC1908c.s(y6.f33694a);
            case 2:
                return C1910e.s(y6.f33694a);
            case 3:
                return C1914i.s(y6.f33694a, false);
            case 4:
            case 17:
            case 18:
            default:
                return super.a1(y6);
            case 5:
                return new S(y6.f33694a);
            case 6:
                return new C1915j(y6.f33694a);
            case 7:
                return new U(y6.f33694a);
            case 8:
                return new V(y6.f33694a);
            case 9:
                return new C1917l(y6.f33694a);
            case 10:
                if (y6.f33694a.length == 0) {
                    return W.f33651a;
                }
                throw new IllegalStateException("malformed NULL encoding encountered");
            case 11:
                return new X(y6.f33694a);
            case 12:
                return new C1920o(new U(y6.f33694a));
            case 13:
                return C1922q.s(y6.f33694a, false);
            case 14:
                return y6;
            case 15:
                return new a0(y6.f33694a);
            case 16:
                return new C1925u(y6.f33694a);
            case 19:
                return new d0(y6.f33694a);
            case 20:
                return new C1930z(y6.f33694a);
            case 21:
                return new e0(y6.f33694a);
            case 22:
                return new f0(y6.f33694a);
            case 23:
                return new g0(y6.f33694a);
            case 24:
                return new h0(y6.f33694a);
        }
    }
}
