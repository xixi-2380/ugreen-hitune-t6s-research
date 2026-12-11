package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import com.ugreen.iot.ui.dialog.w;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.C2048u;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Visibility;
import kotlin.reflect.jvm.internal.impl.protobuf.A;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C2014e;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.E;

/* JADX INFO: loaded from: classes5.dex */
public final class m implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f34701b;

    public /* synthetic */ m(o oVar, int i3) {
        this.f34700a = i3;
        this.f34701b = oVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Collection<ProtoBuf$Function> collectionD0;
        Collection<ProtoBuf$Property> collectionD1;
        ProtoBuf$TypeAlias delimitedFrom;
        ProtoBuf$Type protoBuf$TypeK;
        ProtoBuf$Type protoBuf$TypeK2;
        kotlin.reflect.jvm.internal.impl.name.h it = (kotlin.reflect.jvm.internal.impl.name.h) obj;
        switch (this.f34700a) {
            case 0:
                kotlin.jvm.internal.h.g(it, "it");
                o oVar = this.f34701b;
                LinkedHashMap linkedHashMap = oVar.f34704a;
                A PARSER = ProtoBuf$Function.PARSER;
                kotlin.jvm.internal.h.f(PARSER, "PARSER");
                p pVar = oVar.f34711i;
                byte[] bArr = (byte[]) linkedHashMap.get(it);
                if (bArr == null || (collectionD0 = kotlin.sequences.m.d0(kotlin.sequences.m.Y(new C2048u(1, PARSER, new ByteArrayInputStream(bArr), pVar)))) == null) {
                    collectionD0 = EmptyList.INSTANCE;
                }
                ArrayList arrayList = new ArrayList(collectionD0.size());
                for (ProtoBuf$Function protoBuf$Function : collectionD0) {
                    kotlin.reflect.jvm.internal.impl.serialization.deserialization.v vVar = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.v) pVar.f34713b.f28661i;
                    kotlin.jvm.internal.h.d(protoBuf$Function);
                    s sVarE = vVar.e(protoBuf$Function);
                    if (!pVar.r(sVarE)) {
                        sVarE = null;
                    }
                    if (sVarE != null) {
                        arrayList.add(sVarE);
                    }
                }
                pVar.j(arrayList, it);
                return Vc.k.e(arrayList);
            case 1:
                kotlin.jvm.internal.h.g(it, "it");
                o oVar2 = this.f34701b;
                LinkedHashMap linkedHashMap2 = oVar2.f34705b;
                A PARSER2 = ProtoBuf$Property.PARSER;
                kotlin.jvm.internal.h.f(PARSER2, "PARSER");
                p pVar2 = oVar2.f34711i;
                byte[] bArr2 = (byte[]) linkedHashMap2.get(it);
                if (bArr2 == null || (collectionD1 = kotlin.sequences.m.d0(kotlin.sequences.m.Y(new C2048u(1, PARSER2, new ByteArrayInputStream(bArr2), pVar2)))) == null) {
                    collectionD1 = EmptyList.INSTANCE;
                }
                ArrayList arrayList2 = new ArrayList(collectionD1.size());
                for (ProtoBuf$Property protoBuf$Property : collectionD1) {
                    kotlin.reflect.jvm.internal.impl.serialization.deserialization.v vVar2 = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.v) pVar2.f34713b.f28661i;
                    kotlin.jvm.internal.h.d(protoBuf$Property);
                    arrayList2.add(vVar2.f(protoBuf$Property));
                }
                pVar2.k(arrayList2, it);
                return Vc.k.e(arrayList2);
            default:
                kotlin.jvm.internal.h.g(it, "it");
                o oVar3 = this.f34701b;
                w wVar = oVar3.f34711i.f34713b;
                byte[] bArr3 = (byte[]) oVar3.c.get(it);
                if (bArr3 == null || (delimitedFrom = ProtoBuf$TypeAlias.parseDelimitedFrom(new ByteArrayInputStream(bArr3), ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) wVar.f28654a).f34761p)) == null) {
                    return null;
                }
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.v vVar3 = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.v) wVar.f28661i;
                w wVar2 = vVar3.f34790a;
                Dc.f fVar = (Dc.f) wVar2.f28655b;
                G1.d dVar = (G1.d) wVar2.f28656d;
                List<ProtoBuf$Annotation> annotationList = delimitedFrom.getAnnotationList();
                kotlin.jvm.internal.h.f(annotationList, "getAnnotationList(...)");
                ArrayList arrayList3 = new ArrayList(kotlin.collections.u.h0(annotationList));
                for (ProtoBuf$Annotation protoBuf$Annotation : annotationList) {
                    C2014e c2014e = vVar3.f34791b;
                    kotlin.jvm.internal.h.d(protoBuf$Annotation);
                    arrayList3.add(c2014e.a(protoBuf$Annotation, fVar));
                }
                t tVar = new t(((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) wVar2.f28654a).f34749a, (InterfaceC1969j) wVar2.c, arrayList3.isEmpty() ? p177nc.f.f36174a : new p177nc.h(arrayList3, 0), p095h3.d.y(fVar, delimitedFrom.getName()), kotlin.reflect.full.a.r((ProtoBuf$Visibility) Dc.e.f1075d.g(delimitedFrom.getFlags())), delimitedFrom, (Dc.f) wVar2.f28655b, dVar, (Dc.k) wVar2.f28657e, (k) wVar2.f28659g);
                List<ProtoBuf$TypeParameter> typeParameterList = delimitedFrom.getTypeParameterList();
                kotlin.jvm.internal.h.f(typeParameterList, "getTypeParameterList(...)");
                E e10 = (E) wVar2.a(tVar, typeParameterList, (Dc.f) wVar2.f28655b, (G1.d) wVar2.f28656d, (Dc.k) wVar2.f28657e, (Dc.a) wVar2.f28658f).f28660h;
                List listB = e10.b();
                if (delimitedFrom.hasUnderlyingType()) {
                    protoBuf$TypeK = delimitedFrom.getUnderlyingType();
                    kotlin.jvm.internal.h.f(protoBuf$TypeK, "getUnderlyingType(...)");
                } else {
                    if (!delimitedFrom.hasUnderlyingTypeId()) {
                        throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias");
                    }
                    protoBuf$TypeK = dVar.k(delimitedFrom.getUnderlyingTypeId());
                }
                kotlin.reflect.jvm.internal.impl.types.A aD = e10.d(protoBuf$TypeK, false);
                if (delimitedFrom.hasExpandedType()) {
                    protoBuf$TypeK2 = delimitedFrom.getExpandedType();
                    kotlin.jvm.internal.h.f(protoBuf$TypeK2, "getExpandedType(...)");
                } else {
                    if (!delimitedFrom.hasExpandedTypeId()) {
                        throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias");
                    }
                    protoBuf$TypeK2 = dVar.k(delimitedFrom.getExpandedTypeId());
                }
                tVar.J1(listB, aD, e10.d(protoBuf$TypeK2, false));
                return tVar;
        }
    }
}
