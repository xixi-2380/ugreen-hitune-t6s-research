package androidx.compose.foundation.gestures;

import androidx.compose.runtime.Q0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "z", "LF/c;", "p", "r", "Lkotlin/m;", "invoke-d-4ec7I", "(FJF)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TransformableStateKt$rememberTransformableState$1$1 extends Lambda implements p051dc.o {
    final /* synthetic */ Q0 $lambdaState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransformableStateKt$rememberTransformableState$1$1(Q0 q3) {
        super(3);
        this.$lambdaState = q3;
    }

    @Override // p051dc.o
    public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m93invoked4ec7I(((Number) obj).floatValue(), ((F.c) obj2).f1553a, ((Number) obj3).floatValue());
        return kotlin.m.f33901a;
    }

    /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
    public final void m93invoked4ec7I(float f10, long j, float f11) {
        ((p051dc.o) this.$lambdaState.getValue()).invoke(Float.valueOf(f10), new F.c(j), Float.valueOf(f11));
    }
}
