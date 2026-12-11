package p291y5;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f39354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39355b;

    public b(int i3, ArrayList arrayList) {
        this.f39354a = new ArrayList(arrayList);
        this.f39355b = i3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f39354a.equals(((b) obj).f39354a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f39354a.hashCode();
    }

    public final String toString() {
        return "{ " + this.f39354a + " }";
    }
}
