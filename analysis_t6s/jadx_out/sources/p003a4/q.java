package p003a4;

import C4.AbstractC0166a;
import C4.G;
import C4.w;
import R3.l;
import R3.v;
import androidx.media3.common.d;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.realsil.sdk.bbpro.params.Mmi;
import java.util.Collections;
import p195p6.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class q implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f7270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f7271b;
    public v c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p f7272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7273e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f7278l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f7279m;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f7274f = new boolean[3];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t f7275g = new t(32);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final t f7276h = new t(33);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final t f7277i = new t(34);
    public final t j = new t(39);
    public final t k = new t(40);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final w f7280n = new w(0, (byte) 0);

    public q(A a2) {
        this.f7270a = a2;
    }

    @Override // p003a4.g
    public final void a() {
        this.f7278l = 0L;
        AbstractC0166a.k(this.f7274f);
        this.f7275g.c();
        this.f7276h.c();
        this.f7277i.c();
        this.j.c();
        this.k.c();
        p pVar = this.f7272d;
        if (pVar != null) {
            pVar.f7264f = false;
            pVar.f7265g = false;
            pVar.f7266h = false;
            pVar.f7267i = false;
            pVar.j = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:141:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:195:0x0429  */
    /* JADX WARN: Code duplicated, block: B:200:0x0432  */
    /* JADX WARN: Code duplicated, block: B:203:0x0439  */
    /* JADX WARN: Code duplicated, block: B:211:0x0442 A[SYNTHETIC] */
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
        t tVar;
        boolean z10;
        boolean z11;
        boolean z12;
        int i10;
        float f10;
        AbstractC0166a.j(this.c);
        int i11 = G.f575a;
        while (wVar.b() > 0) {
            int i12 = wVar.c;
            int i13 = wVar.f647d;
            byte[] bArr = wVar.f646b;
            this.f7278l += (long) wVar.b();
            this.c.c(wVar.b(), wVar);
            while (i12 < i13) {
                int iN = AbstractC0166a.n(bArr, i12, i13, this.f7274f);
                if (iN == i13) {
                    f(i12, i13, bArr);
                    return;
                }
                int i14 = iN + 3;
                int i15 = (bArr[i14] & Mmi.AU_MMI_RWS_SYNC_LK_SEC) >> 1;
                int i16 = iN - i12;
                if (i16 > 0) {
                    f(i12, iN, bArr);
                }
                int i17 = i13 - iN;
                long j = this.f7278l - ((long) i17);
                int i18 = i16 < 0 ? -i16 : 0;
                long j2 = this.f7279m;
                v[] vVarArr = this.f7270a.c;
                p pVar = this.f7272d;
                boolean z13 = this.f7273e;
                if (pVar.j && pVar.f7265g) {
                    pVar.f7269m = pVar.c;
                    pVar.j = false;
                } else if (pVar.f7266h || pVar.f7265g) {
                    if (z13 && pVar.f7267i) {
                        long j3 = pVar.f7261b;
                        pVar.f7260a.d(pVar.f7268l, pVar.f7269m ? 1 : 0, (int) (j3 - pVar.k), i17 + ((int) (j - j3)), null);
                    }
                    pVar.k = pVar.f7261b;
                    pVar.f7268l = pVar.f7263e;
                    pVar.f7269m = pVar.c;
                    pVar.f7267i = true;
                }
                boolean z14 = this.f7273e;
                t tVar2 = this.f7275g;
                t tVar3 = this.f7276h;
                t tVar4 = this.f7277i;
                if (z14) {
                    i3 = 5;
                } else {
                    tVar2.b(i18);
                    tVar3.b(i18);
                    tVar4.b(i18);
                    i3 = 5;
                    if (tVar2.c && tVar3.c && tVar4.c) {
                        v vVar = this.c;
                        String str = this.f7271b;
                        int i19 = tVar2.f7311e;
                        byte[] bArr2 = new byte[tVar3.f7311e + i19 + tVar4.f7311e];
                        System.arraycopy(tVar2.f7310d, 0, bArr2, 0, i19);
                        System.arraycopy(tVar3.f7310d, 0, bArr2, tVar2.f7311e, tVar3.f7311e);
                        System.arraycopy(tVar4.f7310d, 0, bArr2, tVar2.f7311e + tVar3.f7311e, tVar4.f7311e);
                        C4.v vVar2 = new C4.v(tVar3.f7310d, 0, tVar3.f7311e);
                        vVar2.q(44);
                        int iH = vVar2.h(3);
                        vVar2.p();
                        vVar2.q(88);
                        vVar2.q(8);
                        int i20 = 0;
                        for (int i21 = 0; i21 < iH; i21++) {
                            if (vVar2.g()) {
                                i20 += 89;
                            }
                            if (vVar2.g()) {
                                i20 += 8;
                            }
                        }
                        vVar2.q(i20);
                        if (iH > 0) {
                            vVar2.q((8 - iH) * 2);
                        }
                        vVar2.k();
                        int iK = vVar2.k();
                        if (iK == 3) {
                            vVar2.p();
                        }
                        int iK2 = vVar2.k();
                        int iK3 = vVar2.k();
                        if (vVar2.g()) {
                            int iK4 = vVar2.k();
                            int iK5 = vVar2.k();
                            int iK6 = vVar2.k();
                            int iK7 = vVar2.k();
                            iK2 -= (iK4 + iK5) * ((iK == 1 || iK == 2) ? 2 : 1);
                            iK3 -= (iK6 + iK7) * (iK == 1 ? 2 : 1);
                        }
                        int i22 = iK2;
                        vVar2.k();
                        vVar2.k();
                        int iK8 = vVar2.k();
                        for (int i23 = vVar2.g() ? 0 : iH; i23 <= iH; i23++) {
                            vVar2.k();
                            vVar2.k();
                            vVar2.k();
                        }
                        vVar2.k();
                        vVar2.k();
                        vVar2.k();
                        vVar2.k();
                        vVar2.k();
                        vVar2.k();
                        int i24 = 4;
                        if (vVar2.g() && vVar2.g()) {
                            int i25 = 0;
                            while (i25 < i24) {
                                byte[] bArr3 = bArr2;
                                int i26 = i24;
                                for (int i27 = 0; i27 < 6; i27 += i25 == 3 ? 3 : 1) {
                                    if (vVar2.g()) {
                                        int iMin = Math.min(64, 1 << ((i25 << 1) + 4));
                                        if (i25 > 1) {
                                            vVar2.l();
                                        }
                                        for (int i28 = 0; i28 < iMin; i28++) {
                                            vVar2.l();
                                        }
                                    } else {
                                        vVar2.k();
                                    }
                                }
                                i25++;
                                i24 = i26;
                                bArr2 = bArr3;
                            }
                        }
                        byte[] bArr4 = bArr2;
                        int i29 = i24;
                        vVar2.q(2);
                        if (vVar2.g()) {
                            vVar2.q(8);
                            vVar2.k();
                            vVar2.k();
                            vVar2.p();
                        }
                        int i30 = 0;
                        int i31 = 0;
                        boolean zG = false;
                        for (int iK9 = vVar2.k(); i30 < iK9; iK9 = iK9) {
                            if (i30 != 0) {
                                zG = vVar2.g();
                            }
                            if (zG) {
                                vVar2.p();
                                vVar2.k();
                                for (int i32 = 0; i32 <= i31; i32++) {
                                    if (vVar2.g()) {
                                        vVar2.p();
                                    }
                                }
                            } else {
                                int iK10 = vVar2.k();
                                int iK11 = vVar2.k();
                                int i33 = iK10 + iK11;
                                for (int i34 = 0; i34 < iK10; i34++) {
                                    vVar2.k();
                                    vVar2.p();
                                }
                                for (int i35 = 0; i35 < iK11; i35++) {
                                    vVar2.k();
                                    vVar2.p();
                                }
                                i31 = i33;
                            }
                            i30++;
                        }
                        if (vVar2.g()) {
                            for (int i36 = 0; i36 < vVar2.k(); i36++) {
                                vVar2.q(iK8 + 5);
                            }
                        }
                        vVar2.q(2);
                        if (vVar2.g()) {
                            if (vVar2.g()) {
                                int iH2 = vVar2.h(8);
                                if (iH2 == 255) {
                                    int iH3 = vVar2.h(16);
                                    int iH4 = vVar2.h(16);
                                    if (iH3 == 0 || iH4 == 0) {
                                        f10 = 1.0f;
                                    } else {
                                        f10 = iH3 / iH4;
                                    }
                                } else {
                                    float[] fArr = AbstractC0166a.f585d;
                                    if (iH2 < 17) {
                                        f10 = fArr[iH2];
                                    } else {
                                        d.t(46, iH2, "Unexpected aspect_ratio_idc value: ", "H265Reader");
                                        f10 = 1.0f;
                                    }
                                }
                            } else {
                                f10 = 1.0f;
                            }
                            if (vVar2.g()) {
                                vVar2.p();
                            }
                            if (vVar2.g()) {
                                vVar2.q(i29);
                                if (vVar2.g()) {
                                    vVar2.q(24);
                                }
                            }
                            if (vVar2.g()) {
                                vVar2.k();
                                vVar2.k();
                            }
                            vVar2.p();
                            if (vVar2.g()) {
                                iK3 *= 2;
                            }
                            i10 = iK3;
                        } else {
                            i10 = iK3;
                            f10 = 1.0f;
                        }
                        byte[] bArr5 = tVar3.f7310d;
                        int i37 = tVar3.f7311e;
                        vVar2.f642b = bArr5;
                        vVar2.f643d = 0;
                        vVar2.c = i37;
                        vVar2.f644e = 0;
                        vVar2.a();
                        vVar2.q(24);
                        String strD = AbstractC0166a.d(vVar2);
                        C1154x c1154x = new C1154x();
                        c1154x.f20934a = str;
                        c1154x.k = "video/hevc";
                        c1154x.f20940h = strD;
                        c1154x.f20946p = i22;
                        c1154x.f20947q = i10;
                        c1154x.f20950t = f10;
                        c1154x.f20943m = Collections.singletonList(bArr4);
                        vVar.a(new C1155y(c1154x));
                        this.f7273e = true;
                    }
                }
                t tVar5 = this.j;
                boolean zB = tVar5.b(i18);
                w wVar2 = this.f7280n;
                if (zB) {
                    wVar2.y(AbstractC0166a.v(tVar5.f7311e, tVar5.f7310d), tVar5.f7310d);
                    wVar2.B(i3);
                    a.i(j2, wVar2, vVarArr);
                }
                t tVar6 = this.k;
                if (tVar6.b(i18)) {
                    wVar2.y(AbstractC0166a.v(tVar6.f7311e, tVar6.f7310d), tVar6.f7310d);
                    wVar2.B(5);
                    a.i(j2, wVar2, vVarArr);
                }
                long j9 = this.f7279m;
                p pVar2 = this.f7272d;
                boolean z15 = this.f7273e;
                pVar2.f7265g = false;
                pVar2.f7266h = false;
                pVar2.f7263e = j9;
                pVar2.f7262d = 0;
                pVar2.f7261b = j;
                int i38 = i15;
                if (i38 < 32 || i38 == 40) {
                    tVar = tVar3;
                    z10 = false;
                } else {
                    if (!pVar2.f7267i || pVar2.j) {
                        tVar = tVar3;
                        z10 = false;
                    } else {
                        if (z15) {
                            tVar = tVar3;
                            pVar2.f7260a.d(pVar2.f7268l, pVar2.f7269m ? 1 : 0, (int) (j - pVar2.k), i17, null);
                        } else {
                            tVar = tVar3;
                        }
                        z10 = false;
                        pVar2.f7267i = false;
                        i38 = i38;
                    }
                    if ((32 <= i38 && i38 <= 35) || i38 == 39) {
                        z11 = true;
                        pVar2.f7266h = !pVar2.j;
                        pVar2.j = true;
                    }
                    if (i38 >= 16 || i38 > 21) {
                        z12 = z10;
                    } else {
                        z12 = z11;
                    }
                    pVar2.c = z12;
                    if (z12 || i38 <= 9) {
                        z10 = z11;
                    }
                    pVar2.f7264f = z10;
                    if (!this.f7273e) {
                        tVar2.d(i38);
                        tVar.d(i38);
                        tVar4.d(i38);
                    }
                    tVar5.d(i38);
                    tVar6.d(i38);
                    i13 = i13;
                    bArr = bArr;
                    i12 = i14;
                }
                z11 = true;
                if (i38 >= 16) {
                    z12 = z10;
                } else {
                    z12 = z10;
                }
                pVar2.c = z12;
                if (z12) {
                    z10 = z11;
                } else {
                    z10 = z11;
                }
                pVar2.f7264f = z10;
                if (!this.f7273e) {
                    tVar2.d(i38);
                    tVar.d(i38);
                    tVar4.d(i38);
                }
                tVar5.d(i38);
                tVar6.d(i38);
                i13 = i13;
                bArr = bArr;
                i12 = i14;
            }
        }
    }

    @Override // p003a4.g
    public final void c(l lVar, D d10) {
        d10.b();
        d10.c();
        this.f7271b = (String) d10.f7133e;
        d10.c();
        v vVarN = lVar.n(d10.c, 2);
        this.c = vVarN;
        this.f7272d = new p(vVarN);
        this.f7270a.b(lVar, d10);
    }

    @Override // p003a4.g
    public final void e(int i3, long j) {
        this.f7279m = j;
    }

    public final void f(int i3, int i10, byte[] bArr) {
        p pVar = this.f7272d;
        if (pVar.f7264f) {
            int i11 = pVar.f7262d;
            int i12 = (i3 + 2) - i11;
            if (i12 < i10) {
                pVar.f7265g = (bArr[i12] & 128) != 0;
                pVar.f7264f = false;
            } else {
                pVar.f7262d = (i10 - i3) + i11;
            }
        }
        if (!this.f7273e) {
            this.f7275g.a(i3, i10, bArr);
            this.f7276h.a(i3, i10, bArr);
            this.f7277i.a(i3, i10, bArr);
        }
        this.j.a(i3, i10, bArr);
        this.k.a(i3, i10, bArr);
    }

    @Override // p003a4.g
    public final void d() {
    }
}
