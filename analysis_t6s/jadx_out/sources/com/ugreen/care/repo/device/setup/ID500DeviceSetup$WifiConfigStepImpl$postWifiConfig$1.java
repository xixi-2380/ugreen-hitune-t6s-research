package com.ugreen.care.repo.device.setup;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.care.repo.device.setup.ID500DeviceSetup$WifiConfigStepImpl", f = "ID500DeviceSetup.kt", l = {73}, m = "postWifiConfig-gIAlu-s")
final class ID500DeviceSetup$WifiConfigStepImpl$postWifiConfig$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ID500DeviceSetup$WifiConfigStepImpl$postWifiConfig$1(e eVar, Continuation<? super ID500DeviceSetup$WifiConfigStepImpl$postWifiConfig$1> continuation) {
        super(continuation);
        this.this$0 = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ID500DeviceSetup$WifiConfigStepImpl$postWifiConfig$1 iD500DeviceSetup$WifiConfigStepImpl$postWifiConfig$1;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        e eVar = this.this$0;
        eVar.getClass();
        int i3 = this.label;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            iD500DeviceSetup$WifiConfigStepImpl$postWifiConfig$1 = this;
        } else {
            iD500DeviceSetup$WifiConfigStepImpl$postWifiConfig$1 = new ID500DeviceSetup$WifiConfigStepImpl$postWifiConfig$1(eVar, this);
        }
        Object obj2 = iD500DeviceSetup$WifiConfigStepImpl$postWifiConfig$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = iD500DeviceSetup$WifiConfigStepImpl$postWifiConfig$1.label;
        if (i10 == 0) {
            f.b(obj2);
            throw null;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f.b(obj2);
        Object value = ((Result) obj2).getValue();
        if (Result.m715isSuccessimpl(value)) {
            value = m.f33901a;
        }
        Object objM708constructorimpl = Result.m708constructorimpl(value);
        return objM708constructorimpl == CoroutineSingletons.COROUTINE_SUSPENDED ? objM708constructorimpl : Result.m707boximpl(objM708constructorimpl);
    }
}
