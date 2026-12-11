package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.N;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$MemberKind;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Modality;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Visibility;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import p201pc.G;
import p201pc.H;
import p201pc.I;
import p201pc.P;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.ugreen.iot.ui.dialog.w f34790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2014e f34791b;

    public v(com.ugreen.iot.ui.dialog.w wVar) {
        this.f34790a = wVar;
        l lVar = (l) wVar.f28654a;
        this.f34791b = new C2014e(lVar.f34750b, lVar.f34757l);
    }

    public final L5.a a(InterfaceC1969j interfaceC1969j) {
        if (interfaceC1969j instanceof kotlin.reflect.jvm.internal.impl.descriptors.C) {
            kotlin.reflect.jvm.internal.impl.name.c cVar = ((p201pc.B) ((kotlin.reflect.jvm.internal.impl.descriptors.C) interfaceC1969j)).f37178f;
            com.ugreen.iot.ui.dialog.w wVar = this.f34790a;
            return new x(cVar, (Dc.f) wVar.f28655b, (G1.d) wVar.f28656d, (kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.k) wVar.f28659g);
        }
        if (interfaceC1969j instanceof kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j) {
            return ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j) interfaceC1969j).f34699v;
        }
        return null;
    }

    public final p177nc.g b(GeneratedMessageLite.ExtendableMessage extendableMessage, int i3, AnnotatedCallableKind annotatedCallableKind) {
        return !Dc.e.c.g(i3).booleanValue() ? p177nc.f.f36174a : new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.v(((l) this.f34790a.f28654a).f34749a, new s(this, extendableMessage, annotatedCallableKind, 0));
    }

    public final p177nc.g c(ProtoBuf$Property protoBuf$Property, boolean z10) {
        return !Dc.e.c.g(protoBuf$Property.getFlags()).booleanValue() ? p177nc.f.f36174a : new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.v(((l) this.f34790a.f28654a).f34749a, new t(this, z10, protoBuf$Property));
    }

    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c d(ProtoBuf$Constructor protoBuf$Constructor, boolean z10) {
        com.ugreen.iot.ui.dialog.w wVar = this.f34790a;
        InterfaceC1969j interfaceC1969j = (InterfaceC1969j) wVar.c;
        kotlin.jvm.internal.h.e(interfaceC1969j, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        InterfaceC1964e interfaceC1964e = (InterfaceC1964e) interfaceC1969j;
        int flags = protoBuf$Constructor.getFlags();
        AnnotatedCallableKind annotatedCallableKind = AnnotatedCallableKind.FUNCTION;
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c cVar = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.c(interfaceC1964e, null, b(protoBuf$Constructor, flags, annotatedCallableKind), z10, CallableMemberDescriptor$Kind.DECLARATION, protoBuf$Constructor, (Dc.f) wVar.f28655b, (G1.d) wVar.f28656d, (Dc.k) wVar.f28657e, (kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.k) wVar.f28659g, null);
        v vVar = (v) wVar.a(cVar, EmptyList.INSTANCE, (Dc.f) wVar.f28655b, (G1.d) wVar.f28656d, (Dc.k) wVar.f28657e, (Dc.a) wVar.f28658f).f28661i;
        List<ProtoBuf$ValueParameter> valueParameterList = protoBuf$Constructor.getValueParameterList();
        kotlin.jvm.internal.h.f(valueParameterList, "getValueParameterList(...)");
        cVar.U1(vVar.g(valueParameterList, protoBuf$Constructor, annotatedCallableKind), kotlin.reflect.full.a.r((ProtoBuf$Visibility) Dc.e.f1075d.g(protoBuf$Constructor.getFlags())));
        cVar.Q1(interfaceC1964e.l());
        cVar.f37292s = interfaceC1964e.r0();
        cVar.w = !Dc.e.f1084o.g(protoBuf$Constructor.getFlags()).booleanValue();
        return cVar;
    }

    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.s e(ProtoBuf$Function protoBuf$Function) {
        int flags;
        AbstractC2037w abstractC2037wG;
        com.ugreen.iot.ui.dialog.w wVar = this.f34790a;
        Dc.f fVar = (Dc.f) wVar.f28655b;
        G1.d dVar = (G1.d) wVar.f28656d;
        if (protoBuf$Function.hasFlags()) {
            flags = protoBuf$Function.getFlags();
        } else {
            int oldFlags = protoBuf$Function.getOldFlags();
            flags = ((oldFlags >> 8) << 6) + (oldFlags & 63);
        }
        int i3 = flags;
        AnnotatedCallableKind annotatedCallableKind = AnnotatedCallableKind.FUNCTION;
        p177nc.g gVarB = b(protoBuf$Function, i3, annotatedCallableKind);
        boolean zHasReceiverType = protoBuf$Function.hasReceiverType();
        p177nc.e eVar = p177nc.f.f36174a;
        p177nc.g aVar = (zHasReceiverType || protoBuf$Function.hasReceiverTypeId()) ? new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a(((l) wVar.f28654a).f34749a, new s(this, protoBuf$Function, annotatedCallableKind, 1)) : eVar;
        Dc.k kVar = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.g((InterfaceC1969j) wVar.c).c(p095h3.d.y(fVar, protoBuf$Function.getName())).equals(B.f34645a) ? Dc.k.f1097b : (Dc.k) wVar.f28657e;
        p177nc.g gVar = aVar;
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.s sVar = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.s((InterfaceC1969j) wVar.c, null, gVarB, p095h3.d.y(fVar, protoBuf$Function.getName()), kotlin.reflect.full.a.L((ProtoBuf$MemberKind) Dc.e.f1085p.g(i3)), protoBuf$Function, (Dc.f) wVar.f28655b, dVar, kVar, (kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.k) wVar.f28659g, null);
        List<ProtoBuf$TypeParameter> typeParameterList = protoBuf$Function.getTypeParameterList();
        kotlin.jvm.internal.h.f(typeParameterList, "getTypeParameterList(...)");
        com.ugreen.iot.ui.dialog.w wVarA = wVar.a(sVar, typeParameterList, (Dc.f) wVar.f28655b, (G1.d) wVar.f28656d, (Dc.k) wVar.f28657e, (Dc.a) wVar.f28658f);
        E e10 = (E) wVarA.f28660h;
        ProtoBuf$Type protoBuf$TypeB = Dc.j.b(protoBuf$Function, dVar);
        p201pc.u uVarK = (protoBuf$TypeB == null || (abstractC2037wG = e10.g(protoBuf$TypeB)) == null) ? null : Gc.p.k(sVar, abstractC2037wG, gVar);
        InterfaceC1969j interfaceC1969j = (InterfaceC1969j) wVar.c;
        InterfaceC1964e interfaceC1964e = interfaceC1969j instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1969j : null;
        p201pc.u uVarS0 = interfaceC1964e != null ? interfaceC1964e.S0() : null;
        List<ProtoBuf$Type> contextReceiverTypeList = protoBuf$Function.getContextReceiverTypeList();
        if (contextReceiverTypeList.isEmpty()) {
            contextReceiverTypeList = null;
        }
        if (contextReceiverTypeList == null) {
            List<Integer> contextReceiverTypeIdList = protoBuf$Function.getContextReceiverTypeIdList();
            kotlin.jvm.internal.h.f(contextReceiverTypeIdList, "getContextReceiverTypeIdList(...)");
            ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(contextReceiverTypeIdList));
            for (Integer num : contextReceiverTypeIdList) {
                kotlin.jvm.internal.h.d(num);
                arrayList.add(dVar.k(num.intValue()));
            }
            contextReceiverTypeList = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        int i10 = 0;
        for (Object obj : contextReceiverTypeList) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                kotlin.collections.t.g0();
                throw null;
            }
            p201pc.u uVarE = Gc.p.e(sVar, e10.g((ProtoBuf$Type) obj), null, eVar, i10);
            if (uVarE != null) {
                arrayList2.add(uVarE);
            }
            i10 = i11;
        }
        List listB = e10.b();
        v vVar = (v) wVarA.f28661i;
        List<ProtoBuf$ValueParameter> valueParameterList = protoBuf$Function.getValueParameterList();
        kotlin.jvm.internal.h.f(valueParameterList, "getValueParameterList(...)");
        sVar.U1(uVarK, uVarS0, arrayList2, listB, vVar.g(valueParameterList, protoBuf$Function, AnnotatedCallableKind.FUNCTION), e10.g(Dc.j.c(protoBuf$Function, dVar)), z.a((ProtoBuf$Modality) Dc.e.f1076e.g(i3)), kotlin.reflect.full.a.r((ProtoBuf$Visibility) Dc.e.f1075d.g(i3)), kotlin.collections.E.J());
        sVar.f37287n = Dc.e.f1086q.g(i3).booleanValue();
        sVar.f37288o = Dc.e.f1087r.g(i3).booleanValue();
        sVar.f37289p = Dc.e.f1090u.g(i3).booleanValue();
        sVar.f37290q = Dc.e.f1088s.g(i3).booleanValue();
        sVar.f37291r = Dc.e.f1089t.g(i3).booleanValue();
        sVar.f37295v = Dc.e.f1091v.g(i3).booleanValue();
        sVar.f37292s = Dc.e.w.g(i3).booleanValue();
        sVar.w = !Dc.e.x.g(i3).booleanValue();
        ((l) wVar.f28654a).f34758m.getClass();
        return sVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [pc.I] */
    /* JADX WARN: Type inference failed for: r2v28, types: [kotlin.reflect.jvm.internal.impl.storage.h] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [kotlin.reflect.jvm.internal.impl.descriptors.J, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.r, pc.G] */
    /* JADX WARN: Type inference failed for: r4v21 */
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.r f(ProtoBuf$Property protoBuf$Property) throws Throwable {
        int flags;
        v vVar;
        p177nc.g aVar;
        Throwable th;
        Dc.b bVar;
        ?? r5;
        H hF;
        v vVar2;
        H h10;
        boolean z10;
        ?? G3;
        G g3;
        AbstractC2037w abstractC2037wG;
        com.ugreen.iot.ui.dialog.w wVar = this.f34790a;
        G1.d dVar = (G1.d) wVar.f28656d;
        if (protoBuf$Property.hasFlags()) {
            flags = protoBuf$Property.getFlags();
        } else {
            int oldFlags = protoBuf$Property.getOldFlags();
            flags = ((oldFlags >> 8) << 6) + (oldFlags & 63);
        }
        com.ugreen.iot.ui.dialog.w wVar2 = wVar;
        G rVar = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.r((InterfaceC1969j) wVar.c, null, b(protoBuf$Property, flags, AnnotatedCallableKind.PROPERTY), z.a((ProtoBuf$Modality) Dc.e.f1076e.g(flags)), kotlin.reflect.full.a.r((ProtoBuf$Visibility) Dc.e.f1075d.g(flags)), Dc.e.f1092y.g(flags).booleanValue(), p095h3.d.y((Dc.f) wVar.f28655b, protoBuf$Property.getName()), kotlin.reflect.full.a.L((ProtoBuf$MemberKind) Dc.e.f1085p.g(flags)), Dc.e.f1061C.g(flags).booleanValue(), Dc.e.f1060B.g(flags).booleanValue(), Dc.e.f1063E.g(flags).booleanValue(), Dc.e.f1064F.g(flags).booleanValue(), Dc.e.f1065G.g(flags).booleanValue(), protoBuf$Property, (Dc.f) wVar.f28655b, dVar, (Dc.k) wVar.f28657e, (kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.k) wVar.f28659g);
        List<ProtoBuf$TypeParameter> typeParameterList = protoBuf$Property.getTypeParameterList();
        kotlin.jvm.internal.h.f(typeParameterList, "getTypeParameterList(...)");
        com.ugreen.iot.ui.dialog.w wVarA = wVar2.a(rVar, typeParameterList, (Dc.f) wVar2.f28655b, (G1.d) wVar2.f28656d, (Dc.k) wVar2.f28657e, (Dc.a) wVar2.f28658f);
        E e10 = (E) wVarA.f28660h;
        int i3 = flags;
        boolean zBooleanValue = Dc.e.f1093z.g(i3).booleanValue();
        p177nc.e eVar = p177nc.f.f36174a;
        if (zBooleanValue && (protoBuf$Property.hasReceiverType() || protoBuf$Property.hasReceiverTypeId())) {
            vVar = this;
            aVar = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a(((l) wVar2.f28654a).f34749a, new s(vVar, protoBuf$Property, AnnotatedCallableKind.PROPERTY_GETTER, 1));
        } else {
            vVar = this;
            aVar = eVar;
        }
        AbstractC2037w abstractC2037wG2 = e10.g(Dc.j.d(protoBuf$Property, dVar));
        List listB = e10.b();
        InterfaceC1969j interfaceC1969j = (InterfaceC1969j) wVar2.c;
        InterfaceC1964e interfaceC1964e = interfaceC1969j instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1969j : null;
        p201pc.u uVarS0 = interfaceC1964e != null ? interfaceC1964e.S0() : null;
        ProtoBuf$Type receiverType = protoBuf$Property.hasReceiverType() ? protoBuf$Property.getReceiverType() : protoBuf$Property.hasReceiverTypeId() ? dVar.k(protoBuf$Property.getReceiverTypeId()) : null;
        p201pc.u uVarK = (receiverType == null || (abstractC2037wG = e10.g(receiverType)) == null) ? null : Gc.p.k(rVar, abstractC2037wG, aVar);
        List<ProtoBuf$Type> contextReceiverTypeList = protoBuf$Property.getContextReceiverTypeList();
        if (contextReceiverTypeList.isEmpty()) {
            contextReceiverTypeList = null;
        }
        if (contextReceiverTypeList == null) {
            List<Integer> contextReceiverTypeIdList = protoBuf$Property.getContextReceiverTypeIdList();
            kotlin.jvm.internal.h.f(contextReceiverTypeIdList, "getContextReceiverTypeIdList(...)");
            ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(contextReceiverTypeIdList));
            for (Integer num : contextReceiverTypeIdList) {
                kotlin.jvm.internal.h.d(num);
                arrayList.add(dVar.k(num.intValue()));
            }
            contextReceiverTypeList = arrayList;
        }
        AbstractC2037w abstractC2037w = abstractC2037wG2;
        p201pc.u uVar = uVarK;
        p201pc.u uVar2 = uVarS0;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(contextReceiverTypeList));
        int i10 = 0;
        for (Object obj : contextReceiverTypeList) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                kotlin.collections.t.g0();
                throw null;
            }
            arrayList2.add(Gc.p.e(rVar, e10.g((ProtoBuf$Type) obj), null, eVar, i10));
            abstractC2037w = abstractC2037w;
            i10 = i11;
        }
        rVar.N1(abstractC2037w, listB, uVar2, uVar, arrayList2);
        Dc.b bVar2 = Dc.e.c;
        boolean zBooleanValue2 = bVar2.g(i3).booleanValue();
        Dc.c cVar = Dc.e.f1075d;
        ProtoBuf$Visibility protoBuf$Visibility = (ProtoBuf$Visibility) cVar.g(i3);
        Dc.c cVar2 = Dc.e.f1076e;
        ProtoBuf$Modality protoBuf$Modality = (ProtoBuf$Modality) cVar2.g(i3);
        if (protoBuf$Visibility == null) {
            Dc.e.a(10);
            throw null;
        }
        if (protoBuf$Modality == null) {
            Dc.e.a(11);
            throw null;
        }
        int number = (zBooleanValue2 ? 1 << bVar2.f1058b : 0) | (protoBuf$Modality.getNumber() << cVar2.f1058b) | (protoBuf$Visibility.getNumber() << cVar.f1058b);
        Dc.b bVar3 = Dc.e.f1069K;
        bVar3.getClass();
        Dc.b bVar4 = Dc.e.f1070L;
        bVar4.getClass();
        Dc.b bVar5 = Dc.e.f1071M;
        bVar5.getClass();
        N n6 = M.f34062q1;
        if (zBooleanValue) {
            int getterFlags = protoBuf$Property.hasGetterFlags() ? protoBuf$Property.getGetterFlags() : number;
            boolean zBooleanValue3 = bVar3.g(getterFlags).booleanValue();
            boolean zBooleanValue4 = bVar4.g(getterFlags).booleanValue();
            boolean zBooleanValue5 = bVar5.g(getterFlags).booleanValue();
            p177nc.g gVarB = vVar.b(protoBuf$Property, getterFlags, AnnotatedCallableKind.PROPERTY_GETTER);
            if (zBooleanValue3) {
                CallableMemberDescriptor$Kind kind = rVar.getKind();
                bVar = bVar3;
                th = null;
                G g10 = rVar;
                hF = new H(g10, gVarB, z.a((ProtoBuf$Modality) cVar2.g(getterFlags)), kotlin.reflect.full.a.r((ProtoBuf$Visibility) cVar.g(getterFlags)), !zBooleanValue3, zBooleanValue4, zBooleanValue5, kind, null, n6);
                g3 = g10;
            } else {
                bVar = bVar3;
                th = null;
                G g11 = rVar;
                hF = Gc.p.f(g11, gVarB);
                g3 = g11;
            }
            hF.J1(g3.getReturnType());
            r5 = g3;
        } else {
            wVar2 = wVar2;
            th = null;
            bVar = bVar3;
            cVar = cVar;
            cVar2 = cVar2;
            i3 = i3;
            wVarA = wVarA;
            bVar4 = bVar4;
            r5 = rVar;
            bVar5 = bVar5;
            hF = null;
        }
        if (Dc.e.f1059A.g(i3).booleanValue()) {
            if (protoBuf$Property.hasSetterFlags()) {
                number = protoBuf$Property.getSetterFlags();
            }
            int i12 = number;
            boolean zBooleanValue6 = bVar.g(i12).booleanValue();
            boolean zBooleanValue7 = bVar4.g(i12).booleanValue();
            boolean zBooleanValue8 = bVar5.g(i12).booleanValue();
            AnnotatedCallableKind annotatedCallableKind = AnnotatedCallableKind.PROPERTY_SETTER;
            vVar2 = this;
            p177nc.g gVarB2 = vVar2.b(protoBuf$Property, i12, annotatedCallableKind);
            if (zBooleanValue6) {
                h10 = hF;
                z10 = true;
                I i13 = new I(r5, gVarB2, z.a((ProtoBuf$Modality) cVar2.g(i12)), kotlin.reflect.full.a.r((ProtoBuf$Visibility) cVar.g(i12)), !zBooleanValue6, zBooleanValue7, zBooleanValue8, r5.getKind(), null, n6);
                com.ugreen.iot.ui.dialog.w wVar3 = wVarA;
                U u3 = (U) kotlin.collections.s.T0(((v) wVar3.a(i13, EmptyList.INSTANCE, (Dc.f) wVar3.f28655b, (G1.d) wVar3.f28656d, (Dc.k) wVar3.f28657e, (Dc.a) wVar3.f28658f).f28661i).g(kotlin.reflect.full.a.H(protoBuf$Property.getSetterValueParameter()), protoBuf$Property, annotatedCallableKind));
                if (u3 == null) {
                    I.T0(6);
                    throw th;
                }
                i13.f37209n = u3;
                G3 = i13;
            } else {
                h10 = hF;
                z10 = true;
                G3 = Gc.p.g(r5, gVarB2);
            }
        } else {
            vVar2 = this;
            h10 = hF;
            z10 = true;
            G3 = th;
        }
        if (Dc.e.f1062D.g(i3).booleanValue()) {
            r5.L1(th, new r(vVar2, protoBuf$Property, r5, 0));
        }
        InterfaceC1969j interfaceC1969j2 = (InterfaceC1969j) wVar2.c;
        InterfaceC1964e interfaceC1964e2 = interfaceC1969j2 instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1969j2 : null;
        if ((interfaceC1964e2 != null ? interfaceC1964e2.getKind() : null) == ClassKind.ANNOTATION_CLASS) {
            r5.L1(null, new r(vVar2, protoBuf$Property, r5, 1));
        }
        r5.K1(h10, G3, new p201pc.r(vVar2.c(protoBuf$Property, false)), new p201pc.r(vVar2.c(protoBuf$Property, z10)));
        return r5;
    }

    public final List g(List list, GeneratedMessageLite.ExtendableMessage extendableMessage, AnnotatedCallableKind annotatedCallableKind) {
        int i3;
        p177nc.g vVar;
        v vVar2 = this;
        com.ugreen.iot.ui.dialog.w wVar = vVar2.f34790a;
        G1.d dVar = (G1.d) wVar.f28656d;
        E e10 = (E) wVar.f28660h;
        InterfaceC1969j interfaceC1969j = (InterfaceC1969j) wVar.c;
        kotlin.jvm.internal.h.e(interfaceC1969j, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        InterfaceC1961b interfaceC1961b = (InterfaceC1961b) interfaceC1969j;
        InterfaceC1969j interfaceC1969jG = interfaceC1961b.g();
        kotlin.jvm.internal.h.f(interfaceC1969jG, "getContainingDeclaration(...)");
        L5.a aVarA = vVar2.a(interfaceC1969jG);
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(list));
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            AbstractC2037w abstractC2037wG = null;
            if (i10 < 0) {
                kotlin.collections.t.g0();
                throw null;
            }
            ProtoBuf$ValueParameter protoBuf$ValueParameter = (ProtoBuf$ValueParameter) obj;
            int flags = protoBuf$ValueParameter.hasFlags() ? protoBuf$ValueParameter.getFlags() : 0;
            if (aVarA == null || !Dc.e.c.g(flags).booleanValue()) {
                i3 = i10;
                vVar = p177nc.f.f36174a;
            } else {
                i3 = i10;
                vVar = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.v(((l) wVar.f28654a).f34749a, new u(vVar2, aVarA, extendableMessage, annotatedCallableKind, i3, protoBuf$ValueParameter));
            }
            kotlin.reflect.jvm.internal.impl.name.h hVarY = p095h3.d.y((Dc.f) wVar.f28655b, protoBuf$ValueParameter.getName());
            AbstractC2037w abstractC2037wG2 = e10.g(Dc.j.e(protoBuf$ValueParameter, dVar));
            boolean zBooleanValue = Dc.e.f1066H.g(flags).booleanValue();
            boolean zBooleanValue2 = Dc.e.f1067I.g(flags).booleanValue();
            boolean zBooleanValue3 = Dc.e.f1068J.g(flags).booleanValue();
            ProtoBuf$Type varargElementType = protoBuf$ValueParameter.hasVarargElementType() ? protoBuf$ValueParameter.getVarargElementType() : protoBuf$ValueParameter.hasVarargElementTypeId() ? dVar.k(protoBuf$ValueParameter.getVarargElementTypeId()) : null;
            if (varargElementType != null) {
                abstractC2037wG = e10.g(varargElementType);
            }
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new P(interfaceC1961b, null, i3, vVar, hVarY, abstractC2037wG2, zBooleanValue, zBooleanValue2, zBooleanValue3, abstractC2037wG, M.f34062q1));
            arrayList = arrayList2;
            i10 = i11;
            vVar2 = this;
        }
        return kotlin.collections.s.e1(arrayList);
    }
}
