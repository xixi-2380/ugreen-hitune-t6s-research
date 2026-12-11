package com.aliyun.alink.h2.stream.api;

import com.aliyun.alink.h2.api.CompletableListener;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface CompletableDataListener<T> extends CompletableListener<T> {
    void callBack(String str);
}
