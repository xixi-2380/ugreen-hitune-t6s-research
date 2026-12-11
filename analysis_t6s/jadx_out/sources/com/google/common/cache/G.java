package com.google.common.cache;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class G extends WeakReference implements S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S f21548b;
    public volatile C c;

    public G(int i3, S s10, Object obj, ReferenceQueue referenceQueue) {
        super(obj, referenceQueue);
        this.c = M.w;
        this.f21547a = i3;
        this.f21548b = s10;
    }

    public long getAccessTime() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.cache.S
    public final int getHash() {
        return this.f21547a;
    }

    @Override // com.google.common.cache.S
    public final Object getKey() {
        return get();
    }

    @Override // com.google.common.cache.S
    public final S getNext() {
        return this.f21548b;
    }

    public S getNextInAccessQueue() {
        throw new UnsupportedOperationException();
    }

    public S getNextInWriteQueue() {
        throw new UnsupportedOperationException();
    }

    public S getPreviousInAccessQueue() {
        throw new UnsupportedOperationException();
    }

    public S getPreviousInWriteQueue() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.cache.S
    public final C getValueReference() {
        return this.c;
    }

    public long getWriteTime() {
        throw new UnsupportedOperationException();
    }

    public void setAccessTime(long j) {
        throw new UnsupportedOperationException();
    }

    public void setNextInAccessQueue(S s10) {
        throw new UnsupportedOperationException();
    }

    public void setNextInWriteQueue(S s10) {
        throw new UnsupportedOperationException();
    }

    public void setPreviousInAccessQueue(S s10) {
        throw new UnsupportedOperationException();
    }

    public void setPreviousInWriteQueue(S s10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.cache.S
    public final void setValueReference(C c) {
        this.c = c;
    }

    public void setWriteTime(long j) {
        throw new UnsupportedOperationException();
    }
}
