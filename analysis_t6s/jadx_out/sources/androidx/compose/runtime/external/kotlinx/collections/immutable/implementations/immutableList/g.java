package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends a {
    public final Object[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f10739d;

    public g(Object[] objArr, int i3, Object[] objArr2, int i10, int i11) {
        super(i3, i10);
        this.c = objArr2;
        int i12 = (i10 - 1) & (-32);
        this.f10739d = new j(objArr, i3 > i12 ? i12 : i3, i12, i11);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        j jVar = this.f10739d;
        if (jVar.hasNext()) {
            this.f10725a++;
            return jVar.next();
        }
        int i3 = this.f10725a;
        this.f10725a = i3 + 1;
        return this.c[i3 - jVar.f10726b];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i3 = this.f10725a;
        j jVar = this.f10739d;
        int i10 = jVar.f10726b;
        if (i3 <= i10) {
            this.f10725a = i3 - 1;
            return jVar.previous();
        }
        int i11 = i3 - 1;
        this.f10725a = i11;
        return this.c[i11 - i10];
    }
}
