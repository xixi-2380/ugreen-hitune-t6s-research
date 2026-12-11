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
class Longs$LongArrayAsList extends AbstractList<Long> implements RandomAccess, Serializable {
    private static final long serialVersionUID = 0;
    final long[] array;
    final int end;
    final int start;

    public Longs$LongArrayAsList(long[] jArr) {
        this(jArr, 0, jArr.length);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (!(obj instanceof Long)) {
            return false;
        }
        long[] jArr = this.array;
        long jLongValue = ((Long) obj).longValue();
        int i3 = this.start;
        int i10 = this.end;
        while (i3 < i10) {
            if (jArr[i3] == jLongValue) {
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
        if (!(obj instanceof Longs$LongArrayAsList)) {
            return super.equals(obj);
        }
        Longs$LongArrayAsList longs$LongArrayAsList = (Longs$LongArrayAsList) obj;
        int size = size();
        if (longs$LongArrayAsList.size() != size) {
            return false;
        }
        for (int i3 = 0; i3 < size; i3++) {
            if (this.array[this.start + i3] != longs$LongArrayAsList.array[longs$LongArrayAsList.start + i3]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iF = 1;
        for (int i3 = this.start; i3 < this.end; i3++) {
            iF = (iF * 31) + h.f(this.array[i3]);
        }
        return iF;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (obj instanceof Long) {
            long[] jArr = this.array;
            long jLongValue = ((Long) obj).longValue();
            int i3 = this.start;
            int i10 = this.end;
            while (i3 < i10) {
                if (jArr[i3] != jLongValue) {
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

    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        if (obj instanceof Long) {
            long[] jArr = this.array;
            long jLongValue = ((Long) obj).longValue();
            int i3 = this.start;
            int i10 = this.end - 1;
            while (i10 >= i3) {
                if (jArr[i10] != jLongValue) {
                    i10--;
                } else if (i10 >= 0) {
                    return i10 - this.start;
                }
            }
            i10 = -1;
            if (i10 >= 0) {
                return i10 - this.start;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.end - this.start;
    }

    @Override // java.util.AbstractList, java.util.List
    public List<Long> subList(int i3, int i10) {
        y.n(i3, i10, size());
        if (i3 == i10) {
            return Collections.EMPTY_LIST;
        }
        long[] jArr = this.array;
        int i11 = this.start;
        return new Longs$LongArrayAsList(jArr, i3 + i11, i11 + i10);
    }

    public long[] toLongArray() {
        return Arrays.copyOfRange(this.array, this.start, this.end);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        StringBuilder sb2 = new StringBuilder(size() * 10);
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

    public Longs$LongArrayAsList(long[] jArr, int i3, int i10) {
        this.array = jArr;
        this.start = i3;
        this.end = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public Long get(int i3) {
        y.k(i3, size());
        return Long.valueOf(this.array[this.start + i3]);
    }

    @Override // java.util.AbstractList, java.util.List
    public Long set(int i3, Long l3) {
        y.k(i3, size());
        long[] jArr = this.array;
        int i10 = this.start + i3;
        long j = jArr[i10];
        l3.getClass();
        jArr[i10] = l3.longValue();
        return Long.valueOf(j);
    }
}
