package com.google.common.collect;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: renamed from: com.google.common.collect.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1189b extends H0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map.Entry f21798b;
    public final /* synthetic */ Object c;

    public /* synthetic */ C1189b(Object obj, Map.Entry entry, int i3) {
        this.f21797a = i3;
        this.c = obj;
        this.f21798b = entry;
    }

    @Override // com.google.common.collect.H0
    public final Map.Entry a() {
        switch (this.f21797a) {
            case 0:
                break;
        }
        return this.f21798b;
    }

    @Override // com.google.common.collect.K0
    public final Object delegate() {
        switch (this.f21797a) {
            case 0:
                break;
        }
        return this.f21798b;
    }

    @Override // com.google.common.collect.H0, java.util.Map.Entry
    public Object getValue() {
        switch (this.f21797a) {
            case 1:
                return AbstractC1187a2.d((Collection) this.f21798b.getValue(), ((Synchronized$SynchronizedAsMapEntries) ((Q3) this.c).c).mutex);
            default:
                return super.getValue();
        }
    }

    @Override // com.google.common.collect.H0, java.util.Map.Entry
    public Object setValue(Object obj) {
        switch (this.f21797a) {
            case 0:
                AbstractBiMap abstractBiMap = (AbstractBiMap) this.c;
                abstractBiMap.checkValue(obj);
                com.google.common.base.y.q("entry no longer in map", abstractBiMap.entrySet().contains(this));
                if (com.google.common.base.y.u(obj, getValue())) {
                    return obj;
                }
                com.google.common.base.y.i(!abstractBiMap.containsValue(obj), "value already present: %s", obj);
                Object value = this.f21798b.setValue(obj);
                com.google.common.base.y.q("entry no longer in map", com.google.common.base.y.u(obj, abstractBiMap.get(getKey())));
                abstractBiMap.updateInverseMap(getKey(), true, value, obj);
                return value;
            default:
                return super.setValue(obj);
        }
    }
}
