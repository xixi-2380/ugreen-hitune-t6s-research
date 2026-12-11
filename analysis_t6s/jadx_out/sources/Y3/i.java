package Y3;

import C4.G;
import C4.w;
import R3.v;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f6079a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public t f6081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g f6082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6085h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6086i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f6087l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f6080b = new s();
    public final w c = new w(0, (byte) 0);
    public final w j = new w(1);
    public final w k = new w(0, (byte) 0);

    public i(v vVar, t tVar, g gVar) {
        this.f6079a = vVar;
        this.f6081d = tVar;
        this.f6082e = gVar;
        this.f6081d = tVar;
        this.f6082e = gVar;
        vVar.a(tVar.f6173a.f6150f);
        d();
    }

    public final r a() {
        if (!this.f6087l) {
            return null;
        }
        s sVar = this.f6080b;
        g gVar = sVar.f6158a;
        int i3 = G.f575a;
        int i10 = gVar.f6074a;
        r rVar = sVar.f6168n;
        if (rVar == null) {
            rVar = this.f6081d.f6173a.k[i10];
        }
        if (rVar == null || !rVar.f6154a) {
            return null;
        }
        return rVar;
    }

    public final boolean b() {
        this.f6083f++;
        if (!this.f6087l) {
            return false;
        }
        int i3 = this.f6084g + 1;
        this.f6084g = i3;
        int[] iArr = this.f6080b.f6163g;
        int i10 = this.f6085h;
        if (i3 != iArr[i10]) {
            return true;
        }
        this.f6085h = i10 + 1;
        this.f6084g = 0;
        return false;
    }

    public final int c(int i3, int i10) {
        w wVar;
        r rVarA = a();
        if (rVarA == null) {
            return 0;
        }
        int length = rVarA.f6156d;
        s sVar = this.f6080b;
        if (length != 0) {
            wVar = sVar.f6169o;
        } else {
            byte[] bArr = rVarA.f6157e;
            int i11 = G.f575a;
            int length2 = bArr.length;
            w wVar2 = this.k;
            wVar2.y(length2, bArr);
            length = bArr.length;
            wVar = wVar2;
        }
        boolean z10 = sVar.f6166l && sVar.f6167m[this.f6083f];
        boolean z11 = z10 || i10 != 0;
        w wVar3 = this.j;
        wVar3.f646b[0] = (byte) ((z11 ? 128 : 0) | length);
        wVar3.A(0);
        v vVar = this.f6079a;
        vVar.c(1, wVar3);
        vVar.c(length, wVar);
        if (!z11) {
            return length + 1;
        }
        w wVar4 = this.c;
        if (!z10) {
            wVar4.x(8);
            byte[] bArr2 = wVar4.f646b;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = (byte) 0;
            bArr2[3] = (byte) (i10 & 255);
            bArr2[4] = (byte) ((i3 >> 24) & 255);
            bArr2[5] = (byte) ((i3 >> 16) & 255);
            bArr2[6] = (byte) ((i3 >> 8) & 255);
            bArr2[7] = (byte) (i3 & 255);
            vVar.c(8, wVar4);
            return length + 9;
        }
        w wVar5 = sVar.f6169o;
        int iV = wVar5.v();
        wVar5.B(-2);
        int i12 = (iV * 6) + 2;
        if (i10 != 0) {
            wVar4.x(i12);
            byte[] bArr3 = wVar4.f646b;
            wVar5.e(0, i12, bArr3);
            int i13 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i10;
            bArr3[2] = (byte) ((i13 >> 8) & 255);
            bArr3[3] = (byte) (i13 & 255);
        } else {
            wVar4 = wVar5;
        }
        vVar.c(i12, wVar4);
        return length + 1 + i12;
    }

    public final void d() {
        s sVar = this.f6080b;
        sVar.f6160d = 0;
        sVar.f6171q = 0L;
        sVar.f6172r = false;
        sVar.f6166l = false;
        sVar.f6170p = false;
        sVar.f6168n = null;
        this.f6083f = 0;
        this.f6085h = 0;
        this.f6084g = 0;
        this.f6086i = 0;
        this.f6087l = false;
    }
}
