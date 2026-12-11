package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class M1 extends n4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f21700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f21701b;

    public M1(Object obj) {
        this.f21700a = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f21701b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f21701b) {
            throw new NoSuchElementException();
        }
        this.f21701b = true;
        return this.f21700a;
    }
}
