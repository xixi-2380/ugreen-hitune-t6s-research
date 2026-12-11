package androidx.compose.foundation.text2.input.internal;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l implements CharSequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f9605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f9606b;
    public int c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9607d = -1;

    public l(CharSequence charSequence) {
        this.f9605a = charSequence;
    }

    public final void a(int i3, int i10, CharSequence charSequence, int i11, int i12) {
        if (i3 > i10) {
            throw new IllegalArgumentException(d1.k(i3, i10, "start=", " > end=").toString());
        }
        if (i11 > i12) {
            throw new IllegalArgumentException(d1.k(i11, i12, "textStart=", " > textEnd=").toString());
        }
        if (i3 < 0) {
            throw new IllegalArgumentException(p167n.B.b(i3, "start must be non-negative, but was ").toString());
        }
        if (i11 < 0) {
            throw new IllegalArgumentException(p167n.B.b(i11, "textStart must be non-negative, but was ").toString());
        }
        j jVar = this.f9606b;
        int i13 = i12 - i11;
        if (jVar == null) {
            int iMax = Math.max(255, i13 + 128);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i3, 64);
            int iMin2 = Math.min(this.f9605a.length() - i10, 64);
            int i14 = i3 - iMin;
            AbstractC0529c.g(this.f9605a, cArr, 0, i14, i3);
            int i15 = iMax - iMin2;
            int i16 = iMin2 + i10;
            AbstractC0529c.g(this.f9605a, cArr, i15, i10, i16);
            AbstractC0529c.g(charSequence, cArr, iMin, i11, i12);
            j jVar2 = new j(0);
            jVar2.f9600b = iMax;
            jVar2.c = cArr;
            jVar2.f9601d = iMin + i13;
            jVar2.f9602e = i15;
            this.f9606b = jVar2;
            this.c = i14;
            this.f9607d = i16;
            return;
        }
        int i17 = this.c;
        int i18 = i3 - i17;
        int i19 = i10 - i17;
        if (i18 < 0 || i19 > jVar.f9600b - jVar.a()) {
            this.f9605a = toString();
            this.f9606b = null;
            this.c = -1;
            this.f9607d = -1;
            a(i3, i10, charSequence, i11, i12);
            return;
        }
        int i20 = i13 - (i19 - i18);
        if (i20 > jVar.a()) {
            int iA = i20 - jVar.a();
            int i21 = jVar.f9600b;
            do {
                i21 *= 2;
            } while (i21 - jVar.f9600b < iA);
            char[] cArr2 = new char[i21];
            kotlin.collections.p.h0(jVar.c, cArr2, 0, 0, jVar.f9601d);
            int i22 = jVar.f9600b;
            int i23 = jVar.f9602e;
            int i24 = i22 - i23;
            int i25 = i21 - i24;
            kotlin.collections.p.h0(jVar.c, cArr2, i25, i23, i24 + i23);
            jVar.c = cArr2;
            jVar.f9600b = i21;
            jVar.f9602e = i25;
        }
        int i26 = jVar.f9601d;
        if (i18 < i26 && i19 <= i26) {
            int i27 = i26 - i19;
            char[] cArr3 = jVar.c;
            kotlin.collections.p.h0(cArr3, cArr3, jVar.f9602e - i27, i19, i26);
            jVar.f9601d = i18;
            jVar.f9602e -= i27;
        } else if (i18 >= i26 || i19 < i26) {
            int iA2 = jVar.a() + i18;
            int iA3 = jVar.a() + i19;
            int i28 = jVar.f9602e;
            char[] cArr4 = jVar.c;
            kotlin.collections.p.h0(cArr4, cArr4, jVar.f9601d, i28, iA2);
            jVar.f9601d += iA2 - i28;
            jVar.f9602e = iA3;
        } else {
            jVar.f9602e = jVar.a() + i19;
            jVar.f9601d = i18;
        }
        AbstractC0529c.g(charSequence, jVar.c, jVar.f9601d, i11, i12);
        jVar.f9601d += i13;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i3) {
        j jVar = this.f9606b;
        if (jVar == null) {
            return this.f9605a.charAt(i3);
        }
        if (i3 < this.c) {
            return this.f9605a.charAt(i3);
        }
        int iA = jVar.f9600b - jVar.a();
        int i10 = this.c;
        if (i3 >= iA + i10) {
            return this.f9605a.charAt(i3 - ((iA - this.f9607d) + i10));
        }
        int i11 = i3 - i10;
        int i12 = jVar.f9601d;
        return i11 < i12 ? jVar.c[i11] : jVar.c[(i11 - i12) + jVar.f9602e];
    }

    @Override // java.lang.CharSequence
    public final int length() {
        j jVar = this.f9606b;
        if (jVar == null) {
            return this.f9605a.length();
        }
        return (jVar.f9600b - jVar.a()) + (this.f9605a.length() - (this.f9607d - this.c));
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i3, int i10) {
        return toString().subSequence(i3, i10);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        j jVar = this.f9606b;
        if (jVar == null) {
            return this.f9605a.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f9605a, 0, this.c);
        sb2.append(jVar.c, 0, jVar.f9601d);
        char[] cArr = jVar.c;
        int i3 = jVar.f9602e;
        sb2.append(cArr, i3, jVar.f9600b - i3);
        CharSequence charSequence = this.f9605a;
        sb2.append(charSequence, this.f9607d, charSequence.length());
        return sb2.toString();
    }
}
