package com.ugreen.iot.ui.fragment.datamanager;

import F9.I;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.M;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lm9/j;", "it", "Lkotlin/m;", "<anonymous>", "(Lm9/j;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.datamanager.MigrFragment$initObserver$2", f = "MigrFragment.kt", l = {}, m = "invokeSuspend")
final class MigrFragment$initObserver$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ p this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MigrFragment$initObserver$2(p pVar, Continuation<? super MigrFragment$initObserver$2> continuation) {
        super(2, continuation);
        this.this$0 = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        MigrFragment$initObserver$2 migrFragment$initObserver$2 = new MigrFragment$initObserver$2(this.this$0, continuation);
        migrFragment$initObserver$2.L$0 = obj;
        return migrFragment$initObserver$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        p162m9.j jVar = (p162m9.j) this.L$0;
        p015b1.a aVar = this.this$0.f28679b;
        kotlin.jvm.internal.h.d(aVar);
        ConstraintLayout constraintLayout = (ConstraintLayout) ((I) aVar).f1823e.f1358b;
        jVar.getClass();
        boolean z10 = jVar instanceof p162m9.g;
        constraintLayout.setVisibility(!z10 ? 0 : 8);
        p015b1.a aVar2 = this.this$0.f28679b;
        kotlin.jvm.internal.h.d(aVar2);
        ((ConstraintLayout) ((I) aVar2).f1821b.f1361b).setVisibility(z10 ? 0 : 8);
        p015b1.a aVar3 = this.this$0.f28679b;
        kotlin.jvm.internal.h.d(aVar3);
        ((ConstraintLayout) ((I) aVar3).c.f1358b).setVisibility(jVar instanceof p162m9.e ? 0 : 8);
        p015b1.a aVar4 = this.this$0.f28679b;
        kotlin.jvm.internal.h.d(aVar4);
        ((LinearLayout) ((I) aVar4).f1822d.f1384b).setVisibility(jVar instanceof p162m9.d ? 0 : 8);
        if (jVar instanceof p162m9.h) {
            this.this$0.o("迁移成功");
            M activity = this.this$0.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(p162m9.j jVar, Continuation<? super kotlin.m> continuation) {
        return ((MigrFragment$initObserver$2) create(jVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
