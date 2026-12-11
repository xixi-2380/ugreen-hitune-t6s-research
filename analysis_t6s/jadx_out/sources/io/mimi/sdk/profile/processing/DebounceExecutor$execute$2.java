package io.mimi.sdk.profile.processing;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.profile.processing.DebounceExecutor$execute$2", f = "DebounceExecutor.kt", l = {19, 20}, m = "invokeSuspend")
final class DebounceExecutor$execute$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $onDebounce;
    int label;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebounceExecutor$execute$2(h hVar, Function1 function1, Continuation<? super DebounceExecutor$execute$2> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$onDebounce = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new DebounceExecutor$execute$2(this.this$0, this.$onDebounce, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003e, code lost:
    
        if (r8.invoke(r7) == r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            kotlin.m r2 = kotlin.m.f33901a
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            kotlin.f.b(r8)
            goto L41
        L12:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1a:
            kotlin.f.b(r8)
            goto L36
        L1e:
            kotlin.f.b(r8)
            io.mimi.sdk.profile.processing.h r8 = r7.this$0
            long r5 = r8.f31886b
            r7.label = r4
            long r4 = kotlinx.coroutines.D.K(r5)
            java.lang.Object r8 = kotlinx.coroutines.D.m(r4, r7)
            if (r8 != r0) goto L32
            goto L33
        L32:
            r8 = r2
        L33:
            if (r8 != r0) goto L36
            goto L40
        L36:
            kotlin.jvm.functions.Function1 r8 = r7.$onDebounce
            r7.label = r3
            java.lang.Object r8 = r8.invoke(r7)
            if (r8 != r0) goto L41
        L40:
            return r0
        L41:
            io.mimi.sdk.profile.processing.h r8 = r7.this$0
            r0 = 0
            r8.c = r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.profile.processing.DebounceExecutor$execute$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((DebounceExecutor$execute$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
