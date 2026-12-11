package kotlin;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements Iterator, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f33870b;
    public int c;

    public /* synthetic */ i(byte[] bArr, int i3) {
        this.f33869a = i3;
        this.f33870b = bArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f33869a) {
            case 0:
                return this.c < this.f33870b.length;
            default:
                return this.c < this.f33870b.length;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f33869a) {
            case 0:
                int i3 = this.c;
                byte[] bArr = this.f33870b;
                if (i3 >= bArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.c));
                }
                this.c = i3 + 1;
                return new h(bArr[i3]);
            default:
                try {
                    byte[] bArr2 = this.f33870b;
                    int i10 = this.c;
                    this.c = i10 + 1;
                    return Byte.valueOf(bArr2[i10]);
                } catch (ArrayIndexOutOfBoundsException e10) {
                    this.c--;
                    throw new NoSuchElementException(e10.getMessage());
                }
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f33869a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
