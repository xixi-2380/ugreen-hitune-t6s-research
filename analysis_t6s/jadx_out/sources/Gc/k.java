package Gc;

import com.google.android.exoplayer2.P;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.C1985a;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.C1993f;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.r;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.t;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.u;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.v;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.w;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader$Kind;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$EnumEntry;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.text.x;
import kotlinx.coroutines.C2122k;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import p129jc.C1905b;
import p201pc.AbstractC2180m;
import p201pc.C2184q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k implements Function1, Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2335b;
    public final Object c;

    public /* synthetic */ k(int i3, Object obj, Object obj2) {
        this.f2334a = i3;
        this.f2335b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0262  */
    /* JADX WARN: Code duplicated, block: B:20:0x0069  */
    /* JADX WARN: Code duplicated, block: B:22:0x006c  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:54:0x0150  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object extractNullability) {
        com.ugreen.unisdk.h6magic.custom.ota.e eVarE;
        com.ugreen.unisdk.h6magic.custom.ota.e eVar;
        p224rc.b bVarP;
        p224rc.b bVarP2;
        InterfaceC1966g interfaceC1966gA;
        p307zc.d dVar;
        int i3 = this.f2334a;
        kotlin.m mVar = kotlin.m.f33901a;
        boolean z10 = true;
        Object obj = this.c;
        Object obj2 = this.f2335b;
        switch (i3) {
            case 0:
                InterfaceC1962c second = (InterfaceC1962c) extractNullability;
                kotlin.jvm.internal.h.g(second, "second");
                ((p) obj2).d((InterfaceC1962c) obj, second);
                return mVar;
            case 1:
                try {
                    ((Call) obj2).cancel();
                    break;
                } catch (Throwable unused) {
                }
                return mVar;
            case 2:
                kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.o oVar = (kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.o) obj2;
                U2.a aVar = (U2.a) obj;
                kotlin.reflect.jvm.internal.impl.name.h name = (kotlin.reflect.jvm.internal.impl.name.h) extractNullability;
                kotlin.jvm.internal.h.g(name, "name");
                kotlin.reflect.jvm.internal.impl.storage.i iVar = oVar.f34250r;
                InterfaceC1964e interfaceC1964e = oVar.f34246n;
                if (((Set) iVar.invoke()).contains(name)) {
                    P p3 = ((p266vc.a) aVar.f5075b).f37969b;
                    kotlin.reflect.jvm.internal.impl.name.b bVarF = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.f(interfaceC1964e);
                    kotlin.jvm.internal.h.d(bVarF);
                    kotlin.reflect.jvm.internal.impl.name.b bVarD = bVarF.d(name);
                    p3.getClass();
                    kotlin.reflect.jvm.internal.impl.name.c cVar = bVarD.f34441a;
                    String strR0 = x.r0('.', bVarD.f34442b.b(), '$');
                    if (!cVar.d()) {
                        strR0 = cVar.b() + '.' + strR0;
                    }
                    Class clsF0 = J.c.f0((ClassLoader) p3.f20693b, strR0);
                    kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j jVar = clsF0 != null ? new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j(clsF0) : null;
                    if (jVar == null) {
                        return null;
                    }
                    kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.j jVar2 = new kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.j(aVar, interfaceC1964e, jVar, null);
                    ((p266vc.a) aVar.f5075b).f37983s.getClass();
                    return jVar2;
                }
                if (!((Set) oVar.f34251s.invoke()).contains(name)) {
                    kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.p pVar = (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.p) ((Map) oVar.f34252t.invoke()).get(name);
                    if (pVar == null) {
                        return null;
                    }
                    p266vc.a aVar2 = (p266vc.a) aVar.f5075b;
                    kotlin.reflect.jvm.internal.impl.storage.n nVar = aVar2.f37968a;
                    kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.l lVar = new kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.l(oVar, 2);
                    kotlin.reflect.jvm.internal.impl.storage.k kVar = (kotlin.reflect.jvm.internal.impl.storage.k) nVar;
                    kVar.getClass();
                    return C2184q.p(aVar2.f37968a, oVar.f34246n, name, new kotlin.reflect.jvm.internal.impl.storage.i(kVar, lVar), com.facebook.imagepipeline.nativecode.b.Z(aVar, pVar), aVar2.j.c(pVar));
                }
                ListBuilder listBuilderP = kotlin.reflect.full.a.p();
                ((Jc.a) ((p266vc.a) aVar.f5075b).x).c(interfaceC1964e, name, listBuilderP, aVar);
                List listBuild = listBuilderP.build();
                int size = listBuild.size();
                if (size == 0) {
                    return null;
                }
                if (size == 1) {
                    return (InterfaceC1964e) s.T0(listBuild);
                }
                throw new IllegalStateException(("Multiple classes with same name are generated: " + listBuild).toString());
            case 3:
                InterfaceC1969j interfaceC1969j = (L) obj2;
                kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.o oVar2 = (kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.o) obj;
                kotlin.reflect.jvm.internal.impl.name.h accessorName = (kotlin.reflect.jvm.internal.impl.name.h) extractNullability;
                kotlin.jvm.internal.h.g(accessorName, "accessorName");
                return kotlin.jvm.internal.h.b(((AbstractC2180m) interfaceC1969j).getName(), accessorName) ? kotlin.reflect.full.a.H(interfaceC1969j) : s.P0(oVar2.O(accessorName), oVar2.N(accessorName));
            case 4:
                w wVar = (w) obj2;
                U2.a aVar3 = (U2.a) obj;
                p266vc.a aVar4 = (p266vc.a) aVar3.f5075b;
                kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.s request = (kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.s) extractNullability;
                kotlin.jvm.internal.h.g(request, "request");
                r rVar = wVar.f34266o;
                kotlin.reflect.jvm.internal.impl.name.b bVar = new kotlin.reflect.jvm.internal.impl.name.b(rVar.f37178f, request.f34263a);
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j javaClass = request.f34264b;
                if (javaClass != null) {
                    p082g1.a aVar5 = aVar4.c;
                    Fc.f jvmMetadataVersion = wVar.w();
                    aVar5.getClass();
                    kotlin.jvm.internal.h.g(jvmMetadataVersion, "jvmMetadataVersion");
                    kotlin.reflect.jvm.internal.impl.name.c cVarD = javaClass.d();
                    if (cVarD != null) {
                        Class clsF1 = J.c.f0((ClassLoader) aVar5.f30455b, cVarD.b());
                        if (clsF1 == null || (bVarP2 = Q3.l.p(clsF1)) == null) {
                            eVarE = null;
                        } else {
                            eVarE = new com.ugreen.unisdk.h6magic.custom.ota.e(bVarP2, 16);
                        }
                    } else {
                        eVarE = null;
                    }
                } else {
                    eVarE = aVar4.c.e(bVar, wVar.w());
                }
                p224rc.b bVar2 = eVarE != null ? (p224rc.b) eVarE.f29885b : null;
                kotlin.reflect.jvm.internal.impl.name.b bVarA = bVar2 != null ? kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.a(bVar2.f37533a) : null;
                if (bVarA != null && (!bVarA.f34442b.e().d() || bVarA.c)) {
                    return null;
                }
                p000a.b tVar = u.c;
                if (bVar2 != null) {
                    if (bVar2.f37534b.f151a == KotlinClassHeader$Kind.CLASS) {
                        kotlin.reflect.jvm.internal.impl.load.kotlin.i iVar2 = ((p266vc.a) wVar.f34181b.f5075b).f37970d;
                        iVar2.getClass();
                        kotlin.reflect.jvm.internal.impl.serialization.deserialization.g gVarF = iVar2.f(bVar2);
                        InterfaceC1964e interfaceC1964eA = gVarF == null ? null : iVar2.c().f34765t.a(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.a(bVar2.f37533a), gVarF);
                        if (interfaceC1964eA != null) {
                            tVar = new t(interfaceC1964eA);
                        }
                    } else {
                        tVar = v.c;
                    }
                }
                if (tVar instanceof t) {
                    return ((t) tVar).c;
                }
                if (tVar instanceof v) {
                    return null;
                }
                if (!(tVar instanceof u)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (javaClass == null) {
                    P p10 = aVar4.f37969b;
                    p10.getClass();
                    String strR1 = x.r0('.', bVar.f34442b.b(), '$');
                    kotlin.reflect.jvm.internal.impl.name.c cVar2 = bVar.f34441a;
                    if (!cVar2.d()) {
                        strR1 = cVar2.b() + '.' + strR1;
                    }
                    Class clsF2 = J.c.f0((ClassLoader) p10.f20693b, strR1);
                    javaClass = clsF2 != null ? new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j(clsF2) : null;
                }
                if (LightClassOriginKind.BINARY != null) {
                    kotlin.reflect.jvm.internal.impl.name.c cVarD2 = javaClass != null ? javaClass.d() : null;
                    if (cVarD2 == null || cVarD2.d() || !cVarD2.e().equals(rVar.f37178f)) {
                        return null;
                    }
                    kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.j jVar3 = new kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.j(aVar3, rVar, javaClass, null);
                    aVar4.f37983s.getClass();
                    return jVar3;
                }
                StringBuilder sb2 = new StringBuilder("Couldn't find kotlin binary class for light class created by kotlin binary file\nJavaClass: ");
                sb2.append(javaClass);
                sb2.append("\nClassId: ");
                sb2.append(bVar);
                sb2.append("\nfindKotlinClass(JavaClass) = ");
                p082g1.a aVar6 = aVar4.c;
                Fc.f jvmMetadataVersion2 = wVar.w();
                kotlin.jvm.internal.h.g(aVar6, "<this>");
                kotlin.jvm.internal.h.g(javaClass, "javaClass");
                kotlin.jvm.internal.h.g(jvmMetadataVersion2, "jvmMetadataVersion");
                kotlin.reflect.jvm.internal.impl.name.c cVarD3 = javaClass.d();
                if (cVarD3 != null) {
                    Class clsF3 = J.c.f0((ClassLoader) aVar6.f30455b, cVarD3.b());
                    if (clsF3 == null || (bVarP = Q3.l.p(clsF3)) == null) {
                        eVar = null;
                    } else {
                        eVar = new com.ugreen.unisdk.h6magic.custom.ota.e(bVarP, 16);
                    }
                } else {
                    eVar = null;
                }
                sb2.append(eVar != null ? (p224rc.b) eVar.f29885b : null);
                sb2.append("\nfindKotlinClass(ClassId) = ");
                sb2.append(com.bumptech.glide.d.A(aVar4.c, bVar, wVar.w()));
                sb2.append('\n');
                throw new IllegalStateException(sb2.toString());
            case 5:
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i iVar3 = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i) obj2;
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j jVar4 = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j) obj;
                com.ugreen.iot.ui.dialog.w wVar2 = jVar4.f34689l;
                kotlin.reflect.jvm.internal.impl.name.h name2 = (kotlin.reflect.jvm.internal.impl.name.h) extractNullability;
                kotlin.jvm.internal.h.g(name2, "name");
                ProtoBuf$EnumEntry protoBuf$EnumEntry = (ProtoBuf$EnumEntry) ((LinkedHashMap) iVar3.f34681a).get(name2);
                if (protoBuf$EnumEntry != null) {
                    return C2184q.p(((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) wVar2.f28654a).f34749a, jVar4, name2, (kotlin.reflect.jvm.internal.impl.storage.i) iVar3.c, new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a(((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) wVar2.f28654a).f34749a, new C1905b(9, jVar4, protoBuf$EnumEntry)), M.f34062q1);
                }
                return null;
            case 6:
                p222ra.c cVar3 = (p222ra.c) obj2;
                U2.a aVar7 = (U2.a) cVar3.f37529d;
                kotlin.jvm.internal.h.g(extractNullability, "$this$extractNullability");
                Pc.b bVar3 = ((p307zc.a) obj).f39610a;
                p177nc.b bVar4 = (p177nc.b) extractNullability;
                if (bVar4 instanceof C1993f) {
                    ((p266vc.a) aVar7.f5075b).f37984t.getClass();
                    if (!((C1993f) bVar4).f34215g && ((AnnotationQualifierApplicabilityType) cVar3.f37530e) != AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS) {
                        if (bVar3 != null) {
                            kotlin.reflect.jvm.internal.impl.name.h hVar = p152lc.i.f35689e;
                            interfaceC1966gA = ((AbstractC2037w) bVar3).s().a();
                            if (interfaceC1966gA != null || p152lc.i.q(interfaceC1966gA) == null) {
                                z10 = false;
                            } else {
                                ((p266vc.a) aVar7.f5075b).f37981q.getClass();
                                Object objC = C1985a.c(bVar4, p152lc.n.f35744t);
                                if (objC == null) {
                                    z10 = false;
                                } else {
                                    ArrayList arrayListA = C1985a.a(objC, false);
                                    if (arrayListA.isEmpty()) {
                                        z10 = false;
                                    } else {
                                        Iterator it = arrayListA.iterator();
                                        while (it.hasNext()) {
                                            if (kotlin.jvm.internal.h.b((String) it.next(), "TYPE")) {
                                                ((p266vc.a) aVar7.f5075b).f37984t.getClass();
                                            }
                                        }
                                        z10 = false;
                                    }
                                }
                            }
                        } else {
                            z10 = false;
                        }
                    }
                } else if (bVar3 != null) {
                    kotlin.reflect.jvm.internal.impl.name.h hVar2 = p152lc.i.f35689e;
                    interfaceC1966gA = ((AbstractC2037w) bVar3).s().a();
                    if (interfaceC1966gA != null) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            default:
                p307zc.m mVar2 = (p307zc.m) obj2;
                p307zc.d[] dVarArr = (p307zc.d[]) obj;
                int iIntValue = ((Number) extractNullability).intValue();
                if (mVar2 == null || (dVar = (p307zc.d) mVar2.f39636a.get(Integer.valueOf(iIntValue))) == null) {
                    return (iIntValue < 0 || iIntValue >= dVarArr.length) ? p307zc.d.f39613e : dVarArr[iIntValue];
                }
                return dVar;
        }
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        if (call.getCanceled()) {
            return;
        }
        ((C2122k) this.c).resumeWith(Result.m708constructorimpl(kotlin.f.a(iOException)));
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        ((C2122k) this.c).resumeWith(Result.m708constructorimpl(response));
    }
}
