package Q3;

import C4.G;
import Q3.f;
import com.google.android.exoplayer2.AbstractC1137f;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
import p146l4.C2144h;
import p146l4.m;
import p146l4.q;
import p146l4.r;
import p146l4.t;
import p146l4.u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f4201b;
    public final CopyOnWriteArrayList c;

    public /* synthetic */ f(CopyOnWriteArrayList copyOnWriteArrayList, int i3, q qVar) {
        this.c = copyOnWriteArrayList;
        this.f4200a = i3;
        this.f4201b = qVar;
    }

    public long a(long j) {
        long jC = AbstractC1137f.c(j);
        if (jC == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return jC;
    }

    public void b(m mVar) {
        for (t tVar : this.c) {
            G.t(tVar.f35616a, new D4.t(21, this, tVar.f35617b, mVar));
        }
    }

    public void c(C2144h c2144h, m mVar) {
        for (t tVar : this.c) {
            G.t(tVar.f35616a, new r(this, tVar.f35617b, c2144h, mVar, 2));
        }
    }

    public void d(C2144h c2144h, m mVar) {
        for (t tVar : this.c) {
            G.t(tVar.f35616a, new r(this, tVar.f35617b, c2144h, mVar, 1));
        }
    }

    public void e(final C2144h c2144h, final m mVar, final IOException iOException, final boolean z10) {
        for (t tVar : this.c) {
            final u uVar = tVar.f35617b;
            G.t(tVar.f35616a, new Runnable() { // from class: l4.s
                @Override // java.lang.Runnable
                public final void run() {
                    f fVar = this.f35611a;
                    uVar.j(fVar.f4200a, fVar.f4201b, c2144h, mVar, iOException, z10);
                }
            });
        }
    }

    public void f(C2144h c2144h, m mVar) {
        for (t tVar : this.c) {
            G.t(tVar.f35616a, new r(this, tVar.f35617b, c2144h, mVar, 0));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(int i3) {
        this(new CopyOnWriteArrayList(), 0, null);
        switch (i3) {
            case 1:
                this(new CopyOnWriteArrayList(), 0, null);
                break;
            default:
                break;
        }
    }
}
