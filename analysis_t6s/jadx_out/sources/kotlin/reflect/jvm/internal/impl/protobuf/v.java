package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class v implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34547a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34548b;
    public final /* synthetic */ w c;

    public v(w wVar) {
        this.c = wVar;
        this.f34548b = wVar.f34549b.length;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f34547a < this.f34548b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        return Byte.valueOf(nextByte());
    }

    public final byte nextByte() {
        try {
            byte[] bArr = this.c.f34549b;
            int i3 = this.f34547a;
            this.f34547a = i3 + 1;
            return bArr[i3];
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
