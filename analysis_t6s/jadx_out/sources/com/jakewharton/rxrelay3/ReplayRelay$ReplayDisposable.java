package com.jakewharton.rxrelay3;

import Nb.t;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class ReplayRelay$ReplayDisposable<T> extends AtomicInteger implements io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = 466549804534799122L;
    volatile boolean cancelled;
    final t downstream;
    Object index;
    final d state;

    public ReplayRelay$ReplayDisposable(t tVar, d dVar) {
        this.downstream = tVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        throw null;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }
}
