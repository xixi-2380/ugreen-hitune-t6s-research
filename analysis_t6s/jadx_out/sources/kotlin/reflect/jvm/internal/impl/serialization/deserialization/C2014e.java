package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1976q;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1971l;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C2009a;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import p201pc.AbstractC2180m;
import p201pc.C2176i;
import p201pc.Q;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2014e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1982x f34739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D1.e f34740b;

    public C2014e(InterfaceC1982x module, D1.e notFoundClasses) {
        kotlin.jvm.internal.h.g(module, "module");
        kotlin.jvm.internal.h.g(notFoundClasses, "notFoundClasses");
        this.f34739a = module;
        this.f34740b = notFoundClasses;
    }

    public final p177nc.c a(ProtoBuf$Annotation proto, Dc.f nameResolver) {
        kotlin.jvm.internal.h.g(proto, "proto");
        kotlin.jvm.internal.h.g(nameResolver, "nameResolver");
        InterfaceC1964e interfaceC1964eF = AbstractC1976q.f(this.f34739a, p095h3.d.u(nameResolver, proto.getId()), this.f34740b);
        Map mapJ = kotlin.collections.E.J();
        if (proto.getArgumentCount() != 0 && !Oc.i.f(interfaceC1964eF)) {
            int i3 = Gc.e.f2328a;
            if (Gc.e.n(interfaceC1964eF, ClassKind.ANNOTATION_CLASS)) {
                Collection collectionZ = interfaceC1964eF.z();
                kotlin.jvm.internal.h.f(collectionZ, "getConstructors(...)");
                C2176i c2176i = (C2176i) kotlin.collections.s.U0(collectionZ);
                if (c2176i != null) {
                    List listN = c2176i.N();
                    kotlin.jvm.internal.h.f(listN, "getValueParameters(...)");
                    int iM = kotlin.collections.E.M(kotlin.collections.u.h0(listN));
                    if (iM < 16) {
                        iM = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iM);
                    for (Object obj : listN) {
                        linkedHashMap.put(((AbstractC2180m) ((U) obj)).getName(), obj);
                    }
                    List<ProtoBuf$Annotation.Argument> argumentList = proto.getArgumentList();
                    kotlin.jvm.internal.h.f(argumentList, "getArgumentList(...)");
                    ArrayList arrayList = new ArrayList();
                    for (ProtoBuf$Annotation.Argument argument : argumentList) {
                        kotlin.jvm.internal.h.d(argument);
                        InterfaceC1971l interfaceC1971l = (U) linkedHashMap.get(p095h3.d.y(nameResolver, argument.getNameId()));
                        Object pair = null;
                        if (interfaceC1971l != null) {
                            kotlin.reflect.jvm.internal.impl.name.h hVarY = p095h3.d.y(nameResolver, argument.getNameId());
                            AbstractC2037w type = ((Q) interfaceC1971l).getType();
                            kotlin.jvm.internal.h.f(type, "getType(...)");
                            ProtoBuf$Annotation.Argument.Value value = argument.getValue();
                            kotlin.jvm.internal.h.f(value, "getValue(...)");
                            kotlin.reflect.jvm.internal.impl.resolve.constants.g gVarC = c(type, value, nameResolver);
                            pair = b(gVarC, type, value) ? gVarC : null;
                            if (pair == null) {
                                String message = "Unexpected argument value: actual type " + value.getType() + " != expected type " + type;
                                kotlin.jvm.internal.h.g(message, "message");
                                pair = new kotlin.reflect.jvm.internal.impl.resolve.constants.j(message);
                            }
                            pair = new Pair(hVarY, pair);
                        }
                        if (pair != null) {
                            arrayList.add(pair);
                        }
                    }
                    mapJ = kotlin.collections.E.S(arrayList);
                }
            }
        }
        return new p177nc.c(interfaceC1964eF.l(), mapJ, M.f34062q1);
    }

    public final boolean b(kotlin.reflect.jvm.internal.impl.resolve.constants.g gVar, AbstractC2037w abstractC2037w, ProtoBuf$Annotation.Argument.Value value) {
        ProtoBuf$Annotation.Argument.Value.Type type = value.getType();
        int i3 = type == null ? -1 : AbstractC2013d.f34663a[type.ordinal()];
        if (i3 == 10) {
            InterfaceC1966g interfaceC1966gA = abstractC2037w.s().a();
            InterfaceC1964e interfaceC1964e = interfaceC1966gA instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1966gA : null;
            if (interfaceC1964e == null) {
                return true;
            }
            kotlin.reflect.jvm.internal.impl.name.h hVar = p152lc.i.f35689e;
            return p152lc.i.b(interfaceC1964e, p152lc.n.f35715Q);
        }
        InterfaceC1982x interfaceC1982x = this.f34739a;
        if (i3 != 13) {
            return kotlin.jvm.internal.h.b(gVar.a(interfaceC1982x), abstractC2037w);
        }
        if (gVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.b) {
            Object obj = ((kotlin.reflect.jvm.internal.impl.resolve.constants.b) gVar).f34629a;
            if (((List) obj).size() == value.getArrayElementList().size()) {
                AbstractC2037w abstractC2037wF = interfaceC1982x.f().f(abstractC2037w);
                Iterable iterableZ = kotlin.collections.t.Z((Collection) obj);
                if ((iterableZ instanceof Collection) && ((Collection) iterableZ).isEmpty()) {
                    return true;
                }
                Iterator it = iterableZ.iterator();
                while (((p119ic.h) it).c) {
                    int iNextInt = ((kotlin.collections.C) it).nextInt();
                    kotlin.reflect.jvm.internal.impl.resolve.constants.g gVar2 = (kotlin.reflect.jvm.internal.impl.resolve.constants.g) ((List) obj).get(iNextInt);
                    ProtoBuf$Annotation.Argument.Value arrayElement = value.getArrayElement(iNextInt);
                    kotlin.jvm.internal.h.f(arrayElement, "getArrayElement(...)");
                    if (!b(gVar2, abstractC2037wF, arrayElement)) {
                        return false;
                    }
                }
                return true;
            }
        }
        throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + gVar).toString());
    }

    public final kotlin.reflect.jvm.internal.impl.resolve.constants.g c(AbstractC2037w abstractC2037w, ProtoBuf$Annotation.Argument.Value value, Dc.f nameResolver) {
        kotlin.jvm.internal.h.g(nameResolver, "nameResolver");
        boolean zBooleanValue = Dc.e.f1072N.g(value.getFlags()).booleanValue();
        ProtoBuf$Annotation.Argument.Value.Type type = value.getType();
        switch (type == null ? -1 : AbstractC2013d.f34663a[type.ordinal()]) {
            case 1:
                byte intValue = (byte) value.getIntValue();
                return zBooleanValue ? new kotlin.reflect.jvm.internal.impl.resolve.constants.A(intValue) : new kotlin.reflect.jvm.internal.impl.resolve.constants.d(intValue);
            case 2:
                return new kotlin.reflect.jvm.internal.impl.resolve.constants.e(Character.valueOf((char) value.getIntValue()));
            case 3:
                short intValue2 = (short) value.getIntValue();
                return zBooleanValue ? new kotlin.reflect.jvm.internal.impl.resolve.constants.A(intValue2) : new kotlin.reflect.jvm.internal.impl.resolve.constants.x(intValue2);
            case 4:
                int intValue3 = (int) value.getIntValue();
                return zBooleanValue ? new kotlin.reflect.jvm.internal.impl.resolve.constants.A(intValue3) : new kotlin.reflect.jvm.internal.impl.resolve.constants.k(intValue3);
            case 5:
                long intValue4 = value.getIntValue();
                return zBooleanValue ? new kotlin.reflect.jvm.internal.impl.resolve.constants.A(intValue4) : new kotlin.reflect.jvm.internal.impl.resolve.constants.v(intValue4);
            case 6:
                return new kotlin.reflect.jvm.internal.impl.resolve.constants.c(value.getFloatValue());
            case 7:
                return new kotlin.reflect.jvm.internal.impl.resolve.constants.c(value.getDoubleValue());
            case 8:
                return new kotlin.reflect.jvm.internal.impl.resolve.constants.c(Boolean.valueOf(value.getIntValue() != 0));
            case 9:
                return new kotlin.reflect.jvm.internal.impl.resolve.constants.y(nameResolver.getString(value.getStringValue()));
            case 10:
                return new kotlin.reflect.jvm.internal.impl.resolve.constants.u(p095h3.d.u(nameResolver, value.getClassId()), value.getArrayDimensionCount());
            case 11:
                return new kotlin.reflect.jvm.internal.impl.resolve.constants.i(p095h3.d.u(nameResolver, value.getClassId()), p095h3.d.y(nameResolver, value.getEnumValueId()));
            case 12:
                ProtoBuf$Annotation annotation = value.getAnnotation();
                kotlin.jvm.internal.h.f(annotation, "getAnnotation(...)");
                return new C2009a((Object) a(annotation, nameResolver));
            case 13:
                List<ProtoBuf$Annotation.Argument.Value> arrayElementList = value.getArrayElementList();
                kotlin.jvm.internal.h.f(arrayElementList, "getArrayElementList(...)");
                ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(arrayElementList));
                for (ProtoBuf$Annotation.Argument.Value value2 : arrayElementList) {
                    kotlin.reflect.jvm.internal.impl.types.A aE = this.f34739a.f().e();
                    kotlin.jvm.internal.h.d(value2);
                    arrayList.add(c(aE, value2, nameResolver));
                }
                return new kotlin.reflect.jvm.internal.impl.resolve.constants.z(arrayList, abstractC2037w);
            default:
                throw new IllegalStateException(("Unsupported annotation argument type: " + value.getType() + " (expected " + abstractC2037w + ')').toString());
        }
    }
}
