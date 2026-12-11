package androidx.compose.material3;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.AbstractC0385m;
import androidx.compose.animation.core.C0373a;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.foundation.layout.C0466q;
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
import com.iflytek.sparkchain.utils.DataUtil;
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
final class SwitchKt$Switch$5 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ boolean $checked;
    final /* synthetic */ C0570g3 $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ androidx.compose.foundation.interaction.m $interactionSource;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Function1 $onCheckedChange;
    final /* synthetic */ Function2 $thumbContent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchKt$Switch$5(boolean z10, Function1 function1, androidx.compose.ui.p pVar, Function2 function2, boolean z11, C0570g3 c0570g3, androidx.compose.foundation.interaction.m mVar, int i3, int i10) {
        super(2);
        this.$checked = z10;
        this.$onCheckedChange = function1;
        this.$modifier = pVar;
        this.$thumbContent = function2;
        this.$enabled = z11;
        this.$colors = c0570g3;
        this.$interactionSource = mVar;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        Function1 function1;
        androidx.compose.foundation.interaction.m mVar;
        boolean z10;
        boolean z11;
        androidx.compose.ui.p pVar;
        int i11;
        C0373a c0373a;
        androidx.compose.ui.p pVarC;
        int i12;
        boolean z12;
        Function2 function2;
        androidx.compose.foundation.interaction.m mVar2;
        androidx.compose.ui.p pVar2;
        C0570g3 c0570g3;
        boolean z13 = this.$checked;
        Function1 function3 = this.$onCheckedChange;
        androidx.compose.ui.p pVar3 = this.$modifier;
        Function2 function4 = this.$thumbContent;
        boolean z14 = this.$enabled;
        C0570g3 c0570g4 = this.$colors;
        androidx.compose.foundation.interaction.m mVar3 = this.$interactionSource;
        int iV = C0663c.V(this.$$changed | 1);
        int i13 = this.$$default;
        float f10 = AbstractC0580i3.f10272a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1580463220);
        if ((i13 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n.g(z13) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        if ((i13 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n.h(function3) ? 32 : 16;
        }
        int i14 = i13 & 4;
        if (i14 != 0) {
            i10 |= 384;
        } else if ((iV & 384) == 0) {
            i10 |= c0691n.f(pVar3) ? 256 : 128;
        }
        int i15 = i13 & 8;
        if (i15 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n.h(function4) ? 2048 : 1024;
        }
        int i16 = i13 & 16;
        if (i16 != 0) {
            i10 |= 24576;
        } else if ((iV & 24576) == 0) {
            i10 |= c0691n.g(z14) ? 16384 : 8192;
        }
        if ((196608 & iV) == 0) {
            i10 |= ((i13 & 32) == 0 && c0691n.f(c0570g4)) ? 131072 : DataUtil.SIZE_64K;
        }
        int i17 = i13 & 64;
        int i18 = 1572864;
        if (i17 != 0) {
            i10 |= i18;
        } else if ((iV & 1572864) == 0) {
            i18 = c0691n.f(mVar3) ? 1048576 : 524288;
            i10 |= i18;
        }
        androidx.compose.ui.p pVar4 = pVar3;
        if ((i10 & 599187) == 599186 && c0691n.z()) {
            c0691n.N();
            function1 = function3;
            i11 = iV;
            i12 = i13;
            mVar2 = mVar3;
            c0570g3 = c0570g4;
            z12 = z14;
            function2 = function4;
            pVar2 = pVar4;
        } else {
            c0691n.P();
            int i19 = iV & 1;
            androidx.compose.ui.m mVar4 = androidx.compose.ui.m.f11532a;
            androidx.compose.runtime.T t3 = C0681i.f10754a;
            if (i19 == 0 || c0691n.y()) {
                if (i14 != 0) {
                    pVar4 = mVar4;
                }
                if (i15 != 0) {
                    function4 = null;
                }
                if (i16 != 0) {
                    z14 = true;
                }
                if ((i13 & 32) != 0) {
                    c0691n.U(435552781);
                    C0562f0 c0562f0 = (C0562f0) c0691n.k(AbstractC0572h0.f10251a);
                    C0570g3 c0570g5 = c0562f0.f10201m0;
                    long j = c0562f0.f10206p;
                    if (c0570g5 == null) {
                        long jC = AbstractC0572h0.c(c0562f0, p285y.a0.j);
                        long jC2 = AbstractC0572h0.c(c0562f0, p285y.a0.f38735m);
                        long j2 = C0737u.f11262e;
                        C0570g3 c0570g6 = new C0570g3(jC, jC2, j2, AbstractC0572h0.c(c0562f0, p285y.a0.f38734l), AbstractC0572h0.c(c0562f0, p285y.a0.f38742t), AbstractC0572h0.c(c0562f0, p285y.a0.w), AbstractC0572h0.c(c0562f0, p285y.a0.f38741s), AbstractC0572h0.c(c0562f0, p285y.a0.f38744v), androidx.compose.ui.graphics.C.j(C0737u.b(1.0f, AbstractC0572h0.c(c0562f0, p285y.a0.f38726a)), j), androidx.compose.ui.graphics.C.j(C0737u.b(0.12f, AbstractC0572h0.c(c0562f0, p285y.a0.c)), j), j2, androidx.compose.ui.graphics.C.j(C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, p285y.a0.f38727b)), j), androidx.compose.ui.graphics.C.j(C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, p285y.a0.f38728d)), j), androidx.compose.ui.graphics.C.j(C0737u.b(0.12f, AbstractC0572h0.c(c0562f0, p285y.a0.f38730f)), j), androidx.compose.ui.graphics.C.j(C0737u.b(0.12f, AbstractC0572h0.c(c0562f0, p285y.a0.f38731g)), j), androidx.compose.ui.graphics.C.j(C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, p285y.a0.f38729e)), j));
                        c0562f0.f10201m0 = c0570g6;
                        c0570g4 = c0570g6;
                    } else {
                        c0570g4 = c0570g5;
                    }
                    c0691n.q(false);
                    i10 &= -458753;
                } else {
                    mVar4 = mVar4;
                    z13 = z13;
                }
                if (i17 != 0) {
                    c0691n.U(-1221651002);
                    Object objJ = c0691n.J();
                    if (objJ == t3) {
                        objJ = androidx.appcompat.widget.d1.g(c0691n);
                    }
                    mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                    c0691n.q(false);
                }
            } else {
                c0691n.N();
                if ((i13 & 32) != 0) {
                    i10 &= -458753;
                }
                mVar4 = mVar4;
                z13 = z13;
            }
            C0570g3 c0570g7 = c0570g4;
            int i20 = i10;
            androidx.compose.ui.p pVar5 = pVar4;
            Function2 function5 = function4;
            c0691n.r();
            float f11 = function5 == null ? AbstractC0580i3.f10273b : AbstractC0580i3.f10272a;
            float f12 = AbstractC0580i3.f10274d;
            float f13 = (f12 - f11) / 2;
            androidx.compose.runtime.R0 r3 = AbstractC0801d0.f11932e;
            final float fK0 = ((T.b) c0691n.k(r3)).k0(f13);
            T.b bVar = (T.b) c0691n.k(r3);
            float f14 = AbstractC0580i3.f10275e;
            final float fK1 = bVar.k0(f14);
            c0691n.U(-1221650579);
            boolean zC = c0691n.c(fK0) | c0691n.c(fK1);
            Object objJ2 = c0691n.J();
            if (zC || objJ2 == t3) {
                objJ2 = new Function1() { // from class: androidx.compose.material3.SwitchKt$Switch$valueToOffset$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final Float invoke(boolean z15) {
                        return Float.valueOf(z15 ? fK1 : fK0);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke(((Boolean) obj).booleanValue());
                    }
                };
                c0691n.d0(objJ2);
            }
            c0691n.q(false);
            final float fFloatValue = ((Number) ((Function1) objJ2).invoke(Boolean.valueOf(z13))).floatValue();
            c0691n.U(-1221650404);
            Object objJ3 = c0691n.J();
            if (objJ3 == t3) {
                objJ3 = AbstractC0374b.a(fFloatValue);
                c0691n.d0(objJ3);
            }
            final C0373a c0373a2 = (C0373a) objJ3;
            c0691n.q(false);
            c0691n.U(773894976);
            c0691n.U(-492369756);
            Object objJ4 = c0691n.J();
            if (objJ4 == t3) {
                objJ4 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n), c0691n);
            }
            c0691n.q(false);
            function1 = function3;
            final kotlinx.coroutines.internal.e eVar = ((C0713x) objJ4).f10992a;
            c0691n.q(false);
            c0691n.U(-1221650310);
            boolean zH = c0691n.h(c0373a2) | c0691n.c(fK0);
            Object objJ5 = c0691n.J();
            if (zH || objJ5 == t3) {
                objJ5 = new p051dc.a() { // from class: androidx.compose.material3.SwitchKt$Switch$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m257invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m257invoke() {
                        AbstractC0385m abstractC0385m;
                        C0373a c0373a3 = c0373a2;
                        Float fValueOf = Float.valueOf(fK0);
                        Object obj = c0373a3.f8206g;
                        androidx.compose.animation.core.a0 a0Var = (androidx.compose.animation.core.a0) c0373a3.f8201a;
                        AbstractC0385m abstractC0385m2 = (AbstractC0385m) a0Var.f8211a.invoke(fValueOf);
                        if (abstractC0385m2 == null) {
                            abstractC0385m2 = c0373a3.j;
                        }
                        if (obj == null || (abstractC0385m = (AbstractC0385m) a0Var.f8211a.invoke(obj)) == null) {
                            abstractC0385m = c0373a3.k;
                        }
                        int iB = abstractC0385m2.b();
                        for (int i21 = 0; i21 < iB; i21++) {
                            if (abstractC0385m2.a(i21) > abstractC0385m.a(i21)) {
                                throw new IllegalStateException(("Lower bound must be no greater than upper bound on *all* dimensions. The provided lower bound: " + abstractC0385m2 + " is greater than upper bound " + abstractC0385m + " on index " + i21).toString());
                            }
                        }
                        c0373a3.f8209l = abstractC0385m2;
                        c0373a3.f8210m = abstractC0385m;
                        c0373a3.f8206g = obj;
                        c0373a3.f8205f = fValueOf;
                        if (((Boolean) c0373a3.f8203d.getValue()).booleanValue()) {
                            return;
                        }
                        Object objC = c0373a3.c(c0373a3.d());
                        if (kotlin.jvm.internal.h.b(objC, c0373a3.d())) {
                            return;
                        }
                        c0373a3.c.f8246b.setValue(objC);
                    }
                };
                c0691n.d0(objJ5);
            }
            c0691n.q(false);
            C0663c.g((p051dc.a) objJ5, c0691n);
            Boolean boolValueOf = Boolean.valueOf(z13);
            c0691n.U(-1221650133);
            boolean zH2 = c0691n.h(c0373a2) | c0691n.c(fFloatValue) | c0691n.h(eVar);
            boolean z15 = z14;
            Object objJ6 = c0691n.J();
            if (zH2 || objJ6 == t3) {
                objJ6 = new Function1() { // from class: androidx.compose.material3.SwitchKt$Switch$3$1

                    /* JADX INFO: renamed from: androidx.compose.material3.SwitchKt$Switch$3$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                    @Wb.c(c = "androidx.compose.material3.SwitchKt$Switch$3$1$1", f = "Switch.kt", l = {125}, m = "invokeSuspend")
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                        final /* synthetic */ C0373a $offset;
                        final /* synthetic */ float $targetValue;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(C0373a c0373a, float f10, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$offset = c0373a;
                            this.$targetValue = f10;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$offset, this.$targetValue, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i3 = this.label;
                            if (i3 == 0) {
                                kotlin.f.b(obj);
                                C0373a c0373a = this.$offset;
                                Float f10 = new Float(this.$targetValue);
                                androidx.compose.animation.core.Y y6 = AbstractC0580i3.f10276f;
                                this.label = 1;
                                if (C0373a.b(c0373a, f10, y6, null, null, this, 12) == coroutineSingletons) {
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
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final androidx.compose.runtime.F invoke(androidx.compose.runtime.G g3) {
                        float fFloatValue2 = ((Number) c0373a2.f8204e.getValue()).floatValue();
                        float f15 = fFloatValue;
                        if (fFloatValue2 != f15) {
                            kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(c0373a2, f15, null), 3);
                        }
                        return new C0575h3();
                    }
                };
                c0691n.d0(objJ6);
            }
            c0691n.q(false);
            C0663c.d(boolValueOf, (Function1) objJ6, c0691n);
            if (function1 != null) {
                c0373a = c0373a2;
                i11 = iV;
                mVar = mVar3;
                z10 = z15;
                z11 = z13;
                pVar = mVar4;
                pVarC = androidx.compose.foundation.selection.a.c(pVar, z11, mVar, null, z10, new androidx.compose.ui.semantics.h(2), function1);
            } else {
                mVar = mVar3;
                z10 = z15;
                z11 = z13;
                pVar = mVar4;
                i11 = iV;
                c0373a = c0373a2;
                pVarC = pVar;
            }
            if (function1 != null) {
                androidx.compose.runtime.R0 r5 = AbstractC0627s1.f10485a;
                pVar = MinimumInteractiveModifier.f9944a;
            }
            androidx.compose.ui.p pVarI = androidx.compose.foundation.layout.j0.i(androidx.compose.foundation.layout.j0.r(pVar5.f0(pVar).f0(pVarC), androidx.compose.ui.b.f11019d, 2), AbstractC0580i3.c, f12);
            c0691n.U(733328855);
            androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n);
            c0691n.U(-1323940314);
            int i21 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarI);
            c0691n.X();
            boolean z16 = z11;
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hC, C0775g.f11722f);
            C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
            Function2 function6 = C0775g.f11723g;
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i21))) {
                androidx.appcompat.widget.d1.v(i21, c0691n, i21, function6);
            }
            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n), c0691n, 2058660585);
            int i22 = i20 >> 6;
            int i23 = ((i20 << 3) & 112) | 6 | (i22 & 896) | (i22 & 7168) | ((i20 << 6) & 458752) | (3670016 & i20);
            i12 = i13;
            androidx.compose.foundation.interaction.m mVar5 = mVar;
            boolean z17 = z10;
            z13 = z16;
            AbstractC0580i3.a(C0466q.f8750b, z13, z17, c0570g7, c0373a.c, function5, mVar5, J2.a(p285y.a0.f38732h, c0691n), f11, f13, f14, c0691n, i23, 6);
            androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
            z12 = z17;
            function2 = function5;
            mVar2 = mVar5;
            pVar2 = pVar5;
            c0570g3 = c0570g7;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new SwitchKt$Switch$5(z13, function1, pVar2, function2, z12, c0570g3, mVar2, i11, i12);
        }
    }
}
