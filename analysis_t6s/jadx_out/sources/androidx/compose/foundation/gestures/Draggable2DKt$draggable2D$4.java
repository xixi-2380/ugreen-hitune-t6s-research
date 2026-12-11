package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class Draggable2DKt$draggable2D$4 extends Lambda implements p051dc.a {
    final /* synthetic */ boolean $startDragImmediately;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Draggable2DKt$draggable2D$4(boolean z10) {
        super(0);
        this.$startDragImmediately = z10;
    }

    @Override // p051dc.a
    public final Boolean invoke() {
        return Boolean.valueOf(this.$startDragImmediately);
    }
}
