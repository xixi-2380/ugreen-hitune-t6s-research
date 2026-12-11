package kotlin.reflect.jvm;

import Fc.g;
import Fc.j;
import G1.d;
import java.io.ByteArrayInputStream;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.s;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.k;
import kotlin.reflect.A;
import kotlin.reflect.G;
import kotlin.reflect.InterfaceC1943c;
import kotlin.reflect.InterfaceC1944d;
import kotlin.reflect.InterfaceC1945e;
import kotlin.reflect.InterfaceC1947g;
import kotlin.reflect.InterfaceC1948h;
import kotlin.reflect.jvm.internal.A0;
import kotlin.reflect.jvm.internal.C1954d;
import kotlin.reflect.jvm.internal.F;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable;
import kotlin.reflect.jvm.internal.impl.protobuf.C2002h;
import kotlin.reflect.jvm.internal.k0;
import kotlin.reflect.jvm.internal.o0;
import kotlin.reflect.jvm.internal.q0;
import kotlin.reflect.jvm.internal.r;
import kotlin.reflect.jvm.internal.t0;
import kotlin.reflect.o;
import kotlin.reflect.y;
import kotlin.reflect.z;
import p129jc.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, kotlin.Lazy] */
    public static final Field a(y yVar) {
        h.g(yVar, "<this>");
        k0 k0VarC = A0.c(yVar);
        if (k0VarC != null) {
            return (Field) k0VarC.k.getValue();
        }
        return null;
    }

    public static final Method b(InterfaceC1947g interfaceC1947g) {
        f fVarC;
        h.g(interfaceC1947g, "<this>");
        r rVarA = A0.a(interfaceC1947g);
        Member memberB = (rVarA == null || (fVarC = rVarA.c()) == null) ? null : fVarC.b();
        if (memberB instanceof Method) {
            return (Method) memberB;
        }
        return null;
    }

    public static final Type c(z zVar) {
        h.g(zVar, "<this>");
        t0 t0Var = ((o0) zVar).f34931b;
        Type type = t0Var != null ? (Type) t0Var.invoke() : null;
        if (type != null) {
            return type;
        }
        if (zVar instanceof i) {
            t0 t0Var2 = ((o0) ((i) zVar)).f34931b;
            Type type2 = t0Var2 != null ? (Type) t0Var2.invoke() : null;
            if (type2 != null) {
                return type2;
            }
        }
        return G.c(zVar, false);
    }

    public static final InterfaceC1944d d(InterfaceC1945e interfaceC1945e) {
        Object obj;
        if (interfaceC1945e instanceof InterfaceC1944d) {
            return (InterfaceC1944d) interfaceC1945e;
        }
        if (!(interfaceC1945e instanceof A)) {
            throw new KotlinReflectionInternalError("Cannot calculate JVM erasure for type: " + interfaceC1945e);
        }
        t0 t0Var = ((q0) ((A) interfaceC1945e)).f34940b;
        y yVar = q0.f34938d[0];
        Object objInvoke = t0Var.invoke();
        h.f(objInvoke, "getValue(...)");
        List list = (List) objInvoke;
        Iterator it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            z zVar = (z) next;
            h.e(zVar, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
            InterfaceC1966g interfaceC1966gA = ((o0) zVar).f34930a.s().a();
            InterfaceC1964e interfaceC1964e = interfaceC1966gA instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1966gA : null;
            if (interfaceC1964e != null && interfaceC1964e.getKind() != ClassKind.INTERFACE && interfaceC1964e.getKind() != ClassKind.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        z zVar2 = (z) obj;
        if (zVar2 == null) {
            zVar2 = (z) s.E0(list);
        }
        return zVar2 != null ? e(zVar2) : k.f33897a.b(Object.class);
    }

    public static final InterfaceC1944d e(z zVar) {
        h.g(zVar, "<this>");
        InterfaceC1945e interfaceC1945eC = ((o0) zVar).c();
        if (interfaceC1945eC != null) {
            return d(interfaceC1945eC);
        }
        throw new KotlinReflectionInternalError("Cannot calculate JVM erasure for type: " + zVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean f(k0 k0Var) {
        if (k0Var instanceof o) {
            Field fieldA = a(k0Var);
            if (!(fieldA != null ? fieldA.isAccessible() : true)) {
                return false;
            }
            Method methodB = b(k0Var.getGetter());
            if (!(methodB != null ? methodB.isAccessible() : true)) {
                return false;
            }
            Method methodB2 = b(((o) k0Var).getSetter());
            if (!(methodB2 != null ? methodB2.isAccessible() : true)) {
                return false;
            }
        } else {
            Field fieldA2 = a(k0Var);
            if (!(fieldA2 != null ? fieldA2.isAccessible() : true)) {
                return false;
            }
            Method methodB3 = b(k0Var.getGetter());
            if (!(methodB3 != null ? methodB3.isAccessible() : true)) {
                return false;
            }
        }
        return true;
    }

    public static final F g(kotlin.a aVar) {
        Metadata metadata = (Metadata) aVar.getClass().getAnnotation(Metadata.class);
        if (metadata != null) {
            String[] strArrD1 = metadata.d1();
            if (strArrD1.length == 0) {
                strArrD1 = null;
            }
            if (strArrD1 != null) {
                String[] strings = metadata.d2();
                C2002h c2002h = j.f2085a;
                h.g(strings, "strings");
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Fc.a.a(strArrD1));
                C2002h c2002h2 = j.f2085a;
                Pair pair = new Pair(j.g(byteArrayInputStream, strings), ProtoBuf$Function.parseFrom(byteArrayInputStream, j.f2085a));
                g gVar = (g) pair.component1();
                ProtoBuf$Function protoBuf$Function = (ProtoBuf$Function) pair.component2();
                Fc.f fVar = new Fc.f(metadata.mv(), (metadata.xi() & 8) != 0);
                Class<?> cls = aVar.getClass();
                ProtoBuf$TypeTable typeTable = protoBuf$Function.getTypeTable();
                h.f(typeTable, "getTypeTable(...)");
                return new F(C1954d.f33977b, (L) A0.f(cls, protoBuf$Function, gVar, new d(typeTable), fVar, ReflectLambdaKt$reflect$descriptor$1.INSTANCE));
            }
        }
        return null;
    }

    public static final void h(InterfaceC1943c interfaceC1943c) {
        f fVarC;
        f fVarF;
        if (interfaceC1943c instanceof o) {
            y yVar = (y) interfaceC1943c;
            Field fieldA = a(yVar);
            if (fieldA != null) {
                fieldA.setAccessible(true);
            }
            Method methodB = b(yVar.getGetter());
            if (methodB != null) {
                methodB.setAccessible(true);
            }
            Method methodB2 = b(((o) interfaceC1943c).getSetter());
            if (methodB2 != null) {
                methodB2.setAccessible(true);
                return;
            }
            return;
        }
        if (interfaceC1943c instanceof y) {
            y yVar2 = (y) interfaceC1943c;
            Field fieldA2 = a(yVar2);
            if (fieldA2 != null) {
                fieldA2.setAccessible(true);
            }
            Method methodB3 = b(yVar2.getGetter());
            if (methodB3 != null) {
                methodB3.setAccessible(true);
                return;
            }
            return;
        }
        if (interfaceC1943c instanceof kotlin.reflect.r) {
            Field fieldA3 = a(((kotlin.reflect.r) interfaceC1943c).a());
            if (fieldA3 != null) {
                fieldA3.setAccessible(true);
            }
            Method methodB4 = b((InterfaceC1947g) interfaceC1943c);
            if (methodB4 != null) {
                methodB4.setAccessible(true);
                return;
            }
            return;
        }
        if (interfaceC1943c instanceof InterfaceC1948h) {
            Field fieldA4 = a(((InterfaceC1948h) interfaceC1943c).a());
            if (fieldA4 != null) {
                fieldA4.setAccessible(true);
            }
            Method methodB5 = b((InterfaceC1947g) interfaceC1943c);
            if (methodB5 != null) {
                methodB5.setAccessible(true);
                return;
            }
            return;
        }
        if (!(interfaceC1943c instanceof InterfaceC1947g)) {
            throw new UnsupportedOperationException("Unknown callable: " + interfaceC1943c + " (" + interfaceC1943c.getClass() + ')');
        }
        InterfaceC1947g interfaceC1947g = (InterfaceC1947g) interfaceC1943c;
        Method methodB6 = b(interfaceC1947g);
        if (methodB6 != null) {
            methodB6.setAccessible(true);
        }
        r rVarA = A0.a(interfaceC1943c);
        Object objB = (rVarA == null || (fVarF = rVarA.f()) == null) ? null : fVarF.b();
        AccessibleObject accessibleObject = objB instanceof AccessibleObject ? (AccessibleObject) objB : null;
        if (accessibleObject != null) {
            accessibleObject.setAccessible(true);
        }
        r rVarA2 = A0.a(interfaceC1947g);
        Member memberB = (rVarA2 == null || (fVarC = rVarA2.c()) == null) ? null : fVarC.b();
        Constructor constructor = memberB instanceof Constructor ? (Constructor) memberB : null;
        if (constructor != null) {
            constructor.setAccessible(true);
        }
    }
}
