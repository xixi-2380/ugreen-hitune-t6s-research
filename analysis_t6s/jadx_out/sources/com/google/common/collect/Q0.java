package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class Q0 extends AbstractC1303y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractMap f21727b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21728d;

    public Q0(CompactHashMap compactHashMap, int i3) {
        this.f21726a = 2;
        this.f21727b = compactHashMap;
        this.c = compactHashMap.key(i3);
        this.f21728d = i3;
    }

    public void a() {
        HashBiMap hashBiMap = (HashBiMap) this.f21727b;
        int i3 = this.f21728d;
        Object obj = this.c;
        if (i3 == -1 || i3 > hashBiMap.size || !com.google.common.base.y.u(hashBiMap.keys[i3], obj)) {
            this.f21728d = hashBiMap.findEntryByKey(obj);
        }
    }

    public void b() {
        HashBiMap hashBiMap = (HashBiMap) this.f21727b;
        int i3 = this.f21728d;
        Object obj = this.c;
        if (i3 == -1 || i3 > hashBiMap.size || !com.google.common.base.y.u(obj, hashBiMap.values[i3])) {
            this.f21728d = hashBiMap.findEntryByValue(obj);
        }
    }

    public void c() {
        CompactHashMap compactHashMap = (CompactHashMap) this.f21727b;
        int i3 = this.f21728d;
        Object obj = this.c;
        if (i3 == -1 || i3 >= compactHashMap.size() || !com.google.common.base.y.u(obj, compactHashMap.key(this.f21728d))) {
            this.f21728d = compactHashMap.indexOf(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.f21726a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.c;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        switch (this.f21726a) {
            case 0:
                a();
                int i3 = this.f21728d;
                if (i3 == -1) {
                    return null;
                }
                return ((HashBiMap) this.f21727b).values[i3];
            case 1:
                b();
                int i10 = this.f21728d;
                if (i10 == -1) {
                    return null;
                }
                return ((HashBiMap) this.f21727b).keys[i10];
            default:
                CompactHashMap compactHashMap = (CompactHashMap) this.f21727b;
                Map mapDelegateOrNull = compactHashMap.delegateOrNull();
                if (mapDelegateOrNull != null) {
                    return mapDelegateOrNull.get(this.c);
                }
                c();
                int i11 = this.f21728d;
                if (i11 == -1) {
                    return null;
                }
                return compactHashMap.value(i11);
        }
    }

    @Override // com.google.common.collect.AbstractC1303y, java.util.Map.Entry
    public final Object setValue(Object obj) {
        switch (this.f21726a) {
            case 0:
                HashBiMap hashBiMap = (HashBiMap) this.f21727b;
                a();
                int i3 = this.f21728d;
                if (i3 == -1) {
                    hashBiMap.put(this.c, obj);
                    return null;
                }
                Object obj2 = hashBiMap.values[i3];
                if (com.google.common.base.y.u(obj2, obj)) {
                    return obj;
                }
                hashBiMap.replaceValueInEntry(this.f21728d, obj, false);
                return obj2;
            case 1:
                HashBiMap hashBiMap2 = (HashBiMap) this.f21727b;
                b();
                int i10 = this.f21728d;
                if (i10 == -1) {
                    hashBiMap2.putInverse(this.c, obj, false);
                    return null;
                }
                Object obj3 = hashBiMap2.keys[i10];
                if (com.google.common.base.y.u(obj3, obj)) {
                    return obj;
                }
                hashBiMap2.replaceKeyInEntry(this.f21728d, obj, false);
                return obj3;
            default:
                CompactHashMap compactHashMap = (CompactHashMap) this.f21727b;
                Map mapDelegateOrNull = compactHashMap.delegateOrNull();
                Object obj4 = this.c;
                if (mapDelegateOrNull != null) {
                    return mapDelegateOrNull.put(obj4, obj);
                }
                c();
                int i11 = this.f21728d;
                if (i11 == -1) {
                    compactHashMap.put(obj4, obj);
                    return null;
                }
                Object objValue = compactHashMap.value(i11);
                compactHashMap.setValue(this.f21728d, obj);
                return objValue;
        }
    }

    public Q0(HashBiMap hashBiMap, int i3, int i10) {
        this.f21726a = i10;
        switch (i10) {
            case 1:
                this.f21727b = hashBiMap;
                this.c = hashBiMap.values[i3];
                this.f21728d = i3;
                break;
            default:
                this.f21727b = hashBiMap;
                this.c = hashBiMap.keys[i3];
                this.f21728d = i3;
                break;
        }
    }
}
