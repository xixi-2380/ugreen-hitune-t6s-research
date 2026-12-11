package androidx.compose.foundation;

/* JADX INFO: renamed from: androidx.compose.foundation.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0491q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.ui.graphics.Y f9154b;

    public C0491q(float f10, androidx.compose.ui.graphics.Y y6) {
        this.f9153a = f10;
        this.f9154b = y6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0491q)) {
            return false;
        }
        C0491q c0491q = (C0491q) obj;
        return T.e.a(this.f9153a, c0491q.f9153a) && this.f9154b.equals(c0491q.f9154b);
    }

    public final int hashCode() {
        return this.f9154b.hashCode() + (Float.hashCode(this.f9153a) * 31);
    }

    public final String toString() {
        return "BorderStroke(width=" + ((Object) T.e.b(this.f9153a)) + ", brush=" + this.f9154b + ')';
    }
}
