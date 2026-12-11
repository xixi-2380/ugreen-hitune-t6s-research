package com.ugreen.iot.ui.dev;

import androidx.appcompat.widget.d1;
import com.ugreen.iot.viewModel.o0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ugreen/iot/viewModel/o0;", "stata", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/iot/viewModel/o0;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.dev.SetDeviceNameActivity$initObserver$2", f = "SetDeviceNameActivity.kt", l = {}, m = "invokeSuspend")
final class SetDeviceNameActivity$initObserver$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ M this$0;

    public SetDeviceNameActivity$initObserver$2(M m2, Continuation<? super SetDeviceNameActivity$initObserver$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        SetDeviceNameActivity$initObserver$2 setDeviceNameActivity$initObserver$2 = new SetDeviceNameActivity$initObserver$2(null, continuation);
        setDeviceNameActivity$initObserver$2.L$0 = obj;
        return setDeviceNameActivity$initObserver$2;
    }

    public final Object invoke(o0 o0Var, Continuation<? super kotlin.m> continuation) {
        return ((SetDeviceNameActivity$initObserver$2) create(o0Var, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        throw d1.h(this.L$0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* synthetic */ Object invoke(Object obj, Object obj2) {
        if (obj == null) {
            return invoke((o0) null, (Continuation<? super kotlin.m>) obj2);
        }
        throw new ClassCastException();
    }
}
