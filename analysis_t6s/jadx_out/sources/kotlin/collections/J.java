package kotlin.collections;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public abstract class J extends ve.a {
    public static LinkedHashSet V(Set set, Iterable elements) {
        int size;
        kotlin.jvm.internal.h.g(set, "<this>");
        kotlin.jvm.internal.h.g(elements, "elements");
        Integer numValueOf = elements instanceof Collection ? Integer.valueOf(((Collection) elements).size()) : null;
        if (numValueOf != null) {
            size = set.size() + numValueOf.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(E.M(size));
        linkedHashSet.addAll(set);
        y.l0(elements, linkedHashSet);
        return linkedHashSet;
    }

    public static LinkedHashSet W(Set set, Object obj) {
        kotlin.jvm.internal.h.g(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(E.M(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(obj);
        return linkedHashSet;
    }
}
