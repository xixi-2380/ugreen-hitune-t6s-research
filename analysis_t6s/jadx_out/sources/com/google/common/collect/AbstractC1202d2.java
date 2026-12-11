package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.d2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1202d2 implements InterfaceC1227i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f21822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21823b;

    public AbstractC1202d2(Object obj, int i3) {
        this.f21822a = obj;
        this.f21823b = i3;
    }

    @Override // com.google.common.collect.InterfaceC1227i2
    public final int getHash() {
        return this.f21823b;
    }

    @Override // com.google.common.collect.InterfaceC1227i2
    public final Object getKey() {
        return this.f21822a;
    }

    @Override // com.google.common.collect.InterfaceC1227i2
    public InterfaceC1227i2 getNext() {
        return null;
    }
}
