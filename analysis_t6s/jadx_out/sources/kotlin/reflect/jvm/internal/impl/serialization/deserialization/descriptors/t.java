package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1976q;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1970k;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias;
import kotlin.reflect.jvm.internal.impl.protobuf.y;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.H;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.S;
import kotlin.reflect.jvm.internal.impl.types.U;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p201pc.AbstractC2173f;
import p201pc.C2171d;
import p201pc.C2172e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class t extends AbstractC2173f implements l {
    public final ProtoBuf$TypeAlias j;
    public final Dc.f k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final G1.d f34729l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Dc.k f34730m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final k f34731n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public A f34732o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public A f34733p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public List f34734q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public A f34735r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(kotlin.reflect.jvm.internal.impl.storage.n storageManager, InterfaceC1969j containingDeclaration, p177nc.g gVar, kotlin.reflect.jvm.internal.impl.name.h hVar, C1972m visibility, ProtoBuf$TypeAlias proto, Dc.f nameResolver, G1.d typeTable, Dc.k versionRequirementTable, k kVar) {
        super(storageManager, containingDeclaration, gVar, hVar, visibility);
        kotlin.jvm.internal.h.g(storageManager, "storageManager");
        kotlin.jvm.internal.h.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.h.g(visibility, "visibility");
        kotlin.jvm.internal.h.g(proto, "proto");
        kotlin.jvm.internal.h.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.h.g(typeTable, "typeTable");
        kotlin.jvm.internal.h.g(versionRequirementTable, "versionRequirementTable");
        this.j = proto;
        this.k = nameResolver;
        this.f34729l = typeTable;
        this.f34730m = versionRequirementTable;
        this.f34731n = kVar;
    }

    public final InterfaceC1964e G1() {
        if (AbstractC2018c.j(H1())) {
            return null;
        }
        InterfaceC1966g interfaceC1966gA = H1().s().a();
        if (interfaceC1966gA instanceof InterfaceC1964e) {
            return (InterfaceC1964e) interfaceC1966gA;
        }
        return null;
    }

    public final A H1() {
        A a2 = this.f34733p;
        if (a2 != null) {
            return a2;
        }
        kotlin.jvm.internal.h.n("expandedType");
        throw null;
    }

    public final A I1() {
        A a2 = this.f34732o;
        if (a2 != null) {
            return a2;
        }
        kotlin.jvm.internal.h.n("underlyingType");
        throw null;
    }

    public final void J1(List declaredTypeParameters, A underlyingType, A expandedType) {
        Lc.n nVarB0;
        A aV;
        kotlin.jvm.internal.h.g(declaredTypeParameters, "declaredTypeParameters");
        kotlin.jvm.internal.h.g(underlyingType, "underlyingType");
        kotlin.jvm.internal.h.g(expandedType, "expandedType");
        this.f37232h = declaredTypeParameters;
        this.f34732o = underlyingType;
        this.f34733p = expandedType;
        this.f34734q = AbstractC1976q.c(this);
        InterfaceC1964e interfaceC1964eG1 = G1();
        if (interfaceC1964eG1 == null || (nVarB0 = interfaceC1964eG1.b0()) == null) {
            nVarB0 = Lc.m.f3262b;
        }
        Lc.n nVar = nVarB0;
        C2171d c2171d = new C2171d();
        Oc.g gVar = U.f34845a;
        if (Oc.i.f(this)) {
            aV = Oc.i.c(ErrorTypeKind.UNABLE_TO_SUBSTITUTE_TYPE, toString());
        } else {
            K kX = x();
            if (kX == null) {
                U.a(12);
                throw null;
            }
            List listD = U.d(((C2172e) kX).getParameters());
            H.f34826b.getClass();
            aV = AbstractC2018c.v(H.c, kX, listD, false, nVar, c2171d);
        }
        this.f34735r = aV;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.l
    public final G1.d L() {
        return this.f34729l;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.l
    public final Dc.f O() {
        return this.k;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.l
    public final k P() {
        return this.f34731n;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.O
    public final InterfaceC1970k c(S substitutor) {
        kotlin.jvm.internal.h.g(substitutor, "substitutor");
        if (substitutor.f34843a.e()) {
            return this;
        }
        InterfaceC1969j interfaceC1969jG = g();
        kotlin.jvm.internal.h.f(interfaceC1969jG, "getContainingDeclaration(...)");
        p177nc.g annotations = getAnnotations();
        kotlin.jvm.internal.h.f(annotations, "<get-annotations>(...)");
        kotlin.reflect.jvm.internal.impl.name.h name = getName();
        kotlin.jvm.internal.h.f(name, "getName(...)");
        t tVar = new t(this.f37230f, interfaceC1969jG, annotations, name, this.f37231g, this.j, this.k, this.f34729l, this.f34730m, this.f34731n);
        List listN = n();
        A aI1 = I1();
        Variance variance = Variance.INVARIANT;
        tVar.J1(listN, AbstractC2018c.b(substitutor.g(aI1, variance)), AbstractC2018c.b(substitutor.g(H1(), variance)));
        return tVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g
    public final A l() {
        A a2 = this.f34735r;
        if (a2 != null) {
            return a2;
        }
        kotlin.jvm.internal.h.n("defaultTypeImpl");
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.l
    public final y n0() {
        return this.j;
    }
}
