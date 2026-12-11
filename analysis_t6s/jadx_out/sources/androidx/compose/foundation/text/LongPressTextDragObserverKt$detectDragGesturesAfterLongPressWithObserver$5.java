package androidx.compose.foundation.text;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/ui/input/pointer/o;", "<anonymous parameter 0>", "LF/c;", "offset", "Lkotlin/m;", "invoke-Uv8p0NA", "(Landroidx/compose/ui/input/pointer/o;J)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LongPressTextDragObserverKt$detectDragGesturesAfterLongPressWithObserver$5 extends Lambda implements Function2 {
    final /* synthetic */ z $observer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongPressTextDragObserverKt$detectDragGesturesAfterLongPressWithObserver$5(z zVar) {
        super(2);
        this.$observer = zVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* synthetic */ Object invoke(Object obj, Object obj2) {
        m124invokeUv8p0NA((androidx.compose.ui.input.pointer.o) obj, ((F.c) obj2).f1553a);
        return kotlin.m.f33901a;
    }

    /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
    public final void m124invokeUv8p0NA(androidx.compose.ui.input.pointer.o oVar, long j) {
        this.$observer.d(j);
    }
}
