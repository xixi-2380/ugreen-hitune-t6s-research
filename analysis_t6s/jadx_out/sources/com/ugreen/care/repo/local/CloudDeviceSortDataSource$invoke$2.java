package com.ugreen.care.repo.local;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/Result;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lkotlin/Result;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.care.repo.local.CloudDeviceSortDataSource$invoke$2", f = "CloudDeviceSortDataSource.kt", l = {}, m = "invokeSuspend")
final class CloudDeviceSortDataSource$invoke$2 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;

    public CloudDeviceSortDataSource$invoke$2(Continuation<? super CloudDeviceSortDataSource$invoke$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        CloudDeviceSortDataSource$invoke$2 cloudDeviceSortDataSource$invoke$2 = new CloudDeviceSortDataSource$invoke$2(continuation);
        cloudDeviceSortDataSource$invoke$2.L$0 = obj;
        return cloudDeviceSortDataSource$invoke$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM708constructorimpl;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        try {
            objM708constructorimpl = Result.m708constructorimpl(m.f33901a);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        return Result.m707boximpl(objM708constructorimpl);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super Result<m>> continuation) {
        return ((CloudDeviceSortDataSource$invoke$2) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
