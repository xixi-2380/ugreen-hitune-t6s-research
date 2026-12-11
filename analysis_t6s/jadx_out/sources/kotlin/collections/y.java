package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class y extends x {
    public static void l0(Iterable elements, Collection collection) {
        kotlin.jvm.internal.h.g(collection, "<this>");
        kotlin.jvm.internal.h.g(elements, "elements");
        if (elements instanceof Collection) {
            collection.addAll((Collection) elements);
            return;
        }
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
    }

    public static void m0(Collection collection, Object[] elements) {
        kotlin.jvm.internal.h.g(collection, "<this>");
        kotlin.jvm.internal.h.g(elements, "elements");
        collection.addAll(p.a0(elements));
    }

    public static final boolean n0(Iterable iterable, Function1 function1, boolean z10) {
        Iterator it = iterable.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            if (((Boolean) function1.invoke(it.next())).booleanValue() == z10) {
                it.remove();
                z11 = true;
            }
        }
        return z11;
    }

    public static void o0(Function1 predicate, List list) {
        int iA0;
        kotlin.jvm.internal.h.g(list, "<this>");
        kotlin.jvm.internal.h.g(predicate, "predicate");
        if (!(list instanceof RandomAccess)) {
            if (!(list instanceof p065ec.a) || (list instanceof p065ec.b)) {
                n0(list, predicate, true);
                return;
            } else {
                kotlin.jvm.internal.n.h(list, "kotlin.collections.MutableIterable");
                throw null;
            }
        }
        int iA1 = t.a0(list);
        int i3 = 0;
        if (iA1 >= 0) {
            int i10 = 0;
            while (true) {
                Object obj = list.get(i3);
                if (!((Boolean) predicate.invoke(obj)).booleanValue()) {
                    if (i10 != i3) {
                        list.set(i10, obj);
                    }
                    i10++;
                }
                if (i3 == iA1) {
                    break;
                } else {
                    i3++;
                }
            }
            i3 = i10;
        }
        if (i3 >= list.size() || i3 > (iA0 = t.a0(list))) {
            return;
        }
        while (true) {
            list.remove(iA0);
            if (iA0 == i3) {
                return;
            } else {
                iA0--;
            }
        }
    }

    public static Object p0(List list) {
        kotlin.jvm.internal.h.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(t.a0(list));
    }
}
