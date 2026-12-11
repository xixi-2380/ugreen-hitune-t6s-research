package com.google.common.cache;

/* JADX INFO: renamed from: com.google.common.cache.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1177p extends AbstractC1176o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public S f21605b;
    public S c;

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public long getAccessTime() {
        switch (this.f21604a) {
            case 0:
                return Long.MAX_VALUE;
            default:
                return super.getAccessTime();
        }
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public S getNextInAccessQueue() {
        switch (this.f21604a) {
            case 0:
                return this.f21605b;
            default:
                return super.getNextInAccessQueue();
        }
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public S getNextInWriteQueue() {
        switch (this.f21604a) {
            case 1:
                return this.f21605b;
            default:
                return super.getNextInWriteQueue();
        }
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public S getPreviousInAccessQueue() {
        switch (this.f21604a) {
            case 0:
                return this.c;
            default:
                return super.getPreviousInAccessQueue();
        }
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public S getPreviousInWriteQueue() {
        switch (this.f21604a) {
            case 1:
                return this.c;
            default:
                return super.getPreviousInWriteQueue();
        }
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public long getWriteTime() {
        switch (this.f21604a) {
            case 1:
                return Long.MAX_VALUE;
            default:
                return super.getWriteTime();
        }
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public void setAccessTime(long j) {
        switch (this.f21604a) {
            case 0:
                break;
            default:
                super.setAccessTime(j);
                break;
        }
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public void setNextInAccessQueue(S s10) {
        switch (this.f21604a) {
            case 0:
                this.f21605b = s10;
                break;
            default:
                super.setNextInAccessQueue(s10);
                break;
        }
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public void setNextInWriteQueue(S s10) {
        switch (this.f21604a) {
            case 1:
                this.f21605b = s10;
                break;
            default:
                super.setNextInWriteQueue(s10);
                break;
        }
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public void setPreviousInAccessQueue(S s10) {
        switch (this.f21604a) {
            case 0:
                this.c = s10;
                break;
            default:
                super.setPreviousInAccessQueue(s10);
                break;
        }
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public void setPreviousInWriteQueue(S s10) {
        switch (this.f21604a) {
            case 1:
                this.c = s10;
                break;
            default:
                super.setPreviousInWriteQueue(s10);
                break;
        }
    }

    @Override // com.google.common.cache.AbstractC1176o, com.google.common.cache.S
    public void setWriteTime(long j) {
        switch (this.f21604a) {
            case 1:
                break;
            default:
                super.setWriteTime(j);
                break;
        }
    }

    private final void a(long j) {
    }

    private final void b(long j) {
    }
}
