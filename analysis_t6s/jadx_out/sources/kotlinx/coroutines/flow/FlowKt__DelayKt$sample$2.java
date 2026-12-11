package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlinx/coroutines/B;", "Lkotlinx/coroutines/flow/j;", "downstream", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {1, 9, 0})
@Wb.c(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2", f = "Delay.kt", l = {HttpStatusCodesKt.HTTP_UNSUPPORTED_MEDIA_TYPE}, m = "invokeSuspend")
final class FlowKt__DelayKt$sample$2 extends SuspendLambda implements p051dc.o {
    final /* synthetic */ long $periodMillis;
    final /* synthetic */ InterfaceC2082i $this_sample;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$sample$2(long j, InterfaceC2082i interfaceC2082i, Continuation<? super FlowKt__DelayKt$sample$2> continuation) {
        super(3, continuation);
        this.$periodMillis = j;
        this.$this_sample = interfaceC2082i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.channels.r rVar;
        Ref$ObjectRef ref$ObjectRef;
        InterfaceC2084j interfaceC2084j;
        kotlinx.coroutines.channels.r rVarF;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            kotlinx.coroutines.B b10 = (kotlinx.coroutines.B) this.L$0;
            InterfaceC2084j interfaceC2084j2 = (InterfaceC2084j) this.L$1;
            kotlinx.coroutines.channels.o oVarF = kotlinx.coroutines.channels.l.f(b10, -1, new FlowKt__DelayKt$sample$2$values$1(this.$this_sample, null), 1);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            rVar = oVarF;
            ref$ObjectRef = ref$ObjectRef2;
            interfaceC2084j = interfaceC2084j2;
            rVarF = kotlinx.coroutines.channels.l.f(b10, 0, new FlowKt__DelayKt$fixedPeriodTicker$1(this.$periodMillis, null), 1);
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rVarF = (kotlinx.coroutines.channels.r) this.L$3;
            ref$ObjectRef = (Ref$ObjectRef) this.L$2;
            rVar = (kotlinx.coroutines.channels.r) this.L$1;
            interfaceC2084j = (InterfaceC2084j) this.L$0;
            kotlin.f.b(obj);
        }
        while (ref$ObjectRef.element != kotlinx.coroutines.flow.internal.b.f35228d) {
            kotlinx.coroutines.selects.e eVar = new kotlinx.coroutines.selects.e(getContext());
            eVar.j(rVar.j(), new FlowKt__DelayKt$sample$2$1$1(ref$ObjectRef, rVarF, null));
            eVar.j(rVarF.i(), new FlowKt__DelayKt$sample$2$1$2(ref$ObjectRef, interfaceC2084j, null));
            this.L$0 = interfaceC2084j;
            this.L$1 = rVar;
            this.L$2 = ref$ObjectRef;
            this.L$3 = rVarF;
            this.label = 1;
            if (eVar.g(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return kotlin.m.f33901a;
    }

    @Override // p051dc.o
    public final Object invoke(kotlinx.coroutines.B b10, InterfaceC2084j interfaceC2084j, Continuation<? super kotlin.m> continuation) {
        FlowKt__DelayKt$sample$2 flowKt__DelayKt$sample$2 = new FlowKt__DelayKt$sample$2(this.$periodMillis, this.$this_sample, continuation);
        flowKt__DelayKt$sample$2.L$0 = b10;
        flowKt__DelayKt$sample$2.L$1 = interfaceC2084j;
        return flowKt__DelayKt$sample$2.invokeSuspend(kotlin.m.f33901a);
    }
}
