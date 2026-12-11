package com.ugreen.net;

import com.ugreen.data.PostSignature;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.net.ApiRequest", f = "ApiRequest.kt", l = {571, 576}, m = "uploadLogFileToOSS-0E7RQCE")
final class ApiRequest$uploadLogFileToOSS$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiRequest$uploadLogFileToOSS$1(b bVar, Continuation<? super ApiRequest$uploadLogFileToOSS$1> continuation) {
        super(continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ApiRequest$uploadLogFileToOSS$1 apiRequest$uploadLogFileToOSS$1;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        b bVar = this.this$0;
        bVar.getClass();
        int i3 = this.label;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            apiRequest$uploadLogFileToOSS$1 = this;
        } else {
            apiRequest$uploadLogFileToOSS$1 = new ApiRequest$uploadLogFileToOSS$1(bVar, this);
        }
        Object obj2 = apiRequest$uploadLogFileToOSS$1.result;
        Object objM708constructorimpl = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = apiRequest$uploadLogFileToOSS$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(obj2);
                throw null;
            }
            if (i10 == 1) {
                String str = (String) apiRequest$uploadLogFileToOSS$1.L$1;
                File file = (File) apiRequest$uploadLogFileToOSS$1.L$0;
                kotlin.f.b(obj2);
                Object value = ((Result) obj2).getValue();
                if (Result.m714isFailureimpl(value)) {
                    value = null;
                }
                PostSignature postSignature = (PostSignature) value;
                if (postSignature == null) {
                    objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(new RuntimeException("获取上传签名失败")));
                } else {
                    apiRequest$uploadLogFileToOSS$1.L$0 = null;
                    apiRequest$uploadLogFileToOSS$1.L$1 = null;
                    apiRequest$uploadLogFileToOSS$1.label = 2;
                    Object objI0 = bVar.i0(file, postSignature, str, apiRequest$uploadLogFileToOSS$1);
                    if (objI0 != objM708constructorimpl) {
                        objM708constructorimpl = objI0;
                    }
                }
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj2);
                objM708constructorimpl = ((Result) obj2).getValue();
            }
            return objM708constructorimpl == CoroutineSingletons.COROUTINE_SUSPENDED ? objM708constructorimpl : Result.m707boximpl(objM708constructorimpl);
        } catch (Exception e10) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(e10));
        }
    }
}
