package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.C;
import kotlin.reflect.jvm.internal.impl.descriptors.F;
import p201pc.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class r implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.k f34041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f34042b;
    public kotlin.reflect.jvm.internal.impl.serialization.deserialization.l c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.j f34043d;

    public r(kotlin.reflect.jvm.internal.impl.storage.k kVar, p082g1.a aVar, z zVar) {
        this.f34041a = kVar;
        this.f34042b = zVar;
        this.f34043d = kVar.d(new Gc.o(this, 12));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.F
    public final void a(kotlin.reflect.jvm.internal.impl.name.c fqName, ArrayList arrayList) {
        kotlin.jvm.internal.h.g(fqName, "fqName");
        Vc.k.b(arrayList, this.f34043d.invoke(fqName));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.F
    public final boolean b(kotlin.reflect.jvm.internal.impl.name.c fqName) {
        kotlin.jvm.internal.h.g(fqName, "fqName");
        kotlin.reflect.jvm.internal.impl.storage.j jVar = this.f34043d;
        return (jVar.c(fqName) ? (C) jVar.invoke(fqName) : c(fqName)) == null;
    }

    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.c c(kotlin.reflect.jvm.internal.impl.name.c fqName) {
        InputStream inputStreamA;
        kotlin.jvm.internal.h.g(fqName, "fqName");
        if (fqName.h(p152lc.o.k)) {
            kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.a.f34658m.getClass();
            inputStreamA = kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.d.a(kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.a.a(fqName));
        } else {
            inputStreamA = null;
        }
        if (inputStreamA != null) {
            return p195p6.a.l(fqName, this.f34041a, this.f34042b, inputStreamA);
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.F
    public final Collection i(kotlin.reflect.jvm.internal.impl.name.c fqName, Function1 function1) {
        kotlin.jvm.internal.h.g(fqName, "fqName");
        return EmptySet.INSTANCE;
    }
}
