package kotlin.reflect.jvm.internal.impl.types;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2036v implements K, Pc.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC2037w f34897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f34898b;
    public final int c;

    public C2036v(AbstractCollection typesToIntersect) {
        kotlin.jvm.internal.h.g(typesToIntersect, "typesToIntersect");
        typesToIntersect.isEmpty();
        LinkedHashSet linkedHashSet = new LinkedHashSet(typesToIntersect);
        this.f34898b = linkedHashSet;
        this.c = linkedHashSet.hashCode();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final InterfaceC1966g a() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final boolean b() {
        return false;
    }

    public final A c() {
        H.f34826b.getClass();
        return AbstractC2018c.v(H.c, this, EmptyList.INSTANCE, false, p078fc.b.t(this.f34898b, "member scope for intersection type"), new Gc.o(this, 16));
    }

    public final String d(Function1 getProperTypeRelatedToStringify) {
        kotlin.jvm.internal.h.g(getProperTypeRelatedToStringify, "getProperTypeRelatedToStringify");
        return kotlin.collections.s.I0(kotlin.collections.s.Y0(this.f34898b, new N4.d(getProperTypeRelatedToStringify, 2)), " & ", "{", "}", new Gc.o(getProperTypeRelatedToStringify, 15), 24);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2036v)) {
            return false;
        }
        return kotlin.jvm.internal.h.b(this.f34898b, ((C2036v) obj).f34898b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final p152lc.i f() {
        p152lc.i iVarF = ((AbstractC2037w) this.f34898b.iterator().next()).s().f();
        kotlin.jvm.internal.h.f(iVarF, "getBuiltIns(...)");
        return iVarF;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final List getParameters() {
        return EmptyList.INSTANCE;
    }

    public final int hashCode() {
        return this.c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final Collection r() {
        return this.f34898b;
    }

    public final String toString() {
        return d(C2035u.f34895b);
    }
}
