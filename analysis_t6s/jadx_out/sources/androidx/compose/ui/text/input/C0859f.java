package androidx.compose.ui.text.input;

import androidx.appcompat.widget.d1;

/* JADX INFO: renamed from: androidx.compose.ui.text.input.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0859f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12314b;

    public C0859f(int i3, int i10) {
        this.f12313a = i3;
        this.f12314b = i10;
        if (i3 < 0 || i10 < 0) {
            throw new IllegalArgumentException(d1.l(i3, i10, "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were ", " and ", " respectively.").toString());
        }
    }

    @Override // androidx.compose.ui.text.input.h
    public final void a(Y3.e eVar) {
        int i3 = eVar.c;
        C4.D d10 = (C4.D) eVar.f6072f;
        int i10 = this.f12314b;
        int iE = i3 + i10;
        if (((i3 ^ iE) & (i10 ^ iE)) < 0) {
            iE = d10.e();
        }
        eVar.a(eVar.c, Math.min(iE, d10.e()));
        int i11 = eVar.f6069b;
        int i12 = this.f12313a;
        int i13 = i11 - i12;
        if (((i11 ^ i13) & (i12 ^ i11)) < 0) {
            i13 = 0;
        }
        eVar.a(Math.max(0, i13), eVar.f6069b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0859f)) {
            return false;
        }
        C0859f c0859f = (C0859f) obj;
        return this.f12313a == c0859f.f12313a && this.f12314b == c0859f.f12314b;
    }

    public final int hashCode() {
        return (this.f12313a * 31) + this.f12314b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeleteSurroundingTextCommand(lengthBeforeCursor=");
        sb2.append(this.f12313a);
        sb2.append(", lengthAfterCursor=");
        return D0.c.m(sb2, this.f12314b, ')');
    }
}
