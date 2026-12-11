package Zd;

import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.Y;
import p130jd.b0;
import p130jd.r;

/* JADX INFO: loaded from: classes5.dex */
public final class n extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f6895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f6896b;

    public n(AbstractC1927w abstractC1927w) {
        if (!C1917l.s(abstractC1927w.v(0)).v(0)) {
            throw new IllegalArgumentException("unknown version of sequence");
        }
        this.f6895a = org.bouncycastle.util.d.b(r.s(abstractC1927w.v(1)).f33694a);
        this.f6896b = org.bouncycastle.util.d.b(r.s(abstractC1927w.v(2)).f33694a);
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h();
        c1913h.a(new C1917l(0L));
        c1913h.a(new Y(this.f6895a));
        c1913h.a(new Y(this.f6896b));
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }

    public n(byte[] bArr, byte[] bArr2) {
        this.f6895a = org.bouncycastle.util.d.b(bArr);
        this.f6896b = org.bouncycastle.util.d.b(bArr2);
    }
}
