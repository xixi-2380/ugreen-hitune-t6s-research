package p098h6;

import H4.j;
import Nb.t;
import io.reactivex.rxjava3.disposables.b;
import kotlin.jvm.internal.h;
import p137k8.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30807b;

    public /* synthetic */ f(Object obj, int i3) {
        this.f30806a = i3;
        this.f30807b = obj;
    }

    @Override // Nb.t
    public final void onComplete() {
        switch (this.f30806a) {
            case 0:
                ((g) ((j) this.f30807b).f2433d).c.onComplete();
                break;
            default:
                ((a) this.f30807b).f33774b.onComplete();
                break;
        }
    }

    @Override // Nb.t
    public final void onError(Throwable e10) {
        switch (this.f30806a) {
            case 0:
                ((g) ((j) this.f30807b).f2433d).c.tryOnError(e10);
                break;
            default:
                h.g(e10, "e");
                ((a) this.f30807b).f33774b.tryOnError(e10);
                break;
        }
    }

    @Override // Nb.t
    public final void onNext(Object item) {
        switch (this.f30806a) {
            case 0:
                ((g) ((j) this.f30807b).f2433d).c.onNext(item);
                break;
            default:
                h.g(item, "item");
                ((a) this.f30807b).f33774b.onNext(item);
                break;
        }
    }

    @Override // Nb.t
    public final void onSubscribe(b disposable) {
        switch (this.f30806a) {
            case 0:
                ((g) ((j) this.f30807b).f2433d).c.setDisposable(disposable);
                break;
            default:
                h.g(disposable, "disposable");
                ((a) this.f30807b).f33774b.setDisposable(disposable);
                break;
        }
    }
}
