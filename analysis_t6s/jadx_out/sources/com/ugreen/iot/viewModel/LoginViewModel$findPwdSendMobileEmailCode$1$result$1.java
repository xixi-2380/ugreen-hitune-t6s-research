package com.ugreen.iot.viewModel;

import com.aliyun.alink.linksdk.tmp.utils.ErrorCode;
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
@Wb.c(c = "com.ugreen.iot.viewModel.LoginViewModel$findPwdSendMobileEmailCode$1$result$1", f = "LoginViewModel.kt", l = {303, ErrorCode.ERROR_CODE_ONLINEFAIL}, m = "invokeSuspend")
public final class LoginViewModel$findPwdSendMobileEmailCode$1$result$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $accountNum;
    final /* synthetic */ String $countryCode;
    int label;
    final /* synthetic */ C1617f0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginViewModel$findPwdSendMobileEmailCode$1$result$1(String str, String str2, C1617f0 c1617f0, Continuation<? super LoginViewModel$findPwdSendMobileEmailCode$1$result$1> continuation) {
        super(2, continuation);
        this.$countryCode = str;
        this.$accountNum = str2;
        this.this$0 = c1617f0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new LoginViewModel$findPwdSendMobileEmailCode$1$result$1(this.$countryCode, this.$accountNum, this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003b, code lost:
    
        if (r5 == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (r5 == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            kotlin.f.b(r5)
            goto L56
        L10:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L18:
            kotlin.f.b(r5)
            goto L3e
        L1c:
            kotlin.f.b(r5)
            java.lang.String r5 = r4.$countryCode
            java.lang.String r1 = "CN"
            boolean r5 = kotlin.jvm.internal.h.b(r5, r1)
            if (r5 == 0) goto L41
            java.lang.String r5 = "mobile"
            java.lang.String r1 = r4.$accountNum
            java.util.Map r5 = p167n.B.f(r5, r1)
            com.ugreen.iot.viewModel.f0 r1 = r4.this$0
            com.ugreen.iot.repository.r r1 = r1.f29213e
            r4.label = r3
            java.lang.Object r5 = r1.j(r5, r4)
            if (r5 != r0) goto L3e
            goto L55
        L3e:
            com.ugreen.data.HttpResult r5 = (com.ugreen.data.HttpResult) r5
            return r5
        L41:
            java.lang.String r5 = "email"
            java.lang.String r1 = r4.$accountNum
            java.util.Map r5 = p167n.B.f(r5, r1)
            com.ugreen.iot.viewModel.f0 r1 = r4.this$0
            com.ugreen.iot.repository.r r1 = r1.f29213e
            r4.label = r2
            java.lang.Object r5 = r1.i(r5, r4)
            if (r5 != r0) goto L56
        L55:
            return r0
        L56:
            com.ugreen.data.HttpResult r5 = (com.ugreen.data.HttpResult) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.viewModel.LoginViewModel$findPwdSendMobileEmailCode$1$result$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super HttpResult<BaseResponse<BaseUserData>>> continuation) {
        return ((LoginViewModel$findPwdSendMobileEmailCode$1$result$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
