package kotlin.reflect.jvm.internal.impl.load.kotlin;

import androidx.appcompat.widget.y1;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1976q;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.resolve.constants.A;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.C2014e;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC2011b;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import p201pc.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends d implements InterfaceC2011b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.e f34338b;
    public final z c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D1.e f34339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C2014e f34340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Fc.f f34341f;

    public g(z zVar, D1.e eVar, kotlin.reflect.jvm.internal.impl.storage.k kVar, p082g1.a aVar) {
        super(aVar);
        this.f34338b = kVar.c(new Gc.o(this, 9));
        this.c = zVar;
        this.f34339d = eVar;
        this.f34340e = new C2014e(zVar, eVar);
        this.f34341f = Fc.f.f2078g;
    }

    public static final kotlin.reflect.jvm.internal.impl.resolve.constants.g h(g gVar, kotlin.reflect.jvm.internal.impl.name.h hVar, Object obj) {
        kotlin.reflect.jvm.internal.impl.resolve.constants.g gVarB = kotlin.reflect.jvm.internal.impl.resolve.constants.h.b(obj, gVar.c);
        if (gVarB != null) {
            return gVarB;
        }
        String message = "Unsupported annotation argument: " + hVar;
        kotlin.jvm.internal.h.g(message, "message");
        return new kotlin.reflect.jvm.internal.impl.resolve.constants.j(message);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC2011b
    public final Object G0(L5.a aVar, ProtoBuf$Property protoBuf$Property, AbstractC2037w abstractC2037w) {
        return i(aVar, protoBuf$Property, AnnotatedCallableKind.PROPERTY_GETTER, abstractC2037w, a.f34332b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.d
    public final y1 e(kotlin.reflect.jvm.internal.impl.name.b bVar, M m2, List result) {
        kotlin.jvm.internal.h.g(result, "result");
        InterfaceC1964e interfaceC1964eF = AbstractC1976q.f(this.c, bVar, this.f34339d);
        y1 y1Var = new y1();
        y1Var.c = this;
        y1Var.f8009d = interfaceC1964eF;
        y1Var.f8010e = bVar;
        y1Var.f8011f = result;
        y1Var.f8012g = m2;
        y1Var.f8007a = this;
        y1Var.f8008b = new HashMap();
        return y1Var;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC2011b
    public final Object e0(L5.a aVar, ProtoBuf$Property protoBuf$Property, AbstractC2037w abstractC2037w) {
        return i(aVar, protoBuf$Property, AnnotatedCallableKind.PROPERTY, abstractC2037w, a.c);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0034  */
    public final Object i(L5.a aVar, ProtoBuf$Property protoBuf$Property, AnnotatedCallableKind annotatedCallableKind, AbstractC2037w abstractC2037w, Function2 function2) {
        Object objInvoke;
        p224rc.b bVarA = b.a(aVar, true, true, Dc.e.f1060B.g(protoBuf$Property.getFlags()), Fc.j.d(protoBuf$Property), this.f34335a, this.f34341f);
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
        if (bVarA != null) {
            Fc.f fVar = bVarA.f37534b.f152b;
            Fc.f version = i.f34346e;
            kotlin.jvm.internal.h.g(version, "version");
            u uVarC = d.c(protoBuf$Property, (Dc.f) aVar.f3200b, (G1.d) aVar.c, annotatedCallableKind, fVar.a(version.f1053b, version.c, version.f1054d));
            if (uVarC != null && (objInvoke = function2.invoke(this.f34338b.invoke(bVarA), uVarC)) != null) {
                if (p152lc.q.a(abstractC2037w)) {
                    objInvoke = (kotlin.reflect.jvm.internal.impl.resolve.constants.g) objInvoke;
                    if (objInvoke instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.d) {
                        return new A(((Number) ((kotlin.reflect.jvm.internal.impl.resolve.constants.d) objInvoke).f34629a).byteValue());
                    }
                    if (objInvoke instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.x) {
                        return new A(((Number) ((kotlin.reflect.jvm.internal.impl.resolve.constants.x) objInvoke).f34629a).shortValue());
                    }
                    if (objInvoke instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.k) {
                        return new A(((Number) ((kotlin.reflect.jvm.internal.impl.resolve.constants.k) objInvoke).f34629a).intValue());
                    }
                    if (objInvoke instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.v) {
                        return new A(((Number) ((kotlin.reflect.jvm.internal.impl.resolve.constants.v) objInvoke).f34629a).longValue());
                    }
                }
                return objInvoke;
            }
        }
        return null;
    }
}
