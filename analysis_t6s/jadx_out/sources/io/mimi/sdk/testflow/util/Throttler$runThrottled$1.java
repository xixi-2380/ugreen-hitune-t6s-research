package io.mimi.sdk.testflow.util;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.testflow.util.Throttler$runThrottled$1", f = "UiUtils.kt", l = {31, 32}, m = "invokeSuspend")
final class Throttler$runThrottled$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $block;
    int label;
    final /* synthetic */ l this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Throttler$runThrottled$1(l lVar, Function1 function1, Continuation<? super Throttler$runThrottled$1> continuation) {
        super(2, continuation);
        this.this$0 = lVar;
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new Throttler$runThrottled$1(this.this$0, this.$block, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if (r7.invoke(r6) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            kotlin.f.b(r7)
            goto L3b
        L10:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L18:
            kotlin.f.b(r7)
            goto L30
        L1c:
            kotlin.f.b(r7)
            io.mimi.sdk.testflow.util.l r7 = r6.this$0
            r7.getClass()
            r7 = 800(0x320, float:1.121E-42)
            long r4 = (long) r7
            r6.label = r3
            java.lang.Object r7 = kotlinx.coroutines.D.m(r4, r6)
            if (r7 != r0) goto L30
            goto L3a
        L30:
            kotlin.jvm.functions.Function1 r7 = r6.$block
            r6.label = r2
            java.lang.Object r7 = r7.invoke(r6)
            if (r7 != r0) goto L3b
        L3a:
            return r0
        L3b:
            kotlin.m r7 = kotlin.m.f33901a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.testflow.util.Throttler$runThrottled$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((Throttler$runThrottled$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
