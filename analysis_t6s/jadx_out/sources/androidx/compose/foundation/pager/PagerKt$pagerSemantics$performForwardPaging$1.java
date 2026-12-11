package androidx.compose.foundation.pager;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.runtime.C0676f0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.pager.PagerKt$pagerSemantics$performForwardPaging$1", f = "Pager.kt", l = {920}, m = "invokeSuspend")
final class PagerKt$pagerSemantics$performForwardPaging$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ o $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerKt$pagerSemantics$performForwardPaging$1(o oVar, Continuation<? super PagerKt$pagerSemantics$performForwardPaging$1> continuation) {
        super(2, continuation);
        this.$state = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new PagerKt$pagerSemantics$performForwardPaging$1(this.$state, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return mVar;
        }
        kotlin.f.b(obj);
        o oVar = this.$state;
        this.label = 1;
        float f10 = r.f9148a;
        if (((C0676f0) oVar.f9129e.c).k() + 1 >= oVar.j() || (objF = oVar.f(((C0676f0) oVar.f9129e.c).k() + 1, AbstractC0374b.w(7, null), this)) != coroutineSingletons) {
            objF = mVar;
        }
        return objF == coroutineSingletons ? coroutineSingletons : mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((PagerKt$pagerSemantics$performForwardPaging$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
