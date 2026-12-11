package com.ugreen.net;

import com.ugreen.care.domain.model.file.FileUploadPreInfo;
import com.ugreen.care.domain.model.file.FileUploadPreInfoRequest;
import com.ugreen.data.BaseResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;
import okhttp3.internal.http.HttpStatusCodesKt;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lretrofit2/Response;", "Lcom/ugreen/data/BaseResponse;", "Lcom/ugreen/care/domain/model/file/FileUploadPreInfo;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.net.ApiRequest$getFileUploadPreInfo$2", f = "ApiRequest.kt", l = {HttpStatusCodesKt.HTTP_FORBIDDEN}, m = "invokeSuspend")
final class ApiRequest$getFileUploadPreInfo$2 extends SuspendLambda implements Function1 {
    final /* synthetic */ FileUploadPreInfoRequest $request;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiRequest$getFileUploadPreInfo$2(FileUploadPreInfoRequest fileUploadPreInfoRequest, Continuation<? super ApiRequest$getFileUploadPreInfo$2> continuation) {
        super(1, continuation);
        this.$request = fileUploadPreInfoRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Continuation<?> continuation) {
        return new ApiRequest$getFileUploadPreInfo$2(this.$request, continuation);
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
        FileUploadPreInfoRequest fileUploadPreInfoRequest = this.$request;
        this.label = 1;
        Object objZ = cVar.Z(fileUploadPreInfoRequest, this);
        return objZ == coroutineSingletons ? coroutineSingletons : objZ;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Response<BaseResponse<FileUploadPreInfo>>> continuation) {
        return ((ApiRequest$getFileUploadPreInfo$2) create(continuation)).invokeSuspend(m.f33901a);
    }
}
