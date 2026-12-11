package com.ugreen.iot.ui;

import com.ugreen.iot.viewModel.MainTab;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lcom/ugreen/iot/viewModel/MainTab;", "tag", "Lkotlin/m;", "<anonymous>", "(Ljava/util/List;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.MainActivity$observeTabChanges$2", f = "MainActivity.kt", l = {}, m = "invokeSuspend")
final class MainActivity$observeTabChanges$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivity$observeTabChanges$2(MainActivity mainActivity, Continuation<? super MainActivity$observeTabChanges$2> continuation) {
        super(2, continuation);
        this.this$0 = mainActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        MainActivity$observeTabChanges$2 mainActivity$observeTabChanges$2 = new MainActivity$observeTabChanges$2(this.this$0, continuation);
        mainActivity$observeTabChanges$2.L$0 = obj;
        return mainActivity$observeTabChanges$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        List list = (List) this.L$0;
        boolean zB = kotlin.jvm.internal.h.b(this.this$0.f28446m, list);
        MainActivity mainActivity = this.this$0;
        mainActivity.f28446m = list;
        if (!zB) {
            MainActivity.B(mainActivity, list);
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(List<? extends MainTab> list, Continuation<? super kotlin.m> continuation) {
        return ((MainActivity$observeTabChanges$2) create(list, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
