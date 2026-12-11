package p165mc;

import Lc.n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.s;
import kotlin.collections.u;
import kotlin.m;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.C;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.S;
import kotlin.reflect.jvm.internal.impl.name.b;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.storage.k;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import p119ic.i;
import p152lc.o;
import p177nc.f;
import p177nc.g;
import p201pc.AbstractC2169b;
import p201pc.C2176i;
import p201pc.N;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends AbstractC2169b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final b f35948l = new b(o.f35757l, h.e("Function"));

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f35949m = new b(o.f35756i, h.e("KFunction"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f35950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C f35951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f35952g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f35953h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f35954i;
    public final e j;
    public final List k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(k kVar, kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.c containingDeclaration, k kVar2, int i3) {
        super(kVar, kVar2.a(i3));
        kotlin.jvm.internal.h.g(containingDeclaration, "containingDeclaration");
        this.f35950e = kVar;
        this.f35951f = containingDeclaration;
        this.f35952g = kVar2;
        this.f35953h = i3;
        this.f35954i = new b(this);
        this.j = new e(kVar, this);
        ArrayList arrayList = new ArrayList();
        i iVar = new i(1, i3, 1);
        ArrayList arrayList2 = new ArrayList(u.h0(iVar));
        Iterator it = iVar.iterator();
        while (((p119ic.h) it).c) {
            int iNextInt = ((kotlin.collections.C) it).nextInt();
            arrayList.add(N.J1(this, Variance.IN_VARIANCE, h.e("P" + iNextInt), arrayList.size(), this.f35950e));
            arrayList2.add(m.f33901a);
        }
        arrayList.add(N.J1(this, Variance.OUT_VARIANCE, h.e("R"), arrayList.size(), this.f35950e));
        this.k = s.e1(arrayList);
        d dVar = FunctionClassKind.Companion;
        k functionTypeKind = this.f35952g;
        dVar.getClass();
        kotlin.jvm.internal.h.g(functionTypeKind, "functionTypeKind");
        if (functionTypeKind.equals(g.c) || functionTypeKind.equals(j.c) || functionTypeKind.equals(h.c)) {
            return;
        }
        functionTypeKind.equals(i.c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final Collection E() {
        return EmptyList.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final /* bridge */ /* synthetic */ C2176i K() {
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

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1970k
    public final M b() {
        return M.f34062q1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean c0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1967h
    public final boolean e() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final InterfaceC1969j g() {
        return this.f35951f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final boolean g0() {
        return false;
    }

    @Override // p177nc.a
    public final g getAnnotations() {
        return f.f36174a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final ClassKind getKind() {
        return ClassKind.INTERFACE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final C1972m getVisibility() {
        C1972m PUBLIC = AbstractC1973n.f34075e;
        kotlin.jvm.internal.h.f(PUBLIC, "PUBLIC");
        return PUBLIC;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean isExternal() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final boolean isInline() {
        return false;
    }

    @Override // p201pc.y
    public final n j(kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
        return this.j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final boolean m0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1967h
    public final List n() {
        return this.k;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final Modality o() {
        return Modality.ABSTRACT;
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
    public final /* bridge */ /* synthetic */ n t0() {
        return Lc.m.f3262b;
    }

    public final String toString() {
        String strB = getName().b();
        kotlin.jvm.internal.h.f(strB, "asString(...)");
        return strB;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g
    public final K x() {
        return this.f35954i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final Collection z() {
        return EmptyList.INSTANCE;
    }
}
