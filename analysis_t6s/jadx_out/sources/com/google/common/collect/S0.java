package com.google.common.collect;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class S0 extends U0 {
    @Override // com.google.common.collect.U0
    public final Object a(int i3) {
        return new Q0(this.f21752a, i3, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            HashBiMap hashBiMap = this.f21752a;
            int iFindEntryByValue = hashBiMap.findEntryByValue(key);
            if (iFindEntryByValue != -1 && com.google.common.base.y.u(hashBiMap.keys[iFindEntryByValue], value)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        int iE0 = AbstractC1187a2.e0(key);
        HashBiMap hashBiMap = this.f21752a;
        int iFindEntryByValue = hashBiMap.findEntryByValue(key, iE0);
        if (iFindEntryByValue == -1 || !com.google.common.base.y.u(hashBiMap.keys[iFindEntryByValue], value)) {
            return false;
        }
        hashBiMap.removeEntryValueHashKnown(iFindEntryByValue, iE0);
        return true;
    }
}
