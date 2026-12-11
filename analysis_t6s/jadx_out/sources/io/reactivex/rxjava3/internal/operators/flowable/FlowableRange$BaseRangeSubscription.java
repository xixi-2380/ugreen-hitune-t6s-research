package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
abstract class FlowableRange$BaseRangeSubscription extends BasicQueueSubscription<Integer> {
    private static final long serialVersionUID = -2252972430506210021L;
    volatile boolean cancelled;
    final int end;
    int index;

    public FlowableRange$BaseRangeSubscription(int i3, int i10) {
        this.index = i3;
        this.end = i10;
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription, Ae.d
    public final void cancel() {
        this.cancelled = true;
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription, io.reactivex.rxjava3.operators.g
    public final void clear() {
        this.index = this.end;
    }

    public abstract void fastPath();

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription, io.reactivex.rxjava3.operators.g
    public final boolean isEmpty() {
        return this.index == this.end;
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription, Ae.d
    public final void request(long j) {
        if (SubscriptionHelper.validate(j) && com.ugreen.unisdk.h6magic.custom.ota.a.d(this, j) == 0) {
            if (j == Long.MAX_VALUE) {
                fastPath();
            } else {
                slowPath(j);
            }
        }
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription, io.reactivex.rxjava3.operators.c
    public final int requestFusion(int i3) {
        return i3 & 1;
    }

    public abstract void slowPath(long j);

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription, io.reactivex.rxjava3.operators.g
    public final Integer poll() {
        int i3 = this.index;
        if (i3 == this.end) {
            return null;
        }
        this.index = i3 + 1;
        return Integer.valueOf(i3);
    }
}
