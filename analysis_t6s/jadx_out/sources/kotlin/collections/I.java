package kotlin.collections;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class I extends AbstractC1936f implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f33835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33836b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33837d;

    public I(Object[] objArr, int i3) {
        this.f33835a = objArr;
        if (i3 < 0) {
            throw new IllegalArgumentException(p167n.B.b(i3, "ring buffer filled size should not be negative but it is ").toString());
        }
        if (i3 <= objArr.length) {
            this.f33836b = objArr.length;
            this.f33837d = i3;
        } else {
            StringBuilder sbP = D0.c.p(i3, "ring buffer filled size: ", " cannot be larger than the buffer size: ");
            sbP.append(objArr.length);
            throw new IllegalArgumentException(sbP.toString().toString());
        }
    }

    public final void a(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException(p167n.B.b(i3, "n shouldn't be negative but it is ").toString());
        }
        if (i3 > size()) {
            StringBuilder sbP = D0.c.p(i3, "n shouldn't be greater than the buffer size: n = ", ", size = ");
            sbP.append(size());
            throw new IllegalArgumentException(sbP.toString().toString());
        }
        if (i3 > 0) {
            int i10 = this.c;
            int i11 = this.f33836b;
            int i12 = (i10 + i3) % i11;
            Object[] objArr = this.f33835a;
            if (i10 > i12) {
                Arrays.fill(objArr, i10, i11, (Object) null);
                Arrays.fill(objArr, 0, i12, (Object) null);
            } else {
                Arrays.fill(objArr, i10, i12, (Object) null);
            }
            this.c = i12;
            this.f33837d = size() - i3;
        }
    }

    @Override // java.util.List
    public final Object get(int i3) {
        C1933c c1933c = AbstractC1936f.Companion;
        int size = size();
        c1933c.getClass();
        C1933c.b(i3, size);
        return this.f33835a[(this.c + i3) % this.f33836b];
    }

    @Override // kotlin.collections.AbstractC1931a
    public final int getSize() {
        return this.f33837d;
    }

    @Override // kotlin.collections.AbstractC1936f, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new H(this);
    }

    @Override // kotlin.collections.AbstractC1931a, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] array) {
        Object[] objArr;
        kotlin.jvm.internal.h.g(array, "array");
        if (array.length < size()) {
            array = Arrays.copyOf(array, size());
            kotlin.jvm.internal.h.f(array, "copyOf(...)");
        }
        int size = size();
        int i3 = this.c;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            objArr = this.f33835a;
            if (i11 >= size || i3 >= this.f33836b) {
                break;
            }
            array[i11] = objArr[i3];
            i11++;
            i3++;
        }
        while (i11 < size) {
            array[i11] = objArr[i10];
            i11++;
            i10++;
        }
        if (size < array.length) {
            array[size] = null;
        }
        return array;
    }

    @Override // kotlin.collections.AbstractC1931a, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
