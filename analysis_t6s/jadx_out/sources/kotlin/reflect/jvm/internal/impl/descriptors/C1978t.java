package kotlin.reflect.jvm.internal.impl.descriptors;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.descriptors.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1978t extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.name.h f34129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Pc.c f34130b;

    public C1978t(kotlin.reflect.jvm.internal.impl.name.h hVar, Pc.c underlyingType) {
        kotlin.jvm.internal.h.g(underlyingType, "underlyingType");
        this.f34129a = hVar;
        this.f34130b = underlyingType;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.S
    public final boolean a(kotlin.reflect.jvm.internal.impl.name.h hVar) {
        return this.f34129a.equals(hVar);
    }

    public final String toString() {
        return "InlineClassRepresentation(underlyingPropertyName=" + this.f34129a + ", underlyingType=" + this.f34130b + ')';
    }
}
