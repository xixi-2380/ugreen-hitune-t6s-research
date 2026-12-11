package com.ugreen.device.manager;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;
import kotlinx.coroutines.flow.AbstractC2086k;
import org.apache.commons.codec.binary.BaseNCodec;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/Result;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)Lkotlin/Result;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.device.manager.BleDeviceDataReceiver$read$2", f = "IBleChannel.kt", l = {BaseNCodec.MIME_CHUNK_SIZE}, m = "invokeSuspend")
final class BleDeviceDataReceiver$read$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $filter;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BleDeviceDataReceiver$read$2(d dVar, Function1 function1, Continuation<? super BleDeviceDataReceiver$read$2> continuation) {
        super(2, continuation);
        this.this$0 = dVar;
        this.$filter = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new BleDeviceDataReceiver$read$2(this.this$0, this.$filter, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM708constructorimpl;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                this.this$0.getClass();
                c cVar = new c(0, null, this.$filter);
                this.label = 1;
                obj = AbstractC2086k.m(cVar, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            objM708constructorimpl = Result.m708constructorimpl((byte[]) obj);
        } catch (Exception e10) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(e10));
        }
        return Result.m707boximpl(objM708constructorimpl);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super Result<byte[]>> continuation) {
        return ((BleDeviceDataReceiver$read$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
