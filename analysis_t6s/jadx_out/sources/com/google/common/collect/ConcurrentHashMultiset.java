package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class ConcurrentHashMultiset<E> extends E implements Serializable {
    private static final long serialVersionUID = 1;
    private final transient ConcurrentMap<E, AtomicInteger> countMap;

    public ConcurrentHashMultiset(ConcurrentMap<E, AtomicInteger> concurrentMap) {
        com.google.common.base.y.i(concurrentMap.isEmpty(), "the backing map (%s) must be empty", concurrentMap);
        this.countMap = concurrentMap;
    }

    public static <E> ConcurrentHashMultiset<E> create() {
        return new ConcurrentHashMultiset<>(new ConcurrentHashMap());
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Object object = objectInputStream.readObject();
        Objects.requireNonNull(object);
        AbstractC1284u0.f21966a.a(this, (ConcurrentMap) object);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private List<E> snapshot() {
        int size = size();
        AbstractC1187a2.o(size, "arraySize");
        ArrayList arrayList = new ArrayList(com.google.common.primitives.h.h(((long) size) + 5 + ((long) (size / 10))));
        for (InterfaceC1203d3 interfaceC1203d3 : entrySet()) {
            Object element = interfaceC1203d3.getElement();
            for (int count = interfaceC1203d3.getCount(); count > 0; count--) {
                arrayList.add(element);
            }
        }
        return arrayList;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.countMap);
    }

    @Override // com.google.common.collect.E, com.google.common.collect.InterfaceC1208e3
    public int add(E e10, int i3) {
        AtomicInteger atomicIntegerPutIfAbsent;
        int i10;
        AtomicInteger atomicInteger;
        int i11;
        e10.getClass();
        if (i3 == 0) {
            return count(e10);
        }
        AbstractC1187a2.q(i3, "occurrences");
        do {
            atomicIntegerPutIfAbsent = (AtomicInteger) AbstractC1187a2.a0(e10, this.countMap);
            if (atomicIntegerPutIfAbsent == null && (atomicIntegerPutIfAbsent = this.countMap.putIfAbsent(e10, new AtomicInteger(i3))) == null) {
                return 0;
            }
            do {
                i10 = atomicIntegerPutIfAbsent.get();
                if (i10 == 0) {
                    atomicInteger = new AtomicInteger(i3);
                    if (this.countMap.putIfAbsent(e10, atomicInteger) == null) {
                        break;
                    }
                } else {
                    long j = ((long) i10) + ((long) i3);
                    i11 = (int) j;
                    try {
                        p289y3.a.k(i10, i3, "checkedAdd", j == ((long) i11));
                    } catch (ArithmeticException unused) {
                        throw new IllegalArgumentException(androidx.appcompat.widget.d1.k(i3, i10, "Overflow adding ", " occurrences to a count of "));
                    }
                }
            } while (!atomicIntegerPutIfAbsent.compareAndSet(i10, i11));
            return i10;
        } while (!this.countMap.replace(e10, atomicIntegerPutIfAbsent, atomicInteger));
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.countMap.clear();
    }

    @Override // com.google.common.collect.E, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    public int count(Object obj) {
        AtomicInteger atomicInteger = (AtomicInteger) AbstractC1187a2.a0(obj, this.countMap);
        if (atomicInteger == null) {
            return 0;
        }
        return atomicInteger.get();
    }

    @Override // com.google.common.collect.E
    public Set<E> createElementSet() {
        return new C1199d(this.countMap.keySet(), 1);
    }

    @Override // com.google.common.collect.E
    @Deprecated
    public Set<InterfaceC1203d3> createEntrySet() {
        return new C1279t0(this);
    }

    @Override // com.google.common.collect.E
    public int distinctElements() {
        return this.countMap.size();
    }

    @Override // com.google.common.collect.E
    public Iterator<E> elementIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.E, com.google.common.collect.InterfaceC1208e3
    public /* bridge */ /* synthetic */ Set elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.E
    public Iterator<InterfaceC1203d3> entryIterator() {
        return new C1274s0(this, new C1269r0(this));
    }

    @Override // com.google.common.collect.E, com.google.common.collect.InterfaceC1208e3
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.E, java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.countMap.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return AbstractC1187a2.J(this);
    }

    @Override // com.google.common.collect.InterfaceC1208e3
    public int remove(Object obj, int i3) {
        int i10;
        int iMax;
        if (i3 == 0) {
            return count(obj);
        }
        AbstractC1187a2.q(i3, "occurrences");
        AtomicInteger atomicInteger = (AtomicInteger) AbstractC1187a2.a0(obj, this.countMap);
        if (atomicInteger == null) {
            return 0;
        }
        do {
            i10 = atomicInteger.get();
            if (i10 == 0) {
                return 0;
            }
            iMax = Math.max(0, i10 - i3);
        } while (!atomicInteger.compareAndSet(i10, iMax));
        if (iMax == 0) {
            this.countMap.remove(obj, atomicInteger);
        }
        return i10;
    }

    public boolean removeExactly(Object obj, int i3) {
        int i10;
        int i11;
        if (i3 == 0) {
            return true;
        }
        AbstractC1187a2.q(i3, "occurrences");
        AtomicInteger atomicInteger = (AtomicInteger) AbstractC1187a2.a0(obj, this.countMap);
        if (atomicInteger == null) {
            return false;
        }
        do {
            i10 = atomicInteger.get();
            if (i10 < i3) {
                return false;
            }
            i11 = i10 - i3;
        } while (!atomicInteger.compareAndSet(i10, i11));
        if (i11 == 0) {
            this.countMap.remove(obj, atomicInteger);
        }
        return true;
    }

    @Override // com.google.common.collect.E, com.google.common.collect.InterfaceC1208e3
    public int setCount(E e10, int i3) {
        AtomicInteger atomicIntegerPutIfAbsent;
        AtomicInteger atomicInteger;
        e10.getClass();
        AbstractC1187a2.o(i3, "count");
        do {
            atomicIntegerPutIfAbsent = (AtomicInteger) AbstractC1187a2.a0(e10, this.countMap);
            if (atomicIntegerPutIfAbsent == null && (i3 == 0 || (atomicIntegerPutIfAbsent = this.countMap.putIfAbsent(e10, new AtomicInteger(i3))) == null)) {
                return 0;
            }
            while (true) {
                int i10 = atomicIntegerPutIfAbsent.get();
                if (i10 == 0) {
                    break;
                }
                if (atomicIntegerPutIfAbsent.compareAndSet(i10, i3)) {
                    if (i3 == 0) {
                        this.countMap.remove(e10, atomicIntegerPutIfAbsent);
                    }
                    return i10;
                }
            }
            if (i3 == 0) {
                return 0;
            }
            atomicInteger = new AtomicInteger(i3);
            if (this.countMap.putIfAbsent(e10, atomicInteger) == null) {
                return 0;
            }
        } while (!this.countMap.replace(e10, atomicIntegerPutIfAbsent, atomicInteger));
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        Iterator<AtomicInteger> it = this.countMap.values().iterator();
        long j = 0;
        while (it.hasNext()) {
            j += (long) it.next().get();
        }
        return com.google.common.primitives.h.h(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return snapshot().toArray();
    }

    public static <E> ConcurrentHashMultiset<E> create(Iterable<? extends E> iterable) {
        ConcurrentHashMultiset<E> concurrentHashMultisetCreate = create();
        AbstractC1187a2.g(iterable, concurrentHashMultisetCreate);
        return concurrentHashMultisetCreate;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) snapshot().toArray(tArr);
    }

    public static <E> ConcurrentHashMultiset<E> create(ConcurrentMap<E, AtomicInteger> concurrentMap) {
        return new ConcurrentHashMultiset<>(concurrentMap);
    }

    @Override // com.google.common.collect.E, com.google.common.collect.InterfaceC1208e3
    public boolean setCount(E e10, int i3, int i10) {
        e10.getClass();
        AbstractC1187a2.o(i3, "oldCount");
        AbstractC1187a2.o(i10, "newCount");
        AtomicInteger atomicInteger = (AtomicInteger) AbstractC1187a2.a0(e10, this.countMap);
        if (atomicInteger != null) {
            int i11 = atomicInteger.get();
            if (i11 != i3) {
                return false;
            }
            if (i11 == 0) {
                if (i10 == 0) {
                    this.countMap.remove(e10, atomicInteger);
                    return true;
                }
                AtomicInteger atomicInteger2 = new AtomicInteger(i10);
                if (this.countMap.putIfAbsent(e10, atomicInteger2) != null && !this.countMap.replace(e10, atomicInteger, atomicInteger2)) {
                    return false;
                }
            } else {
                if (!atomicInteger.compareAndSet(i11, i10)) {
                    return false;
                }
                if (i10 == 0) {
                    this.countMap.remove(e10, atomicInteger);
                }
            }
        } else {
            if (i3 != 0) {
                return false;
            }
            if (i10 != 0 && this.countMap.putIfAbsent(e10, new AtomicInteger(i10)) != null) {
                return false;
            }
        }
        return true;
    }
}
