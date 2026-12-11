package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ImmutableMultiset<E> extends ImmutableMultisetGwtSerializationDependencies<E> implements InterfaceC1208e3 {
    private static final long serialVersionUID = 912559;
    private transient ImmutableList<E> asList;
    private transient ImmutableSet<InterfaceC1203d3> entrySet;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final class EntrySet extends IndexedImmutableSet<InterfaceC1203d3> {
        private static final long serialVersionUID = 0;

        private EntrySet() {
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use EntrySetSerializedForm");
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof InterfaceC1203d3) {
                InterfaceC1203d3 interfaceC1203d3 = (InterfaceC1203d3) obj;
                if (interfaceC1203d3.getCount() > 0 && ImmutableMultiset.this.count(interfaceC1203d3.getElement()) == interfaceC1203d3.getCount()) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return ImmutableMultiset.this.hashCode();
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return ImmutableMultiset.this.isPartialView();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return ImmutableMultiset.this.elementSet().size();
        }

        @Override // com.google.common.collect.IndexedImmutableSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return new EntrySetSerializedForm(ImmutableMultiset.this);
        }

        public /* synthetic */ EntrySet(ImmutableMultiset immutableMultiset, C1261p1 c1261p1) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.common.collect.IndexedImmutableSet
        public InterfaceC1203d3 get(int i3) {
            return ImmutableMultiset.this.getEntry(i3);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class EntrySetSerializedForm<E> implements Serializable {
        final ImmutableMultiset<E> multiset;

        public EntrySetSerializedForm(ImmutableMultiset<E> immutableMultiset) {
            this.multiset = immutableMultiset;
        }

        public Object readResolve() {
            return this.multiset.entrySet();
        }
    }

    public static <E> C1266q1 builder() {
        return new C1266q1(4);
    }

    private static <E> ImmutableMultiset<E> copyFromElements(E... eArr) {
        C1266q1 c1266q1 = new C1266q1(4);
        c1266q1.e(eArr);
        return c1266q1.b();
    }

    public static <E> ImmutableMultiset<E> copyFromEntries(Collection<? extends InterfaceC1203d3> collection) {
        C1233j3 c1233j3 = new C1233j3(collection.size(), 0);
        for (InterfaceC1203d3 interfaceC1203d3 : collection) {
            Object element = interfaceC1203d3.getElement();
            int count = interfaceC1203d3.getCount();
            if (count != 0) {
                element.getClass();
                c1233j3.l(c1233j3.d(element) + count, element);
            }
        }
        return c1233j3.c == 0 ? of() : new RegularImmutableMultiset(c1233j3);
    }

    public static <E> ImmutableMultiset<E> copyOf(E[] eArr) {
        return copyFromElements(eArr);
    }

    private ImmutableSet<InterfaceC1203d3> createEntrySet() {
        return isEmpty() ? ImmutableSet.of() : new EntrySet(this, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$toImmutableMultiset$0(Object obj) {
        return 1;
    }

    public static <E> ImmutableMultiset<E> of() {
        return RegularImmutableMultiset.EMPTY;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E> Collector<E, ?, ImmutableMultiset<E>> toImmutableMultiset() {
        return AbstractC1230j0.a(Function.identity(), new C1256o1(0));
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    @Deprecated
    public final int add(E e10, int i3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public ImmutableList<E> asList() {
        ImmutableList<E> immutableList = this.asList;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList<E> immutableListAsList = super.asList();
        this.asList = immutableListAsList;
        return immutableListAsList;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return count(obj) > 0;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int copyIntoArray(Object[] objArr, int i3) {
        n4 it = entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC1203d3 interfaceC1203d3 = (InterfaceC1203d3) it.next();
            Arrays.fill(objArr, i3, interfaceC1203d3.getCount() + i3, interfaceC1203d3.getElement());
            i3 += interfaceC1203d3.getCount();
        }
        return i3;
    }

    public abstract /* synthetic */ int count(Object obj);

    @Override // com.google.common.collect.InterfaceC1208e3
    public abstract ImmutableSet<E> elementSet();

    @Override // java.util.Collection, com.google.common.collect.InterfaceC1208e3
    public boolean equals(Object obj) {
        return AbstractC1187a2.y(this, obj);
    }

    public abstract InterfaceC1203d3 getEntry(int i3);

    @Override // java.util.Collection, com.google.common.collect.InterfaceC1208e3
    public int hashCode() {
        return AbstractC1187a2.G(entrySet());
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    @Deprecated
    public final int remove(Object obj, int i3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    @Deprecated
    public final int setCount(E e10, int i3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public abstract Object writeReplace();

    public static <E> ImmutableMultiset<E> copyOf(Iterable<? extends E> iterable) {
        if (iterable instanceof ImmutableMultiset) {
            ImmutableMultiset<E> immutableMultiset = (ImmutableMultiset) iterable;
            if (!immutableMultiset.isPartialView()) {
                return immutableMultiset;
            }
        }
        boolean z10 = iterable instanceof InterfaceC1208e3;
        C1266q1 c1266q1 = new C1266q1(z10 ? ((InterfaceC1208e3) iterable).elementSet().size() : 11);
        Objects.requireNonNull(c1266q1.f21947a);
        if (z10) {
            InterfaceC1208e3 interfaceC1208e3 = (InterfaceC1208e3) iterable;
            C1233j3 c1233j3 = interfaceC1208e3 instanceof RegularImmutableMultiset ? ((RegularImmutableMultiset) interfaceC1208e3).contents : interfaceC1208e3 instanceof AbstractMapBasedMultiset ? ((AbstractMapBasedMultiset) interfaceC1208e3).backingMap : null;
            if (c1233j3 != null) {
                C1233j3 c1233j4 = c1266q1.f21947a;
                c1233j4.b(Math.max(c1233j4.c, c1233j3.c));
                for (int iC = c1233j3.c(); iC >= 0; iC = c1233j3.j(iC)) {
                    com.google.common.base.y.k(iC, c1233j3.c);
                    c1266q1.f(c1233j3.e(iC), c1233j3.f21890a[iC]);
                }
            } else {
                Set setEntrySet = interfaceC1208e3.entrySet();
                C1233j3 c1233j5 = c1266q1.f21947a;
                c1233j5.b(Math.max(c1233j5.c, setEntrySet.size()));
                for (InterfaceC1203d3 interfaceC1203d3 : interfaceC1208e3.entrySet()) {
                    c1266q1.f(interfaceC1203d3.getCount(), interfaceC1203d3.getElement());
                }
            }
        } else {
            Iterator<? extends E> it = iterable.iterator();
            while (it.hasNext()) {
                c1266q1.a(it.next());
            }
        }
        return c1266q1.b();
    }

    public static <E> ImmutableMultiset<E> of(E e10) {
        return copyFromElements(e10);
    }

    public static <T, E> Collector<T, ?, ImmutableMultiset<E>> toImmutableMultiset(Function<? super T, ? extends E> function, ToIntFunction<? super T> toIntFunction) {
        return AbstractC1230j0.a(function, toIntFunction);
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    public ImmutableSet<InterfaceC1203d3> entrySet() {
        ImmutableSet<InterfaceC1203d3> immutableSet = this.entrySet;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet<InterfaceC1203d3> immutableSetCreateEntrySet = createEntrySet();
        this.entrySet = immutableSetCreateEntrySet;
        return immutableSetCreateEntrySet;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public n4 iterator() {
        return new C1261p1(entrySet().iterator());
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    @Deprecated
    public final boolean setCount(E e10, int i3, int i10) {
        throw new UnsupportedOperationException();
    }

    public static <E> ImmutableMultiset<E> of(E e10, E e11) {
        return copyFromElements(e10, e11);
    }

    public static <E> ImmutableMultiset<E> of(E e10, E e11, E e12) {
        return copyFromElements(e10, e11, e12);
    }

    public static <E> ImmutableMultiset<E> of(E e10, E e11, E e12, E e13) {
        return copyFromElements(e10, e11, e12, e13);
    }

    public static <E> ImmutableMultiset<E> of(E e10, E e11, E e12, E e13, E e14) {
        return copyFromElements(e10, e11, e12, e13, e14);
    }

    public static <E> ImmutableMultiset<E> of(E e10, E e11, E e12, E e13, E e14, E e15, E... eArr) {
        C1266q1 c1266q1 = new C1266q1(4);
        c1266q1.f(1, e10);
        c1266q1.f(1, e11);
        return c1266q1.a(e12).a(e13).a(e14).a(e15).e(eArr).b();
    }

    public static <E> ImmutableMultiset<E> copyOf(Iterator<? extends E> it) {
        C1266q1 c1266q1 = new C1266q1(4);
        while (it.hasNext()) {
            c1266q1.a(it.next());
        }
        return c1266q1.b();
    }
}
