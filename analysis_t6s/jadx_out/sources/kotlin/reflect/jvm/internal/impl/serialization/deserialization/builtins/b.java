package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import D1.e;
import com.facebook.imagepipeline.cache.m;
import com.google.android.exoplayer2.P;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.u;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.E;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C2012c;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.l;
import kotlin.reflect.jvm.internal.impl.storage.k;
import p152lc.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements p152lc.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f34659b = new d();

    public final E a(k kVar, InterfaceC1982x builtInsModule, Iterable classDescriptorFactories, p187oc.d platformDependentDeclarationFilter, p187oc.b additionalClassPartsProvider, boolean z10) {
        h.g(builtInsModule, "builtInsModule");
        h.g(classDescriptorFactories, "classDescriptorFactories");
        h.g(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        h.g(additionalClassPartsProvider, "additionalClassPartsProvider");
        Set packageFqNames = o.f35762q;
        BuiltInsLoaderImpl$createPackageFragmentProvider$1 builtInsLoaderImpl$createPackageFragmentProvider$1 = new BuiltInsLoaderImpl$createPackageFragmentProvider$1(this.f34659b);
        h.g(packageFqNames, "packageFqNames");
        Set<kotlin.reflect.jvm.internal.impl.name.c> set = packageFqNames;
        ArrayList arrayList = new ArrayList(u.h0(set));
        for (kotlin.reflect.jvm.internal.impl.name.c cVar : set) {
            a.f34658m.getClass();
            String strA = a.a(cVar);
            InputStream inputStream = (InputStream) builtInsLoaderImpl$createPackageFragmentProvider$1.invoke((Object) strA);
            if (inputStream == null) {
                throw new IllegalStateException(D0.c.k("Resource not found in classpath: ", strA));
            }
            arrayList.add(p195p6.a.l(cVar, kVar, builtInsModule, inputStream));
        }
        E e10 = new E(arrayList);
        e eVar = new e(kVar, builtInsModule);
        P p3 = new P(e10, 22);
        a aVar = a.f34658m;
        l lVar = new l(kVar, builtInsModule, p3, new C2012c(builtInsModule, eVar, aVar), e10, classDescriptorFactories, eVar, additionalClassPartsProvider, platformDependentDeclarationFilter, aVar.f3839a, null, new m(kVar, EmptyList.INSTANCE), 851968);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((c) it.next()).H1(lVar);
        }
        return e10;
    }
}
