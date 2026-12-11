package com.google.common.hash;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class LongAdder extends Striped64 implements Serializable, o {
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

    @Override // com.google.common.hash.o
    public void add(long j) {
        int length;
        z zVar;
        z[] zVarArr = this.cells;
        if (zVarArr == null) {
            long j2 = this.base;
            if (casBase(j2, j2 + j)) {
                return;
            }
        }
        int[] iArr = Striped64.threadHashCode.get();
        boolean zA = true;
        if (iArr != null && zVarArr != null && (length = zVarArr.length) >= 1 && (zVar = zVarArr[(length - 1) & iArr[0]]) != null) {
            long j3 = zVar.f22027a;
            zA = zVar.a(j3, j3 + j);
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

    @Override // com.google.common.hash.Striped64
    public final long fn(long j, long j2) {
        return j + j2;
    }

    @Override // com.google.common.hash.o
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

    @Override // com.google.common.hash.o
    public long sum() {
        long j = this.base;
        z[] zVarArr = this.cells;
        if (zVarArr != null) {
            for (z zVar : zVarArr) {
                if (zVar != null) {
                    j += zVar.f22027a;
                }
            }
        }
        return j;
    }

    public long sumThenReset() {
        long j = this.base;
        z[] zVarArr = this.cells;
        this.base = 0L;
        if (zVarArr != null) {
            for (z zVar : zVarArr) {
                if (zVar != null) {
                    j += zVar.f22027a;
                    zVar.f22027a = 0L;
                }
            }
        }
        return j;
    }

    public String toString() {
        return Long.toString(sum());
    }
}
