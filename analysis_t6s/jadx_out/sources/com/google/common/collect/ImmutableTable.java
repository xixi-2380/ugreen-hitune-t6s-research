package com.google.common.collect;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ImmutableTable<R, C, V> extends M implements Serializable {
    private static final long serialVersionUID = 912559;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        private final int[] cellColumnIndices;
        private final int[] cellRowIndices;
        private final Object[] cellValues;
        private final Object[] columnKeys;
        private final Object[] rowKeys;

        private SerializedForm(Object[] objArr, Object[] objArr2, Object[] objArr3, int[] iArr, int[] iArr2) {
            this.rowKeys = objArr;
            this.columnKeys = objArr2;
            this.cellValues = objArr3;
            this.cellRowIndices = iArr;
            this.cellColumnIndices = iArr2;
        }

        public static SerializedForm create(ImmutableTable<?, ?, ?> immutableTable, int[] iArr, int[] iArr2) {
            return new SerializedForm(immutableTable.rowKeySet().toArray(), immutableTable.columnKeySet().toArray(), immutableTable.values().toArray(), iArr, iArr2);
        }

        public Object readResolve() {
            Object[] objArr = this.cellValues;
            if (objArr.length == 0) {
                return ImmutableTable.of();
            }
            int i3 = 0;
            if (objArr.length == 1) {
                return ImmutableTable.of(this.rowKeys[0], this.columnKeys[0], objArr[0]);
            }
            int length = objArr.length;
            AbstractC1187a2.o(length, "initialCapacity");
            Object[] objArrCopyOf = new Object[length];
            int i10 = 0;
            while (true) {
                Object[] objArr2 = this.cellValues;
                if (i3 >= objArr2.length) {
                    return RegularImmutableTable.forOrderedComponents(ImmutableList.asImmutableList(objArrCopyOf, i10), ImmutableSet.copyOf(this.rowKeys), ImmutableSet.copyOf(this.columnKeys));
                }
                S3 s3CellOf = ImmutableTable.cellOf(this.rowKeys[this.cellRowIndices[i3]], this.columnKeys[this.cellColumnIndices[i3]], objArr2[i3]);
                s3CellOf.getClass();
                int i11 = i10 + 1;
                int iC = Z0.c(objArrCopyOf.length, i11);
                if (iC > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iC);
                }
                objArrCopyOf[i10] = s3CellOf;
                i3++;
                i10 = i11;
            }
        }
    }

    public static <R, C, V> D1 builder() {
        return new D1();
    }

    public static <R, C, V> S3 cellOf(R r3, C c, V v3) {
        com.google.common.base.y.l(r3, "rowKey");
        com.google.common.base.y.l(c, "columnKey");
        com.google.common.base.y.l(v3, TmpConstant.PROPERTY_VALUE);
        return new Tables$ImmutableCell(r3, c, v3);
    }

    public static <R, C, V> ImmutableTable<R, C, V> copyOf(T3 t3) {
        return t3 instanceof ImmutableTable ? (ImmutableTable) t3 : copyOf(t3.cellSet());
    }

    public static <R, C, V> ImmutableTable<R, C, V> of() {
        return (ImmutableTable<R, C, V>) SparseImmutableTable.EMPTY;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <T, R, C, V> Collector<T, ?, ImmutableTable<R, C, V>> toImmutableTable(final Function<? super T, ? extends R> function, final Function<? super T, ? extends C> function2, final Function<? super T, ? extends V> function3) {
        com.google.common.base.y.l(function, "rowFunction");
        com.google.common.base.y.l(function2, "columnFunction");
        com.google.common.base.y.l(function3, "valueFunction");
        return Collector.of(new C1210f0(12), new BiConsumer() { // from class: com.google.common.collect.W3
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((D1) obj).f21654a.add(ImmutableTable.cellOf(function.apply(obj2), function2.apply(obj2), function3.apply(obj2)));
            }
        }, new Z(13), new C1185a0(16), new Collector.Characteristics[0]);
    }

    @Override // com.google.common.collect.T3
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.T3
    public abstract ImmutableMap<C, Map<R, V>> columnMap();

    @Override // com.google.common.collect.T3
    public boolean contains(Object obj, Object obj2) {
        return get(obj, obj2) != null;
    }

    @Override // com.google.common.collect.T3
    public boolean containsColumn(Object obj) {
        return AbstractC1187a2.Z(obj, columnMap());
    }

    @Override // com.google.common.collect.T3
    public boolean containsRow(Object obj) {
        return AbstractC1187a2.Z(obj, rowMap());
    }

    @Override // com.google.common.collect.T3
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // com.google.common.collect.M
    public abstract ImmutableSet<S3> createCellSet();

    @Override // com.google.common.collect.M
    public abstract ImmutableCollection<V> createValues();

    @Override // com.google.common.collect.M, com.google.common.collect.T3
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.T3
    public Object get(Object obj, Object obj2) {
        Map map = (Map) AbstractC1187a2.a0(obj, rowMap());
        if (map == null) {
            return null;
        }
        try {
            return map.get(obj2);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    @Override // com.google.common.collect.M, com.google.common.collect.T3
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.T3
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // com.google.common.collect.T3
    @Deprecated
    public final V put(R r3, C c, V v3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.M, com.google.common.collect.T3
    @Deprecated
    public final void putAll(T3 t3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.T3
    @Deprecated
    public final V remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.T3
    public abstract ImmutableMap<R, Map<C, V>> rowMap();

    @Override // com.google.common.collect.T3
    public abstract /* synthetic */ int size();

    @Override // com.google.common.collect.M
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.M
    public final Iterator<V> valuesIterator() {
        throw new AssertionError("should never be called");
    }

    public abstract Object writeReplace();

    public static <R, C, V> ImmutableTable<R, C, V> of(R r3, C c, V v3) {
        return new SingletonImmutableTable(r3, c, v3);
    }

    @Override // com.google.common.collect.M
    public final n4 cellIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.M, com.google.common.collect.T3
    public ImmutableSet<S3> cellSet() {
        return (ImmutableSet) super.cellSet();
    }

    @Override // com.google.common.collect.T3
    public ImmutableMap<R, V> column(C c) {
        com.google.common.base.y.l(c, "columnKey");
        return (ImmutableMap) com.google.common.base.y.w((ImmutableMap) columnMap().get(c), ImmutableMap.of());
    }

    @Override // com.google.common.collect.T3
    public ImmutableSet<C> columnKeySet() {
        return columnMap().keySet();
    }

    @Override // com.google.common.collect.T3
    public ImmutableMap<C, V> row(R r3) {
        com.google.common.base.y.l(r3, "rowKey");
        return (ImmutableMap) com.google.common.base.y.w((ImmutableMap) rowMap().get(r3), ImmutableMap.of());
    }

    @Override // com.google.common.collect.T3
    public ImmutableSet<R> rowKeySet() {
        return rowMap().keySet();
    }

    @Override // com.google.common.collect.M, com.google.common.collect.T3
    public ImmutableCollection<V> values() {
        return (ImmutableCollection) super.values();
    }

    public static <R, C, V> ImmutableTable<R, C, V> copyOf(Iterable<? extends S3> iterable) {
        D1 d1Builder = builder();
        for (S3 s10 : iterable) {
            d1Builder.getClass();
            ArrayList arrayList = d1Builder.f21654a;
            if (s10 instanceof Tables$ImmutableCell) {
                com.google.common.base.y.l(s10.getRowKey(), "row");
                com.google.common.base.y.l(s10.getColumnKey(), "column");
                com.google.common.base.y.l(s10.getValue(), TmpConstant.PROPERTY_VALUE);
                arrayList.add(s10);
            } else {
                arrayList.add(cellOf(s10.getRowKey(), s10.getColumnKey(), s10.getValue()));
            }
        }
        return d1Builder.a();
    }

    public static <T, R, C, V> Collector<T, ?, ImmutableTable<R, C, V>> toImmutableTable(final Function<? super T, ? extends R> function, final Function<? super T, ? extends C> function2, final Function<? super T, ? extends V> function3, final BinaryOperator<V> binaryOperator) {
        com.google.common.base.y.l(function, "rowFunction");
        com.google.common.base.y.l(function2, "columnFunction");
        com.google.common.base.y.l(function3, "valueFunction");
        com.google.common.base.y.l(binaryOperator, "mergeFunction");
        return Collector.of(new C1210f0(11), new BiConsumer() { // from class: com.google.common.collect.U3
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((X3) obj).a(function.apply(obj2), function2.apply(obj2), function3.apply(obj2), binaryOperator);
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.V3
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                X3 x8 = (X3) obj;
                x8.getClass();
                for (Y3 y6 : ((X3) obj2).f21779a) {
                    x8.a(y6.f21785a, y6.f21786b, y6.c, binaryOperator);
                }
                return x8;
            }
        }, new C1185a0(15), new Collector.Characteristics[0]);
    }
}
