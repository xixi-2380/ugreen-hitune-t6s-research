package io.reactivex.rxjava3.internal.operators.maybe;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends Nb.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nb.j f32836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f32837b;
    public final Object c;

    public g(Nb.j jVar, Object obj, int i3) {
        this.f32837b = i3;
        this.f32836a = jVar;
        this.c = obj;
    }

    @Override // Nb.j
    public final void c(Nb.l lVar) {
        switch (this.f32837b) {
            case 0:
                this.f32836a.b(new MaybeFlatten$FlatMapMaybeObserver(lVar, (Z5.m) this.c));
                break;
            case 1:
                MaybeTimeoutMaybe$TimeoutMainMaybeObserver maybeTimeoutMaybe$TimeoutMainMaybeObserver = new MaybeTimeoutMaybe$TimeoutMainMaybeObserver(lVar, null);
                lVar.onSubscribe(maybeTimeoutMaybe$TimeoutMainMaybeObserver);
                ((k) this.c).b(maybeTimeoutMaybe$TimeoutMainMaybeObserver.other);
                this.f32836a.b(maybeTimeoutMaybe$TimeoutMainMaybeObserver);
                break;
            case 2:
                this.f32836a.b(new io.reactivex.rxjava3.internal.operators.completable.g(lVar, (Ob.h) this.c, 2));
                break;
            default:
                this.f32836a.b(new io.reactivex.rxjava3.internal.operators.completable.g(lVar, (M8.e) this.c, 3));
                break;
        }
    }
}
