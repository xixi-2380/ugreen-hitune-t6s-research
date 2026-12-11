package com.ugreen.rnmodule.ear.ai.isolate;

import com.ugreen.aiaudio.contract.C1471u;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.rnmodule.ear.ai.isolate.LegacyFlowGateway", f = "LegacyFlowGateway.kt", l = {68}, m = "initialize$suspendImpl")
final class LegacyFlowGateway$initialize$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ h this$0;

    public LegacyFlowGateway$initialize$1(h hVar, Continuation<? super LegacyFlowGateway$initialize$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LegacyFlowGateway$initialize$1 legacyFlowGateway$initialize$1;
        this.result = obj;
        int i3 = this.label | Integer.MIN_VALUE;
        this.label = i3;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            legacyFlowGateway$initialize$1 = this;
        } else {
            legacyFlowGateway$initialize$1 = new LegacyFlowGateway$initialize$1(null, this);
        }
        Object obj2 = legacyFlowGateway$initialize$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = legacyFlowGateway$initialize$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            throw null;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj2);
        Object value = ((Result) obj2).getValue();
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(value);
        if (thM711exceptionOrNullimpl == null) {
            return new F(kotlin.m.f33901a);
        }
        String message = thM711exceptionOrNullimpl.getMessage();
        if (message == null) {
            message = "Vendor operation failed";
        }
        return new E(new C1471u(null, message));
    }
}
