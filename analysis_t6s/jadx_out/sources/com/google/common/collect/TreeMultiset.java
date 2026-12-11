package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class TreeMultiset<E> extends K implements Serializable {
    private static final long serialVersionUID = 1;
    private final transient f4 header;
    private final transient GeneralRange<E> range;
    private final transient g4 rootReference;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum Aggregate {
        SIZE { // from class: com.google.common.collect.TreeMultiset.Aggregate.1
            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public int nodeAggregate(f4 f4Var) {
                return f4Var.f21841b;
            }

            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public long treeAggregate(f4 f4Var) {
                if (f4Var == null) {
                    return 0L;
                }
                return f4Var.f21842d;
            }
        },
        DISTINCT { // from class: com.google.common.collect.TreeMultiset.Aggregate.2
            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public int nodeAggregate(f4 f4Var) {
                return 1;
            }

            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public long treeAggregate(f4 f4Var) {
                if (f4Var == null) {
                    return 0L;
                }
                return f4Var.c;
            }
        };

        public abstract int nodeAggregate(f4 f4Var);

        public abstract long treeAggregate(f4 f4Var);

        /* synthetic */ Aggregate(c4 c4Var) {
            this();
        }
    }

    public TreeMultiset(g4 g4Var, GeneralRange<E> generalRange, f4 f4Var) {
        super(generalRange.comparator());
        this.rootReference = g4Var;
        this.range = generalRange;
        this.header = f4Var;
    }

    private long aggregateAboveRange(Aggregate aggregate, f4 f4Var) {
        long jTreeAggregate;
        long jAggregateAboveRange;
        if (f4Var == null) {
            return 0L;
        }
        int iCompare = comparator().compare(this.range.getUpperEndpoint(), f4Var.f21840a);
        if (iCompare > 0) {
            return aggregateAboveRange(aggregate, f4Var.f21845g);
        }
        if (iCompare == 0) {
            int i3 = e4.f21833a[this.range.getUpperBoundType().ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    return aggregate.treeAggregate(f4Var.f21845g);
                }
                throw new AssertionError();
            }
            jTreeAggregate = aggregate.nodeAggregate(f4Var);
            jAggregateAboveRange = aggregate.treeAggregate(f4Var.f21845g);
        } else {
            jTreeAggregate = aggregate.treeAggregate(f4Var.f21845g) + ((long) aggregate.nodeAggregate(f4Var));
            jAggregateAboveRange = aggregateAboveRange(aggregate, f4Var.f21844f);
        }
        return jTreeAggregate + jAggregateAboveRange;
    }

    private long aggregateBelowRange(Aggregate aggregate, f4 f4Var) {
        long jTreeAggregate;
        long jAggregateBelowRange;
        if (f4Var == null) {
            return 0L;
        }
        int iCompare = comparator().compare(this.range.getLowerEndpoint(), f4Var.f21840a);
        if (iCompare < 0) {
            return aggregateBelowRange(aggregate, f4Var.f21844f);
        }
        if (iCompare == 0) {
            int i3 = e4.f21833a[this.range.getLowerBoundType().ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    return aggregate.treeAggregate(f4Var.f21844f);
                }
                throw new AssertionError();
            }
            jTreeAggregate = aggregate.nodeAggregate(f4Var);
            jAggregateBelowRange = aggregate.treeAggregate(f4Var.f21844f);
        } else {
            jTreeAggregate = aggregate.treeAggregate(f4Var.f21844f) + ((long) aggregate.nodeAggregate(f4Var));
            jAggregateBelowRange = aggregateBelowRange(aggregate, f4Var.f21845g);
        }
        return jTreeAggregate + jAggregateBelowRange;
    }

    private long aggregateForEntries(Aggregate aggregate) {
        f4 f4Var = (f4) this.rootReference.f21864a;
        long jTreeAggregate = aggregate.treeAggregate(f4Var);
        if (this.range.hasLowerBound()) {
            jTreeAggregate -= aggregateBelowRange(aggregate, f4Var);
        }
        return this.range.hasUpperBound() ? jTreeAggregate - aggregateAboveRange(aggregate, f4Var) : jTreeAggregate;
    }

    public static <E extends Comparable> TreeMultiset<E> create() {
        return new TreeMultiset<>(AbstractC1253n3.natural());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public f4 firstNode() {
        f4 f4VarE;
        f4 f4Var = (f4) this.rootReference.f21864a;
        if (f4Var == null) {
            return null;
        }
        if (this.range.hasLowerBound()) {
            E lowerEndpoint = this.range.getLowerEndpoint();
            f4VarE = f4Var.e(lowerEndpoint, comparator());
            if (f4VarE == null) {
                return null;
            }
            if (this.range.getLowerBoundType() == BoundType.OPEN && comparator().compare(lowerEndpoint, f4VarE.f21840a) == 0) {
                f4VarE = f4VarE.f21847i;
                Objects.requireNonNull(f4VarE);
            }
        } else {
            f4VarE = this.header.f21847i;
            Objects.requireNonNull(f4VarE);
        }
        if (f4VarE == this.header || !this.range.contains((E) f4VarE.f21840a)) {
            return null;
        }
        return f4VarE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public f4 lastNode() {
        f4 f4VarH;
        f4 f4Var = (f4) this.rootReference.f21864a;
        if (f4Var == null) {
            return null;
        }
        if (this.range.hasUpperBound()) {
            E upperEndpoint = this.range.getUpperEndpoint();
            f4VarH = f4Var.h(upperEndpoint, comparator());
            if (f4VarH == null) {
                return null;
            }
            if (this.range.getUpperBoundType() == BoundType.OPEN && comparator().compare(upperEndpoint, f4VarH.f21840a) == 0) {
                f4VarH = f4VarH.f21846h;
                Objects.requireNonNull(f4VarH);
            }
        } else {
            f4VarH = this.header.f21846h;
            Objects.requireNonNull(f4VarH);
        }
        if (f4VarH == this.header || !this.range.contains((E) f4VarH.f21840a)) {
            return null;
        }
        return f4VarH;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Object object = objectInputStream.readObject();
        Objects.requireNonNull(object);
        Comparator comparator = (Comparator) object;
        AbstractC1187a2.B(K.class, "comparator").a(this, comparator);
        AbstractC1187a2.B(TreeMultiset.class, "range").a(this, GeneralRange.all(comparator));
        AbstractC1187a2.B(TreeMultiset.class, "rootReference").a(this, new g4());
        f4 f4Var = new f4();
        AbstractC1187a2.B(TreeMultiset.class, "header").a(this, f4Var);
        successor(f4Var, f4Var);
        AbstractC1187a2.U(this, objectInputStream, objectInputStream.readInt());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void successor(f4 f4Var, f4 f4Var2) {
        f4Var.f21847i = f4Var2;
        f4Var2.f21846h = f4Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC1203d3 wrapEntry(f4 f4Var) {
        return new c4(this, f4Var);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(elementSet().comparator());
        AbstractC1187a2.p0(this, objectOutputStream);
    }

    @Override // com.google.common.collect.E, com.google.common.collect.InterfaceC1208e3
    public int add(E e10, int i3) {
        AbstractC1187a2.o(i3, "occurrences");
        if (i3 == 0) {
            return count(e10);
        }
        com.google.common.base.y.f(this.range.contains(e10));
        f4 f4Var = (f4) this.rootReference.f21864a;
        if (f4Var != null) {
            int[] iArr = new int[1];
            this.rootReference.a(f4Var, f4Var.a(comparator(), e10, i3, iArr));
            return iArr[0];
        }
        comparator().compare(e10, e10);
        f4 f4Var2 = new f4(e10, i3);
        f4 f4Var3 = this.header;
        successor(f4Var3, f4Var2, f4Var3);
        this.rootReference.a(f4Var, f4Var2);
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        if (this.range.hasLowerBound() || this.range.hasUpperBound()) {
            AbstractC1187a2.s(entryIterator());
            return;
        }
        f4 f4Var = this.header.f21847i;
        Objects.requireNonNull(f4Var);
        while (true) {
            f4 f4Var2 = this.header;
            if (f4Var == f4Var2) {
                successor(f4Var2, f4Var2);
                this.rootReference.f21864a = null;
                return;
            }
            f4 f4Var3 = f4Var.f21847i;
            Objects.requireNonNull(f4Var3);
            f4Var.f21841b = 0;
            f4Var.f21844f = null;
            f4Var.f21845g = null;
            f4Var.f21846h = null;
            f4Var.f21847i = null;
            f4Var = f4Var3;
        }
    }

    @Override // com.google.common.collect.C3, com.google.common.collect.A3
    public Comparator comparator() {
        return this.comparator;
    }

    @Override // com.google.common.collect.E, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    public int count(Object obj) {
        try {
            f4 f4Var = (f4) this.rootReference.f21864a;
            if (this.range.contains(obj) && f4Var != null) {
                return f4Var.f(obj, comparator());
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // com.google.common.collect.K
    public Iterator<InterfaceC1203d3> descendingEntryIterator() {
        return new d4(this, 1);
    }

    @Override // com.google.common.collect.K, com.google.common.collect.C3
    public /* bridge */ /* synthetic */ C3 descendingMultiset() {
        return super.descendingMultiset();
    }

    @Override // com.google.common.collect.E
    public int distinctElements() {
        return com.google.common.primitives.h.h(aggregateForEntries(Aggregate.DISTINCT));
    }

    @Override // com.google.common.collect.E
    public Iterator<E> elementIterator() {
        return new L(entryIterator(), 3);
    }

    @Override // com.google.common.collect.K, com.google.common.collect.E, com.google.common.collect.InterfaceC1208e3
    public /* bridge */ /* synthetic */ NavigableSet elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.E
    public Iterator<InterfaceC1203d3> entryIterator() {
        return new d4(this, 0);
    }

    @Override // com.google.common.collect.E, com.google.common.collect.InterfaceC1208e3
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.C3
    public InterfaceC1203d3 firstEntry() {
        Iterator<InterfaceC1203d3> itEntryIterator = entryIterator();
        if (itEntryIterator.hasNext()) {
            return itEntryIterator.next();
        }
        return null;
    }

    @Override // com.google.common.collect.C3
    public C3 headMultiset(E e10, BoundType boundType) {
        return new TreeMultiset(this.rootReference, this.range.intersect(GeneralRange.upTo(comparator(), e10, boundType)), this.header);
    }

    @Override // com.google.common.collect.E, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return AbstractC1187a2.J(this);
    }

    @Override // com.google.common.collect.C3
    public InterfaceC1203d3 lastEntry() {
        Iterator<InterfaceC1203d3> itDescendingEntryIterator = descendingEntryIterator();
        if (itDescendingEntryIterator.hasNext()) {
            return itDescendingEntryIterator.next();
        }
        return null;
    }

    @Override // com.google.common.collect.C3
    public InterfaceC1203d3 pollFirstEntry() {
        Iterator<InterfaceC1203d3> itEntryIterator = entryIterator();
        if (!itEntryIterator.hasNext()) {
            return null;
        }
        InterfaceC1203d3 next = itEntryIterator.next();
        Multisets$ImmutableEntry multisets$ImmutableEntry = new Multisets$ImmutableEntry(next.getElement(), next.getCount());
        itEntryIterator.remove();
        return multisets$ImmutableEntry;
    }

    @Override // com.google.common.collect.C3
    public InterfaceC1203d3 pollLastEntry() {
        Iterator<InterfaceC1203d3> itDescendingEntryIterator = descendingEntryIterator();
        if (!itDescendingEntryIterator.hasNext()) {
            return null;
        }
        InterfaceC1203d3 next = itDescendingEntryIterator.next();
        Multisets$ImmutableEntry multisets$ImmutableEntry = new Multisets$ImmutableEntry(next.getElement(), next.getCount());
        itDescendingEntryIterator.remove();
        return multisets$ImmutableEntry;
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    public int remove(Object obj, int i3) {
        AbstractC1187a2.o(i3, "occurrences");
        if (i3 == 0) {
            return count(obj);
        }
        f4 f4Var = (f4) this.rootReference.f21864a;
        int[] iArr = new int[1];
        try {
            if (this.range.contains(obj) && f4Var != null) {
                this.rootReference.a(f4Var, f4Var.l(comparator(), obj, i3, iArr));
                return iArr[0];
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // com.google.common.collect.E, com.google.common.collect.InterfaceC1208e3
    public int setCount(E e10, int i3) {
        AbstractC1187a2.o(i3, "count");
        if (!this.range.contains(e10)) {
            com.google.common.base.y.f(i3 == 0);
            return 0;
        }
        f4 f4Var = (f4) this.rootReference.f21864a;
        if (f4Var == null) {
            if (i3 > 0) {
                add(e10, i3);
            }
            return 0;
        }
        int[] iArr = new int[1];
        this.rootReference.a(f4Var, f4Var.r(comparator(), e10, i3, iArr));
        return iArr[0];
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return com.google.common.primitives.h.h(aggregateForEntries(Aggregate.SIZE));
    }

    @Override // com.google.common.collect.C3
    public C3 subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        boundType.getClass();
        boundType2.getClass();
        return tailMultiset(obj, boundType).headMultiset(obj2, boundType2);
    }

    @Override // com.google.common.collect.C3
    public C3 tailMultiset(E e10, BoundType boundType) {
        return new TreeMultiset(this.rootReference, this.range.intersect(GeneralRange.downTo(comparator(), e10, boundType)), this.header);
    }

    public static <E> TreeMultiset<E> create(Comparator<? super E> comparator) {
        return comparator == null ? new TreeMultiset<>(AbstractC1253n3.natural()) : new TreeMultiset<>(comparator);
    }

    public static int distinctElements(f4 f4Var) {
        if (f4Var == null) {
            return 0;
        }
        return f4Var.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void successor(f4 f4Var, f4 f4Var2, f4 f4Var3) {
        successor(f4Var, f4Var2);
        successor(f4Var2, f4Var3);
    }

    public static <E extends Comparable> TreeMultiset<E> create(Iterable<? extends E> iterable) {
        TreeMultiset<E> treeMultisetCreate = create();
        AbstractC1187a2.g(iterable, treeMultisetCreate);
        return treeMultisetCreate;
    }

    public TreeMultiset(Comparator<? super E> comparator) {
        super(comparator);
        this.range = GeneralRange.all(comparator);
        f4 f4Var = new f4();
        this.header = f4Var;
        successor(f4Var, f4Var);
        this.rootReference = new g4();
    }

    @Override // com.google.common.collect.E, com.google.common.collect.InterfaceC1208e3
    public boolean setCount(E e10, int i3, int i10) {
        AbstractC1187a2.o(i10, "newCount");
        AbstractC1187a2.o(i3, "oldCount");
        com.google.common.base.y.f(this.range.contains(e10));
        f4 f4Var = (f4) this.rootReference.f21864a;
        if (f4Var != null) {
            int[] iArr = new int[1];
            this.rootReference.a(f4Var, f4Var.q(comparator(), e10, i3, i10, iArr));
            return iArr[0] == i3;
        }
        if (i3 == 0) {
            if (i10 > 0) {
                add(e10, i10);
                return true;
            }
        }
    }
}
