package kotlin.reflect.jvm.internal;

import java.lang.reflect.Method;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1968i;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature;
import kotlin.reflect.jvm.internal.impl.protobuf.C2002h;
import p201pc.AbstractC2180m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.b f34972a;

    static {
        kotlin.reflect.jvm.internal.impl.name.c cVar = new kotlin.reflect.jvm.internal.impl.name.c("java.lang.Void");
        kotlin.reflect.jvm.internal.impl.name.c cVarE = cVar.e();
        kotlin.reflect.jvm.internal.impl.name.h hVarF = cVar.f();
        kotlin.jvm.internal.h.f(hVarF, "shortName(...)");
        f34972a = new kotlin.reflect.jvm.internal.impl.name.b(cVarE, hVarF);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C2038j a(InterfaceC1977s interfaceC1977s) {
        String strC = J.c.C(interfaceC1977s);
        if (strC == null) {
            if (interfaceC1977s instanceof p201pc.H) {
                String strB = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.k(interfaceC1977s).getName().b();
                kotlin.jvm.internal.h.f(strB, "asString(...)");
                strC = kotlin.reflect.jvm.internal.impl.load.java.u.a(strB);
            } else if (interfaceC1977s instanceof p201pc.I) {
                String strB2 = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.k(interfaceC1977s).getName().b();
                kotlin.jvm.internal.h.f(strB2, "asString(...)");
                strC = kotlin.reflect.jvm.internal.impl.load.java.u.b(strB2);
            } else {
                strC = ((AbstractC2180m) interfaceC1977s).getName().b();
                kotlin.jvm.internal.h.f(strC, "asString(...)");
            }
        }
        return new C2038j(new Fc.e(strC, com.th3rdwave.safeareacontext.g.l(interfaceC1977s, 1)));
    }

    public static com.facebook.imagepipeline.nativecode.b b(kotlin.reflect.jvm.internal.impl.descriptors.J possiblyOverriddenProperty) {
        kotlin.jvm.internal.h.g(possiblyOverriddenProperty, "possiblyOverriddenProperty");
        kotlin.reflect.jvm.internal.impl.descriptors.J jA = ((kotlin.reflect.jvm.internal.impl.descriptors.J) Gc.e.t(possiblyOverriddenProperty)).a();
        kotlin.jvm.internal.h.f(jA, "getOriginal(...)");
        if (jA instanceof kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.r) {
            kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.r rVar = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.r) jA;
            ProtoBuf$Property protoBuf$Property = rVar.f34719B;
            kotlin.reflect.jvm.internal.impl.protobuf.p propertySignature = Ec.e.f1414d;
            kotlin.jvm.internal.h.f(propertySignature, "propertySignature");
            JvmProtoBuf$JvmPropertySignature jvmProtoBuf$JvmPropertySignature = (JvmProtoBuf$JvmPropertySignature) Dc.i.a(protoBuf$Property, propertySignature);
            if (jvmProtoBuf$JvmPropertySignature != null) {
                return new C2041m(jA, protoBuf$Property, jvmProtoBuf$JvmPropertySignature, rVar.f34720C, rVar.f34721D);
            }
        } else if (jA instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.f) {
            kotlin.reflect.jvm.internal.impl.load.java.descriptors.f fVar = (kotlin.reflect.jvm.internal.impl.load.java.descriptors.f) jA;
            kotlin.reflect.jvm.internal.impl.descriptors.M mB = fVar.b();
            p224rc.f fVar2 = mB instanceof p224rc.f ? (p224rc.f) mB : null;
            kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.n nVar = fVar2 != null ? fVar2.f37539a : null;
            if (nVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.p) {
                return new C2039k(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.p) nVar).f34116a);
            }
            if (!(nVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s)) {
                throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java field " + jA + " (source = " + nVar + ')');
            }
            Method method = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s) nVar).f34118a;
            p201pc.I i3 = fVar.f37205y;
            kotlin.reflect.jvm.internal.impl.descriptors.M mB2 = i3 != null ? i3.b() : null;
            p224rc.f fVar3 = mB2 instanceof p224rc.f ? (p224rc.f) mB2 : null;
            kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.n nVar2 = fVar3 != null ? fVar3.f37539a : null;
            kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s sVar = nVar2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s ? (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s) nVar2 : null;
            return new C2040l(method, sVar != null ? sVar.f34118a : null);
        }
        p201pc.H getter = jA.getGetter();
        kotlin.jvm.internal.h.d(getter);
        C2038j c2038jA = a(getter);
        p201pc.I setter = jA.getSetter();
        return new C2042n(c2038jA, setter != null ? a(setter) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static com.bumptech.glide.e c(InterfaceC1977s possiblySubstitutedFunction) {
        kotlin.jvm.internal.h.g(possiblySubstitutedFunction, "possiblySubstitutedFunction");
        InterfaceC1977s interfaceC1977sA = ((InterfaceC1977s) Gc.e.t(possiblySubstitutedFunction)).a();
        kotlin.jvm.internal.h.f(interfaceC1977sA, "getOriginal(...)");
        if (!(interfaceC1977sA instanceof kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.b)) {
            if (interfaceC1977sA instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.e) {
                kotlin.reflect.jvm.internal.impl.descriptors.M mB = ((kotlin.reflect.jvm.internal.impl.load.java.descriptors.e) interfaceC1977sA).b();
                p224rc.f fVar = mB instanceof p224rc.f ? (p224rc.f) mB : null;
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.n nVar = fVar != null ? fVar.f37539a : null;
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s sVar = nVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s ? (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s) nVar : null;
                if (sVar != null) {
                    return new C1958h(sVar.f34118a);
                }
                throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java method " + interfaceC1977sA);
            }
            if (!(interfaceC1977sA instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.b)) {
                AbstractC2180m abstractC2180m = (AbstractC2180m) interfaceC1977sA;
                if ((abstractC2180m.getName().equals(p152lc.o.c) && Gc.p.n(interfaceC1977sA)) || ((abstractC2180m.getName().equals(p152lc.o.f35749a) && Gc.p.n(interfaceC1977sA)) || (kotlin.jvm.internal.h.b(abstractC2180m.getName(), kotlin.reflect.jvm.internal.impl.builtins.jvm.a.f33995e) && interfaceC1977sA.N().isEmpty()))) {
                    return a(interfaceC1977sA);
                }
                throw new KotlinReflectionInternalError("Unknown origin of " + interfaceC1977sA + " (" + interfaceC1977sA.getClass() + ')');
            }
            kotlin.reflect.jvm.internal.impl.descriptors.M mB2 = ((kotlin.reflect.jvm.internal.impl.load.java.descriptors.b) interfaceC1977sA).b();
            p224rc.f fVar2 = mB2 instanceof p224rc.f ? (p224rc.f) mB2 : null;
            Object obj = fVar2 != null ? fVar2.f37539a : null;
            if (obj instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.m) {
                return new C1957g(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.m) obj).f34114a);
            }
            if (obj instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j) {
                Class cls = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j) obj).f34110a;
                if (cls.isAnnotation()) {
                    return new C1956f(cls);
                }
            }
            throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java constructor " + interfaceC1977sA + " (" + obj + ')');
        }
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.l lVar = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.l) interfaceC1977sA;
        kotlin.reflect.jvm.internal.impl.protobuf.y yVarN0 = lVar.n0();
        if (yVarN0 instanceof ProtoBuf$Function) {
            C2002h c2002h = Fc.j.f2085a;
            Fc.e eVarC = Fc.j.c((ProtoBuf$Function) yVarN0, lVar.O(), lVar.L());
            if (eVarC != null) {
                return new C2038j(eVarC);
            }
        }
        if (yVarN0 instanceof ProtoBuf$Constructor) {
            C2002h c2002h2 = Fc.j.f2085a;
            Fc.e eVarA = Fc.j.a((ProtoBuf$Constructor) yVarN0, lVar.O(), lVar.L());
            if (eVarA != null) {
                String name = eVarA.f2076d;
                String str = eVarA.f2077e;
                InterfaceC1969j interfaceC1969jG = possiblySubstitutedFunction.g();
                kotlin.jvm.internal.h.f(interfaceC1969jG, "getContainingDeclaration(...)");
                if (Gc.g.b(interfaceC1969jG)) {
                    return new C2038j(eVarA);
                }
                InterfaceC1969j interfaceC1969jG2 = possiblySubstitutedFunction.g();
                kotlin.jvm.internal.h.f(interfaceC1969jG2, "getContainingDeclaration(...)");
                if (!Gc.g.d(interfaceC1969jG2)) {
                    return new C1959i(eVarA);
                }
                InterfaceC1968i interfaceC1968i = (InterfaceC1968i) possiblySubstitutedFunction;
                if (interfaceC1968i.j0()) {
                    if (!kotlin.jvm.internal.h.b(name, "constructor-impl") || !kotlin.text.x.m0(str, ")V", false)) {
                        throw new IllegalArgumentException(("Invalid signature: " + eVarA).toString());
                    }
                } else {
                    if (!kotlin.jvm.internal.h.b(name, "constructor-impl")) {
                        throw new IllegalArgumentException(("Invalid signature: " + eVarA).toString());
                    }
                    InterfaceC1964e interfaceC1964eK0 = interfaceC1968i.k0();
                    kotlin.jvm.internal.h.f(interfaceC1964eK0, "getConstructedClass(...)");
                    kotlin.reflect.jvm.internal.impl.name.b bVarF = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.f(interfaceC1964eK0);
                    kotlin.jvm.internal.h.d(bVarF);
                    String strB = Fc.b.b(bVarF.b());
                    if (kotlin.text.x.m0(str, ")V", false)) {
                        String desc = kotlin.text.q.U0(str, "V") + strB;
                        kotlin.jvm.internal.h.g(name, "name");
                        kotlin.jvm.internal.h.g(desc, "desc");
                        eVarA = new Fc.e(name, desc);
                    } else if (!kotlin.text.x.m0(str, strB, false)) {
                        throw new IllegalArgumentException(("Invalid signature: " + eVarA).toString());
                    }
                }
                return new C2038j(eVarA);
            }
        }
        return a(interfaceC1977sA);
    }
}
