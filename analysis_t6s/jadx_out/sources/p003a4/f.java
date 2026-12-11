package p003a4;

import C4.AbstractC0166a;
import C4.w;
import R3.l;
import R3.v;
import android.util.Log;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7176b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f7179f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f7180g;

    public f(List list) {
        this.f7175a = 0;
        this.f7179f = list;
        this.f7180g = new v[list.size()];
    }

    @Override // p003a4.g
    public final void a() {
        switch (this.f7175a) {
            case 0:
                this.f7176b = false;
                break;
            default:
                this.f7176b = false;
                break;
        }
    }

    @Override // p003a4.g
    public final void b(w wVar) {
        boolean z10;
        boolean z11;
        switch (this.f7175a) {
            case 0:
                if (this.f7176b) {
                    if (this.f7177d == 2) {
                        if (wVar.b() == 0) {
                            z11 = false;
                        } else {
                            if (wVar.q() != 32) {
                                this.f7176b = false;
                            }
                            this.f7177d--;
                            z11 = this.f7176b;
                        }
                        if (!z11) {
                        }
                    }
                    if (this.f7177d == 1) {
                        if (wVar.b() == 0) {
                            z10 = false;
                        } else {
                            if (wVar.q() != 0) {
                                this.f7176b = false;
                            }
                            this.f7177d--;
                            z10 = this.f7176b;
                        }
                        if (!z10) {
                        }
                    }
                    int i3 = wVar.c;
                    int iB = wVar.b();
                    for (v vVar : (v[]) this.f7180g) {
                        wVar.A(i3);
                        vVar.c(iB, wVar);
                    }
                    this.f7178e += iB;
                }
                break;
            default:
                w wVar2 = (w) this.f7179f;
                AbstractC0166a.j((v) this.f7180g);
                if (this.f7176b) {
                    int iB2 = wVar.b();
                    int i10 = this.f7178e;
                    if (i10 < 10) {
                        int iMin = Math.min(iB2, 10 - i10);
                        System.arraycopy(wVar.f646b, wVar.c, wVar2.f646b, this.f7178e, iMin);
                        if (this.f7178e + iMin == 10) {
                            wVar2.A(0);
                            if (73 == wVar2.q() && 68 == wVar2.q() && 51 == wVar2.q()) {
                                wVar2.B(3);
                                this.f7177d = wVar2.p() + 10;
                            } else {
                                Log.w("Id3Reader", "Discarding invalid ID3 tag");
                                this.f7176b = false;
                            }
                        }
                    }
                    int iMin2 = Math.min(iB2, this.f7177d - this.f7178e);
                    ((v) this.f7180g).c(iMin2, wVar);
                    this.f7178e += iMin2;
                    break;
                }
                break;
        }
    }

    @Override // p003a4.g
    public final void c(l lVar, D d10) {
        switch (this.f7175a) {
            case 0:
                v[] vVarArr = (v[]) this.f7180g;
                for (int i3 = 0; i3 < vVarArr.length; i3++) {
                    C c = (C) ((List) this.f7179f).get(i3);
                    d10.b();
                    d10.c();
                    v vVarN = lVar.n(d10.c, 3);
                    C1154x c1154x = new C1154x();
                    d10.c();
                    c1154x.f20934a = (String) d10.f7133e;
                    c1154x.k = "application/dvbsubs";
                    c1154x.f20943m = Collections.singletonList(c.f7129b);
                    c1154x.c = c.f7128a;
                    vVarN.a(new C1155y(c1154x));
                    vVarArr[i3] = vVarN;
                }
                break;
            default:
                d10.b();
                d10.c();
                v vVarN2 = lVar.n(d10.c, 5);
                this.f7180g = vVarN2;
                C1154x c1154x2 = new C1154x();
                d10.c();
                c1154x2.f20934a = (String) d10.f7133e;
                c1154x2.k = "application/id3";
                vVarN2.a(new C1155y(c1154x2));
                break;
        }
    }

    @Override // p003a4.g
    public final void d() {
        int i3;
        switch (this.f7175a) {
            case 0:
                if (this.f7176b) {
                    for (v vVar : (v[]) this.f7180g) {
                        vVar.d(this.c, 1, this.f7178e, 0, null);
                    }
                    this.f7176b = false;
                }
                break;
            default:
                AbstractC0166a.j((v) this.f7180g);
                if (this.f7176b && (i3 = this.f7177d) != 0 && this.f7178e == i3) {
                    ((v) this.f7180g).d(this.c, 1, i3, 0, null);
                    this.f7176b = false;
                    break;
                }
                break;
        }
    }

    @Override // p003a4.g
    public final void e(int i3, long j) {
        switch (this.f7175a) {
            case 0:
                if ((i3 & 4) != 0) {
                    this.f7176b = true;
                    this.c = j;
                    this.f7178e = 0;
                    this.f7177d = 2;
                    break;
                }
                break;
            default:
                if ((i3 & 4) != 0) {
                    this.f7176b = true;
                    this.c = j;
                    this.f7177d = 0;
                    this.f7178e = 0;
                    break;
                }
                break;
        }
    }

    public f() {
        this.f7175a = 1;
        this.f7179f = new w(10);
    }
}
