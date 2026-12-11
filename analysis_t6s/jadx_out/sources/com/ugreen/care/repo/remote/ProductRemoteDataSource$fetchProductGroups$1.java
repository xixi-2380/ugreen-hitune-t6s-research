package com.ugreen.care.repo.remote;

import Wb.c;
import com.ugreen.net.b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@c(c = "com.ugreen.care.repo.remote.ProductRemoteDataSource", f = "ProductRemoteDataSource.kt", l = {8}, m = "fetchProductGroups-IoAF18A")
final class ProductRemoteDataSource$fetchProductGroups$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductRemoteDataSource$fetchProductGroups$1(a aVar, Continuation<? super ProductRemoteDataSource$fetchProductGroups$1> continuation) {
        super(continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProductRemoteDataSource$fetchProductGroups$1 productRemoteDataSource$fetchProductGroups$1;
        Object objD;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        a aVar = this.this$0;
        aVar.getClass();
        int i3 = this.label;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            productRemoteDataSource$fetchProductGroups$1 = this;
        } else {
            productRemoteDataSource$fetchProductGroups$1 = new ProductRemoteDataSource$fetchProductGroups$1(aVar, this);
        }
        Object obj2 = productRemoteDataSource$fetchProductGroups$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = productRemoteDataSource$fetchProductGroups$1.label;
        if (i10 == 0) {
            f.b(obj2);
            productRemoteDataSource$fetchProductGroups$1.label = 1;
            objD = b.f29384a.D(productRemoteDataSource$fetchProductGroups$1);
            if (objD == coroutineSingletons) {
                objD = coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj2);
            objD = ((Result) obj2).getValue();
        }
        return objD == coroutineSingletons ? objD : Result.m707boximpl(objD);
    }
}
