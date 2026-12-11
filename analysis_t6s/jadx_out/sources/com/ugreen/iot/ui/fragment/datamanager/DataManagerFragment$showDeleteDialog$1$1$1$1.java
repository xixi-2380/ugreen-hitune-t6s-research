package com.ugreen.iot.ui.fragment.datamanager;

import F9.E;
import android.view.View;
import androidx.constraintlayout.widget.Group;
import com.tencent.mars.xlog.Log;
import com.ugreen.db.room.base.db.DataManagerDB;
import com.ugreen.db.room.base.model.datamanager.DMFile;
import com.ugreen.iot.R;
import com.ugreen.iot.adapter.C1546j;
import com.ugreen.iot.viewModel.C1630n;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment$showDeleteDialog$1$1$1$1", f = "DataManagerFragment.kt", l = {508, 519}, m = "invokeSuspend")
public final class DataManagerFragment$showDeleteDialog$1$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<DMFile> $items;
    final /* synthetic */ List<Integer> $positionList;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DataManagerFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataManagerFragment$showDeleteDialog$1$1$1$1(DataManagerFragment dataManagerFragment, List<DMFile> list, List<Integer> list2, Continuation<? super DataManagerFragment$showDeleteDialog$1$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = dataManagerFragment;
        this.$items = list;
        this.$positionList = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        DataManagerFragment$showDeleteDialog$1$1$1$1 dataManagerFragment$showDeleteDialog$1$1$1$1 = new DataManagerFragment$showDeleteDialog$1$1$1$1(this.this$0, this.$items, this.$positionList, continuation);
        dataManagerFragment$showDeleteDialog$1$1$1$1.L$0 = obj;
        return dataManagerFragment$showDeleteDialog$1$1$1$1;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0102  */
    /* JADX WARN: Code duplicated, block: B:60:0x011a  */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x011a, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM708constructorimpl;
        Object obj2;
        View view;
        DataManagerFragment dataManagerFragment;
        Throwable thM711exceptionOrNullimpl;
        DataManagerFragment dataManagerFragment2;
        List<Integer> list;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        kotlin.m mVar = kotlin.m.f33901a;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                dataManagerFragment2 = this.this$0;
                List<DMFile> list2 = this.$items;
                list = this.$positionList;
                C1630n c1630nU = dataManagerFragment2.u();
                kotlin.jvm.internal.h.f(dataManagerFragment2.requireContext(), "requireContext(...)");
                this.L$0 = dataManagerFragment2;
                this.L$1 = list;
                this.label = 1;
                if (c1630nU.n(list2, this) == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 == 1) {
                list = (List) this.L$1;
                dataManagerFragment2 = (DataManagerFragment) this.L$0;
                kotlin.f.b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                view = (View) this.L$1;
                obj2 = this.L$0;
                kotlin.f.b(obj);
            }
            view.setVisibility(((Collection) obj).isEmpty() ? 8 : 0);
            dataManagerFragment = this.this$0;
            thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(obj2);
            if (thM711exceptionOrNullimpl != null) {
                boolean z10 = com.ugreen.common.l.f27667a;
                Log.i("DataManagerFragment", "deleteFile fail :" + thM711exceptionOrNullimpl.getMessage());
                String string = dataManagerFragment.getString(R.string.error_del_fail, thM711exceptionOrNullimpl.getMessage());
                kotlin.jvm.internal.h.f(string, "getString(...)");
                dataManagerFragment.o(string);
            }
            return mVar;
            for (int size = list.size() - 1; -1 < size; size--) {
                C1546j c1546j = dataManagerFragment2.f28686i;
                if (c1546j == null) {
                    kotlin.jvm.internal.h.n("adapter");
                    throw null;
                }
                int iIntValue = list.get(size).intValue();
                if (iIntValue >= 0 && iIntValue < c1546j.f27552a.size()) {
                    c1546j.f27552a.remove(iIntValue);
                    c1546j.notifyItemRemoved(iIntValue);
                }
            }
            objM708constructorimpl = Result.m708constructorimpl(mVar);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        obj2 = objM708constructorimpl;
        DataManagerFragment dataManagerFragment3 = this.this$0;
        if (Result.m715isSuccessimpl(obj2)) {
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.i("DataManagerFragment", "deleteFile success");
            String string2 = dataManagerFragment3.getString(R.string.delete_success);
            kotlin.jvm.internal.h.f(string2, "getString(...)");
            dataManagerFragment3.o(string2);
            C1546j c1546j2 = dataManagerFragment3.f28686i;
            if (c1546j2 == null) {
                kotlin.jvm.internal.h.n("adapter");
                throw null;
            }
            CopyOnWriteArrayList copyOnWriteArrayList = c1546j2.f27552a;
            if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
                p015b1.a aVar = dataManagerFragment3.f28375h;
                kotlin.jvm.internal.h.d(aVar);
                ((E) aVar).f1798m.setVisibility(0);
            }
            p015b1.a aVar2 = dataManagerFragment3.f28375h;
            kotlin.jvm.internal.h.d(aVar2);
            Group group = ((E) aVar2).f1791d;
            C1630n c1630nU2 = dataManagerFragment3.u();
            this.L$0 = obj2;
            this.L$1 = group;
            this.label = 2;
            DataManagerDB dataManagerDB = c1630nU2.f29249f;
            if (dataManagerDB == null) {
                kotlin.jvm.internal.h.n("db");
                throw null;
            }
            obj = dataManagerDB.dmDao().getAll(this);
            if (obj != coroutineSingletons) {
                view = group;
                view.setVisibility(((Collection) obj).isEmpty() ? 8 : 0);
            }
            return coroutineSingletons;
        }
        dataManagerFragment = this.this$0;
        thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(obj2);
        if (thM711exceptionOrNullimpl != null) {
            boolean z12 = com.ugreen.common.l.f27667a;
            Log.i("DataManagerFragment", "deleteFile fail :" + thM711exceptionOrNullimpl.getMessage());
            String string3 = dataManagerFragment.getString(R.string.error_del_fail, thM711exceptionOrNullimpl.getMessage());
            kotlin.jvm.internal.h.f(string3, "getString(...)");
            dataManagerFragment.o(string3);
        }
        return mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((DataManagerFragment$showDeleteDialog$1$1$1$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
