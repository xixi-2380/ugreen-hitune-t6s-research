package com.ugreen.net;

import com.realsil.sdk.dfu.DfuException;
import com.ugreen.data.BaseRequest;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.BaseUserData;
import com.ugreen.data.HttpResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lcom/ugreen/data/HttpResult;", "Lcom/ugreen/data/BaseResponse;", "Lcom/ugreen/data/BaseUserData;", "requestParams", "Lcom/ugreen/data/BaseRequest;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.net.ApiRequest$findPwdSendMailCode$2", f = "ApiRequest.kt", l = {DfuException.ERROR_DFU_PUB_KEYS_CONFLICT}, m = "invokeSuspend")
final class ApiRequest$findPwdSendMailCode$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.ugreen.net.ApiRequest$findPwdSendMailCode$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lretrofit2/Response;", "Lcom/ugreen/data/BaseResponse;", "Lcom/ugreen/data/BaseUserData;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @Wb.c(c = "com.ugreen.net.ApiRequest$findPwdSendMailCode$2$1", f = "ApiRequest.kt", l = {DfuException.ERROR_DFU_PUB_KEYS_CONFLICT}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function1 {
        final /* synthetic */ BaseRequest $baseRequest;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BaseRequest baseRequest, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$baseRequest = baseRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$baseRequest, continuation);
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
            BaseRequest baseRequest = this.$baseRequest;
            this.label = 1;
            Object objT = cVar.T(baseRequest, this);
            return objT == coroutineSingletons ? coroutineSingletons : objT;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Response<BaseResponse<BaseUserData>>> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(m.f33901a);
        }
    }

    public ApiRequest$findPwdSendMailCode$2(Continuation<? super ApiRequest$findPwdSendMailCode$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        ApiRequest$findPwdSendMailCode$2 apiRequest$findPwdSendMailCode$2 = new ApiRequest$findPwdSendMailCode$2(continuation);
        apiRequest$findPwdSendMailCode$2.L$0 = obj;
        return apiRequest$findPwdSendMailCode$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(BaseRequest baseRequest, Continuation<? super HttpResult<BaseResponse<BaseUserData>>> continuation) {
        return ((ApiRequest$findPwdSendMailCode$2) create(baseRequest, continuation)).invokeSuspend(m.f33901a);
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
        BaseRequest baseRequest = (BaseRequest) this.L$0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(new BaseRequest(baseRequest.getData(), baseRequest.getSid()), null);
        this.label = 1;
        Object objC = a.f29378a.c(anonymousClass1, this);
        return objC == coroutineSingletons ? coroutineSingletons : objC;
    }
}
