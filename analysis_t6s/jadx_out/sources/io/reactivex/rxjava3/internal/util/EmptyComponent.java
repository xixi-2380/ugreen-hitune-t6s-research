package io.reactivex.rxjava3.internal.util;

import Nb.A;
import Nb.InterfaceC0243c;
import Nb.i;
import Nb.l;
import Nb.t;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum EmptyComponent implements i, t, l, A, InterfaceC0243c, Ae.d, io.reactivex.rxjava3.disposables.b {
    INSTANCE;

    public static <T> t asObserver() {
        return INSTANCE;
    }

    public static <T> Ae.c asSubscriber() {
        return INSTANCE;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return true;
    }

    @Override // Ae.c
    public void onError(Throwable th) {
        com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
    }

    @Override // Nb.t
    public void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        bVar.dispose();
    }

    @Override // Ae.c
    public void onSubscribe(Ae.d dVar) {
        dVar.cancel();
    }

    @Override // Ae.d
    public void cancel() {
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
    }

    @Override // Ae.c
    public void onComplete() {
    }

    @Override // Ae.c
    public void onNext(Object obj) {
    }

    @Override // Nb.l, Nb.A
    public void onSuccess(Object obj) {
    }

    @Override // Ae.d
    public void request(long j) {
    }
}
