package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class K3 extends AbstractC1312z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StandardTable f21693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21694b;
    public final /* synthetic */ Object c;

    public K3(StandardTable standardTable, byte b10) {
        this.f21693a = standardTable;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f21693a.backingMap.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Map mapColumn;
        boolean zContains;
        switch (this.f21694b) {
            case 0:
                return ((StandardTable) this.c).containsColumn(obj);
            case 1:
                StandardTable standardTable = ((M3) this.c).f21702d;
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (standardTable.containsColumn(entry.getKey())) {
                        Object key = entry.getKey();
                        if (standardTable.containsColumn(key)) {
                            Objects.requireNonNull(key);
                            mapColumn = standardTable.column(key);
                        } else {
                            mapColumn = null;
                        }
                        Objects.requireNonNull(mapColumn);
                        return mapColumn.equals(entry.getValue());
                    }
                }
                return false;
            default:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry2 = (Map.Entry) obj;
                if (entry2.getKey() == null || !(entry2.getValue() instanceof Map)) {
                    return false;
                }
                Set setEntrySet = ((StandardTable) ((O3) this.c).f21716e).backingMap.entrySet();
                setEntrySet.getClass();
                try {
                    zContains = setEntrySet.contains(entry2);
                    break;
                } catch (ClassCastException | NullPointerException unused) {
                    zContains = false;
                }
                return zContains;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f21693a.backingMap.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f21694b) {
            case 0:
                return ((StandardTable) this.c).createColumnKeyIterator();
            case 1:
                Set setColumnKeySet = ((M3) this.c).f21702d.columnKeySet();
                return new I2(setColumnKeySet.iterator(), new L3(this, 0), 0);
            default:
                Set setKeySet = ((StandardTable) ((O3) this.c).f21716e).backingMap.keySet();
                return new I2(setKeySet.iterator(), new L3(this, 1), 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f21694b) {
            case 0:
                boolean z10 = false;
                if (obj != null) {
                    Iterator it = ((StandardTable) this.c).backingMap.values().iterator();
                    while (it.hasNext()) {
                        Map map = (Map) it.next();
                        if (map.keySet().remove(obj)) {
                            if (map.isEmpty()) {
                                it.remove();
                            }
                            z10 = true;
                        }
                    }
                }
                return z10;
            case 1:
                if (!contains(obj) || !(obj instanceof Map.Entry)) {
                    return false;
                }
                ((M3) this.c).f21702d.removeColumn(((Map.Entry) obj).getKey());
                return true;
            default:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return entry.getKey() != null && (entry.getValue() instanceof Map) && ((StandardTable) ((O3) this.c).f21716e).backingMap.entrySet().remove(entry);
        }
    }

    @Override // com.google.common.collect.AbstractC1312z3, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        switch (this.f21694b) {
            case 0:
                collection.getClass();
                Iterator it = ((StandardTable) this.c).backingMap.values().iterator();
                boolean z10 = false;
                while (it.hasNext()) {
                    Map map = (Map) it.next();
                    if (AbstractC1187a2.W(collection, map.keySet().iterator())) {
                        if (map.isEmpty()) {
                            it.remove();
                        }
                        z10 = true;
                    }
                }
                return z10;
            case 1:
                collection.getClass();
                return AbstractC1187a2.Y(this, collection.iterator());
            default:
                return super.removeAll(collection);
        }
    }

    @Override // com.google.common.collect.AbstractC1312z3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        switch (this.f21694b) {
            case 0:
                collection.getClass();
                Iterator it = ((StandardTable) this.c).backingMap.values().iterator();
                boolean z10 = false;
                while (it.hasNext()) {
                    Map map = (Map) it.next();
                    if (map.keySet().retainAll(collection)) {
                        if (map.isEmpty()) {
                            it.remove();
                        }
                        z10 = true;
                    }
                }
                return z10;
            case 1:
                collection.getClass();
                M3 m3 = (M3) this.c;
                boolean z11 = false;
                for (Object obj : AbstractC1187a2.O(m3.f21702d.columnKeySet().iterator())) {
                    if (!collection.contains(new ImmutableEntry(obj, m3.f21702d.column(obj)))) {
                        m3.f21702d.removeColumn(obj);
                        z11 = true;
                    }
                }
                return z11;
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f21694b) {
            case 0:
                return AbstractC1187a2.c0(((StandardTable) this.c).createColumnKeyIterator());
            case 1:
                return ((M3) this.c).f21702d.columnKeySet().size();
            default:
                return ((StandardTable) ((O3) this.c).f21716e).backingMap.size();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public K3(StandardTable standardTable) {
        this(standardTable, (byte) 0);
        this.f21694b = 0;
        this.c = standardTable;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public K3(O3 o3) {
        this((StandardTable) o3.f21716e, (byte) 0);
        this.f21694b = 2;
        this.c = o3;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public K3(M3 m3) {
        this(m3.f21702d, (byte) 0);
        this.f21694b = 1;
        this.c = m3;
    }
}
