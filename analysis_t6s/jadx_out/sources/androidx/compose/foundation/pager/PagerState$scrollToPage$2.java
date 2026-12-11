package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Q;
import androidx.compose.foundation.lazy.layout.z;
import androidx.compose.runtime.C0674e0;
import androidx.compose.runtime.C0676f0;
import androidx.compose.ui.layout.X;
import androidx.compose.ui.node.B;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/Q;", "Lkotlin/m;", "<anonymous>", "(Landroidx/compose/foundation/gestures/Q;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.foundation.pager.PagerState$scrollToPage$2", f = "PagerState.kt", l = {438}, m = "invokeSuspend")
final class PagerState$scrollToPage$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $page;
    final /* synthetic */ float $pageOffsetFraction;
    int label;
    final /* synthetic */ o this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerState$scrollToPage$2(o oVar, float f10, int i3, Continuation<? super PagerState$scrollToPage$2> continuation) {
        super(2, continuation);
        this.this$0 = oVar;
        this.$pageOffsetFraction = f10;
        this.$page = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new PagerState$scrollToPage$2(this.this$0, this.$pageOffsetFraction, this.$page, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Q q3, Continuation<? super kotlin.m> continuation) {
        return ((PagerState$scrollToPage$2) create(q3, continuation)).invokeSuspend(kotlin.m.f33901a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i3 == 0) {
            kotlin.f.b(obj);
            o oVar = this.this$0;
            this.label = 1;
            Object objA = oVar.w.a(this);
            if (objA != coroutineSingletons) {
                objA = mVar;
            }
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        float f10 = this.$pageOffsetFraction;
        double d10 = f10;
        if (-0.5d > d10 || d10 > 0.5d) {
            throw new IllegalArgumentException(("pageOffsetFraction " + f10 + " is not within the range -0.5 to 0.5").toString());
        }
        int iH = this.this$0.h(this.$page);
        o oVar2 = this.this$0;
        float f11 = this.$pageOffsetFraction;
        Oe.b bVar = oVar2.f9129e;
        ((C0676f0) bVar.c).l(iH);
        ((z) bVar.f3958f).b(iH);
        if (Math.abs(f11) == CropImageView.DEFAULT_ASPECT_RATIO) {
            f11 = 0.0f;
        }
        ((C0674e0) bVar.f3956d).l(f11);
        bVar.f3957e = null;
        X x = (X) oVar2.x.getValue();
        if (x != null) {
            ((B) x).i();
        }
        return mVar;
    }
}
