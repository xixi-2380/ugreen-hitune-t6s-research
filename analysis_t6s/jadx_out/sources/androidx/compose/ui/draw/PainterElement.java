package androidx.compose.ui.draw;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.graphics.AbstractC0738v;
import androidx.compose.ui.layout.InterfaceC0751h;
import androidx.compose.ui.node.E;
import androidx.compose.ui.node.S;
import androidx.compose.ui.o;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/draw/PainterElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/ui/draw/j;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class PainterElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.graphics.painter.b f11039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.ui.e f11040b;
    public final InterfaceC0751h c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f11041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AbstractC0738v f11042e;

    public PainterElement(androidx.compose.ui.graphics.painter.b bVar, androidx.compose.ui.e eVar, InterfaceC0751h interfaceC0751h, float f10, AbstractC0738v abstractC0738v) {
        this.f11039a = bVar;
        this.f11040b = eVar;
        this.c = interfaceC0751h;
        this.f11041d = f10;
        this.f11042e = abstractC0738v;
    }

    @Override // androidx.compose.ui.node.S
    public final o a() {
        j jVar = new j();
        jVar.f11054n = this.f11039a;
        jVar.f11055o = true;
        jVar.f11056p = this.f11040b;
        jVar.f11057q = this.c;
        jVar.f11058r = this.f11041d;
        jVar.f11059s = this.f11042e;
        return jVar;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(o oVar) {
        j jVar = (j) oVar;
        boolean z10 = jVar.f11055o;
        androidx.compose.ui.graphics.painter.b bVar = this.f11039a;
        boolean z11 = (z10 && F.f.a(jVar.f11054n.c(), bVar.c())) ? false : true;
        jVar.f11054n = bVar;
        jVar.f11055o = true;
        jVar.f11056p = this.f11040b;
        jVar.f11057q = this.c;
        jVar.f11058r = this.f11041d;
        jVar.f11059s = this.f11042e;
        if (z11) {
            E.t(jVar);
        }
        E.s(jVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PainterElement)) {
            return false;
        }
        PainterElement painterElement = (PainterElement) obj;
        return kotlin.jvm.internal.h.b(this.f11039a, painterElement.f11039a) && kotlin.jvm.internal.h.b(this.f11040b, painterElement.f11040b) && kotlin.jvm.internal.h.b(this.c, painterElement.c) && Float.compare(this.f11041d, painterElement.f11041d) == 0 && kotlin.jvm.internal.h.b(this.f11042e, painterElement.f11042e);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        int iB = d1.b((this.c.hashCode() + ((this.f11040b.hashCode() + d1.e(this.f11039a.hashCode() * 31, 31, true)) * 31)) * 31, this.f11041d, 31);
        AbstractC0738v abstractC0738v = this.f11042e;
        return iB + (abstractC0738v == null ? 0 : abstractC0738v.hashCode());
    }

    public final String toString() {
        return "PainterElement(painter=" + this.f11039a + ", sizeToIntrinsics=true, alignment=" + this.f11040b + ", contentScale=" + this.c + ", alpha=" + this.f11041d + ", colorFilter=" + this.f11042e + ')';
    }
}
