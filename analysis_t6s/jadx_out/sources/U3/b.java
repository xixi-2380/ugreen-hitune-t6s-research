package U3;

import B4.r;
import C4.AbstractC0166a;
import C4.w;
import N3.AbstractC0236a;
import R3.g;
import R3.i;
import R3.j;
import R3.k;
import R3.l;
import R3.m;
import R3.n;
import R3.q;
import R3.v;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f5187a = new w(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f5188b = new w(9);
    public final w c = new w(11);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f5189d = new w(0, (byte) 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f5190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l f5191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5193h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f5194i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5195l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f5196m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5197n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a f5198o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public d f5199p;

    public b() {
        c cVar = new c(new i(), 4);
        cVar.c = -9223372036854775807L;
        cVar.f5200d = new long[0];
        cVar.f5201e = new long[0];
        this.f5190e = cVar;
        this.f5192g = 1;
    }

    @Override // R3.j
    public final void a(l lVar) {
        this.f5191f = lVar;
    }

    @Override // R3.j
    public final void b(long j, long j2) {
        if (j == 0) {
            this.f5192g = 1;
            this.f5193h = false;
        } else {
            this.f5192g = 3;
        }
        this.j = 0;
    }

    public final w c(k kVar) {
        int i3 = this.f5195l;
        w wVar = this.f5189d;
        byte[] bArr = wVar.f646b;
        if (i3 > bArr.length) {
            wVar.y(0, new byte[Math.max(bArr.length * 2, i3)]);
        } else {
            wVar.A(0);
        }
        wVar.z(this.f5195l);
        kVar.readFully(wVar.f646b, 0, this.f5195l);
        return wVar;
    }

    @Override // R3.j
    public final boolean g(k kVar) throws EOFException, InterruptedIOException {
        w wVar = this.f5187a;
        g gVar = (g) kVar;
        gVar.d(wVar.f646b, 0, 3, false);
        wVar.A(0);
        if (wVar.s() == 4607062) {
            gVar.d(wVar.f646b, 0, 2, false);
            wVar.A(0);
            if ((wVar.v() & 250) == 0) {
                gVar.d(wVar.f646b, 0, 4, false);
                wVar.A(0);
                int iF = wVar.f();
                gVar.f4463f = 0;
                gVar.k(iF, false);
                gVar.d(wVar.f646b, 0, 4, false);
                wVar.A(0);
                if (wVar.f() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0294  */
    /* JADX WARN: Code duplicated, block: B:141:0x0384  */
    /* JADX WARN: Code duplicated, block: B:142:0x0388  */
    /* JADX WARN: Code duplicated, block: B:180:0x0392 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x015d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x015f  */
    /* JADX WARN: Code duplicated, block: B:99:0x028c  */
    @Override // R3.j
    public final int h(k kVar, m mVar) throws ParserException, EOFException, InterruptedIOException {
        long j;
        long j2;
        int i3;
        long j3;
        int i10;
        boolean z10;
        int i11;
        long j9;
        AbstractC0166a.j(this.f5191f);
        while (true) {
            int i12 = this.f5192g;
            if (i12 == 1) {
                w wVar = this.f5188b;
                if (!((g) kVar).g(wVar.f646b, 0, 9, true)) {
                    return -1;
                }
                wVar.A(0);
                wVar.B(4);
                int iQ = wVar.q();
                boolean z11 = (iQ & 4) != 0;
                boolean z12 = (iQ & 1) != 0;
                if (z11 && this.f5198o == null) {
                    this.f5198o = new a(this.f5191f.n(8, 1), 4);
                }
                if (z12 && this.f5199p == null) {
                    this.f5199p = new d(this.f5191f.n(9, 2));
                }
                this.f5191f.k();
                this.j = wVar.f() - 5;
                this.f5192g = 2;
            } else if (i12 == 2) {
                ((g) kVar).m(this.j);
                this.j = 0;
                this.f5192g = 3;
            } else if (i12 == 3) {
                w wVar2 = this.c;
                if (!((g) kVar).g(wVar2.f646b, 0, 11, true)) {
                    return -1;
                }
                wVar2.A(0);
                this.k = wVar2.q();
                this.f5195l = wVar2.s();
                this.f5196m = wVar2.s();
                this.f5196m = (((long) (wVar2.q() << 24)) | this.f5196m) * 1000;
                wVar2.B(3);
                this.f5192g = 4;
            } else {
                if (i12 != 4) {
                    throw new IllegalStateException();
                }
                boolean z13 = this.f5193h;
                c cVar = this.f5190e;
                if (z13) {
                    j = this.f5194i + this.f5196m;
                } else {
                    if (cVar.c == -9223372036854775807L) {
                        j2 = 0;
                    } else {
                        j = this.f5196m;
                    }
                    i3 = this.k;
                    if (i3 == 8 || this.f5198o == null) {
                        if (i3 == 9 || this.f5199p == null) {
                            j3 = -9223372036854775807L;
                            i10 = 0;
                            if (i3 == 18 || this.f5197n) {
                                ((g) kVar).m(this.f5195l);
                                z10 = false;
                                i11 = 0;
                            } else {
                                w wVarC = c(kVar);
                                cVar.getClass();
                                cVar.getClass();
                                if (wVarC.q() == 2 && "onMetaData".equals(c.G1(wVarC)) && wVarC.q() == 8) {
                                    HashMap mapF1 = c.F1(wVarC);
                                    Object obj = mapF1.get("duration");
                                    double d10 = 1000000.0d;
                                    if (obj instanceof Double) {
                                        double dDoubleValue = ((Double) obj).doubleValue();
                                        if (dDoubleValue > 0.0d) {
                                            cVar.c = (long) (dDoubleValue * 1000000.0d);
                                        }
                                    }
                                    Object obj2 = mapF1.get("keyframes");
                                    if (obj2 instanceof Map) {
                                        Map map = (Map) obj2;
                                        Object obj3 = map.get("filepositions");
                                        Object obj4 = map.get("times");
                                        if ((obj3 instanceof List) && (obj4 instanceof List)) {
                                            List list = (List) obj3;
                                            List list2 = (List) obj4;
                                            int size = list2.size();
                                            cVar.f5200d = new long[size];
                                            cVar.f5201e = new long[size];
                                            int i13 = 0;
                                            while (i13 < size) {
                                                Object obj5 = list.get(i13);
                                                Object obj6 = list2.get(i13);
                                                if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                    cVar.f5200d = new long[0];
                                                    cVar.f5201e = new long[0];
                                                    break;
                                                }
                                                double d11 = d10;
                                                cVar.f5200d[i13] = (long) (((Double) obj6).doubleValue() * d11);
                                                cVar.f5201e[i13] = ((Double) obj5).longValue();
                                                i13++;
                                                d10 = d11;
                                            }
                                        }
                                    }
                                }
                                long j10 = cVar.c;
                                if (j10 != -9223372036854775807L) {
                                    this.f5191f.l(new q(j10, cVar.f5201e, cVar.f5200d));
                                    this.f5197n = true;
                                }
                            }
                        } else {
                            if (!this.f5197n) {
                                this.f5191f.l(new n(-9223372036854775807L));
                                this.f5197n = true;
                            }
                            d dVar = this.f5199p;
                            w wVarC2 = c(kVar);
                            dVar.getClass();
                            int iQ2 = wVarC2.q();
                            int i14 = (iQ2 >> 4) & 15;
                            int i15 = iQ2 & 15;
                            if (i15 != 7) {
                                final String strI = D0.c.i(39, i15, "Video format not supported: ");
                                throw new ParserException(strI) { // from class: com.google.android.exoplayer2.extractor.flv.TagPayloadReader$UnsupportedFormatException
                                };
                            }
                            dVar.f5206h = i14;
                            if (i14 != 5) {
                                w wVar3 = dVar.c;
                                v vVar = (v) dVar.f158b;
                                w wVar4 = dVar.f5202d;
                                int iQ3 = wVarC2.q();
                                byte[] bArr = wVarC2.f646b;
                                j3 = -9223372036854775807L;
                                int i16 = wVarC2.c;
                                int i17 = i16 + 1;
                                wVarC2.c = i17;
                                int i18 = ((bArr[i16] & 255) << 24) >> 8;
                                i10 = 0;
                                int i19 = i16 + 2;
                                wVarC2.c = i19;
                                int i20 = ((bArr[i17] & 255) << 8) | i18;
                                wVarC2.c = i16 + 3;
                                long j11 = (((long) ((bArr[i19] & 255) | i20)) * 1000) + j2;
                                boolean z14 = false;
                                if (iQ3 == 0 && !dVar.f5204f) {
                                    byte[] bArr2 = new byte[wVarC2.b()];
                                    w wVar5 = new w(bArr2, 0, (byte) 0);
                                    wVarC2.e(0, wVarC2.b(), bArr2);
                                    D4.a aVarA = D4.a.a(wVar5);
                                    dVar.f5203e = aVarA.f815b;
                                    C1154x c1154x = new C1154x();
                                    c1154x.k = "video/avc";
                                    c1154x.f20940h = aVarA.f818f;
                                    c1154x.f20946p = aVarA.c;
                                    c1154x.f20947q = aVarA.f816d;
                                    c1154x.f20950t = aVarA.f817e;
                                    c1154x.f20943m = aVarA.f814a;
                                    vVar.a(new C1155y(c1154x));
                                    dVar.f5204f = true;
                                } else if (iQ3 == 1 && dVar.f5204f) {
                                    int i21 = dVar.f5206h == 1 ? 1 : 0;
                                    if (dVar.f5205g || i21 != 0) {
                                        byte[] bArr3 = wVar4.f646b;
                                        bArr3[0] = 0;
                                        bArr3[1] = 0;
                                        bArr3[2] = 0;
                                        int i22 = 4 - dVar.f5203e;
                                        int i23 = 0;
                                        while (wVarC2.b() > 0) {
                                            wVarC2.e(i22, dVar.f5203e, wVar4.f646b);
                                            wVar4.A(0);
                                            int iT = wVar4.t();
                                            wVar3.A(0);
                                            vVar.c(4, wVar3);
                                            vVar.c(iT, wVarC2);
                                            i23 = i23 + 4 + iT;
                                        }
                                        ((v) dVar.f158b).d(j11, i21, i23, 0, null);
                                        dVar.f5205g = true;
                                        z14 = true;
                                    }
                                }
                                if (z14) {
                                    i11 = 1;
                                }
                                z10 = true;
                            } else {
                                j3 = -9223372036854775807L;
                                i10 = 0;
                            }
                        }
                        i11 = i10;
                        z10 = true;
                    } else {
                        if (!this.f5197n) {
                            this.f5191f.l(new n(-9223372036854775807L));
                            this.f5197n = true;
                        }
                        a aVar = this.f5198o;
                        w wVarC3 = c(kVar);
                        v vVar2 = (v) aVar.f158b;
                        if (aVar.c) {
                            wVarC3.B(1);
                        } else {
                            int iQ4 = wVarC3.q();
                            int i24 = (iQ4 >> 4) & 15;
                            aVar.f5186e = i24;
                            if (i24 == 2) {
                                int i25 = a.f5184f[(iQ4 >> 2) & 3];
                                C1154x c1154x2 = new C1154x();
                                c1154x2.k = "audio/mpeg";
                                c1154x2.x = 1;
                                c1154x2.f20953y = i25;
                                vVar2.a(new C1155y(c1154x2));
                                aVar.f5185d = true;
                            } else if (i24 == 7 || i24 == 8) {
                                String str = i24 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw";
                                C1154x c1154x3 = new C1154x();
                                c1154x3.k = str;
                                c1154x3.x = 1;
                                c1154x3.f20953y = 8000;
                                vVar2.a(new C1155y(c1154x3));
                                aVar.f5185d = true;
                            } else if (i24 != 10) {
                                final String strI2 = D0.c.i(39, aVar.f5186e, "Audio format not supported: ");
                                throw new ParserException(strI2) { // from class: com.google.android.exoplayer2.extractor.flv.TagPayloadReader$UnsupportedFormatException
                                };
                            }
                            aVar.c = true;
                        }
                        v vVar3 = (v) aVar.f158b;
                        i11 = 1;
                        if (aVar.f5186e == 2) {
                            int iB = wVarC3.b();
                            vVar3.c(iB, wVarC3);
                            ((v) aVar.f158b).d(j2, 1, iB, 0, null);
                        } else {
                            int iQ5 = wVarC3.q();
                            if (iQ5 == 0 && !aVar.f5185d) {
                                int iB2 = wVarC3.b();
                                byte[] bArr4 = new byte[iB2];
                                wVarC3.e(0, iB2, bArr4);
                                r rVarG = AbstractC0236a.g(new C4.v(bArr4, iB2), false);
                                C1154x c1154x4 = new C1154x();
                                c1154x4.k = "audio/mp4a-latm";
                                c1154x4.f20940h = (String) rVarG.c;
                                c1154x4.x = rVarG.f287b;
                                c1154x4.f20953y = rVarG.f286a;
                                c1154x4.f20943m = Collections.singletonList(bArr4);
                                vVar3.a(new C1155y(c1154x4));
                                aVar.f5185d = true;
                            } else if (aVar.f5186e != 10 || iQ5 == 1) {
                                int iB3 = wVarC3.b();
                                vVar3.c(iB3, wVarC3);
                                ((v) aVar.f158b).d(j2, 1, iB3, 0, null);
                            }
                            i11 = 0;
                        }
                        z10 = true;
                        j3 = -9223372036854775807L;
                        i10 = 0;
                    }
                    if (!this.f5193h && i11 != 0) {
                        this.f5193h = true;
                        if (cVar.c == j3) {
                            j9 = -this.f5196m;
                        } else {
                            j9 = 0;
                        }
                        this.f5194i = j9;
                    }
                    this.j = 4;
                    this.f5192g = 2;
                    if (z10) {
                        return i10;
                    }
                }
                j2 = j;
                i3 = this.k;
                if (i3 == 8) {
                    if (i3 == 9) {
                        j3 = -9223372036854775807L;
                        i10 = 0;
                        if (i3 == 18) {
                        }
                        ((g) kVar).m(this.f5195l);
                        z10 = false;
                        i11 = 0;
                    } else {
                        j3 = -9223372036854775807L;
                        i10 = 0;
                        if (i3 == 18) {
                        }
                        ((g) kVar).m(this.f5195l);
                        z10 = false;
                        i11 = 0;
                    }
                } else if (i3 == 9) {
                    j3 = -9223372036854775807L;
                    i10 = 0;
                    if (i3 == 18) {
                    }
                    ((g) kVar).m(this.f5195l);
                    z10 = false;
                    i11 = 0;
                } else {
                    j3 = -9223372036854775807L;
                    i10 = 0;
                    if (i3 == 18) {
                    }
                    ((g) kVar).m(this.f5195l);
                    z10 = false;
                    i11 = 0;
                }
                if (!this.f5193h) {
                    this.f5193h = true;
                    if (cVar.c == j3) {
                        j9 = -this.f5196m;
                    } else {
                        j9 = 0;
                    }
                    this.f5194i = j9;
                }
                this.j = 4;
                this.f5192g = 2;
                if (z10) {
                    return i10;
                }
            }
        }
    }

    @Override // R3.j
    public final void release() {
    }
}
