package p003a4;

import C4.w;
import N3.AbstractC0236a;
import R3.g;
import R3.j;
import R3.k;
import R3.l;
import R3.m;
import R3.n;
import com.realsil.sdk.bbpro.params.Mmi;
import java.io.EOFException;
import java.io.InterruptedIOException;
import okio.Utf8;

/* JADX INFO: renamed from: a4.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0293a implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0294b f7134a = new C0294b(null, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f7135b = new w(2786);
    public boolean c;

    @Override // R3.j
    public final void a(l lVar) {
        this.f7134a.c(lVar, new D(0, 1));
        lVar.k();
        lVar.l(new n(-9223372036854775807L));
    }

    @Override // R3.j
    public final void b(long j, long j2) {
        this.c = false;
        this.f7134a.a();
    }

    @Override // R3.j
    public final boolean g(k kVar) throws EOFException, InterruptedIOException {
        g gVar;
        int iB;
        w wVar = new w(10);
        int i3 = 0;
        while (true) {
            gVar = (g) kVar;
            gVar.d(wVar.f646b, 0, 10, false);
            wVar.A(0);
            if (wVar.s() != 4801587) {
                break;
            }
            wVar.B(3);
            int iP = wVar.p();
            i3 += iP + 10;
            gVar.k(iP, false);
        }
        gVar.f4463f = 0;
        gVar.k(i3, false);
        int i10 = 0;
        int i11 = i3;
        while (true) {
            gVar.d(wVar.f646b, 0, 6, false);
            wVar.A(0);
            if (wVar.v() != 2935) {
                gVar.f4463f = 0;
                i11++;
                if (i11 - i3 >= 8192) {
                    break;
                }
                gVar.k(i11, false);
                i10 = 0;
            } else {
                i10++;
                if (i10 >= 4) {
                    return true;
                }
                byte[] bArr = wVar.f646b;
                if (bArr.length < 6) {
                    iB = -1;
                } else if (((bArr[5] & Mmi.AU_MMI_AV_PAUSE) >> 3) > 10) {
                    iB = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) * 2;
                } else {
                    byte b10 = bArr[4];
                    iB = AbstractC0236a.b((b10 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) >> 6, b10 & Utf8.REPLACEMENT_BYTE);
                }
                if (iB == -1) {
                    break;
                }
                gVar.k(iB - 6, false);
            }
        }
        return false;
    }

    @Override // R3.j
    public final int h(k kVar, m mVar) throws EOFException, InterruptedIOException {
        w wVar = this.f7135b;
        int i3 = ((g) kVar).read(wVar.f646b, 0, 2786);
        if (i3 == -1) {
            return -1;
        }
        wVar.A(0);
        wVar.z(i3);
        boolean z10 = this.c;
        C0294b c0294b = this.f7134a;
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
