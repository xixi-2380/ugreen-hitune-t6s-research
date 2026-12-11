package com.ugreen.iot.viewModel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "isRefreshing"}, k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.iot.viewModel.ScanDevViewModel$ensureProductRepositoryReady$2", f = "ScanDevViewModel.kt", l = {}, m = "invokeSuspend")
final class ScanDevViewModel$ensureProductRepositoryReady$2 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;

    public ScanDevViewModel$ensureProductRepositoryReady$2(Continuation<? super ScanDevViewModel$ensureProductRepositoryReady$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        ScanDevViewModel$ensureProductRepositoryReady$2 scanDevViewModel$ensureProductRepositoryReady$2 = new ScanDevViewModel$ensureProductRepositoryReady$2(continuation);
        scanDevViewModel$ensureProductRepositoryReady$2.Z$0 = ((Boolean) obj).booleanValue();
        return scanDevViewModel$ensureProductRepositoryReady$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Boolean>) obj2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        return Boolean.valueOf(!this.Z$0);
    }

    public final Object invoke(boolean z10, Continuation<? super Boolean> continuation) {
        return ((ScanDevViewModel$ensureProductRepositoryReady$2) create(Boolean.valueOf(z10), continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
