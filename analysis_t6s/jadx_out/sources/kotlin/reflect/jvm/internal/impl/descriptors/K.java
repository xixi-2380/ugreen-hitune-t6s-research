package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import p201pc.AbstractC2169b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class K {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final N f34058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ kotlin.reflect.y[] f34059e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2169b f34060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f34061b;
    public final kotlin.reflect.jvm.internal.impl.storage.i c;

    static {
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        f34059e = new kotlin.reflect.y[]{lVar.h(new PropertyReference1Impl(lVar.b(K.class), "scopeForOwnerModule", "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};
        f34058d = new N(5);
    }

    public K(AbstractC2169b abstractC2169b, kotlin.reflect.jvm.internal.impl.storage.n nVar, Function1 function1) {
        this.f34060a = abstractC2169b;
        this.f34061b = function1;
        Hc.d dVar = new Hc.d(this, 12);
        kotlin.reflect.jvm.internal.impl.storage.k kVar = (kotlin.reflect.jvm.internal.impl.storage.k) nVar;
        kVar.getClass();
        this.c = new kotlin.reflect.jvm.internal.impl.storage.i(kVar, dVar);
    }
}
