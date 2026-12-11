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
public final class ImmutableLongArray implements Serializable {
    private static final ImmutableLongArray EMPTY = new ImmutableLongArray(new long[0]);
    private final long[] array;
    private final int end;
    private final transient int start;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class AsList extends AbstractList<Long> implements RandomAccess, Serializable {
        private final ImmutableLongArray parent;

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
                if (obj2 instanceof Long) {
                    int i10 = i3 + 1;
                    if (this.parent.array[i3] == ((Long) obj2).longValue()) {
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
            if (obj instanceof Long) {
                return this.parent.indexOf(((Long) obj).longValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            if (obj instanceof Long) {
                return this.parent.lastIndexOf(((Long) obj).longValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.parent.length();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Long> subList(int i3, int i10) {
            return this.parent.subArray(i3, i10).asList();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.parent.toString();
        }

        private AsList(ImmutableLongArray immutableLongArray) {
            this.parent = immutableLongArray;
        }

        @Override // java.util.AbstractList, java.util.List
        public Long get(int i3) {
            return Long.valueOf(this.parent.get(i3));
        }
    }

    public static g builder(int i3) {
        y.e(i3, "Invalid initialCapacity: %s", i3 >= 0);
        return new g(i3);
    }

    public static ImmutableLongArray copyOf(long[] jArr) {
        return jArr.length == 0 ? EMPTY : new ImmutableLongArray(Arrays.copyOf(jArr, jArr.length));
    }

    private boolean isPartialView() {
        return this.start > 0 || this.end < this.array.length;
    }

    public static ImmutableLongArray of() {
        return EMPTY;
    }

    public List<Long> asList() {
        return new AsList();
    }

    public boolean contains(long j) {
        return indexOf(j) >= 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableLongArray)) {
            return false;
        }
        ImmutableLongArray immutableLongArray = (ImmutableLongArray) obj;
        if (length() != immutableLongArray.length()) {
            return false;
        }
        for (int i3 = 0; i3 < length(); i3++) {
            if (get(i3) != immutableLongArray.get(i3)) {
                return false;
            }
        }
        return true;
    }

    public long get(int i3) {
        y.k(i3, length());
        return this.array[this.start + i3];
    }

    public int hashCode() {
        int iF = 1;
        for (int i3 = this.start; i3 < this.end; i3++) {
            iF = (iF * 31) + h.f(this.array[i3]);
        }
        return iF;
    }

    public int indexOf(long j) {
        for (int i3 = this.start; i3 < this.end; i3++) {
            if (this.array[i3] == j) {
                return i3 - this.start;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.end == this.start;
    }

    public int lastIndexOf(long j) {
        int i3;
        int i10 = this.end;
        do {
            i10--;
            i3 = this.start;
            if (i10 < i3) {
                return -1;
            }
        } while (this.array[i10] != j);
        return i10 - i3;
    }

    public int length() {
        return this.end - this.start;
    }

    public Object readResolve() {
        return isEmpty() ? EMPTY : this;
    }

    public ImmutableLongArray subArray(int i3, int i10) {
        y.n(i3, i10, length());
        if (i3 == i10) {
            return EMPTY;
        }
        long[] jArr = this.array;
        int i11 = this.start;
        return new ImmutableLongArray(jArr, i3 + i11, i11 + i10);
    }

    public long[] toArray() {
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

    public ImmutableLongArray trimmed() {
        return isPartialView() ? new ImmutableLongArray(toArray()) : this;
    }

    public Object writeReplace() {
        return trimmed();
    }

    private ImmutableLongArray(long[] jArr) {
        this(jArr, 0, jArr.length);
    }

    public static ImmutableLongArray of(long j) {
        return new ImmutableLongArray(new long[]{j});
    }

    private ImmutableLongArray(long[] jArr, int i3, int i10) {
        this.array = jArr;
        this.start = i3;
        this.end = i10;
    }

    public static g builder() {
        return new g(10);
    }

    public static ImmutableLongArray of(long j, long j2) {
        return new ImmutableLongArray(new long[]{j, j2});
    }

    public static ImmutableLongArray copyOf(Collection<Long> collection) {
        long[] longArray;
        if (collection.isEmpty()) {
            return EMPTY;
        }
        if (collection instanceof Longs$LongArrayAsList) {
            longArray = ((Longs$LongArrayAsList) collection).toLongArray();
        } else {
            Object[] array = collection.toArray();
            int length = array.length;
            long[] jArr = new long[length];
            for (int i3 = 0; i3 < length; i3++) {
                Object obj = array[i3];
                obj.getClass();
                jArr[i3] = ((Number) obj).longValue();
            }
            longArray = jArr;
        }
        return new ImmutableLongArray(longArray);
    }

    public static ImmutableLongArray of(long j, long j2, long j3) {
        return new ImmutableLongArray(new long[]{j, j2, j3});
    }

    public static ImmutableLongArray of(long j, long j2, long j3, long j9) {
        return new ImmutableLongArray(new long[]{j, j2, j3, j9});
    }

    public static ImmutableLongArray of(long j, long j2, long j3, long j9, long j10) {
        return new ImmutableLongArray(new long[]{j, j2, j3, j9, j10});
    }

    public static ImmutableLongArray of(long j, long j2, long j3, long j9, long j10, long j11) {
        return new ImmutableLongArray(new long[]{j, j2, j3, j9, j10, j11});
    }

    public static ImmutableLongArray of(long j, long... jArr) {
        y.g(jArr.length <= 2147483646, "the total number of elements must fit in an int");
        long[] jArr2 = new long[jArr.length + 1];
        jArr2[0] = j;
        System.arraycopy(jArr, 0, jArr2, 1, jArr.length);
        return new ImmutableLongArray(jArr2);
    }

    public static ImmutableLongArray copyOf(Iterable<Long> iterable) {
        boolean z10 = iterable instanceof Collection;
        if (z10) {
            return copyOf((Collection<Long>) iterable);
        }
        g gVarBuilder = builder();
        gVarBuilder.getClass();
        if (z10) {
            Collection<Long> collection = (Collection) iterable;
            gVarBuilder.a(collection.size());
            for (Long l3 : collection) {
                long[] jArr = gVarBuilder.f22040a;
                int i3 = gVarBuilder.f22041b;
                gVarBuilder.f22041b = i3 + 1;
                jArr[i3] = l3.longValue();
            }
        } else {
            Iterator<Long> it = iterable.iterator();
            while (it.hasNext()) {
                long jLongValue = it.next().longValue();
                gVarBuilder.a(1);
                long[] jArr2 = gVarBuilder.f22040a;
                int i10 = gVarBuilder.f22041b;
                jArr2[i10] = jLongValue;
                gVarBuilder.f22041b = i10 + 1;
            }
        }
        int i11 = gVarBuilder.f22041b;
        return i11 == 0 ? EMPTY : new ImmutableLongArray(gVarBuilder.f22040a, 0, i11);
    }
}
