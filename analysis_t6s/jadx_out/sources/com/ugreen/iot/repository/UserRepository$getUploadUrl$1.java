package com.ugreen.iot.repository;

import com.ugreen.data.HttpResult;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.iot.repository.UserRepository", f = "UserRepository.kt", l = {240}, m = "getUploadUrl")
final class UserRepository$getUploadUrl$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ r this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserRepository$getUploadUrl$1(r rVar, Continuation<? super UserRepository$getUploadUrl$1> continuation) {
        super(continuation);
        this.this$0 = rVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserRepository$getUploadUrl$1 userRepository$getUploadUrl$1;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        r rVar = this.this$0;
        rVar.getClass();
        int i3 = this.label;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            userRepository$getUploadUrl$1 = this;
        } else {
            userRepository$getUploadUrl$1 = new UserRepository$getUploadUrl$1(rVar, this);
        }
        Object objK = userRepository$getUploadUrl$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = userRepository$getUploadUrl$1.label;
        if (i10 == 0) {
            kotlin.f.b(objK);
            userRepository$getUploadUrl$1.label = 1;
            objK = com.ugreen.net.b.K(userRepository$getUploadUrl$1);
            if (objK == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objK);
        }
        HttpResult httpResult = (HttpResult) objK;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }
}
