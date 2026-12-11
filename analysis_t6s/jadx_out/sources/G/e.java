package G;

import C4.u;
import android.graphics.Paint;
import androidx.compose.ui.graphics.AbstractC0734q;
import androidx.compose.ui.graphics.AbstractC0738v;
import androidx.compose.ui.graphics.C;
import androidx.compose.ui.graphics.F;
import androidx.compose.ui.graphics.InterfaceC0735s;
import androidx.compose.ui.graphics.M;
import androidx.compose.ui.node.D;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface e extends T.b {
    static void D(D d10, AbstractC0734q abstractC0734q, long j, long j2, float f10, float f11, int i3) {
        if ((i3 & 64) != 0) {
            f11 = 1.0f;
        }
        b bVar = d10.f11578a;
        InterfaceC0735s interfaceC0735s = bVar.f2092a.c;
        u uVarF = bVar.f2094d;
        if (uVarF == null) {
            uVarF = C.f();
            uVarF.y(1);
            bVar.f2094d = uVarF;
        }
        Paint paint = (Paint) uVarF.f638b;
        if (abstractC0734q != null) {
            abstractC0734q.a(f11, bVar.c(), uVarF);
        } else if (paint.getAlpha() / 255.0f != f11) {
            uVarF.l(f11);
        }
        if (!kotlin.jvm.internal.h.b((AbstractC0738v) uVarF.f639d, null)) {
            uVarF.q(null);
        }
        if (uVarF.c != 3) {
            uVarF.o(3);
        }
        if (paint.getStrokeWidth() != f10) {
            uVarF.x(f10);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        if (uVarF.g() != 0) {
            uVarF.u(0);
        }
        if (uVarF.h() != 0) {
            uVarF.v(0);
        }
        if (!paint.isFilterBitmap()) {
            uVarF.s(1);
        }
        interfaceC0735s.c(j, j2, uVarF);
    }

    static void E(e eVar, F f10, long j, long j2, long j3, float f11, AbstractC0738v abstractC0738v, int i3, int i10) {
        eVar.G(f10, (i10 & 2) != 0 ? T.i.f4791b : j, j2, T.i.f4791b, (i10 & 16) != 0 ? j2 : j3, (i10 & 32) != 0 ? 1.0f : f11, abstractC0738v, (i10 & 512) != 0 ? 1 : i3);
    }

    static void M(e eVar, long j, float f10, float f11, long j2, long j3, float f12, i iVar, int i3) {
        eVar.I(j, f10, f11, j2, j3, (i3 & 64) != 0 ? 1.0f : f12, iVar);
    }

    static /* synthetic */ void Q(e eVar, long j, float f10, long j2, f fVar, int i3, int i10) {
        if ((i10 & 4) != 0) {
            j2 = eVar.t0();
        }
        eVar.l0(j, f10, j2, (i10 & 16) != 0 ? h.f2096a : fVar, (i10 & 64) != 0 ? 3 : i3);
    }

    static void V(D d10, AbstractC0734q abstractC0734q, long j, long j2, long j3, f fVar, int i3) {
        long j9 = (i3 & 2) != 0 ? F.c.f1550b : j;
        long jD0 = (i3 & 4) != 0 ? d0(d10.f11578a.c(), j9) : j2;
        f fVar2 = (i3 & 32) != 0 ? h.f2096a : fVar;
        b bVar = d10.f11578a;
        bVar.f2092a.c.b(F.c.d(j9), F.c.e(j9), F.f.d(jD0) + F.c.d(j9), F.f.b(jD0) + F.c.e(j9), F.a.b(j3), F.a.c(j3), bVar.d(abstractC0734q, fVar2, 1.0f, null, 3, 1));
    }

    static void Y(D d10, F f10, AbstractC0738v abstractC0738v) {
        long j = F.c.f1550b;
        b bVar = d10.f11578a;
        bVar.f2092a.c.j(f10, j, bVar.d(null, h.f2096a, 1.0f, abstractC0738v, 3, 1));
    }

    static long d0(long j, long j2) {
        return com.bumptech.glide.d.a(F.f.d(j) - F.c.d(j2), F.f.b(j) - F.c.e(j2));
    }

    static /* synthetic */ void g0(e eVar, M m2, AbstractC0734q abstractC0734q, float f10, i iVar, int i3) {
        if ((i3 & 4) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        f fVar = iVar;
        if ((i3 & 8) != 0) {
            fVar = h.f2096a;
        }
        eVar.o(m2, abstractC0734q, f11, fVar, (i3 & 32) != 0 ? 3 : 0);
    }

    static void m0(e eVar, long j, long j2, long j3, float f10, int i3) {
        long j9 = (i3 & 2) != 0 ? F.c.f1550b : j2;
        eVar.X(j, j9, (i3 & 4) != 0 ? d0(eVar.c(), j9) : j3, (i3 & 8) != 0 ? 1.0f : f10, h.f2096a, (i3 & 64) != 0 ? 3 : 0);
    }

    static /* synthetic */ void s0(e eVar, M m2, long j, float f10, i iVar, int i3) {
        if ((i3 & 4) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        f fVar = iVar;
        if ((i3 & 8) != 0) {
            fVar = h.f2096a;
        }
        eVar.r0(m2, j, f11, fVar);
    }

    static void w(e eVar, long j, long j2, long j3, long j9, f fVar, int i3) {
        eVar.g(j, (i3 & 2) != 0 ? F.c.f1550b : j2, j3, j9, fVar);
    }

    void G(F f10, long j, long j2, long j3, long j9, float f11, AbstractC0738v abstractC0738v, int i3);

    void I(long j, float f10, float f11, long j2, long j3, float f12, f fVar);

    void X(long j, long j2, long j3, float f10, f fVar, int i3);

    default long c() {
        return n0().F0();
    }

    void g(long j, long j2, long j3, long j9, f fVar);

    LayoutDirection getLayoutDirection();

    void l0(long j, float f10, long j2, f fVar, int i3);

    A3.a n0();

    void o(M m2, AbstractC0734q abstractC0734q, float f10, f fVar, int i3);

    void r0(M m2, long j, float f10, f fVar);

    default long t0() {
        return com.bumptech.glide.d.E(n0().F0());
    }

    void z0(long j, long j2, long j3, float f10, int i3, int i10);
}
