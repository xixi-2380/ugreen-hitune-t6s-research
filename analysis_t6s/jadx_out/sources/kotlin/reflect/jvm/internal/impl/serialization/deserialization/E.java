package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.InterfaceC1946f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.P;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.C2020e;
import kotlin.reflect.jvm.internal.impl.types.C2023h;
import kotlin.reflect.jvm.internal.impl.types.C2027l;
import kotlin.reflect.jvm.internal.impl.types.C2028m;
import kotlin.reflect.jvm.internal.impl.types.H;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.U;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p129jc.C1905b;
import p201pc.AbstractC2173f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.ugreen.iot.ui.dialog.w f34650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E f34651b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f34652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.j f34653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.j f34654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f34655g;

    public E(com.ugreen.iot.ui.dialog.w wVar, E e10, List typeParameterProtos, String debugName, String str) {
        Map linkedHashMap;
        kotlin.jvm.internal.h.g(typeParameterProtos, "typeParameterProtos");
        kotlin.jvm.internal.h.g(debugName, "debugName");
        this.f34650a = wVar;
        this.f34651b = e10;
        this.c = debugName;
        this.f34652d = str;
        kotlin.reflect.jvm.internal.impl.storage.k kVar = ((l) wVar.f28654a).f34749a;
        this.f34653e = kVar.d(new C(this, 0));
        this.f34654f = kVar.d(new C(this, 1));
        if (typeParameterProtos.isEmpty()) {
            linkedHashMap = kotlin.collections.E.J();
        } else {
            linkedHashMap = new LinkedHashMap();
            Iterator it = typeParameterProtos.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                ProtoBuf$TypeParameter protoBuf$TypeParameter = (ProtoBuf$TypeParameter) it.next();
                linkedHashMap.put(Integer.valueOf(protoBuf$TypeParameter.getId()), new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.u(this.f34650a, protoBuf$TypeParameter, i3));
                i3++;
            }
        }
        this.f34655g = linkedHashMap;
    }

    public static kotlin.reflect.jvm.internal.impl.types.A a(kotlin.reflect.jvm.internal.impl.types.A a2, AbstractC2037w abstractC2037w) {
        p152lc.i iVarU = kotlin.reflect.full.a.u(a2);
        p177nc.g annotations = a2.getAnnotations();
        AbstractC2037w abstractC2037wV = com.bumptech.glide.c.v(a2);
        List listR = com.bumptech.glide.c.r(a2);
        List listA0 = kotlin.collections.s.A0(1, com.bumptech.glide.c.w(a2));
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(listA0));
        Iterator it = listA0.iterator();
        while (it.hasNext()) {
            arrayList.add(((N) it.next()).b());
        }
        return com.bumptech.glide.c.k(iVarU, annotations, abstractC2037wV, listR, arrayList, abstractC2037w, true).y(a2.t());
    }

    public static final ArrayList e(ProtoBuf$Type protoBuf$Type, E e10) {
        List<ProtoBuf$Type.Argument> argumentList = protoBuf$Type.getArgumentList();
        kotlin.jvm.internal.h.f(argumentList, "getArgumentList(...)");
        ProtoBuf$Type protoBuf$TypeA = Dc.j.a(protoBuf$Type, (G1.d) e10.f34650a.f28656d);
        Iterable iterableE = protoBuf$TypeA != null ? e(protoBuf$TypeA, e10) : null;
        if (iterableE == null) {
            iterableE = EmptyList.INSTANCE;
        }
        return kotlin.collections.s.P0(iterableE, argumentList);
    }

    public static H f(List list, p177nc.g gVar, K k, InterfaceC1969j interfaceC1969j) {
        H hR;
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((C2027l) it.next()).getClass();
            if (gVar.isEmpty()) {
                H.f34826b.getClass();
                hR = H.c;
            } else {
                kotlin.reflect.jvm.internal.impl.load.java.z zVar = H.f34826b;
                List listH = kotlin.reflect.full.a.H(new C2023h(gVar));
                zVar.getClass();
                hR = kotlin.reflect.jvm.internal.impl.load.java.z.R(listH);
            }
            arrayList.add(hR);
        }
        ArrayList arrayListI0 = kotlin.collections.u.i0(arrayList);
        H.f34826b.getClass();
        return kotlin.reflect.jvm.internal.impl.load.java.z.R(arrayListI0);
    }

    public static final InterfaceC1964e h(E e10, ProtoBuf$Type protoBuf$Type, int i3) {
        com.ugreen.iot.ui.dialog.w wVar = e10.f34650a;
        kotlin.reflect.jvm.internal.impl.name.b bVarU = p095h3.d.u((Dc.f) wVar.f28655b, i3);
        kotlin.sequences.q qVarA0 = kotlin.sequences.m.a0(kotlin.sequences.m.Z(new C(e10, 2), protoBuf$Type), D.f34648b);
        ArrayList arrayList = new ArrayList();
        Iterator it = qVarA0.iterator();
        while (true) {
            kotlin.sequences.p pVar = (kotlin.sequences.p) it;
            if (!pVar.hasNext()) {
                break;
            }
            arrayList.add(pVar.next());
        }
        int iR = kotlin.sequences.m.R(kotlin.sequences.m.Z(new PropertyReference1() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer$typeConstructor$notFoundClass$classNestingLevel$1
            @Override // kotlin.jvm.internal.PropertyReference1, kotlin.reflect.v
            public Object get(Object obj) {
                return ((kotlin.reflect.jvm.internal.impl.name.b) obj).e();
            }

            @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.InterfaceC1943c
            public String getName() {
                return "outerClassId";
            }

            @Override // kotlin.jvm.internal.CallableReference
            public InterfaceC1946f getOwner() {
                return kotlin.jvm.internal.k.f33897a.b(kotlin.reflect.jvm.internal.impl.name.b.class);
            }

            @Override // kotlin.jvm.internal.CallableReference
            public String getSignature() {
                return "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;";
            }
        }, bVarU));
        while (arrayList.size() < iR) {
            arrayList.add(0);
        }
        return ((l) wVar.f28654a).f34757l.C(bVarU, arrayList);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    public final List b() {
        return kotlin.collections.s.e1(this.f34655g.values());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    public final Q c(int i3) {
        Q q3 = (Q) this.f34655g.get(Integer.valueOf(i3));
        if (q3 != null) {
            return q3;
        }
        E e10 = this.f34651b;
        if (e10 != null) {
            return e10.c(i3);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02da  */
    /* JADX WARN: Code duplicated, block: B:105:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:107:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:108:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:109:0x0303  */
    /* JADX WARN: Code duplicated, block: B:112:0x031f  */
    /* JADX WARN: Code duplicated, block: B:114:0x032d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0332  */
    /* JADX WARN: Code duplicated, block: B:119:0x033d  */
    /* JADX WARN: Code duplicated, block: B:126:0x035a  */
    /* JADX WARN: Code duplicated, block: B:127:0x035f  */
    /* JADX WARN: Code duplicated, block: B:130:0x036b  */
    /* JADX WARN: Code duplicated, block: B:137:0x0393  */
    /* JADX WARN: Code duplicated, block: B:138:0x0396  */
    /* JADX WARN: Code duplicated, block: B:140:0x039a  */
    /* JADX WARN: Code duplicated, block: B:141:0x039f  */
    /* JADX WARN: Code duplicated, block: B:144:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:145:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:147:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:148:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:149:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:151:0x03da  */
    /* JADX WARN: Code duplicated, block: B:153:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:154:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:158:0x0405  */
    /* JADX WARN: Code duplicated, block: B:159:0x040a  */
    /* JADX WARN: Code duplicated, block: B:161:0x0410  */
    /* JADX WARN: Code duplicated, block: B:162:0x0419  */
    /* JADX WARN: Code duplicated, block: B:164:0x041d  */
    /* JADX WARN: Code duplicated, block: B:166:0x0427 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:168:0x0235 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x01cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x012f  */
    /* JADX WARN: Code duplicated, block: B:46:0x014d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0179  */
    /* JADX WARN: Code duplicated, block: B:51:0x0181  */
    /* JADX WARN: Code duplicated, block: B:53:0x019c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x019e  */
    /* JADX WARN: Code duplicated, block: B:55:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:56:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:58:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:60:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:64:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:66:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:74:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:76:0x0202  */
    /* JADX WARN: Code duplicated, block: B:77:0x020b  */
    /* JADX WARN: Code duplicated, block: B:79:0x020f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0223  */
    /* JADX WARN: Instruction removed from duplicated block: B:154:0x03e2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:66:0x01d5, please report this as an issue */
    public final kotlin.reflect.jvm.internal.impl.types.A d(ProtoBuf$Type proto, boolean z10) {
        K kD;
        InterfaceC1966g interfaceC1966gH;
        Object next;
        H hF;
        ArrayList arrayList;
        int i3;
        List arguments;
        kotlin.reflect.jvm.internal.impl.types.A aT;
        C2028m c2028mO;
        boolean nullable;
        int size;
        kotlin.reflect.jvm.internal.impl.types.A aT2;
        InterfaceC1966g interfaceC1966gA;
        p165mc.k kVarU;
        N n6;
        AbstractC2037w abstractC2037wB;
        InterfaceC1966g interfaceC1966gA2;
        kotlin.reflect.jvm.internal.impl.name.c cVarG;
        AbstractC2037w abstractC2037wB2;
        InterfaceC1961b interfaceC1961b;
        kotlin.reflect.jvm.internal.impl.name.c cVarC;
        int size2;
        ProtoBuf$Type protoBuf$TypeK;
        int i10;
        ProtoBuf$Type.Argument argument;
        Q q3;
        ProtoBuf$Type.Argument.Projection projection;
        int i11;
        Variance variance;
        ProtoBuf$Type protoBuf$TypeK2;
        Object f10;
        com.ugreen.iot.ui.dialog.w wVar = this.f34650a;
        G1.d dVar = (G1.d) wVar.f28656d;
        l lVar = (l) wVar.f28654a;
        InterfaceC1969j interfaceC1969j = (InterfaceC1969j) wVar.c;
        kotlin.jvm.internal.h.g(proto, "proto");
        if (proto.hasClassName()) {
            if (p095h3.d.u((Dc.f) wVar.f28655b, proto.getClassName()).c) {
                ((l) wVar.f28654a).f34754g.getClass();
            }
        } else if (proto.hasTypeAliasName()) {
            if (p095h3.d.u((Dc.f) wVar.f28655b, proto.getTypeAliasName()).c) {
                ((l) wVar.f28654a).f34754g.getClass();
            }
        }
        if (!proto.hasClassName()) {
            if (proto.hasTypeParameter()) {
                interfaceC1966gH = c(proto.getTypeParameter());
                if (interfaceC1966gH == null) {
                    Oc.i iVar = Oc.i.f3935a;
                    kD = Oc.i.d(ErrorTypeKind.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER, String.valueOf(proto.getTypeParameter()), this.f34652d);
                }
            } else if (proto.hasTypeParameterName()) {
                String string = ((Dc.f) wVar.f28655b).getString(proto.getTypeParameterName());
                Iterator it = b().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!kotlin.jvm.internal.h.b(((Q) next).getName().b(), string));
                Q q6 = (Q) next;
                if (q6 == null) {
                    Oc.i iVar2 = Oc.i.f3935a;
                    kD = Oc.i.d(ErrorTypeKind.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME, string, interfaceC1969j.toString());
                } else {
                    interfaceC1966gH = q6;
                }
            } else if (proto.hasTypeAliasName()) {
                interfaceC1966gH = (InterfaceC1966g) this.f34654f.invoke(Integer.valueOf(proto.getTypeAliasName()));
                if (interfaceC1966gH == null) {
                    interfaceC1966gH = h(this, proto, proto.getTypeAliasName());
                }
            } else {
                Oc.i iVar3 = Oc.i.f3935a;
                kD = Oc.i.d(ErrorTypeKind.UNKNOWN_TYPE, new String[0]);
            }
            boolean z11 = true;
            if (Oc.i.f(kD.a())) {
                Oc.i iVar4 = Oc.i.f3935a;
                ErrorTypeKind kind = ErrorTypeKind.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR;
                String[] strArr = {kD.toString()};
                kotlin.jvm.internal.h.g(kind, "kind");
                return Oc.i.e(kind, EmptyList.INSTANCE, kD, (String[]) Arrays.copyOf(strArr, 1));
            }
            kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a aVar = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a(lVar.f34749a, new C1905b(8, this, proto));
            hF = f(lVar.f34763r, aVar, kD, interfaceC1969j);
            ArrayList arrayListE = e(proto, this);
            arrayList = new ArrayList(kotlin.collections.u.h0(arrayListE));
            i3 = 0;
            for (Object obj : arrayListE) {
                i10 = i3 + 1;
                if (i3 >= 0) {
                    kotlin.collections.t.g0();
                    throw null;
                }
                argument = (ProtoBuf$Type.Argument) obj;
                List parameters = kD.getParameters();
                kotlin.jvm.internal.h.f(parameters, "getParameters(...)");
                q3 = (Q) kotlin.collections.s.F0(i3, parameters);
                if (argument.getProjection() == ProtoBuf$Type.Argument.Projection.STAR) {
                    projection = argument.getProjection();
                    kotlin.jvm.internal.h.f(projection, "getProjection(...)");
                    i11 = y.f34800d[projection.ordinal()];
                    if (i11 != 1) {
                        variance = Variance.IN_VARIANCE;
                    } else if (i11 != 2) {
                        variance = Variance.OUT_VARIANCE;
                    } else {
                        if (i11 != 3) {
                            if (i11 != 4) {
                                throw new NoWhenBranchMatchedException();
                            }
                            throw new IllegalArgumentException("Only IN, OUT and INV are supported. Actual argument: " + projection);
                        }
                        variance = Variance.INVARIANT;
                    }
                    if (argument.hasType()) {
                        protoBuf$TypeK2 = argument.getType();
                    } else if (argument.hasTypeId()) {
                        protoBuf$TypeK2 = dVar.k(argument.getTypeId());
                    } else {
                        protoBuf$TypeK2 = null;
                    }
                    if (protoBuf$TypeK2 == null) {
                        f10 = new kotlin.reflect.jvm.internal.impl.types.F(Oc.i.c(ErrorTypeKind.NO_RECORDED_TYPE, argument.toString()));
                    } else {
                        f10 = new kotlin.reflect.jvm.internal.impl.types.F(g(protoBuf$TypeK2), variance);
                    }
                } else if (q3 == null) {
                    f10 = new kotlin.reflect.jvm.internal.impl.types.E(lVar.f34750b.f());
                } else {
                    f10 = new kotlin.reflect.jvm.internal.impl.types.F(q3);
                }
                arrayList.add(f10);
                i3 = i10;
            }
            arguments = kotlin.collections.s.e1(arrayList);
            InterfaceC1966g interfaceC1966gA3 = kD.a();
            if (!z10 && (interfaceC1966gA3 instanceof P)) {
                P p3 = (P) interfaceC1966gA3;
                kotlin.jvm.internal.h.g(arguments, "arguments");
                C2020e c2020e = new C2020e();
                List parameters2 = ((AbstractC2173f) p3).f37233i.getParameters();
                ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(parameters2));
                Iterator it2 = parameters2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Q) it2.next()).a());
                }
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i iVar5 = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i(null, p3, arguments, kotlin.collections.E.S(kotlin.collections.s.l1(arrayList2, arguments)));
                H.f34826b.getClass();
                H attributes = H.c;
                kotlin.jvm.internal.h.g(attributes, "attributes");
                kotlin.reflect.jvm.internal.impl.types.A aH = c2020e.h(iVar5, attributes, false, 0, true);
                List list = lVar.f34763r;
                ArrayList arrayListO0 = kotlin.collections.s.O0(aVar, aH.getAnnotations());
                H hF2 = f(list, arrayListO0.isEmpty() ? p177nc.f.f36174a : new p177nc.h(arrayListO0, 0), kD, interfaceC1969j);
                if (!U.e(aH) && !proto.getNullable()) {
                    z11 = false;
                }
                aT = aH.y(z11).B(hF2);
            } else if (Dc.e.f1073a.g(proto.getFlags()).booleanValue()) {
                nullable = proto.getNullable();
                size = kD.getParameters().size() - arguments.size();
                if (size == 0) {
                    aT2 = AbstractC2018c.t(arguments, hF, kD, nullable);
                    interfaceC1966gA = aT2.s().a();
                    if (interfaceC1966gA != null) {
                        kVarU = com.bumptech.glide.c.u(interfaceC1966gA);
                    } else {
                        kVarU = null;
                    }
                    if (kotlin.jvm.internal.h.b(kVarU, p165mc.g.c) || (n6 = (N) kotlin.collections.s.M0(com.bumptech.glide.c.w(aT2))) == null || (abstractC2037wB = n6.b()) == null) {
                        aT2 = null;
                    } else {
                        interfaceC1966gA2 = abstractC2037wB.s().a();
                        if (interfaceC1966gA2 != null) {
                            cVarG = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.g(interfaceC1966gA2);
                        } else {
                            cVarG = null;
                        }
                        if (abstractC2037wB.p().size() == 1 && (kotlin.jvm.internal.h.b(cVarG, p152lc.o.f35754g) || kotlin.jvm.internal.h.b(cVarG, F.f34656a))) {
                            abstractC2037wB2 = ((N) kotlin.collections.s.T0(abstractC2037wB.p())).b();
                            kotlin.jvm.internal.h.f(abstractC2037wB2, "getType(...)");
                            if (interfaceC1969j instanceof InterfaceC1961b) {
                                interfaceC1961b = (InterfaceC1961b) interfaceC1969j;
                            } else {
                                interfaceC1961b = null;
                            }
                            if (interfaceC1961b != null) {
                                cVarC = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.c(interfaceC1961b);
                            } else {
                                cVarC = null;
                            }
                            if (kotlin.jvm.internal.h.b(cVarC, B.f34645a)) {
                                aT2 = a(aT2, abstractC2037wB2);
                            } else {
                                aT2 = a(aT2, abstractC2037wB2);
                            }
                        }
                    }
                } else if (size != 1 && (size2 = arguments.size() - 1) >= 0) {
                    K kX = kD.f().u(size2).x();
                    kotlin.jvm.internal.h.f(kX, "getTypeConstructor(...)");
                    aT2 = AbstractC2018c.t(arguments, hF, kX, nullable);
                } else {
                    aT2 = null;
                }
                if (aT2 == null) {
                    Oc.i iVar6 = Oc.i.f3935a;
                    aT = Oc.i.e(ErrorTypeKind.INCONSISTENT_SUSPEND_FUNCTION, arguments, kD, new String[0]);
                } else {
                    aT = aT2;
                }
            } else {
                aT = AbstractC2018c.t(arguments, hF, kD, proto.getNullable());
                if (Dc.e.f1074b.g(proto.getFlags()).booleanValue()) {
                    c2028mO = C2020e.o(aT, true);
                    if (c2028mO == null) {
                        throw new IllegalStateException(("null DefinitelyNotNullType for '" + aT + '\'').toString());
                    }
                    aT = c2028mO;
                }
            }
            if (proto.hasAbbreviatedType()) {
                protoBuf$TypeK = proto.getAbbreviatedType();
            } else if (proto.hasAbbreviatedTypeId()) {
                protoBuf$TypeK = dVar.k(proto.getAbbreviatedTypeId());
            } else {
                protoBuf$TypeK = null;
            }
            if (protoBuf$TypeK != null) {
                return AbstractC2018c.E(aT, d(protoBuf$TypeK, false));
            }
            return aT;
        }
        interfaceC1966gH = (InterfaceC1966g) this.f34653e.invoke(Integer.valueOf(proto.getClassName()));
        if (interfaceC1966gH == null) {
            interfaceC1966gH = h(this, proto, proto.getClassName());
        }
        kD = interfaceC1966gH.x();
        kotlin.jvm.internal.h.f(kD, "getTypeConstructor(...)");
        boolean z12 = true;
        if (Oc.i.f(kD.a())) {
            Oc.i iVar7 = Oc.i.f3935a;
            ErrorTypeKind kind2 = ErrorTypeKind.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR;
            String[] strArr2 = {kD.toString()};
            kotlin.jvm.internal.h.g(kind2, "kind");
            return Oc.i.e(kind2, EmptyList.INSTANCE, kD, (String[]) Arrays.copyOf(strArr2, 1));
        }
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a aVar2 = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a(lVar.f34749a, new C1905b(8, this, proto));
        hF = f(lVar.f34763r, aVar2, kD, interfaceC1969j);
        ArrayList arrayListE2 = e(proto, this);
        arrayList = new ArrayList(kotlin.collections.u.h0(arrayListE2));
        i3 = 0;
        while (r12.hasNext()) {
            i10 = i3 + 1;
            if (i3 >= 0) {
                kotlin.collections.t.g0();
                throw null;
            }
            argument = (ProtoBuf$Type.Argument) obj;
            List parameters3 = kD.getParameters();
            kotlin.jvm.internal.h.f(parameters3, "getParameters(...)");
            q3 = (Q) kotlin.collections.s.F0(i3, parameters3);
            if (argument.getProjection() == ProtoBuf$Type.Argument.Projection.STAR) {
                projection = argument.getProjection();
                kotlin.jvm.internal.h.f(projection, "getProjection(...)");
                i11 = y.f34800d[projection.ordinal()];
                if (i11 != 1) {
                    variance = Variance.IN_VARIANCE;
                } else if (i11 != 2) {
                    variance = Variance.OUT_VARIANCE;
                } else {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        throw new IllegalArgumentException("Only IN, OUT and INV are supported. Actual argument: " + projection);
                    }
                    variance = Variance.INVARIANT;
                }
                if (argument.hasType()) {
                    protoBuf$TypeK2 = argument.getType();
                } else if (argument.hasTypeId()) {
                    protoBuf$TypeK2 = dVar.k(argument.getTypeId());
                } else {
                    protoBuf$TypeK2 = null;
                }
                if (protoBuf$TypeK2 == null) {
                    f10 = new kotlin.reflect.jvm.internal.impl.types.F(Oc.i.c(ErrorTypeKind.NO_RECORDED_TYPE, argument.toString()));
                } else {
                    f10 = new kotlin.reflect.jvm.internal.impl.types.F(g(protoBuf$TypeK2), variance);
                }
            } else if (q3 == null) {
                f10 = new kotlin.reflect.jvm.internal.impl.types.E(lVar.f34750b.f());
            } else {
                f10 = new kotlin.reflect.jvm.internal.impl.types.F(q3);
            }
            arrayList.add(f10);
            i3 = i10;
        }
        arguments = kotlin.collections.s.e1(arrayList);
        InterfaceC1966g interfaceC1966gA4 = kD.a();
        if (!z10) {
            if (Dc.e.f1073a.g(proto.getFlags()).booleanValue()) {
                nullable = proto.getNullable();
                size = kD.getParameters().size() - arguments.size();
                if (size == 0) {
                    aT2 = AbstractC2018c.t(arguments, hF, kD, nullable);
                    interfaceC1966gA = aT2.s().a();
                    if (interfaceC1966gA != null) {
                        kVarU = com.bumptech.glide.c.u(interfaceC1966gA);
                    } else {
                        kVarU = null;
                    }
                    if (kotlin.jvm.internal.h.b(kVarU, p165mc.g.c)) {
                        aT2 = null;
                    } else {
                        interfaceC1966gA2 = abstractC2037wB.s().a();
                        if (interfaceC1966gA2 != null) {
                            cVarG = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.g(interfaceC1966gA2);
                        } else {
                            cVarG = null;
                        }
                        if (abstractC2037wB.p().size() == 1) {
                            abstractC2037wB2 = ((N) kotlin.collections.s.T0(abstractC2037wB.p())).b();
                            kotlin.jvm.internal.h.f(abstractC2037wB2, "getType(...)");
                            if (interfaceC1969j instanceof InterfaceC1961b) {
                                interfaceC1961b = (InterfaceC1961b) interfaceC1969j;
                            } else {
                                interfaceC1961b = null;
                            }
                            if (interfaceC1961b != null) {
                                cVarC = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.c(interfaceC1961b);
                            } else {
                                cVarC = null;
                            }
                            if (kotlin.jvm.internal.h.b(cVarC, B.f34645a)) {
                                aT2 = a(aT2, abstractC2037wB2);
                            } else {
                                aT2 = a(aT2, abstractC2037wB2);
                            }
                        }
                    }
                } else if (size != 1) {
                    aT2 = null;
                } else {
                    K kX2 = kD.f().u(size2).x();
                    kotlin.jvm.internal.h.f(kX2, "getTypeConstructor(...)");
                    aT2 = AbstractC2018c.t(arguments, hF, kX2, nullable);
                }
                if (aT2 == null) {
                    Oc.i iVar8 = Oc.i.f3935a;
                    aT = Oc.i.e(ErrorTypeKind.INCONSISTENT_SUSPEND_FUNCTION, arguments, kD, new String[0]);
                } else {
                    aT = aT2;
                }
            } else {
                aT = AbstractC2018c.t(arguments, hF, kD, proto.getNullable());
                if (Dc.e.f1074b.g(proto.getFlags()).booleanValue()) {
                    c2028mO = C2020e.o(aT, true);
                    if (c2028mO == null) {
                        throw new IllegalStateException(("null DefinitelyNotNullType for '" + aT + '\'').toString());
                    }
                    aT = c2028mO;
                }
            }
        } else if (Dc.e.f1073a.g(proto.getFlags()).booleanValue()) {
            nullable = proto.getNullable();
            size = kD.getParameters().size() - arguments.size();
            if (size == 0) {
                aT2 = AbstractC2018c.t(arguments, hF, kD, nullable);
                interfaceC1966gA = aT2.s().a();
                if (interfaceC1966gA != null) {
                    kVarU = com.bumptech.glide.c.u(interfaceC1966gA);
                } else {
                    kVarU = null;
                }
                if (kotlin.jvm.internal.h.b(kVarU, p165mc.g.c)) {
                    aT2 = null;
                } else {
                    interfaceC1966gA2 = abstractC2037wB.s().a();
                    if (interfaceC1966gA2 != null) {
                        cVarG = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.g(interfaceC1966gA2);
                    } else {
                        cVarG = null;
                    }
                    if (abstractC2037wB.p().size() == 1) {
                        abstractC2037wB2 = ((N) kotlin.collections.s.T0(abstractC2037wB.p())).b();
                        kotlin.jvm.internal.h.f(abstractC2037wB2, "getType(...)");
                        if (interfaceC1969j instanceof InterfaceC1961b) {
                            interfaceC1961b = (InterfaceC1961b) interfaceC1969j;
                        } else {
                            interfaceC1961b = null;
                        }
                        if (interfaceC1961b != null) {
                            cVarC = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.c(interfaceC1961b);
                        } else {
                            cVarC = null;
                        }
                        if (kotlin.jvm.internal.h.b(cVarC, B.f34645a)) {
                            aT2 = a(aT2, abstractC2037wB2);
                        } else {
                            aT2 = a(aT2, abstractC2037wB2);
                        }
                    }
                }
            } else if (size != 1) {
                aT2 = null;
            } else {
                K kX3 = kD.f().u(size2).x();
                kotlin.jvm.internal.h.f(kX3, "getTypeConstructor(...)");
                aT2 = AbstractC2018c.t(arguments, hF, kX3, nullable);
            }
            if (aT2 == null) {
                Oc.i iVar9 = Oc.i.f3935a;
                aT = Oc.i.e(ErrorTypeKind.INCONSISTENT_SUSPEND_FUNCTION, arguments, kD, new String[0]);
            } else {
                aT = aT2;
            }
        } else {
            aT = AbstractC2018c.t(arguments, hF, kD, proto.getNullable());
            if (Dc.e.f1074b.g(proto.getFlags()).booleanValue()) {
                c2028mO = C2020e.o(aT, true);
                if (c2028mO == null) {
                    throw new IllegalStateException(("null DefinitelyNotNullType for '" + aT + '\'').toString());
                }
                aT = c2028mO;
            }
        }
        if (proto.hasAbbreviatedType()) {
            protoBuf$TypeK = proto.getAbbreviatedType();
        } else if (proto.hasAbbreviatedTypeId()) {
            protoBuf$TypeK = dVar.k(proto.getAbbreviatedTypeId());
        } else {
            protoBuf$TypeK = null;
        }
        if (protoBuf$TypeK != null) {
            return AbstractC2018c.E(aT, d(protoBuf$TypeK, false));
        }
        return aT;
    }

    public final AbstractC2037w g(ProtoBuf$Type proto) {
        ProtoBuf$Type protoBuf$TypeK;
        kotlin.jvm.internal.h.g(proto, "proto");
        if (!proto.hasFlexibleTypeCapabilitiesId()) {
            return d(proto, true);
        }
        com.ugreen.iot.ui.dialog.w wVar = this.f34650a;
        String string = ((Dc.f) wVar.f28655b).getString(proto.getFlexibleTypeCapabilitiesId());
        kotlin.reflect.jvm.internal.impl.types.A aD = d(proto, true);
        G1.d dVar = (G1.d) wVar.f28656d;
        if (proto.hasFlexibleUpperBound()) {
            protoBuf$TypeK = proto.getFlexibleUpperBound();
        } else {
            protoBuf$TypeK = proto.hasFlexibleUpperBoundId() ? dVar.k(proto.getFlexibleUpperBoundId()) : null;
        }
        kotlin.jvm.internal.h.d(protoBuf$TypeK);
        return ((l) wVar.f28654a).j.c(proto, string, aD, d(protoBuf$TypeK, true));
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.c);
        E e10 = this.f34651b;
        if (e10 == null) {
            str = "";
        } else {
            str = ". Child of " + e10.c;
        }
        sb2.append(str);
        return sb2.toString();
    }
}
