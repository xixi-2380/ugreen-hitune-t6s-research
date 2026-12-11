package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/layout/p;", "invoke", "()Landroidx/compose/ui/layout/p;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class IntermediateLayoutModifierNode$onAttach$2 extends Lambda implements p051dc.a {
    final /* synthetic */ androidx.compose.ui.node.B $closestLookaheadRoot;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntermediateLayoutModifierNode$onAttach$2(androidx.compose.ui.node.B b10) {
        super(0);
        this.$closestLookaheadRoot = b10;
    }

    @Override // p051dc.a
    public final InterfaceC0759p invoke() {
        androidx.compose.ui.node.B bP = this.$closestLookaheadRoot.p();
        kotlin.jvm.internal.h.d(bP);
        androidx.compose.ui.node.r rVar = (androidx.compose.ui.node.r) bP.f11577z.c;
        rVar.getClass();
        return rVar;
    }
}
