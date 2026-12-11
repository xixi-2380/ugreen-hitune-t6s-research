package com.ugreen.iot.ui.user;

import com.ugreen.iot.viewModel.C1638w;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ugreen/iot/viewModel/w;", "it", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/iot/viewModel/w;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.user.EnvActivity$initViewModel$1", f = "EnvActivity.kt", l = {}, m = "invokeSuspend")
final class EnvActivity$initViewModel$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ EnvActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnvActivity$initViewModel$1(EnvActivity envActivity, Continuation<? super EnvActivity$initViewModel$1> continuation) {
        super(2, continuation);
        this.this$0 = envActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        EnvActivity$initViewModel$1 envActivity$initViewModel$1 = new EnvActivity$initViewModel$1(this.this$0, continuation);
        envActivity$initViewModel$1.L$0 = obj;
        return envActivity$initViewModel$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1638w c1638w, Continuation<? super kotlin.m> continuation) {
        return ((EnvActivity$initViewModel$1) create(c1638w, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        C1638w c1638w = (C1638w) this.L$0;
        com.ugreen.iot.adapter.r rVar = this.this$0.k;
        if (rVar != null) {
            rVar.d(c1638w.f29271a);
        }
        return kotlin.m.f33901a;
    }
}
