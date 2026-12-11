package androidx.compose.ui.layout;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/LayoutIdElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/ui/layout/r;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class LayoutIdElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f11475a;

    public LayoutIdElement(Object obj) {
        this.f11475a = obj;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        r rVar = new r();
        rVar.f11510n = this.f11475a;
        return rVar;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        ((r) oVar).f11510n = this.f11475a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayoutIdElement) && kotlin.jvm.internal.h.b(this.f11475a, ((LayoutIdElement) obj).f11475a);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return this.f11475a.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.r(new StringBuilder("LayoutIdElement(layoutId="), this.f11475a, ')');
    }
}
