package com.ugreen.iot.ui.fragment;

import com.ugreen.iot.viewModel.C1627k0;
import com.ugreen.iot.viewModel.l0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ugreen/iot/viewModel/l0;", "event", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/iot/viewModel/l0;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.BaseBindingFragment$observeMessageEvents$job$1", f = "BaseBindingFragment.kt", l = {}, m = "invokeSuspend")
final class BaseBindingFragment$observeMessageEvents$job$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ c<p015b1.a> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseBindingFragment$observeMessageEvents$job$1(c<p015b1.a> cVar, Continuation<? super BaseBindingFragment$observeMessageEvents$job$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        BaseBindingFragment$observeMessageEvents$job$1 baseBindingFragment$observeMessageEvents$job$1 = new BaseBindingFragment$observeMessageEvents$job$1(this.this$0, continuation);
        baseBindingFragment$observeMessageEvents$job$1.L$0 = obj;
        return baseBindingFragment$observeMessageEvents$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(l0 l0Var, Continuation<? super m> continuation) {
        return ((BaseBindingFragment$observeMessageEvents$job$1) create(l0Var, continuation)).invokeSuspend(m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        l0 event = (l0) this.L$0;
        c<p015b1.a> cVar = this.this$0;
        cVar.getClass();
        h.g(event, "event");
        if (!(event instanceof C1627k0)) {
            throw new NoWhenBranchMatchedException();
        }
        String str = ((C1627k0) event).f29243a;
        h.d(str);
        cVar.o(str);
        return m.f33901a;
    }
}
