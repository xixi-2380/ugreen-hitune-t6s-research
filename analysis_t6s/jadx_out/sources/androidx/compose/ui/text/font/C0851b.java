package androidx.compose.ui.text.font;

/* JADX INFO: renamed from: androidx.compose.ui.text.font.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0851b implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12248a;

    public C0851b(int i3) {
        this.f12248a = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0851b) && this.f12248a == ((C0851b) obj).f12248a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f12248a);
    }

    public final String toString() {
        return D0.c.m(new StringBuilder("AndroidFontResolveInterceptor(fontWeightAdjustment="), this.f12248a, ')');
    }
}
