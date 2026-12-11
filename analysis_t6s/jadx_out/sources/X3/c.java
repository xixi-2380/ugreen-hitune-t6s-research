package X3;

import C4.AbstractC0166a;
import C4.G;
import C4.w;
import N3.AbstractC0236a;
import N3.z;
import R3.i;
import R3.j;
import R3.k;
import R3.l;
import R3.m;
import R3.p;
import R3.v;
import android.util.Log;
import com.google.android.exoplayer2.AbstractC1137f;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;
import java.io.InterruptedIOException;
import p111i4.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l f5652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public v f5653f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p044d4.c f5656i;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f5657l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5658m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public e f5659n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5660o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f5649a = new w(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f5650b = new z();
    public final p c = new p();
    public long j = -9223372036854775807L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G1.b f5651d = new G1.b(10);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public v f5654g = new i();

    @Override // R3.j
    public final void a(l lVar) {
        this.f5652e = lVar;
        v vVarN = lVar.n(0, 1);
        this.f5653f = vVarN;
        this.f5654g = vVarN;
        this.f5652e.k();
    }

    @Override // R3.j
    public final void b(long j, long j2) {
        this.f5655h = 0;
        this.j = -9223372036854775807L;
        this.k = 0L;
        this.f5658m = 0;
    }

    public final a c(k kVar) {
        w wVar = this.f5649a;
        kVar.a(0, 4, wVar.f646b);
        wVar.A(0);
        int iF = wVar.f();
        z zVar = this.f5650b;
        zVar.d(iF);
        return new a(zVar.f3719e, zVar.f3717b, kVar.getLength(), kVar.getPosition());
    }

    public final boolean d(k kVar) {
        e eVar = this.f5659n;
        if (eVar != null) {
            long jD = eVar.d();
            if (jD == -1 || kVar.i() <= jD - 4) {
            }
            return true;
        }
        try {
            return !kVar.d(this.f5649a.f646b, 0, 4, true);
        } catch (EOFException unused) {
        }
    }

    public final boolean e(k kVar, boolean z10) throws ParserException, EOFException {
        int i3;
        int i10;
        int iE;
        int i11 = z10 ? 32768 : 131072;
        kVar.f();
        if (kVar.getPosition() == 0) {
            w wVar = (w) this.f5651d.f2102b;
            p044d4.c cVarE0 = null;
            int i12 = 0;
            while (true) {
                try {
                    kVar.a(0, 10, wVar.f646b);
                    wVar.A(0);
                    if (wVar.s() != 4801587) {
                        break;
                    }
                    wVar.B(3);
                    int iP = wVar.p();
                    int i13 = iP + 10;
                    if (cVarE0 == null) {
                        byte[] bArr = new byte[i13];
                        System.arraycopy(wVar.f646b, 0, bArr, 0, 10);
                        kVar.a(10, iP, bArr);
                        cVarE0 = new h(null).e0(i13, bArr);
                    } else {
                        kVar.j(iP);
                    }
                    i12 += i13;
                } catch (EOFException unused) {
                }
            }
            kVar.f();
            kVar.j(i12);
            this.f5656i = cVarE0;
            if (cVarE0 != null) {
                this.c.b(cVarE0);
            }
            i3 = (int) kVar.i();
            if (!z10) {
                kVar.m(i3);
            }
            i10 = 0;
        } else {
            i3 = 0;
            i10 = 0;
        }
        int i14 = i10;
        int i15 = i14;
        while (true) {
            if (d(kVar)) {
                if (i14 > 0) {
                    break;
                }
                throw new EOFException();
            }
            w wVar2 = this.f5649a;
            wVar2.A(0);
            int iF = wVar2.f();
            if ((i10 == 0 || ((-128000) & iF) == (((long) i10) & (-128000))) && (iE = AbstractC0236a.e(iF)) != -1) {
                i14++;
                if (i14 != 1) {
                    if (i14 == 4) {
                        break;
                    }
                } else {
                    this.f5650b.d(iF);
                    i10 = iF;
                }
                kVar.j(iE - 4);
            } else {
                int i16 = i15 + 1;
                if (i15 == i11) {
                    if (z10) {
                        return false;
                    }
                    throw ParserException.createForMalformedContainer("Searched too many bytes.", null);
                }
                if (z10) {
                    kVar.f();
                    kVar.j(i3 + i16);
                } else {
                    kVar.m(1);
                }
                i14 = 0;
                i15 = i16;
                i10 = 0;
            }
        }
        if (z10) {
            kVar.m(i3 + i15);
        } else {
            kVar.f();
        }
        this.f5655h = i10;
        return true;
    }

    @Override // R3.j
    public final boolean g(k kVar) {
        return e(kVar, true);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    @Override // R3.j
    public final int h(k kVar, m mVar) throws ParserException, EOFException, InterruptedIOException {
        w wVar;
        z zVar;
        long j;
        int iF;
        e eVarC;
        int iT;
        b bVar;
        e eVarC2;
        long jB;
        w wVar2;
        z zVar2;
        int iQ;
        AbstractC0166a.j(this.f5653f);
        int i3 = G.f575a;
        if (this.f5655h == 0) {
            try {
                e(kVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        e eVar = this.f5659n;
        w wVar3 = this.f5649a;
        z zVar3 = this.f5650b;
        if (eVar == null) {
            w wVar4 = new w(zVar3.f3717b);
            j = 1000000;
            ((R3.g) kVar).d(wVar4.f646b, 0, zVar3.f3717b, false);
            int i10 = 21;
            if ((zVar3.f3716a & 1) != 0) {
                if (zVar3.f3718d != 1) {
                    i10 = 36;
                }
            } else if (zVar3.f3718d == 1) {
                i10 = 13;
            }
            long j2 = 0;
            if (wVar4.f647d >= i10 + 4) {
                wVar4.A(i10);
                iF = wVar4.f();
                if (iF != 1483304551 && iF != 1231971951) {
                    if (wVar4.f647d >= 40) {
                        wVar4.A(36);
                        if (wVar4.f() == 1447187017) {
                            iF = 1447187017;
                        } else {
                            iF = 0;
                        }
                    } else {
                        iF = 0;
                    }
                }
            } else if (wVar4.f647d >= 40) {
                wVar4.A(36);
                if (wVar4.f() == 1447187017) {
                    iF = 1447187017;
                } else {
                    iF = 0;
                }
            } else {
                iF = 0;
            }
            p pVar = this.c;
            e eVar2 = null;
            if (iF == 1483304551 || iF == 1231971951) {
                zVar = zVar3;
                R3.g gVar = (R3.g) kVar;
                long j3 = gVar.c;
                long j9 = gVar.f4461d;
                int i11 = zVar.f3720f;
                int i12 = zVar.c;
                int iF2 = wVar4.f();
                if ((iF2 & 1) != 1 || (iT = wVar4.t()) == 0) {
                    eVarC = null;
                } else {
                    long jU = G.u(iT, ((long) i11) * 1000000, i12);
                    if ((iF2 & 6) != 6) {
                        eVarC = new g(j9, zVar.f3717b, jU, -1L, null);
                    } else {
                        long jR = wVar4.r();
                        long[] jArr = new long[100];
                        for (int i13 = 0; i13 < 100; i13++) {
                            jArr[i13] = wVar4.q();
                        }
                        if (j3 != -1) {
                            long j10 = j9 + jR;
                            if (j3 != j10) {
                                StringBuilder sb2 = new StringBuilder(67);
                                sb2.append("XING data size mismatch: ");
                                sb2.append(j3);
                                sb2.append(", ");
                                sb2.append(j10);
                                Log.w("XingSeeker", sb2.toString());
                            }
                        }
                        eVarC = new g(j9, zVar.f3717b, jU, jR, jArr);
                    }
                }
                if (eVarC == null || !(pVar.f4481a == -1 || pVar.f4482b == -1)) {
                    wVar = wVar3;
                } else {
                    gVar.f4463f = 0;
                    gVar.k(i10 + 141, false);
                    wVar = wVar3;
                    gVar.d(wVar.f646b, 0, 3, false);
                    wVar.A(0);
                    int iS = wVar.s();
                    int i14 = iS >> 12;
                    int i15 = iS & 4095;
                    if (i14 > 0 || i15 > 0) {
                        pVar.f4481a = i14;
                        pVar.f4482b = i15;
                    }
                }
                gVar.m(zVar.f3717b);
                if (eVarC != null && !eVarC.e() && iF == 1231971951) {
                    eVarC = c(kVar);
                }
            } else {
                if (iF == 1447187017) {
                    R3.g gVar2 = (R3.g) kVar;
                    long j11 = gVar2.c;
                    long j12 = gVar2.f4461d;
                    wVar4.B(10);
                    int iF3 = wVar4.f();
                    if (iF3 <= 0) {
                        wVar2 = wVar3;
                        zVar = zVar3;
                        eVarC = null;
                    } else {
                        int i16 = zVar3.c;
                        long jU2 = G.u(iF3, ((long) (i16 >= 32000 ? 1152 : 576)) * 1000000, i16);
                        int iV = wVar4.v();
                        int iV2 = wVar4.v();
                        int iV3 = wVar4.v();
                        wVar4.B(2);
                        long j13 = j12 + ((long) zVar3.f3717b);
                        long[] jArr2 = new long[iV];
                        long[] jArr3 = new long[iV];
                        long j14 = j12;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= iV) {
                                wVar2 = wVar3;
                                zVar2 = zVar3;
                                if (j11 != -1 && j11 != j14) {
                                    StringBuilder sb3 = new StringBuilder(67);
                                    sb3.append("VBRI data size mismatch: ");
                                    sb3.append(j11);
                                    sb3.append(", ");
                                    sb3.append(j14);
                                    Log.w("VbriSeeker", sb3.toString());
                                }
                                eVarC = new f(jArr2, jArr3, jU2, j14);
                                break;
                            }
                            wVar2 = wVar3;
                            zVar2 = zVar3;
                            jArr2[i17] = (((long) i17) * jU2) / ((long) iV);
                            jArr3[i17] = Math.max(j14, j13);
                            if (iV3 == 1) {
                                iQ = wVar4.q();
                            } else if (iV3 == 2) {
                                iQ = wVar4.v();
                            } else if (iV3 == 3) {
                                iQ = wVar4.s();
                            } else {
                                if (iV3 != 4) {
                                    eVarC = null;
                                    break;
                                }
                                iQ = wVar4.t();
                            }
                            j14 += (long) (iQ * iV2);
                            i17++;
                            wVar3 = wVar2;
                            zVar3 = zVar2;
                        }
                        zVar = zVar2;
                    }
                    gVar2.m(zVar.f3717b);
                } else {
                    wVar2 = wVar3;
                    zVar = zVar3;
                    ((R3.g) kVar).f4463f = 0;
                    eVarC = null;
                }
                wVar = wVar2;
            }
            p044d4.c cVar = this.f5656i;
            R3.g gVar3 = (R3.g) kVar;
            long j15 = gVar3.f4461d;
            if (cVar == null) {
                bVar = null;
                break;
            }
            p044d4.b[] bVarArr = cVar.f30001a;
            int length = bVarArr.length;
            int i18 = 0;
            while (true) {
                if (i18 >= length) {
                    bVar = null;
                    break;
                }
                p044d4.b bVar2 = bVarArr[i18];
                if (bVar2 instanceof p111i4.k) {
                    p111i4.k kVar2 = (p111i4.k) bVar2;
                    int[] iArr = kVar2.f31072e;
                    int length2 = bVarArr.length;
                    int i19 = 0;
                    while (true) {
                        if (i19 >= length2) {
                            jB = -9223372036854775807L;
                            break;
                        }
                        p044d4.b bVar3 = bVarArr[i19];
                        if (bVar3 instanceof p111i4.m) {
                            p111i4.m mVar2 = (p111i4.m) bVar3;
                            if (mVar2.f31067a.equals("TLEN")) {
                                jB = AbstractC1137f.b(Long.parseLong(mVar2.c));
                                break;
                            }
                        }
                        i19++;
                    }
                    int length3 = iArr.length;
                    int i20 = length3 + 1;
                    long[] jArr4 = new long[i20];
                    long[] jArr5 = new long[i20];
                    jArr4[0] = j15;
                    jArr5[0] = 0;
                    int i21 = 1;
                    while (i21 <= length3) {
                        int i22 = i21 - 1;
                        long j16 = j15 + ((long) (kVar2.c + iArr[i22]));
                        j2 += (long) (kVar2.f31071d + kVar2.f31073f[i22]);
                        jArr4[i21] = j16;
                        jArr5[i21] = j2;
                        i21++;
                        length3 = length3;
                        j15 = j16;
                    }
                    bVar = new b(jB, jArr4, jArr5);
                    break;
                }
                i18++;
            }
            if (this.f5660o) {
                eVarC2 = new d(-9223372036854775807L);
            } else {
                if (bVar != null) {
                    eVar2 = bVar;
                } else if (eVarC != null) {
                    eVar2 = eVarC;
                }
                if (eVar2 != null) {
                    eVar2.e();
                    eVarC2 = eVar2;
                } else {
                    eVarC2 = c(kVar);
                }
            }
            this.f5659n = eVarC2;
            this.f5652e.l(eVarC2);
            v vVar = this.f5654g;
            C1154x c1154x = new C1154x();
            c1154x.k = (String) zVar.f3721g;
            c1154x.f20942l = 4096;
            c1154x.x = zVar.f3718d;
            c1154x.f20953y = zVar.c;
            c1154x.f20930A = pVar.f4481a;
            c1154x.f20931B = pVar.f4482b;
            c1154x.f20941i = this.f5656i;
            vVar.a(new C1155y(c1154x));
            this.f5657l = gVar3.f4461d;
        } else {
            wVar = wVar3;
            zVar = zVar3;
            j = 1000000;
            long j17 = this.f5657l;
            if (j17 != 0) {
                long j18 = ((R3.g) kVar).f4461d;
                if (j18 < j17) {
                    ((R3.g) kVar).m((int) (j17 - j18));
                }
            }
        }
        if (this.f5658m == 0) {
            ((R3.g) kVar).f4463f = 0;
            if (d(kVar)) {
                return -1;
            }
            wVar.A(0);
            int iF4 = wVar.f();
            if (((-128000) & iF4) != (((long) this.f5655h) & (-128000)) || AbstractC0236a.e(iF4) == -1) {
                ((R3.g) kVar).m(1);
                this.f5655h = 0;
                return 0;
            }
            zVar.d(iF4);
            if (this.j == -9223372036854775807L) {
                this.j = this.f5659n.f(((R3.g) kVar).f4461d);
            }
            this.f5658m = zVar.f3717b;
        }
        int iB = this.f5654g.b(kVar, this.f5658m, true);
        if (iB == -1) {
            return -1;
        }
        int i23 = this.f5658m - iB;
        this.f5658m = i23;
        if (i23 > 0) {
            return 0;
        }
        this.f5654g.d(((this.k * j) / ((long) zVar.c)) + this.j, 1, zVar.f3717b, 0, null);
        this.k += (long) zVar.f3720f;
        this.f5658m = 0;
        return 0;
    }

    @Override // R3.j
    public final void release() {
    }
}
