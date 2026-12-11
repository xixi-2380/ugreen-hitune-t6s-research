package com.ugreen.iot.viewModel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.BleDeviceSetupViewModel$toNext$1", f = "BleDeviceSetupViewModel.kt", l = {234, 238}, m = "invokeSuspend")
final class BleDeviceSetupViewModel$toNext$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ AbstractC1622i this$0;

    public BleDeviceSetupViewModel$toNext$1(AbstractC1622i abstractC1622i, Continuation<? super BleDeviceSetupViewModel$toNext$1> continuation) {
        super(2, continuation);
    }

    private static final AbstractC1632p invokeSuspend$lambda$0(AbstractC1632p abstractC1632p) {
        SetupStep setupStep = SetupStep.None;
        if ((2 & 1) != 0 || (2 & 2) != 0) {
            throw null;
        }
        int i3 = 2 & 4;
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new BleDeviceSetupViewModel$toNext$1(null, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            throw null;
        }
        kotlin.m mVar = kotlin.m.f33901a;
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            ((Boolean) obj).booleanValue();
            return mVar;
        }
        kotlin.f.b(obj);
        if (!((Boolean) obj).booleanValue()) {
            return mVar;
        }
        this.label = 2;
        int i10 = AbstractC1622i.j;
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((BleDeviceSetupViewModel$toNext$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
