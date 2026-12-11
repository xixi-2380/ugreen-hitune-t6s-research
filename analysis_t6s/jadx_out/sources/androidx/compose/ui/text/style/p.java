package androidx.compose.ui.text.style;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p {
    public static final p c = new p(2, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p f12423d = new p(1, true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12425b;

    public p(int i3, boolean z10) {
        this.f12424a = i3;
        this.f12425b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f12424a == pVar.f12424a && this.f12425b == pVar.f12425b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f12425b) + (Integer.hashCode(this.f12424a) * 31);
    }

    public final String toString() {
        if (equals(c)) {
            return "TextMotion.Static";
        }
        return equals(f12423d) ? "TextMotion.Animated" : "Invalid";
    }
}
