package com.ugreen.iot.ui.fragment.deviceSetup;

import android.view.View;
import androidx.recyclerview.widget.AbstractC1004s0;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.ugreen.iot.adapter.W;
import com.ugreen.iot.adapter.Z;
import com.ugreen.iot.base.t;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ugreen/iot/ui/fragment/deviceSetup/n;", "it", "Lkotlin/m;", "<anonymous>", "(Lcom/ugreen/iot/ui/fragment/deviceSetup/n;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.deviceSetup.BottomWifiListDialog$initObserver$1", f = "BottomWifiListDialog.kt", l = {}, m = "invokeSuspend")
final class BottomWifiListDialog$initObserver$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomWifiListDialog$initObserver$1(e eVar, Continuation<? super BottomWifiListDialog$initObserver$1> continuation) {
        super(2, continuation);
        this.this$0 = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        BottomWifiListDialog$initObserver$1 bottomWifiListDialog$initObserver$1 = new BottomWifiListDialog$initObserver$1(this.this$0, continuation);
        bottomWifiListDialog$initObserver$1.L$0 = obj;
        return bottomWifiListDialog$initObserver$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(n nVar, Continuation<? super kotlin.m> continuation) {
        return ((BottomWifiListDialog$initObserver$1) create(nVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        n nVar = (n) this.L$0;
        nVar.getClass();
        List list = nVar.f28726a;
        t.d(e.o(this.this$0).f2068d, false);
        e.o(this.this$0).c.setVisibility(8);
        ArrayList arrayList = new ArrayList();
        if (!list.isEmpty()) {
            arrayList.add(W.f28270a);
            arrayList.addAll(list);
        }
        AbstractC1004s0 layoutManager = e.o(this.this$0).c.getLayoutManager();
        kotlin.jvm.internal.h.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(linearLayoutManager.findFirstVisibleItemPosition());
        int top = viewFindViewByPosition != null ? viewFindViewByPosition.getTop() : 0;
        Z z10 = this.this$0.f28722e;
        if (z10 == null) {
            kotlin.jvm.internal.h.n("wifiListAdapter");
            throw null;
        }
        z10.a(arrayList, null);
        if (top == 0) {
            e.o(this.this$0).c.scrollToPosition(0);
        }
        return kotlin.m.f33901a;
    }
}
