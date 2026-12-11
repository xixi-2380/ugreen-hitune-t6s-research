package com.ugreen.iot.ui.fragment.deviceSetup;

import androidx.appcompat.widget.d1;
import com.ugreen.iot.viewModel.K0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ugreen/iot/viewModel/K0;", "it", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/iot/viewModel/K0;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.deviceSetup.WifiConfigFragment$initObserver$10", f = "WifiConfigFragment.kt", l = {}, m = "invokeSuspend")
final class WifiConfigFragment$initObserver$10 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ m this$0;

    public WifiConfigFragment$initObserver$10(m mVar, Continuation<? super WifiConfigFragment$initObserver$10> continuation) {
        super(2, continuation);
    }

    private static final n invokeSuspend$lambda$0(K0 k0, n nVar) {
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        WifiConfigFragment$initObserver$10 wifiConfigFragment$initObserver$10 = new WifiConfigFragment$initObserver$10(null, continuation);
        wifiConfigFragment$initObserver$10.L$0 = obj;
        return wifiConfigFragment$initObserver$10;
    }

    public final Object invoke(K0 k0, Continuation<? super kotlin.m> continuation) {
        return ((WifiConfigFragment$initObserver$10) create(k0, continuation)).invokeSuspend(kotlin.m.f33901a);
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
            return invoke((K0) null, (Continuation<? super kotlin.m>) obj2);
        }
        throw new ClassCastException();
    }
}
