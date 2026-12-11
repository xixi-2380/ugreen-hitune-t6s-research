package kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader$Kind;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package;

/* JADX INFO: loaded from: classes5.dex */
public final class N implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P f33939b;

    public /* synthetic */ N(P p3, int i3) {
        this.f33938a = i3;
        this.f33939b = p3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Iterable] */
    @Override // p051dc.a
    public final Object invoke() {
        ?? H2;
        switch (this.f33938a) {
            case 0:
                P p3 = this.f33939b;
                t0 t0Var = p3.c;
                kotlin.reflect.y yVar = P.f33942g[0];
                p224rc.b bVar = (p224rc.b) t0Var.invoke();
                if (bVar == null) {
                    return Lc.m.f3262b;
                }
                t0 t0Var2 = p3.f33922a;
                kotlin.reflect.y yVar2 = B.f33921b[0];
                Object objInvoke = t0Var2.invoke();
                kotlin.jvm.internal.h.f(objInvoke, "getValue(...)");
                p082g1.c cVar = ((p224rc.e) objInvoke).f37538b;
                kotlin.reflect.jvm.internal.impl.load.kotlin.i iVar = (kotlin.reflect.jvm.internal.impl.load.kotlin.i) cVar.f30464a;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) cVar.c;
                Class cls = bVar.f37533a;
                kotlin.reflect.jvm.internal.impl.name.b bVarA = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.a(cls);
                Object obj = concurrentHashMap.get(bVarA);
                if (obj == null) {
                    kotlin.reflect.jvm.internal.impl.name.c cVar2 = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.a(cls).f34441a;
                    Ac.b bVar2 = bVar.f37534b;
                    KotlinClassHeader$Kind kotlinClassHeader$Kind = bVar2.f151a;
                    KotlinClassHeader$Kind kotlinClassHeader$Kind2 = KotlinClassHeader$Kind.MULTIFILE_CLASS;
                    if (kotlinClassHeader$Kind == kotlinClassHeader$Kind2) {
                        String[] strArr = bVar2.c;
                        if (kotlinClassHeader$Kind != kotlinClassHeader$Kind2) {
                            strArr = null;
                        }
                        List listA0 = strArr != null ? kotlin.collections.p.a0(strArr) : null;
                        if (listA0 == null) {
                            listA0 = EmptyList.INSTANCE;
                        }
                        H2 = new ArrayList();
                        Iterator it = listA0.iterator();
                        while (it.hasNext()) {
                            kotlin.reflect.jvm.internal.impl.name.c cVar3 = new kotlin.reflect.jvm.internal.impl.name.c(Jc.b.c((String) it.next()).f2994a.replace('/', '.'));
                            kotlin.reflect.jvm.internal.impl.name.c cVarE = cVar3.e();
                            kotlin.reflect.jvm.internal.impl.name.h hVarF = cVar3.f();
                            kotlin.jvm.internal.h.f(hVarF, "shortName(...)");
                            kotlin.reflect.jvm.internal.impl.name.b bVar3 = new kotlin.reflect.jvm.internal.impl.name.b(cVarE, hVarF);
                            p082g1.a aVar = (p082g1.a) cVar.f30465b;
                            kotlin.jvm.internal.h.g(iVar.c().c, "<this>");
                            p224rc.b bVarA2 = com.bumptech.glide.d.A(aVar, bVar3, Fc.f.f2078g);
                            if (bVarA2 != null) {
                                H2.add(bVarA2);
                            }
                        }
                    } else {
                        H2 = kotlin.reflect.full.a.H(bVar);
                    }
                    kotlin.reflect.jvm.internal.impl.builtins.jvm.n nVar = new kotlin.reflect.jvm.internal.impl.builtins.jvm.n(iVar.c().f34750b, cVar2, 1);
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = H2.iterator();
                    while (it2.hasNext()) {
                        kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.q qVarA = iVar.a(nVar, (p224rc.b) it2.next());
                        if (qVarA != null) {
                            arrayList.add(qVarA);
                        }
                    }
                    Lc.n nVarR = com.th3rdwave.safeareacontext.g.r("package " + cVar2 + " (" + bVar + ')', kotlin.collections.s.e1(arrayList));
                    Object objPutIfAbsent = concurrentHashMap.putIfAbsent(bVarA, nVarR);
                    obj = objPutIfAbsent == null ? nVarR : objPutIfAbsent;
                }
                kotlin.jvm.internal.h.f(obj, "getOrPut(...)");
                return (Lc.n) obj;
            default:
                t0 t0Var3 = this.f33939b.c;
                kotlin.reflect.y yVar3 = P.f33942g[0];
                p224rc.b bVar4 = (p224rc.b) t0Var3.invoke();
                if (bVar4 != null) {
                    Ac.b bVar5 = bVar4.f37534b;
                    String[] strArr2 = bVar5.c;
                    String[] strArr3 = bVar5.f154e;
                    if (strArr2 != null && strArr3 != null) {
                        Pair pairH = Fc.j.h(strArr2, strArr3);
                        return new Triple((Fc.g) pairH.component1(), (ProtoBuf$Package) pairH.component2(), bVar5.f152b);
                    }
                }
                return null;
        }
    }
}
