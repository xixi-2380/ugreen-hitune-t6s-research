package kotlin.reflect.jvm.internal;

import java.util.Collection;
import kotlin.LazyThreadSafetyMode;
import kotlin.Triple;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class Q extends D {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f33946b;
    public final Object c;

    public Q(Class jClass) {
        kotlin.jvm.internal.h.g(jClass, "jClass");
        this.f33946b = jClass;
        this.c = kotlin.d.c(LazyThreadSafetyMode.PUBLICATION, new M(this, 0));
    }

    @Override // kotlin.jvm.internal.c
    public final Class a() {
        return this.f33946b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Q) {
            return kotlin.jvm.internal.h.b(this.f33946b, ((Q) obj).f33946b);
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.D
    public final Collection f() {
        return EmptyList.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.jvm.internal.D
    public final Collection g(kotlin.reflect.jvm.internal.impl.name.h hVar) {
        t0 t0Var = ((P) this.c.getValue()).f33943d;
        kotlin.reflect.y yVar = P.f33942g[1];
        Object objInvoke = t0Var.invoke();
        kotlin.jvm.internal.h.f(objInvoke, "getValue(...)");
        return ((Lc.n) objInvoke).e(hVar, NoLookupLocation.FROM_REFLECTION);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.jvm.internal.D
    public final kotlin.reflect.jvm.internal.impl.descriptors.J h(int i3) {
        Triple triple = (Triple) ((P) this.c.getValue()).f33945f.getValue();
        if (triple != null) {
            Fc.g gVar = (Fc.g) triple.component1();
            ProtoBuf$Package protoBuf$Package = (ProtoBuf$Package) triple.component2();
            Fc.f fVar = (Fc.f) triple.component3();
            kotlin.reflect.jvm.internal.impl.protobuf.p packageLocalVariable = Ec.e.f1422n;
            kotlin.jvm.internal.h.f(packageLocalVariable, "packageLocalVariable");
            kotlin.jvm.internal.h.g(protoBuf$Package, "<this>");
            ProtoBuf$Property protoBuf$Property = (ProtoBuf$Property) (i3 < protoBuf$Package.getExtensionCount(packageLocalVariable) ? protoBuf$Package.getExtension(packageLocalVariable, i3) : null);
            if (protoBuf$Property != null) {
                ProtoBuf$TypeTable typeTable = protoBuf$Package.getTypeTable();
                kotlin.jvm.internal.h.f(typeTable, "getTypeTable(...)");
                return (kotlin.reflect.jvm.internal.impl.descriptors.J) A0.f(this.f33946b, protoBuf$Property, gVar, new G1.d(typeTable), fVar, KPackageImpl$getLocalProperty$1$1$1.INSTANCE);
            }
        }
        return null;
    }

    public final int hashCode() {
        return this.f33946b.hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.jvm.internal.D
    public final Class j() {
        Class cls = (Class) ((P) this.c.getValue()).f33944e.getValue();
        return cls == null ? this.f33946b : cls;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.jvm.internal.D
    public final Collection k(kotlin.reflect.jvm.internal.impl.name.h hVar) {
        t0 t0Var = ((P) this.c.getValue()).f33943d;
        kotlin.reflect.y yVar = P.f33942g[1];
        Object objInvoke = t0Var.invoke();
        kotlin.jvm.internal.h.f(objInvoke, "getValue(...)");
        return ((Lc.n) objInvoke).c(hVar, NoLookupLocation.FROM_REFLECTION);
    }

    public final String toString() {
        return "file class " + kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.a(this.f33946b).a();
    }
}
