package R1;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4404a;

    public k(String str) {
        this.f4404a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f4404a.equals(((k) obj).f4404a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4404a.hashCode();
    }

    public final String toString() {
        return d1.p(this.f4404a, "'}", new StringBuilder("StringHeaderFactory{value='"));
    }
}
