package com.ugreen.iot.viewModel;

import com.ugreen.data.BaseResponse;
import com.ugreen.data.HttpResult;
import com.ugreen.data.MergeExpiryQueryResult;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)Z"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.HomeViewModel$checkForceMergeAccount$1$needForceMerge$1", f = "HomeViewModel.kt", l = {950}, m = "invokeSuspend")
public final class HomeViewModel$checkForceMergeAccount$1$needForceMerge$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ T this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$checkForceMergeAccount$1$needForceMerge$1(T t3, Continuation<? super HomeViewModel$checkForceMergeAccount$1$needForceMerge$1> continuation) {
        super(2, continuation);
        this.this$0 = t3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new HomeViewModel$checkForceMergeAccount$1$needForceMerge$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MergeExpiryQueryResult mergeExpiryQueryResult;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        boolean z10 = true;
        if (i3 == 0) {
            kotlin.f.b(obj);
            com.ugreen.iot.repository.p pVar = this.this$0.f29163e;
            this.label = 1;
            obj = pVar.e(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        HttpResult httpResult = (HttpResult) obj;
        if (httpResult instanceof HttpResult.Success) {
            HttpResult.Success success = (HttpResult.Success) httpResult;
            if (((BaseResponse) success.getData()).getCode() != 100000 || (mergeExpiryQueryResult = (MergeExpiryQueryResult) ((BaseResponse) success.getData()).getData()) == null || !mergeExpiryQueryResult.needMerge() || !mergeExpiryQueryResult.getForceMerge()) {
            }
            return Boolean.valueOf(z10);
        }
        if (!(httpResult instanceof HttpResult.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        z10 = false;
        return Boolean.valueOf(z10);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super Boolean> continuation) {
        return ((HomeViewModel$checkForceMergeAccount$1$needForceMerge$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
