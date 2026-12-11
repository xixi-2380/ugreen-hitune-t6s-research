package com.ugreen.iot.ui.dialog;

import com.ugreen.iot.adapter.T;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "", "Lb9/i;", "it", "Lkotlin/m;", "<anonymous>", "(Ljava/util/List;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.dialog.SelectBoxDialog$initObserver$1", f = "SelectBoxDialog.kt", l = {}, m = "invokeSuspend")
final class SelectBoxDialog$initObserver$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ A<Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectBoxDialog$initObserver$1(A<Object> a2, Continuation<? super SelectBoxDialog$initObserver$1> continuation) {
        super(2, continuation);
        this.this$0 = a2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        SelectBoxDialog$initObserver$1 selectBoxDialog$initObserver$1 = new SelectBoxDialog$initObserver$1(this.this$0, continuation);
        selectBoxDialog$initObserver$1.L$0 = obj;
        return selectBoxDialog$initObserver$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        ((T) this.this$0.f28566h.getValue()).a((List) this.L$0, null);
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(List<p022b9.i> list, Continuation<? super kotlin.m> continuation) {
        return ((SelectBoxDialog$initObserver$1) create(list, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
