package com.ugreen.iot.viewModel;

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
@Wb.c(c = "com.ugreen.iot.viewModel.LoginViewModel$mobileEMailUpdatePassword$1$result$1", f = "LoginViewModel.kt", l = {371, 374}, m = "invokeSuspend")
public final class LoginViewModel$mobileEMailUpdatePassword$1$result$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $countryCode;
    final /* synthetic */ String $password;
    final /* synthetic */ String $verifyCode;
    int label;
    final /* synthetic */ C1617f0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginViewModel$mobileEMailUpdatePassword$1$result$1(String str, String str2, String str3, C1617f0 c1617f0, Continuation<? super LoginViewModel$mobileEMailUpdatePassword$1$result$1> continuation) {
        super(2, continuation);
        this.$countryCode = str;
        this.$verifyCode = str2;
        this.$password = str3;
        this.this$0 = c1617f0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new LoginViewModel$mobileEMailUpdatePassword$1$result$1(this.$countryCode, this.$verifyCode, this.$password, this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004d, code lost:
    
        if (r6 == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0075, code lost:
    
        if (r6 == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            kotlin.f.b(r6)
            goto L78
        L10:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L18:
            kotlin.f.b(r6)
            goto L50
        L1c:
            kotlin.f.b(r6)
            java.lang.String r6 = r5.$countryCode
            java.lang.String r1 = "CN"
            boolean r6 = kotlin.jvm.internal.h.b(r6, r1)
            java.lang.String r1 = "password"
            if (r6 == 0) goto L53
            java.lang.String r6 = r5.$verifyCode
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r4 = "mobileCode"
            r2.<init>(r4, r6)
            java.lang.String r6 = r5.$password
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r1, r6)
            kotlin.Pair[] r6 = new kotlin.Pair[]{r2, r4}
            java.util.Map r6 = kotlin.collections.E.O(r6)
            com.ugreen.iot.viewModel.f0 r1 = r5.this$0
            com.ugreen.iot.repository.r r1 = r1.f29213e
            r5.label = r3
            java.lang.Object r6 = r1.t(r6, r5)
            if (r6 != r0) goto L50
            goto L77
        L50:
            com.ugreen.data.HttpResult r6 = (com.ugreen.data.HttpResult) r6
            return r6
        L53:
            java.lang.String r6 = r5.$verifyCode
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "emailCode"
            r3.<init>(r4, r6)
            java.lang.String r6 = r5.$password
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r1, r6)
            kotlin.Pair[] r6 = new kotlin.Pair[]{r3, r4}
            java.util.Map r6 = kotlin.collections.E.O(r6)
            com.ugreen.iot.viewModel.f0 r1 = r5.this$0
            com.ugreen.iot.repository.r r1 = r1.f29213e
            r5.label = r2
            java.lang.Object r6 = r1.o(r6, r5)
            if (r6 != r0) goto L78
        L77:
            return r0
        L78:
            com.ugreen.data.HttpResult r6 = (com.ugreen.data.HttpResult) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.viewModel.LoginViewModel$mobileEMailUpdatePassword$1$result$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super HttpResult<BaseResponse<User>>> continuation) {
        return ((LoginViewModel$mobileEMailUpdatePassword$1$result$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
