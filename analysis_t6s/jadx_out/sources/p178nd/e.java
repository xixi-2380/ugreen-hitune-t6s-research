package p178nd;

import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1913h;
import p130jd.C1922q;
import p130jd.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1922q f36197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1922q f36198b;
    public C1922q c = null;

    public e(C1922q c1922q, C1922q c1922q2) {
        this.f36197a = c1922q;
        this.f36198b = c1922q2;
    }

    public static e h(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj == null) {
            return null;
        }
        AbstractC1927w abstractC1927wU = AbstractC1927w.u(obj);
        e eVar = new e();
        eVar.f36197a = (C1922q) abstractC1927wU.v(0);
        eVar.f36198b = (C1922q) abstractC1927wU.v(1);
        if (abstractC1927wU.size() > 2) {
            eVar.c = (C1922q) abstractC1927wU.v(2);
        }
        return eVar;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h(3);
        c1913h.a(this.f36197a);
        c1913h.a(this.f36198b);
        C1922q c1922q = this.c;
        if (c1922q != null) {
            c1913h.a(c1922q);
        }
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }
}
