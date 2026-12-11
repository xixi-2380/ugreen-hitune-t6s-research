package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.name.b f34744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f34745b;

    public i(kotlin.reflect.jvm.internal.impl.name.b classId, g gVar) {
        kotlin.jvm.internal.h.g(classId, "classId");
        this.f34744a = classId;
        this.f34745b = gVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return kotlin.jvm.internal.h.b(this.f34744a, ((i) obj).f34744a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f34744a.hashCode();
    }
}
