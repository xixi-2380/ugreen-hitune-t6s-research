package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableReplay$UnboundedReplayBuffer<T> extends ArrayList<Object> implements v {
    private static final long serialVersionUID = 7063189396499112664L;
    volatile int size;

    public FlowableReplay$UnboundedReplayBuffer(int i3) {
        super(i3);
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.v
    public void complete() {
        add(NotificationLite.complete());
        this.size++;
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.v
    public void error(Throwable th) {
        add(NotificationLite.error(th));
        this.size++;
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.v
    public void next(T t3) {
        add(NotificationLite.next(t3));
        this.size++;
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.v
    public void replay(FlowableReplay$InnerSubscription<T> flowableReplay$InnerSubscription) {
        synchronized (flowableReplay$InnerSubscription) {
            try {
                if (flowableReplay$InnerSubscription.emitting) {
                    flowableReplay$InnerSubscription.missed = true;
                    return;
                }
                flowableReplay$InnerSubscription.emitting = true;
                Ae.c cVar = flowableReplay$InnerSubscription.child;
                while (!flowableReplay$InnerSubscription.isDisposed()) {
                    int i3 = this.size;
                    Integer num = (Integer) flowableReplay$InnerSubscription.index();
                    int iIntValue = num != null ? num.intValue() : 0;
                    long j = flowableReplay$InnerSubscription.get();
                    long j2 = j;
                    long j3 = 0;
                    while (j2 != 0 && iIntValue < i3) {
                        Object obj = get(iIntValue);
                        try {
                            if (NotificationLite.accept(obj, cVar) || flowableReplay$InnerSubscription.isDisposed()) {
                                return;
                            }
                            iIntValue++;
                            j2--;
                            j3++;
                        } catch (Throwable th) {
                            com.facebook.imagepipeline.nativecode.b.j0(th);
                            flowableReplay$InnerSubscription.dispose();
                            if (NotificationLite.isError(obj) || NotificationLite.isComplete(obj)) {
                                com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
                                return;
                            } else {
                                cVar.onError(th);
                                return;
                            }
                        }
                    }
                    if (j3 != 0) {
                        flowableReplay$InnerSubscription.index = Integer.valueOf(iIntValue);
                        if (j != Long.MAX_VALUE) {
                            flowableReplay$InnerSubscription.produced(j3);
                        }
                    }
                    synchronized (flowableReplay$InnerSubscription) {
                        try {
                            if (!flowableReplay$InnerSubscription.missed) {
                                flowableReplay$InnerSubscription.emitting = false;
                                return;
                            }
                            flowableReplay$InnerSubscription.missed = false;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
