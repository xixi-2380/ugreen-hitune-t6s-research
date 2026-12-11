package com.google.common.collect;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class F2 extends AbstractC1303y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f21664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f21665b;
    public final /* synthetic */ MapMakerInternalMap c;

    public F2(MapMakerInternalMap mapMakerInternalMap, Object obj, Object obj2) {
        this.c = mapMakerInternalMap;
        this.f21664a = obj;
        this.f21665b = obj2;
    }

    @Override // com.google.common.collect.AbstractC1303y, java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (this.f21664a.equals(entry.getKey()) && this.f21665b.equals(entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f21664a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f21665b;
    }

    @Override // com.google.common.collect.AbstractC1303y, java.util.Map.Entry
    public final int hashCode() {
        return this.f21664a.hashCode() ^ this.f21665b.hashCode();
    }

    @Override // com.google.common.collect.AbstractC1303y, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object objPut = this.c.put(this.f21664a, obj);
        this.f21665b = obj;
        return objPut;
    }
}
