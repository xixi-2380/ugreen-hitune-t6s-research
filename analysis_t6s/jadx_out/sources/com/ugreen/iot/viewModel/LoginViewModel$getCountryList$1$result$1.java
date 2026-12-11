package com.ugreen.iot.viewModel;

import com.ugreen.data.BaseResponse;
import com.ugreen.data.CountryInfo;
import com.ugreen.data.HttpResult;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00050\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/coroutines/B;", "Lcom/ugreen/data/HttpResult;", "Lcom/ugreen/data/BaseResponse;", "Ljava/util/ArrayList;", "Lcom/ugreen/data/CountryInfo;", "Lkotlin/collections/ArrayList;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lcom/ugreen/data/HttpResult;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.LoginViewModel$getCountryList$1$result$1", f = "LoginViewModel.kt", l = {175}, m = "invokeSuspend")
public final class LoginViewModel$getCountryList$1$result$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ C1617f0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginViewModel$getCountryList$1$result$1(C1617f0 c1617f0, Continuation<? super LoginViewModel$getCountryList$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = c1617f0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new LoginViewModel$getCountryList$1$result$1(this.this$0, continuation);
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
        com.ugreen.iot.repository.r rVar = this.this$0.f29213e;
        this.label = 1;
        Object objK = rVar.k(this);
        return objK == coroutineSingletons ? coroutineSingletons : objK;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super HttpResult<BaseResponse<ArrayList<CountryInfo>>>> continuation) {
        return ((LoginViewModel$getCountryList$1$result$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
