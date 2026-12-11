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
class Floats$FloatArrayAsList extends AbstractList<Float> implements RandomAccess, Serializable {
    private static final long serialVersionUID = 0;
    final float[] array;
    final int end;
    final int start;

    public Floats$FloatArrayAsList(float[] fArr) {
        this(fArr, 0, fArr.length);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (!(obj instanceof Float)) {
            return false;
        }
        float[] fArr = this.array;
        float fFloatValue = ((Float) obj).floatValue();
        int i3 = this.start;
        int i10 = this.end;
        while (i3 < i10) {
            if (fArr[i3] == fFloatValue) {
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
        if (!(obj instanceof Floats$FloatArrayAsList)) {
            return super.equals(obj);
        }
        Floats$FloatArrayAsList floats$FloatArrayAsList = (Floats$FloatArrayAsList) obj;
        int size = size();
        if (floats$FloatArrayAsList.size() != size) {
            return false;
        }
        for (int i3 = 0; i3 < size; i3++) {
            if (this.array[this.start + i3] != floats$FloatArrayAsList.array[floats$FloatArrayAsList.start + i3]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iHashCode = 1;
        for (int i3 = this.start; i3 < this.end; i3++) {
            iHashCode = (iHashCode * 31) + Float.valueOf(this.array[i3]).hashCode();
        }
        return iHashCode;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (obj instanceof Float) {
            float[] fArr = this.array;
            float fFloatValue = ((Float) obj).floatValue();
            int i3 = this.start;
            int i10 = this.end;
            while (i3 < i10) {
                if (fArr[i3] != fFloatValue) {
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
        if (obj instanceof Float) {
            float[] fArr = this.array;
            float fFloatValue = ((Float) obj).floatValue();
            int i3 = this.start;
            int i10 = this.end - 1;
            while (i10 >= i3) {
                if (fArr[i10] != fFloatValue) {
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
    public List<Float> subList(int i3, int i10) {
        y.n(i3, i10, size());
        if (i3 == i10) {
            return Collections.EMPTY_LIST;
        }
        float[] fArr = this.array;
        int i11 = this.start;
        return new Floats$FloatArrayAsList(fArr, i3 + i11, i11 + i10);
    }

    public float[] toFloatArray() {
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

    public Floats$FloatArrayAsList(float[] fArr, int i3, int i10) {
        this.array = fArr;
        this.start = i3;
        this.end = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public Float get(int i3) {
        y.k(i3, size());
        return Float.valueOf(this.array[this.start + i3]);
    }

    @Override // java.util.AbstractList, java.util.List
    public Float set(int i3, Float f10) {
        y.k(i3, size());
        float[] fArr = this.array;
        int i10 = this.start + i3;
        float f11 = fArr[i10];
        f10.getClass();
        fArr[i10] = f10.floatValue();
        return Float.valueOf(f11);
    }
}
