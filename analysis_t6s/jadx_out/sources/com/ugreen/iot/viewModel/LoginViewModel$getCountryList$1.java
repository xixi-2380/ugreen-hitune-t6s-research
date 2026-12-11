package com.ugreen.iot.viewModel;

import com.quick.qt.analytics.pro.ak;
import com.tencent.mars.xlog.Log;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.HttpResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.LoginViewModel$getCountryList$1", f = "LoginViewModel.kt", l = {174}, m = "invokeSuspend")
final class LoginViewModel$getCountryList$1 extends SuspendLambda implements Function2 {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ C1617f0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginViewModel$getCountryList$1(C1617f0 c1617f0, Continuation<? super LoginViewModel$getCountryList$1> continuation) {
        super(2, continuation);
        this.this$0 = c1617f0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new LoginViewModel$getCountryList$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String strM;
        String str;
        BaseResponse baseResponse;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i3 == 0) {
            kotlin.f.b(obj);
            strM = p078fc.b.m(this.this$0.f29237d.j(ak.f23976a, ""));
            String strM2 = p078fc.b.m(com.ugreen.net.a.c);
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.d("AccountEnvTrace", "source=LoginViewModel.getCountryList.start, requestEnv=" + strM + ", apiUrl=" + strM2);
            if (strM.length() > 0 && strM2.length() > 0 && !strM.equals(strM2)) {
                Log.d("AccountEnvTrace", "source=LoginViewModel.getCountryList.skip, reason=apiUrlMismatch, requestEnv=" + strM + ", apiUrl=" + strM2);
                return mVar;
            }
            Zc.d dVar = kotlinx.coroutines.L.f35055b;
            LoginViewModel$getCountryList$1$result$1 loginViewModel$getCountryList$1$result$1 = new LoginViewModel$getCountryList$1$result$1(this.this$0, null);
            this.L$0 = strM;
            this.L$1 = strM2;
            this.label = 1;
            Object objN = kotlinx.coroutines.D.N(dVar, loginViewModel$getCountryList$1$result$1, this);
            if (objN == coroutineSingletons) {
                return coroutineSingletons;
            }
            str = strM2;
            obj = objN;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.L$1;
            strM = (String) this.L$0;
            kotlin.f.b(obj);
        }
        HttpResult httpResult = (HttpResult) obj;
        String strM3 = p078fc.b.m(this.this$0.f29237d.j(ak.f23976a, ""));
        String strM4 = p078fc.b.m(com.ugreen.net.a.c);
        if (kotlin.jvm.internal.h.b(strM, strM3) && kotlin.jvm.internal.h.b(str, strM4)) {
            if ((httpResult instanceof HttpResult.Success) && (baseResponse = (BaseResponse) ((HttpResult.Success) httpResult).getData()) != null && baseResponse.getCode() == 100000) {
                this.this$0.f29209D.i(baseResponse.getData());
            }
            return mVar;
        }
        boolean z11 = com.ugreen.common.l.f27667a;
        StringBuilder sbO = androidx.media3.common.d.o("source=LoginViewModel.getCountryList.discard, reason=envChanged, requestEnv=", strM, ", currentEnv=", strM3, ", requestApiUrl=");
        sbO.append(str);
        sbO.append(", currentApiUrl=");
        sbO.append(strM4);
        Log.d("AccountEnvTrace", sbO.toString());
        return mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((LoginViewModel$getCountryList$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
