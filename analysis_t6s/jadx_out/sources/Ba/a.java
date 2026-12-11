package Ba;

import C4.AbstractC0166a;
import C4.v;
import C4.w;
import N3.AbstractC0236a;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.realsil.sdk.bbpro.params.Mmi;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import p003a4.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements p003a4.g {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static a f366l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f368b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f371f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f372g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Serializable f373h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Serializable f374i;
    public Object j;
    public Object k;

    public a() {
        this.f367a = -1;
        this.f372g = new HashMap();
        this.f374i = new LinkedHashMap();
        this.j = new LinkedHashMap();
        this.k = new LinkedHashMap();
        this.f368b = -1;
        this.f369d = 0L;
        this.f373h = new HashMap();
        this.f370e = 0;
        this.f371f = 0L;
    }

    public static a g() {
        if (f366l == null) {
            f366l = new a();
        }
        return f366l;
    }

    @Override // p003a4.g
    public void a() {
        this.f367a = 0;
        this.f368b = 0;
        this.c = 0;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0240  */
    /* JADX WARN: Code duplicated, block: B:65:0x0248  */
    /* JADX WARN: Code duplicated, block: B:67:0x024b  */
    /* JADX WARN: Code duplicated, block: B:69:0x024f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0265  */
    /* JADX WARN: Code duplicated, block: B:73:0x0279  */
    /* JADX WARN: Code duplicated, block: B:74:0x0287  */
    @Override // p003a4.g
    public void b(w wVar) {
        int i3;
        int i10;
        int i11;
        byte b10;
        int i12;
        int i13;
        int i14;
        int i15;
        byte b11;
        int i16;
        byte b12;
        int i17;
        v vVar;
        w wVar2 = (w) this.f372g;
        AbstractC0166a.j((R3.v) this.j);
        while (wVar.b() > 0) {
            int i18 = this.f367a;
            int i19 = 8;
            int i20 = 2;
            if (i18 == 0) {
                while (wVar.b() > 0) {
                    int i21 = this.c << 8;
                    this.c = i21;
                    int iQ = i21 | wVar.q();
                    this.c = iQ;
                    if (iQ == 2147385345 || iQ == -25230976 || iQ == 536864768 || iQ == -14745368) {
                        byte[] bArr = wVar2.f646b;
                        bArr[0] = (byte) ((iQ >> 24) & 255);
                        bArr[1] = (byte) ((iQ >> 16) & 255);
                        bArr[2] = (byte) ((iQ >> 8) & 255);
                        bArr[3] = (byte) (iQ & 255);
                        this.f368b = 4;
                        this.c = 0;
                        this.f367a = 1;
                        break;
                    }
                }
            } else if (i18 == 1) {
                byte[] bArr2 = wVar2.f646b;
                int iMin = Math.min(wVar.b(), 18 - this.f368b);
                wVar.e(this.f368b, iMin, bArr2);
                int i22 = this.f368b + iMin;
                this.f368b = i22;
                if (i22 == 18) {
                    byte[] bArr3 = wVar2.f646b;
                    if (((C1155y) this.k) == null) {
                        String str = (String) this.f374i;
                        i10 = 0;
                        String str2 = (String) this.f373h;
                        if (bArr3[0] == 127) {
                            vVar = new v(bArr3, bArr3.length);
                            i3 = 8;
                            i17 = 2;
                        } else {
                            byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length);
                            byte b13 = bArrCopyOf[0];
                            if (b13 == -2 || b13 == -1) {
                                for (int i23 = 0; i23 < bArrCopyOf.length - 1; i23 += 2) {
                                    byte b14 = bArrCopyOf[i23];
                                    int i24 = i23 + 1;
                                    bArrCopyOf[i23] = bArrCopyOf[i24];
                                    bArrCopyOf[i24] = b14;
                                }
                            }
                            v vVar2 = new v(bArrCopyOf, bArrCopyOf.length);
                            if (bArrCopyOf[0] == 31) {
                                v vVar3 = new v(bArrCopyOf, bArrCopyOf.length);
                                while (vVar3.b() >= 16) {
                                    vVar3.q(i20);
                                    int iH = vVar3.h(14) & 16383;
                                    int iMin2 = Math.min(8 - vVar2.f643d, 14);
                                    int i25 = i20;
                                    int i26 = vVar2.f643d;
                                    int i27 = (8 - i26) - iMin2;
                                    byte[] bArr4 = vVar2.f642b;
                                    int i28 = vVar2.c;
                                    byte b15 = (byte) (bArr4[i28] & ((65280 >> i26) | ((1 << i27) - 1)));
                                    bArr4[i28] = b15;
                                    int i29 = 14 - iMin2;
                                    bArr4[i28] = (byte) (b15 | ((iH >>> i29) << i27));
                                    int i30 = i28 + 1;
                                    while (i29 > i19) {
                                        vVar2.f642b[i30] = (byte) (iH >>> (i29 - 8));
                                        i29 -= 8;
                                        i30++;
                                        i19 = i19;
                                    }
                                    int i31 = i19;
                                    int i32 = 8 - i29;
                                    byte[] bArr5 = vVar2.f642b;
                                    byte b16 = (byte) (bArr5[i30] & ((1 << i32) - 1));
                                    bArr5[i30] = b16;
                                    bArr5[i30] = (byte) (((iH & ((1 << i29) - 1)) << i32) | b16);
                                    vVar2.q(14);
                                    vVar2.a();
                                    i20 = i25;
                                    i19 = i31;
                                }
                            }
                            i3 = i19;
                            i17 = i20;
                            vVar2.m(bArrCopyOf.length, bArrCopyOf);
                            vVar = vVar2;
                        }
                        vVar.q(60);
                        int i33 = AbstractC0236a.j[vVar.h(6)];
                        int i34 = AbstractC0236a.k[vVar.h(4)];
                        int iH2 = vVar.h(5);
                        int i35 = iH2 >= 29 ? -1 : (AbstractC0236a.f3571l[iH2] * 1000) / 2;
                        vVar.q(10);
                        int i36 = i33 + (vVar.h(i17) > 0 ? 1 : 0);
                        C1154x c1154x = new C1154x();
                        c1154x.f20934a = str;
                        c1154x.k = "audio/vnd.dts";
                        c1154x.f20938f = i35;
                        c1154x.x = i36;
                        c1154x.f20953y = i34;
                        c1154x.f20944n = null;
                        c1154x.c = str2;
                        C1155y c1155y = new C1155y(c1154x);
                        this.k = c1155y;
                        ((R3.v) this.j).a(c1155y);
                    } else {
                        i3 = 8;
                        i10 = 0;
                    }
                    byte b17 = bArr3[i10];
                    if (b17 != -2) {
                        if (b17 == -1) {
                            i16 = ((bArr3[7] & 3) << 12) | ((bArr3[6] & 255) << 4);
                            b12 = bArr3[9];
                        } else if (b17 != 31) {
                            i11 = ((bArr3[5] & 3) << 12) | ((bArr3[6] & 255) << 4);
                            b10 = bArr3[7];
                        } else {
                            i16 = ((bArr3[6] & 3) << 12) | ((bArr3[7] & 255) << 4);
                            b12 = bArr3[i3];
                        }
                        i13 = (i16 | ((b12 & Mmi.AU_MMI_AV_REWIND_RELEASE) >> 2)) + 1;
                        i12 = 1;
                        if (i12 != 0) {
                            i13 = (i13 * 16) / 14;
                        }
                        this.f370e = i13;
                        if (b17 != -2) {
                            if (b17 != -1) {
                                i14 = (bArr3[4] & 7) << 4;
                                b11 = bArr3[7];
                            } else if (b17 != 31) {
                                i14 = (bArr3[4] & 1) << 6;
                                i15 = bArr3[5] & 252;
                            } else {
                                i14 = (bArr3[5] & 7) << 4;
                                b11 = bArr3[6];
                            }
                            i15 = b11 & Mmi.AU_MMI_AV_REWIND_RELEASE;
                        } else {
                            i14 = (bArr3[5] & 1) << 6;
                            i15 = bArr3[4] & 252;
                        }
                        this.f369d = (int) ((((long) ((((i15 >> 2) | i14) + 1) * 32)) * 1000000) / ((long) ((C1155y) this.k).f20981z));
                        wVar2.A(i10);
                        ((R3.v) this.j).c(18, wVar2);
                        this.f367a = 2;
                    } else {
                        i11 = ((bArr3[4] & 3) << 12) | ((bArr3[7] & 255) << 4);
                        b10 = bArr3[6];
                    }
                    i13 = (i11 | ((b10 & Mmi.AU_MMI_START_ROLESWAP) >> 4)) + 1;
                    i12 = i10;
                    if (i12 != 0) {
                        i13 = (i13 * 16) / 14;
                    }
                    this.f370e = i13;
                    if (b17 != -2) {
                        if (b17 != -1) {
                            i14 = (bArr3[4] & 7) << 4;
                            b11 = bArr3[7];
                        } else if (b17 != 31) {
                            i14 = (bArr3[4] & 1) << 6;
                            i15 = bArr3[5] & 252;
                        } else {
                            i14 = (bArr3[5] & 7) << 4;
                            b11 = bArr3[6];
                        }
                        i15 = b11 & Mmi.AU_MMI_AV_REWIND_RELEASE;
                    } else {
                        i14 = (bArr3[5] & 1) << 6;
                        i15 = bArr3[4] & 252;
                    }
                    this.f369d = (int) ((((long) ((((i15 >> 2) | i14) + 1) * 32)) * 1000000) / ((long) ((C1155y) this.k).f20981z));
                    wVar2.A(i10);
                    ((R3.v) this.j).c(18, wVar2);
                    this.f367a = 2;
                }
            } else {
                if (i18 != 2) {
                    throw new IllegalStateException();
                }
                int iMin3 = Math.min(wVar.b(), this.f370e - this.f368b);
                ((R3.v) this.j).c(iMin3, wVar);
                int i37 = this.f368b + iMin3;
                this.f368b = i37;
                int i38 = this.f370e;
                if (i37 == i38) {
                    ((R3.v) this.j).d(this.f371f, 1, i38, 0, null);
                    this.f371f += this.f369d;
                    this.f367a = 0;
                }
            }
        }
    }

    @Override // p003a4.g
    public void c(R3.l lVar, D d10) {
        d10.b();
        d10.c();
        this.f374i = (String) d10.f7133e;
        d10.c();
        this.j = lVar.n(d10.c, 1);
    }

    @Override // p003a4.g
    public void e(int i3, long j) {
        this.f371f = j;
    }

    public void f() {
        p169n2.a.b("StripWidthTestManage", "closeStripWidth");
        ((HashMap) this.f372g).clear();
        ((LinkedHashMap) this.j).clear();
        ((LinkedHashMap) this.f374i).clear();
        ((LinkedHashMap) this.k).clear();
        this.f367a = -1;
        this.f368b = -1;
    }

    public a(String str) {
        this.f372g = new w(new byte[18], 0, (byte) 0);
        this.f367a = 0;
        this.f373h = str;
    }

    @Override // p003a4.g
    public void d() {
    }
}
