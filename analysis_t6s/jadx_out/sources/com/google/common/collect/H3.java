package com.google.common.collect;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class H3 extends C1245m0 {
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S2 f21674d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ H3(S2 s10, int i3) {
        super(s10);
        this.c = i3;
        this.f21674d = s10;
    }

    @Override // com.google.common.collect.C1245m0, java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.c) {
            case 0:
                return obj != null && ((I3) this.f21674d).d(com.google.common.base.y.t(com.google.common.base.y.v(obj), Maps$EntryFunction.VALUE));
            default:
                M3 m3 = (M3) this.f21674d;
                for (Map.Entry entry : m3.entrySet()) {
                    if (((Map) entry.getValue()).equals(obj)) {
                        m3.f21702d.removeColumn(entry.getKey());
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // com.google.common.collect.C1245m0, java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.c) {
            case 0:
                return ((I3) this.f21674d).d(com.google.common.base.y.t(com.google.common.base.y.x(collection), Maps$EntryFunction.VALUE));
            default:
                collection.getClass();
                M3 m3 = (M3) this.f21674d;
                boolean z10 = false;
                for (Object obj : AbstractC1187a2.O(m3.f21702d.columnKeySet().iterator())) {
                    if (collection.contains(m3.f21702d.column(obj))) {
                        m3.f21702d.removeColumn(obj);
                        z10 = true;
                    }
                }
                return z10;
        }
    }

    @Override // com.google.common.collect.C1245m0, java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.c) {
            case 0:
                return ((I3) this.f21674d).d(com.google.common.base.y.t(com.google.common.base.y.z(com.google.common.base.y.x(collection)), Maps$EntryFunction.VALUE));
            default:
                collection.getClass();
                M3 m3 = (M3) this.f21674d;
                boolean z10 = false;
                for (Object obj : AbstractC1187a2.O(m3.f21702d.columnKeySet().iterator())) {
                    if (!collection.contains(m3.f21702d.column(obj))) {
                        m3.f21702d.removeColumn(obj);
                        z10 = true;
                    }
                }
                return z10;
        }
    }
}
