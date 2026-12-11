package p152lc;

import Oc.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.reflect.full.a;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.n;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.storage.b;
import kotlin.reflect.jvm.internal.impl.storage.k;
import kotlin.reflect.jvm.internal.impl.types.C2025j;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import p201pc.A;
import p201pc.C2176i;
import p201pc.N;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A f35763a;

    static {
        i iVar = i.f3935a;
        n nVar = new n(i.f3936b, o.f35753f, 1);
        ClassKind classKind = ClassKind.INTERFACE;
        h hVarF = o.f35754g.f();
        b bVar = k.f34814e;
        A a2 = new A(nVar, classKind, hVarF, bVar);
        Modality modality = Modality.ABSTRACT;
        if (modality == null) {
            A.k(6);
            throw null;
        }
        a2.f37174h = modality;
        C1972m c1972m = AbstractC1973n.f34075e;
        if (c1972m == null) {
            A.k(9);
            throw null;
        }
        a2.f37175i = c1972m;
        List listH = a.H(N.J1(a2, Variance.IN_VARIANCE, h.e("T"), 0, bVar));
        if (a2.k != null) {
            throw new IllegalStateException("Type parameters are already set for " + a2.getName());
        }
        ArrayList arrayList = new ArrayList(listH);
        a2.k = arrayList;
        a2.j = new C2025j(a2, arrayList, a2.f37176l, a2.f37177m);
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            A.k(13);
            throw null;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((C2176i) ((InterfaceC1977s) it.next())).f37283h = a2.l();
        }
        f35763a = a2;
    }
}
