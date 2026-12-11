package androidx.collection;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class v implements p065ec.f, Set, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f8089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f8090b;

    public v(w wVar) {
        this.f8090b = wVar;
        this.f8089a = wVar;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.f8090b.d(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection elements) {
        kotlin.jvm.internal.h.g(elements, "elements");
        w wVar = this.f8090b;
        int i3 = wVar.f8029d;
        for (Object obj : elements) {
            wVar.f8028b[wVar.f(obj)] = obj;
        }
        return i3 != wVar.f8029d;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f8090b.e();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f8089a.a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection elements) {
        kotlin.jvm.internal.h.g(elements, "elements");
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            if (!this.f8089a.a(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f8089a.b();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new u(this.f8090b);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f8090b.j(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection elements) {
        int iHashCode;
        int iNumberOfTrailingZeros;
        kotlin.jvm.internal.h.g(elements, "elements");
        w wVar = this.f8090b;
        int i3 = wVar.f8029d;
        Iterator it = elements.iterator();
        while (true) {
            int i10 = 1;
            int i11 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next != null) {
                wVar.getClass();
                iHashCode = next.hashCode();
            } else {
                iHashCode = 0;
            }
            int i12 = iHashCode * (-862048943);
            int i13 = i12 ^ (i12 << 16);
            int i14 = i13 & 127;
            int i15 = wVar.c;
            int i16 = (i13 >>> 7) & i15;
            while (true) {
                long[] jArr = wVar.f8027a;
                int i17 = i16 >> 3;
                int i18 = (i16 & 7) << 3;
                int i19 = i10;
                int i20 = i11;
                long j = (((-i18) >> 63) & (jArr[i17 + i10] << (64 - i18))) | (jArr[i17] >>> i18);
                long j2 = (((long) i14) * 72340172838076673L) ^ j;
                long j3 = -9187201950435737472L;
                long j9 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
                while (j9 != 0) {
                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j9) >> 3) + i16) & i15;
                    long j10 = j3;
                    if (kotlin.jvm.internal.h.b(wVar.f8028b[iNumberOfTrailingZeros], next)) {
                        break;
                    }
                    j9 &= j9 - 1;
                    j3 = j10;
                }
                if ((j & ((~j) << 6) & j3) != 0) {
                    iNumberOfTrailingZeros = -1;
                    break;
                }
                i11 = i20 + 8;
                i16 = (i16 + i11) & i15;
                i10 = i19;
            }
            if (iNumberOfTrailingZeros >= 0) {
                wVar.k(iNumberOfTrailingZeros);
            }
        }
        return i3 != wVar.f8029d;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection elements) {
        kotlin.jvm.internal.h.g(elements, "elements");
        w wVar = this.f8090b;
        long[] jArr = wVar.f8027a;
        int length = jArr.length - 2;
        if (length < 0) {
            return false;
        }
        int i3 = 0;
        boolean z10 = false;
        while (true) {
            long j = jArr[i3];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8 - ((~(i3 - length)) >>> 31);
                for (int i11 = 0; i11 < i10; i11++) {
                    if ((255 & j) < 128) {
                        int i12 = (i3 << 3) + i11;
                        if (!elements.contains(wVar.f8028b[i12])) {
                            wVar.k(i12);
                            z10 = true;
                        }
                    }
                    j >>= 8;
                }
                if (i10 != 8) {
                    return z10;
                }
            }
            if (i3 == length) {
                return z10;
            }
            i3++;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f8089a.f8029d;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return kotlin.jvm.internal.g.a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] array) {
        kotlin.jvm.internal.h.g(array, "array");
        return kotlin.jvm.internal.g.b(this, array);
    }
}
