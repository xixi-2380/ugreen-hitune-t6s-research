package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.animation.Q;
import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.foundation.AbstractC0532w;
import androidx.compose.foundation.d0;
import androidx.compose.foundation.gestures.AbstractC0424e;
import androidx.compose.foundation.gestures.J;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.U;
import androidx.compose.foundation.layout.W;
import androidx.compose.foundation.lazy.layout.I;
import androidx.compose.foundation.lazy.layout.x;
import androidx.compose.foundation.lazy.layout.y;
import androidx.compose.foundation.lazy.layout.z;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.C0713x;
import androidx.compose.runtime.D;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.Q0;
import androidx.compose.runtime.R0;
import androidx.compose.runtime.T;
import androidx.compose.ui.layout.c0;
import androidx.compose.ui.platform.AbstractC0801d0;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference0Impl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static final void a(final r rVar, final Orientation orientation, final a aVar, androidx.compose.ui.p pVar, U u3, boolean z10, J j, boolean z11, float f10, float f11, final Function1 function1, InterfaceC0683j interfaceC0683j, final int i3, final int i10, final int i11) {
        U w;
        J j2;
        final boolean z12;
        r rVar2;
        float f12;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(288295126);
        androidx.compose.ui.p pVar2 = (i11 & 8) != 0 ? androidx.compose.ui.m.f11532a : pVar;
        if ((i11 & 16) != 0) {
            float f13 = 0;
            w = new W(f13, f13, f13, f13);
        } else {
            w = u3;
        }
        boolean z13 = (i11 & 32) != 0 ? false : z10;
        int i12 = i11 & 64;
        T t3 = C0681i.f10754a;
        if (i12 != 0) {
            c0691n.U(1107739818);
            androidx.compose.animation.core.r rVarA = Q.a(c0691n);
            c0691n.U(1157296644);
            boolean zF = c0691n.f(rVarA);
            Object objJ = c0691n.J();
            if (zF || objJ == t3) {
                objJ = new androidx.compose.foundation.gestures.r(rVarA);
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            c0691n.q(false);
            j2 = (androidx.compose.foundation.gestures.r) objJ;
        } else {
            j2 = j;
        }
        boolean z14 = (i11 & 128) != 0 ? true : z11;
        float f14 = (i11 & 256) != 0 ? 0 : f10;
        float f15 = (i11 & 512) != 0 ? 0 : f11;
        d0 d0VarN = AbstractC0424e.n(c0691n);
        c0691n.U(690901732);
        final InterfaceC0662b0 interfaceC0662b0N = C0663c.N(function1, c0691n);
        c0691n.U(1157296644);
        boolean zF2 = c0691n.f(rVar);
        Object objJ2 = c0691n.J();
        if (zF2 || objJ2 == t3) {
            T t8 = T.f10669d;
            final D dZ = C0663c.z(t8, new p051dc.a() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderKt$rememberStaggeredGridItemProviderLambda$1$intervalContentState$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public final c invoke() {
                    return new c((Function1) interfaceC0662b0N.getValue());
                }
            });
            final D dZ2 = C0663c.z(t8, new p051dc.a() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderKt$rememberStaggeredGridItemProviderLambda$1$itemProviderState$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public final e invoke() {
                    c cVar = (c) dZ.getValue();
                    return new e(rVar, cVar, new I((p119ic.i) ((z) rVar.f9054a.f9050h).getValue(), cVar));
                }
            });
            objJ2 = new PropertyReference0Impl(dZ2) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderKt$rememberStaggeredGridItemProviderLambda$1$1
                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.jvm.internal.PropertyReference0
                public Object get() {
                    return ((Q0) this.receiver).getValue();
                }
            };
            c0691n.d0(objJ2);
        }
        c0691n.q(false);
        kotlin.reflect.t tVar = (kotlin.reflect.t) objJ2;
        c0691n.q(false);
        c0691n.U(773894976);
        c0691n.U(-492369756);
        Object objJ3 = c0691n.J();
        if (objJ3 == t3) {
            objJ3 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n), c0691n);
        }
        c0691n.q(false);
        final kotlinx.coroutines.internal.e eVar = ((C0713x) objJ3).f10992a;
        c0691n.q(false);
        c0691n.U(-72951591);
        final U u5 = w;
        final float f16 = f15;
        boolean z15 = z13;
        final float f17 = f14;
        final kotlin.reflect.t tVar2 = tVar;
        Object[] objArr = {rVar, tVar2, u5, Boolean.valueOf(z13), orientation, new T.e(f14), new T.e(f15), aVar};
        c0691n.U(-568225417);
        boolean zF3 = false;
        for (int i13 = 0; i13 < 8; i13++) {
            zF3 |= c0691n.f(objArr[i13]);
        }
        Object objJ4 = c0691n.J();
        if (zF3 || objJ4 == t3) {
            z12 = z15;
            objJ4 = new Function2() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return m111invoke0kLqBqw((x) obj, ((T.a) obj2).f4778a);
                }

                /* JADX WARN: Type inference failed for: r1v3, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
                /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                public final k m111invoke0kLqBqw(x xVar, long j3) {
                    float fA;
                    float fD;
                    float fH;
                    AbstractC0446i.d(j3, orientation);
                    p pVar3 = (p) aVar;
                    pVar3.getClass();
                    y yVar = (y) xVar;
                    yVar.b();
                    c0 c0Var = yVar.f8965b;
                    if (pVar3.f9052a.invoke(yVar, new T.a(j3)) != null) {
                        throw new ClassCastException();
                    }
                    boolean z16 = orientation == Orientation.Vertical;
                    e eVar2 = (e) tVar2.invoke();
                    rVar.getClass();
                    r rVar3 = rVar;
                    rVar3.getClass();
                    rVar3.f9065o = eVar2.f9032b.f9030b;
                    U u9 = u5;
                    Orientation orientation2 = orientation;
                    boolean z17 = z12;
                    LayoutDirection layoutDirection = c0Var.getLayoutDirection();
                    int[] iArr = j.f9035a;
                    int i14 = iArr[orientation2.ordinal()];
                    if (i14 == 1) {
                        fA = z17 ? u9.a() : u9.d();
                    } else {
                        if (i14 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        fA = z17 ? AbstractC0451b.g(u9, layoutDirection) : AbstractC0451b.h(u9, layoutDirection);
                    }
                    int iL = c0Var.L(fA);
                    U u10 = u5;
                    Orientation orientation3 = orientation;
                    boolean z18 = z12;
                    LayoutDirection layoutDirection2 = c0Var.getLayoutDirection();
                    int i15 = iArr[orientation3.ordinal()];
                    if (i15 == 1) {
                        fD = z18 ? u10.d() : u10.a();
                    } else {
                        if (i15 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        fD = z18 ? AbstractC0451b.h(u10, layoutDirection2) : AbstractC0451b.g(u10, layoutDirection2);
                    }
                    int iL2 = c0Var.L(fD);
                    U u11 = u5;
                    Orientation orientation4 = orientation;
                    LayoutDirection layoutDirection3 = c0Var.getLayoutDirection();
                    int i16 = iArr[orientation4.ordinal()];
                    if (i16 == 1) {
                        fH = AbstractC0451b.h(u11, layoutDirection3);
                    } else {
                        if (i16 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        fH = u11.d();
                    }
                    int iL3 = c0Var.L(fH);
                    int iH = ((z16 ? T.a.h(j3) : T.a.i(j3)) - iL) - iL2;
                    long jK = z16 ? ve.a.k(iL3, iL) : ve.a.k(iL, iL3);
                    U u12 = u5;
                    int iL4 = c0Var.L(AbstractC0451b.g(u12, c0Var.getLayoutDirection()) + AbstractC0451b.h(u12, c0Var.getLayoutDirection()));
                    U u13 = u5;
                    int iL5 = c0Var.L(u13.a() + u13.d());
                    r rVar4 = rVar;
                    new i(rVar, androidx.compose.foundation.lazy.layout.t.i(eVar2, rVar4.f9068r, rVar4.f9061i), eVar2, T.a.b(kotlin.reflect.full.a.n(iL4, j3), j3, 0, kotlin.reflect.full.a.m(iL5, j3), 0, 10), z16, yVar, iH, jK, iL, iL2, z12, c0Var.L(f17), eVar);
                    throw null;
                }
            };
            tVar2 = tVar2;
            rVar2 = rVar;
            f12 = f17;
            c0691n.d0(objJ4);
        } else {
            rVar2 = rVar;
            z12 = z15;
            f12 = f17;
        }
        c0691n.q(false);
        Function2 function2 = (Function2) objJ4;
        c0691n.q(false);
        c0691n.U(1629354903);
        Boolean boolValueOf = Boolean.valueOf(z12);
        c0691n.U(511388516);
        boolean zF4 = c0691n.f(boolValueOf) | c0691n.f(rVar2);
        Object objJ5 = c0691n.J();
        if (zF4 || objJ5 == t3) {
            objJ5 = new o(rVar2);
            c0691n.d0(objJ5);
        }
        c0691n.q(false);
        c0691n.q(false);
        kotlin.reflect.t tVar3 = tVar2;
        final boolean z16 = z14;
        androidx.compose.ui.p pVarA = AbstractC0532w.a(androidx.compose.foundation.lazy.layout.t.p(pVar2.f0(rVar2.f9059g).f0(rVar2.f9060h), tVar3, (o) objJ5, orientation, z16, z12, c0691n), orientation);
        c0691n.U(-363070453);
        c0691n.U(1157296644);
        boolean zF5 = c0691n.f(rVar2);
        Object objJ6 = c0691n.J();
        if (zF5 || objJ6 == t3) {
            objJ6 = new b(rVar2);
            c0691n.d0(objJ6);
        }
        c0691n.q(false);
        c0691n.q(false);
        androidx.compose.foundation.lazy.layout.k kVar = rVar2.f9061i;
        R0 r3 = AbstractC0801d0.k;
        final boolean z17 = z12;
        final r rVar3 = rVar2;
        final J j3 = j2;
        androidx.compose.foundation.lazy.layout.t.c(tVar3, androidx.compose.foundation.gestures.W.c(androidx.compose.foundation.lazy.layout.t.o(pVarA, (b) objJ6, kVar, z17, (LayoutDirection) c0691n.k(r3), orientation, z16, c0691n).f0(d0VarN.b()), rVar3, orientation, d0VarN, z16, (((LayoutDirection) c0691n.k(r3)) != LayoutDirection.Rtl || orientation == Orientation.Vertical) ? !z17 : z17, j3, rVar2.f9067q), rVar3.k, function2, c0691n, 0, 0);
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            final androidx.compose.ui.p pVar3 = pVar2;
            final float f18 = f12;
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridKt$LazyStaggeredGrid$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i14) {
                    g.a(rVar3, orientation, aVar, pVar3, u5, z17, j3, z16, f18, f16, function1, interfaceC0683j2, C0663c.V(i3 | 1), C0663c.V(i10), i11);
                }
            };
        }
    }

    public static final r b(C0691n c0691n) {
        c0691n.U(161145796);
        final int i3 = 0;
        Object[] objArr = new Object[0];
        X1.b bVar = r.f9053t;
        c0691n.U(-1695485188);
        boolean zD = c0691n.d(0) | c0691n.d(0);
        Object objJ = c0691n.J();
        if (zD || objJ == C0681i.f10754a) {
            objJ = new p051dc.a() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridStateKt$rememberLazyStaggeredGridState$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public final r invoke() {
                    return new r(new int[]{i3}, new int[]{i3});
                }
            };
            c0691n.d0(objJ);
        }
        c0691n.q(false);
        r rVar = (r) androidx.compose.runtime.saveable.a.d(objArr, bVar, (p051dc.a) objJ, c0691n, 72, 4);
        c0691n.q(false);
        return rVar;
    }
}
