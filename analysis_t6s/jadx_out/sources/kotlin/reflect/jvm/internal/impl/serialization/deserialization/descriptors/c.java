package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1968i;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor;
import kotlin.reflect.jvm.internal.impl.protobuf.y;
import p201pc.C2176i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends C2176i implements b {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final ProtoBuf$Constructor f34666F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final Dc.f f34667G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final G1.d f34668H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final Dc.k f34669I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final k f34670J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(InterfaceC1964e containingDeclaration, InterfaceC1968i interfaceC1968i, p177nc.g annotations, boolean z10, CallableMemberDescriptor$Kind kind, ProtoBuf$Constructor proto, Dc.f nameResolver, G1.d typeTable, Dc.k versionRequirementTable, k kVar, M m2) {
        super(containingDeclaration, interfaceC1968i, annotations, z10, kind, m2 == null ? M.f34062q1 : m2);
        kotlin.jvm.internal.h.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.h.g(annotations, "annotations");
        kotlin.jvm.internal.h.g(kind, "kind");
        kotlin.jvm.internal.h.g(proto, "proto");
        kotlin.jvm.internal.h.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.h.g(typeTable, "typeTable");
        kotlin.jvm.internal.h.g(versionRequirementTable, "versionRequirementTable");
        this.f34666F = proto;
        this.f34667G = nameResolver;
        this.f34668H = typeTable;
        this.f34669I = versionRequirementTable;
        this.f34670J = kVar;
    }

    @Override // p201pc.t, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s
    public final boolean I() {
        return false;
    }

    @Override // p201pc.C2176i, p201pc.t
    public final /* bridge */ /* synthetic */ p201pc.t I1(CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, InterfaceC1969j interfaceC1969j, InterfaceC1977s interfaceC1977s, M m2, kotlin.reflect.jvm.internal.impl.name.h hVar, p177nc.g gVar) {
        return X1(interfaceC1969j, interfaceC1977s, callableMemberDescriptor$Kind, gVar, m2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.l
    public final G1.d L() {
        return this.f34668H;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.l
    public final Dc.f O() {
        return this.f34667G;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.l
    public final k P() {
        return this.f34670J;
    }

    @Override // p201pc.C2176i
    /* JADX INFO: renamed from: R1 */
    public final /* bridge */ /* synthetic */ C2176i I1(CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, InterfaceC1969j interfaceC1969j, InterfaceC1977s interfaceC1977s, M m2, kotlin.reflect.jvm.internal.impl.name.h hVar, p177nc.g gVar) {
        return X1(interfaceC1969j, interfaceC1977s, callableMemberDescriptor$Kind, gVar, m2);
    }

    public final c X1(InterfaceC1969j newOwner, InterfaceC1977s interfaceC1977s, CallableMemberDescriptor$Kind kind, p177nc.g annotations, M m2) {
        kotlin.jvm.internal.h.g(newOwner, "newOwner");
        kotlin.jvm.internal.h.g(kind, "kind");
        kotlin.jvm.internal.h.g(annotations, "annotations");
        c cVar = new c((InterfaceC1964e) newOwner, (InterfaceC1968i) interfaceC1977s, annotations, this.f37239E, kind, this.f34666F, this.f34667G, this.f34668H, this.f34669I, this.f34670J, m2);
        cVar.w = this.w;
        return cVar;
    }

    @Override // p201pc.t, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean isExternal() {
        return false;
    }

    @Override // p201pc.t, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s
    public final boolean isInline() {
        return false;
    }

    @Override // p201pc.t, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s
    public final boolean isSuspend() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.l
    public final y n0() {
        return this.f34666F;
    }
}
