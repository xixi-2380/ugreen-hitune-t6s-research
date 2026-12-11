package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.reflect.jvm.internal.impl.types.C2025j;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import p201pc.AbstractC2177j;
import p201pc.C2176i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class B extends AbstractC2177j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f34052g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f34053h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C2025j f34054i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(kotlin.reflect.jvm.internal.impl.storage.k kVar, InterfaceC1965f container, kotlin.reflect.jvm.internal.impl.name.h hVar, boolean z10, int i3) {
        super(kVar, container, hVar, M.f34062q1);
        kotlin.jvm.internal.h.g(container, "container");
        this.f34052g = z10;
        p119ic.i iVarD0 = p000a.a.D0(0, i3);
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(iVarD0));
        Iterator it = iVarD0.iterator();
        while (((p119ic.h) it).c) {
            int iNextInt = ((kotlin.collections.C) it).nextInt();
            arrayList.add(p201pc.N.J1(this, Variance.INVARIANT, kotlin.reflect.jvm.internal.impl.name.h.e("T" + iNextInt), iNextInt, kVar));
        }
        this.f34053h = arrayList;
        this.f34054i = new C2025j(this, AbstractC1976q.c(this), ve.a.S(kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.j(this).f().e()), kVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final Collection E() {
        return EmptyList.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final C2176i K() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final boolean Q0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final S a0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean c0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1967h
    public final boolean e() {
        return this.f34052g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final boolean g0() {
        return false;
    }

    @Override // p177nc.a
    public final p177nc.g getAnnotations() {
        return p177nc.f.f36174a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final ClassKind getKind() {
        return ClassKind.CLASS;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final C1972m getVisibility() {
        C1972m PUBLIC = AbstractC1973n.f34075e;
        kotlin.jvm.internal.h.f(PUBLIC, "PUBLIC");
        return PUBLIC;
    }

    @Override // p201pc.AbstractC2177j, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean isExternal() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final boolean isInline() {
        return false;
    }

    @Override // p201pc.y
    public final Lc.n j(kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
        return Lc.m.f3262b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final boolean m0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1967h
    public final List n() {
        return this.f34053h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final Modality o() {
        return Modality.FINAL;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final boolean q() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean r0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final /* bridge */ /* synthetic */ Lc.n t0() {
        return Lc.m.f3262b;
    }

    public final String toString() {
        return "class " + getName() + " (not found)";
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g
    public final kotlin.reflect.jvm.internal.impl.types.K x() {
        return this.f34054i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final Collection z() {
        return EmptySet.INSTANCE;
    }
}
