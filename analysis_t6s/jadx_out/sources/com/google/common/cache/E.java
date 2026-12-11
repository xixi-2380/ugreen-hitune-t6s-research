package com.google.common.cache;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class E extends G {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f21537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile long f21538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public S f21539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public S f21540g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ E(ReferenceQueue referenceQueue, Object obj, int i3, S s10, int i10) {
        super(i3, s10, obj, referenceQueue);
        this.f21537d = i10;
    }

    @Override // com.google.common.cache.G, com.google.common.cache.S
    public long getAccessTime() {
        switch (this.f21537d) {
            case 0:
                return this.f21538e;
            default:
                return super.getAccessTime();
        }
    }

    @Override // com.google.common.cache.G, com.google.common.cache.S
    public S getNextInAccessQueue() {
        switch (this.f21537d) {
            case 0:
                return this.f21539f;
            default:
                return super.getNextInAccessQueue();
        }
    }

    @Override // com.google.common.cache.G, com.google.common.cache.S
    public S getNextInWriteQueue() {
        switch (this.f21537d) {
            case 1:
                return this.f21539f;
            default:
                return super.getNextInWriteQueue();
        }
    }

    @Override // com.google.common.cache.G, com.google.common.cache.S
    public S getPreviousInAccessQueue() {
        switch (this.f21537d) {
            case 0:
                return this.f21540g;
            default:
                return super.getPreviousInAccessQueue();
        }
    }

    @Override // com.google.common.cache.G, com.google.common.cache.S
    public S getPreviousInWriteQueue() {
        switch (this.f21537d) {
            case 1:
                return this.f21540g;
            default:
                return super.getPreviousInWriteQueue();
        }
    }

    @Override // com.google.common.cache.G, com.google.common.cache.S
    public long getWriteTime() {
        switch (this.f21537d) {
            case 1:
                return this.f21538e;
            default:
                return super.getWriteTime();
        }
    }

    @Override // com.google.common.cache.G, com.google.common.cache.S
    public void setAccessTime(long j) {
        switch (this.f21537d) {
            case 0:
                this.f21538e = j;
                break;
            default:
                super.setAccessTime(j);
                break;
        }
    }

    @Override // com.google.common.cache.G, com.google.common.cache.S
    public void setNextInAccessQueue(S s10) {
        switch (this.f21537d) {
            case 0:
                this.f21539f = s10;
                break;
            default:
                super.setNextInAccessQueue(s10);
                break;
        }
    }

    @Override // com.google.common.cache.G, com.google.common.cache.S
    public void setNextInWriteQueue(S s10) {
        switch (this.f21537d) {
            case 1:
                this.f21539f = s10;
                break;
            default:
                super.setNextInWriteQueue(s10);
                break;
        }
    }

    @Override // com.google.common.cache.G, com.google.common.cache.S
    public void setPreviousInAccessQueue(S s10) {
        switch (this.f21537d) {
            case 0:
                this.f21540g = s10;
                break;
            default:
                super.setPreviousInAccessQueue(s10);
                break;
        }
    }

    @Override // com.google.common.cache.G, com.google.common.cache.S
    public void setPreviousInWriteQueue(S s10) {
        switch (this.f21537d) {
            case 1:
                this.f21540g = s10;
                break;
            default:
                super.setPreviousInWriteQueue(s10);
                break;
        }
    }

    @Override // com.google.common.cache.G, com.google.common.cache.S
    public void setWriteTime(long j) {
        switch (this.f21537d) {
            case 1:
                this.f21538e = j;
                break;
            default:
                super.setWriteTime(j);
                break;
        }
    }
}
