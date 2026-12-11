package org.apache.commons.lang3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char f36427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharRange f36428b;
    public boolean c;

    public c(CharRange charRange) {
        this.f36428b = charRange;
        this.c = true;
        if (!charRange.negated) {
            this.f36427a = charRange.start;
            return;
        }
        if (charRange.start != 0) {
            this.f36427a = (char) 0;
        } else if (charRange.end == 65535) {
            this.c = false;
        } else {
            this.f36427a = (char) (charRange.end + 1);
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.c) {
            throw new NoSuchElementException();
        }
        char c = this.f36427a;
        CharRange charRange = this.f36428b;
        if (charRange.negated) {
            char c10 = this.f36427a;
            if (c10 == 65535) {
                this.c = false;
            } else if (c10 + 1 != charRange.start) {
                this.f36427a = (char) (this.f36427a + 1);
            } else if (charRange.end == 65535) {
                this.c = false;
            } else {
                this.f36427a = (char) (charRange.end + 1);
            }
        } else if (this.f36427a < charRange.end) {
            this.f36427a = (char) (this.f36427a + 1);
        } else {
            this.c = false;
        }
        return Character.valueOf(c);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
