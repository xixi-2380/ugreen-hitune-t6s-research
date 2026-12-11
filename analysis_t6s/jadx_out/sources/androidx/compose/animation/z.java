package androidx.compose.animation;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.InterfaceC0394w;
import androidx.compose.animation.core.T;
import androidx.compose.animation.core.W;
import androidx.compose.runtime.Q0;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.layout.U;
import androidx.compose.ui.layout.V;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class z extends H {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public W f8311n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public androidx.compose.animation.core.S f8312o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public androidx.compose.animation.core.S f8313p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public androidx.compose.animation.core.S f8314q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public A f8315r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public C f8316s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public t f8317t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f8318u = AbstractC0410p.f8292a;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public androidx.compose.ui.e f8319v;
    public final Function1 w;
    public final Function1 x;

    public z(W w, androidx.compose.animation.core.S s10, androidx.compose.animation.core.S s11, androidx.compose.animation.core.S s12, A a2, C c, t tVar) {
        this.f8311n = w;
        this.f8312o = s10;
        this.f8313p = s11;
        this.f8314q = s12;
        this.f8315r = a2;
        this.f8316s = c;
        this.f8317t = tVar;
        kotlin.reflect.full.a.b(0, 0, 15);
        this.w = new Function1() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$sizeTransitionSpec$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final InterfaceC0394w invoke(T t3) {
                EnterExitState enterExitState = EnterExitState.PreEnter;
                EnterExitState enterExitState2 = EnterExitState.Visible;
                InterfaceC0394w interfaceC0394w = null;
                if (t3.c(enterExitState, enterExitState2)) {
                    C0411q c0411q = ((B) this.this$0.f8315r).f8098b.c;
                    if (c0411q != null) {
                        interfaceC0394w = c0411q.c;
                    }
                } else if (t3.c(enterExitState2, EnterExitState.PostExit)) {
                    C0411q c0411q2 = ((D) this.this$0.f8316s).c.c;
                    if (c0411q2 != null) {
                        interfaceC0394w = c0411q2.c;
                    }
                } else {
                    interfaceC0394w = x.f8309d;
                }
                return interfaceC0394w == null ? x.f8309d : interfaceC0394w;
            }
        };
        this.x = new Function1() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$slideSpec$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final InterfaceC0394w invoke(T t3) {
                InterfaceC0394w interfaceC0394w;
                InterfaceC0394w interfaceC0394w2;
                EnterExitState enterExitState = EnterExitState.PreEnter;
                EnterExitState enterExitState2 = EnterExitState.Visible;
                if (t3.c(enterExitState, enterExitState2)) {
                    O o3 = ((B) this.this$0.f8315r).f8098b.f8120b;
                    return (o3 == null || (interfaceC0394w2 = o3.f8116b) == null) ? x.c : interfaceC0394w2;
                }
                if (!t3.c(enterExitState2, EnterExitState.PostExit)) {
                    return x.c;
                }
                O o5 = ((D) this.this$0.f8316s).c.f8120b;
                return (o5 == null || (interfaceC0394w = o5.f8116b) == null) ? x.c : interfaceC0394w;
            }
        };
    }

    @Override // androidx.compose.ui.o
    public final void F0() {
        this.f8318u = AbstractC0410p.f8292a;
    }

    public final androidx.compose.ui.e M0() {
        if (this.f8311n.c().c(EnterExitState.PreEnter, EnterExitState.Visible)) {
            C0411q c0411q = ((B) this.f8315r).f8098b.c;
            if (c0411q != null) {
                return c0411q.f8293a;
            }
            C0411q c0411q2 = ((D) this.f8316s).c.c;
            if (c0411q2 != null) {
                return c0411q2.f8293a;
            }
            return null;
        }
        C0411q c0411q3 = ((D) this.f8316s).c.c;
        if (c0411q3 != null) {
            return c0411q3.f8293a;
        }
        C0411q c0411q4 = ((B) this.f8315r).f8098b.c;
        if (c0411q4 != null) {
            return c0411q4.f8293a;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ad  */
    @Override // androidx.compose.ui.node.InterfaceC0788u
    public final androidx.compose.ui.layout.I t(androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2) {
        final c0 c0Var;
        long j3;
        long jA;
        androidx.compose.animation.core.Q qA = null;
        if (this.f8311n.b() == this.f8311n.c.getValue()) {
            this.f8319v = null;
        } else if (this.f8319v == null) {
            androidx.compose.ui.e eVarM0 = M0();
            if (eVarM0 == null) {
                eVarM0 = androidx.compose.ui.b.f11017a;
            }
            this.f8319v = eVarM0;
        }
        if (j.F()) {
            final V vC = g3.C(j2);
            long jA2 = F0.a.a(vC.f11483a, vC.f11484b);
            this.f8318u = jA2;
            return j.S((int) (jA2 >> 32), (int) (jA2 & 4294967295L), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((U) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(U u3) {
                    U.d(u3, vC, 0, 0);
                }
            });
        }
        t tVar = this.f8317t;
        androidx.compose.animation.core.S s10 = tVar.f8299a;
        androidx.compose.animation.core.S s11 = tVar.f8300b;
        W w = tVar.c;
        final A a2 = tVar.f8301d;
        final C c = tVar.f8302e;
        androidx.compose.animation.core.S s12 = tVar.f8303f;
        final androidx.compose.animation.core.Q qA2 = s10 != null ? s10.a(new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$alpha$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final InterfaceC0394w invoke(T t3) {
                InterfaceC0394w interfaceC0394w;
                InterfaceC0394w interfaceC0394w2;
                EnterExitState enterExitState = EnterExitState.PreEnter;
                EnterExitState enterExitState2 = EnterExitState.Visible;
                if (t3.c(enterExitState, enterExitState2)) {
                    E e10 = ((B) a2).f8098b.f8119a;
                    return (e10 == null || (interfaceC0394w2 = e10.f8102b) == null) ? x.f8308b : interfaceC0394w2;
                }
                if (!t3.c(enterExitState2, EnterExitState.PostExit)) {
                    return x.f8308b;
                }
                E e11 = ((D) c).c.f8119a;
                return (e11 == null || (interfaceC0394w = e11.f8102b) == null) ? x.f8308b : interfaceC0394w;
            }
        }, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$alpha$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Float invoke(EnterExitState enterExitState) {
                int i3 = u.f8304a[enterExitState.ordinal()];
                float f10 = 1.0f;
                if (i3 != 1) {
                    if (i3 == 2) {
                        E e10 = ((B) a2).f8098b.f8119a;
                        if (e10 != null) {
                            f10 = e10.f8101a;
                        }
                    } else {
                        if (i3 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        E e11 = ((D) c).c.f8119a;
                        if (e11 != null) {
                            f10 = e11.f8101a;
                        }
                    }
                }
                return Float.valueOf(f10);
            }
        }) : null;
        final androidx.compose.animation.core.Q qA3 = s11 != null ? s11.a(new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$scale$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final InterfaceC0394w invoke(T t3) {
                EnterExitState enterExitState = EnterExitState.PreEnter;
                EnterExitState enterExitState2 = EnterExitState.Visible;
                if (t3.c(enterExitState, enterExitState2)) {
                    J j9 = ((B) a2).f8098b.f8121d;
                    return j9 != null ? j9.c : x.f8308b;
                }
                if (!t3.c(enterExitState2, EnterExitState.PostExit)) {
                    return x.f8308b;
                }
                J j10 = ((D) c).c.f8121d;
                return j10 != null ? j10.c : x.f8308b;
            }
        }, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$scale$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Float invoke(EnterExitState enterExitState) {
                int i3 = v.f8305a[enterExitState.ordinal()];
                float f10 = 1.0f;
                if (i3 != 1) {
                    if (i3 == 2) {
                        J j9 = ((B) a2).f8098b.f8121d;
                        if (j9 != null) {
                            f10 = j9.f8112a;
                        }
                    } else {
                        if (i3 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        J j10 = ((D) c).c.f8121d;
                        if (j10 != null) {
                            f10 = j10.f8112a;
                        }
                    }
                }
                return Float.valueOf(f10);
            }
        }) : null;
        if (w.b() == EnterExitState.PreEnter) {
            J j9 = ((B) a2).f8098b.f8121d;
            if (j9 != null) {
                c0Var = new c0(j9.f8113b);
            } else {
                J j10 = ((D) c).c.f8121d;
                if (j10 != null) {
                    c0Var = new c0(j10.f8113b);
                } else {
                    c0Var = null;
                }
            }
        } else {
            J j11 = ((D) c).c.f8121d;
            if (j11 != null) {
                c0Var = new c0(j11.f8113b);
            } else {
                J j12 = ((B) a2).f8098b.f8121d;
                if (j12 != null) {
                    c0Var = new c0(j12.f8113b);
                } else {
                    c0Var = null;
                }
            }
        }
        final androidx.compose.animation.core.Q qA4 = s12 != null ? s12.a(new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$transformOrigin$1
            @Override // kotlin.jvm.functions.Function1
            public final InterfaceC0394w invoke(T t3) {
                return AbstractC0374b.w(7, null);
            }
        }, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$transformOrigin$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                return new c0(m20invokeLIALnN8((EnterExitState) obj));
            }

            /* JADX INFO: renamed from: invoke-LIALnN8, reason: not valid java name */
            public final long m20invokeLIALnN8(EnterExitState enterExitState) {
                c0 c0Var2;
                c0 c0Var3;
                int i3 = w.f8306a[enterExitState.ordinal()];
                if (i3 != 1) {
                    c0Var2 = null;
                    if (i3 == 2) {
                        J j13 = ((B) a2).f8098b.f8121d;
                        if (j13 != null) {
                            c0Var3 = new c0(j13.f8113b);
                        } else {
                            J j14 = ((D) c).c.f8121d;
                            if (j14 != null) {
                                c0Var3 = new c0(j14.f8113b);
                            }
                        }
                        c0Var2 = c0Var3;
                    } else {
                        if (i3 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        J j15 = ((D) c).c.f8121d;
                        if (j15 != null) {
                            c0Var3 = new c0(j15.f8113b);
                        } else {
                            J j16 = ((B) a2).f8098b.f8121d;
                            if (j16 != null) {
                                c0Var3 = new c0(j16.f8113b);
                            }
                        }
                        c0Var2 = c0Var3;
                    }
                } else {
                    c0Var2 = c0Var;
                }
                if (c0Var2 != null) {
                    return c0Var2.f11163a;
                }
                int i10 = c0.c;
                return c0.f11162b;
            }
        }) : null;
        final Function1 function1 = new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$block$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.graphics.D) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(androidx.compose.ui.graphics.D d10) {
                Q0 q3 = qA2;
                androidx.compose.ui.graphics.T t3 = (androidx.compose.ui.graphics.T) d10;
                t3.a(q3 != null ? ((Number) q3.getValue()).floatValue() : 1.0f);
                Q0 q6 = qA3;
                t3.i(q6 != null ? ((Number) q6.getValue()).floatValue() : 1.0f);
                Q0 q10 = qA3;
                t3.j(q10 != null ? ((Number) q10.getValue()).floatValue() : 1.0f);
                Q0 q11 = qA4;
                t3.q(q11 != null ? ((c0) q11.getValue()).f11163a : c0.f11162b);
            }
        };
        final V vC2 = g3.C(j2);
        long jA3 = F0.a.a(vC2.f11483a, vC2.f11484b);
        final long j13 = !T.k.a(this.f8318u, AbstractC0410p.f8292a) ? this.f8318u : jA3;
        androidx.compose.animation.core.S s13 = this.f8312o;
        if (s13 != null) {
            qA = s13.a(this.w, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$animSize$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* synthetic */ Object invoke(Object obj) {
                    return new T.k(m31invokeYEO4UFw((EnterExitState) obj));
                }

                /* JADX INFO: renamed from: invoke-YEO4UFw, reason: not valid java name */
                public final long m31invokeYEO4UFw(EnterExitState enterExitState) {
                    Function1 function2;
                    Function1 function3;
                    z zVar = this.this$0;
                    long j14 = j13;
                    zVar.getClass();
                    int i3 = y.f8310a[enterExitState.ordinal()];
                    if (i3 != 1) {
                        if (i3 == 2) {
                            C0411q c0411q = ((B) zVar.f8315r).f8098b.c;
                            if (c0411q != null && (function2 = c0411q.f8294b) != null) {
                                return ((T.k) function2.invoke(new T.k(j14))).f4796a;
                            }
                        } else {
                            if (i3 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            C0411q c0411q2 = ((D) zVar.f8316s).c.c;
                            if (c0411q2 != null && (function3 = c0411q2.f8294b) != null) {
                                return ((T.k) function3.invoke(new T.k(j14))).f4796a;
                            }
                        }
                    }
                    return j14;
                }
            });
        }
        if (qA != null) {
            jA3 = ((T.k) qA.getValue()).f4796a;
        }
        long jK = kotlin.reflect.full.a.k(j2, jA3);
        androidx.compose.animation.core.S s14 = this.f8313p;
        final long j14 = s14 != null ? ((T.i) s14.a(new Function1() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$offsetDelta$1
            @Override // kotlin.jvm.functions.Function1
            public final InterfaceC0394w invoke(T t3) {
                return x.c;
            }
        }, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$offsetDelta$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                return new T.i(m32invokeBjo55l4((EnterExitState) obj));
            }

            /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
            public final long m32invokeBjo55l4(EnterExitState enterExitState) {
                z zVar = this.this$0;
                long j15 = j13;
                if (zVar.f8319v == null) {
                    return T.i.f4791b;
                }
                if (zVar.M0() == null) {
                    return T.i.f4791b;
                }
                if (kotlin.jvm.internal.h.b(zVar.f8319v, zVar.M0())) {
                    return T.i.f4791b;
                }
                int i3 = y.f8310a[enterExitState.ordinal()];
                if (i3 == 1) {
                    return T.i.f4791b;
                }
                if (i3 == 2) {
                    return T.i.f4791b;
                }
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                C0411q c0411q = ((D) zVar.f8316s).c.c;
                if (c0411q == null) {
                    return T.i.f4791b;
                }
                long j16 = ((T.k) c0411q.f8294b.invoke(new T.k(j15))).f4796a;
                androidx.compose.ui.e eVarM1 = zVar.M0();
                kotlin.jvm.internal.h.d(eVarM1);
                LayoutDirection layoutDirection = LayoutDirection.Ltr;
                long jA4 = ((androidx.compose.ui.i) eVarM1).a(j15, j16, layoutDirection);
                androidx.compose.ui.e eVar = zVar.f8319v;
                kotlin.jvm.internal.h.d(eVar);
                long jA5 = ((androidx.compose.ui.i) eVar).a(j15, j16, layoutDirection);
                int i10 = T.i.c;
                return ve.a.k(((int) (jA4 >> 32)) - ((int) (jA5 >> 32)), ((int) (jA4 & 4294967295L)) - ((int) (jA5 & 4294967295L)));
            }
        }).getValue()).f4792a : T.i.f4791b;
        androidx.compose.animation.core.S s15 = this.f8314q;
        if (s15 != null) {
            j3 = ((T.i) s15.a(this.x, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$slideOffset$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* synthetic */ Object invoke(Object obj) {
                    return new T.i(m33invokeBjo55l4((EnterExitState) obj));
                }

                /* JADX WARN: Type inference failed for: r0v8, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
                /* JADX WARN: Type inference failed for: r3v6, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
                /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                public final long m33invokeBjo55l4(EnterExitState enterExitState) {
                    z zVar = this.this$0;
                    long j15 = j13;
                    O o3 = ((B) zVar.f8315r).f8098b.f8120b;
                    long j16 = o3 != null ? ((T.i) o3.f8115a.invoke(new T.k(j15))).f4792a : T.i.f4791b;
                    O o5 = ((D) zVar.f8316s).c.f8120b;
                    long j17 = o5 != null ? ((T.i) o5.f8115a.invoke(new T.k(j15))).f4792a : T.i.f4791b;
                    int i3 = y.f8310a[enterExitState.ordinal()];
                    if (i3 == 1) {
                        return T.i.f4791b;
                    }
                    if (i3 == 2) {
                        return j16;
                    }
                    if (i3 == 3) {
                        return j17;
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }).getValue()).f4792a;
        } else {
            j3 = T.i.f4791b;
        }
        androidx.compose.ui.e eVar = this.f8319v;
        if (eVar != null) {
            jA = ((androidx.compose.ui.i) eVar).a(j13, jK, LayoutDirection.Ltr);
        } else {
            jA = T.i.f4791b;
        }
        int i3 = T.i.c;
        final long jK2 = ve.a.k(((int) (jA >> 32)) + ((int) (j3 >> 32)), ((int) (jA & 4294967295L)) + ((int) (j3 & 4294967295L)));
        return j.S((int) (jK >> 32), (int) (jK & 4294967295L), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((U) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(U u3) {
                V v3 = vC2;
                long j15 = jK2;
                int i10 = T.i.c;
                long j16 = j14;
                Function1 function2 = function1;
                u3.getClass();
                U.j(v3, ((int) (j15 >> 32)) + ((int) (j16 >> 32)), ((int) (j15 & 4294967295L)) + ((int) (j16 & 4294967295L)), function2);
            }
        });
    }
}
