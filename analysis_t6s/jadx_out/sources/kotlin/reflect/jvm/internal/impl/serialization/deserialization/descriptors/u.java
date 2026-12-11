package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import com.ugreen.iot.ui.dialog.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.N;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.E;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.y;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import p201pc.AbstractC2170c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class u extends AbstractC2170c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final w f34736l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ProtoBuf$TypeParameter f34737m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a f34738n;

    /* JADX WARN: Illegal instructions before constructor call */
    public u(w wVar, ProtoBuf$TypeParameter protoBuf$TypeParameter, int i3) {
        Variance variance;
        kotlin.reflect.jvm.internal.impl.storage.k kVar = ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) wVar.f28654a).f34749a;
        InterfaceC1969j interfaceC1969j = (InterfaceC1969j) wVar.c;
        kotlin.reflect.jvm.internal.impl.name.h hVarY = p095h3.d.y((Dc.f) wVar.f28655b, protoBuf$TypeParameter.getName());
        ProtoBuf$TypeParameter.Variance variance2 = protoBuf$TypeParameter.getVariance();
        kotlin.jvm.internal.h.f(variance2, "getVariance(...)");
        int i10 = y.c[variance2.ordinal()];
        if (i10 == 1) {
            variance = Variance.IN_VARIANCE;
        } else if (i10 == 2) {
            variance = Variance.OUT_VARIANCE;
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            variance = Variance.INVARIANT;
        }
        Variance variance3 = variance;
        super(kVar, interfaceC1969j, p177nc.f.f36174a, hVarY, variance3, protoBuf$TypeParameter.getReified(), i3, N.c);
        this.f34736l = wVar;
        this.f34737m = protoBuf$TypeParameter;
        this.f34738n = new a(kVar, new e(this, 4));
    }

    @Override // p201pc.AbstractC2175h
    public final List H1() {
        w wVar = this.f34736l;
        G1.d dVar = (G1.d) wVar.f28656d;
        ProtoBuf$TypeParameter protoBuf$TypeParameter = this.f34737m;
        kotlin.jvm.internal.h.g(protoBuf$TypeParameter, "<this>");
        List<ProtoBuf$Type> upperBoundList = protoBuf$TypeParameter.getUpperBoundList();
        if (upperBoundList.isEmpty()) {
            upperBoundList = null;
        }
        if (upperBoundList == null) {
            List<Integer> upperBoundIdList = protoBuf$TypeParameter.getUpperBoundIdList();
            kotlin.jvm.internal.h.f(upperBoundIdList, "getUpperBoundIdList(...)");
            ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(upperBoundIdList));
            for (Integer num : upperBoundIdList) {
                kotlin.jvm.internal.h.d(num);
                arrayList.add(dVar.k(num.intValue()));
            }
            upperBoundList = arrayList;
        }
        if (upperBoundList.isEmpty()) {
            return kotlin.reflect.full.a.H(kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.e(this).n());
        }
        E e10 = (E) wVar.f28660h;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(upperBoundList));
        Iterator it = upperBoundList.iterator();
        while (it.hasNext()) {
            arrayList2.add(e10.g((ProtoBuf$Type) it.next()));
        }
        return arrayList2;
    }

    @Override // Ac.c, p177nc.a
    public final p177nc.g getAnnotations() {
        return this.f34738n;
    }
}
