package androidx.compose.runtime;

import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.apache.commons.codec.language.Soundex;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z0 f10605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f10606b;
    public Object[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f10607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashMap f10608e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.collection.p f10609f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10610g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10611h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10612i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10613l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f10614m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f10615n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f10616o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final androidx.compose.foundation.text2.input.internal.k f10617p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final androidx.compose.foundation.text2.input.internal.k f10618q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final androidx.compose.foundation.text2.input.internal.k f10619r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f10620s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f10621t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f10622u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f10623v;
    public androidx.compose.animation.core.d0 w;

    public B0(z0 z0Var) {
        this.f10605a = z0Var;
        int[] iArr = z0Var.f11005a;
        this.f10606b = iArr;
        Object[] objArr = z0Var.c;
        this.c = objArr;
        this.f10607d = z0Var.f11011h;
        this.f10608e = z0Var.f11012i;
        this.f10609f = z0Var.j;
        int i3 = z0Var.f11006b;
        this.f10610g = i3;
        this.f10611h = (iArr.length / 5) - i3;
        int i10 = z0Var.f11007d;
        this.k = i10;
        this.f10613l = objArr.length - i10;
        this.f10614m = i3;
        this.f10617p = new androidx.compose.foundation.text2.input.internal.k();
        this.f10618q = new androidx.compose.foundation.text2.input.internal.k();
        this.f10619r = new androidx.compose.foundation.text2.input.internal.k();
        this.f10621t = i3;
        this.f10622u = -1;
    }

    public static int h(int i3, int i10, int i11, int i12) {
        return i3 > i10 ? -(((i12 - i11) - i3) + 1) : i3;
    }

    public final boolean A(int i3, int i10) {
        boolean z10 = false;
        if (i10 > 0) {
            ArrayList arrayList = this.f10607d;
            u(i3);
            if (!arrayList.isEmpty()) {
                HashMap map = this.f10608e;
                int i11 = i3 + i10;
                int iN = C0663c.n(this.f10607d, i11, m() - this.f10611h);
                if (iN >= this.f10607d.size()) {
                    iN--;
                }
                int i12 = iN + 1;
                int i13 = 0;
                while (iN >= 0) {
                    C0661b c0661b = (C0661b) this.f10607d.get(iN);
                    int iC = c(c0661b);
                    if (iC < i3) {
                        break;
                    }
                    if (iC < i11) {
                        c0661b.f10676a = Integer.MIN_VALUE;
                        if (map != null) {
                        }
                        if (i13 == 0) {
                            i13 = iN + 1;
                        }
                        i12 = iN;
                    }
                    iN--;
                }
                z10 = i12 < i13;
                if (z10) {
                    this.f10607d.subList(i12, i13).clear();
                }
            }
            this.f10610g = i3;
            this.f10611h += i10;
            int i14 = this.f10614m;
            if (i14 > i3) {
                this.f10614m = Math.max(i3, i14 - i10);
            }
            int i15 = this.f10621t;
            if (i15 >= this.f10610g) {
                this.f10621t = i15 - i10;
            }
            int i16 = this.f10622u;
            if (i16 >= 0) {
                if (C0663c.h(p(i16), this.f10606b)) {
                    J(i16);
                }
            }
        }
        return z10;
    }

    public final void B(int i3, int i10, int i11) {
        if (i10 > 0) {
            int i12 = this.f10613l;
            int i13 = i3 + i10;
            v(i13, i11);
            this.k = i3;
            this.f10613l = i12 + i10;
            kotlin.collections.p.p0(i3, i13, null, this.c);
            int i14 = this.j;
            if (i14 >= i3) {
                this.j = i14 - i10;
            }
        }
    }

    public final void C() {
        int i3 = this.f10621t;
        this.f10620s = i3;
        this.f10612i = f(p(i3), this.f10606b);
    }

    public final int D(int i3, int[] iArr) {
        if (i3 >= m()) {
            return this.c.length - this.f10613l;
        }
        int iR = C0663c.r(i3, iArr);
        return iR < 0 ? (this.c.length - this.f10613l) + iR + 1 : iR;
    }

    public final int E(int i3, int i10) {
        int iD = D(p(i3), this.f10606b);
        int i11 = iD + i10;
        if (i11 >= iD && i11 < f(p(i3 + 1), this.f10606b)) {
            return i11;
        }
        C0663c.u("Write to an invalid slot index " + i10 + " for group " + i3);
        throw null;
    }

    public final void F() {
        if (this.f10615n != 0) {
            C0663c.u("Key must be supplied when inserting");
            throw null;
        }
        T t3 = C0681i.f10754a;
        G(t3, 0, t3, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G(Object obj, int i3, Object obj2, boolean z10) {
        int i10;
        HashMap map;
        C0661b c0661bH;
        int i11 = this.f10622u;
        Object[] objArr = this.f10615n > 0;
        this.f10619r.d(this.f10616o);
        T t3 = C0681i.f10754a;
        if (objArr == true) {
            int i12 = this.f10620s;
            int iF = f(p(i12), this.f10606b);
            r(1);
            this.f10612i = iF;
            this.j = iF;
            int iP = p(i12);
            int i13 = obj != t3 ? 1 : 0;
            int i14 = (z10 || obj2 == t3) ? 0 : 1;
            int iH = h(iF, this.k, this.f10613l, this.c.length);
            if (iH >= 0 && this.f10614m < i12) {
                iH = -(((this.c.length - this.f10613l) - iH) + 1);
            }
            int[] iArr = this.f10606b;
            int i15 = this.f10622u;
            int i16 = z10 ? Pow2.MAX_POW2 : 0;
            int i17 = i13 != 0 ? 536870912 : 0;
            int i18 = i14 != 0 ? ClientDefaults.MAX_MSG_SIZE : 0;
            int i19 = iP * 5;
            iArr[i19] = i3;
            iArr[i19 + 1] = i16 | i17 | i18;
            iArr[i19 + 2] = i15;
            iArr[i19 + 3] = 0;
            iArr[i19 + 4] = iH;
            int i20 = (z10 ? 1 : 0) + i13 + i14;
            if (i20 > 0) {
                s(i20, i12);
                Object[] objArr2 = this.c;
                int i21 = this.f10612i;
                if (z10) {
                    objArr2[i21] = obj2;
                    i21++;
                }
                if (i13 != 0) {
                    objArr2[i21] = obj;
                    i21++;
                }
                if (i14 != 0) {
                    objArr2[i21] = obj2;
                    i21++;
                }
                this.f10612i = i21;
            }
            this.f10616o = 0;
            i10 = i12 + 1;
            this.f10622u = i12;
            this.f10620s = i10;
            if (i11 >= 0 && (map = this.f10608e) != null && (c0661bH = H(i11)) != null) {
            }
        } else {
            this.f10617p.d(i11);
            this.f10618q.d((m() - this.f10611h) - this.f10621t);
            int i22 = this.f10620s;
            int iP2 = p(i22);
            if (!kotlin.jvm.internal.h.b(obj2, t3)) {
                if (z10) {
                    K(this.f10620s, obj2);
                } else {
                    I(obj2);
                }
            }
            this.f10612i = D(iP2, this.f10606b);
            this.j = f(p(this.f10620s + 1), this.f10606b);
            this.f10616o = C0663c.o(iP2, this.f10606b);
            this.f10622u = i22;
            this.f10620s = i22 + 1;
            i10 = i22 + this.f10606b[(iP2 * 5) + 3];
        }
        this.f10621t = i10;
    }

    public final C0661b H(int i3) {
        ArrayList arrayList;
        int iQ;
        if (i3 < 0 || i3 >= n() || (iQ = C0663c.Q((arrayList = this.f10607d), i3, n())) < 0) {
            return null;
        }
        return (C0661b) arrayList.get(iQ);
    }

    public final void I(Object obj) {
        int iP = p(this.f10620s);
        if (!C0663c.k(iP, this.f10606b)) {
            C0663c.u("Updating the data of a group that was not created with a data slot");
            throw null;
        }
        Object[] objArr = this.c;
        int[] iArr = this.f10606b;
        int iF = f(iP, iArr);
        int i3 = 1;
        switch (iArr[(iP * 5) + 1] >> 29) {
            case 0:
                i3 = 0;
                break;
            case 1:
            case 2:
            case 4:
                break;
            case 3:
            case 5:
            case 6:
                i3 = 2;
                break;
            default:
                i3 = 3;
                break;
        }
        objArr[g(i3 + iF)] = obj;
    }

    public final void J(int i3) {
        if (i3 >= 0) {
            androidx.compose.animation.core.d0 d0Var = this.w;
            if (d0Var == null) {
                d0Var = new androidx.compose.animation.core.d0(1);
                this.w = d0Var;
            }
            d0Var.a(i3);
        }
    }

    public final void K(int i3, Object obj) {
        int iP = p(i3);
        int[] iArr = this.f10606b;
        if (iP < iArr.length && C0663c.m(iP, iArr)) {
            this.c[g(f(iP, this.f10606b))] = obj;
            return;
        }
        C0663c.u("Updating the node of a group at " + i3 + " that was not created with as a node group");
        throw null;
    }

    public final void a(int i3) {
        boolean z10 = false;
        if (!(i3 >= 0)) {
            C0663c.u("Cannot seek backwards");
            throw null;
        }
        if (!(this.f10615n <= 0)) {
            C0663c.U("Cannot call seek() while inserting");
            throw null;
        }
        if (i3 == 0) {
            return;
        }
        int i10 = this.f10620s + i3;
        if (i10 >= this.f10622u && i10 <= this.f10621t) {
            z10 = true;
        }
        if (z10) {
            this.f10620s = i10;
            int iF = f(p(i10), this.f10606b);
            this.f10612i = iF;
            this.j = iF;
            return;
        }
        C0663c.u("Cannot seek outside the current group (" + this.f10622u + Soundex.SILENT_MARKER + this.f10621t + ')');
        throw null;
    }

    public final C0661b b(int i3) {
        ArrayList arrayList = this.f10607d;
        int iQ = C0663c.Q(arrayList, i3, n());
        if (iQ >= 0) {
            return (C0661b) arrayList.get(iQ);
        }
        if (i3 > this.f10610g) {
            i3 = -(n() - i3);
        }
        C0661b c0661b = new C0661b(i3);
        arrayList.add(-(iQ + 1), c0661b);
        return c0661b;
    }

    public final int c(C0661b c0661b) {
        int i3 = c0661b.f10676a;
        return i3 < 0 ? n() + i3 : i3;
    }

    public final void d() {
        int i3 = this.f10615n;
        this.f10615n = i3 + 1;
        if (i3 == 0) {
            this.f10618q.d((m() - this.f10611h) - this.f10621t);
        }
    }

    public final void e(boolean z10) {
        this.f10623v = true;
        if (z10 && this.f10617p.f9604b == 0) {
            u(n());
            v(this.c.length - this.f10613l, this.f10610g);
            int i3 = this.k;
            Arrays.fill(this.c, i3, this.f10613l + i3, (Object) null);
            y();
        }
        int[] iArr = this.f10606b;
        int i10 = this.f10610g;
        Object[] objArr = this.c;
        int i11 = this.k;
        ArrayList arrayList = this.f10607d;
        HashMap map = this.f10608e;
        androidx.collection.p pVar = this.f10609f;
        z0 z0Var = this.f10605a;
        if (!z0Var.f11009f) {
            C0663c.T("Unexpected writer close()");
            throw null;
        }
        z0Var.f11009f = false;
        z0Var.f11005a = iArr;
        z0Var.f11006b = i10;
        z0Var.c = objArr;
        z0Var.f11007d = i11;
        z0Var.f11011h = arrayList;
        z0Var.f11012i = map;
        z0Var.j = pVar;
    }

    public final int f(int i3, int[] iArr) {
        if (i3 >= m()) {
            return this.c.length - this.f10613l;
        }
        int i10 = C0663c.i(i3, iArr);
        return i10 < 0 ? (this.c.length - this.f10613l) + i10 + 1 : i10;
    }

    public final int g(int i3) {
        return i3 < this.k ? i3 : i3 + this.f10613l;
    }

    public final void i() {
        boolean z10 = this.f10615n > 0;
        int i3 = this.f10620s;
        int i10 = this.f10621t;
        int i11 = this.f10622u;
        int iP = p(i11);
        int i12 = this.f10616o;
        int i13 = i3 - i11;
        boolean zM = C0663c.m(iP, this.f10606b);
        androidx.compose.foundation.text2.input.internal.k kVar = this.f10619r;
        if (z10) {
            C0663c.s(iP, i13, this.f10606b);
            C0663c.t(iP, i12, this.f10606b);
            int iC = kVar.c();
            if (zM) {
                i12 = 1;
            }
            this.f10616o = iC + i12;
            int iX = x(i11, this.f10606b);
            this.f10622u = iX;
            int iN = iX < 0 ? n() : p(iX + 1);
            int iF = iN >= 0 ? f(iN, this.f10606b) : 0;
            this.f10612i = iF;
            this.j = iF;
            return;
        }
        if (i3 != i10) {
            C0663c.u("Expected to be at the end of a group");
            throw null;
        }
        int[] iArr = this.f10606b;
        int i14 = iArr[(iP * 5) + 3];
        int iO = C0663c.o(iP, iArr);
        C0663c.s(iP, i13, this.f10606b);
        C0663c.t(iP, i12, this.f10606b);
        int iC2 = this.f10617p.c();
        this.f10621t = (m() - this.f10611h) - this.f10618q.c();
        this.f10622u = iC2;
        int iX2 = x(i11, this.f10606b);
        int iC3 = kVar.c();
        this.f10616o = iC3;
        if (iX2 == iC2) {
            this.f10616o = iC3 + (zM ? 0 : i12 - iO);
            return;
        }
        int i15 = i13 - i14;
        int i16 = zM ? 0 : i12 - iO;
        if (i15 != 0 || i16 != 0) {
            while (iX2 != 0 && iX2 != iC2 && (i16 != 0 || i15 != 0)) {
                int iP2 = p(iX2);
                if (i15 != 0) {
                    int[] iArr2 = this.f10606b;
                    C0663c.s(iP2, iArr2[(iP2 * 5) + 3] + i15, iArr2);
                }
                if (i16 != 0) {
                    int[] iArr3 = this.f10606b;
                    C0663c.t(iP2, C0663c.o(iP2, iArr3) + i16, iArr3);
                }
                if (C0663c.m(iP2, this.f10606b)) {
                    i16 = 0;
                }
                iX2 = x(iX2, this.f10606b);
            }
        }
        this.f10616o += i16;
    }

    public final void j() {
        int i3 = this.f10615n;
        if (i3 <= 0) {
            C0663c.U("Unbalanced begin/end insert");
            throw null;
        }
        int i10 = i3 - 1;
        this.f10615n = i10;
        if (i10 == 0) {
            if (this.f10619r.f9604b == this.f10617p.f9604b) {
                this.f10621t = (m() - this.f10611h) - this.f10618q.c();
            } else {
                C0663c.u("startGroup/endGroup mismatch while inserting");
                throw null;
            }
        }
    }

    public final void k(int i3) {
        boolean z10 = false;
        if (!(this.f10615n <= 0)) {
            C0663c.u("Cannot call ensureStarted() while inserting");
            throw null;
        }
        int i10 = this.f10622u;
        if (i10 != i3) {
            if (i3 >= i10 && i3 < this.f10621t) {
                z10 = true;
            }
            if (!z10) {
                C0663c.u("Started group at " + i3 + " must be a subgroup of the group at " + i10);
                throw null;
            }
            int i11 = this.f10620s;
            int i12 = this.f10612i;
            int i13 = this.j;
            this.f10620s = i3;
            F();
            this.f10620s = i11;
            this.f10612i = i12;
            this.j = i13;
        }
    }

    public final void l(int i3, int i10, int i11) {
        if (i3 >= this.f10610g) {
            i3 = -((n() - i3) + 2);
        }
        while (i11 < i10) {
            this.f10606b[(p(i11) * 5) + 2] = i3;
            int i12 = this.f10606b[(p(i11) * 5) + 3] + i11;
            l(i11, i12, i11 + 1);
            i11 = i12;
        }
    }

    public final int m() {
        return this.f10606b.length / 5;
    }

    public final int n() {
        return m() - this.f10611h;
    }

    public final int o() {
        return this.c.length - this.f10613l;
    }

    public final int p(int i3) {
        return i3 < this.f10610g ? i3 : i3 + this.f10611h;
    }

    public final int q(int i3) {
        return C0663c.j(p(i3), this.f10606b);
    }

    public final void r(int i3) {
        if (i3 > 0) {
            int i10 = this.f10620s;
            u(i10);
            int i11 = this.f10610g;
            int i12 = this.f10611h;
            int[] iArr = this.f10606b;
            int length = iArr.length / 5;
            int i13 = length - i12;
            if (i12 < i3) {
                int iMax = Math.max(Math.max(length * 2, i13 + i3), 32);
                int[] iArr2 = new int[iMax * 5];
                int i14 = iMax - i13;
                kotlin.collections.p.f0(0, 0, iArr, iArr2, i11 * 5);
                kotlin.collections.p.f0((i11 + i14) * 5, (i12 + i11) * 5, iArr, iArr2, length * 5);
                this.f10606b = iArr2;
                i12 = i14;
            }
            int i15 = this.f10621t;
            if (i15 >= i11) {
                this.f10621t = i15 + i3;
            }
            int i16 = i11 + i3;
            this.f10610g = i16;
            this.f10611h = i12 - i3;
            int iH = h(i13 > 0 ? f(p(i10 + i3), this.f10606b) : 0, this.f10614m >= i11 ? this.k : 0, this.f10613l, this.c.length);
            for (int i17 = i11; i17 < i16; i17++) {
                this.f10606b[(i17 * 5) + 4] = iH;
            }
            int i18 = this.f10614m;
            if (i18 >= i11) {
                this.f10614m = i18 + i3;
            }
        }
    }

    public final void s(int i3, int i10) {
        if (i3 > 0) {
            v(this.f10612i, i10);
            int i11 = this.k;
            int i12 = this.f10613l;
            if (i12 < i3) {
                Object[] objArr = this.c;
                int length = objArr.length;
                int i13 = length - i12;
                int iMax = Math.max(Math.max(length * 2, i13 + i3), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i14 = 0; i14 < iMax; i14++) {
                    objArr2[i14] = null;
                }
                int i15 = iMax - i13;
                kotlin.collections.p.i0(objArr, 0, objArr2, 0, i11);
                kotlin.collections.p.i0(objArr, i11 + i15, objArr2, i12 + i11, length);
                this.c = objArr2;
                i12 = i15;
            }
            int i16 = this.j;
            if (i16 >= i11) {
                this.j = i16 + i3;
            }
            this.k = i11 + i3;
            this.f10613l = i12 - i3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t(z0 z0Var, int i3) {
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        boolean z10 = false;
        C0663c.P(this.f10615n > 0);
        if (i3 == 0 && this.f10620s == 0 && this.f10605a.f11006b == 0) {
            int[] iArr = z0Var.f11005a;
            int i10 = iArr[(i3 * 5) + 3];
            int i11 = z0Var.f11006b;
            if (i10 == i11) {
                int[] iArr2 = this.f10606b;
                Object[] objArr3 = this.c;
                ArrayList arrayList = this.f10607d;
                HashMap map = this.f10608e;
                androidx.collection.p pVar = this.f10609f;
                Object[] objArr4 = z0Var.c;
                int i12 = z0Var.f11007d;
                HashMap map2 = z0Var.f11012i;
                androidx.collection.p pVar2 = z0Var.j;
                this.f10606b = iArr;
                this.c = objArr4;
                this.f10607d = z0Var.f11011h;
                this.f10610g = i11;
                this.f10611h = (iArr.length / 5) - i11;
                this.k = i12;
                this.f10613l = objArr4.length - i12;
                this.f10614m = i11;
                this.f10608e = map2;
                this.f10609f = pVar2;
                z0Var.f11005a = iArr2;
                z0Var.f11006b = objArr2 == true ? 1 : 0;
                z0Var.c = objArr3;
                z0Var.f11007d = objArr == true ? 1 : 0;
                z0Var.f11011h = arrayList;
                z0Var.f11012i = map;
                z0Var.j = pVar;
                return;
            }
        }
        B0 b0E = z0Var.e();
        try {
            C0663c.G(b0E, i3, this, true, true, false);
        } finally {
            b0E.e(z10);
        }
    }

    public final String toString() {
        return "SlotWriter(current = " + this.f10620s + " end=" + this.f10621t + " size = " + n() + " gap=" + this.f10610g + Soundex.SILENT_MARKER + (this.f10610g + this.f10611h) + ')';
    }

    public final void u(int i3) {
        C0661b c0661b;
        int i10;
        C0661b c0661b2;
        int i11;
        int i12;
        int i13 = this.f10611h;
        int i14 = this.f10610g;
        if (i14 != i3) {
            if (!this.f10607d.isEmpty()) {
                int iM = m() - this.f10611h;
                if (i14 < i3) {
                    for (int iN = C0663c.n(this.f10607d, i14, iM); iN < this.f10607d.size() && (i11 = (c0661b2 = (C0661b) this.f10607d.get(iN)).f10676a) < 0 && (i12 = i11 + iM) < i3; iN++) {
                        c0661b2.f10676a = i12;
                    }
                } else {
                    for (int iN2 = C0663c.n(this.f10607d, i3, iM); iN2 < this.f10607d.size() && (i10 = (c0661b = (C0661b) this.f10607d.get(iN2)).f10676a) >= 0; iN2++) {
                        c0661b.f10676a = -(iM - i10);
                    }
                }
            }
            if (i13 > 0) {
                int[] iArr = this.f10606b;
                int i15 = i3 * 5;
                int i16 = i13 * 5;
                int i17 = i14 * 5;
                if (i3 < i14) {
                    kotlin.collections.p.f0(i16 + i15, i15, iArr, iArr, i17);
                } else {
                    kotlin.collections.p.f0(i17, i17 + i16, iArr, iArr, i15 + i16);
                }
            }
            if (i3 < i14) {
                i14 = i3 + i13;
            }
            int iM2 = m();
            C0663c.P(i14 < iM2);
            while (i14 < iM2) {
                int i18 = (i14 * 5) + 2;
                int i19 = this.f10606b[i18];
                int iN3 = i19 > -2 ? i19 : (n() + i19) - (-2);
                if (iN3 >= i3) {
                    iN3 = -((n() - iN3) - (-2));
                }
                if (iN3 != i19) {
                    this.f10606b[i18] = iN3;
                }
                i14++;
                if (i14 == i3) {
                    i14 += i13;
                }
            }
        }
        this.f10610g = i3;
    }

    public final void v(int i3, int i10) {
        int i11 = this.f10613l;
        int i12 = this.k;
        int i13 = this.f10614m;
        if (i12 != i3) {
            Object[] objArr = this.c;
            if (i3 < i12) {
                kotlin.collections.p.i0(objArr, i3 + i11, objArr, i3, i12);
            } else {
                kotlin.collections.p.i0(objArr, i12, objArr, i12 + i11, i3 + i11);
            }
        }
        int iMin = Math.min(i10 + 1, n());
        if (i13 != iMin) {
            int length = this.c.length - i11;
            if (iMin < i13) {
                int iP = p(iMin);
                int iP2 = p(i13);
                int i14 = this.f10610g;
                while (iP < iP2) {
                    int[] iArr = this.f10606b;
                    int i15 = (iP * 5) + 4;
                    int i16 = iArr[i15];
                    if (i16 < 0) {
                        C0663c.u("Unexpected anchor value, expected a positive anchor");
                        throw null;
                    }
                    iArr[i15] = -((length - i16) + 1);
                    iP++;
                    if (iP == i14) {
                        iP += this.f10611h;
                    }
                }
            } else {
                int iP3 = p(i13);
                int iP4 = p(iMin);
                while (iP3 < iP4) {
                    int[] iArr2 = this.f10606b;
                    int i17 = (iP3 * 5) + 4;
                    int i18 = iArr2[i17];
                    if (i18 >= 0) {
                        C0663c.u("Unexpected anchor value, expected a negative anchor");
                        throw null;
                    }
                    iArr2[i17] = i18 + length + 1;
                    iP3++;
                    if (iP3 == this.f10610g) {
                        iP3 += this.f10611h;
                    }
                }
            }
            this.f10614m = iMin;
        }
        this.k = i3;
    }

    public final Object w(int i3) {
        int iP = p(i3);
        if (C0663c.m(iP, this.f10606b)) {
            return this.c[g(f(iP, this.f10606b))];
        }
        return null;
    }

    public final int x(int i3, int[] iArr) {
        int iP = C0663c.p(p(i3), iArr);
        return iP > -2 ? iP : (n() + iP) - (-2);
    }

    public final void y() {
        boolean z10;
        androidx.compose.animation.core.d0 d0Var = this.w;
        if (d0Var != null) {
            while (!d0Var.f8230a.isEmpty()) {
                int iC = d0Var.c();
                int iP = p(iC);
                int iQ = iC + 1;
                int iQ2 = q(iC) + iC;
                while (true) {
                    if (iQ >= iQ2) {
                        z10 = false;
                        break;
                    } else {
                        if ((this.f10606b[(p(iQ) * 5) + 1] & 201326592) != 0) {
                            z10 = true;
                            break;
                        }
                        iQ += q(iQ);
                    }
                }
                if (C0663c.h(iP, this.f10606b) != z10) {
                    int[] iArr = this.f10606b;
                    int i3 = (iP * 5) + 1;
                    if (z10) {
                        iArr[i3] = iArr[i3] | 67108864;
                    } else {
                        iArr[i3] = iArr[i3] & (-67108865);
                    }
                    int iX = x(iC, iArr);
                    if (iX >= 0) {
                        d0Var.a(iX);
                    }
                }
            }
        }
    }

    public final boolean z() {
        C0661b c0661bH;
        if (this.f10615n != 0) {
            C0663c.u("Cannot remove group while inserting");
            throw null;
        }
        int i3 = this.f10620s;
        int i10 = this.f10612i;
        int iF = f(p(i3), this.f10606b);
        int iP = p(this.f10620s);
        int iJ = C0663c.j(iP, this.f10606b) + this.f10620s;
        this.f10620s = iJ;
        this.f10612i = f(p(iJ), this.f10606b);
        int iO = C0663c.m(iP, this.f10606b) ? 1 : C0663c.o(iP, this.f10606b);
        int i11 = this.f10622u;
        HashMap map = this.f10608e;
        if (map != null && (c0661bH = H(i11)) != null) {
        }
        androidx.compose.animation.core.d0 d0Var = this.w;
        if (d0Var != null) {
            ArrayList arrayList = d0Var.f8230a;
            while (!arrayList.isEmpty() && ((Number) kotlin.collections.s.C0(arrayList)).intValue() >= i3) {
                d0Var.c();
            }
        }
        boolean zA = A(i3, this.f10620s - i3);
        B(iF, this.f10612i - iF, i3 - 1);
        this.f10620s = i3;
        this.f10612i = i10;
        this.f10616o -= iO;
        return zA;
    }
}
