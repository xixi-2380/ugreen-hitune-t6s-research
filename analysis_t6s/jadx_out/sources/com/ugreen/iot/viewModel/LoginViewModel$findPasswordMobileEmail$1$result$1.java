package com.ugreen.iot.viewModel;

import com.ugreen.data.BaseResponse;
import com.ugreen.data.BaseUserData;
import com.ugreen.data.HttpResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/B;", "Lcom/ugreen/data/HttpResult;", "Lcom/ugreen/data/BaseResponse;", "Lcom/ugreen/data/BaseUserData;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lcom/ugreen/data/HttpResult;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.LoginViewModel$findPasswordMobileEmail$1$result$1", f = "LoginViewModel.kt", l = {331, 338}, m = "invokeSuspend")
public final class LoginViewModel$findPasswordMobileEmail$1$result$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $accountNum;
    final /* synthetic */ String $countryCode;
    final /* synthetic */ String $password;
    final /* synthetic */ String $verifyCode;
    int label;
    final /* synthetic */ C1617f0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginViewModel$findPasswordMobileEmail$1$result$1(String str, String str2, String str3, String str4, C1617f0 c1617f0, Continuation<? super LoginViewModel$findPasswordMobileEmail$1$result$1> continuation) {
        super(2, continuation);
        this.$countryCode = str;
        this.$accountNum = str2;
        this.$verifyCode = str3;
        this.$password = str4;
        this.this$0 = c1617f0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new LoginViewModel$findPasswordMobileEmail$1$result$1(this.$countryCode, this.$accountNum, this.$verifyCode, this.$password, this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0057, code lost:
    
        if (r7 == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0088, code lost:
    
        if (r7 == r0) goto L19;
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
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L11
            kotlin.f.b(r7)
            goto L8b
        L11:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L19:
            kotlin.f.b(r7)
            goto L5a
        L1d:
            kotlin.f.b(r7)
            java.lang.String r7 = r6.$countryCode
            java.lang.String r1 = "CN"
            boolean r7 = kotlin.jvm.internal.h.b(r7, r1)
            java.lang.String r1 = "password"
            if (r7 == 0) goto L5d
            java.lang.String r7 = r6.$accountNum
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r4 = "mobile"
            r2.<init>(r4, r7)
            java.lang.String r7 = r6.$verifyCode
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r5 = "mobileCode"
            r4.<init>(r5, r7)
            java.lang.String r7 = r6.$password
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r1, r7)
            kotlin.Pair[] r7 = new kotlin.Pair[]{r2, r4, r5}
            java.util.Map r7 = kotlin.collections.E.O(r7)
            com.ugreen.iot.viewModel.f0 r1 = r6.this$0
            com.ugreen.iot.repository.r r1 = r1.f29213e
            r6.label = r3
            java.lang.Object r7 = r1.q(r7, r6)
            if (r7 != r0) goto L5a
            goto L8a
        L5a:
            com.ugreen.data.HttpResult r7 = (com.ugreen.data.HttpResult) r7
            return r7
        L5d:
            java.lang.String r7 = r6.$accountNum
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "email"
            r3.<init>(r4, r7)
            java.lang.String r7 = r6.$verifyCode
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r5 = "emailCode"
            r4.<init>(r5, r7)
            java.lang.String r7 = r6.$password
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r1, r7)
            kotlin.Pair[] r7 = new kotlin.Pair[]{r3, r4, r5}
            java.util.Map r7 = kotlin.collections.E.O(r7)
            com.ugreen.iot.viewModel.f0 r1 = r6.this$0
            com.ugreen.iot.repository.r r1 = r1.f29213e
            r6.label = r2
            java.lang.Object r7 = r1.n(r7, r6)
            if (r7 != r0) goto L8b
        L8a:
            return r0
        L8b:
            com.ugreen.data.HttpResult r7 = (com.ugreen.data.HttpResult) r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.viewModel.LoginViewModel$findPasswordMobileEmail$1$result$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super HttpResult<BaseResponse<BaseUserData>>> continuation) {
        return ((LoginViewModel$findPasswordMobileEmail$1$result$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
