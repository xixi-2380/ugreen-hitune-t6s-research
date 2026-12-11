package com.google.common.collect;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class EvictingQueue<E> extends L0 implements Serializable {
    private static final long serialVersionUID = 0;
    private final Queue<E> delegate;
    final int maxSize;

    private EvictingQueue(int i3) {
        com.google.common.base.y.e(i3, "maxSize (%s) must >= 0", i3 >= 0);
        this.delegate = new ArrayDeque(i3);
        this.maxSize = i3;
    }

    public static <E> EvictingQueue<E> create(int i3) {
        return new EvictingQueue<>(i3);
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public boolean add(E e10) {
        e10.getClass();
        if (this.maxSize == 0) {
            return true;
        }
        if (size() == this.maxSize) {
            this.delegate.remove();
        }
        this.delegate.add(e10);
        return true;
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        int size = collection.size();
        if (size < this.maxSize) {
            return standardAddAll(collection);
        }
        clear();
        int i3 = size - this.maxSize;
        com.google.common.base.y.g(i3 >= 0, "number to skip cannot be negative");
        return AbstractC1187a2.g(new G1(collection, i3), this);
    }

    @Override // java.util.Queue
    public boolean offer(E e10) {
        return add(e10);
    }

    public int remainingCapacity() {
        return this.maxSize - size();
    }

    @Override // com.google.common.collect.E0, java.util.Collection
    public Object[] toArray() {
        return super.toArray();
    }

    @Override // com.google.common.collect.E0, com.google.common.collect.K0
    public Queue<E> delegate() {
        return this.delegate;
    }
}
