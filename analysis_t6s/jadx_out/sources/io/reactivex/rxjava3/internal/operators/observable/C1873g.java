package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.util.ErrorMode;

/* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.observable.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1873g extends AbstractC1867a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ob.h f32925b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ErrorMode f32926d;

    public C1873g(Nb.o oVar, Ob.h hVar, int i3, ErrorMode errorMode) {
        super(oVar);
        this.f32925b = hVar;
        this.f32926d = errorMode;
        this.c = Math.max(8, i3);
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        Ob.h hVar = this.f32925b;
        Nb.r rVar = this.f32901a;
        if (com.th3rdwave.safeareacontext.g.b0(tVar, hVar, rVar)) {
            return;
        }
        ErrorMode errorMode = ErrorMode.IMMEDIATE;
        int i3 = this.c;
        ErrorMode errorMode2 = this.f32926d;
        if (errorMode2 == errorMode) {
            rVar.subscribe(new ObservableConcatMap$SourceObserver(new io.reactivex.rxjava3.observers.b(tVar), hVar, i3));
        } else {
            rVar.subscribe(new ObservableConcatMap$ConcatMapDelayErrorObserver(tVar, hVar, i3, errorMode2 == ErrorMode.END));
        }
    }
}
