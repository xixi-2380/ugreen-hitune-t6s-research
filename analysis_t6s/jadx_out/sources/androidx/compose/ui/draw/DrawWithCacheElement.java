package androidx.compose.ui.draw;

import androidx.compose.ui.node.S;
import androidx.compose.ui.o;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/draw/DrawWithCacheElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/ui/draw/b;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class DrawWithCacheElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f11037a;

    public DrawWithCacheElement(Function1 function1) {
        this.f11037a = function1;
    }

    @Override // androidx.compose.ui.node.S
    public final o a() {
        return new b(new c(), this.f11037a);
    }

    @Override // androidx.compose.ui.node.S
    public final void b(o oVar) {
        b bVar = (b) oVar;
        bVar.f11045p = this.f11037a;
        bVar.M0();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawWithCacheElement) && kotlin.jvm.internal.h.b(this.f11037a, ((DrawWithCacheElement) obj).f11037a);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return this.f11037a.hashCode();
    }

    public final String toString() {
        return "DrawWithCacheElement(onBuildDrawCache=" + this.f11037a + ')';
    }
}
