package com.google.common.collect;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class G2 extends AbstractC1303y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21668a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f21669b;
    public final /* synthetic */ Object c;

    public G2(I1 i3, Map.Entry entry) {
        this.f21669b = entry;
        this.c = i3;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.f21668a) {
            case 0:
                break;
        }
        return this.f21669b.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        switch (this.f21668a) {
            case 0:
                L3 l3 = (L3) this.c;
                Map.Entry entry = this.f21669b;
                entry.getKey();
                return ((com.google.common.base.p) l3.f21699b).apply(entry.getValue());
            default:
                return ((Map) this.f21669b.getValue()).get(((I3) ((I1) this.c).f21677e).f21679d);
        }
    }

    @Override // com.google.common.collect.AbstractC1303y, java.util.Map.Entry
    public Object setValue(Object obj) {
        switch (this.f21668a) {
            case 1:
                Map map = (Map) this.f21669b.getValue();
                Object obj2 = ((I3) ((I1) this.c).f21677e).f21679d;
                obj.getClass();
                return map.put(obj2, obj);
            default:
                return super.setValue(obj);
        }
    }

    public G2(Map.Entry entry, L3 l3) {
        this.f21669b = entry;
        this.c = l3;
    }
}
