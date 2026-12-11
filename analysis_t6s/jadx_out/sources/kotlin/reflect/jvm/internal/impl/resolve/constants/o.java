package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.H;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class o {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v17, types: [kotlin.reflect.jvm.internal.impl.types.A] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, kotlin.reflect.jvm.internal.impl.types.A, kotlin.reflect.jvm.internal.impl.types.w] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.Set] */
    public static kotlin.reflect.jvm.internal.impl.types.A a(ArrayList arrayList) {
        Set setI1;
        IntegerLiteralTypeConstructor$Companion$Mode integerLiteralTypeConstructor$Companion$Mode = IntegerLiteralTypeConstructor$Companion$Mode.INTERSECTION_TYPE;
        if (arrayList.isEmpty()) {
            return null;
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        ?? next = it.next();
        while (it.hasNext()) {
            kotlin.reflect.jvm.internal.impl.types.A a2 = (kotlin.reflect.jvm.internal.impl.types.A) it.next();
            next = (kotlin.reflect.jvm.internal.impl.types.A) next;
            if (next != 0 && a2 != null) {
                K kS = next.s();
                K kS2 = a2.s();
                boolean z10 = kS instanceof p;
                if (z10 && (kS2 instanceof p)) {
                    Set set = ((p) kS).f34634a;
                    Set set2 = ((p) kS2).f34634a;
                    int i3 = n.f34633a[integerLiteralTypeConstructor$Companion$Mode.ordinal()];
                    if (i3 == 1) {
                        Set set3 = set;
                        Set other = set2;
                        kotlin.jvm.internal.h.g(set3, "<this>");
                        kotlin.jvm.internal.h.g(other, "other");
                        setI1 = kotlin.collections.s.i1(set3);
                        setI1.retainAll(other instanceof Collection ? other : kotlin.collections.s.e1(other));
                    } else {
                        if (i3 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        Set set4 = set;
                        Set other2 = set2;
                        kotlin.jvm.internal.h.g(set4, "<this>");
                        kotlin.jvm.internal.h.g(other2, "other");
                        setI1 = kotlin.collections.s.i1(set4);
                        kotlin.collections.y.l0(other2, setI1);
                    }
                    p pVar = new p(setI1);
                    H.f34826b.getClass();
                    H attributes = H.c;
                    kotlin.jvm.internal.h.g(attributes, "attributes");
                    next = AbstractC2018c.u(Oc.i.a(ErrorScopeKind.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"), EmptyList.INSTANCE, attributes, pVar, false);
                } else if (z10) {
                    if (((p) kS).f34634a.contains(a2)) {
                        next = a2;
                    }
                } else if (!(kS2 instanceof p) || !((p) kS2).f34634a.contains(next)) {
                }
            }
            next = 0;
        }
        return (kotlin.reflect.jvm.internal.impl.types.A) next;
    }
}
