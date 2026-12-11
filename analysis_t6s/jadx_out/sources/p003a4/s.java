package p003a4;

import C4.AbstractC0166a;
import C4.w;
import N3.z;
import R3.l;
import R3.v;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class s implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f7299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f7300b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public v f7301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f7302e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7303f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7304g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7305h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7306i;
    public long j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f7307l;

    public s(String str) {
        w wVar = new w(4);
        this.f7299a = wVar;
        wVar.f646b[0] = -1;
        this.f7300b = new z();
        this.c = str;
    }

    @Override // p003a4.g
    public final void a() {
        this.f7303f = 0;
        this.f7304g = 0;
        this.f7306i = false;
    }

    @Override // p003a4.g
    public final void b(w wVar) {
        AbstractC0166a.j(this.f7301d);
        while (wVar.b() > 0) {
            int i3 = this.f7303f;
            w wVar2 = this.f7299a;
            if (i3 == 0) {
                byte[] bArr = wVar.f646b;
                int i10 = wVar.c;
                int i11 = wVar.f647d;
                while (true) {
                    if (i10 >= i11) {
                        wVar.A(i11);
                        break;
                    }
                    byte b10 = bArr[i10];
                    boolean z10 = (b10 & 255) == 255;
                    boolean z11 = this.f7306i && (b10 & 224) == 224;
                    this.f7306i = z10;
                    if (z11) {
                        wVar.A(i10 + 1);
                        this.f7306i = false;
                        wVar2.f646b[1] = bArr[i10];
                        this.f7304g = 2;
                        this.f7303f = 1;
                        break;
                    }
                    i10++;
                }
            } else if (i3 == 1) {
                int iMin = Math.min(wVar.b(), 4 - this.f7304g);
                wVar.e(this.f7304g, iMin, wVar2.f646b);
                int i12 = this.f7304g + iMin;
                this.f7304g = i12;
                if (i12 >= 4) {
                    wVar2.A(0);
                    int iF = wVar2.f();
                    z zVar = this.f7300b;
                    if (zVar.d(iF)) {
                        this.k = zVar.f3717b;
                        if (!this.f7305h) {
                            long j = ((long) zVar.f3720f) * 1000000;
                            int i13 = zVar.c;
                            this.j = j / ((long) i13);
                            C1154x c1154x = new C1154x();
                            c1154x.f20934a = this.f7302e;
                            c1154x.k = (String) zVar.f3721g;
                            c1154x.f20942l = 4096;
                            c1154x.x = zVar.f3718d;
                            c1154x.f20953y = i13;
                            c1154x.c = this.c;
                            this.f7301d.a(new C1155y(c1154x));
                            this.f7305h = true;
                        }
                        wVar2.A(0);
                        this.f7301d.c(4, wVar2);
                        this.f7303f = 2;
                    } else {
                        this.f7304g = 0;
                        this.f7303f = 1;
                    }
                }
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException();
                }
                int iMin2 = Math.min(wVar.b(), this.k - this.f7304g);
                this.f7301d.c(iMin2, wVar);
                int i14 = this.f7304g + iMin2;
                this.f7304g = i14;
                int i15 = this.k;
                if (i14 >= i15) {
                    this.f7301d.d(this.f7307l, 1, i15, 0, null);
                    this.f7307l += this.j;
                    this.f7304g = 0;
                    this.f7303f = 0;
                }
            }
        }
    }

    @Override // p003a4.g
    public final void c(l lVar, D d10) {
        d10.b();
        d10.c();
        this.f7302e = (String) d10.f7133e;
        d10.c();
        this.f7301d = lVar.n(d10.c, 1);
    }

    @Override // p003a4.g
    public final void e(int i3, long j) {
        this.f7307l = j;
    }

    @Override // p003a4.g
    public final void d() {
    }
}
