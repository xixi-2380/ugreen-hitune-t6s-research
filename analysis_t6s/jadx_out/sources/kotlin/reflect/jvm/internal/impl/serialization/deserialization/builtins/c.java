package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import D1.e;
import Dc.h;
import Lc.n;
import kotlin.reflect.jvm.internal.impl.descriptors.C;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$PackageFragment;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$QualifiedNameTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$StringTable;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.D;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.q;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.l;
import kotlin.reflect.jvm.internal.impl.storage.k;
import p201pc.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends B implements C {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Dc.a f34660h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h f34661i;
    public final e j;
    public ProtoBuf$PackageFragment k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public q f34662l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(kotlin.reflect.jvm.internal.impl.name.c fqName, k kVar, InterfaceC1982x module, ProtoBuf$PackageFragment protoBuf$PackageFragment, Cc.a metadataVersion) {
        super(module, fqName);
        kotlin.jvm.internal.h.g(fqName, "fqName");
        kotlin.jvm.internal.h.g(module, "module");
        kotlin.jvm.internal.h.g(metadataVersion, "metadataVersion");
        this.f34660h = metadataVersion;
        ProtoBuf$StringTable strings = protoBuf$PackageFragment.getStrings();
        kotlin.jvm.internal.h.f(strings, "getStrings(...)");
        ProtoBuf$QualifiedNameTable qualifiedNames = protoBuf$PackageFragment.getQualifiedNames();
        kotlin.jvm.internal.h.f(qualifiedNames, "getQualifiedNames(...)");
        h hVar = new h(strings, qualifiedNames);
        this.f34661i = hVar;
        this.j = new e(protoBuf$PackageFragment, hVar, metadataVersion, new D(this));
        this.k = protoBuf$PackageFragment;
    }

    public final void H1(l components) {
        kotlin.jvm.internal.h.g(components, "components");
        ProtoBuf$PackageFragment protoBuf$PackageFragment = this.k;
        if (protoBuf$PackageFragment == null) {
            throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize");
        }
        this.k = null;
        ProtoBuf$Package protoBuf$Package = protoBuf$PackageFragment.getPackage();
        kotlin.jvm.internal.h.f(protoBuf$Package, "getPackage(...)");
        this.f34662l = new q(this, protoBuf$Package, this.f34661i, this.f34660h, null, components, "scope of " + this, new Hc.d(this, 16));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.C
    public final n M() {
        q qVar = this.f34662l;
        if (qVar != null) {
            return qVar;
        }
        kotlin.jvm.internal.h.n("_memberScope");
        throw null;
    }

    @Override // p201pc.B, p201pc.AbstractC2180m, Ac.c
    public final String toString() {
        return "builtins package fragment for " + this.f37178f + " from " + kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.j(this);
    }
}
