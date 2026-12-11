package androidx.compose.material3;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.C0713x;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import androidx.compose.ui.platform.AbstractC0801d0;
import androidx.compose.ui.unit.LayoutDirection;
import com.iflytek.sparkchain.utils.DataUtil;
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
final class NavigationDrawerKt$ModalNavigationDrawer$3 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2 $content;
    final /* synthetic */ Function2 $drawerContent;
    final /* synthetic */ V0 $drawerState;
    final /* synthetic */ boolean $gesturesEnabled;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ long $scrimColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationDrawerKt$ModalNavigationDrawer$3(Function2 function2, androidx.compose.ui.p pVar, V0 v1, boolean z10, long j, Function2 function3, int i3, int i10) {
        super(2);
        this.$drawerContent = function2;
        this.$modifier = pVar;
        this.$drawerState = v1;
        this.$gesturesEnabled = z10;
        this.$scrimColor = j;
        this.$content = function3;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:108:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:109:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:112:0x020d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0211  */
    /* JADX WARN: Code duplicated, block: B:116:0x0226  */
    /* JADX WARN: Code duplicated, block: B:119:0x0237  */
    /* JADX WARN: Code duplicated, block: B:123:0x0266  */
    /* JADX WARN: Code duplicated, block: B:124:0x026a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0277  */
    /* JADX WARN: Code duplicated, block: B:131:0x028a  */
    /* JADX WARN: Code duplicated, block: B:134:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:135:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:138:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:140:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:142:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:144:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:150:0x02de  */
    /* JADX WARN: Code duplicated, block: B:153:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:154:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:158:0x030a  */
    /* JADX WARN: Code duplicated, block: B:162:0x0314  */
    /* JADX WARN: Code duplicated, block: B:164:0x031a A[PHI: r29
  0x031a: PHI (r29v3 kotlin.jvm.functions.Function2) = (r29v1 kotlin.jvm.functions.Function2), (r29v5 kotlin.jvm.functions.Function2) binds: [B:163:0x0318, B:161:0x0311] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:165:0x031c  */
    /* JADX WARN: Code duplicated, block: B:168:0x0325 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:169:0x0327  */
    /* JADX WARN: Code duplicated, block: B:172:0x035a  */
    /* JADX WARN: Code duplicated, block: B:174:0x0360  */
    /* JADX WARN: Code duplicated, block: B:180:0x036d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:181:0x036f  */
    /* JADX WARN: Code duplicated, block: B:184:0x0391  */
    /* JADX WARN: Code duplicated, block: B:186:0x0397  */
    /* JADX WARN: Code duplicated, block: B:192:0x03aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:193:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:196:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:197:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:200:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:204:0x0405  */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        int i11;
        boolean z10;
        boolean zF;
        Object objJ;
        final float f10;
        boolean z11;
        int i12;
        p051dc.a aVar;
        Function2 function2;
        androidx.compose.runtime.T t3;
        int i13;
        boolean z12;
        boolean z13;
        boolean zH;
        Object objJ2;
        androidx.compose.runtime.T t8;
        final boolean z14;
        Function2 function3;
        boolean z15;
        boolean z16;
        Object objJ3;
        C0691n c0691n;
        boolean z17;
        Object objJ4;
        boolean zF2;
        Object objJ5;
        int i14;
        boolean z18;
        V0 v1;
        long j;
        androidx.compose.ui.p pVar;
        Function2 function4 = this.$drawerContent;
        androidx.compose.ui.p pVar2 = this.$modifier;
        final V0 v0C = this.$drawerState;
        boolean z19 = this.$gesturesEnabled;
        long jB = this.$scrimColor;
        Function2 function5 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i15 = this.$$default;
        float f11 = AbstractC0559e2.f10150a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-1169303680);
        if ((i15 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.h(function4) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i16 = i15 & 2;
        if (i16 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.f(pVar2) ? 32 : 16;
        }
        if ((iV & 384) == 0) {
            i10 |= ((i15 & 4) == 0 && c0691n2.f(v0C)) ? 256 : 128;
        }
        int i17 = i15 & 8;
        if (i17 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n2.g(z19) ? 2048 : 1024;
        }
        if ((iV & 24576) == 0) {
            i10 |= ((i15 & 16) == 0 && c0691n2.e(jB)) ? 16384 : 8192;
        }
        if ((i15 & 32) != 0) {
            i10 |= 196608;
        } else if ((iV & 196608) == 0) {
            i10 |= c0691n2.h(function5) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((74899 & i10) == 74898 && c0691n2.z()) {
            c0691n2.N();
            function3 = function5;
            i11 = i15;
            c0691n = c0691n2;
            j = jB;
            z18 = z19;
            v1 = v0C;
            pVar = pVar2;
        } else {
            c0691n2.P();
            int i18 = iV & 1;
            androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
            if (i18 == 0 || c0691n2.y()) {
                if (i16 != 0) {
                    pVar2 = mVar;
                }
                if ((i15 & 4) != 0) {
                    v0C = AbstractC0559e2.c(DrawerValue.Closed, c0691n2);
                    i10 &= -897;
                }
                if (i17 != 0) {
                    z19 = true;
                }
                if ((i15 & 16) != 0) {
                    float f12 = U0.f10022a;
                    c0691n2.U(-1055074989);
                    jB = C0737u.b(0.32f, AbstractC0572h0.d(p285y.Q.f38653a, c0691n2));
                    c0691n2.q(false);
                    i10 &= -57345;
                }
            } else {
                c0691n2.N();
                if ((i15 & 4) != 0) {
                    i10 &= -897;
                }
                if ((i15 & 16) != 0) {
                    i10 &= -57345;
                }
            }
            boolean z20 = z19;
            int i19 = i10;
            c0691n2.r();
            c0691n2.U(773894976);
            c0691n2.U(-492369756);
            Object objJ6 = c0691n2.J();
            androidx.compose.runtime.T t10 = C0681i.f10754a;
            if (objJ6 == t10) {
                objJ6 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
            }
            c0691n2.q(false);
            final kotlinx.coroutines.internal.e eVar = ((C0713x) objJ6).f10992a;
            c0691n2.q(false);
            final String strL = AbstractC0581j.L(c0691n2, R.string.navigation_menu);
            final T.b bVar = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
            long j2 = jB;
            final float f13 = -bVar.k0(p285y.E.f38542h);
            c0691n2.U(-1870335235);
            int i20 = (i19 & 896) ^ 384;
            if (i20 <= 256 || !c0691n2.f(v0C)) {
                i11 = i15;
                if ((i19 & 384) != 256) {
                    z10 = false;
                }
                zF = z10 | c0691n2.f(bVar) | c0691n2.c(f13);
                objJ = c0691n2.J();
                f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                if (zF || objJ == t10) {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m233invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m233invoke() {
                            V0 v3 = v0C;
                            v3.f10040b.setValue(bVar);
                            C0601n c0601n = v0C.f10039a;
                            final float f14 = f13;
                            final float f15 = f10;
                            C0601n.k(c0601n, AbstractC0581j.f(new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((T0) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(T0 t11) {
                                    t11.a(DrawerValue.Closed, f14);
                                    t11.a(DrawerValue.Open, f15);
                                }
                            }));
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                C0663c.g((p051dc.a) objJ, c0691n2);
                if (c0691n2.k(AbstractC0801d0.k) == LayoutDirection.Rtl) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                androidx.compose.ui.p pVarX = AbstractC0581j.x(pVar2.f0(androidx.compose.foundation.layout.j0.c), v0C.f10039a, Orientation.Horizontal, z20, z11, 16);
                c0691n2.U(733328855);
                androidx.compose.ui.i iVar = androidx.compose.ui.b.f11017a;
                androidx.compose.ui.p pVar3 = pVar2;
                androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n2);
                c0691n2.U(-1323940314);
                i12 = c0691n2.f10798P;
                InterfaceC0688l0 interfaceC0688l0M = c0691n2.m();
                InterfaceC0776h.f11724n1.getClass();
                aVar = C0775g.f11719b;
                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarX);
                c0691n2.X();
                if (c0691n2.f10797O) {
                    c0691n2.l(aVar);
                } else {
                    c0691n2.g0();
                }
                Function2 function6 = C0775g.f11722f;
                C0663c.R(c0691n2, hC, function6);
                Function2 function7 = C0775g.f11721e;
                C0663c.R(c0691n2, interfaceC0688l0M, function7);
                function2 = C0775g.f11723g;
                if (c0691n2.f10797O) {
                    t3 = t10;
                } else {
                    t3 = t10;
                    if (!kotlin.jvm.internal.h.b(c0691n2.J(), Integer.valueOf(i12))) {
                    }
                    androidx.appcompat.widget.d1.y(c0691n2, aVarL, c0691n2, 0, 2058660585);
                    c0691n2.U(733328855);
                    androidx.compose.ui.layout.H hC2 = AbstractC0463n.c(iVar, false, c0691n2);
                    c0691n2.U(-1323940314);
                    i13 = c0691n2.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M2 = c0691n2.m();
                    androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(mVar);
                    c0691n2.X();
                    if (c0691n2.f10797O) {
                        c0691n2.l(aVar);
                    } else {
                        c0691n2.g0();
                    }
                    C0663c.R(c0691n2, hC2, function6);
                    C0663c.R(c0691n2, interfaceC0688l0M2, function7);
                    if (c0691n2.f10797O || !kotlin.jvm.internal.h.b(c0691n2.J(), Integer.valueOf(i13))) {
                        androidx.appcompat.widget.d1.v(i13, c0691n2, i13, function2);
                    }
                    androidx.appcompat.widget.d1.y(c0691n2, aVarL2, c0691n2, 0, 2058660585);
                    androidx.appcompat.widget.d1.x((i19 >> 15) & 14, function5, c0691n2, false, true);
                    c0691n2.q(false);
                    c0691n2.q(false);
                    if (((DrawerValue) v0C.f10039a.f10357g.getValue()) == DrawerValue.Open) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    c0691n2.U(2009208457);
                    if ((i19 & 7168) == 2048) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zH = z13 | ((i20 <= 256 && c0691n2.f(v0C)) || (i19 & 384) == 256) | c0691n2.h(eVar);
                    objJ2 = c0691n2.J();
                    if (zH) {
                        t8 = t3;
                    } else {
                        t8 = t3;
                        if (objJ2 == t8) {
                            z14 = z20;
                        }
                        p051dc.a aVar2 = (p051dc.a) objJ2;
                        c0691n2.q(false);
                        c0691n2.U(2009208746);
                        boolean zC = c0691n2.c(f13);
                        boolean z21 = z12;
                        if (i20 > 256 || !c0691n2.f(v0C)) {
                            function3 = function5;
                            if ((i19 & 384) != 256) {
                                z15 = false;
                            }
                            z16 = zC | z15;
                            objJ3 = c0691n2.J();
                            if (z16 || objJ3 == t8) {
                                final float f14 = CropImageView.DEFAULT_ASPECT_RATIO;
                                objJ3 = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$3$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final Float invoke() {
                                        float f15 = f13;
                                        float f16 = f14;
                                        float f17 = v0C.f10039a.f();
                                        float f18 = AbstractC0559e2.f10150a;
                                        return Float.valueOf(p000a.a.o((f17 - f15) / (f16 - f15), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                                    }
                                };
                                c0691n2.d0(objJ3);
                            }
                            c0691n2.q(false);
                            boolean z22 = z14;
                            AbstractC0559e2.b(z21, aVar2, (p051dc.a) objJ3, j2, c0691n2, (i19 >> 3) & 7168);
                            c0691n = c0691n2;
                            c0691n.U(2009208945);
                            z17 = (i20 <= 256 && c0691n.f(v0C)) || (i19 & 384) == 256;
                            objJ4 = c0691n.J();
                            if (z17 || objJ4 == t8) {
                                objJ4 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$4$1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* synthetic */ Object invoke(Object obj) {
                                        return new T.i(m235invokeBjo55l4((T.b) obj));
                                    }

                                    /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                                    public final long m235invokeBjo55l4(T.b bVar2) {
                                        return ve.a.k(p078fc.b.X(v0C.f10039a.f()), 0);
                                    }
                                };
                                c0691n.d0(objJ4);
                            }
                            c0691n.q(false);
                            androidx.compose.ui.p pVarK = AbstractC0451b.k(mVar, (Function1) objJ4);
                            c0691n.U(2009209171);
                            zF2 = ((i20 <= 256 && c0691n.f(v0C)) || (i19 & 384) == 256) | c0691n.f(strL) | c0691n.h(eVar);
                            objJ5 = c0691n.J();
                            if (zF2 || objJ5 == t8) {
                                objJ5 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1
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
                                            kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1.1

                                                /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1, reason: invalid class name and collision with other inner class name */
                                                /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                                @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1", f = "NavigationDrawer.kt", l = {377}, m = "invokeSuspend")
                                                public static final class C00441 extends SuspendLambda implements Function2 {
                                                    final /* synthetic */ V0 $drawerState;
                                                    int label;

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    public C00441(V0 v1, Continuation<? super C00441> continuation) {
                                                        super(2, continuation);
                                                        this.$drawerState = v1;
                                                    }

                                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                                        return new C00441(this.$drawerState, continuation);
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
                                                        return ((C00441) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                                    }
                                                }

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(0);
                                                }

                                                @Override // p051dc.a
                                                public final Boolean invoke() {
                                                    if (((Boolean) v3.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                                                        kotlinx.coroutines.D.A(b10, null, null, new C00441(v3, null), 3);
                                                    }
                                                    return Boolean.TRUE;
                                                }
                                            }));
                                        }
                                    }
                                };
                                c0691n.d0(objJ5);
                            }
                            c0691n.q(false);
                            androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(pVarK, false, (Function1) objJ5);
                            c0691n.U(733328855);
                            androidx.compose.ui.layout.H hC3 = AbstractC0463n.c(iVar, false, c0691n);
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
                            C0663c.R(c0691n, hC3, function6);
                            C0663c.R(c0691n, interfaceC0688l0M3, function7);
                            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i14))) {
                                androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
                            }
                            androidx.appcompat.widget.d1.y(c0691n, aVarL3, c0691n, 0, 2058660585);
                            function4 = function4;
                            androidx.appcompat.widget.d1.x(i19 & 14, function4, c0691n, false, true);
                            androidx.appcompat.widget.d1.A(c0691n, false, false, false, true);
                            c0691n.q(false);
                            c0691n.q(false);
                            z18 = z22;
                            v1 = v0C;
                            j = j2;
                            pVar = pVar3;
                        } else {
                            function3 = function5;
                        }
                        z15 = true;
                        z16 = zC | z15;
                        objJ3 = c0691n2.J();
                        if (z16) {
                            final float f15 = CropImageView.DEFAULT_ASPECT_RATIO;
                            objJ3 = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Float invoke() {
                                    float f16 = f13;
                                    float f17 = f15;
                                    float f18 = v0C.f10039a.f();
                                    float f19 = AbstractC0559e2.f10150a;
                                    return Float.valueOf(p000a.a.o((f18 - f16) / (f17 - f16), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                                }
                            };
                            c0691n2.d0(objJ3);
                        } else {
                            final float f16 = CropImageView.DEFAULT_ASPECT_RATIO;
                            objJ3 = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Float invoke() {
                                    float f17 = f13;
                                    float f18 = f16;
                                    float f19 = v0C.f10039a.f();
                                    float f110 = AbstractC0559e2.f10150a;
                                    return Float.valueOf(p000a.a.o((f19 - f17) / (f18 - f17), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                                }
                            };
                            c0691n2.d0(objJ3);
                        }
                        c0691n2.q(false);
                        boolean z23 = z14;
                        AbstractC0559e2.b(z21, aVar2, (p051dc.a) objJ3, j2, c0691n2, (i19 >> 3) & 7168);
                        c0691n = c0691n2;
                        c0691n.U(2009208945);
                        if (i20 <= 256) {
                        }
                        objJ4 = c0691n.J();
                        if (z17) {
                            objJ4 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$4$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    return new T.i(m235invokeBjo55l4((T.b) obj));
                                }

                                /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                                public final long m235invokeBjo55l4(T.b bVar2) {
                                    return ve.a.k(p078fc.b.X(v0C.f10039a.f()), 0);
                                }
                            };
                            c0691n.d0(objJ4);
                        } else {
                            objJ4 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$4$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    return new T.i(m235invokeBjo55l4((T.b) obj));
                                }

                                /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                                public final long m235invokeBjo55l4(T.b bVar2) {
                                    return ve.a.k(p078fc.b.X(v0C.f10039a.f()), 0);
                                }
                            };
                            c0691n.d0(objJ4);
                        }
                        c0691n.q(false);
                        androidx.compose.ui.p pVarK2 = AbstractC0451b.k(mVar, (Function1) objJ4);
                        c0691n.U(2009209171);
                        zF2 = ((i20 <= 256 && c0691n.f(v0C)) || (i19 & 384) == 256) | c0691n.f(strL) | c0691n.h(eVar);
                        objJ5 = c0691n.J();
                        if (zF2) {
                            objJ5 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1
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
                                        kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1.1

                                            /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1, reason: invalid class name and collision with other inner class name */
                                            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                            @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1", f = "NavigationDrawer.kt", l = {377}, m = "invokeSuspend")
                                            public static final class C00441 extends SuspendLambda implements Function2 {
                                                final /* synthetic */ V0 $drawerState;
                                                int label;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                public C00441(V0 v1, Continuation<? super C00441> continuation) {
                                                    super(2, continuation);
                                                    this.$drawerState = v1;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                                    return new C00441(this.$drawerState, continuation);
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
                                                    return ((C00441) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                                }
                                            }

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(0);
                                            }

                                            @Override // p051dc.a
                                            public final Boolean invoke() {
                                                if (((Boolean) v3.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                                                    kotlinx.coroutines.D.A(b10, null, null, new C00441(v3, null), 3);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }));
                                    }
                                }
                            };
                            c0691n.d0(objJ5);
                        } else {
                            objJ5 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1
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
                                        kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1.1

                                            /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1, reason: invalid class name and collision with other inner class name */
                                            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                            @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1", f = "NavigationDrawer.kt", l = {377}, m = "invokeSuspend")
                                            public static final class C00441 extends SuspendLambda implements Function2 {
                                                final /* synthetic */ V0 $drawerState;
                                                int label;

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                public C00441(V0 v1, Continuation<? super C00441> continuation) {
                                                    super(2, continuation);
                                                    this.$drawerState = v1;
                                                }

                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                                    return new C00441(this.$drawerState, continuation);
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
                                                    return ((C00441) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                                }
                                            }

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(0);
                                            }

                                            @Override // p051dc.a
                                            public final Boolean invoke() {
                                                if (((Boolean) v3.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                                                    kotlinx.coroutines.D.A(b10, null, null, new C00441(v3, null), 3);
                                                }
                                                return Boolean.TRUE;
                                            }
                                        }));
                                    }
                                }
                            };
                            c0691n.d0(objJ5);
                        }
                        c0691n.q(false);
                        androidx.compose.ui.p pVarB2 = androidx.compose.ui.semantics.n.b(pVarK2, false, (Function1) objJ5);
                        c0691n.U(733328855);
                        androidx.compose.ui.layout.H hC4 = AbstractC0463n.c(iVar, false, c0691n);
                        c0691n.U(-1323940314);
                        i14 = c0691n.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M4 = c0691n.m();
                        androidx.compose.runtime.internal.a aVarL4 = AbstractC0760q.l(pVarB2);
                        c0691n.X();
                        if (c0691n.f10797O) {
                            c0691n.l(aVar);
                        } else {
                            c0691n.g0();
                        }
                        C0663c.R(c0691n, hC4, function6);
                        C0663c.R(c0691n, interfaceC0688l0M4, function7);
                        if (c0691n.f10797O) {
                            androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
                        } else {
                            androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
                        }
                        androidx.appcompat.widget.d1.y(c0691n, aVarL4, c0691n, 0, 2058660585);
                        function4 = function4;
                        androidx.appcompat.widget.d1.x(i19 & 14, function4, c0691n, false, true);
                        androidx.appcompat.widget.d1.A(c0691n, false, false, false, true);
                        c0691n.q(false);
                        c0691n.q(false);
                        z18 = z23;
                        v1 = v0C;
                        j = j2;
                        pVar = pVar3;
                    }
                    z14 = z20;
                    objJ2 = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$2$1

                        /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$2$1$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                        @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$2$1$1", f = "NavigationDrawer.kt", l = {352}, m = "invokeSuspend")
                        public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                            final /* synthetic */ V0 $drawerState;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(V0 v1, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$drawerState = v1;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass1(this.$drawerState, continuation);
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
                                return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m234invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m234invoke() {
                            if (z14 && ((Boolean) v0C.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                                kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(v0C, null), 3);
                            }
                        }
                    };
                    c0691n2.d0(objJ2);
                    p051dc.a aVar3 = (p051dc.a) objJ2;
                    c0691n2.q(false);
                    c0691n2.U(2009208746);
                    boolean zC2 = c0691n2.c(f13);
                    boolean z24 = z12;
                    if (i20 > 256) {
                        function3 = function5;
                        if ((i19 & 384) != 256) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                    } else {
                        function3 = function5;
                        if ((i19 & 384) != 256) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                    }
                    z16 = zC2 | z15;
                    objJ3 = c0691n2.J();
                    if (z16) {
                        final float f17 = CropImageView.DEFAULT_ASPECT_RATIO;
                        objJ3 = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                float f18 = f13;
                                float f19 = f17;
                                float f110 = v0C.f10039a.f();
                                float f111 = AbstractC0559e2.f10150a;
                                return Float.valueOf(p000a.a.o((f110 - f18) / (f19 - f18), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        final float f18 = CropImageView.DEFAULT_ASPECT_RATIO;
                        objJ3 = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                float f19 = f13;
                                float f110 = f18;
                                float f111 = v0C.f10039a.f();
                                float f112 = AbstractC0559e2.f10150a;
                                return Float.valueOf(p000a.a.o((f111 - f19) / (f110 - f19), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    boolean z25 = z14;
                    AbstractC0559e2.b(z24, aVar3, (p051dc.a) objJ3, j2, c0691n2, (i19 >> 3) & 7168);
                    c0691n = c0691n2;
                    c0691n.U(2009208945);
                    if (i20 <= 256) {
                    }
                    objJ4 = c0691n.J();
                    if (z17) {
                        objJ4 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$4$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new T.i(m235invokeBjo55l4((T.b) obj));
                            }

                            /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                            public final long m235invokeBjo55l4(T.b bVar2) {
                                return ve.a.k(p078fc.b.X(v0C.f10039a.f()), 0);
                            }
                        };
                        c0691n.d0(objJ4);
                    } else {
                        objJ4 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$4$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new T.i(m235invokeBjo55l4((T.b) obj));
                            }

                            /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                            public final long m235invokeBjo55l4(T.b bVar2) {
                                return ve.a.k(p078fc.b.X(v0C.f10039a.f()), 0);
                            }
                        };
                        c0691n.d0(objJ4);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarK3 = AbstractC0451b.k(mVar, (Function1) objJ4);
                    c0691n.U(2009209171);
                    zF2 = ((i20 <= 256 && c0691n.f(v0C)) || (i19 & 384) == 256) | c0691n.f(strL) | c0691n.h(eVar);
                    objJ5 = c0691n.J();
                    if (zF2) {
                        objJ5 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1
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
                                    kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1.1

                                        /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1, reason: invalid class name and collision with other inner class name */
                                        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                        @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1", f = "NavigationDrawer.kt", l = {377}, m = "invokeSuspend")
                                        public static final class C00441 extends SuspendLambda implements Function2 {
                                            final /* synthetic */ V0 $drawerState;
                                            int label;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            public C00441(V0 v1, Continuation<? super C00441> continuation) {
                                                super(2, continuation);
                                                this.$drawerState = v1;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                                return new C00441(this.$drawerState, continuation);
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
                                                return ((C00441) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                            }
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        @Override // p051dc.a
                                        public final Boolean invoke() {
                                            if (((Boolean) v3.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                                                kotlinx.coroutines.D.A(b10, null, null, new C00441(v3, null), 3);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }));
                                }
                            }
                        };
                        c0691n.d0(objJ5);
                    } else {
                        objJ5 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1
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
                                    kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1.1

                                        /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1, reason: invalid class name and collision with other inner class name */
                                        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                        @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1", f = "NavigationDrawer.kt", l = {377}, m = "invokeSuspend")
                                        public static final class C00441 extends SuspendLambda implements Function2 {
                                            final /* synthetic */ V0 $drawerState;
                                            int label;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            public C00441(V0 v1, Continuation<? super C00441> continuation) {
                                                super(2, continuation);
                                                this.$drawerState = v1;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                                return new C00441(this.$drawerState, continuation);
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
                                                return ((C00441) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                            }
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        @Override // p051dc.a
                                        public final Boolean invoke() {
                                            if (((Boolean) v3.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                                                kotlinx.coroutines.D.A(b10, null, null, new C00441(v3, null), 3);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }));
                                }
                            }
                        };
                        c0691n.d0(objJ5);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarB3 = androidx.compose.ui.semantics.n.b(pVarK3, false, (Function1) objJ5);
                    c0691n.U(733328855);
                    androidx.compose.ui.layout.H hC5 = AbstractC0463n.c(iVar, false, c0691n);
                    c0691n.U(-1323940314);
                    i14 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M5 = c0691n.m();
                    androidx.compose.runtime.internal.a aVarL5 = AbstractC0760q.l(pVarB3);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    C0663c.R(c0691n, hC5, function6);
                    C0663c.R(c0691n, interfaceC0688l0M5, function7);
                    if (c0691n.f10797O) {
                        androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
                    } else {
                        androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL5, c0691n, 0, 2058660585);
                    function4 = function4;
                    androidx.appcompat.widget.d1.x(i19 & 14, function4, c0691n, false, true);
                    androidx.appcompat.widget.d1.A(c0691n, false, false, false, true);
                    c0691n.q(false);
                    c0691n.q(false);
                    z18 = z25;
                    v1 = v0C;
                    j = j2;
                    pVar = pVar3;
                }
                androidx.appcompat.widget.d1.v(i12, c0691n2, i12, function2);
                androidx.appcompat.widget.d1.y(c0691n2, aVarL, c0691n2, 0, 2058660585);
                c0691n2.U(733328855);
                androidx.compose.ui.layout.H hC6 = AbstractC0463n.c(iVar, false, c0691n2);
                c0691n2.U(-1323940314);
                i13 = c0691n2.f10798P;
                InterfaceC0688l0 interfaceC0688l0M6 = c0691n2.m();
                androidx.compose.runtime.internal.a aVarL6 = AbstractC0760q.l(mVar);
                c0691n2.X();
                if (c0691n2.f10797O) {
                    c0691n2.l(aVar);
                } else {
                    c0691n2.g0();
                }
                C0663c.R(c0691n2, hC6, function6);
                C0663c.R(c0691n2, interfaceC0688l0M6, function7);
                if (c0691n2.f10797O) {
                    androidx.appcompat.widget.d1.v(i13, c0691n2, i13, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i13, c0691n2, i13, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n2, aVarL6, c0691n2, 0, 2058660585);
                androidx.appcompat.widget.d1.x((i19 >> 15) & 14, function5, c0691n2, false, true);
                c0691n2.q(false);
                c0691n2.q(false);
                if (((DrawerValue) v0C.f10039a.f10357g.getValue()) == DrawerValue.Open) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                c0691n2.U(2009208457);
                if ((i19 & 7168) == 2048) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zH = z13 | ((i20 <= 256 && c0691n2.f(v0C)) || (i19 & 384) == 256) | c0691n2.h(eVar);
                objJ2 = c0691n2.J();
                if (zH) {
                    t8 = t3;
                    if (objJ2 == t8) {
                        z14 = z20;
                    }
                    p051dc.a aVar4 = (p051dc.a) objJ2;
                    c0691n2.q(false);
                    c0691n2.U(2009208746);
                    boolean zC3 = c0691n2.c(f13);
                    boolean z26 = z12;
                    if (i20 > 256) {
                        function3 = function5;
                        if ((i19 & 384) != 256) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                    } else {
                        function3 = function5;
                        if ((i19 & 384) != 256) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                    }
                    z16 = zC3 | z15;
                    objJ3 = c0691n2.J();
                    if (z16) {
                        final float f19 = CropImageView.DEFAULT_ASPECT_RATIO;
                        objJ3 = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                float f110 = f13;
                                float f111 = f19;
                                float f112 = v0C.f10039a.f();
                                float f113 = AbstractC0559e2.f10150a;
                                return Float.valueOf(p000a.a.o((f112 - f110) / (f111 - f110), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        final float f110 = CropImageView.DEFAULT_ASPECT_RATIO;
                        objJ3 = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                float f111 = f13;
                                float f112 = f110;
                                float f113 = v0C.f10039a.f();
                                float f114 = AbstractC0559e2.f10150a;
                                return Float.valueOf(p000a.a.o((f113 - f111) / (f112 - f111), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    boolean z27 = z14;
                    AbstractC0559e2.b(z26, aVar4, (p051dc.a) objJ3, j2, c0691n2, (i19 >> 3) & 7168);
                    c0691n = c0691n2;
                    c0691n.U(2009208945);
                    if (i20 <= 256) {
                    }
                    objJ4 = c0691n.J();
                    if (z17) {
                        objJ4 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$4$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new T.i(m235invokeBjo55l4((T.b) obj));
                            }

                            /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                            public final long m235invokeBjo55l4(T.b bVar2) {
                                return ve.a.k(p078fc.b.X(v0C.f10039a.f()), 0);
                            }
                        };
                        c0691n.d0(objJ4);
                    } else {
                        objJ4 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$4$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new T.i(m235invokeBjo55l4((T.b) obj));
                            }

                            /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                            public final long m235invokeBjo55l4(T.b bVar2) {
                                return ve.a.k(p078fc.b.X(v0C.f10039a.f()), 0);
                            }
                        };
                        c0691n.d0(objJ4);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarK4 = AbstractC0451b.k(mVar, (Function1) objJ4);
                    c0691n.U(2009209171);
                    zF2 = ((i20 <= 256 && c0691n.f(v0C)) || (i19 & 384) == 256) | c0691n.f(strL) | c0691n.h(eVar);
                    objJ5 = c0691n.J();
                    if (zF2) {
                        objJ5 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1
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
                                    kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1.1

                                        /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1, reason: invalid class name and collision with other inner class name */
                                        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                        @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1", f = "NavigationDrawer.kt", l = {377}, m = "invokeSuspend")
                                        public static final class C00441 extends SuspendLambda implements Function2 {
                                            final /* synthetic */ V0 $drawerState;
                                            int label;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            public C00441(V0 v1, Continuation<? super C00441> continuation) {
                                                super(2, continuation);
                                                this.$drawerState = v1;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                                return new C00441(this.$drawerState, continuation);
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
                                                return ((C00441) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                            }
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        @Override // p051dc.a
                                        public final Boolean invoke() {
                                            if (((Boolean) v3.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                                                kotlinx.coroutines.D.A(b10, null, null, new C00441(v3, null), 3);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }));
                                }
                            }
                        };
                        c0691n.d0(objJ5);
                    } else {
                        objJ5 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1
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
                                    kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1.1

                                        /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1, reason: invalid class name and collision with other inner class name */
                                        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                        @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1", f = "NavigationDrawer.kt", l = {377}, m = "invokeSuspend")
                                        public static final class C00441 extends SuspendLambda implements Function2 {
                                            final /* synthetic */ V0 $drawerState;
                                            int label;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            public C00441(V0 v1, Continuation<? super C00441> continuation) {
                                                super(2, continuation);
                                                this.$drawerState = v1;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                                return new C00441(this.$drawerState, continuation);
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
                                                return ((C00441) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                            }
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        @Override // p051dc.a
                                        public final Boolean invoke() {
                                            if (((Boolean) v3.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                                                kotlinx.coroutines.D.A(b10, null, null, new C00441(v3, null), 3);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }));
                                }
                            }
                        };
                        c0691n.d0(objJ5);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarB4 = androidx.compose.ui.semantics.n.b(pVarK4, false, (Function1) objJ5);
                    c0691n.U(733328855);
                    androidx.compose.ui.layout.H hC7 = AbstractC0463n.c(iVar, false, c0691n);
                    c0691n.U(-1323940314);
                    i14 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M7 = c0691n.m();
                    androidx.compose.runtime.internal.a aVarL7 = AbstractC0760q.l(pVarB4);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    C0663c.R(c0691n, hC7, function6);
                    C0663c.R(c0691n, interfaceC0688l0M7, function7);
                    if (c0691n.f10797O) {
                        androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
                    } else {
                        androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL7, c0691n, 0, 2058660585);
                    function4 = function4;
                    androidx.appcompat.widget.d1.x(i19 & 14, function4, c0691n, false, true);
                    androidx.appcompat.widget.d1.A(c0691n, false, false, false, true);
                    c0691n.q(false);
                    c0691n.q(false);
                    z18 = z27;
                    v1 = v0C;
                    j = j2;
                    pVar = pVar3;
                } else {
                    t8 = t3;
                }
                z14 = z20;
                objJ2 = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$2$1

                    /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$2$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                    @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$2$1$1", f = "NavigationDrawer.kt", l = {352}, m = "invokeSuspend")
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                        final /* synthetic */ V0 $drawerState;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(V0 v1, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$drawerState = v1;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$drawerState, continuation);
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
                            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m234invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m234invoke() {
                        if (z14 && ((Boolean) v0C.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                            kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(v0C, null), 3);
                        }
                    }
                };
                c0691n2.d0(objJ2);
                p051dc.a aVar5 = (p051dc.a) objJ2;
                c0691n2.q(false);
                c0691n2.U(2009208746);
                boolean zC4 = c0691n2.c(f13);
                boolean z28 = z12;
                if (i20 > 256) {
                    function3 = function5;
                    if ((i19 & 384) != 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                } else {
                    function3 = function5;
                    if ((i19 & 384) != 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                }
                z16 = zC4 | z15;
                objJ3 = c0691n2.J();
                if (z16) {
                    final float f111 = CropImageView.DEFAULT_ASPECT_RATIO;
                    objJ3 = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            float f112 = f13;
                            float f113 = f111;
                            float f114 = v0C.f10039a.f();
                            float f115 = AbstractC0559e2.f10150a;
                            return Float.valueOf(p000a.a.o((f114 - f112) / (f113 - f112), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    final float f112 = CropImageView.DEFAULT_ASPECT_RATIO;
                    objJ3 = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            float f113 = f13;
                            float f114 = f112;
                            float f115 = v0C.f10039a.f();
                            float f116 = AbstractC0559e2.f10150a;
                            return Float.valueOf(p000a.a.o((f115 - f113) / (f114 - f113), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                boolean z29 = z14;
                AbstractC0559e2.b(z28, aVar5, (p051dc.a) objJ3, j2, c0691n2, (i19 >> 3) & 7168);
                c0691n = c0691n2;
                c0691n.U(2009208945);
                if (i20 <= 256) {
                }
                objJ4 = c0691n.J();
                if (z17) {
                    objJ4 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$4$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* synthetic */ Object invoke(Object obj) {
                            return new T.i(m235invokeBjo55l4((T.b) obj));
                        }

                        /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                        public final long m235invokeBjo55l4(T.b bVar2) {
                            return ve.a.k(p078fc.b.X(v0C.f10039a.f()), 0);
                        }
                    };
                    c0691n.d0(objJ4);
                } else {
                    objJ4 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$4$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* synthetic */ Object invoke(Object obj) {
                            return new T.i(m235invokeBjo55l4((T.b) obj));
                        }

                        /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                        public final long m235invokeBjo55l4(T.b bVar2) {
                            return ve.a.k(p078fc.b.X(v0C.f10039a.f()), 0);
                        }
                    };
                    c0691n.d0(objJ4);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarK5 = AbstractC0451b.k(mVar, (Function1) objJ4);
                c0691n.U(2009209171);
                zF2 = ((i20 <= 256 && c0691n.f(v0C)) || (i19 & 384) == 256) | c0691n.f(strL) | c0691n.h(eVar);
                objJ5 = c0691n.J();
                if (zF2) {
                    objJ5 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1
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
                                kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1.1

                                    /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1, reason: invalid class name and collision with other inner class name */
                                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                    @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1", f = "NavigationDrawer.kt", l = {377}, m = "invokeSuspend")
                                    public static final class C00441 extends SuspendLambda implements Function2 {
                                        final /* synthetic */ V0 $drawerState;
                                        int label;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        public C00441(V0 v1, Continuation<? super C00441> continuation) {
                                            super(2, continuation);
                                            this.$drawerState = v1;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                            return new C00441(this.$drawerState, continuation);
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
                                            return ((C00441) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final Boolean invoke() {
                                        if (((Boolean) v3.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                                            kotlinx.coroutines.D.A(b10, null, null, new C00441(v3, null), 3);
                                        }
                                        return Boolean.TRUE;
                                    }
                                }));
                            }
                        }
                    };
                    c0691n.d0(objJ5);
                } else {
                    objJ5 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1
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
                                kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1.1

                                    /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1, reason: invalid class name and collision with other inner class name */
                                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                    @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1", f = "NavigationDrawer.kt", l = {377}, m = "invokeSuspend")
                                    public static final class C00441 extends SuspendLambda implements Function2 {
                                        final /* synthetic */ V0 $drawerState;
                                        int label;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        public C00441(V0 v1, Continuation<? super C00441> continuation) {
                                            super(2, continuation);
                                            this.$drawerState = v1;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                            return new C00441(this.$drawerState, continuation);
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
                                            return ((C00441) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final Boolean invoke() {
                                        if (((Boolean) v3.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                                            kotlinx.coroutines.D.A(b10, null, null, new C00441(v3, null), 3);
                                        }
                                        return Boolean.TRUE;
                                    }
                                }));
                            }
                        }
                    };
                    c0691n.d0(objJ5);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarB5 = androidx.compose.ui.semantics.n.b(pVarK5, false, (Function1) objJ5);
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC8 = AbstractC0463n.c(iVar, false, c0691n);
                c0691n.U(-1323940314);
                i14 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M8 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL8 = AbstractC0760q.l(pVarB5);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hC8, function6);
                C0663c.R(c0691n, interfaceC0688l0M8, function7);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL8, c0691n, 0, 2058660585);
                function4 = function4;
                androidx.appcompat.widget.d1.x(i19 & 14, function4, c0691n, false, true);
                androidx.appcompat.widget.d1.A(c0691n, false, false, false, true);
                c0691n.q(false);
                c0691n.q(false);
                z18 = z29;
                v1 = v0C;
                j = j2;
                pVar = pVar3;
            } else {
                i11 = i15;
            }
            z10 = true;
            zF = z10 | c0691n2.f(bVar) | c0691n2.c(f13);
            objJ = c0691n2.J();
            f10 = CropImageView.DEFAULT_ASPECT_RATIO;
            if (zF) {
                objJ = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m233invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m233invoke() {
                        V0 v3 = v0C;
                        v3.f10040b.setValue(bVar);
                        C0601n c0601n = v0C.f10039a;
                        final float f113 = f13;
                        final float f114 = f10;
                        C0601n.k(c0601n, AbstractC0581j.f(new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((T0) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(T0 t11) {
                                t11.a(DrawerValue.Closed, f113);
                                t11.a(DrawerValue.Open, f114);
                            }
                        }));
                    }
                };
                c0691n2.d0(objJ);
            } else {
                objJ = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m233invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m233invoke() {
                        V0 v3 = v0C;
                        v3.f10040b.setValue(bVar);
                        C0601n c0601n = v0C.f10039a;
                        final float f113 = f13;
                        final float f114 = f10;
                        C0601n.k(c0601n, AbstractC0581j.f(new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((T0) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(T0 t11) {
                                t11.a(DrawerValue.Closed, f113);
                                t11.a(DrawerValue.Open, f114);
                            }
                        }));
                    }
                };
                c0691n2.d0(objJ);
            }
            c0691n2.q(false);
            C0663c.g((p051dc.a) objJ, c0691n2);
            if (c0691n2.k(AbstractC0801d0.k) == LayoutDirection.Rtl) {
                z11 = true;
            } else {
                z11 = false;
            }
            androidx.compose.ui.p pVarX2 = AbstractC0581j.x(pVar2.f0(androidx.compose.foundation.layout.j0.c), v0C.f10039a, Orientation.Horizontal, z20, z11, 16);
            c0691n2.U(733328855);
            androidx.compose.ui.i iVar2 = androidx.compose.ui.b.f11017a;
            androidx.compose.ui.p pVar4 = pVar2;
            androidx.compose.ui.layout.H hC9 = AbstractC0463n.c(iVar2, false, c0691n2);
            c0691n2.U(-1323940314);
            i12 = c0691n2.f10798P;
            InterfaceC0688l0 interfaceC0688l0M9 = c0691n2.m();
            InterfaceC0776h.f11724n1.getClass();
            aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL9 = AbstractC0760q.l(pVarX2);
            c0691n2.X();
            if (c0691n2.f10797O) {
                c0691n2.l(aVar);
            } else {
                c0691n2.g0();
            }
            Function2 function8 = C0775g.f11722f;
            C0663c.R(c0691n2, hC9, function8);
            Function2 function9 = C0775g.f11721e;
            C0663c.R(c0691n2, interfaceC0688l0M9, function9);
            function2 = C0775g.f11723g;
            if (c0691n2.f10797O) {
                t3 = t10;
                if (!kotlin.jvm.internal.h.b(c0691n2.J(), Integer.valueOf(i12))) {
                }
                androidx.appcompat.widget.d1.y(c0691n2, aVarL9, c0691n2, 0, 2058660585);
                c0691n2.U(733328855);
                androidx.compose.ui.layout.H hC10 = AbstractC0463n.c(iVar2, false, c0691n2);
                c0691n2.U(-1323940314);
                i13 = c0691n2.f10798P;
                InterfaceC0688l0 interfaceC0688l0M10 = c0691n2.m();
                androidx.compose.runtime.internal.a aVarL10 = AbstractC0760q.l(mVar);
                c0691n2.X();
                if (c0691n2.f10797O) {
                    c0691n2.l(aVar);
                } else {
                    c0691n2.g0();
                }
                C0663c.R(c0691n2, hC10, function8);
                C0663c.R(c0691n2, interfaceC0688l0M10, function9);
                if (c0691n2.f10797O) {
                    androidx.appcompat.widget.d1.v(i13, c0691n2, i13, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i13, c0691n2, i13, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n2, aVarL10, c0691n2, 0, 2058660585);
                androidx.appcompat.widget.d1.x((i19 >> 15) & 14, function5, c0691n2, false, true);
                c0691n2.q(false);
                c0691n2.q(false);
                if (((DrawerValue) v0C.f10039a.f10357g.getValue()) == DrawerValue.Open) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                c0691n2.U(2009208457);
                if ((i19 & 7168) == 2048) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zH = z13 | ((i20 <= 256 && c0691n2.f(v0C)) || (i19 & 384) == 256) | c0691n2.h(eVar);
                objJ2 = c0691n2.J();
                if (zH) {
                    t8 = t3;
                    if (objJ2 == t8) {
                        z14 = z20;
                    }
                    p051dc.a aVar6 = (p051dc.a) objJ2;
                    c0691n2.q(false);
                    c0691n2.U(2009208746);
                    boolean zC5 = c0691n2.c(f13);
                    boolean z210 = z12;
                    if (i20 > 256) {
                        function3 = function5;
                        if ((i19 & 384) != 256) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                    } else {
                        function3 = function5;
                        if ((i19 & 384) != 256) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                    }
                    z16 = zC5 | z15;
                    objJ3 = c0691n2.J();
                    if (z16) {
                        final float f113 = CropImageView.DEFAULT_ASPECT_RATIO;
                        objJ3 = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                float f114 = f13;
                                float f115 = f113;
                                float f116 = v0C.f10039a.f();
                                float f117 = AbstractC0559e2.f10150a;
                                return Float.valueOf(p000a.a.o((f116 - f114) / (f115 - f114), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                            }
                        };
                        c0691n2.d0(objJ3);
                    } else {
                        final float f114 = CropImageView.DEFAULT_ASPECT_RATIO;
                        objJ3 = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                float f115 = f13;
                                float f116 = f114;
                                float f117 = v0C.f10039a.f();
                                float f118 = AbstractC0559e2.f10150a;
                                return Float.valueOf(p000a.a.o((f117 - f115) / (f116 - f115), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                            }
                        };
                        c0691n2.d0(objJ3);
                    }
                    c0691n2.q(false);
                    boolean z211 = z14;
                    AbstractC0559e2.b(z210, aVar6, (p051dc.a) objJ3, j2, c0691n2, (i19 >> 3) & 7168);
                    c0691n = c0691n2;
                    c0691n.U(2009208945);
                    if (i20 <= 256) {
                    }
                    objJ4 = c0691n.J();
                    if (z17) {
                        objJ4 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$4$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new T.i(m235invokeBjo55l4((T.b) obj));
                            }

                            /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                            public final long m235invokeBjo55l4(T.b bVar2) {
                                return ve.a.k(p078fc.b.X(v0C.f10039a.f()), 0);
                            }
                        };
                        c0691n.d0(objJ4);
                    } else {
                        objJ4 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$4$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return new T.i(m235invokeBjo55l4((T.b) obj));
                            }

                            /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                            public final long m235invokeBjo55l4(T.b bVar2) {
                                return ve.a.k(p078fc.b.X(v0C.f10039a.f()), 0);
                            }
                        };
                        c0691n.d0(objJ4);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarK6 = AbstractC0451b.k(mVar, (Function1) objJ4);
                    c0691n.U(2009209171);
                    zF2 = ((i20 <= 256 && c0691n.f(v0C)) || (i19 & 384) == 256) | c0691n.f(strL) | c0691n.h(eVar);
                    objJ5 = c0691n.J();
                    if (zF2) {
                        objJ5 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1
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
                                    kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1.1

                                        /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1, reason: invalid class name and collision with other inner class name */
                                        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                        @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1", f = "NavigationDrawer.kt", l = {377}, m = "invokeSuspend")
                                        public static final class C00441 extends SuspendLambda implements Function2 {
                                            final /* synthetic */ V0 $drawerState;
                                            int label;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            public C00441(V0 v1, Continuation<? super C00441> continuation) {
                                                super(2, continuation);
                                                this.$drawerState = v1;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                                return new C00441(this.$drawerState, continuation);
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
                                                return ((C00441) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                            }
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        @Override // p051dc.a
                                        public final Boolean invoke() {
                                            if (((Boolean) v3.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                                                kotlinx.coroutines.D.A(b10, null, null, new C00441(v3, null), 3);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }));
                                }
                            }
                        };
                        c0691n.d0(objJ5);
                    } else {
                        objJ5 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1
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
                                    kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1.1

                                        /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1, reason: invalid class name and collision with other inner class name */
                                        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                        @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1", f = "NavigationDrawer.kt", l = {377}, m = "invokeSuspend")
                                        public static final class C00441 extends SuspendLambda implements Function2 {
                                            final /* synthetic */ V0 $drawerState;
                                            int label;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            public C00441(V0 v1, Continuation<? super C00441> continuation) {
                                                super(2, continuation);
                                                this.$drawerState = v1;
                                            }

                                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                                return new C00441(this.$drawerState, continuation);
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
                                                return ((C00441) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                            }
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        @Override // p051dc.a
                                        public final Boolean invoke() {
                                            if (((Boolean) v3.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                                                kotlinx.coroutines.D.A(b10, null, null, new C00441(v3, null), 3);
                                            }
                                            return Boolean.TRUE;
                                        }
                                    }));
                                }
                            }
                        };
                        c0691n.d0(objJ5);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarB6 = androidx.compose.ui.semantics.n.b(pVarK6, false, (Function1) objJ5);
                    c0691n.U(733328855);
                    androidx.compose.ui.layout.H hC11 = AbstractC0463n.c(iVar2, false, c0691n);
                    c0691n.U(-1323940314);
                    i14 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M11 = c0691n.m();
                    androidx.compose.runtime.internal.a aVarL11 = AbstractC0760q.l(pVarB6);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    C0663c.R(c0691n, hC11, function8);
                    C0663c.R(c0691n, interfaceC0688l0M11, function9);
                    if (c0691n.f10797O) {
                        androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
                    } else {
                        androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL11, c0691n, 0, 2058660585);
                    function4 = function4;
                    androidx.appcompat.widget.d1.x(i19 & 14, function4, c0691n, false, true);
                    androidx.appcompat.widget.d1.A(c0691n, false, false, false, true);
                    c0691n.q(false);
                    c0691n.q(false);
                    z18 = z211;
                    v1 = v0C;
                    j = j2;
                    pVar = pVar4;
                } else {
                    t8 = t3;
                }
                z14 = z20;
                objJ2 = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$2$1

                    /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$2$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                    @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$2$1$1", f = "NavigationDrawer.kt", l = {352}, m = "invokeSuspend")
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                        final /* synthetic */ V0 $drawerState;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(V0 v1, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$drawerState = v1;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$drawerState, continuation);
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
                            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m234invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m234invoke() {
                        if (z14 && ((Boolean) v0C.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                            kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(v0C, null), 3);
                        }
                    }
                };
                c0691n2.d0(objJ2);
                p051dc.a aVar7 = (p051dc.a) objJ2;
                c0691n2.q(false);
                c0691n2.U(2009208746);
                boolean zC6 = c0691n2.c(f13);
                boolean z212 = z12;
                if (i20 > 256) {
                    function3 = function5;
                    if ((i19 & 384) != 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                } else {
                    function3 = function5;
                    if ((i19 & 384) != 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                }
                z16 = zC6 | z15;
                objJ3 = c0691n2.J();
                if (z16) {
                    final float f115 = CropImageView.DEFAULT_ASPECT_RATIO;
                    objJ3 = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            float f116 = f13;
                            float f117 = f115;
                            float f118 = v0C.f10039a.f();
                            float f119 = AbstractC0559e2.f10150a;
                            return Float.valueOf(p000a.a.o((f118 - f116) / (f117 - f116), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    final float f116 = CropImageView.DEFAULT_ASPECT_RATIO;
                    objJ3 = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            float f117 = f13;
                            float f118 = f116;
                            float f119 = v0C.f10039a.f();
                            float f1110 = AbstractC0559e2.f10150a;
                            return Float.valueOf(p000a.a.o((f119 - f117) / (f118 - f117), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                boolean z213 = z14;
                AbstractC0559e2.b(z212, aVar7, (p051dc.a) objJ3, j2, c0691n2, (i19 >> 3) & 7168);
                c0691n = c0691n2;
                c0691n.U(2009208945);
                if (i20 <= 256) {
                }
                objJ4 = c0691n.J();
                if (z17) {
                    objJ4 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$4$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* synthetic */ Object invoke(Object obj) {
                            return new T.i(m235invokeBjo55l4((T.b) obj));
                        }

                        /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                        public final long m235invokeBjo55l4(T.b bVar2) {
                            return ve.a.k(p078fc.b.X(v0C.f10039a.f()), 0);
                        }
                    };
                    c0691n.d0(objJ4);
                } else {
                    objJ4 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$4$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* synthetic */ Object invoke(Object obj) {
                            return new T.i(m235invokeBjo55l4((T.b) obj));
                        }

                        /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                        public final long m235invokeBjo55l4(T.b bVar2) {
                            return ve.a.k(p078fc.b.X(v0C.f10039a.f()), 0);
                        }
                    };
                    c0691n.d0(objJ4);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarK7 = AbstractC0451b.k(mVar, (Function1) objJ4);
                c0691n.U(2009209171);
                zF2 = ((i20 <= 256 && c0691n.f(v0C)) || (i19 & 384) == 256) | c0691n.f(strL) | c0691n.h(eVar);
                objJ5 = c0691n.J();
                if (zF2) {
                    objJ5 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1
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
                                kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1.1

                                    /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1, reason: invalid class name and collision with other inner class name */
                                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                    @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1", f = "NavigationDrawer.kt", l = {377}, m = "invokeSuspend")
                                    public static final class C00441 extends SuspendLambda implements Function2 {
                                        final /* synthetic */ V0 $drawerState;
                                        int label;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        public C00441(V0 v1, Continuation<? super C00441> continuation) {
                                            super(2, continuation);
                                            this.$drawerState = v1;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                            return new C00441(this.$drawerState, continuation);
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
                                            return ((C00441) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final Boolean invoke() {
                                        if (((Boolean) v3.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                                            kotlinx.coroutines.D.A(b10, null, null, new C00441(v3, null), 3);
                                        }
                                        return Boolean.TRUE;
                                    }
                                }));
                            }
                        }
                    };
                    c0691n.d0(objJ5);
                } else {
                    objJ5 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1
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
                                kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1.1

                                    /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1, reason: invalid class name and collision with other inner class name */
                                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                    @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1", f = "NavigationDrawer.kt", l = {377}, m = "invokeSuspend")
                                    public static final class C00441 extends SuspendLambda implements Function2 {
                                        final /* synthetic */ V0 $drawerState;
                                        int label;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        public C00441(V0 v1, Continuation<? super C00441> continuation) {
                                            super(2, continuation);
                                            this.$drawerState = v1;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                            return new C00441(this.$drawerState, continuation);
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
                                            return ((C00441) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final Boolean invoke() {
                                        if (((Boolean) v3.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                                            kotlinx.coroutines.D.A(b10, null, null, new C00441(v3, null), 3);
                                        }
                                        return Boolean.TRUE;
                                    }
                                }));
                            }
                        }
                    };
                    c0691n.d0(objJ5);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarB7 = androidx.compose.ui.semantics.n.b(pVarK7, false, (Function1) objJ5);
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC12 = AbstractC0463n.c(iVar2, false, c0691n);
                c0691n.U(-1323940314);
                i14 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M12 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL12 = AbstractC0760q.l(pVarB7);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hC12, function8);
                C0663c.R(c0691n, interfaceC0688l0M12, function9);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL12, c0691n, 0, 2058660585);
                function4 = function4;
                androidx.appcompat.widget.d1.x(i19 & 14, function4, c0691n, false, true);
                androidx.appcompat.widget.d1.A(c0691n, false, false, false, true);
                c0691n.q(false);
                c0691n.q(false);
                z18 = z213;
                v1 = v0C;
                j = j2;
                pVar = pVar4;
            } else {
                t3 = t10;
            }
            androidx.appcompat.widget.d1.v(i12, c0691n2, i12, function2);
            androidx.appcompat.widget.d1.y(c0691n2, aVarL9, c0691n2, 0, 2058660585);
            c0691n2.U(733328855);
            androidx.compose.ui.layout.H hC13 = AbstractC0463n.c(iVar2, false, c0691n2);
            c0691n2.U(-1323940314);
            i13 = c0691n2.f10798P;
            InterfaceC0688l0 interfaceC0688l0M13 = c0691n2.m();
            androidx.compose.runtime.internal.a aVarL13 = AbstractC0760q.l(mVar);
            c0691n2.X();
            if (c0691n2.f10797O) {
                c0691n2.l(aVar);
            } else {
                c0691n2.g0();
            }
            C0663c.R(c0691n2, hC13, function8);
            C0663c.R(c0691n2, interfaceC0688l0M13, function9);
            if (c0691n2.f10797O) {
                androidx.appcompat.widget.d1.v(i13, c0691n2, i13, function2);
            } else {
                androidx.appcompat.widget.d1.v(i13, c0691n2, i13, function2);
            }
            androidx.appcompat.widget.d1.y(c0691n2, aVarL13, c0691n2, 0, 2058660585);
            androidx.appcompat.widget.d1.x((i19 >> 15) & 14, function5, c0691n2, false, true);
            c0691n2.q(false);
            c0691n2.q(false);
            if (((DrawerValue) v0C.f10039a.f10357g.getValue()) == DrawerValue.Open) {
                z12 = true;
            } else {
                z12 = false;
            }
            c0691n2.U(2009208457);
            if ((i19 & 7168) == 2048) {
                z13 = true;
            } else {
                z13 = false;
            }
            zH = z13 | ((i20 <= 256 && c0691n2.f(v0C)) || (i19 & 384) == 256) | c0691n2.h(eVar);
            objJ2 = c0691n2.J();
            if (zH) {
                t8 = t3;
                if (objJ2 == t8) {
                    z14 = z20;
                }
                p051dc.a aVar8 = (p051dc.a) objJ2;
                c0691n2.q(false);
                c0691n2.U(2009208746);
                boolean zC7 = c0691n2.c(f13);
                boolean z214 = z12;
                if (i20 > 256) {
                    function3 = function5;
                    if ((i19 & 384) != 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                } else {
                    function3 = function5;
                    if ((i19 & 384) != 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                }
                z16 = zC7 | z15;
                objJ3 = c0691n2.J();
                if (z16) {
                    final float f117 = CropImageView.DEFAULT_ASPECT_RATIO;
                    objJ3 = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            float f118 = f13;
                            float f119 = f117;
                            float f1110 = v0C.f10039a.f();
                            float f1111 = AbstractC0559e2.f10150a;
                            return Float.valueOf(p000a.a.o((f1110 - f118) / (f119 - f118), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                        }
                    };
                    c0691n2.d0(objJ3);
                } else {
                    final float f118 = CropImageView.DEFAULT_ASPECT_RATIO;
                    objJ3 = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public final Float invoke() {
                            float f119 = f13;
                            float f1110 = f118;
                            float f1111 = v0C.f10039a.f();
                            float f1112 = AbstractC0559e2.f10150a;
                            return Float.valueOf(p000a.a.o((f1111 - f119) / (f1110 - f119), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                        }
                    };
                    c0691n2.d0(objJ3);
                }
                c0691n2.q(false);
                boolean z215 = z14;
                AbstractC0559e2.b(z214, aVar8, (p051dc.a) objJ3, j2, c0691n2, (i19 >> 3) & 7168);
                c0691n = c0691n2;
                c0691n.U(2009208945);
                if (i20 <= 256) {
                }
                objJ4 = c0691n.J();
                if (z17) {
                    objJ4 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$4$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* synthetic */ Object invoke(Object obj) {
                            return new T.i(m235invokeBjo55l4((T.b) obj));
                        }

                        /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                        public final long m235invokeBjo55l4(T.b bVar2) {
                            return ve.a.k(p078fc.b.X(v0C.f10039a.f()), 0);
                        }
                    };
                    c0691n.d0(objJ4);
                } else {
                    objJ4 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$4$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* synthetic */ Object invoke(Object obj) {
                            return new T.i(m235invokeBjo55l4((T.b) obj));
                        }

                        /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                        public final long m235invokeBjo55l4(T.b bVar2) {
                            return ve.a.k(p078fc.b.X(v0C.f10039a.f()), 0);
                        }
                    };
                    c0691n.d0(objJ4);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarK8 = AbstractC0451b.k(mVar, (Function1) objJ4);
                c0691n.U(2009209171);
                zF2 = ((i20 <= 256 && c0691n.f(v0C)) || (i19 & 384) == 256) | c0691n.f(strL) | c0691n.h(eVar);
                objJ5 = c0691n.J();
                if (zF2) {
                    objJ5 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1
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
                                kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1.1

                                    /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1, reason: invalid class name and collision with other inner class name */
                                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                    @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1", f = "NavigationDrawer.kt", l = {377}, m = "invokeSuspend")
                                    public static final class C00441 extends SuspendLambda implements Function2 {
                                        final /* synthetic */ V0 $drawerState;
                                        int label;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        public C00441(V0 v1, Continuation<? super C00441> continuation) {
                                            super(2, continuation);
                                            this.$drawerState = v1;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                            return new C00441(this.$drawerState, continuation);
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
                                            return ((C00441) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final Boolean invoke() {
                                        if (((Boolean) v3.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                                            kotlinx.coroutines.D.A(b10, null, null, new C00441(v3, null), 3);
                                        }
                                        return Boolean.TRUE;
                                    }
                                }));
                            }
                        }
                    };
                    c0691n.d0(objJ5);
                } else {
                    objJ5 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1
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
                                kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1.1

                                    /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1, reason: invalid class name and collision with other inner class name */
                                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                    @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1", f = "NavigationDrawer.kt", l = {377}, m = "invokeSuspend")
                                    public static final class C00441 extends SuspendLambda implements Function2 {
                                        final /* synthetic */ V0 $drawerState;
                                        int label;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        public C00441(V0 v1, Continuation<? super C00441> continuation) {
                                            super(2, continuation);
                                            this.$drawerState = v1;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                            return new C00441(this.$drawerState, continuation);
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
                                            return ((C00441) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // p051dc.a
                                    public final Boolean invoke() {
                                        if (((Boolean) v3.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                                            kotlinx.coroutines.D.A(b10, null, null, new C00441(v3, null), 3);
                                        }
                                        return Boolean.TRUE;
                                    }
                                }));
                            }
                        }
                    };
                    c0691n.d0(objJ5);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarB8 = androidx.compose.ui.semantics.n.b(pVarK8, false, (Function1) objJ5);
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC14 = AbstractC0463n.c(iVar2, false, c0691n);
                c0691n.U(-1323940314);
                i14 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M14 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL14 = AbstractC0760q.l(pVarB8);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hC14, function8);
                C0663c.R(c0691n, interfaceC0688l0M14, function9);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
                } else {
                    androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL14, c0691n, 0, 2058660585);
                function4 = function4;
                androidx.appcompat.widget.d1.x(i19 & 14, function4, c0691n, false, true);
                androidx.appcompat.widget.d1.A(c0691n, false, false, false, true);
                c0691n.q(false);
                c0691n.q(false);
                z18 = z215;
                v1 = v0C;
                j = j2;
                pVar = pVar4;
            } else {
                t8 = t3;
            }
            z14 = z20;
            objJ2 = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$2$1

                /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$2$1$1, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$2$1$1", f = "NavigationDrawer.kt", l = {352}, m = "invokeSuspend")
                public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                    final /* synthetic */ V0 $drawerState;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(V0 v1, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.$drawerState = v1;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.$drawerState, continuation);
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
                        return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m234invoke();
                    return kotlin.m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m234invoke() {
                    if (z14 && ((Boolean) v0C.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                        kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(v0C, null), 3);
                    }
                }
            };
            c0691n2.d0(objJ2);
            p051dc.a aVar9 = (p051dc.a) objJ2;
            c0691n2.q(false);
            c0691n2.U(2009208746);
            boolean zC8 = c0691n2.c(f13);
            boolean z216 = z12;
            if (i20 > 256) {
                function3 = function5;
                if ((i19 & 384) != 256) {
                    z15 = true;
                } else {
                    z15 = false;
                }
            } else {
                function3 = function5;
                if ((i19 & 384) != 256) {
                    z15 = true;
                } else {
                    z15 = false;
                }
            }
            z16 = zC8 | z15;
            objJ3 = c0691n2.J();
            if (z16) {
                final float f119 = CropImageView.DEFAULT_ASPECT_RATIO;
                objJ3 = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Float invoke() {
                        float f1110 = f13;
                        float f1111 = f119;
                        float f1112 = v0C.f10039a.f();
                        float f1113 = AbstractC0559e2.f10150a;
                        return Float.valueOf(p000a.a.o((f1112 - f1110) / (f1111 - f1110), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                    }
                };
                c0691n2.d0(objJ3);
            } else {
                final float f1110 = CropImageView.DEFAULT_ASPECT_RATIO;
                objJ3 = new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final Float invoke() {
                        float f1111 = f13;
                        float f1112 = f1110;
                        float f1113 = v0C.f10039a.f();
                        float f1114 = AbstractC0559e2.f10150a;
                        return Float.valueOf(p000a.a.o((f1113 - f1111) / (f1112 - f1111), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                    }
                };
                c0691n2.d0(objJ3);
            }
            c0691n2.q(false);
            boolean z217 = z14;
            AbstractC0559e2.b(z216, aVar9, (p051dc.a) objJ3, j2, c0691n2, (i19 >> 3) & 7168);
            c0691n = c0691n2;
            c0691n.U(2009208945);
            if (i20 <= 256) {
            }
            objJ4 = c0691n.J();
            if (z17) {
                objJ4 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$4$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* synthetic */ Object invoke(Object obj) {
                        return new T.i(m235invokeBjo55l4((T.b) obj));
                    }

                    /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                    public final long m235invokeBjo55l4(T.b bVar2) {
                        return ve.a.k(p078fc.b.X(v0C.f10039a.f()), 0);
                    }
                };
                c0691n.d0(objJ4);
            } else {
                objJ4 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$4$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* synthetic */ Object invoke(Object obj) {
                        return new T.i(m235invokeBjo55l4((T.b) obj));
                    }

                    /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
                    public final long m235invokeBjo55l4(T.b bVar2) {
                        return ve.a.k(p078fc.b.X(v0C.f10039a.f()), 0);
                    }
                };
                c0691n.d0(objJ4);
            }
            c0691n.q(false);
            androidx.compose.ui.p pVarK9 = AbstractC0451b.k(mVar, (Function1) objJ4);
            c0691n.U(2009209171);
            zF2 = ((i20 <= 256 && c0691n.f(v0C)) || (i19 & 384) == 256) | c0691n.f(strL) | c0691n.h(eVar);
            objJ5 = c0691n.J();
            if (zF2) {
                objJ5 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1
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
                            kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1.1

                                /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1, reason: invalid class name and collision with other inner class name */
                                /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1", f = "NavigationDrawer.kt", l = {377}, m = "invokeSuspend")
                                public static final class C00441 extends SuspendLambda implements Function2 {
                                    final /* synthetic */ V0 $drawerState;
                                    int label;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public C00441(V0 v1, Continuation<? super C00441> continuation) {
                                        super(2, continuation);
                                        this.$drawerState = v1;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                        return new C00441(this.$drawerState, continuation);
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
                                        return ((C00441) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Boolean invoke() {
                                    if (((Boolean) v3.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                                        kotlinx.coroutines.D.A(b10, null, null, new C00441(v3, null), 3);
                                    }
                                    return Boolean.TRUE;
                                }
                            }));
                        }
                    }
                };
                c0691n.d0(objJ5);
            } else {
                objJ5 = new Function1() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1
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
                            kVar.d(androidx.compose.ui.semantics.j.f12121s, new androidx.compose.ui.semantics.a(null, new p051dc.a() { // from class: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1.1

                                /* JADX INFO: renamed from: androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1, reason: invalid class name and collision with other inner class name */
                                /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                @Wb.c(c = "androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1", f = "NavigationDrawer.kt", l = {377}, m = "invokeSuspend")
                                public static final class C00441 extends SuspendLambda implements Function2 {
                                    final /* synthetic */ V0 $drawerState;
                                    int label;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public C00441(V0 v1, Continuation<? super C00441> continuation) {
                                        super(2, continuation);
                                        this.$drawerState = v1;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                        return new C00441(this.$drawerState, continuation);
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
                                        return ((C00441) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public final Boolean invoke() {
                                    if (((Boolean) v3.f10039a.f10354d.invoke(DrawerValue.Closed)).booleanValue()) {
                                        kotlinx.coroutines.D.A(b10, null, null, new C00441(v3, null), 3);
                                    }
                                    return Boolean.TRUE;
                                }
                            }));
                        }
                    }
                };
                c0691n.d0(objJ5);
            }
            c0691n.q(false);
            androidx.compose.ui.p pVarB9 = androidx.compose.ui.semantics.n.b(pVarK9, false, (Function1) objJ5);
            c0691n.U(733328855);
            androidx.compose.ui.layout.H hC15 = AbstractC0463n.c(iVar2, false, c0691n);
            c0691n.U(-1323940314);
            i14 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M15 = c0691n.m();
            androidx.compose.runtime.internal.a aVarL15 = AbstractC0760q.l(pVarB9);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hC15, function8);
            C0663c.R(c0691n, interfaceC0688l0M15, function9);
            if (c0691n.f10797O) {
                androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
            } else {
                androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL15, c0691n, 0, 2058660585);
            function4 = function4;
            androidx.appcompat.widget.d1.x(i19 & 14, function4, c0691n, false, true);
            androidx.appcompat.widget.d1.A(c0691n, false, false, false, true);
            c0691n.q(false);
            c0691n.q(false);
            z18 = z217;
            v1 = v0C;
            j = j2;
            pVar = pVar4;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new NavigationDrawerKt$ModalNavigationDrawer$3(function4, pVar, v1, z18, j, function3, iV, i11);
        }
    }
}
