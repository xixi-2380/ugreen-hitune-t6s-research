package com.bumptech.glide.load.engine;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.bumptech.glide.load.engine.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1034b extends WeakReference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N1.d f19358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f19359b;
    public A c;

    public C1034b(N1.d dVar, v vVar, ReferenceQueue referenceQueue) {
        super(vVar, referenceQueue);
        p071f2.f.c(dVar, "Argument must not be null");
        this.f19358a = dVar;
        boolean z10 = vVar.f19493a;
        this.c = null;
        this.f19359b = z10;
    }
}
