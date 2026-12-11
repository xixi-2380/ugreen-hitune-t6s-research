package com.ugreen.iot.viewModel;

import com.alibaba.fastjson.asm.Opcodes;
import com.jieli.bluetooth_connect.constant.GattError;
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
@Wb.c(c = "com.ugreen.iot.viewModel.LoginViewModel$loginByMobileOrEmail$1$result$1", f = "LoginViewModel.kt", l = {126, GattError.GATT_ERROR, 142, Opcodes.FCMPL}, m = "invokeSuspend")
public final class LoginViewModel$loginByMobileOrEmail$1$result$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $countryCode;
    final /* synthetic */ int $destroyFlag;
    final /* synthetic */ String $passwordCode;
    final /* synthetic */ int $passwordVerify;
    final /* synthetic */ String $username;
    final /* synthetic */ String $verificationCode;
    int label;
    final /* synthetic */ C1617f0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginViewModel$loginByMobileOrEmail$1$result$1(String str, int i3, String str2, String str3, int i10, C1617f0 c1617f0, String str4, Continuation<? super LoginViewModel$loginByMobileOrEmail$1$result$1> continuation) {
        super(2, continuation);
        this.$countryCode = str;
        this.$passwordVerify = i3;
        this.$username = str2;
        this.$passwordCode = str3;
        this.$destroyFlag = i10;
        this.this$0 = c1617f0;
        this.$verificationCode = str4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new LoginViewModel$loginByMobileOrEmail$1$result$1(this.$countryCode, this.$passwordVerify, this.$username, this.$passwordCode, this.$destroyFlag, this.this$0, this.$verificationCode, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0070, code lost:
    
        if (r8 == r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a5, code lost:
    
        if (r8 == r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00dd, code lost:
    
        if (r8 == r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0111, code lost:
    
        if (r8 == r0) goto L37;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.viewModel.LoginViewModel$loginByMobileOrEmail$1$result$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super HttpResult<BaseResponse<User>>> continuation) {
        return ((LoginViewModel$loginByMobileOrEmail$1$result$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
