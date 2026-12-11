package io.reactivex.rxjava3.internal.operators.completable;

import Nb.AbstractC0241a;
import Nb.InterfaceC0243c;
import io.reactivex.rxjava3.internal.operators.observable.J;
import p045d6.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends AbstractC0241a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0241a f32755b;
    public final Object c;

    public /* synthetic */ a(AbstractC0241a abstractC0241a, Object obj, int i3) {
        this.f32754a = i3;
        this.f32755b = abstractC0241a;
        this.c = obj;
    }

    @Override // Nb.AbstractC0241a
    public final void h(InterfaceC0243c interfaceC0243c) {
        switch (this.f32754a) {
            case 0:
                this.f32755b.g(new CompletableAndThenCompletable$SourceObserver(interfaceC0243c, (Nb.e) this.c));
                break;
            case 1:
                this.f32755b.g(new CompletableDoFinally$DoFinallyObserver(interfaceC0243c, (Q8.b) this.c));
                break;
            case 2:
                CompletableResumeNext$ResumeNextObserver completableResumeNext$ResumeNextObserver = new CompletableResumeNext$ResumeNextObserver(interfaceC0243c, (q) this.c);
                interfaceC0243c.onSubscribe(completableResumeNext$ResumeNextObserver);
                ((J) this.f32755b).g(completableResumeNext$ResumeNextObserver);
                break;
            default:
                this.f32755b.g(new p095h3.c(18, this, interfaceC0243c));
                break;
        }
    }
}
