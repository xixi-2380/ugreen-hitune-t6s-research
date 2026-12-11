package com.ugreen.iot.ui.fragment.home;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "deviceList", "", "", "recordCount", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.iot.ui.fragment.home.MineFragment$initObserver$1", f = "MineFragment.kt", l = {}, m = "invokeSuspend")
final class MineFragment$initObserver$1 extends SuspendLambda implements p051dc.o {
    /* synthetic */ Object L$0;
    int label;

    public MineFragment$initObserver$1(Continuation<? super MineFragment$initObserver$1> continuation) {
        super(3, continuation);
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((List<? extends Object>) obj, ((Number) obj2).intValue(), (Continuation<? super Pair<Boolean, Boolean>>) obj3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        return new Pair(Boolean.valueOf(!((List) this.L$0).isEmpty()), Boolean.TRUE);
    }

    public final Object invoke(List<? extends Object> list, int i3, Continuation<? super Pair<Boolean, Boolean>> continuation) {
        MineFragment$initObserver$1 mineFragment$initObserver$1 = new MineFragment$initObserver$1(continuation);
        mineFragment$initObserver$1.L$0 = list;
        return mineFragment$initObserver$1.invokeSuspend(kotlin.m.f33901a);
    }
}
