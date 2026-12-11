package com.ugreen.fitcloudsdk;

import io.reactivex.rxjava3.internal.operators.observable.C1891z;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.flow.C2068b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 7, 1})
@Wb.c(c = "com.ugreen.fitcloudsdk.FitCloudModule$observerMessage$1", f = "FitCloudModule.kt", l = {128}, m = "invokeSuspend")
final class FitCloudModule$observerMessage$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ j this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FitCloudModule$observerMessage$1(j jVar, Continuation<? super FitCloudModule$observerMessage$1> continuation) {
        super(2, continuation);
        this.this$0 = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new FitCloudModule$observerMessage$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            io.reactivex.rxjava3.subjects.f fVar = this.this$0.f28218a.b().e().f37675a.c;
            p235s8.d dVar = p235s8.d.f37643h;
            fVar.getClass();
            C2068b c2068bB = kotlinx.coroutines.rx3.f.b(new C1891z(fVar, dVar, 0));
            f fVar2 = new f(this.this$0, 0);
            this.label = 1;
            if (c2068bB.c(fVar2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((FitCloudModule$observerMessage$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
