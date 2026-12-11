package androidx.compose.foundation;

import androidx.appcompat.widget.d1;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.platform.AbstractC0825p0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/p;", "invoke", "(Landroidx/compose/ui/p;Landroidx/compose/runtime/j;I)Landroidx/compose/ui/p;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ClickableKt$combinedClickable$2 extends Lambda implements p051dc.o {
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ p051dc.a $onClick;
    final /* synthetic */ String $onClickLabel;
    final /* synthetic */ p051dc.a $onDoubleClick;
    final /* synthetic */ p051dc.a $onLongClick;
    final /* synthetic */ String $onLongClickLabel;
    final /* synthetic */ androidx.compose.ui.semantics.h $role;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickableKt$combinedClickable$2(boolean z10, String str, androidx.compose.ui.semantics.h hVar, String str2, p051dc.a aVar, p051dc.a aVar2, p051dc.a aVar3) {
        super(3);
        this.$enabled = z10;
        this.$onClickLabel = str;
        this.$role = hVar;
        this.$onLongClickLabel = str2;
        this.$onLongClick = aVar;
        this.$onDoubleClick = aVar2;
        this.$onClick = aVar3;
    }

    public final androidx.compose.ui.p invoke(androidx.compose.ui.p pVar, InterfaceC0683j interfaceC0683j, int i3) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(1969174843);
        O o3 = (O) c0691n.k(Q.f8367a);
        c0691n.U(-492369756);
        Object objJ = c0691n.J();
        if (objJ == C0681i.f10754a) {
            objJ = d1.g(c0691n);
        }
        c0691n.q(false);
        androidx.compose.foundation.interaction.m mVar = (androidx.compose.foundation.interaction.m) objJ;
        boolean z10 = this.$enabled;
        String str = this.$onClickLabel;
        androidx.compose.ui.semantics.h hVar = this.$role;
        String str2 = this.$onLongClickLabel;
        p051dc.a aVar = this.$onLongClick;
        p051dc.a aVar2 = this.$onDoubleClick;
        p051dc.a aVar3 = this.$onClick;
        Function1 function1 = AbstractC0825p0.f11982a;
        androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
        androidx.compose.ui.p pVarI = AbstractC0446i.i(mVar, Q.a(mVar2, mVar, o3), z10);
        FocusableKt$FocusableInNonTouchModeElement$1 focusableKt$FocusableInNonTouchModeElement$1 = E.f8340a;
        androidx.compose.ui.p pVarA = AbstractC0825p0.a(mVar2, function1, AbstractC0825p0.a(pVarI, new FocusableKt$focusableInNonTouchMode$1(z10, mVar), E.a(mVar, E.f8340a, z10)).f0(new CombinedClickableElement(mVar, hVar, aVar3, aVar, aVar2, str, str2, z10)));
        c0691n.q(false);
        return pVarA;
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((androidx.compose.ui.p) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
    }
}
