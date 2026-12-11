package p266vc;

import U2.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.InitializedLazyImpl;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.F;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.t;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.r;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.storage.e;
import kotlin.reflect.jvm.internal.impl.storage.f;
import kotlin.reflect.jvm.internal.impl.storage.g;
import kotlin.reflect.jvm.internal.impl.storage.k;
import p129jc.C1905b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f37992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f37993b;

    public d(a aVar) {
        this.f37992a = new a(aVar, b.f37988b, new InitializedLazyImpl(null));
        k kVar = (k) aVar.f37968a;
        kVar.getClass();
        this.f37993b = new e(kVar, new ConcurrentHashMap(3, 1.0f, 2), new f(), 0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.F
    public final void a(c fqName, ArrayList arrayList) {
        h.g(fqName, "fqName");
        arrayList.add(c(fqName));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.F
    public final boolean b(c fqName) {
        h.g(fqName, "fqName");
        ((a) this.f37992a.f5075b).f37969b.getClass();
        return false;
    }

    public final r c(c fqName) throws Throwable {
        ((a) this.f37992a.f5075b).f37969b.getClass();
        h.g(fqName, "fqName");
        C1905b c1905b = new C1905b(18, this, new t(fqName));
        e eVar = this.f37993b;
        eVar.getClass();
        Object objInvoke = eVar.invoke(new g(c1905b, fqName));
        if (objInvoke != null) {
            return (r) objInvoke;
        }
        e.a(3);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.F
    public final Collection i(c fqName, Function1 function1) {
        h.g(fqName, "fqName");
        List list = (List) c(fqName).f34261m.invoke();
        return list == null ? EmptyList.INSTANCE : list;
    }

    public final String toString() {
        return "LazyJavaPackageFragmentProvider of module " + ((a) this.f37992a.f5075b).f37979o;
    }
}
