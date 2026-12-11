package com.google.common.base;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class l implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Iterable f21523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f21524b;

    public l(m mVar, Iterable iterable) {
        this.f21523a = iterable;
        this.f21524b = mVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new k(this);
    }
}
