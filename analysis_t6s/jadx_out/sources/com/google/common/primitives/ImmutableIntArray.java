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
public final class ImmutableIntArray implements Serializable {
    private static final ImmutableIntArray EMPTY = new ImmutableIntArray(new int[0]);
    private final int[] array;
    private final int end;
    private final transient int start;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class AsList extends AbstractList<Integer> implements RandomAccess, Serializable {
        private final ImmutableIntArray parent;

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
                if (obj2 instanceof Integer) {
                    int i10 = i3 + 1;
                    if (this.parent.array[i3] == ((Integer) obj2).intValue()) {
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
            if (obj instanceof Integer) {
                return this.parent.indexOf(((Integer) obj).intValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            if (obj instanceof Integer) {
                return this.parent.lastIndexOf(((Integer) obj).intValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.parent.length();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Integer> subList(int i3, int i10) {
            return this.parent.subArray(i3, i10).asList();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.parent.toString();
        }

        private AsList(ImmutableIntArray immutableIntArray) {
            this.parent = immutableIntArray;
        }

        @Override // java.util.AbstractList, java.util.List
        public Integer get(int i3) {
            return Integer.valueOf(this.parent.get(i3));
        }
    }

    public static e builder(int i3) {
        y.e(i3, "Invalid initialCapacity: %s", i3 >= 0);
        return new e(i3);
    }

    public static ImmutableIntArray copyOf(int[] iArr) {
        return iArr.length == 0 ? EMPTY : new ImmutableIntArray(Arrays.copyOf(iArr, iArr.length));
    }

    private boolean isPartialView() {
        return this.start > 0 || this.end < this.array.length;
    }

    public static ImmutableIntArray of() {
        return EMPTY;
    }

    public List<Integer> asList() {
        return new AsList();
    }

    public boolean contains(int i3) {
        return indexOf(i3) >= 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableIntArray)) {
            return false;
        }
        ImmutableIntArray immutableIntArray = (ImmutableIntArray) obj;
        if (length() != immutableIntArray.length()) {
            return false;
        }
        for (int i3 = 0; i3 < length(); i3++) {
            if (get(i3) != immutableIntArray.get(i3)) {
                return false;
            }
        }
        return true;
    }

    public int get(int i3) {
        y.k(i3, length());
        return this.array[this.start + i3];
    }

    public int hashCode() {
        int i3 = 1;
        for (int i10 = this.start; i10 < this.end; i10++) {
            i3 = (i3 * 31) + this.array[i10];
        }
        return i3;
    }

    public int indexOf(int i3) {
        for (int i10 = this.start; i10 < this.end; i10++) {
            if (this.array[i10] == i3) {
                return i10 - this.start;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.end == this.start;
    }

    public int lastIndexOf(int i3) {
        int i10;
        int i11 = this.end;
        do {
            i11--;
            i10 = this.start;
            if (i11 < i10) {
                return -1;
            }
        } while (this.array[i11] != i3);
        return i11 - i10;
    }

    public int length() {
        return this.end - this.start;
    }

    public Object readResolve() {
        return isEmpty() ? EMPTY : this;
    }

    public ImmutableIntArray subArray(int i3, int i10) {
        y.n(i3, i10, length());
        if (i3 == i10) {
            return EMPTY;
        }
        int[] iArr = this.array;
        int i11 = this.start;
        return new ImmutableIntArray(iArr, i3 + i11, i11 + i10);
    }

    public int[] toArray() {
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

    public ImmutableIntArray trimmed() {
        return isPartialView() ? new ImmutableIntArray(toArray()) : this;
    }

    public Object writeReplace() {
        return trimmed();
    }

    private ImmutableIntArray(int[] iArr) {
        this(iArr, 0, iArr.length);
    }

    public static ImmutableIntArray copyOf(Collection<Integer> collection) {
        return collection.isEmpty() ? EMPTY : new ImmutableIntArray(h.i(collection));
    }

    public static ImmutableIntArray of(int i3) {
        return new ImmutableIntArray(new int[]{i3});
    }

    private ImmutableIntArray(int[] iArr, int i3, int i10) {
        this.array = iArr;
        this.start = i3;
        this.end = i10;
    }

    public static e builder() {
        return new e(10);
    }

    public static ImmutableIntArray copyOf(Iterable<Integer> iterable) {
        boolean z10 = iterable instanceof Collection;
        if (z10) {
            return copyOf((Collection<Integer>) iterable);
        }
        e eVarBuilder = builder();
        eVarBuilder.getClass();
        if (z10) {
            Collection<Integer> collection = (Collection) iterable;
            eVarBuilder.a(collection.size());
            for (Integer num : collection) {
                int[] iArr = eVarBuilder.f22038a;
                int i3 = eVarBuilder.f22039b;
                eVarBuilder.f22039b = i3 + 1;
                iArr[i3] = num.intValue();
            }
        } else {
            Iterator<Integer> it = iterable.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                eVarBuilder.a(1);
                int[] iArr2 = eVarBuilder.f22038a;
                int i10 = eVarBuilder.f22039b;
                iArr2[i10] = iIntValue;
                eVarBuilder.f22039b = i10 + 1;
            }
        }
        int i11 = eVarBuilder.f22039b;
        return i11 == 0 ? EMPTY : new ImmutableIntArray(eVarBuilder.f22038a, 0, i11);
    }

    public static ImmutableIntArray of(int i3, int i10) {
        return new ImmutableIntArray(new int[]{i3, i10});
    }

    public static ImmutableIntArray of(int i3, int i10, int i11) {
        return new ImmutableIntArray(new int[]{i3, i10, i11});
    }

    public static ImmutableIntArray of(int i3, int i10, int i11, int i12) {
        return new ImmutableIntArray(new int[]{i3, i10, i11, i12});
    }

    public static ImmutableIntArray of(int i3, int i10, int i11, int i12, int i13) {
        return new ImmutableIntArray(new int[]{i3, i10, i11, i12, i13});
    }

    public static ImmutableIntArray of(int i3, int i10, int i11, int i12, int i13, int i14) {
        return new ImmutableIntArray(new int[]{i3, i10, i11, i12, i13, i14});
    }

    public static ImmutableIntArray of(int i3, int... iArr) {
        y.g(iArr.length <= 2147483646, "the total number of elements must fit in an int");
        int[] iArr2 = new int[iArr.length + 1];
        iArr2[0] = i3;
        System.arraycopy(iArr, 0, iArr2, 1, iArr.length);
        return new ImmutableIntArray(iArr2);
    }
}
