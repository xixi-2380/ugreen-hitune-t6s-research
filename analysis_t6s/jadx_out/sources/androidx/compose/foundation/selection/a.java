package androidx.compose.foundation.selection;

import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.foundation.O;
import androidx.compose.foundation.interaction.m;
import androidx.compose.ui.p;
import androidx.compose.ui.platform.AbstractC0825p0;
import androidx.compose.ui.semantics.h;
import androidx.compose.ui.semantics.k;
import androidx.compose.ui.semantics.n;
import androidx.compose.ui.semantics.r;
import androidx.compose.ui.semantics.t;
import androidx.compose.ui.semantics.u;
import androidx.compose.ui.semantics.v;
import androidx.compose.ui.state.ToggleableState;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final p a(p pVar, final boolean z10, m mVar, O o3, boolean z11, h hVar, p051dc.a aVar) {
        return AbstractC0825p0.a(pVar, AbstractC0825p0.f11982a, n.b(AbstractC0446i.e(androidx.compose.ui.m.f11532a, mVar, o3, z11, hVar, aVar, 8), false, new Function1() { // from class: androidx.compose.foundation.selection.SelectableKt$selectable$4$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((v) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(v vVar) {
                t.q(vVar, z10);
            }
        }));
    }

    public static final p b(p pVar) {
        return n.b(pVar, false, new Function1() { // from class: androidx.compose.foundation.selection.SelectableGroupKt$selectableGroup$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((v) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(v vVar) {
                y[] yVarArr = t.f12164a;
                ((k) vVar).d(r.f12145e, kotlin.m.f33901a);
            }
        });
    }

    public static final p c(p pVar, final boolean z10, m mVar, O o3, boolean z11, h hVar, final Function1 function1) {
        return AbstractC0825p0.a(pVar, AbstractC0825p0.f11982a, d(z10 ? ToggleableState.On : ToggleableState.Off, z11, hVar, mVar, o3, new p051dc.a() { // from class: androidx.compose.foundation.selection.ToggleableKt$toggleable$4$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m113invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m113invoke() {
                function1.invoke(Boolean.valueOf(!z10));
            }
        }));
    }

    public static final p d(final ToggleableState toggleableState, boolean z10, h hVar, m mVar, O o3, p051dc.a aVar) {
        Function1 function1 = AbstractC0825p0.f11982a;
        androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
        return AbstractC0825p0.a(mVar2, function1, n.b(AbstractC0446i.e(mVar2, mVar, o3, z10, hVar, aVar, 8), false, new Function1() { // from class: androidx.compose.foundation.selection.ToggleableKt$triStateToggleable$4$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((v) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(v vVar) {
                ToggleableState toggleableState2 = toggleableState;
                y[] yVarArr = t.f12164a;
                u uVar = r.f12138B;
                y yVar = t.f12164a[20];
                uVar.a(vVar, toggleableState2);
            }
        }));
    }
}
