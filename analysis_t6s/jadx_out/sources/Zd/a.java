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
public final class a extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6837b;
    public byte[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f6838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f6839e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bd.a f6840f;

    public a(int i3, int i10, re.b bVar, re.e eVar, re.d dVar, Bd.a aVar) {
        this.f6836a = i3;
        this.f6837b = i10;
        int i11 = bVar.f37545b;
        this.c = new byte[]{(byte) i11, (byte) (i11 >>> 8), (byte) (i11 >>> 16), (byte) (i11 >>> 24)};
        this.f6838d = eVar.f();
        this.f6839e = dVar.a();
        this.f6840f = aVar;
    }

    public static a h(AbstractC1924t abstractC1924t) {
        if (abstractC1924t == null) {
            return null;
        }
        AbstractC1927w abstractC1927wU = AbstractC1927w.u(abstractC1924t);
        a aVar = new a();
        aVar.f6836a = ((C1917l) abstractC1927wU.v(0)).y();
        aVar.f6837b = ((C1917l) abstractC1927wU.v(1)).y();
        aVar.c = ((r) abstractC1927wU.v(2)).f33694a;
        aVar.f6838d = ((r) abstractC1927wU.v(3)).f33694a;
        aVar.f6839e = ((r) abstractC1927wU.v(4)).f33694a;
        aVar.f6840f = Bd.a.h(abstractC1927wU.v(5));
        return aVar;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        C1913h c1913h = new C1913h();
        c1913h.a(new C1917l(this.f6836a));
        c1913h.a(new C1917l(this.f6837b));
        c1913h.a(new Y(this.c));
        c1913h.a(new Y(this.f6838d));
        c1913h.a(new Y(this.f6839e));
        c1913h.a(this.f6840f);
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        return b0Var;
    }
}
