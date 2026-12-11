package com.ugreen.iot.viewModel;

import com.realsil.sdk.dfu.DfuException;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.HttpResult;
import com.ugreen.data.User;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/B;", "Lcom/ugreen/data/HttpResult;", "Lcom/ugreen/data/BaseResponse;", "Lcom/ugreen/data/User;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lcom/ugreen/data/HttpResult;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.LoginViewModel$registerMobileEmail$1$result$1", f = "LoginViewModel.kt", l = {DfuException.ERROR_SEND_COMMAND_FAIL, DfuException.ERROR_DFU_ALREADY_BE_LATEST_VERSION}, m = "invokeSuspend")
public final class LoginViewModel$registerMobileEmail$1$result$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $accountNum;
    final /* synthetic */ String $countryCode;
    final /* synthetic */ String $password;
    final /* synthetic */ String $verifyCode;
    int label;
    final /* synthetic */ C1617f0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginViewModel$registerMobileEmail$1$result$1(String str, String str2, String str3, String str4, C1617f0 c1617f0, Continuation<? super LoginViewModel$registerMobileEmail$1$result$1> continuation) {
        super(2, continuation);
        this.$countryCode = str;
        this.$accountNum = str2;
        this.$verifyCode = str3;
        this.$password = str4;
        this.this$0 = c1617f0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new LoginViewModel$registerMobileEmail$1$result$1(this.$countryCode, this.$accountNum, this.$verifyCode, this.$password, this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0060, code lost:
    
        if (r8 == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0098, code lost:
    
        if (r8 == r0) goto L19;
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L11
            kotlin.f.b(r8)
            goto L9b
        L11:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L19:
            kotlin.f.b(r8)
            goto L63
        L1d:
            kotlin.f.b(r8)
            java.lang.String r8 = r7.$countryCode
            java.lang.String r1 = "CN"
            boolean r8 = kotlin.jvm.internal.h.b(r8, r1)
            java.lang.String r1 = "password"
            java.lang.String r4 = "countryCode"
            if (r8 == 0) goto L66
            java.lang.String r8 = r7.$countryCode
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r4, r8)
            java.lang.String r8 = r7.$accountNum
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r5 = "mobile"
            r4.<init>(r5, r8)
            java.lang.String r8 = r7.$verifyCode
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r6 = "mobileCode"
            r5.<init>(r6, r8)
            java.lang.String r8 = r7.$password
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r1, r8)
            kotlin.Pair[] r8 = new kotlin.Pair[]{r2, r4, r5, r6}
            java.util.Map r8 = kotlin.collections.E.O(r8)
            com.ugreen.iot.viewModel.f0 r1 = r7.this$0
            com.ugreen.iot.repository.r r1 = r1.f29213e
            r7.label = r3
            java.lang.Object r8 = r1.s(r8, r7)
            if (r8 != r0) goto L63
            goto L9a
        L63:
            com.ugreen.data.HttpResult r8 = (com.ugreen.data.HttpResult) r8
            return r8
        L66:
            java.lang.String r8 = r7.$countryCode
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r4, r8)
            java.lang.String r8 = r7.$accountNum
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r5 = "email"
            r4.<init>(r5, r8)
            java.lang.String r8 = r7.$verifyCode
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r6 = "emailCode"
            r5.<init>(r6, r8)
            java.lang.String r8 = r7.$password
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r1, r8)
            kotlin.Pair[] r8 = new kotlin.Pair[]{r3, r4, r5, r6}
            java.util.Map r8 = kotlin.collections.E.O(r8)
            com.ugreen.iot.viewModel.f0 r1 = r7.this$0
            com.ugreen.iot.repository.r r1 = r1.f29213e
            r7.label = r2
            java.lang.Object r8 = r1.g(r8, r7)
            if (r8 != r0) goto L9b
        L9a:
            return r0
        L9b:
            com.ugreen.data.HttpResult r8 = (com.ugreen.data.HttpResult) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.viewModel.LoginViewModel$registerMobileEmail$1$result$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super HttpResult<BaseResponse<User>>> continuation) {
        return ((LoginViewModel$registerMobileEmail$1$result$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
