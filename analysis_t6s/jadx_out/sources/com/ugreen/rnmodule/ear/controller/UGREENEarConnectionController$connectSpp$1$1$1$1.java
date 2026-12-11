package com.ugreen.rnmodule.ear.controller;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.rnmodule.ear.controller.UGREENEarConnectionController$connectSpp$1$1$1$1", f = "UGREENEarConnectionController.kt", l = {219}, m = "invokeSuspend")
public final class UGREENEarConnectionController$connectSpp$1$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $mac;
    final /* synthetic */ long $windowMillis;
    int label;
    final /* synthetic */ m this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGREENEarConnectionController$connectSpp$1$1$1$1(long j, m mVar, String str, Continuation<? super UGREENEarConnectionController$connectSpp$1$1$1$1> continuation) {
        super(2, continuation);
        this.$windowMillis = j;
        this.this$0 = mVar;
        this.$mac = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new UGREENEarConnectionController$connectSpp$1$1$1$1(this.$windowMillis, this.this$0, this.$mac, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            long j = this.$windowMillis;
            this.label = 1;
            if (D.m(j, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        m mVar = this.this$0;
        String str = this.$mac;
        mVar.getClass();
        String str2 = p128ja.k.f33531a;
        if (p128ja.k.o(mVar.d())) {
            if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
            }
            S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
            if (aVar == null || !aVar.f4700l) {
                mVar.c(str, true);
            } else {
                mVar.b(str);
            }
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((UGREENEarConnectionController$connectSpp$1$1$1$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
