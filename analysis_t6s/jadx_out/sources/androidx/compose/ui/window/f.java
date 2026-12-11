package androidx.compose.ui.window;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.appcompat.widget.d1;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0687l;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.G;
import androidx.compose.runtime.H;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.runtime.Q0;
import androidx.compose.runtime.x0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import androidx.compose.ui.platform.AbstractC0801d0;
import androidx.compose.ui.platform.N;
import androidx.compose.ui.semantics.v;
import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H f12511a = new H(new p051dc.a() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$LocalPopupTestTag$1
        @Override // p051dc.a
        public final String invoke() {
            return "DEFAULT_TEST_TAG";
        }
    });

    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x0068  */
    /* JADX WARN: Code duplicated, block: B:42:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:47:0x007a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0091  */
    /* JADX WARN: Code duplicated, block: B:57:0x009a  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:62:0x0116  */
    /* JADX WARN: Code duplicated, block: B:65:0x0177  */
    /* JADX WARN: Code duplicated, block: B:66:0x017b  */
    /* JADX WARN: Code duplicated, block: B:69:0x018e  */
    /* JADX WARN: Code duplicated, block: B:71:0x019c  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    public static final void a(r rVar, p051dc.a aVar, s sVar, final Function2 function2, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        p051dc.a aVar2;
        int i12;
        s sVar2;
        int i13;
        int i14;
        p051dc.a aVar3;
        final s sVar3;
        View view;
        T.b bVar;
        final String str;
        C0687l c0687lM;
        final InterfaceC0662b0 interfaceC0662b0N;
        UUID uuid;
        Object objJ;
        C0691n c0691n;
        p051dc.a aVar4;
        boolean z10;
        C0691n c0691n2;
        int i15;
        p051dc.a aVar5;
        Function2 function3;
        C0691n c0691n3;
        final p051dc.a aVar6;
        final s sVar4;
        C0699r0 c0699r0S;
        final r rVar2 = rVar;
        C0691n c0691n4 = (C0691n) interfaceC0683j;
        c0691n4.V(-830247068);
        if ((i10 & 1) != 0) {
            i11 = i3 | 6;
        } else if ((i3 & 14) == 0) {
            i11 = (c0691n4.f(rVar2) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        int i16 = i10 & 2;
        if (i16 == 0) {
            if ((i3 & 112) == 0) {
                aVar2 = aVar;
                i11 |= c0691n4.h(aVar2) ? 32 : 16;
            }
            i12 = i10 & 4;
            if (i12 != 0) {
                if ((i3 & 896) == 0) {
                    sVar2 = sVar;
                    if (c0691n4.f(sVar2)) {
                        i13 = 256;
                    } else {
                        i13 = 128;
                    }
                    i11 |= i13;
                }
                if ((i10 & 8) != 0) {
                    i11 |= 3072;
                } else if ((i3 & 7168) == 0) {
                    if (c0691n4.h(function2)) {
                        i14 = 2048;
                    } else {
                        i14 = 1024;
                    }
                    i11 |= i14;
                }
                if ((i11 & 5851) == 1170 || !c0691n4.z()) {
                    if (i16 != 0) {
                        aVar3 = null;
                    } else {
                        aVar3 = aVar2;
                    }
                    if (i12 != 0) {
                        sVar3 = new s(false, 63);
                    } else {
                        sVar3 = sVar2;
                    }
                    view = (View) c0691n4.k(N.f11855f);
                    bVar = (T.b) c0691n4.k(AbstractC0801d0.f11932e);
                    str = (String) c0691n4.k(f12511a);
                    final LayoutDirection layoutDirection = (LayoutDirection) c0691n4.k(AbstractC0801d0.k);
                    c0687lM = C0663c.M(c0691n4);
                    interfaceC0662b0N = C0663c.N(function2, c0691n4);
                    uuid = (UUID) androidx.compose.runtime.saveable.a.d(new Object[0], null, new p051dc.a() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupId$1
                        @Override // p051dc.a
                        public final UUID invoke() {
                            return UUID.randomUUID();
                        }
                    }, c0691n4, 3080, 6);
                    c0691n4.U(-492369756);
                    objJ = c0691n4.J();
                    if (objJ == C0681i.f10754a) {
                        p051dc.a aVar7 = aVar3;
                        z10 = true;
                        c0691n = c0691n4;
                        final o oVar = new o(aVar7, sVar3, str, view, bVar, rVar2, uuid);
                        aVar4 = aVar7;
                        rVar2 = rVar2;
                        oVar.i(c0687lM, new androidx.compose.runtime.internal.a(1302892335, new Function2() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            /* JADX WARN: Type inference failed for: r0v7, types: [androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1$3, kotlin.jvm.internal.Lambda] */
                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i17) {
                                if ((i17 & 11) == 2) {
                                    C0691n c0691n5 = (C0691n) interfaceC0683j2;
                                    if (c0691n5.z()) {
                                        c0691n5.N();
                                        return;
                                    }
                                }
                                androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(androidx.compose.ui.m.f11532a, false, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((v) obj);
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(v vVar) {
                                        y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
                                        ((androidx.compose.ui.semantics.k) vVar).d(androidx.compose.ui.semantics.r.f12155q, kotlin.m.f33901a);
                                    }
                                });
                                final o oVar2 = oVar;
                                androidx.compose.ui.p pVarA = androidx.compose.ui.draw.f.a(AbstractC0760q.n(pVarB, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.2
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* synthetic */ Object invoke(Object obj) {
                                        m371invokeozmzZPI(((T.k) obj).f4796a);
                                        return kotlin.m.f33901a;
                                    }

                                    /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
                                    public final void m371invokeozmzZPI(long j) {
                                        oVar2.m374setPopupContentSizefhxjrPA(new T.k(j));
                                        oVar2.m();
                                    }
                                }), oVar.getCanCalculatePosition() ? 1.0f : CropImageView.DEFAULT_ASPECT_RATIO);
                                final Q0 q3 = interfaceC0662b0N;
                                androidx.compose.runtime.internal.a aVarB = androidx.compose.runtime.internal.b.b(interfaceC0683j2, 606497925, new Function2() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.3
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(InterfaceC0683j interfaceC0683j3, int i18) {
                                        if ((i18 & 11) == 2) {
                                            C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                            if (c0691n6.z()) {
                                                c0691n6.N();
                                                return;
                                            }
                                        }
                                        Q0 q6 = q3;
                                        H h10 = f.f12511a;
                                        ((Function2) q6.getValue()).invoke(interfaceC0683j3, 0);
                                    }
                                });
                                C0691n c0691n6 = (C0691n) interfaceC0683j2;
                                c0691n6.U(1406149896);
                                b bVar2 = b.c;
                                c0691n6.U(-1323940314);
                                int i18 = c0691n6.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar8 = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                                c0691n6.X();
                                if (c0691n6.f10797O) {
                                    c0691n6.l(aVar8);
                                } else {
                                    c0691n6.g0();
                                }
                                C0663c.R(c0691n6, bVar2, C0775g.f11722f);
                                C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function4 = C0775g.f11723g;
                                if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i18))) {
                                    d1.v(i18, c0691n6, i18, function4);
                                }
                                d1.w(0, aVarL, new x0(c0691n6), c0691n6, 2058660585);
                                aVarB.invoke(c0691n6, 6);
                                c0691n6.q(false);
                                c0691n6.q(true);
                                c0691n6.q(false);
                                c0691n6.q(false);
                            }
                        }, true));
                        c0691n.d0(oVar);
                        objJ = oVar;
                    } else {
                        c0691n = c0691n4;
                        aVar4 = aVar3;
                        z10 = true;
                    }
                    c0691n.q(false);
                    final o oVar2 = (o) objJ;
                    c0691n2 = c0691n;
                    boolean z11 = z10;
                    final p051dc.a aVar8 = aVar4;
                    C0663c.d(oVar2, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final F invoke(G g3) {
                            o oVar3 = oVar2;
                            oVar3.f12532n.addView(oVar3, oVar3.f12533o);
                            oVar2.j(aVar8, sVar3, str, layoutDirection);
                            return new androidx.activity.compose.c(oVar2, 11);
                        }
                    }, c0691n2);
                    C0663c.g(new p051dc.a() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m370invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m370invoke() {
                            oVar2.j(aVar8, sVar3, str, layoutDirection);
                        }
                    }, c0691n2);
                    C0663c.d(rVar2, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final F invoke(G g3) {
                            oVar2.setPositionProvider(rVar2);
                            oVar2.m();
                            return new d();
                        }
                    }, c0691n2);
                    C0663c.e(c0691n2, oVar2, new AndroidPopup_androidKt$Popup$5(oVar2, null));
                    androidx.compose.ui.p pVarM = AbstractC0760q.m(androidx.compose.ui.m.f11532a, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((InterfaceC0759p) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0759p interfaceC0759p) {
                            InterfaceC0759p interfaceC0759pH = interfaceC0759p.H();
                            kotlin.jvm.internal.h.d(interfaceC0759pH);
                            oVar2.l(interfaceC0759pH);
                        }
                    });
                    e eVar = new e(oVar2, layoutDirection);
                    c0691n2.U(-1323940314);
                    i15 = c0691n2.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n2.m();
                    InterfaceC0776h.f11724n1.getClass();
                    aVar5 = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarM);
                    c0691n2.X();
                    if (c0691n2.f10797O) {
                        c0691n2.l(aVar5);
                    } else {
                        c0691n2.g0();
                    }
                    C0663c.R(c0691n2, eVar, C0775g.f11722f);
                    C0663c.R(c0691n2, interfaceC0688l0M, C0775g.f11721e);
                    function3 = C0775g.f11723g;
                    if (c0691n2.f10797O || !kotlin.jvm.internal.h.b(c0691n2.J(), Integer.valueOf(i15))) {
                        d1.v(i15, c0691n2, i15, function3);
                    }
                    d1.w(0, aVarL, new x0(c0691n2), c0691n2, 2058660585);
                    d1.z(c0691n2, false, z11, false);
                    c0691n3 = c0691n2;
                    aVar6 = aVar8;
                    sVar4 = sVar3;
                } else {
                    c0691n4.N();
                    aVar6 = aVar2;
                    c0691n3 = c0691n4;
                    sVar4 = sVar2;
                }
                c0699r0S = c0691n3.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$9
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i17) {
                            f.a(rVar2, aVar6, sVar4, function2, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 384;
            sVar2 = sVar;
            if ((i10 & 8) != 0) {
                i11 |= 3072;
            } else if ((i3 & 7168) == 0) {
                if (c0691n4.h(function2)) {
                    i14 = 2048;
                } else {
                    i14 = 1024;
                }
                i11 |= i14;
            }
            if ((i11 & 5851) == 1170) {
                if (i16 != 0) {
                    aVar3 = null;
                } else {
                    aVar3 = aVar2;
                }
                if (i12 != 0) {
                    sVar3 = new s(false, 63);
                } else {
                    sVar3 = sVar2;
                }
                view = (View) c0691n4.k(N.f11855f);
                bVar = (T.b) c0691n4.k(AbstractC0801d0.f11932e);
                str = (String) c0691n4.k(f12511a);
                final LayoutDirection layoutDirection2 = (LayoutDirection) c0691n4.k(AbstractC0801d0.k);
                c0687lM = C0663c.M(c0691n4);
                interfaceC0662b0N = C0663c.N(function2, c0691n4);
                uuid = (UUID) androidx.compose.runtime.saveable.a.d(new Object[0], null, new p051dc.a() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupId$1
                    @Override // p051dc.a
                    public final UUID invoke() {
                        return UUID.randomUUID();
                    }
                }, c0691n4, 3080, 6);
                c0691n4.U(-492369756);
                objJ = c0691n4.J();
                if (objJ == C0681i.f10754a) {
                    p051dc.a aVar9 = aVar3;
                    z10 = true;
                    c0691n = c0691n4;
                    final o oVar3 = new o(aVar9, sVar3, str, view, bVar, rVar2, uuid);
                    aVar4 = aVar9;
                    rVar2 = rVar2;
                    oVar3.i(c0687lM, new androidx.compose.runtime.internal.a(1302892335, new Function2() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        /* JADX WARN: Type inference failed for: r0v7, types: [androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1$3, kotlin.jvm.internal.Lambda] */
                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i17) {
                            if ((i17 & 11) == 2) {
                                C0691n c0691n5 = (C0691n) interfaceC0683j2;
                                if (c0691n5.z()) {
                                    c0691n5.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(androidx.compose.ui.m.f11532a, false, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((v) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(v vVar) {
                                    y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
                                    ((androidx.compose.ui.semantics.k) vVar).d(androidx.compose.ui.semantics.r.f12155q, kotlin.m.f33901a);
                                }
                            });
                            final o oVar4 = oVar3;
                            androidx.compose.ui.p pVarA = androidx.compose.ui.draw.f.a(AbstractC0760q.n(pVarB, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.2
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    m371invokeozmzZPI(((T.k) obj).f4796a);
                                    return kotlin.m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
                                public final void m371invokeozmzZPI(long j) {
                                    oVar4.m374setPopupContentSizefhxjrPA(new T.k(j));
                                    oVar4.m();
                                }
                            }), oVar3.getCanCalculatePosition() ? 1.0f : CropImageView.DEFAULT_ASPECT_RATIO);
                            final Q0 q3 = interfaceC0662b0N;
                            androidx.compose.runtime.internal.a aVarB = androidx.compose.runtime.internal.b.b(interfaceC0683j2, 606497925, new Function2() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.3
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j3, int i18) {
                                    if ((i18 & 11) == 2) {
                                        C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                        if (c0691n6.z()) {
                                            c0691n6.N();
                                            return;
                                        }
                                    }
                                    Q0 q6 = q3;
                                    H h10 = f.f12511a;
                                    ((Function2) q6.getValue()).invoke(interfaceC0683j3, 0);
                                }
                            });
                            C0691n c0691n6 = (C0691n) interfaceC0683j2;
                            c0691n6.U(1406149896);
                            b bVar2 = b.c;
                            c0691n6.U(-1323940314);
                            int i18 = c0691n6.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M2 = c0691n6.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar10 = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarA);
                            c0691n6.X();
                            if (c0691n6.f10797O) {
                                c0691n6.l(aVar10);
                            } else {
                                c0691n6.g0();
                            }
                            C0663c.R(c0691n6, bVar2, C0775g.f11722f);
                            C0663c.R(c0691n6, interfaceC0688l0M2, C0775g.f11721e);
                            Function2 function4 = C0775g.f11723g;
                            if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i18))) {
                                d1.v(i18, c0691n6, i18, function4);
                            }
                            d1.w(0, aVarL2, new x0(c0691n6), c0691n6, 2058660585);
                            aVarB.invoke(c0691n6, 6);
                            c0691n6.q(false);
                            c0691n6.q(true);
                            c0691n6.q(false);
                            c0691n6.q(false);
                        }
                    }, true));
                    c0691n.d0(oVar3);
                    objJ = oVar3;
                } else {
                    c0691n = c0691n4;
                    aVar4 = aVar3;
                    z10 = true;
                }
                c0691n.q(false);
                final o oVar4 = (o) objJ;
                c0691n2 = c0691n;
                boolean z12 = z10;
                final p051dc.a aVar10 = aVar4;
                C0663c.d(oVar4, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final F invoke(G g3) {
                        o oVar5 = oVar4;
                        oVar5.f12532n.addView(oVar5, oVar5.f12533o);
                        oVar4.j(aVar10, sVar3, str, layoutDirection2);
                        return new androidx.activity.compose.c(oVar4, 11);
                    }
                }, c0691n2);
                C0663c.g(new p051dc.a() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m370invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m370invoke() {
                        oVar4.j(aVar10, sVar3, str, layoutDirection2);
                    }
                }, c0691n2);
                C0663c.d(rVar2, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final F invoke(G g3) {
                        oVar4.setPositionProvider(rVar2);
                        oVar4.m();
                        return new d();
                    }
                }, c0691n2);
                C0663c.e(c0691n2, oVar4, new AndroidPopup_androidKt$Popup$5(oVar4, null));
                androidx.compose.ui.p pVarM2 = AbstractC0760q.m(androidx.compose.ui.m.f11532a, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((InterfaceC0759p) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0759p interfaceC0759p) {
                        InterfaceC0759p interfaceC0759pH = interfaceC0759p.H();
                        kotlin.jvm.internal.h.d(interfaceC0759pH);
                        oVar4.l(interfaceC0759pH);
                    }
                });
                e eVar2 = new e(oVar4, layoutDirection2);
                c0691n2.U(-1323940314);
                i15 = c0691n2.f10798P;
                InterfaceC0688l0 interfaceC0688l0M2 = c0691n2.m();
                InterfaceC0776h.f11724n1.getClass();
                aVar5 = C0775g.f11719b;
                androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarM2);
                c0691n2.X();
                if (c0691n2.f10797O) {
                    c0691n2.l(aVar5);
                } else {
                    c0691n2.g0();
                }
                C0663c.R(c0691n2, eVar2, C0775g.f11722f);
                C0663c.R(c0691n2, interfaceC0688l0M2, C0775g.f11721e);
                function3 = C0775g.f11723g;
                if (c0691n2.f10797O) {
                    d1.v(i15, c0691n2, i15, function3);
                } else {
                    d1.v(i15, c0691n2, i15, function3);
                }
                d1.w(0, aVarL2, new x0(c0691n2), c0691n2, 2058660585);
                d1.z(c0691n2, false, z12, false);
                c0691n3 = c0691n2;
                aVar6 = aVar10;
                sVar4 = sVar3;
            } else {
                if (i16 != 0) {
                    aVar3 = null;
                } else {
                    aVar3 = aVar2;
                }
                if (i12 != 0) {
                    sVar3 = new s(false, 63);
                } else {
                    sVar3 = sVar2;
                }
                view = (View) c0691n4.k(N.f11855f);
                bVar = (T.b) c0691n4.k(AbstractC0801d0.f11932e);
                str = (String) c0691n4.k(f12511a);
                final LayoutDirection layoutDirection3 = (LayoutDirection) c0691n4.k(AbstractC0801d0.k);
                c0687lM = C0663c.M(c0691n4);
                interfaceC0662b0N = C0663c.N(function2, c0691n4);
                uuid = (UUID) androidx.compose.runtime.saveable.a.d(new Object[0], null, new p051dc.a() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupId$1
                    @Override // p051dc.a
                    public final UUID invoke() {
                        return UUID.randomUUID();
                    }
                }, c0691n4, 3080, 6);
                c0691n4.U(-492369756);
                objJ = c0691n4.J();
                if (objJ == C0681i.f10754a) {
                    p051dc.a aVar11 = aVar3;
                    z10 = true;
                    c0691n = c0691n4;
                    final o oVar5 = new o(aVar11, sVar3, str, view, bVar, rVar2, uuid);
                    aVar4 = aVar11;
                    rVar2 = rVar2;
                    oVar5.i(c0687lM, new androidx.compose.runtime.internal.a(1302892335, new Function2() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        /* JADX WARN: Type inference failed for: r0v7, types: [androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1$3, kotlin.jvm.internal.Lambda] */
                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i17) {
                            if ((i17 & 11) == 2) {
                                C0691n c0691n5 = (C0691n) interfaceC0683j2;
                                if (c0691n5.z()) {
                                    c0691n5.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(androidx.compose.ui.m.f11532a, false, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((v) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(v vVar) {
                                    y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
                                    ((androidx.compose.ui.semantics.k) vVar).d(androidx.compose.ui.semantics.r.f12155q, kotlin.m.f33901a);
                                }
                            });
                            final o oVar6 = oVar5;
                            androidx.compose.ui.p pVarA = androidx.compose.ui.draw.f.a(AbstractC0760q.n(pVarB, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.2
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    m371invokeozmzZPI(((T.k) obj).f4796a);
                                    return kotlin.m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
                                public final void m371invokeozmzZPI(long j) {
                                    oVar6.m374setPopupContentSizefhxjrPA(new T.k(j));
                                    oVar6.m();
                                }
                            }), oVar5.getCanCalculatePosition() ? 1.0f : CropImageView.DEFAULT_ASPECT_RATIO);
                            final Q0 q3 = interfaceC0662b0N;
                            androidx.compose.runtime.internal.a aVarB = androidx.compose.runtime.internal.b.b(interfaceC0683j2, 606497925, new Function2() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.3
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j3, int i18) {
                                    if ((i18 & 11) == 2) {
                                        C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                        if (c0691n6.z()) {
                                            c0691n6.N();
                                            return;
                                        }
                                    }
                                    Q0 q6 = q3;
                                    H h10 = f.f12511a;
                                    ((Function2) q6.getValue()).invoke(interfaceC0683j3, 0);
                                }
                            });
                            C0691n c0691n6 = (C0691n) interfaceC0683j2;
                            c0691n6.U(1406149896);
                            b bVar2 = b.c;
                            c0691n6.U(-1323940314);
                            int i18 = c0691n6.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M3 = c0691n6.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar12 = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL3 = AbstractC0760q.l(pVarA);
                            c0691n6.X();
                            if (c0691n6.f10797O) {
                                c0691n6.l(aVar12);
                            } else {
                                c0691n6.g0();
                            }
                            C0663c.R(c0691n6, bVar2, C0775g.f11722f);
                            C0663c.R(c0691n6, interfaceC0688l0M3, C0775g.f11721e);
                            Function2 function4 = C0775g.f11723g;
                            if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i18))) {
                                d1.v(i18, c0691n6, i18, function4);
                            }
                            d1.w(0, aVarL3, new x0(c0691n6), c0691n6, 2058660585);
                            aVarB.invoke(c0691n6, 6);
                            c0691n6.q(false);
                            c0691n6.q(true);
                            c0691n6.q(false);
                            c0691n6.q(false);
                        }
                    }, true));
                    c0691n.d0(oVar5);
                    objJ = oVar5;
                } else {
                    c0691n = c0691n4;
                    aVar4 = aVar3;
                    z10 = true;
                }
                c0691n.q(false);
                final o oVar6 = (o) objJ;
                c0691n2 = c0691n;
                boolean z13 = z10;
                final p051dc.a aVar12 = aVar4;
                C0663c.d(oVar6, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final F invoke(G g3) {
                        o oVar7 = oVar6;
                        oVar7.f12532n.addView(oVar7, oVar7.f12533o);
                        oVar6.j(aVar12, sVar3, str, layoutDirection3);
                        return new androidx.activity.compose.c(oVar6, 11);
                    }
                }, c0691n2);
                C0663c.g(new p051dc.a() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m370invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m370invoke() {
                        oVar6.j(aVar12, sVar3, str, layoutDirection3);
                    }
                }, c0691n2);
                C0663c.d(rVar2, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final F invoke(G g3) {
                        oVar6.setPositionProvider(rVar2);
                        oVar6.m();
                        return new d();
                    }
                }, c0691n2);
                C0663c.e(c0691n2, oVar6, new AndroidPopup_androidKt$Popup$5(oVar6, null));
                androidx.compose.ui.p pVarM3 = AbstractC0760q.m(androidx.compose.ui.m.f11532a, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((InterfaceC0759p) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0759p interfaceC0759p) {
                        InterfaceC0759p interfaceC0759pH = interfaceC0759p.H();
                        kotlin.jvm.internal.h.d(interfaceC0759pH);
                        oVar6.l(interfaceC0759pH);
                    }
                });
                e eVar3 = new e(oVar6, layoutDirection3);
                c0691n2.U(-1323940314);
                i15 = c0691n2.f10798P;
                InterfaceC0688l0 interfaceC0688l0M3 = c0691n2.m();
                InterfaceC0776h.f11724n1.getClass();
                aVar5 = C0775g.f11719b;
                androidx.compose.runtime.internal.a aVarL3 = AbstractC0760q.l(pVarM3);
                c0691n2.X();
                if (c0691n2.f10797O) {
                    c0691n2.l(aVar5);
                } else {
                    c0691n2.g0();
                }
                C0663c.R(c0691n2, eVar3, C0775g.f11722f);
                C0663c.R(c0691n2, interfaceC0688l0M3, C0775g.f11721e);
                function3 = C0775g.f11723g;
                if (c0691n2.f10797O) {
                    d1.v(i15, c0691n2, i15, function3);
                } else {
                    d1.v(i15, c0691n2, i15, function3);
                }
                d1.w(0, aVarL3, new x0(c0691n2), c0691n2, 2058660585);
                d1.z(c0691n2, false, z13, false);
                c0691n3 = c0691n2;
                aVar6 = aVar12;
                sVar4 = sVar3;
            }
            c0699r0S = c0691n3.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$9
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i17) {
                        f.a(rVar2, aVar6, sVar4, function2, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 48;
        aVar2 = aVar;
        i12 = i10 & 4;
        if (i12 != 0) {
            if ((i3 & 896) == 0) {
                sVar2 = sVar;
                if (c0691n4.f(sVar2)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i11 |= i13;
            }
            if ((i10 & 8) != 0) {
                i11 |= 3072;
            } else if ((i3 & 7168) == 0) {
                if (c0691n4.h(function2)) {
                    i14 = 2048;
                } else {
                    i14 = 1024;
                }
                i11 |= i14;
            }
            if ((i11 & 5851) == 1170) {
                if (i16 != 0) {
                    aVar3 = null;
                } else {
                    aVar3 = aVar2;
                }
                if (i12 != 0) {
                    sVar3 = new s(false, 63);
                } else {
                    sVar3 = sVar2;
                }
                view = (View) c0691n4.k(N.f11855f);
                bVar = (T.b) c0691n4.k(AbstractC0801d0.f11932e);
                str = (String) c0691n4.k(f12511a);
                final LayoutDirection layoutDirection4 = (LayoutDirection) c0691n4.k(AbstractC0801d0.k);
                c0687lM = C0663c.M(c0691n4);
                interfaceC0662b0N = C0663c.N(function2, c0691n4);
                uuid = (UUID) androidx.compose.runtime.saveable.a.d(new Object[0], null, new p051dc.a() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupId$1
                    @Override // p051dc.a
                    public final UUID invoke() {
                        return UUID.randomUUID();
                    }
                }, c0691n4, 3080, 6);
                c0691n4.U(-492369756);
                objJ = c0691n4.J();
                if (objJ == C0681i.f10754a) {
                    p051dc.a aVar13 = aVar3;
                    z10 = true;
                    c0691n = c0691n4;
                    final o oVar7 = new o(aVar13, sVar3, str, view, bVar, rVar2, uuid);
                    aVar4 = aVar13;
                    rVar2 = rVar2;
                    oVar7.i(c0687lM, new androidx.compose.runtime.internal.a(1302892335, new Function2() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        /* JADX WARN: Type inference failed for: r0v7, types: [androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1$3, kotlin.jvm.internal.Lambda] */
                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i17) {
                            if ((i17 & 11) == 2) {
                                C0691n c0691n5 = (C0691n) interfaceC0683j2;
                                if (c0691n5.z()) {
                                    c0691n5.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(androidx.compose.ui.m.f11532a, false, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((v) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(v vVar) {
                                    y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
                                    ((androidx.compose.ui.semantics.k) vVar).d(androidx.compose.ui.semantics.r.f12155q, kotlin.m.f33901a);
                                }
                            });
                            final o oVar8 = oVar7;
                            androidx.compose.ui.p pVarA = androidx.compose.ui.draw.f.a(AbstractC0760q.n(pVarB, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.2
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    m371invokeozmzZPI(((T.k) obj).f4796a);
                                    return kotlin.m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
                                public final void m371invokeozmzZPI(long j) {
                                    oVar8.m374setPopupContentSizefhxjrPA(new T.k(j));
                                    oVar8.m();
                                }
                            }), oVar7.getCanCalculatePosition() ? 1.0f : CropImageView.DEFAULT_ASPECT_RATIO);
                            final Q0 q3 = interfaceC0662b0N;
                            androidx.compose.runtime.internal.a aVarB = androidx.compose.runtime.internal.b.b(interfaceC0683j2, 606497925, new Function2() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.3
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j3, int i18) {
                                    if ((i18 & 11) == 2) {
                                        C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                        if (c0691n6.z()) {
                                            c0691n6.N();
                                            return;
                                        }
                                    }
                                    Q0 q6 = q3;
                                    H h10 = f.f12511a;
                                    ((Function2) q6.getValue()).invoke(interfaceC0683j3, 0);
                                }
                            });
                            C0691n c0691n6 = (C0691n) interfaceC0683j2;
                            c0691n6.U(1406149896);
                            b bVar2 = b.c;
                            c0691n6.U(-1323940314);
                            int i18 = c0691n6.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M4 = c0691n6.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar14 = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL4 = AbstractC0760q.l(pVarA);
                            c0691n6.X();
                            if (c0691n6.f10797O) {
                                c0691n6.l(aVar14);
                            } else {
                                c0691n6.g0();
                            }
                            C0663c.R(c0691n6, bVar2, C0775g.f11722f);
                            C0663c.R(c0691n6, interfaceC0688l0M4, C0775g.f11721e);
                            Function2 function4 = C0775g.f11723g;
                            if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i18))) {
                                d1.v(i18, c0691n6, i18, function4);
                            }
                            d1.w(0, aVarL4, new x0(c0691n6), c0691n6, 2058660585);
                            aVarB.invoke(c0691n6, 6);
                            c0691n6.q(false);
                            c0691n6.q(true);
                            c0691n6.q(false);
                            c0691n6.q(false);
                        }
                    }, true));
                    c0691n.d0(oVar7);
                    objJ = oVar7;
                } else {
                    c0691n = c0691n4;
                    aVar4 = aVar3;
                    z10 = true;
                }
                c0691n.q(false);
                final o oVar8 = (o) objJ;
                c0691n2 = c0691n;
                boolean z14 = z10;
                final p051dc.a aVar14 = aVar4;
                C0663c.d(oVar8, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final F invoke(G g3) {
                        o oVar9 = oVar8;
                        oVar9.f12532n.addView(oVar9, oVar9.f12533o);
                        oVar8.j(aVar14, sVar3, str, layoutDirection4);
                        return new androidx.activity.compose.c(oVar8, 11);
                    }
                }, c0691n2);
                C0663c.g(new p051dc.a() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m370invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m370invoke() {
                        oVar8.j(aVar14, sVar3, str, layoutDirection4);
                    }
                }, c0691n2);
                C0663c.d(rVar2, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final F invoke(G g3) {
                        oVar8.setPositionProvider(rVar2);
                        oVar8.m();
                        return new d();
                    }
                }, c0691n2);
                C0663c.e(c0691n2, oVar8, new AndroidPopup_androidKt$Popup$5(oVar8, null));
                androidx.compose.ui.p pVarM4 = AbstractC0760q.m(androidx.compose.ui.m.f11532a, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((InterfaceC0759p) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0759p interfaceC0759p) {
                        InterfaceC0759p interfaceC0759pH = interfaceC0759p.H();
                        kotlin.jvm.internal.h.d(interfaceC0759pH);
                        oVar8.l(interfaceC0759pH);
                    }
                });
                e eVar4 = new e(oVar8, layoutDirection4);
                c0691n2.U(-1323940314);
                i15 = c0691n2.f10798P;
                InterfaceC0688l0 interfaceC0688l0M4 = c0691n2.m();
                InterfaceC0776h.f11724n1.getClass();
                aVar5 = C0775g.f11719b;
                androidx.compose.runtime.internal.a aVarL4 = AbstractC0760q.l(pVarM4);
                c0691n2.X();
                if (c0691n2.f10797O) {
                    c0691n2.l(aVar5);
                } else {
                    c0691n2.g0();
                }
                C0663c.R(c0691n2, eVar4, C0775g.f11722f);
                C0663c.R(c0691n2, interfaceC0688l0M4, C0775g.f11721e);
                function3 = C0775g.f11723g;
                if (c0691n2.f10797O) {
                    d1.v(i15, c0691n2, i15, function3);
                } else {
                    d1.v(i15, c0691n2, i15, function3);
                }
                d1.w(0, aVarL4, new x0(c0691n2), c0691n2, 2058660585);
                d1.z(c0691n2, false, z14, false);
                c0691n3 = c0691n2;
                aVar6 = aVar14;
                sVar4 = sVar3;
            } else {
                if (i16 != 0) {
                    aVar3 = null;
                } else {
                    aVar3 = aVar2;
                }
                if (i12 != 0) {
                    sVar3 = new s(false, 63);
                } else {
                    sVar3 = sVar2;
                }
                view = (View) c0691n4.k(N.f11855f);
                bVar = (T.b) c0691n4.k(AbstractC0801d0.f11932e);
                str = (String) c0691n4.k(f12511a);
                final LayoutDirection layoutDirection5 = (LayoutDirection) c0691n4.k(AbstractC0801d0.k);
                c0687lM = C0663c.M(c0691n4);
                interfaceC0662b0N = C0663c.N(function2, c0691n4);
                uuid = (UUID) androidx.compose.runtime.saveable.a.d(new Object[0], null, new p051dc.a() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupId$1
                    @Override // p051dc.a
                    public final UUID invoke() {
                        return UUID.randomUUID();
                    }
                }, c0691n4, 3080, 6);
                c0691n4.U(-492369756);
                objJ = c0691n4.J();
                if (objJ == C0681i.f10754a) {
                    p051dc.a aVar15 = aVar3;
                    z10 = true;
                    c0691n = c0691n4;
                    final o oVar9 = new o(aVar15, sVar3, str, view, bVar, rVar2, uuid);
                    aVar4 = aVar15;
                    rVar2 = rVar2;
                    oVar9.i(c0687lM, new androidx.compose.runtime.internal.a(1302892335, new Function2() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        /* JADX WARN: Type inference failed for: r0v7, types: [androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1$3, kotlin.jvm.internal.Lambda] */
                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i17) {
                            if ((i17 & 11) == 2) {
                                C0691n c0691n5 = (C0691n) interfaceC0683j2;
                                if (c0691n5.z()) {
                                    c0691n5.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(androidx.compose.ui.m.f11532a, false, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((v) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(v vVar) {
                                    y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
                                    ((androidx.compose.ui.semantics.k) vVar).d(androidx.compose.ui.semantics.r.f12155q, kotlin.m.f33901a);
                                }
                            });
                            final o oVar10 = oVar9;
                            androidx.compose.ui.p pVarA = androidx.compose.ui.draw.f.a(AbstractC0760q.n(pVarB, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.2
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    m371invokeozmzZPI(((T.k) obj).f4796a);
                                    return kotlin.m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
                                public final void m371invokeozmzZPI(long j) {
                                    oVar10.m374setPopupContentSizefhxjrPA(new T.k(j));
                                    oVar10.m();
                                }
                            }), oVar9.getCanCalculatePosition() ? 1.0f : CropImageView.DEFAULT_ASPECT_RATIO);
                            final Q0 q3 = interfaceC0662b0N;
                            androidx.compose.runtime.internal.a aVarB = androidx.compose.runtime.internal.b.b(interfaceC0683j2, 606497925, new Function2() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.3
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j3, int i18) {
                                    if ((i18 & 11) == 2) {
                                        C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                        if (c0691n6.z()) {
                                            c0691n6.N();
                                            return;
                                        }
                                    }
                                    Q0 q6 = q3;
                                    H h10 = f.f12511a;
                                    ((Function2) q6.getValue()).invoke(interfaceC0683j3, 0);
                                }
                            });
                            C0691n c0691n6 = (C0691n) interfaceC0683j2;
                            c0691n6.U(1406149896);
                            b bVar2 = b.c;
                            c0691n6.U(-1323940314);
                            int i18 = c0691n6.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M5 = c0691n6.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar16 = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL5 = AbstractC0760q.l(pVarA);
                            c0691n6.X();
                            if (c0691n6.f10797O) {
                                c0691n6.l(aVar16);
                            } else {
                                c0691n6.g0();
                            }
                            C0663c.R(c0691n6, bVar2, C0775g.f11722f);
                            C0663c.R(c0691n6, interfaceC0688l0M5, C0775g.f11721e);
                            Function2 function4 = C0775g.f11723g;
                            if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i18))) {
                                d1.v(i18, c0691n6, i18, function4);
                            }
                            d1.w(0, aVarL5, new x0(c0691n6), c0691n6, 2058660585);
                            aVarB.invoke(c0691n6, 6);
                            c0691n6.q(false);
                            c0691n6.q(true);
                            c0691n6.q(false);
                            c0691n6.q(false);
                        }
                    }, true));
                    c0691n.d0(oVar9);
                    objJ = oVar9;
                } else {
                    c0691n = c0691n4;
                    aVar4 = aVar3;
                    z10 = true;
                }
                c0691n.q(false);
                final o oVar10 = (o) objJ;
                c0691n2 = c0691n;
                boolean z15 = z10;
                final p051dc.a aVar16 = aVar4;
                C0663c.d(oVar10, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final F invoke(G g3) {
                        o oVar11 = oVar10;
                        oVar11.f12532n.addView(oVar11, oVar11.f12533o);
                        oVar10.j(aVar16, sVar3, str, layoutDirection5);
                        return new androidx.activity.compose.c(oVar10, 11);
                    }
                }, c0691n2);
                C0663c.g(new p051dc.a() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m370invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m370invoke() {
                        oVar10.j(aVar16, sVar3, str, layoutDirection5);
                    }
                }, c0691n2);
                C0663c.d(rVar2, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final F invoke(G g3) {
                        oVar10.setPositionProvider(rVar2);
                        oVar10.m();
                        return new d();
                    }
                }, c0691n2);
                C0663c.e(c0691n2, oVar10, new AndroidPopup_androidKt$Popup$5(oVar10, null));
                androidx.compose.ui.p pVarM5 = AbstractC0760q.m(androidx.compose.ui.m.f11532a, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((InterfaceC0759p) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0759p interfaceC0759p) {
                        InterfaceC0759p interfaceC0759pH = interfaceC0759p.H();
                        kotlin.jvm.internal.h.d(interfaceC0759pH);
                        oVar10.l(interfaceC0759pH);
                    }
                });
                e eVar5 = new e(oVar10, layoutDirection5);
                c0691n2.U(-1323940314);
                i15 = c0691n2.f10798P;
                InterfaceC0688l0 interfaceC0688l0M5 = c0691n2.m();
                InterfaceC0776h.f11724n1.getClass();
                aVar5 = C0775g.f11719b;
                androidx.compose.runtime.internal.a aVarL5 = AbstractC0760q.l(pVarM5);
                c0691n2.X();
                if (c0691n2.f10797O) {
                    c0691n2.l(aVar5);
                } else {
                    c0691n2.g0();
                }
                C0663c.R(c0691n2, eVar5, C0775g.f11722f);
                C0663c.R(c0691n2, interfaceC0688l0M5, C0775g.f11721e);
                function3 = C0775g.f11723g;
                if (c0691n2.f10797O) {
                    d1.v(i15, c0691n2, i15, function3);
                } else {
                    d1.v(i15, c0691n2, i15, function3);
                }
                d1.w(0, aVarL5, new x0(c0691n2), c0691n2, 2058660585);
                d1.z(c0691n2, false, z15, false);
                c0691n3 = c0691n2;
                aVar6 = aVar16;
                sVar4 = sVar3;
            }
            c0699r0S = c0691n3.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$9
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i17) {
                        f.a(rVar2, aVar6, sVar4, function2, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 384;
        sVar2 = sVar;
        if ((i10 & 8) != 0) {
            i11 |= 3072;
        } else if ((i3 & 7168) == 0) {
            if (c0691n4.h(function2)) {
                i14 = 2048;
            } else {
                i14 = 1024;
            }
            i11 |= i14;
        }
        if ((i11 & 5851) == 1170) {
            if (i16 != 0) {
                aVar3 = null;
            } else {
                aVar3 = aVar2;
            }
            if (i12 != 0) {
                sVar3 = new s(false, 63);
            } else {
                sVar3 = sVar2;
            }
            view = (View) c0691n4.k(N.f11855f);
            bVar = (T.b) c0691n4.k(AbstractC0801d0.f11932e);
            str = (String) c0691n4.k(f12511a);
            final LayoutDirection layoutDirection6 = (LayoutDirection) c0691n4.k(AbstractC0801d0.k);
            c0687lM = C0663c.M(c0691n4);
            interfaceC0662b0N = C0663c.N(function2, c0691n4);
            uuid = (UUID) androidx.compose.runtime.saveable.a.d(new Object[0], null, new p051dc.a() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupId$1
                @Override // p051dc.a
                public final UUID invoke() {
                    return UUID.randomUUID();
                }
            }, c0691n4, 3080, 6);
            c0691n4.U(-492369756);
            objJ = c0691n4.J();
            if (objJ == C0681i.f10754a) {
                p051dc.a aVar17 = aVar3;
                z10 = true;
                c0691n = c0691n4;
                final o oVar11 = new o(aVar17, sVar3, str, view, bVar, rVar2, uuid);
                aVar4 = aVar17;
                rVar2 = rVar2;
                oVar11.i(c0687lM, new androidx.compose.runtime.internal.a(1302892335, new Function2() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    /* JADX WARN: Type inference failed for: r0v7, types: [androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1$3, kotlin.jvm.internal.Lambda] */
                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i17) {
                        if ((i17 & 11) == 2) {
                            C0691n c0691n5 = (C0691n) interfaceC0683j2;
                            if (c0691n5.z()) {
                                c0691n5.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(androidx.compose.ui.m.f11532a, false, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((v) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(v vVar) {
                                y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
                                ((androidx.compose.ui.semantics.k) vVar).d(androidx.compose.ui.semantics.r.f12155q, kotlin.m.f33901a);
                            }
                        });
                        final o oVar12 = oVar11;
                        androidx.compose.ui.p pVarA = androidx.compose.ui.draw.f.a(AbstractC0760q.n(pVarB, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.2
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                m371invokeozmzZPI(((T.k) obj).f4796a);
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
                            public final void m371invokeozmzZPI(long j) {
                                oVar12.m374setPopupContentSizefhxjrPA(new T.k(j));
                                oVar12.m();
                            }
                        }), oVar11.getCanCalculatePosition() ? 1.0f : CropImageView.DEFAULT_ASPECT_RATIO);
                        final Q0 q3 = interfaceC0662b0N;
                        androidx.compose.runtime.internal.a aVarB = androidx.compose.runtime.internal.b.b(interfaceC0683j2, 606497925, new Function2() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.3
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i18) {
                                if ((i18 & 11) == 2) {
                                    C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                    if (c0691n6.z()) {
                                        c0691n6.N();
                                        return;
                                    }
                                }
                                Q0 q6 = q3;
                                H h10 = f.f12511a;
                                ((Function2) q6.getValue()).invoke(interfaceC0683j3, 0);
                            }
                        });
                        C0691n c0691n6 = (C0691n) interfaceC0683j2;
                        c0691n6.U(1406149896);
                        b bVar2 = b.c;
                        c0691n6.U(-1323940314);
                        int i18 = c0691n6.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M6 = c0691n6.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar18 = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL6 = AbstractC0760q.l(pVarA);
                        c0691n6.X();
                        if (c0691n6.f10797O) {
                            c0691n6.l(aVar18);
                        } else {
                            c0691n6.g0();
                        }
                        C0663c.R(c0691n6, bVar2, C0775g.f11722f);
                        C0663c.R(c0691n6, interfaceC0688l0M6, C0775g.f11721e);
                        Function2 function4 = C0775g.f11723g;
                        if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i18))) {
                            d1.v(i18, c0691n6, i18, function4);
                        }
                        d1.w(0, aVarL6, new x0(c0691n6), c0691n6, 2058660585);
                        aVarB.invoke(c0691n6, 6);
                        c0691n6.q(false);
                        c0691n6.q(true);
                        c0691n6.q(false);
                        c0691n6.q(false);
                    }
                }, true));
                c0691n.d0(oVar11);
                objJ = oVar11;
            } else {
                c0691n = c0691n4;
                aVar4 = aVar3;
                z10 = true;
            }
            c0691n.q(false);
            final o oVar12 = (o) objJ;
            c0691n2 = c0691n;
            boolean z16 = z10;
            final p051dc.a aVar18 = aVar4;
            C0663c.d(oVar12, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final F invoke(G g3) {
                    o oVar13 = oVar12;
                    oVar13.f12532n.addView(oVar13, oVar13.f12533o);
                    oVar12.j(aVar18, sVar3, str, layoutDirection6);
                    return new androidx.activity.compose.c(oVar12, 11);
                }
            }, c0691n2);
            C0663c.g(new p051dc.a() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m370invoke();
                    return kotlin.m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m370invoke() {
                    oVar12.j(aVar18, sVar3, str, layoutDirection6);
                }
            }, c0691n2);
            C0663c.d(rVar2, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final F invoke(G g3) {
                    oVar12.setPositionProvider(rVar2);
                    oVar12.m();
                    return new d();
                }
            }, c0691n2);
            C0663c.e(c0691n2, oVar12, new AndroidPopup_androidKt$Popup$5(oVar12, null));
            androidx.compose.ui.p pVarM6 = AbstractC0760q.m(androidx.compose.ui.m.f11532a, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((InterfaceC0759p) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0759p interfaceC0759p) {
                    InterfaceC0759p interfaceC0759pH = interfaceC0759p.H();
                    kotlin.jvm.internal.h.d(interfaceC0759pH);
                    oVar12.l(interfaceC0759pH);
                }
            });
            e eVar6 = new e(oVar12, layoutDirection6);
            c0691n2.U(-1323940314);
            i15 = c0691n2.f10798P;
            InterfaceC0688l0 interfaceC0688l0M6 = c0691n2.m();
            InterfaceC0776h.f11724n1.getClass();
            aVar5 = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL6 = AbstractC0760q.l(pVarM6);
            c0691n2.X();
            if (c0691n2.f10797O) {
                c0691n2.l(aVar5);
            } else {
                c0691n2.g0();
            }
            C0663c.R(c0691n2, eVar6, C0775g.f11722f);
            C0663c.R(c0691n2, interfaceC0688l0M6, C0775g.f11721e);
            function3 = C0775g.f11723g;
            if (c0691n2.f10797O) {
                d1.v(i15, c0691n2, i15, function3);
            } else {
                d1.v(i15, c0691n2, i15, function3);
            }
            d1.w(0, aVarL6, new x0(c0691n2), c0691n2, 2058660585);
            d1.z(c0691n2, false, z16, false);
            c0691n3 = c0691n2;
            aVar6 = aVar18;
            sVar4 = sVar3;
        } else {
            if (i16 != 0) {
                aVar3 = null;
            } else {
                aVar3 = aVar2;
            }
            if (i12 != 0) {
                sVar3 = new s(false, 63);
            } else {
                sVar3 = sVar2;
            }
            view = (View) c0691n4.k(N.f11855f);
            bVar = (T.b) c0691n4.k(AbstractC0801d0.f11932e);
            str = (String) c0691n4.k(f12511a);
            final LayoutDirection layoutDirection7 = (LayoutDirection) c0691n4.k(AbstractC0801d0.k);
            c0687lM = C0663c.M(c0691n4);
            interfaceC0662b0N = C0663c.N(function2, c0691n4);
            uuid = (UUID) androidx.compose.runtime.saveable.a.d(new Object[0], null, new p051dc.a() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupId$1
                @Override // p051dc.a
                public final UUID invoke() {
                    return UUID.randomUUID();
                }
            }, c0691n4, 3080, 6);
            c0691n4.U(-492369756);
            objJ = c0691n4.J();
            if (objJ == C0681i.f10754a) {
                p051dc.a aVar19 = aVar3;
                z10 = true;
                c0691n = c0691n4;
                final o oVar13 = new o(aVar19, sVar3, str, view, bVar, rVar2, uuid);
                aVar4 = aVar19;
                rVar2 = rVar2;
                oVar13.i(c0687lM, new androidx.compose.runtime.internal.a(1302892335, new Function2() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    /* JADX WARN: Type inference failed for: r0v7, types: [androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1$3, kotlin.jvm.internal.Lambda] */
                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i17) {
                        if ((i17 & 11) == 2) {
                            C0691n c0691n5 = (C0691n) interfaceC0683j2;
                            if (c0691n5.z()) {
                                c0691n5.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(androidx.compose.ui.m.f11532a, false, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((v) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(v vVar) {
                                y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
                                ((androidx.compose.ui.semantics.k) vVar).d(androidx.compose.ui.semantics.r.f12155q, kotlin.m.f33901a);
                            }
                        });
                        final o oVar14 = oVar13;
                        androidx.compose.ui.p pVarA = androidx.compose.ui.draw.f.a(AbstractC0760q.n(pVarB, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.2
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                m371invokeozmzZPI(((T.k) obj).f4796a);
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
                            public final void m371invokeozmzZPI(long j) {
                                oVar14.m374setPopupContentSizefhxjrPA(new T.k(j));
                                oVar14.m();
                            }
                        }), oVar13.getCanCalculatePosition() ? 1.0f : CropImageView.DEFAULT_ASPECT_RATIO);
                        final Q0 q3 = interfaceC0662b0N;
                        androidx.compose.runtime.internal.a aVarB = androidx.compose.runtime.internal.b.b(interfaceC0683j2, 606497925, new Function2() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.3
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i18) {
                                if ((i18 & 11) == 2) {
                                    C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                    if (c0691n6.z()) {
                                        c0691n6.N();
                                        return;
                                    }
                                }
                                Q0 q6 = q3;
                                H h10 = f.f12511a;
                                ((Function2) q6.getValue()).invoke(interfaceC0683j3, 0);
                            }
                        });
                        C0691n c0691n6 = (C0691n) interfaceC0683j2;
                        c0691n6.U(1406149896);
                        b bVar2 = b.c;
                        c0691n6.U(-1323940314);
                        int i18 = c0691n6.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M7 = c0691n6.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar110 = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL7 = AbstractC0760q.l(pVarA);
                        c0691n6.X();
                        if (c0691n6.f10797O) {
                            c0691n6.l(aVar110);
                        } else {
                            c0691n6.g0();
                        }
                        C0663c.R(c0691n6, bVar2, C0775g.f11722f);
                        C0663c.R(c0691n6, interfaceC0688l0M7, C0775g.f11721e);
                        Function2 function4 = C0775g.f11723g;
                        if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i18))) {
                            d1.v(i18, c0691n6, i18, function4);
                        }
                        d1.w(0, aVarL7, new x0(c0691n6), c0691n6, 2058660585);
                        aVarB.invoke(c0691n6, 6);
                        c0691n6.q(false);
                        c0691n6.q(true);
                        c0691n6.q(false);
                        c0691n6.q(false);
                    }
                }, true));
                c0691n.d0(oVar13);
                objJ = oVar13;
            } else {
                c0691n = c0691n4;
                aVar4 = aVar3;
                z10 = true;
            }
            c0691n.q(false);
            final o oVar14 = (o) objJ;
            c0691n2 = c0691n;
            boolean z17 = z10;
            final p051dc.a aVar110 = aVar4;
            C0663c.d(oVar14, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final F invoke(G g3) {
                    o oVar15 = oVar14;
                    oVar15.f12532n.addView(oVar15, oVar15.f12533o);
                    oVar14.j(aVar110, sVar3, str, layoutDirection7);
                    return new androidx.activity.compose.c(oVar14, 11);
                }
            }, c0691n2);
            C0663c.g(new p051dc.a() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m370invoke();
                    return kotlin.m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m370invoke() {
                    oVar14.j(aVar110, sVar3, str, layoutDirection7);
                }
            }, c0691n2);
            C0663c.d(rVar2, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final F invoke(G g3) {
                    oVar14.setPositionProvider(rVar2);
                    oVar14.m();
                    return new d();
                }
            }, c0691n2);
            C0663c.e(c0691n2, oVar14, new AndroidPopup_androidKt$Popup$5(oVar14, null));
            androidx.compose.ui.p pVarM7 = AbstractC0760q.m(androidx.compose.ui.m.f11532a, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((InterfaceC0759p) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0759p interfaceC0759p) {
                    InterfaceC0759p interfaceC0759pH = interfaceC0759p.H();
                    kotlin.jvm.internal.h.d(interfaceC0759pH);
                    oVar14.l(interfaceC0759pH);
                }
            });
            e eVar7 = new e(oVar14, layoutDirection7);
            c0691n2.U(-1323940314);
            i15 = c0691n2.f10798P;
            InterfaceC0688l0 interfaceC0688l0M7 = c0691n2.m();
            InterfaceC0776h.f11724n1.getClass();
            aVar5 = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL7 = AbstractC0760q.l(pVarM7);
            c0691n2.X();
            if (c0691n2.f10797O) {
                c0691n2.l(aVar5);
            } else {
                c0691n2.g0();
            }
            C0663c.R(c0691n2, eVar7, C0775g.f11722f);
            C0663c.R(c0691n2, interfaceC0688l0M7, C0775g.f11721e);
            function3 = C0775g.f11723g;
            if (c0691n2.f10797O) {
                d1.v(i15, c0691n2, i15, function3);
            } else {
                d1.v(i15, c0691n2, i15, function3);
            }
            d1.w(0, aVarL7, new x0(c0691n2), c0691n2, 2058660585);
            d1.z(c0691n2, false, z17, false);
            c0691n3 = c0691n2;
            aVar6 = aVar110;
            sVar4 = sVar3;
        }
        c0699r0S = c0691n3.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$9
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i17) {
                    f.a(rVar2, aVar6, sVar4, function2, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }

    public static final boolean b(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }
}
