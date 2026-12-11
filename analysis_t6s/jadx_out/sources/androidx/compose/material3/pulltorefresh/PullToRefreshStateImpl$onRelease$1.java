package androidx.compose.material3.pulltorefresh;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.runtime.C0674e0;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@Wb.c(c = "androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl", f = "PullToRefresh.kt", l = {364}, m = "onRelease")
final class PullToRefreshStateImpl$onRelease$1 extends ContinuationImpl {
    float F$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PullToRefreshStateImpl$onRelease$1(f fVar, Continuation<? super PullToRefreshStateImpl$onRelease$1> continuation) {
        super(continuation);
        this.this$0 = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PullToRefreshStateImpl$onRelease$1 pullToRefreshStateImpl$onRelease$1;
        float f10;
        this.result = obj;
        int i3 = this.label | Integer.MIN_VALUE;
        this.label = i3;
        final f fVar = this.this$0;
        C0674e0 c0674e0 = fVar.c;
        float f11 = fVar.f10404a;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            pullToRefreshStateImpl$onRelease$1 = this;
        } else {
            pullToRefreshStateImpl$onRelease$1 = new PullToRefreshStateImpl$onRelease$1(fVar, this);
        }
        Object obj2 = pullToRefreshStateImpl$onRelease$1.result;
        Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = pullToRefreshStateImpl$onRelease$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj2);
            if (fVar.a()) {
                return new Float(CropImageView.DEFAULT_ASPECT_RATIO);
            }
            if (fVar.f10405b.k() * 0.5f > f11) {
                fVar.f10406d.setValue(Boolean.TRUE);
                c0674e0.l(f11);
            } else {
                pullToRefreshStateImpl$onRelease$1.L$0 = fVar;
                pullToRefreshStateImpl$onRelease$1.F$0 = CropImageView.DEFAULT_ASPECT_RATIO;
                pullToRefreshStateImpl$onRelease$1.label = 1;
                Object objE = AbstractC0374b.e(c0674e0.k(), CropImageView.DEFAULT_ASPECT_RATIO, null, new Function2() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$animateTo$2
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj4, Object obj5) {
                        invoke(((Number) obj4).floatValue(), ((Number) obj5).floatValue());
                        return m.f33901a;
                    }

                    public final void invoke(float f12, float f13) {
                        fVar.c.l(f12);
                    }
                }, pullToRefreshStateImpl$onRelease$1, 12);
                if (objE != obj3) {
                    objE = m.f33901a;
                }
                if (objE == obj3) {
                    return obj3;
                }
            }
            f10 = 0.0f;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = pullToRefreshStateImpl$onRelease$1.F$0;
            fVar = (f) pullToRefreshStateImpl$onRelease$1.L$0;
            kotlin.f.b(obj2);
        }
        if (fVar.f10405b.k() == CropImageView.DEFAULT_ASPECT_RATIO || f10 < CropImageView.DEFAULT_ASPECT_RATIO) {
            f10 = 0.0f;
        }
        fVar.f10405b.l(CropImageView.DEFAULT_ASPECT_RATIO);
        return new Float(f10);
    }
}
