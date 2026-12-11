package androidx.compose.ui.text.android;

import java.text.CharacterIterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements CharacterIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f12176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12177b;
    public int c = 0;

    public d(CharSequence charSequence, int i3) {
        this.f12176a = charSequence;
        this.f12177b = i3;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i3 = this.c;
        if (i3 == this.f12177b) {
            return (char) 65535;
        }
        return this.f12176a.charAt(i3);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.c = 0;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return 0;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.f12177b;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.c;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i3 = this.f12177b;
        if (i3 == 0) {
            this.c = i3;
            return (char) 65535;
        }
        int i10 = i3 - 1;
        this.c = i10;
        return this.f12176a.charAt(i10);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i3 = this.c + 1;
        this.c = i3;
        int i10 = this.f12177b;
        if (i3 < i10) {
            return this.f12176a.charAt(i3);
        }
        this.c = i10;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i3 = this.c;
        if (i3 <= 0) {
            return (char) 65535;
        }
        int i10 = i3 - 1;
        this.c = i10;
        return this.f12176a.charAt(i10);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i3) {
        if (i3 > this.f12177b || i3 < 0) {
            throw new IllegalArgumentException("invalid position");
        }
        this.c = i3;
        return current();
    }
}
