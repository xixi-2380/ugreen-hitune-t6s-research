package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import com.ugreen.iot.ui.dialog.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.collections.y;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.C;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirementTable;
import p201pc.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class q extends p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C f34716g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f34717h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.name.c f34718i;

    public q(C c, ProtoBuf$Package protoBuf$Package, Dc.f nameResolver, Dc.a metadataVersion, kotlin.reflect.jvm.internal.impl.load.kotlin.k kVar, kotlin.reflect.jvm.internal.impl.serialization.deserialization.l components, String debugName, p051dc.a aVar) {
        kotlin.jvm.internal.h.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.h.g(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.h.g(components, "components");
        kotlin.jvm.internal.h.g(debugName, "debugName");
        ProtoBuf$TypeTable typeTable = protoBuf$Package.getTypeTable();
        kotlin.jvm.internal.h.f(typeTable, "getTypeTable(...)");
        G1.d dVar = new G1.d(typeTable);
        Dc.k kVar2 = Dc.k.f1097b;
        ProtoBuf$VersionRequirementTable versionRequirementTable = protoBuf$Package.getVersionRequirementTable();
        kotlin.jvm.internal.h.f(versionRequirementTable, "getVersionRequirementTable(...)");
        w wVarA = components.a(c, nameResolver, dVar, F0.a.r(versionRequirementTable), metadataVersion, kVar);
        List<ProtoBuf$Function> functionList = protoBuf$Package.getFunctionList();
        kotlin.jvm.internal.h.f(functionList, "getFunctionList(...)");
        List<ProtoBuf$Property> propertyList = protoBuf$Package.getPropertyList();
        kotlin.jvm.internal.h.f(propertyList, "getPropertyList(...)");
        List<ProtoBuf$TypeAlias> typeAliasList = protoBuf$Package.getTypeAliasList();
        kotlin.jvm.internal.h.f(typeAliasList, "getTypeAliasList(...)");
        super(wVarA, functionList, propertyList, typeAliasList, aVar);
        this.f34716g = c;
        this.f34717h = debugName;
        this.f34718i = ((B) c).f37178f;
    }

    @Override // Lc.o, Lc.p
    public final Collection a(Lc.f kindFilter, Function1 function1) {
        kotlin.jvm.internal.h.g(kindFilter, "kindFilter");
        List listI = i(kindFilter, function1, NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
        Iterable iterable = ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) this.f34713b.f28654a).k;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            y.l0(((p187oc.c) it.next()).a(this.f34718i), arrayList);
        }
        return kotlin.collections.s.P0(arrayList, listI);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.p, Lc.o, Lc.p
    public final InterfaceC1966g d(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        com.ugreen.unisdk.h6magic.custom.ota.a.Z(((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) this.f34713b.f28654a).f34756i, location, this.f34716g, name);
        return super.d(name, location);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.p
    public final kotlin.reflect.jvm.internal.impl.name.b l(kotlin.reflect.jvm.internal.impl.name.h name) {
        kotlin.jvm.internal.h.g(name, "name");
        return new kotlin.reflect.jvm.internal.impl.name.b(this.f34718i, name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.p
    public final Set n() {
        return EmptySet.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.p
    public final Set o() {
        return EmptySet.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.p
    public final Set p() {
        return EmptySet.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.p
    public final boolean q(kotlin.reflect.jvm.internal.impl.name.h name) {
        kotlin.jvm.internal.h.g(name, "name");
        if (super.q(name)) {
            return true;
        }
        Iterable iterable = ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) this.f34713b.f28654a).k;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (((p187oc.c) it.next()).b(this.f34718i, name)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return this.f34717h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.p
    public final void h(ArrayList arrayList, Function1 function1) {
    }
}
