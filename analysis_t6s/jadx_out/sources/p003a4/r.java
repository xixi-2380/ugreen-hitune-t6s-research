package p003a4;

import C4.AbstractC0166a;
import C4.v;
import C4.w;
import N3.AbstractC0236a;
import R3.l;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.google.android.exoplayer2.ParserException;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class r implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f7282b;
    public final v c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public R3.v f7283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f7284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C1155y f7285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7286g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7287h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7288i;
    public int j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7289l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7290m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7291n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7292o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f7293p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f7294q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f7295r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f7296s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f7297t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f7298u;

    public r(String str) {
        this.f7281a = str;
        w wVar = new w(1024);
        this.f7282b = wVar;
        byte[] bArr = wVar.f646b;
        this.c = new v(bArr, bArr.length);
    }

    @Override // p003a4.g
    public final void a() {
        this.f7286g = 0;
        this.f7289l = false;
    }

    @Override // p003a4.g
    public final void b(w wVar) throws ParserException {
        int iH;
        boolean zG;
        AbstractC0166a.j(this.f7283d);
        while (wVar.b() > 0) {
            int i3 = this.f7286g;
            if (i3 != 0) {
                if (i3 != 1) {
                    w wVar2 = this.f7282b;
                    v vVar = this.c;
                    if (i3 == 2) {
                        int iQ = ((this.j & (-225)) << 8) | wVar.q();
                        this.f7288i = iQ;
                        if (iQ > wVar2.f646b.length) {
                            wVar2.x(iQ);
                            byte[] bArr = wVar2.f646b;
                            vVar.m(bArr.length, bArr);
                        }
                        this.f7287h = 0;
                        this.f7286g = 3;
                    } else {
                        if (i3 != 3) {
                            throw new IllegalStateException();
                        }
                        int iMin = Math.min(wVar.b(), this.f7288i - this.f7287h);
                        wVar.e(this.f7287h, iMin, vVar.f642b);
                        int i10 = this.f7287h + iMin;
                        this.f7287h = i10;
                        if (i10 == this.f7288i) {
                            vVar.n(0);
                            if (vVar.g()) {
                                if (this.f7289l) {
                                }
                                this.f7286g = 0;
                            } else {
                                this.f7289l = true;
                                int iH2 = vVar.h(1);
                                int iH3 = iH2 == 1 ? vVar.h(1) : 0;
                                this.f7290m = iH3;
                                if (iH3 != 0) {
                                    throw ParserException.createForMalformedContainer(null, null);
                                }
                                if (iH2 == 1) {
                                    vVar.h((vVar.h(2) + 1) * 8);
                                }
                                if (!vVar.g()) {
                                    throw ParserException.createForMalformedContainer(null, null);
                                }
                                this.f7291n = vVar.h(6);
                                int iH4 = vVar.h(4);
                                int iH5 = vVar.h(3);
                                if (iH4 != 0 || iH5 != 0) {
                                    throw ParserException.createForMalformedContainer(null, null);
                                }
                                if (iH2 == 0) {
                                    int i11 = (vVar.c * 8) + vVar.f643d;
                                    int iB = vVar.b();
                                    B4.r rVarG = AbstractC0236a.g(vVar, true);
                                    this.f7298u = (String) rVarG.c;
                                    this.f7295r = rVarG.f286a;
                                    this.f7297t = rVarG.f287b;
                                    int iB2 = iB - vVar.b();
                                    vVar.n(i11);
                                    byte[] bArr2 = new byte[(iB2 + 7) / 8];
                                    vVar.i(iB2, bArr2);
                                    C1154x c1154x = new C1154x();
                                    c1154x.f20934a = this.f7284e;
                                    c1154x.k = "audio/mp4a-latm";
                                    c1154x.f20940h = this.f7298u;
                                    c1154x.x = this.f7297t;
                                    c1154x.f20953y = this.f7295r;
                                    c1154x.f20943m = Collections.singletonList(bArr2);
                                    c1154x.c = this.f7281a;
                                    C1155y c1155y = new C1155y(c1154x);
                                    if (!c1155y.equals(this.f7285f)) {
                                        this.f7285f = c1155y;
                                        this.f7296s = 1024000000 / ((long) c1155y.f20981z);
                                        this.f7283d.a(c1155y);
                                    }
                                } else {
                                    int iH6 = vVar.h((vVar.h(2) + 1) * 8);
                                    int iB3 = vVar.b();
                                    B4.r rVarG2 = AbstractC0236a.g(vVar, true);
                                    this.f7298u = (String) rVarG2.c;
                                    this.f7295r = rVarG2.f286a;
                                    this.f7297t = rVarG2.f287b;
                                    vVar.q(iH6 - (iB3 - vVar.b()));
                                }
                                int iH7 = vVar.h(3);
                                this.f7292o = iH7;
                                if (iH7 == 0) {
                                    vVar.q(8);
                                } else if (iH7 == 1) {
                                    vVar.q(9);
                                } else if (iH7 == 3 || iH7 == 4 || iH7 == 5) {
                                    vVar.q(6);
                                } else {
                                    if (iH7 != 6 && iH7 != 7) {
                                        throw new IllegalStateException();
                                    }
                                    vVar.q(1);
                                }
                                boolean zG2 = vVar.g();
                                this.f7293p = zG2;
                                this.f7294q = 0L;
                                if (zG2) {
                                    if (iH2 == 1) {
                                        this.f7294q = vVar.h((vVar.h(2) + 1) * 8);
                                    } else {
                                        do {
                                            zG = vVar.g();
                                            this.f7294q = (this.f7294q << 8) + ((long) vVar.h(8));
                                        } while (zG);
                                    }
                                }
                                if (vVar.g()) {
                                    vVar.q(8);
                                }
                            }
                            if (this.f7290m != 0) {
                                throw ParserException.createForMalformedContainer(null, null);
                            }
                            if (this.f7291n != 0) {
                                throw ParserException.createForMalformedContainer(null, null);
                            }
                            if (this.f7292o != 0) {
                                throw ParserException.createForMalformedContainer(null, null);
                            }
                            int i12 = 0;
                            do {
                                iH = vVar.h(8);
                                i12 += iH;
                            } while (iH == 255);
                            int i13 = (vVar.c * 8) + vVar.f643d;
                            if ((i13 & 7) == 0) {
                                wVar2.A(i13 >> 3);
                            } else {
                                vVar.i(i12 * 8, wVar2.f646b);
                                wVar2.A(0);
                            }
                            this.f7283d.c(i12, wVar2);
                            this.f7283d.d(this.k, 1, i12, 0, null);
                            this.k += this.f7296s;
                            if (this.f7293p) {
                                vVar.q((int) this.f7294q);
                            }
                            this.f7286g = 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    int iQ2 = wVar.q();
                    if ((iQ2 & 224) == 224) {
                        this.j = iQ2;
                        this.f7286g = 2;
                    } else if (iQ2 != 86) {
                        this.f7286g = 0;
                    }
                }
            } else if (wVar.q() == 86) {
                this.f7286g = 1;
            }
        }
    }

    @Override // p003a4.g
    public final void c(l lVar, D d10) {
        d10.b();
        d10.c();
        this.f7283d = lVar.n(d10.c, 1);
        d10.c();
        this.f7284e = (String) d10.f7133e;
    }

    @Override // p003a4.g
    public final void e(int i3, long j) {
        this.k = j;
    }

    @Override // p003a4.g
    public final void d() {
    }
}
