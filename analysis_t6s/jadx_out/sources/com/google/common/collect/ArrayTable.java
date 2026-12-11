package com.google.common.collect;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class ArrayTable<R, C, V> extends M implements Serializable {
    private static final long serialVersionUID = 0;
    private final V[][] array;
    private final ImmutableMap<C, Integer> columnKeyToIndex;
    private final ImmutableList<C> columnList;
    private transient U columnMap;
    private final ImmutableMap<R, Integer> rowKeyToIndex;
    private final ImmutableList<R> rowList;
    private transient V rowMap;

    private ArrayTable(ArrayTable<R, C, V> arrayTable) {
        ImmutableList<R> immutableList = arrayTable.rowList;
        this.rowList = immutableList;
        ImmutableList<C> immutableList2 = arrayTable.columnList;
        this.columnList = immutableList2;
        this.rowKeyToIndex = arrayTable.rowKeyToIndex;
        this.columnKeyToIndex = arrayTable.columnKeyToIndex;
        V[][] vArr = (V[][]) ((Object[][]) Array.newInstance((Class<?>) Object.class, immutableList.size(), immutableList2.size()));
        this.array = vArr;
        for (int i3 = 0; i3 < this.rowList.size(); i3++) {
            V[] vArr2 = arrayTable.array[i3];
            System.arraycopy(vArr2, 0, vArr[i3], 0, vArr2.length);
        }
    }

    public static <R, C, V> ArrayTable<R, C, V> create(Iterable<? extends R> iterable, Iterable<? extends C> iterable2) {
        return new ArrayTable<>(iterable, iterable2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public S3 getCell(int i3) {
        return new O(this, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V getValue(int i3) {
        return at(i3 / this.columnList.size(), i3 % this.columnList.size());
    }

    public V at(int i3, int i10) {
        com.google.common.base.y.k(i3, this.rowList.size());
        com.google.common.base.y.k(i10, this.columnList.size());
        return this.array[i3][i10];
    }

    @Override // com.google.common.collect.M
    public Iterator<S3> cellIterator() {
        return new N(this, size(), 0);
    }

    @Override // com.google.common.collect.M, com.google.common.collect.T3
    public Set<S3> cellSet() {
        return super.cellSet();
    }

    @Override // com.google.common.collect.T3
    @Deprecated
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.T3
    public Map<R, V> column(C c) {
        c.getClass();
        Integer num = this.columnKeyToIndex.get(c);
        return num == null ? Collections.EMPTY_MAP : new T(this, num.intValue(), 0);
    }

    public ImmutableList<C> columnKeyList() {
        return this.columnList;
    }

    @Override // com.google.common.collect.T3
    public Map<C, Map<R, V>> columnMap() {
        U u3 = this.columnMap;
        if (u3 != null) {
            return u3;
        }
        U u5 = new U(this);
        this.columnMap = u5;
        return u5;
    }

    @Override // com.google.common.collect.T3
    public boolean contains(Object obj, Object obj2) {
        return containsRow(obj) && containsColumn(obj2);
    }

    @Override // com.google.common.collect.T3
    public boolean containsColumn(Object obj) {
        return this.columnKeyToIndex.containsKey(obj);
    }

    @Override // com.google.common.collect.T3
    public boolean containsRow(Object obj) {
        return this.rowKeyToIndex.containsKey(obj);
    }

    @Override // com.google.common.collect.T3
    public boolean containsValue(Object obj) {
        for (V[] vArr : this.array) {
            for (V v3 : vArr) {
                if (com.google.common.base.y.u(obj, v3)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.common.collect.M, com.google.common.collect.T3
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public V erase(Object obj, Object obj2) {
        Integer num = this.rowKeyToIndex.get(obj);
        Integer num2 = this.columnKeyToIndex.get(obj2);
        if (num == null || num2 == null) {
            return null;
        }
        return set(num.intValue(), num2.intValue(), null);
    }

    public void eraseAll() {
        for (V[] vArr : this.array) {
            Arrays.fill(vArr, (Object) null);
        }
    }

    @Override // com.google.common.collect.T3
    public V get(Object obj, Object obj2) {
        Integer num = this.rowKeyToIndex.get(obj);
        Integer num2 = this.columnKeyToIndex.get(obj2);
        if (num == null || num2 == null) {
            return null;
        }
        return at(num.intValue(), num2.intValue());
    }

    @Override // com.google.common.collect.M, com.google.common.collect.T3
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.T3
    public boolean isEmpty() {
        return this.rowList.isEmpty() || this.columnList.isEmpty();
    }

    @Override // com.google.common.collect.T3
    public V put(R r3, C c, V v3) {
        r3.getClass();
        c.getClass();
        Integer num = this.rowKeyToIndex.get(r3);
        com.google.common.base.y.j(num != null, "Row %s not in %s", r3, this.rowList);
        Integer num2 = this.columnKeyToIndex.get(c);
        com.google.common.base.y.j(num2 != null, "Column %s not in %s", c, this.columnList);
        return set(num.intValue(), num2.intValue(), v3);
    }

    @Override // com.google.common.collect.M, com.google.common.collect.T3
    public void putAll(T3 t3) {
        super.putAll(t3);
    }

    @Override // com.google.common.collect.T3
    @Deprecated
    public V remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.T3
    public Map<C, V> row(R r3) {
        r3.getClass();
        Integer num = this.rowKeyToIndex.get(r3);
        return num == null ? Collections.EMPTY_MAP : new T(this, num.intValue(), 1);
    }

    public ImmutableList<R> rowKeyList() {
        return this.rowList;
    }

    @Override // com.google.common.collect.T3
    public Map<R, Map<C, V>> rowMap() {
        V v3 = this.rowMap;
        if (v3 != null) {
            return v3;
        }
        V v8 = new V(this);
        this.rowMap = v8;
        return v8;
    }

    public V set(int i3, int i10, V v3) {
        com.google.common.base.y.k(i3, this.rowList.size());
        com.google.common.base.y.k(i10, this.columnList.size());
        V[] vArr = this.array[i3];
        V v8 = vArr[i10];
        vArr[i10] = v3;
        return v8;
    }

    @Override // com.google.common.collect.T3
    public int size() {
        return this.columnList.size() * this.rowList.size();
    }

    public V[][] toArray(Class<V> cls) {
        V[][] vArr = (V[][]) ((Object[][]) Array.newInstance((Class<?>) cls, this.rowList.size(), this.columnList.size()));
        for (int i3 = 0; i3 < this.rowList.size(); i3++) {
            V[] vArr2 = this.array[i3];
            System.arraycopy(vArr2, 0, vArr[i3], 0, vArr2.length);
        }
        return vArr;
    }

    @Override // com.google.common.collect.M
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.M, com.google.common.collect.T3
    public Collection<V> values() {
        return super.values();
    }

    @Override // com.google.common.collect.M
    public Iterator<V> valuesIterator() {
        return new N(this, size(), 1);
    }

    public static <R, C, V> ArrayTable<R, C, V> create(T3 t3) {
        return t3 instanceof ArrayTable ? new ArrayTable<>((ArrayTable) t3) : new ArrayTable<>(t3);
    }

    @Override // com.google.common.collect.T3
    public ImmutableSet<C> columnKeySet() {
        return this.columnKeyToIndex.keySet();
    }

    @Override // com.google.common.collect.T3
    public ImmutableSet<R> rowKeySet() {
        return this.rowKeyToIndex.keySet();
    }

    private ArrayTable(Iterable<? extends R> iterable, Iterable<? extends C> iterable2) {
        ImmutableList<R> immutableListCopyOf = ImmutableList.copyOf(iterable);
        this.rowList = immutableListCopyOf;
        ImmutableList<C> immutableListCopyOf2 = ImmutableList.copyOf(iterable2);
        this.columnList = immutableListCopyOf2;
        com.google.common.base.y.f(immutableListCopyOf.isEmpty() == immutableListCopyOf2.isEmpty());
        this.rowKeyToIndex = AbstractC1187a2.H(immutableListCopyOf);
        this.columnKeyToIndex = AbstractC1187a2.H(immutableListCopyOf2);
        this.array = (V[][]) ((Object[][]) Array.newInstance((Class<?>) Object.class, immutableListCopyOf.size(), immutableListCopyOf2.size()));
        eraseAll();
    }

    private ArrayTable(T3 t3) {
        this(t3.rowKeySet(), t3.columnKeySet());
        putAll(t3);
    }
}
