package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class M extends Nb.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ae.b[] f32798b;
    public final p045d6.h c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32799d;

    public M(Ae.b[] bVarArr, p045d6.h hVar, int i3) {
        this.f32798b = bVarArr;
        this.c = hVar;
        this.f32799d = i3;
    }

    @Override // Nb.g
    public final void c(Nb.i iVar) {
        Ae.b[] bVarArr = this.f32798b;
        int length = bVarArr.length;
        if (length == 0) {
            EmptySubscription.complete(iVar);
            return;
        }
        FlowableZip$ZipCoordinator flowableZip$ZipCoordinator = new FlowableZip$ZipCoordinator(iVar, this.c, length, this.f32799d, false);
        iVar.onSubscribe(flowableZip$ZipCoordinator);
        flowableZip$ZipCoordinator.subscribe(bVarArr, length);
    }
}
