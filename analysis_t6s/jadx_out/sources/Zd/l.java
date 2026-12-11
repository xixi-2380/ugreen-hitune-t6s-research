package Zd;

import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.C1922q;
import p130jd.H;
import p130jd.InterfaceC1912g;
import p130jd.K;
import p130jd.Y;
import p130jd.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends AbstractC1919n implements ud.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6886a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6887b;
    public final Object c;

    public l(C1922q c1922q, ud.f fVar) {
        this.f6887b = c1922q;
        this.c = fVar;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        switch (this.f6886a) {
            case 0:
                C1913h c1913h = new C1913h();
                c1913h.a(new C1917l(0L));
                c1913h.a(new Y((byte[]) this.f6887b));
                c1913h.a(new Y((byte[]) this.c));
                b0 b0Var = new b0(c1913h, 0);
                b0Var.f33656d = -1;
                return b0Var;
            default:
                C1913h c1913h2 = new C1913h(2);
                c1913h2.a((C1922q) this.f6887b);
                InterfaceC1912g interfaceC1912g = (InterfaceC1912g) this.c;
                if (interfaceC1912g != null) {
                    c1913h2.a(new K(true, 0, interfaceC1912g, 0));
                }
                return new H(c1913h2);
        }
    }

    public l(byte[] bArr, byte[] bArr2) {
        this.f6887b = org.bouncycastle.util.d.b(bArr);
        this.c = org.bouncycastle.util.d.b(bArr2);
    }
}
