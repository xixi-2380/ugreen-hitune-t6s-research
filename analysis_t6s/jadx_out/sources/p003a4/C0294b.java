package p003a4;

import C4.AbstractC0166a;
import C4.G;
import C4.v;
import C4.w;
import D4.g;
import N3.AbstractC0236a;
import R3.l;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: renamed from: a4.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0294b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f7137b;
    public final w c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f7138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f7139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public R3.v f7140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7141g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7142h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7143i;
    public long j;
    public C1155y k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7144l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f7145m;

    public C0294b(String str, int i3) {
        this.f7136a = i3;
        switch (i3) {
            case 1:
                byte[] bArr = new byte[16];
                this.f7137b = new v(bArr, 16);
                this.c = new w(bArr, 0, (byte) 0);
                this.f7141g = 0;
                this.f7142h = 0;
                this.f7143i = false;
                this.f7138d = str;
                break;
            default:
                byte[] bArr2 = new byte[128];
                this.f7137b = new v(bArr2, 128);
                this.c = new w(bArr2, 0, (byte) 0);
                this.f7141g = 0;
                this.f7138d = str;
                break;
        }
    }

    @Override // p003a4.g
    public final void a() {
        switch (this.f7136a) {
            case 0:
                this.f7141g = 0;
                this.f7142h = 0;
                this.f7143i = false;
                break;
            default:
                this.f7141g = 0;
                this.f7142h = 0;
                this.f7143i = false;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:171:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:192:0x033f  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p003a4.g
    public final void b(w wVar) {
        int i3;
        int i10;
        int i11;
        String str;
        int iH;
        int i12;
        byte b10;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        switch (this.f7136a) {
            case 0:
                AbstractC0166a.j(this.f7140f);
                while (wVar.b() > 0) {
                    int i22 = this.f7141g;
                    w wVar2 = this.c;
                    if (i22 == 0) {
                        while (wVar.b() > 0) {
                            if (this.f7143i) {
                                int iQ = wVar.q();
                                if (iQ == 119) {
                                    this.f7143i = false;
                                    this.f7141g = 1;
                                    byte[] bArr = wVar2.f646b;
                                    bArr[0] = 11;
                                    bArr[1] = Mmi.AU_MMI_RWS_POWER_OFF;
                                    this.f7142h = 2;
                                }
                                this.f7143i = iQ == 11;
                            } else {
                                this.f7143i = wVar.q() == 11;
                            }
                            break;
                        }
                    } else if (i22 == 1) {
                        byte[] bArr2 = wVar2.f646b;
                        int iMin = Math.min(wVar.b(), 128 - this.f7142h);
                        wVar.e(this.f7142h, iMin, bArr2);
                        int i23 = this.f7142h + iMin;
                        this.f7142h = i23;
                        if (i23 == 128) {
                            v vVar = this.f7137b;
                            vVar.n(0);
                            int[] iArr = AbstractC0236a.f3567f;
                            int[] iArr2 = AbstractC0236a.f3565d;
                            int i24 = (vVar.c * 8) + vVar.f643d;
                            vVar.q(40);
                            Object[] objArr = vVar.h(5) > 10;
                            vVar.n(i24);
                            if (objArr == true) {
                                vVar.q(16);
                                int iH2 = vVar.h(2);
                                if (iH2 == 0) {
                                    b10 = 0;
                                } else if (iH2 != 1) {
                                    b10 = iH2 != 2 ? (byte) -1 : (byte) 2;
                                } else {
                                    b10 = 1;
                                }
                                vVar.q(3);
                                iH = (vVar.h(11) + 1) * 2;
                                int iH3 = vVar.h(2);
                                if (iH3 == 3) {
                                    i12 = AbstractC0236a.f3566e[vVar.h(2)];
                                    i13 = 3;
                                    i14 = 6;
                                } else {
                                    int iH4 = vVar.h(2);
                                    int i25 = AbstractC0236a.c[iH4];
                                    i12 = iArr2[iH3];
                                    i13 = iH4;
                                    i14 = i25;
                                }
                                i11 = i14 * 256;
                                int iH5 = vVar.h(3);
                                boolean zG = vVar.g();
                                i10 = iArr[iH5] + (zG ? 1 : 0);
                                vVar.q(10);
                                if (vVar.g()) {
                                    vVar.q(8);
                                }
                                if (iH5 == 0) {
                                    vVar.q(5);
                                    if (vVar.g()) {
                                        vVar.q(8);
                                    }
                                }
                                if (b10 == 1 && vVar.g()) {
                                    vVar.q(16);
                                }
                                if (vVar.g()) {
                                    if (iH5 > 2) {
                                        vVar.q(2);
                                    }
                                    if ((iH5 & 1) == 0 || iH5 <= 2) {
                                        i18 = 6;
                                    } else {
                                        i18 = 6;
                                        vVar.q(6);
                                    }
                                    if ((iH5 & 4) != 0) {
                                        vVar.q(i18);
                                    }
                                    if (zG && vVar.g()) {
                                        vVar.q(5);
                                    }
                                    if (b10 != 0) {
                                        i15 = i13;
                                    } else {
                                        if (vVar.g()) {
                                            i19 = 6;
                                            vVar.q(6);
                                        } else {
                                            i19 = 6;
                                        }
                                        if (iH5 == 0 && vVar.g()) {
                                            vVar.q(i19);
                                        }
                                        if (vVar.g()) {
                                            vVar.q(i19);
                                        }
                                        int i26 = 2;
                                        int iH6 = vVar.h(2);
                                        if (iH6 == 1) {
                                            vVar.q(5);
                                        } else {
                                            if (iH6 == 2) {
                                                vVar.q(12);
                                            } else if (iH6 == 3) {
                                                int iH7 = vVar.h(5);
                                                if (vVar.g()) {
                                                    vVar.q(5);
                                                    if (vVar.g()) {
                                                        i21 = 4;
                                                        vVar.q(4);
                                                    } else {
                                                        i21 = 4;
                                                    }
                                                    if (vVar.g()) {
                                                        vVar.q(i21);
                                                    }
                                                    if (vVar.g()) {
                                                        vVar.q(i21);
                                                    }
                                                    if (vVar.g()) {
                                                        vVar.q(i21);
                                                    }
                                                    if (vVar.g()) {
                                                        vVar.q(i21);
                                                    }
                                                    if (vVar.g()) {
                                                        vVar.q(i21);
                                                    }
                                                    if (vVar.g()) {
                                                        vVar.q(i21);
                                                    }
                                                    if (vVar.g()) {
                                                        if (vVar.g()) {
                                                            vVar.q(i21);
                                                        }
                                                        if (vVar.g()) {
                                                            vVar.q(i21);
                                                        }
                                                    }
                                                }
                                                if (vVar.g()) {
                                                    vVar.q(5);
                                                    if (vVar.g()) {
                                                        vVar.q(7);
                                                        if (vVar.g()) {
                                                            i20 = 8;
                                                            vVar.q(8);
                                                        } else {
                                                            i20 = 8;
                                                        }
                                                    } else {
                                                        i20 = 8;
                                                    }
                                                } else {
                                                    i20 = 8;
                                                }
                                                i26 = 2;
                                                vVar.q((iH7 + 2) * i20);
                                                vVar.c();
                                            }
                                            i26 = 2;
                                        }
                                        if (iH5 < i26) {
                                            if (vVar.g()) {
                                                vVar.q(14);
                                            }
                                            if (iH5 == 0 && vVar.g()) {
                                                vVar.q(14);
                                            }
                                        }
                                        if (vVar.g()) {
                                            i15 = i13;
                                            if (i15 == 0) {
                                                vVar.q(5);
                                            } else {
                                                for (int i27 = 0; i27 < i14; i27++) {
                                                    if (vVar.g()) {
                                                        vVar.q(5);
                                                    }
                                                }
                                            }
                                        } else {
                                            i15 = i13;
                                        }
                                    }
                                } else {
                                    i15 = i13;
                                }
                                if (vVar.g()) {
                                    vVar.q(5);
                                    if (iH5 == 2) {
                                        vVar.q(4);
                                    }
                                    if (iH5 >= 6) {
                                        vVar.q(2);
                                    }
                                    if (vVar.g()) {
                                        vVar.q(8);
                                    }
                                    if (iH5 == 0 && vVar.g()) {
                                        vVar.q(8);
                                    }
                                    i16 = 3;
                                    if (iH3 < 3) {
                                        vVar.p();
                                    }
                                } else {
                                    i16 = 3;
                                }
                                if (b10 == 0 && i15 != i16) {
                                    vVar.p();
                                }
                                if (b10 == 2 && (i15 == i16 || vVar.g())) {
                                    i17 = 6;
                                    vVar.q(6);
                                } else {
                                    i17 = 6;
                                }
                                str = (vVar.g() && vVar.h(i17) == 1 && vVar.h(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
                            } else {
                                vVar.q(32);
                                int iH8 = vVar.h(2);
                                String str2 = iH8 == 3 ? null : "audio/ac3";
                                int iB = AbstractC0236a.b(iH8, vVar.h(6));
                                vVar.q(8);
                                int iH9 = vVar.h(3);
                                if ((iH9 & 1) == 0 || iH9 == 1) {
                                    i3 = 2;
                                } else {
                                    i3 = 2;
                                    vVar.q(2);
                                }
                                if ((iH9 & 4) != 0) {
                                    vVar.q(i3);
                                }
                                if (iH9 == i3) {
                                    vVar.q(i3);
                                }
                                int i28 = iH8 < 3 ? iArr2[iH8] : -1;
                                i10 = iArr[iH9] + (vVar.g() ? 1 : 0);
                                i11 = 1536;
                                str = str2;
                                iH = iB;
                                i12 = i28;
                            }
                            C1155y c1155y = this.k;
                            if (c1155y == null || i10 != c1155y.f20980y || i12 != c1155y.f20981z || !G.a(str, c1155y.f20969l)) {
                                C1154x c1154x = new C1154x();
                                c1154x.f20934a = this.f7139e;
                                c1154x.k = str;
                                c1154x.x = i10;
                                c1154x.f20953y = i12;
                                c1154x.c = this.f7138d;
                                C1155y c1155y2 = new C1155y(c1154x);
                                this.k = c1155y2;
                                this.f7140f.a(c1155y2);
                            }
                            this.f7144l = iH;
                            this.j = (((long) i11) * 1000000) / ((long) this.k.f20981z);
                            wVar2.A(0);
                            this.f7140f.c(128, wVar2);
                            this.f7141g = 2;
                        }
                    } else if (i22 == 2) {
                        int iMin2 = Math.min(wVar.b(), this.f7144l - this.f7142h);
                        this.f7140f.c(iMin2, wVar);
                        int i29 = this.f7142h + iMin2;
                        this.f7142h = i29;
                        int i30 = this.f7144l;
                        if (i29 == i30) {
                            this.f7140f.d(this.f7145m, 1, i30, 0, null);
                            this.f7145m += this.j;
                            this.f7141g = 0;
                        }
                    }
                }
                break;
            default:
                AbstractC0166a.j(this.f7140f);
                while (wVar.b() > 0) {
                    int i31 = this.f7141g;
                    w wVar3 = this.c;
                    if (i31 == 0) {
                        while (wVar.b() > 0) {
                            if (this.f7143i) {
                                int iQ2 = wVar.q();
                                this.f7143i = iQ2 == 172;
                                if (iQ2 == 64 || iQ2 == 65) {
                                    Object[] objArr2 = iQ2 == 65;
                                    this.f7141g = 1;
                                    byte[] bArr3 = wVar3.f646b;
                                    bArr3[0] = -84;
                                    bArr3[1] = (byte) (objArr2 == true ? 65 : 64);
                                    this.f7142h = 2;
                                }
                            } else {
                                this.f7143i = wVar.q() == 172;
                            }
                            break;
                        }
                    } else if (i31 == 1) {
                        byte[] bArr4 = wVar3.f646b;
                        int iMin3 = Math.min(wVar.b(), 16 - this.f7142h);
                        wVar.e(this.f7142h, iMin3, bArr4);
                        int i32 = this.f7142h + iMin3;
                        this.f7142h = i32;
                        if (i32 == 16) {
                            v vVar2 = this.f7137b;
                            vVar2.n(0);
                            g gVarF = AbstractC0236a.f(vVar2);
                            int i33 = gVarF.f842a;
                            C1155y c1155y3 = this.k;
                            if (c1155y3 == null || 2 != c1155y3.f20980y || i33 != c1155y3.f20981z || !"audio/ac4".equals(c1155y3.f20969l)) {
                                C1154x c1154x2 = new C1154x();
                                c1154x2.f20934a = this.f7139e;
                                c1154x2.k = "audio/ac4";
                                c1154x2.x = 2;
                                c1154x2.f20953y = i33;
                                c1154x2.c = this.f7138d;
                                C1155y c1155y4 = new C1155y(c1154x2);
                                this.k = c1155y4;
                                this.f7140f.a(c1155y4);
                            }
                            this.f7144l = gVarF.f843b;
                            this.j = (((long) gVarF.c) * 1000000) / ((long) this.k.f20981z);
                            wVar3.A(0);
                            this.f7140f.c(16, wVar3);
                            this.f7141g = 2;
                        }
                    } else if (i31 == 2) {
                        int iMin4 = Math.min(wVar.b(), this.f7144l - this.f7142h);
                        this.f7140f.c(iMin4, wVar);
                        int i34 = this.f7142h + iMin4;
                        this.f7142h = i34;
                        int i35 = this.f7144l;
                        if (i34 == i35) {
                            this.f7140f.d(this.f7145m, 1, i35, 0, null);
                            this.f7145m += this.j;
                            this.f7141g = 0;
                        }
                    }
                }
                break;
        }
    }

    @Override // p003a4.g
    public final void c(l lVar, D d10) {
        switch (this.f7136a) {
            case 0:
                d10.b();
                d10.c();
                this.f7139e = (String) d10.f7133e;
                d10.c();
                this.f7140f = lVar.n(d10.c, 1);
                break;
            default:
                d10.b();
                d10.c();
                this.f7139e = (String) d10.f7133e;
                d10.c();
                this.f7140f = lVar.n(d10.c, 1);
                break;
        }
    }

    @Override // p003a4.g
    public final void d() {
        int i3 = this.f7136a;
    }

    @Override // p003a4.g
    public final void e(int i3, long j) {
        switch (this.f7136a) {
            case 0:
                this.f7145m = j;
                break;
            default:
                this.f7145m = j;
                break;
        }
    }

    private final void f() {
    }

    private final void g() {
    }
}
