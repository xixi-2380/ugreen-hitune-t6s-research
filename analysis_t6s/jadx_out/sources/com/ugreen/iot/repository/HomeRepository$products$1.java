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
@Wb.c(c = "com.ugreen.iot.repository.HomeRepository", f = "HomeRepository.kt", l = {32}, m = "products")
final class HomeRepository$products$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ p this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeRepository$products$1(p pVar, Continuation<? super HomeRepository$products$1> continuation) {
        super(continuation);
        this.this$0 = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HomeRepository$products$1 homeRepository$products$1;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        p pVar = this.this$0;
        pVar.getClass();
        int i3 = this.label;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            homeRepository$products$1 = this;
        } else {
            homeRepository$products$1 = new HomeRepository$products$1(pVar, this);
        }
        Object objG = homeRepository$products$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = homeRepository$products$1.label;
        if (i10 == 0) {
            kotlin.f.b(objG);
            homeRepository$products$1.label = 1;
            objG = com.ugreen.net.b.G(homeRepository$products$1);
            if (objG == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objG);
        }
        HttpResult httpResult = (HttpResult) objG;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }
}
