package com.squareup.moshi;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class v implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public v f26021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v f26022b;
    public v c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public v f26023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public v f26024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f26025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f26026g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f26027h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f26028i;

    public v() {
        this.f26025f = null;
        this.f26026g = -1;
        this.f26024e = this;
        this.f26023d = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.f26025f;
            if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                Object obj3 = this.f26027h;
                if (obj3 == null) {
                    if (entry.getValue() == null) {
                        return true;
                    }
                } else if (obj3.equals(entry.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f26025f;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f26027h;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f26025f;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f26027h;
        return (obj2 != null ? obj2.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f26027h;
        this.f26027h = obj;
        return obj2;
    }

    public final String toString() {
        return this.f26025f + "=" + this.f26027h;
    }

    public v(v vVar, Object obj, int i3, v vVar2, v vVar3) {
        this.f26021a = vVar;
        this.f26025f = obj;
        this.f26026g = i3;
        this.f26028i = 1;
        this.f26023d = vVar2;
        this.f26024e = vVar3;
        vVar3.f26023d = this;
        vVar2.f26024e = this;
    }
}
