package kotlin.reflect.jvm.internal;

import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.reflect.InterfaceC1944d;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import p201pc.C2178k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class A extends D implements InterfaceC1944d, r0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f33918d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f33919b;
    public final Object c;

    public A(Class jClass) {
        kotlin.jvm.internal.h.g(jClass, "jClass");
        this.f33919b = jClass;
        this.c = kotlin.d.c(LazyThreadSafetyMode.PUBLICATION, new C2046s(this, 0));
    }

    public static C2178k p(kotlin.reflect.jvm.internal.impl.name.b bVar, p224rc.e eVar) {
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.l lVar = eVar.f37537a;
        kotlin.reflect.jvm.internal.impl.builtins.jvm.n nVar = new kotlin.reflect.jvm.internal.impl.builtins.jvm.n(lVar.f34750b, bVar.f34441a, 1);
        kotlin.reflect.jvm.internal.impl.name.h hVarF = bVar.f();
        Modality modality = Modality.FINAL;
        ClassKind classKind = ClassKind.CLASS;
        List listH = kotlin.reflect.full.a.H(lVar.f34750b.f().j("Any").l());
        kotlin.reflect.jvm.internal.impl.storage.k kVar = lVar.f34749a;
        C2178k c2178k = new C2178k(nVar, hVarF, modality, classKind, listH, kVar);
        c2178k.p(new C2053z(kVar, c2178k), EmptySet.INSTANCE, null);
        return c2178k;
    }

    public static Collection y() {
        throw null;
    }

    @Override // kotlin.jvm.internal.c
    public final Class a() {
        return this.f33919b;
    }

    @Override // kotlin.reflect.InterfaceC1944d
    public final boolean e() {
        return z().e();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof A) && ve.a.D(this).equals(ve.a.D((InterfaceC1944d) obj));
    }

    @Override // kotlin.reflect.jvm.internal.D
    public final Collection f() {
        InterfaceC1964e interfaceC1964eZ = z();
        if (interfaceC1964eZ.getKind() == ClassKind.INTERFACE || interfaceC1964eZ.getKind() == ClassKind.OBJECT) {
            return EmptyList.INSTANCE;
        }
        Collection collectionZ = interfaceC1964eZ.z();
        kotlin.jvm.internal.h.f(collectionZ, "getConstructors(...)");
        return collectionZ;
    }

    @Override // kotlin.reflect.jvm.internal.D
    public final Collection g(kotlin.reflect.jvm.internal.impl.name.h hVar) {
        Lc.n nVarM = z().l().M();
        NoLookupLocation noLookupLocation = NoLookupLocation.FROM_REFLECTION;
        Collection collectionE = nVarM.e(hVar, noLookupLocation);
        Lc.n nVarT0 = z().t0();
        kotlin.jvm.internal.h.f(nVarT0, "getStaticScope(...)");
        return kotlin.collections.s.P0(nVarT0.e(hVar, noLookupLocation), collectionE);
    }

    @Override // kotlin.reflect.InterfaceC1942b
    public final List getAnnotations() {
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.D
    public final kotlin.reflect.jvm.internal.impl.descriptors.J h(int i3) {
        Class<?> declaringClass;
        Class cls = this.f33919b;
        if (cls.getSimpleName().equals("DefaultImpls") && (declaringClass = cls.getDeclaringClass()) != null && declaringClass.isInterface()) {
            return ((A) ve.a.F(declaringClass)).h(i3);
        }
        InterfaceC1964e interfaceC1964eZ = z();
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j jVar = interfaceC1964eZ instanceof kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j ? (kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j) interfaceC1964eZ : null;
        if (jVar != null) {
            ProtoBuf$Class protoBuf$Class = jVar.f34684e;
            kotlin.reflect.jvm.internal.impl.protobuf.p classLocalVariable = Ec.e.j;
            kotlin.jvm.internal.h.f(classLocalVariable, "classLocalVariable");
            kotlin.jvm.internal.h.g(protoBuf$Class, "<this>");
            ProtoBuf$Property protoBuf$Property = (ProtoBuf$Property) (i3 < protoBuf$Class.getExtensionCount(classLocalVariable) ? protoBuf$Class.getExtension(classLocalVariable, i3) : null);
            if (protoBuf$Property != null) {
                com.ugreen.iot.ui.dialog.w wVar = jVar.f34689l;
                return (kotlin.reflect.jvm.internal.impl.descriptors.J) A0.f(this.f33919b, protoBuf$Property, (Dc.f) wVar.f28655b, (G1.d) wVar.f28656d, jVar.f34685f, KClassImpl$getLocalProperty$2$1$1.INSTANCE);
            }
        }
        return null;
    }

    public final int hashCode() {
        return ve.a.D(this).hashCode();
    }

    @Override // kotlin.reflect.InterfaceC1944d
    public final boolean isAbstract() {
        return z().o() == Modality.ABSTRACT;
    }

    @Override // kotlin.reflect.jvm.internal.D
    public final Collection k(kotlin.reflect.jvm.internal.impl.name.h hVar) {
        Lc.n nVarM = z().l().M();
        NoLookupLocation noLookupLocation = NoLookupLocation.FROM_REFLECTION;
        Collection collectionC = nVarM.c(hVar, noLookupLocation);
        Lc.n nVarT0 = z().t0();
        kotlin.jvm.internal.h.f(nVarT0, "getStaticScope(...)");
        return kotlin.collections.s.P0(nVarT0.c(hVar, noLookupLocation), collectionC);
    }

    @Override // kotlin.reflect.InterfaceC1944d
    public final boolean q() {
        return z().q();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.InterfaceC1944d
    public final List r() {
        t0 t0Var = ((C2051x) this.c.getValue()).f34965h;
        kotlin.reflect.y yVar = C2051x.f34960o[7];
        Object objInvoke = t0Var.invoke();
        kotlin.jvm.internal.h.f(objInvoke, "getValue(...)");
        return (List) objInvoke;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.InterfaceC1944d
    public final Object s() {
        return ((C2051x) this.c.getValue()).f34964g.getValue();
    }

    @Override // kotlin.reflect.InterfaceC1944d
    public final boolean t() {
        return z().o() == Modality.SEALED;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("class ");
        kotlin.reflect.jvm.internal.impl.name.b bVarX = x();
        kotlin.reflect.jvm.internal.impl.name.c cVar = bVarX.f34441a;
        String strConcat = cVar.d() ? "" : cVar.b().concat(".");
        sb2.append(strConcat + kotlin.text.x.r0('.', bVarX.f34442b.b(), '$'));
        return sb2.toString();
    }

    @Override // kotlin.reflect.InterfaceC1944d
    public final boolean u(Object obj) {
        List list = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.f34101a;
        Class cls = this.f33919b;
        kotlin.jvm.internal.h.g(cls, "<this>");
        Integer num = (Integer) kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.f34103d.get(cls);
        if (num != null) {
            return kotlin.jvm.internal.n.f(num.intValue(), obj);
        }
        Class cls2 = (Class) kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.c.get(cls);
        if (cls2 != null) {
            cls = cls2;
        }
        return cls.isInstance(obj);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.InterfaceC1944d
    public final String v() {
        t0 t0Var = ((C2051x) this.c.getValue()).f34962e;
        kotlin.reflect.y yVar = C2051x.f34960o[3];
        return (String) t0Var.invoke();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.InterfaceC1944d
    public final String w() {
        t0 t0Var = ((C2051x) this.c.getValue()).f34961d;
        kotlin.reflect.y yVar = C2051x.f34960o[2];
        return (String) t0Var.invoke();
    }

    public final kotlin.reflect.jvm.internal.impl.name.b x() {
        PrimitiveType primitiveType;
        kotlin.reflect.jvm.internal.impl.name.b bVar = y0.f34972a;
        Class klass = this.f33919b;
        kotlin.jvm.internal.h.g(klass, "klass");
        if (klass.isArray()) {
            Class<?> componentType = klass.getComponentType();
            kotlin.jvm.internal.h.f(componentType, "getComponentType(...)");
            primitiveType = componentType.isPrimitive() ? JvmPrimitiveType.get(componentType.getSimpleName()).getPrimitiveType() : null;
            if (primitiveType != null) {
                return new kotlin.reflect.jvm.internal.impl.name.b(p152lc.o.f35757l, primitiveType.getArrayTypeName());
            }
            kotlin.reflect.jvm.internal.impl.name.c cVarG = p152lc.n.f35733g.g();
            kotlin.reflect.jvm.internal.impl.name.c cVarE = cVarG.e();
            kotlin.reflect.jvm.internal.impl.name.h hVarF = cVarG.f();
            kotlin.jvm.internal.h.f(hVarF, "shortName(...)");
            return new kotlin.reflect.jvm.internal.impl.name.b(cVarE, hVarF);
        }
        if (klass.equals(Void.TYPE)) {
            return y0.f34972a;
        }
        primitiveType = klass.isPrimitive() ? JvmPrimitiveType.get(klass.getSimpleName()).getPrimitiveType() : null;
        if (primitiveType != null) {
            return new kotlin.reflect.jvm.internal.impl.name.b(p152lc.o.f35757l, primitiveType.getTypeName());
        }
        kotlin.reflect.jvm.internal.impl.name.b bVarA = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.a(klass);
        if (!bVarA.c) {
            String str = kotlin.reflect.jvm.internal.impl.builtins.jvm.d.f33999a;
            kotlin.reflect.jvm.internal.impl.name.c fqName = bVarA.a();
            kotlin.jvm.internal.h.g(fqName, "fqName");
            kotlin.reflect.jvm.internal.impl.name.b bVar2 = (kotlin.reflect.jvm.internal.impl.name.b) kotlin.reflect.jvm.internal.impl.builtins.jvm.d.f34005h.get(fqName.i());
            if (bVar2 != null) {
                return bVar2;
            }
        }
        return bVarA;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    public final InterfaceC1964e z() {
        return ((C2051x) this.c.getValue()).a();
    }
}
