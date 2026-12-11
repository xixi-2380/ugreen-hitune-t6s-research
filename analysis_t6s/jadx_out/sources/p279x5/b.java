package p279x5;

import D0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f38406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f38407b;

    public b(int i3, int i10) {
        this.f38406a = i3;
        this.f38407b = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f38406a == bVar.f38406a && this.f38407b == bVar.f38407b;
    }

    public final int hashCode() {
        return this.f38406a ^ this.f38407b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f38406a);
        sb2.append("(");
        return c.m(sb2, this.f38407b, ')');
    }
}
