package androidx.compose.material3.internal;

import android.view.View;
import androidx.appcompat.widget.d1;
import androidx.compose.material3.AbstractC0581j;
import androidx.compose.material3.C1;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0687l;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.G;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.runtime.Q0;
import androidx.compose.runtime.T;
import androidx.compose.runtime.x0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.layout.H;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import androidx.compose.ui.p;
import androidx.compose.ui.platform.AbstractC0801d0;
import androidx.compose.ui.platform.N;
import androidx.compose.ui.semantics.k;
import androidx.compose.ui.semantics.n;
import androidx.compose.ui.semantics.t;
import androidx.compose.ui.semantics.v;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.r;
import com.yalantis.ucrop.view.CropImageView;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final void a(p051dc.a aVar, final r rVar, final Function2 function2, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        p051dc.a aVar2;
        int i11;
        r rVar2;
        boolean z10;
        final p051dc.a aVar3;
        Object obj;
        final p051dc.a aVar4;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-727958629);
        int i12 = i10 & 1;
        if (i12 != 0) {
            i11 = i3 | 6;
            aVar2 = aVar;
        } else if ((i3 & 6) == 0) {
            aVar2 = aVar;
            i11 = (c0691n.h(aVar2) ? 4 : 2) | i3;
        } else {
            aVar2 = aVar;
            i11 = i3;
        }
        if ((i10 & 2) != 0) {
            i11 |= 48;
            rVar2 = rVar;
        } else {
            rVar2 = rVar;
            if ((i3 & 48) == 0) {
                i11 |= c0691n.f(rVar2) ? 32 : 16;
            }
        }
        if ((i10 & 4) != 0) {
            i11 |= 384;
        } else if ((i3 & 384) == 0) {
            i11 |= c0691n.h(function2) ? 256 : 128;
        }
        int i13 = i11;
        if ((i13 & 147) == 146 && c0691n.z()) {
            c0691n.N();
            aVar4 = aVar2;
        } else {
            p051dc.a aVar5 = i12 != 0 ? null : aVar2;
            View view = (View) c0691n.k(N.f11855f);
            T.b bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
            final LayoutDirection layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
            C1 c1Q = AbstractC0581j.Q(c0691n);
            C0687l c0687lM = C0663c.M(c0691n);
            final InterfaceC0662b0 interfaceC0662b0N = C0663c.N(function2, c0691n);
            p051dc.a aVar6 = aVar5;
            UUID uuid = (UUID) androidx.compose.runtime.saveable.a.d(new Object[0], null, new p051dc.a() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$popupId$1
                @Override // p051dc.a
                public final UUID invoke() {
                    return UUID.randomUUID();
                }
            }, c0691n, 3072, 6);
            boolean zBooleanValue = ((Boolean) c1Q.getValue()).booleanValue();
            c0691n.U(-246571242);
            boolean zG = c0691n.g(zBooleanValue);
            Object objJ = c0691n.J();
            T t3 = C0681i.f10754a;
            if (zG || objJ == t3) {
                z10 = true;
                aVar3 = aVar6;
                final g gVar = new g(aVar3, view, rVar2, ((Boolean) c1Q.getValue()).booleanValue(), bVar, uuid);
                androidx.compose.runtime.internal.a aVar7 = new androidx.compose.runtime.internal.a(-493861435, new Function2() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$popupLayout$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        invoke((InterfaceC0683j) obj2, ((Number) obj3).intValue());
                        return m.f33901a;
                    }

                    /* JADX WARN: Type inference failed for: r0v12, types: [androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$popupLayout$1$1$1$3, kotlin.jvm.internal.Lambda] */
                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i14) {
                        if ((i14 & 3) == 2) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        p pVarB = n.b(androidx.compose.ui.m.f11532a, false, new Function1() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$popupLayout$1$1$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((v) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(v vVar) {
                                y[] yVarArr = t.f12164a;
                                ((k) vVar).d(androidx.compose.ui.semantics.r.f12155q, m.f33901a);
                            }
                        });
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        c0691n3.U(-2041182138);
                        boolean zH = c0691n3.h(gVar);
                        final g gVar2 = gVar;
                        Object objJ2 = c0691n3.J();
                        if (zH || objJ2 == C0681i.f10754a) {
                            objJ2 = new Function1() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$popupLayout$1$1$1$2$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj2) {
                                    m274invokeozmzZPI(((T.k) obj2).f4796a);
                                    return m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
                                public final void m274invokeozmzZPI(long j) {
                                    g gVar3 = gVar2;
                                    gVar3.f10288p.setValue(new T.k(j));
                                    gVar2.i();
                                }
                            };
                            c0691n3.d0(objJ2);
                        }
                        c0691n3.q(false);
                        p pVarA = androidx.compose.ui.draw.f.a(AbstractC0760q.n(pVarB, (Function1) objJ2), ((Boolean) gVar.f10289q.getValue()).booleanValue() ? 1.0f : CropImageView.DEFAULT_ASPECT_RATIO);
                        final Q0 q3 = interfaceC0662b0N;
                        androidx.compose.runtime.internal.a aVarB = androidx.compose.runtime.internal.b.b(c0691n3, 1824588059, new Function2() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$popupLayout$1$1$1.3
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                invoke((InterfaceC0683j) obj2, ((Number) obj3).intValue());
                                return m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i15) {
                                if ((i15 & 3) == 2) {
                                    C0691n c0691n4 = (C0691n) interfaceC0683j3;
                                    if (c0691n4.z()) {
                                        c0691n4.N();
                                        return;
                                    }
                                }
                                ((Function2) q3.getValue()).invoke(interfaceC0683j3, 0);
                            }
                        });
                        c0691n3.U(437877758);
                        c0691n3.U(-1323940314);
                        int i15 = c0691n3.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar8 = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                        c0691n3.X();
                        if (c0691n3.f10797O) {
                            c0691n3.l(aVar8);
                        } else {
                            c0691n3.g0();
                        }
                        C0663c.R(c0691n3, c.f10280a, C0775g.f11722f);
                        C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function3 = C0775g.f11723g;
                        if (c0691n3.f10797O || !h.b(c0691n3.J(), Integer.valueOf(i15))) {
                            d1.v(i15, c0691n3, i15, function3);
                        }
                        d1.w(0, aVarL, new x0(c0691n3), c0691n3, 2058660585);
                        aVarB.invoke(c0691n3, 6);
                        c0691n3.q(false);
                        c0691n3.q(true);
                        c0691n3.q(false);
                        c0691n3.q(false);
                    }
                }, true);
                gVar.setParentCompositionContext(c0687lM);
                gVar.f10292t.setValue(aVar7);
                gVar.f10293u = true;
                c0691n.d0(gVar);
                obj = gVar;
            } else {
                obj = objJ;
                z10 = true;
                aVar3 = aVar6;
            }
            final g gVar2 = (g) obj;
            c0691n.q(false);
            c0691n.U(-246570242);
            int i14 = i13 & 14;
            boolean zH = c0691n.h(gVar2) | (i14 == 4 ? z10 : false) | c0691n.f(layoutDirection);
            Object objJ2 = c0691n.J();
            if (zH || objJ2 == t3) {
                objJ2 = new Function1() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final F invoke(G g3) {
                        g gVar3 = gVar2;
                        gVar3.f10284l.addView(gVar3, gVar3.f10285m);
                        gVar2.h(aVar3, layoutDirection);
                        return new androidx.activity.compose.c(gVar2, 8);
                    }
                };
                c0691n.d0(objJ2);
            }
            c0691n.q(false);
            C0663c.d(gVar2, (Function1) objJ2, c0691n);
            c0691n.U(-246569906);
            boolean zH2 = c0691n.h(gVar2) | (i14 == 4 ? z10 : false) | c0691n.f(layoutDirection);
            Object objJ3 = c0691n.J();
            if (zH2 || objJ3 == t3) {
                objJ3 = new p051dc.a() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m273invoke();
                        return m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m273invoke() {
                        gVar2.h(aVar3, layoutDirection);
                    }
                };
                c0691n.d0(objJ3);
            }
            c0691n.q(false);
            C0663c.g((p051dc.a) objJ3, c0691n);
            c0691n.U(-246569499);
            boolean zH3 = c0691n.h(gVar2);
            Object objJ4 = c0691n.J();
            if (zH3 || objJ4 == t3) {
                objJ4 = new Function1() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$4$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((InterfaceC0759p) obj2);
                        return m.f33901a;
                    }

                    public final void invoke(InterfaceC0759p interfaceC0759p) {
                        InterfaceC0759p interfaceC0759pH = interfaceC0759p.H();
                        h.d(interfaceC0759pH);
                        long jK = interfaceC0759pH.k();
                        long jU = interfaceC0759pH.u(F.c.f1550b);
                        long jK2 = ve.a.k(p078fc.b.X(F.c.d(jU)), p078fc.b.X(F.c.e(jU)));
                        g gVar3 = gVar2;
                        gVar3.f10287o.setValue(p289y3.a.a(jK2, jK));
                        gVar2.i();
                    }
                };
                c0691n.d0(objJ4);
            }
            c0691n.q(false);
            p pVarM = AbstractC0760q.m(androidx.compose.ui.m.f11532a, (Function1) objJ4);
            c0691n.U(-246569030);
            boolean zH4 = c0691n.h(gVar2) | c0691n.f(layoutDirection);
            Object objJ5 = c0691n.J();
            if (zH4 || objJ5 == t3) {
                objJ5 = new b(gVar2, layoutDirection);
                c0691n.d0(objJ5);
            }
            H h10 = (H) objJ5;
            c0691n.q(false);
            c0691n.U(-1323940314);
            int i15 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar8 = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarM);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar8);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, h10, C0775g.f11722f);
            C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
            Function2 function3 = C0775g.f11723g;
            if (c0691n.f10797O || !h.b(c0691n.J(), Integer.valueOf(i15))) {
                d1.v(i15, c0691n, i15, function3);
            }
            d1.w(0, aVarL, new x0(c0691n), c0691n, 2058660585);
            d1.z(c0691n, false, z10, false);
            aVar4 = aVar3;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt$ExposedDropdownMenuPopup$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i16) {
                    d.a(aVar4, rVar, function2, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }
}
