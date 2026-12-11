package com.google.common.collect;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class R0 extends U0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21731b;
    public final /* synthetic */ HashBiMap c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ R0(HashBiMap hashBiMap, int i3) {
        super(hashBiMap);
        this.f21731b = i3;
        this.c = hashBiMap;
    }

    @Override // com.google.common.collect.U0
    public final Object a(int i3) {
        switch (this.f21731b) {
            case 0:
                return new Q0(this.c, i3, 0);
            case 1:
                return this.c.keys[i3];
            default:
                return this.c.values[i3];
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f21731b) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                HashBiMap hashBiMap = this.c;
                int iFindEntryByKey = hashBiMap.findEntryByKey(key);
                return iFindEntryByKey != -1 && com.google.common.base.y.u(value, hashBiMap.values[iFindEntryByKey]);
            case 1:
                return this.c.containsKey(obj);
            default:
                return this.c.containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f21731b) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    int iE0 = AbstractC1187a2.e0(key);
                    HashBiMap hashBiMap = this.c;
                    int iFindEntryByKey = hashBiMap.findEntryByKey(key, iE0);
                    if (iFindEntryByKey != -1 && com.google.common.base.y.u(value, hashBiMap.values[iFindEntryByKey])) {
                        hashBiMap.removeEntryKeyHashKnown(iFindEntryByKey, iE0);
                        return true;
                    }
                }
                return false;
            case 1:
                int iE1 = AbstractC1187a2.e0(obj);
                HashBiMap hashBiMap2 = this.c;
                int iFindEntryByKey2 = hashBiMap2.findEntryByKey(obj, iE1);
                if (iFindEntryByKey2 == -1) {
                    return false;
                }
                hashBiMap2.removeEntryKeyHashKnown(iFindEntryByKey2, iE1);
                return true;
            default:
                int iE2 = AbstractC1187a2.e0(obj);
                HashBiMap hashBiMap3 = this.c;
                int iFindEntryByValue = hashBiMap3.findEntryByValue(obj, iE2);
                if (iFindEntryByValue == -1) {
                    return false;
                }
                hashBiMap3.removeEntryValueHashKnown(iFindEntryByValue, iE2);
                return true;
        }
    }
}
