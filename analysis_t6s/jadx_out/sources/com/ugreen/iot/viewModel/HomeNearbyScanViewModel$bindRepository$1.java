package com.ugreen.iot.viewModel;

import com.alibaba.fastjson.asm.Opcodes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.HomeNearbyScanViewModel$bindRepository$1", f = "HomeNearbyScanViewModel.kt", l = {155, Opcodes.IFLE}, m = "invokeSuspend")
final class HomeNearbyScanViewModel$bindRepository$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ long $bindingGeneration;
    final /* synthetic */ boolean $forceRefresh;
    final /* synthetic */ com.ugreen.care.domain.repo.k $repository;
    int label;
    final /* synthetic */ F this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeNearbyScanViewModel$bindRepository$1(com.ugreen.care.domain.repo.k kVar, boolean z10, long j, F f10, Continuation<? super HomeNearbyScanViewModel$bindRepository$1> continuation) {
        super(2, continuation);
        this.$repository = kVar;
        this.$forceRefresh = z10;
        this.$bindingGeneration = j;
        this.this$0 = f10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new HomeNearbyScanViewModel$bindRepository$1(this.$repository, this.$forceRefresh, this.$bindingGeneration, this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
    
        if (kotlinx.coroutines.flow.AbstractC2086k.m(r1, r6) == r0) goto L19;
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
            if (r1 == 0) goto L22
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            kotlin.f.b(r7)
            goto L60
        L10:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L18:
            kotlin.f.b(r7)
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r7 = r7.getValue()
            goto L33
        L22:
            kotlin.f.b(r7)
            com.ugreen.care.domain.repo.k r7 = r6.$repository
            boolean r1 = r6.$forceRefresh
            r1 = r1 ^ r3
            r6.label = r3
            java.lang.Object r7 = r7.g(r1, r6)
            if (r7 != r0) goto L33
            goto L5f
        L33:
            boolean r7 = kotlin.Result.m714isFailureimpl(r7)
            if (r7 == 0) goto L60
            com.ugreen.care.domain.repo.k r7 = r6.$repository
            kotlinx.coroutines.flow.U0 r7 = r7.b()
            java.lang.Object r7 = r7.getValue()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L60
            com.ugreen.care.domain.repo.k r7 = r6.$repository
            kotlinx.coroutines.flow.U0 r7 = r7.b()
            com.ugreen.iot.ui.dev.J r1 = new com.ugreen.iot.ui.dev.J
            r4 = 1
            r1.<init>(r7, r4)
            r6.label = r2
            java.lang.Object r7 = kotlinx.coroutines.flow.AbstractC2086k.m(r1, r6)
            if (r7 != r0) goto L60
        L5f:
            return r0
        L60:
            long r0 = r6.$bindingGeneration
            com.ugreen.iot.viewModel.F r7 = r6.this$0
            long r4 = r7.f29132p
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            kotlin.m r1 = kotlin.m.f33901a
            if (r0 != 0) goto L8f
            com.ugreen.care.domain.repo.k r0 = r6.$repository
            com.ugreen.care.domain.repo.k r2 = r7.f29133q
            if (r0 == r2) goto L73
            goto L8f
        L73:
            kotlinx.coroutines.flow.U0 r7 = r7.f29125g
            kotlinx.coroutines.flow.T0 r0 = r0.e()
            java.lang.Object r0 = r0.getValue()
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ r3
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r7.getClass()
            r2 = 0
            r7.l(r2, r0)
        L8f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.viewModel.HomeNearbyScanViewModel$bindRepository$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((HomeNearbyScanViewModel$bindRepository$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
