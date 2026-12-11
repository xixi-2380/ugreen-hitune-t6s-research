package io.reactivex.rxjava3.internal.operators.observable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h0 extends AbstractC1867a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f32931b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f32932d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h0(Nb.o oVar, Object obj, int i3, int i10) {
        super(oVar);
        this.f32931b = i10;
        this.f32932d = obj;
        this.c = i3;
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        switch (this.f32931b) {
            case 0:
                Ob.h hVar = (Ob.h) this.f32932d;
                Nb.r rVar = this.f32901a;
                if (!com.th3rdwave.safeareacontext.g.b0(tVar, hVar, rVar)) {
                    rVar.subscribe(new ObservableSwitchMap$SwitchMapObserver(tVar, hVar, this.c, false));
                    break;
                }
                break;
            case 1:
                ObservableWindowBoundary$WindowBoundaryMainObserver observableWindowBoundary$WindowBoundaryMainObserver = new ObservableWindowBoundary$WindowBoundaryMainObserver(tVar, this.c);
                tVar.onSubscribe(observableWindowBoundary$WindowBoundaryMainObserver);
                ((Nb.o) this.f32932d).subscribe(observableWindowBoundary$WindowBoundaryMainObserver.boundaryObserver);
                this.f32901a.subscribe(observableWindowBoundary$WindowBoundaryMainObserver);
                break;
            default:
                this.f32901a.subscribe(new ObservableGroupBy$GroupByObserver(tVar, (p045d6.h) this.f32932d, io.reactivex.rxjava3.internal.functions.c.f32731a, this.c, false));
                break;
        }
    }
}
