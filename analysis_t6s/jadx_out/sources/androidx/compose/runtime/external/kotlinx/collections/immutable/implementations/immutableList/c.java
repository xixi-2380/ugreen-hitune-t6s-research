package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends a {
    public final /* synthetic */ int c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f10727d;

    public c(Object[] objArr, int i3, int i10) {
        super(i3, i10);
        this.f10727d = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.c) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object[] objArr = (Object[]) this.f10727d;
                int i3 = this.f10725a;
                this.f10725a = i3 + 1;
                return objArr[i3];
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.f10725a++;
                return this.f10727d;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.c) {
            case 0:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                Object[] objArr = (Object[]) this.f10727d;
                int i3 = this.f10725a - 1;
                this.f10725a = i3;
                return objArr[i3];
            default:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                this.f10725a--;
                return this.f10727d;
        }
    }

    public c(Object obj, int i3) {
        super(i3, 1);
        this.f10727d = obj;
    }
}
