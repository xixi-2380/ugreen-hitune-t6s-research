package com.ugreen.iot.viewModel;

import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.flow.InterfaceC2084j;
import kotlinx.coroutines.flow.Y0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u008a@¨\u0006\u0005"}, d2 = {"T", "R", "Lkotlinx/coroutines/flow/j;", "it", "Lkotlin/m;", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1", "<anonymous>"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.BleDeviceSetupViewModel$1$invokeSuspend$$inlined$flatMapLatest$1", f = "BleDeviceSetupViewModel.kt", l = {189}, m = "invokeSuspend")
public final class BleDeviceSetupViewModel$1$invokeSuspend$$inlined$flatMapLatest$1 extends SuspendLambda implements p051dc.o {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public BleDeviceSetupViewModel$1$invokeSuspend$$inlined$flatMapLatest$1(Continuation continuation) {
        super(3, continuation);
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((InterfaceC2084j) obj, (com.ugreen.care.domain.device.setup.repo.b) obj2, (Continuation<? super kotlin.m>) obj3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i3 == 0) {
            kotlin.f.b(obj);
            InterfaceC2084j interfaceC2084j = (InterfaceC2084j) this.L$0;
            androidx.compose.foundation.text.o.A(this.L$1);
            EmptyList emptyList = EmptyList.INSTANCE;
            this.label = 1;
            if (interfaceC2084j instanceof Y0) {
                throw ((Y0) interfaceC2084j).f35204a;
            }
            Object objEmit = interfaceC2084j.emit(emptyList, this);
            if (objEmit != CoroutineSingletons.COROUTINE_SUSPENDED) {
                objEmit = mVar;
            }
            if (objEmit != CoroutineSingletons.COROUTINE_SUSPENDED) {
                objEmit = mVar;
            }
            if (objEmit == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return mVar;
    }

    public final Object invoke(InterfaceC2084j interfaceC2084j, com.ugreen.care.domain.device.setup.repo.b bVar, Continuation<? super kotlin.m> continuation) {
        BleDeviceSetupViewModel$1$invokeSuspend$$inlined$flatMapLatest$1 bleDeviceSetupViewModel$1$invokeSuspend$$inlined$flatMapLatest$1 = new BleDeviceSetupViewModel$1$invokeSuspend$$inlined$flatMapLatest$1(continuation);
        bleDeviceSetupViewModel$1$invokeSuspend$$inlined$flatMapLatest$1.L$0 = interfaceC2084j;
        bleDeviceSetupViewModel$1$invokeSuspend$$inlined$flatMapLatest$1.L$1 = bVar;
        return bleDeviceSetupViewModel$1$invokeSuspend$$inlined$flatMapLatest$1.invokeSuspend(kotlin.m.f33901a);
    }
}
