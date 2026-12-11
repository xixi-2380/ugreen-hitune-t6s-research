package io.reactivex.rxjava3.internal.operators.observable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public interface W {
    void complete();

    void error(Throwable th);

    void next(Object obj);

    void replay(ObservableReplay$InnerDisposable observableReplay$InnerDisposable);
}
