package kotlin.reflect;

import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.o0;
import okhttp3.internal.CommonHttpUrl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class G {
    public static final String a(Type type) {
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (!cls.isArray()) {
            return cls.getName();
        }
        kotlin.sequences.j jVarZ = kotlin.sequences.m.Z(TypesJVMKt$typeToString$unwrap$1.INSTANCE, type);
        StringBuilder sb2 = new StringBuilder();
        Iterator it = jVarZ.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        sb2.append(((Class) next).getName());
        sb2.append(kotlin.text.x.q0(kotlin.sequences.m.R(jVarZ), CommonHttpUrl.PATH_SEGMENT_ENCODE_SET_URI));
        return sb2.toString();
    }

    public static final void b(InterfaceC1944d interfaceC1944d, Object obj) {
        if (interfaceC1944d.u(obj)) {
            kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
        } else {
            throw new ClassCastException("Value cannot be cast to " + interfaceC1944d.v());
        }
    }

    public static final Type c(z zVar, boolean z10) {
        o0 o0Var = (o0) zVar;
        InterfaceC1945e interfaceC1945eC = o0Var.c();
        if (interfaceC1945eC instanceof A) {
            return new E((A) interfaceC1945eC);
        }
        if (!(interfaceC1945eC instanceof InterfaceC1944d)) {
            throw new UnsupportedOperationException("Unsupported type classifier: " + o0Var);
        }
        InterfaceC1944d interfaceC1944d = (InterfaceC1944d) interfaceC1945eC;
        Class clsD = z10 ? ve.a.D(interfaceC1944d) : ve.a.C(interfaceC1944d);
        List listB = o0Var.b();
        if (listB.isEmpty()) {
            return clsD;
        }
        if (!clsD.isArray()) {
            return d(listB, clsD);
        }
        if (clsD.getComponentType().isPrimitive()) {
            return clsD;
        }
        C c = (C) kotlin.collections.s.V0(listB);
        if (c == null) {
            throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + o0Var);
        }
        KVariance kVariance = c.f33907a;
        z zVar2 = c.f33908b;
        int i3 = kVariance == null ? -1 : F.f33912a[kVariance.ordinal()];
        if (i3 == -1 || i3 == 1) {
            return clsD;
        }
        if (i3 != 2 && i3 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        kotlin.jvm.internal.h.d(zVar2);
        Type typeC = c(zVar2, false);
        return typeC instanceof Class ? clsD : new C1941a(typeC);
    }

    public static final D d(List list, Class cls) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(e((C) it.next()));
            }
            return new D(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(list));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(e((C) it2.next()));
            }
            return new D(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        D d10 = d(list.subList(length, list.size()), declaringClass);
        List listSubList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(kotlin.collections.u.h0(listSubList));
        Iterator it3 = listSubList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(e((C) it3.next()));
        }
        return new D(cls, d10, arrayList3);
    }

    public static final Type e(C c) {
        KVariance kVariance = c.f33907a;
        if (kVariance == null) {
            return H.c;
        }
        z zVar = c.f33908b;
        kotlin.jvm.internal.h.d(zVar);
        int i3 = F.f33912a[kVariance.ordinal()];
        if (i3 == 1) {
            return new H(null, c(zVar, true));
        }
        if (i3 == 2) {
            return c(zVar, true);
        }
        if (i3 == 3) {
            return new H(c(zVar, true), null);
        }
        throw new NoWhenBranchMatchedException();
    }
}
