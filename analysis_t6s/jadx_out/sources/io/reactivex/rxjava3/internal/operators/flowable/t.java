package io.reactivex.rxjava3.internal.operators.flowable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class t extends Nb.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32820b = 13;

    @Override // Nb.g
    public final void c(final Nb.i iVar) {
        boolean z10 = iVar instanceof io.reactivex.rxjava3.operators.a;
        final int i3 = this.f32820b;
        final int i10 = 0;
        if (!z10) {
            iVar.onSubscribe(new FlowableRange$BaseRangeSubscription(iVar, i10, i3) { // from class: io.reactivex.rxjava3.internal.operators.flowable.FlowableRange$RangeSubscription
                private static final long serialVersionUID = 2587302975077663557L;
                final Ae.c downstream;

                {
                    super(i10, i3);
                    this.downstream = iVar;
                }

                @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableRange$BaseRangeSubscription
                public void fastPath() {
                    int i11 = this.end;
                    Ae.c cVar = this.downstream;
                    for (int i12 = this.index; i12 != i11; i12++) {
                        if (this.cancelled) {
                            return;
                        }
                        cVar.onNext(Integer.valueOf(i12));
                    }
                    if (this.cancelled) {
                        return;
                    }
                    cVar.onComplete();
                }

                @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableRange$BaseRangeSubscription
                public void slowPath(long j) {
                    int i11 = this.end;
                    int i12 = this.index;
                    Ae.c cVar = this.downstream;
                    do {
                        long j2 = 0;
                        while (true) {
                            if (j2 == j || i12 == i11) {
                                if (i12 == i11) {
                                    if (this.cancelled) {
                                        return;
                                    }
                                    cVar.onComplete();
                                    return;
                                } else {
                                    j = get();
                                    if (j2 == j) {
                                        break;
                                    }
                                }
                            } else {
                                if (this.cancelled) {
                                    return;
                                }
                                cVar.onNext(Integer.valueOf(i12));
                                j2++;
                                i12++;
                            }
                        }
                        this.index = i12;
                        j = addAndGet(-j2);
                    } while (j != 0);
                }
            });
        } else {
            final io.reactivex.rxjava3.operators.a aVar = (io.reactivex.rxjava3.operators.a) iVar;
            iVar.onSubscribe(new FlowableRange$BaseRangeSubscription(aVar, i10, i3) { // from class: io.reactivex.rxjava3.internal.operators.flowable.FlowableRange$RangeConditionalSubscription
                private static final long serialVersionUID = 2587302975077663557L;
                final io.reactivex.rxjava3.operators.a downstream;

                {
                    super(i10, i3);
                    this.downstream = aVar;
                }

                @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableRange$BaseRangeSubscription
                public void fastPath() {
                    int i11 = this.end;
                    io.reactivex.rxjava3.operators.a aVar2 = this.downstream;
                    for (int i12 = this.index; i12 != i11; i12++) {
                        if (this.cancelled) {
                            return;
                        }
                        aVar2.tryOnNext(Integer.valueOf(i12));
                    }
                    if (this.cancelled) {
                        return;
                    }
                    aVar2.onComplete();
                }

                @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableRange$BaseRangeSubscription
                public void slowPath(long j) {
                    int i11 = this.end;
                    int i12 = this.index;
                    io.reactivex.rxjava3.operators.a aVar2 = this.downstream;
                    do {
                        long j2 = 0;
                        while (true) {
                            if (j2 == j || i12 == i11) {
                                if (i12 == i11) {
                                    if (this.cancelled) {
                                        return;
                                    }
                                    aVar2.onComplete();
                                    return;
                                } else {
                                    j = get();
                                    if (j2 == j) {
                                        break;
                                    }
                                }
                            } else {
                                if (this.cancelled) {
                                    return;
                                }
                                if (aVar2.tryOnNext(Integer.valueOf(i12))) {
                                    j2++;
                                }
                                i12++;
                            }
                        }
                        this.index = i12;
                        j = addAndGet(-j2);
                    } while (j != 0);
                }
            });
        }
    }
}
