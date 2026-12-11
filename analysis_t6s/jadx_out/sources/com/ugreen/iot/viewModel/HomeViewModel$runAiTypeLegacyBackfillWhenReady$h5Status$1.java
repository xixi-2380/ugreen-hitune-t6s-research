package com.ugreen.iot.viewModel;

import android.os.Build;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lm9/j;", "status", "", "<anonymous>", "(Lm9/j;)Z"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.HomeViewModel$runAiTypeLegacyBackfillWhenReady$h5Status$1", f = "HomeViewModel.kt", l = {}, m = "invokeSuspend")
final class HomeViewModel$runAiTypeLegacyBackfillWhenReady$h5Status$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;

    public HomeViewModel$runAiTypeLegacyBackfillWhenReady$h5Status$1(Continuation<? super HomeViewModel$runAiTypeLegacyBackfillWhenReady$h5Status$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        HomeViewModel$runAiTypeLegacyBackfillWhenReady$h5Status$1 homeViewModel$runAiTypeLegacyBackfillWhenReady$h5Status$1 = new HomeViewModel$runAiTypeLegacyBackfillWhenReady$h5Status$1(continuation);
        homeViewModel$runAiTypeLegacyBackfillWhenReady$h5Status$1.L$0 = obj;
        return homeViewModel$runAiTypeLegacyBackfillWhenReady$h5Status$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        p162m9.j jVar = (p162m9.j) this.L$0;
        jVar.getClass();
        return Boolean.valueOf((jVar instanceof p162m9.h) || (jVar instanceof p162m9.c) || (jVar instanceof p162m9.f) || (Build.VERSION.SDK_INT < 28 && (jVar instanceof p162m9.i)));
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(p162m9.j jVar, Continuation<? super Boolean> continuation) {
        return ((HomeViewModel$runAiTypeLegacyBackfillWhenReady$h5Status$1) create(jVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
