package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: com.google.common.collect.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1219h extends K2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21865b;
    public final /* synthetic */ Map c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1219h(Map map, int i3) {
        super(0);
        this.f21865b = i3;
        this.c = map;
    }

    @Override // com.google.common.collect.K2
    public final Map a() {
        switch (this.f21865b) {
            case 0:
                return (C1229j) this.c;
            case 1:
                return (F) this.c;
            case 2:
                return (L2) this.c;
            default:
                return (O3) this.c;
        }
    }

    @Override // com.google.common.collect.K2, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.f21865b) {
            case 0:
                Set setEntrySet = ((C1229j) this.c).f21884d.entrySet();
                setEntrySet.getClass();
                try {
                    return setEntrySet.contains(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f21865b) {
            case 0:
                return new C1224i((C1229j) this.c);
            case 1:
                return ((F) this.c).f21661d.b();
            case 2:
                return ((L2) this.c).a();
            default:
                Set setKeySet = ((B) ((O3) this.c).f21716e).keySet();
                return new I2(setKeySet.iterator(), new D4.k(this, 15), 0);
        }
    }

    @Override // com.google.common.collect.K2, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.f21865b) {
            case 0:
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                ((C1229j) this.c).f21885e.removeValuesForKey(entry.getKey());
                return true;
            case 3:
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry2 = (Map.Entry) obj;
                Objects.requireNonNull(entry2);
                O3 o3 = (O3) this.c;
                ((B) o3.f21716e).keySet().remove(entry2.getKey());
                return true;
            default:
                return super.remove(obj);
        }
    }
}
