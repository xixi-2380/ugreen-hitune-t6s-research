package io.netty.util.internal.shaded.org.jctools.queues.atomic;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class LinkedAtomicArrayQueueUtil {
    private LinkedAtomicArrayQueueUtil() {
    }

    public static <E> AtomicReferenceArray<E> allocate(int i3) {
        return new AtomicReferenceArray<>(i3);
    }

    public static int calcElementOffset(long j, long j2) {
        return (int) (j & j2);
    }

    public static int length(AtomicReferenceArray<?> atomicReferenceArray) {
        return atomicReferenceArray.length();
    }

    public static <E> E lpElement(AtomicReferenceArray<E> atomicReferenceArray, int i3) {
        return (E) AtomicReferenceArrayQueue.lpElement(atomicReferenceArray, i3);
    }

    public static <E> E lvElement(AtomicReferenceArray<E> atomicReferenceArray, int i3) {
        return (E) AtomicReferenceArrayQueue.lvElement(atomicReferenceArray, i3);
    }

    public static int modifiedCalcElementOffset(long j, long j2) {
        return ((int) (j & j2)) >> 1;
    }

    public static int nextArrayOffset(AtomicReferenceArray<?> atomicReferenceArray) {
        return length(atomicReferenceArray) - 1;
    }

    public static <E> void soElement(AtomicReferenceArray atomicReferenceArray, int i3, Object obj) {
        atomicReferenceArray.lazySet(i3, obj);
    }

    public static <E> void spElement(AtomicReferenceArray<E> atomicReferenceArray, int i3, E e10) {
        AtomicReferenceArrayQueue.spElement(atomicReferenceArray, i3, e10);
    }

    public static <E> void svElement(AtomicReferenceArray<E> atomicReferenceArray, int i3, E e10) {
        AtomicReferenceArrayQueue.svElement(atomicReferenceArray, i3, e10);
    }
}
