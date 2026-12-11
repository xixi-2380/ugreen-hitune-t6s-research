package com.airbnb.lottie;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class B extends FutureTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C f14565a;

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        try {
            if (isCancelled()) {
                return;
            }
            try {
                this.f14565a.d((A) get());
            } catch (InterruptedException | ExecutionException e10) {
                this.f14565a.d(new A(e10));
            }
        } finally {
            this.f14565a = null;
        }
    }
}
