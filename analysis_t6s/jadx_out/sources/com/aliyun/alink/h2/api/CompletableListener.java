package com.aliyun.alink.h2.api;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface CompletableListener<T> {
    void complete(T t3);

    void completeExceptionally(Throwable th);
}
