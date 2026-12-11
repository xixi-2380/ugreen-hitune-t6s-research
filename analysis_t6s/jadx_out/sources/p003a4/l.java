package p003a4;

import C4.AbstractC0166a;
import C4.G;
import C4.w;
import R3.v;
import android.util.Log;
import com.alibaba.fastjson.asm.Opcodes;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.realsil.sdk.bbpro.params.Mmi;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class l implements g {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float[] f7211l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f7212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f7213b;
    public final boolean[] c = new boolean[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f7214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f7215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k f7216f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f7217g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f7218h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public v f7219i;
    public boolean j;
    public long k;

    public l(A a2) {
        this.f7212a = a2;
        j jVar = new j();
        jVar.f7203e = new byte[128];
        this.f7214d = jVar;
        this.f7215e = new t(Opcodes.GETSTATIC);
        this.f7213b = new w(0, (byte) 0);
    }

    @Override // p003a4.g
    public final void a() {
        AbstractC0166a.k(this.c);
        j jVar = this.f7214d;
        jVar.f7200a = false;
        jVar.c = 0;
        jVar.f7201b = 0;
        k kVar = this.f7216f;
        if (kVar != null) {
            kVar.f7205b = false;
            kVar.c = false;
            kVar.f7206d = false;
            kVar.f7207e = -1;
        }
        t tVar = this.f7215e;
        if (tVar != null) {
            tVar.c();
        }
        this.f7217g = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:97:0x022b  */
    /* JADX WARN: Multi-variable type inference failed */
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
        int i3;
        int i10;
        boolean z10;
        int i11;
        int i12;
        float f10;
        AbstractC0166a.j(this.f7216f);
        AbstractC0166a.j(this.f7219i);
        int i13 = wVar.c;
        int i14 = wVar.f647d;
        byte[] bArr = wVar.f646b;
        this.f7217g += (long) wVar.b();
        this.f7219i.c(wVar.b(), wVar);
        while (true) {
            int iN = AbstractC0166a.n(bArr, i13, i14, this.c);
            j jVar = this.f7214d;
            t tVar = this.f7215e;
            if (iN == i14) {
                if (!this.j) {
                    jVar.a(i13, i14, bArr);
                }
                this.f7216f.a(i13, i14, bArr);
                if (tVar != null) {
                    tVar.a(i13, i14, bArr);
                    return;
                }
                return;
            }
            int i15 = iN + 3;
            byte b10 = wVar.f646b[i15];
            int i16 = b10 & 255;
            int i17 = iN - i13;
            if (this.j) {
                i3 = i14;
                i10 = i15;
            } else {
                if (i17 > 0) {
                    jVar.a(i13, iN, bArr);
                }
                int i18 = i17 < 0 ? -i17 : 0;
                int i19 = jVar.f7201b;
                if (i19 != 0) {
                    i3 = i14;
                    if (i19 == 1) {
                        i10 = i15;
                        i12 = 0;
                        if (i16 != 181) {
                            Log.w("H263Reader", "Unexpected start code value");
                            jVar.f7200a = false;
                            jVar.c = 0;
                            jVar.f7201b = 0;
                        } else {
                            jVar.f7201b = 2;
                        }
                    } else if (i19 != 2) {
                        i10 = i15;
                        if (i19 != 3) {
                            if (i19 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i16 == 179 || i16 == 181) {
                                jVar.c -= i18;
                                jVar.f7200a = false;
                                v vVar = this.f7219i;
                                int i20 = jVar.f7202d;
                                String str = this.f7218h;
                                str.getClass();
                                byte[] bArrCopyOf = Arrays.copyOf(jVar.f7203e, jVar.c);
                                C4.v vVar2 = new C4.v(bArrCopyOf, bArrCopyOf.length);
                                vVar2.r(i20);
                                vVar2.r(4);
                                vVar2.p();
                                vVar2.q(8);
                                if (vVar2.g()) {
                                    vVar2.q(4);
                                    vVar2.q(3);
                                }
                                int iH = vVar2.h(4);
                                if (iH == 15) {
                                    int iH2 = vVar2.h(8);
                                    int iH3 = vVar2.h(8);
                                    if (iH3 == 0) {
                                        Log.w("H263Reader", "Invalid aspect ratio");
                                        f10 = 1.0f;
                                    } else {
                                        f10 = iH2 / iH3;
                                    }
                                } else if (iH < 7) {
                                    f10 = f7211l[iH];
                                } else {
                                    Log.w("H263Reader", "Invalid aspect ratio");
                                    f10 = 1.0f;
                                }
                                if (vVar2.g()) {
                                    vVar2.q(2);
                                    vVar2.q(1);
                                    if (vVar2.g()) {
                                        vVar2.q(15);
                                        vVar2.p();
                                        vVar2.q(15);
                                        vVar2.p();
                                        vVar2.q(15);
                                        vVar2.p();
                                        vVar2.q(3);
                                        vVar2.q(11);
                                        vVar2.p();
                                        vVar2.q(15);
                                        vVar2.p();
                                    }
                                }
                                if (vVar2.h(2) != 0) {
                                    Log.w("H263Reader", "Unhandled video object layer shape");
                                }
                                vVar2.p();
                                int iH4 = vVar2.h(16);
                                vVar2.p();
                                if (vVar2.g()) {
                                    if (iH4 == 0) {
                                        Log.w("H263Reader", "Invalid vop_increment_time_resolution");
                                    } else {
                                        int i21 = 0;
                                        for (int i22 = iH4 - 1; i22 > 0; i22 >>= 1) {
                                            i21++;
                                        }
                                        vVar2.q(i21);
                                    }
                                }
                                vVar2.p();
                                int iH5 = vVar2.h(13);
                                vVar2.p();
                                int iH6 = vVar2.h(13);
                                vVar2.p();
                                vVar2.p();
                                C1154x c1154x = new C1154x();
                                c1154x.f20934a = str;
                                c1154x.k = "video/mp4v-es";
                                c1154x.f20946p = iH5;
                                c1154x.f20947q = iH6;
                                c1154x.f20950t = f10;
                                c1154x.f20943m = Collections.singletonList(bArrCopyOf);
                                vVar.a(new C1155y(c1154x));
                                this.j = true;
                            } else {
                                i12 = 0;
                            }
                        } else if ((b10 & Mmi.AU_MMI_START_ROLESWAP) != 32) {
                            Log.w("H263Reader", "Unexpected start code value");
                            i12 = 0;
                            jVar.f7200a = false;
                            jVar.c = 0;
                            jVar.f7201b = 0;
                        } else {
                            i12 = 0;
                            jVar.f7202d = jVar.c;
                            jVar.f7201b = 4;
                        }
                    } else {
                        i10 = i15;
                        i12 = 0;
                        if (i16 > 31) {
                            Log.w("H263Reader", "Unexpected start code value");
                            jVar.f7200a = false;
                            jVar.c = 0;
                            jVar.f7201b = 0;
                        } else {
                            jVar.f7201b = 3;
                        }
                    }
                } else {
                    i3 = i14;
                    i10 = i15;
                    i12 = 0;
                    if (i16 == 176) {
                        jVar.f7201b = 1;
                        jVar.f7200a = true;
                    }
                }
                jVar.a(i12, 3, j.f7199f);
            }
            this.f7216f.a(i13, iN, bArr);
            if (tVar == null) {
                z10 = true;
            } else {
                if (i17 > 0) {
                    tVar.a(i13, iN, bArr);
                    i11 = 0;
                } else {
                    i11 = -i17;
                }
                if (tVar.b(i11)) {
                    int iV = AbstractC0166a.v(tVar.f7311e, tVar.f7310d);
                    int i23 = G.f575a;
                    byte[] bArr2 = tVar.f7310d;
                    w wVar2 = this.f7213b;
                    wVar2.y(iV, bArr2);
                    this.f7212a.a(this.k, wVar2);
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
            int i24 = i3 - iN;
            long j = this.f7217g - ((long) i24);
            k kVar = this.f7216f;
            boolean z11 = this.j;
            if (kVar.f7207e == 182 && z11 && kVar.f7205b) {
                kVar.f7204a.d(kVar.f7210h, kVar.f7206d ? 1 : 0, (int) (j - kVar.f7209g), i24, null);
            }
            if (kVar.f7207e != 179) {
                kVar.f7209g = j;
            }
            k kVar2 = this.f7216f;
            long j2 = this.k;
            kVar2.f7207e = i16;
            kVar2.f7206d = false;
            kVar2.f7205b = (i16 == 182 || i16 == 179) ? z10 : false;
            kVar2.c = i16 == 182 ? z10 : false;
            kVar2.f7208f = 0;
            kVar2.f7210h = j2;
            i14 = i3;
            i13 = i10;
        }
    }

    @Override // p003a4.g
    public final void c(R3.l lVar, D d10) {
        d10.b();
        d10.c();
        this.f7218h = (String) d10.f7133e;
        d10.c();
        v vVarN = lVar.n(d10.c, 2);
        this.f7219i = vVarN;
        this.f7216f = new k(vVarN);
        this.f7212a.b(lVar, d10);
    }

    @Override // p003a4.g
    public final void e(int i3, long j) {
        this.k = j;
    }

    @Override // p003a4.g
    public final void d() {
    }
}
