package p003a4;

import C4.AbstractC0166a;
import C4.G;
import C4.w;
import R3.l;
import R3.v;
import android.util.Pair;
import com.alibaba.fastjson.asm.Opcodes;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.realsil.sdk.bbpro.params.Mmi;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements g {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final double[] f7185q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f7186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v f7187b;
    public final A c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f7188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f7189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f7190f = new boolean[4];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h f7191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f7192h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7193i;
    public boolean j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f7194l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f7195m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f7196n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f7197o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f7198p;

    public i(A a2) {
        this.c = a2;
        h hVar = new h();
        hVar.f7184d = new byte[128];
        this.f7191g = hVar;
        if (a2 != null) {
            this.f7189e = new t(Opcodes.GETSTATIC);
            this.f7188d = new w(0, (byte) 0);
        } else {
            this.f7189e = null;
            this.f7188d = null;
        }
    }

    @Override // p003a4.g
    public final void a() {
        AbstractC0166a.k(this.f7190f);
        h hVar = this.f7191g;
        hVar.f7182a = false;
        hVar.f7183b = 0;
        hVar.c = 0;
        t tVar = this.f7189e;
        if (tVar != null) {
            tVar.c();
        }
        this.f7192h = 0L;
        this.f7193i = false;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0114  */
    /* JADX WARN: Code duplicated, block: B:63:0x0182  */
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
    @Override // p003a4.g
    public final void b(w wVar) {
        h hVar;
        t tVar;
        int i3;
        boolean z10;
        long j;
        boolean z11;
        boolean z12;
        int i10;
        float f10;
        int i11;
        float f11;
        int i12;
        long j2;
        AbstractC0166a.j(this.f7187b);
        int i13 = wVar.c;
        int i14 = wVar.f647d;
        byte[] bArr = wVar.f646b;
        this.f7192h += (long) wVar.b();
        this.f7187b.c(wVar.b(), wVar);
        while (true) {
            int iN = AbstractC0166a.n(bArr, i13, i14, this.f7190f);
            hVar = this.f7191g;
            tVar = this.f7189e;
            if (iN == i14) {
                break;
            }
            int i15 = iN + 3;
            int i16 = wVar.f646b[i15] & 255;
            int i17 = iN - i13;
            if (this.j) {
                i3 = i14;
            } else {
                if (i17 > 0) {
                    hVar.a(i13, iN, bArr);
                }
                int i18 = i17 < 0 ? -i17 : 0;
                if (hVar.f7182a) {
                    int i19 = hVar.f7183b - i18;
                    hVar.f7183b = i19;
                    if (hVar.c == 0 && i16 == 181) {
                        hVar.c = i19;
                        i3 = i14;
                    } else {
                        hVar.f7182a = false;
                        String str = this.f7186a;
                        str.getClass();
                        byte[] bArrCopyOf = Arrays.copyOf(hVar.f7184d, hVar.f7183b);
                        int i20 = bArrCopyOf[4] & 255;
                        byte b10 = bArrCopyOf[5];
                        i3 = i14;
                        int i21 = ((b10 & 255) >> 4) | (i20 << 4);
                        int i22 = (bArrCopyOf[6] & 255) | ((b10 & 15) << 8);
                        int i23 = (bArrCopyOf[7] & Mmi.AU_MMI_START_ROLESWAP) >> 4;
                        if (i23 == 2) {
                            f10 = i22 * 4;
                            i11 = i21 * 3;
                        } else if (i23 != 3) {
                            if (i23 != 4) {
                                f11 = 1.0f;
                            } else {
                                f10 = i22 * 121;
                                i11 = i21 * 100;
                            }
                            C1154x c1154x = new C1154x();
                            c1154x.f20934a = str;
                            c1154x.k = "video/mpeg2";
                            c1154x.f20946p = i21;
                            c1154x.f20947q = i22;
                            c1154x.f20950t = f11;
                            c1154x.f20943m = Collections.singletonList(bArrCopyOf);
                            C1155y c1155y = new C1155y(c1154x);
                            i12 = (bArrCopyOf[7] & 15) - 1;
                            if (i12 >= 0 || i12 >= 8) {
                                j2 = 0;
                            } else {
                                double d10 = f7185q[i12];
                                byte b11 = bArrCopyOf[hVar.c + 9];
                                int i24 = (b11 & Mmi.AU_MMI_AUDIO_EQ_NEXT) >> 5;
                                int i25 = b11 & 31;
                                if (i24 != i25) {
                                    d10 *= (((double) i24) + 1.0d) / ((double) (i25 + 1));
                                }
                                j2 = (long) (1000000.0d / d10);
                            }
                            Pair pairCreate = Pair.create(c1155y, Long.valueOf(j2));
                            this.f7187b.a((C1155y) pairCreate.first);
                            this.k = ((Long) pairCreate.second).longValue();
                            this.j = true;
                        } else {
                            f10 = i22 * 16;
                            i11 = i21 * 9;
                        }
                        f11 = f10 / i11;
                        C1154x c1154x2 = new C1154x();
                        c1154x2.f20934a = str;
                        c1154x2.k = "video/mpeg2";
                        c1154x2.f20946p = i21;
                        c1154x2.f20947q = i22;
                        c1154x2.f20950t = f11;
                        c1154x2.f20943m = Collections.singletonList(bArrCopyOf);
                        C1155y c1155y2 = new C1155y(c1154x2);
                        i12 = (bArrCopyOf[7] & 15) - 1;
                        if (i12 >= 0) {
                            j2 = 0;
                        } else {
                            j2 = 0;
                        }
                        Pair pairCreate2 = Pair.create(c1155y2, Long.valueOf(j2));
                        this.f7187b.a((C1155y) pairCreate2.first);
                        this.k = ((Long) pairCreate2.second).longValue();
                        this.j = true;
                    }
                } else {
                    i3 = i14;
                    if (i16 == 179) {
                        hVar.f7182a = true;
                    }
                }
                hVar.a(0, 3, h.f7181e);
            }
            if (tVar == null) {
                z10 = true;
            } else {
                if (i17 > 0) {
                    tVar.a(i13, iN, bArr);
                    i10 = 0;
                } else {
                    i10 = -i17;
                }
                if (tVar.b(i10)) {
                    int iV = AbstractC0166a.v(tVar.f7311e, tVar.f7310d);
                    int i26 = G.f575a;
                    byte[] bArr2 = tVar.f7310d;
                    w wVar2 = this.f7188d;
                    wVar2.y(iV, bArr2);
                    this.c.a(this.f7196n, wVar2);
                }
                if (i16 == 178) {
                    z10 = true;
                    if (wVar.f646b[iN + 2] == 1) {
                        tVar.d(i16);
                    }
                } else {
                    z10 = true;
                }
            }
            if (i16 == 0 || i16 == 179) {
                int i27 = i3 - iN;
                if (this.f7193i && this.f7198p && this.j) {
                    this.f7187b.d(this.f7196n, this.f7197o ? 1 : 0, ((int) (this.f7192h - this.f7195m)) - i27, i27, null);
                }
                boolean z13 = this.f7193i;
                if (!z13 || this.f7198p) {
                    this.f7195m = this.f7192h - ((long) i27);
                    long j3 = this.f7194l;
                    if (j3 != -9223372036854775807L) {
                        j = j3;
                    } else {
                        j = z13 ? this.f7196n + this.k : 0L;
                    }
                    this.f7196n = j;
                    z11 = false;
                    this.f7197o = false;
                    this.f7194l = -9223372036854775807L;
                    z12 = true;
                    this.f7193i = true;
                } else {
                    z11 = false;
                    z12 = true;
                }
                this.f7198p = i16 == 0 ? z12 : z11;
            } else if (i16 == 184) {
                this.f7197o = z10;
            }
            i13 = i15;
            i14 = i3;
        }
        if (!this.j) {
            hVar.a(i13, i14, bArr);
        }
        if (tVar != null) {
            tVar.a(i13, i14, bArr);
        }
    }

    @Override // p003a4.g
    public final void c(l lVar, D d10) {
        d10.b();
        d10.c();
        this.f7186a = (String) d10.f7133e;
        d10.c();
        this.f7187b = lVar.n(d10.c, 2);
        A a2 = this.c;
        if (a2 != null) {
            a2.b(lVar, d10);
        }
    }

    @Override // p003a4.g
    public final void e(int i3, long j) {
        this.f7194l = j;
    }

    @Override // p003a4.g
    public final void d() {
    }
}
