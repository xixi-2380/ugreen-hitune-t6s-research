package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class I extends n4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f21675a;

    public I(Object obj) {
        this.f21675a = obj;
    }

    public abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21675a != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.f21675a;
        if (obj == null) {
            throw new NoSuchElementException();
        }
        this.f21675a = a(obj);
        return obj;
    }
}
