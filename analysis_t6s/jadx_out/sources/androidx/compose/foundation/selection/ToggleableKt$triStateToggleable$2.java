package androidx.compose.foundation.selection;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.O;
import androidx.compose.foundation.Q;
import androidx.compose.foundation.interaction.m;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.p;
import androidx.compose.ui.semantics.h;
import androidx.compose.ui.state.ToggleableState;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import p051dc.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/p;", "invoke", "(Landroidx/compose/ui/p;Landroidx/compose/runtime/j;I)Landroidx/compose/ui/p;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ToggleableKt$triStateToggleable$2 extends Lambda implements o {
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ p051dc.a $onClick;
    final /* synthetic */ h $role;
    final /* synthetic */ ToggleableState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToggleableKt$triStateToggleable$2(ToggleableState toggleableState, boolean z10, h hVar, p051dc.a aVar) {
        super(3);
        this.$state = toggleableState;
        this.$enabled = z10;
        this.$role = hVar;
        this.$onClick = aVar;
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((p) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
    }

    public final p invoke(p pVar, InterfaceC0683j interfaceC0683j, int i3) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(-1808118329);
        ToggleableState toggleableState = this.$state;
        c0691n.U(-492369756);
        Object objJ = c0691n.J();
        if (objJ == C0681i.f10754a) {
            objJ = d1.g(c0691n);
        }
        c0691n.q(false);
        p pVarD = a.d(toggleableState, this.$enabled, this.$role, (m) objJ, (O) c0691n.k(Q.f8367a), this.$onClick);
        c0691n.q(false);
        return pVarD;
    }
}
