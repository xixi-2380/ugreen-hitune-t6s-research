package androidx.compose.ui.text;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12174a;

    public E(String str) {
        this.f12174a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof E) {
            return kotlin.jvm.internal.h.b(this.f12174a, ((E) obj).f12174a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f12174a.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.t(new StringBuilder("VerbatimTtsAnnotation(verbatim="), this.f12174a, ')');
    }
}
