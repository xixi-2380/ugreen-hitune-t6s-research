package com.google.android.exoplayer2;

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class X extends i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20710b;
    public final p146l4.I c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f20712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f20713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f20714g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i0[] f20715h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object[] f20716i;
    public final HashMap j;

    public X(ArrayList arrayList, p146l4.I i3) {
        this.c = i3;
        this.f20710b = i3.f35548b.length;
        int size = arrayList.size();
        this.f20713f = new int[size];
        this.f20714g = new int[size];
        this.f20715h = new i0[size];
        this.f20716i = new Object[size];
        this.j = new HashMap();
        Iterator it = arrayList.iterator();
        int iN = 0;
        int iH = 0;
        int i10 = 0;
        while (it.hasNext()) {
            I i11 = (I) it.next();
            this.f20715h[i10] = i11.b();
            this.f20714g[i10] = iN;
            this.f20713f[i10] = iH;
            iN += this.f20715h[i10].n();
            iH += this.f20715h[i10].h();
            this.f20716i[i10] = i11.a();
            this.j.put(this.f20716i[i10], Integer.valueOf(i10));
            i10++;
        }
        this.f20711d = iN;
        this.f20712e = iH;
    }

    @Override // com.google.android.exoplayer2.i0
    public final int a(boolean z10) {
        if (this.f20710b != 0) {
            int iP = 0;
            if (z10) {
                int[] iArr = this.c.f35548b;
                iP = iArr.length > 0 ? iArr[0] : -1;
            }
            do {
                i0[] i0VarArr = this.f20715h;
                if (!i0VarArr[iP].o()) {
                    return i0VarArr[iP].a(z10) + this.f20714g[iP];
                }
                iP = p(iP, z10);
            } while (iP != -1);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.i0
    public final int b(Object obj) {
        int iB;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            Integer num = (Integer) this.j.get(obj2);
            int iIntValue = num == null ? -1 : num.intValue();
            if (iIntValue != -1 && (iB = this.f20715h[iIntValue].b(obj3)) != -1) {
                return this.f20713f[iIntValue] + iB;
            }
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.i0
    public final int c(boolean z10) {
        int iQ;
        int i3 = this.f20710b;
        if (i3 != 0) {
            if (z10) {
                int[] iArr = this.c.f35548b;
                iQ = iArr.length > 0 ? iArr[iArr.length - 1] : -1;
            } else {
                iQ = i3 - 1;
            }
            do {
                i0[] i0VarArr = this.f20715h;
                if (!i0VarArr[iQ].o()) {
                    return i0VarArr[iQ].c(z10) + this.f20714g[iQ];
                }
                iQ = q(iQ, z10);
            } while (iQ != -1);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.i0
    public final int e(int i3, int i10, boolean z10) {
        int[] iArr = this.f20714g;
        int iC = C4.G.c(i3 + 1, iArr);
        int i11 = iArr[iC];
        i0[] i0VarArr = this.f20715h;
        int iE = i0VarArr[iC].e(i3 - i11, i10 == 2 ? 0 : i10, z10);
        if (iE != -1) {
            return i11 + iE;
        }
        int iP = p(iC, z10);
        while (iP != -1 && i0VarArr[iP].o()) {
            iP = p(iP, z10);
        }
        if (iP != -1) {
            return i0VarArr[iP].a(z10) + iArr[iP];
        }
        if (i10 == 2) {
            return a(z10);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.i0
    public final g0 f(int i3, g0 g0Var, boolean z10) {
        int[] iArr = this.f20713f;
        int iC = C4.G.c(i3 + 1, iArr);
        int i10 = this.f20714g[iC];
        this.f20715h[iC].f(i3 - iArr[iC], g0Var, z10);
        g0Var.c += i10;
        if (z10) {
            Object obj = this.f20716i[iC];
            Object obj2 = g0Var.f20797b;
            obj2.getClass();
            g0Var.f20797b = Pair.create(obj, obj2);
        }
        return g0Var;
    }

    @Override // com.google.android.exoplayer2.i0
    public final g0 g(Object obj, g0 g0Var) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.j.get(obj2);
        int iIntValue = num == null ? -1 : num.intValue();
        int i3 = this.f20714g[iIntValue];
        this.f20715h[iIntValue].g(obj3, g0Var);
        g0Var.c += i3;
        g0Var.f20797b = obj;
        return g0Var;
    }

    @Override // com.google.android.exoplayer2.i0
    public final int h() {
        return this.f20712e;
    }

    @Override // com.google.android.exoplayer2.i0
    public final int k(int i3, int i10, boolean z10) {
        int[] iArr = this.f20714g;
        int iC = C4.G.c(i3 + 1, iArr);
        int i11 = iArr[iC];
        i0[] i0VarArr = this.f20715h;
        int iK = i0VarArr[iC].k(i3 - i11, i10 == 2 ? 0 : i10, z10);
        if (iK != -1) {
            return i11 + iK;
        }
        int iQ = q(iC, z10);
        while (iQ != -1 && i0VarArr[iQ].o()) {
            iQ = q(iQ, z10);
        }
        if (iQ != -1) {
            return i0VarArr[iQ].c(z10) + iArr[iQ];
        }
        if (i10 == 2) {
            return c(z10);
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.i0
    public final Object l(int i3) {
        int[] iArr = this.f20713f;
        int iC = C4.G.c(i3 + 1, iArr);
        return Pair.create(this.f20716i[iC], this.f20715h[iC].l(i3 - iArr[iC]));
    }

    @Override // com.google.android.exoplayer2.i0
    public final h0 m(int i3, h0 h0Var, long j) {
        int[] iArr = this.f20714g;
        int iC = C4.G.c(i3 + 1, iArr);
        int i10 = iArr[iC];
        int i11 = this.f20713f[iC];
        this.f20715h[iC].m(i3 - i10, h0Var, j);
        Object objCreate = this.f20716i[iC];
        if (!h0.f20810p.equals(h0Var.f20812a)) {
            objCreate = Pair.create(objCreate, h0Var.f20812a);
        }
        h0Var.f20812a = objCreate;
        h0Var.f20822n += i11;
        h0Var.f20823o += i11;
        return h0Var;
    }

    @Override // com.google.android.exoplayer2.i0
    public final int n() {
        return this.f20711d;
    }

    public final int p(int i3, boolean z10) {
        if (!z10) {
            if (i3 < this.f20710b - 1) {
                return i3 + 1;
            }
            return -1;
        }
        p146l4.I i10 = this.c;
        int i11 = i10.c[i3] + 1;
        int[] iArr = i10.f35548b;
        if (i11 < iArr.length) {
            return iArr[i11];
        }
        return -1;
    }

    public final int q(int i3, boolean z10) {
        if (!z10) {
            if (i3 > 0) {
                return i3 - 1;
            }
            return -1;
        }
        p146l4.I i10 = this.c;
        int i11 = i10.c[i3] - 1;
        if (i11 >= 0) {
            return i10.f35548b[i11];
        }
        return -1;
    }
}
