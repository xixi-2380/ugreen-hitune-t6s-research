package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.descriptors.M;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class x extends L5.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.name.c f34797e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(kotlin.reflect.jvm.internal.impl.name.c fqName, Dc.f nameResolver, G1.d dVar, M m2) {
        super(nameResolver, dVar, m2);
        kotlin.jvm.internal.h.g(fqName, "fqName");
        kotlin.jvm.internal.h.g(nameResolver, "nameResolver");
        this.f34797e = fqName;
    }

    @Override // L5.a
    public final kotlin.reflect.jvm.internal.impl.name.c a() {
        return this.f34797e;
    }
}
