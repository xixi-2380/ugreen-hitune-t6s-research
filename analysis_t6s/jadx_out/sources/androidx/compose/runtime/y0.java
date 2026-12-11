package androidx.compose.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z0 f10994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f10995b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object[] f10996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10998f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10999g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11000h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11001i;
    public final androidx.compose.foundation.text2.input.internal.k j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11002l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11003m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f11004n;

    public y0(z0 z0Var) {
        this.f10994a = z0Var;
        this.f10995b = z0Var.f11005a;
        int i3 = z0Var.f11006b;
        this.c = i3;
        this.f10996d = z0Var.c;
        this.f10997e = z0Var.f11007d;
        this.f11000h = i3;
        this.f11001i = -1;
        this.j = new androidx.compose.foundation.text2.input.internal.k();
    }

    public final C0661b a(int i3) {
        ArrayList arrayList = this.f10994a.f11011h;
        int iQ = C0663c.Q(arrayList, i3, this.c);
        if (iQ >= 0) {
            return (C0661b) arrayList.get(iQ);
        }
        C0661b c0661b = new C0661b(i3);
        arrayList.add(-(iQ + 1), c0661b);
        return c0661b;
    }

    public final Object b(int i3, int[] iArr) {
        int length;
        if (!C0663c.k(i3, iArr)) {
            return C0681i.f10754a;
        }
        int i10 = i3 * 5;
        if (i10 >= iArr.length) {
            length = iArr.length;
        } else {
            int i11 = iArr[i10 + 4];
            int i12 = 1;
            switch (iArr[i10 + 1] >> 29) {
                case 0:
                    i12 = 0;
                    break;
                case 1:
                case 2:
                case 4:
                    break;
                case 3:
                case 5:
                case 6:
                    i12 = 2;
                    break;
                default:
                    i12 = 3;
                    break;
            }
            length = i12 + i11;
        }
        return this.f10996d[length];
    }

    public final void c() {
        int i3;
        this.f10998f = true;
        z0 z0Var = this.f10994a;
        z0Var.getClass();
        if (this.f10994a != z0Var || (i3 = z0Var.f11008e) <= 0) {
            C0663c.u("Unexpected reader close()");
            throw null;
        }
        z0Var.f11008e = i3 - 1;
    }

    public final void d() {
        if (this.k == 0) {
            if (!(this.f10999g == this.f11000h)) {
                C0663c.u("endGroup() not called at the end of a group");
                throw null;
            }
            int i3 = this.f11001i;
            int[] iArr = this.f10995b;
            int iP = C0663c.p(i3, iArr);
            this.f11001i = iP;
            int i10 = this.c;
            this.f11000h = iP < 0 ? i10 : C0663c.j(iP, iArr) + iP;
            int iC = this.j.c();
            if (iC < 0) {
                this.f11002l = 0;
                this.f11003m = 0;
            } else {
                this.f11002l = iC;
                this.f11003m = iP >= i10 - 1 ? this.f10997e : C0663c.i(iP + 1, iArr);
            }
        }
    }

    public final Object e() {
        int i3 = this.f10999g;
        if (i3 < this.f11000h) {
            return b(i3, this.f10995b);
        }
        return 0;
    }

    public final int f() {
        int i3 = this.f10999g;
        if (i3 >= this.f11000h) {
            return 0;
        }
        return this.f10995b[i3 * 5];
    }

    public final Object g(int i3, int i10) {
        int[] iArr = this.f10995b;
        int iR = C0663c.r(i3, iArr);
        int i11 = i3 + 1;
        int i12 = iR + i10;
        return i12 < (i11 < this.c ? iArr[(i11 * 5) + 4] : this.f10997e) ? this.f10996d[i12] : C0681i.f10754a;
    }

    public final Object h() {
        int i3;
        if (this.k > 0 || (i3 = this.f11002l) >= this.f11003m) {
            this.f11004n = false;
            return C0681i.f10754a;
        }
        this.f11004n = true;
        this.f11002l = i3 + 1;
        return this.f10996d[i3];
    }

    public final Object i(int i3) {
        int[] iArr = this.f10995b;
        if (!C0663c.m(i3, iArr)) {
            return null;
        }
        if (!C0663c.m(i3, iArr)) {
            return C0681i.f10754a;
        }
        return this.f10996d[iArr[(i3 * 5) + 4]];
    }

    public final Object j(int i3, int[] iArr) {
        if (!C0663c.l(i3, iArr)) {
            return null;
        }
        int i10 = i3 * 5;
        int i11 = iArr[i10 + 4];
        int i12 = 1;
        switch (iArr[i10 + 1] >> 30) {
            case 0:
                i12 = 0;
                break;
            case 1:
            case 2:
            case 4:
                break;
            case 3:
            case 5:
            case 6:
                i12 = 2;
                break;
            default:
                i12 = 3;
                break;
        }
        return this.f10996d[i12 + i11];
    }

    public final void k(int i3) {
        if (!(this.k == 0)) {
            C0663c.u("Cannot reposition while in an empty region");
            throw null;
        }
        this.f10999g = i3;
        int[] iArr = this.f10995b;
        int i10 = this.c;
        int iP = i3 < i10 ? C0663c.p(i3, iArr) : -1;
        this.f11001i = iP;
        if (iP < 0) {
            this.f11000h = i10;
        } else {
            this.f11000h = C0663c.j(iP, iArr) + iP;
        }
        this.f11002l = 0;
        this.f11003m = 0;
    }

    public final int l() {
        if (!(this.k == 0)) {
            C0663c.u("Cannot skip while in an empty region");
            throw null;
        }
        int i3 = this.f10999g;
        int[] iArr = this.f10995b;
        int iO = C0663c.m(i3, iArr) ? 1 : C0663c.o(this.f10999g, iArr);
        int i10 = this.f10999g;
        this.f10999g = C0663c.j(i10, iArr) + i10;
        return iO;
    }

    public final void m() {
        if (!(this.k == 0)) {
            C0663c.u("Cannot skip the enclosing group while in an empty region");
            throw null;
        }
        this.f10999g = this.f11000h;
        this.f11002l = 0;
        this.f11003m = 0;
    }

    public final void n() {
        if (this.k <= 0) {
            int i3 = this.f11001i;
            int i10 = this.f10999g;
            int[] iArr = this.f10995b;
            if (!(C0663c.p(i10, iArr) == i3)) {
                C0663c.T("Invalid slot table detected");
                throw null;
            }
            int i11 = this.f11002l;
            int i12 = this.f11003m;
            androidx.compose.foundation.text2.input.internal.k kVar = this.j;
            if (i11 == 0 && i12 == 0) {
                kVar.d(-1);
            } else {
                kVar.d(i11);
            }
            this.f11001i = i10;
            this.f11000h = C0663c.j(i10, iArr) + i10;
            int i13 = i10 + 1;
            this.f10999g = i13;
            this.f11002l = C0663c.r(i10, iArr);
            this.f11003m = i10 >= this.c - 1 ? this.f10997e : C0663c.i(i13, iArr);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SlotReader(current=");
        sb2.append(this.f10999g);
        sb2.append(", key=");
        sb2.append(f());
        sb2.append(", parent=");
        sb2.append(this.f11001i);
        sb2.append(", end=");
        return D0.c.m(sb2, this.f11000h, ')');
    }
}
