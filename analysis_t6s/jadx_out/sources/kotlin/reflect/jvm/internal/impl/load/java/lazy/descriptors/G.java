package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1970k;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.U;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import p201pc.AbstractC2170c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class G extends AbstractC2170c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final U2.a f34195l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x f34196m;

    /* JADX WARN: Illegal instructions before constructor call */
    public G(U2.a aVar, kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x javaTypeParameter, int i3, InterfaceC1970k interfaceC1970k) {
        kotlin.jvm.internal.h.g(javaTypeParameter, "javaTypeParameter");
        p266vc.a aVar2 = (p266vc.a) aVar.f5075b;
        super(aVar2.f37968a, interfaceC1970k, new p266vc.c(aVar, javaTypeParameter, false), kotlin.reflect.jvm.internal.impl.name.h.e(javaTypeParameter.f34123a.getName()), Variance.INVARIANT, false, i3, aVar2.f37977m);
        this.f34195l = aVar;
        this.f34196m = javaTypeParameter;
    }

    @Override // p201pc.AbstractC2175h
    public final List G1(List bounds) {
        p307zc.c cVar;
        kotlin.jvm.internal.h.g(bounds, "bounds");
        U2.a aVar = this.f34195l;
        p307zc.c cVar2 = ((p266vc.a) aVar.f5075b).f37982r;
        cVar2.getClass();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(bounds));
        Iterator it = bounds.iterator();
        while (it.hasNext()) {
            AbstractC2037w abstractC2037w = (AbstractC2037w) it.next();
            p307zc.k kVar = p307zc.k.f39631d;
            kotlin.jvm.internal.h.g(abstractC2037w, "<this>");
            if (U.c(abstractC2037w, kVar, null)) {
                cVar = cVar2;
            } else {
                cVar = cVar2;
                AbstractC2037w abstractC2037wB = cVar.b(new p222ra.c(this, false, aVar, AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS, false), abstractC2037w, EmptyList.INSTANCE, null, false);
                if (abstractC2037wB != null) {
                    abstractC2037w = abstractC2037wB;
                }
            }
            arrayList.add(abstractC2037w);
            cVar2 = cVar;
        }
        return arrayList;
    }

    @Override // p201pc.AbstractC2175h
    public final List H1() {
        Type[] bounds = this.f34196m.f34123a.getBounds();
        kotlin.jvm.internal.h.f(bounds, "getBounds(...)");
        ArrayList arrayList = new ArrayList(bounds.length);
        for (Type type : bounds) {
            arrayList.add(new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.l(type));
        }
        kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.l lVar = (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.l) kotlin.collections.s.V0(arrayList);
        Collection collection = arrayList;
        if (kotlin.jvm.internal.h.b(lVar != null ? lVar.f34112a : null, Object.class)) {
            collection = EmptyList.INSTANCE;
        }
        boolean zIsEmpty = collection.isEmpty();
        U2.a aVar = this.f34195l;
        if (zIsEmpty) {
            return kotlin.reflect.full.a.H(AbstractC2018c.e(((p266vc.a) aVar.f5075b).f37979o.f().e(), ((p266vc.a) aVar.f5075b).f37979o.f().n()));
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(collection));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList2.add(((p082g1.c) aVar.f5078f).l((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.l) it.next(), G2.a.R(TypeUsage.COMMON, false, this, 3)));
        }
        return arrayList2;
    }
}
