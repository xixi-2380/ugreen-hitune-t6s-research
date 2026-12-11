package io.reactivex.rxjava3.internal.operators.maybe;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum MaybeToPublisher implements Ob.h {
    INSTANCE;

    public static <T> Ob.h instance() {
        return INSTANCE;
    }

    @Override // Ob.h
    public Ae.b apply(Nb.m mVar) {
        return new l(mVar);
    }
}
