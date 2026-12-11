package com.ugreen.fitcloudsdk;

import androidx.p011lifecycle.C;
import androidx.p011lifecycle.InterfaceC0949g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements InterfaceC0949g, K8.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.rxjava3.subjects.f f28208a = new io.reactivex.rxjava3.subjects.f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile long f28209b;
    public volatile boolean c;

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void onStart(C owner) {
        kotlin.jvm.internal.h.g(owner, "owner");
        this.c = true;
        this.f28208a.onNext(Boolean.TRUE);
    }

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void onStop(C c) {
        this.c = false;
        this.f28208a.onNext(Boolean.FALSE);
        this.f28209b = System.currentTimeMillis();
    }
}
