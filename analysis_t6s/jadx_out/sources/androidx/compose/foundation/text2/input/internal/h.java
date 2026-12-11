package androidx.compose.foundation.text2.input.internal;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.text.C0849e;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f9593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X1.b f9594b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9597f;

    public h(String str, long j) {
        List listY0;
        EmptyList emptyList = EmptyList.INSTANCE;
        emptyList.isEmpty();
        emptyList = emptyList.isEmpty() ? null : emptyList;
        if (emptyList != null && (listY0 = kotlin.collections.s.Y0(emptyList, new P0.a(4))) != null) {
            int size = listY0.size();
            int i3 = 0;
            int i10 = -1;
            while (i3 < size) {
                C0849e c0849e = (C0849e) listY0.get(i3);
                int i11 = c0849e.f12235b;
                int i12 = c0849e.c;
                if (i11 < i10) {
                    throw new IllegalArgumentException("ParagraphStyle should not overlap");
                }
                if (i12 > str.length()) {
                    throw new IllegalArgumentException(androidx.compose.foundation.text.o.q(new StringBuilder("ParagraphStyle range ["), c0849e.f12235b, ", ", i12, ") is out of boundary").toString());
                }
                i3++;
                i10 = i12;
            }
        }
        this.f9593a = new l(str);
        this.f9594b = new X1.b((X1.b) null);
        int i13 = androidx.compose.ui.text.A.c;
        int i14 = (int) (j >> 32);
        this.c = i14;
        int i15 = (int) (j & 4294967295L);
        this.f9595d = i15;
        this.f9596e = -1;
        this.f9597f = -1;
        a(i14, i15);
    }

    public final void a(int i3, int i10) {
        l lVar = this.f9593a;
        if (i3 < 0 || i3 > lVar.length()) {
            StringBuilder sbP = D0.c.p(i3, "start (", ") offset is outside of text region ");
            sbP.append(lVar.length());
            throw new IndexOutOfBoundsException(sbP.toString());
        }
        if (i10 < 0 || i10 > lVar.length()) {
            StringBuilder sbP2 = D0.c.p(i10, "end (", ") offset is outside of text region ");
            sbP2.append(lVar.length());
            throw new IndexOutOfBoundsException(sbP2.toString());
        }
    }

    public final void b() {
        this.f9596e = -1;
        this.f9597f = -1;
    }

    public final void c(int i3, int i10) {
        a(i3, i10);
        long jB = androidx.compose.ui.text.x.b(i3, i10);
        this.f9594b.L(i3, i10, 0);
        this.f9593a.a(androidx.compose.ui.text.A.f(jB), androidx.compose.ui.text.A.e(jB), "", 0, 0);
        long jH = AbstractC0529c.h(androidx.compose.ui.text.x.b(this.c, this.f9595d), jB);
        j((int) (jH >> 32));
        i((int) (jH & 4294967295L));
        int i11 = this.f9596e;
        if (i11 != -1) {
            long jH2 = AbstractC0529c.h(androidx.compose.ui.text.x.b(i11, this.f9597f), jB);
            if (androidx.compose.ui.text.A.c(jH2)) {
                b();
            } else {
                this.f9596e = androidx.compose.ui.text.A.f(jH2);
                this.f9597f = androidx.compose.ui.text.A.e(jH2);
            }
        }
    }

    public final androidx.compose.ui.text.A d() {
        int i3 = this.f9596e;
        if (i3 != -1) {
            return new androidx.compose.ui.text.A(androidx.compose.ui.text.x.b(i3, this.f9597f));
        }
        return null;
    }

    public final long e() {
        return androidx.compose.ui.text.x.b(this.c, this.f9595d);
    }

    public final void f(int i3, int i10, CharSequence charSequence) {
        l lVar;
        a(i3, i10);
        int iMin = Math.min(i3, i10);
        int iMax = Math.max(i3, i10);
        int i11 = 0;
        int i12 = iMin;
        while (true) {
            lVar = this.f9593a;
            if (i12 >= iMax || i11 >= charSequence.length() || charSequence.charAt(i11) != lVar.charAt(i12)) {
                break;
            }
            i11++;
            i12++;
        }
        int length = charSequence.length();
        int i13 = iMax;
        while (i13 > iMin && length > i11 && charSequence.charAt(length - 1) == lVar.charAt(i13 - 1)) {
            length--;
            i13--;
        }
        this.f9594b.L(i12, i13, length - i11);
        this.f9593a.a(iMin, iMax, charSequence, 0, charSequence.length());
        j(charSequence.length() + iMin);
        i(charSequence.length() + iMin);
        this.f9596e = -1;
        this.f9597f = -1;
    }

    public final void g(int i3, int i10) {
        l lVar = this.f9593a;
        if (i3 < 0 || i3 > lVar.length()) {
            StringBuilder sbP = D0.c.p(i3, "start (", ") offset is outside of text region ");
            sbP.append(lVar.length());
            throw new IndexOutOfBoundsException(sbP.toString());
        }
        if (i10 < 0 || i10 > lVar.length()) {
            StringBuilder sbP2 = D0.c.p(i10, "end (", ") offset is outside of text region ");
            sbP2.append(lVar.length());
            throw new IndexOutOfBoundsException(sbP2.toString());
        }
        if (i3 >= i10) {
            throw new IllegalArgumentException(d1.k(i3, i10, "Do not set reversed or empty range: ", " > "));
        }
        this.f9596e = i3;
        this.f9597f = i10;
    }

    public final void h(int i3, int i10) {
        l lVar = this.f9593a;
        int iP = p000a.a.p(i3, 0, lVar.length());
        int iP2 = p000a.a.p(i10, 0, lVar.length());
        j(iP);
        i(iP2);
    }

    public final void i(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException(p167n.B.b(i3, "Cannot set selectionEnd to a negative value: ").toString());
        }
        this.f9595d = i3;
    }

    public final void j(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException(p167n.B.b(i3, "Cannot set selectionStart to a negative value: ").toString());
        }
        this.c = i3;
    }

    public final String toString() {
        return this.f9593a.toString();
    }
}
