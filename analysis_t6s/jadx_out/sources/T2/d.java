package T2;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4815b;

    public d(int i3, int i10) {
        this.f4814a = i3;
        this.f4815b = i10;
        if (i3 <= 0) {
            throw new IllegalStateException("Check failed.");
        }
        if (i10 <= 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f4814a == dVar.f4814a && this.f4815b == dVar.f4815b;
    }

    public final int hashCode() {
        return ((this.f4814a + 31) * 31) + this.f4815b;
    }

    public final String toString() {
        return String.format(null, "%dx%d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f4814a), Integer.valueOf(this.f4815b)}, 2));
    }
}
