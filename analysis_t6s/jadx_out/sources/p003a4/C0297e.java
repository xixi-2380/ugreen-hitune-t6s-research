package p003a4;

import B4.r;
import C4.G;
import C4.w;
import N3.AbstractC0236a;
import R3.i;
import R3.l;
import R3.v;
import android.util.Log;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.google.android.exoplayer2.ParserException;
import com.realsil.sdk.bbpro.params.Mmi;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: a4.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0297e implements g {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final byte[] f7156v = {73, 68, Mmi.AU_MMI_AV_STOP};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f7157a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f7159d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f7160e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public v f7161f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public v f7162g;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7165l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7168o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f7169p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f7171r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f7172s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public v f7173t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f7174u;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4.v f7158b = new C4.v(new byte[7], 7);
    public final w c = new w(Arrays.copyOf(f7156v, 10), 0, (byte) 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7163h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7164i = 0;
    public int j = 256;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7166m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7167n = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f7170q = -9223372036854775807L;

    public C0297e(boolean z10, String str) {
        this.f7157a = z10;
        this.f7159d = str;
    }

    @Override // p003a4.g
    public final void a() {
        this.f7165l = false;
        this.f7163h = 0;
        this.f7164i = 0;
        this.j = 256;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x01e6  */
    @Override // p003a4.g
    public final void b(w wVar) throws ParserException {
        byte b10;
        int i3;
        int i10;
        char c;
        int i11;
        char c10;
        int i12;
        int i13;
        int i14;
        this.f7161f.getClass();
        int i15 = G.f575a;
        while (wVar.b() > 0) {
            int i16 = this.f7163h;
            byte b11 = -1;
            w wVar2 = this.c;
            int i17 = 3;
            C4.v vVar = this.f7158b;
            int i18 = 4;
            int i19 = 1;
            int i20 = 0;
            if (i16 == 0) {
                byte[] bArr = wVar.f646b;
                int i21 = wVar.c;
                int i22 = wVar.f647d;
                while (true) {
                    if (i21 < i22) {
                        int i23 = i21 + 1;
                        int i24 = i17;
                        byte b12 = bArr[i21];
                        int i25 = b12 & 255;
                        if (this.j == 512 && ((65280 | (((byte) i25) & 255)) & 65526) == 65520) {
                            if (!this.f7165l) {
                                int i26 = i21 - 1;
                                wVar.A(i21);
                                byte[] bArr2 = vVar.f642b;
                                if (wVar.b() < i19) {
                                    b10 = -1;
                                } else {
                                    wVar.e(i20, i19, bArr2);
                                    vVar.n(i18);
                                    int iH = vVar.h(i19);
                                    int i27 = this.f7166m;
                                    if (i27 == -1 || iH == i27) {
                                        if (this.f7167n != -1) {
                                            byte[] bArr3 = vVar.f642b;
                                            if (wVar.b() >= i19) {
                                                wVar.e(i20, i19, bArr3);
                                                vVar.n(2);
                                                i12 = 4;
                                                if (vVar.h(4) != this.f7167n) {
                                                    b10 = -1;
                                                } else {
                                                    wVar.A(i23);
                                                }
                                            }
                                        } else {
                                            i12 = 4;
                                        }
                                        byte[] bArr4 = vVar.f642b;
                                        if (wVar.b() >= i12) {
                                            wVar.e(i20, i12, bArr4);
                                            vVar.n(14);
                                            int iH2 = vVar.h(13);
                                            if (iH2 < 7) {
                                                b10 = -1;
                                            } else {
                                                byte[] bArr5 = wVar.f646b;
                                                int i28 = wVar.f647d;
                                                int i29 = i26 + iH2;
                                                if (i29 < i28) {
                                                    byte b13 = bArr5[i29];
                                                    b10 = -1;
                                                    if (b13 == -1) {
                                                        int i30 = i29 + 1;
                                                        if (i30 != i28) {
                                                            byte b14 = bArr5[i30];
                                                            if (((65280 | (b14 & 255)) & 65526) == 65520 && ((b14 & 8) >> 3) == iH) {
                                                            }
                                                        }
                                                    } else if (b13 == 73 && ((i13 = i29 + 1) == i28 || (bArr5[i13] == 68 && ((i14 = i29 + 2) == i28 || bArr5[i14] == 51)))) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        b10 = -1;
                                    }
                                }
                                i3 = 1;
                            }
                            this.f7168o = (b12 & 8) >> 3;
                            this.k = (b12 & 1) == 0;
                            if (this.f7165l) {
                                this.f7163h = i24;
                                this.f7164i = 0;
                            } else {
                                this.f7163h = 1;
                                this.f7164i = 0;
                            }
                            wVar.A(i23);
                        } else {
                            b10 = b11;
                            i3 = i19;
                        }
                        int i31 = this.j;
                        int i32 = i25 | i31;
                        if (i32 == 329) {
                            i10 = 3;
                            c = 256;
                            i11 = 0;
                            c10 = 2;
                            this.j = 768;
                        } else if (i32 == 511) {
                            i10 = 3;
                            c = 256;
                            i11 = 0;
                            c10 = 2;
                            this.j = 512;
                        } else if (i32 == 836) {
                            i10 = 3;
                            c = 256;
                            i11 = 0;
                            c10 = 2;
                            this.j = 1024;
                        } else if (i32 != 1075) {
                            c = 256;
                            if (i31 != 256) {
                                this.j = 256;
                                i10 = 3;
                                i11 = 0;
                                c10 = 2;
                            } else {
                                i10 = 3;
                                i11 = 0;
                                c10 = 2;
                            }
                            i19 = i3;
                            b11 = b10;
                            i18 = 4;
                            i20 = i11;
                            i17 = i10;
                        } else {
                            this.f7163h = 2;
                            this.f7164i = 3;
                            this.f7171r = 0;
                            wVar2.A(0);
                            wVar.A(i23);
                        }
                        i21 = i23;
                        i19 = i3;
                        b11 = b10;
                        i18 = 4;
                        i20 = i11;
                        i17 = i10;
                    } else {
                        wVar.A(i21);
                    }
                }
            } else if (i16 != 1) {
                if (i16 == 2) {
                    byte[] bArr6 = wVar2.f646b;
                    int iMin = Math.min(wVar.b(), 10 - this.f7164i);
                    wVar.e(this.f7164i, iMin, bArr6);
                    int i33 = this.f7164i + iMin;
                    this.f7164i = i33;
                    if (i33 == 10) {
                        this.f7162g.c(10, wVar2);
                        wVar2.A(6);
                        v vVar2 = this.f7162g;
                        int iP = wVar2.p() + 10;
                        this.f7163h = 4;
                        this.f7164i = 10;
                        this.f7173t = vVar2;
                        this.f7174u = 0L;
                        this.f7171r = iP;
                    }
                } else if (i16 == 3) {
                    int i34 = this.k ? 7 : 5;
                    byte[] bArr7 = vVar.f642b;
                    int iMin2 = Math.min(wVar.b(), i34 - this.f7164i);
                    wVar.e(this.f7164i, iMin2, bArr7);
                    int i35 = this.f7164i + iMin2;
                    this.f7164i = i35;
                    if (i35 == i34) {
                        vVar.n(0);
                        if (this.f7169p) {
                            vVar.q(10);
                        } else {
                            int iH3 = vVar.h(2) + 1;
                            if (iH3 != 2) {
                                StringBuilder sb2 = new StringBuilder(61);
                                sb2.append("Detected audio object type: ");
                                sb2.append(iH3);
                                sb2.append(", but assuming AAC LC.");
                                Log.w("AdtsReader", sb2.toString());
                                iH3 = 2;
                            }
                            vVar.q(5);
                            int iH4 = vVar.h(3);
                            int i36 = this.f7167n;
                            byte[] bArr8 = {(byte) (((iH3 << 3) & 248) | ((i36 >> 1) & 7)), (byte) (((iH4 << 3) & 120) | ((i36 << 7) & 128))};
                            r rVarG = AbstractC0236a.g(new C4.v(bArr8, 2), false);
                            C1154x c1154x = new C1154x();
                            c1154x.f20934a = this.f7160e;
                            c1154x.k = "audio/mp4a-latm";
                            c1154x.f20940h = (String) rVarG.c;
                            c1154x.x = rVarG.f287b;
                            c1154x.f20953y = rVarG.f286a;
                            c1154x.f20943m = Collections.singletonList(bArr8);
                            c1154x.c = this.f7159d;
                            C1155y c1155y = new C1155y(c1154x);
                            this.f7170q = 1024000000 / ((long) c1155y.f20981z);
                            this.f7161f.a(c1155y);
                            this.f7169p = true;
                        }
                        vVar.q(4);
                        int iH5 = vVar.h(13);
                        int i37 = iH5 - 7;
                        if (this.k) {
                            i37 = iH5 - 9;
                        }
                        v vVar3 = this.f7161f;
                        long j = this.f7170q;
                        this.f7163h = 4;
                        this.f7164i = 0;
                        this.f7173t = vVar3;
                        this.f7174u = j;
                        this.f7171r = i37;
                    }
                } else {
                    if (i16 != 4) {
                        throw new IllegalStateException();
                    }
                    int iMin3 = Math.min(wVar.b(), this.f7171r - this.f7164i);
                    this.f7173t.c(iMin3, wVar);
                    int i38 = this.f7164i + iMin3;
                    this.f7164i = i38;
                    int i39 = this.f7171r;
                    if (i38 == i39) {
                        this.f7173t.d(this.f7172s, 1, i39, 0, null);
                        this.f7172s += this.f7174u;
                        this.f7163h = 0;
                        this.f7164i = 0;
                        this.j = 256;
                    }
                }
            } else if (wVar.b() != 0) {
                vVar.f642b[0] = wVar.f646b[wVar.c];
                vVar.n(2);
                int iH6 = vVar.h(4);
                int i40 = this.f7167n;
                if (i40 == -1 || iH6 == i40) {
                    if (!this.f7165l) {
                        this.f7165l = true;
                        this.f7166m = this.f7168o;
                        this.f7167n = iH6;
                    }
                    this.f7163h = 3;
                    this.f7164i = 0;
                } else {
                    this.f7165l = false;
                    this.f7163h = 0;
                    this.f7164i = 0;
                    this.j = 256;
                }
            }
        }
    }

    @Override // p003a4.g
    public final void c(l lVar, D d10) {
        d10.b();
        d10.c();
        this.f7160e = (String) d10.f7133e;
        d10.c();
        v vVarN = lVar.n(d10.c, 1);
        this.f7161f = vVarN;
        this.f7173t = vVarN;
        if (!this.f7157a) {
            this.f7162g = new i();
            return;
        }
        d10.b();
        d10.c();
        v vVarN2 = lVar.n(d10.c, 5);
        this.f7162g = vVarN2;
        C1154x c1154x = new C1154x();
        d10.c();
        c1154x.f20934a = (String) d10.f7133e;
        c1154x.k = "application/id3";
        vVarN2.a(new C1155y(c1154x));
    }

    @Override // p003a4.g
    public final void e(int i3, long j) {
        this.f7172s = j;
    }

    @Override // p003a4.g
    public final void d() {
    }
}
