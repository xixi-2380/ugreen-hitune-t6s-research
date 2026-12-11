package G;

import C4.u;
import android.graphics.Paint;
import android.graphics.Shader;
import androidx.compose.ui.graphics.AbstractC0734q;
import androidx.compose.ui.graphics.AbstractC0738v;
import androidx.compose.ui.graphics.C;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.graphics.F;
import androidx.compose.ui.graphics.InterfaceC0735s;
import androidx.compose.ui.graphics.M;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f2092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A3.a f2093b;
    public u c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u f2094d;

    public b() {
        LayoutDirection layoutDirection = LayoutDirection.Ltr;
        g gVar = new g();
        long j = F.f.f1565b;
        a aVar = new a();
        aVar.f2089a = d.f2095a;
        aVar.f2090b = layoutDirection;
        aVar.c = gVar;
        aVar.f2091d = j;
        this.f2092a = aVar;
        this.f2093b = new A3.a(this);
    }

    public static u a(b bVar, long j, f fVar, float f10, int i3) {
        u uVarE = bVar.e(fVar);
        Paint paint = (Paint) uVarE.f638b;
        if (f10 != 1.0f) {
            j = C0737u.b(C0737u.d(j) * f10, j);
        }
        if (!C0737u.c(((long) paint.getColor()) << 32, j)) {
            uVarE.p(j);
        }
        if (((Shader) uVarE.f640e) != null) {
            uVarE.t(null);
        }
        if (!kotlin.jvm.internal.h.b((AbstractC0738v) uVarE.f639d, null)) {
            uVarE.q(null);
        }
        if (uVarE.c != i3) {
            uVarE.o(i3);
        }
        if (paint.isFilterBitmap()) {
            return uVarE;
        }
        uVarE.s(1);
        return uVarE;
    }

    @Override // G.e
    public final void G(F f10, long j, long j2, long j3, long j9, float f11, AbstractC0738v abstractC0738v, int i3) {
        this.f2092a.c.e(f10, j, j2, j3, j9, d(null, h.f2096a, f11, abstractC0738v, 3, i3));
    }

    @Override // G.e
    public final void I(long j, float f10, float f11, long j2, long j3, float f12, f fVar) {
        this.f2092a.c.k(F.c.d(j2), F.c.e(j2), F.f.d(j3) + F.c.d(j2), F.f.b(j3) + F.c.e(j2), f10, f11, a(this, j, fVar, f12, 3));
    }

    @Override // G.e
    public final void X(long j, long j2, long j3, float f10, f fVar, int i3) {
        this.f2092a.c.s(F.c.d(j2), F.c.e(j2), F.f.d(j3) + F.c.d(j2), F.f.b(j3) + F.c.e(j2), a(this, j, fVar, f10, i3));
    }

    @Override // T.b
    public final float b() {
        return this.f2092a.f2089a.b();
    }

    public final u d(AbstractC0734q abstractC0734q, f fVar, float f10, AbstractC0738v abstractC0738v, int i3, int i10) {
        u uVarE = e(fVar);
        Paint paint = (Paint) uVarE.f638b;
        if (abstractC0734q != null) {
            abstractC0734q.a(f10, c(), uVarE);
        } else {
            if (((Shader) uVarE.f640e) != null) {
                uVarE.t(null);
            }
            long color = ((long) paint.getColor()) << 32;
            long j = C0737u.f11260b;
            if (!C0737u.c(color, j)) {
                uVarE.p(j);
            }
            if (paint.getAlpha() / 255.0f != f10) {
                uVarE.l(f10);
            }
        }
        if (!kotlin.jvm.internal.h.b((AbstractC0738v) uVarE.f639d, abstractC0738v)) {
            uVarE.q(abstractC0738v);
        }
        if (uVarE.c != i3) {
            uVarE.o(i3);
        }
        if (paint.isFilterBitmap() == i10) {
            return uVarE;
        }
        uVarE.s(i10);
        return uVarE;
    }

    public final u e(f fVar) {
        if (kotlin.jvm.internal.h.b(fVar, h.f2096a)) {
            u uVar = this.c;
            if (uVar != null) {
                return uVar;
            }
            u uVarF = C.f();
            uVarF.y(0);
            this.c = uVarF;
            return uVarF;
        }
        if (!(fVar instanceof i)) {
            throw new NoWhenBranchMatchedException();
        }
        u uVarF2 = this.f2094d;
        if (uVarF2 == null) {
            uVarF2 = C.f();
            uVarF2.y(1);
            this.f2094d = uVarF2;
        }
        Paint paint = (Paint) uVarF2.f638b;
        float strokeWidth = paint.getStrokeWidth();
        i iVar = (i) fVar;
        float f10 = iVar.f2097a;
        if (strokeWidth != f10) {
            uVarF2.x(f10);
        }
        int iG = uVarF2.g();
        int i3 = iVar.c;
        if (iG != i3) {
            uVarF2.u(i3);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f11 = iVar.f2098b;
        if (strokeMiter != f11) {
            paint.setStrokeMiter(f11);
        }
        int iH = uVarF2.h();
        int i10 = iVar.f2099d;
        if (iH == i10) {
            return uVarF2;
        }
        uVarF2.v(i10);
        return uVarF2;
    }

    @Override // G.e
    public final void g(long j, long j2, long j3, long j9, f fVar) {
        this.f2092a.c.b(F.c.d(j2), F.c.e(j2), F.f.d(j3) + F.c.d(j2), F.f.b(j3) + F.c.e(j2), F.a.b(j9), F.a.c(j9), a(this, j, fVar, 1.0f, 3));
    }

    @Override // G.e
    public final LayoutDirection getLayoutDirection() {
        return this.f2092a.f2090b;
    }

    @Override // T.b
    public final float i0() {
        return this.f2092a.f2089a.i0();
    }

    @Override // G.e
    public final void l0(long j, float f10, long j2, f fVar, int i3) {
        this.f2092a.c.q(f10, j2, a(this, j, fVar, 1.0f, i3));
    }

    @Override // G.e
    public final A3.a n0() {
        return this.f2093b;
    }

    @Override // G.e
    public final void o(M m2, AbstractC0734q abstractC0734q, float f10, f fVar, int i3) {
        this.f2092a.c.r(m2, d(abstractC0734q, fVar, f10, null, i3, 1));
    }

    @Override // G.e
    public final void r0(M m2, long j, float f10, f fVar) {
        this.f2092a.c.r(m2, a(this, j, fVar, f10, 3));
    }

    @Override // G.e
    public final void z0(long j, long j2, long j3, float f10, int i3, int i10) {
        InterfaceC0735s interfaceC0735s = this.f2092a.c;
        u uVarF = this.f2094d;
        if (uVarF == null) {
            uVarF = C.f();
            uVarF.y(1);
            this.f2094d = uVarF;
        }
        u uVar = uVarF;
        Paint paint = (Paint) uVar.f638b;
        if (!C0737u.c(((long) paint.getColor()) << 32, j)) {
            uVar.p(j);
        }
        if (((Shader) uVar.f640e) != null) {
            uVar.t(null);
        }
        if (!kotlin.jvm.internal.h.b((AbstractC0738v) uVar.f639d, null)) {
            uVar.q(null);
        }
        if (uVar.c != i10) {
            uVar.o(i10);
        }
        if (paint.getStrokeWidth() != f10) {
            uVar.x(f10);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        if (uVar.g() != i3) {
            uVar.u(i3);
        }
        if (uVar.h() != 0) {
            uVar.v(0);
        }
        if (!paint.isFilterBitmap()) {
            uVar.s(1);
        }
        interfaceC0735s.c(j2, j3, uVar);
    }
}
