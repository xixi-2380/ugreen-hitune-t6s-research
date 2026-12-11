package com.ugreen.net;

import com.ugreen.data.BaseResponse;
import com.ugreen.data.CountryInfo;
import java.util.ArrayList;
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
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00050\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lretrofit2/Response;", "Lcom/ugreen/data/BaseResponse;", "Ljava/util/ArrayList;", "Lcom/ugreen/data/CountryInfo;", "Lkotlin/collections/ArrayList;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.net.ApiRequest$getCountryList$2", f = "ApiRequest.kt", l = {99}, m = "invokeSuspend")
final class ApiRequest$getCountryList$2 extends SuspendLambda implements Function1 {
    int label;

    public ApiRequest$getCountryList$2(Continuation<? super ApiRequest$getCountryList$2> continuation) {
        super(1, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Continuation<?> continuation) {
        return new ApiRequest$getCountryList$2(continuation);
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
        this.label = 1;
        Object objE = cVar.E(this);
        return objE == coroutineSingletons ? coroutineSingletons : objE;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Response<BaseResponse<ArrayList<CountryInfo>>>> continuation) {
        return ((ApiRequest$getCountryList$2) create(continuation)).invokeSuspend(m.f33901a);
    }
}
