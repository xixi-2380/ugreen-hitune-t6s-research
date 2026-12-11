package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.collections.EmptyList;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.descriptors.M;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class r extends p201pc.B {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ kotlin.reflect.y[] f34257o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.t f34258h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final U2.a f34259i;
    public final Fc.f j;
    public final kotlin.reflect.jvm.internal.impl.storage.i k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C1991d f34260l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.c f34261m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p177nc.g f34262n;

    static {
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        f34257o = new kotlin.reflect.y[]{lVar.h(new PropertyReference1Impl(lVar.b(r.class), "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;")), lVar.h(new PropertyReference1Impl(lVar.b(r.class), "partToFacade", "getPartToFacade()Ljava/util/HashMap;"))};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public r(U2.a outerContext, kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.t tVar) {
        kotlin.jvm.internal.h.g(outerContext, "outerContext");
        p266vc.a aVar = (p266vc.a) outerContext.f5075b;
        super(aVar.f37979o, tVar.f34119a);
        this.f34258h = tVar;
        U2.a aVarH = com.bumptech.glide.e.h(outerContext, this, null, 6);
        this.f34259i = aVarH;
        kotlin.jvm.internal.h.g(aVar.f37970d.c().c, "<this>");
        this.j = Fc.f.f2078g;
        p266vc.a aVar2 = (p266vc.a) aVarH.f5075b;
        kotlin.reflect.jvm.internal.impl.storage.n nVar = aVar2.f37968a;
        p pVar = new p(this, 0);
        kotlin.reflect.jvm.internal.impl.storage.k kVar = (kotlin.reflect.jvm.internal.impl.storage.k) nVar;
        kVar.getClass();
        this.k = new kotlin.reflect.jvm.internal.impl.storage.i(kVar, pVar);
        this.f34260l = new C1991d(aVarH, tVar, this);
        p pVar2 = new p(this, 1);
        EmptyList emptyList = EmptyList.INSTANCE;
        kotlin.reflect.jvm.internal.impl.storage.k kVar2 = (kotlin.reflect.jvm.internal.impl.storage.k) nVar;
        kVar2.getClass();
        if (emptyList == null) {
            kotlin.reflect.jvm.internal.impl.storage.k.a(27);
            throw null;
        }
        this.f34261m = new kotlin.reflect.jvm.internal.impl.storage.c(kVar2, pVar2, emptyList);
        this.f34262n = aVar2.f37986v.c ? p177nc.f.f36174a : com.facebook.imagepipeline.nativecode.b.Z(aVarH, tVar);
        ((kotlin.reflect.jvm.internal.impl.storage.k) nVar).b(new p(this, 2));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.C
    public final Lc.n M() {
        return this.f34260l;
    }

    @Override // p201pc.B, p201pc.AbstractC2181n, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1970k
    public final M b() {
        return new com.ugreen.unisdk.h6magic.utlis.f(this, 15);
    }

    @Override // Ac.c, p177nc.a
    public final p177nc.g getAnnotations() {
        return this.f34262n;
    }

    @Override // p201pc.B, p201pc.AbstractC2180m, Ac.c
    public final String toString() {
        return "Lazy Java package fragment: " + this.f37178f + " of module " + ((p266vc.a) this.f34259i.f5075b).f37979o;
    }
}
