package com.ugreen.iot.viewModel;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.C2058c;
import kotlinx.coroutines.C2060d;
import kotlinx.coroutines.C2062e;
import kotlinx.coroutines.C2064f;
import kotlinx.coroutines.C2122k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/B;", "", "Lkotlin/Result;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.BaseViewModel$runTasks$2$1", f = "BaseViewModel.kt", l = {49}, m = "invokeSuspend")
final class BaseViewModel$runTasks$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<Function1> $tasks;
    final /* synthetic */ C1620h $this_runCatching;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseViewModel$runTasks$2$1(List<? extends Function1> list, C1620h c1620h, Continuation<? super BaseViewModel$runTasks$2$1> continuation) {
        super(2, continuation);
        this.$tasks = list;
        this.$this_runCatching = c1620h;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        BaseViewModel$runTasks$2$1 baseViewModel$runTasks$2$1 = new BaseViewModel$runTasks$2$1(this.$tasks, this.$this_runCatching, continuation);
        baseViewModel$runTasks$2$1.L$0 = obj;
        return baseViewModel$runTasks$2$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objQ;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return obj;
        }
        kotlin.f.b(obj);
        kotlinx.coroutines.B b10 = (kotlinx.coroutines.B) this.L$0;
        List<Function1> list = this.$tasks;
        C1620h c1620h = this.$this_runCatching;
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(kotlinx.coroutines.D.f(b10, null, new BaseViewModel$runTasks$2$1$1$1((Function1) it.next(), c1620h, null), 3));
        }
        this.label = 1;
        if (arrayList.isEmpty()) {
            objQ = EmptyList.INSTANCE;
        } else {
            kotlinx.coroutines.G[] gArr = (kotlinx.coroutines.G[]) arrayList.toArray(new kotlinx.coroutines.G[0]);
            C2062e c2062e = new C2062e(gArr);
            C2122k c2122k = new C2122k(1, J.c.J(this));
            c2122k.r();
            int length = gArr.length;
            C2058c[] c2058cArr = new C2058c[length];
            for (int i10 = 0; i10 < length; i10++) {
                C2064f c2064f = gArr[i10];
                c2064f.start();
                C2058c c2058c = new C2058c(c2062e, c2122k);
                c2058c.f35080f = kotlinx.coroutines.D.v(c2064f, c2058c, 3);
                c2058cArr[i10] = c2058c;
            }
            C2060d c2060d = new C2060d(c2058cArr);
            for (int i11 = 0; i11 < length; i11++) {
                C2058c c2058c2 = c2058cArr[i11];
                c2058c2.getClass();
                C2058c.f35078h.set(c2058c2, c2060d);
            }
            if (C2122k.f35321g.get(c2122k) instanceof kotlinx.coroutines.v0) {
                c2122k.v(c2060d);
            } else {
                c2060d.b();
            }
            objQ = c2122k.q();
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        }
        return objQ == coroutineSingletons ? coroutineSingletons : objQ;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super List<? extends Result<? extends Object>>> continuation) {
        return ((BaseViewModel$runTasks$2$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
