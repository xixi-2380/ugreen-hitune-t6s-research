package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import com.ugreen.iot.ui.dialog.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.descriptors.K;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.N;
import kotlin.reflect.jvm.internal.impl.descriptors.S;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Modality;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Visibility;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.E;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.y;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.z;
import kotlin.reflect.jvm.internal.impl.types.A;
import p201pc.AbstractC2169b;
import p201pc.C2176i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends AbstractC2169b implements InterfaceC1969j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ProtoBuf$Class f34684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Dc.a f34685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M f34686g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.name.b f34687h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Modality f34688i;
    public final C1972m j;
    public final ClassKind k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final w f34689l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lc.o f34690m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h f34691n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final K f34692o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final i f34693p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final InterfaceC1969j f34694q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.h f34695r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f34696s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f34697t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.h f34698u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.w f34699v;
    public final p177nc.g w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(w outerContext, ProtoBuf$Class classProto, Dc.f nameResolver, Dc.a metadataVersion, M sourceElement) {
        ClassKind classKind;
        Lc.o rVar;
        super(((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) outerContext.f28654a).f34749a, p095h3.d.u(nameResolver, classProto.getFqName()).f());
        kotlin.jvm.internal.h.g(outerContext, "outerContext");
        kotlin.jvm.internal.h.g(classProto, "classProto");
        kotlin.jvm.internal.h.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.h.g(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.h.g(sourceElement, "sourceElement");
        this.f34684e = classProto;
        this.f34685f = metadataVersion;
        this.f34686g = sourceElement;
        this.f34687h = p095h3.d.u(nameResolver, classProto.getFqName());
        this.f34688i = z.a((ProtoBuf$Modality) Dc.e.f1076e.g(classProto.getFlags()));
        this.j = kotlin.reflect.full.a.r((ProtoBuf$Visibility) Dc.e.f1075d.g(classProto.getFlags()));
        ProtoBuf$Class.Kind kind = (ProtoBuf$Class.Kind) Dc.e.f1077f.g(classProto.getFlags());
        switch (kind == null ? -1 : y.f34799b[kind.ordinal()]) {
            case 1:
                classKind = ClassKind.CLASS;
                break;
            case 2:
                classKind = ClassKind.INTERFACE;
                break;
            case 3:
                classKind = ClassKind.ENUM_CLASS;
                break;
            case 4:
                classKind = ClassKind.ENUM_ENTRY;
                break;
            case 5:
                classKind = ClassKind.ANNOTATION_CLASS;
                break;
            case 6:
            case 7:
                classKind = ClassKind.OBJECT;
                break;
            default:
                classKind = ClassKind.CLASS;
                break;
        }
        this.k = classKind;
        List<ProtoBuf$TypeParameter> typeParameterList = classProto.getTypeParameterList();
        kotlin.jvm.internal.h.f(typeParameterList, "getTypeParameterList(...)");
        ProtoBuf$TypeTable typeTable = classProto.getTypeTable();
        kotlin.jvm.internal.h.f(typeTable, "getTypeTable(...)");
        G1.d dVar = new G1.d(typeTable);
        Dc.k kVar = Dc.k.f1097b;
        ProtoBuf$VersionRequirementTable versionRequirementTable = classProto.getVersionRequirementTable();
        kotlin.jvm.internal.h.f(versionRequirementTable, "getVersionRequirementTable(...)");
        w wVarA = outerContext.a(this, typeParameterList, nameResolver, dVar, F0.a.r(versionRequirementTable), metadataVersion);
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.l lVar = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) wVarA.f28654a;
        kotlin.reflect.jvm.internal.impl.storage.k storageManager = lVar.f34749a;
        this.f34689l = wVarA;
        boolean zBooleanValue = Dc.e.f1082m.g(classProto.getFlags()).booleanValue();
        ClassKind classKind2 = ClassKind.ENUM_CLASS;
        int i3 = 1;
        int i10 = 0;
        if (classKind == classKind2) {
            rVar = new Lc.r(storageManager, this, zBooleanValue || kotlin.jvm.internal.h.b(lVar.f34764s.d(), Boolean.TRUE));
        } else {
            rVar = Lc.m.f3262b;
        }
        this.f34690m = rVar;
        this.f34691n = new kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h(this);
        N n6 = K.f34058d;
        ((kotlin.reflect.jvm.internal.impl.types.checker.n) lVar.f34762q).getClass();
        DeserializedClassDescriptor$memberScopeHolder$1 deserializedClassDescriptor$memberScopeHolder$1 = new DeserializedClassDescriptor$memberScopeHolder$1(this);
        n6.getClass();
        kotlin.jvm.internal.h.g(storageManager, "storageManager");
        this.f34692o = new K(this, storageManager, deserializedClassDescriptor$memberScopeHolder$1);
        this.f34693p = classKind == classKind2 ? new i(this) : null;
        InterfaceC1969j interfaceC1969j = (InterfaceC1969j) outerContext.c;
        this.f34694q = interfaceC1969j;
        d dVar2 = new d(this, i3);
        storageManager.getClass();
        this.f34695r = new kotlin.reflect.jvm.internal.impl.storage.h(storageManager, dVar2);
        this.f34696s = new kotlin.reflect.jvm.internal.impl.storage.i(storageManager, new d(this, 2));
        new kotlin.reflect.jvm.internal.impl.storage.h(storageManager, new d(this, 3));
        this.f34697t = new kotlin.reflect.jvm.internal.impl.storage.i(storageManager, new d(this, 4));
        this.f34698u = new kotlin.reflect.jvm.internal.impl.storage.h(storageManager, new d(this, i10));
        Dc.f fVar = (Dc.f) wVarA.f28655b;
        G1.d dVar3 = (G1.d) wVarA.f28656d;
        j jVar = interfaceC1969j instanceof j ? (j) interfaceC1969j : null;
        this.f34699v = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.w(classProto, fVar, dVar3, sourceElement, jVar != null ? jVar.f34699v : null);
        this.w = !Dc.e.c.g(classProto.getFlags()).booleanValue() ? p177nc.f.f36174a : new v(storageManager, new d(this, 5));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final Collection E() {
        return (Collection) this.f34697t.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final C2176i K() {
        return (C2176i) this.f34695r.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final boolean Q0() {
        return Dc.e.f1079h.g(this.f34684e.getFlags()).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final S a0() {
        return (S) this.f34698u.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1970k
    public final M b() {
        return this.f34686g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean c0() {
        return false;
    }

    @Override // p201pc.AbstractC2169b, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final List d0() {
        w wVar = this.f34689l;
        G1.d dVar = (G1.d) wVar.f28656d;
        ProtoBuf$Class protoBuf$Class = this.f34684e;
        kotlin.jvm.internal.h.g(protoBuf$Class, "<this>");
        List<ProtoBuf$Type> contextReceiverTypeList = protoBuf$Class.getContextReceiverTypeList();
        if (contextReceiverTypeList.isEmpty()) {
            contextReceiverTypeList = null;
        }
        if (contextReceiverTypeList == null) {
            List<Integer> contextReceiverTypeIdList = protoBuf$Class.getContextReceiverTypeIdList();
            kotlin.jvm.internal.h.f(contextReceiverTypeIdList, "getContextReceiverTypeIdList(...)");
            ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(contextReceiverTypeIdList));
            for (Integer num : contextReceiverTypeIdList) {
                kotlin.jvm.internal.h.d(num);
                arrayList.add(dVar.k(num.intValue()));
            }
            contextReceiverTypeList = arrayList;
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(contextReceiverTypeList));
        Iterator it = contextReceiverTypeList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new p201pc.u(S0(), new Mc.a(this, ((E) wVar.f28660h).g((ProtoBuf$Type) it.next()), (kotlin.reflect.jvm.internal.impl.name.h) null), p177nc.f.f36174a));
        }
        return arrayList2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1967h
    public final boolean e() {
        return Dc.e.f1078g.g(this.f34684e.getFlags()).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final InterfaceC1969j g() {
        return this.f34694q;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final boolean g0() {
        return Dc.e.f1077f.g(this.f34684e.getFlags()) == ProtoBuf$Class.Kind.COMPANION_OBJECT;
    }

    @Override // p177nc.a
    public final p177nc.g getAnnotations() {
        return this.w;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final ClassKind getKind() {
        return this.k;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final C1972m getVisibility() {
        return this.j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean isExternal() {
        return Dc.e.f1080i.g(this.f34684e.getFlags()).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final boolean isInline() {
        if (!Dc.e.k.g(this.f34684e.getFlags()).booleanValue()) {
            return false;
        }
        Dc.a aVar = this.f34685f;
        int i3 = aVar.f1053b;
        if (i3 >= 1) {
            if (i3 > 1) {
                return false;
            }
            int i10 = aVar.c;
            if (i10 >= 4 && (i10 > 4 || aVar.f1054d > 1)) {
                return false;
            }
        }
        return true;
    }

    @Override // p201pc.y
    public final Lc.n j(kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
        K k = this.f34692o;
        kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.j(k.f34060a);
        return (Lc.n) ve.a.G(k.c, K.f34059e[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final boolean m0() {
        return Dc.e.f1081l.g(this.f34684e.getFlags()).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1967h
    public final List n() {
        return ((E) this.f34689l.f28660h).b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final Modality o() {
        return this.f34688i;
    }

    public final h p() {
        ((kotlin.reflect.jvm.internal.impl.types.checker.n) ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) this.f34689l.f28654a).f34762q).getClass();
        K k = this.f34692o;
        kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.j(k.f34060a);
        return (h) ((Lc.n) ve.a.G(k.c, K.f34059e[0]));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final boolean q() {
        return Dc.e.k.g(this.f34684e.getFlags()).booleanValue() && this.f34685f.a(1, 4, 2);
    }

    public final A r(kotlin.reflect.jvm.internal.impl.name.h hVar) {
        Iterator it = p().c(hVar, NoLookupLocation.FROM_DESERIALIZATION).iterator();
        boolean z10 = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z10) {
                    break;
                }
                break;
            }
            Object next = it.next();
            if (((J) next).V() == null) {
                if (!z10) {
                    z10 = true;
                    obj = next;
                }
            }
            obj = null;
            break;
        }
        J j = (J) obj;
        return (A) (j != null ? j.getType() : null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean r0() {
        return Dc.e.j.g(this.f34684e.getFlags()).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final Lc.n t0() {
        return this.f34690m;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("deserialized ");
        sb2.append(r0() ? "expect " : "");
        sb2.append("class ");
        sb2.append(getName());
        return sb2.toString();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g
    public final kotlin.reflect.jvm.internal.impl.types.K x() {
        return this.f34691n;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e
    public final Collection z() {
        return (Collection) this.f34696s.invoke();
    }
}
