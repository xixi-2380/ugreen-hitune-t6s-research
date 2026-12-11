package com.ugreen.device.manager;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.device.manager.DeviceSession", f = "BleDeviceConnectionManager.kt", l = {312}, m = "write-yxL6bBk")
final class DeviceSession$write$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ m this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceSession$write$1(m mVar, Continuation<? super DeviceSession$write$1> continuation) {
        super(continuation);
        this.this$0 = mVar;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0075 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0076  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        DeviceSession$write$1 deviceSession$write$1;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        m mVar = this.this$0;
        mVar.getClass();
        if (this instanceof DeviceSession$write$1) {
            int i3 = this.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                this.label = i3 - Integer.MIN_VALUE;
                deviceSession$write$1 = this;
            } else {
                deviceSession$write$1 = new DeviceSession$write$1(mVar, this);
            }
        } else {
            deviceSession$write$1 = new DeviceSession$write$1(mVar, this);
        }
        Object objA = deviceSession$write$1.result;
        Object value = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = deviceSession$write$1.label;
        if (i10 == 0) {
            kotlin.f.b(objA);
            deviceSession$write$1.L$0 = null;
            deviceSession$write$1.L$1 = null;
            deviceSession$write$1.L$2 = null;
            deviceSession$write$1.I$0 = 0;
            deviceSession$write$1.label = 1;
            kotlin.coroutines.i iVar = new kotlin.coroutines.i(J.c.J(deviceSession$write$1));
            mVar.e(null, null, null, 0, iVar);
            objA = iVar.a();
            if (objA != value) {
            }
            if (value == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return value;
            }
            return Result.m707boximpl(value);
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(objA);
        value = ((Result) objA).getValue();
        if (value == CoroutineSingletons.COROUTINE_SUSPENDED) {
            return value;
        }
        return Result.m707boximpl(value);
    }
}
