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
class Booleans$BooleanArrayAsList extends AbstractList<Boolean> implements RandomAccess, Serializable {
    private static final long serialVersionUID = 0;
    final boolean[] array;
    final int end;
    final int start;

    public Booleans$BooleanArrayAsList(boolean[] zArr) {
        this(zArr, 0, zArr.length);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (!(obj instanceof Boolean)) {
            return false;
        }
        boolean[] zArr = this.array;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i3 = this.start;
        int i10 = this.end;
        while (i3 < i10) {
            if (zArr[i3] == zBooleanValue) {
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
        if (!(obj instanceof Booleans$BooleanArrayAsList)) {
            return super.equals(obj);
        }
        Booleans$BooleanArrayAsList booleans$BooleanArrayAsList = (Booleans$BooleanArrayAsList) obj;
        int size = size();
        if (booleans$BooleanArrayAsList.size() != size) {
            return false;
        }
        for (int i3 = 0; i3 < size; i3++) {
            if (this.array[this.start + i3] != booleans$BooleanArrayAsList.array[booleans$BooleanArrayAsList.start + i3]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i3 = 1;
        for (int i10 = this.start; i10 < this.end; i10++) {
            i3 = (i3 * 31) + (this.array[i10] ? 1231 : 1237);
        }
        return i3;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001e  */
    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (obj instanceof Boolean) {
            boolean[] zArr = this.array;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            int i3 = this.start;
            int i10 = this.end;
            while (i3 < i10) {
                if (zArr[i3] != zBooleanValue) {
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

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        if (obj instanceof Boolean) {
            boolean[] zArr = this.array;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            int i3 = this.start;
            int i10 = this.end - 1;
            while (i10 >= i3) {
                if (zArr[i10] != zBooleanValue) {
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
    public List<Boolean> subList(int i3, int i10) {
        y.n(i3, i10, size());
        if (i3 == i10) {
            return Collections.EMPTY_LIST;
        }
        boolean[] zArr = this.array;
        int i11 = this.start;
        return new Booleans$BooleanArrayAsList(zArr, i3 + i11, i11 + i10);
    }

    public boolean[] toBooleanArray() {
        return Arrays.copyOfRange(this.array, this.start, this.end);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        StringBuilder sb2 = new StringBuilder(size() * 7);
        sb2.append(this.array[this.start] ? "[true" : "[false");
        int i3 = this.start;
        while (true) {
            i3++;
            if (i3 >= this.end) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(this.array[i3] ? ", true" : ", false");
        }
    }

    public Booleans$BooleanArrayAsList(boolean[] zArr, int i3, int i10) {
        this.array = zArr;
        this.start = i3;
        this.end = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public Boolean get(int i3) {
        y.k(i3, size());
        return Boolean.valueOf(this.array[this.start + i3]);
    }

    @Override // java.util.AbstractList, java.util.List
    public Boolean set(int i3, Boolean bool) {
        y.k(i3, size());
        boolean[] zArr = this.array;
        int i10 = this.start + i3;
        boolean z10 = zArr[i10];
        bool.getClass();
        zArr[i10] = bool.booleanValue();
        return Boolean.valueOf(z10);
    }
}
