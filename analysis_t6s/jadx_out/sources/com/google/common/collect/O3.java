package com.google.common.collect;

import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class O3 extends S2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f21715d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f21716e;

    public O3(StandardTable standardTable) {
        this.f21716e = standardTable;
    }

    @Override // com.google.common.collect.S2
    public final Set a() {
        switch (this.f21715d) {
            case 0:
                return new K3(this);
            default:
                return new C1219h(this, 3);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        switch (this.f21715d) {
            case 1:
                ((B) this.f21716e).clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        switch (this.f21715d) {
            case 0:
                return ((StandardTable) this.f21716e).containsRow(obj);
            default:
                return ((B) this.f21716e).containsKey(obj);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        switch (this.f21715d) {
            case 0:
                StandardTable standardTable = (StandardTable) this.f21716e;
                if (!standardTable.containsRow(obj)) {
                    return null;
                }
                Objects.requireNonNull(obj);
                return standardTable.row(obj);
            default:
                B b10 = (B) this.f21716e;
                if (b10.containsKey(obj)) {
                    return b10.get(obj);
                }
                return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        switch (this.f21715d) {
            case 1:
                return ((B) this.f21716e).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // com.google.common.collect.S2, java.util.AbstractMap, java.util.Map, java.util.SortedMap
    public Set keySet() {
        switch (this.f21715d) {
            case 1:
                return ((B) this.f21716e).keySet();
            default:
                return super.keySet();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        switch (this.f21715d) {
            case 0:
                if (obj == null) {
                    return null;
                }
                return (Map) ((StandardTable) this.f21716e).backingMap.remove(obj);
            default:
                B b10 = (B) this.f21716e;
                if (b10.containsKey(obj)) {
                    return b10.removeAll(obj);
                }
                return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        switch (this.f21715d) {
            case 1:
                return ((B) this.f21716e).keySet().size();
            default:
                return super.size();
        }
    }

    public O3(B b10) {
        this.f21716e = b10;
    }
}
