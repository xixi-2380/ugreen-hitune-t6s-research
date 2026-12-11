package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.u;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2032q;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.C2036v;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.W;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends AbstractC2018c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f34852a = new e();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.reflect.jvm.internal.impl.types.v] */
    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.reflect.jvm.internal.impl.types.v] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.reflect.jvm.internal.impl.descriptors.Q] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3 */
    public static A H(A a2) {
        AbstractC2037w abstractC2037wB;
        K kS = a2.s();
        ?? r3 = 0;
        if (kS instanceof Hc.c) {
            Hc.c cVar = (Hc.c) kS;
            N n6 = cVar.f2534a;
            N n8 = n6.a() == Variance.IN_VARIANCE ? n6 : null;
            W w = (n8 == null || (abstractC2037wB = n8.b()) == null) ? null : abstractC2037wB.w();
            if (cVar.f2535b == null) {
                Collection collectionR = cVar.r();
                ArrayList arrayList = new ArrayList(u.h0(collectionR));
                Iterator it = collectionR.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AbstractC2037w) it.next()).w());
                }
                cVar.f2535b = new k(n6, new j(0, arrayList), (Q) r3, 8);
            }
            CaptureStatus captureStatus = CaptureStatus.FOR_SUBTYPING;
            k kVar = cVar.f2535b;
            kotlin.jvm.internal.h.d(kVar);
            return new i(captureStatus, kVar, w, a2.r(), a2.t(), 32);
        }
        if (!(kS instanceof C2036v) || !a2.t()) {
            return a2;
        }
        ?? r5 = (C2036v) kS;
        LinkedHashSet linkedHashSet = r5.f34898b;
        ArrayList arrayList2 = new ArrayList(u.h0(linkedHashSet));
        Iterator it2 = linkedHashSet.iterator();
        boolean z10 = false;
        while (it2.hasNext()) {
            arrayList2.add(kotlin.reflect.full.a.J((AbstractC2037w) it2.next()));
            z10 = true;
        }
        if (z10) {
            AbstractC2037w abstractC2037w = r5.f34897a;
            W wJ = abstractC2037w != null ? kotlin.reflect.full.a.J(abstractC2037w) : null;
            arrayList2.isEmpty();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList2);
            linkedHashSet2.hashCode();
            C2036v c2036v = new C2036v(linkedHashSet2);
            c2036v.f34897a = wJ;
            r3 = c2036v;
        }
        if (r3 != 0) {
            r5 = r3;
        }
        return r5.c();
    }

    public final W G(Pc.b type) {
        W wE;
        kotlin.jvm.internal.h.g(type, "type");
        if (!(type instanceof AbstractC2037w)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        W w = ((AbstractC2037w) type).w();
        if (w instanceof A) {
            wE = H((A) w);
        } else {
            if (!(w instanceof AbstractC2032q)) {
                throw new NoWhenBranchMatchedException();
            }
            AbstractC2032q abstractC2032q = (AbstractC2032q) w;
            A a2 = abstractC2032q.c;
            A a10 = abstractC2032q.f34890b;
            A aH = H(a10);
            A aH2 = H(a2);
            wE = (aH == a10 && aH2 == a2) ? w : AbstractC2018c.e(aH, aH2);
        }
        KotlinTypePreparator$prepareType$1 kotlinTypePreparator$prepareType$1 = new KotlinTypePreparator$prepareType$1(this);
        AbstractC2037w abstractC2037wF = AbstractC2018c.f(w);
        return AbstractC2018c.F(wE, abstractC2037wF != null ? (AbstractC2037w) kotlinTypePreparator$prepareType$1.invoke((Object) abstractC2037wF) : null);
    }
}
