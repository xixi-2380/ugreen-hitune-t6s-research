package p098h6;

import Nb.p;
import com.polidea.rxandroidble3.exceptions.BleException;
import io.reactivex.rxjava3.observers.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f30799b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d(Object obj, int i3) {
        this.f30799b = i3;
        this.c = obj;
    }

    @Override // Nb.t
    public final void onComplete() {
        switch (this.f30799b) {
            case 0:
                break;
            default:
                ((p) this.c).onComplete();
                break;
        }
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        switch (this.f30799b) {
            case 0:
                break;
            default:
                ((p) this.c).tryOnError(th);
                break;
        }
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        switch (this.f30799b) {
            case 0:
                ((e) this.c).d((BleException) obj);
                break;
            default:
                ((p) this.c).onNext(obj);
                break;
        }
    }

    private final void a() {
    }

    private final void b(Throwable th) {
    }
}
