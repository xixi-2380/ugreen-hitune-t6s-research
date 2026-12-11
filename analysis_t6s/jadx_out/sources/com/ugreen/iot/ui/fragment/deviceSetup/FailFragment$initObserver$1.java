package com.ugreen.iot.ui.fragment.deviceSetup;

import androidx.appcompat.widget.AppCompatImageView;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ugreen/iot/ui/fragment/deviceSetup/g;", "data", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/iot/ui/fragment/deviceSetup/g;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.deviceSetup.FailFragment$initObserver$1", f = "DeviceSetupFailFragment.kt", l = {}, m = "invokeSuspend")
final class FailFragment$initObserver$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FailFragment$initObserver$1(h hVar, Continuation<? super FailFragment$initObserver$1> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        FailFragment$initObserver$1 failFragment$initObserver$1 = new FailFragment$initObserver$1(this.this$0, continuation);
        failFragment$initObserver$1.L$0 = obj;
        return failFragment$initObserver$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(g gVar, Continuation<? super kotlin.m> continuation) {
        return ((FailFragment$initObserver$1) create(gVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        g gVar = (g) this.L$0;
        AppCompatImageView appCompatImageView = h.q(this.this$0).c;
        gVar.getClass();
        coil.g gVarA = coil.a.a(appCompatImageView.getContext());
        coil.request.h hVar = new coil.request.h(appCompatImageView.getContext());
        hVar.c = null;
        hVar.b(appCompatImageView);
        ((coil.i) gVarA).b(hVar.a());
        h.q(this.this$0).f1827e.setText(gVar.f28723a);
        h.q(this.this$0).f1826d.setText(gVar.f28724b);
        h.q(this.this$0).f1826d.setGravity(8388611);
        h.q(this.this$0).f1825b.setText(gVar.c);
        h.q(this.this$0).f1825b.setOnClickListener(new c(gVar, 3));
        return kotlin.m.f33901a;
    }
}
