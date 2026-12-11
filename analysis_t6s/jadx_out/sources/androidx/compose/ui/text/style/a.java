package androidx.compose.ui.text.style;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f12402a;

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return Float.compare(this.f12402a, ((a) obj).f12402a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f12402a);
    }

    public final String toString() {
        return "BaselineShift(multiplier=" + this.f12402a + ')';
    }
}
