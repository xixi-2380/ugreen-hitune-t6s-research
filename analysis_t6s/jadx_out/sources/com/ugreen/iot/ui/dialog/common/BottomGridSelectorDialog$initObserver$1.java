package com.ugreen.iot.ui.dialog.common;

import Wb.c;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00018\u0000H\n"}, d2 = {"T", "selectedItem", "Lkotlin/m;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
@c(c = "com.ugreen.iot.ui.dialog.common.BottomGridSelectorDialog$initObserver$1", f = "BottomGridSelectorDialog.kt", l = {}, m = "invokeSuspend")
final class BottomGridSelectorDialog$initObserver$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    public BottomGridSelectorDialog$initObserver$1(a aVar, Continuation<? super BottomGridSelectorDialog$initObserver$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        BottomGridSelectorDialog$initObserver$1 bottomGridSelectorDialog$initObserver$1 = new BottomGridSelectorDialog$initObserver$1(null, continuation);
        bottomGridSelectorDialog$initObserver$1.L$0 = obj;
        return bottomGridSelectorDialog$initObserver$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f.b(obj);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Continuation<? super m> continuation) {
        return ((BottomGridSelectorDialog$initObserver$1) create(obj, continuation)).invokeSuspend(m.f33901a);
    }
}
