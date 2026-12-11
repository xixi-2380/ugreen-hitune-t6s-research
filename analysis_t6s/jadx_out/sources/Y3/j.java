package Y3;

import C4.AbstractC0166a;
import C4.G;
import C4.w;
import N3.AbstractC0236a;
import R3.v;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import com.bumptech.glide.load.resource.bitmap.y;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.google.android.exoplayer2.ParserException;
import com.realsil.sdk.bbpro.params.Mmi;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements R3.j {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final byte[] f6088E = {-94, Mmi.AU_MMI_AV_EQ_MODE_DOWN, 79, 82, Mmi.AU_MMI_DEV_FACTORY_RESET_BY_SPP, -101, 79, 20, -94, 68, Mmi.AU_MMI_FORCE_ENTER_PAIR_MODE, 66, Mmi.AU_MMI_RWS_LOAD_CFG, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, -115, -12};

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final C1155y f6089F;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f6093D;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f6098f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final w f6099g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6102l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f6103m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f6104n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f6105o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public w f6106p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f6107q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f6108r;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public i f6112v;
    public int w;
    public int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f6113y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f6114z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f6094a = Collections.unmodifiableList(Collections.EMPTY_LIST);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y f6100h = new y(25);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final w f6101i = new w(16);
    public final w c = new w(AbstractC0166a.c, 0, (byte) 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f6096d = new w(5);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f6097e = new w(0, (byte) 0);
    public final ArrayDeque j = new ArrayDeque();
    public final ArrayDeque k = new ArrayDeque();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray f6095b = new SparseArray();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f6110t = -9223372036854775807L;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f6109s = -9223372036854775807L;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f6111u = -9223372036854775807L;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public R3.l f6090A = R3.l.f4468c1;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public v[] f6091B = new v[0];

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public v[] f6092C = new v[0];

    static {
        C1154x c1154x = new C1154x();
        c1154x.k = "application/x-emsg";
        f6089F = new C1155y(c1154x);
    }

    public j() {
        byte[] bArr = new byte[16];
        this.f6098f = bArr;
        this.f6099g = new w(bArr, 0, (byte) 0);
    }

    public static Q3.d c(List list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i3 = 0; i3 < size; i3++) {
            b bVar = (b) list.get(i3);
            if (bVar.f3874b == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = bVar.c.f646b;
                n nVarD = k.d(bArr);
                UUID uuid = nVarD == null ? null : nVarD.f6139a;
                if (uuid == null) {
                    Log.w("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new Q3.c(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new Q3.d(null, false, (Q3.c[]) arrayList.toArray(new Q3.c[0]));
    }

    public static void d(w wVar, int i3, s sVar) throws ParserException {
        wVar.A(i3 + 8);
        int iF = wVar.f();
        if ((iF & 1) != 0) {
            throw ParserException.createForUnsupportedContainerFeature("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z10 = (iF & 2) != 0;
        int iT = wVar.t();
        if (iT == 0) {
            Arrays.fill(sVar.f6167m, 0, sVar.f6161e, false);
            return;
        }
        int i10 = sVar.f6161e;
        w wVar2 = sVar.f6169o;
        if (iT != i10) {
            StringBuilder sb2 = new StringBuilder(80);
            sb2.append("Senc sample count ");
            sb2.append(iT);
            sb2.append(" is different from fragment sample count");
            sb2.append(i10);
            throw ParserException.createForMalformedContainer(sb2.toString(), null);
        }
        Arrays.fill(sVar.f6167m, 0, iT, z10);
        wVar2.x(wVar.b());
        sVar.f6166l = true;
        sVar.f6170p = true;
        wVar.e(0, wVar2.f647d, wVar2.f646b);
        wVar2.A(0);
        sVar.f6170p = false;
    }

    @Override // R3.j
    public final void a(R3.l lVar) {
        this.f6090A = lVar;
        int i3 = 0;
        this.f6102l = 0;
        this.f6105o = 0;
        v[] vVarArr = new v[2];
        this.f6091B = vVarArr;
        v[] vVarArr2 = (v[]) G.s(vVarArr, 0);
        this.f6091B = vVarArr2;
        for (v vVar : vVarArr2) {
            vVar.a(f6089F);
        }
        List list = this.f6094a;
        this.f6092C = new v[list.size()];
        int i10 = 100;
        while (i3 < this.f6092C.length) {
            int i11 = i10 + 1;
            v vVarN = this.f6090A.n(i10, 3);
            vVarN.a((C1155y) list.get(i3));
            this.f6092C[i3] = vVarN;
            i3++;
            i10 = i11;
        }
    }

    @Override // R3.j
    public final void b(long j, long j2) {
        SparseArray sparseArray = this.f6095b;
        int size = sparseArray.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((i) sparseArray.valueAt(i3)).d();
        }
        this.k.clear();
        this.f6108r = 0;
        this.f6109s = j2;
        this.j.clear();
        this.f6102l = 0;
        this.f6105o = 0;
    }

    /* JADX WARN: Code duplicated, block: B:235:0x0595  */
    public final void e(long j) throws ParserException {
        g gVar;
        g gVar2;
        int i3;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i10;
        int i11;
        int i12;
        boolean z10;
        int i13;
        while (true) {
            ArrayDeque arrayDeque = this.j;
            if (arrayDeque.isEmpty() || ((a) arrayDeque.peek()).c != j) {
                break;
            }
            a aVar = (a) arrayDeque.pop();
            int i14 = aVar.f3874b;
            ArrayList arrayList3 = aVar.f6059e;
            ArrayList arrayList4 = aVar.f6058d;
            int i15 = 1;
            int i16 = 12;
            SparseArray sparseArray = this.f6095b;
            if (i14 == 1836019574) {
                Q3.d dVarC = c(arrayList4);
                a aVarK = aVar.k(1836475768);
                aVarK.getClass();
                SparseArray sparseArray2 = new SparseArray();
                ArrayList arrayList5 = aVarK.f6058d;
                int size = arrayList5.size();
                long jR = -9223372036854775807L;
                int i17 = 0;
                while (i17 < size) {
                    b bVar = (b) arrayList5.get(i17);
                    int i18 = bVar.f3874b;
                    w wVar = bVar.c;
                    if (i18 == 1953654136) {
                        wVar.A(i16);
                        Pair pairCreate = Pair.create(Integer.valueOf(wVar.f()), new g(wVar.f() - i15, wVar.f(), wVar.f(), wVar.f()));
                        sparseArray2.put(((Integer) pairCreate.first).intValue(), (g) pairCreate.second);
                    } else if (i18 == 1835362404) {
                        wVar.A(8);
                        jR = O3.a.j(wVar.f()) == 0 ? wVar.r() : wVar.u();
                    }
                    i17++;
                    i16 = 12;
                    i15 = 1;
                }
                ArrayList arrayListE = f.e(aVar, new R3.p(), jR, dVarC, false, false, new D4.k(this, 7));
                int size2 = arrayListE.size();
                if (sparseArray.size() == 0) {
                    for (int i19 = 0; i19 < size2; i19++) {
                        t tVar = (t) arrayListE.get(i19);
                        q qVar = tVar.f6173a;
                        R3.l lVar = this.f6090A;
                        int i20 = qVar.f6147b;
                        int i21 = qVar.f6146a;
                        v vVarN = lVar.n(i19, i20);
                        if (sparseArray2.size() == 1) {
                            gVar = (g) sparseArray2.valueAt(0);
                        } else {
                            gVar = (g) sparseArray2.get(i21);
                            gVar.getClass();
                        }
                        sparseArray.put(i21, new i(vVarN, tVar, gVar));
                        this.f6110t = Math.max(this.f6110t, qVar.f6149e);
                    }
                    this.f6090A.k();
                } else {
                    AbstractC0166a.i(sparseArray.size() == size2);
                    for (int i22 = 0; i22 < size2; i22++) {
                        t tVar2 = (t) arrayListE.get(i22);
                        q qVar2 = tVar2.f6173a;
                        i iVar = (i) sparseArray.get(qVar2.f6146a);
                        int i23 = qVar2.f6146a;
                        if (sparseArray2.size() == 1) {
                            gVar2 = (g) sparseArray2.valueAt(0);
                        } else {
                            gVar2 = (g) sparseArray2.get(i23);
                            gVar2.getClass();
                        }
                        iVar.f6081d = tVar2;
                        iVar.f6082e = gVar2;
                        iVar.f6079a.a(tVar2.f6173a.f6150f);
                        iVar.d();
                    }
                }
            } else if (i14 == 1836019558) {
                int size3 = arrayList3.size();
                int i24 = 0;
                while (i24 < size3) {
                    a aVar2 = (a) arrayList3.get(i24);
                    if (aVar2.f3874b == 1953653094) {
                        b bVarL = aVar2.l(1952868452);
                        ArrayList arrayList6 = aVar2.f6058d;
                        bVarL.getClass();
                        w wVar2 = bVarL.c;
                        wVar2.A(8);
                        int iF = wVar2.f();
                        i iVar2 = (i) sparseArray.get(wVar2.f());
                        if (iVar2 == null) {
                            iVar2 = null;
                        } else {
                            s sVar = iVar2.f6080b;
                            if ((iF & 1) != 0) {
                                long jU = wVar2.u();
                                sVar.f6159b = jU;
                                sVar.c = jU;
                            }
                            g gVar3 = iVar2.f6082e;
                            sVar.f6158a = new g((iF & 2) != 0 ? wVar2.f() - 1 : gVar3.f6074a, (iF & 8) != 0 ? wVar2.f() : gVar3.f6075b, (iF & 16) != 0 ? wVar2.f() : gVar3.c, (iF & 32) != 0 ? wVar2.f() : gVar3.f6076d);
                        }
                        if (iVar2 != null) {
                            s sVar2 = iVar2.f6080b;
                            long j2 = sVar2.f6171q;
                            boolean z11 = sVar2.f6172r;
                            iVar2.d();
                            iVar2.f6087l = true;
                            b bVarL2 = aVar2.l(1952867444);
                            if (bVarL2 != null) {
                                w wVar3 = bVarL2.c;
                                wVar3.A(8);
                                sVar2.f6171q = O3.a.j(wVar3.f()) == 1 ? wVar3.u() : wVar3.r();
                                sVar2.f6172r = true;
                            } else {
                                sVar2.f6171q = j2;
                                sVar2.f6172r = z11;
                            }
                            int size4 = arrayList6.size();
                            int i25 = 0;
                            int i26 = 0;
                            int i27 = 0;
                            while (true) {
                                i11 = 1953658222;
                                if (i25 >= size4) {
                                    break;
                                }
                                b bVar2 = (b) arrayList6.get(i25);
                                int i28 = size3;
                                if (bVar2.f3874b == 1953658222) {
                                    w wVar4 = bVar2.c;
                                    wVar4.A(12);
                                    int iT = wVar4.t();
                                    if (iT > 0) {
                                        i27 += iT;
                                        i26++;
                                    }
                                }
                                i25++;
                                size3 = i28;
                            }
                            i3 = size3;
                            iVar2.f6085h = 0;
                            iVar2.f6084g = 0;
                            iVar2.f6083f = 0;
                            sVar2.f6160d = i26;
                            sVar2.f6161e = i27;
                            if (sVar2.f6163g.length < i26) {
                                sVar2.f6162f = new long[i26];
                                sVar2.f6163g = new int[i26];
                            }
                            if (sVar2.f6164h.length < i27) {
                                int i29 = (i27 * 125) / 100;
                                sVar2.f6164h = new int[i29];
                                sVar2.f6165i = new int[i29];
                                sVar2.j = new long[i29];
                                sVar2.k = new boolean[i29];
                                sVar2.f6167m = new boolean[i29];
                            }
                            int i30 = 0;
                            int i31 = 0;
                            int i32 = 0;
                            while (true) {
                                long jU2 = 0;
                                if (i30 >= size4) {
                                    arrayList = arrayList3;
                                    arrayList2 = arrayList4;
                                    i10 = i24;
                                    q qVar3 = iVar2.f6081d.f6173a;
                                    g gVar4 = sVar2.f6158a;
                                    gVar4.getClass();
                                    r rVar = qVar3.k[gVar4.f6074a];
                                    b bVarL3 = aVar2.l(1935763834);
                                    if (bVarL3 != null) {
                                        rVar.getClass();
                                        w wVar5 = bVarL3.c;
                                        int i33 = rVar.f6156d;
                                        wVar5.A(8);
                                        if ((wVar5.f() & 1) == 1) {
                                            wVar5.B(8);
                                        }
                                        int iQ = wVar5.q();
                                        int iT2 = wVar5.t();
                                        int i34 = sVar2.f6161e;
                                        if (iT2 > i34) {
                                            StringBuilder sb2 = new StringBuilder(78);
                                            sb2.append("Saiz sample count ");
                                            sb2.append(iT2);
                                            sb2.append(" is greater than fragment sample count");
                                            sb2.append(i34);
                                            throw ParserException.createForMalformedContainer(sb2.toString(), null);
                                        }
                                        if (iQ == 0) {
                                            boolean[] zArr = sVar2.f6167m;
                                            i12 = 0;
                                            for (int i35 = 0; i35 < iT2; i35++) {
                                                int iQ2 = wVar5.q();
                                                i12 += iQ2;
                                                zArr[i35] = iQ2 > i33;
                                            }
                                            z10 = false;
                                        } else {
                                            boolean z12 = iQ > i33;
                                            i12 = iQ * iT2;
                                            z10 = false;
                                            Arrays.fill(sVar2.f6167m, 0, iT2, z12);
                                        }
                                        Arrays.fill(sVar2.f6167m, iT2, sVar2.f6161e, z10);
                                        if (i12 > 0) {
                                            sVar2.f6169o.x(i12);
                                            sVar2.f6166l = true;
                                            sVar2.f6170p = true;
                                        }
                                    }
                                    b bVarL4 = aVar2.l(1935763823);
                                    if (bVarL4 != null) {
                                        w wVar6 = bVarL4.c;
                                        wVar6.A(8);
                                        int iF2 = wVar6.f();
                                        if ((iF2 & 1) == 1) {
                                            wVar6.B(8);
                                        }
                                        int iT3 = wVar6.t();
                                        if (iT3 != 1) {
                                            StringBuilder sb3 = new StringBuilder(40);
                                            sb3.append("Unexpected saio entry count: ");
                                            sb3.append(iT3);
                                            throw ParserException.createForMalformedContainer(sb3.toString(), null);
                                        }
                                        sVar2.c += O3.a.j(iF2) == 0 ? wVar6.r() : wVar6.u();
                                    }
                                    byte[] bArr = null;
                                    b bVarL5 = aVar2.l(1936027235);
                                    if (bVarL5 != null) {
                                        d(bVarL5.c, 0, sVar2);
                                    }
                                    String str = rVar != null ? rVar.f6155b : null;
                                    w wVar7 = null;
                                    w wVar8 = null;
                                    for (int i36 = 0; i36 < arrayList6.size(); i36++) {
                                        b bVar3 = (b) arrayList6.get(i36);
                                        w wVar9 = bVar3.c;
                                        int i37 = bVar3.f3874b;
                                        if (i37 == 1935828848) {
                                            wVar9.A(12);
                                            if (wVar9.f() == 1936025959) {
                                                wVar8 = wVar9;
                                            }
                                        } else if (i37 == 1936158820) {
                                            wVar9.A(12);
                                            if (wVar9.f() == 1936025959) {
                                                wVar7 = wVar9;
                                            }
                                        }
                                    }
                                    if (wVar8 != null && wVar7 != null) {
                                        wVar8.A(8);
                                        int iJ = O3.a.j(wVar8.f());
                                        wVar8.B(4);
                                        if (iJ == 1) {
                                            wVar8.B(4);
                                        }
                                        if (wVar8.f() != 1) {
                                            throw ParserException.createForUnsupportedContainerFeature("Entry count in sbgp != 1 (unsupported).");
                                        }
                                        wVar7.A(8);
                                        int iJ2 = O3.a.j(wVar7.f());
                                        wVar7.B(4);
                                        if (iJ2 == 1) {
                                            if (wVar7.r() == 0) {
                                                throw ParserException.createForUnsupportedContainerFeature("Variable length description in sgpd found (unsupported)");
                                            }
                                        } else if (iJ2 >= 2) {
                                            wVar7.B(4);
                                        }
                                        if (wVar7.r() != 1) {
                                            throw ParserException.createForUnsupportedContainerFeature("Entry count in sgpd != 1 (unsupported).");
                                        }
                                        wVar7.B(1);
                                        int iQ3 = wVar7.q();
                                        int i38 = (iQ3 & 240) >> 4;
                                        int i39 = iQ3 & 15;
                                        boolean z13 = wVar7.q() == 1;
                                        if (z13) {
                                            int iQ4 = wVar7.q();
                                            byte[] bArr2 = new byte[16];
                                            wVar7.e(0, 16, bArr2);
                                            if (iQ4 == 0) {
                                                int iQ5 = wVar7.q();
                                                bArr = new byte[iQ5];
                                                wVar7.e(0, iQ5, bArr);
                                            }
                                            sVar2.f6166l = true;
                                            sVar2.f6168n = new r(z13, str, iQ4, bArr2, i38, i39, bArr);
                                        }
                                    }
                                    int size5 = arrayList6.size();
                                    for (int i40 = 0; i40 < size5; i40++) {
                                        b bVar4 = (b) arrayList6.get(i40);
                                        if (bVar4.f3874b == 1970628964) {
                                            w wVar10 = bVar4.c;
                                            wVar10.A(8);
                                            byte[] bArr3 = this.f6098f;
                                            wVar10.e(0, 16, bArr3);
                                            if (Arrays.equals(bArr3, f6088E)) {
                                                d(wVar10, 16, sVar2);
                                            }
                                        }
                                    }
                                    break;
                                }
                                b bVar5 = (b) arrayList6.get(i30);
                                if (bVar5.f3874b == i11) {
                                    int i41 = i31 + 1;
                                    w wVar11 = bVar5.c;
                                    wVar11.A(8);
                                    int iF3 = wVar11.f();
                                    q qVar4 = iVar2.f6081d.f6173a;
                                    g gVar5 = sVar2.f6158a;
                                    int i42 = G.f575a;
                                    sVar2.f6163g[i31] = wVar11.t();
                                    long[] jArr = sVar2.f6162f;
                                    long j3 = sVar2.f6159b;
                                    jArr[i31] = j3;
                                    if ((iF3 & 1) != 0) {
                                        jArr[i31] = j3 + ((long) wVar11.f());
                                    }
                                    boolean z14 = (iF3 & 4) != 0;
                                    int iF4 = gVar5.f6076d;
                                    if (z14) {
                                        iF4 = wVar11.f();
                                    }
                                    boolean z15 = z14;
                                    boolean z16 = (iF3 & 256) != 0;
                                    boolean z17 = (iF3 & 512) != 0;
                                    boolean z18 = (iF3 & 1024) != 0;
                                    boolean z19 = (iF3 & 2048) != 0;
                                    boolean z20 = z18;
                                    long[] jArr2 = qVar4.f6152h;
                                    int i43 = iF4;
                                    if (jArr2 != null && jArr2.length == 1 && jArr2[0] == 0) {
                                        jU2 = G.u(qVar4.f6153i[0], 1000000L, qVar4.c);
                                    }
                                    int[] iArr = sVar2.f6164h;
                                    int[] iArr2 = sVar2.f6165i;
                                    long[] jArr3 = sVar2.j;
                                    boolean[] zArr2 = sVar2.k;
                                    int i44 = sVar2.f6163g[i31] + i32;
                                    long j9 = qVar4.c;
                                    long j10 = sVar2.f6171q;
                                    while (i32 < i44) {
                                        int iF5 = z16 ? wVar11.f() : gVar5.f6075b;
                                        if (iF5 < 0) {
                                            StringBuilder sb4 = new StringBuilder(38);
                                            sb4.append("Unexpected negative value: ");
                                            sb4.append(iF5);
                                            throw ParserException.createForMalformedContainer(sb4.toString(), null);
                                        }
                                        int iF6 = z17 ? wVar11.f() : gVar5.c;
                                        if (iF6 < 0) {
                                            StringBuilder sb5 = new StringBuilder(38);
                                            sb5.append("Unexpected negative value: ");
                                            sb5.append(iF6);
                                            throw ParserException.createForMalformedContainer(sb5.toString(), null);
                                        }
                                        int iF7 = z20 ? wVar11.f() : (i32 == 0 && z15) ? i43 : gVar5.f6076d;
                                        if (z19) {
                                            iArr2[i32] = (int) ((((long) wVar11.f()) * 1000000) / j9);
                                        } else {
                                            iArr2[i32] = 0;
                                        }
                                        long j11 = j10;
                                        long jU3 = G.u(j10, 1000000L, j9) - jU2;
                                        jArr3[i32] = jU3;
                                        int[] iArr3 = iArr2;
                                        if (sVar2.f6172r) {
                                            i13 = i32;
                                        } else {
                                            i13 = i32;
                                            jArr3[i13] = jU3 + iVar2.f6081d.f6179h;
                                        }
                                        iArr[i13] = iF6;
                                        zArr2[i13] = ((iF7 >> 16) & 1) == 0;
                                        j10 = j11 + ((long) iF5);
                                        i32 = i13 + 1;
                                        iArr2 = iArr3;
                                        gVar5 = gVar5;
                                        i44 = i44;
                                        i41 = i41;
                                    }
                                    sVar2.f6171q = j10;
                                    i32 = i44;
                                    i31 = i41;
                                }
                                i30++;
                                size4 = size4;
                                arrayList3 = arrayList3;
                                arrayList4 = arrayList4;
                                i24 = i24;
                                i11 = 1953658222;
                            }
                        } else {
                            i3 = size3;
                            arrayList = arrayList3;
                            arrayList2 = arrayList4;
                            i10 = i24;
                        }
                    } else {
                        i3 = size3;
                        arrayList = arrayList3;
                        arrayList2 = arrayList4;
                        i10 = i24;
                    }
                    i24 = i10 + 1;
                    size3 = i3;
                    arrayList3 = arrayList;
                    arrayList4 = arrayList2;
                }
                Q3.d dVarC2 = c(arrayList4);
                if (dVarC2 != null) {
                    int size6 = sparseArray.size();
                    for (int i45 = 0; i45 < size6; i45++) {
                        i iVar3 = (i) sparseArray.valueAt(i45);
                        q qVar5 = iVar3.f6081d.f6173a;
                        g gVar6 = iVar3.f6080b.f6158a;
                        int i46 = G.f575a;
                        r rVar2 = qVar5.k[gVar6.f6074a];
                        Q3.d dVarA = dVarC2.a(rVar2 != null ? rVar2.f6155b : null);
                        C1154x c1154xA = iVar3.f6081d.f6173a.f6150f.a();
                        c1154xA.f20944n = dVarA;
                        iVar3.f6079a.a(new C1155y(c1154xA));
                    }
                }
                if (this.f6109s != -9223372036854775807L) {
                    int size7 = sparseArray.size();
                    for (int i47 = 0; i47 < size7; i47++) {
                        i iVar4 = (i) sparseArray.valueAt(i47);
                        long j12 = this.f6109s;
                        s sVar3 = iVar4.f6080b;
                        for (int i48 = iVar4.f6083f; i48 < sVar3.f6161e && sVar3.j[i48] + ((long) sVar3.f6165i[i48]) < j12; i48++) {
                            if (sVar3.k[i48]) {
                                iVar4.f6086i = i48;
                            }
                        }
                    }
                    this.f6109s = -9223372036854775807L;
                }
            } else if (!arrayDeque.isEmpty()) {
                ((a) arrayDeque.peek()).f6059e.add(aVar);
            }
        }
        this.f6102l = 0;
        this.f6105o = 0;
    }

    @Override // R3.j
    public final boolean g(R3.k kVar) {
        return k.h(kVar, true, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r5v23, types: [R3.g] */
    /* JADX WARN: Type inference failed for: r7v28, types: [R3.v] */
    /* JADX WARN: Type inference failed for: r8v10, types: [C4.w] */
    /* JADX WARN: Type inference failed for: r8v11, types: [C4.w] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // R3.j
    public final int h(R3.k kVar, R3.m mVar) throws ParserException, EOFException, InterruptedIOException {
        ?? r10;
        ArrayDeque arrayDeque;
        String strM;
        String strM2;
        long jU;
        long j;
        long jR;
        long j2;
        long jU2;
        long jU3;
        long jU4;
        i iVar;
        char c;
        int i3;
        long j3;
        int i10;
        char c10;
        boolean z10;
        int iB;
        loop0: while (true) {
            while (true) {
                int i11 = this.f6102l;
                ArrayDeque arrayDeque2 = this.j;
                SparseArray sparseArray = this.f6095b;
                char c11 = 2;
                r10 = 0;
                if (i11 == 0) {
                    int i12 = this.f6105o;
                    w wVar = this.f6101i;
                    if (i12 == 0) {
                        if (!((R3.g) kVar).g(wVar.f646b, 0, 8, true)) {
                            return -1;
                        }
                        this.f6105o = 8;
                        wVar.A(0);
                        this.f6104n = wVar.r();
                        this.f6103m = wVar.f();
                    }
                    long j9 = this.f6104n;
                    if (j9 == 1) {
                        ((R3.g) kVar).g(wVar.f646b, 8, 8, false);
                        this.f6105o += 8;
                        this.f6104n = wVar.u();
                    } else if (j9 == 0) {
                        long j10 = ((R3.g) kVar).c;
                        if (j10 == -1 && !arrayDeque2.isEmpty()) {
                            j10 = ((a) arrayDeque2.peek()).c;
                        }
                        if (j10 != -1) {
                            this.f6104n = (j10 - ((R3.g) kVar).f4461d) + ((long) this.f6105o);
                        }
                    }
                    long j11 = this.f6104n;
                    int i13 = this.f6105o;
                    if (j11 < i13) {
                        throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
                    }
                    long j12 = ((R3.g) kVar).f4461d - ((long) i13);
                    int i14 = this.f6103m;
                    if ((i14 == 1836019558 || i14 == 1835295092) && !this.f6093D) {
                        this.f6090A.l(new R3.n(this.f6110t, j12));
                        this.f6093D = true;
                    }
                    if (this.f6103m == 1836019558) {
                        int size = sparseArray.size();
                        for (int i15 = 0; i15 < size; i15++) {
                            s sVar = ((i) sparseArray.valueAt(i15)).f6080b;
                            sVar.getClass();
                            sVar.c = j12;
                            sVar.f6159b = j12;
                        }
                    }
                    int i16 = this.f6103m;
                    if (i16 == 1835295092) {
                        this.f6112v = null;
                        this.f6107q = j12 + this.f6104n;
                        this.f6102l = 2;
                        break;
                    }
                    if (i16 == 1836019574 || i16 == 1953653099 || i16 == 1835297121 || i16 == 1835626086 || i16 == 1937007212 || i16 == 1836019558 || i16 == 1953653094 || i16 == 1836475768 || i16 == 1701082227) {
                        long j13 = (((R3.g) kVar).f4461d + this.f6104n) - 8;
                        arrayDeque2.push(new a(i16, j13));
                        if (this.f6104n != this.f6105o) {
                            this.f6102l = 0;
                            this.f6105o = 0;
                            break;
                        }
                        e(j13);
                        break;
                    }
                    if (i16 != 1751411826 && i16 != 1835296868 && i16 != 1836476516 && i16 != 1936286840 && i16 != 1937011556 && i16 != 1937011827 && i16 != 1668576371 && i16 != 1937011555 && i16 != 1937011578 && i16 != 1937013298 && i16 != 1937007471 && i16 != 1668232756 && i16 != 1937011571 && i16 != 1952867444 && i16 != 1952868452 && i16 != 1953196132 && i16 != 1953654136 && i16 != 1953658222 && i16 != 1886614376 && i16 != 1935763834 && i16 != 1935763823 && i16 != 1936027235 && i16 != 1970628964 && i16 != 1935828848 && i16 != 1936158820 && i16 != 1701606260 && i16 != 1835362404 && i16 != 1701671783) {
                        if (this.f6104n > 2147483647L) {
                            throw ParserException.createForUnsupportedContainerFeature("Skipping atom with length > 2147483647 (unsupported).");
                        }
                        this.f6106p = null;
                        this.f6102l = 1;
                        break;
                    }
                    if (this.f6105o != 8) {
                        throw ParserException.createForUnsupportedContainerFeature("Leaf atom defines extended atom size (unsupported).");
                    }
                    long j14 = this.f6104n;
                    if (j14 > 2147483647L) {
                        throw ParserException.createForUnsupportedContainerFeature("Leaf atom with length > 2147483647 (unsupported).");
                    }
                    w wVar2 = new w((int) j14);
                    System.arraycopy(wVar.f646b, 0, wVar2.f646b, 0, 8);
                    this.f6106p = wVar2;
                    this.f6102l = 1;
                    break;
                }
                arrayDeque = this.k;
                if (i11 == 1) {
                    int i17 = ((int) this.f6104n) - this.f6105o;
                    w wVar3 = this.f6106p;
                    if (wVar3 != null) {
                        ((R3.g) kVar).g(wVar3.f646b, 8, i17, false);
                        int i18 = this.f6103m;
                        b bVar = new b(i18, wVar3);
                        long j15 = ((R3.g) kVar).f4461d;
                        if (!arrayDeque2.isEmpty()) {
                            ((a) arrayDeque2.peek()).f6058d.add(bVar);
                        } else if (i18 == 1936286840) {
                            wVar3.A(8);
                            int iJ = O3.a.j(wVar3.f());
                            wVar3.B(4);
                            long jR2 = wVar3.r();
                            if (iJ == 0) {
                                jU3 = wVar3.r();
                                jU4 = wVar3.r();
                            } else {
                                jU3 = wVar3.u();
                                jU4 = wVar3.u();
                            }
                            long j16 = jU4 + j15;
                            long j17 = jU3;
                            long jU5 = G.u(j17, 1000000L, jR2);
                            wVar3.B(2);
                            int iV = wVar3.v();
                            int[] iArr = new int[iV];
                            long[] jArr = new long[iV];
                            long[] jArr2 = new long[iV];
                            long[] jArr3 = new long[iV];
                            long jU6 = jU5;
                            int i19 = 0;
                            while (i19 < iV) {
                                int iF = wVar3.f();
                                if ((iF & Integer.MIN_VALUE) != 0) {
                                    throw ParserException.createForMalformedContainer("Unhandled indirect reference", null);
                                }
                                long jR3 = wVar3.r();
                                iArr[i19] = iF & Integer.MAX_VALUE;
                                jArr[i19] = j16;
                                jArr3[i19] = jU6;
                                j17 += jR3;
                                jU6 = G.u(j17, 1000000L, jR2);
                                jArr2[i19] = jU6 - jArr3[i19];
                                wVar3.B(4);
                                j16 += (long) iArr[i19];
                                i19++;
                                jU5 = jU5;
                            }
                            Pair pairCreate = Pair.create(Long.valueOf(jU5), new R3.f(iArr, jArr, jArr2, jArr3));
                            this.f6111u = ((Long) pairCreate.first).longValue();
                            this.f6090A.l((R3.s) pairCreate.second);
                            this.f6093D = true;
                        } else if (i18 == 1701671783 && this.f6091B.length != 0) {
                            wVar3.A(8);
                            int iJ2 = O3.a.j(wVar3.f());
                            if (iJ2 == 0) {
                                strM = wVar3.m();
                                strM.getClass();
                                strM2 = wVar3.m();
                                strM2.getClass();
                                long jR4 = wVar3.r();
                                jU = G.u(wVar3.r(), 1000000L, jR4);
                                long j18 = this.f6111u;
                                long j19 = j18 != -9223372036854775807L ? j18 + jU : -9223372036854775807L;
                                long jU7 = G.u(wVar3.r(), 1000L, jR4);
                                j = -9223372036854775807L;
                                jR = wVar3.r();
                                j2 = j19;
                                jU2 = jU7;
                            } else if (iJ2 != 1) {
                                androidx.media3.common.d.t(46, iJ2, "Skipping unsupported emsg version: ", "FragmentedMp4Extractor");
                            } else {
                                long jR5 = wVar3.r();
                                long jU8 = G.u(wVar3.u(), 1000000L, jR5);
                                jU2 = G.u(wVar3.r(), 1000L, jR5);
                                long jR6 = wVar3.r();
                                strM = wVar3.m();
                                strM.getClass();
                                strM2 = wVar3.m();
                                strM2.getClass();
                                j = -9223372036854775807L;
                                jR = jR6;
                                j2 = jU8;
                                jU = -9223372036854775807L;
                            }
                            byte[] bArr = new byte[wVar3.b()];
                            wVar3.e(0, wVar3.b(), bArr);
                            y yVar = this.f6100h;
                            DataOutputStream dataOutputStream = (DataOutputStream) yVar.c;
                            ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) yVar.f19568b;
                            byteArrayOutputStream.reset();
                            try {
                                dataOutputStream.writeBytes(strM);
                                dataOutputStream.writeByte(0);
                                dataOutputStream.writeBytes(strM2);
                                dataOutputStream.writeByte(0);
                                dataOutputStream.writeLong(jU2);
                                dataOutputStream.writeLong(jR);
                                dataOutputStream.write(bArr);
                                dataOutputStream.flush();
                                w wVar4 = new w(byteArrayOutputStream.toByteArray(), 0, (byte) 0);
                                int iB2 = wVar4.b();
                                for (v vVar : this.f6091B) {
                                    wVar4.A(0);
                                    vVar.c(iB2, wVar4);
                                }
                                if (j2 == j) {
                                    arrayDeque.addLast(new h(jU, iB2));
                                    this.f6108r += iB2;
                                } else {
                                    for (v vVar2 : this.f6091B) {
                                        vVar2.d(j2, 1, iB2, 0, null);
                                    }
                                }
                            } catch (IOException e10) {
                                throw new RuntimeException(e10);
                            }
                        }
                    } else {
                        ((R3.g) kVar).m(i17);
                    }
                    e(((R3.g) kVar).f4461d);
                    break;
                }
                long j20 = Long.MAX_VALUE;
                if (i11 != 2) {
                    iVar = this.f6112v;
                    if (iVar != null) {
                        c = 2;
                        i3 = 8;
                        break loop0;
                    }
                    int size2 = sparseArray.size();
                    long j21 = Long.MAX_VALUE;
                    i iVar2 = null;
                    int i20 = 0;
                    while (i20 < size2) {
                        char c12 = c11;
                        i iVar3 = (i) sparseArray.valueAt(i20);
                        boolean z11 = iVar3.f6087l;
                        s sVar2 = iVar3.f6080b;
                        if ((z11 || iVar3.f6083f != iVar3.f6081d.f6174b) && (!z11 || iVar3.f6085h != sVar2.f6160d)) {
                            long j22 = !z11 ? iVar3.f6081d.c[iVar3.f6083f] : sVar2.f6162f[iVar3.f6085h];
                            if (j22 < j21) {
                                iVar2 = iVar3;
                                j21 = j22;
                            }
                        }
                        i20++;
                        c11 = c12;
                    }
                    c = c11;
                    i3 = 8;
                    if (iVar2 != null) {
                        int i21 = (int) ((!iVar2.f6087l ? iVar2.f6081d.c[iVar2.f6083f] : iVar2.f6080b.f6162f[iVar2.f6085h]) - ((R3.g) kVar).f4461d);
                        if (i21 < 0) {
                            Log.w("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                            i21 = 0;
                        }
                        ((R3.g) kVar).m(i21);
                        this.f6112v = iVar2;
                        iVar = iVar2;
                        break loop0;
                    }
                    int i22 = (int) (this.f6107q - ((R3.g) kVar).f4461d);
                    if (i22 < 0) {
                        throw ParserException.createForMalformedContainer("Offset to end of mdat was negative.", null);
                    }
                    ((R3.g) kVar).m(i22);
                    this.f6102l = 0;
                    this.f6105o = 0;
                } else {
                    int size3 = sparseArray.size();
                    i iVar4 = null;
                    for (int i23 = 0; i23 < size3; i23++) {
                        s sVar3 = ((i) sparseArray.valueAt(i23)).f6080b;
                        if (sVar3.f6170p) {
                            long j23 = sVar3.c;
                            if (j23 < j20) {
                                iVar4 = (i) sparseArray.valueAt(i23);
                                j20 = j23;
                            }
                        }
                    }
                    if (iVar4 == null) {
                        this.f6102l = 3;
                    } else {
                        int i24 = (int) (j20 - ((R3.g) kVar).f4461d);
                        if (i24 < 0) {
                            throw ParserException.createForMalformedContainer("Offset to encryption data was negative.", null);
                        }
                        R3.g gVar = (R3.g) kVar;
                        gVar.m(i24);
                        s sVar4 = iVar4.f6080b;
                        w wVar5 = sVar4.f6169o;
                        gVar.g(wVar5.f646b, 0, wVar5.f647d, false);
                        wVar5.A(0);
                        sVar4.f6170p = false;
                    }
                }
            }
        }
        s sVar5 = iVar.f6080b;
        if (this.f6102l == 3) {
            int i25 = !iVar.f6087l ? iVar.f6081d.f6175d[iVar.f6083f] : sVar5.f6164h[iVar.f6083f];
            this.w = i25;
            if (iVar.f6083f < iVar.f6086i) {
                ((R3.g) kVar).m(i25);
                r rVarA = iVar.a();
                if (rVarA != null) {
                    w wVar6 = sVar5.f6169o;
                    int i26 = rVarA.f6156d;
                    if (i26 != 0) {
                        wVar6.B(i26);
                    }
                    int i27 = iVar.f6083f;
                    if (sVar5.f6166l && sVar5.f6167m[i27]) {
                        wVar6.B(wVar6.v() * 6);
                    }
                }
                if (!iVar.b()) {
                    this.f6112v = null;
                }
                this.f6102l = 3;
                return 0;
            }
            if (iVar.f6081d.f6173a.f6151g == 1) {
                this.w = i25 - 8;
                ((R3.g) kVar).m(i3);
            }
            if ("audio/ac4".equals(iVar.f6081d.f6173a.f6150f.f20969l)) {
                this.x = iVar.c(this.w, 7);
                int i28 = this.w;
                w wVar7 = this.f6099g;
                AbstractC0236a.c(i28, wVar7);
                iVar.f6079a.c(7, wVar7);
                this.x += 7;
            } else {
                this.x = iVar.c(this.w, 0);
            }
            this.w += this.x;
            this.f6102l = 4;
            this.f6113y = 0;
        }
        t tVar = iVar.f6081d;
        q qVar = tVar.f6173a;
        ?? r8 = iVar.f6079a;
        if (iVar.f6087l) {
            int i29 = iVar.f6083f;
            j3 = sVar5.j[i29] + ((long) sVar5.f6165i[i29]);
        } else {
            j3 = tVar.f6177f[iVar.f6083f];
        }
        int i30 = qVar.j;
        C1155y c1155y = qVar.f6150f;
        if (i30 == 0) {
            while (true) {
                int i31 = this.x;
                int i32 = this.w;
                if (i31 >= i32) {
                    break;
                }
                this.x += r8.b(kVar, i32 - i31, false);
            }
        } else {
            ?? r11 = this.f6096d;
            byte[] bArr2 = r11.f646b;
            bArr2[0] = 0;
            bArr2[1] = 0;
            bArr2[c] = 0;
            int i33 = i30 + 1;
            int i34 = 4 - i30;
            while (this.x < this.w) {
                int i35 = this.f6113y;
                if (i35 == 0) {
                    ((R3.g) kVar).g(bArr2, i34, i33, r10);
                    r11.A(r10);
                    int iF2 = r11.f();
                    if (iF2 < 1) {
                        throw ParserException.createForMalformedContainer("Invalid NAL length", null);
                    }
                    this.f6113y = iF2 - 1;
                    w wVar8 = this.c;
                    wVar8.A(0);
                    r8.c(4, wVar8);
                    r8.c(1, r11);
                    if (this.f6092C.length > 0) {
                        String str = c1155y.f20969l;
                        byte b10 = bArr2[4];
                        if ("video/avc".equals(str)) {
                            i10 = i34;
                            c10 = 6;
                            if ((b10 & 31) != 6) {
                            }
                            z10 = true;
                            this.f6114z = z10;
                            this.x += 5;
                            this.w += i10;
                            r10 = 0;
                            i34 = i10;
                        } else {
                            i10 = i34;
                            c10 = 6;
                        }
                        if ("video/hevc".equals(str) && ((b10 & Mmi.AU_MMI_RWS_SYNC_LK_SEC) >> 1) == 39) {
                            z10 = true;
                        }
                        this.f6114z = z10;
                        this.x += 5;
                        this.w += i10;
                        r10 = 0;
                        i34 = i10;
                    } else {
                        i10 = i34;
                        c10 = 6;
                    }
                    z10 = false;
                    this.f6114z = z10;
                    this.x += 5;
                    this.w += i10;
                    r10 = 0;
                    i34 = i10;
                } else {
                    int i36 = i34;
                    if (this.f6114z) {
                        w wVar9 = this.f6097e;
                        wVar9.x(i35);
                        ((R3.g) kVar).g(wVar9.f646b, 0, this.f6113y, false);
                        r8.c(this.f6113y, wVar9);
                        iB = this.f6113y;
                        int iV2 = AbstractC0166a.v(wVar9.f647d, wVar9.f646b);
                        wVar9.A("video/hevc".equals(c1155y.f20969l) ? 1 : 0);
                        wVar9.z(iV2);
                        p195p6.a.i(j3, wVar9, this.f6092C);
                    } else {
                        iB = r8.b(kVar, i35, false);
                    }
                    this.x += iB;
                    this.f6113y -= iB;
                    i34 = i36;
                    r11 = r11;
                    bArr2 = bArr2;
                    r10 = 0;
                }
            }
        }
        int i37 = iVar.f6087l ? sVar5.k[iVar.f6083f] ? 1 : 0 : iVar.f6081d.f6178g[iVar.f6083f];
        if (iVar.a() != null) {
            i37 |= Pow2.MAX_POW2;
        }
        int i38 = i37;
        r rVarA2 = iVar.a();
        long j24 = j3;
        r8.d(j24, i38, this.w, 0, rVarA2 != null ? rVarA2.c : null);
        while (!arrayDeque.isEmpty()) {
            h hVar = (h) arrayDeque.removeFirst();
            this.f6108r -= hVar.f6078b;
            long j25 = j24 + hVar.f6077a;
            for (v vVar3 : this.f6091B) {
                vVar3.d(j25, 1, hVar.f6078b, this.f6108r, null);
            }
        }
        if (!iVar.b()) {
            this.f6112v = null;
        }
        this.f6102l = 3;
        return 0;
    }

    @Override // R3.j
    public final void release() {
    }
}
