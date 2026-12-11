package p045d6;

import Ob.a;
import com.ugreen.aiaudio.vendor.joygem.s;
import io.reactivex.rxjava3.internal.observers.LambdaObserver;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30049b;

    public /* synthetic */ g(Object obj, int i3) {
        this.f30048a = i3;
        this.f30049b = obj;
    }

    @Override // Ob.a
    public final void run() {
        switch (this.f30048a) {
            case 0:
                ((LambdaObserver) this.f30049b).dispose();
                break;
            default:
                ((s) this.f30049b).b();
                break;
        }
    }
}
