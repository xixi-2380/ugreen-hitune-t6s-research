package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k implements Iterator, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f35021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35022b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35024e;

    public k(CharSequence string) {
        kotlin.jvm.internal.h.g(string, "string");
        this.f35021a = string;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i3;
        int i10;
        int i11 = this.f35022b;
        if (i11 != 0) {
            return i11 == 1;
        }
        if (this.f35024e < 0) {
            this.f35022b = 2;
            return false;
        }
        CharSequence charSequence = this.f35021a;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i12 = this.c; i12 < length2; i12++) {
            char cCharAt = charSequence.charAt(i12);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i3 = (cCharAt == '\r' && (i10 = i12 + 1) < charSequence.length() && charSequence.charAt(i10) == '\n') ? 2 : 1;
                length = i12;
                this.f35022b = 1;
                this.f35024e = i3;
                this.f35023d = length;
                return true;
            }
        }
        i3 = -1;
        this.f35022b = 1;
        this.f35024e = i3;
        this.f35023d = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f35022b = 0;
        int i3 = this.f35023d;
        int i10 = this.c;
        this.c = this.f35024e + i3;
        return this.f35021a.subSequence(i10, i3).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
