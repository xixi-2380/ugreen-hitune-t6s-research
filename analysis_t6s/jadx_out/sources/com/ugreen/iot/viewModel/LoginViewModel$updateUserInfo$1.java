package com.ugreen.iot.viewModel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.LoginViewModel$updateUserInfo$1", f = "LoginViewModel.kt", l = {471, 477}, m = "invokeSuspend")
final class LoginViewModel$updateUserInfo$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $nickName;
    final /* synthetic */ String $objectKey;
    int label;
    final /* synthetic */ C1617f0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginViewModel$updateUserInfo$1(String str, C1617f0 c1617f0, String str2, Continuation<? super LoginViewModel$updateUserInfo$1> continuation) {
        super(2, continuation);
        this.$nickName = str;
        this.this$0 = c1617f0;
        this.$objectKey = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new LoginViewModel$updateUserInfo$1(this.$nickName, this.this$0, this.$objectKey, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
    
        if (r7 == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0060, code lost:
    
        if (r7 == r0) goto L21;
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
            goto L45
        L10:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L18:
            kotlin.f.b(r7)
            goto L63
        L1c:
            kotlin.f.b(r7)
            java.lang.String r7 = r6.$nickName
            int r7 = r7.length()
            r1 = 0
            if (r7 != 0) goto L4f
            java.lang.String r7 = r6.$objectKey
            int r7 = r7.length()
            if (r7 != 0) goto L31
            goto L6c
        L31:
            Zc.d r7 = kotlinx.coroutines.L.f35055b
            com.ugreen.iot.viewModel.LoginViewModel$updateUserInfo$1$result$2 r3 = new com.ugreen.iot.viewModel.LoginViewModel$updateUserInfo$1$result$2
            java.lang.String r4 = r6.$objectKey
            com.ugreen.iot.viewModel.f0 r5 = r6.this$0
            r3.<init>(r4, r5, r1)
            r6.label = r2
            java.lang.Object r7 = kotlinx.coroutines.D.N(r7, r3, r6)
            if (r7 != r0) goto L45
            goto L62
        L45:
            com.ugreen.data.HttpResult r7 = (com.ugreen.data.HttpResult) r7
            com.ugreen.iot.viewModel.f0 r0 = r6.this$0
            androidx.lifecycle.N r0 = r0.f29228v
            r0.h(r7)
            goto L6c
        L4f:
            Zc.d r7 = kotlinx.coroutines.L.f35055b
            com.ugreen.iot.viewModel.LoginViewModel$updateUserInfo$1$result$1 r2 = new com.ugreen.iot.viewModel.LoginViewModel$updateUserInfo$1$result$1
            java.lang.String r4 = r6.$nickName
            com.ugreen.iot.viewModel.f0 r5 = r6.this$0
            r2.<init>(r4, r5, r1)
            r6.label = r3
            java.lang.Object r7 = kotlinx.coroutines.D.N(r7, r2, r6)
            if (r7 != r0) goto L63
        L62:
            return r0
        L63:
            com.ugreen.data.HttpResult r7 = (com.ugreen.data.HttpResult) r7
            com.ugreen.iot.viewModel.f0 r0 = r6.this$0
            androidx.lifecycle.N r0 = r0.f29228v
            r0.h(r7)
        L6c:
            kotlin.m r7 = kotlin.m.f33901a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.viewModel.LoginViewModel$updateUserInfo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((LoginViewModel$updateUserInfo$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
