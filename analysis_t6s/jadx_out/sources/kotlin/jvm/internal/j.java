package kotlin.jvm.internal;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f33896a;

    public j(Class jClass, String str) {
        h.g(jClass, "jClass");
        this.f33896a = jClass;
    }

    @Override // kotlin.jvm.internal.c
    public final Class a() {
        return this.f33896a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return h.b(this.f33896a, ((j) obj).f33896a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f33896a.hashCode();
    }

    public final String toString() {
        return this.f33896a + " (Kotlin reflection is not available)";
    }
}
