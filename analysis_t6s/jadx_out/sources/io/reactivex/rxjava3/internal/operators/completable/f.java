package io.reactivex.rxjava3.internal.operators.completable;

import Nb.AbstractC0241a;
import Nb.InterfaceC0243c;
import Nb.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends AbstractC0241a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0241a f32762b;
    public final x c;

    public /* synthetic */ f(AbstractC0241a abstractC0241a, x xVar, int i3) {
        this.f32761a = i3;
        this.f32762b = abstractC0241a;
        this.c = xVar;
    }

    @Override // Nb.AbstractC0241a
    public final void h(InterfaceC0243c interfaceC0243c) {
        switch (this.f32761a) {
            case 0:
                this.f32762b.g(new CompletableObserveOn$ObserveOnCompletableObserver(interfaceC0243c, this.c));
                break;
            default:
                CompletableSubscribeOn$SubscribeOnObserver completableSubscribeOn$SubscribeOnObserver = new CompletableSubscribeOn$SubscribeOnObserver(interfaceC0243c, this.f32762b);
                interfaceC0243c.onSubscribe(completableSubscribeOn$SubscribeOnObserver);
                completableSubscribeOn$SubscribeOnObserver.task.replace(this.c.c(completableSubscribeOn$SubscribeOnObserver));
                break;
        }
    }
}
