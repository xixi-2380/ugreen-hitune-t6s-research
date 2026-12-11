package androidx.compose.foundation;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class BasicTooltip_androidKt$TooltipPopup$3 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ Function2 $content;
    final /* synthetic */ boolean $focusable;
    final /* synthetic */ androidx.compose.ui.window.r $positionProvider;
    final /* synthetic */ kotlinx.coroutines.B $scope;
    final /* synthetic */ InterfaceC0449l $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicTooltip_androidKt$TooltipPopup$3(androidx.compose.ui.window.r rVar, InterfaceC0449l interfaceC0449l, kotlinx.coroutines.B b10, boolean z10, Function2 function2, int i3) {
        super(2);
        this.$positionProvider = rVar;
        this.$scope = b10;
        this.$focusable = z10;
        this.$content = function2;
        this.$$changed = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.compose.foundation.BasicTooltip_androidKt$TooltipPopup$2, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        androidx.compose.ui.window.r rVar = this.$positionProvider;
        final kotlinx.coroutines.B b10 = this.$scope;
        boolean z10 = this.$focusable;
        final Function2 function2 = this.$content;
        int iV = C0663c.V(this.$$changed | 1);
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-73658727);
        final String strS = R5.a.S(c0691n, R.string.tooltip_description);
        final InterfaceC0449l interfaceC0449l = null;
        androidx.compose.ui.window.f.a(rVar, new p051dc.a(interfaceC0449l, b10) { // from class: androidx.compose.foundation.BasicTooltip_androidKt$TooltipPopup$1
            final /* synthetic */ kotlinx.coroutines.B $scope;
            final /* synthetic */ InterfaceC0449l $state;

            /* JADX INFO: renamed from: androidx.compose.foundation.BasicTooltip_androidKt$TooltipPopup$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
            @Wb.c(c = "androidx.compose.foundation.BasicTooltip_androidKt$TooltipPopup$1$1", f = "BasicTooltip.android.kt", l = {}, m = "invokeSuspend")
            public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                final /* synthetic */ InterfaceC0449l $state;
                int label;

                public AnonymousClass1(InterfaceC0449l interfaceC0449l, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(null, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.f.b(obj);
                    throw null;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                    return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.$scope = b10;
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m54invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m54invoke() {
                throw null;
            }
        }, new androidx.compose.ui.window.s(z10, 62), androidx.compose.runtime.internal.b.b(c0691n, -1147839433, new Function2() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$TooltipPopup$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                return kotlin.m.f33901a;
            }

            public final void invoke(InterfaceC0683j interfaceC0683j2, int i10) {
                if ((i10 & 11) == 2) {
                    C0691n c0691n2 = (C0691n) interfaceC0683j2;
                    if (c0691n2.z()) {
                        c0691n2.N();
                        return;
                    }
                }
                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                c0691n3.U(-1626832148);
                boolean zF = c0691n3.f(strS);
                final String str = strS;
                Object objJ = c0691n3.J();
                if (zF || objJ == C0681i.f10754a) {
                    objJ = new Function1() { // from class: androidx.compose.foundation.BasicTooltip_androidKt$TooltipPopup$2$1$1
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
                            androidx.compose.ui.semantics.t.l(vVar, 1);
                            androidx.compose.ui.semantics.t.m(vVar, str);
                        }
                    };
                    c0691n3.d0(objJ);
                }
                c0691n3.q(false);
                androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(androidx.compose.ui.m.f11532a, false, (Function1) objJ);
                Function2 function3 = function2;
                c0691n3.U(733328855);
                androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n3);
                c0691n3.U(-1323940314);
                int i11 = c0691n3.f10798P;
                InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                InterfaceC0776h.f11724n1.getClass();
                p051dc.a aVar = C0775g.f11719b;
                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarB);
                c0691n3.X();
                if (c0691n3.f10797O) {
                    c0691n3.l(aVar);
                } else {
                    c0691n3.g0();
                }
                C0663c.R(c0691n3, hC, C0775g.f11722f);
                C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
                Function2 function4 = C0775g.f11723g;
                if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i11))) {
                    d1.v(i11, c0691n3, i11, function4);
                }
                d1.y(c0691n3, aVarL, c0691n3, 0, 2058660585);
                d1.D(function3, c0691n3, 0, false, true);
                c0691n3.q(false);
                c0691n3.q(false);
            }
        }), c0691n, (iV & 14) | 3072, 0);
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new BasicTooltip_androidKt$TooltipPopup$3(rVar, null, b10, z10, function2, iV);
        }
    }
}
