package androidx.compose.runtime;

/* JADX INFO: renamed from: androidx.compose.runtime.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0660a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.collection.t f10675a;

    public final boolean equals(Object obj) {
        if (obj instanceof C0660a0) {
            return kotlin.jvm.internal.h.b(this.f10675a, ((C0660a0) obj).f10675a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f10675a.hashCode();
    }

    public final String toString() {
        return "MutableScatterMultiMap(map=" + this.f10675a + ')';
    }
}
