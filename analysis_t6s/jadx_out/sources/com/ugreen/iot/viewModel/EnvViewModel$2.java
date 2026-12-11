package com.ugreen.iot.viewModel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ugreen/iot/viewModel/w;", "newState", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/iot/viewModel/w;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.EnvViewModel$2", f = "EnvViewModel.kt", l = {}, m = "invokeSuspend")
final class EnvViewModel$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ C1640y this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnvViewModel$2(C1640y c1640y, Continuation<? super EnvViewModel$2> continuation) {
        super(2, continuation);
        this.this$0 = c1640y;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        EnvViewModel$2 envViewModel$2 = new EnvViewModel$2(this.this$0, continuation);
        envViewModel$2.L$0 = obj;
        return envViewModel$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1638w c1638w, Continuation<? super kotlin.m> continuation) {
        return ((EnvViewModel$2) create(c1638w, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object value;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        C1638w c1638w = (C1638w) this.L$0;
        C1640y c1640y = this.this$0;
        if (!c1640y.f29205i) {
            U0 u3 = c1640y.f29201e;
            do {
                value = u3.getValue();
            } while (!u3.j(value, invokeSuspend$lambda$0(c1638w, (C1638w) ((InterfaceC1618g) value))));
        }
        return kotlin.m.f33901a;
    }

    private static final C1638w invokeSuspend$lambda$0(C1638w c1638w, C1638w c1638w2) {
        return c1638w;
    }
}
