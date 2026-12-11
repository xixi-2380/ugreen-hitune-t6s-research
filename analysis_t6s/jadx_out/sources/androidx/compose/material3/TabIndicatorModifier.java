package androidx.compose.material3;

import androidx.compose.runtime.C0682i0;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/material3/TabIndicatorModifier;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/material3/j3;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class TabIndicatorModifier extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.Q0 f10018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10019b;
    public final boolean c;

    public TabIndicatorModifier(C0682i0 c0682i0, int i3, boolean z10) {
        this.f10018a = c0682i0;
        this.f10019b = i3;
        this.c = z10;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        C0585j3 c0585j3 = new C0585j3();
        c0585j3.f10301n = this.f10018a;
        c0585j3.f10302o = this.f10019b;
        c0585j3.f10303p = this.c;
        return c0585j3;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        C0585j3 c0585j3 = (C0585j3) oVar;
        c0585j3.f10301n = this.f10018a;
        c0585j3.f10302o = this.f10019b;
        c0585j3.f10303p = this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TabIndicatorModifier)) {
            return false;
        }
        TabIndicatorModifier tabIndicatorModifier = (TabIndicatorModifier) obj;
        return kotlin.jvm.internal.h.b(this.f10018a, tabIndicatorModifier.f10018a) && this.f10019b == tabIndicatorModifier.f10019b && this.c == tabIndicatorModifier.c;
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return Boolean.hashCode(this.c) + androidx.compose.foundation.text.o.c(this.f10019b, this.f10018a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TabIndicatorModifier(tabPositionsState=");
        sb2.append(this.f10018a);
        sb2.append(", selectedTabIndex=");
        sb2.append(this.f10019b);
        sb2.append(", followContentSize=");
        return androidx.appcompat.widget.d1.u(sb2, this.c, ')');
    }
}
