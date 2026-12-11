package com.ugreen.iot.ui.fragment.datamanager;

import com.ugreen.db.room.base.model.datamanager.DMFile;
import com.ugreen.iot.adapter.C1546j;
import com.ugreen.iot.viewModel.C1630n;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.datamanager.DataManagerFragment$toDetail$1$1$1$1$1", f = "DataManagerFragment.kt", l = {469}, m = "invokeSuspend")
public final class DataManagerFragment$toDetail$1$1$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ DMFile $item;
    final /* synthetic */ int $position;
    int label;
    final /* synthetic */ DataManagerFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataManagerFragment$toDetail$1$1$1$1$1(DataManagerFragment dataManagerFragment, DMFile dMFile, int i3, Continuation<? super DataManagerFragment$toDetail$1$1$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = dataManagerFragment;
        this.$item = dMFile;
        this.$position = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new DataManagerFragment$toDetail$1$1$1$1$1(this.this$0, this.$item, this.$position, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            C1630n c1630nU = this.this$0.u();
            String id2 = this.$item.getFile().getId();
            this.label = 1;
            obj = c1630nU.q(id2, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        DMFile dMFile = (DMFile) obj;
        if (dMFile != null) {
            DataManagerFragment dataManagerFragment = this.this$0;
            int i10 = this.$position;
            C1546j c1546j = dataManagerFragment.f28686i;
            if (c1546j == null) {
                kotlin.jvm.internal.h.n("adapter");
                throw null;
            }
            c1546j.f27552a.set(i10, dMFile);
            c1546j.notifyItemChanged(i10);
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((DataManagerFragment$toDetail$1$1$1$1$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
