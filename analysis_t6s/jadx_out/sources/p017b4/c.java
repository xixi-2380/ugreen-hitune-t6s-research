package p017b4;

import C4.G;
import R3.k;
import R3.l;
import R3.v;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.google.android.exoplayer2.ParserException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f13852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f13853b;
    public final e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1155y f13854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13855e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f13856f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13857g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f13858h;

    public c(l lVar, v vVar, e eVar, String str, int i3) throws ParserException {
        this.f13852a = lVar;
        this.f13853b = vVar;
        this.c = eVar;
        int i10 = eVar.c;
        int i11 = eVar.f13865d;
        int i12 = (eVar.f13867f * i10) / 8;
        int i13 = eVar.f13866e;
        if (i13 != i12) {
            StringBuilder sb2 = new StringBuilder(50);
            sb2.append("Expected block size: ");
            sb2.append(i12);
            sb2.append("; got: ");
            sb2.append(i13);
            throw ParserException.createForMalformedContainer(sb2.toString(), null);
        }
        int i14 = i11 * i12;
        int i15 = i14 * 8;
        int iMax = Math.max(i12, i14 / 10);
        this.f13855e = iMax;
        C1154x c1154x = new C1154x();
        c1154x.k = str;
        c1154x.f20938f = i15;
        c1154x.f20939g = i15;
        c1154x.f20942l = iMax;
        c1154x.x = i10;
        c1154x.f20953y = i11;
        c1154x.f20954z = i3;
        this.f13854d = new C1155y(c1154x);
    }

    @Override // p017b4.b
    public final void a(int i3, long j) {
        this.f13852a.l(new f(this.c, 1, i3, j));
        this.f13853b.a(this.f13854d);
    }

    @Override // p017b4.b
    public final boolean b(k kVar, long j) {
        int i3;
        int i10;
        long j2 = j;
        while (j2 > 0 && (i3 = this.f13857g) < (i10 = this.f13855e)) {
            int iB = this.f13853b.b(kVar, (int) Math.min(i10 - i3, j2), true);
            if (iB == -1) {
                j2 = 0;
            } else {
                this.f13857g += iB;
                j2 -= (long) iB;
            }
        }
        e eVar = this.c;
        int i11 = eVar.f13866e;
        int i12 = this.f13857g / i11;
        if (i12 > 0) {
            long jU = this.f13856f + G.u(this.f13858h, 1000000L, eVar.f13865d);
            int i13 = i12 * i11;
            int i14 = this.f13857g - i13;
            this.f13853b.d(jU, 1, i13, i14, null);
            this.f13858h += (long) i12;
            this.f13857g = i14;
        }
        return j2 <= 0;
    }

    @Override // p017b4.b
    public final void c(long j) {
        this.f13856f = j;
        this.f13857g = 0;
        this.f13858h = 0L;
    }
}
