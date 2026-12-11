package androidx.compose.ui.text.font;

/* JADX INFO: renamed from: androidx.compose.ui.text.font.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0853d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f12249a;

    public final boolean equals(Object obj) {
        if (obj instanceof C0853d) {
            return kotlin.jvm.internal.h.b(this.f12249a, ((C0853d) obj).f12249a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f12249a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "AsyncTypefaceResult(result=" + this.f12249a + ')';
    }
}
