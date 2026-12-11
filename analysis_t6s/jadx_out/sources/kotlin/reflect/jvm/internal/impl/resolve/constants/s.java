package kotlin.reflect.jvm.internal.impl.resolve.constants;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class s extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f34637a;

    public s(f fVar) {
        this.f34637a = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && kotlin.jvm.internal.h.b(this.f34637a, ((s) obj).f34637a);
    }

    public final int hashCode() {
        return this.f34637a.hashCode();
    }

    public final String toString() {
        return "NormalClass(value=" + this.f34637a + ')';
    }
}
