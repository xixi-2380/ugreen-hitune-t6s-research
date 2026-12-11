package com.ugreen.iot.ui.dialog;

import F9.e0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "title", "Lkotlin/m;", "<anonymous>", "(Ljava/lang/String;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.dialog.BaseBottomTitleCloseDialog$initObserver$1", f = "BaseBottomTitleCloseDialog.xml.kt", l = {}, m = "invokeSuspend")
final class BaseBottomTitleCloseDialog$initObserver$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AbstractC1579e<p015b1.a> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseBottomTitleCloseDialog$initObserver$1(AbstractC1579e<p015b1.a> abstractC1579e, Continuation<? super BaseBottomTitleCloseDialog$initObserver$1> continuation) {
        super(2, continuation);
        this.this$0 = abstractC1579e;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        BaseBottomTitleCloseDialog$initObserver$1 baseBottomTitleCloseDialog$initObserver$1 = new BaseBottomTitleCloseDialog$initObserver$1(this.this$0, continuation);
        baseBottomTitleCloseDialog$initObserver$1.L$0 = obj;
        return baseBottomTitleCloseDialog$initObserver$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        String str = (String) this.L$0;
        if (str != null) {
            AbstractC1579e<p015b1.a> abstractC1579e = this.this$0;
            p015b1.a aVar = abstractC1579e.f28583b;
            kotlin.jvm.internal.h.d(aVar);
            ((e0) aVar).f1902d.setText(str);
            p015b1.a aVar2 = abstractC1579e.f28583b;
            kotlin.jvm.internal.h.d(aVar2);
            ((e0) aVar2).f1902d.setVisibility(0);
        } else {
            p015b1.a aVar3 = this.this$0.f28583b;
            kotlin.jvm.internal.h.d(aVar3);
            ((e0) aVar3).f1902d.setVisibility(8);
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super kotlin.m> continuation) {
        return ((BaseBottomTitleCloseDialog$initObserver$1) create(str, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
