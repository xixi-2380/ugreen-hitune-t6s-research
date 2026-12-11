package Gc;

import kotlin.reflect.jvm.internal.impl.descriptors.C1978t;
import kotlin.reflect.jvm.internal.impl.descriptors.C1983y;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.descriptors.S;
import kotlin.reflect.jvm.internal.impl.descriptors.V;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.U;
import p201pc.H;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g {
    static {
        kotlin.reflect.jvm.internal.impl.name.c cVar = new kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.JvmInline");
        cVar.e();
        kotlin.reflect.jvm.internal.impl.name.h hVarF = cVar.f();
        kotlin.jvm.internal.h.f(hVarF, "shortName(...)");
        kotlin.reflect.jvm.internal.impl.name.c.j(hVarF).d();
    }

    public static final boolean a(InterfaceC1962c interfaceC1962c) {
        S sA0;
        kotlin.jvm.internal.h.g(interfaceC1962c, "<this>");
        if (!(interfaceC1962c instanceof H)) {
            return false;
        }
        J jG1 = ((H) interfaceC1962c).G1();
        kotlin.jvm.internal.h.f(jG1, "getCorrespondingProperty(...)");
        if (jG1.V() != null) {
            return false;
        }
        InterfaceC1969j interfaceC1969jG = jG1.g();
        InterfaceC1964e interfaceC1964e = interfaceC1969jG instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1969jG : null;
        if (interfaceC1964e == null || (sA0 = interfaceC1964e.a0()) == null) {
            return false;
        }
        kotlin.reflect.jvm.internal.impl.name.h name = jG1.getName();
        kotlin.jvm.internal.h.f(name, "getName(...)");
        return sA0.a(name);
    }

    public static final boolean b(InterfaceC1969j interfaceC1969j) {
        kotlin.jvm.internal.h.g(interfaceC1969j, "<this>");
        return (interfaceC1969j instanceof InterfaceC1964e) && (((InterfaceC1964e) interfaceC1969j).a0() instanceof C1978t);
    }

    public static final boolean c(AbstractC2037w abstractC2037w) {
        kotlin.jvm.internal.h.g(abstractC2037w, "<this>");
        InterfaceC1966g interfaceC1966gA = abstractC2037w.s().a();
        if (interfaceC1966gA != null) {
            return b(interfaceC1966gA);
        }
        return false;
    }

    public static final boolean d(InterfaceC1969j interfaceC1969j) {
        kotlin.jvm.internal.h.g(interfaceC1969j, "<this>");
        return (interfaceC1969j instanceof InterfaceC1964e) && (((InterfaceC1964e) interfaceC1969j).a0() instanceof C1983y);
    }

    public static final boolean e(V v3) {
        if (v3.V() != null) {
            return false;
        }
        InterfaceC1969j interfaceC1969jG = v3.g();
        kotlin.reflect.jvm.internal.impl.name.h hVar = null;
        InterfaceC1964e interfaceC1964e = interfaceC1969jG instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1969jG : null;
        if (interfaceC1964e != null) {
            int i3 = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.f34642a;
            S sA0 = interfaceC1964e.a0();
            C1978t c1978t = sA0 instanceof C1978t ? (C1978t) sA0 : null;
            if (c1978t != null) {
                hVar = c1978t.f34129a;
            }
        }
        return kotlin.jvm.internal.h.b(hVar, v3.getName());
    }

    public static final boolean f(InterfaceC1969j interfaceC1969j) {
        kotlin.jvm.internal.h.g(interfaceC1969j, "<this>");
        return b(interfaceC1969j) || d(interfaceC1969j);
    }

    public static final boolean g(AbstractC2037w abstractC2037w) {
        InterfaceC1966g interfaceC1966gA = abstractC2037w.s().a();
        if (interfaceC1966gA != null) {
            return f(interfaceC1966gA);
        }
        return false;
    }

    public static final boolean h(AbstractC2037w abstractC2037w) {
        kotlin.jvm.internal.h.g(abstractC2037w, "<this>");
        InterfaceC1966g interfaceC1966gA = abstractC2037w.s().a();
        return (interfaceC1966gA == null || !d(interfaceC1966gA) || U.e(abstractC2037w)) ? false : true;
    }

    public static final A i(AbstractC2037w abstractC2037w) {
        kotlin.jvm.internal.h.g(abstractC2037w, "<this>");
        InterfaceC1966g interfaceC1966gA = abstractC2037w.s().a();
        InterfaceC1964e interfaceC1964e = interfaceC1966gA instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1966gA : null;
        if (interfaceC1964e != null) {
            int i3 = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.f34642a;
            S sA0 = interfaceC1964e.a0();
            C1978t c1978t = sA0 instanceof C1978t ? (C1978t) sA0 : null;
            if (c1978t != null) {
                return (A) c1978t.f34130b;
            }
        }
        return null;
    }
}
