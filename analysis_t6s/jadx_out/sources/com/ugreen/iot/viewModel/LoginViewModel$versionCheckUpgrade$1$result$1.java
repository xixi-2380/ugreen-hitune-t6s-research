package com.ugreen.iot.viewModel;

import com.ugreen.data.AppVersionBean;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.HttpResult;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/B;", "Lcom/ugreen/data/HttpResult;", "Lcom/ugreen/data/BaseResponse;", "Lcom/ugreen/data/AppVersionBean;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lcom/ugreen/data/HttpResult;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.LoginViewModel$versionCheckUpgrade$1$result$1", f = "LoginViewModel.kt", l = {500}, m = "invokeSuspend")
public final class LoginViewModel$versionCheckUpgrade$1$result$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $userId;
    final /* synthetic */ int $versionCode;
    final /* synthetic */ String $versionName;
    int label;
    final /* synthetic */ C1617f0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginViewModel$versionCheckUpgrade$1$result$1(String str, int i3, String str2, C1617f0 c1617f0, Continuation<? super LoginViewModel$versionCheckUpgrade$1$result$1> continuation) {
        super(2, continuation);
        this.$userId = str;
        this.$versionCode = i3;
        this.$versionName = str2;
        this.this$0 = c1617f0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new LoginViewModel$versionCheckUpgrade$1$result$1(this.$userId, this.$versionCode, this.$versionName, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return obj;
        }
        kotlin.f.b(obj);
        Map mapO = kotlin.collections.E.O(new Pair("serialNo", "com.ugreen.iot.home"), new Pair("userNo", this.$userId), new Pair("versionCode", new Integer(this.$versionCode)), new Pair("versionName", this.$versionName));
        com.ugreen.iot.repository.r rVar = this.this$0.f29213e;
        this.label = 1;
        Object objD = rVar.D(mapO, this);
        return objD == coroutineSingletons ? coroutineSingletons : objD;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super HttpResult<BaseResponse<AppVersionBean>>> continuation) {
        return ((LoginViewModel$versionCheckUpgrade$1$result$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
