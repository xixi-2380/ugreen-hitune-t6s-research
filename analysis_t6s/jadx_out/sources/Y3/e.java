package Y3;

import C4.D;
import C4.w;
import androidx.appcompat.widget.d1;
import androidx.compose.ui.text.A;
import androidx.compose.ui.text.x;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6068a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6069b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f6072f;

    public e(androidx.compose.ui.text.f fVar, long j) {
        String str = fVar.f12237a;
        D d10 = new D(6);
        d10.f568d = str;
        d10.f567b = -1;
        d10.c = -1;
        this.f6072f = d10;
        this.f6069b = A.f(j);
        this.c = A.e(j);
        this.f6070d = -1;
        this.f6071e = -1;
        int iF = A.f(j);
        int iE = A.e(j);
        if (iF < 0 || iF > str.length()) {
            StringBuilder sbP = D0.c.p(iF, "start (", ") offset is outside of text region ");
            sbP.append(str.length());
            throw new IndexOutOfBoundsException(sbP.toString());
        }
        if (iE < 0 || iE > str.length()) {
            StringBuilder sbP2 = D0.c.p(iE, "end (", ") offset is outside of text region ");
            sbP2.append(str.length());
            throw new IndexOutOfBoundsException(sbP2.toString());
        }
        if (iF > iE) {
            throw new IllegalArgumentException(d1.k(iF, iE, "Do not set reversed range: ", " > "));
        }
    }

    public void a(int i3, int i10) {
        long jB = x.b(i3, i10);
        ((D) this.f6072f).m(i3, i10, "");
        long jW = G2.a.W(x.b(this.f6069b, this.c), jB);
        k(A.f(jW));
        j(A.e(jW));
        int i11 = this.f6070d;
        if (i11 != -1) {
            long jW2 = G2.a.W(x.b(i11, this.f6071e), jB);
            if (A.c(jW2)) {
                this.f6070d = -1;
                this.f6071e = -1;
            } else {
                this.f6070d = A.f(jW2);
                this.f6071e = A.e(jW2);
            }
        }
    }

    public char b(int i3) {
        D d10 = (D) this.f6072f;
        androidx.compose.foundation.text2.input.internal.j jVar = (androidx.compose.foundation.text2.input.internal.j) d10.f569e;
        if (jVar == null) {
            return ((String) d10.f568d).charAt(i3);
        }
        if (i3 < d10.f567b) {
            return ((String) d10.f568d).charAt(i3);
        }
        int iA = jVar.f9600b - jVar.a();
        int i10 = d10.f567b;
        if (i3 >= iA + i10) {
            return ((String) d10.f568d).charAt(i3 - ((iA - d10.c) + i10));
        }
        int i11 = i3 - i10;
        int i12 = jVar.f9601d;
        return i11 < i12 ? jVar.c[i11] : jVar.c[(i11 - i12) + jVar.f9602e];
    }

    @Override // Y3.d
    public int c() {
        w wVar = (w) this.f6072f;
        int i3 = this.c;
        if (i3 == 8) {
            return wVar.q();
        }
        if (i3 == 16) {
            return wVar.v();
        }
        int i10 = this.f6070d;
        this.f6070d = i10 + 1;
        if (i10 % 2 != 0) {
            return this.f6071e & 15;
        }
        int iQ = wVar.q();
        this.f6071e = iQ;
        return (iQ & 240) >> 4;
    }

    @Override // Y3.d
    public int d() {
        return -1;
    }

    public A e() {
        int i3 = this.f6070d;
        if (i3 != -1) {
            return new A(x.b(i3, this.f6071e));
        }
        return null;
    }

    @Override // Y3.d
    public int f() {
        return this.f6069b;
    }

    public void g(int i3, int i10, String str) {
        D d10 = (D) this.f6072f;
        if (i3 < 0 || i3 > d10.e()) {
            StringBuilder sbP = D0.c.p(i3, "start (", ") offset is outside of text region ");
            sbP.append(d10.e());
            throw new IndexOutOfBoundsException(sbP.toString());
        }
        if (i10 < 0 || i10 > d10.e()) {
            StringBuilder sbP2 = D0.c.p(i10, "end (", ") offset is outside of text region ");
            sbP2.append(d10.e());
            throw new IndexOutOfBoundsException(sbP2.toString());
        }
        if (i3 > i10) {
            throw new IllegalArgumentException(d1.k(i3, i10, "Do not set reversed range: ", " > "));
        }
        d10.m(i3, i10, str);
        k(str.length() + i3);
        j(str.length() + i3);
        this.f6070d = -1;
        this.f6071e = -1;
    }

    public void h(int i3, int i10) {
        D d10 = (D) this.f6072f;
        if (i3 < 0 || i3 > d10.e()) {
            StringBuilder sbP = D0.c.p(i3, "start (", ") offset is outside of text region ");
            sbP.append(d10.e());
            throw new IndexOutOfBoundsException(sbP.toString());
        }
        if (i10 < 0 || i10 > d10.e()) {
            StringBuilder sbP2 = D0.c.p(i10, "end (", ") offset is outside of text region ");
            sbP2.append(d10.e());
            throw new IndexOutOfBoundsException(sbP2.toString());
        }
        if (i3 >= i10) {
            throw new IllegalArgumentException(d1.k(i3, i10, "Do not set reversed or empty range: ", " > "));
        }
        this.f6070d = i3;
        this.f6071e = i10;
    }

    public void i(int i3, int i10) {
        D d10 = (D) this.f6072f;
        if (i3 < 0 || i3 > d10.e()) {
            StringBuilder sbP = D0.c.p(i3, "start (", ") offset is outside of text region ");
            sbP.append(d10.e());
            throw new IndexOutOfBoundsException(sbP.toString());
        }
        if (i10 < 0 || i10 > d10.e()) {
            StringBuilder sbP2 = D0.c.p(i10, "end (", ") offset is outside of text region ");
            sbP2.append(d10.e());
            throw new IndexOutOfBoundsException(sbP2.toString());
        }
        if (i3 > i10) {
            throw new IllegalArgumentException(d1.k(i3, i10, "Do not set reversed range: ", " > "));
        }
        k(i3);
        j(i10);
    }

    public void j(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException(B.b(i3, "Cannot set selectionEnd to a negative value: ").toString());
        }
        this.c = i3;
    }

    public void k(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException(B.b(i3, "Cannot set selectionStart to a negative value: ").toString());
        }
        this.f6069b = i3;
    }

    public String toString() {
        switch (this.f6068a) {
            case 1:
                return ((D) this.f6072f).toString();
            default:
                return super.toString();
        }
    }

    public e(b bVar) {
        w wVar = bVar.c;
        this.f6072f = wVar;
        wVar.A(12);
        this.c = wVar.t() & 255;
        this.f6069b = wVar.t();
    }
}
