package com.ugreen.iot.viewModel;

import androidx.p011lifecycle.AbstractC0960s;
import java.util.ArrayList;
import java.util.Timer;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.HomeViewModel$getConnectedDev$1", f = "HomeViewModel.kt", l = {537}, m = "invokeSuspend")
final class HomeViewModel$getConnectedDev$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ androidx.fragment.app.M $activity;
    int label;
    final /* synthetic */ T this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$getConnectedDev$1(androidx.fragment.app.M m2, T t3, Continuation<? super HomeViewModel$getConnectedDev$1> continuation) {
        super(2, continuation);
        this.$activity = m2;
        this.this$0 = t3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(T t3, ArrayList arrayList) {
        kotlin.jvm.internal.h.d(arrayList);
        t3.H(arrayList);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new HomeViewModel$getConnectedDev$1(this.$activity, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        boolean z10 = false;
        if (i3 == 0) {
            kotlin.f.b(obj);
            androidx.fragment.app.M m2 = this.$activity;
            com.ugreen.commonui.utils.g[] gVarArr = {com.ugreen.commonui.utils.a.f27743f, com.ugreen.commonui.utils.c.f27745f};
            this.label = 1;
            obj = com.ugreen.commonui.utils.k.c(m2, gVarArr, false, this, 12);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        com.ugreen.commonui.utils.j jVar = (com.ugreen.commonui.utils.j) obj;
        jVar.getClass();
        if (jVar instanceof com.ugreen.commonui.utils.i) {
            J5.e eVar = J5.d.f2913a;
            AbstractC0960s lifecycle = this.$activity.getLifecycle();
            P p3 = new P(this.this$0);
            Long l3 = new Long(10L);
            eVar.getClass();
            Long lValueOf = Long.valueOf(System.currentTimeMillis() / 1000);
            eVar.d();
            com.ugreen.unisdk.h6magic.jl.operate.c cVar = new com.ugreen.unisdk.h6magic.jl.operate.c(24, z10);
            eVar.f2921h = cVar;
            cVar.f29911d = new D1.e(eVar, p3, lValueOf, l3);
            cVar.f29910b = new Timer();
            com.ugreen.common.f fVar = new com.ugreen.common.f(cVar);
            cVar.c = fVar;
            Timer timer = (Timer) cVar.f29910b;
            if (timer != null) {
                timer.schedule(fVar, 1000L, 1000L);
            }
            lifecycle.a(new J5.b(eVar, lifecycle));
        } else {
            this.this$0.H(new ArrayList());
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((HomeViewModel$getConnectedDev$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
