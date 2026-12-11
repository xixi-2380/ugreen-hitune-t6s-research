package com.ugreen.iot.viewModel;

import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.iot.base.MyApplication;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.HomeViewModel$initMainStartupOnce$1", f = "HomeViewModel.kt", l = {681}, m = "invokeSuspend")
final class HomeViewModel$initMainStartupOnce$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ T this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$initMainStartupOnce$1(T t3, Continuation<? super HomeViewModel$initMainStartupOnce$1> continuation) {
        super(2, continuation);
        this.this$0 = t3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new HomeViewModel$initMainStartupOnce$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.m mVar = kotlin.m.f33901a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return mVar;
        }
        kotlin.f.b(obj);
        T t3 = this.this$0;
        this.label = 1;
        t3.getClass();
        MyApplication myApplication = F0.a.f1568a;
        if (myApplication == null) {
            kotlin.jvm.internal.h.n("app");
            throw null;
        }
        A9.b bVar = myApplication.f28340a;
        if (bVar == null || !bVar.f143d) {
            A9.b bVar2 = new A9.b();
            MyApplication myApplication2 = F0.a.f1568a;
            if (myApplication2 == null) {
                kotlin.jvm.internal.h.n("app");
                throw null;
            }
            bVar2.d(myApplication2);
            if (bVar2.f143d) {
                myApplication.f28340a = bVar2;
            } else {
                boolean z10 = com.ugreen.common.l.f27667a;
                Exception exc = bVar2.f144e;
                AbstractC1141j.z("map location service init failed: ", exc != null ? exc.getMessage() : null, "HomeViewModel");
                myApplication.f28340a = null;
            }
        }
        return mVar == coroutineSingletons ? coroutineSingletons : mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((HomeViewModel$initMainStartupOnce$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
