package com.google.common.collect;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.luck.picture.lib.config.FileSizeUnit;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: renamed from: com.google.common.collect.a2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1187a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p192p2.c f21793a = new p192p2.c();

    public static void A(Collection collection, Object[] objArr) {
        Iterator it = collection.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            objArr[i3] = it.next();
            i3++;
        }
    }

    public static L3 B(Class cls, String str) {
        try {
            return new L3(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e10) {
            throw new AssertionError(e10);
        }
    }

    public static Object C(Iterable iterable) {
        Object next;
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                throw new NoSuchElementException();
            }
            return p167n.B.a(1, list);
        }
        Iterator it = iterable.iterator();
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static Object D(Iterator it, String str) {
        return it.hasNext() ? it.next() : str;
    }

    public static Object E(Collection collection) {
        Iterator it = collection.iterator();
        Object next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        StringBuilder sb2 = new StringBuilder("expected one element but was: <");
        sb2.append(next);
        for (int i3 = 0; i3 < 4 && it.hasNext(); i3++) {
            sb2.append(", ");
            sb2.append(it.next());
        }
        if (it.hasNext()) {
            sb2.append(", ...");
        }
        sb2.append('>');
        throw new IllegalArgumentException(sb2.toString());
    }

    public static boolean F(Iterable iterable, Comparator comparator) {
        Comparator comparator2;
        comparator.getClass();
        iterable.getClass();
        if (iterable instanceof SortedSet) {
            comparator2 = ((SortedSet) iterable).comparator();
            if (comparator2 == null) {
                comparator2 = AbstractC1253n3.natural();
            }
        } else {
            if (!(iterable instanceof A3)) {
                return false;
            }
            comparator2 = ((A3) iterable).comparator();
        }
        return comparator.equals(comparator2);
    }

    public static int G(Set set) {
        Iterator it = set.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i3 = ~(~(i3 + (next != null ? next.hashCode() : 0)));
        }
        return i3;
    }

    public static ImmutableMap H(Collection collection) {
        C1216g1 c1216g1 = new C1216g1(collection.size());
        Iterator it = collection.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            c1216g1.g(it.next(), Integer.valueOf(i3));
            i3++;
        }
        return c1216g1.b(true);
    }

    public static C1307y3 I(Set set, ImmutableSet immutableSet) {
        com.google.common.base.y.l(set, "set1");
        com.google.common.base.y.l(immutableSet, "set2");
        return new C1307y3(set, immutableSet);
    }

    public static C1218g3 J(InterfaceC1208e3 interfaceC1208e3) {
        return new C1218g3(interfaceC1208e3, interfaceC1208e3.entrySet().iterator());
    }

    public static Object K(Map.Entry entry) {
        if (entry == null) {
            return null;
        }
        return entry.getKey();
    }

    public static List L(List list, Object obj) {
        return list instanceof RandomAccess ? new Synchronized$SynchronizedRandomAccessList(list, obj) : new Synchronized$SynchronizedList(list, obj);
    }

    public static int M(int i3, int i10, int i11) {
        return (i3 & (~i11)) | (i10 & i11);
    }

    public static ArrayList N(Iterable iterable) {
        iterable.getClass();
        return iterable instanceof Collection ? new ArrayList((Collection) iterable) : O(iterable.iterator());
    }

    public static ArrayList O(Iterator it) {
        ArrayList arrayList = new ArrayList();
        h(arrayList, it);
        return arrayList;
    }

    public static int P(int i3) {
        return (i3 + 1) * (i3 < 32 ? 4 : 2);
    }

    public static L1 Q(Iterator it) {
        return it instanceof L1 ? (L1) it : new L1(it);
    }

    public static Object R(Iterator it) {
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        it.remove();
        return next;
    }

    public static void S(Map map, ObjectInputStream objectInputStream, int i3) {
        for (int i10 = 0; i10 < i3; i10++) {
            map.put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    public static void T(T2 t3, ObjectInputStream objectInputStream, int i3) throws IOException {
        for (int i10 = 0; i10 < i3; i10++) {
            Collection collection = t3.get(objectInputStream.readObject());
            int i11 = objectInputStream.readInt();
            for (int i12 = 0; i12 < i11; i12++) {
                collection.add(objectInputStream.readObject());
            }
        }
    }

    public static void U(E e10, ObjectInputStream objectInputStream, int i3) {
        for (int i10 = 0; i10 < i3; i10++) {
            e10.add(objectInputStream.readObject(), objectInputStream.readInt());
        }
    }

    public static int V(Object obj, Object obj2, int i3, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iE0 = e0(obj);
        int i10 = iE0 & i3;
        int iF0 = f0(i10, obj3);
        if (iF0 == 0) {
            return -1;
        }
        int i11 = ~i3;
        int i12 = iE0 & i11;
        int i13 = -1;
        while (true) {
            int i14 = iF0 - 1;
            int i15 = iArr[i14];
            if ((i15 & i11) == i12 && com.google.common.base.y.u(obj, objArr[i14]) && (objArr2 == null || com.google.common.base.y.u(obj2, objArr2[i14]))) {
                int i16 = i15 & i3;
                if (i13 == -1) {
                    g0(i10, i16, obj3);
                    return i14;
                }
                iArr[i13] = M(iArr[i13], i16, i3);
                return i14;
            }
            int i17 = i15 & i3;
            if (i17 == 0) {
                return -1;
            }
            i13 = i14;
            iF0 = i17;
        }
    }

    public static boolean W(Collection collection, Iterator it) {
        collection.getClass();
        boolean z10 = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    public static boolean X(Set set, Collection collection) {
        collection.getClass();
        if (collection instanceof InterfaceC1208e3) {
            collection = ((InterfaceC1208e3) collection).elementSet();
        }
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? Y(set, collection.iterator()) : W(collection, set.iterator());
    }

    public static boolean Y(Set set, Iterator it) {
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= set.remove(it.next());
        }
        return zRemove;
    }

    public static boolean Z(Object obj, Map map) {
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static Object a(InterfaceC1203d3 interfaceC1203d3) {
        if (interfaceC1203d3 == null) {
            return null;
        }
        return interfaceC1203d3.getElement();
    }

    public static Object a0(Object obj, Map map) {
        map.getClass();
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    public static Collection b(Collection collection) {
        if (collection instanceof SortedSet) {
            return Collections.unmodifiableSortedSet((SortedSet) collection);
        }
        if (collection instanceof Set) {
            return Collections.unmodifiableSet((Set) collection);
        }
        return collection instanceof List ? Collections.unmodifiableList((List) collection) : Collections.unmodifiableCollection(collection);
    }

    public static boolean b0(InterfaceC1208e3 interfaceC1208e3, Object obj, int i3, int i10) {
        o(i3, "oldCount");
        o(i10, "newCount");
        if (interfaceC1208e3.count(obj) != i3) {
            return false;
        }
        interfaceC1208e3.setCount(obj, i10);
        return true;
    }

    public static Set c(Set set, Object obj) {
        return set instanceof SortedSet ? new Synchronized$SynchronizedSortedSet((SortedSet) set, obj) : new Synchronized$SynchronizedSet(set, obj);
    }

    public static int c0(Iterator it) {
        long j = 0;
        while (it.hasNext()) {
            it.next();
            j++;
        }
        return com.google.common.primitives.h.h(j);
    }

    public static Collection d(Collection collection, Object obj) {
        if (collection instanceof SortedSet) {
            return new Synchronized$SynchronizedSortedSet((SortedSet) collection, obj);
        }
        if (collection instanceof Set) {
            return new Synchronized$SynchronizedSet((Set) collection, obj);
        }
        return collection instanceof List ? L((List) collection, obj) : new Synchronized$SynchronizedCollection(collection, obj);
    }

    public static int d0(int i3) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i3) * (-862048943)), 15)) * 461845907);
    }

    public static Map.Entry e(Map.Entry entry, Object obj) {
        if (entry == null) {
            return null;
        }
        return new Synchronized$SynchronizedEntry(entry, obj);
    }

    public static int e0(Object obj) {
        return d0(obj == null ? 0 : obj.hashCode());
    }

    public static J2 f(Map.Entry entry) {
        if (entry == null) {
            return null;
        }
        return new J2(entry);
    }

    public static int f0(int i3, Object obj) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i3] & 255;
        }
        return obj instanceof short[] ? ((short[]) obj)[i3] & 65535 : ((int[]) obj)[i3];
    }

    public static boolean g(Iterable iterable, Collection collection) {
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        iterable.getClass();
        return h(collection, iterable.iterator());
    }

    public static void g0(int i3, int i10, Object obj) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i3] = (byte) i10;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i3] = (short) i10;
        } else {
            ((int[]) obj)[i3] = i10;
        }
    }

    public static boolean h(Collection collection, Iterator it) {
        collection.getClass();
        it.getClass();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    public static int h0(int i3) {
        return Math.max(4, t(1.0d, i3 + 1));
    }

    public static boolean i(InterfaceC1208e3 interfaceC1208e3, Collection collection) {
        collection.getClass();
        if (!(collection instanceof InterfaceC1208e3)) {
            if (collection.isEmpty()) {
                return false;
            }
            return h(interfaceC1208e3, collection.iterator());
        }
        InterfaceC1208e3 interfaceC1208e4 = (InterfaceC1208e3) collection;
        if (interfaceC1208e4 instanceof AbstractMapBasedMultiset) {
            AbstractMapBasedMultiset abstractMapBasedMultiset = (AbstractMapBasedMultiset) interfaceC1208e4;
            if (abstractMapBasedMultiset.isEmpty()) {
                return false;
            }
            abstractMapBasedMultiset.addTo(interfaceC1208e3);
            return true;
        }
        if (interfaceC1208e4.isEmpty()) {
            return false;
        }
        for (InterfaceC1203d3 interfaceC1203d3 : interfaceC1208e4.entrySet()) {
            interfaceC1208e3.add(interfaceC1203d3.getElement(), interfaceC1203d3.getCount());
        }
        return true;
    }

    public static Object[] i0(Collection collection, Object[] objArr) {
        int size = collection.size();
        if (objArr.length < size) {
            if (objArr.length != 0) {
                objArr = Arrays.copyOf(objArr, 0);
            }
            objArr = Arrays.copyOf(objArr, size);
        }
        A(collection, objArr);
        if (objArr.length > size) {
            objArr[size] = null;
        }
        return objArr;
    }

    public static int j(List list, com.google.common.base.p pVar, Comparable comparable, SortedLists$KeyPresentBehavior sortedLists$KeyPresentBehavior, SortedLists$KeyAbsentBehavior sortedLists$KeyAbsentBehavior) {
        comparable.getClass();
        return k(list, pVar, comparable, AbstractC1253n3.natural(), sortedLists$KeyPresentBehavior, sortedLists$KeyAbsentBehavior);
    }

    public static String j0(Iterable iterable) {
        Iterator it = iterable.iterator();
        StringBuilder sb2 = new StringBuilder("[");
        boolean z10 = true;
        while (it.hasNext()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(it.next());
            z10 = false;
        }
        sb2.append(']');
        return sb2.toString();
    }

    public static int k(List list, com.google.common.base.p pVar, Object obj, AbstractC1253n3 abstractC1253n3, SortedLists$KeyPresentBehavior sortedLists$KeyPresentBehavior, SortedLists$KeyAbsentBehavior sortedLists$KeyAbsentBehavior) {
        List lists$TransformingRandomAccessList = list instanceof RandomAccess ? new Lists$TransformingRandomAccessList(list, pVar) : new Lists$TransformingSequentialList(list, pVar);
        abstractC1253n3.getClass();
        sortedLists$KeyPresentBehavior.getClass();
        sortedLists$KeyAbsentBehavior.getClass();
        if (!(lists$TransformingRandomAccessList instanceof RandomAccess)) {
            lists$TransformingRandomAccessList = new ArrayList(lists$TransformingRandomAccessList);
        }
        int size = lists$TransformingRandomAccessList.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i10 = (i3 + size) >>> 1;
            int iCompare = abstractC1253n3.compare(obj, lists$TransformingRandomAccessList.get(i10));
            if (iCompare < 0) {
                size = i10 - 1;
            } else {
                if (iCompare <= 0) {
                    return i3 + sortedLists$KeyPresentBehavior.resultIndex(abstractC1253n3, obj, lists$TransformingRandomAccessList.subList(i3, size + 1), i10 - i3);
                }
                i3 = i10 + 1;
            }
        }
        return sortedLists$KeyAbsentBehavior.resultIndex(i3);
    }

    public static String k0(Map map) {
        int size = map.size();
        o(size, MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE);
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) size) * 8, FileSizeUnit.GB));
        sb2.append('{');
        boolean z10 = true;
        for (Map.Entry entry : map.entrySet()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
            z10 = false;
        }
        sb2.append('}');
        return sb2.toString();
    }

    public static int l(int i3) {
        if (i3 < 3) {
            o(i3, "expectedSize");
            return i3 + 1;
        }
        if (i3 < 1073741824) {
            return (int) Math.ceil(((double) i3) / 0.75d);
        }
        return Integer.MAX_VALUE;
    }

    public static n4 l0(Iterator it) {
        it.getClass();
        return it instanceof n4 ? (n4) it : new H1(it, 0);
    }

    public static void m(Object[] objArr, int i3) {
        for (int i10 = 0; i10 < i3; i10++) {
            if (objArr[i10] == null) {
                throw new NullPointerException(p167n.B.b(i10, "at index "));
            }
        }
    }

    public static NavigableSet m0(NavigableSet navigableSet) {
        return ((navigableSet instanceof ImmutableCollection) || (navigableSet instanceof Sets$UnmodifiableNavigableSet)) ? navigableSet : new Sets$UnmodifiableNavigableSet(navigableSet);
    }

    public static void n(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException(androidx.media3.common.d.f(obj2, "null key in entry: null="));
        }
        if (obj2 != null) {
            return;
        }
        throw new NullPointerException("null value in entry: " + obj + "=null");
    }

    public static void n0(Map map, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    public static void o(int i3, String str) {
        if (i3 < 0) {
            throw new IllegalArgumentException(D0.c.j(i3, str, " cannot be negative but was: "));
        }
    }

    public static void o0(B b10, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(b10.asMap().size());
        for (Map.Entry entry : b10.asMap().entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeInt(((Collection) entry.getValue()).size());
            Iterator it = ((Collection) entry.getValue()).iterator();
            while (it.hasNext()) {
                objectOutputStream.writeObject(it.next());
            }
        }
    }

    public static void p(long j) {
        if (j < 0) {
            throw new IllegalArgumentException(androidx.compose.foundation.text.o.i(j, "distance cannot be negative but was: "));
        }
    }

    public static void p0(E e10, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(e10.entrySet().size());
        for (InterfaceC1203d3 interfaceC1203d3 : e10.entrySet()) {
            objectOutputStream.writeObject(interfaceC1203d3.getElement());
            objectOutputStream.writeInt(interfaceC1203d3.getCount());
        }
    }

    public static void q(int i3, String str) {
        if (i3 <= 0) {
            throw new IllegalArgumentException(D0.c.j(i3, str, " must be positive but was: "));
        }
    }

    public static void r(boolean z10) {
        com.google.common.base.y.q("no calls to next() since the last call to remove()", z10);
    }

    public static void s(Iterator it) {
        it.getClass();
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    public static int t(double d10, int i3) {
        int iMax = Math.max(i3, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax <= ((int) (d10 * ((double) iHighestOneBit)))) {
            return iHighestOneBit;
        }
        int i10 = iHighestOneBit << 1;
        return i10 > 0 ? i10 : Pow2.MAX_POW2;
    }

    public static boolean u(Iterator it, Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean v(Collection collection, Collection collection2) {
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static Object x(int i3) {
        if (i3 < 2 || i3 > 1073741824 || Integer.highestOneBit(i3) != i3) {
            throw new IllegalArgumentException(p167n.B.b(i3, "must be power of 2 between 2^1 and 2^30: "));
        }
        if (i3 <= 256) {
            return new byte[i3];
        }
        return i3 <= 65536 ? new short[i3] : new int[i3];
    }

    public static boolean y(InterfaceC1208e3 interfaceC1208e3, Object obj) {
        if (obj == interfaceC1208e3) {
            return true;
        }
        if (!(obj instanceof InterfaceC1208e3)) {
            return false;
        }
        InterfaceC1208e3 interfaceC1208e4 = (InterfaceC1208e3) obj;
        if (interfaceC1208e3.size() != interfaceC1208e4.size() || interfaceC1208e3.entrySet().size() != interfaceC1208e4.entrySet().size()) {
            return false;
        }
        for (InterfaceC1203d3 interfaceC1203d3 : interfaceC1208e4.entrySet()) {
            if (interfaceC1208e3.count(interfaceC1203d3.getElement()) != interfaceC1203d3.getCount()) {
                return false;
            }
        }
        return true;
    }

    public static boolean z(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size() && set.containsAll(set2)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public abstract Map w();
}
