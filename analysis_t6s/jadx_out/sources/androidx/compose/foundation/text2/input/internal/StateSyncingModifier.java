package androidx.compose.foundation.text2.input.internal;

import androidx.compose.ui.node.S;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/StateSyncingModifier;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/text2/input/internal/m;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class StateSyncingModifier extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.foundation.text2.input.o f9561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.ui.text.input.w f9562b;
    public final Function1 c;

    public StateSyncingModifier(androidx.compose.foundation.text2.input.o oVar, androidx.compose.ui.text.input.w wVar, Function1 function1) {
        this.f9561a = oVar;
        this.f9562b = wVar;
        this.c = function1;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        return new m(this.f9561a, this.c);
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        m mVar = (m) oVar;
        mVar.f9609o = this.c;
        boolean z10 = mVar.f9610p;
        androidx.compose.ui.text.input.w wVar = this.f9562b;
        if (z10) {
            mVar.f9611q = wVar;
        } else {
            mVar.O0(wVar);
        }
    }

    public final boolean equals(Object obj) {
        return false;
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return this.f9561a.hashCode();
    }
}
