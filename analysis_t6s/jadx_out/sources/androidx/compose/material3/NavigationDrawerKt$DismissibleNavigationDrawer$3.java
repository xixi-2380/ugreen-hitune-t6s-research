package androidx.compose.material3;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.C0713x;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import androidx.compose.ui.platform.AbstractC0801d0;
import androidx.compose.ui.unit.LayoutDirection;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class NavigationDrawerKt$DismissibleNavigationDrawer$3 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2 $content;
    final /* synthetic */ Function2 $drawerContent;
    final /* synthetic */ V0 $drawerState;
    final /* synthetic */ boolean $gesturesEnabled;
    final /* synthetic */ androidx.compose.ui.p $modifier;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationDrawerKt$DismissibleNavigationDrawer$3(Function2 function2, androidx.compose.ui.p pVar, V0 v1, boolean z10, Function2 function3, int i3, int i10) {
        super(2);
        this.$drawerContent = function2;
        this.$modifier = pVar;
        this.$drawerState = v1;
        this.$gesturesEnabled = z10;
        this.$content = function3;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:106:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:108:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:114:0x0205 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x020a  */
    /* JADX WARN: Code duplicated, block: B:120:0x0231  */
    /* JADX WARN: Code duplicated, block: B:121:0x0235  */
    /* JADX WARN: Code duplicated, block: B:124:0x0242  */
    /* JADX WARN: Code duplicated, block: B:128:0x0255  */
    /* JADX WARN: Code duplicated, block: B:131:0x026a  */
    /* JADX WARN: Code duplicated, block: B:133:0x0270  */
    /* JADX WARN: Code duplicated, block: B:139:0x0283  */
    /* JADX WARN: Code duplicated, block: B:141:0x0287  */
    /* JADX WARN: Code duplicated, block: B:144:0x02be  */
    /* JADX WARN: Code duplicated, block: B:145:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:148:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:152:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:155:0x0319  */
    /* JADX WARN: Code duplicated, block: B:156:0x031d  */
    /* JADX WARN: Code duplicated, block: B:159:0x032a  */
    /* JADX WARN: Code duplicated, block: B:163:0x033d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0123  */
    /* JADX WARN: Code duplicated, block: B:88:0x0147  */
    /* JADX WARN: Code duplicated, block: B:91:0x016d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0170  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:99:0x01cc  */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        androidx.compose.ui.p pVar;
        boolean z10;
        final T.b bVar;
        final float f10;
        int i11;
        boolean zF;
        Object objJ;
        androidx.compose.runtime.T t3;
        Object objJ2;
        final kotlinx.coroutines.internal.e eVar;
        final String strL;
        boolean z11;
        int i12;
        p051dc.a aVar;
        Function2 function2;
        androidx.compose.ui.m mVar;
        boolean z12;
        Object objJ3;
        boolean z13;
        int i13;
        boolean zF2;
        Object objJ4;
        int i14;
        int i15;
        boolean z14;
        V0 v1;
        androidx.compose.ui.p pVar2;
        Function2 function3 = this.$drawerContent;
        androidx.compose.ui.p pVar3 = this.$modifier;
        final V0 v0C = this.$drawerState;
        boolean z15 = this.$gesturesEnabled;
        Function2 function4 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i16 = this.$$default;
        float f11 = AbstractC0559e2.f10150a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(398812198);
        if ((i16 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.h(function3) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i17 = i16 & 2;
        if (i17 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.f(pVar3) ? 32 : 16;
        }
        if ((iV & 384) == 0) {
            i10 |= ((i16 & 4) == 0 && c0691n.f(v0C)) ? 256 : 128;
        }
        int i18 = i16 & 8;
        if (i18 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n.g(z15) ? 2048 : 1024;
        }
        if ((i16 & 16) != 0) {
            i10 |= 24576;
        } else if ((iV & 24576) == 0) {
            i10 |= c0691n.h(function4) ? 16384 : 8192;
        }
        if ((i10 & 9363) == 9362 && c0691n.z()) {
            c0691n.N();
            z14 = z15;
            v1 = v0C;
            pVar2 = pVar3;
        } else {
            c0691n.P();
            int i19 = iV & 1;
            androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
            if (i19 == 0 || c0691n.y()) {
                if (i17 != 0) {
                    pVar3 = mVar2;
                }
                if ((i16 & 4) != 0) {
                    v0C = AbstractC0559e2.c(DrawerValue.Closed, c0691n);
                    i10 &= -897;
                }
                if (i18 != 0) {
                    pVar = pVar3;
                    z10 = true;
                }
                c0691n.r();
                bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                f10 = -bVar.k0(p285y.E.f38542h);
                c0691n.U(171918245);
                i11 = (i10 & 896) ^ 384;
                zF = ((i11 <= 256 && c0691n.f(v0C)) || (i10 & 384) == 256) | c0691n.f(bVar) | c0691n.c(f10);
                objJ = c0691n.J();
                t3 = C0681i.f10754a;
                if (zF || objJ == t3) {
                    final float f12 = CropImageView.DEFAULT_ASPECT_RATIO;
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m232invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m232invoke() {
                            V0 v3 = v0C;
                            v3.f10040b.setValue(bVar);
                            C0601n c0601n = v0C.f10039a;
                            final float f13 = f10;
                            final float f14 = f12;
                            C0601n.k(c0601n, AbstractC0581j.f(new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((T0) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(T0 t8) {
                                    t8.a(DrawerValue.Closed, f13);
                                    t8.a(DrawerValue.Open, f14);
                                }
                            }));
                        }
                    };
                    c0691n.d0(objJ);
                }
                c0691n.q(false);
                C0663c.g((p051dc.a) objJ, c0691n);
                c0691n.U(773894976);
                c0691n.U(-492369756);
                objJ2 = c0691n.J();
                if (objJ2 == t3) {
                    objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n), c0691n);
                }
                c0691n.q(false);
                eVar = ((C0713x) objJ2).f10992a;
                c0691n.q(false);
                strL = AbstractC0581j.L(c0691n, R.string.navigation_menu);
                if (c0691n.k(AbstractC0801d0.k) == LayoutDirection.Rtl) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                androidx.compose.ui.p pVarX = AbstractC0581j.x(pVar, v0C.f10039a, Orientation.Horizontal, z10, z11, 16);
                c0691n.U(733328855);
                androidx.compose.ui.i iVar = androidx.compose.ui.b.f11017a;
                androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n);
                c0691n.U(-1323940314);
                i12 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
                InterfaceC0776h.f11724n1.getClass();
                aVar = C0775g.f11719b;
                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarX);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                Function2 function5 = C0775g.f11722f;
                C0663c.R(c0691n, hC, function5);
                Function2 function6 = C0775g.f11721e;
                C0663c.R(c0691n, interfaceC0688l0M, function6);
                function2 = C0775g.f11723g;
                if (c0691n.f10797O) {
                    mVar = mVar2;
                } else {
                    mVar = mVar2;
                    if (!kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i12))) {
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL, c0691n, 0, 2058660585);
                    c0691n.U(973031425);
                    z12 = (i11 <= 256 && c0691n.f(v0C)) || (i10 & 384) == 256;
                    objJ3 = c0691n.J();
                    if (!z12 || objJ3 == t3) {
                        z13 = false;
                        objJ3 = new C0554d2(v0C, 0);
                        c0691n.d0(objJ3);
                    } else {
                        z13 = false;
                    }
                    androidx.compose.ui.layout.H h10 = (androidx.compose.ui.layout.H) objJ3;
                    c0691n.q(z13);
                    c0691n.U(-1323940314);
                    i13 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M2 = c0691n.m();
                    androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(mVar);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    C0663c.R(c0691n, h10, function5);
                    C0663c.R(c0691n, interfaceC0688l0M2, function6);
                    if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i13))) {
                        androidx.appcompat.widget.d1.v(i13, c0691n, i13, function2);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL2, c0691n, 0, 2058660585);
                    c0691n.U(94149472);
                    zF2 = c0691n.f(strL) | ((i11 <= 256 && c0691n.f(v0C)) || (i10 & 384) == 256) | c0691n.h(eVar);
                    objJ4 = c0691n.J();
                    if (zF2 || objJ4 == t3) {
                        objJ4 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.semantics.v) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                androidx.compose.ui.semantics.t.m(vVar, strL);
                                if (((DrawerValue) v0C.f10039a.f10357g.getValue()) == DrawerValue.Open) {
                                    final V0 v3 = v0C;
                                    final kotlinx.coroutines.B b10 = eVar;
                                    androidx.compose.ui.semantics.k kVar = (androidx.compose.ui.semantics.k) vVar;
                                    kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1.1

                                        /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
                                        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                        @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1$1$1", f = "NavigationDrawer.kt", l = {455}, m = "invokeSuspend")
                                        public static final class C00431 extends SuspendLambda implements Function2 {
                                            final /* synthetic */ V0 $drawerState;
                                            int label;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            public C00431(V0 v1, Continuation<? super C00431> continuation) {
                                                super(2, continuation);
                                                this.$drawerState = v1;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                                return new C00431(this.$drawerState, continuation);
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object obj) {
                                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                                int i3 = this.label;
                                                if (i3 == 0) {
                                                    kotlin.f.b(obj);
                                                    V0 v1 = this.$drawerState;
                                                    this.label = 1;
                                                    if (v1.a(this) == coroutineSingletons) {
                                                        return coroutineSingletons;
                                                    }
                                                } else {
                                                    if (i3 != 1) {
                                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                    }
                                                    kotlin.f.b(obj);
                                                }
                                                return kotlin.m.f33901a;
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                                return ((C00431) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                            }
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        @Override // p051dc.a
                                        public final Boolean invoke() {
                                            if (((Boolean) v3.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                                                kotlinx.coroutines.D.A(b10, null, null, new C00431(v3, null), 3);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }));
                                }
                            }
                        };
                        c0691n.d0(objJ4);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.m mVar3 = mVar;
                    androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(mVar3, false, (Function1) objJ4);
                    c0691n.U(733328855);
                    androidx.compose.ui.layout.H hC2 = AbstractC0463n.c(iVar, false, c0691n);
                    c0691n.U(-1323940314);
                    i14 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M3 = c0691n.m();
                    androidx.compose.runtime.internal.a aVarL3 = AbstractC0760q.l(pVarB);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    C0663c.R(c0691n, hC2, function5);
                    C0663c.R(c0691n, interfaceC0688l0M3, function6);
                    if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i14))) {
                        androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL3, c0691n, 0, 2058660585);
                    androidx.appcompat.widget.d1.x(i10 & 14, function3, c0691n, false, true);
                    c0691n.q(false);
                    c0691n.q(false);
                    c0691n.U(733328855);
                    androidx.compose.ui.layout.H hC3 = AbstractC0463n.c(iVar, false, c0691n);
                    c0691n.U(-1323940314);
                    i15 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M4 = c0691n.m();
                    androidx.compose.runtime.internal.a aVarL4 = AbstractC0760q.l(mVar3);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    C0663c.R(c0691n, hC3, function5);
                    C0663c.R(c0691n, interfaceC0688l0M4, function6);
                    if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i15))) {
                        androidx.appcompat.widget.d1.v(i15, c0691n, i15, function2);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL4, c0691n, 0, 2058660585);
                    function4 = function4;
                    androidx.appcompat.widget.d1.x((i10 >> 12) & 14, function4, c0691n, false, true);
                    androidx.appcompat.widget.d1.A(c0691n, false, false, false, true);
                    androidx.appcompat.widget.d1.A(c0691n, false, false, true, false);
                    c0691n.q(false);
                    function3 = function3;
                    z14 = z10;
                    v1 = v0C;
                    pVar2 = pVar;
                }
                androidx.appcompat.widget.d1.v(i12, c0691n, i12, function2);
                androidx.appcompat.widget.d1.y(c0691n, aVarL, c0691n, 0, 2058660585);
                c0691n.U(973031425);
                if (i11 <= 256) {
                }
                objJ3 = c0691n.J();
                if (z12) {
                    z13 = false;
                    objJ3 = new C0554d2(v0C, 0);
                    c0691n.d0(objJ3);
                } else {
                    z13 = false;
                    objJ3 = new C0554d2(v0C, 0);
                    c0691n.d0(objJ3);
                }
                androidx.compose.ui.layout.H h11 = (androidx.compose.ui.layout.H) objJ3;
                c0691n.q(z13);
                c0691n.U(-1323940314);
                i13 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M5 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL5 = AbstractC0760q.l(mVar);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, h11, function5);
                C0663c.R(c0691n, interfaceC0688l0M5, function6);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i13, c0691n, i13, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i13, c0691n, i13, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL5, c0691n, 0, 2058660585);
                c0691n.U(94149472);
                zF2 = c0691n.f(strL) | ((i11 <= 256 && c0691n.f(v0C)) || (i10 & 384) == 256) | c0691n.h(eVar);
                objJ4 = c0691n.J();
                if (zF2) {
                    objJ4 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.m(vVar, strL);
                            if (((DrawerValue) v0C.f10039a.f10357g.getValue()) == DrawerValue.Open) {
                                final V0 v3 = v0C;
                                final kotlinx.coroutines.B b10 = eVar;
                                androidx.compose.ui.semantics.k kVar = (androidx.compose.ui.semantics.k) vVar;
                                kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1.1

                                    /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
                                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                    @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1$1$1", f = "NavigationDrawer.kt", l = {455}, m = "invokeSuspend")
                                    public static final class C00431 extends SuspendLambda implements Function2 {
                                        final /* synthetic */ V0 $drawerState;
                                        int label;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        public C00431(V0 v1, Continuation<? super C00431> continuation) {
                                            super(2, continuation);
                                            this.$drawerState = v1;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                            return new C00431(this.$drawerState, continuation);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object obj) {
                                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                            int i3 = this.label;
                                            if (i3 == 0) {
                                                kotlin.f.b(obj);
                                                V0 v1 = this.$drawerState;
                                                this.label = 1;
                                                if (v1.a(this) == coroutineSingletons) {
                                                    return coroutineSingletons;
                                                }
                                            } else {
                                                if (i3 != 1) {
                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                }
                                                kotlin.f.b(obj);
                                            }
                                            return kotlin.m.f33901a;
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                            return ((C00431) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final Boolean invoke() {
                                        if (((Boolean) v3.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                                            kotlinx.coroutines.D.A(b10, null, null, new C00431(v3, null), 3);
                                        }
                                        return Boolean.TRUE;
                                    }
                                }));
                            }
                        }
                    };
                    c0691n.d0(objJ4);
                } else {
                    objJ4 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.m(vVar, strL);
                            if (((DrawerValue) v0C.f10039a.f10357g.getValue()) == DrawerValue.Open) {
                                final V0 v3 = v0C;
                                final kotlinx.coroutines.B b10 = eVar;
                                androidx.compose.ui.semantics.k kVar = (androidx.compose.ui.semantics.k) vVar;
                                kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1.1

                                    /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
                                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                    @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1$1$1", f = "NavigationDrawer.kt", l = {455}, m = "invokeSuspend")
                                    public static final class C00431 extends SuspendLambda implements Function2 {
                                        final /* synthetic */ V0 $drawerState;
                                        int label;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        public C00431(V0 v1, Continuation<? super C00431> continuation) {
                                            super(2, continuation);
                                            this.$drawerState = v1;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                            return new C00431(this.$drawerState, continuation);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object obj) {
                                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                            int i3 = this.label;
                                            if (i3 == 0) {
                                                kotlin.f.b(obj);
                                                V0 v1 = this.$drawerState;
                                                this.label = 1;
                                                if (v1.a(this) == coroutineSingletons) {
                                                    return coroutineSingletons;
                                                }
                                            } else {
                                                if (i3 != 1) {
                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                }
                                                kotlin.f.b(obj);
                                            }
                                            return kotlin.m.f33901a;
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                            return ((C00431) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final Boolean invoke() {
                                        if (((Boolean) v3.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                                            kotlinx.coroutines.D.A(b10, null, null, new C00431(v3, null), 3);
                                        }
                                        return Boolean.TRUE;
                                    }
                                }));
                            }
                        }
                    };
                    c0691n.d0(objJ4);
                }
                c0691n.q(false);
                androidx.compose.ui.m mVar4 = mVar;
                androidx.compose.ui.p pVarB2 = androidx.compose.ui.semantics.n.b(mVar4, false, (Function1) objJ4);
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC4 = AbstractC0463n.c(iVar, false, c0691n);
                c0691n.U(-1323940314);
                i14 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M6 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL6 = AbstractC0760q.l(pVarB2);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hC4, function5);
                C0663c.R(c0691n, interfaceC0688l0M6, function6);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL6, c0691n, 0, 2058660585);
                androidx.appcompat.widget.d1.x(i10 & 14, function3, c0691n, false, true);
                c0691n.q(false);
                c0691n.q(false);
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC5 = AbstractC0463n.c(iVar, false, c0691n);
                c0691n.U(-1323940314);
                i15 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M7 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL7 = AbstractC0760q.l(mVar4);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hC5, function5);
                C0663c.R(c0691n, interfaceC0688l0M7, function6);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i15, c0691n, i15, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i15, c0691n, i15, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL7, c0691n, 0, 2058660585);
                function4 = function4;
                androidx.appcompat.widget.d1.x((i10 >> 12) & 14, function4, c0691n, false, true);
                androidx.appcompat.widget.d1.A(c0691n, false, false, false, true);
                androidx.appcompat.widget.d1.A(c0691n, false, false, true, false);
                c0691n.q(false);
                function3 = function3;
                z14 = z10;
                v1 = v0C;
                pVar2 = pVar;
            } else {
                c0691n.N();
                if ((i16 & 4) != 0) {
                    i10 &= -897;
                }
            }
            pVar = pVar3;
            z10 = z15;
            c0691n.r();
            bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
            f10 = -bVar.k0(p285y.E.f38542h);
            c0691n.U(171918245);
            i11 = (i10 & 896) ^ 384;
            zF = ((i11 <= 256 && c0691n.f(v0C)) || (i10 & 384) == 256) | c0691n.f(bVar) | c0691n.c(f10);
            objJ = c0691n.J();
            t3 = C0681i.f10754a;
            if (zF) {
                final float f13 = CropImageView.DEFAULT_ASPECT_RATIO;
                objJ = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m232invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m232invoke() {
                        V0 v3 = v0C;
                        v3.f10040b.setValue(bVar);
                        C0601n c0601n = v0C.f10039a;
                        final float f14 = f10;
                        final float f15 = f13;
                        C0601n.k(c0601n, AbstractC0581j.f(new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((T0) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(T0 t8) {
                                t8.a(DrawerValue.Closed, f14);
                                t8.a(DrawerValue.Open, f15);
                            }
                        }));
                    }
                };
                c0691n.d0(objJ);
            } else {
                final float f14 = CropImageView.DEFAULT_ASPECT_RATIO;
                objJ = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m232invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m232invoke() {
                        V0 v3 = v0C;
                        v3.f10040b.setValue(bVar);
                        C0601n c0601n = v0C.f10039a;
                        final float f15 = f10;
                        final float f16 = f14;
                        C0601n.k(c0601n, AbstractC0581j.f(new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((T0) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(T0 t8) {
                                t8.a(DrawerValue.Closed, f15);
                                t8.a(DrawerValue.Open, f16);
                            }
                        }));
                    }
                };
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            C0663c.g((p051dc.a) objJ, c0691n);
            c0691n.U(773894976);
            c0691n.U(-492369756);
            objJ2 = c0691n.J();
            if (objJ2 == t3) {
                objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n), c0691n);
            }
            c0691n.q(false);
            eVar = ((C0713x) objJ2).f10992a;
            c0691n.q(false);
            strL = AbstractC0581j.L(c0691n, R.string.navigation_menu);
            if (c0691n.k(AbstractC0801d0.k) == LayoutDirection.Rtl) {
                z11 = true;
            } else {
                z11 = false;
            }
            androidx.compose.ui.p pVarX2 = AbstractC0581j.x(pVar, v0C.f10039a, Orientation.Horizontal, z10, z11, 16);
            c0691n.U(733328855);
            androidx.compose.ui.i iVar2 = androidx.compose.ui.b.f11017a;
            androidx.compose.ui.layout.H hC6 = AbstractC0463n.c(iVar2, false, c0691n);
            c0691n.U(-1323940314);
            i12 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M8 = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL8 = AbstractC0760q.l(pVarX2);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            Function2 function7 = C0775g.f11722f;
            C0663c.R(c0691n, hC6, function7);
            Function2 function8 = C0775g.f11721e;
            C0663c.R(c0691n, interfaceC0688l0M8, function8);
            function2 = C0775g.f11723g;
            if (c0691n.f10797O) {
                mVar = mVar2;
                if (!kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i12))) {
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL8, c0691n, 0, 2058660585);
                c0691n.U(973031425);
                if (i11 <= 256) {
                }
                objJ3 = c0691n.J();
                if (z12) {
                    z13 = false;
                    objJ3 = new C0554d2(v0C, 0);
                    c0691n.d0(objJ3);
                } else {
                    z13 = false;
                    objJ3 = new C0554d2(v0C, 0);
                    c0691n.d0(objJ3);
                }
                androidx.compose.ui.layout.H h12 = (androidx.compose.ui.layout.H) objJ3;
                c0691n.q(z13);
                c0691n.U(-1323940314);
                i13 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M9 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL9 = AbstractC0760q.l(mVar);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, h12, function7);
                C0663c.R(c0691n, interfaceC0688l0M9, function8);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i13, c0691n, i13, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i13, c0691n, i13, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL9, c0691n, 0, 2058660585);
                c0691n.U(94149472);
                zF2 = c0691n.f(strL) | ((i11 <= 256 && c0691n.f(v0C)) || (i10 & 384) == 256) | c0691n.h(eVar);
                objJ4 = c0691n.J();
                if (zF2) {
                    objJ4 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.m(vVar, strL);
                            if (((DrawerValue) v0C.f10039a.f10357g.getValue()) == DrawerValue.Open) {
                                final V0 v3 = v0C;
                                final kotlinx.coroutines.B b10 = eVar;
                                androidx.compose.ui.semantics.k kVar = (androidx.compose.ui.semantics.k) vVar;
                                kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1.1

                                    /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
                                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                    @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1$1$1", f = "NavigationDrawer.kt", l = {455}, m = "invokeSuspend")
                                    public static final class C00431 extends SuspendLambda implements Function2 {
                                        final /* synthetic */ V0 $drawerState;
                                        int label;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        public C00431(V0 v1, Continuation<? super C00431> continuation) {
                                            super(2, continuation);
                                            this.$drawerState = v1;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                            return new C00431(this.$drawerState, continuation);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object obj) {
                                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                            int i3 = this.label;
                                            if (i3 == 0) {
                                                kotlin.f.b(obj);
                                                V0 v1 = this.$drawerState;
                                                this.label = 1;
                                                if (v1.a(this) == coroutineSingletons) {
                                                    return coroutineSingletons;
                                                }
                                            } else {
                                                if (i3 != 1) {
                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                }
                                                kotlin.f.b(obj);
                                            }
                                            return kotlin.m.f33901a;
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                            return ((C00431) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final Boolean invoke() {
                                        if (((Boolean) v3.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                                            kotlinx.coroutines.D.A(b10, null, null, new C00431(v3, null), 3);
                                        }
                                        return Boolean.TRUE;
                                    }
                                }));
                            }
                        }
                    };
                    c0691n.d0(objJ4);
                } else {
                    objJ4 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.m(vVar, strL);
                            if (((DrawerValue) v0C.f10039a.f10357g.getValue()) == DrawerValue.Open) {
                                final V0 v3 = v0C;
                                final kotlinx.coroutines.B b10 = eVar;
                                androidx.compose.ui.semantics.k kVar = (androidx.compose.ui.semantics.k) vVar;
                                kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1.1

                                    /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
                                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                    @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1$1$1", f = "NavigationDrawer.kt", l = {455}, m = "invokeSuspend")
                                    public static final class C00431 extends SuspendLambda implements Function2 {
                                        final /* synthetic */ V0 $drawerState;
                                        int label;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        public C00431(V0 v1, Continuation<? super C00431> continuation) {
                                            super(2, continuation);
                                            this.$drawerState = v1;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                            return new C00431(this.$drawerState, continuation);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object obj) {
                                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                            int i3 = this.label;
                                            if (i3 == 0) {
                                                kotlin.f.b(obj);
                                                V0 v1 = this.$drawerState;
                                                this.label = 1;
                                                if (v1.a(this) == coroutineSingletons) {
                                                    return coroutineSingletons;
                                                }
                                            } else {
                                                if (i3 != 1) {
                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                }
                                                kotlin.f.b(obj);
                                            }
                                            return kotlin.m.f33901a;
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                            return ((C00431) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final Boolean invoke() {
                                        if (((Boolean) v3.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                                            kotlinx.coroutines.D.A(b10, null, null, new C00431(v3, null), 3);
                                        }
                                        return Boolean.TRUE;
                                    }
                                }));
                            }
                        }
                    };
                    c0691n.d0(objJ4);
                }
                c0691n.q(false);
                androidx.compose.ui.m mVar5 = mVar;
                androidx.compose.ui.p pVarB3 = androidx.compose.ui.semantics.n.b(mVar5, false, (Function1) objJ4);
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC7 = AbstractC0463n.c(iVar2, false, c0691n);
                c0691n.U(-1323940314);
                i14 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M10 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL10 = AbstractC0760q.l(pVarB3);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hC7, function7);
                C0663c.R(c0691n, interfaceC0688l0M10, function8);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL10, c0691n, 0, 2058660585);
                androidx.appcompat.widget.d1.x(i10 & 14, function3, c0691n, false, true);
                c0691n.q(false);
                c0691n.q(false);
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC8 = AbstractC0463n.c(iVar2, false, c0691n);
                c0691n.U(-1323940314);
                i15 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M11 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL11 = AbstractC0760q.l(mVar5);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hC8, function7);
                C0663c.R(c0691n, interfaceC0688l0M11, function8);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i15, c0691n, i15, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i15, c0691n, i15, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL11, c0691n, 0, 2058660585);
                function4 = function4;
                androidx.appcompat.widget.d1.x((i10 >> 12) & 14, function4, c0691n, false, true);
                androidx.appcompat.widget.d1.A(c0691n, false, false, false, true);
                androidx.appcompat.widget.d1.A(c0691n, false, false, true, false);
                c0691n.q(false);
                function3 = function3;
                z14 = z10;
                v1 = v0C;
                pVar2 = pVar;
            } else {
                mVar = mVar2;
            }
            androidx.appcompat.widget.d1.v(i12, c0691n, i12, function2);
            androidx.appcompat.widget.d1.y(c0691n, aVarL8, c0691n, 0, 2058660585);
            c0691n.U(973031425);
            if (i11 <= 256) {
            }
            objJ3 = c0691n.J();
            if (z12) {
                z13 = false;
                objJ3 = new C0554d2(v0C, 0);
                c0691n.d0(objJ3);
            } else {
                z13 = false;
                objJ3 = new C0554d2(v0C, 0);
                c0691n.d0(objJ3);
            }
            androidx.compose.ui.layout.H h13 = (androidx.compose.ui.layout.H) objJ3;
            c0691n.q(z13);
            c0691n.U(-1323940314);
            i13 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M12 = c0691n.m();
            androidx.compose.runtime.internal.a aVarL12 = AbstractC0760q.l(mVar);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, h13, function7);
            C0663c.R(c0691n, interfaceC0688l0M12, function8);
            if (c0691n.f10797O) {
                androidx.appcompat.widget.d1.v(i13, c0691n, i13, function2);
            } else {
                androidx.appcompat.widget.d1.v(i13, c0691n, i13, function2);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL12, c0691n, 0, 2058660585);
            c0691n.U(94149472);
            zF2 = c0691n.f(strL) | ((i11 <= 256 && c0691n.f(v0C)) || (i10 & 384) == 256) | c0691n.h(eVar);
            objJ4 = c0691n.J();
            if (zF2) {
                objJ4 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.semantics.v) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.semantics.v vVar) {
                        androidx.compose.ui.semantics.t.m(vVar, strL);
                        if (((DrawerValue) v0C.f10039a.f10357g.getValue()) == DrawerValue.Open) {
                            final V0 v3 = v0C;
                            final kotlinx.coroutines.B b10 = eVar;
                            androidx.compose.ui.semantics.k kVar = (androidx.compose.ui.semantics.k) vVar;
                            kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1.1

                                /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
                                /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1$1$1", f = "NavigationDrawer.kt", l = {455}, m = "invokeSuspend")
                                public static final class C00431 extends SuspendLambda implements Function2 {
                                    final /* synthetic */ V0 $drawerState;
                                    int label;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public C00431(V0 v1, Continuation<? super C00431> continuation) {
                                        super(2, continuation);
                                        this.$drawerState = v1;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                        return new C00431(this.$drawerState, continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                        int i3 = this.label;
                                        if (i3 == 0) {
                                            kotlin.f.b(obj);
                                            V0 v1 = this.$drawerState;
                                            this.label = 1;
                                            if (v1.a(this) == coroutineSingletons) {
                                                return coroutineSingletons;
                                            }
                                        } else {
                                            if (i3 != 1) {
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            kotlin.f.b(obj);
                                        }
                                        return kotlin.m.f33901a;
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                        return ((C00431) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Boolean invoke() {
                                    if (((Boolean) v3.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                                        kotlinx.coroutines.D.A(b10, null, null, new C00431(v3, null), 3);
                                    }
                                    return Boolean.TRUE;
                                }
                            }));
                        }
                    }
                };
                c0691n.d0(objJ4);
            } else {
                objJ4 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.semantics.v) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.semantics.v vVar) {
                        androidx.compose.ui.semantics.t.m(vVar, strL);
                        if (((DrawerValue) v0C.f10039a.f10357g.getValue()) == DrawerValue.Open) {
                            final V0 v3 = v0C;
                            final kotlinx.coroutines.B b10 = eVar;
                            androidx.compose.ui.semantics.k kVar = (androidx.compose.ui.semantics.k) vVar;
                            kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1.1

                                /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
                                /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1$1$1", f = "NavigationDrawer.kt", l = {455}, m = "invokeSuspend")
                                public static final class C00431 extends SuspendLambda implements Function2 {
                                    final /* synthetic */ V0 $drawerState;
                                    int label;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public C00431(V0 v1, Continuation<? super C00431> continuation) {
                                        super(2, continuation);
                                        this.$drawerState = v1;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                        return new C00431(this.$drawerState, continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                        int i3 = this.label;
                                        if (i3 == 0) {
                                            kotlin.f.b(obj);
                                            V0 v1 = this.$drawerState;
                                            this.label = 1;
                                            if (v1.a(this) == coroutineSingletons) {
                                                return coroutineSingletons;
                                            }
                                        } else {
                                            if (i3 != 1) {
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            kotlin.f.b(obj);
                                        }
                                        return kotlin.m.f33901a;
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                        return ((C00431) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Boolean invoke() {
                                    if (((Boolean) v3.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                                        kotlinx.coroutines.D.A(b10, null, null, new C00431(v3, null), 3);
                                    }
                                    return Boolean.TRUE;
                                }
                            }));
                        }
                    }
                };
                c0691n.d0(objJ4);
            }
            c0691n.q(false);
            androidx.compose.ui.m mVar6 = mVar;
            androidx.compose.ui.p pVarB4 = androidx.compose.ui.semantics.n.b(mVar6, false, (Function1) objJ4);
            c0691n.U(733328855);
            androidx.compose.ui.layout.H hC9 = AbstractC0463n.c(iVar2, false, c0691n);
            c0691n.U(-1323940314);
            i14 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M13 = c0691n.m();
            androidx.compose.runtime.internal.a aVarL13 = AbstractC0760q.l(pVarB4);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hC9, function7);
            C0663c.R(c0691n, interfaceC0688l0M13, function8);
            if (c0691n.f10797O) {
                androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
            } else {
                androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL13, c0691n, 0, 2058660585);
            androidx.appcompat.widget.d1.x(i10 & 14, function3, c0691n, false, true);
            c0691n.q(false);
            c0691n.q(false);
            c0691n.U(733328855);
            androidx.compose.ui.layout.H hC10 = AbstractC0463n.c(iVar2, false, c0691n);
            c0691n.U(-1323940314);
            i15 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M14 = c0691n.m();
            androidx.compose.runtime.internal.a aVarL14 = AbstractC0760q.l(mVar6);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hC10, function7);
            C0663c.R(c0691n, interfaceC0688l0M14, function8);
            if (c0691n.f10797O) {
                androidx.appcompat.widget.d1.v(i15, c0691n, i15, function2);
            } else {
                androidx.appcompat.widget.d1.v(i15, c0691n, i15, function2);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL14, c0691n, 0, 2058660585);
            function4 = function4;
            androidx.appcompat.widget.d1.x((i10 >> 12) & 14, function4, c0691n, false, true);
            androidx.appcompat.widget.d1.A(c0691n, false, false, false, true);
            androidx.appcompat.widget.d1.A(c0691n, false, false, true, false);
            c0691n.q(false);
            function3 = function3;
            z14 = z10;
            v1 = v0C;
            pVar2 = pVar;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new NavigationDrawerKt$DismissibleNavigationDrawer$3(function3, pVar2, v1, z14, function4, iV, i16);
        }
    }
}
