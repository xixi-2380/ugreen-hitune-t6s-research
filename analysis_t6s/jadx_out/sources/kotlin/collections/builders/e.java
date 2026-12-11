package kotlin.collections.builders;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements Map.Entry, p065ec.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MapBuilder f33843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33844b;
    public final int c;

    public e(MapBuilder mapBuilder, int i3) {
        this.f33843a = mapBuilder;
        this.f33844b = i3;
        this.c = mapBuilder.modCount;
    }

    public final void a() {
        if (this.f33843a.modCount != this.c) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return kotlin.jvm.internal.h.b(entry.getKey(), getKey()) && kotlin.jvm.internal.h.b(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        a();
        return this.f33843a.keysArray[this.f33844b];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        a();
        Object[] objArr = this.f33843a.valuesArray;
        kotlin.jvm.internal.h.d(objArr);
        return objArr[this.f33844b];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int iHashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        a();
        MapBuilder mapBuilder = this.f33843a;
        mapBuilder.checkIsMutable$kotlin_stdlib();
        Object[] objArrAllocateValuesArray = mapBuilder.allocateValuesArray();
        int i3 = this.f33844b;
        Object obj2 = objArrAllocateValuesArray[i3];
        objArrAllocateValuesArray[i3] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getKey());
        sb2.append('=');
        sb2.append(getValue());
        return sb2.toString();
    }
}
