package androidx.compose.ui;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.node.S;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/ZIndexElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/ui/s;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ZIndexElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f11014a;

    public ZIndexElement(float f10) {
        this.f11014a = f10;
    }

    @Override // androidx.compose.ui.node.S
    public final o a() {
        s sVar = new s();
        sVar.f12085n = this.f11014a;
        return sVar;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(o oVar) {
        ((s) oVar).f12085n = this.f11014a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZIndexElement) && Float.compare(this.f11014a, ((ZIndexElement) obj).f11014a) == 0;
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return Float.hashCode(this.f11014a);
    }

    public final String toString() {
        return d1.q(new StringBuilder("ZIndexElement(zIndex="), this.f11014a, ')');
    }
}
