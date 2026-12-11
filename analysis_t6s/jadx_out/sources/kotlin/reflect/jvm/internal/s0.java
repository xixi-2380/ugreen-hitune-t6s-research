package kotlin.reflect.jvm.internal;

import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns$Kind;
import kotlin.reflect.jvm.internal.impl.load.java.C1985a;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C2012c;
import kotlin.reflect.jvm.internal.impl.types.C2027l;
import p201pc.C2179l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f34948a = new ConcurrentHashMap();

    public static final p224rc.e a(Class cls) {
        p187oc.b bVarI;
        p187oc.d dVarI;
        kotlin.jvm.internal.h.g(cls, "<this>");
        ClassLoader classLoaderD = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.d(cls);
        B0 b10 = new B0(classLoaderD);
        ConcurrentHashMap concurrentHashMap = f34948a;
        WeakReference weakReference = (WeakReference) concurrentHashMap.get(b10);
        if (weakReference != null) {
            p224rc.e eVar = (p224rc.e) weakReference.get();
            if (eVar != null) {
                return eVar;
            }
            concurrentHashMap.remove(b10, weakReference);
        }
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.m mVar = kotlin.reflect.jvm.internal.impl.serialization.deserialization.m.f34768f;
        p082g1.a aVar = new p082g1.a(classLoaderD, 15);
        ClassLoader classLoader = kotlin.m.class.getClassLoader();
        kotlin.jvm.internal.h.f(classLoader, "getClassLoader(...)");
        p082g1.a aVar2 = new p082g1.a(classLoader, 15);
        com.google.android.exoplayer2.P p3 = new com.google.android.exoplayer2.P(classLoaderD, 26);
        String moduleName = "runtime module for " + classLoaderD;
        p224rc.d dVar = p224rc.d.f37536b;
        p224rc.d dVar2 = p224rc.d.c;
        kotlin.jvm.internal.h.g(moduleName, "moduleName");
        kotlin.reflect.jvm.internal.impl.storage.k kVar = new kotlin.reflect.jvm.internal.impl.storage.k("DeserializationComponentsForJava.ModuleData");
        kotlin.reflect.jvm.internal.impl.builtins.jvm.k kVar2 = new kotlin.reflect.jvm.internal.impl.builtins.jvm.k(kVar, JvmBuiltIns$Kind.FROM_DEPENDENCIES);
        p201pc.z zVar = new p201pc.z(kotlin.reflect.jvm.internal.impl.name.h.g("<" + moduleName + '>'), kVar, kVar2, 56);
        kotlin.reflect.jvm.internal.impl.storage.m mVar2 = kVar.f34815a;
        mVar2.lock();
        try {
            if (kVar2.f35690a != null) {
                throw new AssertionError("Built-ins module is already set: " + kVar2.f35690a + " (attempting to reset to " + zVar + ")");
            }
            kVar2.f35690a = zVar;
            mVar2.unlock();
            kVar2.f34025f = new kotlin.reflect.jvm.internal.impl.builtins.jvm.h(zVar, 0);
            kotlin.reflect.jvm.internal.impl.load.kotlin.i iVar = new kotlin.reflect.jvm.internal.impl.load.kotlin.i();
            com.swmansion.rnscreens.Y y6 = new com.swmansion.rnscreens.Y(28, false);
            D1.e eVar2 = new D1.e(kVar, zVar);
            kotlin.reflect.jvm.internal.impl.load.kotlin.j jVar = kotlin.reflect.jvm.internal.impl.load.kotlin.j.c;
            uc.h hVar = uc.h.c;
            uc.h hVar2 = uc.h.f37854a;
            EmptyList emptyList = EmptyList.INSTANCE;
            com.facebook.imagepipeline.cache.m mVar3 = new com.facebook.imagepipeline.cache.m(kVar, emptyList);
            kotlin.reflect.jvm.internal.impl.descriptors.N n6 = kotlin.reflect.jvm.internal.impl.descriptors.N.c;
            p152lc.m mVar4 = new p152lc.m(zVar, eVar2);
            kotlin.reflect.jvm.internal.impl.load.java.r rVar = kotlin.reflect.jvm.internal.impl.load.java.r.f34289d;
            C1985a c1985a = new C1985a(rVar);
            p266vc.b bVar = p266vc.b.f37987a;
            p307zc.c cVar = new p307zc.c();
            kotlin.reflect.jvm.internal.impl.types.checker.m.f34868b.getClass();
            kotlin.reflect.jvm.internal.impl.types.checker.n nVar = kotlin.reflect.jvm.internal.impl.types.checker.l.f34867b;
            p266vc.d dVar3 = new p266vc.d(new p266vc.a(kVar, p3, aVar, iVar, hVar, dVar, hVar2, mVar3, dVar2, y6, jVar, n6, tc.c.f37757a, zVar, mVar4, c1985a, cVar, kotlin.reflect.jvm.internal.impl.load.java.k.f34174a, bVar, nVar, rVar, new kotlin.reflect.jvm.internal.impl.load.kotlin.j()));
            Fc.f jvmMetadataVersion = Fc.f.f2078g;
            kotlin.jvm.internal.h.g(jvmMetadataVersion, "jvmMetadataVersion");
            kotlin.reflect.jvm.internal.impl.load.java.z zVar2 = new kotlin.reflect.jvm.internal.impl.load.java.z(2, aVar, iVar);
            kotlin.reflect.jvm.internal.impl.load.kotlin.g gVar = new kotlin.reflect.jvm.internal.impl.load.kotlin.g(zVar, eVar2, kVar, aVar);
            gVar.f34341f = jvmMetadataVersion;
            List listH = kotlin.reflect.full.a.H(C2027l.f34886a);
            p152lc.i iVar2 = zVar.f37315e;
            kotlin.reflect.jvm.internal.impl.builtins.jvm.k kVar3 = iVar2 instanceof kotlin.reflect.jvm.internal.impl.builtins.jvm.k ? (kotlin.reflect.jvm.internal.impl.builtins.jvm.k) iVar2 : null;
            kotlin.reflect.jvm.internal.impl.load.kotlin.j jVar2 = kotlin.reflect.jvm.internal.impl.load.kotlin.j.f34348b;
            if (kVar3 == null || (bVarI = kVar3.I()) == null) {
                bVarI = p187oc.a.f36401b;
            }
            if (kVar3 == null || (dVarI = kVar3.I()) == null) {
                dVarI = p187oc.a.f36402d;
            }
            B0 b11 = b10;
            ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
            kotlin.reflect.jvm.internal.impl.serialization.deserialization.l lVar = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.l(kVar, zVar, zVar2, gVar, dVar3, dVar, jVar2, emptyList, eVar2, bVarI, dVarI, Fc.j.f2085a, nVar, new com.facebook.imagepipeline.cache.m(kVar, emptyList), listH, mVar);
            iVar.f34347a = lVar;
            y6.f26121b = new p056e1.h(dVar3, 5);
            kotlin.reflect.jvm.internal.impl.builtins.jvm.p additionalClassPartsProvider = kVar2.I();
            kotlin.reflect.jvm.internal.impl.builtins.jvm.p platformDependentDeclarationFilter = kVar2.I();
            com.facebook.imagepipeline.cache.m mVar5 = new com.facebook.imagepipeline.cache.m(kVar, emptyList);
            kotlin.jvm.internal.h.g(additionalClassPartsProvider, "additionalClassPartsProvider");
            kotlin.jvm.internal.h.g(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
            kotlin.reflect.jvm.internal.impl.builtins.jvm.r rVar2 = new kotlin.reflect.jvm.internal.impl.builtins.jvm.r(kVar, aVar2, zVar);
            com.google.android.exoplayer2.P p10 = new com.google.android.exoplayer2.P(rVar2, 22);
            kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.a aVar3 = kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.a.f34658m;
            rVar2.c = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.l(kVar, zVar, p10, new C2012c(zVar, eVar2, aVar3), rVar2, kotlin.collections.t.b0(new p165mc.a(kVar, zVar), new kotlin.reflect.jvm.internal.impl.builtins.jvm.g(kVar, zVar)), eVar2, additionalClassPartsProvider, platformDependentDeclarationFilter, aVar3.f3839a, nVar, mVar5, 262144);
            List descriptors = kotlin.collections.p.Q0(new p201pc.z[]{zVar});
            kotlin.jvm.internal.h.g(descriptors, "descriptors");
            EmptySet friends = EmptySet.INSTANCE;
            kotlin.jvm.internal.h.g(friends, "friends");
            zVar.f37318h = new p082g1.c(descriptors, friends, emptyList, friends);
            zVar.f37319i = new C2179l(kotlin.collections.t.b0(dVar3, rVar2), "CompositeProvider@RuntimeModuleData for " + zVar);
            p082g1.c cVar2 = new p082g1.c();
            cVar2.f30464a = iVar;
            cVar2.f30465b = aVar;
            cVar2.c = new ConcurrentHashMap();
            p224rc.e eVar3 = new p224rc.e(lVar, cVar2);
            while (true) {
                B0 b12 = b11;
                ConcurrentHashMap concurrentHashMap3 = concurrentHashMap2;
                WeakReference weakReference2 = (WeakReference) concurrentHashMap3.putIfAbsent(b12, new WeakReference(eVar3));
                if (weakReference2 == null) {
                    return eVar3;
                }
                p224rc.e eVar4 = (p224rc.e) weakReference2.get();
                if (eVar4 != null) {
                    return eVar4;
                }
                concurrentHashMap3.remove(b12, weakReference2);
                b11 = b12;
                concurrentHashMap2 = concurrentHashMap3;
            }
        } catch (Throwable th) {
            try {
                kVar.f34816b.getClass();
                throw th;
            } catch (Throwable th2) {
                mVar2.unlock();
                throw th2;
            }
        }
    }
}
