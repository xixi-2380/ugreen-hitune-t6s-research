package androidx.compose.foundation;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.C0713x;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.runtime.x0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import com.jieli.jl_rcsp.constant.Command;
import com.ugreen.iot.R;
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
final class BasicTooltip_androidKt$WrappedAnchor$2 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2 $content;
    final /* synthetic */ boolean $enableUserInput;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ InterfaceC0449l $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicTooltip_androidKt$WrappedAnchor$2(boolean z10, InterfaceC0449l interfaceC0449l, androidx.compose.ui.p pVar, Function2 function2, int i3, int i10) {
        super(2);
        this.$enableUserInput = z10;
        this.$modifier = pVar;
        this.$content = function2;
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
        boolean z10 = this.$enableUserInput;
        androidx.compose.ui.p pVar = this.$modifier;
        Function2 function2 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1712976033);
        if ((i11 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 14) == 0) {
            i10 = (c0691n.g(z10) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        final InterfaceC0449l interfaceC0449l = null;
        if ((i11 & 2) != 0) {
            i10 |= 48;
        } else if ((iV & 112) == 0) {
            i10 |= c0691n.f(null) ? 32 : 16;
        }
        int i12 = i11 & 4;
        if (i12 != 0) {
            i10 |= 384;
        } else if ((iV & 896) == 0) {
            i10 |= c0691n.f(pVar) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i10 |= 3072;
        } else if ((iV & 7168) == 0) {
            i10 |= c0691n.h(function2) ? 2048 : 1024;
        }
        if ((i10 & 5851) == 1170 && c0691n.z()) {
            c0691n.N();
        } else {
            if (i12 != 0) {
                pVar = androidx.compose.ui.m.f11532a;
            }
            Object objJ = d1.j(c0691n, 773894976, -492369756);
            if (objJ == C0681i.f10754a) {
                objJ = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n), c0691n);
            }
            c0691n.q(false);
            final kotlinx.coroutines.internal.e eVar = ((C0713x) objJ).f10992a;
            c0691n.q(false);
            final String strS = R5.a.S(c0691n, R.string.tooltip_label);
            androidx.compose.ui.p pVarA = z10 ? androidx.compose.ui.input.pointer.x.a(androidx.compose.ui.input.pointer.x.a(pVar, null, new BasicTooltip_androidKt$handleGestures$1(null, null)), null, new BasicTooltip_androidKt$handleGestures$2(null, null)) : pVar;
            if (z10) {
                pVarA = androidx.compose.ui.semantics.n.b(pVarA, true, new Function1(strS, eVar, interfaceC0449l) { // from class: androidx.compose.foundation.BasicTooltip_androidKt$anchorSemantics$1
                    final /* synthetic */ String $label;
                    final /* synthetic */ kotlinx.coroutines.B $scope;
                    final /* synthetic */ InterfaceC0449l $state;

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
                        androidx.compose.ui.semantics.t.i(vVar, this.$label, new p051dc.a(null) { // from class: androidx.compose.foundation.BasicTooltip_androidKt$anchorSemantics$1.1
                            final /* synthetic */ InterfaceC0449l $state;

                            /* JADX INFO: renamed from: androidx.compose.foundation.BasicTooltip_androidKt$anchorSemantics$1$1$1, reason: invalid class name and collision with other inner class name */
                            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                            @Wb.c(c = "androidx.compose.foundation.BasicTooltip_androidKt$anchorSemantics$1$1$1", f = "BasicTooltip.android.kt", l = {Command.CMD_SET_DEVICE_STORAGE}, m = "invokeSuspend")
                            public static final class C00011 extends SuspendLambda implements Function2 {
                                final /* synthetic */ InterfaceC0449l $state;
                                int label;

                                public C00011(InterfaceC0449l interfaceC0449l, Continuation<? super C00011> continuation) {
                                    super(2, continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                    return new C00011(null, continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                    int i3 = this.label;
                                    if (i3 != 0) {
                                        if (i3 != 1) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        kotlin.f.b(obj);
                                        return kotlin.m.f33901a;
                                    }
                                    kotlin.f.b(obj);
                                    this.label = 1;
                                    MutatePriority mutatePriority = MutatePriority.Default;
                                    throw null;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                    return ((C00011) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                }
                            }

                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Boolean invoke() {
                                kotlinx.coroutines.D.A(this.$scope, null, null, new C00011(null, null), 3);
                                return Boolean.TRUE;
                            }
                        });
                    }
                });
            }
            c0691n.U(733328855);
            androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n);
            c0691n.U(-1323940314);
            int i13 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hC, C0775g.f11722f);
            C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
            Function2 function3 = C0775g.f11723g;
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i13))) {
                d1.v(i13, c0691n, i13, function3);
            }
            d1.w(0, aVarL, new x0(c0691n), c0691n, 2058660585);
            d1.x((i10 >> 9) & 14, function2, c0691n, false, true);
            c0691n.q(false);
            c0691n.q(false);
        }
        androidx.compose.ui.p pVar2 = pVar;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new BasicTooltip_androidKt$WrappedAnchor$2(z10, null, pVar2, function2, iV, i11);
        }
    }
}
