package androidx.compose.ui.text.input;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.f f12293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f12294b;

    public E(androidx.compose.ui.text.f fVar, q qVar) {
        this.f12293a = fVar;
        this.f12294b = qVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e10 = (E) obj;
        return kotlin.jvm.internal.h.b(this.f12293a, e10.f12293a) && kotlin.jvm.internal.h.b(this.f12294b, e10.f12294b);
    }

    public final int hashCode() {
        return this.f12294b.hashCode() + (this.f12293a.hashCode() * 31);
    }

    public final String toString() {
        return "TransformedText(text=" + ((Object) this.f12293a) + ", offsetMapping=" + this.f12294b + ')';
    }
}
