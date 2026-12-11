package com.google.common.cache;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public interface C {
    boolean a();

    S b();

    void c(Object obj);

    int d();

    C e(ReferenceQueue referenceQueue, Object obj, S s10);

    Object f();

    Object get();

    boolean isActive();
}
