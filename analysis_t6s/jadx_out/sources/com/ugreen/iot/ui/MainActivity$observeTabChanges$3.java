package com.ugreen.iot.ui;

import com.ugreen.iot.viewModel.MainTab;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ugreen/iot/viewModel/MainTab;", "tab", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/iot/viewModel/MainTab;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.MainActivity$observeTabChanges$3", f = "MainActivity.kt", l = {}, m = "invokeSuspend")
final class MainActivity$observeTabChanges$3 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivity$observeTabChanges$3(MainActivity mainActivity, Continuation<? super MainActivity$observeTabChanges$3> continuation) {
        super(2, continuation);
        this.this$0 = mainActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        MainActivity$observeTabChanges$3 mainActivity$observeTabChanges$3 = new MainActivity$observeTabChanges$3(this.this$0, continuation);
        mainActivity$observeTabChanges$3.L$0 = obj;
        return mainActivity$observeTabChanges$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(MainTab mainTab, Continuation<? super kotlin.m> continuation) {
        return ((MainActivity$observeTabChanges$3) create(mainTab, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        MainTab mainTab = (MainTab) this.L$0;
        MainActivity mainActivity = this.this$0;
        int i3 = MainActivity.f28444t;
        mainActivity.M(mainTab);
        return kotlin.m.f33901a;
    }
}
