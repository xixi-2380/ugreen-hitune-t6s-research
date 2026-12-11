package com.ugreen.net;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.net.ApiRequest", f = "ApiRequest.kt", l = {481}, m = "getPostSignature-gIAlu-s")
final class ApiRequest$getPostSignature$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiRequest$getPostSignature$1(b bVar, Continuation<? super ApiRequest$getPostSignature$1> continuation) {
        super(continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ApiRequest$getPostSignature$1 apiRequest$getPostSignature$1;
        Object objB;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        b bVar = this.this$0;
        bVar.getClass();
        int i3 = this.label;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            apiRequest$getPostSignature$1 = this;
        } else {
            apiRequest$getPostSignature$1 = new ApiRequest$getPostSignature$1(bVar, this);
        }
        Object obj2 = apiRequest$getPostSignature$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = apiRequest$getPostSignature$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            ApiRequest$getPostSignature$2 apiRequest$getPostSignature$2 = new ApiRequest$getPostSignature$2(null, null);
            apiRequest$getPostSignature$1.label = 1;
            objB = a.f29378a.b(apiRequest$getPostSignature$2, apiRequest$getPostSignature$1);
            if (objB == coroutineSingletons) {
                objB = coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj2);
            objB = ((Result) obj2).getValue();
        }
        return objB == coroutineSingletons ? objB : Result.m707boximpl(objB);
    }
}
