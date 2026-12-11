package com.ugreen.net;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.j;
import kotlin.jvm.internal.h;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.net.ApiRequest", f = "ApiRequest.kt", l = {437}, m = "uploadFileToS3WithApiClient")
final class ApiRequest$uploadFileToS3WithApiClient$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiRequest$uploadFileToS3WithApiClient$1(b bVar, Continuation<? super ApiRequest$uploadFileToS3WithApiClient$1> continuation) {
        super(continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ApiRequest$uploadFileToS3WithApiClient$1 apiRequest$uploadFileToS3WithApiClient$1;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        b bVar = this.this$0;
        bVar.getClass();
        int i3 = this.label;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            apiRequest$uploadFileToS3WithApiClient$1 = this;
        } else {
            apiRequest$uploadFileToS3WithApiClient$1 = new ApiRequest$uploadFileToS3WithApiClient$1(bVar, this);
        }
        Object obj2 = apiRequest$uploadFileToS3WithApiClient$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = apiRequest$uploadFileToS3WithApiClient$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj2);
            return Boolean.valueOf(((Response) obj2).isSuccessful());
        }
        kotlin.f.b(obj2);
        h.g(null, "file");
        j.H0(null);
        throw null;
    }
}
