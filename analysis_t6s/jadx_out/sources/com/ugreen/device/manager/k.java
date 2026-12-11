package com.ugreen.device.manager;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2084j f28188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f28189b;

    public k(InterfaceC2084j interfaceC2084j, Function1 function1) {
        this.f28188a = interfaceC2084j;
        this.f28189b = function1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        DeviceSession$waitForState$2$1$invokeSuspend$$inlined$filter$1$2$1 deviceSession$waitForState$2$1$invokeSuspend$$inlined$filter$1$2$1;
        if (continuation instanceof DeviceSession$waitForState$2$1$invokeSuspend$$inlined$filter$1$2$1) {
            deviceSession$waitForState$2$1$invokeSuspend$$inlined$filter$1$2$1 = (DeviceSession$waitForState$2$1$invokeSuspend$$inlined$filter$1$2$1) continuation;
            int i3 = deviceSession$waitForState$2$1$invokeSuspend$$inlined$filter$1$2$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                deviceSession$waitForState$2$1$invokeSuspend$$inlined$filter$1$2$1.label = i3 - Integer.MIN_VALUE;
            } else {
                deviceSession$waitForState$2$1$invokeSuspend$$inlined$filter$1$2$1 = new DeviceSession$waitForState$2$1$invokeSuspend$$inlined$filter$1$2$1(this, continuation);
            }
        } else {
            deviceSession$waitForState$2$1$invokeSuspend$$inlined$filter$1$2$1 = new DeviceSession$waitForState$2$1$invokeSuspend$$inlined$filter$1$2$1(this, continuation);
        }
        Object obj2 = deviceSession$waitForState$2$1$invokeSuspend$$inlined$filter$1$2$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = deviceSession$waitForState$2$1$invokeSuspend$$inlined$filter$1$2$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            if (((Boolean) this.f28189b.invoke((i) obj)).booleanValue()) {
                deviceSession$waitForState$2$1$invokeSuspend$$inlined$filter$1$2$1.label = 1;
                if (this.f28188a.emit(obj, deviceSession$waitForState$2$1$invokeSuspend$$inlined$filter$1$2$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj2);
        }
        return kotlin.m.f33901a;
    }
}
