package K9;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3098a;

    public m(int i3, int i10) {
        this.f3098a = (i10 & 1) != 0 ? 1 : i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && this.f3098a == ((m) obj).f3098a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3098a) * 961;
    }

    public final String toString() {
        return d1.m(this.f3098a, "MimiFittingConfig(techLevel=", ", info=null, purpose=null)");
    }
}
