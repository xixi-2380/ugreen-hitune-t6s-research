package kotlin.collections;

import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class q extends AbstractC1936f implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int[] f33859a;

    public q(int[] iArr) {
        this.f33859a = iArr;
    }

    @Override // kotlin.collections.AbstractC1931a, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        int iIntValue = ((Number) obj).intValue();
        int[] iArr = this.f33859a;
        kotlin.jvm.internal.h.g(iArr, "<this>");
        return p.z0(iIntValue, iArr) >= 0;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        return Integer.valueOf(this.f33859a[i3]);
    }

    @Override // kotlin.collections.AbstractC1931a
    public final int getSize() {
        return this.f33859a.length;
    }

    @Override // kotlin.collections.AbstractC1936f, java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof Integer) {
            return p.z0(((Number) obj).intValue(), this.f33859a);
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractC1931a, java.util.Collection
    public final boolean isEmpty() {
        return this.f33859a.length == 0;
    }

    @Override // kotlin.collections.AbstractC1936f, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Number) obj).intValue();
        int[] iArr = this.f33859a;
        kotlin.jvm.internal.h.g(iArr, "<this>");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i3 = length - 1;
                if (iIntValue == iArr[length]) {
                    return length;
                }
                if (i3 >= 0) {
                    length = i3;
                }
            }
        }
        return -1;
    }
}
