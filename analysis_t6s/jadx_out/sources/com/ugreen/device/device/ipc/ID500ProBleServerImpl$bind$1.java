package com.ugreen.device.device.ipc;

import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.m;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.device.device.ipc.ID500ProBleServerImpl", f = "ID500ProBleServer.kt", l = {299}, m = "bind-0E7RQCE")
final class ID500ProBleServerImpl$bind$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ID500ProBleServerImpl$bind$1(f fVar, Continuation<? super ID500ProBleServerImpl$bind$1> continuation) {
        super(continuation);
        this.this$0 = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ID500ProBleServerImpl$bind$1 iD500ProBleServerImpl$bind$1;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        f fVar = this.this$0;
        fVar.getClass();
        int i3 = this.label;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            iD500ProBleServerImpl$bind$1 = this;
        } else {
            iD500ProBleServerImpl$bind$1 = new ID500ProBleServerImpl$bind$1(fVar, this);
        }
        Object obj2 = iD500ProBleServerImpl$bind$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = iD500ProBleServerImpl$bind$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            int i11 = kotlin.time.a.c;
            kotlin.time.e.d(20, DurationUnit.SECONDS);
            Charset charset = kotlin.text.c.f35000a;
            throw null;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj2);
        Object value = ((Result) obj2).getValue();
        if (Result.m715isSuccessimpl(value)) {
            boolean z10 = l.f27667a;
            Log.i("ID500ProBleServer", "binding 结果: " + ((b) value));
            value = m.f33901a;
        }
        Object objM708constructorimpl = Result.m708constructorimpl(value);
        return objM708constructorimpl == CoroutineSingletons.COROUTINE_SUSPENDED ? objM708constructorimpl : Result.m707boximpl(objM708constructorimpl);
    }
}
