package com.ugreen.iot.ui.fragment.deviceSetup;

import androidx.appcompat.widget.d1;
import com.ugreen.iot.viewModel.AbstractC1632p;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ugreen/iot/viewModel/p;", "it", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/iot/viewModel/p;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.deviceSetup.DeviceSettingUpFragment$initObserver$2", f = "DeviceSettingUpFragment.kt", l = {}, m = "invokeSuspend")
final class DeviceSettingUpFragment$initObserver$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ f this$0;

    public DeviceSettingUpFragment$initObserver$2(f fVar, Continuation<? super DeviceSettingUpFragment$initObserver$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        DeviceSettingUpFragment$initObserver$2 deviceSettingUpFragment$initObserver$2 = new DeviceSettingUpFragment$initObserver$2(null, continuation);
        deviceSettingUpFragment$initObserver$2.L$0 = obj;
        return deviceSettingUpFragment$initObserver$2;
    }

    public final Object invoke(AbstractC1632p abstractC1632p, Continuation<? super kotlin.m> continuation) {
        return ((DeviceSettingUpFragment$initObserver$2) create(abstractC1632p, continuation)).invokeSuspend(kotlin.m.f33901a);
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
            return invoke((AbstractC1632p) null, (Continuation<? super kotlin.m>) obj2);
        }
        throw new ClassCastException();
    }
}
