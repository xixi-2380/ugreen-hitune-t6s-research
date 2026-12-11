package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends a {
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f10745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10746e;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public j(Object[] objArr, int i3, int i10, int i11) {
        super(i3, i10);
        this.c = i11;
        Object[] objArr2 = new Object[i11];
        this.f10745d = objArr2;
        ?? r5 = i3 == i10 ? 1 : 0;
        this.f10746e = r5;
        objArr2[0] = objArr;
        b(i3 - r5, 1);
    }

    public final Object a() {
        int i3 = this.f10725a & 31;
        Object obj = this.f10745d[this.c - 1];
        kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return ((Object[]) obj)[i3];
    }

    public final void b(int i3, int i10) {
        int i11 = (this.c - i10) * 5;
        while (i10 < this.c) {
            Object[] objArr = this.f10745d;
            Object obj = objArr[i10 - 1];
            kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr[i10] = ((Object[]) obj)[p095h3.d.F(i3, i11)];
            i11 -= 5;
            i10++;
        }
    }

    public final void d(int i3) {
        int i10 = 0;
        while (p095h3.d.F(this.f10725a, i10) == i3) {
            i10 += 5;
        }
        if (i10 > 0) {
            b(this.f10725a, ((this.c - 1) - (i10 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objA = a();
        int i3 = this.f10725a + 1;
        this.f10725a = i3;
        if (i3 == this.f10726b) {
            this.f10746e = true;
            return objA;
        }
        d(0);
        return objA;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f10725a--;
        if (this.f10746e) {
            this.f10746e = false;
            return a();
        }
        d(31);
        return a();
    }
}
