package com.google.common.cache;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class z extends A {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile long f21631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public S f21632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public S f21633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile long f21634h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public S f21635i;
    public S j;

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public final long getAccessTime() {
        return this.f21631e;
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public final S getNextInAccessQueue() {
        return this.f21632f;
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public final S getNextInWriteQueue() {
        return this.f21635i;
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public final S getPreviousInAccessQueue() {
        return this.f21633g;
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public final S getPreviousInWriteQueue() {
        return this.j;
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public final long getWriteTime() {
        return this.f21634h;
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public final void setAccessTime(long j) {
        this.f21631e = j;
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public final void setNextInAccessQueue(S s10) {
        this.f21632f = s10;
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public final void setNextInWriteQueue(S s10) {
        this.f21635i = s10;
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public final void setPreviousInAccessQueue(S s10) {
        this.f21633g = s10;
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public final void setPreviousInWriteQueue(S s10) {
        this.j = s10;
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public final void setWriteTime(long j) {
        this.f21634h = j;
    }
}
