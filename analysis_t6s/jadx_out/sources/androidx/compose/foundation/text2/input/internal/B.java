package androidx.compose.foundation.text2.input.internal;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.foundation.text2.input.j f9556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f9557b;

    public B(androidx.compose.foundation.text2.input.j jVar, k kVar) {
        this.f9556a = jVar;
        this.f9557b = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b10 = (B) obj;
        return this.f9556a.equals(b10.f9556a) && this.f9557b.equals(b10.f9557b);
    }

    public final int hashCode() {
        return this.f9557b.hashCode() + (this.f9556a.hashCode() * 31);
    }

    public final String toString() {
        return "TransformedText(text=" + ((Object) this.f9556a) + ", offsetMapping=" + this.f9557b + ')';
    }
}
