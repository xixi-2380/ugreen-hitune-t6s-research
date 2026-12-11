package androidx.compose.foundation.selection;

import androidx.compose.foundation.O;
import androidx.compose.foundation.interaction.m;
import androidx.compose.ui.platform.AbstractC0827q0;
import androidx.compose.ui.semantics.h;
import androidx.compose.ui.state.ToggleableState;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.compose.foundation.selection.ToggleableKt$triStateToggleable-O2vRcR0$$inlined$debugInspectorInfo$1, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/q0;", "Lkotlin/m;", "invoke", "(Landroidx/compose/ui/platform/q0;)V", "androidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class ToggleableKt$triStateToggleableO2vRcR0$$inlined$debugInspectorInfo$1 extends Lambda implements Function1 {
    final /* synthetic */ boolean $enabled$inlined;
    final /* synthetic */ O $indication$inlined;
    final /* synthetic */ m $interactionSource$inlined;
    final /* synthetic */ p051dc.a $onClick$inlined;
    final /* synthetic */ h $role$inlined;
    final /* synthetic */ ToggleableState $state$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToggleableKt$triStateToggleableO2vRcR0$$inlined$debugInspectorInfo$1(ToggleableState toggleableState, boolean z10, h hVar, m mVar, O o3, p051dc.a aVar) {
        super(1);
        this.$state$inlined = toggleableState;
        this.$enabled$inlined = z10;
        this.$role$inlined = hVar;
        this.$interactionSource$inlined = mVar;
        this.$indication$inlined = o3;
        this.$onClick$inlined = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* synthetic */ Object invoke(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
        invoke((AbstractC0827q0) null);
        return kotlin.m.f33901a;
    }

    public final void invoke(AbstractC0827q0 abstractC0827q0) {
        throw null;
    }
}
