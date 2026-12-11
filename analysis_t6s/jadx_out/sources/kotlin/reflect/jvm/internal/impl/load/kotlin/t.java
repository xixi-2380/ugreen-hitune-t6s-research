package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class t implements kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p224rc.b f34363a;

    public t(p224rc.b bVar, DeserializedContainerAbiStability abiStability) {
        kotlin.jvm.internal.h.g(abiStability, "abiStability");
        this.f34363a = bVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.k
    public final String b() {
        return "Class '" + kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.a(this.f34363a.f37533a).a().b() + '\'';
    }

    public final String toString() {
        return t.class.getSimpleName() + ": " + this.f34363a;
    }
}
