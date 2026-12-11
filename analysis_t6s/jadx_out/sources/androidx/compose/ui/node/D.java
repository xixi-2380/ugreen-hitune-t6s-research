package androidx.compose.ui.node;

import androidx.compose.ui.graphics.AbstractC0734q;
import androidx.compose.ui.graphics.AbstractC0738v;
import androidx.compose.ui.graphics.InterfaceC0735s;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class D implements G.e, G.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G.b f11578a = new G.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC0781m f11579b;

    @Override // G.e
    public final void G(androidx.compose.ui.graphics.F f10, long j, long j2, long j3, long j9, float f11, AbstractC0738v abstractC0738v, int i3) {
        this.f11578a.G(f10, j, j2, j3, j9, f11, abstractC0738v, i3);
    }

    @Override // G.e
    public final void I(long j, float f10, float f11, long j2, long j3, float f12, G.f fVar) {
        this.f11578a.I(j, f10, f11, j2, j3, f12, fVar);
    }

    @Override // T.b
    public final int L(float f10) {
        return this.f11578a.L(f10);
    }

    @Override // T.b
    public final float O(long j) {
        return this.f11578a.O(j);
    }

    @Override // G.e
    public final void X(long j, long j2, long j3, float f10, G.f fVar, int i3) {
        this.f11578a.X(j, j2, j3, f10, fVar, i3);
    }

    public final void a() {
        InterfaceC0735s interfaceC0735sB0 = this.f11578a.f2093b.B0();
        InterfaceC0778j interfaceC0778j = this.f11579b;
        kotlin.jvm.internal.h.d(interfaceC0778j);
        androidx.compose.ui.o oVar = (androidx.compose.ui.o) interfaceC0778j;
        androidx.compose.ui.o oVarE = oVar.f11757a.f11761f;
        if (oVarE != null && (oVarE.f11759d & 4) != 0) {
            while (true) {
                if (oVarE != null) {
                    int i3 = oVarE.c;
                    if ((i3 & 2) == 0) {
                        if ((i3 & 4) != 0) {
                            break;
                        } else {
                            oVarE = oVarE.f11761f;
                        }
                    }
                }
                oVarE = null;
                break;
            }
        } else {
            oVarE = null;
            break;
        }
        if (oVarE == null) {
            Y y6 = E.y(interfaceC0778j, 4);
            if (y6.O0() == oVar.f11757a) {
                y6 = y6.j;
                kotlin.jvm.internal.h.d(y6);
            }
            y6.Y0(interfaceC0735sB0);
            return;
        }
        androidx.compose.runtime.collection.d dVar = null;
        while (oVarE != null) {
            if (oVarE instanceof InterfaceC0781m) {
                InterfaceC0781m interfaceC0781m = (InterfaceC0781m) oVarE;
                Y y10 = E.y(interfaceC0781m, 4);
                long jG0 = F0.a.g0(y10.c);
                B b10 = y10.f11682i;
                b10.getClass();
                ((androidx.compose.ui.platform.r) E.B(b10)).getSharedDrawScope().d(interfaceC0735sB0, jG0, y10, interfaceC0781m);
            } else if ((oVarE.c & 4) != 0 && (oVarE instanceof AbstractC0779k)) {
                int i10 = 0;
                for (androidx.compose.ui.o oVar2 = ((AbstractC0779k) oVarE).f11733o; oVar2 != null; oVar2 = oVar2.f11761f) {
                    if ((oVar2.c & 4) != 0) {
                        i10++;
                        if (i10 == 1) {
                            oVarE = oVar2;
                        } else {
                            if (dVar == null) {
                                dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                            }
                            if (oVarE != null) {
                                dVar.b(oVarE);
                                oVarE = null;
                            }
                            dVar.b(oVar2);
                        }
                    }
                }
                if (i10 == 1) {
                }
            }
            oVarE = E.e(dVar);
        }
    }

    @Override // T.b
    public final float b() {
        return this.f11578a.b();
    }

    @Override // T.b
    public final float b0(int i3) {
        return this.f11578a.b0(i3);
    }

    @Override // G.e
    public final long c() {
        return this.f11578a.c();
    }

    @Override // T.b
    public final float c0(float f10) {
        return f10 / this.f11578a.b();
    }

    public final void d(InterfaceC0735s interfaceC0735s, long j, Y y6, InterfaceC0781m interfaceC0781m) {
        InterfaceC0781m interfaceC0781m2 = this.f11579b;
        this.f11579b = interfaceC0781m;
        LayoutDirection layoutDirection = y6.f11682i.f11573t;
        G.b bVar = this.f11578a;
        G.a aVar = bVar.f2092a;
        T.b bVar2 = aVar.f2089a;
        LayoutDirection layoutDirection2 = aVar.f2090b;
        InterfaceC0735s interfaceC0735s2 = aVar.c;
        long j2 = aVar.f2091d;
        aVar.f2089a = y6;
        aVar.f2090b = layoutDirection;
        aVar.c = interfaceC0735s;
        aVar.f2091d = j;
        interfaceC0735s.m();
        interfaceC0781m.k(this);
        interfaceC0735s.h();
        G.a aVar2 = bVar.f2092a;
        aVar2.f2089a = bVar2;
        aVar2.f2090b = layoutDirection2;
        aVar2.c = interfaceC0735s2;
        aVar2.f2091d = j2;
        this.f11579b = interfaceC0781m2;
    }

    @Override // G.e
    public final void g(long j, long j2, long j3, long j9, G.f fVar) {
        this.f11578a.g(j, j2, j3, j9, fVar);
    }

    @Override // G.e
    public final LayoutDirection getLayoutDirection() {
        return this.f11578a.f2092a.f2090b;
    }

    @Override // T.b
    public final float i0() {
        return this.f11578a.i0();
    }

    @Override // T.b
    public final float k0(float f10) {
        return this.f11578a.b() * f10;
    }

    @Override // T.b
    public final long l(float f10) {
        return this.f11578a.l(f10);
    }

    @Override // G.e
    public final void l0(long j, float f10, long j2, G.f fVar, int i3) {
        this.f11578a.l0(j, f10, j2, fVar, i3);
    }

    @Override // T.b
    public final long n(long j) {
        return this.f11578a.n(j);
    }

    @Override // G.e
    public final A3.a n0() {
        return this.f11578a.f2093b;
    }

    @Override // G.e
    public final void o(androidx.compose.ui.graphics.M m2, AbstractC0734q abstractC0734q, float f10, G.f fVar, int i3) {
        this.f11578a.o(m2, abstractC0734q, f10, fVar, i3);
    }

    @Override // T.b
    public final int q0(long j) {
        return this.f11578a.q0(j);
    }

    @Override // G.e
    public final void r0(androidx.compose.ui.graphics.M m2, long j, float f10, G.f fVar) {
        this.f11578a.r0(m2, j, f10, fVar);
    }

    @Override // G.e
    public final long t0() {
        return this.f11578a.t0();
    }

    @Override // T.b
    public final float v(long j) {
        return this.f11578a.v(j);
    }

    @Override // T.b
    public final long v0(long j) {
        return this.f11578a.v0(j);
    }

    @Override // T.b
    public final long z(float f10) {
        return this.f11578a.z(f10);
    }

    @Override // G.e
    public final void z0(long j, long j2, long j3, float f10, int i3, int i10) {
        this.f11578a.z0(j, j2, j3, f10, i3, i10);
    }
}
