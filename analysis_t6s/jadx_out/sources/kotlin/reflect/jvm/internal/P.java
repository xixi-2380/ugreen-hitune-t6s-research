package kotlin.reflect.jvm.internal;

import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class P extends B {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ kotlin.reflect.y[] f33942g;
    public final t0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t0 f33943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f33944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f33945f;

    static {
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        f33942g = new kotlin.reflect.y[]{lVar.h(new PropertyReference1Impl(lVar.b(P.class), "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;")), lVar.h(new PropertyReference1Impl(lVar.b(P.class), "scope", "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;")), lVar.h(new PropertyReference1Impl(lVar.b(P.class), "members", "getMembers()Ljava/util/Collection;"))};
    }

    public P(Q q3) {
        super(q3);
        this.c = com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new M(q3, 1));
        this.f33943d = com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new N(this, 0));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f33944e = kotlin.d.c(lazyThreadSafetyMode, new O(this, q3));
        this.f33945f = kotlin.d.c(lazyThreadSafetyMode, new N(this, 1));
        com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new O(q3, this));
    }
}
