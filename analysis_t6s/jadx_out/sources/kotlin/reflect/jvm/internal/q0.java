package kotlin.reflect.jvm.internal;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KVariance;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class q0 implements kotlin.reflect.A {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ kotlin.reflect.y[] f34938d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.descriptors.Q f34939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t0 f34940b = com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new Hc.d(this, 10));
    public final r0 c;

    static {
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        f34938d = new kotlin.reflect.y[]{lVar.h(new PropertyReference1Impl(lVar.b(q0.class), "upperBounds", "getUpperBounds()Ljava/util/List;"))};
    }

    public q0(r0 r0Var, kotlin.reflect.jvm.internal.impl.descriptors.Q q3) {
        Class cls;
        A aB;
        Object objQ0;
        this.f34939a = q3;
        if (r0Var == null) {
            InterfaceC1969j interfaceC1969jG = q3.g();
            kotlin.jvm.internal.h.f(interfaceC1969jG, "getContainingDeclaration(...)");
            if (interfaceC1969jG instanceof InterfaceC1964e) {
                objQ0 = b((InterfaceC1964e) interfaceC1969jG);
            } else {
                if (!(interfaceC1969jG instanceof InterfaceC1962c)) {
                    throw new KotlinReflectionInternalError("Unknown type parameter container: " + interfaceC1969jG);
                }
                InterfaceC1969j interfaceC1969jG2 = ((InterfaceC1962c) interfaceC1969jG).g();
                kotlin.jvm.internal.h.f(interfaceC1969jG2, "getContainingDeclaration(...)");
                if (interfaceC1969jG2 instanceof InterfaceC1964e) {
                    aB = b((InterfaceC1964e) interfaceC1969jG2);
                } else {
                    kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.l lVar = interfaceC1969jG instanceof kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.l ? (kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.l) interfaceC1969jG : null;
                    if (lVar == null) {
                        throw new KotlinReflectionInternalError("Non-class callable descriptor must be deserialized: " + interfaceC1969jG);
                    }
                    kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.k kVarP = lVar.P();
                    kotlin.reflect.jvm.internal.impl.load.kotlin.k kVar = kVarP instanceof kotlin.reflect.jvm.internal.impl.load.kotlin.k ? (kotlin.reflect.jvm.internal.impl.load.kotlin.k) kVarP : null;
                    p224rc.b bVar = kVar != null ? kVar.c : null;
                    p224rc.b bVar2 = bVar instanceof p224rc.b ? bVar : null;
                    if (bVar2 == null || (cls = bVar2.f37533a) == null) {
                        throw new KotlinReflectionInternalError("Container of deserialized member is not resolved: " + lVar);
                    }
                    aB = (A) ve.a.F(cls);
                }
                objQ0 = interfaceC1969jG.q0(new com.swmansion.rnscreens.Y(aB, 19), kotlin.m.f33901a);
            }
            r0Var = (r0) objQ0;
        }
        this.c = r0Var;
    }

    public static A b(InterfaceC1964e interfaceC1964e) {
        Class clsK = A0.k(interfaceC1964e);
        A a2 = (A) (clsK != null ? ve.a.F(clsK) : null);
        if (a2 != null) {
            return a2;
        }
        throw new KotlinReflectionInternalError("Type parameter container is not resolved: " + interfaceC1964e.g());
    }

    public final String a() {
        String strB = this.f34939a.getName().b();
        kotlin.jvm.internal.h.f(strB, "asString(...)");
        return strB;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return kotlin.jvm.internal.h.b(this.c, q0Var.c) && a().equals(q0Var.a());
    }

    public final int hashCode() {
        return a().hashCode() + (this.c.hashCode() * 31);
    }

    public final String toString() {
        KVariance kVariance;
        StringBuilder sb2 = new StringBuilder();
        int i3 = p0.f34935a[this.f34939a.F().ordinal()];
        if (i3 == 1) {
            kVariance = KVariance.INVARIANT;
        } else if (i3 == 2) {
            kVariance = KVariance.IN;
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            kVariance = KVariance.OUT;
        }
        int i10 = kotlin.jvm.internal.o.f33898a[kVariance.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                sb2.append("in ");
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                sb2.append("out ");
            }
        }
        sb2.append(a());
        return sb2.toString();
    }
}
