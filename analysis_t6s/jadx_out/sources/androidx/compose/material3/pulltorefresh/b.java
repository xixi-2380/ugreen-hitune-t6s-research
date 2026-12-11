package androidx.compose.material3.pulltorefresh;

import androidx.appcompat.widget.d1;
import androidx.compose.animation.AbstractC0398d;
import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.foundation.layout.j0;
import androidx.compose.material3.AbstractC0599m2;
import androidx.compose.material3.AbstractC0640v0;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.runtime.x0;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.i;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.layout.H;
import androidx.compose.ui.m;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import androidx.compose.ui.p;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import p051dc.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f10395a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p249u.e f10396b = p249u.f.f37768a;

    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x0048  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:31:0x0053  */
    /* JADX WARN: Code duplicated, block: B:34:0x0059  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v6, types: [androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$1, kotlin.jvm.internal.Lambda] */
    public final void a(final d dVar, p pVar, long j, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        final p pVar2;
        final long j2;
        final p pVar3;
        C0699r0 c0699r0S;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1160852333);
        if ((i10 & 1) != 0) {
            i11 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i11 = (c0691n.f(dVar) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        int i12 = i10 & 2;
        if (i12 == 0) {
            if ((i3 & 48) == 0) {
                pVar2 = pVar;
                i11 |= c0691n.f(pVar2) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i10 & 4) == 0) {
                    j2 = j;
                    int i13 = c0691n.e(j2) ? 256 : 128;
                    i11 |= i13;
                } else {
                    j2 = j;
                }
                i11 |= i13;
            } else {
                j2 = j;
            }
            if ((i11 & 147) == 146 || !c0691n.z()) {
                c0691n.P();
                if ((i3 & 1) != 0 || c0691n.y()) {
                    if (i12 != 0) {
                        pVar3 = m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 4) != 0) {
                        j2 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                    }
                } else {
                    c0691n.N();
                    pVar3 = pVar2;
                }
                c0691n.r();
                final f fVar = (f) dVar;
                AbstractC0398d.j(Boolean.valueOf(fVar.a()), null, AbstractC0374b.x(100, 0, null, 6), null, androidx.compose.runtime.internal.b.b(c0691n, -1378661396, new o() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke(((Boolean) obj).booleanValue(), (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(boolean z10, InterfaceC0683j interfaceC0683j2, int i14) {
                        if ((i14 & 6) == 0) {
                            i14 |= ((C0691n) interfaceC0683j2).g(z10) ? 4 : 2;
                        }
                        if ((i14 & 19) == 18) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        p pVarF0 = pVar3.f0(j0.c);
                        i iVar = androidx.compose.ui.b.f11019d;
                        long j3 = j2;
                        final d dVar2 = fVar;
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        c0691n3.U(733328855);
                        H hC = AbstractC0463n.c(iVar, false, c0691n3);
                        c0691n3.U(-1323940314);
                        int i15 = c0691n3.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF0);
                        c0691n3.X();
                        if (c0691n3.f10797O) {
                            c0691n3.l(aVar);
                        } else {
                            c0691n3.g0();
                        }
                        C0663c.R(c0691n3, hC, C0775g.f11722f);
                        C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function2 = C0775g.f11723g;
                        if (c0691n3.f10797O || !h.b(c0691n3.J(), Integer.valueOf(i15))) {
                            d1.v(i15, c0691n3, i15, function2);
                        }
                        d1.w(0, aVarL, new x0(c0691n3), c0691n3, 2058660585);
                        if (z10) {
                            c0691n3.U(-1849687637);
                            AbstractC0599m2.c(c.f10397a, 0, 390, 24, j3, 0L, c0691n3, j0.l(m.f11532a, c.c));
                            c0691n3.q(false);
                        } else {
                            c0691n3.U(-1849687390);
                            c0691n3.U(-1849687301);
                            boolean zF = c0691n3.f(dVar2);
                            Object objJ = c0691n3.J();
                            if (zF || objJ == C0681i.f10754a) {
                                objJ = new p051dc.a() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$1$1$1$1
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final Float invoke() {
                                        f fVar2 = (f) dVar2;
                                        return Float.valueOf((fVar2.f10405b.k() * 0.5f) / fVar2.f10404a);
                                    }
                                };
                                c0691n3.d0(objJ);
                            }
                            c0691n3.q(false);
                            c.a((p051dc.a) objJ, j3, c0691n3, 0);
                            c0691n3.q(false);
                        }
                        d1.A(c0691n3, false, true, false, false);
                    }
                }), c0691n, 24960, 10);
                pVar2 = pVar3;
            } else {
                c0691n.N();
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$2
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
                        this.$tmp0_rcvr.a(dVar, pVar2, j2, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 48;
        pVar2 = pVar;
        if ((i3 & 384) == 0) {
            if ((i10 & 4) == 0) {
                j2 = j;
                if (c0691n.e(j2)) {
                }
                i11 |= i13;
            } else {
                j2 = j;
            }
            i11 |= i13;
        } else {
            j2 = j;
        }
        if ((i11 & 147) == 146) {
            c0691n.P();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    pVar3 = m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i10 & 4) != 0) {
                    j2 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                }
            } else {
                if (i12 != 0) {
                    pVar3 = m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i10 & 4) != 0) {
                    j2 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                }
            }
            c0691n.r();
            final d fVar2 = (f) dVar;
            AbstractC0398d.j(Boolean.valueOf(fVar2.a()), null, AbstractC0374b.x(100, 0, null, 6), null, androidx.compose.runtime.internal.b.b(c0691n, -1378661396, new o() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke(((Boolean) obj).booleanValue(), (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(boolean z10, InterfaceC0683j interfaceC0683j2, int i14) {
                    if ((i14 & 6) == 0) {
                        i14 |= ((C0691n) interfaceC0683j2).g(z10) ? 4 : 2;
                    }
                    if ((i14 & 19) == 18) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    p pVarF0 = pVar3.f0(j0.c);
                    i iVar = androidx.compose.ui.b.f11019d;
                    long j3 = j2;
                    final d dVar2 = fVar2;
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    c0691n3.U(733328855);
                    H hC = AbstractC0463n.c(iVar, false, c0691n3);
                    c0691n3.U(-1323940314);
                    int i15 = c0691n3.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF0);
                    c0691n3.X();
                    if (c0691n3.f10797O) {
                        c0691n3.l(aVar);
                    } else {
                        c0691n3.g0();
                    }
                    C0663c.R(c0691n3, hC, C0775g.f11722f);
                    C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function2 = C0775g.f11723g;
                    if (c0691n3.f10797O || !h.b(c0691n3.J(), Integer.valueOf(i15))) {
                        d1.v(i15, c0691n3, i15, function2);
                    }
                    d1.w(0, aVarL, new x0(c0691n3), c0691n3, 2058660585);
                    if (z10) {
                        c0691n3.U(-1849687637);
                        AbstractC0599m2.c(c.f10397a, 0, 390, 24, j3, 0L, c0691n3, j0.l(m.f11532a, c.c));
                        c0691n3.q(false);
                    } else {
                        c0691n3.U(-1849687390);
                        c0691n3.U(-1849687301);
                        boolean zF = c0691n3.f(dVar2);
                        Object objJ = c0691n3.J();
                        if (zF || objJ == C0681i.f10754a) {
                            objJ = new p051dc.a() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$1$1$1$1
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Float invoke() {
                                    f fVar3 = (f) dVar2;
                                    return Float.valueOf((fVar3.f10405b.k() * 0.5f) / fVar3.f10404a);
                                }
                            };
                            c0691n3.d0(objJ);
                        }
                        c0691n3.q(false);
                        c.a((p051dc.a) objJ, j3, c0691n3, 0);
                        c0691n3.q(false);
                    }
                    d1.A(c0691n3, false, true, false, false);
                }
            }), c0691n, 24960, 10);
            pVar2 = pVar3;
        } else {
            c0691n.P();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    pVar3 = m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i10 & 4) != 0) {
                    j2 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                }
            } else {
                if (i12 != 0) {
                    pVar3 = m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i10 & 4) != 0) {
                    j2 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                }
            }
            c0691n.r();
            final d fVar3 = (f) dVar;
            AbstractC0398d.j(Boolean.valueOf(fVar3.a()), null, AbstractC0374b.x(100, 0, null, 6), null, androidx.compose.runtime.internal.b.b(c0691n, -1378661396, new o() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke(((Boolean) obj).booleanValue(), (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(boolean z10, InterfaceC0683j interfaceC0683j2, int i14) {
                    if ((i14 & 6) == 0) {
                        i14 |= ((C0691n) interfaceC0683j2).g(z10) ? 4 : 2;
                    }
                    if ((i14 & 19) == 18) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    p pVarF0 = pVar3.f0(j0.c);
                    i iVar = androidx.compose.ui.b.f11019d;
                    long j3 = j2;
                    final d dVar2 = fVar3;
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    c0691n3.U(733328855);
                    H hC = AbstractC0463n.c(iVar, false, c0691n3);
                    c0691n3.U(-1323940314);
                    int i15 = c0691n3.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF0);
                    c0691n3.X();
                    if (c0691n3.f10797O) {
                        c0691n3.l(aVar);
                    } else {
                        c0691n3.g0();
                    }
                    C0663c.R(c0691n3, hC, C0775g.f11722f);
                    C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function2 = C0775g.f11723g;
                    if (c0691n3.f10797O || !h.b(c0691n3.J(), Integer.valueOf(i15))) {
                        d1.v(i15, c0691n3, i15, function2);
                    }
                    d1.w(0, aVarL, new x0(c0691n3), c0691n3, 2058660585);
                    if (z10) {
                        c0691n3.U(-1849687637);
                        AbstractC0599m2.c(c.f10397a, 0, 390, 24, j3, 0L, c0691n3, j0.l(m.f11532a, c.c));
                        c0691n3.q(false);
                    } else {
                        c0691n3.U(-1849687390);
                        c0691n3.U(-1849687301);
                        boolean zF = c0691n3.f(dVar2);
                        Object objJ = c0691n3.J();
                        if (zF || objJ == C0681i.f10754a) {
                            objJ = new p051dc.a() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$1$1$1$1
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Float invoke() {
                                    f fVar4 = (f) dVar2;
                                    return Float.valueOf((fVar4.f10405b.k() * 0.5f) / fVar4.f10404a);
                                }
                            };
                            c0691n3.d0(objJ);
                        }
                        c0691n3.q(false);
                        c.a((p051dc.a) objJ, j3, c0691n3, 0);
                        c0691n3.q(false);
                    }
                    d1.A(c0691n3, false, true, false, false);
                }
            }), c0691n, 24960, 10);
            pVar2 = pVar3;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshDefaults$Indicator$2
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
                    this.$tmp0_rcvr.a(dVar, pVar2, j2, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }
}
