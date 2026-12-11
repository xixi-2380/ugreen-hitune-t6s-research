package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class FlowableReplay$SizeAndTimeBoundReplayBuffer<T> extends FlowableReplay$BoundedReplayBuffer<T> {
    private static final long serialVersionUID = 3457957419649567404L;
    final int limit;
    final long maxAge;
    final Nb.x scheduler;
    final TimeUnit unit;

    public FlowableReplay$SizeAndTimeBoundReplayBuffer(int i3, long j, TimeUnit timeUnit, Nb.x xVar, boolean z10) {
        super(z10);
        this.scheduler = xVar;
        this.limit = i3;
        this.maxAge = j;
        this.unit = timeUnit;
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableReplay$BoundedReplayBuffer
    public Object enterTransform(Object obj, boolean z10) {
        long jA;
        if (z10) {
            jA = Long.MAX_VALUE;
        } else {
            Nb.x xVar = this.scheduler;
            TimeUnit timeUnit = this.unit;
            xVar.getClass();
            jA = Nb.x.a(timeUnit);
        }
        return new io.reactivex.rxjava3.schedulers.h(jA, this.unit, obj);
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableReplay$BoundedReplayBuffer
    public FlowableReplay$Node getHead() {
        FlowableReplay$Node flowableReplay$Node;
        Nb.x xVar = this.scheduler;
        TimeUnit timeUnit = this.unit;
        xVar.getClass();
        long jA = Nb.x.a(timeUnit) - this.maxAge;
        FlowableReplay$Node flowableReplay$Node2 = get();
        FlowableReplay$Node flowableReplay$Node3 = flowableReplay$Node2.get();
        while (true) {
            FlowableReplay$Node flowableReplay$Node4 = flowableReplay$Node3;
            flowableReplay$Node = flowableReplay$Node2;
            flowableReplay$Node2 = flowableReplay$Node4;
            if (flowableReplay$Node2 == null) {
                break;
            }
            io.reactivex.rxjava3.schedulers.h hVar = (io.reactivex.rxjava3.schedulers.h) flowableReplay$Node2.value;
            if (NotificationLite.isComplete(hVar.f33113a) || NotificationLite.isError(hVar.f33113a) || hVar.f33114b > jA) {
                break;
            }
            flowableReplay$Node3 = flowableReplay$Node2.get();
        }
        return flowableReplay$Node;
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableReplay$BoundedReplayBuffer
    public Object leaveTransform(Object obj) {
        return ((io.reactivex.rxjava3.schedulers.h) obj).f33113a;
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableReplay$BoundedReplayBuffer
    public void truncate() {
        FlowableReplay$Node flowableReplay$Node;
        Nb.x xVar = this.scheduler;
        TimeUnit timeUnit = this.unit;
        xVar.getClass();
        long jA = Nb.x.a(timeUnit) - this.maxAge;
        FlowableReplay$Node flowableReplay$Node2 = get();
        FlowableReplay$Node flowableReplay$Node3 = flowableReplay$Node2.get();
        int i3 = 0;
        while (true) {
            FlowableReplay$Node flowableReplay$Node4 = flowableReplay$Node3;
            flowableReplay$Node = flowableReplay$Node2;
            flowableReplay$Node2 = flowableReplay$Node4;
            int i10 = this.size;
            if (i10 > 1) {
                if (i10 <= this.limit) {
                    if (((io.reactivex.rxjava3.schedulers.h) flowableReplay$Node2.value).f33114b > jA) {
                        break;
                    }
                    i3++;
                    this.size = i10 - 1;
                    flowableReplay$Node3 = flowableReplay$Node2.get();
                } else {
                    i3++;
                    this.size = i10 - 1;
                    flowableReplay$Node3 = flowableReplay$Node2.get();
                }
            } else {
                break;
            }
        }
        if (i3 != 0) {
            setFirst(flowableReplay$Node);
        }
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableReplay$BoundedReplayBuffer
    public void truncateFinal() {
        FlowableReplay$Node flowableReplay$Node;
        Nb.x xVar = this.scheduler;
        TimeUnit timeUnit = this.unit;
        xVar.getClass();
        long jA = Nb.x.a(timeUnit) - this.maxAge;
        FlowableReplay$Node flowableReplay$Node2 = get();
        FlowableReplay$Node flowableReplay$Node3 = flowableReplay$Node2.get();
        int i3 = 0;
        while (true) {
            FlowableReplay$Node flowableReplay$Node4 = flowableReplay$Node3;
            flowableReplay$Node = flowableReplay$Node2;
            flowableReplay$Node2 = flowableReplay$Node4;
            int i10 = this.size;
            if (i10 <= 1 || ((io.reactivex.rxjava3.schedulers.h) flowableReplay$Node2.value).f33114b > jA) {
                break;
            }
            i3++;
            this.size = i10 - 1;
            flowableReplay$Node3 = flowableReplay$Node2.get();
        }
        if (i3 != 0) {
            setFirst(flowableReplay$Node);
        }
    }
}
