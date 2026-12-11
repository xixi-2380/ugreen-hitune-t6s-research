package p003a4;

import C4.E;
import C4.G;
import C4.w;
import R3.l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class z implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f7343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f7344b = new w(32);
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7346e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7347f;

    public z(y yVar) {
        this.f7343a = yVar;
    }

    @Override // p003a4.E
    public final void a() {
        this.f7347f = true;
    }

    @Override // p003a4.E
    public final void b(int i3, w wVar) {
        boolean z10 = (i3 & 1) != 0;
        int iQ = z10 ? wVar.c + wVar.q() : -1;
        if (this.f7347f) {
            if (!z10) {
                return;
            }
            this.f7347f = false;
            wVar.A(iQ);
            this.f7345d = 0;
        }
        while (wVar.b() > 0) {
            int i10 = this.f7345d;
            w wVar2 = this.f7344b;
            if (i10 < 3) {
                if (i10 == 0) {
                    int iQ2 = wVar.q();
                    wVar.A(wVar.c - 1);
                    if (iQ2 == 255) {
                        this.f7347f = true;
                        return;
                    }
                }
                int iMin = Math.min(wVar.b(), 3 - this.f7345d);
                wVar.e(this.f7345d, iMin, wVar2.f646b);
                int i11 = this.f7345d + iMin;
                this.f7345d = i11;
                if (i11 == 3) {
                    wVar2.A(0);
                    wVar2.z(3);
                    wVar2.B(1);
                    int iQ3 = wVar2.q();
                    int iQ4 = wVar2.q();
                    this.f7346e = (iQ3 & 128) != 0;
                    int i12 = (((iQ3 & 15) << 8) | iQ4) + 3;
                    this.c = i12;
                    byte[] bArr = wVar2.f646b;
                    if (bArr.length < i12) {
                        wVar2.c(Math.min(4098, Math.max(i12, bArr.length * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(wVar.b(), this.c - this.f7345d);
                wVar.e(this.f7345d, iMin2, wVar2.f646b);
                int i13 = this.f7345d + iMin2;
                this.f7345d = i13;
                int i14 = this.c;
                if (i13 != i14) {
                    continue;
                } else {
                    if (this.f7346e) {
                        byte[] bArr2 = wVar2.f646b;
                        int i15 = -1;
                        for (int i16 = 0; i16 < i14; i16++) {
                            i15 = G.j[((i15 >>> 24) ^ (bArr2[i16] & 255)) & 255] ^ (i15 << 8);
                        }
                        int i17 = G.f575a;
                        if (i15 != 0) {
                            this.f7347f = true;
                            return;
                        }
                        wVar2.z(this.c - 4);
                    } else {
                        wVar2.z(i14);
                    }
                    wVar2.A(0);
                    this.f7343a.b(wVar2);
                    this.f7345d = 0;
                }
            }
        }
    }

    @Override // p003a4.E
    public final void c(E e10, l lVar, D d10) {
        this.f7343a.c(e10, lVar, d10);
        this.f7347f = true;
    }
}
