package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.protobuf.y;
import p201pc.G;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class r extends G implements b {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final ProtoBuf$Property f34719B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final Dc.f f34720C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final G1.d f34721D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final Dc.k f34722E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final k f34723F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(InterfaceC1969j containingDeclaration, J j, p177nc.g annotations, Modality modality, C1972m visibility, boolean z10, kotlin.reflect.jvm.internal.impl.name.h name, CallableMemberDescriptor$Kind kind, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, ProtoBuf$Property proto, Dc.f nameResolver, G1.d typeTable, Dc.k versionRequirementTable, k kVar) {
        super(containingDeclaration, j, annotations, modality, visibility, z10, name, kind, M.f34062q1, z11, z12, z15, z13, z14);
        kotlin.jvm.internal.h.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.h.g(annotations, "annotations");
        kotlin.jvm.internal.h.g(modality, "modality");
        kotlin.jvm.internal.h.g(visibility, "visibility");
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(kind, "kind");
        kotlin.jvm.internal.h.g(proto, "proto");
        kotlin.jvm.internal.h.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.h.g(typeTable, "typeTable");
        kotlin.jvm.internal.h.g(versionRequirementTable, "versionRequirementTable");
        this.f34719B = proto;
        this.f34720C = nameResolver;
        this.f34721D = typeTable;
        this.f34722E = versionRequirementTable;
        this.f34723F = kVar;
    }

    @Override // p201pc.G
    public final G I1(InterfaceC1969j newOwner, Modality newModality, C1972m newVisibility, J j, CallableMemberDescriptor$Kind kind, kotlin.reflect.jvm.internal.impl.name.h newName) {
        kotlin.jvm.internal.h.g(newOwner, "newOwner");
        kotlin.jvm.internal.h.g(newModality, "newModality");
        kotlin.jvm.internal.h.g(newVisibility, "newVisibility");
        kotlin.jvm.internal.h.g(kind, "kind");
        kotlin.jvm.internal.h.g(newName, "newName");
        return new r(newOwner, j, getAnnotations(), newModality, newVisibility, this.f37191g, newName, kind, this.f37197o, this.f37198p, isExternal(), this.f37201s, this.f37199q, this.f34719B, this.f34720C, this.f34721D, this.f34722E, this.f34723F);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.l
    public final G1.d L() {
        return this.f34721D;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.l
    public final Dc.f O() {
        return this.f34720C;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.l
    public final k P() {
        return this.f34723F;
    }

    @Override // p201pc.G, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean isExternal() {
        return Dc.e.f1063E.g(this.f34719B.getFlags()).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.l
    public final y n0() {
        return this.f34719B;
    }
}
