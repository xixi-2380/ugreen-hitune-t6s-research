package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1971l;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C2009a;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p201pc.Q;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1993f implements kotlin.reflect.jvm.internal.impl.load.java.descriptors.g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ kotlin.reflect.y[] f34209h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U2.a f34210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.e f34211b;
    public final kotlin.reflect.jvm.internal.impl.storage.h c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f34212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p224rc.f f34213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f34214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f34215g;

    static {
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        f34209h = new kotlin.reflect.y[]{lVar.h(new PropertyReference1Impl(lVar.b(C1993f.class), "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;")), lVar.h(new PropertyReference1Impl(lVar.b(C1993f.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;")), lVar.h(new PropertyReference1Impl(lVar.b(C1993f.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};
    }

    public C1993f(U2.a c, kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.e javaAnnotation, boolean z10) {
        kotlin.jvm.internal.h.g(c, "c");
        kotlin.jvm.internal.h.g(javaAnnotation, "javaAnnotation");
        this.f34210a = c;
        this.f34211b = javaAnnotation;
        p266vc.a aVar = (p266vc.a) c.f5075b;
        kotlin.reflect.jvm.internal.impl.storage.n nVar = aVar.f37968a;
        C1992e c1992e = new C1992e(this, 0);
        kotlin.reflect.jvm.internal.impl.storage.k kVar = (kotlin.reflect.jvm.internal.impl.storage.k) nVar;
        kVar.getClass();
        this.c = new kotlin.reflect.jvm.internal.impl.storage.h(kVar, c1992e);
        C1992e c1992e2 = new C1992e(this, 1);
        kotlin.reflect.jvm.internal.impl.storage.k kVar2 = (kotlin.reflect.jvm.internal.impl.storage.k) nVar;
        kVar2.getClass();
        this.f34212d = new kotlin.reflect.jvm.internal.impl.storage.i(kVar2, c1992e2);
        this.f34213e = aVar.j.c(javaAnnotation);
        C1992e c1992e3 = new C1992e(this, 2);
        kotlin.reflect.jvm.internal.impl.storage.k kVar3 = (kotlin.reflect.jvm.internal.impl.storage.k) nVar;
        kVar3.getClass();
        this.f34214f = new kotlin.reflect.jvm.internal.impl.storage.i(kVar3, c1992e3);
        this.f34215g = z10;
    }

    @Override // p177nc.b
    public final Map a() {
        return (Map) ve.a.G(this.f34214f, f34209h[2]);
    }

    @Override // p177nc.b
    public final M b() {
        return this.f34213e;
    }

    @Override // p177nc.b
    public final kotlin.reflect.jvm.internal.impl.name.c c() {
        kotlin.reflect.y p3 = f34209h[0];
        kotlin.reflect.jvm.internal.impl.storage.h hVar = this.c;
        kotlin.jvm.internal.h.g(hVar, "<this>");
        kotlin.jvm.internal.h.g(p3, "p");
        return (kotlin.reflect.jvm.internal.impl.name.c) hVar.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final kotlin.reflect.jvm.internal.impl.resolve.constants.g d(yc.a aVar) {
        yc.d iVar;
        AbstractC2037w abstractC2037wH;
        if (aVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.q) {
            return kotlin.reflect.jvm.internal.impl.resolve.constants.h.b(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.q) aVar).f34117b, null);
        }
        if (aVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.o) {
            Enum r8 = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.o) aVar).f34115b;
            Class<?> enclosingClass = r8.getClass();
            if (!enclosingClass.isEnum()) {
                enclosingClass = enclosingClass.getEnclosingClass();
            }
            kotlin.jvm.internal.h.d(enclosingClass);
            return new kotlin.reflect.jvm.internal.impl.resolve.constants.i(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.a(enclosingClass), kotlin.reflect.jvm.internal.impl.name.h.e(r8.name()));
        }
        boolean z10 = aVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.h;
        U2.a aVar2 = this.f34210a;
        if (z10) {
            kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.h hVar = (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.h) aVar;
            kotlin.reflect.jvm.internal.impl.name.h hVar2 = hVar.f34105a;
            if (hVar2 == null) {
                hVar2 = kotlin.reflect.jvm.internal.impl.load.java.v.f34300b;
            }
            kotlin.jvm.internal.h.d(hVar2);
            ArrayList arrayListA = hVar.a();
            if (!AbstractC2018c.j((kotlin.reflect.jvm.internal.impl.types.A) ve.a.G(this.f34212d, f34209h[1]))) {
                InterfaceC1964e interfaceC1964eD = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.d(this);
                kotlin.jvm.internal.h.d(interfaceC1964eD);
                InterfaceC1971l interfaceC1971lI = p000a.a.I(hVar2, interfaceC1964eD);
                if (interfaceC1971lI == null || (abstractC2037wH = ((Q) interfaceC1971lI).getType()) == null) {
                    abstractC2037wH = ((p266vc.a) aVar2.f5075b).f37979o.f().h(Variance.INVARIANT, Oc.i.c(ErrorTypeKind.UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT, new String[0]));
                }
                ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(arrayListA));
                Iterator it = arrayListA.iterator();
                while (it.hasNext()) {
                    kotlin.reflect.jvm.internal.impl.resolve.constants.g gVarD = d((yc.a) it.next());
                    if (gVarD == null) {
                        gVarD = new kotlin.reflect.jvm.internal.impl.resolve.constants.w(null);
                    }
                    arrayList.add(gVarD);
                }
                return new kotlin.reflect.jvm.internal.impl.resolve.constants.z(arrayList, abstractC2037wH);
            }
        } else {
            if (aVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.g) {
                return new C2009a((Object) new C1993f(aVar2, new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.e(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.g) aVar).f34106b), false));
            }
            if (aVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.k) {
                Class cls = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.k) aVar).f34111b;
                if (cls.isPrimitive()) {
                    iVar = new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.u(cls);
                } else if ((cls instanceof GenericArrayType) || cls.isArray()) {
                    iVar = new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.i(cls);
                } else {
                    iVar = cls instanceof WildcardType ? new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.z((WildcardType) cls) : new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.l(cls);
                }
                AbstractC2037w abstractC2037wL = ((p082g1.c) aVar2.f5078f).l(iVar, G2.a.R(TypeUsage.COMMON, false, null, 7));
                if (!AbstractC2018c.j(abstractC2037wL)) {
                    AbstractC2037w abstractC2037wB = abstractC2037wL;
                    int i3 = 0;
                    while (p152lc.i.x(abstractC2037wB)) {
                        abstractC2037wB = ((N) kotlin.collections.s.T0(abstractC2037wB.p())).b();
                        i3++;
                    }
                    InterfaceC1966g interfaceC1966gA = abstractC2037wB.s().a();
                    if (interfaceC1966gA instanceof InterfaceC1964e) {
                        kotlin.reflect.jvm.internal.impl.name.b bVarF = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.f(interfaceC1966gA);
                        return bVarF == null ? new kotlin.reflect.jvm.internal.impl.resolve.constants.u(new kotlin.reflect.jvm.internal.impl.resolve.constants.r(abstractC2037wL)) : new kotlin.reflect.jvm.internal.impl.resolve.constants.u(bVarF, i3);
                    }
                    if (interfaceC1966gA instanceof kotlin.reflect.jvm.internal.impl.descriptors.Q) {
                        kotlin.reflect.jvm.internal.impl.name.c cVarG = p152lc.n.f35724a.g();
                        kotlin.reflect.jvm.internal.impl.name.c cVarE = cVarG.e();
                        kotlin.reflect.jvm.internal.impl.name.h hVarF = cVarG.f();
                        kotlin.jvm.internal.h.f(hVarF, "shortName(...)");
                        return new kotlin.reflect.jvm.internal.impl.resolve.constants.u(new kotlin.reflect.jvm.internal.impl.name.b(cVarE, hVarF), 0);
                    }
                }
            }
        }
        return null;
    }

    @Override // p177nc.b
    public final AbstractC2037w getType() {
        return (kotlin.reflect.jvm.internal.impl.types.A) ve.a.G(this.f34212d, f34209h[1]);
    }

    public final String toString() {
        return kotlin.reflect.jvm.internal.impl.renderer.i.c.w(this, null);
    }
}
