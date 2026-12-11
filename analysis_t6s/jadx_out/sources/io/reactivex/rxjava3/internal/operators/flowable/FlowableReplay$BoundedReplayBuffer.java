package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
abstract class FlowableReplay$BoundedReplayBuffer<T> extends AtomicReference<FlowableReplay$Node> implements v {
    private static final long serialVersionUID = 2346567790059478686L;
    final boolean eagerTruncate;
    long index;
    int size;
    FlowableReplay$Node tail;

    public FlowableReplay$BoundedReplayBuffer(boolean z10) {
        this.eagerTruncate = z10;
        FlowableReplay$Node flowableReplay$Node = new FlowableReplay$Node(null, 0L);
        this.tail = flowableReplay$Node;
        set(flowableReplay$Node);
    }

    public final void addLast(FlowableReplay$Node flowableReplay$Node) {
        this.tail.set(flowableReplay$Node);
        this.tail = flowableReplay$Node;
        this.size++;
    }

    public final void collect(Collection<? super T> collection) {
        FlowableReplay$Node head = getHead();
        while (true) {
            head = head.get();
            if (head == null) {
                return;
            }
            Object objLeaveTransform = leaveTransform(head.value);
            if (NotificationLite.isComplete(objLeaveTransform) || NotificationLite.isError(objLeaveTransform)) {
                return;
            } else {
                collection.add((Object) NotificationLite.getValue(objLeaveTransform));
            }
        }
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.v
    public final void complete() {
        Object objEnterTransform = enterTransform(NotificationLite.complete(), true);
        long j = this.index + 1;
        this.index = j;
        addLast(new FlowableReplay$Node(objEnterTransform, j));
        truncateFinal();
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.v
    public final void error(Throwable th) {
        Object objEnterTransform = enterTransform(NotificationLite.error(th), true);
        long j = this.index + 1;
        this.index = j;
        addLast(new FlowableReplay$Node(objEnterTransform, j));
        truncateFinal();
    }

    public FlowableReplay$Node getHead() {
        return get();
    }

    public boolean hasCompleted() {
        Object obj = this.tail.value;
        return obj != null && NotificationLite.isComplete(leaveTransform(obj));
    }

    public boolean hasError() {
        Object obj = this.tail.value;
        return obj != null && NotificationLite.isError(leaveTransform(obj));
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.v
    public final void next(T t3) {
        Object objEnterTransform = enterTransform(NotificationLite.next(t3), false);
        long j = this.index + 1;
        this.index = j;
        addLast(new FlowableReplay$Node(objEnterTransform, j));
        truncate();
    }

    public final void removeFirst() {
        FlowableReplay$Node flowableReplay$Node = get().get();
        if (flowableReplay$Node == null) {
            throw new IllegalStateException("Empty list!");
        }
        this.size--;
        setFirst(flowableReplay$Node);
    }

    public final void removeSome(int i3) {
        FlowableReplay$Node flowableReplay$Node = get();
        while (i3 > 0) {
            flowableReplay$Node = flowableReplay$Node.get();
            i3--;
            this.size--;
        }
        setFirst(flowableReplay$Node);
        FlowableReplay$Node flowableReplay$Node2 = get();
        if (flowableReplay$Node2.get() == null) {
            this.tail = flowableReplay$Node2;
        }
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.v
    public final void replay(FlowableReplay$InnerSubscription<T> flowableReplay$InnerSubscription) {
        synchronized (flowableReplay$InnerSubscription) {
            try {
                if (flowableReplay$InnerSubscription.emitting) {
                    flowableReplay$InnerSubscription.missed = true;
                    return;
                }
                flowableReplay$InnerSubscription.emitting = true;
                while (true) {
                    long j = flowableReplay$InnerSubscription.get();
                    boolean z10 = j == Long.MAX_VALUE;
                    FlowableReplay$Node head = (FlowableReplay$Node) flowableReplay$InnerSubscription.index();
                    if (head == null) {
                        head = getHead();
                        flowableReplay$InnerSubscription.index = head;
                        com.ugreen.unisdk.h6magic.custom.ota.a.d(flowableReplay$InnerSubscription.totalRequested, head.index);
                    }
                    long j2 = 0;
                    while (j != 0) {
                        if (!flowableReplay$InnerSubscription.isDisposed()) {
                            FlowableReplay$Node flowableReplay$Node = head.get();
                            if (flowableReplay$Node == null) {
                                break;
                            }
                            Object objLeaveTransform = leaveTransform(flowableReplay$Node.value);
                            try {
                                if (NotificationLite.accept(objLeaveTransform, flowableReplay$InnerSubscription.child)) {
                                    flowableReplay$InnerSubscription.index = null;
                                    return;
                                } else {
                                    j2++;
                                    j--;
                                    head = flowableReplay$Node;
                                }
                            } catch (Throwable th) {
                                com.facebook.imagepipeline.nativecode.b.j0(th);
                                flowableReplay$InnerSubscription.index = null;
                                flowableReplay$InnerSubscription.dispose();
                                if (NotificationLite.isError(objLeaveTransform) || NotificationLite.isComplete(objLeaveTransform)) {
                                    com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
                                    return;
                                } else {
                                    flowableReplay$InnerSubscription.child.onError(th);
                                    return;
                                }
                            }
                        } else {
                            flowableReplay$InnerSubscription.index = null;
                            return;
                        }
                    }
                    if (j == 0 && flowableReplay$InnerSubscription.isDisposed()) {
                        flowableReplay$InnerSubscription.index = null;
                        return;
                    }
                    if (j2 != 0) {
                        flowableReplay$InnerSubscription.index = head;
                        if (!z10) {
                            flowableReplay$InnerSubscription.produced(j2);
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

    public final void setFirst(FlowableReplay$Node flowableReplay$Node) {
        if (this.eagerTruncate) {
            FlowableReplay$Node flowableReplay$Node2 = new FlowableReplay$Node(null, flowableReplay$Node.index);
            flowableReplay$Node2.lazySet(flowableReplay$Node.get());
            flowableReplay$Node = flowableReplay$Node2;
        }
        set(flowableReplay$Node);
    }

    public final void trimHead() {
        FlowableReplay$Node flowableReplay$Node = get();
        if (flowableReplay$Node.value != null) {
            FlowableReplay$Node flowableReplay$Node2 = new FlowableReplay$Node(null, 0L);
            flowableReplay$Node2.lazySet(flowableReplay$Node.get());
            set(flowableReplay$Node2);
        }
    }

    public abstract void truncate();

    public void truncateFinal() {
        trimHead();
    }

    public Object leaveTransform(Object obj) {
        return obj;
    }

    public Object enterTransform(Object obj, boolean z10) {
        return obj;
    }
}
