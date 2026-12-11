package p119ic;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.h;
import p065ec.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements Iterator, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31148b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31149d;

    public b(char c, char c10, int i3) {
        this.f31147a = i3;
        this.f31148b = c10;
        boolean z10 = false;
        if (i3 <= 0 ? h.i(c, c10) >= 0 : h.i(c, c10) <= 0) {
            z10 = true;
        }
        this.c = z10;
        this.f31149d = z10 ? c : c10;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i3 = this.f31149d;
        if (i3 != this.f31148b) {
            this.f31149d = this.f31147a + i3;
        } else {
            if (!this.c) {
                throw new NoSuchElementException();
            }
            this.c = false;
        }
        return Character.valueOf((char) i3);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
