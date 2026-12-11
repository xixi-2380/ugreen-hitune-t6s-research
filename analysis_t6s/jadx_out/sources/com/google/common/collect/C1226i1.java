package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.common.collect.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1226i1 extends n4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Iterator f21880a;

    public C1226i1(n4 n4Var) {
        this.f21880a = n4Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21880a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return new C1221h1((Map.Entry) this.f21880a.next());
    }
}
