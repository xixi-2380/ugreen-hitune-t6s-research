package com.facebook.imagepipeline.producers;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Pair f20147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e0 f20148b;

    public d0(e0 e0Var, Pair pair) {
        this.f20148b = e0Var;
        this.f20147a = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f0 f0Var = this.f20148b.c;
        Pair pair = this.f20147a;
        InterfaceC1088l interfaceC1088l = (InterfaceC1088l) pair.first;
        V v3 = (V) pair.second;
        ((C1081e) v3).c.i(v3, "ThrottlingProducer", null);
        f0Var.f20160a.b(new e0(f0Var, interfaceC1088l), v3);
    }
}
