package com.ugreen.iot.viewModel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.HomeViewModel$checkForceMergeAccount$1", f = "HomeViewModel.kt", l = {949, 959}, m = "invokeSuspend")
final class HomeViewModel$checkForceMergeAccount$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ T this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$checkForceMergeAccount$1(T t3, Continuation<? super HomeViewModel$checkForceMergeAccount$1> continuation) {
        super(2, continuation);
        this.this$0 = t3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new HomeViewModel$checkForceMergeAccount$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
    
        if (r1.emit(r7, r6) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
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
            goto L44
        L10:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L18:
            kotlin.f.b(r7)
            goto L32
        L1c:
            kotlin.f.b(r7)
            Zc.d r7 = kotlinx.coroutines.L.f35055b
            com.ugreen.iot.viewModel.HomeViewModel$checkForceMergeAccount$1$needForceMerge$1 r1 = new com.ugreen.iot.viewModel.HomeViewModel$checkForceMergeAccount$1$needForceMerge$1
            com.ugreen.iot.viewModel.T r4 = r6.this$0
            r5 = 0
            r1.<init>(r4, r5)
            r6.label = r3
            java.lang.Object r7 = kotlinx.coroutines.D.N(r7, r1, r6)
            if (r7 != r0) goto L32
            goto L43
        L32:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r7.booleanValue()
            com.ugreen.iot.viewModel.T r1 = r6.this$0
            kotlinx.coroutines.flow.L0 r1 = r1.f29157A
            r6.label = r2
            java.lang.Object r7 = r1.emit(r7, r6)
            if (r7 != r0) goto L44
        L43:
            return r0
        L44:
            kotlin.m r7 = kotlin.m.f33901a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.viewModel.HomeViewModel$checkForceMergeAccount$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((HomeViewModel$checkForceMergeAccount$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
