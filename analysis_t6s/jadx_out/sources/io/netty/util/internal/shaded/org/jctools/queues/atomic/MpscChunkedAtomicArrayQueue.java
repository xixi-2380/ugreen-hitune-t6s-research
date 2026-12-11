package io.netty.util.internal.shaded.org.jctools.queues.atomic;

import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class MpscChunkedAtomicArrayQueue<E> extends MpscChunkedAtomicArrayQueueColdProducerFields<E> {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    long f32711p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    long f32712p1;
    long p10;
    long p11;
    long p12;
    long p13;
    long p14;
    long p15;
    long p16;
    long p17;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    long f32713p2;
    long p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    long f32714p4;

    /* JADX INFO: renamed from: p5, reason: collision with root package name */
    long f32715p5;

    /* JADX INFO: renamed from: p6, reason: collision with root package name */
    long f32716p6;

    /* JADX INFO: renamed from: p7, reason: collision with root package name */
    long f32717p7;

    public MpscChunkedAtomicArrayQueue(int i3) {
        super(Math.max(2, Math.min(1024, Pow2.roundToPowerOfTwo(i3 / 8))), i3);
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseMpscLinkedAtomicArrayQueue
    public long availableInQueue(long j, long j2) {
        return this.maxQueueCapacity - (j - j2);
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseMpscLinkedAtomicArrayQueue, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public int capacity() {
        return (int) (this.maxQueueCapacity / 2);
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseMpscLinkedAtomicArrayQueue
    public int getNextBufferSize(AtomicReferenceArray<E> atomicReferenceArray) {
        return LinkedAtomicArrayQueueUtil.length(atomicReferenceArray);
    }

    public MpscChunkedAtomicArrayQueue(int i3, int i10) {
        super(i3, i10);
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.atomic.BaseMpscLinkedAtomicArrayQueue
    public long getCurrentBufferCapacity(long j) {
        return j;
    }
}
