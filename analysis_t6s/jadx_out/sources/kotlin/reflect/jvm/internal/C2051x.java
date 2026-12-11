package kotlin.reflect.jvm.internal;

import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2051x extends B {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ kotlin.reflect.y[] f34960o;
    public final t0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t0 f34961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t0 f34962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t0 f34963f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f34964g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final t0 f34965h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final t0 f34966i;
    public final t0 j;
    public final t0 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final t0 f34967l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final t0 f34968m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final t0 f34969n;

    static {
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        f34960o = new kotlin.reflect.y[]{lVar.h(new PropertyReference1Impl(lVar.b(C2051x.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), lVar.h(new PropertyReference1Impl(lVar.b(C2051x.class), "annotations", "getAnnotations()Ljava/util/List;")), lVar.h(new PropertyReference1Impl(lVar.b(C2051x.class), "simpleName", "getSimpleName()Ljava/lang/String;")), lVar.h(new PropertyReference1Impl(lVar.b(C2051x.class), "qualifiedName", "getQualifiedName()Ljava/lang/String;")), lVar.h(new PropertyReference1Impl(lVar.b(C2051x.class), "constructors", "getConstructors()Ljava/util/Collection;")), lVar.h(new PropertyReference1Impl(lVar.b(C2051x.class), "nestedClasses", "getNestedClasses()Ljava/util/Collection;")), lVar.h(new PropertyReference1Impl(lVar.b(C2051x.class), "typeParameters", "getTypeParameters()Ljava/util/List;")), lVar.h(new PropertyReference1Impl(lVar.b(C2051x.class), "supertypes", "getSupertypes()Ljava/util/List;")), lVar.h(new PropertyReference1Impl(lVar.b(C2051x.class), "sealedSubclasses", "getSealedSubclasses()Ljava/util/List;")), lVar.h(new PropertyReference1Impl(lVar.b(C2051x.class), "declaredNonStaticMembers", "getDeclaredNonStaticMembers()Ljava/util/Collection;")), lVar.h(new PropertyReference1Impl(lVar.b(C2051x.class), "declaredStaticMembers", "getDeclaredStaticMembers()Ljava/util/Collection;")), lVar.h(new PropertyReference1Impl(lVar.b(C2051x.class), "inheritedNonStaticMembers", "getInheritedNonStaticMembers()Ljava/util/Collection;")), lVar.h(new PropertyReference1Impl(lVar.b(C2051x.class), "inheritedStaticMembers", "getInheritedStaticMembers()Ljava/util/Collection;")), lVar.h(new PropertyReference1Impl(lVar.b(C2051x.class), "allNonStaticMembers", "getAllNonStaticMembers()Ljava/util/Collection;")), lVar.h(new PropertyReference1Impl(lVar.b(C2051x.class), "allStaticMembers", "getAllStaticMembers()Ljava/util/Collection;")), lVar.h(new PropertyReference1Impl(lVar.b(C2051x.class), "declaredMembers", "getDeclaredMembers()Ljava/util/Collection;")), lVar.h(new PropertyReference1Impl(lVar.b(C2051x.class), "allMembers", "getAllMembers()Ljava/util/Collection;"))};
    }

    public C2051x(A a2) {
        super(a2);
        this.c = com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new C2046s(a2, 1));
        com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new C2047t(this, 4));
        this.f34961d = com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new C2046s(a2, this));
        this.f34962e = com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new C2046s(a2, 7));
        this.f34963f = com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new C2046s(a2, 8));
        com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new C2047t(this, 5));
        this.f34964g = kotlin.d.c(LazyThreadSafetyMode.PUBLICATION, new C2050w(this, a2, 0));
        com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new C2050w(this, a2, 1));
        this.f34965h = com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new C2050w(this, a2, 2));
        com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new C2047t(this, 6));
        this.f34966i = com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new C2046s(a2, 2));
        this.j = com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new C2046s(a2, 3));
        this.k = com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new C2046s(a2, 4));
        this.f34967l = com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new C2046s(a2, 5));
        this.f34968m = com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new C2047t(this, 0));
        this.f34969n = com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new C2047t(this, 1));
        com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new C2047t(this, 2));
        com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new C2047t(this, 3));
    }

    public final InterfaceC1964e a() {
        kotlin.reflect.y yVar = f34960o[0];
        Object objInvoke = this.c.invoke();
        kotlin.jvm.internal.h.f(objInvoke, "getValue(...)");
        return (InterfaceC1964e) objInvoke;
    }
}
