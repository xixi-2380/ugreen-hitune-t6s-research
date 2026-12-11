package com.google.common.cache;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
enum LocalCache$NullEntry implements S {
    INSTANCE;

    @Override // com.google.common.cache.S
    public long getAccessTime() {
        return 0L;
    }

    @Override // com.google.common.cache.S
    public int getHash() {
        return 0;
    }

    @Override // com.google.common.cache.S
    public Object getKey() {
        return null;
    }

    @Override // com.google.common.cache.S
    public S getNext() {
        return null;
    }

    @Override // com.google.common.cache.S
    public C getValueReference() {
        return null;
    }

    @Override // com.google.common.cache.S
    public long getWriteTime() {
        return 0L;
    }

    @Override // com.google.common.cache.S
    public S getNextInAccessQueue() {
        return this;
    }

    @Override // com.google.common.cache.S
    public S getNextInWriteQueue() {
        return this;
    }

    @Override // com.google.common.cache.S
    public S getPreviousInAccessQueue() {
        return this;
    }

    @Override // com.google.common.cache.S
    public S getPreviousInWriteQueue() {
        return this;
    }

    @Override // com.google.common.cache.S
    public void setAccessTime(long j) {
    }

    @Override // com.google.common.cache.S
    public void setNextInAccessQueue(S s10) {
    }

    @Override // com.google.common.cache.S
    public void setNextInWriteQueue(S s10) {
    }

    @Override // com.google.common.cache.S
    public void setPreviousInAccessQueue(S s10) {
    }

    @Override // com.google.common.cache.S
    public void setPreviousInWriteQueue(S s10) {
    }

    @Override // com.google.common.cache.S
    public void setValueReference(C c) {
    }

    @Override // com.google.common.cache.S
    public void setWriteTime(long j) {
    }
}
