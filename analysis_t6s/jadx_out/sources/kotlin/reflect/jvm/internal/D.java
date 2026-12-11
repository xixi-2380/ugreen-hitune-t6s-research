package kotlin.reflect.jvm.internal;

import androidx.core.view.C0896t;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class D implements kotlin.jvm.internal.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Regex f33925a = new Regex("<v#(\\d+)>");

    public static void b(ArrayList arrayList, ArrayList arrayList2, boolean z10) {
        boolean zB = kotlin.jvm.internal.h.b(kotlin.collections.s.M0(arrayList2), DefaultConstructorMarker.class);
        List listSubList = arrayList2;
        if (zB) {
            listSubList = arrayList2.subList(0, arrayList2.size() - 1);
        }
        arrayList.addAll(listSubList);
        int size = (listSubList.size() + 31) / 32;
        for (int i3 = 0; i3 < size; i3++) {
            Class TYPE = Integer.TYPE;
            kotlin.jvm.internal.h.f(TYPE, "TYPE");
            arrayList.add(TYPE);
        }
        arrayList.add(z10 ? DefaultConstructorMarker.class : Object.class);
    }

    public static Method l(Class cls, String str, Class[] clsArr, Class cls2, boolean z10) {
        Class clsF0;
        Method methodL;
        if (z10) {
            clsArr[0] = cls;
        }
        Method methodO = o(cls, str, clsArr, cls2);
        if (methodO != null) {
            return methodO;
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null && (methodL = l(superclass, str, clsArr, cls2, z10)) != null) {
            return methodL;
        }
        C0896t c0896tK = kotlin.jvm.internal.h.k(cls.getInterfaces());
        while (c0896tK.hasNext()) {
            Class cls3 = (Class) c0896tK.next();
            kotlin.jvm.internal.h.d(cls3);
            Method methodL2 = l(cls3, str, clsArr, cls2, z10);
            if (methodL2 != null) {
                return methodL2;
            }
            if (z10 && (clsF0 = J.c.f0(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.d(cls3), cls3.getName().concat("$DefaultImpls"))) != null) {
                clsArr[0] = cls3;
                Method methodO2 = o(clsF0, str, clsArr, cls2);
                if (methodO2 != null) {
                    return methodO2;
                }
            }
        }
        return null;
    }

    public static Method o(Class cls, String str, Class[] clsArr, Class cls2) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (kotlin.jvm.internal.h.b(declaredMethod.getReturnType(), cls2)) {
                return declaredMethod;
            }
            Method[] declaredMethods = cls.getDeclaredMethods();
            kotlin.jvm.internal.h.f(declaredMethods, "getDeclaredMethods(...)");
            for (Method method : declaredMethods) {
                if (kotlin.jvm.internal.h.b(method.getName(), str) && kotlin.jvm.internal.h.b(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public final Method c(String name, String desc, boolean z10) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(desc, "desc");
        if (name.equals("<init>")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (z10) {
            arrayList.add(a());
        }
        p095h3.c cVarM = m(desc, true);
        b(arrayList, (ArrayList) cVarM.f30783b, false);
        Class clsJ = j();
        String strConcat = name.concat("$default");
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        Class cls = (Class) cVarM.c;
        kotlin.jvm.internal.h.d(cls);
        return l(clsJ, strConcat, clsArr, cls, z10);
    }

    public final Method d(String name, String desc) {
        Method methodL;
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(desc, "desc");
        if (name.equals("<init>")) {
            return null;
        }
        p095h3.c cVarM = m(desc, true);
        Class[] clsArr = (Class[]) ((ArrayList) cVarM.f30783b).toArray(new Class[0]);
        Class cls = (Class) cVarM.c;
        kotlin.jvm.internal.h.d(cls);
        Method methodL2 = l(j(), name, clsArr, cls, false);
        if (methodL2 != null) {
            return methodL2;
        }
        if (!j().isInterface() || (methodL = l(Object.class, name, clsArr, cls, false)) == null) {
            return null;
        }
        return methodL;
    }

    public abstract Collection f();

    public abstract Collection g(kotlin.reflect.jvm.internal.impl.name.h hVar);

    public abstract kotlin.reflect.jvm.internal.impl.descriptors.J h(int i3);

    /* JADX WARN: Code duplicated, block: B:12:0x0050  */
    public final List i(Lc.n scope, KDeclarationContainerImpl$MemberBelonginess belonginess) {
        r rVar;
        kotlin.jvm.internal.h.g(scope, "scope");
        kotlin.jvm.internal.h.g(belonginess, "belonginess");
        C c = new C(this, 19);
        Collection<InterfaceC1969j> collectionM = p058e3.a.m(scope, null, 3);
        ArrayList arrayList = new ArrayList();
        for (InterfaceC1969j interfaceC1969j : collectionM) {
            if (interfaceC1969j instanceof InterfaceC1962c) {
                InterfaceC1962c interfaceC1962c = (InterfaceC1962c) interfaceC1969j;
                if (kotlin.jvm.internal.h.b(interfaceC1962c.getVisibility(), AbstractC1973n.f34078h) || !belonginess.accept(interfaceC1962c)) {
                    rVar = null;
                } else {
                    rVar = (r) interfaceC1969j.q0(c, kotlin.m.f33901a);
                }
            } else {
                rVar = null;
            }
            if (rVar != null) {
                arrayList.add(rVar);
            }
        }
        return kotlin.collections.s.e1(arrayList);
    }

    public Class j() {
        Class clsA = a();
        List list = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.f34101a;
        kotlin.jvm.internal.h.g(clsA, "<this>");
        Class cls = (Class) kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.c.get(clsA);
        return cls == null ? a() : cls;
    }

    public abstract Collection k(kotlin.reflect.jvm.internal.impl.name.h hVar);

    public final p095h3.c m(String str, boolean z10) {
        int iK0;
        ArrayList arrayList = new ArrayList();
        int i3 = 1;
        while (str.charAt(i3) != ')') {
            int i10 = i3;
            while (str.charAt(i10) == '[') {
                i10++;
            }
            char cCharAt = str.charAt(i10);
            if (kotlin.text.q.A0("VZCBSIFJD", cCharAt)) {
                iK0 = i10 + 1;
            } else {
                if (cCharAt != 'L') {
                    throw new KotlinReflectionInternalError("Unknown type prefix in the method signature: ".concat(str));
                }
                iK0 = kotlin.text.q.K0(str, ';', i3, 4) + 1;
            }
            arrayList.add(n(i3, iK0, str));
            i3 = iK0;
        }
        return new p095h3.c(arrayList, 29, z10 ? n(i3 + 1, str.length(), str) : null, false);
    }

    public final Class n(int i3, int i10, String str) throws ClassNotFoundException {
        char cCharAt = str.charAt(i3);
        if (cCharAt == 'F') {
            return Float.TYPE;
        }
        if (cCharAt == 'L') {
            ClassLoader classLoaderD = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.d(a());
            String strSubstring = str.substring(i3 + 1, i10 - 1);
            kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
            Class<?> clsLoadClass = classLoaderD.loadClass(kotlin.text.x.r0('/', strSubstring, '.'));
            kotlin.jvm.internal.h.f(clsLoadClass, "loadClass(...)");
            return clsLoadClass;
        }
        if (cCharAt == 'S') {
            return Short.TYPE;
        }
        if (cCharAt == 'V') {
            Class TYPE = Void.TYPE;
            kotlin.jvm.internal.h.f(TYPE, "TYPE");
            return TYPE;
        }
        if (cCharAt == 'I') {
            return Integer.TYPE;
        }
        if (cCharAt == 'J') {
            return Long.TYPE;
        }
        if (cCharAt == 'Z') {
            return Boolean.TYPE;
        }
        if (cCharAt == '[') {
            Class clsN = n(i3 + 1, i10, str);
            kotlin.reflect.jvm.internal.impl.name.c cVar = A0.f33920a;
            kotlin.jvm.internal.h.g(clsN, "<this>");
            return Array.newInstance((Class<?>) clsN, 0).getClass();
        }
        switch (cCharAt) {
            case 'B':
                return Byte.TYPE;
            case 'C':
                return Character.TYPE;
            case 'D':
                return Double.TYPE;
            default:
                throw new KotlinReflectionInternalError("Unknown type prefix in the method signature: ".concat(str));
        }
    }
}
