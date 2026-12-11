package androidx.compose.ui.text.input;

import androidx.appcompat.widget.d1;

/* JADX INFO: renamed from: androidx.compose.ui.text.input.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0860g implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12316b;

    public C0860g(int i3, int i10) {
        this.f12315a = i3;
        this.f12316b = i10;
        if (i3 < 0 || i10 < 0) {
            throw new IllegalArgumentException(d1.l(i3, i10, "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were ", " and ", " respectively.").toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0065  */
    @Override // androidx.compose.ui.text.input.h
    public final void a(Y3.e eVar) {
        int i3 = 0;
        for (int i10 = 0; i10 < this.f12315a; i10++) {
            int i11 = i3 + 1;
            int i12 = eVar.f6069b;
            if (i12 > i11) {
                char cB = eVar.b((i12 - i11) - 1);
                char cB2 = eVar.b(eVar.f6069b - i11);
                if (Character.isHighSurrogate(cB) && Character.isLowSurrogate(cB2)) {
                    i3 += 2;
                } else {
                    i3 = i11;
                }
            } else {
                i3 = i11;
            }
            if (i3 == eVar.f6069b) {
                break;
            }
        }
        int i13 = 0;
        for (int i14 = 0; i14 < this.f12316b; i14++) {
            int i15 = i13 + 1;
            int i16 = eVar.c;
            C4.D d10 = (C4.D) eVar.f6072f;
            if (i16 + i15 < d10.e()) {
                char cB3 = eVar.b((eVar.c + i15) - 1);
                char cB4 = eVar.b(eVar.c + i15);
                if (Character.isHighSurrogate(cB3) && Character.isLowSurrogate(cB4)) {
                    i13 += 2;
                } else {
                    i13 = i15;
                }
            } else {
                i13 = i15;
            }
            if (eVar.c + i13 == d10.e()) {
                break;
            }
        }
        int i17 = eVar.c;
        eVar.a(i17, i13 + i17);
        int i18 = eVar.f6069b;
        eVar.a(i18 - i3, i18);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0860g)) {
            return false;
        }
        C0860g c0860g = (C0860g) obj;
        return this.f12315a == c0860g.f12315a && this.f12316b == c0860g.f12316b;
    }

    public final int hashCode() {
        return (this.f12315a * 31) + this.f12316b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=");
        sb2.append(this.f12315a);
        sb2.append(", lengthAfterCursor=");
        return D0.c.m(sb2, this.f12316b, ')');
    }
}
