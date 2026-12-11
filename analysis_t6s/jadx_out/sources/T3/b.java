package T3;

import C4.G;
import C4.w;
import R3.g;
import R3.j;
import R3.k;
import R3.l;
import R3.m;
import R3.n;
import R3.o;
import R3.s;
import R3.v;
import com.google.android.exoplayer2.ParserException;
import com.google.common.base.h;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import p044d4.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l f4824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public v f4825f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f4827h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public o f4828i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f4829l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4830m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f4831n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f4821a = new byte[42];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f4822b = new w(new byte[32768], 0);
    public final boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f4823d = new m();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4826g = 0;

    @Override // R3.j
    public final void a(l lVar) {
        this.f4824e = lVar;
        this.f4825f = lVar.n(0, 1);
        lVar.k();
    }

    @Override // R3.j
    public final void b(long j, long j2) {
        if (j == 0) {
            this.f4826g = 0;
        } else {
            a aVar = this.f4829l;
            if (aVar != null) {
                aVar.d(j2);
            }
        }
        this.f4831n = j2 != 0 ? -1L : 0L;
        this.f4830m = 0;
        this.f4822b.x(0);
    }

    @Override // R3.j
    public final boolean g(k kVar) {
        F0.a.S(kVar, false);
        byte[] bArr = new byte[4];
        ((g) kVar).d(bArr, 0, 4, false);
        return ((((long) bArr[3]) & 255) | ((((((long) bArr[0]) & 255) << 24) | ((((long) bArr[1]) & 255) << 16)) | ((((long) bArr[2]) & 255) << 8))) == 1716281667;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [boolean, int] */
    @Override // R3.j
    public final int h(k kVar, m mVar) throws ParserException, EOFException, InterruptedIOException {
        int i3;
        c cVar;
        o oVar;
        c cVar2;
        s nVar;
        long j;
        long j2;
        boolean zI;
        int i10 = this.f4826g;
        boolean z10 = true;
        if (i10 == 0) {
            boolean z11 = !this.c;
            ((g) kVar).f4463f = 0;
            g gVar = (g) kVar;
            long jI = gVar.i();
            c cVarS = F0.a.S(kVar, z11);
            gVar.m((int) (gVar.i() - jI));
            this.f4827h = cVarS;
            this.f4826g = 1;
            return 0;
        }
        byte[] bArr = this.f4821a;
        if (i10 == 1) {
            ((g) kVar).d(bArr, 0, bArr.length, false);
            ((g) kVar).f4463f = 0;
            this.f4826g = 2;
            return 0;
        }
        int i11 = 24;
        int i12 = 3;
        if (i10 == 2) {
            byte[] bArr2 = new byte[4];
            ((g) kVar).g(bArr2, 0, 4, false);
            if ((((((long) bArr2[0]) & 255) << 24) | ((((long) bArr2[1]) & 255) << 16) | ((((long) bArr2[2]) & 255) << 8) | (((long) bArr2[3]) & 255)) != 1716281667) {
                throw ParserException.createForMalformedContainer("Failed to read FLAC stream marker.", null);
            }
            this.f4826g = 3;
            return 0;
        }
        int i13 = 7;
        if (i10 == 3) {
            ?? r3 = 0;
            o oVar2 = this.f4828i;
            boolean z12 = false;
            while (!z12) {
                ((g) kVar).f4463f = r3;
                byte[] bArr3 = new byte[4];
                C4.v vVar = new C4.v(bArr3, 4);
                g gVar2 = (g) kVar;
                gVar2.d(bArr3, r3, 4, r3);
                boolean zG = vVar.g();
                int iH = vVar.h(i13);
                int iH2 = vVar.h(i11) + 4;
                if (iH == 0) {
                    byte[] bArr4 = new byte[38];
                    gVar2.g(bArr4, r3, 38, r3);
                    oVar2 = new o(bArr4, 4);
                    i3 = i11;
                    i12 = i12;
                } else {
                    if (oVar2 == null) {
                        throw new IllegalArgumentException();
                    }
                    c cVarA = oVar2.f4480l;
                    if (iH == i12) {
                        w wVar = new w(iH2);
                        gVar2.g(wVar.f646b, r3, iH2, r3);
                        i3 = i11;
                        oVar = new o(oVar2.f4472a, oVar2.f4473b, oVar2.c, oVar2.f4474d, oVar2.f4475e, oVar2.f4477g, oVar2.f4478h, oVar2.j, F0.a.V(wVar), oVar2.f4480l);
                    } else {
                        i3 = i11;
                        if (iH == 4) {
                            w wVar2 = new w(iH2);
                            gVar2.g(wVar2.f646b, 0, iH2, false);
                            wVar2.B(4);
                            c cVarA2 = o.a(Arrays.asList((String[]) G2.a.N(wVar2, false, false).f2105b), Collections.EMPTY_LIST);
                            if (cVarA == null) {
                                cVar2 = cVarA2;
                            } else {
                                if (cVarA2 != null) {
                                    cVarA = cVarA.a(cVarA2.f30001a);
                                }
                                cVar2 = cVarA;
                            }
                            oVar = new o(oVar2.f4472a, oVar2.f4473b, oVar2.c, oVar2.f4474d, oVar2.f4475e, oVar2.f4477g, oVar2.f4478h, oVar2.j, oVar2.k, cVar2);
                        } else if (iH == 6) {
                            w wVar3 = new w(iH2);
                            gVar2.g(wVar3.f646b, 0, iH2, false);
                            wVar3.B(4);
                            int iF = wVar3.f();
                            String strO = wVar3.o(wVar3.f(), h.f21518a);
                            String strO2 = wVar3.o(wVar3.f(), h.c);
                            int iF2 = wVar3.f();
                            int iF3 = wVar3.f();
                            int iF4 = wVar3.f();
                            int iF5 = wVar3.f();
                            int iF6 = wVar3.f();
                            byte[] bArr5 = new byte[iF6];
                            wVar3.e(0, iF6, bArr5);
                            c cVarA3 = o.a(Collections.EMPTY_LIST, Collections.singletonList(new p084g4.a(iF, strO, strO2, iF2, iF3, iF4, iF5, bArr5)));
                            if (cVarA == null) {
                                cVar = cVarA3;
                            } else {
                                if (cVarA3 != null) {
                                    cVarA = cVarA.a(cVarA3.f30001a);
                                }
                                cVar = cVarA;
                            }
                            oVar = new o(oVar2.f4472a, oVar2.f4473b, oVar2.c, oVar2.f4474d, oVar2.f4475e, oVar2.f4477g, oVar2.f4478h, oVar2.j, oVar2.k, cVar);
                            oVar2 = oVar;
                        } else {
                            i12 = i12;
                            gVar2.m(iH2);
                        }
                    }
                    oVar2 = oVar;
                }
                int i14 = G.f575a;
                this.f4828i = oVar2;
                z12 = zG;
                i12 = i12;
                i11 = i3;
                r3 = 0;
                i13 = 7;
            }
            this.f4828i.getClass();
            this.j = Math.max(this.f4828i.c, 6);
            v vVar2 = this.f4825f;
            int i15 = G.f575a;
            vVar2.a(this.f4828i.d(bArr, this.f4827h));
            this.f4826g = 4;
            return 0;
        }
        long j3 = 0;
        if (i10 == 4) {
            ((g) kVar).f4463f = 0;
            byte[] bArr6 = new byte[2];
            g gVar3 = (g) kVar;
            gVar3.d(bArr6, 0, 2, false);
            int i16 = (bArr6[1] & 255) | ((bArr6[0] & 255) << 8);
            if ((i16 >> 2) != 16382) {
                gVar3.f4463f = 0;
                throw ParserException.createForMalformedContainer("First frame does not start with sync code.", null);
            }
            gVar3.f4463f = 0;
            this.k = i16;
            l lVar = this.f4824e;
            int i17 = G.f575a;
            long j9 = gVar3.f4461d;
            long j10 = gVar3.c;
            this.f4828i.getClass();
            o oVar3 = this.f4828i;
            if (oVar3.k != null) {
                nVar = new n(oVar3, j9);
            } else if (j10 == -1 || oVar3.j <= 0) {
                nVar = new n(oVar3.c());
            } else {
                int i18 = this.k;
                int i19 = oVar3.c;
                D4.k kVar2 = new D4.k(oVar3, 5);
                B5.b bVar = new B5.b();
                bVar.f320b = oVar3;
                bVar.f319a = i18;
                bVar.c = new m();
                long jC = oVar3.c();
                long j11 = oVar3.j;
                int i20 = oVar3.f4474d;
                if (i20 > 0) {
                    j = ((((long) i20) + ((long) i19)) / 2) + 1;
                } else {
                    int i21 = oVar3.f4472a;
                    j = (((((i21 != oVar3.f4473b || i21 <= 0) ? 4096L : i21) * ((long) oVar3.f4477g)) * ((long) oVar3.f4478h)) / 8) + 64;
                }
                a aVar = new a(kVar2, bVar, jC, j11, j9, j10, j, Math.max(6, i19));
                this.f4829l = aVar;
                nVar = aVar.f4818a;
            }
            lVar.l(nVar);
            this.f4826g = 5;
            return 0;
        }
        if (i10 != 5) {
            throw new IllegalStateException();
        }
        this.f4825f.getClass();
        this.f4828i.getClass();
        a aVar2 = this.f4829l;
        if (aVar2 != null && aVar2.c != null) {
            return aVar2.b(kVar, mVar);
        }
        if (this.f4831n == -1) {
            o oVar4 = this.f4828i;
            ((g) kVar).f4463f = 0;
            g gVar4 = (g) kVar;
            gVar4.k(1, false);
            byte[] bArr7 = new byte[1];
            gVar4.d(bArr7, 0, 1, false);
            boolean z13 = (bArr7[0] & 1) == 1;
            gVar4.k(2, false);
            i13 = z13 ? 7 : 6;
            w wVar4 = new w(i13);
            byte[] bArr8 = wVar4.f646b;
            int i22 = 0;
            while (i22 < i13) {
                int iC = gVar4.c(i22, i13 - i22, bArr8);
                if (iC == -1) {
                    break;
                }
                i22 += iC;
            }
            wVar4.z(i22);
            gVar4.f4463f = 0;
            try {
                long jW = wVar4.w();
                if (!z13) {
                    jW *= (long) oVar4.f4473b;
                }
                j3 = jW;
            } catch (NumberFormatException unused) {
                z10 = false;
            }
            long j12 = j3;
            if (!z10) {
                throw ParserException.createForMalformedContainer(null, null);
            }
            this.f4831n = j12;
        } else {
            w wVar5 = this.f4822b;
            int i23 = wVar5.f647d;
            if (i23 < 32768) {
                int i24 = ((g) kVar).read(wVar5.f646b, i23, 32768 - i23);
                z10 = i24 == -1;
                if (!z10) {
                    wVar5.z(i23 + i24);
                } else if (wVar5.b() == 0) {
                    long j13 = this.f4831n * 1000000;
                    o oVar5 = this.f4828i;
                    int i25 = G.f575a;
                    this.f4825f.d(j13 / ((long) oVar5.f4475e), 1, this.f4830m, 0, null);
                    return -1;
                }
            } else {
                z10 = false;
            }
            int i26 = wVar5.c;
            int i27 = this.f4830m;
            int i28 = this.j;
            if (i27 < i28) {
                wVar5.B(Math.min(i28 - i27, wVar5.b()));
            }
            this.f4828i.getClass();
            int i29 = wVar5.c;
            while (true) {
                int i30 = wVar5.f647d - 16;
                m mVar2 = this.f4823d;
                if (i29 > i30) {
                    if (z10) {
                        while (true) {
                            int i31 = wVar5.f647d;
                            if (i29 <= i31 - this.j) {
                                wVar5.A(i29);
                                try {
                                    zI = p289y3.a.i(wVar5, this.f4828i, this.k, mVar2);
                                } catch (IndexOutOfBoundsException unused2) {
                                    zI = false;
                                }
                                if (wVar5.c > wVar5.f647d) {
                                    zI = false;
                                }
                                if (zI) {
                                    wVar5.A(i29);
                                    j2 = mVar2.f4469a;
                                    break;
                                }
                                i29++;
                            } else {
                                wVar5.A(i31);
                            }
                        }
                    } else {
                        wVar5.A(i29);
                    }
                    j2 = -1;
                    break;
                }
                wVar5.A(i29);
                if (p289y3.a.i(wVar5, this.f4828i, this.k, mVar2)) {
                    wVar5.A(i29);
                    j2 = mVar2.f4469a;
                    break;
                }
                i29++;
            }
            int i32 = wVar5.c - i26;
            wVar5.A(i26);
            this.f4825f.c(i32, wVar5);
            int i33 = this.f4830m + i32;
            this.f4830m = i33;
            if (j2 != -1) {
                long j14 = this.f4831n * 1000000;
                o oVar6 = this.f4828i;
                int i34 = G.f575a;
                this.f4825f.d(j14 / ((long) oVar6.f4475e), 1, i33, 0, null);
                this.f4830m = 0;
                this.f4831n = j2;
            }
            if (wVar5.b() < 16) {
                int iB = wVar5.b();
                byte[] bArr9 = wVar5.f646b;
                System.arraycopy(bArr9, wVar5.c, bArr9, 0, iB);
                wVar5.A(0);
                wVar5.z(iB);
            }
        }
        return 0;
    }

    @Override // R3.j
    public final void release() {
    }
}
