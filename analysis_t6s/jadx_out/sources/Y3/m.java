package Y3;

import C4.AbstractC0166a;
import C4.G;
import C4.w;
import N3.AbstractC0236a;
import R3.v;
import android.os.Parcelable;
import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.google.android.exoplayer2.ParserException;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class m implements R3.j, R3.s {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6127i;
    public long j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public w f6128l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f6130n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f6131o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f6132p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public R3.l f6133q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public l[] f6134r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long[][] f6135s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f6136t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f6137u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f6138v;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6126h = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p f6124f = new p();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f6125g = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f6122d = new w(16);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayDeque f6123e = new ArrayDeque();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f6120a = new w(AbstractC0166a.c, 0, (byte) 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f6121b = new w(4);
    public final w c = new w(0, (byte) 0);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f6129m = -1;

    public m(int i3) {
    }

    @Override // R3.j
    public final void a(R3.l lVar) {
        this.f6133q = lVar;
    }

    @Override // R3.j
    public final void b(long j, long j2) {
        this.f6123e.clear();
        this.k = 0;
        this.f6129m = -1;
        this.f6130n = 0;
        this.f6131o = 0;
        this.f6132p = 0;
        if (j == 0) {
            if (this.f6126h != 3) {
                this.f6126h = 0;
                this.k = 0;
                return;
            } else {
                p pVar = this.f6124f;
                pVar.f6144a.clear();
                pVar.f6145b = 0;
                this.f6125g.clear();
                return;
            }
        }
        l[] lVarArr = this.f6134r;
        if (lVarArr != null) {
            for (l lVar : lVarArr) {
                t tVar = lVar.f6118b;
                int iD = G.d(tVar.f6177f, j2, false);
                while (true) {
                    if (iD < 0) {
                        iD = -1;
                        break;
                    } else if ((tVar.f6178g[iD] & 1) != 0) {
                        break;
                    } else {
                        iD--;
                    }
                }
                if (iD == -1) {
                    iD = tVar.a(j2);
                }
                lVar.f6119d = iD;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x0079  */
    /* JADX WARN: Code duplicated, block: B:38:0x008e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0097 A[LOOP:2: B:37:0x008c->B:41:0x0097, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x009d  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c1 A[LOOP:3: B:51:0x00b7->B:55:0x00c1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e3 A[EDGE_INSN: B:73:0x00e3->B:65:0x00e3 BREAK  A[LOOP:1: B:32:0x0070->B:64:0x00de], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00bf A[EDGE_INSN: B:81:0x00bf->B:54:0x00bf BREAK  A[LOOP:3: B:51:0x00b7->B:55:0x00c1], SYNTHETIC] */
    @Override // R3.s
    public final R3.r c(long j) {
        long j2;
        long j3;
        long j9;
        int i3;
        long jMin;
        l[] lVarArr;
        int i10;
        t tVar;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int iD;
        int iA;
        int iD2;
        int iA2;
        l[] lVarArr2 = this.f6134r;
        lVarArr2.getClass();
        int length = lVarArr2.length;
        R3.t tVar2 = R3.t.c;
        if (length == 0) {
            return new R3.r(tVar2, tVar2);
        }
        int i11 = this.f6136t;
        boolean z10 = false;
        int i12 = -1;
        long jMin2 = -1;
        if (i11 != -1) {
            t tVar3 = this.f6134r[i11].f6118b;
            long[] jArr3 = tVar3.f6177f;
            int iD3 = G.d(jArr3, j, false);
            while (true) {
                if (iD3 < 0) {
                    iD3 = -1;
                    break;
                }
                if ((tVar3.f6178g[iD3] & 1) != 0) {
                    break;
                }
                iD3--;
            }
            if (iD3 == -1) {
                iD3 = tVar3.a(j);
            }
            long[] jArr4 = tVar3.c;
            if (iD3 == -1) {
                return new R3.r(tVar2, tVar2);
            }
            j3 = jArr3[iD3];
            j2 = jArr4[iD3];
            if (j3 < j && iD3 < tVar3.f6174b - 1 && (iA2 = tVar3.a(j)) != -1 && iA2 != iD3) {
                j9 = jArr3[iA2];
                jMin2 = jArr4[iA2];
            }
            i3 = 0;
            jMin = j2;
            while (true) {
                lVarArr = this.f6134r;
                if (i3 < lVarArr.length) {
                    break;
                }
                if (i3 != this.f6136t) {
                    tVar = lVarArr[i3].f6118b;
                    jArr = tVar.c;
                    iArr = tVar.f6178g;
                    jArr2 = tVar.f6177f;
                    iD = G.d(jArr2, j3, z10);
                    while (true) {
                        if (iD >= 0) {
                            iA = i12;
                            break;
                        }
                        if ((iArr[iD] & 1) != 0) {
                            iA = iD;
                            break;
                        }
                        iD--;
                    }
                    if (iA == i12) {
                        iA = tVar.a(j3);
                    }
                    if (iA == i12) {
                        jMin = Math.min(jArr[iA], jMin);
                    }
                    if (j9 != -9223372036854775807L) {
                        iD2 = G.d(jArr2, j9, false);
                        while (true) {
                            if (iD2 >= 0) {
                                iD2 = -1;
                                break;
                            }
                            if ((iArr[iD2] & 1) != 0) {
                                break;
                            }
                            iD2--;
                        }
                        i10 = -1;
                        if (iD2 == -1) {
                            iD2 = tVar.a(j9);
                        }
                        if (iD2 == -1) {
                            jMin2 = Math.min(jArr[iD2], jMin2);
                        }
                    } else {
                        i10 = -1;
                    }
                } else {
                    i10 = i12;
                }
                i3++;
                i12 = i10;
                z10 = false;
            }
            R3.t tVar4 = new R3.t(j3, jMin);
            return j9 == -9223372036854775807L ? new R3.r(tVar4, tVar4) : new R3.r(tVar4, new R3.t(j9, jMin2));
        }
        j2 = Long.MAX_VALUE;
        j3 = j;
        j9 = -9223372036854775807L;
        i3 = 0;
        jMin = j2;
        while (true) {
            lVarArr = this.f6134r;
            if (i3 < lVarArr.length) {
                break;
                break;
            }
            if (i3 != this.f6136t) {
                tVar = lVarArr[i3].f6118b;
                jArr = tVar.c;
                iArr = tVar.f6178g;
                jArr2 = tVar.f6177f;
                iD = G.d(jArr2, j3, z10);
                while (true) {
                    if (iD >= 0) {
                        iA = i12;
                        break;
                    }
                    if ((iArr[iD] & 1) != 0) {
                        iA = iD;
                        break;
                    }
                    iD--;
                }
                if (iA == i12) {
                    iA = tVar.a(j3);
                }
                if (iA == i12) {
                    jMin = Math.min(jArr[iA], jMin);
                }
                if (j9 != -9223372036854775807L) {
                    iD2 = G.d(jArr2, j9, false);
                    while (true) {
                        if (iD2 >= 0) {
                            iD2 = -1;
                            break;
                        }
                        if ((iArr[iD2] & 1) != 0) {
                            break;
                            break;
                        }
                        iD2--;
                    }
                    i10 = -1;
                    if (iD2 == -1) {
                        iD2 = tVar.a(j9);
                    }
                    if (iD2 == -1) {
                        jMin2 = Math.min(jArr[iD2], jMin2);
                    }
                } else {
                    i10 = -1;
                }
            } else {
                i10 = i12;
            }
            i3++;
            i12 = i10;
            z10 = false;
        }
        R3.t tVar5 = new R3.t(j3, jMin);
        if (j9 == -9223372036854775807L) {
        }
    }

    @Override // R3.s
    public final boolean e() {
        return true;
    }

    @Override // R3.j
    public final boolean g(R3.k kVar) {
        return k.h(kVar, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:323:0x0114 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:374:0x014c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:376:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:379:0x015b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:65:0x0100  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // R3.j
    public final int h(R3.k kVar, R3.m mVar) {
        int i3;
        byte b10;
        char c;
        int i10;
        ArrayList arrayList;
        List listA;
        int i11;
        List listA2;
        boolean z10;
        a aVar;
        while (true) {
            int i12 = this.f6126h;
            ArrayDeque arrayDeque = this.f6123e;
            w wVar = this.c;
            int i13 = 4;
            if (i12 != 0) {
                int i14 = 2;
                if (i12 != 1) {
                    if (i12 == 2) {
                        long position = kVar.getPosition();
                        if (this.f6129m == -1) {
                            int i15 = -1;
                            int i16 = -1;
                            boolean z11 = true;
                            boolean z12 = true;
                            int i17 = 0;
                            long j = Long.MAX_VALUE;
                            long j2 = Long.MAX_VALUE;
                            long j3 = Long.MAX_VALUE;
                            while (true) {
                                l[] lVarArr = this.f6134r;
                                int i18 = G.f575a;
                                if (i17 >= lVarArr.length) {
                                    break;
                                }
                                l lVar = lVarArr[i17];
                                int i19 = lVar.f6119d;
                                t tVar = lVar.f6118b;
                                if (i19 != tVar.f6174b) {
                                    long j9 = tVar.c[i19];
                                    long j10 = this.f6135s[i17][i19];
                                    long j11 = j9 - position;
                                    boolean z13 = j11 < 0 || j11 >= 262144;
                                    if ((!z13 && z12) || (z13 == z12 && j11 < j3)) {
                                        z12 = z13;
                                        i16 = i17;
                                        j3 = j11;
                                        j2 = j10;
                                    }
                                    if (j10 < j) {
                                        z11 = z13;
                                        i15 = i17;
                                        j = j10;
                                    }
                                }
                                i17++;
                            }
                            if (j == Long.MAX_VALUE || !z11 || j2 < j + 10485760) {
                                i15 = i16;
                            }
                            this.f6129m = i15;
                            if (i15 == -1) {
                                return -1;
                            }
                        }
                        l[] lVarArr2 = this.f6134r;
                        int i20 = G.f575a;
                        l lVar2 = lVarArr2[this.f6129m];
                        v vVar = lVar2.c;
                        q qVar = lVar2.f6117a;
                        t tVar2 = lVar2.f6118b;
                        int i21 = lVar2.f6119d;
                        long j12 = tVar2.c[i21];
                        int i22 = tVar2.f6175d[i21];
                        long j13 = (j12 - position) + ((long) this.f6130n);
                        if (j13 < 0 || j13 >= 262144) {
                            mVar.f4469a = j12;
                            return 1;
                        }
                        if (qVar.f6151g == 1) {
                            j13 += 8;
                            i22 -= 8;
                        }
                        kVar.m((int) j13);
                        int i23 = qVar.j;
                        if (i23 == 0) {
                            if ("audio/ac4".equals(qVar.f6150f.f20969l)) {
                                if (this.f6131o == 0) {
                                    AbstractC0236a.c(i22, wVar);
                                    vVar.c(7, wVar);
                                    this.f6131o += 7;
                                }
                                i22 += 7;
                            }
                            while (true) {
                                int i24 = this.f6131o;
                                if (i24 >= i22) {
                                    break;
                                }
                                int iB = vVar.b(kVar, i22 - i24, false);
                                this.f6130n += iB;
                                this.f6131o += iB;
                                this.f6132p -= iB;
                            }
                        } else {
                            w wVar2 = this.f6121b;
                            byte[] bArr = wVar2.f646b;
                            bArr[0] = 0;
                            bArr[1] = 0;
                            bArr[2] = 0;
                            int i25 = 4 - i23;
                            while (this.f6131o < i22) {
                                int i26 = this.f6132p;
                                if (i26 == 0) {
                                    kVar.readFully(bArr, i25, i23);
                                    this.f6130n += i23;
                                    wVar2.A(0);
                                    int iF = wVar2.f();
                                    if (iF < 0) {
                                        throw ParserException.createForMalformedContainer("Invalid NAL length", null);
                                    }
                                    this.f6132p = iF;
                                    w wVar3 = this.f6120a;
                                    wVar3.A(0);
                                    vVar.c(4, wVar3);
                                    this.f6131o += 4;
                                    i22 += i25;
                                } else {
                                    int iB2 = vVar.b(kVar, i26, false);
                                    this.f6130n += iB2;
                                    this.f6131o += iB2;
                                    this.f6132p -= iB2;
                                }
                            }
                        }
                        vVar.d(tVar2.f6177f[i21], tVar2.f6178g[i21], i22, 0, null);
                        lVar2.f6119d++;
                        this.f6129m = -1;
                        this.f6130n = 0;
                        this.f6131o = 0;
                        this.f6132p = 0;
                        return 0;
                    }
                    if (i12 != 3) {
                        throw new IllegalStateException();
                    }
                    p pVar = this.f6124f;
                    ArrayList arrayList2 = pVar.f6144a;
                    int i27 = pVar.f6145b;
                    if (i27 != 0) {
                        if (i27 != 1) {
                            int i28 = 8;
                            short s10 = 2816;
                            short s11 = 2192;
                            if (i27 == 2) {
                                long length = kVar.getLength();
                                int i29 = pVar.c - 20;
                                w wVar4 = new w(i29);
                                kVar.readFully(wVar4.f646b, 0, i29);
                                int i30 = 0;
                                while (i30 < i29 / 12) {
                                    wVar4.B(i14);
                                    byte[] bArr2 = wVar4.f646b;
                                    int i31 = wVar4.c;
                                    int i32 = i14;
                                    int i33 = i31 + 1;
                                    wVar4.c = i33;
                                    int i34 = bArr2[i31] & 255;
                                    wVar4.c = i31 + 2;
                                    short s12 = (short) (((bArr2[i33] & 255) << 8) | i34);
                                    if (s12 != s11 && s12 != s10) {
                                        if (s12 != 2817) {
                                            if (s12 != 2819 && s12 != 2820) {
                                                wVar4.B(i28);
                                            }
                                            i30++;
                                            i14 = i32;
                                            s11 = 2192;
                                            s10 = 2816;
                                            i28 = 8;
                                        }
                                        arrayList2.add(new o((length - ((long) pVar.c)) - ((long) wVar4.h()), wVar4.h()));
                                        i30++;
                                        i14 = i32;
                                        s11 = 2192;
                                        s10 = 2816;
                                        i28 = 8;
                                    }
                                    arrayList2.add(new o((length - ((long) pVar.c)) - ((long) wVar4.h()), wVar4.h()));
                                    i30++;
                                    i14 = i32;
                                    s11 = 2192;
                                    s10 = 2816;
                                    i28 = 8;
                                }
                                if (arrayList2.isEmpty()) {
                                    mVar.f4469a = 0L;
                                } else {
                                    pVar.f6145b = 3;
                                    mVar.f4469a = ((o) arrayList2.get(0)).f6140a;
                                }
                            } else {
                                if (i27 != 3) {
                                    throw new IllegalStateException();
                                }
                                long position2 = kVar.getPosition();
                                int length2 = (int) ((kVar.getLength() - kVar.getPosition()) - ((long) pVar.c));
                                w wVar5 = new w(length2);
                                kVar.readFully(wVar5.f646b, 0, length2);
                                int i35 = 0;
                                while (i35 < arrayList2.size()) {
                                    o oVar = (o) arrayList2.get(i35);
                                    wVar5.A((int) (oVar.f6140a - position2));
                                    wVar5.B(i13);
                                    int iH = wVar5.h();
                                    Charset charset = com.google.common.base.h.c;
                                    String strO = wVar5.o(iH, charset);
                                    switch (strO.hashCode()) {
                                        case -1711564334:
                                            if (strO.equals("SlowMotion_Data")) {
                                                b10 = 0;
                                            }
                                            switch (b10) {
                                                case 0:
                                                    c = 2192;
                                                    break;
                                                case 1:
                                                    c = 2819;
                                                    break;
                                                case 2:
                                                    c = 2816;
                                                    break;
                                                case 3:
                                                    c = 2820;
                                                    break;
                                                case 4:
                                                    c = 2817;
                                                    break;
                                                default:
                                                    throw ParserException.createForMalformedContainer("Invalid SEF name", null);
                                            }
                                            i10 = oVar.f6141b - (iH + 8);
                                            if (c != 2192) {
                                                arrayList = new ArrayList();
                                                listA = p.f6143e.A(wVar5.o(i10, charset));
                                                for (i11 = 0; i11 < listA.size(); i11++) {
                                                    listA2 = p.f6142d.A((CharSequence) listA.get(i11));
                                                    if (listA2.size() == 3) {
                                                        throw ParserException.createForMalformedContainer(null, null);
                                                    }
                                                    try {
                                                        arrayList.add(new p124j4.c(Long.parseLong((String) listA2.get(0)), Long.parseLong((String) listA2.get(1)), 1 << (Integer.parseInt((String) listA2.get(2)) - 1)));
                                                    } catch (NumberFormatException e10) {
                                                        throw ParserException.createForMalformedContainer(null, e10);
                                                    }
                                                }
                                                this.f6125g.add(new p124j4.d(arrayList));
                                            } else if (c != 2816 && c != 2817 && c != 2819 && c != 2820) {
                                                throw new IllegalStateException();
                                            }
                                            i35++;
                                            i13 = 4;
                                            break;
                                        case -1332107749:
                                            if (strO.equals("Super_SlowMotion_Edit_Data")) {
                                                b10 = 1;
                                            }
                                            switch (b10) {
                                                case 0:
                                                    c = 2192;
                                                    break;
                                                case 1:
                                                    c = 2819;
                                                    break;
                                                case 2:
                                                    c = 2816;
                                                    break;
                                                case 3:
                                                    c = 2820;
                                                    break;
                                                case 4:
                                                    c = 2817;
                                                    break;
                                                default:
                                                    throw ParserException.createForMalformedContainer("Invalid SEF name", null);
                                            }
                                            i10 = oVar.f6141b - (iH + 8);
                                            if (c != 2192) {
                                                arrayList = new ArrayList();
                                                listA = p.f6143e.A(wVar5.o(i10, charset));
                                                while (i11 < listA.size()) {
                                                    listA2 = p.f6142d.A((CharSequence) listA.get(i11));
                                                    if (listA2.size() == 3) {
                                                        throw ParserException.createForMalformedContainer(null, null);
                                                    }
                                                    arrayList.add(new p124j4.c(Long.parseLong((String) listA2.get(0)), Long.parseLong((String) listA2.get(1)), 1 << (Integer.parseInt((String) listA2.get(2)) - 1)));
                                                }
                                                this.f6125g.add(new p124j4.d(arrayList));
                                            } else if (c != 2816) {
                                                continue;
                                            }
                                            i35++;
                                            i13 = 4;
                                            break;
                                        case -1251387154:
                                            if (strO.equals("Super_SlowMotion_Data")) {
                                                b10 = 2;
                                            }
                                            switch (b10) {
                                                case 0:
                                                    c = 2192;
                                                    break;
                                                case 1:
                                                    c = 2819;
                                                    break;
                                                case 2:
                                                    c = 2816;
                                                    break;
                                                case 3:
                                                    c = 2820;
                                                    break;
                                                case 4:
                                                    c = 2817;
                                                    break;
                                                default:
                                                    throw ParserException.createForMalformedContainer("Invalid SEF name", null);
                                            }
                                            i10 = oVar.f6141b - (iH + 8);
                                            if (c != 2192) {
                                                arrayList = new ArrayList();
                                                listA = p.f6143e.A(wVar5.o(i10, charset));
                                                while (i11 < listA.size()) {
                                                    listA2 = p.f6142d.A((CharSequence) listA.get(i11));
                                                    if (listA2.size() == 3) {
                                                        throw ParserException.createForMalformedContainer(null, null);
                                                    }
                                                    arrayList.add(new p124j4.c(Long.parseLong((String) listA2.get(0)), Long.parseLong((String) listA2.get(1)), 1 << (Integer.parseInt((String) listA2.get(2)) - 1)));
                                                }
                                                this.f6125g.add(new p124j4.d(arrayList));
                                            } else if (c != 2816) {
                                                continue;
                                            }
                                            i35++;
                                            i13 = 4;
                                            break;
                                        case -830665521:
                                            if (strO.equals("Super_SlowMotion_Deflickering_On")) {
                                                b10 = 3;
                                            }
                                            switch (b10) {
                                                case 0:
                                                    c = 2192;
                                                    break;
                                                case 1:
                                                    c = 2819;
                                                    break;
                                                case 2:
                                                    c = 2816;
                                                    break;
                                                case 3:
                                                    c = 2820;
                                                    break;
                                                case 4:
                                                    c = 2817;
                                                    break;
                                                default:
                                                    throw ParserException.createForMalformedContainer("Invalid SEF name", null);
                                            }
                                            i10 = oVar.f6141b - (iH + 8);
                                            if (c != 2192) {
                                                arrayList = new ArrayList();
                                                listA = p.f6143e.A(wVar5.o(i10, charset));
                                                while (i11 < listA.size()) {
                                                    listA2 = p.f6142d.A((CharSequence) listA.get(i11));
                                                    if (listA2.size() == 3) {
                                                        throw ParserException.createForMalformedContainer(null, null);
                                                    }
                                                    arrayList.add(new p124j4.c(Long.parseLong((String) listA2.get(0)), Long.parseLong((String) listA2.get(1)), 1 << (Integer.parseInt((String) listA2.get(2)) - 1)));
                                                }
                                                this.f6125g.add(new p124j4.d(arrayList));
                                            } else if (c != 2816) {
                                                continue;
                                            }
                                            i35++;
                                            i13 = 4;
                                            break;
                                        case 1760745220:
                                            if (strO.equals("Super_SlowMotion_BGM")) {
                                                b10 = 4;
                                            }
                                            switch (b10) {
                                                case 0:
                                                    c = 2192;
                                                    break;
                                                case 1:
                                                    c = 2819;
                                                    break;
                                                case 2:
                                                    c = 2816;
                                                    break;
                                                case 3:
                                                    c = 2820;
                                                    break;
                                                case 4:
                                                    c = 2817;
                                                    break;
                                                default:
                                                    throw ParserException.createForMalformedContainer("Invalid SEF name", null);
                                            }
                                            i10 = oVar.f6141b - (iH + 8);
                                            if (c != 2192) {
                                                arrayList = new ArrayList();
                                                listA = p.f6143e.A(wVar5.o(i10, charset));
                                                while (i11 < listA.size()) {
                                                    listA2 = p.f6142d.A((CharSequence) listA.get(i11));
                                                    if (listA2.size() == 3) {
                                                        throw ParserException.createForMalformedContainer(null, null);
                                                    }
                                                    arrayList.add(new p124j4.c(Long.parseLong((String) listA2.get(0)), Long.parseLong((String) listA2.get(1)), 1 << (Integer.parseInt((String) listA2.get(2)) - 1)));
                                                }
                                                this.f6125g.add(new p124j4.d(arrayList));
                                            } else if (c != 2816) {
                                                continue;
                                            }
                                            i35++;
                                            i13 = 4;
                                            break;
                                    }
                                    b10 = -1;
                                    switch (b10) {
                                        case 0:
                                            c = 2192;
                                            break;
                                        case 1:
                                            c = 2819;
                                            break;
                                        case 2:
                                            c = 2816;
                                            break;
                                        case 3:
                                            c = 2820;
                                            break;
                                        case 4:
                                            c = 2817;
                                            break;
                                        default:
                                            throw ParserException.createForMalformedContainer("Invalid SEF name", null);
                                    }
                                    i10 = oVar.f6141b - (iH + 8);
                                    if (c != 2192) {
                                        arrayList = new ArrayList();
                                        listA = p.f6143e.A(wVar5.o(i10, charset));
                                        while (i11 < listA.size()) {
                                            listA2 = p.f6142d.A((CharSequence) listA.get(i11));
                                            if (listA2.size() == 3) {
                                                throw ParserException.createForMalformedContainer(null, null);
                                            }
                                            arrayList.add(new p124j4.c(Long.parseLong((String) listA2.get(0)), Long.parseLong((String) listA2.get(1)), 1 << (Integer.parseInt((String) listA2.get(2)) - 1)));
                                        }
                                        this.f6125g.add(new p124j4.d(arrayList));
                                    } else if (c != 2816) {
                                        continue;
                                    }
                                    i35++;
                                    i13 = 4;
                                }
                                mVar.f4469a = 0L;
                            }
                        } else {
                            w wVar6 = new w(8);
                            kVar.readFully(wVar6.f646b, 0, 8);
                            pVar.c = wVar6.h() + 8;
                            if (wVar6.f() != 1397048916) {
                                mVar.f4469a = 0L;
                            } else {
                                mVar.f4469a = kVar.getPosition() - ((long) (pVar.c - 12));
                                pVar.f6145b = 2;
                            }
                        }
                        i3 = 1;
                    } else {
                        long length3 = kVar.getLength();
                        mVar.f4469a = (length3 == -1 || length3 < 8) ? 0L : length3 - 8;
                        i3 = 1;
                        pVar.f6145b = 1;
                    }
                    if (mVar.f4469a != 0) {
                        return i3;
                    }
                    this.f6126h = 0;
                    this.k = 0;
                    return i3;
                }
                long j14 = this.j - ((long) this.k);
                long position3 = kVar.getPosition() + j14;
                w wVar7 = this.f6128l;
                if (wVar7 != null) {
                    kVar.readFully(wVar7.f646b, this.k, (int) j14);
                    if (this.f6127i == 1718909296) {
                        wVar7.A(8);
                        int iF2 = wVar7.f();
                        int i36 = iF2 != 1751476579 ? iF2 != 1903435808 ? 0 : 1 : 2;
                        if (i36 == 0) {
                            wVar7.B(4);
                            do {
                                if (wVar7.b() <= 0) {
                                    i36 = 0;
                                    break;
                                }
                                int iF3 = wVar7.f();
                                i36 = iF3 != 1751476579 ? iF3 != 1903435808 ? 0 : 1 : 2;
                            } while (i36 == 0);
                        }
                        this.f6138v = i36;
                    } else if (!arrayDeque.isEmpty()) {
                        ((a) arrayDeque.peek()).f6058d.add(new b(this.f6127i, wVar7));
                    }
                } else {
                    if (j14 < 262144) {
                        kVar.m((int) j14);
                    } else {
                        mVar.f4469a = kVar.getPosition() + j14;
                        z10 = true;
                    }
                    j(position3);
                    if (z10 && this.f6126h != 2) {
                        return 1;
                    }
                }
                z10 = false;
                j(position3);
                if (z10) {
                    continue;
                }
            } else {
                int i37 = this.k;
                w wVar8 = this.f6122d;
                if (i37 == 0) {
                    if (!kVar.g(wVar8.f646b, 0, 8, true)) {
                        return -1;
                    }
                    this.k = 8;
                    wVar8.A(0);
                    this.j = wVar8.r();
                    this.f6127i = wVar8.f();
                }
                long j15 = this.j;
                if (j15 == 1) {
                    kVar.readFully(wVar8.f646b, 8, 8);
                    this.k += 8;
                    this.j = wVar8.u();
                } else if (j15 == 0) {
                    long length4 = kVar.getLength();
                    if (length4 == -1 && (aVar = (a) arrayDeque.peek()) != null) {
                        length4 = aVar.c;
                    }
                    if (length4 != -1) {
                        this.j = (length4 - kVar.getPosition()) + ((long) this.k);
                    }
                }
                long j16 = this.j;
                int i38 = this.k;
                if (j16 < i38) {
                    throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
                }
                int i39 = this.f6127i;
                if (i39 == 1836019574 || i39 == 1953653099 || i39 == 1835297121 || i39 == 1835626086 || i39 == 1937007212 || i39 == 1701082227 || i39 == 1835365473) {
                    long position4 = kVar.getPosition();
                    long j17 = this.j;
                    long j18 = this.k;
                    long j19 = (position4 + j17) - j18;
                    if (j17 != j18 && this.f6127i == 1835365473) {
                        wVar.x(8);
                        kVar.a(0, 8, wVar.f646b);
                        byte[] bArr3 = f.f6073a;
                        int i40 = wVar.c;
                        wVar.B(4);
                        if (wVar.f() != 1751411826) {
                            i40 += 4;
                        }
                        wVar.A(i40);
                        kVar.m(wVar.c);
                        kVar.f();
                    }
                    arrayDeque.push(new a(this.f6127i, j19));
                    if (this.j == this.k) {
                        j(j19);
                    } else {
                        this.f6126h = 0;
                        this.k = 0;
                    }
                } else if (i39 == 1835296868 || i39 == 1836476516 || i39 == 1751411826 || i39 == 1937011556 || i39 == 1937011827 || i39 == 1937011571 || i39 == 1668576371 || i39 == 1701606260 || i39 == 1937011555 || i39 == 1937011578 || i39 == 1937013298 || i39 == 1937007471 || i39 == 1668232756 || i39 == 1953196132 || i39 == 1718909296 || i39 == 1969517665 || i39 == 1801812339 || i39 == 1768715124) {
                    AbstractC0166a.i(i38 == 8);
                    AbstractC0166a.i(this.j <= 2147483647L);
                    w wVar9 = new w((int) this.j);
                    System.arraycopy(wVar8.f646b, 0, wVar9.f646b, 0, 8);
                    this.f6128l = wVar9;
                    this.f6126h = 1;
                } else {
                    long position5 = kVar.getPosition();
                    long j20 = this.k;
                    long j21 = position5 - j20;
                    if (this.f6127i == 1836086884) {
                        new p124j4.b(0L, j21, -9223372036854775807L, j21 + j20, this.j - j20);
                    }
                    this.f6128l = null;
                    this.f6126h = 1;
                }
            }
        }
    }

    @Override // R3.s
    public final long i() {
        return this.f6137u;
    }

    /* JADX WARN: Code duplicated, block: B:159:0x02ae A[Catch: all -> 0x00fc, TryCatch #0 {all -> 0x00fc, blocks: (B:38:0x00c4, B:40:0x00ca, B:42:0x00d0, B:45:0x00d8, B:46:0x00df, B:51:0x00f5, B:56:0x0104, B:59:0x0110, B:62:0x011e, B:65:0x012b, B:68:0x0135, B:71:0x0141, B:74:0x014d, B:77:0x0159, B:80:0x0165, B:83:0x0172, B:86:0x017f, B:89:0x018d, B:92:0x019c, B:95:0x01a9, B:99:0x01ba, B:101:0x01be, B:103:0x01d3, B:106:0x01df, B:110:0x01ee, B:118:0x0204, B:157:0x029e, B:159:0x02ae, B:161:0x02b9, B:160:0x02b3, B:125:0x022e, B:138:0x0250, B:141:0x025c, B:144:0x0268, B:147:0x0274, B:150:0x0280, B:153:0x028c, B:156:0x0296, B:163:0x02c1, B:164:0x02c9), top: B:330:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x02b3 A[Catch: all -> 0x00fc, TryCatch #0 {all -> 0x00fc, blocks: (B:38:0x00c4, B:40:0x00ca, B:42:0x00d0, B:45:0x00d8, B:46:0x00df, B:51:0x00f5, B:56:0x0104, B:59:0x0110, B:62:0x011e, B:65:0x012b, B:68:0x0135, B:71:0x0141, B:74:0x014d, B:77:0x0159, B:80:0x0165, B:83:0x0172, B:86:0x017f, B:89:0x018d, B:92:0x019c, B:95:0x01a9, B:99:0x01ba, B:101:0x01be, B:103:0x01d3, B:106:0x01df, B:110:0x01ee, B:118:0x0204, B:157:0x029e, B:159:0x02ae, B:161:0x02b9, B:160:0x02b3, B:125:0x022e, B:138:0x0250, B:141:0x025c, B:144:0x0268, B:147:0x0274, B:150:0x0280, B:153:0x028c, B:156:0x0296, B:163:0x02c1, B:164:0x02c9), top: B:330:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:238:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:271:0x0568 A[PHI: r0
  0x0568: PHI (r0v11 d4.c) = (r0v4 d4.c), (r0v4 d4.c), (r0v6 d4.c), (r0v4 d4.c) binds: [B:273:0x056c, B:274:0x056e, B:371:0x0568, B:269:0x0561] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d5  */
    public final void j(long j) {
        ArrayDeque arrayDeque;
        int i3;
        p044d4.c cVar;
        p044d4.c cVar2;
        p044d4.c cVar3;
        a aVar;
        R3.p pVar;
        p044d4.c cVar4;
        int i10;
        p044d4.c cVar5;
        int i11;
        int i12;
        p044d4.c cVar6;
        a aVar2;
        p124j4.a aVar3;
        ArrayDeque arrayDeque2;
        int i13;
        ArrayDeque arrayDeque3;
        int i14;
        Parcelable parcelableE;
        String strValueOf;
        String str;
        String str2;
        while (true) {
            ArrayDeque arrayDeque4 = this.f6123e;
            if (arrayDeque4.isEmpty() || ((a) arrayDeque4.peek()).c != j) {
                break;
            }
            a aVar4 = (a) arrayDeque4.pop();
            if (aVar4.f3874b == 1836019574) {
                ArrayList arrayList = new ArrayList();
                boolean z10 = this.f6138v == 1;
                R3.p pVar2 = new R3.p();
                b bVarL = aVar4.l(1969517665);
                int i15 = 1751411826;
                int i16 = 4;
                int i17 = 1768715124;
                int i18 = 1835365473;
                int i19 = 8;
                if (bVarL != null) {
                    byte[] bArr = f.f6073a;
                    w wVar = bVarL.c;
                    wVar.A(8);
                    p044d4.c cVar7 = null;
                    p044d4.c cVar8 = null;
                    while (wVar.b() >= i19) {
                        int i20 = wVar.c;
                        int iF = wVar.f();
                        int iF2 = wVar.f();
                        if (iF2 == i18) {
                            wVar.A(i20);
                            int i21 = i20 + iF;
                            wVar.B(i19);
                            int i22 = wVar.c;
                            wVar.B(i16);
                            if (wVar.f() != i15) {
                                i22 += 4;
                            }
                            wVar.A(i22);
                            while (true) {
                                int i23 = wVar.c;
                                if (i23 < i21) {
                                    int iF3 = wVar.f();
                                    if (wVar.f() == i17) {
                                        wVar.A(i23);
                                        int i24 = i23 + iF3;
                                        wVar.B(i19);
                                        ArrayList arrayList2 = new ArrayList();
                                        while (true) {
                                            int i25 = wVar.c;
                                            if (i25 >= i24) {
                                                break;
                                            }
                                            int iF4 = wVar.f() + i25;
                                            int iF5 = wVar.f();
                                            int i26 = i19;
                                            int i27 = (iF5 >> 24) & 255;
                                            if (i27 == 169 || i27 == 253) {
                                                arrayDeque3 = arrayDeque4;
                                                i14 = i24;
                                                int i28 = 16777215 & iF5;
                                                if (i28 == 6516084) {
                                                    parcelableE = k.a(iF5, wVar);
                                                } else if (i28 == 7233901 || i28 == 7631467) {
                                                    parcelableE = k.e(iF5, wVar, "TIT2");
                                                } else if (i28 == 6516589 || i28 == 7828084) {
                                                    parcelableE = k.e(iF5, wVar, "TCOM");
                                                } else if (i28 == 6578553) {
                                                    parcelableE = k.e(iF5, wVar, "TDRC");
                                                } else if (i28 == 4280916) {
                                                    parcelableE = k.e(iF5, wVar, "TPE1");
                                                } else if (i28 == 7630703) {
                                                    parcelableE = k.e(iF5, wVar, "TSSE");
                                                } else if (i28 == 6384738) {
                                                    parcelableE = k.e(iF5, wVar, "TALB");
                                                } else if (i28 == 7108978) {
                                                    parcelableE = k.e(iF5, wVar, "USLT");
                                                } else if (i28 == 6776174) {
                                                    parcelableE = k.e(iF5, wVar, "TCON");
                                                } else if (i28 == 6779504) {
                                                    parcelableE = k.e(iF5, wVar, "TIT1");
                                                } else {
                                                    strValueOf = String.valueOf(O3.a.a(iF5));
                                                    if (strValueOf.length() != 0) {
                                                        str = "Skipped unknown metadata entry: ".concat(strValueOf);
                                                    } else {
                                                        str = new String("Skipped unknown metadata entry: ");
                                                    }
                                                    Log.d("MetadataUtil", str);
                                                    wVar.A(iF4);
                                                    parcelableE = null;
                                                }
                                                wVar.A(iF4);
                                            } else {
                                                if (iF5 == 1735291493) {
                                                    try {
                                                        int iG = k.g(wVar);
                                                        if (iG > 0) {
                                                            String[] strArr = k.f6115a;
                                                            if (iG <= 192) {
                                                                str2 = strArr[iG - 1];
                                                            } else {
                                                                str2 = null;
                                                            }
                                                        } else {
                                                            str2 = null;
                                                        }
                                                        if (str2 != null) {
                                                            parcelableE = new p111i4.m("TCON", null, str2);
                                                        } else {
                                                            Log.w("MetadataUtil", "Failed to parse standard genre code");
                                                            parcelableE = null;
                                                        }
                                                    } catch (Throwable th) {
                                                        wVar.A(iF4);
                                                        throw th;
                                                    }
                                                } else if (iF5 == 1684632427) {
                                                    parcelableE = k.c(iF5, wVar, "TPOS");
                                                } else if (iF5 == 1953655662) {
                                                    parcelableE = k.c(iF5, wVar, "TRCK");
                                                } else if (iF5 == 1953329263) {
                                                    parcelableE = k.f(iF5, "TBPM", wVar, true, false);
                                                } else if (iF5 == 1668311404) {
                                                    parcelableE = k.f(iF5, "TCMP", wVar, true, true);
                                                } else if (iF5 == 1668249202) {
                                                    parcelableE = k.b(wVar);
                                                } else if (iF5 == 1631670868) {
                                                    parcelableE = k.e(iF5, wVar, "TPE2");
                                                } else if (iF5 == 1936682605) {
                                                    parcelableE = k.e(iF5, wVar, "TSOT");
                                                } else if (iF5 == 1936679276) {
                                                    parcelableE = k.e(iF5, wVar, "TSO2");
                                                } else if (iF5 == 1936679282) {
                                                    parcelableE = k.e(iF5, wVar, "TSOA");
                                                } else if (iF5 == 1936679265) {
                                                    parcelableE = k.e(iF5, wVar, "TSOP");
                                                } else if (iF5 == 1936679791) {
                                                    parcelableE = k.e(iF5, wVar, "TSOC");
                                                } else if (iF5 == 1920233063) {
                                                    parcelableE = k.f(iF5, "ITUNESADVISORY", wVar, false, false);
                                                } else if (iF5 == 1885823344) {
                                                    parcelableE = k.f(iF5, "ITUNESGAPLESS", wVar, false, true);
                                                } else if (iF5 == 1936683886) {
                                                    parcelableE = k.e(iF5, wVar, "TVSHOWSORT");
                                                } else if (iF5 == 1953919848) {
                                                    parcelableE = k.e(iF5, wVar, "TVSHOW");
                                                } else if (iF5 == 757935405) {
                                                    String strN = null;
                                                    String strN2 = null;
                                                    int i29 = -1;
                                                    int i30 = -1;
                                                    while (true) {
                                                        int i31 = wVar.c;
                                                        if (i31 >= iF4) {
                                                            break;
                                                        }
                                                        int iF6 = wVar.f();
                                                        ArrayDeque arrayDeque5 = arrayDeque4;
                                                        int iF7 = wVar.f();
                                                        int i32 = i24;
                                                        wVar.B(4);
                                                        if (iF7 == 1835360622) {
                                                            strN = wVar.n(iF6 - 12);
                                                        } else if (iF7 == 1851878757) {
                                                            strN2 = wVar.n(iF6 - 12);
                                                        } else {
                                                            if (iF7 == 1684108385) {
                                                                i29 = i31;
                                                                i30 = iF6;
                                                            }
                                                            wVar.B(iF6 - 12);
                                                        }
                                                        arrayDeque4 = arrayDeque5;
                                                        i24 = i32;
                                                    }
                                                    arrayDeque3 = arrayDeque4;
                                                    i14 = i24;
                                                    if (strN == null || strN2 == null || i29 == -1) {
                                                        parcelableE = null;
                                                    } else {
                                                        wVar.A(i29);
                                                        wVar.B(16);
                                                        parcelableE = new p111i4.j(strN, strN2, wVar.n(i30 - 16));
                                                    }
                                                    wVar.A(iF4);
                                                } else {
                                                    arrayDeque3 = arrayDeque4;
                                                    i14 = i24;
                                                    strValueOf = String.valueOf(O3.a.a(iF5));
                                                    if (strValueOf.length() != 0) {
                                                        str = "Skipped unknown metadata entry: ".concat(strValueOf);
                                                    } else {
                                                        str = new String("Skipped unknown metadata entry: ");
                                                    }
                                                    Log.d("MetadataUtil", str);
                                                    wVar.A(iF4);
                                                    parcelableE = null;
                                                }
                                                wVar.A(iF4);
                                                arrayDeque3 = arrayDeque4;
                                                i14 = i24;
                                            }
                                            if (parcelableE != null) {
                                                arrayList2.add(parcelableE);
                                            }
                                            i19 = i26;
                                            arrayDeque4 = arrayDeque3;
                                            i24 = i14;
                                        }
                                        arrayDeque2 = arrayDeque4;
                                        i13 = i19;
                                        if (!arrayList2.isEmpty()) {
                                            cVar7 = new p044d4.c(arrayList2);
                                            break;
                                        }
                                    } else {
                                        wVar.A(i23 + iF3);
                                        i17 = 1768715124;
                                    }
                                } else {
                                    arrayDeque2 = arrayDeque4;
                                    i13 = i19;
                                }
                                cVar7 = null;
                                break;
                            }
                        } else {
                            arrayDeque2 = arrayDeque4;
                            i13 = i19;
                            if (iF2 == 1936553057) {
                                wVar.A(i20);
                                int i33 = i20 + iF;
                                wVar.B(12);
                                while (true) {
                                    int i34 = wVar.c;
                                    if (i34 < i33) {
                                        int iF8 = wVar.f();
                                        if (wVar.f() != 1935766900) {
                                            wVar.A(i34 + iF8);
                                        } else if (iF8 >= 14) {
                                            wVar.B(5);
                                            int iQ = wVar.q();
                                            if (iQ == 12 || iQ == 13) {
                                                float f10 = iQ == 12 ? 240.0f : 120.0f;
                                                wVar.B(1);
                                                cVar8 = new p044d4.c(new p124j4.e(f10, wVar.q()));
                                                break;
                                            }
                                        }
                                    }
                                    cVar8 = null;
                                    break;
                                }
                            }
                        }
                        wVar.A(i20 + iF);
                        i19 = i13;
                        arrayDeque4 = arrayDeque2;
                        i18 = 1835365473;
                        i15 = 1751411826;
                        i16 = 4;
                        i17 = 1768715124;
                    }
                    arrayDeque = arrayDeque4;
                    i3 = i19;
                    Pair pairCreate = Pair.create(cVar7, cVar8);
                    cVar2 = (p044d4.c) pairCreate.first;
                    cVar = (p044d4.c) pairCreate.second;
                    if (cVar2 != null) {
                        pVar2.b(cVar2);
                    }
                    i18 = 1835365473;
                } else {
                    arrayDeque = arrayDeque4;
                    i3 = 8;
                    cVar = null;
                    cVar2 = null;
                }
                a aVarK = aVar4.k(i18);
                if (aVarK != null) {
                    byte[] bArr2 = f.f6073a;
                    b bVarL2 = aVarK.l(1751411826);
                    b bVarL3 = aVarK.l(1801812339);
                    b bVarL4 = aVarK.l(1768715124);
                    if (bVarL2 == null || bVarL3 == null || bVarL4 == null) {
                        cVar3 = cVar2;
                        aVar = aVar4;
                        pVar = pVar2;
                        cVar4 = null;
                    } else {
                        w wVar2 = bVarL2.c;
                        wVar2.A(16);
                        if (wVar2.f() != 1835299937) {
                            cVar3 = cVar2;
                            aVar = aVar4;
                            pVar = pVar2;
                        } else {
                            w wVar3 = bVarL3.c;
                            wVar3.A(12);
                            int iF9 = wVar3.f();
                            String[] strArr2 = new String[iF9];
                            for (int i35 = 0; i35 < iF9; i35++) {
                                int iF10 = wVar3.f();
                                wVar3.B(4);
                                strArr2[i35] = wVar3.o(iF10 - 8, com.google.common.base.h.c);
                            }
                            w wVar4 = bVarL4.c;
                            int i36 = i3;
                            wVar4.A(i36);
                            ArrayList arrayList3 = new ArrayList();
                            while (wVar4.b() > i36) {
                                int i37 = wVar4.c;
                                int iF11 = wVar4.f();
                                int iF12 = wVar4.f() - 1;
                                if (iF12 < 0 || iF12 >= iF9) {
                                    cVar6 = cVar2;
                                    aVar2 = aVar4;
                                    pVar2 = pVar2;
                                    androidx.media3.common.d.t(52, iF12, "Skipped metadata with unknown key index: ", "AtomParsers");
                                } else {
                                    String str3 = strArr2[iF12];
                                    int i38 = i37 + iF11;
                                    while (true) {
                                        int i39 = wVar4.c;
                                        if (i39 >= i38) {
                                            cVar6 = cVar2;
                                            aVar2 = aVar4;
                                            aVar3 = null;
                                            break;
                                        }
                                        int iF13 = wVar4.f();
                                        cVar6 = cVar2;
                                        aVar2 = aVar4;
                                        if (wVar4.f() == 1684108385) {
                                            int iF14 = wVar4.f();
                                            int iF15 = wVar4.f();
                                            int i40 = iF13 - 16;
                                            byte[] bArr3 = new byte[i40];
                                            wVar4.e(0, i40, bArr3);
                                            aVar3 = new p124j4.a(iF15, bArr3, str3, iF14);
                                            break;
                                        }
                                        wVar4.A(i39 + iF13);
                                        cVar2 = cVar6;
                                        aVar4 = aVar2;
                                    }
                                    if (aVar3 != null) {
                                        arrayList3.add(aVar3);
                                    }
                                }
                                wVar4.A(i37 + iF11);
                                cVar2 = cVar6;
                                aVar4 = aVar2;
                                pVar2 = pVar2;
                                i36 = 8;
                            }
                            cVar3 = cVar2;
                            aVar = aVar4;
                            pVar = pVar2;
                            if (!arrayList3.isEmpty()) {
                                cVar4 = new p044d4.c(arrayList3);
                            }
                        }
                        cVar4 = null;
                    }
                } else {
                    cVar3 = cVar2;
                    aVar = aVar4;
                    pVar = pVar2;
                    cVar4 = null;
                }
                R3.p pVar3 = pVar;
                ArrayList arrayListE = f.e(aVar, pVar3, -9223372036854775807L, null, false, z10, new Y0.v(2));
                R3.l lVar = this.f6133q;
                lVar.getClass();
                int size = arrayListE.size();
                int size2 = -1;
                int i41 = 0;
                long j2 = -9223372036854775807L;
                while (i41 < size) {
                    t tVar = (t) arrayListE.get(i41);
                    if (tVar.f6174b == 0) {
                        cVar5 = cVar;
                    } else {
                        q qVar = tVar.f6173a;
                        long j3 = qVar.f6149e;
                        int i42 = qVar.f6147b;
                        if (j3 == -9223372036854775807L) {
                            j3 = tVar.f6179h;
                        }
                        long jMax = Math.max(j2, j3);
                        l lVar2 = new l(qVar, tVar, lVar.n(i41, i42));
                        int i43 = tVar.f6176e + 30;
                        C1154x c1154xA = qVar.f6150f.a();
                        c1154xA.f20942l = i43;
                        if (i42 != 2 || j3 <= 0) {
                            i10 = 1;
                        } else {
                            int i44 = tVar.f6174b;
                            i10 = 1;
                            if (i44 > 1) {
                                c1154xA.f20948r = i44 / (j3 / 1000000.0f);
                            }
                        }
                        if (i42 == i10 && (i11 = pVar3.f4481a) != -1 && (i12 = pVar3.f4482b) != -1) {
                            c1154xA.f20930A = i11;
                            c1154xA.f20931B = i12;
                        }
                        ArrayList arrayList4 = this.f6125g;
                        p044d4.c[] cVarArr = {cVar, arrayList4.isEmpty() ? null : new p044d4.c(arrayList4)};
                        p044d4.c cVar9 = new p044d4.c(new p044d4.b[0]);
                        if (i42 != 1) {
                            if (i42 != 2 || cVar4 == null) {
                                cVar5 = cVar;
                                break;
                            }
                            int i45 = 0;
                            while (true) {
                                p044d4.b[] bVarArr = cVar4.f30001a;
                                if (i45 >= bVarArr.length) {
                                    cVar5 = cVar;
                                    break;
                                }
                                p044d4.b bVar = bVarArr[i45];
                                if (bVar instanceof p124j4.a) {
                                    p124j4.a aVar5 = (p124j4.a) bVar;
                                    cVar5 = cVar;
                                    if ("com.android.capture.fps".equals(aVar5.f33433a)) {
                                        cVar9 = new p044d4.c(aVar5);
                                        break;
                                    }
                                } else {
                                    cVar5 = cVar;
                                }
                                i45++;
                                cVar = cVar5;
                            }
                        } else if (cVar3 == null) {
                            cVar5 = cVar;
                            break;
                        } else {
                            cVar5 = cVar;
                            cVar9 = cVar3;
                        }
                        for (int i46 = 0; i46 < 2; i46++) {
                            p044d4.c cVar10 = cVarArr[i46];
                            if (cVar10 != null) {
                                cVar9 = cVar9.a(cVar10.f30001a);
                            }
                        }
                        if (cVar9.f30001a.length > 0) {
                            c1154xA.f20941i = cVar9;
                        }
                        lVar2.c.a(new C1155y(c1154xA));
                        if (i42 == 2 && size2 == -1) {
                            size2 = arrayList.size();
                        }
                        arrayList.add(lVar2);
                        j2 = jMax;
                    }
                    i41++;
                    arrayListE = arrayListE;
                    size = size;
                    cVar = cVar5;
                }
                long j9 = 0;
                this.f6136t = size2;
                this.f6137u = j2;
                l[] lVarArr = (l[]) arrayList.toArray(new l[0]);
                this.f6134r = lVarArr;
                long[][] jArr = new long[lVarArr.length][];
                int[] iArr = new int[lVarArr.length];
                long[] jArr2 = new long[lVarArr.length];
                boolean[] zArr = new boolean[lVarArr.length];
                for (int i47 = 0; i47 < lVarArr.length; i47++) {
                    jArr[i47] = new long[lVarArr[i47].f6118b.f6174b];
                    jArr2[i47] = lVarArr[i47].f6118b.f6177f[0];
                }
                int i48 = 0;
                while (i48 < lVarArr.length) {
                    long j10 = Long.MAX_VALUE;
                    int i49 = -1;
                    for (int i50 = 0; i50 < lVarArr.length; i50++) {
                        if (!zArr[i50]) {
                            long j11 = jArr2[i50];
                            if (j11 <= j10) {
                                i49 = i50;
                                j10 = j11;
                            }
                        }
                    }
                    int i51 = iArr[i49];
                    long[] jArr3 = jArr[i49];
                    jArr3[i51] = j9;
                    t tVar2 = lVarArr[i49].f6118b;
                    j9 += (long) tVar2.f6175d[i51];
                    int i52 = i51 + 1;
                    iArr[i49] = i52;
                    if (i52 < jArr3.length) {
                        jArr2[i49] = tVar2.f6177f[i52];
                    } else {
                        zArr[i49] = true;
                        i48++;
                    }
                }
                this.f6135s = jArr;
                lVar.k();
                lVar.l(this);
                arrayDeque.clear();
                this.f6126h = 2;
            } else if (!arrayDeque4.isEmpty()) {
                ((a) arrayDeque4.peek()).f6059e.add(aVar4);
            }
        }
        if (this.f6126h != 2) {
            this.f6126h = 0;
            this.k = 0;
        }
    }

    @Override // R3.j
    public final void release() {
    }
}
