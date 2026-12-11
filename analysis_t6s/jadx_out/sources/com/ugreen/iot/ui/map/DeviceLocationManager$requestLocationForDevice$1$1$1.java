package com.ugreen.iot.ui.map;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.map.DeviceLocationManager$requestLocationForDevice$1$1$1", f = "DeviceLocationManager.kt", l = {}, m = "invokeSuspend")
public final class DeviceLocationManager$requestLocationForDevice$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ a $entry;
    final /* synthetic */ Function1 $onResult;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceLocationManager$requestLocationForDevice$1$1$1(Function1 function1, a aVar, Continuation<? super DeviceLocationManager$requestLocationForDevice$1$1$1> continuation) {
        super(2, continuation);
        this.$onResult = function1;
        this.$entry = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new DeviceLocationManager$requestLocationForDevice$1$1$1(this.$onResult, this.$entry, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f.b(obj);
        this.$onResult.invoke(this.$entry);
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((DeviceLocationManager$requestLocationForDevice$1$1$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
