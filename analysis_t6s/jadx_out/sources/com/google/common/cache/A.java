package com.google.common.cache;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class A extends AbstractC1176o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f21532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21533b;
    public final S c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile C f21534d = M.w;

    public A(Object obj, int i3, S s10) {
        this.f21532a = obj;
        this.f21533b = i3;
        this.c = s10;
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public final int getHash() {
        return this.f21533b;
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public final Object getKey() {
        return this.f21532a;
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public final S getNext() {
        return this.c;
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public final C getValueReference() {
        return this.f21534d;
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public final void setValueReference(C c) {
        this.f21534d = c;
    }
}
