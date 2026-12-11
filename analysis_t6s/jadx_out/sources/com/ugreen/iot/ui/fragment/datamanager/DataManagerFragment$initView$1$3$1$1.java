package com.ugreen.iot.ui.fragment.datamanager;

import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.tencent.mars.xlog.Log;
import com.ugreen.iot.adapter.C1546j;
import com.ugreen.iot.viewModel.C1630n;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;
import kotlinx.coroutines.flow.T0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment$initView$1$3$1$1", f = "DataManagerFragment.kt", l = {141}, m = "invokeSuspend")
final class DataManagerFragment$initView$1$3$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SmartRefreshLayout $this_apply;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DataManagerFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataManagerFragment$initView$1$3$1$1(DataManagerFragment dataManagerFragment, SmartRefreshLayout smartRefreshLayout, Continuation<? super DataManagerFragment$initView$1$3$1$1> continuation) {
        super(2, continuation);
        this.this$0 = dataManagerFragment;
        this.$this_apply = smartRefreshLayout;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        DataManagerFragment$initView$1$3$1$1 dataManagerFragment$initView$1$3$1$1 = new DataManagerFragment$initView$1$3$1$1(this.this$0, this.$this_apply, continuation);
        dataManagerFragment$initView$1$3$1$1.L$0 = obj;
        return dataManagerFragment$initView$1$3$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM708constructorimpl;
        DataManagerFragment dataManagerFragment;
        SmartRefreshLayout smartRefreshLayout;
        Object obj2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        kotlin.m mVar = kotlin.m.f33901a;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                dataManagerFragment = this.this$0;
                SmartRefreshLayout smartRefreshLayout2 = this.$this_apply;
                C1630n c1630nU = dataManagerFragment.u();
                this.L$0 = dataManagerFragment;
                this.L$1 = smartRefreshLayout2;
                this.label = 1;
                Object objT = c1630nU.t((List) ((T0) c1630nU.f29254m.getValue()).getValue(), (List) ((T0) c1630nU.f29253l.getValue()).getValue(), this);
                if (objT == coroutineSingletons) {
                    return coroutineSingletons;
                }
                smartRefreshLayout = smartRefreshLayout2;
                obj = objT;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                SmartRefreshLayout smartRefreshLayout3 = (SmartRefreshLayout) this.L$1;
                dataManagerFragment = (DataManagerFragment) this.L$0;
                kotlin.f.b(obj);
                smartRefreshLayout = smartRefreshLayout3;
            }
            List list = (List) obj;
            if (list.isEmpty()) {
                smartRefreshLayout.getClass();
                smartRefreshLayout.i(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - smartRefreshLayout.f25944p1))), 300) << 16, true, true);
                obj2 = smartRefreshLayout;
            } else {
                C1546j c1546j = dataManagerFragment.f28686i;
                if (c1546j == null) {
                    kotlin.jvm.internal.h.n("adapter");
                    throw null;
                }
                if (!list.isEmpty()) {
                    int size = c1546j.f27552a.size();
                    c1546j.f27552a.addAll(list);
                    c1546j.notifyItemRangeInserted(size, list.size());
                }
                obj2 = mVar;
            }
            objM708constructorimpl = Result.m708constructorimpl(obj2);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        SmartRefreshLayout smartRefreshLayout4 = this.$this_apply;
        if (Result.m715isSuccessimpl(objM708constructorimpl)) {
            smartRefreshLayout4.j(true);
        }
        SmartRefreshLayout smartRefreshLayout5 = this.$this_apply;
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.i("DataManagerFragment", "loadMore fail :" + thM711exceptionOrNullimpl.getMessage());
            smartRefreshLayout5.j(false);
        }
        return mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((DataManagerFragment$initView$1$3$1$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
