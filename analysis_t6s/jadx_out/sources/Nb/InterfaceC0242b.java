package Nb;

/* JADX INFO: renamed from: Nb.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC0242b {
    boolean isDisposed();

    void onComplete();

    void onError(Throwable th);

    void setCancellable(Ob.f fVar);

    boolean tryOnError(Throwable th);
}
