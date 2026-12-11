package io.reactivex.rxjava3.internal.operators.flowable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableRangeLong$RangeConditionalSubscription extends FlowableRangeLong$BaseRangeSubscription {
    private static final long serialVersionUID = 2587302975077663557L;
    final io.reactivex.rxjava3.operators.a downstream;

    public FlowableRangeLong$RangeConditionalSubscription(io.reactivex.rxjava3.operators.a aVar, long j, long j2) {
        super(j, j2);
        this.downstream = aVar;
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableRangeLong$BaseRangeSubscription
    public void fastPath() {
        long j = this.end;
        io.reactivex.rxjava3.operators.a aVar = this.downstream;
        for (long j2 = this.index; j2 != j; j2++) {
            if (this.cancelled) {
                return;
            }
            aVar.tryOnNext(Long.valueOf(j2));
        }
        if (this.cancelled) {
            return;
        }
        aVar.onComplete();
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableRangeLong$BaseRangeSubscription
    public void slowPath(long j) {
        long j2 = this.end;
        long j3 = this.index;
        io.reactivex.rxjava3.operators.a aVar = this.downstream;
        do {
            long j9 = 0;
            while (true) {
                if (j9 == j || j3 == j2) {
                    if (j3 == j2) {
                        if (this.cancelled) {
                            return;
                        }
                        aVar.onComplete();
                        return;
                    } else {
                        j = get();
                        if (j9 == j) {
                            break;
                        }
                    }
                } else {
                    if (this.cancelled) {
                        return;
                    }
                    if (aVar.tryOnNext(Long.valueOf(j3))) {
                        j9++;
                    }
                    j3++;
                }
            }
            this.index = j3;
            j = addAndGet(-j9);
        } while (j != 0);
    }
}
