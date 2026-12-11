package androidx.compose.foundation.lazy.grid;

/* JADX INFO: renamed from: androidx.compose.foundation.lazy.grid.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0477c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8824a;

    public final boolean equals(Object obj) {
        if (obj instanceof C0477c) {
            return this.f8824a == ((C0477c) obj).f8824a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f8824a);
    }

    public final String toString() {
        return "GridItemSpan(packedValue=" + this.f8824a + ')';
    }
}
