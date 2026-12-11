package com.ugreen.device.manager;

import com.jieli.jl_rcsp.constant.Command;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.device.manager.DeviceSession", f = "BleDeviceConnectionManager.kt", l = {Command.CMD_NOTIFY_FILE_STRUCTURE_CHANGE}, m = "notify-BWLJW6A")
final class DeviceSession$notify$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ m this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceSession$notify$1(m mVar, Continuation<? super DeviceSession$notify$1> continuation) {
        super(continuation);
        this.this$0 = mVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DeviceSession$notify$1 deviceSession$notify$1;
        Object objM708constructorimpl;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        m mVar = this.this$0;
        mVar.getClass();
        if (this instanceof DeviceSession$notify$1) {
            int i3 = this.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                this.label = i3 - Integer.MIN_VALUE;
                deviceSession$notify$1 = this;
            } else {
                deviceSession$notify$1 = new DeviceSession$notify$1(mVar, this);
            }
        } else {
            deviceSession$notify$1 = new DeviceSession$notify$1(mVar, this);
        }
        Object obj2 = deviceSession$notify$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = deviceSession$notify$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            mVar.c();
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(new Exception("设备未连接")));
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj2);
            objM708constructorimpl = ((Result) obj2).getValue();
        }
        return objM708constructorimpl == CoroutineSingletons.COROUTINE_SUSPENDED ? objM708constructorimpl : Result.m707boximpl(objM708constructorimpl);
    }
}
