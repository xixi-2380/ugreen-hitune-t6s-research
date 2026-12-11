package com.google.common.collect;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1240l0 extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21911b;

    public /* synthetic */ C1240l0(Object obj, int i3) {
        this.f21910a = i3;
        this.f21911b = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f21910a) {
            case 0:
                ((CompactHashMap) this.f21911b).clear();
                break;
            case 1:
                ((CompactHashMap) this.f21911b).clear();
                break;
            default:
                ((M) this.f21911b).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        boolean zContains;
        switch (this.f21910a) {
            case 0:
                CompactHashMap compactHashMap = (CompactHashMap) this.f21911b;
                Map mapDelegateOrNull = compactHashMap.delegateOrNull();
                if (mapDelegateOrNull != null) {
                    return mapDelegateOrNull.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iIndexOf = compactHashMap.indexOf(entry.getKey());
                    if (iIndexOf != -1 && com.google.common.base.y.u(compactHashMap.value(iIndexOf), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            case 1:
                return ((CompactHashMap) this.f21911b).containsKey(obj);
            default:
                if (!(obj instanceof S3)) {
                    return false;
                }
                S3 s10 = (S3) obj;
                Map map = (Map) AbstractC1187a2.a0(s10.getRowKey(), ((M) this.f21911b).rowMap());
                if (map == null) {
                    return false;
                }
                Set setEntrySet = map.entrySet();
                ImmutableEntry immutableEntry = new ImmutableEntry(s10.getColumnKey(), s10.getValue());
                setEntrySet.getClass();
                try {
                    zContains = setEntrySet.contains(immutableEntry);
                    break;
                } catch (ClassCastException | NullPointerException unused) {
                    zContains = false;
                }
                return zContains;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f21910a) {
            case 0:
                return ((CompactHashMap) this.f21911b).entrySetIterator();
            case 1:
                return ((CompactHashMap) this.f21911b).keySetIterator();
            default:
                return ((M) this.f21911b).cellIterator();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iHashTableMask;
        int iV;
        boolean zRemove;
        switch (this.f21910a) {
            case 0:
                CompactHashMap compactHashMap = (CompactHashMap) this.f21911b;
                Map mapDelegateOrNull = compactHashMap.delegateOrNull();
                if (mapDelegateOrNull != null) {
                    return mapDelegateOrNull.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!compactHashMap.needsAllocArrays() && (iV = AbstractC1187a2.V(entry.getKey(), entry.getValue(), (iHashTableMask = compactHashMap.hashTableMask()), compactHashMap.requireTable(), compactHashMap.requireEntries(), compactHashMap.requireKeys(), compactHashMap.requireValues())) != -1) {
                        compactHashMap.moveLastEntry(iV, iHashTableMask);
                        CompactHashMap.access$1210(compactHashMap);
                        compactHashMap.incrementModCount();
                        return true;
                    }
                }
                return false;
            case 1:
                CompactHashMap compactHashMap2 = (CompactHashMap) this.f21911b;
                Map mapDelegateOrNull2 = compactHashMap2.delegateOrNull();
                if (mapDelegateOrNull2 != null) {
                    return mapDelegateOrNull2.keySet().remove(obj);
                }
                return compactHashMap2.removeHelper(obj) != CompactHashMap.NOT_FOUND;
            default:
                if (!(obj instanceof S3)) {
                    return false;
                }
                S3 s10 = (S3) obj;
                Map map = (Map) AbstractC1187a2.a0(s10.getRowKey(), ((M) this.f21911b).rowMap());
                if (map == null) {
                    return false;
                }
                Set setEntrySet = map.entrySet();
                ImmutableEntry immutableEntry = new ImmutableEntry(s10.getColumnKey(), s10.getValue());
                setEntrySet.getClass();
                try {
                    zRemove = setEntrySet.remove(immutableEntry);
                    break;
                } catch (ClassCastException | NullPointerException unused) {
                    zRemove = false;
                }
                return zRemove;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f21910a) {
            case 0:
                return ((CompactHashMap) this.f21911b).size();
            case 1:
                return ((CompactHashMap) this.f21911b).size();
            default:
                return ((M) this.f21911b).size();
        }
    }
}
