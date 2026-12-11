package p003a4;

import C4.AbstractC0166a;
import C4.G;
import C4.r;
import C4.s;
import C4.w;
import R3.l;
import R3.v;
import android.util.SparseArray;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import java.util.ArrayList;
import java.util.Arrays;
import p195p6.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class o implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f7248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7249b;
    public final boolean c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f7253g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f7255i;
    public v j;
    public n k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7256l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f7257m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7258n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean[] f7254h = new boolean[3];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f7250d = new t(7);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f7251e = new t(8);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t f7252f = new t(6);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final w f7259o = new w(0, (byte) 0);

    public o(A a2, boolean z10, boolean z11) {
        this.f7248a = a2;
        this.f7249b = z10;
        this.c = z11;
    }

    @Override // p003a4.g
    public final void a() {
        this.f7253g = 0L;
        this.f7258n = false;
        AbstractC0166a.k(this.f7254h);
        this.f7250d.c();
        this.f7251e.c();
        this.f7252f.c();
        n nVar = this.k;
        if (nVar != null) {
            nVar.k = false;
            nVar.f7244o = false;
            m mVar = nVar.f7243n;
            mVar.f7221b = false;
            mVar.f7220a = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0059  */
    /* JADX WARN: Code duplicated, block: B:81:0x0225  */
    /* JADX WARN: Code duplicated, block: B:82:0x0227  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p003a4.g
    public final void b(w wVar) {
        int i3;
        int i10;
        byte[] bArr;
        int i11;
        long j;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z10;
        AbstractC0166a.j(this.j);
        int i16 = G.f575a;
        int i17 = wVar.c;
        int i18 = wVar.f647d;
        byte[] bArr2 = wVar.f646b;
        this.f7253g += (long) wVar.b();
        this.j.c(wVar.b(), wVar);
        while (true) {
            int iN = AbstractC0166a.n(bArr2, i17, i18, this.f7254h);
            if (iN == i18) {
                f(i17, i18, bArr2);
                return;
            }
            int i19 = iN + 3;
            int i20 = bArr2[i19] & 31;
            int i21 = iN - i17;
            if (i21 > 0) {
                f(i17, iN, bArr2);
            }
            int i22 = i18 - iN;
            long j2 = this.f7253g - ((long) i22);
            int i23 = i21 < 0 ? -i21 : 0;
            long j3 = this.f7257m;
            boolean z11 = this.f7256l;
            t tVar = this.f7250d;
            t tVar2 = this.f7251e;
            if (!z11 || this.k.c) {
                tVar.b(i23);
                tVar2.b(i23);
                if (this.f7256l) {
                    i3 = i22;
                    i10 = i18;
                    bArr = bArr2;
                    i11 = i19;
                    j = j2;
                    if (tVar.c) {
                        s sVarT = AbstractC0166a.t(3, tVar.f7311e, tVar.f7310d);
                        this.k.f7235d.append(sVarT.f626d, sVarT);
                        tVar.c();
                    } else if (tVar2.c) {
                        C4.v vVar = new C4.v(tVar2.f7310d, 3, tVar2.f7311e);
                        vVar.q(8);
                        int iK = vVar.k();
                        int iK2 = vVar.k();
                        vVar.p();
                        this.k.f7236e.append(iK, new r(iK, iK2, vVar.g()));
                        tVar2.c();
                    }
                } else if (tVar.c && tVar2.c) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Arrays.copyOf(tVar.f7310d, tVar.f7311e));
                    arrayList.add(Arrays.copyOf(tVar2.f7310d, tVar2.f7311e));
                    i3 = i22;
                    s sVarT2 = AbstractC0166a.t(3, tVar.f7311e, tVar.f7310d);
                    i10 = i18;
                    bArr = bArr2;
                    C4.v vVar2 = new C4.v(tVar2.f7310d, 3, tVar2.f7311e);
                    vVar2.q(8);
                    int iK3 = vVar2.k();
                    int iK4 = vVar2.k();
                    vVar2.p();
                    r rVar = new r(iK3, iK4, vVar2.g());
                    i11 = i19;
                    String str = String.format("avc1.%02X%02X%02X", Integer.valueOf(sVarT2.f624a), Integer.valueOf(sVarT2.f625b), Integer.valueOf(sVarT2.c));
                    v vVar3 = this.j;
                    C1154x c1154x = new C1154x();
                    j = j2;
                    c1154x.f20934a = this.f7255i;
                    c1154x.k = "video/avc";
                    c1154x.f20940h = str;
                    c1154x.f20946p = sVarT2.f627e;
                    c1154x.f20947q = sVarT2.f628f;
                    c1154x.f20950t = sVarT2.f629g;
                    c1154x.f20943m = arrayList;
                    vVar3.a(new C1155y(c1154x));
                    this.f7256l = true;
                    this.k.f7235d.append(sVarT2.f626d, sVarT2);
                    this.k.f7236e.append(iK3, rVar);
                    tVar.c();
                    tVar2.c();
                } else {
                    i3 = i22;
                    i10 = i18;
                    bArr = bArr2;
                    i11 = i19;
                    j = j2;
                }
            } else {
                i3 = i22;
                i10 = i18;
                bArr = bArr2;
                i11 = i19;
                j = j2;
            }
            t tVar3 = this.f7252f;
            if (tVar3.b(i23)) {
                int iV = AbstractC0166a.v(tVar3.f7311e, tVar3.f7310d);
                byte[] bArr3 = tVar3.f7310d;
                w wVar2 = this.f7259o;
                wVar2.y(iV, bArr3);
                wVar2.A(4);
                a.i(j3, wVar2, this.f7248a.c);
            }
            n nVar = this.k;
            boolean z12 = this.f7256l;
            boolean z13 = this.f7258n;
            if (nVar.f7240i == 9) {
                if (z12 && nVar.f7244o) {
                    long j9 = nVar.j;
                    nVar.f7233a.d(nVar.f7246q, nVar.f7247r ? 1 : 0, (int) (j9 - nVar.f7245p), i3 + ((int) (j - j9)), null);
                }
                nVar.f7245p = nVar.j;
                nVar.f7246q = nVar.f7241l;
                nVar.f7247r = false;
                nVar.f7244o = true;
            } else if (nVar.c) {
                m mVar = nVar.f7243n;
                m mVar2 = nVar.f7242m;
                if (mVar.f7220a) {
                    if (mVar2.f7220a) {
                        s sVar = mVar.c;
                        AbstractC0166a.j(sVar);
                        s sVar2 = mVar2.c;
                        AbstractC0166a.j(sVar2);
                        int i24 = sVar2.k;
                        if (mVar.f7224f != mVar2.f7224f || mVar.f7225g != mVar2.f7225g || mVar.f7226h != mVar2.f7226h || ((mVar.f7227i && mVar2.f7227i && mVar.j != mVar2.j) || (((i13 = mVar.f7222d) != (i14 = mVar2.f7222d) && (i13 == 0 || i14 == 0)) || (((i15 = sVar.k) == 0 && i24 == 0 && (mVar.f7229m != mVar2.f7229m || mVar.f7230n != mVar2.f7230n)) || ((i15 == 1 && i24 == 1 && (mVar.f7231o != mVar2.f7231o || mVar.f7232p != mVar2.f7232p)) || (z10 = mVar.k) != mVar2.k || (z10 && mVar.f7228l != mVar2.f7228l)))))) {
                            if (z12) {
                                long j10 = nVar.j;
                                nVar.f7233a.d(nVar.f7246q, nVar.f7247r ? 1 : 0, (int) (j10 - nVar.f7245p), i3 + ((int) (j - j10)), null);
                            }
                            nVar.f7245p = nVar.j;
                            nVar.f7246q = nVar.f7241l;
                            nVar.f7247r = false;
                            nVar.f7244o = true;
                        }
                    } else {
                        if (z12) {
                            long j11 = nVar.j;
                            nVar.f7233a.d(nVar.f7246q, nVar.f7247r ? 1 : 0, (int) (j11 - nVar.f7245p), i3 + ((int) (j - j11)), null);
                        }
                        nVar.f7245p = nVar.j;
                        nVar.f7246q = nVar.f7241l;
                        nVar.f7247r = false;
                        nVar.f7244o = true;
                    }
                }
            }
            if (nVar.f7234b) {
                m mVar3 = nVar.f7243n;
                z13 = mVar3.f7221b && ((i12 = mVar3.f7223e) == 7 || i12 == 2);
            }
            boolean z14 = nVar.f7247r;
            int i25 = nVar.f7240i;
            boolean z15 = z14 | (i25 == 5 || (z13 && i25 == 1));
            nVar.f7247r = z15;
            if (z15) {
                this.f7258n = false;
            }
            long j12 = this.f7257m;
            if (!this.f7256l || this.k.c) {
                tVar.d(i20);
                tVar2.d(i20);
            }
            tVar3.d(i20);
            n nVar2 = this.k;
            nVar2.f7240i = i20;
            nVar2.f7241l = j12;
            nVar2.j = j;
            if ((nVar2.f7234b && i20 == 1) || (nVar2.c && (i20 == 5 || i20 == 1 || i20 == 2))) {
                m mVar4 = nVar2.f7242m;
                nVar2.f7242m = nVar2.f7243n;
                nVar2.f7243n = mVar4;
                mVar4.f7221b = false;
                mVar4.f7220a = false;
                nVar2.f7239h = 0;
                nVar2.k = true;
            }
            i18 = i10;
            bArr2 = bArr;
            i17 = i11;
        }
    }

    @Override // p003a4.g
    public final void c(l lVar, D d10) {
        d10.b();
        d10.c();
        this.f7255i = (String) d10.f7133e;
        d10.c();
        v vVarN = lVar.n(d10.c, 2);
        this.j = vVarN;
        this.k = new n(vVarN, this.f7249b, this.c);
        this.f7248a.b(lVar, d10);
    }

    @Override // p003a4.g
    public final void e(int i3, long j) {
        this.f7257m = j;
        this.f7258n = ((i3 & 2) != 0) | this.f7258n;
    }

    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0102  */
    /* JADX WARN: Code duplicated, block: B:59:0x0104  */
    /* JADX WARN: Code duplicated, block: B:61:0x0107  */
    /* JADX WARN: Code duplicated, block: B:64:0x010e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0113  */
    /* JADX WARN: Code duplicated, block: B:68:0x0118  */
    /* JADX WARN: Code duplicated, block: B:71:0x011f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0135  */
    /* JADX WARN: Code duplicated, block: B:81:0x0137  */
    public final void f(int i3, int i10, byte[] bArr) {
        boolean zG;
        boolean zG2;
        boolean z10;
        boolean z11;
        int iK;
        int i11;
        int iL;
        int iL2;
        int iH;
        int iL3;
        if (!this.f7256l || this.k.c) {
            this.f7250d.a(i3, i10, bArr);
            this.f7251e.a(i3, i10, bArr);
        }
        this.f7252f.a(i3, i10, bArr);
        n nVar = this.k;
        SparseArray sparseArray = nVar.f7236e;
        C4.v vVar = nVar.f7237f;
        if (nVar.k) {
            int i12 = i10 - i3;
            byte[] bArr2 = nVar.f7238g;
            int length = bArr2.length;
            int i13 = nVar.f7239h + i12;
            if (length < i13) {
                nVar.f7238g = Arrays.copyOf(bArr2, i13 * 2);
            }
            System.arraycopy(bArr, i3, nVar.f7238g, nVar.f7239h, i12);
            int i14 = nVar.f7239h + i12;
            nVar.f7239h = i14;
            vVar.f642b = nVar.f7238g;
            vVar.f643d = 0;
            vVar.c = i14;
            vVar.f644e = 0;
            vVar.a();
            if (vVar.d(8)) {
                vVar.p();
                int iH2 = vVar.h(2);
                vVar.q(5);
                if (vVar.e()) {
                    vVar.k();
                    if (vVar.e()) {
                        int iK2 = vVar.k();
                        if (!nVar.c) {
                            nVar.k = false;
                            m mVar = nVar.f7243n;
                            mVar.f7223e = iK2;
                            mVar.f7221b = true;
                            return;
                        }
                        if (vVar.e()) {
                            int iK3 = vVar.k();
                            if (sparseArray.indexOfKey(iK3) < 0) {
                                nVar.k = false;
                                return;
                            }
                            r rVar = (r) sparseArray.get(iK3);
                            SparseArray sparseArray2 = nVar.f7235d;
                            int i15 = rVar.f622a;
                            boolean z12 = rVar.f623b;
                            s sVar = (s) sparseArray2.get(i15);
                            boolean z13 = sVar.f630h;
                            int i16 = sVar.f632l;
                            int i17 = sVar.j;
                            if (z13) {
                                if (!vVar.d(2)) {
                                    return;
                                } else {
                                    vVar.q(2);
                                }
                            }
                            if (vVar.d(i17)) {
                                int iH3 = vVar.h(i17);
                                if (!sVar.f631i) {
                                    if (vVar.d(1)) {
                                        zG = vVar.g();
                                        if (!zG) {
                                            zG2 = false;
                                        } else {
                                            if (!vVar.d(1)) {
                                                return;
                                            }
                                            zG2 = vVar.g();
                                            z10 = true;
                                        }
                                        if (nVar.f7240i == 5) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                        if (z11) {
                                            iK = 0;
                                        } else if (!vVar.e()) {
                                            return;
                                        } else {
                                            iK = vVar.k();
                                        }
                                        i11 = sVar.k;
                                        if (i11 == 0) {
                                            if (i11 == 1 || sVar.f633m) {
                                                iL = 0;
                                                iL2 = 0;
                                                iH = 0;
                                            } else {
                                                if (!vVar.e()) {
                                                    return;
                                                }
                                                iL3 = vVar.l();
                                                if (!z12 || zG) {
                                                    iL = 0;
                                                    iL2 = 0;
                                                } else {
                                                    if (!vVar.e()) {
                                                        return;
                                                    }
                                                    iL2 = vVar.l();
                                                    iL = 0;
                                                }
                                                iH = 0;
                                            }
                                            m mVar2 = nVar.f7243n;
                                            mVar2.c = sVar;
                                            mVar2.f7222d = iH2;
                                            mVar2.f7223e = iK2;
                                            mVar2.f7224f = iH3;
                                            mVar2.f7225g = iK3;
                                            mVar2.f7226h = zG;
                                            mVar2.f7227i = z10;
                                            mVar2.j = zG2;
                                            mVar2.k = z11;
                                            mVar2.f7228l = iK;
                                            mVar2.f7229m = iH;
                                            mVar2.f7230n = iL;
                                            mVar2.f7231o = iL3;
                                            mVar2.f7232p = iL2;
                                            mVar2.f7220a = true;
                                            mVar2.f7221b = true;
                                            nVar.k = false;
                                        }
                                        if (!vVar.d(i16)) {
                                            return;
                                        }
                                        iH = vVar.h(i16);
                                        if (z12 || zG) {
                                            iL = 0;
                                        } else if (!vVar.e()) {
                                            return;
                                        } else {
                                            iL = vVar.l();
                                        }
                                        iL2 = 0;
                                        iL3 = 0;
                                        m mVar3 = nVar.f7243n;
                                        mVar3.c = sVar;
                                        mVar3.f7222d = iH2;
                                        mVar3.f7223e = iK2;
                                        mVar3.f7224f = iH3;
                                        mVar3.f7225g = iK3;
                                        mVar3.f7226h = zG;
                                        mVar3.f7227i = z10;
                                        mVar3.j = zG2;
                                        mVar3.k = z11;
                                        mVar3.f7228l = iK;
                                        mVar3.f7229m = iH;
                                        mVar3.f7230n = iL;
                                        mVar3.f7231o = iL3;
                                        mVar3.f7232p = iL2;
                                        mVar3.f7220a = true;
                                        mVar3.f7221b = true;
                                        nVar.k = false;
                                    }
                                    return;
                                }
                                zG = false;
                                zG2 = false;
                                z10 = zG2;
                                if (nVar.f7240i == 5) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z11) {
                                    iK = 0;
                                } else if (!vVar.e()) {
                                    return;
                                } else {
                                    iK = vVar.k();
                                }
                                i11 = sVar.k;
                                if (i11 == 0) {
                                    if (i11 == 1) {
                                    }
                                    iL = 0;
                                    iL2 = 0;
                                    iH = 0;
                                } else {
                                    if (!vVar.d(i16)) {
                                        return;
                                    }
                                    iH = vVar.h(i16);
                                    if (z12) {
                                        iL = 0;
                                    } else {
                                        iL = 0;
                                    }
                                    iL2 = 0;
                                }
                                iL3 = 0;
                                m mVar4 = nVar.f7243n;
                                mVar4.c = sVar;
                                mVar4.f7222d = iH2;
                                mVar4.f7223e = iK2;
                                mVar4.f7224f = iH3;
                                mVar4.f7225g = iK3;
                                mVar4.f7226h = zG;
                                mVar4.f7227i = z10;
                                mVar4.j = zG2;
                                mVar4.k = z11;
                                mVar4.f7228l = iK;
                                mVar4.f7229m = iH;
                                mVar4.f7230n = iL;
                                mVar4.f7231o = iL3;
                                mVar4.f7232p = iL2;
                                mVar4.f7220a = true;
                                mVar4.f7221b = true;
                                nVar.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // p003a4.g
    public final void d() {
    }
}
