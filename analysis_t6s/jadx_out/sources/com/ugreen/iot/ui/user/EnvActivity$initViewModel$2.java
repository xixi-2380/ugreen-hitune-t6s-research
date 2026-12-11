package com.ugreen.iot.ui.user;

import android.content.Intent;
import com.ugreen.iot.viewModel.AbstractC1637v;
import com.ugreen.iot.viewModel.C1636u;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ugreen/iot/viewModel/v;", "it", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/iot/viewModel/v;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.user.EnvActivity$initViewModel$2", f = "EnvActivity.kt", l = {}, m = "invokeSuspend")
final class EnvActivity$initViewModel$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ EnvActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnvActivity$initViewModel$2(EnvActivity envActivity, Continuation<? super EnvActivity$initViewModel$2> continuation) {
        super(2, continuation);
        this.this$0 = envActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        EnvActivity$initViewModel$2 envActivity$initViewModel$2 = new EnvActivity$initViewModel$2(this.this$0, continuation);
        envActivity$initViewModel$2.L$0 = obj;
        return envActivity$initViewModel$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AbstractC1637v abstractC1637v, Continuation<? super kotlin.m> continuation) {
        return ((EnvActivity$initViewModel$2) create(abstractC1637v, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        if (!(((AbstractC1637v) this.L$0) instanceof C1636u)) {
            throw new NoWhenBranchMatchedException();
        }
        this.this$0.setResult(-1, new Intent());
        this.this$0.finish();
        return kotlin.m.f33901a;
    }
}
