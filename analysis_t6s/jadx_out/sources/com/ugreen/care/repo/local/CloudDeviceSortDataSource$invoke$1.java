package com.ugreen.care.repo.local;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.care.repo.local.CloudDeviceSortDataSource", f = "CloudDeviceSortDataSource.kt", l = {13}, m = "invoke-gIAlu-s")
final class CloudDeviceSortDataSource$invoke$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudDeviceSortDataSource$invoke$1(f fVar, Continuation<? super CloudDeviceSortDataSource$invoke$1> continuation) {
        super(continuation);
        this.this$0 = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0052 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0053  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CloudDeviceSortDataSource$invoke$1 cloudDeviceSortDataSource$invoke$1;
        Object value;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        f fVar = this.this$0;
        fVar.getClass();
        int i3 = this.label;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            cloudDeviceSortDataSource$invoke$1 = this;
        } else {
            cloudDeviceSortDataSource$invoke$1 = new CloudDeviceSortDataSource$invoke$1(fVar, this);
        }
        Object objN = cloudDeviceSortDataSource$invoke$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = cloudDeviceSortDataSource$invoke$1.label;
        if (i10 == 0) {
            kotlin.f.b(objN);
            Zc.d dVar = L.f35055b;
            CloudDeviceSortDataSource$invoke$2 cloudDeviceSortDataSource$invoke$2 = new CloudDeviceSortDataSource$invoke$2(null);
            cloudDeviceSortDataSource$invoke$1.label = 1;
            objN = D.N(dVar, cloudDeviceSortDataSource$invoke$2, cloudDeviceSortDataSource$invoke$1);
            if (objN == coroutineSingletons) {
                value = coroutineSingletons;
            }
            if (value == coroutineSingletons) {
                return value;
            }
            return Result.m707boximpl(value);
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(objN);
        value = ((Result) objN).getValue();
        if (value == coroutineSingletons) {
            return value;
        }
        return Result.m707boximpl(value);
    }
}
