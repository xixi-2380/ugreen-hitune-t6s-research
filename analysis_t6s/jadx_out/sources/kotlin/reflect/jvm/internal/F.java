package kotlin.reflect.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC1947g;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import p129jc.C1905b;
import p201pc.AbstractC2180m;
import p201pc.C2176i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class F extends r implements kotlin.jvm.internal.f, InterfaceC1947g, p051dc.a, Function1, p051dc.b, p051dc.c, p051dc.d, p051dc.e, p051dc.f, p051dc.g, p051dc.h, p051dc.i, p051dc.j, p051dc.k, Function2, p051dc.l, p051dc.m, p051dc.n, p051dc.o, p051dc.p, p051dc.q, p051dc.r, p051dc.s, p051dc.t, p051dc.u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ kotlin.reflect.y[] f33928m;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final D f33929g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f33930h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f33931i;
    public final t0 j;
    public final Object k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f33932l;

    static {
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        f33928m = new kotlin.reflect.y[]{lVar.h(new PropertyReference1Impl(lVar.b(F.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;"))};
    }

    public F(D d10, String str, String str2, InterfaceC1977s interfaceC1977s, Object obj) {
        this.f33929g = d10;
        this.f33930h = str2;
        this.f33931i = obj;
        this.j = com.ugreen.unisdk.h6magic.custom.ota.a.S(interfaceC1977s, new C1905b(1, this, str));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.k = kotlin.d.c(lazyThreadSafetyMode, new E(this, 0));
        this.f33932l = kotlin.d.c(lazyThreadSafetyMode, new E(this, 1));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.jvm.internal.r
    public final p129jc.f c() {
        return (p129jc.f) this.k.getValue();
    }

    @Override // kotlin.reflect.jvm.internal.r
    public final D d() {
        return this.f33929g;
    }

    public final boolean equals(Object obj) {
        F fB = A0.b(obj);
        return fB != null && kotlin.jvm.internal.h.b(this.f33929g, fB.f33929g) && getName().equals(fB.getName()) && kotlin.jvm.internal.h.b(this.f33930h, fB.f33930h) && kotlin.jvm.internal.h.b(this.f33931i, fB.f33931i);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.jvm.internal.r
    public final p129jc.f f() {
        return (p129jc.f) this.f33932l.getValue();
    }

    @Override // kotlin.jvm.internal.f
    public final int getArity() {
        return com.bumptech.glide.c.q(c());
    }

    @Override // kotlin.reflect.InterfaceC1943c
    public final String getName() {
        String strB = ((AbstractC2180m) g()).getName().b();
        kotlin.jvm.internal.h.f(strB, "asString(...)");
        return strB;
    }

    public final int hashCode() {
        return this.f33930h.hashCode() + ((getName().hashCode() + (this.f33929g.hashCode() * 31)) * 31);
    }

    @Override // p051dc.a
    public final Object invoke() {
        return call(new Object[0]);
    }

    @Override // kotlin.reflect.InterfaceC1947g
    public final boolean isExternal() {
        return g().isExternal();
    }

    @Override // kotlin.reflect.InterfaceC1947g
    public final boolean isInfix() {
        return g().isInfix();
    }

    @Override // kotlin.reflect.InterfaceC1947g
    public final boolean isInline() {
        return g().isInline();
    }

    @Override // kotlin.reflect.InterfaceC1947g
    public final boolean isOperator() {
        return g().isOperator();
    }

    @Override // kotlin.reflect.InterfaceC1943c
    public final boolean isSuspend() {
        return g().isSuspend();
    }

    @Override // kotlin.reflect.jvm.internal.r
    public final boolean j() {
        return this.f33931i != CallableReference.NO_RECEIVER;
    }

    public final p129jc.v k(Constructor constructor, InterfaceC1977s interfaceC1977s, boolean z10) {
        Object obj = this.f33931i;
        Class<?> cls = null;
        if (!z10) {
            C2176i c2176i = interfaceC1977s instanceof C2176i ? (C2176i) interfaceC1977s : null;
            if (c2176i != null) {
                C2176i c2176i2 = c2176i;
                if (!AbstractC1973n.e(c2176i2.getVisibility())) {
                    InterfaceC1964e interfaceC1964eK0 = c2176i.k0();
                    kotlin.jvm.internal.h.f(interfaceC1964eK0, "getConstructedClass(...)");
                    if (!Gc.g.f(interfaceC1964eK0) && !Gc.e.q(c2176i.k0())) {
                        List listN = c2176i2.N();
                        kotlin.jvm.internal.h.f(listN, "getValueParameters(...)");
                        if (!listN.isEmpty()) {
                            Iterator it = listN.iterator();
                            while (it.hasNext()) {
                                AbstractC2037w type = ((p201pc.Q) ((kotlin.reflect.jvm.internal.impl.descriptors.U) it.next())).getType();
                                kotlin.jvm.internal.h.f(type, "getType(...)");
                                if (F0.a.X(type)) {
                                    if (j()) {
                                        return new p129jc.g(constructor, com.bumptech.glide.d.p(obj, g()), 0);
                                    }
                                    Class declaringClass = constructor.getDeclaringClass();
                                    kotlin.jvm.internal.h.f(declaringClass, "getDeclaringClass(...)");
                                    Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                                    kotlin.jvm.internal.h.f(genericParameterTypes, "getGenericParameterTypes(...)");
                                    return new p129jc.h(constructor, declaringClass, cls, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : kotlin.collections.p.n0(genericParameterTypes, 0, genericParameterTypes.length - 1)), 0);
                                }
                            }
                        }
                    }
                }
            }
        }
        if (j()) {
            return new p129jc.g(constructor, com.bumptech.glide.d.p(obj, g()), 1);
        }
        Class declaringClass2 = constructor.getDeclaringClass();
        kotlin.jvm.internal.h.f(declaringClass2, "getDeclaringClass(...)");
        Class declaringClass3 = constructor.getDeclaringClass();
        Class<?> declaringClass4 = declaringClass3.getDeclaringClass();
        if (declaringClass4 != null && !Modifier.isStatic(declaringClass3.getModifiers())) {
            cls = declaringClass4;
        }
        Type[] genericParameterTypes2 = constructor.getGenericParameterTypes();
        kotlin.jvm.internal.h.f(genericParameterTypes2, "getGenericParameterTypes(...)");
        return new p129jc.h(constructor, declaringClass2, cls, genericParameterTypes2, 1);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
    public final p129jc.p l(Method method) {
        if (!j()) {
            return new p129jc.u(method, false, 6, 2);
        }
        p201pc.u uVarR = g().R();
        Object objP = this.f33931i;
        if (uVarR == null || !Gc.g.c(uVarR.getType())) {
            objP = com.bumptech.glide.d.p(objP, g());
        } else {
            Class<?>[] parameterTypes = method.getParameterTypes();
            kotlin.jvm.internal.h.f(parameterTypes, "getParameterTypes(...)");
            Class cls = (Class) kotlin.collections.p.v0(parameterTypes);
            if (cls == null || !cls.isInterface()) {
                objP = com.bumptech.glide.d.p(objP, g());
            }
        }
        return new p129jc.s(method, objP);
    }

    @Override // kotlin.reflect.jvm.internal.r
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1977s g() {
        kotlin.reflect.y yVar = f33928m[0];
        Object objInvoke = this.j.invoke();
        kotlin.jvm.internal.h.f(objInvoke, "getValue(...)");
        return (InterfaceC1977s) objInvoke;
    }

    public final String toString() {
        kotlin.reflect.jvm.internal.impl.renderer.i iVar = x0.f34970a;
        return x0.b(g());
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return call(obj);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return call(obj, obj2);
    }

    @Override // p051dc.o
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return call(obj, obj2, obj3);
    }

    @Override // p051dc.p
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return call(obj, obj2, obj3, obj4);
    }

    @Override // p051dc.q
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return call(obj, obj2, obj3, obj4, obj5);
    }

    @Override // p051dc.r
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return call(obj, obj2, obj3, obj4, obj5, obj6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public F(D d10, InterfaceC1977s descriptor) {
        kotlin.jvm.internal.h.g(descriptor, "descriptor");
        String strB = ((AbstractC2180m) descriptor).getName().b();
        kotlin.jvm.internal.h.f(strB, "asString(...)");
        this(d10, strB, y0.c(descriptor).c(), descriptor, CallableReference.NO_RECEIVER);
    }

    @Override // p051dc.s
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        return call(obj, obj2, obj3, obj4, obj5, obj6, obj7);
    }

    @Override // p051dc.t
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        return call(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8);
    }

    @Override // p051dc.u
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9) {
        return call(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9);
    }

    @Override // p051dc.b
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        return call(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10);
    }

    @Override // p051dc.c
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11) {
        return call(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11);
    }

    @Override // p051dc.e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13) {
        return call(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13);
    }

    @Override // p051dc.f
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14) {
        return call(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14);
    }

    @Override // p051dc.g
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15) {
        return call(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15);
    }

    @Override // p051dc.h
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16) {
        return call(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16);
    }

    @Override // p051dc.i
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17) {
        return call(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17);
    }

    @Override // p051dc.j
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18) {
        return call(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18);
    }

    @Override // p051dc.k
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18, Object obj19) {
        return call(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, obj19);
    }

    @Override // p051dc.l
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18, Object obj19, Object obj20) {
        return call(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, obj19, obj20);
    }

    @Override // p051dc.m
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18, Object obj19, Object obj20, Object obj21) {
        return call(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, obj19, obj20, obj21);
    }
}
