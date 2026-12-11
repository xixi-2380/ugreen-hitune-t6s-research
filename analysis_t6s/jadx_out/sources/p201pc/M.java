package p201pc;

import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1967h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1971l;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.P;
import kotlin.reflect.jvm.internal.impl.name.j;
import kotlin.reflect.jvm.internal.impl.storage.h;
import kotlin.reflect.jvm.internal.impl.storage.n;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.S;
import p129jc.C1905b;
import p177nc.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class M extends t implements L {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final C f37212H;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final n f37213E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final P f37214F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public C2176i f37215G;

    static {
        l lVar = k.f33897a;
        lVar.h(new PropertyReference1Impl(lVar.b(M.class), "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;"));
        f37212H = new C();
    }

    public M(n nVar, P p3, C2176i c2176i, L l3, g gVar, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, kotlin.reflect.jvm.internal.impl.descriptors.M m2) {
        super(callableMemberDescriptor$Kind, p3, l3, m2, j.f34459e, gVar);
        this.f37213E = nVar;
        this.f37214F = p3;
        C1905b c1905b = new C1905b(14, this, c2176i);
        kotlin.reflect.jvm.internal.impl.storage.k kVar = (kotlin.reflect.jvm.internal.impl.storage.k) nVar;
        kVar.getClass();
        new h(kVar, c1905b);
        this.f37215G = c2176i;
    }

    @Override // p201pc.t
    public final t I1(CallableMemberDescriptor$Kind kind, InterfaceC1969j newOwner, InterfaceC1977s interfaceC1977s, kotlin.reflect.jvm.internal.impl.descriptors.M m2, kotlin.reflect.jvm.internal.impl.name.h hVar, g annotations) {
        kotlin.jvm.internal.h.g(newOwner, "newOwner");
        kotlin.jvm.internal.h.g(kind, "kind");
        kotlin.jvm.internal.h.g(annotations, "annotations");
        CallableMemberDescriptor$Kind callableMemberDescriptor$Kind = CallableMemberDescriptor$Kind.DECLARATION;
        if (kind != callableMemberDescriptor$Kind) {
            CallableMemberDescriptor$Kind callableMemberDescriptor$Kind2 = CallableMemberDescriptor$Kind.SYNTHESIZED;
        }
        return new M(this.f37213E, this.f37214F, this.f37215G, this, annotations, callableMemberDescriptor$Kind, m2);
    }

    @Override // p201pc.t, p201pc.AbstractC2181n, p201pc.AbstractC2180m, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    /* JADX INFO: renamed from: R1, reason: merged with bridge method [inline-methods] */
    public final L a() {
        InterfaceC1977s interfaceC1977sA = super.a();
        kotlin.jvm.internal.h.e(interfaceC1977sA, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (L) interfaceC1977sA;
    }

    @Override // p201pc.t, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s, kotlin.reflect.jvm.internal.impl.descriptors.O
    /* JADX INFO: renamed from: S1, reason: merged with bridge method [inline-methods] */
    public final M c(S substitutor) {
        kotlin.jvm.internal.h.g(substitutor, "substitutor");
        InterfaceC1977s interfaceC1977sC = super.c(substitutor);
        kotlin.jvm.internal.h.e(interfaceC1977sC, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
        M m2 = (M) interfaceC1977sC;
        AbstractC2037w abstractC2037w = m2.f37283h;
        kotlin.jvm.internal.h.d(abstractC2037w);
        C2176i c2176iC = this.f37215G.F1().c(S.d(abstractC2037w));
        if (c2176iC == null) {
            return null;
        }
        m2.f37215G = c2176iC;
        return m2;
    }

    @Override // p201pc.AbstractC2181n, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final InterfaceC1967h g() {
        return this.f37214F;
    }

    @Override // p201pc.t, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final AbstractC2037w getReturnType() {
        AbstractC2037w abstractC2037w = this.f37283h;
        kotlin.jvm.internal.h.d(abstractC2037w);
        return abstractC2037w;
    }

    @Override // p201pc.t, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c
    public final InterfaceC1962c h0(InterfaceC1964e newOwner, Modality modality, C1972m visibility, CallableMemberDescriptor$Kind kind) {
        kotlin.jvm.internal.h.g(newOwner, "newOwner");
        kotlin.jvm.internal.h.g(visibility, "visibility");
        kotlin.jvm.internal.h.g(kind, "kind");
        s sVarM1 = M1(S.f34842b);
        sVarM1.f37259b = newOwner;
        sVarM1.c = modality;
        sVarM1.f37260d = visibility;
        sVarM1.f37262f = kind;
        sVarM1.f37267m = false;
        InterfaceC1971l interfaceC1971lJ1 = sVarM1.x.J1(sVarM1);
        kotlin.jvm.internal.h.e(interfaceC1971lJ1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (L) interfaceC1971lJ1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1968i
    public final boolean j0() {
        return this.f37215G.f37239E;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1968i
    public final InterfaceC1964e k0() {
        InterfaceC1964e interfaceC1964eK0 = this.f37215G.k0();
        kotlin.jvm.internal.h.f(interfaceC1964eK0, "getConstructedClass(...)");
        return interfaceC1964eK0;
    }

    @Override // p201pc.AbstractC2181n, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final InterfaceC1969j g() {
        return this.f37214F;
    }
}
