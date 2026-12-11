package com.google.common.collect;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class V1 extends AbstractC1303y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f21759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f21760b;
    public V1 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V1 f21761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public V1 f21762e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public V1 f21763f;

    public V1(Object obj, Object obj2) {
        this.f21759a = obj;
        this.f21760b = obj2;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f21759a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f21760b;
    }

    @Override // com.google.common.collect.AbstractC1303y, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f21760b;
        this.f21760b = obj;
        return obj2;
    }
}
