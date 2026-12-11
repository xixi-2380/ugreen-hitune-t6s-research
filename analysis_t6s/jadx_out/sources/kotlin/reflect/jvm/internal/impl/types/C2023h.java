package kotlin.reflect.jvm.internal.impl.types;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2023h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p177nc.g f34881a;

    public C2023h(p177nc.g annotations) {
        kotlin.jvm.internal.h.g(annotations, "annotations");
        this.f34881a = annotations;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2023h) {
            return kotlin.jvm.internal.h.b(((C2023h) obj).f34881a, this.f34881a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f34881a.hashCode();
    }
}
