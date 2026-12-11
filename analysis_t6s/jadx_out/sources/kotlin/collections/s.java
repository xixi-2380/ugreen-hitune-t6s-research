package kotlin.collections;

import androidx.appcompat.widget.d1;
import androidx.core.view.C0878i0;
import java.io.IOException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public abstract class s extends y {
    public static List A0(int i3, List list) {
        kotlin.jvm.internal.h.g(list, "<this>");
        if (i3 < 0) {
            throw new IllegalArgumentException(d1.m(i3, "Requested element count ", " is less than zero.").toString());
        }
        int size = list.size() - i3;
        if (size < 0) {
            size = 0;
        }
        return Z0(list, size);
    }

    public static Object B0(Iterable iterable) {
        kotlin.jvm.internal.h.g(iterable, "<this>");
        if (iterable instanceof List) {
            return C0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static Object C0(List list) {
        kotlin.jvm.internal.h.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static Object D0(Iterable iterable) {
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static Object E0(List list) {
        kotlin.jvm.internal.h.g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static Object F0(int i3, List list) {
        kotlin.jvm.internal.h.g(list, "<this>");
        if (i3 < 0 || i3 >= list.size()) {
            return null;
        }
        return list.get(i3);
    }

    public static final void G0(Iterable iterable, Appendable buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, CharSequence charSequence, Function1 function1) throws IOException {
        kotlin.jvm.internal.h.g(iterable, "<this>");
        kotlin.jvm.internal.h.g(buffer, "buffer");
        kotlin.jvm.internal.h.g(separator, "separator");
        kotlin.jvm.internal.h.g(prefix, "prefix");
        kotlin.jvm.internal.h.g(postfix, "postfix");
        buffer.append(prefix);
        int i3 = 0;
        for (Object obj : iterable) {
            i3++;
            if (i3 > 1) {
                buffer.append(separator);
            }
            J.c.i(buffer, obj, function1);
        }
        buffer.append(postfix);
    }

    public static /* synthetic */ void H0(Iterable iterable, StringBuilder sb2, String str, String str2, String str3, Function1 function1, int i3) throws IOException {
        if ((i3 & 2) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i3 & 4) != 0 ? "" : str2;
        String str6 = (i3 & 8) != 0 ? "" : str3;
        if ((i3 & 64) != 0) {
            function1 = null;
        }
        G0(iterable, sb2, str4, str5, str6, "...", function1);
    }

    public static String I0(Iterable iterable, String str, String str2, String str3, Function1 function1, int i3) {
        if ((i3 & 1) != 0) {
            str = ", ";
        }
        String separator = str;
        String str4 = (i3 & 2) != 0 ? "" : str2;
        String str5 = (i3 & 4) != 0 ? "" : str3;
        if ((i3 & 32) != 0) {
            function1 = null;
        }
        kotlin.jvm.internal.h.g(iterable, "<this>");
        kotlin.jvm.internal.h.g(separator, "separator");
        StringBuilder sb2 = new StringBuilder();
        G0(iterable, sb2, separator, str4, str5, "...", function1);
        return sb2.toString();
    }

    public static Object J0(Iterable iterable) {
        kotlin.jvm.internal.h.g(iterable, "<this>");
        if (iterable instanceof List) {
            return K0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static Object K0(List list) {
        kotlin.jvm.internal.h.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(t.a0(list));
    }

    public static Object L0(Iterable iterable) {
        kotlin.jvm.internal.h.g(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return p167n.B.a(1, list);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static Object M0(List list) {
        kotlin.jvm.internal.h.g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return p167n.B.a(1, list);
    }

    public static ArrayList N0(Object obj, Iterable iterable) {
        kotlin.jvm.internal.h.g(iterable, "<this>");
        ArrayList arrayList = new ArrayList(u.h0(iterable));
        boolean z10 = false;
        for (Object obj2 : iterable) {
            boolean z11 = true;
            if (!z10 && kotlin.jvm.internal.h.b(obj2, obj)) {
                z10 = true;
                z11 = false;
            }
            if (z11) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    public static ArrayList O0(Iterable iterable, Iterable elements) {
        kotlin.jvm.internal.h.g(iterable, "<this>");
        kotlin.jvm.internal.h.g(elements, "elements");
        if (iterable instanceof Collection) {
            return P0(elements, (Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        y.l0(iterable, arrayList);
        y.l0(elements, arrayList);
        return arrayList;
    }

    public static ArrayList P0(Iterable elements, Collection collection) {
        kotlin.jvm.internal.h.g(collection, "<this>");
        kotlin.jvm.internal.h.g(elements, "elements");
        if (!(elements instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            y.l0(elements, arrayList);
            return arrayList;
        }
        Collection collection2 = (Collection) elements;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static ArrayList Q0(Object obj, Iterable iterable) {
        if (iterable instanceof Collection) {
            return R0((Collection) iterable, obj);
        }
        ArrayList arrayList = new ArrayList();
        y.l0(iterable, arrayList);
        arrayList.add(obj);
        return arrayList;
    }

    public static ArrayList R0(Collection collection, Object obj) {
        kotlin.jvm.internal.h.g(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static Object S0(Iterable iterable) {
        kotlin.jvm.internal.h.g(iterable, "<this>");
        if (iterable instanceof List) {
            return T0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    public static Object T0(List list) {
        kotlin.jvm.internal.h.g(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    public static Object U0(Iterable iterable) {
        kotlin.jvm.internal.h.g(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.size() == 1) {
                return list.get(0);
            }
            return null;
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    public static Object V0(List list) {
        kotlin.jvm.internal.h.g(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    public static List W0(p119ic.i indices, List list) {
        kotlin.jvm.internal.h.g(list, "<this>");
        kotlin.jvm.internal.h.g(indices, "indices");
        return indices.isEmpty() ? EmptyList.INSTANCE : e1(list.subList(indices.f31153a, indices.f31154b + 1));
    }

    public static List X0(Iterable iterable) {
        kotlin.jvm.internal.h.g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List listH1 = h1(iterable);
            x.j0(listH1);
            return listH1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return e1(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        kotlin.jvm.internal.h.g(comparableArr, "<this>");
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        return p.a0(array);
    }

    public static List Y0(Iterable iterable, Comparator comparator) {
        kotlin.jvm.internal.h.g(iterable, "<this>");
        kotlin.jvm.internal.h.g(comparator, "comparator");
        if (!(iterable instanceof Collection)) {
            List listH1 = h1(iterable);
            x.k0(listH1, comparator);
            return listH1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return e1(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        p.M0(comparator, array);
        return p.a0(array);
    }

    public static List Z0(Iterable iterable, int i3) {
        kotlin.jvm.internal.h.g(iterable, "<this>");
        if (i3 < 0) {
            throw new IllegalArgumentException(d1.m(i3, "Requested element count ", " is less than zero.").toString());
        }
        if (i3 == 0) {
            return EmptyList.INSTANCE;
        }
        if (iterable instanceof Collection) {
            if (i3 >= ((Collection) iterable).size()) {
                return e1(iterable);
            }
            if (i3 == 1) {
                return kotlin.reflect.full.a.H(B0(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i3);
        Iterator it = iterable.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i10++;
            if (i10 == i3) {
                break;
            }
        }
        return t.e0(arrayList);
    }

    public static byte[] a1(List list) {
        kotlin.jvm.internal.h.g(list, "<this>");
        byte[] bArr = new byte[list.size()];
        Iterator it = list.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            bArr[i3] = ((Number) it.next()).byteValue();
            i3++;
        }
        return bArr;
    }

    public static final void b1(Iterable iterable, AbstractCollection abstractCollection) {
        kotlin.jvm.internal.h.g(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static float[] c1(ArrayList arrayList) {
        kotlin.jvm.internal.h.g(arrayList, "<this>");
        float[] fArr = new float[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            fArr[i3] = ((Number) it.next()).floatValue();
            i3++;
        }
        return fArr;
    }

    public static int[] d1(Collection collection) {
        kotlin.jvm.internal.h.g(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator it = collection.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            iArr[i3] = ((Number) it.next()).intValue();
            i3++;
        }
        return iArr;
    }

    public static List e1(Iterable iterable) {
        kotlin.jvm.internal.h.g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return t.e0(h1(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return EmptyList.INSTANCE;
        }
        if (size != 1) {
            return g1(collection);
        }
        return kotlin.reflect.full.a.H(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static long[] f1(ArrayList arrayList) {
        long[] jArr = new long[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            jArr[i3] = ((Number) it.next()).longValue();
            i3++;
        }
        return jArr;
    }

    public static ArrayList g1(Collection collection) {
        kotlin.jvm.internal.h.g(collection, "<this>");
        return new ArrayList(collection);
    }

    public static final List h1(Iterable iterable) {
        kotlin.jvm.internal.h.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return g1((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        b1(iterable, arrayList);
        return arrayList;
    }

    public static Set i1(Iterable iterable) {
        kotlin.jvm.internal.h.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        b1(iterable, linkedHashSet);
        return linkedHashSet;
    }

    public static Set j1(Iterable iterable) {
        kotlin.jvm.internal.h.g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            b1(iterable, linkedHashSet);
            int size = linkedHashSet.size();
            if (size != 0) {
                return size != 1 ? linkedHashSet : ve.a.S(linkedHashSet.iterator().next());
            }
            return EmptySet.INSTANCE;
        }
        Collection collection = (Collection) iterable;
        int size2 = collection.size();
        if (size2 == 0) {
            return EmptySet.INSTANCE;
        }
        if (size2 == 1) {
            return ve.a.S(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet(E.M(collection.size()));
        b1(iterable, linkedHashSet2);
        return linkedHashSet2;
    }

    public static r k1(List list) {
        kotlin.jvm.internal.h.g(list, "<this>");
        return new r(new S8.a(list, 21), 6);
    }

    public static ArrayList l1(List list, List other) {
        kotlin.jvm.internal.h.g(list, "<this>");
        kotlin.jvm.internal.h.g(other, "other");
        Iterator it = list.iterator();
        Iterator it2 = other.iterator();
        ArrayList arrayList = new ArrayList(Math.min(u.h0(list), u.h0(other)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(new Pair(it.next(), it2.next()));
        }
        return arrayList;
    }

    public static List m1(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList2 = new ArrayList();
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            arrayList2.add(new Pair(next, next2));
            next = next2;
        }
        return arrayList2;
    }

    public static final int q0(int i3, List list) {
        if (i3 >= 0 && i3 <= t.a0(list)) {
            return t.a0(list) - i3;
        }
        StringBuilder sbP = D0.c.p(i3, "Element index ", " must be in range [");
        sbP.append(new p119ic.i(0, t.a0(list), 1));
        sbP.append("].");
        throw new IndexOutOfBoundsException(sbP.toString());
    }

    public static final int r0(int i3, List list) {
        if (i3 >= 0 && i3 <= list.size()) {
            return list.size() - i3;
        }
        StringBuilder sbP = D0.c.p(i3, "Position index ", " must be in range [");
        sbP.append(new p119ic.i(0, list.size(), 1));
        sbP.append("].");
        throw new IndexOutOfBoundsException(sbP.toString());
    }

    public static G s0(List list) {
        kotlin.jvm.internal.h.g(list, "<this>");
        return new G(list);
    }

    public static F t0(List list) {
        kotlin.jvm.internal.h.g(list, "<this>");
        return new F(list);
    }

    public static C0878i0 u0(Iterable iterable) {
        kotlin.jvm.internal.h.g(iterable, "<this>");
        return new C0878i0(iterable, 3);
    }

    public static double v0(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        double dFloatValue = 0.0d;
        int i3 = 0;
        while (it.hasNext()) {
            dFloatValue += (double) ((Number) it.next()).floatValue();
            i3++;
            if (i3 < 0) {
                t.f0();
                throw null;
            }
        }
        if (i3 == 0) {
            return Double.NaN;
        }
        return dFloatValue / ((double) i3);
    }

    public static ArrayList w0(Iterable iterable, int i3) {
        kotlin.jvm.internal.h.g(iterable, "<this>");
        p289y3.a.q(i3, i3);
        if (!(iterable instanceof RandomAccess) || !(iterable instanceof List)) {
            ArrayList arrayList = new ArrayList();
            Iterator iterator = iterable.iterator();
            kotlin.jvm.internal.h.g(iterator, "iterator");
            Iterator itI = !iterator.hasNext() ? z.f33862a : p289y3.a.I(new SlidingWindowKt$windowedIterator$1(i3, i3, iterator, false, true, null));
            while (itI.hasNext()) {
                arrayList.add((List) itI.next());
            }
            return arrayList;
        }
        List list = (List) iterable;
        int size = list.size();
        ArrayList arrayList2 = new ArrayList((size / i3) + (size % i3 == 0 ? 0 : 1));
        int i10 = 0;
        while (i10 >= 0 && i10 < size) {
            int i11 = size - i10;
            if (i3 <= i11) {
                i11 = i3;
            }
            ArrayList arrayList3 = new ArrayList(i11);
            for (int i12 = 0; i12 < i11; i12++) {
                arrayList3.add(list.get(i12 + i10));
            }
            arrayList2.add(arrayList3);
            i10 += i3;
        }
        return arrayList2;
    }

    public static boolean x0(Object obj, Iterable iterable) {
        int iIndexOf;
        kotlin.jvm.internal.h.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        if (iterable instanceof List) {
            iIndexOf = ((List) iterable).indexOf(obj);
        } else {
            int i3 = 0;
            for (Object obj2 : iterable) {
                if (i3 < 0) {
                    t.g0();
                    throw null;
                }
                if (kotlin.jvm.internal.h.b(obj, obj2)) {
                    iIndexOf = i3;
                } else {
                    i3++;
                }
            }
            iIndexOf = -1;
        }
        return iIndexOf >= 0;
    }

    public static List y0(Iterable iterable) {
        kotlin.jvm.internal.h.g(iterable, "<this>");
        return e1(i1(iterable));
    }

    public static List z0(int i3, List list) {
        kotlin.jvm.internal.h.g(list, "<this>");
        if (i3 < 0) {
            throw new IllegalArgumentException(d1.m(i3, "Requested element count ", " is less than zero.").toString());
        }
        if (i3 == 0) {
            return e1(list);
        }
        int size = list.size() - i3;
        if (size <= 0) {
            return EmptyList.INSTANCE;
        }
        if (size == 1) {
            return kotlin.reflect.full.a.H(J0(list));
        }
        ArrayList arrayList = new ArrayList(size);
        if (list instanceof RandomAccess) {
            int size2 = list.size();
            while (i3 < size2) {
                arrayList.add(list.get(i3));
                i3++;
            }
        } else {
            ListIterator listIterator = list.listIterator(i3);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }
}
