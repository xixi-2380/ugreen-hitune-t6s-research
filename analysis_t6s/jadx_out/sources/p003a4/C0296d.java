package p003a4;

import C4.AbstractC0166a;
import C4.v;
import C4.w;
import R3.g;
import R3.j;
import R3.k;
import R3.l;
import R3.m;
import R3.n;
import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: renamed from: a4.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0296d implements j {
    public final w c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v f7150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l f7151e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f7152f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7154h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7155i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0297e f7148a = new C0297e(true, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f7149b = new w(2048);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f7153g = -1;

    public C0296d() {
        w wVar = new w(10);
        this.c = wVar;
        byte[] bArr = wVar.f646b;
        this.f7150d = new v(bArr, bArr.length);
    }

    @Override // R3.j
    public final void a(l lVar) {
        this.f7151e = lVar;
        this.f7148a.c(lVar, new D(0, 1));
        lVar.k();
    }

    @Override // R3.j
    public final void b(long j, long j2) {
        this.f7154h = false;
        C0297e c0297e = this.f7148a;
        c0297e.f7165l = false;
        c0297e.f7163h = 0;
        c0297e.f7164i = 0;
        c0297e.j = 256;
        this.f7152f = j2;
    }

    @Override // R3.j
    public final boolean g(k kVar) throws EOFException, InterruptedIOException {
        w wVar;
        g gVar = (g) kVar;
        int i3 = 0;
        while (true) {
            wVar = this.c;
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
        if (this.f7153g == -1) {
            this.f7153g = i3;
        }
        int i10 = 0;
        int i11 = 0;
        int i12 = i3;
        while (true) {
            gVar.d(wVar.f646b, 0, 2, false);
            wVar.A(0);
            if ((wVar.v() & 65526) == 65520) {
                i10++;
                if (i10 >= 4 && i11 > 188) {
                    return true;
                }
                gVar.d(wVar.f646b, 0, 4, false);
                v vVar = this.f7150d;
                vVar.n(14);
                int iH = vVar.h(13);
                if (iH <= 6) {
                    return false;
                }
                gVar.k(iH - 6, false);
                i11 += iH;
            } else {
                gVar.f4463f = 0;
                i12++;
                if (i12 - i3 >= 8192) {
                    return false;
                }
                gVar.k(i12, false);
                i10 = 0;
                i11 = 0;
            }
        }
    }

    @Override // R3.j
    public final int h(k kVar, m mVar) throws ParserException, EOFException, InterruptedIOException {
        AbstractC0166a.j(this.f7151e);
        kVar.getClass();
        w wVar = this.f7149b;
        int i3 = ((g) kVar).read(wVar.f646b, 0, 2048);
        boolean z10 = i3 == -1;
        if (!this.f7155i) {
            this.f7151e.l(new n(-9223372036854775807L));
            this.f7155i = true;
        }
        if (z10) {
            return -1;
        }
        wVar.A(0);
        wVar.z(i3);
        boolean z11 = this.f7154h;
        C0297e c0297e = this.f7148a;
        if (!z11) {
            c0297e.f7172s = this.f7152f;
            this.f7154h = true;
        }
        c0297e.b(wVar);
        return 0;
    }

    @Override // R3.j
    public final void release() {
    }
}
