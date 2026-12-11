package androidx.compose.foundation.gestures;

import androidx.compose.runtime.Q0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LF/c;", "it", "Lkotlin/m;", "invoke-k-4lQ0M", "(J)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class Draggable2DKt$rememberDraggable2DState$1$1 extends Lambda implements Function1 {
    final /* synthetic */ Q0 $onDeltaState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Draggable2DKt$rememberDraggable2DState$1$1(Q0 q3) {
        super(1);
        this.$onDeltaState = q3;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* synthetic */ Object invoke(Object obj) {
        m80invokek4lQ0M(((F.c) obj).f1553a);
        return kotlin.m.f33901a;
    }

    /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
    public final void m80invokek4lQ0M(long j) {
        ((Function1) this.$onDeltaState.getValue()).invoke(new F.c(j));
    }
}
