package io.reactivex.rxjava3.internal.disposables;

import Nb.A;
import Nb.InterfaceC0243c;
import Nb.l;
import Nb.t;
import io.reactivex.rxjava3.operators.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum EmptyDisposable implements b {
    INSTANCE,
    NEVER;

    public static void complete(t tVar) {
        tVar.onSubscribe(INSTANCE);
        tVar.onComplete();
    }

    public static void error(Throwable th, t tVar) {
        tVar.onSubscribe(INSTANCE);
        tVar.onError(th);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this == INSTANCE;
    }

    @Override // io.reactivex.rxjava3.operators.g
    public boolean isEmpty() {
        return true;
    }

    @Override // io.reactivex.rxjava3.operators.g
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // io.reactivex.rxjava3.operators.g
    public Object poll() {
        return null;
    }

    @Override // io.reactivex.rxjava3.operators.c
    public int requestFusion(int i3) {
        return i3 & 2;
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public static void complete(l lVar) {
        lVar.onSubscribe(INSTANCE);
        lVar.onComplete();
    }

    public static void error(Throwable th, InterfaceC0243c interfaceC0243c) {
        interfaceC0243c.onSubscribe(INSTANCE);
        interfaceC0243c.onError(th);
    }

    public static void complete(InterfaceC0243c interfaceC0243c) {
        interfaceC0243c.onSubscribe(INSTANCE);
        interfaceC0243c.onComplete();
    }

    public static void error(Throwable th, A a2) {
        a2.onSubscribe(INSTANCE);
        a2.onError(th);
    }

    public static void error(Throwable th, l lVar) {
        lVar.onSubscribe(INSTANCE);
        lVar.onError(th);
    }

    @Override // io.reactivex.rxjava3.operators.g
    public void clear() {
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
    }
}
