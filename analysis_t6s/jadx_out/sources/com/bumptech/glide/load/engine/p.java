package com.bumptech.glide.load.engine;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.request.g f19463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f19464b;

    public p(com.bumptech.glide.request.g gVar, Executor executor) {
        this.f19463a = gVar;
        this.f19464b = executor;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            return this.f19463a.equals(((p) obj).f19463a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f19463a.hashCode();
    }
}
