package androidx.compose.ui.draw;

import androidx.compose.ui.node.S;
import androidx.compose.ui.o;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/draw/DrawWithContentElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/ui/draw/h;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class DrawWithContentElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f11038a;

    public DrawWithContentElement(Function1 function1) {
        this.f11038a = function1;
    }

    @Override // androidx.compose.ui.node.S
    public final o a() {
        h hVar = new h();
        hVar.f11050n = this.f11038a;
        return hVar;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(o oVar) {
        ((h) oVar).f11050n = this.f11038a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawWithContentElement) && kotlin.jvm.internal.h.b(this.f11038a, ((DrawWithContentElement) obj).f11038a);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return this.f11038a.hashCode();
    }

    public final String toString() {
        return "DrawWithContentElement(onDraw=" + this.f11038a + ')';
    }
}
