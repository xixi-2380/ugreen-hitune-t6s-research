package com.ugreen.rnmodule.ear.util;

import Wb.c;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@c(c = "com.ugreen.rnmodule.ear.util.TimeoutUtils$scheduleTimeout$1", f = "TimeoutUtils.kt", l = {12}, m = "invokeSuspend")
final class TimeoutUtils$scheduleTimeout$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ p051dc.a $onTimeout;
    final /* synthetic */ long $timeoutMs;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeoutUtils$scheduleTimeout$1(long j, p051dc.a aVar, Continuation<? super TimeoutUtils$scheduleTimeout$1> continuation) {
        super(2, continuation);
        this.$timeoutMs = j;
        this.$onTimeout = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new TimeoutUtils$scheduleTimeout$1(this.$timeoutMs, this.$onTimeout, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            f.b(obj);
            long j = this.$timeoutMs;
            if (j > 0) {
                this.label = 1;
                if (D.m(j, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return m.f33901a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f.b(obj);
        this.$onTimeout.invoke();
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((TimeoutUtils$scheduleTimeout$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
