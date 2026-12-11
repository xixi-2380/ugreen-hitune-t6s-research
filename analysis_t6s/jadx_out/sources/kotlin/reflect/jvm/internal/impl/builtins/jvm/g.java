package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.Collection;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.y;
import p129jc.C1905b;
import p201pc.C2178k;
import p201pc.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements p187oc.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f34013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ y[] f34014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.c f34015f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.h f34016g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.b f34017h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f34018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f34019b = f.f34011b;
    public final kotlin.reflect.jvm.internal.impl.storage.i c;

    static {
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        f34014e = new y[]{lVar.h(new PropertyReference1Impl(lVar.b(g.class), "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;"))};
        f34013d = new e();
        f34015f = p152lc.o.f35757l;
        kotlin.reflect.jvm.internal.impl.name.e eVar = p152lc.n.c;
        kotlin.reflect.jvm.internal.impl.name.h hVarF = eVar.f();
        kotlin.jvm.internal.h.f(hVarF, "shortName(...)");
        f34016g = hVarF;
        kotlin.reflect.jvm.internal.impl.name.c cVarG = eVar.g();
        kotlin.reflect.jvm.internal.impl.name.c cVarE = cVarG.e();
        kotlin.reflect.jvm.internal.impl.name.h hVarF2 = cVarG.f();
        kotlin.jvm.internal.h.f(hVarF2, "shortName(...)");
        f34017h = new kotlin.reflect.jvm.internal.impl.name.b(cVarE, hVarF2);
    }

    public g(kotlin.reflect.jvm.internal.impl.storage.k kVar, z zVar) {
        this.f34018a = zVar;
        this.c = new kotlin.reflect.jvm.internal.impl.storage.i(kVar, new C1905b(3, this, kVar));
    }

    @Override // p187oc.c
    public final Collection a(kotlin.reflect.jvm.internal.impl.name.c packageFqName) {
        kotlin.jvm.internal.h.g(packageFqName, "packageFqName");
        if (!packageFqName.equals(f34015f)) {
            return EmptySet.INSTANCE;
        }
        return ve.a.S((C2178k) ve.a.G(this.c, f34014e[0]));
    }

    @Override // p187oc.c
    public final boolean b(kotlin.reflect.jvm.internal.impl.name.c packageFqName, kotlin.reflect.jvm.internal.impl.name.h name) {
        kotlin.jvm.internal.h.g(packageFqName, "packageFqName");
        kotlin.jvm.internal.h.g(name, "name");
        return name.equals(f34016g) && packageFqName.equals(f34015f);
    }

    @Override // p187oc.c
    public final InterfaceC1964e c(kotlin.reflect.jvm.internal.impl.name.b classId) {
        kotlin.jvm.internal.h.g(classId, "classId");
        if (!classId.equals(f34017h)) {
            return null;
        }
        return (C2178k) ve.a.G(this.c, f34014e[0]);
    }
}
