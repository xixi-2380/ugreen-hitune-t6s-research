package com.ugreen.iot.ui.fragment.home;

import com.ugreen.iot.data.ItemData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Pair;", "", "it", "Lkotlin/m;", "<anonymous>", "(Lkotlin/Pair;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.fragment.home.MineFragment$initObserver$2", f = "MineFragment.kt", l = {}, m = "invokeSuspend")
final class MineFragment$initObserver$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ r this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MineFragment$initObserver$2(r rVar, Continuation<? super MineFragment$initObserver$2> continuation) {
        super(2, continuation);
        this.this$0 = rVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        MineFragment$initObserver$2 mineFragment$initObserver$2 = new MineFragment$initObserver$2(this.this$0, continuation);
        mineFragment$initObserver$2.L$0 = obj;
        return mineFragment$initObserver$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<ItemData> list;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        Pair pair = (Pair) this.L$0;
        this.this$0.f28781l.getItemList().clear();
        if (((Boolean) pair.getSecond()).booleanValue()) {
            List<ItemData> itemList = this.this$0.f28781l.getItemList();
            list = itemList.contains((ItemData) this.this$0.f28782m.getValue()) ? null : itemList;
            if (list != null) {
                list.add((ItemData) this.this$0.f28782m.getValue());
            }
        } else {
            List<ItemData> itemList2 = this.this$0.f28781l.getItemList();
            list = itemList2.contains((ItemData) this.this$0.f28782m.getValue()) ? itemList2 : null;
            if (list != null) {
                list.remove((ItemData) this.this$0.f28782m.getValue());
            }
        }
        this.this$0.r();
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Pair<Boolean, Boolean> pair, Continuation<? super kotlin.m> continuation) {
        return ((MineFragment$initObserver$2) create(pair, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
