package com.google.common.cache;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class y extends A {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f21627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile long f21628f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public S f21629g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public S f21630h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(Object obj, int i3, S s10, int i10) {
        super(obj, i3, s10);
        this.f21627e = i10;
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public long getAccessTime() {
        switch (this.f21627e) {
            case 0:
                return this.f21628f;
            default:
                return super.getAccessTime();
        }
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public S getNextInAccessQueue() {
        switch (this.f21627e) {
            case 0:
                return this.f21629g;
            default:
                return super.getNextInAccessQueue();
        }
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public S getNextInWriteQueue() {
        switch (this.f21627e) {
            case 1:
                return this.f21629g;
            default:
                return super.getNextInWriteQueue();
        }
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public S getPreviousInAccessQueue() {
        switch (this.f21627e) {
            case 0:
                return this.f21630h;
            default:
                return super.getPreviousInAccessQueue();
        }
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public S getPreviousInWriteQueue() {
        switch (this.f21627e) {
            case 1:
                return this.f21630h;
            default:
                return super.getPreviousInWriteQueue();
        }
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public long getWriteTime() {
        switch (this.f21627e) {
            case 1:
                return this.f21628f;
            default:
                return super.getWriteTime();
        }
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public void setAccessTime(long j) {
        switch (this.f21627e) {
            case 0:
                this.f21628f = j;
                break;
            default:
                super.setAccessTime(j);
                break;
        }
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public void setNextInAccessQueue(S s10) {
        switch (this.f21627e) {
            case 0:
                this.f21629g = s10;
                break;
            default:
                super.setNextInAccessQueue(s10);
                break;
        }
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public void setNextInWriteQueue(S s10) {
        switch (this.f21627e) {
            case 1:
                this.f21629g = s10;
                break;
            default:
                super.setNextInWriteQueue(s10);
                break;
        }
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public void setPreviousInAccessQueue(S s10) {
        switch (this.f21627e) {
            case 0:
                this.f21630h = s10;
                break;
            default:
                super.setPreviousInAccessQueue(s10);
                break;
        }
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public void setPreviousInWriteQueue(S s10) {
        switch (this.f21627e) {
            case 1:
                this.f21630h = s10;
                break;
            default:
                super.setPreviousInWriteQueue(s10);
                break;
        }
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public void setWriteTime(long j) {
        switch (this.f21627e) {
            case 1:
                this.f21628f = j;
                break;
            default:
                super.setWriteTime(j);
                break;
        }
    }
}
