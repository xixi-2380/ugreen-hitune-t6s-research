package O8;

import Nb.A;
import Nb.y;
import io.reactivex.rxjava3.internal.operators.observable.C1891z;
import io.reactivex.rxjava3.internal.operators.observable.M;
import io.reactivex.rxjava3.internal.operators.observable.e0;
import io.reactivex.rxjava3.internal.operators.observable.i0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3915b;

    public /* synthetic */ e(Object obj, int i3) {
        this.f3914a = i3;
        this.f3915b = obj;
    }

    @Override // Nb.y
    public final void f(A a2) {
        switch (this.f3914a) {
            case 0:
                ((io.reactivex.rxjava3.internal.operators.single.d) this.f3915b).e(new org.bouncycastle.jcajce.util.a(8, this, a2));
                break;
            case 1:
                ((i0) this.f3915b).subscribe(new M(a2));
                break;
            default:
                ((C1891z) this.f3915b).subscribe(new e0(a2));
                break;
        }
    }
}
