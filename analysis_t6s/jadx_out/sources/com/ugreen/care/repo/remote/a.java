package com.ugreen.care.repo.remote;

import com.ugreen.net.b;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) {
        ProductRemoteDataSource$fetchNewProductGroups$1 productRemoteDataSource$fetchNewProductGroups$1;
        if (continuationImpl instanceof ProductRemoteDataSource$fetchNewProductGroups$1) {
            productRemoteDataSource$fetchNewProductGroups$1 = (ProductRemoteDataSource$fetchNewProductGroups$1) continuationImpl;
            int i3 = productRemoteDataSource$fetchNewProductGroups$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                productRemoteDataSource$fetchNewProductGroups$1.label = i3 - Integer.MIN_VALUE;
            } else {
                productRemoteDataSource$fetchNewProductGroups$1 = new ProductRemoteDataSource$fetchNewProductGroups$1(this, continuationImpl);
            }
        } else {
            productRemoteDataSource$fetchNewProductGroups$1 = new ProductRemoteDataSource$fetchNewProductGroups$1(this, continuationImpl);
        }
        Object obj = productRemoteDataSource$fetchNewProductGroups$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = productRemoteDataSource$fetchNewProductGroups$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return ((Result) obj).getValue();
        }
        f.b(obj);
        productRemoteDataSource$fetchNewProductGroups$1.label = 1;
        Object objA = b.f29384a.A(productRemoteDataSource$fetchNewProductGroups$1);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}
