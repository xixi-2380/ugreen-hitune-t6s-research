package androidx.compose.foundation;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/BorderModifierNodeElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/p;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class BorderModifierNodeElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.ui.graphics.Y f8326b;
    public final androidx.compose.ui.graphics.W c;

    public BorderModifierNodeElement(float f10, androidx.compose.ui.graphics.Y y6, androidx.compose.ui.graphics.W w) {
        this.f8325a = f10;
        this.f8326b = y6;
        this.c = w;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        return new C0490p(this.f8325a, this.f8326b, this.c);
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        C0490p c0490p = (C0490p) oVar;
        float f10 = c0490p.f9078q;
        androidx.compose.ui.draw.b bVar = c0490p.f9081t;
        float f11 = this.f8325a;
        if (!T.e.a(f10, f11)) {
            c0490p.f9078q = f11;
            bVar.M0();
        }
        androidx.compose.ui.graphics.Y y6 = c0490p.f9079r;
        androidx.compose.ui.graphics.Y y10 = this.f8326b;
        if (!kotlin.jvm.internal.h.b(y6, y10)) {
            c0490p.f9079r = y10;
            bVar.M0();
        }
        androidx.compose.ui.graphics.W w = c0490p.f9080s;
        androidx.compose.ui.graphics.W w3 = this.c;
        if (kotlin.jvm.internal.h.b(w, w3)) {
            return;
        }
        c0490p.f9080s = w3;
        bVar.M0();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BorderModifierNodeElement)) {
            return false;
        }
        BorderModifierNodeElement borderModifierNodeElement = (BorderModifierNodeElement) obj;
        return T.e.a(this.f8325a, borderModifierNodeElement.f8325a) && this.f8326b.equals(borderModifierNodeElement.f8326b) && kotlin.jvm.internal.h.b(this.c, borderModifierNodeElement.c);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return this.c.hashCode() + ((this.f8326b.hashCode() + (Float.hashCode(this.f8325a) * 31)) * 31);
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + ((Object) T.e.b(this.f8325a)) + ", brush=" + this.f8326b + ", shape=" + this.c + ')';
    }
}
