package androidx.compose.ui.text;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0846b f12354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12355b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f12357e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f12358f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f12359g;

    public k(C0846b c0846b, int i3, int i10, int i11, int i12, float f10, float f11) {
        this.f12354a = c0846b;
        this.f12355b = i3;
        this.c = i10;
        this.f12356d = i11;
        this.f12357e = i12;
        this.f12358f = f10;
        this.f12359g = f11;
    }

    public final int a(int i3) {
        int i10 = this.c;
        int i11 = this.f12355b;
        return p000a.a.p(i3, i11, i10) - i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f12354a.equals(kVar.f12354a) && this.f12355b == kVar.f12355b && this.c == kVar.c && this.f12356d == kVar.f12356d && this.f12357e == kVar.f12357e && Float.compare(this.f12358f, kVar.f12358f) == 0 && Float.compare(this.f12359g, kVar.f12359g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f12359g) + d1.b(androidx.compose.foundation.text.o.c(this.f12357e, androidx.compose.foundation.text.o.c(this.f12356d, androidx.compose.foundation.text.o.c(this.c, androidx.compose.foundation.text.o.c(this.f12355b, this.f12354a.hashCode() * 31, 31), 31), 31), 31), this.f12358f, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ParagraphInfo(paragraph=");
        sb2.append(this.f12354a);
        sb2.append(", startIndex=");
        sb2.append(this.f12355b);
        sb2.append(", endIndex=");
        sb2.append(this.c);
        sb2.append(", startLineIndex=");
        sb2.append(this.f12356d);
        sb2.append(", endLineIndex=");
        sb2.append(this.f12357e);
        sb2.append(", top=");
        sb2.append(this.f12358f);
        sb2.append(", bottom=");
        return d1.q(sb2, this.f12359g, ')');
    }
}
