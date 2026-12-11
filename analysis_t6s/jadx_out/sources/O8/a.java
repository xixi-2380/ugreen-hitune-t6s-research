package O8;

import Nb.AbstractC0241a;
import Nb.InterfaceC0243c;
import io.reactivex.rxjava3.internal.operators.observable.C1888w;
import p056e1.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends AbstractC0241a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3906b;

    public /* synthetic */ a(Object obj, int i3) {
        this.f3905a = i3;
        this.f3906b = obj;
    }

    @Override // Nb.AbstractC0241a
    public final void h(InterfaceC0243c interfaceC0243c) {
        switch (this.f3905a) {
            case 0:
                ((io.reactivex.rxjava3.internal.operators.completable.c) this.f3906b).g(new h(7, this, interfaceC0243c));
                break;
            default:
                ((C1888w) this.f3906b).b(new io.reactivex.rxjava3.internal.operators.maybe.h(interfaceC0243c));
                break;
        }
    }
}
