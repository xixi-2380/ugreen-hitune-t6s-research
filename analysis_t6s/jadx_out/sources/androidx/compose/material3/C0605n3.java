package androidx.compose.material3;

/* JADX INFO: renamed from: androidx.compose.material3.n3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0605n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f10373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f10374b;
    public final float c;

    public C0605n3(float f10, float f11, float f12) {
        this.f10373a = f10;
        this.f10374b = f11;
        this.c = f12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0605n3)) {
            return false;
        }
        C0605n3 c0605n3 = (C0605n3) obj;
        return T.e.a(this.f10373a, c0605n3.f10373a) && T.e.a(this.f10374b, c0605n3.f10374b) && T.e.a(this.c, c0605n3.c);
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + androidx.appcompat.widget.d1.b(Float.hashCode(this.f10373a) * 31, this.f10374b, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TabPosition(left=");
        float f10 = this.f10373a;
        sb2.append((Object) T.e.b(f10));
        sb2.append(", right=");
        float f11 = this.f10374b;
        sb2.append((Object) T.e.b(f10 + f11));
        sb2.append(", width=");
        sb2.append((Object) T.e.b(f11));
        sb2.append(", contentWidth=");
        sb2.append((Object) T.e.b(this.c));
        sb2.append(')');
        return sb2.toString();
    }
}
