package kotlin.reflect.jvm.internal;

import java.lang.reflect.Array;
import java.util.List;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC1945e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import p129jc.C1905b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o0 implements kotlin.jvm.internal.i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ kotlin.reflect.y[] f34929e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2037w f34930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t0 f34931b;
    public final t0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t0 f34932d;

    static {
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        f34929e = new kotlin.reflect.y[]{lVar.h(new PropertyReference1Impl(lVar.b(o0.class), "classifier", "getClassifier()Lkotlin/reflect/KClassifier;")), lVar.h(new PropertyReference1Impl(lVar.b(o0.class), "arguments", "getArguments()Ljava/util/List;"))};
    }

    public o0(AbstractC2037w type, p051dc.a aVar) {
        kotlin.jvm.internal.h.g(type, "type");
        this.f34930a = type;
        t0 t0Var = aVar instanceof t0 ? (t0) aVar : null;
        this.f34931b = t0Var == null ? aVar != null ? com.ugreen.unisdk.h6magic.custom.ota.a.S(null, aVar) : null : t0Var;
        this.c = com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new l0(this, 0));
        this.f34932d = com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new C1905b(2, this, aVar));
    }

    public final InterfaceC1945e a(AbstractC2037w abstractC2037w) {
        AbstractC2037w abstractC2037wB;
        InterfaceC1966g interfaceC1966gA = abstractC2037w.s().a();
        if (interfaceC1966gA instanceof InterfaceC1964e) {
            Class clsK = A0.k((InterfaceC1964e) interfaceC1966gA);
            if (clsK != null) {
                if (!clsK.isArray()) {
                    if (kotlin.reflect.jvm.internal.impl.types.U.e(abstractC2037w)) {
                        return new A(clsK);
                    }
                    Class cls = (Class) kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.f34102b.get(clsK);
                    if (cls != null) {
                        clsK = cls;
                    }
                    return new A(clsK);
                }
                kotlin.reflect.jvm.internal.impl.types.N n6 = (kotlin.reflect.jvm.internal.impl.types.N) kotlin.collections.s.V0(abstractC2037w.p());
                if (n6 == null || (abstractC2037wB = n6.b()) == null) {
                    return new A(clsK);
                }
                InterfaceC1945e interfaceC1945eA = a(abstractC2037wB);
                if (interfaceC1945eA != null) {
                    return new A(Array.newInstance((Class<?>) ve.a.C(kotlin.reflect.jvm.a.d(interfaceC1945eA)), 0).getClass());
                }
                throw new KotlinReflectionInternalError("Cannot determine classifier for array element type: " + this);
            }
        } else {
            if (interfaceC1966gA instanceof kotlin.reflect.jvm.internal.impl.descriptors.Q) {
                return new q0(null, (kotlin.reflect.jvm.internal.impl.descriptors.Q) interfaceC1966gA);
            }
            if (interfaceC1966gA instanceof kotlin.reflect.jvm.internal.impl.descriptors.P) {
                throw new NotImplementedError("An operation is not implemented: Type alias classifiers are not yet supported");
            }
        }
        return null;
    }

    public final List b() {
        kotlin.reflect.y yVar = f34929e[1];
        Object objInvoke = this.f34932d.invoke();
        kotlin.jvm.internal.h.f(objInvoke, "getValue(...)");
        return (List) objInvoke;
    }

    public final InterfaceC1945e c() {
        kotlin.reflect.y yVar = f34929e[0];
        return (InterfaceC1945e) this.c.invoke();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return kotlin.jvm.internal.h.b(this.f34930a, o0Var.f34930a) && kotlin.jvm.internal.h.b(c(), o0Var.c()) && b().equals(o0Var.b());
    }

    @Override // kotlin.reflect.InterfaceC1942b
    public final List getAnnotations() {
        throw null;
    }

    public final int hashCode() {
        int iHashCode = this.f34930a.hashCode() * 31;
        InterfaceC1945e interfaceC1945eC = c();
        return b().hashCode() + ((iHashCode + (interfaceC1945eC != null ? interfaceC1945eC.hashCode() : 0)) * 31);
    }

    public final String toString() {
        kotlin.reflect.jvm.internal.impl.renderer.i iVar = x0.f34970a;
        return x0.d(this.f34930a);
    }
}
