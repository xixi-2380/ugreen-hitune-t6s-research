package com.ugreen.iot.repository;

import com.ugreen.data.HttpResult;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, ContinuationImpl continuationImpl) {
        ScanDevRepository$batchProductResources$1 scanDevRepository$batchProductResources$1;
        if (continuationImpl instanceof ScanDevRepository$batchProductResources$1) {
            scanDevRepository$batchProductResources$1 = (ScanDevRepository$batchProductResources$1) continuationImpl;
            int i3 = scanDevRepository$batchProductResources$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                scanDevRepository$batchProductResources$1.label = i3 - Integer.MIN_VALUE;
            } else {
                scanDevRepository$batchProductResources$1 = new ScanDevRepository$batchProductResources$1(this, continuationImpl);
            }
        } else {
            scanDevRepository$batchProductResources$1 = new ScanDevRepository$batchProductResources$1(this, continuationImpl);
        }
        Object objE = scanDevRepository$batchProductResources$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = scanDevRepository$batchProductResources$1.label;
        if (i10 == 0) {
            kotlin.f.b(objE);
            scanDevRepository$batchProductResources$1.label = 1;
            objE = com.ugreen.net.b.e(str, scanDevRepository$batchProductResources$1);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objE);
        }
        HttpResult httpResult = (HttpResult) objE;
        if (httpResult instanceof HttpResult.Success) {
            return new HttpResult.Success(((HttpResult.Success) httpResult).getData());
        }
        if (httpResult instanceof HttpResult.Error) {
            return httpResult;
        }
        throw new NoWhenBranchMatchedException();
    }
}
