package io.netty.util.internal;

import io.netty.util.internal.PriorityQueueNode;
import java.util.AbstractQueue;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class DefaultPriorityQueue<T extends PriorityQueueNode> extends AbstractQueue<T> implements PriorityQueue<T> {
    private static final PriorityQueueNode[] EMPTY_ARRAY = new PriorityQueueNode[0];
    private final Comparator<T> comparator;
    private T[] queue;
    private int size;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final class PriorityQueueIterator implements Iterator<T> {
        private int index;

        private PriorityQueueIterator() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.index < DefaultPriorityQueue.this.size;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.index >= DefaultPriorityQueue.this.size) {
                throw new NoSuchElementException();
            }
            PriorityQueueNode[] priorityQueueNodeArr = DefaultPriorityQueue.this.queue;
            int i3 = this.index;
            this.index = i3 + 1;
            return (T) priorityQueueNodeArr[i3];
        }
    }

    public DefaultPriorityQueue(Comparator<T> comparator, int i3) {
        this.comparator = (Comparator) ObjectUtil.checkNotNull(comparator, "comparator");
        this.queue = (T[]) (i3 != 0 ? new PriorityQueueNode[i3] : EMPTY_ARRAY);
    }

    private void bubbleDown(int i3, T t3) {
        int i10 = this.size >>> 1;
        while (i3 < i10) {
            int i11 = i3 << 1;
            int i12 = i11 + 1;
            T[] tArr = this.queue;
            T t8 = tArr[i12];
            int i13 = i11 + 2;
            if (i13 >= this.size || this.comparator.compare(t8, tArr[i13]) <= 0) {
                i13 = i12;
            } else {
                t8 = this.queue[i13];
            }
            if (this.comparator.compare(t3, t8) <= 0) {
                break;
            }
            this.queue[i3] = t8;
            t8.priorityQueueIndex(this, i3);
            i3 = i13;
        }
        this.queue[i3] = t3;
        t3.priorityQueueIndex(this, i3);
    }

    private void bubbleUp(int i3, T t3) {
        while (i3 > 0) {
            int i10 = (i3 - 1) >>> 1;
            T t8 = this.queue[i10];
            if (this.comparator.compare(t3, t8) >= 0) {
                break;
            }
            this.queue[i3] = t8;
            t8.priorityQueueIndex(this, i3);
            i3 = i10;
        }
        this.queue[i3] = t3;
        t3.priorityQueueIndex(this, i3);
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        for (int i3 = 0; i3 < this.size; i3++) {
            T t3 = this.queue[i3];
            if (t3 != null) {
                t3.priorityQueueIndex(this, -1);
                this.queue[i3] = null;
            }
        }
        this.size = 0;
    }

    @Override // io.netty.util.internal.PriorityQueue
    public void clearIgnoringIndexes() {
        this.size = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        if (!(obj instanceof PriorityQueueNode)) {
            return false;
        }
        PriorityQueueNode priorityQueueNode = (PriorityQueueNode) obj;
        return contains(priorityQueueNode, priorityQueueNode.priorityQueueIndex(this));
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.size == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<T> iterator() {
        return new PriorityQueueIterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        try {
            return removeTyped((PriorityQueueNode) obj);
        } catch (ClassCastException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return Arrays.copyOf(this.queue, this.size);
    }

    @Override // io.netty.util.internal.PriorityQueue
    public boolean containsTyped(T t3) {
        return contains(t3, t3.priorityQueueIndex(this));
    }

    @Override // java.util.Queue
    public boolean offer(T t3) {
        if (t3.priorityQueueIndex(this) != -1) {
            throw new IllegalArgumentException("e.priorityQueueIndex(): " + t3.priorityQueueIndex(this) + " (expected: -1) + e: " + t3);
        }
        int i3 = this.size;
        T[] tArr = this.queue;
        if (i3 >= tArr.length) {
            this.queue = (T[]) ((PriorityQueueNode[]) Arrays.copyOf(tArr, tArr.length + (tArr.length < 64 ? tArr.length + 2 : tArr.length >>> 1)));
        }
        int i10 = this.size;
        this.size = i10 + 1;
        bubbleUp(i10, t3);
        return true;
    }

    @Override // java.util.Queue
    public T peek() {
        if (this.size == 0) {
            return null;
        }
        return this.queue[0];
    }

    @Override // java.util.Queue
    public T poll() {
        if (this.size == 0) {
            return null;
        }
        T t3 = this.queue[0];
        t3.priorityQueueIndex(this, -1);
        T[] tArr = this.queue;
        int i3 = this.size - 1;
        this.size = i3;
        T t8 = tArr[i3];
        tArr[i3] = null;
        if (i3 != 0) {
            bubbleDown(0, t8);
        }
        return t3;
    }

    @Override // io.netty.util.internal.PriorityQueue
    public void priorityChanged(T t3) {
        int iPriorityQueueIndex = t3.priorityQueueIndex(this);
        if (contains(t3, iPriorityQueueIndex)) {
            if (iPriorityQueueIndex == 0) {
                bubbleDown(iPriorityQueueIndex, t3);
                return;
            }
            if (this.comparator.compare(t3, this.queue[(iPriorityQueueIndex - 1) >>> 1]) < 0) {
                bubbleUp(iPriorityQueueIndex, t3);
            } else {
                bubbleDown(iPriorityQueueIndex, t3);
            }
        }
    }

    @Override // io.netty.util.internal.PriorityQueue
    public boolean removeTyped(T t3) {
        int iPriorityQueueIndex = t3.priorityQueueIndex(this);
        if (!contains(t3, iPriorityQueueIndex)) {
            return false;
        }
        t3.priorityQueueIndex(this, -1);
        int i3 = this.size - 1;
        this.size = i3;
        if (i3 == 0 || i3 == iPriorityQueueIndex) {
            this.queue[iPriorityQueueIndex] = null;
            return true;
        }
        T[] tArr = this.queue;
        T t8 = tArr[i3];
        tArr[iPriorityQueueIndex] = t8;
        tArr[i3] = null;
        if (this.comparator.compare(t3, t8) < 0) {
            bubbleDown(iPriorityQueueIndex, t8);
        } else {
            bubbleUp(iPriorityQueueIndex, t8);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <X> X[] toArray(X[] xArr) {
        int length = xArr.length;
        int i3 = this.size;
        if (length < i3) {
            return (X[]) Arrays.copyOf(this.queue, i3, xArr.getClass());
        }
        System.arraycopy(this.queue, 0, xArr, 0, i3);
        int length2 = xArr.length;
        int i10 = this.size;
        if (length2 > i10) {
            xArr[i10] = null;
        }
        return xArr;
    }

    private boolean contains(PriorityQueueNode priorityQueueNode, int i3) {
        return i3 >= 0 && i3 < this.size && priorityQueueNode.equals(this.queue[i3]);
    }
}
