package io.reactivex.rxjava3.internal.operators.flowable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o extends Nb.g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f32815d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f32816b;
    public final FlowableGroupBy$State c;

    public o(Object obj, FlowableGroupBy$State flowableGroupBy$State) {
        this.f32816b = obj;
        this.c = flowableGroupBy$State;
    }

    @Override // Nb.g
    public final void c(Nb.i iVar) {
        this.c.subscribe(iVar);
    }
}
