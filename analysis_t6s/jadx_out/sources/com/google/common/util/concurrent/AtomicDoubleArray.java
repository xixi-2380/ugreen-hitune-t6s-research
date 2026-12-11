package com.google.common.util.concurrent;

import com.google.common.primitives.ImmutableLongArray;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLongArray;
import okhttp3.internal.CommonHttpUrl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class AtomicDoubleArray implements Serializable {
    private static final long serialVersionUID = 0;
    private transient AtomicLongArray longs;

    public AtomicDoubleArray(int i3) {
        this.longs = new AtomicLongArray(i3);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i3 = objectInputStream.readInt();
        com.google.common.primitives.g gVarBuilder = ImmutableLongArray.builder();
        for (int i10 = 0; i10 < i3; i10++) {
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(objectInputStream.readDouble());
            gVarBuilder.a(1);
            long[] jArr = gVarBuilder.f22040a;
            int i11 = gVarBuilder.f22041b;
            jArr[i11] = jDoubleToRawLongBits;
            gVarBuilder.f22041b = i11 + 1;
        }
        this.longs = new AtomicLongArray((gVarBuilder.f22041b == 0 ? ImmutableLongArray.EMPTY : new ImmutableLongArray(gVarBuilder.f22040a, 0, gVarBuilder.f22041b)).toArray());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        int length = length();
        objectOutputStream.writeInt(length);
        for (int i3 = 0; i3 < length; i3++) {
            objectOutputStream.writeDouble(get(i3));
        }
    }

    public double addAndGet(int i3, double d10) {
        while (true) {
            long j = this.longs.get(i3);
            double dLongBitsToDouble = Double.longBitsToDouble(j) + d10;
            int i10 = i3;
            if (this.longs.compareAndSet(i10, j, Double.doubleToRawLongBits(dLongBitsToDouble))) {
                return dLongBitsToDouble;
            }
            i3 = i10;
        }
    }

    public final boolean compareAndSet(int i3, double d10, double d11) {
        return this.longs.compareAndSet(i3, Double.doubleToRawLongBits(d10), Double.doubleToRawLongBits(d11));
    }

    public final double get(int i3) {
        return Double.longBitsToDouble(this.longs.get(i3));
    }

    public final double getAndAdd(int i3, double d10) {
        while (true) {
            long j = this.longs.get(i3);
            double dLongBitsToDouble = Double.longBitsToDouble(j);
            int i10 = i3;
            if (this.longs.compareAndSet(i10, j, Double.doubleToRawLongBits(dLongBitsToDouble + d10))) {
                return dLongBitsToDouble;
            }
            i3 = i10;
        }
    }

    public final double getAndSet(int i3, double d10) {
        return Double.longBitsToDouble(this.longs.getAndSet(i3, Double.doubleToRawLongBits(d10)));
    }

    public final void lazySet(int i3, double d10) {
        this.longs.lazySet(i3, Double.doubleToRawLongBits(d10));
    }

    public final int length() {
        return this.longs.length();
    }

    public final void set(int i3, double d10) {
        this.longs.set(i3, Double.doubleToRawLongBits(d10));
    }

    public String toString() {
        int length = length();
        int i3 = length - 1;
        if (i3 == -1) {
            return CommonHttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb2 = new StringBuilder(length * 19);
        sb2.append('[');
        int i10 = 0;
        while (true) {
            sb2.append(Double.longBitsToDouble(this.longs.get(i10)));
            if (i10 == i3) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(", ");
            i10++;
        }
    }

    public final boolean weakCompareAndSet(int i3, double d10, double d11) {
        return this.longs.weakCompareAndSet(i3, Double.doubleToRawLongBits(d10), Double.doubleToRawLongBits(d11));
    }

    public AtomicDoubleArray(double[] dArr) {
        int length = dArr.length;
        long[] jArr = new long[length];
        for (int i3 = 0; i3 < length; i3++) {
            jArr[i3] = Double.doubleToRawLongBits(dArr[i3]);
        }
        this.longs = new AtomicLongArray(jArr);
    }
}
