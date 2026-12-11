package com.ugreen.rnmodule.ear.ai.isolate;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.rnmodule.ear.ai.isolate.LegacyFlowGateway", f = "LegacyFlowGateway.kt", l = {355}, m = "release$suspendImpl")
final class LegacyFlowGateway$release$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ h this$0;

    public LegacyFlowGateway$release$1(h hVar, Continuation<? super LegacyFlowGateway$release$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        int i3 = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.label = i3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i3 == 0) {
            kotlin.f.b(obj);
            throw null;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlinx.coroutines.sync.a aVar = (kotlinx.coroutines.sync.a) this.L$1;
        if (this.L$0 != null) {
            throw new ClassCastException();
        }
        kotlin.f.b(obj);
        try {
            throw null;
        } catch (Throwable th) {
            ((kotlinx.coroutines.sync.d) aVar).e(null);
            throw th;
        }
    }
}
