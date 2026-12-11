package com.airbnb.lottie.parser.moshi;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f14651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f14652b;
    public g c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f14653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f14654e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f14655f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f14656g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f14657h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14658i;

    public g() {
        this.f14655f = null;
        this.f14656g = -1;
        this.f14654e = this;
        this.f14653d = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.f14655f;
            if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                Object obj3 = this.f14657h;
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
        return this.f14655f;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f14657h;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f14655f;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f14657h;
        return (obj2 != null ? obj2.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f14657h;
        this.f14657h = obj;
        return obj2;
    }

    public final String toString() {
        return this.f14655f + "=" + this.f14657h;
    }

    public g(g gVar, Object obj, int i3, g gVar2, g gVar3) {
        this.f14651a = gVar;
        this.f14655f = obj;
        this.f14656g = i3;
        this.f14658i = 1;
        this.f14653d = gVar2;
        this.f14654e = gVar3;
        gVar3.f14653d = this;
        gVar2.f14654e = this;
    }
}
