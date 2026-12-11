package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.protobuf.y;
import p201pc.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class s extends J implements b {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final ProtoBuf$Function f34724E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final Dc.f f34725F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final G1.d f34726G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Dc.k f34727H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final k f34728I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(InterfaceC1969j containingDeclaration, L l3, p177nc.g annotations, kotlin.reflect.jvm.internal.impl.name.h hVar, CallableMemberDescriptor$Kind kind, ProtoBuf$Function proto, Dc.f nameResolver, G1.d typeTable, Dc.k versionRequirementTable, k kVar, M m2) {
        super(containingDeclaration, l3, annotations, hVar, kind, m2 == null ? M.f34062q1 : m2);
        kotlin.jvm.internal.h.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.h.g(annotations, "annotations");
        kotlin.jvm.internal.h.g(kind, "kind");
        kotlin.jvm.internal.h.g(proto, "proto");
        kotlin.jvm.internal.h.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.h.g(typeTable, "typeTable");
        kotlin.jvm.internal.h.g(versionRequirementTable, "versionRequirementTable");
        this.f34724E = proto;
        this.f34725F = nameResolver;
        this.f34726G = typeTable;
        this.f34727H = versionRequirementTable;
        this.f34728I = kVar;
    }

    @Override // p201pc.J, p201pc.t
    public final p201pc.t I1(CallableMemberDescriptor$Kind kind, InterfaceC1969j newOwner, InterfaceC1977s interfaceC1977s, M m2, kotlin.reflect.jvm.internal.impl.name.h hVar, p177nc.g annotations) {
        kotlin.reflect.jvm.internal.impl.name.h hVar2;
        kotlin.jvm.internal.h.g(newOwner, "newOwner");
        kotlin.jvm.internal.h.g(kind, "kind");
        kotlin.jvm.internal.h.g(annotations, "annotations");
        L l3 = (L) interfaceC1977s;
        if (hVar == null) {
            kotlin.reflect.jvm.internal.impl.name.h name = getName();
            kotlin.jvm.internal.h.f(name, "getName(...)");
            hVar2 = name;
        } else {
            hVar2 = hVar;
        }
        s sVar = new s(newOwner, l3, annotations, hVar2, kind, this.f34724E, this.f34725F, this.f34726G, this.f34727H, this.f34728I, m2);
        sVar.w = this.w;
        return sVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.l
    public final G1.d L() {
        return this.f34726G;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.l
    public final Dc.f O() {
        return this.f34725F;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.l
    public final k P() {
        return this.f34728I;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.l
    public final y n0() {
        return this.f34724E;
    }
}
