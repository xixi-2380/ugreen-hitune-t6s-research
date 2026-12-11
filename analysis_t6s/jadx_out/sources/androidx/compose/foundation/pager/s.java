package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.J;
import androidx.compose.foundation.gestures.a0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class s implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.foundation.gestures.snapping.c f9151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f9152b;

    public s(androidx.compose.foundation.gestures.snapping.c cVar, o oVar) {
        this.f9151a = cVar;
        this.f9152b = oVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.J
    public final Object a(a0 a0Var, float f10, Continuation continuation) throws Throwable {
        PagerWrapperFlingBehavior$performFling$1 pagerWrapperFlingBehavior$performFling$1;
        if (continuation instanceof PagerWrapperFlingBehavior$performFling$1) {
            pagerWrapperFlingBehavior$performFling$1 = (PagerWrapperFlingBehavior$performFling$1) continuation;
            int i3 = pagerWrapperFlingBehavior$performFling$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                pagerWrapperFlingBehavior$performFling$1.label = i3 - Integer.MIN_VALUE;
            } else {
                pagerWrapperFlingBehavior$performFling$1 = new PagerWrapperFlingBehavior$performFling$1(this, continuation);
            }
        } else {
            pagerWrapperFlingBehavior$performFling$1 = new PagerWrapperFlingBehavior$performFling$1(this, continuation);
        }
        Object objD = pagerWrapperFlingBehavior$performFling$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = pagerWrapperFlingBehavior$performFling$1.label;
        if (i10 == 0) {
            kotlin.f.b(objD);
            Function1 function1 = new Function1() { // from class: androidx.compose.foundation.pager.PagerWrapperFlingBehavior$performFling$2$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke(((Number) obj).floatValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(float f11) {
                    this.this$0.f9152b.f9127b.l(f11);
                }
            };
            pagerWrapperFlingBehavior$performFling$1.label = 1;
            objD = this.f9151a.d(a0Var, f10, function1, pagerWrapperFlingBehavior$performFling$1);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objD);
        }
        return new Float(((Number) objD).floatValue());
    }
}
