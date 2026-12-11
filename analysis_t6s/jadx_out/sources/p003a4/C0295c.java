package p003a4;

import C4.w;
import R3.g;
import R3.j;
import R3.k;
import R3.l;
import R3.m;
import R3.n;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: renamed from: a4.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0295c implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0294b f7146a = new C0294b(null, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f7147b = new w(16384);
    public boolean c;

    @Override // R3.j
    public final void a(l lVar) {
        this.f7146a.c(lVar, new D(0, 1));
        lVar.k();
        lVar.l(new n(-9223372036854775807L));
    }

    @Override // R3.j
    public final void b(long j, long j2) {
        this.c = false;
        this.f7146a.a();
    }

    @Override // R3.j
    public final boolean g(k kVar) throws EOFException, InterruptedIOException {
        g gVar;
        int i3;
        w wVar = new w(10);
        int i10 = 0;
        while (true) {
            gVar = (g) kVar;
            gVar.d(wVar.f646b, 0, 10, false);
            wVar.A(0);
            if (wVar.s() != 4801587) {
                break;
            }
            wVar.B(3);
            int iP = wVar.p();
            i10 += iP + 10;
            gVar.k(iP, false);
        }
        gVar.f4463f = 0;
        gVar.k(i10, false);
        int i11 = 0;
        int i12 = i10;
        while (true) {
            int i13 = 7;
            gVar.d(wVar.f646b, 0, 7, false);
            wVar.A(0);
            int iV = wVar.v();
            if (iV == 44096 || iV == 44097) {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                byte[] bArr = wVar.f646b;
                if (bArr.length < 7) {
                    i3 = -1;
                } else {
                    int i14 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
                    if (i14 == 65535) {
                        i14 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
                    } else {
                        i13 = 4;
                    }
                    if (iV == 44097) {
                        i13 += 2;
                    }
                    i3 = i14 + i13;
                }
                if (i3 == -1) {
                    break;
                }
                gVar.k(i3 - 7, false);
            } else {
                gVar.f4463f = 0;
                i12++;
                if (i12 - i10 >= 8192) {
                    break;
                }
                gVar.k(i12, false);
                i11 = 0;
            }
        }
        return false;
    }

    @Override // R3.j
    public final int h(k kVar, m mVar) throws EOFException, InterruptedIOException {
        w wVar = this.f7147b;
        int i3 = ((g) kVar).read(wVar.f646b, 0, 16384);
        if (i3 == -1) {
            return -1;
        }
        wVar.A(0);
        wVar.z(i3);
        boolean z10 = this.c;
        C0294b c0294b = this.f7146a;
        if (!z10) {
            c0294b.f7145m = 0L;
            this.c = true;
        }
        c0294b.b(wVar);
        return 0;
    }

    @Override // R3.j
    public final void release() {
    }
}
