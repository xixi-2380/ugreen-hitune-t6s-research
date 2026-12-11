package p146l4;

import B4.A;
import B4.k;
import B4.l;
import B4.n;
import B4.x;
import B4.z;
import Q3.f;
import Q3.h;
import com.google.android.exoplayer2.B;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.i0;
import java.util.concurrent.ExecutorService;
import p085g5.j;
import p107i.J;
import p183o6.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class D extends AbstractC2137a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C f35505g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final B f35506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k f35507i;
    public final j j;
    public final h k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a f35508l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f35509m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f35510n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f35511o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f35512p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f35513q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public B4.D f35514r;

    public D(C c, k kVar, j jVar, h hVar, a aVar) {
        B b10 = c.f20592b;
        b10.getClass();
        this.f35506h = b10;
        this.f35505g = c;
        this.f35507i = kVar;
        this.j = jVar;
        this.k = hVar;
        this.f35508l = aVar;
        this.f35509m = 1048576;
        this.f35510n = true;
        this.f35511o = -9223372036854775807L;
    }

    @Override // p146l4.AbstractC2137a
    public final o a(q qVar, n nVar, long j) {
        l lVarE = this.f35507i.E();
        B4.D d10 = this.f35514r;
        if (d10 != null) {
            lVarE.b(d10);
        }
        int i3 = 0;
        return new A(this.f35506h.f20588a, lVarE, new J((R3.h) this.j.f30506b), this.k, new f(this.f35561d.c, i3, qVar), this.f35508l, new f(this.c.c, i3, qVar), this, nVar, this.f35509m);
    }

    @Override // p146l4.AbstractC2137a
    public final C f() {
        return this.f35505g;
    }

    @Override // p146l4.AbstractC2137a
    public final void h(B4.D d10) {
        this.f35514r = d10;
        this.k.getClass();
        o();
    }

    @Override // p146l4.AbstractC2137a
    public final void j(o oVar) {
        A a2 = (A) oVar;
        if (a2.f35501u) {
            for (G g3 : a2.f35498r) {
                g3.f();
                org.bouncycastle.jcajce.util.a aVar = g3.f35533i;
                if (aVar != null) {
                    aVar.M(g3.f35529e);
                    g3.f35533i = null;
                    g3.f35532h = null;
                }
            }
        }
        A a10 = a2.j;
        ExecutorService executorService = a10.f204a;
        x xVar = a10.f205b;
        if (xVar != null) {
            xVar.a(true);
        }
        executorService.execute(new z(a2, 0));
        executorService.shutdown();
        a2.f35495o.removeCallbacksAndMessages(null);
        a2.f35496p = null;
        a2.f35483K = true;
    }

    @Override // p146l4.AbstractC2137a
    public final void l() {
        this.k.getClass();
    }

    public final void o() {
        i0 j = new J(this.f35511o, this.f35512p, this.f35513q, this.f35505g);
        if (this.f35510n) {
            j = new B(j);
        }
        i(j);
    }

    public final void p(long j, boolean z10, boolean z11) {
        if (j == -9223372036854775807L) {
            j = this.f35511o;
        }
        if (!this.f35510n && this.f35511o == j && this.f35512p == z10 && this.f35513q == z11) {
            return;
        }
        this.f35511o = j;
        this.f35512p = z10;
        this.f35513q = z11;
        this.f35510n = false;
        o();
    }
}
