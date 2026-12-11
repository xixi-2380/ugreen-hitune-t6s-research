package com.google.common.primitives;

import com.google.common.base.y;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class Doubles$DoubleArrayAsList extends AbstractList<Double> implements RandomAccess, Serializable {
    private static final long serialVersionUID = 0;
    final double[] array;
    final int end;
    final int start;

    public Doubles$DoubleArrayAsList(double[] dArr) {
        this(dArr, 0, dArr.length);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (!(obj instanceof Double)) {
            return false;
        }
        double[] dArr = this.array;
        double dDoubleValue = ((Double) obj).doubleValue();
        int i3 = this.start;
        int i10 = this.end;
        int i11 = a.f22035a;
        while (i3 < i10) {
            if (dArr[i3] == dDoubleValue) {
                if (i3 != -1) {
                    return true;
                }
                return false;
            }
            i3++;
        }
        i3 = -1;
        if (i3 != -1) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Doubles$DoubleArrayAsList)) {
            return super.equals(obj);
        }
        Doubles$DoubleArrayAsList doubles$DoubleArrayAsList = (Doubles$DoubleArrayAsList) obj;
        int size = size();
        if (doubles$DoubleArrayAsList.size() != size) {
            return false;
        }
        for (int i3 = 0; i3 < size; i3++) {
            if (this.array[this.start + i3] != doubles$DoubleArrayAsList.array[doubles$DoubleArrayAsList.start + i3]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iHashCode = 1;
        for (int i3 = this.start; i3 < this.end; i3++) {
            double d10 = this.array[i3];
            int i10 = a.f22035a;
            iHashCode = (iHashCode * 31) + Double.valueOf(d10).hashCode();
        }
        return iHashCode;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (obj instanceof Double) {
            double[] dArr = this.array;
            double dDoubleValue = ((Double) obj).doubleValue();
            int i3 = this.start;
            int i10 = this.end;
            int i11 = a.f22035a;
            while (i3 < i10) {
                if (dArr[i3] != dDoubleValue) {
                    i3++;
                } else if (i3 >= 0) {
                    return i3 - this.start;
                }
            }
            i3 = -1;
            if (i3 >= 0) {
                return i3 - this.start;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        if (obj instanceof Double) {
            double[] dArr = this.array;
            double dDoubleValue = ((Double) obj).doubleValue();
            int i3 = this.start;
            int i10 = this.end;
            int i11 = a.f22035a;
            int i12 = i10 - 1;
            while (i12 >= i3) {
                if (dArr[i12] != dDoubleValue) {
                    i12--;
                } else if (i12 >= 0) {
                    return i12 - this.start;
                }
            }
            i12 = -1;
            if (i12 >= 0) {
                return i12 - this.start;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.end - this.start;
    }

    @Override // java.util.AbstractList, java.util.List
    public List<Double> subList(int i3, int i10) {
        y.n(i3, i10, size());
        if (i3 == i10) {
            return Collections.EMPTY_LIST;
        }
        double[] dArr = this.array;
        int i11 = this.start;
        return new Doubles$DoubleArrayAsList(dArr, i3 + i11, i11 + i10);
    }

    public double[] toDoubleArray() {
        return Arrays.copyOfRange(this.array, this.start, this.end);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        StringBuilder sb2 = new StringBuilder(size() * 12);
        sb2.append('[');
        sb2.append(this.array[this.start]);
        int i3 = this.start;
        while (true) {
            i3++;
            if (i3 >= this.end) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(", ");
            sb2.append(this.array[i3]);
        }
    }

    public Doubles$DoubleArrayAsList(double[] dArr, int i3, int i10) {
        this.array = dArr;
        this.start = i3;
        this.end = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public Double get(int i3) {
        y.k(i3, size());
        return Double.valueOf(this.array[this.start + i3]);
    }

    @Override // java.util.AbstractList, java.util.List
    public Double set(int i3, Double d10) {
        y.k(i3, size());
        double[] dArr = this.array;
        int i10 = this.start + i3;
        double d11 = dArr[i10];
        d10.getClass();
        dArr[i10] = d10.doubleValue();
        return Double.valueOf(d11);
    }
}
