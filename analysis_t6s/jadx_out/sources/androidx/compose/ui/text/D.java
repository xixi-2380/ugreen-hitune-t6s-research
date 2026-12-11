package androidx.compose.ui.text;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12173a;

    public D(String str) {
        this.f12173a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof D) {
            return kotlin.jvm.internal.h.b(this.f12173a, ((D) obj).f12173a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f12173a.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.t(new StringBuilder("UrlAnnotation(url="), this.f12173a, ')');
    }
}
