package Zd;

import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1913h;
import p130jd.C1917l;
import p130jd.InterfaceC1912g;
import p130jd.K;
import p130jd.Y;
import p130jd.b0;
import p130jd.r;

/* JADX INFO: loaded from: classes5.dex */
public final class m extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6889b;
    public final byte[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f6890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f6891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f6892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f6893g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f6894h;

    public m(int i3, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.f6888a = 0;
        this.f6889b = i3;
        this.c = org.bouncycastle.util.d.b(bArr);
        this.f6890d = org.bouncycastle.util.d.b(bArr2);
        this.f6891e = org.bouncycastle.util.d.b(bArr3);
        this.f6892f = org.bouncycastle.util.d.b(bArr4);
        this.f6894h = org.bouncycastle.util.d.b(bArr5);
        this.f6893g = -1;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h();
        int i3 = this.f6893g;
        c1913h.a(i3 >= 0 ? new C1917l(1L) : new C1917l(0L));
        C1913h c1913h2 = new C1913h();
        c1913h2.a(new C1917l(this.f6889b));
        c1913h2.a(new Y(this.c));
        c1913h2.a(new Y(this.f6890d));
        c1913h2.a(new Y(this.f6891e));
        c1913h2.a(new Y(this.f6892f));
        if (i3 >= 0) {
            c1913h2.a(new K(false, 0, (InterfaceC1912g) new C1917l(i3), 1));
        }
        b0 b0Var = new b0(c1913h2, 0);
        b0Var.f33656d = -1;
        c1913h.a(b0Var);
        c1913h.a(new K(true, 0, (InterfaceC1912g) new Y(this.f6894h), 1));
        b0 b0Var2 = new b0(c1913h, 0);
        b0Var2.f33656d = -1;
        return b0Var2;
    }

    public m(int i3, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, int i10) {
        this.f6888a = 1;
        this.f6889b = i3;
        this.c = org.bouncycastle.util.d.b(bArr);
        this.f6890d = org.bouncycastle.util.d.b(bArr2);
        this.f6891e = org.bouncycastle.util.d.b(bArr3);
        this.f6892f = org.bouncycastle.util.d.b(bArr4);
        this.f6894h = org.bouncycastle.util.d.b(bArr5);
        this.f6893g = i10;
    }

    public m(AbstractC1927w abstractC1927w) {
        int iY;
        C1917l c1917lS = C1917l.s(abstractC1927w.v(0));
        if (!c1917lS.v(0) && !c1917lS.v(1)) {
            throw new IllegalArgumentException("unknown version of sequence");
        }
        this.f6888a = c1917lS.y();
        if (abstractC1927w.size() != 2 && abstractC1927w.size() != 3) {
            throw new IllegalArgumentException("key sequence wrong size");
        }
        AbstractC1927w abstractC1927wU = AbstractC1927w.u(abstractC1927w.v(1));
        this.f6889b = C1917l.s(abstractC1927wU.v(0)).y();
        this.c = org.bouncycastle.util.d.b(r.s(abstractC1927wU.v(1)).f33694a);
        this.f6890d = org.bouncycastle.util.d.b(r.s(abstractC1927wU.v(2)).f33694a);
        this.f6891e = org.bouncycastle.util.d.b(r.s(abstractC1927wU.v(3)).f33694a);
        this.f6892f = org.bouncycastle.util.d.b(r.s(abstractC1927wU.v(4)).f33694a);
        if (abstractC1927wU.size() == 6) {
            K kU = K.u(abstractC1927wU.v(5));
            if (kU.c != 0) {
                throw new IllegalArgumentException("unknown tag in XMSSPrivateKey");
            }
            iY = ((C1917l) C1917l.c.c1(kU, false)).y();
        } else {
            if (abstractC1927wU.size() != 5) {
                throw new IllegalArgumentException("keySeq should be 5 or 6 in length");
            }
            iY = -1;
        }
        this.f6893g = iY;
        if (abstractC1927w.size() != 3) {
            this.f6894h = null;
        } else {
            this.f6894h = org.bouncycastle.util.d.b(((r) r.f33693b.c1(K.u(abstractC1927w.v(2)), true)).f33694a);
        }
    }
}
