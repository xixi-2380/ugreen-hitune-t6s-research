package io.netty.util.internal.shaded.org.jctools.queues;

import io.netty.util.internal.shaded.org.jctools.util.Pow2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class MpscChunkedArrayQueue<E> extends MpscChunkedArrayQueueColdProducerFields<E> {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    long f32690p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    long f32691p1;
    long p10;
    long p11;
    long p12;
    long p13;
    long p14;
    long p15;
    long p16;
    long p17;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    long f32692p2;
    long p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    long f32693p4;

    /* JADX INFO: renamed from: p5, reason: collision with root package name */
    long f32694p5;

    /* JADX INFO: renamed from: p6, reason: collision with root package name */
    long f32695p6;

    /* JADX INFO: renamed from: p7, reason: collision with root package name */
    long f32696p7;

    public MpscChunkedArrayQueue(int i3) {
        super(Math.max(2, Math.min(1024, Pow2.roundToPowerOfTwo(i3 / 8))), i3);
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue
    public long availableInQueue(long j, long j2) {
        return this.maxQueueCapacity - (j - j2);
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue, io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue
    public int capacity() {
        return (int) (this.maxQueueCapacity / 2);
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue
    public int getNextBufferSize(E[] eArr) {
        return LinkedArrayQueueUtil.length(eArr);
    }

    public MpscChunkedArrayQueue(int i3, int i10) {
        super(i3, i10);
    }

    @Override // io.netty.util.internal.shaded.org.jctools.queues.BaseMpscLinkedArrayQueue
    public long getCurrentBufferCapacity(long j) {
        return j;
    }
}
