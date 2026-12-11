package com.ugreen.net;

import com.ugreen.common.aiutils.SummaryResultInfo;
import com.ugreen.data.BaseResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lretrofit2/Response;", "Lcom/ugreen/data/BaseResponse;", "Lcom/ugreen/common/aiutils/SummaryResultInfo;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.net.ApiRequest$getSummaryMinutesResult$2", f = "ApiRequest.kt", l = {212}, m = "invokeSuspend")
final class ApiRequest$getSummaryMinutesResult$2 extends SuspendLambda implements Function1 {
    final /* synthetic */ String $recordId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiRequest$getSummaryMinutesResult$2(String str, Continuation<? super ApiRequest$getSummaryMinutesResult$2> continuation) {
        super(1, continuation);
        this.$recordId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Continuation<?> continuation) {
        return new ApiRequest$getSummaryMinutesResult$2(this.$recordId, continuation);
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
        c cVar = a.f29379b;
        if (cVar == null) {
            h.n("apiService");
            throw null;
        }
        String str = this.$recordId;
        this.label = 1;
        Object objH = cVar.H(str, this);
        return objH == coroutineSingletons ? coroutineSingletons : objH;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Response<BaseResponse<SummaryResultInfo>>> continuation) {
        return ((ApiRequest$getSummaryMinutesResult$2) create(continuation)).invokeSuspend(m.f33901a);
    }
}
