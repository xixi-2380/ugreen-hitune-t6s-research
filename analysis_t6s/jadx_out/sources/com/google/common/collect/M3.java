package com.google.common.collect;

import java.util.Collection;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class M3 extends S2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StandardTable f21702d;

    public M3(StandardTable standardTable) {
        this.f21702d = standardTable;
    }

    @Override // com.google.common.collect.S2
    public final Set a() {
        return new K3(this);
    }

    @Override // com.google.common.collect.S2
    public final Collection c() {
        return new H3(this, 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f21702d.containsColumn(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        StandardTable standardTable = this.f21702d;
        if (!standardTable.containsColumn(obj)) {
            return null;
        }
        Objects.requireNonNull(obj);
        return standardTable.column(obj);
    }

    @Override // com.google.common.collect.S2, java.util.AbstractMap, java.util.Map, java.util.SortedMap
    public final Set keySet() {
        return this.f21702d.columnKeySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        StandardTable standardTable = this.f21702d;
        if (standardTable.containsColumn(obj)) {
            return standardTable.removeColumn(obj);
        }
        return null;
    }
}
