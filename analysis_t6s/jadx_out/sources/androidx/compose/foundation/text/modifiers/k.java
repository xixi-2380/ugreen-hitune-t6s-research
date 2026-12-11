package androidx.compose.foundation.text.modifiers;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.f f9328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.compose.ui.text.f f9329b;
    public boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f9330d = null;

    public k(androidx.compose.ui.text.f fVar, androidx.compose.ui.text.f fVar2) {
        this.f9328a = fVar;
        this.f9329b = fVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.h.b(this.f9328a, kVar.f9328a) && kotlin.jvm.internal.h.b(this.f9329b, kVar.f9329b) && this.c == kVar.c && kotlin.jvm.internal.h.b(this.f9330d, kVar.f9330d);
    }

    public final int hashCode() {
        int iE = d1.e((this.f9329b.hashCode() + (this.f9328a.hashCode() * 31)) * 31, 31, this.c);
        d dVar = this.f9330d;
        return iE + (dVar == null ? 0 : dVar.hashCode());
    }

    public final String toString() {
        return "TextSubstitutionValue(original=" + ((Object) this.f9328a) + ", substitution=" + ((Object) this.f9329b) + ", isShowingSubstitution=" + this.c + ", layoutCache=" + this.f9330d + ')';
    }
}
