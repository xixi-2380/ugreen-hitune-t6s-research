package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.Collection;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.N;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k implements Hc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N f34862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p051dc.a f34863b;
    public final k c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Q f34864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f34865e;

    public k(N projection, p051dc.a aVar, k kVar, Q q3) {
        kotlin.jvm.internal.h.g(projection, "projection");
        this.f34862a = projection;
        this.f34863b = aVar;
        this.c = kVar;
        this.f34864d = q3;
        this.f34865e = kotlin.d.c(LazyThreadSafetyMode.PUBLICATION, new Hc.d(this, 20));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final InterfaceC1966g a() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final boolean b() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!k.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor");
        k kVar = (k) obj;
        k kVar2 = this.c;
        if (kVar2 == null) {
            kVar2 = this;
        }
        k kVar3 = kVar.c;
        if (kVar3 != null) {
            obj = kVar3;
        }
        return kVar2 == obj;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final p152lc.i f() {
        AbstractC2037w abstractC2037wB = this.f34862a.b();
        kotlin.jvm.internal.h.f(abstractC2037wB, "getType(...)");
        return kotlin.reflect.full.a.u(abstractC2037wB);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final List getParameters() {
        return EmptyList.INSTANCE;
    }

    @Override // Hc.b
    public final N getProjection() {
        return this.f34862a;
    }

    public final int hashCode() {
        k kVar = this.c;
        return kVar != null ? kVar.hashCode() : super.hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final Collection r() {
        List list = (List) this.f34865e.getValue();
        return list == null ? EmptyList.INSTANCE : list;
    }

    public final String toString() {
        return "CapturedType(" + this.f34862a + ')';
    }

    public /* synthetic */ k(N n6, j jVar, Q q3, int i3) {
        this(n6, (i3 & 2) != 0 ? null : jVar, (k) null, (i3 & 8) != 0 ? null : q3);
    }
}
