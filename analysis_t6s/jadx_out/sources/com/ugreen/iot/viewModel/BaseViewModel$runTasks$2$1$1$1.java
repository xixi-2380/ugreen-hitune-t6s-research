package com.ugreen.iot.viewModel;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/Result;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)Lkotlin/Result;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.BaseViewModel$runTasks$2$1$1$1", f = "BaseViewModel.kt", l = {47}, m = "invokeSuspend")
public final class BaseViewModel$runTasks$2$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $task;
    final /* synthetic */ C1620h $this_runCatching;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseViewModel$runTasks$2$1$1$1(Function1 function1, C1620h c1620h, Continuation<? super BaseViewModel$runTasks$2$1$1$1> continuation) {
        super(2, continuation);
        this.$task = function1;
        this.$this_runCatching = c1620h;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new BaseViewModel$runTasks$2$1$1$1(this.$task, this.$this_runCatching, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            Function1 function1 = this.$task;
            this.label = 1;
            obj = function1.invoke(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        Object value = ((Result) obj).getValue();
        C1620h c1620h = this.$this_runCatching;
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(value);
        if (thM711exceptionOrNullimpl != null) {
            C1627k0 c1627k0F = p058e3.a.F(thM711exceptionOrNullimpl);
            c1620h.getClass();
            kotlinx.coroutines.D.A(androidx.p011lifecycle.A.j(c1620h), null, null, new BaseViewModel$sendMessage$1(c1620h, c1627k0F, null), 3);
        }
        return Result.m707boximpl(value);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super Result<? extends Object>> continuation) {
        return ((BaseViewModel$runTasks$2$1$1$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
