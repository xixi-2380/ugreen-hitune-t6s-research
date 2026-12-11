package androidx.compose.material3;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/material3/ClockDialModifier;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/material3/e0;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ClockDialModifier extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D3 f9834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9835b;

    public ClockDialModifier(D3 d10, boolean z10) {
        this.f9834a = d10;
        this.f9835b = z10;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        return new C0557e0(this.f9834a, this.f9835b);
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        C0557e0 c0557e0 = (C0557e0) oVar;
        c0557e0.f10142p = this.f9834a;
        c0557e0.f10143q = this.f9835b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClockDialModifier)) {
            return false;
        }
        ClockDialModifier clockDialModifier = (ClockDialModifier) obj;
        return kotlin.jvm.internal.h.b(this.f9834a, clockDialModifier.f9834a) && this.f9835b == clockDialModifier.f9835b;
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return Boolean.hashCode(this.f9835b) + (this.f9834a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ClockDialModifier(state=");
        sb2.append(this.f9834a);
        sb2.append(", autoSwitchToMinute=");
        return androidx.appcompat.widget.d1.u(sb2, this.f9835b, ')');
    }
}
