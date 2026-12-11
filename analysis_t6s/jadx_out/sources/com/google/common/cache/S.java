package com.google.common.cache;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface S {
    long getAccessTime();

    int getHash();

    Object getKey();

    S getNext();

    S getNextInAccessQueue();

    S getNextInWriteQueue();

    S getPreviousInAccessQueue();

    S getPreviousInWriteQueue();

    C getValueReference();

    long getWriteTime();

    void setAccessTime(long j);

    void setNextInAccessQueue(S s10);

    void setNextInWriteQueue(S s10);

    void setPreviousInAccessQueue(S s10);

    void setPreviousInWriteQueue(S s10);

    void setValueReference(C c);

    void setWriteTime(long j);
}
