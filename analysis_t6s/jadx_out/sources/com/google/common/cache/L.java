package com.google.common.cache;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class L implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f21553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f21554b;
    public final /* synthetic */ M c;

    public L(M m2, Object obj, Object obj2) {
        this.c = m2;
        this.f21553a = obj;
        this.f21554b = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (this.f21553a.equals(entry.getKey()) && this.f21554b.equals(entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f21553a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f21554b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f21553a.hashCode() ^ this.f21554b.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object objPut = this.c.put(this.f21553a, obj);
        this.f21554b = obj;
        return objPut;
    }

    public final String toString() {
        return this.f21553a + "=" + this.f21554b;
    }
}
