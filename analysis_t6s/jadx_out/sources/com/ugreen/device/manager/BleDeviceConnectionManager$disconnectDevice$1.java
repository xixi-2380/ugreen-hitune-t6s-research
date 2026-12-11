package com.ugreen.device.manager;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/Result;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lkotlin/Result;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.device.manager.BleDeviceConnectionManager$disconnectDevice$1", f = "BleDeviceConnectionManager.kt", l = {}, m = "invokeSuspend")
final class BleDeviceConnectionManager$disconnectDevice$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $mac;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BleDeviceConnectionManager$disconnectDevice$1(String str, Continuation<? super BleDeviceConnectionManager$disconnectDevice$1> continuation) {
        super(2, continuation);
        this.$mac = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new BleDeviceConnectionManager$disconnectDevice$1(this.$mac, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM708constructorimpl;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        m mVar = (m) a.f28178b.remove(this.$mac);
        kotlin.m mVar2 = kotlin.m.f33901a;
        if (mVar != null) {
            mVar.b();
            objM708constructorimpl = Result.m708constructorimpl(mVar2);
        } else {
            objM708constructorimpl = Result.m708constructorimpl(mVar2);
        }
        return Result.m707boximpl(objM708constructorimpl);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super Result<kotlin.m>> continuation) {
        return ((BleDeviceConnectionManager$disconnectDevice$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
