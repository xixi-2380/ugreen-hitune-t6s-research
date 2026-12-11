package kotlin.reflect.jvm.internal.impl.load.kotlin;

import androidx.appcompat.widget.d1;
import androidx.appcompat.widget.y1;
import androidx.core.view.C0896t;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$EnumEntry;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmMethodSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature;
import kotlin.reflect.jvm.internal.impl.protobuf.C2002h;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC2015f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d implements InterfaceC2015f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p082g1.a f34335a;

    public d(p082g1.a aVar) {
        this.f34335a = aVar;
    }

    public static /* synthetic */ List b(d dVar, L5.a aVar, u uVar, Boolean bool, boolean z10, int i3) {
        boolean z11 = (i3 & 4) == 0;
        if ((i3 & 16) != 0) {
            bool = null;
        }
        return dVar.a(aVar, uVar, z11, false, bool, (i3 & 32) != 0 ? false : z10);
    }

    public static u c(GeneratedMessageLite.ExtendableMessage extendableMessage, Dc.f nameResolver, G1.d dVar, AnnotatedCallableKind kind, boolean z10) {
        kotlin.jvm.internal.h.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.h.g(kind, "kind");
        if (extendableMessage instanceof ProtoBuf$Constructor) {
            C2002h c2002h = Fc.j.f2085a;
            Fc.e eVarA = Fc.j.a((ProtoBuf$Constructor) extendableMessage, nameResolver, dVar);
            if (eVarA == null) {
                return null;
            }
            return com.bumptech.glide.e.v(eVarA);
        }
        if (extendableMessage instanceof ProtoBuf$Function) {
            C2002h c2002h2 = Fc.j.f2085a;
            Fc.e eVarC = Fc.j.c((ProtoBuf$Function) extendableMessage, nameResolver, dVar);
            if (eVarC == null) {
                return null;
            }
            return com.bumptech.glide.e.v(eVarC);
        }
        if (!(extendableMessage instanceof ProtoBuf$Property)) {
            return null;
        }
        kotlin.reflect.jvm.internal.impl.protobuf.p propertySignature = Ec.e.f1414d;
        kotlin.jvm.internal.h.f(propertySignature, "propertySignature");
        JvmProtoBuf$JvmPropertySignature jvmProtoBuf$JvmPropertySignature = (JvmProtoBuf$JvmPropertySignature) Dc.i.a(extendableMessage, propertySignature);
        if (jvmProtoBuf$JvmPropertySignature == null) {
            return null;
        }
        int i3 = c.f34334a[kind.ordinal()];
        if (i3 == 1) {
            if (!jvmProtoBuf$JvmPropertySignature.hasGetter()) {
                return null;
            }
            JvmProtoBuf$JvmMethodSignature getter = jvmProtoBuf$JvmPropertySignature.getGetter();
            kotlin.jvm.internal.h.f(getter, "getGetter(...)");
            return new u(nameResolver.getString(getter.getName()).concat(nameResolver.getString(getter.getDesc())));
        }
        if (i3 != 2) {
            if (i3 != 3) {
                return null;
            }
            return e.a((ProtoBuf$Property) extendableMessage, nameResolver, dVar, true, true, z10);
        }
        if (!jvmProtoBuf$JvmPropertySignature.hasSetter()) {
            return null;
        }
        JvmProtoBuf$JvmMethodSignature setter = jvmProtoBuf$JvmPropertySignature.getSetter();
        kotlin.jvm.internal.h.f(setter, "getSetter(...)");
        return new u(nameResolver.getString(setter.getName()).concat(nameResolver.getString(setter.getDesc())));
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC2015f
    public final ArrayList A(ProtoBuf$TypeParameter proto, Dc.f nameResolver) {
        kotlin.jvm.internal.h.g(proto, "proto");
        kotlin.jvm.internal.h.g(nameResolver, "nameResolver");
        Object extension = proto.getExtension(Ec.e.f1418h);
        kotlin.jvm.internal.h.f(extension, "getExtension(...)");
        Iterable<ProtoBuf$Annotation> iterable = (Iterable) extension;
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(iterable));
        for (ProtoBuf$Annotation protoBuf$Annotation : iterable) {
            kotlin.jvm.internal.h.d(protoBuf$Annotation);
            arrayList.add(((g) this).f34340e.a(protoBuf$Annotation, nameResolver));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC2015f
    public final List B(L5.a aVar, ProtoBuf$Property protoBuf$Property) {
        return g(aVar, protoBuf$Property, AbstractBinaryClassAnnotationLoader$PropertyRelatedElement.BACKING_FIELD);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC2015f
    public final ArrayList G(kotlin.reflect.jvm.internal.impl.serialization.deserialization.w container) {
        kotlin.jvm.internal.h.g(container, "container");
        M m2 = (M) container.f3201d;
        t tVar = m2 instanceof t ? (t) m2 : null;
        p224rc.b bVar = tVar != null ? tVar.f34363a : null;
        if (bVar == null) {
            throw new IllegalStateException(("Class for loading annotations is not found: " + container.f34794g.a()).toString());
        }
        ArrayList arrayList = new ArrayList(1);
        Class klass = bVar.f37533a;
        kotlin.jvm.internal.h.g(klass, "klass");
        C0896t c0896tK = kotlin.jvm.internal.h.k(klass.getDeclaredAnnotations());
        while (c0896tK.hasNext()) {
            Annotation annotation = (Annotation) c0896tK.next();
            kotlin.jvm.internal.h.d(annotation);
            Class clsC = ve.a.C(ve.a.A(annotation));
            y1 y1VarF = f(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.a(clsC), new p224rc.a(annotation), arrayList);
            if (y1VarF != null) {
                G2.a.K(y1VarF, annotation, clsC);
            }
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC2015f
    public final List J(L5.a aVar, GeneratedMessageLite.ExtendableMessage extendableMessage, AnnotatedCallableKind kind) {
        kotlin.jvm.internal.h.g(kind, "kind");
        u uVarC = c(extendableMessage, (Dc.f) aVar.f3200b, (G1.d) aVar.c, kind, false);
        if (uVarC == null) {
            return EmptyList.INSTANCE;
        }
        return b(this, aVar, new u(d1.p(uVarC.f34364a, "@0", new StringBuilder())), null, false, 60);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC2015f
    public final List T(L5.a container, ProtoBuf$EnumEntry protoBuf$EnumEntry) {
        kotlin.jvm.internal.h.g(container, "container");
        String string = ((Dc.f) container.f3200b).getString(protoBuf$EnumEntry.getName());
        String desc = Fc.b.b(((kotlin.reflect.jvm.internal.impl.serialization.deserialization.w) container).f34794g.b());
        kotlin.jvm.internal.h.g(desc, "desc");
        return b(this, container, new u(androidx.compose.foundation.text.o.g('#', string, desc)), null, false, 60);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    public final List a(L5.a aVar, u uVar, boolean z10, boolean z11, Boolean bool, boolean z12) {
        g gVar = (g) this;
        p224rc.b bVarA = b.a(aVar, z10, z11, bool, z12, this.f34335a, gVar.f34341f);
        if (bVarA == null) {
            if (aVar instanceof kotlin.reflect.jvm.internal.impl.serialization.deserialization.w) {
                M m2 = (M) ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.w) aVar).f3201d;
                t tVar = m2 instanceof t ? (t) m2 : null;
                if (tVar != null) {
                    bVarA = tVar.f34363a;
                } else {
                    bVarA = null;
                }
            } else {
                bVarA = null;
            }
        }
        if (bVarA == null) {
            return EmptyList.INSTANCE;
        }
        List list = (List) ((f) gVar.f34338b.invoke(bVarA)).f34336a.get(uVar);
        return list == null ? EmptyList.INSTANCE : list;
    }

    public final boolean d(kotlin.reflect.jvm.internal.impl.name.b bVar) {
        if (bVar.e() == null || !kotlin.jvm.internal.h.b(bVar.f().b(), "Container")) {
            return false;
        }
        p224rc.b bVarA = com.bumptech.glide.d.A(this.f34335a, bVar, ((g) this).f34341f);
        if (bVarA == null) {
            return false;
        }
        LinkedHashSet linkedHashSet = kc.a.f33816a;
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        Class klass = bVarA.f37533a;
        kotlin.jvm.internal.h.g(klass, "klass");
        C0896t c0896tK = kotlin.jvm.internal.h.k(klass.getDeclaredAnnotations());
        while (c0896tK.hasNext()) {
            Annotation annotation = (Annotation) c0896tK.next();
            kotlin.jvm.internal.h.d(annotation);
            if (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.a(ve.a.C(ve.a.A(annotation))).equals(kotlin.reflect.jvm.internal.impl.load.java.u.f34298b)) {
                ref$BooleanRef.element = true;
            }
        }
        return ref$BooleanRef.element;
    }

    public abstract y1 e(kotlin.reflect.jvm.internal.impl.name.b bVar, M m2, List list);

    public final y1 f(kotlin.reflect.jvm.internal.impl.name.b bVar, p224rc.a aVar, List result) {
        kotlin.jvm.internal.h.g(result, "result");
        if (kc.a.f33816a.contains(bVar)) {
            return null;
        }
        return e(bVar, aVar, result);
    }

    public final List g(L5.a aVar, ProtoBuf$Property protoBuf$Property, AbstractBinaryClassAnnotationLoader$PropertyRelatedElement abstractBinaryClassAnnotationLoader$PropertyRelatedElement) {
        G1.d dVar = (G1.d) aVar.c;
        Dc.f fVar = (Dc.f) aVar.f3200b;
        Boolean boolG = Dc.e.f1060B.g(protoBuf$Property.getFlags());
        boolean zD = Fc.j.d(protoBuf$Property);
        if (abstractBinaryClassAnnotationLoader$PropertyRelatedElement == AbstractBinaryClassAnnotationLoader$PropertyRelatedElement.PROPERTY) {
            u uVarA = e.a(protoBuf$Property, fVar, dVar, (40 & 8) == 0, (40 & 16) == 0, true);
            return uVarA == null ? EmptyList.INSTANCE : b(this, aVar, uVarA, boolG, zD, 8);
        }
        u uVarA2 = e.a(protoBuf$Property, fVar, dVar, (40 & 8) == 0, (40 & 16) == 0, true);
        if (uVarA2 == null) {
            return EmptyList.INSTANCE;
        }
        return kotlin.text.q.z0(uVarA2.f34364a, "$delegate", false) != (abstractBinaryClassAnnotationLoader$PropertyRelatedElement == AbstractBinaryClassAnnotationLoader$PropertyRelatedElement.DELEGATE_FIELD) ? EmptyList.INSTANCE : a(aVar, uVarA2, true, true, boolG, zD);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC2015f
    public final ArrayList i0(ProtoBuf$Type proto, Dc.f nameResolver) {
        kotlin.jvm.internal.h.g(proto, "proto");
        kotlin.jvm.internal.h.g(nameResolver, "nameResolver");
        Object extension = proto.getExtension(Ec.e.f1416f);
        kotlin.jvm.internal.h.f(extension, "getExtension(...)");
        Iterable<ProtoBuf$Annotation> iterable = (Iterable) extension;
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(iterable));
        for (ProtoBuf$Annotation protoBuf$Annotation : iterable) {
            kotlin.jvm.internal.h.d(protoBuf$Annotation);
            arrayList.add(((g) this).f34340e.a(protoBuf$Annotation, nameResolver));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC2015f
    public final List l0(L5.a aVar, GeneratedMessageLite.ExtendableMessage extendableMessage, AnnotatedCallableKind kind, int i3, ProtoBuf$ValueParameter protoBuf$ValueParameter) {
        kotlin.jvm.internal.h.g(kind, "kind");
        int i10 = 0;
        u uVarC = c(extendableMessage, (Dc.f) aVar.f3200b, (G1.d) aVar.c, kind, false);
        if (uVarC == null) {
            return EmptyList.INSTANCE;
        }
        if (extendableMessage instanceof ProtoBuf$Function) {
            ProtoBuf$Function protoBuf$Function = (ProtoBuf$Function) extendableMessage;
            if (protoBuf$Function.hasReceiverType() || protoBuf$Function.hasReceiverTypeId()) {
                i10 = 1;
            }
        } else if (extendableMessage instanceof ProtoBuf$Property) {
            ProtoBuf$Property protoBuf$Property = (ProtoBuf$Property) extendableMessage;
            if (protoBuf$Property.hasReceiverType() || protoBuf$Property.hasReceiverTypeId()) {
                i10 = 1;
            }
        } else {
            if (!(extendableMessage instanceof ProtoBuf$Constructor)) {
                throw new UnsupportedOperationException("Unsupported message: " + extendableMessage.getClass());
            }
            kotlin.reflect.jvm.internal.impl.serialization.deserialization.w wVar = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.w) aVar;
            if (wVar.f34795h == ProtoBuf$Class.Kind.ENUM_CLASS) {
                i10 = 2;
            } else if (wVar.f34796i) {
                i10 = 1;
            }
        }
        return b(this, aVar, new u(uVarC.f34364a + '@' + (i3 + i10)), null, false, 60);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC2015f
    public final List w(L5.a aVar, ProtoBuf$Property protoBuf$Property) {
        return g(aVar, protoBuf$Property, AbstractBinaryClassAnnotationLoader$PropertyRelatedElement.DELEGATE_FIELD);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC2015f
    public final List y(L5.a aVar, GeneratedMessageLite.ExtendableMessage extendableMessage, AnnotatedCallableKind kind) {
        kotlin.jvm.internal.h.g(kind, "kind");
        if (kind == AnnotatedCallableKind.PROPERTY) {
            return g(aVar, (ProtoBuf$Property) extendableMessage, AbstractBinaryClassAnnotationLoader$PropertyRelatedElement.PROPERTY);
        }
        u uVarC = c(extendableMessage, (Dc.f) aVar.f3200b, (G1.d) aVar.c, kind, false);
        return uVarC == null ? EmptyList.INSTANCE : b(this, aVar, uVarC, null, false, 60);
    }
}
