package com.google.common.collect;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class Synchronized$SynchronizedRandomAccessList<E> extends Synchronized$SynchronizedList<E> implements RandomAccess {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedRandomAccessList(List<E> list, Object obj) {
        super(list, obj);
    }
}
