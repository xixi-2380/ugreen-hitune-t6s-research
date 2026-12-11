package com.google.common.cache;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class LongAdder extends Striped64 implements Serializable, N {
    private static final long serialVersionUID = 7249069246863182397L;

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.busy = 0;
        this.cells = null;
        this.base = objectInputStream.readLong();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeLong(sum());
    }

    @Override // com.google.common.cache.N
    public void add(long j) {
        int length;
        V v3;
        V[] vArr = this.cells;
        if (vArr == null) {
            long j2 = this.base;
            if (casBase(j2, j2 + j)) {
                return;
            }
        }
        int[] iArr = Striped64.threadHashCode.get();
        boolean zA = true;
        if (iArr != null && vArr != null && (length = vArr.length) >= 1 && (v3 = vArr[(length - 1) & iArr[0]]) != null) {
            long j3 = v3.f21576a;
            zA = v3.a(j3, j3 + j);
            if (zA) {
                return;
            }
        }
        retryUpdate(j, iArr, zA);
    }

    public void decrement() {
        add(-1L);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return sum();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return sum();
    }

    @Override // com.google.common.cache.Striped64
    public final long fn(long j, long j2) {
        return j + j2;
    }

    @Override // com.google.common.cache.N
    public void increment() {
        add(1L);
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) sum();
    }

    @Override // java.lang.Number
    public long longValue() {
        return sum();
    }

    public void reset() {
        internalReset(0L);
    }

    @Override // com.google.common.cache.N
    public long sum() {
        long j = this.base;
        V[] vArr = this.cells;
        if (vArr != null) {
            for (V v3 : vArr) {
                if (v3 != null) {
                    j += v3.f21576a;
                }
            }
        }
        return j;
    }

    public long sumThenReset() {
        long j = this.base;
        V[] vArr = this.cells;
        this.base = 0L;
        if (vArr != null) {
            for (V v3 : vArr) {
                if (v3 != null) {
                    j += v3.f21576a;
                    v3.f21576a = 0L;
                }
            }
        }
        return j;
    }

    public String toString() {
        return Long.toString(sum());
    }
}
