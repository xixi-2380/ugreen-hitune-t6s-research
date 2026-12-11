package com.ugreen.rnmodule.ear.ai.isolate;

import com.aliyun.alink.h2.api.Profile;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.rnmodule.ear.ai.isolate.FacadeBackedIsolateAiProvider", f = "FacadeBackedIsolateAiProvider.kt", l = {HttpStatusCodesKt.HTTP_FAILED_DEPENDENCY, HttpStatusCodesKt.HTTP_REQUEST_HEADER_FIELDS_TOO_LARGE, Profile.DEFAULT_PORT}, m = "authenticate-IoAF18A")
final class FacadeBackedIsolateAiProvider$authenticate$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacadeBackedIsolateAiProvider$authenticate$1(c cVar, Continuation<? super FacadeBackedIsolateAiProvider$authenticate$1> continuation) {
        super(continuation);
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objH = this.this$0.h(this);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Result.m707boximpl(objH);
    }
}
