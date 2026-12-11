package com.google.common.primitives;

import com.google.common.base.y;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import okhttp3.internal.CommonHttpUrl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class ImmutableDoubleArray implements Serializable {
    private static final ImmutableDoubleArray EMPTY = new ImmutableDoubleArray(new double[0]);
    private final double[] array;
    private final int end;
    private final transient int start;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class AsList extends AbstractList<Double> implements RandomAccess, Serializable {
        private final ImmutableDoubleArray parent;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return indexOf(obj) >= 0;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj instanceof AsList) {
                return this.parent.equals(((AsList) obj).parent);
            }
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            if (size() != list.size()) {
                return false;
            }
            int i3 = this.parent.start;
            for (Object obj2 : list) {
                if (obj2 instanceof Double) {
                    int i10 = i3 + 1;
                    if (ImmutableDoubleArray.areEqual(this.parent.array[i3], ((Double) obj2).doubleValue())) {
                        i3 = i10;
                    }
                }
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            return this.parent.hashCode();
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            if (obj instanceof Double) {
                return this.parent.indexOf(((Double) obj).doubleValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            if (obj instanceof Double) {
                return this.parent.lastIndexOf(((Double) obj).doubleValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.parent.length();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Double> subList(int i3, int i10) {
            return this.parent.subArray(i3, i10).asList();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.parent.toString();
        }

        private AsList(ImmutableDoubleArray immutableDoubleArray) {
            this.parent = immutableDoubleArray;
        }

        @Override // java.util.AbstractList, java.util.List
        public Double get(int i3) {
            return Double.valueOf(this.parent.get(i3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean areEqual(double d10, double d11) {
        return Double.doubleToLongBits(d10) == Double.doubleToLongBits(d11);
    }

    public static c builder(int i3) {
        y.e(i3, "Invalid initialCapacity: %s", i3 >= 0);
        return new c(i3);
    }

    public static ImmutableDoubleArray copyOf(double[] dArr) {
        return dArr.length == 0 ? EMPTY : new ImmutableDoubleArray(Arrays.copyOf(dArr, dArr.length));
    }

    private boolean isPartialView() {
        return this.start > 0 || this.end < this.array.length;
    }

    public static ImmutableDoubleArray of() {
        return EMPTY;
    }

    public List<Double> asList() {
        return new AsList();
    }

    public boolean contains(double d10) {
        return indexOf(d10) >= 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableDoubleArray)) {
            return false;
        }
        ImmutableDoubleArray immutableDoubleArray = (ImmutableDoubleArray) obj;
        if (length() != immutableDoubleArray.length()) {
            return false;
        }
        for (int i3 = 0; i3 < length(); i3++) {
            if (!areEqual(get(i3), immutableDoubleArray.get(i3))) {
                return false;
            }
        }
        return true;
    }

    public double get(int i3) {
        y.k(i3, length());
        return this.array[this.start + i3];
    }

    public int hashCode() {
        int iHashCode = 1;
        for (int i3 = this.start; i3 < this.end; i3++) {
            double d10 = this.array[i3];
            int i10 = a.f22035a;
            iHashCode = (iHashCode * 31) + Double.valueOf(d10).hashCode();
        }
        return iHashCode;
    }

    public int indexOf(double d10) {
        for (int i3 = this.start; i3 < this.end; i3++) {
            if (areEqual(this.array[i3], d10)) {
                return i3 - this.start;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.end == this.start;
    }

    public int lastIndexOf(double d10) {
        int i3 = this.end;
        do {
            i3--;
            if (i3 < this.start) {
                return -1;
            }
        } while (!areEqual(this.array[i3], d10));
        return i3 - this.start;
    }

    public int length() {
        return this.end - this.start;
    }

    public Object readResolve() {
        return isEmpty() ? EMPTY : this;
    }

    public ImmutableDoubleArray subArray(int i3, int i10) {
        y.n(i3, i10, length());
        if (i3 == i10) {
            return EMPTY;
        }
        double[] dArr = this.array;
        int i11 = this.start;
        return new ImmutableDoubleArray(dArr, i3 + i11, i11 + i10);
    }

    public double[] toArray() {
        return Arrays.copyOfRange(this.array, this.start, this.end);
    }

    public String toString() {
        if (isEmpty()) {
            return CommonHttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb2 = new StringBuilder(length() * 5);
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

    public ImmutableDoubleArray trimmed() {
        return isPartialView() ? new ImmutableDoubleArray(toArray()) : this;
    }

    public Object writeReplace() {
        return trimmed();
    }

    private ImmutableDoubleArray(double[] dArr) {
        this(dArr, 0, dArr.length);
    }

    public static ImmutableDoubleArray of(double d10) {
        return new ImmutableDoubleArray(new double[]{d10});
    }

    private ImmutableDoubleArray(double[] dArr, int i3, int i10) {
        this.array = dArr;
        this.start = i3;
        this.end = i10;
    }

    public static c builder() {
        return new c(10);
    }

    public static ImmutableDoubleArray of(double d10, double d11) {
        return new ImmutableDoubleArray(new double[]{d10, d11});
    }

    public static ImmutableDoubleArray copyOf(Collection<Double> collection) {
        double[] doubleArray;
        if (collection.isEmpty()) {
            return EMPTY;
        }
        int i3 = a.f22035a;
        if (collection instanceof Doubles$DoubleArrayAsList) {
            doubleArray = ((Doubles$DoubleArrayAsList) collection).toDoubleArray();
        } else {
            Object[] array = collection.toArray();
            int length = array.length;
            double[] dArr = new double[length];
            for (int i10 = 0; i10 < length; i10++) {
                Object obj = array[i10];
                obj.getClass();
                dArr[i10] = ((Number) obj).doubleValue();
            }
            doubleArray = dArr;
        }
        return new ImmutableDoubleArray(doubleArray);
    }

    public static ImmutableDoubleArray of(double d10, double d11, double d12) {
        return new ImmutableDoubleArray(new double[]{d10, d11, d12});
    }

    public static ImmutableDoubleArray of(double d10, double d11, double d12, double d13) {
        return new ImmutableDoubleArray(new double[]{d10, d11, d12, d13});
    }

    public static ImmutableDoubleArray of(double d10, double d11, double d12, double d13, double d14) {
        return new ImmutableDoubleArray(new double[]{d10, d11, d12, d13, d14});
    }

    public static ImmutableDoubleArray of(double d10, double d11, double d12, double d13, double d14, double d15) {
        return new ImmutableDoubleArray(new double[]{d10, d11, d12, d13, d14, d15});
    }

    public static ImmutableDoubleArray of(double d10, double... dArr) {
        y.g(dArr.length <= 2147483646, "the total number of elements must fit in an int");
        double[] dArr2 = new double[dArr.length + 1];
        dArr2[0] = d10;
        System.arraycopy(dArr, 0, dArr2, 1, dArr.length);
        return new ImmutableDoubleArray(dArr2);
    }

    public static ImmutableDoubleArray copyOf(Iterable<Double> iterable) {
        boolean z10 = iterable instanceof Collection;
        if (z10) {
            return copyOf((Collection<Double>) iterable);
        }
        c cVarBuilder = builder();
        cVarBuilder.getClass();
        if (z10) {
            Collection<Double> collection = (Collection) iterable;
            cVarBuilder.a(collection.size());
            for (Double d10 : collection) {
                double[] dArr = cVarBuilder.f22036a;
                int i3 = cVarBuilder.f22037b;
                cVarBuilder.f22037b = i3 + 1;
                dArr[i3] = d10.doubleValue();
            }
        } else {
            Iterator<Double> it = iterable.iterator();
            while (it.hasNext()) {
                double dDoubleValue = it.next().doubleValue();
                cVarBuilder.a(1);
                double[] dArr2 = cVarBuilder.f22036a;
                int i10 = cVarBuilder.f22037b;
                dArr2[i10] = dDoubleValue;
                cVarBuilder.f22037b = i10 + 1;
            }
        }
        int i11 = cVarBuilder.f22037b;
        return i11 == 0 ? EMPTY : new ImmutableDoubleArray(cVarBuilder.f22036a, 0, i11);
    }
}
