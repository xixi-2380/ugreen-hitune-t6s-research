package com.google.common.cache;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class F extends G {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile long f21541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public S f21542e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public S f21543f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile long f21544g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public S f21545h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public S f21546i;

    @Override // com.google.common.cache.G, com.google.common.cache.S
    public final long getAccessTime() {
        return this.f21541d;
    }

    @Override // com.google.common.cache.G, com.google.common.cache.S
    public final S getNextInAccessQueue() {
        return this.f21542e;
    }

    @Override // com.google.common.cache.G, com.google.common.cache.S
    public final S getNextInWriteQueue() {
        return this.f21545h;
    }

    @Override // com.google.common.cache.G, com.google.common.cache.S
    public final S getPreviousInAccessQueue() {
        return this.f21543f;
    }

    @Override // com.google.common.cache.G, com.google.common.cache.S
    public final S getPreviousInWriteQueue() {
        return this.f21546i;
    }

    @Override // com.google.common.cache.G, com.google.common.cache.S
    public final long getWriteTime() {
        return this.f21544g;
    }

    @Override // com.google.common.cache.G, com.google.common.cache.S
    public final void setAccessTime(long j) {
        this.f21541d = j;
    }

    @Override // com.google.common.cache.G, com.google.common.cache.S
    public final void setNextInAccessQueue(S s10) {
        this.f21542e = s10;
    }

    @Override // com.google.common.cache.G, com.google.common.cache.S
    public final void setNextInWriteQueue(S s10) {
        this.f21545h = s10;
    }

    @Override // com.google.common.cache.G, com.google.common.cache.S
    public final void setPreviousInAccessQueue(S s10) {
        this.f21543f = s10;
    }

    @Override // com.google.common.cache.G, com.google.common.cache.S
    public final void setPreviousInWriteQueue(S s10) {
        this.f21546i = s10;
    }

    @Override // com.google.common.cache.G, com.google.common.cache.S
    public final void setWriteTime(long j) {
        this.f21544g = j;
    }
}
