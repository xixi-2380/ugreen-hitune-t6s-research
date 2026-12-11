package com.ugreen.iot.viewModel;

import com.aliyun.alink.dm.api.DMErrorCode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/Result;", "Lc9/a;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lkotlin/Result;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.LoginViewModel$upAudioFile$result$1", f = "LoginViewModel.kt", l = {DMErrorCode.ERROR_API_CLIENT_SEND_FAIL}, m = "invokeSuspend")
final class LoginViewModel$upAudioFile$result$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $path;
    int label;
    final /* synthetic */ C1617f0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginViewModel$upAudioFile$result$1(C1617f0 c1617f0, String str, Continuation<? super LoginViewModel$upAudioFile$result$1> continuation) {
        super(2, continuation);
        this.this$0 = c1617f0;
        this.$path = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new LoginViewModel$upAudioFile$result$1(this.this$0, this.$path, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objC;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            com.ugreen.iot.repository.r rVar = this.this$0.f29213e;
            String str = this.$path;
            this.label = 1;
            objC = rVar.C(str, this);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            objC = ((Result) obj).getValue();
        }
        return Result.m707boximpl(objC);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super Result<c9.a>> continuation) {
        return ((LoginViewModel$upAudioFile$result$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
