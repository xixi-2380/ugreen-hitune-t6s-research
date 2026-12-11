package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import com.google.android.exoplayer2.P;
import com.iflytek.sparkchain.utils.DataUtil;
import java.util.List;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.protobuf.C2002h;
import kotlin.reflect.jvm.internal.impl.types.C2027l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.k f34749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1982x f34750b;
    public final m c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f34751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC2011b f34752e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.descriptors.F f34753f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m f34754g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o f34755h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final tc.c f34756i;
    public final p j;
    public final Iterable k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final D1.e f34757l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final m f34758m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p187oc.b f34759n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p187oc.d f34760o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C2002h f34761p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.types.checker.m f34762q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final List f34763r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final n f34764s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final j f34765t;

    public l(kotlin.reflect.jvm.internal.impl.storage.k kVar, InterfaceC1982x moduleDescriptor, h hVar, InterfaceC2011b interfaceC2011b, kotlin.reflect.jvm.internal.impl.descriptors.F f10, o oVar, p pVar, Iterable fictitiousClassDescriptorFactories, D1.e eVar, p187oc.b additionalClassPartsProvider, p187oc.d platformDependentDeclarationFilter, C2002h extensionRegistryLite, kotlin.reflect.jvm.internal.impl.types.checker.m kotlinTypeChecker, com.facebook.imagepipeline.cache.m mVar, List list, n enumEntriesDeserializationSupport) {
        m mVar2 = m.c;
        m mVar3 = m.f34769g;
        kotlin.jvm.internal.h.g(moduleDescriptor, "moduleDescriptor");
        kotlin.jvm.internal.h.g(fictitiousClassDescriptorFactories, "fictitiousClassDescriptorFactories");
        kotlin.jvm.internal.h.g(additionalClassPartsProvider, "additionalClassPartsProvider");
        kotlin.jvm.internal.h.g(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        kotlin.jvm.internal.h.g(extensionRegistryLite, "extensionRegistryLite");
        kotlin.jvm.internal.h.g(kotlinTypeChecker, "kotlinTypeChecker");
        kotlin.jvm.internal.h.g(enumEntriesDeserializationSupport, "enumEntriesDeserializationSupport");
        this.f34749a = kVar;
        this.f34750b = moduleDescriptor;
        this.c = mVar2;
        this.f34751d = hVar;
        this.f34752e = interfaceC2011b;
        this.f34753f = f10;
        this.f34754g = mVar3;
        this.f34755h = oVar;
        this.f34756i = tc.c.f37757a;
        this.j = pVar;
        this.k = fictitiousClassDescriptorFactories;
        this.f34757l = eVar;
        this.f34758m = k.f34748a;
        this.f34759n = additionalClassPartsProvider;
        this.f34760o = platformDependentDeclarationFilter;
        this.f34761p = extensionRegistryLite;
        this.f34762q = kotlinTypeChecker;
        this.f34763r = list;
        this.f34764s = enumEntriesDeserializationSupport;
        this.f34765t = new j(this);
    }

    public final com.ugreen.iot.ui.dialog.w a(kotlin.reflect.jvm.internal.impl.descriptors.C c, Dc.f nameResolver, G1.d dVar, Dc.k versionRequirementTable, Dc.a metadataVersion, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.k kVar) {
        kotlin.jvm.internal.h.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.h.g(versionRequirementTable, "versionRequirementTable");
        kotlin.jvm.internal.h.g(metadataVersion, "metadataVersion");
        return new com.ugreen.iot.ui.dialog.w(this, nameResolver, c, dVar, versionRequirementTable, metadataVersion, kVar, null, EmptyList.INSTANCE);
    }

    public final InterfaceC1964e b(kotlin.reflect.jvm.internal.impl.name.b classId) {
        kotlin.jvm.internal.h.g(classId, "classId");
        Set set = j.c;
        return this.f34765t.a(classId, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public l(kotlin.reflect.jvm.internal.impl.storage.k kVar, InterfaceC1982x interfaceC1982x, P p3, C2012c c2012c, kotlin.reflect.jvm.internal.impl.descriptors.F f10, Iterable iterable, D1.e eVar, p187oc.b bVar, p187oc.d dVar, C2002h c2002h, kotlin.reflect.jvm.internal.impl.types.checker.m mVar, com.facebook.imagepipeline.cache.m mVar2, int i3) {
        kotlin.reflect.jvm.internal.impl.types.checker.m mVar3;
        m mVar4 = m.f34767e;
        m mVar5 = m.f34768f;
        if ((i3 & DataUtil.SIZE_64K) != 0) {
            kotlin.reflect.jvm.internal.impl.types.checker.m.f34868b.getClass();
            mVar3 = kotlin.reflect.jvm.internal.impl.types.checker.l.f34867b;
        } else {
            mVar3 = mVar;
        }
        this(kVar, interfaceC1982x, p3, c2012c, f10, o.f34771a, mVar4, iterable, eVar, bVar, dVar, c2002h, mVar3, mVar2, kotlin.reflect.full.a.H(C2027l.f34886a), (i3 & 524288) != 0 ? m.f34766d : mVar5);
    }
}
