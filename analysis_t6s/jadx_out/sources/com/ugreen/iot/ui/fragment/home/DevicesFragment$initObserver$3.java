package com.ugreen.iot.ui.fragment.home;

import com.ugreen.data.EnvData;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ugreen/data/EnvData;", "it", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/data/EnvData;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.home.DevicesFragment$initObserver$3", f = "DevicesFragment.kt", l = {}, m = "invokeSuspend")
final class DevicesFragment$initObserver$3 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ DevicesFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DevicesFragment$initObserver$3(DevicesFragment devicesFragment, Continuation<? super DevicesFragment$initObserver$3> continuation) {
        super(2, continuation);
        this.this$0 = devicesFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new DevicesFragment$initObserver$3(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(EnvData envData, Continuation<? super kotlin.m> continuation) {
        return ((DevicesFragment$initObserver$3) create(envData, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        this.this$0.L();
        this.this$0.M();
        return kotlin.m.f33901a;
    }
}
