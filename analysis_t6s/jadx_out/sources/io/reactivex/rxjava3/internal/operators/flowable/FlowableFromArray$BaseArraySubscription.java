package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
abstract class FlowableFromArray$BaseArraySubscription<T> extends BasicQueueSubscription<T> {
    private static final long serialVersionUID = -2252972430506210021L;
    final T[] array;
    volatile boolean cancelled;
    int index;

    public FlowableFromArray$BaseArraySubscription(T[] tArr) {
        this.array = tArr;
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription, Ae.d
    public final void cancel() {
        this.cancelled = true;
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription, io.reactivex.rxjava3.operators.g
    public final void clear() {
        this.index = this.array.length;
    }

    public abstract void fastPath();

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription, io.reactivex.rxjava3.operators.g
    public final boolean isEmpty() {
        return this.index == this.array.length;
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicQueueSubscription, io.reactivex.rxjava3.operators.g
    public final T poll() {
        int i3 = this.index;
        T[] tArr = this.array;
        if (i3 == tArr.length) {
            return null;
        }
        this.index = i3 + 1;
        T t3 = tArr[i3];
        Objects.requireNonNull(t3, "array element is null");
        return t3;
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
}
