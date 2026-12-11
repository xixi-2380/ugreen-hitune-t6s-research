package com.google.android.exoplayer2;

import C4.AbstractC0166a;
import android.os.Handler;
import android.util.Pair;
import com.google.common.collect.C1196c1;
import com.google.common.collect.ImmutableList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f20646a = new g0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h0 f20647b = new h0();
    public final M3.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f20648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f20649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20650f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f20651g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public F f20652h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public F f20653i;
    public F j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f20654l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f20655m;

    public H(M3.b bVar, Handler handler) {
        this.c = bVar;
        this.f20648d = handler;
    }

    public static p146l4.q m(i0 i0Var, Object obj, long j, long j2, g0 g0Var) {
        i0Var.g(obj, g0Var);
        p157m4.b bVar = g0Var.f20801g;
        int i3 = bVar.f35860a - 1;
        while (i3 >= 0 && j != Long.MIN_VALUE) {
            bVar.a(i3).getClass();
            if (j >= 0) {
                break;
            }
            i3--;
        }
        if (i3 < 0) {
            i3 = -1;
            break;
        }
        p157m4.a aVarA = bVar.a(i3);
        int i10 = aVarA.f35856a;
        if (i10 != -1) {
            int i11 = 0;
            while (true) {
                if (i11 >= i10) {
                    i3 = -1;
                    break;
                }
                int i12 = aVarA.c[i11];
                if (i12 == 0 || i12 == 1) {
                    break;
                }
                i11++;
            }
        }
        if (i3 == -1) {
            return new p146l4.q(j2, g0Var.b(j), obj);
        }
        return new p146l4.q(obj, i3, g0Var.c(i3), j2, -1);
    }

    public final F a() {
        F f10 = this.f20652h;
        if (f10 == null) {
            return null;
        }
        if (f10 == this.f20653i) {
            this.f20653i = f10.f20634l;
        }
        f10.f();
        int i3 = this.k - 1;
        this.k = i3;
        if (i3 == 0) {
            this.j = null;
            F f11 = this.f20652h;
            this.f20654l = f11.f20627b;
            this.f20655m = f11.f20630f.f20638a.f35605d;
        }
        this.f20652h = this.f20652h.f20634l;
        j();
        return this.f20652h;
    }

    public final void b() {
        if (this.k == 0) {
            return;
        }
        F f10 = this.f20652h;
        AbstractC0166a.j(f10);
        this.f20654l = f10.f20627b;
        this.f20655m = f10.f20630f.f20638a.f35605d;
        while (f10 != null) {
            f10.f();
            f10 = f10.f20634l;
        }
        this.f20652h = null;
        this.j = null;
        this.f20653i = null;
        this.k = 0;
        j();
    }

    public final G c(i0 i0Var, F f10, long j) {
        i0 i0Var2;
        g0 g0Var;
        Object obj;
        long j2;
        long j3;
        G g3 = f10.f20630f;
        long j9 = f10.f20637o;
        long j10 = g3.f20641e;
        p146l4.q qVar = g3.f20638a;
        long j11 = (j9 + j10) - j;
        boolean z10 = g3.f20643g;
        g0 g0Var2 = this.f20646a;
        if (z10) {
            long j12 = 0;
            int iD = i0Var.d(i0Var.b(qVar.f35603a), this.f20646a, this.f20647b, this.f20650f, this.f20651g);
            if (iD == -1) {
                return null;
            }
            int i3 = i0Var.f(iD, g0Var2, true).c;
            Object obj2 = g0Var2.f20797b;
            long j13 = qVar.f35605d;
            if (i0Var.m(i3, this.f20647b, 0L).f20822n == iD) {
                Pair pairJ = i0Var.j(this.f20647b, this.f20646a, i3, -9223372036854775807L, Math.max(0L, j11));
                if (pairJ == null) {
                    return null;
                }
                Object obj3 = pairJ.first;
                long jLongValue = ((Long) pairJ.second).longValue();
                F f11 = f10.f20634l;
                if (f11 == null || !f11.f20627b.equals(obj3)) {
                    j3 = this.f20649e;
                    this.f20649e = 1 + j3;
                } else {
                    j3 = f11.f20630f.f20638a.f35605d;
                }
                j13 = j3;
                obj = obj3;
                j2 = jLongValue;
                j12 = -9223372036854775807L;
            } else {
                obj = obj2;
                j2 = 0;
            }
            return d(i0Var, m(i0Var, obj, j2, j13, this.f20646a), j12, j2);
        }
        Object obj4 = qVar.f35603a;
        int i10 = qVar.f35606e;
        i0Var.g(obj4, g0Var2);
        if (!qVar.a()) {
            int iC = g0Var2.c(i10);
            if (iC != g0Var2.f20801g.a(i10).f35856a) {
                return e(i0Var, qVar.f35603a, qVar.f35606e, iC, g3.f20641e, qVar.f35605d);
            }
            i0Var.g(obj4, g0Var2);
            g0Var2.f20801g.a(i10).getClass();
            g0Var2.f20801g.a(i10).getClass();
            return f(i0Var, qVar.f35603a, 0L, g3.f20641e, qVar.f35605d);
        }
        int i11 = qVar.f35604b;
        int i12 = g0Var2.f20801g.a(i11).f35856a;
        if (i12 == -1) {
            return null;
        }
        int iA = g0Var2.f20801g.a(i11).a(qVar.c);
        if (iA < i12) {
            return e(i0Var, qVar.f35603a, i11, iA, g3.c, qVar.f35605d);
        }
        long jLongValue2 = g3.c;
        if (jLongValue2 == -9223372036854775807L) {
            i0Var2 = i0Var;
            Pair pairJ2 = i0Var2.j(this.f20647b, g0Var2, g0Var2.c, -9223372036854775807L, Math.max(0L, j11));
            g0Var = g0Var2;
            if (pairJ2 == null) {
                return null;
            }
            jLongValue2 = ((Long) pairJ2.second).longValue();
        } else {
            i0Var2 = i0Var;
            g0Var = g0Var2;
        }
        int i13 = qVar.f35604b;
        i0Var2.g(obj4, g0Var);
        g0Var.f20801g.a(i13).getClass();
        g0Var.f20801g.a(i13).getClass();
        return f(i0Var2, qVar.f35603a, Math.max(0L, jLongValue2), g3.c, qVar.f35605d);
    }

    public final G d(i0 i0Var, p146l4.q qVar, long j, long j2) {
        i0Var.g(qVar.f35603a, this.f20646a);
        return qVar.a() ? e(i0Var, qVar.f35603a, qVar.f35604b, qVar.c, j, qVar.f35605d) : f(i0Var, qVar.f35603a, j2, j, qVar.f35605d);
    }

    public final G e(i0 i0Var, Object obj, int i3, int i10, long j, long j2) {
        p146l4.q qVar = new p146l4.q(obj, i3, i10, j2, -1);
        g0 g0Var = this.f20646a;
        long jA = i0Var.g(obj, g0Var).a(i3, i10);
        if (i10 == g0Var.c(i3)) {
            g0Var.f20801g.getClass();
        }
        g0Var.d(i3);
        long jMax = 0;
        if (jA != -9223372036854775807L && 0 >= jA) {
            jMax = Math.max(0L, jA - 1);
        }
        return new G(qVar, jMax, j, -9223372036854775807L, jA, false, false, false, false);
    }

    public final G f(i0 i0Var, Object obj, long j, long j2, long j3) {
        long j9;
        long jMax = j;
        g0 g0Var = this.f20646a;
        i0Var.g(obj, g0Var);
        int iB = g0Var.b(jMax);
        p146l4.q qVar = new p146l4.q(j3, iB, obj);
        boolean z10 = !qVar.a() && iB == -1;
        boolean zI = i(i0Var, qVar);
        boolean zH = h(i0Var, qVar, z10);
        if (iB != -1) {
            g0Var.d(iB);
        }
        if (iB != -1) {
            g0Var.f20801g.a(iB).getClass();
            j9 = 0;
        } else {
            j9 = -9223372036854775807L;
        }
        long j10 = (j9 == -9223372036854775807L || j9 == Long.MIN_VALUE) ? g0Var.f20798d : j9;
        if (j10 != -9223372036854775807L && jMax >= j10) {
            jMax = Math.max(0L, j10 - 1);
        }
        return new G(qVar, jMax, j2, j9, j10, false, z10, zI, zH);
    }

    public final G g(i0 i0Var, G g3) {
        long j;
        long jA;
        p146l4.q qVar = g3.f20638a;
        boolean zA = qVar.a();
        int i3 = qVar.f35606e;
        boolean z10 = !zA && i3 == -1;
        int i10 = qVar.f35604b;
        boolean zI = i(i0Var, qVar);
        boolean zH = h(i0Var, qVar, z10);
        Object obj = qVar.f35603a;
        g0 g0Var = this.f20646a;
        i0Var.g(obj, g0Var);
        if (qVar.a() || i3 == -1) {
            j = -9223372036854775807L;
        } else {
            g0Var.f20801g.a(i3).getClass();
            j = 0;
        }
        if (qVar.a()) {
            jA = g0Var.a(i10, qVar.c);
        } else {
            jA = (j == -9223372036854775807L || j == Long.MIN_VALUE) ? g0Var.f20798d : j;
        }
        if (qVar.a()) {
            g0Var.d(i10);
        } else if (i3 != -1) {
            g0Var.d(i3);
        }
        return new G(qVar, g3.f20639b, g3.c, j, jA, false, z10, zI, zH);
    }

    public final boolean h(i0 i0Var, p146l4.q qVar, boolean z10) {
        int iB = i0Var.b(qVar.f35603a);
        if (!i0Var.m(i0Var.f(iB, this.f20646a, false).c, this.f20647b, 0L).f20818h) {
            if (i0Var.d(iB, this.f20646a, this.f20647b, this.f20650f, this.f20651g) == -1 && z10) {
                return true;
            }
        }
        return false;
    }

    public final boolean i(i0 i0Var, p146l4.q qVar) {
        boolean z10 = !qVar.a() && qVar.f35606e == -1;
        Object obj = qVar.f35603a;
        if (z10) {
            if (i0Var.m(i0Var.g(obj, this.f20646a).c, this.f20647b, 0L).f20823o == i0Var.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void j() {
        if (this.c != null) {
            C1196c1 c1196c1Builder = ImmutableList.builder();
            for (F f10 = this.f20652h; f10 != null; f10 = f10.f20634l) {
                c1196c1Builder.d(f10.f20630f.f20638a);
            }
            F f11 = this.f20653i;
            this.f20648d.post(new D4.t(9, this, c1196c1Builder, f11 == null ? null : f11.f20630f.f20638a));
        }
    }

    public final boolean k(F f10) {
        boolean z10 = false;
        AbstractC0166a.i(f10 != null);
        if (f10.equals(this.j)) {
            return false;
        }
        this.j = f10;
        while (true) {
            f10 = f10.f20634l;
            if (f10 == null) {
                break;
            }
            if (f10 == this.f20653i) {
                this.f20653i = this.f20652h;
                z10 = true;
            }
            f10.f();
            this.k--;
        }
        F f11 = this.j;
        if (f11.f20634l != null) {
            f11.b();
            f11.f20634l = null;
            f11.c();
        }
        j();
        return z10;
    }

    public final p146l4.q l(i0 i0Var, Object obj, long j) {
        long j2;
        int iB;
        g0 g0Var = this.f20646a;
        int i3 = i0Var.g(obj, g0Var).c;
        Object obj2 = this.f20654l;
        if (obj2 == null || (iB = i0Var.b(obj2)) == -1 || i0Var.f(iB, g0Var, false).c != i3) {
            for (F f10 = this.f20652h; f10 != null; f10 = f10.f20634l) {
                if (f10.f20627b.equals(obj)) {
                    j2 = f10.f20630f.f20638a.f35605d;
                }
            }
            for (F f11 = this.f20652h; f11 != null; f11 = f11.f20634l) {
                int iB2 = i0Var.b(f11.f20627b);
                if (iB2 != -1 && i0Var.f(iB2, g0Var, false).c == i3) {
                    j2 = f11.f20630f.f20638a.f35605d;
                }
            }
            j2 = this.f20649e;
            this.f20649e = 1 + j2;
            if (this.f20652h == null) {
                this.f20654l = obj;
                this.f20655m = j2;
            }
        } else {
            j2 = this.f20655m;
        }
        return m(i0Var, obj, j, j2, this.f20646a);
    }

    public final boolean n(i0 i0Var) {
        i0 i0Var2;
        F f10;
        F f11 = this.f20652h;
        if (f11 == null) {
            return true;
        }
        int iB = i0Var.b(f11.f20627b);
        while (true) {
            i0Var2 = i0Var;
            iB = i0Var2.d(iB, this.f20646a, this.f20647b, this.f20650f, this.f20651g);
            while (true) {
                f10 = f11.f20634l;
                if (f10 == null || f11.f20630f.f20643g) {
                    break;
                }
                f11 = f10;
            }
            if (iB == -1 || f10 == null || i0Var2.b(f10.f20627b) != iB) {
                break;
            }
            f11 = f10;
            i0Var = i0Var2;
        }
        boolean zK = k(f11);
        f11.f20630f = g(i0Var2, f11.f20630f);
        return !zK;
    }

    public final boolean o(i0 i0Var, long j, long j2) {
        boolean zK;
        G g3;
        F f10 = this.f20652h;
        F f11 = null;
        while (f10 != null) {
            G g10 = f10.f20630f;
            if (f11 != null) {
                G gC = c(i0Var, f11, j);
                if (gC == null) {
                    zK = k(f11);
                } else if (g10.f20639b == gC.f20639b && g10.f20638a.equals(gC.f20638a)) {
                    g3 = gC;
                } else {
                    zK = k(f11);
                }
                return !zK;
            }
            g3 = g(i0Var, g10);
            long j3 = g3.f20641e;
            f10.f20630f = g3.a(g10.c);
            long j9 = g10.f20641e;
            if (j9 == -9223372036854775807L || j9 == j3) {
                f11 = f10;
                f10 = f10.f20634l;
            } else {
                f10.h();
                boolean z10 = f10 == this.f20653i && !f10.f20630f.f20642f && (j2 == Long.MIN_VALUE || j2 >= ((j3 > (-9223372036854775807L) ? 1 : (j3 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : f10.f20637o + j3));
                if (k(f10) || z10) {
                    return false;
                }
            }
        }
        return true;
    }
}
