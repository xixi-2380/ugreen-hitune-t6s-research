package androidx.compose.material3;

import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.AbstractC0393v;
import androidx.compose.animation.core.C0388p;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.foundation.layout.AbstractC0468t;
import androidx.compose.foundation.layout.C0454e;
import androidx.compose.foundation.layout.C0455f;
import androidx.compose.foundation.layout.C0456g;
import androidx.compose.foundation.layout.C0466q;
import androidx.compose.foundation.layout.InterfaceC0457h;
import androidx.compose.foundation.layout.InterfaceC0459j;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import androidx.compose.ui.platform.AbstractC0801d0;
import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import com.iflytek.sparkchain.utils.DataUtil;
import com.yalantis.ucrop.view.CropImageView;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$IntRef;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;
import p285y.AbstractC2188c;

/* JADX INFO: renamed from: androidx.compose.material3.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0625s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f10476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f10477b;
    public static final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f10478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0388p f10479e = new C0388p(0.8f, CropImageView.DEFAULT_ASPECT_RATIO, 0.8f, 0.15f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f10480f = 24;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f10481g = 28;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f10482h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float f10483i;

    static {
        float f10 = 16;
        float f11 = 12;
        float f12 = f10 - f11;
        f10476a = f12;
        f10477b = f12;
        c = f10 - f12;
        f10478d = f11 - f12;
        float f13 = 4;
        f10482h = f13;
        f10483i = f10 - f13;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x0149  */
    /* JADX WARN: Code duplicated, block: B:111:0x014b  */
    /* JADX WARN: Code duplicated, block: B:114:0x0151  */
    /* JADX WARN: Code duplicated, block: B:117:0x015b  */
    /* JADX WARN: Code duplicated, block: B:119:0x0163  */
    /* JADX WARN: Code duplicated, block: B:120:0x0166  */
    /* JADX WARN: Code duplicated, block: B:122:0x0169  */
    /* JADX WARN: Code duplicated, block: B:123:0x016c  */
    /* JADX WARN: Code duplicated, block: B:126:0x0171  */
    /* JADX WARN: Code duplicated, block: B:127:0x0178  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:132:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:137:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:141:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x009f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:94:0x010a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0116  */
    /* JADX WARN: Type inference failed for: r2v5, types: [androidx.compose.material3.AppBarKt$BottomAppBar$6, kotlin.jvm.internal.Lambda] */
    public static final void a(androidx.compose.ui.p pVar, long j, long j2, float f10, androidx.compose.foundation.layout.U u3, androidx.compose.foundation.layout.q0 q0Var, final p051dc.o oVar, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        long jA;
        long jB;
        float f11;
        int i12;
        androidx.compose.foundation.layout.U u5;
        int i13;
        androidx.compose.foundation.layout.q0 q0Var2;
        int i14;
        int i15;
        int i16;
        androidx.compose.ui.m mVar;
        final androidx.compose.ui.p pVar2;
        float f12;
        final androidx.compose.foundation.layout.U u9;
        androidx.compose.foundation.layout.q0 q0VarB;
        long j3;
        long j9;
        float f13;
        final A a2;
        int i17;
        int i18;
        final androidx.compose.foundation.layout.q0 q0Var3;
        boolean z10;
        Object objJ;
        C0691n c0691n;
        final androidx.compose.foundation.layout.q0 q0Var4;
        final androidx.compose.foundation.layout.U u10;
        final long j10;
        final long j11;
        final float f14;
        C0699r0 c0699r0S;
        int i19;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(422438773);
        int i20 = i10 & 1;
        if (i20 != 0) {
            i11 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i11 = (c0691n2.f(pVar) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        if ((i3 & 48) == 0) {
            if ((i10 & 2) == 0) {
                jA = j;
                int i21 = c0691n2.e(jA) ? 32 : 16;
                i11 |= i21;
            } else {
                jA = j;
            }
            i11 |= i21;
        } else {
            jA = j;
        }
        if ((i3 & 384) == 0) {
            if ((i10 & 4) == 0) {
                jB = j2;
                int i22 = c0691n2.e(jB) ? 256 : 128;
                i11 |= i22;
            } else {
                jB = j2;
            }
            i11 |= i22;
        } else {
            jB = j2;
        }
        int i23 = i10 & 8;
        if (i23 == 0) {
            if ((i3 & 3072) == 0) {
                f11 = f10;
                i11 |= c0691n2.c(f11) ? 2048 : 1024;
            }
            i12 = i10 & 16;
            if (i12 != 0) {
                if ((i3 & 24576) == 0) {
                    u5 = u3;
                    if (c0691n2.f(u5)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i11 |= i13;
                }
                if ((196608 & i3) == 0) {
                    if ((i10 & 32) == 0) {
                        q0Var2 = q0Var;
                        if (c0691n2.f(q0Var2)) {
                            i19 = 131072;
                        }
                        i11 |= i19;
                    } else {
                        q0Var2 = q0Var;
                    }
                    i19 = DataUtil.SIZE_64K;
                    i11 |= i19;
                } else {
                    q0Var2 = q0Var;
                }
                if ((i10 & 64) != 0) {
                    i11 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (c0691n2.f(null)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i11 |= i14;
                }
                if ((i10 & 128) != 0) {
                    i11 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (c0691n2.h(oVar)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i11 |= i15;
                }
                if ((4793491 & i11) == 4793490 || !c0691n2.z()) {
                    c0691n2.P();
                    i16 = i3 & 1;
                    mVar = androidx.compose.ui.m.f11532a;
                    if (i16 != 0 || c0691n2.y()) {
                        if (i20 != 0) {
                            pVar2 = mVar;
                        } else {
                            pVar2 = pVar;
                        }
                        if ((i10 & 2) != 0) {
                            jA = AbstractC0655z.a(c0691n2);
                            i11 &= -113;
                        }
                        if ((i10 & 4) != 0) {
                            jB = AbstractC0572h0.b(jA, c0691n2);
                            i11 &= -897;
                        }
                        if (i23 != 0) {
                            f12 = AbstractC0655z.f10573a;
                        } else {
                            f12 = f11;
                        }
                        if (i12 != 0) {
                            u9 = AbstractC0655z.f10574b;
                        } else {
                            u9 = u5;
                        }
                        if ((i10 & 32) != 0) {
                            q0VarB = AbstractC0655z.b(c0691n2);
                            i11 &= -458753;
                        } else {
                            q0VarB = q0Var2;
                        }
                        j3 = jB;
                        j9 = jA;
                        f13 = f12;
                        a2 = null;
                        i17 = 1048576;
                        i18 = i11;
                        q0Var3 = q0VarB;
                    } else {
                        c0691n2.N();
                        if ((i10 & 2) != 0) {
                            i11 &= -113;
                        }
                        if ((i10 & 4) != 0) {
                            i11 &= -897;
                        }
                        if ((i10 & 32) != 0) {
                            i11 &= -458753;
                        }
                        long j12 = jA;
                        i18 = i11;
                        q0Var3 = q0Var2;
                        j9 = j12;
                        j3 = jB;
                        pVar2 = pVar;
                        f13 = f11;
                        u9 = u5;
                        a2 = null;
                        i17 = 1048576;
                    }
                    c0691n2.r();
                    c0691n2.U(1291864525);
                    c0691n2.q(false);
                    androidx.compose.ui.graphics.W wA = J2.a(AbstractC2188c.f38754d, c0691n2);
                    c0691n2.U(1291865671);
                    if ((3670016 & i18) == i17) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objJ = c0691n2.J();
                    if (z10 || objJ == C0681i.f10754a) {
                        objJ = new p051dc.o(a2) { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$5$1
                            final /* synthetic */ A $scrollBehavior;

                            {
                                super(3);
                            }

                            @Override // p051dc.o
                            public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                return m194invoke3p2s80s((androidx.compose.ui.layout.J) obj, (androidx.compose.ui.layout.G) obj2, ((T.a) obj3).f4778a);
                            }

                            /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
                            public final androidx.compose.ui.layout.I m194invoke3p2s80s(androidx.compose.ui.layout.J j13, androidx.compose.ui.layout.G g3, long j14) {
                                final androidx.compose.ui.layout.V vC = g3.C(j14);
                                return j13.S(vC.f11483a, p078fc.b.X(vC.f11484b + CropImageView.DEFAULT_ASPECT_RATIO), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$5$1.1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.layout.U) obj);
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(androidx.compose.ui.layout.U u11) {
                                        androidx.compose.ui.layout.U.d(u11, vC, 0, 0);
                                    }
                                });
                            }
                        };
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    int i24 = i18 << 3;
                    c0691n = c0691n2;
                    AbstractC0550c3.a(AbstractC0760q.j(pVar2, (p051dc.o) objJ).f0(mVar), wA, j9, j3, f13, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1243053520, new Function2() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i25) {
                            if ((i25 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarM = AbstractC0451b.m(androidx.compose.foundation.layout.j0.c(androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.f8717a, q0Var3), AbstractC2188c.c), u9);
                            C0456g c0456g = AbstractC0460k.f8723a;
                            androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(693286680);
                            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                            c0691n4.U(-1323940314);
                            int i26 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarM);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function2 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i26))) {
                                androidx.appcompat.widget.d1.v(i26, c0691n4, i26, function2);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        }
                    }), c0691n, (i24 & 896) | 12582912 | (i24 & 7168) | (i24 & 57344), 96);
                    q0Var4 = q0Var3;
                    u10 = u9;
                    j10 = j9;
                    j11 = j3;
                    f14 = f13;
                } else {
                    c0691n2.N();
                    pVar2 = pVar;
                    c0691n = c0691n2;
                    j10 = jA;
                    j11 = jB;
                    f14 = f11;
                    u10 = u5;
                    q0Var4 = q0Var2;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    final A a10 = null;
                    c0699r0S.f10839d = new Function2(j10, j11, f14, u10, q0Var4, a10, oVar, i3, i10) { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$7
                        final /* synthetic */ int $$changed;
                        final /* synthetic */ int $$default;
                        final /* synthetic */ long $containerColor;
                        final /* synthetic */ p051dc.o $content;
                        final /* synthetic */ long $contentColor;
                        final /* synthetic */ androidx.compose.foundation.layout.U $contentPadding;
                        final /* synthetic */ A $scrollBehavior;
                        final /* synthetic */ float $tonalElevation;
                        final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$content = oVar;
                            this.$$changed = i3;
                            this.$$default = i10;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i25) {
                            AbstractC0625s.a(this.$modifier, this.$containerColor, this.$contentColor, this.$tonalElevation, this.$contentPadding, this.$windowInsets, this.$content, interfaceC0683j2, C0663c.V(this.$$changed | 1), this.$$default);
                        }
                    };
                }
            }
            i11 |= 24576;
            u5 = u3;
            if ((196608 & i3) == 0) {
                if ((i10 & 32) == 0) {
                    q0Var2 = q0Var;
                    if (c0691n2.f(q0Var2)) {
                        i19 = 131072;
                    }
                    i11 |= i19;
                } else {
                    q0Var2 = q0Var;
                }
                i19 = DataUtil.SIZE_64K;
                i11 |= i19;
            } else {
                q0Var2 = q0Var;
            }
            if ((i10 & 64) != 0) {
                i11 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (c0691n2.f(null)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i11 |= i14;
            }
            if ((i10 & 128) != 0) {
                i11 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (c0691n2.h(oVar)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i11 |= i15;
            }
            if ((4793491 & i11) == 4793490) {
                c0691n2.P();
                i16 = i3 & 1;
                mVar = androidx.compose.ui.m.f11532a;
                if (i16 != 0) {
                    if (i20 != 0) {
                        pVar2 = mVar;
                    } else {
                        pVar2 = pVar;
                    }
                    if ((i10 & 2) != 0) {
                        jA = AbstractC0655z.a(c0691n2);
                        i11 &= -113;
                    }
                    if ((i10 & 4) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i11 &= -897;
                    }
                    if (i23 != 0) {
                        f12 = AbstractC0655z.f10573a;
                    } else {
                        f12 = f11;
                    }
                    if (i12 != 0) {
                        u9 = AbstractC0655z.f10574b;
                    } else {
                        u9 = u5;
                    }
                    if ((i10 & 32) != 0) {
                        q0VarB = AbstractC0655z.b(c0691n2);
                        i11 &= -458753;
                    } else {
                        q0VarB = q0Var2;
                    }
                    j3 = jB;
                    j9 = jA;
                    f13 = f12;
                    a2 = null;
                    i17 = 1048576;
                    i18 = i11;
                    q0Var3 = q0VarB;
                } else {
                    if (i20 != 0) {
                        pVar2 = mVar;
                    } else {
                        pVar2 = pVar;
                    }
                    if ((i10 & 2) != 0) {
                        jA = AbstractC0655z.a(c0691n2);
                        i11 &= -113;
                    }
                    if ((i10 & 4) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i11 &= -897;
                    }
                    if (i23 != 0) {
                        f12 = AbstractC0655z.f10573a;
                    } else {
                        f12 = f11;
                    }
                    if (i12 != 0) {
                        u9 = AbstractC0655z.f10574b;
                    } else {
                        u9 = u5;
                    }
                    if ((i10 & 32) != 0) {
                        q0VarB = AbstractC0655z.b(c0691n2);
                        i11 &= -458753;
                    } else {
                        q0VarB = q0Var2;
                    }
                    j3 = jB;
                    j9 = jA;
                    f13 = f12;
                    a2 = null;
                    i17 = 1048576;
                    i18 = i11;
                    q0Var3 = q0VarB;
                }
                c0691n2.r();
                c0691n2.U(1291864525);
                c0691n2.q(false);
                androidx.compose.ui.graphics.W wA2 = J2.a(AbstractC2188c.f38754d, c0691n2);
                c0691n2.U(1291865671);
                if ((3670016 & i18) == i17) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objJ = c0691n2.J();
                if (z10) {
                    objJ = new p051dc.o(a2) { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$5$1
                        final /* synthetic */ A $scrollBehavior;

                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            return m194invoke3p2s80s((androidx.compose.ui.layout.J) obj, (androidx.compose.ui.layout.G) obj2, ((T.a) obj3).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
                        public final androidx.compose.ui.layout.I m194invoke3p2s80s(androidx.compose.ui.layout.J j13, androidx.compose.ui.layout.G g3, long j14) {
                            final androidx.compose.ui.layout.V vC = g3.C(j14);
                            return j13.S(vC.f11483a, p078fc.b.X(vC.f11484b + CropImageView.DEFAULT_ASPECT_RATIO), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$5$1.1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.layout.U) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.layout.U u11) {
                                    androidx.compose.ui.layout.U.d(u11, vC, 0, 0);
                                }
                            });
                        }
                    };
                    c0691n2.d0(objJ);
                } else {
                    objJ = new p051dc.o(a2) { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$5$1
                        final /* synthetic */ A $scrollBehavior;

                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            return m194invoke3p2s80s((androidx.compose.ui.layout.J) obj, (androidx.compose.ui.layout.G) obj2, ((T.a) obj3).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
                        public final androidx.compose.ui.layout.I m194invoke3p2s80s(androidx.compose.ui.layout.J j13, androidx.compose.ui.layout.G g3, long j14) {
                            final androidx.compose.ui.layout.V vC = g3.C(j14);
                            return j13.S(vC.f11483a, p078fc.b.X(vC.f11484b + CropImageView.DEFAULT_ASPECT_RATIO), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$5$1.1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.layout.U) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.layout.U u11) {
                                    androidx.compose.ui.layout.U.d(u11, vC, 0, 0);
                                }
                            });
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                int i25 = i18 << 3;
                c0691n = c0691n2;
                AbstractC0550c3.a(AbstractC0760q.j(pVar2, (p051dc.o) objJ).f0(mVar), wA2, j9, j3, f13, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1243053520, new Function2() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                        if ((i26 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarM = AbstractC0451b.m(androidx.compose.foundation.layout.j0.c(androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.f8717a, q0Var3), AbstractC2188c.c), u9);
                        C0456g c0456g = AbstractC0460k.f8723a;
                        androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(693286680);
                        androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                        c0691n4.U(-1323940314);
                        int i27 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarM);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function2 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                            androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function2);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                        c0691n4.q(false);
                        androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                    }
                }), c0691n, (i25 & 896) | 12582912 | (i25 & 7168) | (i25 & 57344), 96);
                q0Var4 = q0Var3;
                u10 = u9;
                j10 = j9;
                j11 = j3;
                f14 = f13;
            } else {
                c0691n2.P();
                i16 = i3 & 1;
                mVar = androidx.compose.ui.m.f11532a;
                if (i16 != 0) {
                    if (i20 != 0) {
                        pVar2 = mVar;
                    } else {
                        pVar2 = pVar;
                    }
                    if ((i10 & 2) != 0) {
                        jA = AbstractC0655z.a(c0691n2);
                        i11 &= -113;
                    }
                    if ((i10 & 4) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i11 &= -897;
                    }
                    if (i23 != 0) {
                        f12 = AbstractC0655z.f10573a;
                    } else {
                        f12 = f11;
                    }
                    if (i12 != 0) {
                        u9 = AbstractC0655z.f10574b;
                    } else {
                        u9 = u5;
                    }
                    if ((i10 & 32) != 0) {
                        q0VarB = AbstractC0655z.b(c0691n2);
                        i11 &= -458753;
                    } else {
                        q0VarB = q0Var2;
                    }
                    j3 = jB;
                    j9 = jA;
                    f13 = f12;
                    a2 = null;
                    i17 = 1048576;
                    i18 = i11;
                    q0Var3 = q0VarB;
                } else {
                    if (i20 != 0) {
                        pVar2 = mVar;
                    } else {
                        pVar2 = pVar;
                    }
                    if ((i10 & 2) != 0) {
                        jA = AbstractC0655z.a(c0691n2);
                        i11 &= -113;
                    }
                    if ((i10 & 4) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i11 &= -897;
                    }
                    if (i23 != 0) {
                        f12 = AbstractC0655z.f10573a;
                    } else {
                        f12 = f11;
                    }
                    if (i12 != 0) {
                        u9 = AbstractC0655z.f10574b;
                    } else {
                        u9 = u5;
                    }
                    if ((i10 & 32) != 0) {
                        q0VarB = AbstractC0655z.b(c0691n2);
                        i11 &= -458753;
                    } else {
                        q0VarB = q0Var2;
                    }
                    j3 = jB;
                    j9 = jA;
                    f13 = f12;
                    a2 = null;
                    i17 = 1048576;
                    i18 = i11;
                    q0Var3 = q0VarB;
                }
                c0691n2.r();
                c0691n2.U(1291864525);
                c0691n2.q(false);
                androidx.compose.ui.graphics.W wA3 = J2.a(AbstractC2188c.f38754d, c0691n2);
                c0691n2.U(1291865671);
                if ((3670016 & i18) == i17) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objJ = c0691n2.J();
                if (z10) {
                    objJ = new p051dc.o(a2) { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$5$1
                        final /* synthetic */ A $scrollBehavior;

                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            return m194invoke3p2s80s((androidx.compose.ui.layout.J) obj, (androidx.compose.ui.layout.G) obj2, ((T.a) obj3).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
                        public final androidx.compose.ui.layout.I m194invoke3p2s80s(androidx.compose.ui.layout.J j13, androidx.compose.ui.layout.G g3, long j14) {
                            final androidx.compose.ui.layout.V vC = g3.C(j14);
                            return j13.S(vC.f11483a, p078fc.b.X(vC.f11484b + CropImageView.DEFAULT_ASPECT_RATIO), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$5$1.1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.layout.U) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.layout.U u11) {
                                    androidx.compose.ui.layout.U.d(u11, vC, 0, 0);
                                }
                            });
                        }
                    };
                    c0691n2.d0(objJ);
                } else {
                    objJ = new p051dc.o(a2) { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$5$1
                        final /* synthetic */ A $scrollBehavior;

                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            return m194invoke3p2s80s((androidx.compose.ui.layout.J) obj, (androidx.compose.ui.layout.G) obj2, ((T.a) obj3).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
                        public final androidx.compose.ui.layout.I m194invoke3p2s80s(androidx.compose.ui.layout.J j13, androidx.compose.ui.layout.G g3, long j14) {
                            final androidx.compose.ui.layout.V vC = g3.C(j14);
                            return j13.S(vC.f11483a, p078fc.b.X(vC.f11484b + CropImageView.DEFAULT_ASPECT_RATIO), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$5$1.1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.layout.U) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.layout.U u11) {
                                    androidx.compose.ui.layout.U.d(u11, vC, 0, 0);
                                }
                            });
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                int i26 = i18 << 3;
                c0691n = c0691n2;
                AbstractC0550c3.a(AbstractC0760q.j(pVar2, (p051dc.o) objJ).f0(mVar), wA3, j9, j3, f13, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1243053520, new Function2() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i27) {
                        if ((i27 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarM = AbstractC0451b.m(androidx.compose.foundation.layout.j0.c(androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.f8717a, q0Var3), AbstractC2188c.c), u9);
                        C0456g c0456g = AbstractC0460k.f8723a;
                        androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(693286680);
                        androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                        c0691n4.U(-1323940314);
                        int i28 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarM);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function2 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i28))) {
                            androidx.appcompat.widget.d1.v(i28, c0691n4, i28, function2);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                        c0691n4.q(false);
                        androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                    }
                }), c0691n, (i26 & 896) | 12582912 | (i26 & 7168) | (i26 & 57344), 96);
                q0Var4 = q0Var3;
                u10 = u9;
                j10 = j9;
                j11 = j3;
                f14 = f13;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                final A a11 = null;
                c0699r0S.f10839d = new Function2(j10, j11, f14, u10, q0Var4, a11, oVar, i3, i10) { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$7
                    final /* synthetic */ int $$changed;
                    final /* synthetic */ int $$default;
                    final /* synthetic */ long $containerColor;
                    final /* synthetic */ p051dc.o $content;
                    final /* synthetic */ long $contentColor;
                    final /* synthetic */ androidx.compose.foundation.layout.U $contentPadding;
                    final /* synthetic */ A $scrollBehavior;
                    final /* synthetic */ float $tonalElevation;
                    final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$content = oVar;
                        this.$$changed = i3;
                        this.$$default = i10;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i27) {
                        AbstractC0625s.a(this.$modifier, this.$containerColor, this.$contentColor, this.$tonalElevation, this.$contentPadding, this.$windowInsets, this.$content, interfaceC0683j2, C0663c.V(this.$$changed | 1), this.$$default);
                    }
                };
            }
        }
        i11 |= 3072;
        f11 = f10;
        i12 = i10 & 16;
        if (i12 != 0) {
            if ((i3 & 24576) == 0) {
                u5 = u3;
                if (c0691n2.f(u5)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i11 |= i13;
            }
            if ((196608 & i3) == 0) {
                if ((i10 & 32) == 0) {
                    q0Var2 = q0Var;
                    if (c0691n2.f(q0Var2)) {
                        i19 = 131072;
                    }
                    i11 |= i19;
                } else {
                    q0Var2 = q0Var;
                }
                i19 = DataUtil.SIZE_64K;
                i11 |= i19;
            } else {
                q0Var2 = q0Var;
            }
            if ((i10 & 64) != 0) {
                i11 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (c0691n2.f(null)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i11 |= i14;
            }
            if ((i10 & 128) != 0) {
                i11 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (c0691n2.h(oVar)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i11 |= i15;
            }
            if ((4793491 & i11) == 4793490) {
                c0691n2.P();
                i16 = i3 & 1;
                mVar = androidx.compose.ui.m.f11532a;
                if (i16 != 0) {
                    if (i20 != 0) {
                        pVar2 = mVar;
                    } else {
                        pVar2 = pVar;
                    }
                    if ((i10 & 2) != 0) {
                        jA = AbstractC0655z.a(c0691n2);
                        i11 &= -113;
                    }
                    if ((i10 & 4) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i11 &= -897;
                    }
                    if (i23 != 0) {
                        f12 = AbstractC0655z.f10573a;
                    } else {
                        f12 = f11;
                    }
                    if (i12 != 0) {
                        u9 = AbstractC0655z.f10574b;
                    } else {
                        u9 = u5;
                    }
                    if ((i10 & 32) != 0) {
                        q0VarB = AbstractC0655z.b(c0691n2);
                        i11 &= -458753;
                    } else {
                        q0VarB = q0Var2;
                    }
                    j3 = jB;
                    j9 = jA;
                    f13 = f12;
                    a2 = null;
                    i17 = 1048576;
                    i18 = i11;
                    q0Var3 = q0VarB;
                } else {
                    if (i20 != 0) {
                        pVar2 = mVar;
                    } else {
                        pVar2 = pVar;
                    }
                    if ((i10 & 2) != 0) {
                        jA = AbstractC0655z.a(c0691n2);
                        i11 &= -113;
                    }
                    if ((i10 & 4) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i11 &= -897;
                    }
                    if (i23 != 0) {
                        f12 = AbstractC0655z.f10573a;
                    } else {
                        f12 = f11;
                    }
                    if (i12 != 0) {
                        u9 = AbstractC0655z.f10574b;
                    } else {
                        u9 = u5;
                    }
                    if ((i10 & 32) != 0) {
                        q0VarB = AbstractC0655z.b(c0691n2);
                        i11 &= -458753;
                    } else {
                        q0VarB = q0Var2;
                    }
                    j3 = jB;
                    j9 = jA;
                    f13 = f12;
                    a2 = null;
                    i17 = 1048576;
                    i18 = i11;
                    q0Var3 = q0VarB;
                }
                c0691n2.r();
                c0691n2.U(1291864525);
                c0691n2.q(false);
                androidx.compose.ui.graphics.W wA4 = J2.a(AbstractC2188c.f38754d, c0691n2);
                c0691n2.U(1291865671);
                if ((3670016 & i18) == i17) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objJ = c0691n2.J();
                if (z10) {
                    objJ = new p051dc.o(a2) { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$5$1
                        final /* synthetic */ A $scrollBehavior;

                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            return m194invoke3p2s80s((androidx.compose.ui.layout.J) obj, (androidx.compose.ui.layout.G) obj2, ((T.a) obj3).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
                        public final androidx.compose.ui.layout.I m194invoke3p2s80s(androidx.compose.ui.layout.J j13, androidx.compose.ui.layout.G g3, long j14) {
                            final androidx.compose.ui.layout.V vC = g3.C(j14);
                            return j13.S(vC.f11483a, p078fc.b.X(vC.f11484b + CropImageView.DEFAULT_ASPECT_RATIO), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$5$1.1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.layout.U) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.layout.U u11) {
                                    androidx.compose.ui.layout.U.d(u11, vC, 0, 0);
                                }
                            });
                        }
                    };
                    c0691n2.d0(objJ);
                } else {
                    objJ = new p051dc.o(a2) { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$5$1
                        final /* synthetic */ A $scrollBehavior;

                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            return m194invoke3p2s80s((androidx.compose.ui.layout.J) obj, (androidx.compose.ui.layout.G) obj2, ((T.a) obj3).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
                        public final androidx.compose.ui.layout.I m194invoke3p2s80s(androidx.compose.ui.layout.J j13, androidx.compose.ui.layout.G g3, long j14) {
                            final androidx.compose.ui.layout.V vC = g3.C(j14);
                            return j13.S(vC.f11483a, p078fc.b.X(vC.f11484b + CropImageView.DEFAULT_ASPECT_RATIO), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$5$1.1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.layout.U) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.layout.U u11) {
                                    androidx.compose.ui.layout.U.d(u11, vC, 0, 0);
                                }
                            });
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                int i27 = i18 << 3;
                c0691n = c0691n2;
                AbstractC0550c3.a(AbstractC0760q.j(pVar2, (p051dc.o) objJ).f0(mVar), wA4, j9, j3, f13, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1243053520, new Function2() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i28) {
                        if ((i28 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarM = AbstractC0451b.m(androidx.compose.foundation.layout.j0.c(androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.f8717a, q0Var3), AbstractC2188c.c), u9);
                        C0456g c0456g = AbstractC0460k.f8723a;
                        androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(693286680);
                        androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                        c0691n4.U(-1323940314);
                        int i29 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarM);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function2 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i29))) {
                            androidx.appcompat.widget.d1.v(i29, c0691n4, i29, function2);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                        c0691n4.q(false);
                        androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                    }
                }), c0691n, (i27 & 896) | 12582912 | (i27 & 7168) | (i27 & 57344), 96);
                q0Var4 = q0Var3;
                u10 = u9;
                j10 = j9;
                j11 = j3;
                f14 = f13;
            } else {
                c0691n2.P();
                i16 = i3 & 1;
                mVar = androidx.compose.ui.m.f11532a;
                if (i16 != 0) {
                    if (i20 != 0) {
                        pVar2 = mVar;
                    } else {
                        pVar2 = pVar;
                    }
                    if ((i10 & 2) != 0) {
                        jA = AbstractC0655z.a(c0691n2);
                        i11 &= -113;
                    }
                    if ((i10 & 4) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i11 &= -897;
                    }
                    if (i23 != 0) {
                        f12 = AbstractC0655z.f10573a;
                    } else {
                        f12 = f11;
                    }
                    if (i12 != 0) {
                        u9 = AbstractC0655z.f10574b;
                    } else {
                        u9 = u5;
                    }
                    if ((i10 & 32) != 0) {
                        q0VarB = AbstractC0655z.b(c0691n2);
                        i11 &= -458753;
                    } else {
                        q0VarB = q0Var2;
                    }
                    j3 = jB;
                    j9 = jA;
                    f13 = f12;
                    a2 = null;
                    i17 = 1048576;
                    i18 = i11;
                    q0Var3 = q0VarB;
                } else {
                    if (i20 != 0) {
                        pVar2 = mVar;
                    } else {
                        pVar2 = pVar;
                    }
                    if ((i10 & 2) != 0) {
                        jA = AbstractC0655z.a(c0691n2);
                        i11 &= -113;
                    }
                    if ((i10 & 4) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i11 &= -897;
                    }
                    if (i23 != 0) {
                        f12 = AbstractC0655z.f10573a;
                    } else {
                        f12 = f11;
                    }
                    if (i12 != 0) {
                        u9 = AbstractC0655z.f10574b;
                    } else {
                        u9 = u5;
                    }
                    if ((i10 & 32) != 0) {
                        q0VarB = AbstractC0655z.b(c0691n2);
                        i11 &= -458753;
                    } else {
                        q0VarB = q0Var2;
                    }
                    j3 = jB;
                    j9 = jA;
                    f13 = f12;
                    a2 = null;
                    i17 = 1048576;
                    i18 = i11;
                    q0Var3 = q0VarB;
                }
                c0691n2.r();
                c0691n2.U(1291864525);
                c0691n2.q(false);
                androidx.compose.ui.graphics.W wA5 = J2.a(AbstractC2188c.f38754d, c0691n2);
                c0691n2.U(1291865671);
                if ((3670016 & i18) == i17) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objJ = c0691n2.J();
                if (z10) {
                    objJ = new p051dc.o(a2) { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$5$1
                        final /* synthetic */ A $scrollBehavior;

                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            return m194invoke3p2s80s((androidx.compose.ui.layout.J) obj, (androidx.compose.ui.layout.G) obj2, ((T.a) obj3).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
                        public final androidx.compose.ui.layout.I m194invoke3p2s80s(androidx.compose.ui.layout.J j13, androidx.compose.ui.layout.G g3, long j14) {
                            final androidx.compose.ui.layout.V vC = g3.C(j14);
                            return j13.S(vC.f11483a, p078fc.b.X(vC.f11484b + CropImageView.DEFAULT_ASPECT_RATIO), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$5$1.1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.layout.U) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.layout.U u11) {
                                    androidx.compose.ui.layout.U.d(u11, vC, 0, 0);
                                }
                            });
                        }
                    };
                    c0691n2.d0(objJ);
                } else {
                    objJ = new p051dc.o(a2) { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$5$1
                        final /* synthetic */ A $scrollBehavior;

                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            return m194invoke3p2s80s((androidx.compose.ui.layout.J) obj, (androidx.compose.ui.layout.G) obj2, ((T.a) obj3).f4778a);
                        }

                        /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
                        public final androidx.compose.ui.layout.I m194invoke3p2s80s(androidx.compose.ui.layout.J j13, androidx.compose.ui.layout.G g3, long j14) {
                            final androidx.compose.ui.layout.V vC = g3.C(j14);
                            return j13.S(vC.f11483a, p078fc.b.X(vC.f11484b + CropImageView.DEFAULT_ASPECT_RATIO), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$5$1.1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.layout.U) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.layout.U u11) {
                                    androidx.compose.ui.layout.U.d(u11, vC, 0, 0);
                                }
                            });
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                int i28 = i18 << 3;
                c0691n = c0691n2;
                AbstractC0550c3.a(AbstractC0760q.j(pVar2, (p051dc.o) objJ).f0(mVar), wA5, j9, j3, f13, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1243053520, new Function2() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i29) {
                        if ((i29 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarM = AbstractC0451b.m(androidx.compose.foundation.layout.j0.c(androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.f8717a, q0Var3), AbstractC2188c.c), u9);
                        C0456g c0456g = AbstractC0460k.f8723a;
                        androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(693286680);
                        androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                        c0691n4.U(-1323940314);
                        int i210 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarM);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function2 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i210))) {
                            androidx.appcompat.widget.d1.v(i210, c0691n4, i210, function2);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                        c0691n4.q(false);
                        androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                    }
                }), c0691n, (i28 & 896) | 12582912 | (i28 & 7168) | (i28 & 57344), 96);
                q0Var4 = q0Var3;
                u10 = u9;
                j10 = j9;
                j11 = j3;
                f14 = f13;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                final A a12 = null;
                c0699r0S.f10839d = new Function2(j10, j11, f14, u10, q0Var4, a12, oVar, i3, i10) { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$7
                    final /* synthetic */ int $$changed;
                    final /* synthetic */ int $$default;
                    final /* synthetic */ long $containerColor;
                    final /* synthetic */ p051dc.o $content;
                    final /* synthetic */ long $contentColor;
                    final /* synthetic */ androidx.compose.foundation.layout.U $contentPadding;
                    final /* synthetic */ A $scrollBehavior;
                    final /* synthetic */ float $tonalElevation;
                    final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$content = oVar;
                        this.$$changed = i3;
                        this.$$default = i10;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i29) {
                        AbstractC0625s.a(this.$modifier, this.$containerColor, this.$contentColor, this.$tonalElevation, this.$contentPadding, this.$windowInsets, this.$content, interfaceC0683j2, C0663c.V(this.$$changed | 1), this.$$default);
                    }
                };
            }
        }
        i11 |= 24576;
        u5 = u3;
        if ((196608 & i3) == 0) {
            if ((i10 & 32) == 0) {
                q0Var2 = q0Var;
                if (c0691n2.f(q0Var2)) {
                    i19 = 131072;
                }
                i11 |= i19;
            } else {
                q0Var2 = q0Var;
            }
            i19 = DataUtil.SIZE_64K;
            i11 |= i19;
        } else {
            q0Var2 = q0Var;
        }
        if ((i10 & 64) != 0) {
            i11 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (c0691n2.f(null)) {
                i14 = 1048576;
            } else {
                i14 = 524288;
            }
            i11 |= i14;
        }
        if ((i10 & 128) != 0) {
            i11 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (c0691n2.h(oVar)) {
                i15 = 8388608;
            } else {
                i15 = 4194304;
            }
            i11 |= i15;
        }
        if ((4793491 & i11) == 4793490) {
            c0691n2.P();
            i16 = i3 & 1;
            mVar = androidx.compose.ui.m.f11532a;
            if (i16 != 0) {
                if (i20 != 0) {
                    pVar2 = mVar;
                } else {
                    pVar2 = pVar;
                }
                if ((i10 & 2) != 0) {
                    jA = AbstractC0655z.a(c0691n2);
                    i11 &= -113;
                }
                if ((i10 & 4) != 0) {
                    jB = AbstractC0572h0.b(jA, c0691n2);
                    i11 &= -897;
                }
                if (i23 != 0) {
                    f12 = AbstractC0655z.f10573a;
                } else {
                    f12 = f11;
                }
                if (i12 != 0) {
                    u9 = AbstractC0655z.f10574b;
                } else {
                    u9 = u5;
                }
                if ((i10 & 32) != 0) {
                    q0VarB = AbstractC0655z.b(c0691n2);
                    i11 &= -458753;
                } else {
                    q0VarB = q0Var2;
                }
                j3 = jB;
                j9 = jA;
                f13 = f12;
                a2 = null;
                i17 = 1048576;
                i18 = i11;
                q0Var3 = q0VarB;
            } else {
                if (i20 != 0) {
                    pVar2 = mVar;
                } else {
                    pVar2 = pVar;
                }
                if ((i10 & 2) != 0) {
                    jA = AbstractC0655z.a(c0691n2);
                    i11 &= -113;
                }
                if ((i10 & 4) != 0) {
                    jB = AbstractC0572h0.b(jA, c0691n2);
                    i11 &= -897;
                }
                if (i23 != 0) {
                    f12 = AbstractC0655z.f10573a;
                } else {
                    f12 = f11;
                }
                if (i12 != 0) {
                    u9 = AbstractC0655z.f10574b;
                } else {
                    u9 = u5;
                }
                if ((i10 & 32) != 0) {
                    q0VarB = AbstractC0655z.b(c0691n2);
                    i11 &= -458753;
                } else {
                    q0VarB = q0Var2;
                }
                j3 = jB;
                j9 = jA;
                f13 = f12;
                a2 = null;
                i17 = 1048576;
                i18 = i11;
                q0Var3 = q0VarB;
            }
            c0691n2.r();
            c0691n2.U(1291864525);
            c0691n2.q(false);
            androidx.compose.ui.graphics.W wA6 = J2.a(AbstractC2188c.f38754d, c0691n2);
            c0691n2.U(1291865671);
            if ((3670016 & i18) == i17) {
                z10 = true;
            } else {
                z10 = false;
            }
            objJ = c0691n2.J();
            if (z10) {
                objJ = new p051dc.o(a2) { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$5$1
                    final /* synthetic */ A $scrollBehavior;

                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m194invoke3p2s80s((androidx.compose.ui.layout.J) obj, (androidx.compose.ui.layout.G) obj2, ((T.a) obj3).f4778a);
                    }

                    /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
                    public final androidx.compose.ui.layout.I m194invoke3p2s80s(androidx.compose.ui.layout.J j13, androidx.compose.ui.layout.G g3, long j14) {
                        final androidx.compose.ui.layout.V vC = g3.C(j14);
                        return j13.S(vC.f11483a, p078fc.b.X(vC.f11484b + CropImageView.DEFAULT_ASPECT_RATIO), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$5$1.1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.layout.U) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.layout.U u11) {
                                androidx.compose.ui.layout.U.d(u11, vC, 0, 0);
                            }
                        });
                    }
                };
                c0691n2.d0(objJ);
            } else {
                objJ = new p051dc.o(a2) { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$5$1
                    final /* synthetic */ A $scrollBehavior;

                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m194invoke3p2s80s((androidx.compose.ui.layout.J) obj, (androidx.compose.ui.layout.G) obj2, ((T.a) obj3).f4778a);
                    }

                    /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
                    public final androidx.compose.ui.layout.I m194invoke3p2s80s(androidx.compose.ui.layout.J j13, androidx.compose.ui.layout.G g3, long j14) {
                        final androidx.compose.ui.layout.V vC = g3.C(j14);
                        return j13.S(vC.f11483a, p078fc.b.X(vC.f11484b + CropImageView.DEFAULT_ASPECT_RATIO), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$5$1.1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.layout.U) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.layout.U u11) {
                                androidx.compose.ui.layout.U.d(u11, vC, 0, 0);
                            }
                        });
                    }
                };
                c0691n2.d0(objJ);
            }
            c0691n2.q(false);
            int i29 = i18 << 3;
            c0691n = c0691n2;
            AbstractC0550c3.a(AbstractC0760q.j(pVar2, (p051dc.o) objJ).f0(mVar), wA6, j9, j3, f13, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1243053520, new Function2() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i210) {
                    if ((i210 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    androidx.compose.ui.p pVarM = AbstractC0451b.m(androidx.compose.foundation.layout.j0.c(androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.f8717a, q0Var3), AbstractC2188c.c), u9);
                    C0456g c0456g = AbstractC0460k.f8723a;
                    androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                    p051dc.o oVar2 = oVar;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(693286680);
                    androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                    c0691n4.U(-1323940314);
                    int i211 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarM);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar);
                    } else {
                        c0691n4.g0();
                    }
                    C0663c.R(c0691n4, hA, C0775g.f11722f);
                    C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function2 = C0775g.f11723g;
                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i211))) {
                        androidx.appcompat.widget.d1.v(i211, c0691n4, i211, function2);
                    }
                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                    oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                    c0691n4.q(false);
                    androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                }
            }), c0691n, (i29 & 896) | 12582912 | (i29 & 7168) | (i29 & 57344), 96);
            q0Var4 = q0Var3;
            u10 = u9;
            j10 = j9;
            j11 = j3;
            f14 = f13;
        } else {
            c0691n2.P();
            i16 = i3 & 1;
            mVar = androidx.compose.ui.m.f11532a;
            if (i16 != 0) {
                if (i20 != 0) {
                    pVar2 = mVar;
                } else {
                    pVar2 = pVar;
                }
                if ((i10 & 2) != 0) {
                    jA = AbstractC0655z.a(c0691n2);
                    i11 &= -113;
                }
                if ((i10 & 4) != 0) {
                    jB = AbstractC0572h0.b(jA, c0691n2);
                    i11 &= -897;
                }
                if (i23 != 0) {
                    f12 = AbstractC0655z.f10573a;
                } else {
                    f12 = f11;
                }
                if (i12 != 0) {
                    u9 = AbstractC0655z.f10574b;
                } else {
                    u9 = u5;
                }
                if ((i10 & 32) != 0) {
                    q0VarB = AbstractC0655z.b(c0691n2);
                    i11 &= -458753;
                } else {
                    q0VarB = q0Var2;
                }
                j3 = jB;
                j9 = jA;
                f13 = f12;
                a2 = null;
                i17 = 1048576;
                i18 = i11;
                q0Var3 = q0VarB;
            } else {
                if (i20 != 0) {
                    pVar2 = mVar;
                } else {
                    pVar2 = pVar;
                }
                if ((i10 & 2) != 0) {
                    jA = AbstractC0655z.a(c0691n2);
                    i11 &= -113;
                }
                if ((i10 & 4) != 0) {
                    jB = AbstractC0572h0.b(jA, c0691n2);
                    i11 &= -897;
                }
                if (i23 != 0) {
                    f12 = AbstractC0655z.f10573a;
                } else {
                    f12 = f11;
                }
                if (i12 != 0) {
                    u9 = AbstractC0655z.f10574b;
                } else {
                    u9 = u5;
                }
                if ((i10 & 32) != 0) {
                    q0VarB = AbstractC0655z.b(c0691n2);
                    i11 &= -458753;
                } else {
                    q0VarB = q0Var2;
                }
                j3 = jB;
                j9 = jA;
                f13 = f12;
                a2 = null;
                i17 = 1048576;
                i18 = i11;
                q0Var3 = q0VarB;
            }
            c0691n2.r();
            c0691n2.U(1291864525);
            c0691n2.q(false);
            androidx.compose.ui.graphics.W wA7 = J2.a(AbstractC2188c.f38754d, c0691n2);
            c0691n2.U(1291865671);
            if ((3670016 & i18) == i17) {
                z10 = true;
            } else {
                z10 = false;
            }
            objJ = c0691n2.J();
            if (z10) {
                objJ = new p051dc.o(a2) { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$5$1
                    final /* synthetic */ A $scrollBehavior;

                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m194invoke3p2s80s((androidx.compose.ui.layout.J) obj, (androidx.compose.ui.layout.G) obj2, ((T.a) obj3).f4778a);
                    }

                    /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
                    public final androidx.compose.ui.layout.I m194invoke3p2s80s(androidx.compose.ui.layout.J j13, androidx.compose.ui.layout.G g3, long j14) {
                        final androidx.compose.ui.layout.V vC = g3.C(j14);
                        return j13.S(vC.f11483a, p078fc.b.X(vC.f11484b + CropImageView.DEFAULT_ASPECT_RATIO), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$5$1.1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.layout.U) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.layout.U u11) {
                                androidx.compose.ui.layout.U.d(u11, vC, 0, 0);
                            }
                        });
                    }
                };
                c0691n2.d0(objJ);
            } else {
                objJ = new p051dc.o(a2) { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$5$1
                    final /* synthetic */ A $scrollBehavior;

                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m194invoke3p2s80s((androidx.compose.ui.layout.J) obj, (androidx.compose.ui.layout.G) obj2, ((T.a) obj3).f4778a);
                    }

                    /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
                    public final androidx.compose.ui.layout.I m194invoke3p2s80s(androidx.compose.ui.layout.J j13, androidx.compose.ui.layout.G g3, long j14) {
                        final androidx.compose.ui.layout.V vC = g3.C(j14);
                        return j13.S(vC.f11483a, p078fc.b.X(vC.f11484b + CropImageView.DEFAULT_ASPECT_RATIO), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$5$1.1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.layout.U) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.layout.U u11) {
                                androidx.compose.ui.layout.U.d(u11, vC, 0, 0);
                            }
                        });
                    }
                };
                c0691n2.d0(objJ);
            }
            c0691n2.q(false);
            int i210 = i18 << 3;
            c0691n = c0691n2;
            AbstractC0550c3.a(AbstractC0760q.j(pVar2, (p051dc.o) objJ).f0(mVar), wA7, j9, j3, f13, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1243053520, new Function2() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i211) {
                    if ((i211 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    androidx.compose.ui.p pVarM = AbstractC0451b.m(androidx.compose.foundation.layout.j0.c(androidx.compose.foundation.layout.u0.c(androidx.compose.foundation.layout.j0.f8717a, q0Var3), AbstractC2188c.c), u9);
                    C0456g c0456g = AbstractC0460k.f8723a;
                    androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                    p051dc.o oVar2 = oVar;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(693286680);
                    androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                    c0691n4.U(-1323940314);
                    int i212 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarM);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar);
                    } else {
                        c0691n4.g0();
                    }
                    C0663c.R(c0691n4, hA, C0775g.f11722f);
                    C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function2 = C0775g.f11723g;
                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i212))) {
                        androidx.appcompat.widget.d1.v(i212, c0691n4, i212, function2);
                    }
                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                    oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                    c0691n4.q(false);
                    androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                }
            }), c0691n, (i210 & 896) | 12582912 | (i210 & 7168) | (i210 & 57344), 96);
            q0Var4 = q0Var3;
            u10 = u9;
            j10 = j9;
            j11 = j3;
            f14 = f13;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            final A a13 = null;
            c0699r0S.f10839d = new Function2(j10, j11, f14, u10, q0Var4, a13, oVar, i3, i10) { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$7
                final /* synthetic */ int $$changed;
                final /* synthetic */ int $$default;
                final /* synthetic */ long $containerColor;
                final /* synthetic */ p051dc.o $content;
                final /* synthetic */ long $contentColor;
                final /* synthetic */ androidx.compose.foundation.layout.U $contentPadding;
                final /* synthetic */ A $scrollBehavior;
                final /* synthetic */ float $tonalElevation;
                final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                    this.$content = oVar;
                    this.$$changed = i3;
                    this.$$default = i10;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i211) {
                    AbstractC0625s.a(this.$modifier, this.$containerColor, this.$contentColor, this.$tonalElevation, this.$contentPadding, this.$windowInsets, this.$content, interfaceC0683j2, C0663c.V(this.$$changed | 1), this.$$default);
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x011d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0135  */
    /* JADX WARN: Code duplicated, block: B:109:0x0142  */
    /* JADX WARN: Code duplicated, block: B:123:0x016b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x016d  */
    /* JADX WARN: Code duplicated, block: B:125:0x0170  */
    /* JADX WARN: Code duplicated, block: B:127:0x0174  */
    /* JADX WARN: Code duplicated, block: B:130:0x0179  */
    /* JADX WARN: Code duplicated, block: B:133:0x0183  */
    /* JADX WARN: Code duplicated, block: B:135:0x018b  */
    /* JADX WARN: Code duplicated, block: B:136:0x018e  */
    /* JADX WARN: Code duplicated, block: B:138:0x0191  */
    /* JADX WARN: Code duplicated, block: B:139:0x0194  */
    /* JADX WARN: Code duplicated, block: B:142:0x019a  */
    /* JADX WARN: Code duplicated, block: B:143:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:148:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:39:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x007c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:53:0x008b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0091  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:61:0x009d  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:83:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:89:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:94:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:96:0x0103  */
    /* JADX WARN: Code duplicated, block: B:98:0x0109  */
    /* JADX WARN: Code duplicated, block: B:99:0x010c  */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.material3.AppBarKt$BottomAppBar$2, kotlin.jvm.internal.Lambda] */
    public static final void b(final p051dc.o oVar, androidx.compose.ui.p pVar, Function2 function2, long j, long j2, float f10, androidx.compose.foundation.layout.U u3, androidx.compose.foundation.layout.q0 q0Var, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        int i12;
        final Function2 function3;
        int i13;
        long jA;
        long jB;
        int i14;
        float f11;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        androidx.compose.ui.p pVar2;
        float f12;
        androidx.compose.foundation.layout.U u5;
        androidx.compose.foundation.layout.q0 q0VarB;
        float f13;
        long j3;
        androidx.compose.foundation.layout.U u9;
        androidx.compose.foundation.layout.q0 q0Var2;
        androidx.compose.ui.p pVar3;
        C0691n c0691n;
        final Function2 function4;
        final androidx.compose.ui.p pVar4;
        final long j9;
        final long j10;
        final float f14;
        final androidx.compose.foundation.layout.U u10;
        final androidx.compose.foundation.layout.q0 q0Var3;
        C0699r0 c0699r0S;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-1044837119);
        if ((i10 & 1) != 0) {
            i11 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i11 = (c0691n2.h(oVar) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        int i22 = i10 & 2;
        if (i22 == 0) {
            if ((i3 & 48) == 0) {
                i11 |= c0691n2.f(pVar) ? 32 : 16;
            }
            i12 = i10 & 4;
            if (i12 != 0) {
                if ((i3 & 384) == 0) {
                    function3 = function2;
                    if (c0691n2.h(function3)) {
                        i13 = 256;
                    } else {
                        i13 = 128;
                    }
                    i11 |= i13;
                }
                if ((i3 & 3072) == 0) {
                    if ((i10 & 8) == 0) {
                        jA = j;
                        int i23 = c0691n2.e(jA) ? 2048 : 1024;
                        i11 |= i23;
                    } else {
                        jA = j;
                    }
                    i11 |= i23;
                } else {
                    jA = j;
                }
                if ((i3 & 24576) == 0) {
                    if ((i10 & 16) == 0) {
                        jB = j2;
                        int i24 = c0691n2.e(jB) ? 16384 : 8192;
                        i11 |= i24;
                    } else {
                        jB = j2;
                    }
                    i11 |= i24;
                } else {
                    jB = j2;
                }
                i14 = i10 & 32;
                if (i14 != 0) {
                    if ((196608 & i3) == 0) {
                        f11 = f10;
                        if (c0691n2.c(f11)) {
                            i15 = 131072;
                        } else {
                            i15 = DataUtil.SIZE_64K;
                        }
                        i11 |= i15;
                    }
                    i16 = i10 & 64;
                    if (i16 != 0) {
                        i18 = i11 | 1572864;
                    } else {
                        i17 = i11;
                        if ((i3 & 1572864) == 0) {
                            if (c0691n2.f(u3)) {
                                i19 = 1048576;
                            } else {
                                i19 = 524288;
                            }
                            i18 = i17 | i19;
                        } else {
                            i18 = i17;
                        }
                    }
                    if ((i3 & 12582912) != 0) {
                        i18 |= ((i10 & 128) == 0 || !c0691n2.f(q0Var)) ? 4194304 : 8388608;
                    }
                    if ((i10 & 256) != 0) {
                        i18 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (c0691n2.f(null)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i18 |= i20;
                    }
                    i21 = i18;
                    if ((i21 & 38347923) == 38347922 || !c0691n2.z()) {
                        c0691n2.P();
                        if ((i3 & 1) != 0 || c0691n2.y()) {
                            if (i22 != 0) {
                                pVar2 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar2 = pVar;
                            }
                            if (i12 != 0) {
                                function3 = null;
                            }
                            if ((i10 & 8) != 0) {
                                jA = AbstractC0655z.a(c0691n2);
                                i21 &= -7169;
                            }
                            if ((i10 & 16) != 0) {
                                jB = AbstractC0572h0.b(jA, c0691n2);
                                i21 &= -57345;
                            }
                            if (i14 != 0) {
                                f12 = AbstractC0655z.f10573a;
                            } else {
                                f12 = f11;
                            }
                            if (i16 != 0) {
                                u5 = AbstractC0655z.f10574b;
                            } else {
                                u5 = u3;
                            }
                            if ((i10 & 128) != 0) {
                                q0VarB = AbstractC0655z.b(c0691n2);
                                i21 &= -29360129;
                            } else {
                                q0VarB = q0Var;
                            }
                            f13 = f12;
                            j3 = jA;
                            u9 = u5;
                            q0Var2 = q0VarB;
                            pVar3 = pVar2;
                        } else {
                            c0691n2.N();
                            if ((i10 & 8) != 0) {
                                i21 &= -7169;
                            }
                            if ((i10 & 16) != 0) {
                                i21 &= -57345;
                            }
                            if ((i10 & 128) != 0) {
                                i21 &= -29360129;
                            }
                            u9 = u3;
                            q0Var2 = q0Var;
                            j3 = jA;
                            f13 = f11;
                            pVar3 = pVar;
                        }
                        long j11 = jB;
                        c0691n2.r();
                        int i25 = 12582912 | ((i21 >> 3) & 14);
                        int i26 = i21 >> 6;
                        c0691n = c0691n2;
                        a(pVar3, j3, j11, f13, u9, q0Var2, androidx.compose.runtime.internal.b.b(c0691n2, 1566394874, new p051dc.o() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // p051dc.o
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((androidx.compose.foundation.layout.e0) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.foundation.layout.e0 e0Var, InterfaceC0683j interfaceC0683j2, int i27) {
                                int i28;
                                if ((i27 & 6) == 0) {
                                    i28 = i27 | (((C0691n) interfaceC0683j2).f(e0Var) ? 4 : 2);
                                } else {
                                    i28 = i27;
                                }
                                if ((i28 & 19) == 18) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                androidx.compose.ui.p pVarA = e0Var.a(androidx.compose.ui.m.f11532a, 1.0f);
                                C0456g c0456g = AbstractC0460k.f8723a;
                                androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                                p051dc.o oVar2 = oVar;
                                C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                c0691n4.U(693286680);
                                androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                                c0691n4.U(-1323940314);
                                int i29 = c0691n4.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                                c0691n4.X();
                                if (c0691n4.f10797O) {
                                    c0691n4.l(aVar);
                                } else {
                                    c0691n4.g0();
                                }
                                Function2 function5 = C0775g.f11722f;
                                C0663c.R(c0691n4, hA, function5);
                                Function2 function6 = C0775g.f11721e;
                                C0663c.R(c0691n4, interfaceC0688l0M, function6);
                                Function2 function7 = C0775g.f11723g;
                                if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i29))) {
                                    androidx.appcompat.widget.d1.v(i29, c0691n4, i29, function7);
                                }
                                androidx.appcompat.widget.d1.y(c0691n4, aVarL, c0691n4, 0, 2058660585);
                                oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                                c0691n4.q(false);
                                androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                                if (function3 != null) {
                                    androidx.compose.ui.p pVarQ = AbstractC0451b.q(androidx.compose.foundation.layout.j0.f8718b, CropImageView.DEFAULT_ASPECT_RATIO, AbstractC0625s.f10478d, AbstractC0625s.c, CropImageView.DEFAULT_ASPECT_RATIO, 9);
                                    androidx.compose.ui.i iVar = androidx.compose.ui.b.f11017a;
                                    Function2 function8 = function3;
                                    c0691n4.U(733328855);
                                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n4);
                                    c0691n4.U(-1323940314);
                                    int i30 = c0691n4.f10798P;
                                    InterfaceC0688l0 interfaceC0688l0M2 = c0691n4.m();
                                    androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarQ);
                                    c0691n4.X();
                                    if (c0691n4.f10797O) {
                                        c0691n4.l(aVar);
                                    } else {
                                        c0691n4.g0();
                                    }
                                    C0663c.R(c0691n4, hC, function5);
                                    C0663c.R(c0691n4, interfaceC0688l0M2, function6);
                                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i30))) {
                                        androidx.appcompat.widget.d1.v(i30, c0691n4, i30, function7);
                                    }
                                    androidx.appcompat.widget.d1.y(c0691n4, aVarL2, c0691n4, 0, 2058660585);
                                    androidx.appcompat.widget.d1.D(function8, c0691n4, 0, false, true);
                                    c0691n4.q(false);
                                    c0691n4.q(false);
                                }
                            }
                        }), c0691n, i25 | (i26 & 112) | (i26 & 896) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (i26 & 3670016), 0);
                        function4 = function3;
                        pVar4 = pVar3;
                        j9 = j3;
                        j10 = j11;
                        f14 = f13;
                        u10 = u9;
                        q0Var3 = q0Var2;
                    } else {
                        c0691n2.N();
                        pVar4 = pVar;
                        c0691n = c0691n2;
                        function4 = function3;
                        j9 = jA;
                        j10 = jB;
                        f14 = f11;
                        u10 = u3;
                        q0Var3 = q0Var;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        final A a2 = null;
                        c0699r0S.f10839d = new Function2(pVar4, function4, j9, j10, f14, u10, q0Var3, a2, i3, i10) { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$3
                            final /* synthetic */ int $$changed;
                            final /* synthetic */ int $$default;
                            final /* synthetic */ long $containerColor;
                            final /* synthetic */ long $contentColor;
                            final /* synthetic */ androidx.compose.foundation.layout.U $contentPadding;
                            final /* synthetic */ Function2 $floatingActionButton;
                            final /* synthetic */ androidx.compose.ui.p $modifier;
                            final /* synthetic */ A $scrollBehavior;
                            final /* synthetic */ float $tonalElevation;
                            final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                                this.$$changed = i3;
                                this.$$default = i10;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i27) {
                                AbstractC0625s.b(this.$actions, this.$modifier, this.$floatingActionButton, this.$containerColor, this.$contentColor, this.$tonalElevation, this.$contentPadding, this.$windowInsets, interfaceC0683j2, C0663c.V(this.$$changed | 1), this.$$default);
                            }
                        };
                    }
                }
                i11 |= 196608;
                f11 = f10;
                i16 = i10 & 64;
                if (i16 != 0) {
                    i18 = i11 | 1572864;
                } else {
                    i17 = i11;
                    if ((i3 & 1572864) == 0) {
                        if (c0691n2.f(u3)) {
                            i19 = 1048576;
                        } else {
                            i19 = 524288;
                        }
                        i18 = i17 | i19;
                    } else {
                        i18 = i17;
                    }
                }
                if ((i3 & 12582912) != 0) {
                    i18 |= ((i10 & 128) == 0 || !c0691n2.f(q0Var)) ? 4194304 : 8388608;
                }
                if ((i10 & 256) != 0) {
                    i18 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (c0691n2.f(null)) {
                        i20 = 67108864;
                    } else {
                        i20 = 33554432;
                    }
                    i18 |= i20;
                }
                i21 = i18;
                if ((i21 & 38347923) == 38347922) {
                    c0691n2.P();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i12 != 0) {
                            function3 = null;
                        }
                        if ((i10 & 8) != 0) {
                            jA = AbstractC0655z.a(c0691n2);
                            i21 &= -7169;
                        }
                        if ((i10 & 16) != 0) {
                            jB = AbstractC0572h0.b(jA, c0691n2);
                            i21 &= -57345;
                        }
                        if (i14 != 0) {
                            f12 = AbstractC0655z.f10573a;
                        } else {
                            f12 = f11;
                        }
                        if (i16 != 0) {
                            u5 = AbstractC0655z.f10574b;
                        } else {
                            u5 = u3;
                        }
                        if ((i10 & 128) != 0) {
                            q0VarB = AbstractC0655z.b(c0691n2);
                            i21 &= -29360129;
                        } else {
                            q0VarB = q0Var;
                        }
                        f13 = f12;
                        j3 = jA;
                        u9 = u5;
                        q0Var2 = q0VarB;
                        pVar3 = pVar2;
                    } else {
                        if (i22 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i12 != 0) {
                            function3 = null;
                        }
                        if ((i10 & 8) != 0) {
                            jA = AbstractC0655z.a(c0691n2);
                            i21 &= -7169;
                        }
                        if ((i10 & 16) != 0) {
                            jB = AbstractC0572h0.b(jA, c0691n2);
                            i21 &= -57345;
                        }
                        if (i14 != 0) {
                            f12 = AbstractC0655z.f10573a;
                        } else {
                            f12 = f11;
                        }
                        if (i16 != 0) {
                            u5 = AbstractC0655z.f10574b;
                        } else {
                            u5 = u3;
                        }
                        if ((i10 & 128) != 0) {
                            q0VarB = AbstractC0655z.b(c0691n2);
                            i21 &= -29360129;
                        } else {
                            q0VarB = q0Var;
                        }
                        f13 = f12;
                        j3 = jA;
                        u9 = u5;
                        q0Var2 = q0VarB;
                        pVar3 = pVar2;
                    }
                    long j12 = jB;
                    c0691n2.r();
                    int i27 = 12582912 | ((i21 >> 3) & 14);
                    int i28 = i21 >> 6;
                    c0691n = c0691n2;
                    a(pVar3, j3, j12, f13, u9, q0Var2, androidx.compose.runtime.internal.b.b(c0691n2, 1566394874, new p051dc.o() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((androidx.compose.foundation.layout.e0) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.foundation.layout.e0 e0Var, InterfaceC0683j interfaceC0683j2, int i29) {
                            int i210;
                            if ((i29 & 6) == 0) {
                                i210 = i29 | (((C0691n) interfaceC0683j2).f(e0Var) ? 4 : 2);
                            } else {
                                i210 = i29;
                            }
                            if ((i210 & 19) == 18) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarA = e0Var.a(androidx.compose.ui.m.f11532a, 1.0f);
                            C0456g c0456g = AbstractC0460k.f8723a;
                            androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(693286680);
                            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                            c0691n4.U(-1323940314);
                            int i211 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            Function2 function5 = C0775g.f11722f;
                            C0663c.R(c0691n4, hA, function5);
                            Function2 function6 = C0775g.f11721e;
                            C0663c.R(c0691n4, interfaceC0688l0M, function6);
                            Function2 function7 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i211))) {
                                androidx.appcompat.widget.d1.v(i211, c0691n4, i211, function7);
                            }
                            androidx.appcompat.widget.d1.y(c0691n4, aVarL, c0691n4, 0, 2058660585);
                            oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                            if (function3 != null) {
                                androidx.compose.ui.p pVarQ = AbstractC0451b.q(androidx.compose.foundation.layout.j0.f8718b, CropImageView.DEFAULT_ASPECT_RATIO, AbstractC0625s.f10478d, AbstractC0625s.c, CropImageView.DEFAULT_ASPECT_RATIO, 9);
                                androidx.compose.ui.i iVar = androidx.compose.ui.b.f11017a;
                                Function2 function8 = function3;
                                c0691n4.U(733328855);
                                androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n4);
                                c0691n4.U(-1323940314);
                                int i30 = c0691n4.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M2 = c0691n4.m();
                                androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarQ);
                                c0691n4.X();
                                if (c0691n4.f10797O) {
                                    c0691n4.l(aVar);
                                } else {
                                    c0691n4.g0();
                                }
                                C0663c.R(c0691n4, hC, function5);
                                C0663c.R(c0691n4, interfaceC0688l0M2, function6);
                                if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i30))) {
                                    androidx.appcompat.widget.d1.v(i30, c0691n4, i30, function7);
                                }
                                androidx.appcompat.widget.d1.y(c0691n4, aVarL2, c0691n4, 0, 2058660585);
                                androidx.appcompat.widget.d1.D(function8, c0691n4, 0, false, true);
                                c0691n4.q(false);
                                c0691n4.q(false);
                            }
                        }
                    }), c0691n, i27 | (i28 & 112) | (i28 & 896) | (i28 & 7168) | (57344 & i28) | (458752 & i28) | (i28 & 3670016), 0);
                    function4 = function3;
                    pVar4 = pVar3;
                    j9 = j3;
                    j10 = j12;
                    f14 = f13;
                    u10 = u9;
                    q0Var3 = q0Var2;
                } else {
                    c0691n2.P();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i12 != 0) {
                            function3 = null;
                        }
                        if ((i10 & 8) != 0) {
                            jA = AbstractC0655z.a(c0691n2);
                            i21 &= -7169;
                        }
                        if ((i10 & 16) != 0) {
                            jB = AbstractC0572h0.b(jA, c0691n2);
                            i21 &= -57345;
                        }
                        if (i14 != 0) {
                            f12 = AbstractC0655z.f10573a;
                        } else {
                            f12 = f11;
                        }
                        if (i16 != 0) {
                            u5 = AbstractC0655z.f10574b;
                        } else {
                            u5 = u3;
                        }
                        if ((i10 & 128) != 0) {
                            q0VarB = AbstractC0655z.b(c0691n2);
                            i21 &= -29360129;
                        } else {
                            q0VarB = q0Var;
                        }
                        f13 = f12;
                        j3 = jA;
                        u9 = u5;
                        q0Var2 = q0VarB;
                        pVar3 = pVar2;
                    } else {
                        if (i22 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i12 != 0) {
                            function3 = null;
                        }
                        if ((i10 & 8) != 0) {
                            jA = AbstractC0655z.a(c0691n2);
                            i21 &= -7169;
                        }
                        if ((i10 & 16) != 0) {
                            jB = AbstractC0572h0.b(jA, c0691n2);
                            i21 &= -57345;
                        }
                        if (i14 != 0) {
                            f12 = AbstractC0655z.f10573a;
                        } else {
                            f12 = f11;
                        }
                        if (i16 != 0) {
                            u5 = AbstractC0655z.f10574b;
                        } else {
                            u5 = u3;
                        }
                        if ((i10 & 128) != 0) {
                            q0VarB = AbstractC0655z.b(c0691n2);
                            i21 &= -29360129;
                        } else {
                            q0VarB = q0Var;
                        }
                        f13 = f12;
                        j3 = jA;
                        u9 = u5;
                        q0Var2 = q0VarB;
                        pVar3 = pVar2;
                    }
                    long j13 = jB;
                    c0691n2.r();
                    int i29 = 12582912 | ((i21 >> 3) & 14);
                    int i210 = i21 >> 6;
                    c0691n = c0691n2;
                    a(pVar3, j3, j13, f13, u9, q0Var2, androidx.compose.runtime.internal.b.b(c0691n2, 1566394874, new p051dc.o() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((androidx.compose.foundation.layout.e0) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.foundation.layout.e0 e0Var, InterfaceC0683j interfaceC0683j2, int i211) {
                            int i212;
                            if ((i211 & 6) == 0) {
                                i212 = i211 | (((C0691n) interfaceC0683j2).f(e0Var) ? 4 : 2);
                            } else {
                                i212 = i211;
                            }
                            if ((i212 & 19) == 18) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarA = e0Var.a(androidx.compose.ui.m.f11532a, 1.0f);
                            C0456g c0456g = AbstractC0460k.f8723a;
                            androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(693286680);
                            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                            c0691n4.U(-1323940314);
                            int i213 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            Function2 function5 = C0775g.f11722f;
                            C0663c.R(c0691n4, hA, function5);
                            Function2 function6 = C0775g.f11721e;
                            C0663c.R(c0691n4, interfaceC0688l0M, function6);
                            Function2 function7 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i213))) {
                                androidx.appcompat.widget.d1.v(i213, c0691n4, i213, function7);
                            }
                            androidx.appcompat.widget.d1.y(c0691n4, aVarL, c0691n4, 0, 2058660585);
                            oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                            if (function3 != null) {
                                androidx.compose.ui.p pVarQ = AbstractC0451b.q(androidx.compose.foundation.layout.j0.f8718b, CropImageView.DEFAULT_ASPECT_RATIO, AbstractC0625s.f10478d, AbstractC0625s.c, CropImageView.DEFAULT_ASPECT_RATIO, 9);
                                androidx.compose.ui.i iVar = androidx.compose.ui.b.f11017a;
                                Function2 function8 = function3;
                                c0691n4.U(733328855);
                                androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n4);
                                c0691n4.U(-1323940314);
                                int i30 = c0691n4.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M2 = c0691n4.m();
                                androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarQ);
                                c0691n4.X();
                                if (c0691n4.f10797O) {
                                    c0691n4.l(aVar);
                                } else {
                                    c0691n4.g0();
                                }
                                C0663c.R(c0691n4, hC, function5);
                                C0663c.R(c0691n4, interfaceC0688l0M2, function6);
                                if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i30))) {
                                    androidx.appcompat.widget.d1.v(i30, c0691n4, i30, function7);
                                }
                                androidx.appcompat.widget.d1.y(c0691n4, aVarL2, c0691n4, 0, 2058660585);
                                androidx.appcompat.widget.d1.D(function8, c0691n4, 0, false, true);
                                c0691n4.q(false);
                                c0691n4.q(false);
                            }
                        }
                    }), c0691n, i29 | (i210 & 112) | (i210 & 896) | (i210 & 7168) | (57344 & i210) | (458752 & i210) | (i210 & 3670016), 0);
                    function4 = function3;
                    pVar4 = pVar3;
                    j9 = j3;
                    j10 = j13;
                    f14 = f13;
                    u10 = u9;
                    q0Var3 = q0Var2;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    final A a10 = null;
                    c0699r0S.f10839d = new Function2(pVar4, function4, j9, j10, f14, u10, q0Var3, a10, i3, i10) { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$3
                        final /* synthetic */ int $$changed;
                        final /* synthetic */ int $$default;
                        final /* synthetic */ long $containerColor;
                        final /* synthetic */ long $contentColor;
                        final /* synthetic */ androidx.compose.foundation.layout.U $contentPadding;
                        final /* synthetic */ Function2 $floatingActionButton;
                        final /* synthetic */ androidx.compose.ui.p $modifier;
                        final /* synthetic */ A $scrollBehavior;
                        final /* synthetic */ float $tonalElevation;
                        final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$$changed = i3;
                            this.$$default = i10;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i211) {
                            AbstractC0625s.b(this.$actions, this.$modifier, this.$floatingActionButton, this.$containerColor, this.$contentColor, this.$tonalElevation, this.$contentPadding, this.$windowInsets, interfaceC0683j2, C0663c.V(this.$$changed | 1), this.$$default);
                        }
                    };
                }
            }
            i11 |= 384;
            function3 = function2;
            if ((i3 & 3072) == 0) {
                if ((i10 & 8) == 0) {
                    jA = j;
                    if (c0691n2.e(jA)) {
                    }
                    i11 |= i23;
                } else {
                    jA = j;
                }
                i11 |= i23;
            } else {
                jA = j;
            }
            if ((i3 & 24576) == 0) {
                if ((i10 & 16) == 0) {
                    jB = j2;
                    if (c0691n2.e(jB)) {
                    }
                    i11 |= i24;
                } else {
                    jB = j2;
                }
                i11 |= i24;
            } else {
                jB = j2;
            }
            i14 = i10 & 32;
            if (i14 != 0) {
                if ((196608 & i3) == 0) {
                    f11 = f10;
                    if (c0691n2.c(f11)) {
                        i15 = 131072;
                    } else {
                        i15 = DataUtil.SIZE_64K;
                    }
                    i11 |= i15;
                }
                i16 = i10 & 64;
                if (i16 != 0) {
                    i18 = i11 | 1572864;
                } else {
                    i17 = i11;
                    if ((i3 & 1572864) == 0) {
                        if (c0691n2.f(u3)) {
                            i19 = 1048576;
                        } else {
                            i19 = 524288;
                        }
                        i18 = i17 | i19;
                    } else {
                        i18 = i17;
                    }
                }
                if ((i3 & 12582912) != 0) {
                    i18 |= ((i10 & 128) == 0 || !c0691n2.f(q0Var)) ? 4194304 : 8388608;
                }
                if ((i10 & 256) != 0) {
                    i18 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (c0691n2.f(null)) {
                        i20 = 67108864;
                    } else {
                        i20 = 33554432;
                    }
                    i18 |= i20;
                }
                i21 = i18;
                if ((i21 & 38347923) == 38347922) {
                    c0691n2.P();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i12 != 0) {
                            function3 = null;
                        }
                        if ((i10 & 8) != 0) {
                            jA = AbstractC0655z.a(c0691n2);
                            i21 &= -7169;
                        }
                        if ((i10 & 16) != 0) {
                            jB = AbstractC0572h0.b(jA, c0691n2);
                            i21 &= -57345;
                        }
                        if (i14 != 0) {
                            f12 = AbstractC0655z.f10573a;
                        } else {
                            f12 = f11;
                        }
                        if (i16 != 0) {
                            u5 = AbstractC0655z.f10574b;
                        } else {
                            u5 = u3;
                        }
                        if ((i10 & 128) != 0) {
                            q0VarB = AbstractC0655z.b(c0691n2);
                            i21 &= -29360129;
                        } else {
                            q0VarB = q0Var;
                        }
                        f13 = f12;
                        j3 = jA;
                        u9 = u5;
                        q0Var2 = q0VarB;
                        pVar3 = pVar2;
                    } else {
                        if (i22 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i12 != 0) {
                            function3 = null;
                        }
                        if ((i10 & 8) != 0) {
                            jA = AbstractC0655z.a(c0691n2);
                            i21 &= -7169;
                        }
                        if ((i10 & 16) != 0) {
                            jB = AbstractC0572h0.b(jA, c0691n2);
                            i21 &= -57345;
                        }
                        if (i14 != 0) {
                            f12 = AbstractC0655z.f10573a;
                        } else {
                            f12 = f11;
                        }
                        if (i16 != 0) {
                            u5 = AbstractC0655z.f10574b;
                        } else {
                            u5 = u3;
                        }
                        if ((i10 & 128) != 0) {
                            q0VarB = AbstractC0655z.b(c0691n2);
                            i21 &= -29360129;
                        } else {
                            q0VarB = q0Var;
                        }
                        f13 = f12;
                        j3 = jA;
                        u9 = u5;
                        q0Var2 = q0VarB;
                        pVar3 = pVar2;
                    }
                    long j14 = jB;
                    c0691n2.r();
                    int i211 = 12582912 | ((i21 >> 3) & 14);
                    int i212 = i21 >> 6;
                    c0691n = c0691n2;
                    a(pVar3, j3, j14, f13, u9, q0Var2, androidx.compose.runtime.internal.b.b(c0691n2, 1566394874, new p051dc.o() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((androidx.compose.foundation.layout.e0) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.foundation.layout.e0 e0Var, InterfaceC0683j interfaceC0683j2, int i213) {
                            int i214;
                            if ((i213 & 6) == 0) {
                                i214 = i213 | (((C0691n) interfaceC0683j2).f(e0Var) ? 4 : 2);
                            } else {
                                i214 = i213;
                            }
                            if ((i214 & 19) == 18) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarA = e0Var.a(androidx.compose.ui.m.f11532a, 1.0f);
                            C0456g c0456g = AbstractC0460k.f8723a;
                            androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(693286680);
                            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                            c0691n4.U(-1323940314);
                            int i215 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            Function2 function5 = C0775g.f11722f;
                            C0663c.R(c0691n4, hA, function5);
                            Function2 function6 = C0775g.f11721e;
                            C0663c.R(c0691n4, interfaceC0688l0M, function6);
                            Function2 function7 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i215))) {
                                androidx.appcompat.widget.d1.v(i215, c0691n4, i215, function7);
                            }
                            androidx.appcompat.widget.d1.y(c0691n4, aVarL, c0691n4, 0, 2058660585);
                            oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                            if (function3 != null) {
                                androidx.compose.ui.p pVarQ = AbstractC0451b.q(androidx.compose.foundation.layout.j0.f8718b, CropImageView.DEFAULT_ASPECT_RATIO, AbstractC0625s.f10478d, AbstractC0625s.c, CropImageView.DEFAULT_ASPECT_RATIO, 9);
                                androidx.compose.ui.i iVar = androidx.compose.ui.b.f11017a;
                                Function2 function8 = function3;
                                c0691n4.U(733328855);
                                androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n4);
                                c0691n4.U(-1323940314);
                                int i30 = c0691n4.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M2 = c0691n4.m();
                                androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarQ);
                                c0691n4.X();
                                if (c0691n4.f10797O) {
                                    c0691n4.l(aVar);
                                } else {
                                    c0691n4.g0();
                                }
                                C0663c.R(c0691n4, hC, function5);
                                C0663c.R(c0691n4, interfaceC0688l0M2, function6);
                                if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i30))) {
                                    androidx.appcompat.widget.d1.v(i30, c0691n4, i30, function7);
                                }
                                androidx.appcompat.widget.d1.y(c0691n4, aVarL2, c0691n4, 0, 2058660585);
                                androidx.appcompat.widget.d1.D(function8, c0691n4, 0, false, true);
                                c0691n4.q(false);
                                c0691n4.q(false);
                            }
                        }
                    }), c0691n, i211 | (i212 & 112) | (i212 & 896) | (i212 & 7168) | (57344 & i212) | (458752 & i212) | (i212 & 3670016), 0);
                    function4 = function3;
                    pVar4 = pVar3;
                    j9 = j3;
                    j10 = j14;
                    f14 = f13;
                    u10 = u9;
                    q0Var3 = q0Var2;
                } else {
                    c0691n2.P();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i12 != 0) {
                            function3 = null;
                        }
                        if ((i10 & 8) != 0) {
                            jA = AbstractC0655z.a(c0691n2);
                            i21 &= -7169;
                        }
                        if ((i10 & 16) != 0) {
                            jB = AbstractC0572h0.b(jA, c0691n2);
                            i21 &= -57345;
                        }
                        if (i14 != 0) {
                            f12 = AbstractC0655z.f10573a;
                        } else {
                            f12 = f11;
                        }
                        if (i16 != 0) {
                            u5 = AbstractC0655z.f10574b;
                        } else {
                            u5 = u3;
                        }
                        if ((i10 & 128) != 0) {
                            q0VarB = AbstractC0655z.b(c0691n2);
                            i21 &= -29360129;
                        } else {
                            q0VarB = q0Var;
                        }
                        f13 = f12;
                        j3 = jA;
                        u9 = u5;
                        q0Var2 = q0VarB;
                        pVar3 = pVar2;
                    } else {
                        if (i22 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i12 != 0) {
                            function3 = null;
                        }
                        if ((i10 & 8) != 0) {
                            jA = AbstractC0655z.a(c0691n2);
                            i21 &= -7169;
                        }
                        if ((i10 & 16) != 0) {
                            jB = AbstractC0572h0.b(jA, c0691n2);
                            i21 &= -57345;
                        }
                        if (i14 != 0) {
                            f12 = AbstractC0655z.f10573a;
                        } else {
                            f12 = f11;
                        }
                        if (i16 != 0) {
                            u5 = AbstractC0655z.f10574b;
                        } else {
                            u5 = u3;
                        }
                        if ((i10 & 128) != 0) {
                            q0VarB = AbstractC0655z.b(c0691n2);
                            i21 &= -29360129;
                        } else {
                            q0VarB = q0Var;
                        }
                        f13 = f12;
                        j3 = jA;
                        u9 = u5;
                        q0Var2 = q0VarB;
                        pVar3 = pVar2;
                    }
                    long j15 = jB;
                    c0691n2.r();
                    int i213 = 12582912 | ((i21 >> 3) & 14);
                    int i214 = i21 >> 6;
                    c0691n = c0691n2;
                    a(pVar3, j3, j15, f13, u9, q0Var2, androidx.compose.runtime.internal.b.b(c0691n2, 1566394874, new p051dc.o() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((androidx.compose.foundation.layout.e0) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.foundation.layout.e0 e0Var, InterfaceC0683j interfaceC0683j2, int i215) {
                            int i216;
                            if ((i215 & 6) == 0) {
                                i216 = i215 | (((C0691n) interfaceC0683j2).f(e0Var) ? 4 : 2);
                            } else {
                                i216 = i215;
                            }
                            if ((i216 & 19) == 18) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarA = e0Var.a(androidx.compose.ui.m.f11532a, 1.0f);
                            C0456g c0456g = AbstractC0460k.f8723a;
                            androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(693286680);
                            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                            c0691n4.U(-1323940314);
                            int i217 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            Function2 function5 = C0775g.f11722f;
                            C0663c.R(c0691n4, hA, function5);
                            Function2 function6 = C0775g.f11721e;
                            C0663c.R(c0691n4, interfaceC0688l0M, function6);
                            Function2 function7 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i217))) {
                                androidx.appcompat.widget.d1.v(i217, c0691n4, i217, function7);
                            }
                            androidx.appcompat.widget.d1.y(c0691n4, aVarL, c0691n4, 0, 2058660585);
                            oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                            if (function3 != null) {
                                androidx.compose.ui.p pVarQ = AbstractC0451b.q(androidx.compose.foundation.layout.j0.f8718b, CropImageView.DEFAULT_ASPECT_RATIO, AbstractC0625s.f10478d, AbstractC0625s.c, CropImageView.DEFAULT_ASPECT_RATIO, 9);
                                androidx.compose.ui.i iVar = androidx.compose.ui.b.f11017a;
                                Function2 function8 = function3;
                                c0691n4.U(733328855);
                                androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n4);
                                c0691n4.U(-1323940314);
                                int i30 = c0691n4.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M2 = c0691n4.m();
                                androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarQ);
                                c0691n4.X();
                                if (c0691n4.f10797O) {
                                    c0691n4.l(aVar);
                                } else {
                                    c0691n4.g0();
                                }
                                C0663c.R(c0691n4, hC, function5);
                                C0663c.R(c0691n4, interfaceC0688l0M2, function6);
                                if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i30))) {
                                    androidx.appcompat.widget.d1.v(i30, c0691n4, i30, function7);
                                }
                                androidx.appcompat.widget.d1.y(c0691n4, aVarL2, c0691n4, 0, 2058660585);
                                androidx.appcompat.widget.d1.D(function8, c0691n4, 0, false, true);
                                c0691n4.q(false);
                                c0691n4.q(false);
                            }
                        }
                    }), c0691n, i213 | (i214 & 112) | (i214 & 896) | (i214 & 7168) | (57344 & i214) | (458752 & i214) | (i214 & 3670016), 0);
                    function4 = function3;
                    pVar4 = pVar3;
                    j9 = j3;
                    j10 = j15;
                    f14 = f13;
                    u10 = u9;
                    q0Var3 = q0Var2;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    final A a11 = null;
                    c0699r0S.f10839d = new Function2(pVar4, function4, j9, j10, f14, u10, q0Var3, a11, i3, i10) { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$3
                        final /* synthetic */ int $$changed;
                        final /* synthetic */ int $$default;
                        final /* synthetic */ long $containerColor;
                        final /* synthetic */ long $contentColor;
                        final /* synthetic */ androidx.compose.foundation.layout.U $contentPadding;
                        final /* synthetic */ Function2 $floatingActionButton;
                        final /* synthetic */ androidx.compose.ui.p $modifier;
                        final /* synthetic */ A $scrollBehavior;
                        final /* synthetic */ float $tonalElevation;
                        final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$$changed = i3;
                            this.$$default = i10;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i215) {
                            AbstractC0625s.b(this.$actions, this.$modifier, this.$floatingActionButton, this.$containerColor, this.$contentColor, this.$tonalElevation, this.$contentPadding, this.$windowInsets, interfaceC0683j2, C0663c.V(this.$$changed | 1), this.$$default);
                        }
                    };
                }
            }
            i11 |= 196608;
            f11 = f10;
            i16 = i10 & 64;
            if (i16 != 0) {
                i18 = i11 | 1572864;
            } else {
                i17 = i11;
                if ((i3 & 1572864) == 0) {
                    if (c0691n2.f(u3)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i18 = i17 | i19;
                } else {
                    i18 = i17;
                }
            }
            if ((i3 & 12582912) != 0) {
                i18 |= ((i10 & 128) == 0 || !c0691n2.f(q0Var)) ? 4194304 : 8388608;
            }
            if ((i10 & 256) != 0) {
                i18 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (c0691n2.f(null)) {
                    i20 = 67108864;
                } else {
                    i20 = 33554432;
                }
                i18 |= i20;
            }
            i21 = i18;
            if ((i21 & 38347923) == 38347922) {
                c0691n2.P();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i12 != 0) {
                        function3 = null;
                    }
                    if ((i10 & 8) != 0) {
                        jA = AbstractC0655z.a(c0691n2);
                        i21 &= -7169;
                    }
                    if ((i10 & 16) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i21 &= -57345;
                    }
                    if (i14 != 0) {
                        f12 = AbstractC0655z.f10573a;
                    } else {
                        f12 = f11;
                    }
                    if (i16 != 0) {
                        u5 = AbstractC0655z.f10574b;
                    } else {
                        u5 = u3;
                    }
                    if ((i10 & 128) != 0) {
                        q0VarB = AbstractC0655z.b(c0691n2);
                        i21 &= -29360129;
                    } else {
                        q0VarB = q0Var;
                    }
                    f13 = f12;
                    j3 = jA;
                    u9 = u5;
                    q0Var2 = q0VarB;
                    pVar3 = pVar2;
                } else {
                    if (i22 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i12 != 0) {
                        function3 = null;
                    }
                    if ((i10 & 8) != 0) {
                        jA = AbstractC0655z.a(c0691n2);
                        i21 &= -7169;
                    }
                    if ((i10 & 16) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i21 &= -57345;
                    }
                    if (i14 != 0) {
                        f12 = AbstractC0655z.f10573a;
                    } else {
                        f12 = f11;
                    }
                    if (i16 != 0) {
                        u5 = AbstractC0655z.f10574b;
                    } else {
                        u5 = u3;
                    }
                    if ((i10 & 128) != 0) {
                        q0VarB = AbstractC0655z.b(c0691n2);
                        i21 &= -29360129;
                    } else {
                        q0VarB = q0Var;
                    }
                    f13 = f12;
                    j3 = jA;
                    u9 = u5;
                    q0Var2 = q0VarB;
                    pVar3 = pVar2;
                }
                long j16 = jB;
                c0691n2.r();
                int i215 = 12582912 | ((i21 >> 3) & 14);
                int i216 = i21 >> 6;
                c0691n = c0691n2;
                a(pVar3, j3, j16, f13, u9, q0Var2, androidx.compose.runtime.internal.b.b(c0691n2, 1566394874, new p051dc.o() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((androidx.compose.foundation.layout.e0) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.foundation.layout.e0 e0Var, InterfaceC0683j interfaceC0683j2, int i217) {
                        int i218;
                        if ((i217 & 6) == 0) {
                            i218 = i217 | (((C0691n) interfaceC0683j2).f(e0Var) ? 4 : 2);
                        } else {
                            i218 = i217;
                        }
                        if ((i218 & 19) == 18) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarA = e0Var.a(androidx.compose.ui.m.f11532a, 1.0f);
                        C0456g c0456g = AbstractC0460k.f8723a;
                        androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(693286680);
                        androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                        c0691n4.U(-1323940314);
                        int i219 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        Function2 function5 = C0775g.f11722f;
                        C0663c.R(c0691n4, hA, function5);
                        Function2 function6 = C0775g.f11721e;
                        C0663c.R(c0691n4, interfaceC0688l0M, function6);
                        Function2 function7 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i219))) {
                            androidx.appcompat.widget.d1.v(i219, c0691n4, i219, function7);
                        }
                        androidx.appcompat.widget.d1.y(c0691n4, aVarL, c0691n4, 0, 2058660585);
                        oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                        c0691n4.q(false);
                        androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        if (function3 != null) {
                            androidx.compose.ui.p pVarQ = AbstractC0451b.q(androidx.compose.foundation.layout.j0.f8718b, CropImageView.DEFAULT_ASPECT_RATIO, AbstractC0625s.f10478d, AbstractC0625s.c, CropImageView.DEFAULT_ASPECT_RATIO, 9);
                            androidx.compose.ui.i iVar = androidx.compose.ui.b.f11017a;
                            Function2 function8 = function3;
                            c0691n4.U(733328855);
                            androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n4);
                            c0691n4.U(-1323940314);
                            int i30 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M2 = c0691n4.m();
                            androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarQ);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hC, function5);
                            C0663c.R(c0691n4, interfaceC0688l0M2, function6);
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i30))) {
                                androidx.appcompat.widget.d1.v(i30, c0691n4, i30, function7);
                            }
                            androidx.appcompat.widget.d1.y(c0691n4, aVarL2, c0691n4, 0, 2058660585);
                            androidx.appcompat.widget.d1.D(function8, c0691n4, 0, false, true);
                            c0691n4.q(false);
                            c0691n4.q(false);
                        }
                    }
                }), c0691n, i215 | (i216 & 112) | (i216 & 896) | (i216 & 7168) | (57344 & i216) | (458752 & i216) | (i216 & 3670016), 0);
                function4 = function3;
                pVar4 = pVar3;
                j9 = j3;
                j10 = j16;
                f14 = f13;
                u10 = u9;
                q0Var3 = q0Var2;
            } else {
                c0691n2.P();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i12 != 0) {
                        function3 = null;
                    }
                    if ((i10 & 8) != 0) {
                        jA = AbstractC0655z.a(c0691n2);
                        i21 &= -7169;
                    }
                    if ((i10 & 16) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i21 &= -57345;
                    }
                    if (i14 != 0) {
                        f12 = AbstractC0655z.f10573a;
                    } else {
                        f12 = f11;
                    }
                    if (i16 != 0) {
                        u5 = AbstractC0655z.f10574b;
                    } else {
                        u5 = u3;
                    }
                    if ((i10 & 128) != 0) {
                        q0VarB = AbstractC0655z.b(c0691n2);
                        i21 &= -29360129;
                    } else {
                        q0VarB = q0Var;
                    }
                    f13 = f12;
                    j3 = jA;
                    u9 = u5;
                    q0Var2 = q0VarB;
                    pVar3 = pVar2;
                } else {
                    if (i22 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i12 != 0) {
                        function3 = null;
                    }
                    if ((i10 & 8) != 0) {
                        jA = AbstractC0655z.a(c0691n2);
                        i21 &= -7169;
                    }
                    if ((i10 & 16) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i21 &= -57345;
                    }
                    if (i14 != 0) {
                        f12 = AbstractC0655z.f10573a;
                    } else {
                        f12 = f11;
                    }
                    if (i16 != 0) {
                        u5 = AbstractC0655z.f10574b;
                    } else {
                        u5 = u3;
                    }
                    if ((i10 & 128) != 0) {
                        q0VarB = AbstractC0655z.b(c0691n2);
                        i21 &= -29360129;
                    } else {
                        q0VarB = q0Var;
                    }
                    f13 = f12;
                    j3 = jA;
                    u9 = u5;
                    q0Var2 = q0VarB;
                    pVar3 = pVar2;
                }
                long j17 = jB;
                c0691n2.r();
                int i217 = 12582912 | ((i21 >> 3) & 14);
                int i218 = i21 >> 6;
                c0691n = c0691n2;
                a(pVar3, j3, j17, f13, u9, q0Var2, androidx.compose.runtime.internal.b.b(c0691n2, 1566394874, new p051dc.o() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((androidx.compose.foundation.layout.e0) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.foundation.layout.e0 e0Var, InterfaceC0683j interfaceC0683j2, int i219) {
                        int i2110;
                        if ((i219 & 6) == 0) {
                            i2110 = i219 | (((C0691n) interfaceC0683j2).f(e0Var) ? 4 : 2);
                        } else {
                            i2110 = i219;
                        }
                        if ((i2110 & 19) == 18) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarA = e0Var.a(androidx.compose.ui.m.f11532a, 1.0f);
                        C0456g c0456g = AbstractC0460k.f8723a;
                        androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(693286680);
                        androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                        c0691n4.U(-1323940314);
                        int i2111 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        Function2 function5 = C0775g.f11722f;
                        C0663c.R(c0691n4, hA, function5);
                        Function2 function6 = C0775g.f11721e;
                        C0663c.R(c0691n4, interfaceC0688l0M, function6);
                        Function2 function7 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i2111))) {
                            androidx.appcompat.widget.d1.v(i2111, c0691n4, i2111, function7);
                        }
                        androidx.appcompat.widget.d1.y(c0691n4, aVarL, c0691n4, 0, 2058660585);
                        oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                        c0691n4.q(false);
                        androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        if (function3 != null) {
                            androidx.compose.ui.p pVarQ = AbstractC0451b.q(androidx.compose.foundation.layout.j0.f8718b, CropImageView.DEFAULT_ASPECT_RATIO, AbstractC0625s.f10478d, AbstractC0625s.c, CropImageView.DEFAULT_ASPECT_RATIO, 9);
                            androidx.compose.ui.i iVar = androidx.compose.ui.b.f11017a;
                            Function2 function8 = function3;
                            c0691n4.U(733328855);
                            androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n4);
                            c0691n4.U(-1323940314);
                            int i30 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M2 = c0691n4.m();
                            androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarQ);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hC, function5);
                            C0663c.R(c0691n4, interfaceC0688l0M2, function6);
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i30))) {
                                androidx.appcompat.widget.d1.v(i30, c0691n4, i30, function7);
                            }
                            androidx.appcompat.widget.d1.y(c0691n4, aVarL2, c0691n4, 0, 2058660585);
                            androidx.appcompat.widget.d1.D(function8, c0691n4, 0, false, true);
                            c0691n4.q(false);
                            c0691n4.q(false);
                        }
                    }
                }), c0691n, i217 | (i218 & 112) | (i218 & 896) | (i218 & 7168) | (57344 & i218) | (458752 & i218) | (i218 & 3670016), 0);
                function4 = function3;
                pVar4 = pVar3;
                j9 = j3;
                j10 = j17;
                f14 = f13;
                u10 = u9;
                q0Var3 = q0Var2;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                final A a12 = null;
                c0699r0S.f10839d = new Function2(pVar4, function4, j9, j10, f14, u10, q0Var3, a12, i3, i10) { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$3
                    final /* synthetic */ int $$changed;
                    final /* synthetic */ int $$default;
                    final /* synthetic */ long $containerColor;
                    final /* synthetic */ long $contentColor;
                    final /* synthetic */ androidx.compose.foundation.layout.U $contentPadding;
                    final /* synthetic */ Function2 $floatingActionButton;
                    final /* synthetic */ androidx.compose.ui.p $modifier;
                    final /* synthetic */ A $scrollBehavior;
                    final /* synthetic */ float $tonalElevation;
                    final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$$changed = i3;
                        this.$$default = i10;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i219) {
                        AbstractC0625s.b(this.$actions, this.$modifier, this.$floatingActionButton, this.$containerColor, this.$contentColor, this.$tonalElevation, this.$contentPadding, this.$windowInsets, interfaceC0683j2, C0663c.V(this.$$changed | 1), this.$$default);
                    }
                };
            }
        }
        i11 |= 48;
        i12 = i10 & 4;
        if (i12 != 0) {
            if ((i3 & 384) == 0) {
                function3 = function2;
                if (c0691n2.h(function3)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i11 |= i13;
            }
            if ((i3 & 3072) == 0) {
                if ((i10 & 8) == 0) {
                    jA = j;
                    if (c0691n2.e(jA)) {
                    }
                    i11 |= i23;
                } else {
                    jA = j;
                }
                i11 |= i23;
            } else {
                jA = j;
            }
            if ((i3 & 24576) == 0) {
                if ((i10 & 16) == 0) {
                    jB = j2;
                    if (c0691n2.e(jB)) {
                    }
                    i11 |= i24;
                } else {
                    jB = j2;
                }
                i11 |= i24;
            } else {
                jB = j2;
            }
            i14 = i10 & 32;
            if (i14 != 0) {
                if ((196608 & i3) == 0) {
                    f11 = f10;
                    if (c0691n2.c(f11)) {
                        i15 = 131072;
                    } else {
                        i15 = DataUtil.SIZE_64K;
                    }
                    i11 |= i15;
                }
                i16 = i10 & 64;
                if (i16 != 0) {
                    i18 = i11 | 1572864;
                } else {
                    i17 = i11;
                    if ((i3 & 1572864) == 0) {
                        if (c0691n2.f(u3)) {
                            i19 = 1048576;
                        } else {
                            i19 = 524288;
                        }
                        i18 = i17 | i19;
                    } else {
                        i18 = i17;
                    }
                }
                if ((i3 & 12582912) != 0) {
                    i18 |= ((i10 & 128) == 0 || !c0691n2.f(q0Var)) ? 4194304 : 8388608;
                }
                if ((i10 & 256) != 0) {
                    i18 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (c0691n2.f(null)) {
                        i20 = 67108864;
                    } else {
                        i20 = 33554432;
                    }
                    i18 |= i20;
                }
                i21 = i18;
                if ((i21 & 38347923) == 38347922) {
                    c0691n2.P();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i12 != 0) {
                            function3 = null;
                        }
                        if ((i10 & 8) != 0) {
                            jA = AbstractC0655z.a(c0691n2);
                            i21 &= -7169;
                        }
                        if ((i10 & 16) != 0) {
                            jB = AbstractC0572h0.b(jA, c0691n2);
                            i21 &= -57345;
                        }
                        if (i14 != 0) {
                            f12 = AbstractC0655z.f10573a;
                        } else {
                            f12 = f11;
                        }
                        if (i16 != 0) {
                            u5 = AbstractC0655z.f10574b;
                        } else {
                            u5 = u3;
                        }
                        if ((i10 & 128) != 0) {
                            q0VarB = AbstractC0655z.b(c0691n2);
                            i21 &= -29360129;
                        } else {
                            q0VarB = q0Var;
                        }
                        f13 = f12;
                        j3 = jA;
                        u9 = u5;
                        q0Var2 = q0VarB;
                        pVar3 = pVar2;
                    } else {
                        if (i22 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i12 != 0) {
                            function3 = null;
                        }
                        if ((i10 & 8) != 0) {
                            jA = AbstractC0655z.a(c0691n2);
                            i21 &= -7169;
                        }
                        if ((i10 & 16) != 0) {
                            jB = AbstractC0572h0.b(jA, c0691n2);
                            i21 &= -57345;
                        }
                        if (i14 != 0) {
                            f12 = AbstractC0655z.f10573a;
                        } else {
                            f12 = f11;
                        }
                        if (i16 != 0) {
                            u5 = AbstractC0655z.f10574b;
                        } else {
                            u5 = u3;
                        }
                        if ((i10 & 128) != 0) {
                            q0VarB = AbstractC0655z.b(c0691n2);
                            i21 &= -29360129;
                        } else {
                            q0VarB = q0Var;
                        }
                        f13 = f12;
                        j3 = jA;
                        u9 = u5;
                        q0Var2 = q0VarB;
                        pVar3 = pVar2;
                    }
                    long j18 = jB;
                    c0691n2.r();
                    int i219 = 12582912 | ((i21 >> 3) & 14);
                    int i2110 = i21 >> 6;
                    c0691n = c0691n2;
                    a(pVar3, j3, j18, f13, u9, q0Var2, androidx.compose.runtime.internal.b.b(c0691n2, 1566394874, new p051dc.o() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((androidx.compose.foundation.layout.e0) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.foundation.layout.e0 e0Var, InterfaceC0683j interfaceC0683j2, int i2111) {
                            int i2112;
                            if ((i2111 & 6) == 0) {
                                i2112 = i2111 | (((C0691n) interfaceC0683j2).f(e0Var) ? 4 : 2);
                            } else {
                                i2112 = i2111;
                            }
                            if ((i2112 & 19) == 18) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarA = e0Var.a(androidx.compose.ui.m.f11532a, 1.0f);
                            C0456g c0456g = AbstractC0460k.f8723a;
                            androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(693286680);
                            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                            c0691n4.U(-1323940314);
                            int i2113 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            Function2 function5 = C0775g.f11722f;
                            C0663c.R(c0691n4, hA, function5);
                            Function2 function6 = C0775g.f11721e;
                            C0663c.R(c0691n4, interfaceC0688l0M, function6);
                            Function2 function7 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i2113))) {
                                androidx.appcompat.widget.d1.v(i2113, c0691n4, i2113, function7);
                            }
                            androidx.appcompat.widget.d1.y(c0691n4, aVarL, c0691n4, 0, 2058660585);
                            oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                            if (function3 != null) {
                                androidx.compose.ui.p pVarQ = AbstractC0451b.q(androidx.compose.foundation.layout.j0.f8718b, CropImageView.DEFAULT_ASPECT_RATIO, AbstractC0625s.f10478d, AbstractC0625s.c, CropImageView.DEFAULT_ASPECT_RATIO, 9);
                                androidx.compose.ui.i iVar = androidx.compose.ui.b.f11017a;
                                Function2 function8 = function3;
                                c0691n4.U(733328855);
                                androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n4);
                                c0691n4.U(-1323940314);
                                int i30 = c0691n4.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M2 = c0691n4.m();
                                androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarQ);
                                c0691n4.X();
                                if (c0691n4.f10797O) {
                                    c0691n4.l(aVar);
                                } else {
                                    c0691n4.g0();
                                }
                                C0663c.R(c0691n4, hC, function5);
                                C0663c.R(c0691n4, interfaceC0688l0M2, function6);
                                if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i30))) {
                                    androidx.appcompat.widget.d1.v(i30, c0691n4, i30, function7);
                                }
                                androidx.appcompat.widget.d1.y(c0691n4, aVarL2, c0691n4, 0, 2058660585);
                                androidx.appcompat.widget.d1.D(function8, c0691n4, 0, false, true);
                                c0691n4.q(false);
                                c0691n4.q(false);
                            }
                        }
                    }), c0691n, i219 | (i2110 & 112) | (i2110 & 896) | (i2110 & 7168) | (57344 & i2110) | (458752 & i2110) | (i2110 & 3670016), 0);
                    function4 = function3;
                    pVar4 = pVar3;
                    j9 = j3;
                    j10 = j18;
                    f14 = f13;
                    u10 = u9;
                    q0Var3 = q0Var2;
                } else {
                    c0691n2.P();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i12 != 0) {
                            function3 = null;
                        }
                        if ((i10 & 8) != 0) {
                            jA = AbstractC0655z.a(c0691n2);
                            i21 &= -7169;
                        }
                        if ((i10 & 16) != 0) {
                            jB = AbstractC0572h0.b(jA, c0691n2);
                            i21 &= -57345;
                        }
                        if (i14 != 0) {
                            f12 = AbstractC0655z.f10573a;
                        } else {
                            f12 = f11;
                        }
                        if (i16 != 0) {
                            u5 = AbstractC0655z.f10574b;
                        } else {
                            u5 = u3;
                        }
                        if ((i10 & 128) != 0) {
                            q0VarB = AbstractC0655z.b(c0691n2);
                            i21 &= -29360129;
                        } else {
                            q0VarB = q0Var;
                        }
                        f13 = f12;
                        j3 = jA;
                        u9 = u5;
                        q0Var2 = q0VarB;
                        pVar3 = pVar2;
                    } else {
                        if (i22 != 0) {
                            pVar2 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar2 = pVar;
                        }
                        if (i12 != 0) {
                            function3 = null;
                        }
                        if ((i10 & 8) != 0) {
                            jA = AbstractC0655z.a(c0691n2);
                            i21 &= -7169;
                        }
                        if ((i10 & 16) != 0) {
                            jB = AbstractC0572h0.b(jA, c0691n2);
                            i21 &= -57345;
                        }
                        if (i14 != 0) {
                            f12 = AbstractC0655z.f10573a;
                        } else {
                            f12 = f11;
                        }
                        if (i16 != 0) {
                            u5 = AbstractC0655z.f10574b;
                        } else {
                            u5 = u3;
                        }
                        if ((i10 & 128) != 0) {
                            q0VarB = AbstractC0655z.b(c0691n2);
                            i21 &= -29360129;
                        } else {
                            q0VarB = q0Var;
                        }
                        f13 = f12;
                        j3 = jA;
                        u9 = u5;
                        q0Var2 = q0VarB;
                        pVar3 = pVar2;
                    }
                    long j19 = jB;
                    c0691n2.r();
                    int i2111 = 12582912 | ((i21 >> 3) & 14);
                    int i2112 = i21 >> 6;
                    c0691n = c0691n2;
                    a(pVar3, j3, j19, f13, u9, q0Var2, androidx.compose.runtime.internal.b.b(c0691n2, 1566394874, new p051dc.o() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((androidx.compose.foundation.layout.e0) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.foundation.layout.e0 e0Var, InterfaceC0683j interfaceC0683j2, int i2113) {
                            int i2114;
                            if ((i2113 & 6) == 0) {
                                i2114 = i2113 | (((C0691n) interfaceC0683j2).f(e0Var) ? 4 : 2);
                            } else {
                                i2114 = i2113;
                            }
                            if ((i2114 & 19) == 18) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            androidx.compose.ui.p pVarA = e0Var.a(androidx.compose.ui.m.f11532a, 1.0f);
                            C0456g c0456g = AbstractC0460k.f8723a;
                            androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(693286680);
                            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                            c0691n4.U(-1323940314);
                            int i2115 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            Function2 function5 = C0775g.f11722f;
                            C0663c.R(c0691n4, hA, function5);
                            Function2 function6 = C0775g.f11721e;
                            C0663c.R(c0691n4, interfaceC0688l0M, function6);
                            Function2 function7 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i2115))) {
                                androidx.appcompat.widget.d1.v(i2115, c0691n4, i2115, function7);
                            }
                            androidx.appcompat.widget.d1.y(c0691n4, aVarL, c0691n4, 0, 2058660585);
                            oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                            if (function3 != null) {
                                androidx.compose.ui.p pVarQ = AbstractC0451b.q(androidx.compose.foundation.layout.j0.f8718b, CropImageView.DEFAULT_ASPECT_RATIO, AbstractC0625s.f10478d, AbstractC0625s.c, CropImageView.DEFAULT_ASPECT_RATIO, 9);
                                androidx.compose.ui.i iVar = androidx.compose.ui.b.f11017a;
                                Function2 function8 = function3;
                                c0691n4.U(733328855);
                                androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n4);
                                c0691n4.U(-1323940314);
                                int i30 = c0691n4.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M2 = c0691n4.m();
                                androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarQ);
                                c0691n4.X();
                                if (c0691n4.f10797O) {
                                    c0691n4.l(aVar);
                                } else {
                                    c0691n4.g0();
                                }
                                C0663c.R(c0691n4, hC, function5);
                                C0663c.R(c0691n4, interfaceC0688l0M2, function6);
                                if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i30))) {
                                    androidx.appcompat.widget.d1.v(i30, c0691n4, i30, function7);
                                }
                                androidx.appcompat.widget.d1.y(c0691n4, aVarL2, c0691n4, 0, 2058660585);
                                androidx.appcompat.widget.d1.D(function8, c0691n4, 0, false, true);
                                c0691n4.q(false);
                                c0691n4.q(false);
                            }
                        }
                    }), c0691n, i2111 | (i2112 & 112) | (i2112 & 896) | (i2112 & 7168) | (57344 & i2112) | (458752 & i2112) | (i2112 & 3670016), 0);
                    function4 = function3;
                    pVar4 = pVar3;
                    j9 = j3;
                    j10 = j19;
                    f14 = f13;
                    u10 = u9;
                    q0Var3 = q0Var2;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    final A a13 = null;
                    c0699r0S.f10839d = new Function2(pVar4, function4, j9, j10, f14, u10, q0Var3, a13, i3, i10) { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$3
                        final /* synthetic */ int $$changed;
                        final /* synthetic */ int $$default;
                        final /* synthetic */ long $containerColor;
                        final /* synthetic */ long $contentColor;
                        final /* synthetic */ androidx.compose.foundation.layout.U $contentPadding;
                        final /* synthetic */ Function2 $floatingActionButton;
                        final /* synthetic */ androidx.compose.ui.p $modifier;
                        final /* synthetic */ A $scrollBehavior;
                        final /* synthetic */ float $tonalElevation;
                        final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$$changed = i3;
                            this.$$default = i10;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i2113) {
                            AbstractC0625s.b(this.$actions, this.$modifier, this.$floatingActionButton, this.$containerColor, this.$contentColor, this.$tonalElevation, this.$contentPadding, this.$windowInsets, interfaceC0683j2, C0663c.V(this.$$changed | 1), this.$$default);
                        }
                    };
                }
            }
            i11 |= 196608;
            f11 = f10;
            i16 = i10 & 64;
            if (i16 != 0) {
                i18 = i11 | 1572864;
            } else {
                i17 = i11;
                if ((i3 & 1572864) == 0) {
                    if (c0691n2.f(u3)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i18 = i17 | i19;
                } else {
                    i18 = i17;
                }
            }
            if ((i3 & 12582912) != 0) {
                i18 |= ((i10 & 128) == 0 || !c0691n2.f(q0Var)) ? 4194304 : 8388608;
            }
            if ((i10 & 256) != 0) {
                i18 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (c0691n2.f(null)) {
                    i20 = 67108864;
                } else {
                    i20 = 33554432;
                }
                i18 |= i20;
            }
            i21 = i18;
            if ((i21 & 38347923) == 38347922) {
                c0691n2.P();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i12 != 0) {
                        function3 = null;
                    }
                    if ((i10 & 8) != 0) {
                        jA = AbstractC0655z.a(c0691n2);
                        i21 &= -7169;
                    }
                    if ((i10 & 16) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i21 &= -57345;
                    }
                    if (i14 != 0) {
                        f12 = AbstractC0655z.f10573a;
                    } else {
                        f12 = f11;
                    }
                    if (i16 != 0) {
                        u5 = AbstractC0655z.f10574b;
                    } else {
                        u5 = u3;
                    }
                    if ((i10 & 128) != 0) {
                        q0VarB = AbstractC0655z.b(c0691n2);
                        i21 &= -29360129;
                    } else {
                        q0VarB = q0Var;
                    }
                    f13 = f12;
                    j3 = jA;
                    u9 = u5;
                    q0Var2 = q0VarB;
                    pVar3 = pVar2;
                } else {
                    if (i22 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i12 != 0) {
                        function3 = null;
                    }
                    if ((i10 & 8) != 0) {
                        jA = AbstractC0655z.a(c0691n2);
                        i21 &= -7169;
                    }
                    if ((i10 & 16) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i21 &= -57345;
                    }
                    if (i14 != 0) {
                        f12 = AbstractC0655z.f10573a;
                    } else {
                        f12 = f11;
                    }
                    if (i16 != 0) {
                        u5 = AbstractC0655z.f10574b;
                    } else {
                        u5 = u3;
                    }
                    if ((i10 & 128) != 0) {
                        q0VarB = AbstractC0655z.b(c0691n2);
                        i21 &= -29360129;
                    } else {
                        q0VarB = q0Var;
                    }
                    f13 = f12;
                    j3 = jA;
                    u9 = u5;
                    q0Var2 = q0VarB;
                    pVar3 = pVar2;
                }
                long j110 = jB;
                c0691n2.r();
                int i2113 = 12582912 | ((i21 >> 3) & 14);
                int i2114 = i21 >> 6;
                c0691n = c0691n2;
                a(pVar3, j3, j110, f13, u9, q0Var2, androidx.compose.runtime.internal.b.b(c0691n2, 1566394874, new p051dc.o() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((androidx.compose.foundation.layout.e0) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.foundation.layout.e0 e0Var, InterfaceC0683j interfaceC0683j2, int i2115) {
                        int i2116;
                        if ((i2115 & 6) == 0) {
                            i2116 = i2115 | (((C0691n) interfaceC0683j2).f(e0Var) ? 4 : 2);
                        } else {
                            i2116 = i2115;
                        }
                        if ((i2116 & 19) == 18) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarA = e0Var.a(androidx.compose.ui.m.f11532a, 1.0f);
                        C0456g c0456g = AbstractC0460k.f8723a;
                        androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(693286680);
                        androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                        c0691n4.U(-1323940314);
                        int i2117 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        Function2 function5 = C0775g.f11722f;
                        C0663c.R(c0691n4, hA, function5);
                        Function2 function6 = C0775g.f11721e;
                        C0663c.R(c0691n4, interfaceC0688l0M, function6);
                        Function2 function7 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i2117))) {
                            androidx.appcompat.widget.d1.v(i2117, c0691n4, i2117, function7);
                        }
                        androidx.appcompat.widget.d1.y(c0691n4, aVarL, c0691n4, 0, 2058660585);
                        oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                        c0691n4.q(false);
                        androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        if (function3 != null) {
                            androidx.compose.ui.p pVarQ = AbstractC0451b.q(androidx.compose.foundation.layout.j0.f8718b, CropImageView.DEFAULT_ASPECT_RATIO, AbstractC0625s.f10478d, AbstractC0625s.c, CropImageView.DEFAULT_ASPECT_RATIO, 9);
                            androidx.compose.ui.i iVar = androidx.compose.ui.b.f11017a;
                            Function2 function8 = function3;
                            c0691n4.U(733328855);
                            androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n4);
                            c0691n4.U(-1323940314);
                            int i30 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M2 = c0691n4.m();
                            androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarQ);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hC, function5);
                            C0663c.R(c0691n4, interfaceC0688l0M2, function6);
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i30))) {
                                androidx.appcompat.widget.d1.v(i30, c0691n4, i30, function7);
                            }
                            androidx.appcompat.widget.d1.y(c0691n4, aVarL2, c0691n4, 0, 2058660585);
                            androidx.appcompat.widget.d1.D(function8, c0691n4, 0, false, true);
                            c0691n4.q(false);
                            c0691n4.q(false);
                        }
                    }
                }), c0691n, i2113 | (i2114 & 112) | (i2114 & 896) | (i2114 & 7168) | (57344 & i2114) | (458752 & i2114) | (i2114 & 3670016), 0);
                function4 = function3;
                pVar4 = pVar3;
                j9 = j3;
                j10 = j110;
                f14 = f13;
                u10 = u9;
                q0Var3 = q0Var2;
            } else {
                c0691n2.P();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i12 != 0) {
                        function3 = null;
                    }
                    if ((i10 & 8) != 0) {
                        jA = AbstractC0655z.a(c0691n2);
                        i21 &= -7169;
                    }
                    if ((i10 & 16) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i21 &= -57345;
                    }
                    if (i14 != 0) {
                        f12 = AbstractC0655z.f10573a;
                    } else {
                        f12 = f11;
                    }
                    if (i16 != 0) {
                        u5 = AbstractC0655z.f10574b;
                    } else {
                        u5 = u3;
                    }
                    if ((i10 & 128) != 0) {
                        q0VarB = AbstractC0655z.b(c0691n2);
                        i21 &= -29360129;
                    } else {
                        q0VarB = q0Var;
                    }
                    f13 = f12;
                    j3 = jA;
                    u9 = u5;
                    q0Var2 = q0VarB;
                    pVar3 = pVar2;
                } else {
                    if (i22 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i12 != 0) {
                        function3 = null;
                    }
                    if ((i10 & 8) != 0) {
                        jA = AbstractC0655z.a(c0691n2);
                        i21 &= -7169;
                    }
                    if ((i10 & 16) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i21 &= -57345;
                    }
                    if (i14 != 0) {
                        f12 = AbstractC0655z.f10573a;
                    } else {
                        f12 = f11;
                    }
                    if (i16 != 0) {
                        u5 = AbstractC0655z.f10574b;
                    } else {
                        u5 = u3;
                    }
                    if ((i10 & 128) != 0) {
                        q0VarB = AbstractC0655z.b(c0691n2);
                        i21 &= -29360129;
                    } else {
                        q0VarB = q0Var;
                    }
                    f13 = f12;
                    j3 = jA;
                    u9 = u5;
                    q0Var2 = q0VarB;
                    pVar3 = pVar2;
                }
                long j111 = jB;
                c0691n2.r();
                int i2115 = 12582912 | ((i21 >> 3) & 14);
                int i2116 = i21 >> 6;
                c0691n = c0691n2;
                a(pVar3, j3, j111, f13, u9, q0Var2, androidx.compose.runtime.internal.b.b(c0691n2, 1566394874, new p051dc.o() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((androidx.compose.foundation.layout.e0) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.foundation.layout.e0 e0Var, InterfaceC0683j interfaceC0683j2, int i2117) {
                        int i2118;
                        if ((i2117 & 6) == 0) {
                            i2118 = i2117 | (((C0691n) interfaceC0683j2).f(e0Var) ? 4 : 2);
                        } else {
                            i2118 = i2117;
                        }
                        if ((i2118 & 19) == 18) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarA = e0Var.a(androidx.compose.ui.m.f11532a, 1.0f);
                        C0456g c0456g = AbstractC0460k.f8723a;
                        androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(693286680);
                        androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                        c0691n4.U(-1323940314);
                        int i2119 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        Function2 function5 = C0775g.f11722f;
                        C0663c.R(c0691n4, hA, function5);
                        Function2 function6 = C0775g.f11721e;
                        C0663c.R(c0691n4, interfaceC0688l0M, function6);
                        Function2 function7 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i2119))) {
                            androidx.appcompat.widget.d1.v(i2119, c0691n4, i2119, function7);
                        }
                        androidx.appcompat.widget.d1.y(c0691n4, aVarL, c0691n4, 0, 2058660585);
                        oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                        c0691n4.q(false);
                        androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        if (function3 != null) {
                            androidx.compose.ui.p pVarQ = AbstractC0451b.q(androidx.compose.foundation.layout.j0.f8718b, CropImageView.DEFAULT_ASPECT_RATIO, AbstractC0625s.f10478d, AbstractC0625s.c, CropImageView.DEFAULT_ASPECT_RATIO, 9);
                            androidx.compose.ui.i iVar = androidx.compose.ui.b.f11017a;
                            Function2 function8 = function3;
                            c0691n4.U(733328855);
                            androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n4);
                            c0691n4.U(-1323940314);
                            int i30 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M2 = c0691n4.m();
                            androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarQ);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hC, function5);
                            C0663c.R(c0691n4, interfaceC0688l0M2, function6);
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i30))) {
                                androidx.appcompat.widget.d1.v(i30, c0691n4, i30, function7);
                            }
                            androidx.appcompat.widget.d1.y(c0691n4, aVarL2, c0691n4, 0, 2058660585);
                            androidx.appcompat.widget.d1.D(function8, c0691n4, 0, false, true);
                            c0691n4.q(false);
                            c0691n4.q(false);
                        }
                    }
                }), c0691n, i2115 | (i2116 & 112) | (i2116 & 896) | (i2116 & 7168) | (57344 & i2116) | (458752 & i2116) | (i2116 & 3670016), 0);
                function4 = function3;
                pVar4 = pVar3;
                j9 = j3;
                j10 = j111;
                f14 = f13;
                u10 = u9;
                q0Var3 = q0Var2;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                final A a14 = null;
                c0699r0S.f10839d = new Function2(pVar4, function4, j9, j10, f14, u10, q0Var3, a14, i3, i10) { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$3
                    final /* synthetic */ int $$changed;
                    final /* synthetic */ int $$default;
                    final /* synthetic */ long $containerColor;
                    final /* synthetic */ long $contentColor;
                    final /* synthetic */ androidx.compose.foundation.layout.U $contentPadding;
                    final /* synthetic */ Function2 $floatingActionButton;
                    final /* synthetic */ androidx.compose.ui.p $modifier;
                    final /* synthetic */ A $scrollBehavior;
                    final /* synthetic */ float $tonalElevation;
                    final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$$changed = i3;
                        this.$$default = i10;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i2117) {
                        AbstractC0625s.b(this.$actions, this.$modifier, this.$floatingActionButton, this.$containerColor, this.$contentColor, this.$tonalElevation, this.$contentPadding, this.$windowInsets, interfaceC0683j2, C0663c.V(this.$$changed | 1), this.$$default);
                    }
                };
            }
        }
        i11 |= 384;
        function3 = function2;
        if ((i3 & 3072) == 0) {
            if ((i10 & 8) == 0) {
                jA = j;
                if (c0691n2.e(jA)) {
                }
                i11 |= i23;
            } else {
                jA = j;
            }
            i11 |= i23;
        } else {
            jA = j;
        }
        if ((i3 & 24576) == 0) {
            if ((i10 & 16) == 0) {
                jB = j2;
                if (c0691n2.e(jB)) {
                }
                i11 |= i24;
            } else {
                jB = j2;
            }
            i11 |= i24;
        } else {
            jB = j2;
        }
        i14 = i10 & 32;
        if (i14 != 0) {
            if ((196608 & i3) == 0) {
                f11 = f10;
                if (c0691n2.c(f11)) {
                    i15 = 131072;
                } else {
                    i15 = DataUtil.SIZE_64K;
                }
                i11 |= i15;
            }
            i16 = i10 & 64;
            if (i16 != 0) {
                i18 = i11 | 1572864;
            } else {
                i17 = i11;
                if ((i3 & 1572864) == 0) {
                    if (c0691n2.f(u3)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i18 = i17 | i19;
                } else {
                    i18 = i17;
                }
            }
            if ((i3 & 12582912) != 0) {
                i18 |= ((i10 & 128) == 0 || !c0691n2.f(q0Var)) ? 4194304 : 8388608;
            }
            if ((i10 & 256) != 0) {
                i18 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (c0691n2.f(null)) {
                    i20 = 67108864;
                } else {
                    i20 = 33554432;
                }
                i18 |= i20;
            }
            i21 = i18;
            if ((i21 & 38347923) == 38347922) {
                c0691n2.P();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i12 != 0) {
                        function3 = null;
                    }
                    if ((i10 & 8) != 0) {
                        jA = AbstractC0655z.a(c0691n2);
                        i21 &= -7169;
                    }
                    if ((i10 & 16) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i21 &= -57345;
                    }
                    if (i14 != 0) {
                        f12 = AbstractC0655z.f10573a;
                    } else {
                        f12 = f11;
                    }
                    if (i16 != 0) {
                        u5 = AbstractC0655z.f10574b;
                    } else {
                        u5 = u3;
                    }
                    if ((i10 & 128) != 0) {
                        q0VarB = AbstractC0655z.b(c0691n2);
                        i21 &= -29360129;
                    } else {
                        q0VarB = q0Var;
                    }
                    f13 = f12;
                    j3 = jA;
                    u9 = u5;
                    q0Var2 = q0VarB;
                    pVar3 = pVar2;
                } else {
                    if (i22 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i12 != 0) {
                        function3 = null;
                    }
                    if ((i10 & 8) != 0) {
                        jA = AbstractC0655z.a(c0691n2);
                        i21 &= -7169;
                    }
                    if ((i10 & 16) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i21 &= -57345;
                    }
                    if (i14 != 0) {
                        f12 = AbstractC0655z.f10573a;
                    } else {
                        f12 = f11;
                    }
                    if (i16 != 0) {
                        u5 = AbstractC0655z.f10574b;
                    } else {
                        u5 = u3;
                    }
                    if ((i10 & 128) != 0) {
                        q0VarB = AbstractC0655z.b(c0691n2);
                        i21 &= -29360129;
                    } else {
                        q0VarB = q0Var;
                    }
                    f13 = f12;
                    j3 = jA;
                    u9 = u5;
                    q0Var2 = q0VarB;
                    pVar3 = pVar2;
                }
                long j112 = jB;
                c0691n2.r();
                int i2117 = 12582912 | ((i21 >> 3) & 14);
                int i2118 = i21 >> 6;
                c0691n = c0691n2;
                a(pVar3, j3, j112, f13, u9, q0Var2, androidx.compose.runtime.internal.b.b(c0691n2, 1566394874, new p051dc.o() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((androidx.compose.foundation.layout.e0) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.foundation.layout.e0 e0Var, InterfaceC0683j interfaceC0683j2, int i2119) {
                        int i21110;
                        if ((i2119 & 6) == 0) {
                            i21110 = i2119 | (((C0691n) interfaceC0683j2).f(e0Var) ? 4 : 2);
                        } else {
                            i21110 = i2119;
                        }
                        if ((i21110 & 19) == 18) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarA = e0Var.a(androidx.compose.ui.m.f11532a, 1.0f);
                        C0456g c0456g = AbstractC0460k.f8723a;
                        androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(693286680);
                        androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                        c0691n4.U(-1323940314);
                        int i21111 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        Function2 function5 = C0775g.f11722f;
                        C0663c.R(c0691n4, hA, function5);
                        Function2 function6 = C0775g.f11721e;
                        C0663c.R(c0691n4, interfaceC0688l0M, function6);
                        Function2 function7 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i21111))) {
                            androidx.appcompat.widget.d1.v(i21111, c0691n4, i21111, function7);
                        }
                        androidx.appcompat.widget.d1.y(c0691n4, aVarL, c0691n4, 0, 2058660585);
                        oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                        c0691n4.q(false);
                        androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        if (function3 != null) {
                            androidx.compose.ui.p pVarQ = AbstractC0451b.q(androidx.compose.foundation.layout.j0.f8718b, CropImageView.DEFAULT_ASPECT_RATIO, AbstractC0625s.f10478d, AbstractC0625s.c, CropImageView.DEFAULT_ASPECT_RATIO, 9);
                            androidx.compose.ui.i iVar = androidx.compose.ui.b.f11017a;
                            Function2 function8 = function3;
                            c0691n4.U(733328855);
                            androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n4);
                            c0691n4.U(-1323940314);
                            int i30 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M2 = c0691n4.m();
                            androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarQ);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hC, function5);
                            C0663c.R(c0691n4, interfaceC0688l0M2, function6);
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i30))) {
                                androidx.appcompat.widget.d1.v(i30, c0691n4, i30, function7);
                            }
                            androidx.appcompat.widget.d1.y(c0691n4, aVarL2, c0691n4, 0, 2058660585);
                            androidx.appcompat.widget.d1.D(function8, c0691n4, 0, false, true);
                            c0691n4.q(false);
                            c0691n4.q(false);
                        }
                    }
                }), c0691n, i2117 | (i2118 & 112) | (i2118 & 896) | (i2118 & 7168) | (57344 & i2118) | (458752 & i2118) | (i2118 & 3670016), 0);
                function4 = function3;
                pVar4 = pVar3;
                j9 = j3;
                j10 = j112;
                f14 = f13;
                u10 = u9;
                q0Var3 = q0Var2;
            } else {
                c0691n2.P();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i12 != 0) {
                        function3 = null;
                    }
                    if ((i10 & 8) != 0) {
                        jA = AbstractC0655z.a(c0691n2);
                        i21 &= -7169;
                    }
                    if ((i10 & 16) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i21 &= -57345;
                    }
                    if (i14 != 0) {
                        f12 = AbstractC0655z.f10573a;
                    } else {
                        f12 = f11;
                    }
                    if (i16 != 0) {
                        u5 = AbstractC0655z.f10574b;
                    } else {
                        u5 = u3;
                    }
                    if ((i10 & 128) != 0) {
                        q0VarB = AbstractC0655z.b(c0691n2);
                        i21 &= -29360129;
                    } else {
                        q0VarB = q0Var;
                    }
                    f13 = f12;
                    j3 = jA;
                    u9 = u5;
                    q0Var2 = q0VarB;
                    pVar3 = pVar2;
                } else {
                    if (i22 != 0) {
                        pVar2 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar2 = pVar;
                    }
                    if (i12 != 0) {
                        function3 = null;
                    }
                    if ((i10 & 8) != 0) {
                        jA = AbstractC0655z.a(c0691n2);
                        i21 &= -7169;
                    }
                    if ((i10 & 16) != 0) {
                        jB = AbstractC0572h0.b(jA, c0691n2);
                        i21 &= -57345;
                    }
                    if (i14 != 0) {
                        f12 = AbstractC0655z.f10573a;
                    } else {
                        f12 = f11;
                    }
                    if (i16 != 0) {
                        u5 = AbstractC0655z.f10574b;
                    } else {
                        u5 = u3;
                    }
                    if ((i10 & 128) != 0) {
                        q0VarB = AbstractC0655z.b(c0691n2);
                        i21 &= -29360129;
                    } else {
                        q0VarB = q0Var;
                    }
                    f13 = f12;
                    j3 = jA;
                    u9 = u5;
                    q0Var2 = q0VarB;
                    pVar3 = pVar2;
                }
                long j113 = jB;
                c0691n2.r();
                int i2119 = 12582912 | ((i21 >> 3) & 14);
                int i21110 = i21 >> 6;
                c0691n = c0691n2;
                a(pVar3, j3, j113, f13, u9, q0Var2, androidx.compose.runtime.internal.b.b(c0691n2, 1566394874, new p051dc.o() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((androidx.compose.foundation.layout.e0) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.foundation.layout.e0 e0Var, InterfaceC0683j interfaceC0683j2, int i21111) {
                        int i21112;
                        if ((i21111 & 6) == 0) {
                            i21112 = i21111 | (((C0691n) interfaceC0683j2).f(e0Var) ? 4 : 2);
                        } else {
                            i21112 = i21111;
                        }
                        if ((i21112 & 19) == 18) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        androidx.compose.ui.p pVarA = e0Var.a(androidx.compose.ui.m.f11532a, 1.0f);
                        C0456g c0456g = AbstractC0460k.f8723a;
                        androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(693286680);
                        androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                        c0691n4.U(-1323940314);
                        int i21113 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        Function2 function5 = C0775g.f11722f;
                        C0663c.R(c0691n4, hA, function5);
                        Function2 function6 = C0775g.f11721e;
                        C0663c.R(c0691n4, interfaceC0688l0M, function6);
                        Function2 function7 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i21113))) {
                            androidx.appcompat.widget.d1.v(i21113, c0691n4, i21113, function7);
                        }
                        androidx.appcompat.widget.d1.y(c0691n4, aVarL, c0691n4, 0, 2058660585);
                        oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                        c0691n4.q(false);
                        androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        if (function3 != null) {
                            androidx.compose.ui.p pVarQ = AbstractC0451b.q(androidx.compose.foundation.layout.j0.f8718b, CropImageView.DEFAULT_ASPECT_RATIO, AbstractC0625s.f10478d, AbstractC0625s.c, CropImageView.DEFAULT_ASPECT_RATIO, 9);
                            androidx.compose.ui.i iVar = androidx.compose.ui.b.f11017a;
                            Function2 function8 = function3;
                            c0691n4.U(733328855);
                            androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n4);
                            c0691n4.U(-1323940314);
                            int i30 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M2 = c0691n4.m();
                            androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarQ);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hC, function5);
                            C0663c.R(c0691n4, interfaceC0688l0M2, function6);
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i30))) {
                                androidx.appcompat.widget.d1.v(i30, c0691n4, i30, function7);
                            }
                            androidx.appcompat.widget.d1.y(c0691n4, aVarL2, c0691n4, 0, 2058660585);
                            androidx.appcompat.widget.d1.D(function8, c0691n4, 0, false, true);
                            c0691n4.q(false);
                            c0691n4.q(false);
                        }
                    }
                }), c0691n, i2119 | (i21110 & 112) | (i21110 & 896) | (i21110 & 7168) | (57344 & i21110) | (458752 & i21110) | (i21110 & 3670016), 0);
                function4 = function3;
                pVar4 = pVar3;
                j9 = j3;
                j10 = j113;
                f14 = f13;
                u10 = u9;
                q0Var3 = q0Var2;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                final A a15 = null;
                c0699r0S.f10839d = new Function2(pVar4, function4, j9, j10, f14, u10, q0Var3, a15, i3, i10) { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$3
                    final /* synthetic */ int $$changed;
                    final /* synthetic */ int $$default;
                    final /* synthetic */ long $containerColor;
                    final /* synthetic */ long $contentColor;
                    final /* synthetic */ androidx.compose.foundation.layout.U $contentPadding;
                    final /* synthetic */ Function2 $floatingActionButton;
                    final /* synthetic */ androidx.compose.ui.p $modifier;
                    final /* synthetic */ A $scrollBehavior;
                    final /* synthetic */ float $tonalElevation;
                    final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$$changed = i3;
                        this.$$default = i10;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i21111) {
                        AbstractC0625s.b(this.$actions, this.$modifier, this.$floatingActionButton, this.$containerColor, this.$contentColor, this.$tonalElevation, this.$contentPadding, this.$windowInsets, interfaceC0683j2, C0663c.V(this.$$changed | 1), this.$$default);
                    }
                };
            }
        }
        i11 |= 196608;
        f11 = f10;
        i16 = i10 & 64;
        if (i16 != 0) {
            i18 = i11 | 1572864;
        } else {
            i17 = i11;
            if ((i3 & 1572864) == 0) {
                if (c0691n2.f(u3)) {
                    i19 = 1048576;
                } else {
                    i19 = 524288;
                }
                i18 = i17 | i19;
            } else {
                i18 = i17;
            }
        }
        if ((i3 & 12582912) != 0) {
            i18 |= ((i10 & 128) == 0 || !c0691n2.f(q0Var)) ? 4194304 : 8388608;
        }
        if ((i10 & 256) != 0) {
            i18 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (c0691n2.f(null)) {
                i20 = 67108864;
            } else {
                i20 = 33554432;
            }
            i18 |= i20;
        }
        i21 = i18;
        if ((i21 & 38347923) == 38347922) {
            c0691n2.P();
            if ((i3 & 1) != 0) {
                if (i22 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i12 != 0) {
                    function3 = null;
                }
                if ((i10 & 8) != 0) {
                    jA = AbstractC0655z.a(c0691n2);
                    i21 &= -7169;
                }
                if ((i10 & 16) != 0) {
                    jB = AbstractC0572h0.b(jA, c0691n2);
                    i21 &= -57345;
                }
                if (i14 != 0) {
                    f12 = AbstractC0655z.f10573a;
                } else {
                    f12 = f11;
                }
                if (i16 != 0) {
                    u5 = AbstractC0655z.f10574b;
                } else {
                    u5 = u3;
                }
                if ((i10 & 128) != 0) {
                    q0VarB = AbstractC0655z.b(c0691n2);
                    i21 &= -29360129;
                } else {
                    q0VarB = q0Var;
                }
                f13 = f12;
                j3 = jA;
                u9 = u5;
                q0Var2 = q0VarB;
                pVar3 = pVar2;
            } else {
                if (i22 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i12 != 0) {
                    function3 = null;
                }
                if ((i10 & 8) != 0) {
                    jA = AbstractC0655z.a(c0691n2);
                    i21 &= -7169;
                }
                if ((i10 & 16) != 0) {
                    jB = AbstractC0572h0.b(jA, c0691n2);
                    i21 &= -57345;
                }
                if (i14 != 0) {
                    f12 = AbstractC0655z.f10573a;
                } else {
                    f12 = f11;
                }
                if (i16 != 0) {
                    u5 = AbstractC0655z.f10574b;
                } else {
                    u5 = u3;
                }
                if ((i10 & 128) != 0) {
                    q0VarB = AbstractC0655z.b(c0691n2);
                    i21 &= -29360129;
                } else {
                    q0VarB = q0Var;
                }
                f13 = f12;
                j3 = jA;
                u9 = u5;
                q0Var2 = q0VarB;
                pVar3 = pVar2;
            }
            long j114 = jB;
            c0691n2.r();
            int i21111 = 12582912 | ((i21 >> 3) & 14);
            int i21112 = i21 >> 6;
            c0691n = c0691n2;
            a(pVar3, j3, j114, f13, u9, q0Var2, androidx.compose.runtime.internal.b.b(c0691n2, 1566394874, new p051dc.o() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((androidx.compose.foundation.layout.e0) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.foundation.layout.e0 e0Var, InterfaceC0683j interfaceC0683j2, int i21113) {
                    int i21114;
                    if ((i21113 & 6) == 0) {
                        i21114 = i21113 | (((C0691n) interfaceC0683j2).f(e0Var) ? 4 : 2);
                    } else {
                        i21114 = i21113;
                    }
                    if ((i21114 & 19) == 18) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    androidx.compose.ui.p pVarA = e0Var.a(androidx.compose.ui.m.f11532a, 1.0f);
                    C0456g c0456g = AbstractC0460k.f8723a;
                    androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                    p051dc.o oVar2 = oVar;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(693286680);
                    androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                    c0691n4.U(-1323940314);
                    int i21115 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar);
                    } else {
                        c0691n4.g0();
                    }
                    Function2 function5 = C0775g.f11722f;
                    C0663c.R(c0691n4, hA, function5);
                    Function2 function6 = C0775g.f11721e;
                    C0663c.R(c0691n4, interfaceC0688l0M, function6);
                    Function2 function7 = C0775g.f11723g;
                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i21115))) {
                        androidx.appcompat.widget.d1.v(i21115, c0691n4, i21115, function7);
                    }
                    androidx.appcompat.widget.d1.y(c0691n4, aVarL, c0691n4, 0, 2058660585);
                    oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                    c0691n4.q(false);
                    androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                    if (function3 != null) {
                        androidx.compose.ui.p pVarQ = AbstractC0451b.q(androidx.compose.foundation.layout.j0.f8718b, CropImageView.DEFAULT_ASPECT_RATIO, AbstractC0625s.f10478d, AbstractC0625s.c, CropImageView.DEFAULT_ASPECT_RATIO, 9);
                        androidx.compose.ui.i iVar = androidx.compose.ui.b.f11017a;
                        Function2 function8 = function3;
                        c0691n4.U(733328855);
                        androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n4);
                        c0691n4.U(-1323940314);
                        int i30 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M2 = c0691n4.m();
                        androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarQ);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hC, function5);
                        C0663c.R(c0691n4, interfaceC0688l0M2, function6);
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i30))) {
                            androidx.appcompat.widget.d1.v(i30, c0691n4, i30, function7);
                        }
                        androidx.appcompat.widget.d1.y(c0691n4, aVarL2, c0691n4, 0, 2058660585);
                        androidx.appcompat.widget.d1.D(function8, c0691n4, 0, false, true);
                        c0691n4.q(false);
                        c0691n4.q(false);
                    }
                }
            }), c0691n, i21111 | (i21112 & 112) | (i21112 & 896) | (i21112 & 7168) | (57344 & i21112) | (458752 & i21112) | (i21112 & 3670016), 0);
            function4 = function3;
            pVar4 = pVar3;
            j9 = j3;
            j10 = j114;
            f14 = f13;
            u10 = u9;
            q0Var3 = q0Var2;
        } else {
            c0691n2.P();
            if ((i3 & 1) != 0) {
                if (i22 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i12 != 0) {
                    function3 = null;
                }
                if ((i10 & 8) != 0) {
                    jA = AbstractC0655z.a(c0691n2);
                    i21 &= -7169;
                }
                if ((i10 & 16) != 0) {
                    jB = AbstractC0572h0.b(jA, c0691n2);
                    i21 &= -57345;
                }
                if (i14 != 0) {
                    f12 = AbstractC0655z.f10573a;
                } else {
                    f12 = f11;
                }
                if (i16 != 0) {
                    u5 = AbstractC0655z.f10574b;
                } else {
                    u5 = u3;
                }
                if ((i10 & 128) != 0) {
                    q0VarB = AbstractC0655z.b(c0691n2);
                    i21 &= -29360129;
                } else {
                    q0VarB = q0Var;
                }
                f13 = f12;
                j3 = jA;
                u9 = u5;
                q0Var2 = q0VarB;
                pVar3 = pVar2;
            } else {
                if (i22 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar2 = pVar;
                }
                if (i12 != 0) {
                    function3 = null;
                }
                if ((i10 & 8) != 0) {
                    jA = AbstractC0655z.a(c0691n2);
                    i21 &= -7169;
                }
                if ((i10 & 16) != 0) {
                    jB = AbstractC0572h0.b(jA, c0691n2);
                    i21 &= -57345;
                }
                if (i14 != 0) {
                    f12 = AbstractC0655z.f10573a;
                } else {
                    f12 = f11;
                }
                if (i16 != 0) {
                    u5 = AbstractC0655z.f10574b;
                } else {
                    u5 = u3;
                }
                if ((i10 & 128) != 0) {
                    q0VarB = AbstractC0655z.b(c0691n2);
                    i21 &= -29360129;
                } else {
                    q0VarB = q0Var;
                }
                f13 = f12;
                j3 = jA;
                u9 = u5;
                q0Var2 = q0VarB;
                pVar3 = pVar2;
            }
            long j115 = jB;
            c0691n2.r();
            int i21113 = 12582912 | ((i21 >> 3) & 14);
            int i21114 = i21 >> 6;
            c0691n = c0691n2;
            a(pVar3, j3, j115, f13, u9, q0Var2, androidx.compose.runtime.internal.b.b(c0691n2, 1566394874, new p051dc.o() { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((androidx.compose.foundation.layout.e0) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.foundation.layout.e0 e0Var, InterfaceC0683j interfaceC0683j2, int i21115) {
                    int i21116;
                    if ((i21115 & 6) == 0) {
                        i21116 = i21115 | (((C0691n) interfaceC0683j2).f(e0Var) ? 4 : 2);
                    } else {
                        i21116 = i21115;
                    }
                    if ((i21116 & 19) == 18) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    androidx.compose.ui.p pVarA = e0Var.a(androidx.compose.ui.m.f11532a, 1.0f);
                    C0456g c0456g = AbstractC0460k.f8723a;
                    androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                    p051dc.o oVar2 = oVar;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(693286680);
                    androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                    c0691n4.U(-1323940314);
                    int i21117 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar);
                    } else {
                        c0691n4.g0();
                    }
                    Function2 function5 = C0775g.f11722f;
                    C0663c.R(c0691n4, hA, function5);
                    Function2 function6 = C0775g.f11721e;
                    C0663c.R(c0691n4, interfaceC0688l0M, function6);
                    Function2 function7 = C0775g.f11723g;
                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i21117))) {
                        androidx.appcompat.widget.d1.v(i21117, c0691n4, i21117, function7);
                    }
                    androidx.appcompat.widget.d1.y(c0691n4, aVarL, c0691n4, 0, 2058660585);
                    oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                    c0691n4.q(false);
                    androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                    if (function3 != null) {
                        androidx.compose.ui.p pVarQ = AbstractC0451b.q(androidx.compose.foundation.layout.j0.f8718b, CropImageView.DEFAULT_ASPECT_RATIO, AbstractC0625s.f10478d, AbstractC0625s.c, CropImageView.DEFAULT_ASPECT_RATIO, 9);
                        androidx.compose.ui.i iVar = androidx.compose.ui.b.f11017a;
                        Function2 function8 = function3;
                        c0691n4.U(733328855);
                        androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n4);
                        c0691n4.U(-1323940314);
                        int i30 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M2 = c0691n4.m();
                        androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarQ);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hC, function5);
                        C0663c.R(c0691n4, interfaceC0688l0M2, function6);
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i30))) {
                            androidx.appcompat.widget.d1.v(i30, c0691n4, i30, function7);
                        }
                        androidx.appcompat.widget.d1.y(c0691n4, aVarL2, c0691n4, 0, 2058660585);
                        androidx.appcompat.widget.d1.D(function8, c0691n4, 0, false, true);
                        c0691n4.q(false);
                        c0691n4.q(false);
                    }
                }
            }), c0691n, i21113 | (i21114 & 112) | (i21114 & 896) | (i21114 & 7168) | (57344 & i21114) | (458752 & i21114) | (i21114 & 3670016), 0);
            function4 = function3;
            pVar4 = pVar3;
            j9 = j3;
            j10 = j115;
            f14 = f13;
            u10 = u9;
            q0Var3 = q0Var2;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            final A a16 = null;
            c0699r0S.f10839d = new Function2(pVar4, function4, j9, j10, f14, u10, q0Var3, a16, i3, i10) { // from class: androidx.compose.material3.AppBarKt$BottomAppBar$3
                final /* synthetic */ int $$changed;
                final /* synthetic */ int $$default;
                final /* synthetic */ long $containerColor;
                final /* synthetic */ long $contentColor;
                final /* synthetic */ androidx.compose.foundation.layout.U $contentPadding;
                final /* synthetic */ Function2 $floatingActionButton;
                final /* synthetic */ androidx.compose.ui.p $modifier;
                final /* synthetic */ A $scrollBehavior;
                final /* synthetic */ float $tonalElevation;
                final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                    this.$$changed = i3;
                    this.$$default = i10;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i21115) {
                    AbstractC0625s.b(this.$actions, this.$modifier, this.$floatingActionButton, this.$containerColor, this.$contentColor, this.$tonalElevation, this.$contentPadding, this.$windowInsets, interfaceC0683j2, C0663c.V(this.$$changed | 1), this.$$default);
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x011c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0120  */
    /* JADX WARN: Code duplicated, block: B:106:0x013c  */
    /* JADX WARN: Code duplicated, block: B:107:0x013e  */
    /* JADX WARN: Code duplicated, block: B:110:0x014a  */
    /* JADX WARN: Code duplicated, block: B:114:0x0151  */
    /* JADX WARN: Code duplicated, block: B:117:0x016a  */
    /* JADX WARN: Code duplicated, block: B:121:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:92:0x0100  */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.compose.material3.AppBarKt$SingleRowTopAppBar$actionsRow$1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r7v33, types: [androidx.compose.material3.AppBarKt$SingleRowTopAppBar$2, kotlin.jvm.internal.Lambda] */
    public static final void c(androidx.compose.ui.p pVar, final Function2 function2, final androidx.compose.ui.text.B b10, final boolean z10, final Function2 function3, p051dc.o oVar, final androidx.compose.foundation.layout.q0 q0Var, final J3 j3, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        androidx.compose.ui.p pVar2;
        int i11;
        final Function2 function4;
        final androidx.compose.ui.text.B b11;
        final boolean z11;
        final Function2 function5;
        int i12;
        int i13;
        androidx.compose.ui.m mVar;
        final float f10;
        boolean z12;
        boolean zC;
        Object objJ;
        float f11;
        K3 k10;
        C0691n c0691n;
        final androidx.compose.ui.p pVar3;
        C0699r0 c0699r0S;
        final p051dc.o oVar2 = oVar;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(1841601619);
        int i14 = i10 & 1;
        if (i14 != 0) {
            i11 = i3 | 6;
            pVar2 = pVar;
        } else if ((i3 & 6) == 0) {
            pVar2 = pVar;
            i11 = (c0691n2.f(pVar2) ? 4 : 2) | i3;
        } else {
            pVar2 = pVar;
            i11 = i3;
        }
        if ((i10 & 2) != 0) {
            i11 |= 48;
            function4 = function2;
        } else {
            function4 = function2;
            if ((i3 & 48) == 0) {
                i11 |= c0691n2.h(function4) ? 32 : 16;
            }
        }
        if ((i10 & 4) != 0) {
            i11 |= 384;
            b11 = b10;
        } else {
            b11 = b10;
            if ((i3 & 384) == 0) {
                i11 |= c0691n2.f(b11) ? 256 : 128;
            }
        }
        if ((i10 & 8) != 0) {
            i11 |= 3072;
            z11 = z10;
        } else {
            z11 = z10;
            if ((i3 & 3072) == 0) {
                i11 |= c0691n2.g(z11) ? 2048 : 1024;
            }
        }
        if ((i10 & 16) != 0) {
            i11 |= 24576;
            function5 = function3;
        } else {
            function5 = function3;
            if ((i3 & 24576) == 0) {
                i11 |= c0691n2.h(function5) ? 16384 : 8192;
            }
        }
        if ((i10 & 32) != 0) {
            i11 |= 196608;
        } else if ((i3 & 196608) == 0) {
            i11 |= c0691n2.h(oVar2) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((i10 & 64) == 0) {
            if ((i3 & 1572864) == 0) {
                i11 |= c0691n2.f(q0Var) ? 1048576 : 524288;
            }
            if ((i10 & 128) != 0) {
                i11 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (c0691n2.f(j3)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i11 |= i12;
            }
            if ((i10 & 256) != 0) {
                i11 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (c0691n2.f(null)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i11 |= i13;
            }
            if ((38347923 & i11) == 38347922 || !c0691n2.z()) {
                mVar = androidx.compose.ui.m.f11532a;
                if (i14 != 0) {
                    pVar2 = mVar;
                }
                f10 = -((T.b) c0691n2.k(AbstractC0801d0.f11932e)).k0(p285y.h0.f38875b);
                c0691n2.U(-1008351447);
                if ((i11 & 234881024) == 67108864) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zC = z12 | c0691n2.c(f10);
                objJ = c0691n2.J();
                if (zC || objJ == C0681i.f10754a) {
                    final K3 k11 = null;
                    objJ = new p051dc.a(k11, f10) { // from class: androidx.compose.material3.AppBarKt$SingleRowTopAppBar$1$1
                        final /* synthetic */ float $heightOffsetLimit;
                        final /* synthetic */ K3 $scrollBehavior;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                            this.$heightOffsetLimit = f10;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m195invoke() {
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m195invoke();
                            return kotlin.m.f33901a;
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                C0663c.g((p051dc.a) objJ, c0691n2);
                f11 = CropImageView.DEFAULT_ASPECT_RATIO;
                if (CropImageView.DEFAULT_ASPECT_RATIO > 0.01f) {
                    f11 = 1.0f;
                }
                androidx.compose.runtime.Q0 q0A = androidx.compose.animation.K.a(androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(f11)), AbstractC0374b.w(5, null), c0691n2, 48);
                oVar2 = oVar;
                final androidx.compose.runtime.internal.a aVarB = androidx.compose.runtime.internal.b.b(c0691n2, 1520880938, new Function2() { // from class: androidx.compose.material3.AppBarKt$SingleRowTopAppBar$actionsRow$1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i15) {
                        if ((i15 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        C0456g c0456g = AbstractC0460k.f8724b;
                        androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                        p051dc.o oVar3 = oVar2;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(693286680);
                        androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                        c0691n4.U(-1323940314);
                        int i16 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function6 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i16))) {
                            androidx.appcompat.widget.d1.v(i16, c0691n4, i16, function6);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        oVar3.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                        c0691n4.q(false);
                        androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                    }
                });
                c0691n2.U(-1008350212);
                c0691n2.q(false);
                final K3 k12 = null;
                k10 = null;
                c0691n = c0691n2;
                AbstractC0550c3.a(pVar2.f0(mVar), null, ((C0737u) q0A.getValue()).f11265a, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 376925230, new Function2(j3, function4, b11, z11, function5, aVarB, k12) { // from class: androidx.compose.material3.AppBarKt$SingleRowTopAppBar$2
                    final /* synthetic */ Function2 $actionsRow;
                    final /* synthetic */ boolean $centeredTitle;
                    final /* synthetic */ J3 $colors;
                    final /* synthetic */ Function2 $navigationIcon;
                    final /* synthetic */ K3 $scrollBehavior;
                    final /* synthetic */ Function2 $title;
                    final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i15) {
                        if ((i15 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        float fK0 = CropImageView.DEFAULT_ASPECT_RATIO + ((T.b) c0691n4.k(AbstractC0801d0.f11932e)).k0(p285y.h0.f38875b);
                        androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(androidx.compose.ui.m.f11532a, this.$windowInsets));
                        J3 j9 = this.$colors;
                        long j = j9.c;
                        long j2 = j9.f9915d;
                        long j10 = j9.f9916e;
                        Function2 function6 = this.$title;
                        androidx.compose.ui.text.B b12 = this.$titleTextStyle;
                        C0455f c0455f = AbstractC0460k.f8726e;
                        AbstractC0625s.f(pVarC, fK0, j, j2, j10, function6, b12, 1.0f, c0455f, this.$centeredTitle ? c0455f : AbstractC0460k.f8723a, 0, false, this.$navigationIcon, this.$actionsRow, c0691n4, 113246208, 3126);
                    }
                }), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
            } else {
                c0691n2.N();
                c0691n = c0691n2;
                k10 = null;
            }
            pVar3 = pVar2;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                final K3 k13 = k10;
                c0699r0S.f10839d = new Function2(function2, b10, z10, function3, oVar2, q0Var, j3, k13, i3, i10) { // from class: androidx.compose.material3.AppBarKt$SingleRowTopAppBar$3
                    final /* synthetic */ int $$changed;
                    final /* synthetic */ int $$default;
                    final /* synthetic */ p051dc.o $actions;
                    final /* synthetic */ boolean $centeredTitle;
                    final /* synthetic */ J3 $colors;
                    final /* synthetic */ Function2 $navigationIcon;
                    final /* synthetic */ K3 $scrollBehavior;
                    final /* synthetic */ Function2 $title;
                    final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                    final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$$changed = i3;
                        this.$$default = i10;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i15) {
                        AbstractC0625s.c(this.$modifier, this.$title, this.$titleTextStyle, this.$centeredTitle, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, interfaceC0683j2, C0663c.V(this.$$changed | 1), this.$$default);
                    }
                };
            }
        }
        i11 |= 1572864;
        if ((i10 & 128) != 0) {
            i11 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (c0691n2.f(j3)) {
                i12 = 8388608;
            } else {
                i12 = 4194304;
            }
            i11 |= i12;
        }
        if ((i10 & 256) != 0) {
            i11 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (c0691n2.f(null)) {
                i13 = 67108864;
            } else {
                i13 = 33554432;
            }
            i11 |= i13;
        }
        if ((38347923 & i11) == 38347922) {
            mVar = androidx.compose.ui.m.f11532a;
            if (i14 != 0) {
                pVar2 = mVar;
            }
            f10 = -((T.b) c0691n2.k(AbstractC0801d0.f11932e)).k0(p285y.h0.f38875b);
            c0691n2.U(-1008351447);
            if ((i11 & 234881024) == 67108864) {
                z12 = true;
            } else {
                z12 = false;
            }
            zC = z12 | c0691n2.c(f10);
            objJ = c0691n2.J();
            if (zC) {
                final K3 k14 = null;
                objJ = new p051dc.a(k14, f10) { // from class: androidx.compose.material3.AppBarKt$SingleRowTopAppBar$1$1
                    final /* synthetic */ float $heightOffsetLimit;
                    final /* synthetic */ K3 $scrollBehavior;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                        this.$heightOffsetLimit = f10;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m195invoke() {
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m195invoke();
                        return kotlin.m.f33901a;
                    }
                };
                c0691n2.d0(objJ);
            } else {
                final K3 k15 = null;
                objJ = new p051dc.a(k15, f10) { // from class: androidx.compose.material3.AppBarKt$SingleRowTopAppBar$1$1
                    final /* synthetic */ float $heightOffsetLimit;
                    final /* synthetic */ K3 $scrollBehavior;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                        this.$heightOffsetLimit = f10;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m195invoke() {
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m195invoke();
                        return kotlin.m.f33901a;
                    }
                };
                c0691n2.d0(objJ);
            }
            c0691n2.q(false);
            C0663c.g((p051dc.a) objJ, c0691n2);
            f11 = CropImageView.DEFAULT_ASPECT_RATIO;
            if (CropImageView.DEFAULT_ASPECT_RATIO > 0.01f) {
                f11 = 1.0f;
            }
            androidx.compose.runtime.Q0 q0A2 = androidx.compose.animation.K.a(androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(f11)), AbstractC0374b.w(5, null), c0691n2, 48);
            oVar2 = oVar;
            final Function2 aVarB2 = androidx.compose.runtime.internal.b.b(c0691n2, 1520880938, new Function2() { // from class: androidx.compose.material3.AppBarKt$SingleRowTopAppBar$actionsRow$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i15) {
                    if ((i15 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    C0456g c0456g = AbstractC0460k.f8724b;
                    androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                    p051dc.o oVar3 = oVar2;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(693286680);
                    androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                    c0691n4.U(-1323940314);
                    int i16 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar);
                    } else {
                        c0691n4.g0();
                    }
                    C0663c.R(c0691n4, hA, C0775g.f11722f);
                    C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function6 = C0775g.f11723g;
                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i16))) {
                        androidx.appcompat.widget.d1.v(i16, c0691n4, i16, function6);
                    }
                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                    oVar3.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                    c0691n4.q(false);
                    androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                }
            });
            c0691n2.U(-1008350212);
            c0691n2.q(false);
            final K3 k16 = null;
            k10 = null;
            c0691n = c0691n2;
            AbstractC0550c3.a(pVar2.f0(mVar), null, ((C0737u) q0A2.getValue()).f11265a, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 376925230, new Function2(j3, function4, b11, z11, function5, aVarB2, k16) { // from class: androidx.compose.material3.AppBarKt$SingleRowTopAppBar$2
                final /* synthetic */ Function2 $actionsRow;
                final /* synthetic */ boolean $centeredTitle;
                final /* synthetic */ J3 $colors;
                final /* synthetic */ Function2 $navigationIcon;
                final /* synthetic */ K3 $scrollBehavior;
                final /* synthetic */ Function2 $title;
                final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i15) {
                    if ((i15 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    float fK0 = CropImageView.DEFAULT_ASPECT_RATIO + ((T.b) c0691n4.k(AbstractC0801d0.f11932e)).k0(p285y.h0.f38875b);
                    androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(androidx.compose.ui.m.f11532a, this.$windowInsets));
                    J3 j9 = this.$colors;
                    long j = j9.c;
                    long j2 = j9.f9915d;
                    long j10 = j9.f9916e;
                    Function2 function6 = this.$title;
                    androidx.compose.ui.text.B b12 = this.$titleTextStyle;
                    C0455f c0455f = AbstractC0460k.f8726e;
                    AbstractC0625s.f(pVarC, fK0, j, j2, j10, function6, b12, 1.0f, c0455f, this.$centeredTitle ? c0455f : AbstractC0460k.f8723a, 0, false, this.$navigationIcon, this.$actionsRow, c0691n4, 113246208, 3126);
                }
            }), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
        } else {
            mVar = androidx.compose.ui.m.f11532a;
            if (i14 != 0) {
                pVar2 = mVar;
            }
            f10 = -((T.b) c0691n2.k(AbstractC0801d0.f11932e)).k0(p285y.h0.f38875b);
            c0691n2.U(-1008351447);
            if ((i11 & 234881024) == 67108864) {
                z12 = true;
            } else {
                z12 = false;
            }
            zC = z12 | c0691n2.c(f10);
            objJ = c0691n2.J();
            if (zC) {
                final K3 k17 = null;
                objJ = new p051dc.a(k17, f10) { // from class: androidx.compose.material3.AppBarKt$SingleRowTopAppBar$1$1
                    final /* synthetic */ float $heightOffsetLimit;
                    final /* synthetic */ K3 $scrollBehavior;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                        this.$heightOffsetLimit = f10;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m195invoke() {
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m195invoke();
                        return kotlin.m.f33901a;
                    }
                };
                c0691n2.d0(objJ);
            } else {
                final K3 k18 = null;
                objJ = new p051dc.a(k18, f10) { // from class: androidx.compose.material3.AppBarKt$SingleRowTopAppBar$1$1
                    final /* synthetic */ float $heightOffsetLimit;
                    final /* synthetic */ K3 $scrollBehavior;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                        this.$heightOffsetLimit = f10;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m195invoke() {
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m195invoke();
                        return kotlin.m.f33901a;
                    }
                };
                c0691n2.d0(objJ);
            }
            c0691n2.q(false);
            C0663c.g((p051dc.a) objJ, c0691n2);
            f11 = CropImageView.DEFAULT_ASPECT_RATIO;
            if (CropImageView.DEFAULT_ASPECT_RATIO > 0.01f) {
                f11 = 1.0f;
            }
            androidx.compose.runtime.Q0 q0A3 = androidx.compose.animation.K.a(androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(f11)), AbstractC0374b.w(5, null), c0691n2, 48);
            oVar2 = oVar;
            final Function2 aVarB3 = androidx.compose.runtime.internal.b.b(c0691n2, 1520880938, new Function2() { // from class: androidx.compose.material3.AppBarKt$SingleRowTopAppBar$actionsRow$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i15) {
                    if ((i15 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    C0456g c0456g = AbstractC0460k.f8724b;
                    androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                    p051dc.o oVar3 = oVar2;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(693286680);
                    androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                    c0691n4.U(-1323940314);
                    int i16 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar);
                    } else {
                        c0691n4.g0();
                    }
                    C0663c.R(c0691n4, hA, C0775g.f11722f);
                    C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function6 = C0775g.f11723g;
                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i16))) {
                        androidx.appcompat.widget.d1.v(i16, c0691n4, i16, function6);
                    }
                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                    oVar3.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                    c0691n4.q(false);
                    androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                }
            });
            c0691n2.U(-1008350212);
            c0691n2.q(false);
            final K3 k19 = null;
            k10 = null;
            c0691n = c0691n2;
            AbstractC0550c3.a(pVar2.f0(mVar), null, ((C0737u) q0A3.getValue()).f11265a, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 376925230, new Function2(j3, function4, b11, z11, function5, aVarB3, k19) { // from class: androidx.compose.material3.AppBarKt$SingleRowTopAppBar$2
                final /* synthetic */ Function2 $actionsRow;
                final /* synthetic */ boolean $centeredTitle;
                final /* synthetic */ J3 $colors;
                final /* synthetic */ Function2 $navigationIcon;
                final /* synthetic */ K3 $scrollBehavior;
                final /* synthetic */ Function2 $title;
                final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i15) {
                    if ((i15 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    float fK0 = CropImageView.DEFAULT_ASPECT_RATIO + ((T.b) c0691n4.k(AbstractC0801d0.f11932e)).k0(p285y.h0.f38875b);
                    androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(androidx.compose.ui.m.f11532a, this.$windowInsets));
                    J3 j9 = this.$colors;
                    long j = j9.c;
                    long j2 = j9.f9915d;
                    long j10 = j9.f9916e;
                    Function2 function6 = this.$title;
                    androidx.compose.ui.text.B b12 = this.$titleTextStyle;
                    C0455f c0455f = AbstractC0460k.f8726e;
                    AbstractC0625s.f(pVarC, fK0, j, j2, j10, function6, b12, 1.0f, c0455f, this.$centeredTitle ? c0455f : AbstractC0460k.f8723a, 0, false, this.$navigationIcon, this.$actionsRow, c0691n4, 113246208, 3126);
                }
            }), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
        }
        pVar3 = pVar2;
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            final K3 k110 = k10;
            c0699r0S.f10839d = new Function2(function2, b10, z10, function3, oVar2, q0Var, j3, k110, i3, i10) { // from class: androidx.compose.material3.AppBarKt$SingleRowTopAppBar$3
                final /* synthetic */ int $$changed;
                final /* synthetic */ int $$default;
                final /* synthetic */ p051dc.o $actions;
                final /* synthetic */ boolean $centeredTitle;
                final /* synthetic */ J3 $colors;
                final /* synthetic */ Function2 $navigationIcon;
                final /* synthetic */ K3 $scrollBehavior;
                final /* synthetic */ Function2 $title;
                final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                    this.$$changed = i3;
                    this.$$default = i10;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i15) {
                    AbstractC0625s.c(this.$modifier, this.$title, this.$titleTextStyle, this.$centeredTitle, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, interfaceC0683j2, C0663c.V(this.$$changed | 1), this.$$default);
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0115  */
    /* JADX WARN: Code duplicated, block: B:101:0x0118  */
    /* JADX WARN: Code duplicated, block: B:103:0x011b  */
    /* JADX WARN: Code duplicated, block: B:106:0x0122  */
    /* JADX WARN: Code duplicated, block: B:107:0x0150  */
    /* JADX WARN: Code duplicated, block: B:110:0x0155  */
    /* JADX WARN: Code duplicated, block: B:115:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0081  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:61:0x009d  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:96:0x010d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x010f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0112  */
    public static final void d(final Function2 function2, androidx.compose.ui.p pVar, Function2 function3, p051dc.o oVar, androidx.compose.foundation.layout.q0 q0Var, J3 j3, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        Function2 function4;
        int i11;
        androidx.compose.ui.p pVar2;
        int i12;
        Function2 function5;
        int i13;
        int i14;
        p051dc.o oVar2;
        int i15;
        androidx.compose.foundation.layout.q0 q0Var2;
        J3 j3P;
        int i16;
        androidx.compose.ui.p pVar3;
        Function2 function6;
        androidx.compose.foundation.layout.q0 p3;
        Function2 function7;
        androidx.compose.foundation.layout.q0 q0Var3;
        p051dc.o oVar3;
        J3 j9;
        androidx.compose.ui.p pVar4;
        C0691n c0691n;
        final androidx.compose.ui.p pVar5;
        final Function2 function8;
        final p051dc.o oVar4;
        final androidx.compose.foundation.layout.q0 q0Var4;
        final J3 j10;
        C0699r0 c0699r0S;
        int i17;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(1906353009);
        if ((i10 & 1) != 0) {
            i11 = i3 | 6;
            function4 = function2;
        } else {
            function4 = function2;
            if ((i3 & 6) == 0) {
                i11 = (c0691n2.h(function4) ? 4 : 2) | i3;
            } else {
                i11 = i3;
            }
        }
        int i18 = i10 & 2;
        if (i18 == 0) {
            if ((i3 & 48) == 0) {
                pVar2 = pVar;
                i11 |= c0691n2.f(pVar2) ? 32 : 16;
            }
            i12 = i10 & 4;
            if (i12 != 0) {
                if ((i3 & 384) == 0) {
                    function5 = function3;
                    if (c0691n2.h(function5)) {
                        i13 = 256;
                    } else {
                        i13 = 128;
                    }
                    i11 |= i13;
                }
                i14 = i10 & 8;
                if (i14 != 0) {
                    if ((i3 & 3072) == 0) {
                        oVar2 = oVar;
                        if (c0691n2.h(oVar2)) {
                            i15 = 2048;
                        } else {
                            i15 = 1024;
                        }
                        i11 |= i15;
                    }
                    if ((i3 & 24576) == 0) {
                        if ((i10 & 16) == 0) {
                            q0Var2 = q0Var;
                            int i19 = c0691n2.f(q0Var2) ? 16384 : 8192;
                            i11 |= i19;
                        } else {
                            q0Var2 = q0Var;
                        }
                        i11 |= i19;
                    } else {
                        q0Var2 = q0Var;
                    }
                    if ((196608 & i3) == 0) {
                        if ((i10 & 32) == 0) {
                            j3P = j3;
                            if (c0691n2.f(j3P)) {
                                i17 = 131072;
                            }
                            i11 |= i17;
                        } else {
                            j3P = j3;
                        }
                        i17 = DataUtil.SIZE_64K;
                        i11 |= i17;
                    } else {
                        j3P = j3;
                    }
                    if ((i10 & 64) != 0) {
                        i11 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (c0691n2.f(null)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i11 |= i16;
                    }
                    if ((599187 & i11) == 599186 || !c0691n2.z()) {
                        c0691n2.P();
                        if ((i3 & 1) != 0 || c0691n2.y()) {
                            if (i18 != 0) {
                                pVar3 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar3 = pVar2;
                            }
                            if (i12 != 0) {
                                function6 = AbstractC0577i0.f10261a;
                            } else {
                                function6 = function5;
                            }
                            if (i14 != 0) {
                                oVar2 = AbstractC0577i0.f10262b;
                            }
                            if ((i10 & 16) != 0) {
                                c0691n2.U(2143182847);
                                c0691n2.U(1816710665);
                                c0691n2.U(-282936756);
                                WeakHashMap weakHashMap = androidx.compose.foundation.layout.s0.x;
                                C0454e c0454e = C0466q.f(c0691n2).f8761g;
                                c0691n2.q(false);
                                c0691n2.q(false);
                                p3 = new androidx.compose.foundation.layout.P(c0454e, 16 | AbstractC0451b.f8685e);
                                c0691n2.q(false);
                                i11 &= -57345;
                            } else {
                                p3 = q0Var2;
                            }
                            if ((i10 & 32) != 0) {
                                i11 &= -458753;
                                j3P = AbstractC0581j.P(c0691n2);
                            }
                            function7 = function6;
                            q0Var3 = p3;
                            oVar3 = oVar2;
                            j9 = j3P;
                            pVar4 = pVar3;
                        } else {
                            c0691n2.N();
                            if ((i10 & 16) != 0) {
                                i11 &= -57345;
                            }
                            if ((i10 & 32) != 0) {
                                i11 &= -458753;
                            }
                            function7 = function5;
                            oVar3 = oVar2;
                            q0Var3 = q0Var2;
                            j9 = j3P;
                            pVar4 = pVar2;
                        }
                        c0691n2.r();
                        int i20 = ((i11 >> 3) & 14) | 3072 | ((i11 << 3) & 112);
                        int i21 = i11 << 6;
                        c0691n = c0691n2;
                        c(pVar4, function4, Q3.a((O3) c0691n2.k(Q3.f9996a), p285y.h0.f38876d), false, function7, oVar3, q0Var3, j9, c0691n, i20 | (57344 & i21) | (458752 & i21) | (3670016 & i21) | (29360128 & i21) | (i21 & 234881024), 0);
                        pVar5 = pVar4;
                        function8 = function7;
                        oVar4 = oVar3;
                        q0Var4 = q0Var3;
                        j10 = j9;
                    } else {
                        c0691n2.N();
                        c0691n = c0691n2;
                        pVar5 = pVar2;
                        function8 = function5;
                        oVar4 = oVar2;
                        q0Var4 = q0Var2;
                        j10 = j3P;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        final K3 k10 = null;
                        c0699r0S.f10839d = new Function2(pVar5, function8, oVar4, q0Var4, j10, k10, i3, i10) { // from class: androidx.compose.material3.AppBarKt$TopAppBar$1
                            final /* synthetic */ int $$changed;
                            final /* synthetic */ int $$default;
                            final /* synthetic */ p051dc.o $actions;
                            final /* synthetic */ J3 $colors;
                            final /* synthetic */ androidx.compose.ui.p $modifier;
                            final /* synthetic */ Function2 $navigationIcon;
                            final /* synthetic */ K3 $scrollBehavior;
                            final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                                this.$$changed = i3;
                                this.$$default = i10;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i22) {
                                AbstractC0625s.d(this.$title, this.$modifier, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, interfaceC0683j2, C0663c.V(this.$$changed | 1), this.$$default);
                            }
                        };
                    }
                }
                i11 |= 3072;
                oVar2 = oVar;
                if ((i3 & 24576) == 0) {
                    if ((i10 & 16) == 0) {
                        q0Var2 = q0Var;
                        if (c0691n2.f(q0Var2)) {
                        }
                        i11 |= i19;
                    } else {
                        q0Var2 = q0Var;
                    }
                    i11 |= i19;
                } else {
                    q0Var2 = q0Var;
                }
                if ((196608 & i3) == 0) {
                    if ((i10 & 32) == 0) {
                        j3P = j3;
                        if (c0691n2.f(j3P)) {
                            i17 = 131072;
                        }
                        i11 |= i17;
                    } else {
                        j3P = j3;
                    }
                    i17 = DataUtil.SIZE_64K;
                    i11 |= i17;
                } else {
                    j3P = j3;
                }
                if ((i10 & 64) != 0) {
                    i11 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (c0691n2.f(null)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i11 |= i16;
                }
                if ((599187 & i11) == 599186) {
                    c0691n2.P();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if (i12 != 0) {
                            function6 = AbstractC0577i0.f10261a;
                        } else {
                            function6 = function5;
                        }
                        if (i14 != 0) {
                            oVar2 = AbstractC0577i0.f10262b;
                        }
                        if ((i10 & 16) != 0) {
                            c0691n2.U(2143182847);
                            c0691n2.U(1816710665);
                            c0691n2.U(-282936756);
                            WeakHashMap weakHashMap2 = androidx.compose.foundation.layout.s0.x;
                            C0454e c0454e2 = C0466q.f(c0691n2).f8761g;
                            c0691n2.q(false);
                            c0691n2.q(false);
                            p3 = new androidx.compose.foundation.layout.P(c0454e2, 16 | AbstractC0451b.f8685e);
                            c0691n2.q(false);
                            i11 &= -57345;
                        } else {
                            p3 = q0Var2;
                        }
                        if ((i10 & 32) != 0) {
                            i11 &= -458753;
                            j3P = AbstractC0581j.P(c0691n2);
                        }
                        function7 = function6;
                        q0Var3 = p3;
                        oVar3 = oVar2;
                        j9 = j3P;
                        pVar4 = pVar3;
                    } else {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if (i12 != 0) {
                            function6 = AbstractC0577i0.f10261a;
                        } else {
                            function6 = function5;
                        }
                        if (i14 != 0) {
                            oVar2 = AbstractC0577i0.f10262b;
                        }
                        if ((i10 & 16) != 0) {
                            c0691n2.U(2143182847);
                            c0691n2.U(1816710665);
                            c0691n2.U(-282936756);
                            WeakHashMap weakHashMap3 = androidx.compose.foundation.layout.s0.x;
                            C0454e c0454e3 = C0466q.f(c0691n2).f8761g;
                            c0691n2.q(false);
                            c0691n2.q(false);
                            p3 = new androidx.compose.foundation.layout.P(c0454e3, 16 | AbstractC0451b.f8685e);
                            c0691n2.q(false);
                            i11 &= -57345;
                        } else {
                            p3 = q0Var2;
                        }
                        if ((i10 & 32) != 0) {
                            i11 &= -458753;
                            j3P = AbstractC0581j.P(c0691n2);
                        }
                        function7 = function6;
                        q0Var3 = p3;
                        oVar3 = oVar2;
                        j9 = j3P;
                        pVar4 = pVar3;
                    }
                    c0691n2.r();
                    int i22 = ((i11 >> 3) & 14) | 3072 | ((i11 << 3) & 112);
                    int i23 = i11 << 6;
                    c0691n = c0691n2;
                    c(pVar4, function4, Q3.a((O3) c0691n2.k(Q3.f9996a), p285y.h0.f38876d), false, function7, oVar3, q0Var3, j9, c0691n, i22 | (57344 & i23) | (458752 & i23) | (3670016 & i23) | (29360128 & i23) | (i23 & 234881024), 0);
                    pVar5 = pVar4;
                    function8 = function7;
                    oVar4 = oVar3;
                    q0Var4 = q0Var3;
                    j10 = j9;
                } else {
                    c0691n2.P();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if (i12 != 0) {
                            function6 = AbstractC0577i0.f10261a;
                        } else {
                            function6 = function5;
                        }
                        if (i14 != 0) {
                            oVar2 = AbstractC0577i0.f10262b;
                        }
                        if ((i10 & 16) != 0) {
                            c0691n2.U(2143182847);
                            c0691n2.U(1816710665);
                            c0691n2.U(-282936756);
                            WeakHashMap weakHashMap4 = androidx.compose.foundation.layout.s0.x;
                            C0454e c0454e4 = C0466q.f(c0691n2).f8761g;
                            c0691n2.q(false);
                            c0691n2.q(false);
                            p3 = new androidx.compose.foundation.layout.P(c0454e4, 16 | AbstractC0451b.f8685e);
                            c0691n2.q(false);
                            i11 &= -57345;
                        } else {
                            p3 = q0Var2;
                        }
                        if ((i10 & 32) != 0) {
                            i11 &= -458753;
                            j3P = AbstractC0581j.P(c0691n2);
                        }
                        function7 = function6;
                        q0Var3 = p3;
                        oVar3 = oVar2;
                        j9 = j3P;
                        pVar4 = pVar3;
                    } else {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if (i12 != 0) {
                            function6 = AbstractC0577i0.f10261a;
                        } else {
                            function6 = function5;
                        }
                        if (i14 != 0) {
                            oVar2 = AbstractC0577i0.f10262b;
                        }
                        if ((i10 & 16) != 0) {
                            c0691n2.U(2143182847);
                            c0691n2.U(1816710665);
                            c0691n2.U(-282936756);
                            WeakHashMap weakHashMap5 = androidx.compose.foundation.layout.s0.x;
                            C0454e c0454e5 = C0466q.f(c0691n2).f8761g;
                            c0691n2.q(false);
                            c0691n2.q(false);
                            p3 = new androidx.compose.foundation.layout.P(c0454e5, 16 | AbstractC0451b.f8685e);
                            c0691n2.q(false);
                            i11 &= -57345;
                        } else {
                            p3 = q0Var2;
                        }
                        if ((i10 & 32) != 0) {
                            i11 &= -458753;
                            j3P = AbstractC0581j.P(c0691n2);
                        }
                        function7 = function6;
                        q0Var3 = p3;
                        oVar3 = oVar2;
                        j9 = j3P;
                        pVar4 = pVar3;
                    }
                    c0691n2.r();
                    int i24 = ((i11 >> 3) & 14) | 3072 | ((i11 << 3) & 112);
                    int i25 = i11 << 6;
                    c0691n = c0691n2;
                    c(pVar4, function4, Q3.a((O3) c0691n2.k(Q3.f9996a), p285y.h0.f38876d), false, function7, oVar3, q0Var3, j9, c0691n, i24 | (57344 & i25) | (458752 & i25) | (3670016 & i25) | (29360128 & i25) | (i25 & 234881024), 0);
                    pVar5 = pVar4;
                    function8 = function7;
                    oVar4 = oVar3;
                    q0Var4 = q0Var3;
                    j10 = j9;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    final K3 k11 = null;
                    c0699r0S.f10839d = new Function2(pVar5, function8, oVar4, q0Var4, j10, k11, i3, i10) { // from class: androidx.compose.material3.AppBarKt$TopAppBar$1
                        final /* synthetic */ int $$changed;
                        final /* synthetic */ int $$default;
                        final /* synthetic */ p051dc.o $actions;
                        final /* synthetic */ J3 $colors;
                        final /* synthetic */ androidx.compose.ui.p $modifier;
                        final /* synthetic */ Function2 $navigationIcon;
                        final /* synthetic */ K3 $scrollBehavior;
                        final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$$changed = i3;
                            this.$$default = i10;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            AbstractC0625s.d(this.$title, this.$modifier, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, interfaceC0683j2, C0663c.V(this.$$changed | 1), this.$$default);
                        }
                    };
                }
            }
            i11 |= 384;
            function5 = function3;
            i14 = i10 & 8;
            if (i14 != 0) {
                if ((i3 & 3072) == 0) {
                    oVar2 = oVar;
                    if (c0691n2.h(oVar2)) {
                        i15 = 2048;
                    } else {
                        i15 = 1024;
                    }
                    i11 |= i15;
                }
                if ((i3 & 24576) == 0) {
                    if ((i10 & 16) == 0) {
                        q0Var2 = q0Var;
                        if (c0691n2.f(q0Var2)) {
                        }
                        i11 |= i19;
                    } else {
                        q0Var2 = q0Var;
                    }
                    i11 |= i19;
                } else {
                    q0Var2 = q0Var;
                }
                if ((196608 & i3) == 0) {
                    if ((i10 & 32) == 0) {
                        j3P = j3;
                        if (c0691n2.f(j3P)) {
                            i17 = 131072;
                        }
                        i11 |= i17;
                    } else {
                        j3P = j3;
                    }
                    i17 = DataUtil.SIZE_64K;
                    i11 |= i17;
                } else {
                    j3P = j3;
                }
                if ((i10 & 64) != 0) {
                    i11 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (c0691n2.f(null)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i11 |= i16;
                }
                if ((599187 & i11) == 599186) {
                    c0691n2.P();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if (i12 != 0) {
                            function6 = AbstractC0577i0.f10261a;
                        } else {
                            function6 = function5;
                        }
                        if (i14 != 0) {
                            oVar2 = AbstractC0577i0.f10262b;
                        }
                        if ((i10 & 16) != 0) {
                            c0691n2.U(2143182847);
                            c0691n2.U(1816710665);
                            c0691n2.U(-282936756);
                            WeakHashMap weakHashMap6 = androidx.compose.foundation.layout.s0.x;
                            C0454e c0454e6 = C0466q.f(c0691n2).f8761g;
                            c0691n2.q(false);
                            c0691n2.q(false);
                            p3 = new androidx.compose.foundation.layout.P(c0454e6, 16 | AbstractC0451b.f8685e);
                            c0691n2.q(false);
                            i11 &= -57345;
                        } else {
                            p3 = q0Var2;
                        }
                        if ((i10 & 32) != 0) {
                            i11 &= -458753;
                            j3P = AbstractC0581j.P(c0691n2);
                        }
                        function7 = function6;
                        q0Var3 = p3;
                        oVar3 = oVar2;
                        j9 = j3P;
                        pVar4 = pVar3;
                    } else {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if (i12 != 0) {
                            function6 = AbstractC0577i0.f10261a;
                        } else {
                            function6 = function5;
                        }
                        if (i14 != 0) {
                            oVar2 = AbstractC0577i0.f10262b;
                        }
                        if ((i10 & 16) != 0) {
                            c0691n2.U(2143182847);
                            c0691n2.U(1816710665);
                            c0691n2.U(-282936756);
                            WeakHashMap weakHashMap7 = androidx.compose.foundation.layout.s0.x;
                            C0454e c0454e7 = C0466q.f(c0691n2).f8761g;
                            c0691n2.q(false);
                            c0691n2.q(false);
                            p3 = new androidx.compose.foundation.layout.P(c0454e7, 16 | AbstractC0451b.f8685e);
                            c0691n2.q(false);
                            i11 &= -57345;
                        } else {
                            p3 = q0Var2;
                        }
                        if ((i10 & 32) != 0) {
                            i11 &= -458753;
                            j3P = AbstractC0581j.P(c0691n2);
                        }
                        function7 = function6;
                        q0Var3 = p3;
                        oVar3 = oVar2;
                        j9 = j3P;
                        pVar4 = pVar3;
                    }
                    c0691n2.r();
                    int i26 = ((i11 >> 3) & 14) | 3072 | ((i11 << 3) & 112);
                    int i27 = i11 << 6;
                    c0691n = c0691n2;
                    c(pVar4, function4, Q3.a((O3) c0691n2.k(Q3.f9996a), p285y.h0.f38876d), false, function7, oVar3, q0Var3, j9, c0691n, i26 | (57344 & i27) | (458752 & i27) | (3670016 & i27) | (29360128 & i27) | (i27 & 234881024), 0);
                    pVar5 = pVar4;
                    function8 = function7;
                    oVar4 = oVar3;
                    q0Var4 = q0Var3;
                    j10 = j9;
                } else {
                    c0691n2.P();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if (i12 != 0) {
                            function6 = AbstractC0577i0.f10261a;
                        } else {
                            function6 = function5;
                        }
                        if (i14 != 0) {
                            oVar2 = AbstractC0577i0.f10262b;
                        }
                        if ((i10 & 16) != 0) {
                            c0691n2.U(2143182847);
                            c0691n2.U(1816710665);
                            c0691n2.U(-282936756);
                            WeakHashMap weakHashMap8 = androidx.compose.foundation.layout.s0.x;
                            C0454e c0454e8 = C0466q.f(c0691n2).f8761g;
                            c0691n2.q(false);
                            c0691n2.q(false);
                            p3 = new androidx.compose.foundation.layout.P(c0454e8, 16 | AbstractC0451b.f8685e);
                            c0691n2.q(false);
                            i11 &= -57345;
                        } else {
                            p3 = q0Var2;
                        }
                        if ((i10 & 32) != 0) {
                            i11 &= -458753;
                            j3P = AbstractC0581j.P(c0691n2);
                        }
                        function7 = function6;
                        q0Var3 = p3;
                        oVar3 = oVar2;
                        j9 = j3P;
                        pVar4 = pVar3;
                    } else {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if (i12 != 0) {
                            function6 = AbstractC0577i0.f10261a;
                        } else {
                            function6 = function5;
                        }
                        if (i14 != 0) {
                            oVar2 = AbstractC0577i0.f10262b;
                        }
                        if ((i10 & 16) != 0) {
                            c0691n2.U(2143182847);
                            c0691n2.U(1816710665);
                            c0691n2.U(-282936756);
                            WeakHashMap weakHashMap9 = androidx.compose.foundation.layout.s0.x;
                            C0454e c0454e9 = C0466q.f(c0691n2).f8761g;
                            c0691n2.q(false);
                            c0691n2.q(false);
                            p3 = new androidx.compose.foundation.layout.P(c0454e9, 16 | AbstractC0451b.f8685e);
                            c0691n2.q(false);
                            i11 &= -57345;
                        } else {
                            p3 = q0Var2;
                        }
                        if ((i10 & 32) != 0) {
                            i11 &= -458753;
                            j3P = AbstractC0581j.P(c0691n2);
                        }
                        function7 = function6;
                        q0Var3 = p3;
                        oVar3 = oVar2;
                        j9 = j3P;
                        pVar4 = pVar3;
                    }
                    c0691n2.r();
                    int i28 = ((i11 >> 3) & 14) | 3072 | ((i11 << 3) & 112);
                    int i29 = i11 << 6;
                    c0691n = c0691n2;
                    c(pVar4, function4, Q3.a((O3) c0691n2.k(Q3.f9996a), p285y.h0.f38876d), false, function7, oVar3, q0Var3, j9, c0691n, i28 | (57344 & i29) | (458752 & i29) | (3670016 & i29) | (29360128 & i29) | (i29 & 234881024), 0);
                    pVar5 = pVar4;
                    function8 = function7;
                    oVar4 = oVar3;
                    q0Var4 = q0Var3;
                    j10 = j9;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    final K3 k12 = null;
                    c0699r0S.f10839d = new Function2(pVar5, function8, oVar4, q0Var4, j10, k12, i3, i10) { // from class: androidx.compose.material3.AppBarKt$TopAppBar$1
                        final /* synthetic */ int $$changed;
                        final /* synthetic */ int $$default;
                        final /* synthetic */ p051dc.o $actions;
                        final /* synthetic */ J3 $colors;
                        final /* synthetic */ androidx.compose.ui.p $modifier;
                        final /* synthetic */ Function2 $navigationIcon;
                        final /* synthetic */ K3 $scrollBehavior;
                        final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$$changed = i3;
                            this.$$default = i10;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i210) {
                            AbstractC0625s.d(this.$title, this.$modifier, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, interfaceC0683j2, C0663c.V(this.$$changed | 1), this.$$default);
                        }
                    };
                }
            }
            i11 |= 3072;
            oVar2 = oVar;
            if ((i3 & 24576) == 0) {
                if ((i10 & 16) == 0) {
                    q0Var2 = q0Var;
                    if (c0691n2.f(q0Var2)) {
                    }
                    i11 |= i19;
                } else {
                    q0Var2 = q0Var;
                }
                i11 |= i19;
            } else {
                q0Var2 = q0Var;
            }
            if ((196608 & i3) == 0) {
                if ((i10 & 32) == 0) {
                    j3P = j3;
                    if (c0691n2.f(j3P)) {
                        i17 = 131072;
                    }
                    i11 |= i17;
                } else {
                    j3P = j3;
                }
                i17 = DataUtil.SIZE_64K;
                i11 |= i17;
            } else {
                j3P = j3;
            }
            if ((i10 & 64) != 0) {
                i11 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (c0691n2.f(null)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i11 |= i16;
            }
            if ((599187 & i11) == 599186) {
                c0691n2.P();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        function6 = AbstractC0577i0.f10261a;
                    } else {
                        function6 = function5;
                    }
                    if (i14 != 0) {
                        oVar2 = AbstractC0577i0.f10262b;
                    }
                    if ((i10 & 16) != 0) {
                        c0691n2.U(2143182847);
                        c0691n2.U(1816710665);
                        c0691n2.U(-282936756);
                        WeakHashMap weakHashMap10 = androidx.compose.foundation.layout.s0.x;
                        C0454e c0454e10 = C0466q.f(c0691n2).f8761g;
                        c0691n2.q(false);
                        c0691n2.q(false);
                        p3 = new androidx.compose.foundation.layout.P(c0454e10, 16 | AbstractC0451b.f8685e);
                        c0691n2.q(false);
                        i11 &= -57345;
                    } else {
                        p3 = q0Var2;
                    }
                    if ((i10 & 32) != 0) {
                        i11 &= -458753;
                        j3P = AbstractC0581j.P(c0691n2);
                    }
                    function7 = function6;
                    q0Var3 = p3;
                    oVar3 = oVar2;
                    j9 = j3P;
                    pVar4 = pVar3;
                } else {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        function6 = AbstractC0577i0.f10261a;
                    } else {
                        function6 = function5;
                    }
                    if (i14 != 0) {
                        oVar2 = AbstractC0577i0.f10262b;
                    }
                    if ((i10 & 16) != 0) {
                        c0691n2.U(2143182847);
                        c0691n2.U(1816710665);
                        c0691n2.U(-282936756);
                        WeakHashMap weakHashMap11 = androidx.compose.foundation.layout.s0.x;
                        C0454e c0454e11 = C0466q.f(c0691n2).f8761g;
                        c0691n2.q(false);
                        c0691n2.q(false);
                        p3 = new androidx.compose.foundation.layout.P(c0454e11, 16 | AbstractC0451b.f8685e);
                        c0691n2.q(false);
                        i11 &= -57345;
                    } else {
                        p3 = q0Var2;
                    }
                    if ((i10 & 32) != 0) {
                        i11 &= -458753;
                        j3P = AbstractC0581j.P(c0691n2);
                    }
                    function7 = function6;
                    q0Var3 = p3;
                    oVar3 = oVar2;
                    j9 = j3P;
                    pVar4 = pVar3;
                }
                c0691n2.r();
                int i210 = ((i11 >> 3) & 14) | 3072 | ((i11 << 3) & 112);
                int i211 = i11 << 6;
                c0691n = c0691n2;
                c(pVar4, function4, Q3.a((O3) c0691n2.k(Q3.f9996a), p285y.h0.f38876d), false, function7, oVar3, q0Var3, j9, c0691n, i210 | (57344 & i211) | (458752 & i211) | (3670016 & i211) | (29360128 & i211) | (i211 & 234881024), 0);
                pVar5 = pVar4;
                function8 = function7;
                oVar4 = oVar3;
                q0Var4 = q0Var3;
                j10 = j9;
            } else {
                c0691n2.P();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        function6 = AbstractC0577i0.f10261a;
                    } else {
                        function6 = function5;
                    }
                    if (i14 != 0) {
                        oVar2 = AbstractC0577i0.f10262b;
                    }
                    if ((i10 & 16) != 0) {
                        c0691n2.U(2143182847);
                        c0691n2.U(1816710665);
                        c0691n2.U(-282936756);
                        WeakHashMap weakHashMap12 = androidx.compose.foundation.layout.s0.x;
                        C0454e c0454e12 = C0466q.f(c0691n2).f8761g;
                        c0691n2.q(false);
                        c0691n2.q(false);
                        p3 = new androidx.compose.foundation.layout.P(c0454e12, 16 | AbstractC0451b.f8685e);
                        c0691n2.q(false);
                        i11 &= -57345;
                    } else {
                        p3 = q0Var2;
                    }
                    if ((i10 & 32) != 0) {
                        i11 &= -458753;
                        j3P = AbstractC0581j.P(c0691n2);
                    }
                    function7 = function6;
                    q0Var3 = p3;
                    oVar3 = oVar2;
                    j9 = j3P;
                    pVar4 = pVar3;
                } else {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        function6 = AbstractC0577i0.f10261a;
                    } else {
                        function6 = function5;
                    }
                    if (i14 != 0) {
                        oVar2 = AbstractC0577i0.f10262b;
                    }
                    if ((i10 & 16) != 0) {
                        c0691n2.U(2143182847);
                        c0691n2.U(1816710665);
                        c0691n2.U(-282936756);
                        WeakHashMap weakHashMap13 = androidx.compose.foundation.layout.s0.x;
                        C0454e c0454e13 = C0466q.f(c0691n2).f8761g;
                        c0691n2.q(false);
                        c0691n2.q(false);
                        p3 = new androidx.compose.foundation.layout.P(c0454e13, 16 | AbstractC0451b.f8685e);
                        c0691n2.q(false);
                        i11 &= -57345;
                    } else {
                        p3 = q0Var2;
                    }
                    if ((i10 & 32) != 0) {
                        i11 &= -458753;
                        j3P = AbstractC0581j.P(c0691n2);
                    }
                    function7 = function6;
                    q0Var3 = p3;
                    oVar3 = oVar2;
                    j9 = j3P;
                    pVar4 = pVar3;
                }
                c0691n2.r();
                int i212 = ((i11 >> 3) & 14) | 3072 | ((i11 << 3) & 112);
                int i213 = i11 << 6;
                c0691n = c0691n2;
                c(pVar4, function4, Q3.a((O3) c0691n2.k(Q3.f9996a), p285y.h0.f38876d), false, function7, oVar3, q0Var3, j9, c0691n, i212 | (57344 & i213) | (458752 & i213) | (3670016 & i213) | (29360128 & i213) | (i213 & 234881024), 0);
                pVar5 = pVar4;
                function8 = function7;
                oVar4 = oVar3;
                q0Var4 = q0Var3;
                j10 = j9;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                final K3 k13 = null;
                c0699r0S.f10839d = new Function2(pVar5, function8, oVar4, q0Var4, j10, k13, i3, i10) { // from class: androidx.compose.material3.AppBarKt$TopAppBar$1
                    final /* synthetic */ int $$changed;
                    final /* synthetic */ int $$default;
                    final /* synthetic */ p051dc.o $actions;
                    final /* synthetic */ J3 $colors;
                    final /* synthetic */ androidx.compose.ui.p $modifier;
                    final /* synthetic */ Function2 $navigationIcon;
                    final /* synthetic */ K3 $scrollBehavior;
                    final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$$changed = i3;
                        this.$$default = i10;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i214) {
                        AbstractC0625s.d(this.$title, this.$modifier, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, interfaceC0683j2, C0663c.V(this.$$changed | 1), this.$$default);
                    }
                };
            }
        }
        i11 |= 48;
        pVar2 = pVar;
        i12 = i10 & 4;
        if (i12 != 0) {
            if ((i3 & 384) == 0) {
                function5 = function3;
                if (c0691n2.h(function5)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i11 |= i13;
            }
            i14 = i10 & 8;
            if (i14 != 0) {
                if ((i3 & 3072) == 0) {
                    oVar2 = oVar;
                    if (c0691n2.h(oVar2)) {
                        i15 = 2048;
                    } else {
                        i15 = 1024;
                    }
                    i11 |= i15;
                }
                if ((i3 & 24576) == 0) {
                    if ((i10 & 16) == 0) {
                        q0Var2 = q0Var;
                        if (c0691n2.f(q0Var2)) {
                        }
                        i11 |= i19;
                    } else {
                        q0Var2 = q0Var;
                    }
                    i11 |= i19;
                } else {
                    q0Var2 = q0Var;
                }
                if ((196608 & i3) == 0) {
                    if ((i10 & 32) == 0) {
                        j3P = j3;
                        if (c0691n2.f(j3P)) {
                            i17 = 131072;
                        }
                        i11 |= i17;
                    } else {
                        j3P = j3;
                    }
                    i17 = DataUtil.SIZE_64K;
                    i11 |= i17;
                } else {
                    j3P = j3;
                }
                if ((i10 & 64) != 0) {
                    i11 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (c0691n2.f(null)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i11 |= i16;
                }
                if ((599187 & i11) == 599186) {
                    c0691n2.P();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if (i12 != 0) {
                            function6 = AbstractC0577i0.f10261a;
                        } else {
                            function6 = function5;
                        }
                        if (i14 != 0) {
                            oVar2 = AbstractC0577i0.f10262b;
                        }
                        if ((i10 & 16) != 0) {
                            c0691n2.U(2143182847);
                            c0691n2.U(1816710665);
                            c0691n2.U(-282936756);
                            WeakHashMap weakHashMap14 = androidx.compose.foundation.layout.s0.x;
                            C0454e c0454e14 = C0466q.f(c0691n2).f8761g;
                            c0691n2.q(false);
                            c0691n2.q(false);
                            p3 = new androidx.compose.foundation.layout.P(c0454e14, 16 | AbstractC0451b.f8685e);
                            c0691n2.q(false);
                            i11 &= -57345;
                        } else {
                            p3 = q0Var2;
                        }
                        if ((i10 & 32) != 0) {
                            i11 &= -458753;
                            j3P = AbstractC0581j.P(c0691n2);
                        }
                        function7 = function6;
                        q0Var3 = p3;
                        oVar3 = oVar2;
                        j9 = j3P;
                        pVar4 = pVar3;
                    } else {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if (i12 != 0) {
                            function6 = AbstractC0577i0.f10261a;
                        } else {
                            function6 = function5;
                        }
                        if (i14 != 0) {
                            oVar2 = AbstractC0577i0.f10262b;
                        }
                        if ((i10 & 16) != 0) {
                            c0691n2.U(2143182847);
                            c0691n2.U(1816710665);
                            c0691n2.U(-282936756);
                            WeakHashMap weakHashMap15 = androidx.compose.foundation.layout.s0.x;
                            C0454e c0454e15 = C0466q.f(c0691n2).f8761g;
                            c0691n2.q(false);
                            c0691n2.q(false);
                            p3 = new androidx.compose.foundation.layout.P(c0454e15, 16 | AbstractC0451b.f8685e);
                            c0691n2.q(false);
                            i11 &= -57345;
                        } else {
                            p3 = q0Var2;
                        }
                        if ((i10 & 32) != 0) {
                            i11 &= -458753;
                            j3P = AbstractC0581j.P(c0691n2);
                        }
                        function7 = function6;
                        q0Var3 = p3;
                        oVar3 = oVar2;
                        j9 = j3P;
                        pVar4 = pVar3;
                    }
                    c0691n2.r();
                    int i214 = ((i11 >> 3) & 14) | 3072 | ((i11 << 3) & 112);
                    int i215 = i11 << 6;
                    c0691n = c0691n2;
                    c(pVar4, function4, Q3.a((O3) c0691n2.k(Q3.f9996a), p285y.h0.f38876d), false, function7, oVar3, q0Var3, j9, c0691n, i214 | (57344 & i215) | (458752 & i215) | (3670016 & i215) | (29360128 & i215) | (i215 & 234881024), 0);
                    pVar5 = pVar4;
                    function8 = function7;
                    oVar4 = oVar3;
                    q0Var4 = q0Var3;
                    j10 = j9;
                } else {
                    c0691n2.P();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if (i12 != 0) {
                            function6 = AbstractC0577i0.f10261a;
                        } else {
                            function6 = function5;
                        }
                        if (i14 != 0) {
                            oVar2 = AbstractC0577i0.f10262b;
                        }
                        if ((i10 & 16) != 0) {
                            c0691n2.U(2143182847);
                            c0691n2.U(1816710665);
                            c0691n2.U(-282936756);
                            WeakHashMap weakHashMap16 = androidx.compose.foundation.layout.s0.x;
                            C0454e c0454e16 = C0466q.f(c0691n2).f8761g;
                            c0691n2.q(false);
                            c0691n2.q(false);
                            p3 = new androidx.compose.foundation.layout.P(c0454e16, 16 | AbstractC0451b.f8685e);
                            c0691n2.q(false);
                            i11 &= -57345;
                        } else {
                            p3 = q0Var2;
                        }
                        if ((i10 & 32) != 0) {
                            i11 &= -458753;
                            j3P = AbstractC0581j.P(c0691n2);
                        }
                        function7 = function6;
                        q0Var3 = p3;
                        oVar3 = oVar2;
                        j9 = j3P;
                        pVar4 = pVar3;
                    } else {
                        if (i18 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if (i12 != 0) {
                            function6 = AbstractC0577i0.f10261a;
                        } else {
                            function6 = function5;
                        }
                        if (i14 != 0) {
                            oVar2 = AbstractC0577i0.f10262b;
                        }
                        if ((i10 & 16) != 0) {
                            c0691n2.U(2143182847);
                            c0691n2.U(1816710665);
                            c0691n2.U(-282936756);
                            WeakHashMap weakHashMap17 = androidx.compose.foundation.layout.s0.x;
                            C0454e c0454e17 = C0466q.f(c0691n2).f8761g;
                            c0691n2.q(false);
                            c0691n2.q(false);
                            p3 = new androidx.compose.foundation.layout.P(c0454e17, 16 | AbstractC0451b.f8685e);
                            c0691n2.q(false);
                            i11 &= -57345;
                        } else {
                            p3 = q0Var2;
                        }
                        if ((i10 & 32) != 0) {
                            i11 &= -458753;
                            j3P = AbstractC0581j.P(c0691n2);
                        }
                        function7 = function6;
                        q0Var3 = p3;
                        oVar3 = oVar2;
                        j9 = j3P;
                        pVar4 = pVar3;
                    }
                    c0691n2.r();
                    int i216 = ((i11 >> 3) & 14) | 3072 | ((i11 << 3) & 112);
                    int i217 = i11 << 6;
                    c0691n = c0691n2;
                    c(pVar4, function4, Q3.a((O3) c0691n2.k(Q3.f9996a), p285y.h0.f38876d), false, function7, oVar3, q0Var3, j9, c0691n, i216 | (57344 & i217) | (458752 & i217) | (3670016 & i217) | (29360128 & i217) | (i217 & 234881024), 0);
                    pVar5 = pVar4;
                    function8 = function7;
                    oVar4 = oVar3;
                    q0Var4 = q0Var3;
                    j10 = j9;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    final K3 k14 = null;
                    c0699r0S.f10839d = new Function2(pVar5, function8, oVar4, q0Var4, j10, k14, i3, i10) { // from class: androidx.compose.material3.AppBarKt$TopAppBar$1
                        final /* synthetic */ int $$changed;
                        final /* synthetic */ int $$default;
                        final /* synthetic */ p051dc.o $actions;
                        final /* synthetic */ J3 $colors;
                        final /* synthetic */ androidx.compose.ui.p $modifier;
                        final /* synthetic */ Function2 $navigationIcon;
                        final /* synthetic */ K3 $scrollBehavior;
                        final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$$changed = i3;
                            this.$$default = i10;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i218) {
                            AbstractC0625s.d(this.$title, this.$modifier, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, interfaceC0683j2, C0663c.V(this.$$changed | 1), this.$$default);
                        }
                    };
                }
            }
            i11 |= 3072;
            oVar2 = oVar;
            if ((i3 & 24576) == 0) {
                if ((i10 & 16) == 0) {
                    q0Var2 = q0Var;
                    if (c0691n2.f(q0Var2)) {
                    }
                    i11 |= i19;
                } else {
                    q0Var2 = q0Var;
                }
                i11 |= i19;
            } else {
                q0Var2 = q0Var;
            }
            if ((196608 & i3) == 0) {
                if ((i10 & 32) == 0) {
                    j3P = j3;
                    if (c0691n2.f(j3P)) {
                        i17 = 131072;
                    }
                    i11 |= i17;
                } else {
                    j3P = j3;
                }
                i17 = DataUtil.SIZE_64K;
                i11 |= i17;
            } else {
                j3P = j3;
            }
            if ((i10 & 64) != 0) {
                i11 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (c0691n2.f(null)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i11 |= i16;
            }
            if ((599187 & i11) == 599186) {
                c0691n2.P();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        function6 = AbstractC0577i0.f10261a;
                    } else {
                        function6 = function5;
                    }
                    if (i14 != 0) {
                        oVar2 = AbstractC0577i0.f10262b;
                    }
                    if ((i10 & 16) != 0) {
                        c0691n2.U(2143182847);
                        c0691n2.U(1816710665);
                        c0691n2.U(-282936756);
                        WeakHashMap weakHashMap18 = androidx.compose.foundation.layout.s0.x;
                        C0454e c0454e18 = C0466q.f(c0691n2).f8761g;
                        c0691n2.q(false);
                        c0691n2.q(false);
                        p3 = new androidx.compose.foundation.layout.P(c0454e18, 16 | AbstractC0451b.f8685e);
                        c0691n2.q(false);
                        i11 &= -57345;
                    } else {
                        p3 = q0Var2;
                    }
                    if ((i10 & 32) != 0) {
                        i11 &= -458753;
                        j3P = AbstractC0581j.P(c0691n2);
                    }
                    function7 = function6;
                    q0Var3 = p3;
                    oVar3 = oVar2;
                    j9 = j3P;
                    pVar4 = pVar3;
                } else {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        function6 = AbstractC0577i0.f10261a;
                    } else {
                        function6 = function5;
                    }
                    if (i14 != 0) {
                        oVar2 = AbstractC0577i0.f10262b;
                    }
                    if ((i10 & 16) != 0) {
                        c0691n2.U(2143182847);
                        c0691n2.U(1816710665);
                        c0691n2.U(-282936756);
                        WeakHashMap weakHashMap19 = androidx.compose.foundation.layout.s0.x;
                        C0454e c0454e19 = C0466q.f(c0691n2).f8761g;
                        c0691n2.q(false);
                        c0691n2.q(false);
                        p3 = new androidx.compose.foundation.layout.P(c0454e19, 16 | AbstractC0451b.f8685e);
                        c0691n2.q(false);
                        i11 &= -57345;
                    } else {
                        p3 = q0Var2;
                    }
                    if ((i10 & 32) != 0) {
                        i11 &= -458753;
                        j3P = AbstractC0581j.P(c0691n2);
                    }
                    function7 = function6;
                    q0Var3 = p3;
                    oVar3 = oVar2;
                    j9 = j3P;
                    pVar4 = pVar3;
                }
                c0691n2.r();
                int i218 = ((i11 >> 3) & 14) | 3072 | ((i11 << 3) & 112);
                int i219 = i11 << 6;
                c0691n = c0691n2;
                c(pVar4, function4, Q3.a((O3) c0691n2.k(Q3.f9996a), p285y.h0.f38876d), false, function7, oVar3, q0Var3, j9, c0691n, i218 | (57344 & i219) | (458752 & i219) | (3670016 & i219) | (29360128 & i219) | (i219 & 234881024), 0);
                pVar5 = pVar4;
                function8 = function7;
                oVar4 = oVar3;
                q0Var4 = q0Var3;
                j10 = j9;
            } else {
                c0691n2.P();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        function6 = AbstractC0577i0.f10261a;
                    } else {
                        function6 = function5;
                    }
                    if (i14 != 0) {
                        oVar2 = AbstractC0577i0.f10262b;
                    }
                    if ((i10 & 16) != 0) {
                        c0691n2.U(2143182847);
                        c0691n2.U(1816710665);
                        c0691n2.U(-282936756);
                        WeakHashMap weakHashMap110 = androidx.compose.foundation.layout.s0.x;
                        C0454e c0454e110 = C0466q.f(c0691n2).f8761g;
                        c0691n2.q(false);
                        c0691n2.q(false);
                        p3 = new androidx.compose.foundation.layout.P(c0454e110, 16 | AbstractC0451b.f8685e);
                        c0691n2.q(false);
                        i11 &= -57345;
                    } else {
                        p3 = q0Var2;
                    }
                    if ((i10 & 32) != 0) {
                        i11 &= -458753;
                        j3P = AbstractC0581j.P(c0691n2);
                    }
                    function7 = function6;
                    q0Var3 = p3;
                    oVar3 = oVar2;
                    j9 = j3P;
                    pVar4 = pVar3;
                } else {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        function6 = AbstractC0577i0.f10261a;
                    } else {
                        function6 = function5;
                    }
                    if (i14 != 0) {
                        oVar2 = AbstractC0577i0.f10262b;
                    }
                    if ((i10 & 16) != 0) {
                        c0691n2.U(2143182847);
                        c0691n2.U(1816710665);
                        c0691n2.U(-282936756);
                        WeakHashMap weakHashMap111 = androidx.compose.foundation.layout.s0.x;
                        C0454e c0454e111 = C0466q.f(c0691n2).f8761g;
                        c0691n2.q(false);
                        c0691n2.q(false);
                        p3 = new androidx.compose.foundation.layout.P(c0454e111, 16 | AbstractC0451b.f8685e);
                        c0691n2.q(false);
                        i11 &= -57345;
                    } else {
                        p3 = q0Var2;
                    }
                    if ((i10 & 32) != 0) {
                        i11 &= -458753;
                        j3P = AbstractC0581j.P(c0691n2);
                    }
                    function7 = function6;
                    q0Var3 = p3;
                    oVar3 = oVar2;
                    j9 = j3P;
                    pVar4 = pVar3;
                }
                c0691n2.r();
                int i2110 = ((i11 >> 3) & 14) | 3072 | ((i11 << 3) & 112);
                int i2111 = i11 << 6;
                c0691n = c0691n2;
                c(pVar4, function4, Q3.a((O3) c0691n2.k(Q3.f9996a), p285y.h0.f38876d), false, function7, oVar3, q0Var3, j9, c0691n, i2110 | (57344 & i2111) | (458752 & i2111) | (3670016 & i2111) | (29360128 & i2111) | (i2111 & 234881024), 0);
                pVar5 = pVar4;
                function8 = function7;
                oVar4 = oVar3;
                q0Var4 = q0Var3;
                j10 = j9;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                final K3 k15 = null;
                c0699r0S.f10839d = new Function2(pVar5, function8, oVar4, q0Var4, j10, k15, i3, i10) { // from class: androidx.compose.material3.AppBarKt$TopAppBar$1
                    final /* synthetic */ int $$changed;
                    final /* synthetic */ int $$default;
                    final /* synthetic */ p051dc.o $actions;
                    final /* synthetic */ J3 $colors;
                    final /* synthetic */ androidx.compose.ui.p $modifier;
                    final /* synthetic */ Function2 $navigationIcon;
                    final /* synthetic */ K3 $scrollBehavior;
                    final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$$changed = i3;
                        this.$$default = i10;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i2112) {
                        AbstractC0625s.d(this.$title, this.$modifier, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, interfaceC0683j2, C0663c.V(this.$$changed | 1), this.$$default);
                    }
                };
            }
        }
        i11 |= 384;
        function5 = function3;
        i14 = i10 & 8;
        if (i14 != 0) {
            if ((i3 & 3072) == 0) {
                oVar2 = oVar;
                if (c0691n2.h(oVar2)) {
                    i15 = 2048;
                } else {
                    i15 = 1024;
                }
                i11 |= i15;
            }
            if ((i3 & 24576) == 0) {
                if ((i10 & 16) == 0) {
                    q0Var2 = q0Var;
                    if (c0691n2.f(q0Var2)) {
                    }
                    i11 |= i19;
                } else {
                    q0Var2 = q0Var;
                }
                i11 |= i19;
            } else {
                q0Var2 = q0Var;
            }
            if ((196608 & i3) == 0) {
                if ((i10 & 32) == 0) {
                    j3P = j3;
                    if (c0691n2.f(j3P)) {
                        i17 = 131072;
                    }
                    i11 |= i17;
                } else {
                    j3P = j3;
                }
                i17 = DataUtil.SIZE_64K;
                i11 |= i17;
            } else {
                j3P = j3;
            }
            if ((i10 & 64) != 0) {
                i11 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (c0691n2.f(null)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i11 |= i16;
            }
            if ((599187 & i11) == 599186) {
                c0691n2.P();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        function6 = AbstractC0577i0.f10261a;
                    } else {
                        function6 = function5;
                    }
                    if (i14 != 0) {
                        oVar2 = AbstractC0577i0.f10262b;
                    }
                    if ((i10 & 16) != 0) {
                        c0691n2.U(2143182847);
                        c0691n2.U(1816710665);
                        c0691n2.U(-282936756);
                        WeakHashMap weakHashMap112 = androidx.compose.foundation.layout.s0.x;
                        C0454e c0454e112 = C0466q.f(c0691n2).f8761g;
                        c0691n2.q(false);
                        c0691n2.q(false);
                        p3 = new androidx.compose.foundation.layout.P(c0454e112, 16 | AbstractC0451b.f8685e);
                        c0691n2.q(false);
                        i11 &= -57345;
                    } else {
                        p3 = q0Var2;
                    }
                    if ((i10 & 32) != 0) {
                        i11 &= -458753;
                        j3P = AbstractC0581j.P(c0691n2);
                    }
                    function7 = function6;
                    q0Var3 = p3;
                    oVar3 = oVar2;
                    j9 = j3P;
                    pVar4 = pVar3;
                } else {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        function6 = AbstractC0577i0.f10261a;
                    } else {
                        function6 = function5;
                    }
                    if (i14 != 0) {
                        oVar2 = AbstractC0577i0.f10262b;
                    }
                    if ((i10 & 16) != 0) {
                        c0691n2.U(2143182847);
                        c0691n2.U(1816710665);
                        c0691n2.U(-282936756);
                        WeakHashMap weakHashMap113 = androidx.compose.foundation.layout.s0.x;
                        C0454e c0454e113 = C0466q.f(c0691n2).f8761g;
                        c0691n2.q(false);
                        c0691n2.q(false);
                        p3 = new androidx.compose.foundation.layout.P(c0454e113, 16 | AbstractC0451b.f8685e);
                        c0691n2.q(false);
                        i11 &= -57345;
                    } else {
                        p3 = q0Var2;
                    }
                    if ((i10 & 32) != 0) {
                        i11 &= -458753;
                        j3P = AbstractC0581j.P(c0691n2);
                    }
                    function7 = function6;
                    q0Var3 = p3;
                    oVar3 = oVar2;
                    j9 = j3P;
                    pVar4 = pVar3;
                }
                c0691n2.r();
                int i2112 = ((i11 >> 3) & 14) | 3072 | ((i11 << 3) & 112);
                int i2113 = i11 << 6;
                c0691n = c0691n2;
                c(pVar4, function4, Q3.a((O3) c0691n2.k(Q3.f9996a), p285y.h0.f38876d), false, function7, oVar3, q0Var3, j9, c0691n, i2112 | (57344 & i2113) | (458752 & i2113) | (3670016 & i2113) | (29360128 & i2113) | (i2113 & 234881024), 0);
                pVar5 = pVar4;
                function8 = function7;
                oVar4 = oVar3;
                q0Var4 = q0Var3;
                j10 = j9;
            } else {
                c0691n2.P();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        function6 = AbstractC0577i0.f10261a;
                    } else {
                        function6 = function5;
                    }
                    if (i14 != 0) {
                        oVar2 = AbstractC0577i0.f10262b;
                    }
                    if ((i10 & 16) != 0) {
                        c0691n2.U(2143182847);
                        c0691n2.U(1816710665);
                        c0691n2.U(-282936756);
                        WeakHashMap weakHashMap114 = androidx.compose.foundation.layout.s0.x;
                        C0454e c0454e114 = C0466q.f(c0691n2).f8761g;
                        c0691n2.q(false);
                        c0691n2.q(false);
                        p3 = new androidx.compose.foundation.layout.P(c0454e114, 16 | AbstractC0451b.f8685e);
                        c0691n2.q(false);
                        i11 &= -57345;
                    } else {
                        p3 = q0Var2;
                    }
                    if ((i10 & 32) != 0) {
                        i11 &= -458753;
                        j3P = AbstractC0581j.P(c0691n2);
                    }
                    function7 = function6;
                    q0Var3 = p3;
                    oVar3 = oVar2;
                    j9 = j3P;
                    pVar4 = pVar3;
                } else {
                    if (i18 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        function6 = AbstractC0577i0.f10261a;
                    } else {
                        function6 = function5;
                    }
                    if (i14 != 0) {
                        oVar2 = AbstractC0577i0.f10262b;
                    }
                    if ((i10 & 16) != 0) {
                        c0691n2.U(2143182847);
                        c0691n2.U(1816710665);
                        c0691n2.U(-282936756);
                        WeakHashMap weakHashMap115 = androidx.compose.foundation.layout.s0.x;
                        C0454e c0454e115 = C0466q.f(c0691n2).f8761g;
                        c0691n2.q(false);
                        c0691n2.q(false);
                        p3 = new androidx.compose.foundation.layout.P(c0454e115, 16 | AbstractC0451b.f8685e);
                        c0691n2.q(false);
                        i11 &= -57345;
                    } else {
                        p3 = q0Var2;
                    }
                    if ((i10 & 32) != 0) {
                        i11 &= -458753;
                        j3P = AbstractC0581j.P(c0691n2);
                    }
                    function7 = function6;
                    q0Var3 = p3;
                    oVar3 = oVar2;
                    j9 = j3P;
                    pVar4 = pVar3;
                }
                c0691n2.r();
                int i2114 = ((i11 >> 3) & 14) | 3072 | ((i11 << 3) & 112);
                int i2115 = i11 << 6;
                c0691n = c0691n2;
                c(pVar4, function4, Q3.a((O3) c0691n2.k(Q3.f9996a), p285y.h0.f38876d), false, function7, oVar3, q0Var3, j9, c0691n, i2114 | (57344 & i2115) | (458752 & i2115) | (3670016 & i2115) | (29360128 & i2115) | (i2115 & 234881024), 0);
                pVar5 = pVar4;
                function8 = function7;
                oVar4 = oVar3;
                q0Var4 = q0Var3;
                j10 = j9;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                final K3 k16 = null;
                c0699r0S.f10839d = new Function2(pVar5, function8, oVar4, q0Var4, j10, k16, i3, i10) { // from class: androidx.compose.material3.AppBarKt$TopAppBar$1
                    final /* synthetic */ int $$changed;
                    final /* synthetic */ int $$default;
                    final /* synthetic */ p051dc.o $actions;
                    final /* synthetic */ J3 $colors;
                    final /* synthetic */ androidx.compose.ui.p $modifier;
                    final /* synthetic */ Function2 $navigationIcon;
                    final /* synthetic */ K3 $scrollBehavior;
                    final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$$changed = i3;
                        this.$$default = i10;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i2116) {
                        AbstractC0625s.d(this.$title, this.$modifier, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, interfaceC0683j2, C0663c.V(this.$$changed | 1), this.$$default);
                    }
                };
            }
        }
        i11 |= 3072;
        oVar2 = oVar;
        if ((i3 & 24576) == 0) {
            if ((i10 & 16) == 0) {
                q0Var2 = q0Var;
                if (c0691n2.f(q0Var2)) {
                }
                i11 |= i19;
            } else {
                q0Var2 = q0Var;
            }
            i11 |= i19;
        } else {
            q0Var2 = q0Var;
        }
        if ((196608 & i3) == 0) {
            if ((i10 & 32) == 0) {
                j3P = j3;
                if (c0691n2.f(j3P)) {
                    i17 = 131072;
                }
                i11 |= i17;
            } else {
                j3P = j3;
            }
            i17 = DataUtil.SIZE_64K;
            i11 |= i17;
        } else {
            j3P = j3;
        }
        if ((i10 & 64) != 0) {
            i11 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (c0691n2.f(null)) {
                i16 = 1048576;
            } else {
                i16 = 524288;
            }
            i11 |= i16;
        }
        if ((599187 & i11) == 599186) {
            c0691n2.P();
            if ((i3 & 1) != 0) {
                if (i18 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if (i12 != 0) {
                    function6 = AbstractC0577i0.f10261a;
                } else {
                    function6 = function5;
                }
                if (i14 != 0) {
                    oVar2 = AbstractC0577i0.f10262b;
                }
                if ((i10 & 16) != 0) {
                    c0691n2.U(2143182847);
                    c0691n2.U(1816710665);
                    c0691n2.U(-282936756);
                    WeakHashMap weakHashMap116 = androidx.compose.foundation.layout.s0.x;
                    C0454e c0454e116 = C0466q.f(c0691n2).f8761g;
                    c0691n2.q(false);
                    c0691n2.q(false);
                    p3 = new androidx.compose.foundation.layout.P(c0454e116, 16 | AbstractC0451b.f8685e);
                    c0691n2.q(false);
                    i11 &= -57345;
                } else {
                    p3 = q0Var2;
                }
                if ((i10 & 32) != 0) {
                    i11 &= -458753;
                    j3P = AbstractC0581j.P(c0691n2);
                }
                function7 = function6;
                q0Var3 = p3;
                oVar3 = oVar2;
                j9 = j3P;
                pVar4 = pVar3;
            } else {
                if (i18 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if (i12 != 0) {
                    function6 = AbstractC0577i0.f10261a;
                } else {
                    function6 = function5;
                }
                if (i14 != 0) {
                    oVar2 = AbstractC0577i0.f10262b;
                }
                if ((i10 & 16) != 0) {
                    c0691n2.U(2143182847);
                    c0691n2.U(1816710665);
                    c0691n2.U(-282936756);
                    WeakHashMap weakHashMap117 = androidx.compose.foundation.layout.s0.x;
                    C0454e c0454e117 = C0466q.f(c0691n2).f8761g;
                    c0691n2.q(false);
                    c0691n2.q(false);
                    p3 = new androidx.compose.foundation.layout.P(c0454e117, 16 | AbstractC0451b.f8685e);
                    c0691n2.q(false);
                    i11 &= -57345;
                } else {
                    p3 = q0Var2;
                }
                if ((i10 & 32) != 0) {
                    i11 &= -458753;
                    j3P = AbstractC0581j.P(c0691n2);
                }
                function7 = function6;
                q0Var3 = p3;
                oVar3 = oVar2;
                j9 = j3P;
                pVar4 = pVar3;
            }
            c0691n2.r();
            int i2116 = ((i11 >> 3) & 14) | 3072 | ((i11 << 3) & 112);
            int i2117 = i11 << 6;
            c0691n = c0691n2;
            c(pVar4, function4, Q3.a((O3) c0691n2.k(Q3.f9996a), p285y.h0.f38876d), false, function7, oVar3, q0Var3, j9, c0691n, i2116 | (57344 & i2117) | (458752 & i2117) | (3670016 & i2117) | (29360128 & i2117) | (i2117 & 234881024), 0);
            pVar5 = pVar4;
            function8 = function7;
            oVar4 = oVar3;
            q0Var4 = q0Var3;
            j10 = j9;
        } else {
            c0691n2.P();
            if ((i3 & 1) != 0) {
                if (i18 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if (i12 != 0) {
                    function6 = AbstractC0577i0.f10261a;
                } else {
                    function6 = function5;
                }
                if (i14 != 0) {
                    oVar2 = AbstractC0577i0.f10262b;
                }
                if ((i10 & 16) != 0) {
                    c0691n2.U(2143182847);
                    c0691n2.U(1816710665);
                    c0691n2.U(-282936756);
                    WeakHashMap weakHashMap118 = androidx.compose.foundation.layout.s0.x;
                    C0454e c0454e118 = C0466q.f(c0691n2).f8761g;
                    c0691n2.q(false);
                    c0691n2.q(false);
                    p3 = new androidx.compose.foundation.layout.P(c0454e118, 16 | AbstractC0451b.f8685e);
                    c0691n2.q(false);
                    i11 &= -57345;
                } else {
                    p3 = q0Var2;
                }
                if ((i10 & 32) != 0) {
                    i11 &= -458753;
                    j3P = AbstractC0581j.P(c0691n2);
                }
                function7 = function6;
                q0Var3 = p3;
                oVar3 = oVar2;
                j9 = j3P;
                pVar4 = pVar3;
            } else {
                if (i18 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if (i12 != 0) {
                    function6 = AbstractC0577i0.f10261a;
                } else {
                    function6 = function5;
                }
                if (i14 != 0) {
                    oVar2 = AbstractC0577i0.f10262b;
                }
                if ((i10 & 16) != 0) {
                    c0691n2.U(2143182847);
                    c0691n2.U(1816710665);
                    c0691n2.U(-282936756);
                    WeakHashMap weakHashMap119 = androidx.compose.foundation.layout.s0.x;
                    C0454e c0454e119 = C0466q.f(c0691n2).f8761g;
                    c0691n2.q(false);
                    c0691n2.q(false);
                    p3 = new androidx.compose.foundation.layout.P(c0454e119, 16 | AbstractC0451b.f8685e);
                    c0691n2.q(false);
                    i11 &= -57345;
                } else {
                    p3 = q0Var2;
                }
                if ((i10 & 32) != 0) {
                    i11 &= -458753;
                    j3P = AbstractC0581j.P(c0691n2);
                }
                function7 = function6;
                q0Var3 = p3;
                oVar3 = oVar2;
                j9 = j3P;
                pVar4 = pVar3;
            }
            c0691n2.r();
            int i2118 = ((i11 >> 3) & 14) | 3072 | ((i11 << 3) & 112);
            int i2119 = i11 << 6;
            c0691n = c0691n2;
            c(pVar4, function4, Q3.a((O3) c0691n2.k(Q3.f9996a), p285y.h0.f38876d), false, function7, oVar3, q0Var3, j9, c0691n, i2118 | (57344 & i2119) | (458752 & i2119) | (3670016 & i2119) | (29360128 & i2119) | (i2119 & 234881024), 0);
            pVar5 = pVar4;
            function8 = function7;
            oVar4 = oVar3;
            q0Var4 = q0Var3;
            j10 = j9;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            final K3 k17 = null;
            c0699r0S.f10839d = new Function2(pVar5, function8, oVar4, q0Var4, j10, k17, i3, i10) { // from class: androidx.compose.material3.AppBarKt$TopAppBar$1
                final /* synthetic */ int $$changed;
                final /* synthetic */ int $$default;
                final /* synthetic */ p051dc.o $actions;
                final /* synthetic */ J3 $colors;
                final /* synthetic */ androidx.compose.ui.p $modifier;
                final /* synthetic */ Function2 $navigationIcon;
                final /* synthetic */ K3 $scrollBehavior;
                final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                    this.$$changed = i3;
                    this.$$default = i10;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i21110) {
                    AbstractC0625s.d(this.$title, this.$modifier, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, interfaceC0683j2, C0663c.V(this.$$changed | 1), this.$$default);
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0123  */
    /* JADX WARN: Code duplicated, block: B:102:0x0127  */
    /* JADX WARN: Code duplicated, block: B:104:0x012d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0130  */
    /* JADX WARN: Code duplicated, block: B:109:0x0137  */
    /* JADX WARN: Code duplicated, block: B:110:0x013a  */
    /* JADX WARN: Code duplicated, block: B:112:0x013e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0144  */
    /* JADX WARN: Code duplicated, block: B:115:0x0147  */
    /* JADX WARN: Code duplicated, block: B:117:0x014c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0153  */
    /* JADX WARN: Code duplicated, block: B:121:0x0156  */
    /* JADX WARN: Code duplicated, block: B:123:0x015a  */
    /* JADX WARN: Code duplicated, block: B:126:0x0161  */
    /* JADX WARN: Code duplicated, block: B:128:0x0166  */
    /* JADX WARN: Code duplicated, block: B:131:0x016f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0172  */
    /* JADX WARN: Code duplicated, block: B:134:0x0176  */
    /* JADX WARN: Code duplicated, block: B:136:0x017c  */
    /* JADX WARN: Code duplicated, block: B:140:0x0189  */
    /* JADX WARN: Code duplicated, block: B:146:0x019f  */
    /* JADX WARN: Code duplicated, block: B:148:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:151:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:153:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:154:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:157:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:161:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:164:0x023a  */
    /* JADX WARN: Code duplicated, block: B:165:0x023d  */
    /* JADX WARN: Code duplicated, block: B:169:0x028b  */
    /* JADX WARN: Code duplicated, block: B:171:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:173:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0061  */
    /* JADX WARN: Code duplicated, block: B:30:0x0065  */
    /* JADX WARN: Code duplicated, block: B:32:0x006d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0070  */
    /* JADX WARN: Code duplicated, block: B:37:0x0078  */
    /* JADX WARN: Code duplicated, block: B:38:0x007b  */
    /* JADX WARN: Code duplicated, block: B:40:0x007f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0085  */
    /* JADX WARN: Code duplicated, block: B:43:0x0088  */
    /* JADX WARN: Code duplicated, block: B:47:0x008f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    /* JADX WARN: Code duplicated, block: B:51:0x0098  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00be  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00df  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:88:0x0102  */
    /* JADX WARN: Code duplicated, block: B:90:0x0107  */
    /* JADX WARN: Code duplicated, block: B:92:0x010b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0113  */
    /* JADX WARN: Code duplicated, block: B:95:0x0116  */
    /* JADX WARN: Code duplicated, block: B:99:0x0120  */
    /* JADX WARN: Type inference failed for: r2v38, types: [androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r9v14, types: [androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3, kotlin.jvm.internal.Lambda] */
    public static final void e(androidx.compose.ui.p pVar, final Function2 function2, final androidx.compose.ui.text.B b10, final float f10, final Function2 function3, final androidx.compose.ui.text.B b11, final Function2 function4, final p051dc.o oVar, final androidx.compose.foundation.layout.q0 q0Var, final J3 j3, final float f11, final float f12, InterfaceC0683j interfaceC0683j, final int i3, final int i10, final int i11) {
        androidx.compose.ui.p pVar2;
        int i12;
        Function2 function5;
        int i13;
        int i14;
        Function2 function6;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        androidx.compose.ui.m mVar;
        final Ref$FloatRef ref$FloatRef;
        final Ref$FloatRef ref$FloatRef2;
        boolean z10;
        boolean zC;
        Object objJ;
        final boolean z11;
        K3 k10;
        C0691n c0691n;
        final androidx.compose.ui.p pVar3;
        C0699r0 c0699r0S;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(210227552);
        int i25 = i11 & 1;
        if (i25 != 0) {
            i12 = i3 | 6;
            pVar2 = pVar;
        } else if ((i3 & 6) == 0) {
            pVar2 = pVar;
            i12 = (c0691n2.f(pVar2) ? 4 : 2) | i3;
        } else {
            pVar2 = pVar;
            i12 = i3;
        }
        if ((i11 & 2) == 0) {
            if ((i3 & 48) == 0) {
                function5 = function2;
                i12 |= c0691n2.h(function5) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                if ((i3 & 384) == 0) {
                    if (c0691n2.f(b10)) {
                        i13 = 256;
                    } else {
                        i13 = 128;
                    }
                    i12 |= i13;
                }
                if ((i11 & 8) != 0) {
                    i12 |= 3072;
                } else if ((i3 & 3072) == 0) {
                    if (c0691n2.c(f10)) {
                        i14 = 2048;
                    } else {
                        i14 = 1024;
                    }
                    i12 |= i14;
                }
                if ((i11 & 16) != 0) {
                    if ((i3 & 24576) == 0) {
                        function6 = function3;
                        if (c0691n2.h(function6)) {
                            i15 = 16384;
                        } else {
                            i15 = 8192;
                        }
                        i12 |= i15;
                    }
                    if ((i11 & 32) != 0) {
                        i12 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (c0691n2.f(b11)) {
                            i16 = 131072;
                        } else {
                            i16 = DataUtil.SIZE_64K;
                        }
                        i12 |= i16;
                    }
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (c0691n2.h(function4)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i12 |= i17;
                    }
                    if ((i11 & 128) != 0) {
                        i12 |= 12582912;
                    } else if ((i3 & 12582912) == 0) {
                        if (c0691n2.h(oVar)) {
                            i18 = 8388608;
                        } else {
                            i18 = 4194304;
                        }
                        i12 |= i18;
                    }
                    if ((i11 & 256) != 0) {
                        if ((i3 & 100663296) == 0) {
                            if (c0691n2.f(q0Var)) {
                                i19 = 67108864;
                            } else {
                                i19 = 33554432;
                            }
                            i12 |= i19;
                        }
                        if ((i11 & 512) != 0) {
                            i12 |= 805306368;
                        } else if ((i3 & 805306368) == 0) {
                            if (c0691n2.f(j3)) {
                                i20 = 536870912;
                            } else {
                                i20 = ClientDefaults.MAX_MSG_SIZE;
                            }
                            i12 |= i20;
                        }
                        if ((i11 & 1024) != 0) {
                            i21 = i10 | 6;
                        } else if ((i10 & 6) == 0) {
                            if (c0691n2.c(f11)) {
                                i22 = 4;
                            } else {
                                i22 = 2;
                            }
                            i21 = i10 | i22;
                        } else {
                            i21 = i10;
                        }
                        i23 = i21;
                        if ((i11 & 2048) != 0) {
                            i24 = i23 | 48;
                        } else if ((i10 & 48) == 0) {
                            i24 = i23 | (c0691n2.c(f12) ? 32 : 16);
                        } else {
                            i24 = i23;
                        }
                        if ((i11 & 4096) != 0) {
                            i24 |= 384;
                        } else if ((i10 & 384) == 0) {
                            i24 |= c0691n2.f(null) ? 256 : 128;
                        }
                        if ((306783379 & i12) != 306783378 && (i24 & 147) == 146 && c0691n2.z()) {
                            c0691n2.N();
                            k10 = null;
                            c0691n = c0691n2;
                            pVar3 = pVar2;
                        } else {
                            mVar = androidx.compose.ui.m.f11532a;
                            if (i25 != 0) {
                                pVar2 = mVar;
                            }
                            if (Float.compare(f11, f12) <= 0) {
                                throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                            }
                            ref$FloatRef = new Ref$FloatRef();
                            ref$FloatRef2 = new Ref$FloatRef();
                            final Ref$IntRef ref$IntRef = new Ref$IntRef();
                            T.b bVar = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                            ref$FloatRef.element = bVar.k0(f12);
                            ref$FloatRef2.element = bVar.k0(f11);
                            ref$IntRef.element = bVar.L(f10);
                            c0691n2.U(-1609641260);
                            if ((i24 & 896) == 256) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                            objJ = c0691n2.J();
                            if (zC || objJ == C0681i.f10754a) {
                                final K3 k11 = null;
                                objJ = new p051dc.a(k11, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                                    final /* synthetic */ Ref$FloatRef $maxHeightPx;
                                    final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                                    final /* synthetic */ K3 $scrollBehavior;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                        this.$pinnedHeightPx = ref$FloatRef;
                                        this.$maxHeightPx = ref$FloatRef2;
                                    }

                                    @Override // p051dc.a
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m196invoke();
                                        return kotlin.m.f33901a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m196invoke() {
                                        float f13 = this.$pinnedHeightPx.element;
                                        float f14 = this.$maxHeightPx.element;
                                    }
                                };
                                c0691n2.d0(objJ);
                            }
                            c0691n2.q(false);
                            C0663c.g((p051dc.a) objJ, c0691n2);
                            long jN = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                            final androidx.compose.runtime.internal.a aVarB = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                                    if ((i26 & 3) == 2) {
                                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                        if (c0691n3.z()) {
                                            c0691n3.N();
                                            return;
                                        }
                                    }
                                    C0456g c0456g = AbstractC0460k.f8724b;
                                    androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                                    p051dc.o oVar2 = oVar;
                                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                    c0691n4.U(693286680);
                                    androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                                    c0691n4.U(-1323940314);
                                    int i27 = c0691n4.f10798P;
                                    InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                                    InterfaceC0776h.f11724n1.getClass();
                                    p051dc.a aVar = C0775g.f11719b;
                                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                                    c0691n4.X();
                                    if (c0691n4.f10797O) {
                                        c0691n4.l(aVar);
                                    } else {
                                        c0691n4.g0();
                                    }
                                    C0663c.R(c0691n4, hA, C0775g.f11722f);
                                    C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                                    Function2 function7 = C0775g.f11723g;
                                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                        androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function7);
                                    }
                                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                                    oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                                    c0691n4.q(false);
                                    androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                                }
                            });
                            final float fA = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                            final float f13 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                            if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            final boolean z12 = !z11;
                            c0691n2.U(-1609639731);
                            c0691n2.q(false);
                            androidx.compose.ui.p pVarF0 = pVar2.f0(mVar);
                            final Function2 function7 = function5;
                            final Function2 function8 = function6;
                            final K3 k12 = null;
                            ?? r10 = new Function2(ref$FloatRef, j3, function8, b11, fA, z11, function4, aVarB, ref$FloatRef2, k12, function7, b10, f13, ref$IntRef, z12) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                                final /* synthetic */ Function2 $actionsRow;
                                final /* synthetic */ float $bottomTitleAlpha;
                                final /* synthetic */ J3 $colors;
                                final /* synthetic */ boolean $hideBottomRowSemantics;
                                final /* synthetic */ boolean $hideTopRowSemantics;
                                final /* synthetic */ Ref$FloatRef $maxHeightPx;
                                final /* synthetic */ Function2 $navigationIcon;
                                final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                                final /* synthetic */ K3 $scrollBehavior;
                                final /* synthetic */ Function2 $smallTitle;
                                final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                                final /* synthetic */ Function2 $title;
                                final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                                final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                                final /* synthetic */ float $topTitleAlpha;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                    this.$title = function7;
                                    this.$titleTextStyle = b10;
                                    this.$bottomTitleAlpha = f13;
                                    this.$titleBottomPaddingPx = ref$IntRef;
                                    this.$hideBottomRowSemantics = z12;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                                    if ((i26 & 3) == 2) {
                                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                        if (c0691n3.z()) {
                                            c0691n3.N();
                                            return;
                                        }
                                    }
                                    androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                                    Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                                    J3 j9 = this.$colors;
                                    Function2 function9 = this.$smallTitle;
                                    androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                                    float f14 = this.$topTitleAlpha;
                                    boolean z13 = this.$hideTopRowSemantics;
                                    Function2 function10 = this.$navigationIcon;
                                    Function2 function11 = this.$actionsRow;
                                    Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                                    Function2 function12 = this.$title;
                                    androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                                    float f15 = this.$bottomTitleAlpha;
                                    Ref$IntRef ref$IntRef2 = this.$titleBottomPaddingPx;
                                    boolean z14 = this.$hideBottomRowSemantics;
                                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                    c0691n4.U(-483455358);
                                    androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                                    c0691n4.U(-1323940314);
                                    int i27 = c0691n4.f10798P;
                                    InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                                    InterfaceC0776h.f11724n1.getClass();
                                    p051dc.a aVar = C0775g.f11719b;
                                    androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                                    c0691n4.X();
                                    if (c0691n4.f10797O) {
                                        c0691n4.l(aVar);
                                    } else {
                                        c0691n4.g0();
                                    }
                                    C0663c.R(c0691n4, hA, C0775g.f11722f);
                                    C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                                    Function2 function13 = C0775g.f11723g;
                                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                        androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function13);
                                    }
                                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                                    androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                                    float f16 = ref$FloatRef3.element;
                                    long j = j9.c;
                                    long j2 = j9.f9915d;
                                    long j10 = j9.f9916e;
                                    C0455f c0455f = AbstractC0460k.f8726e;
                                    C0456g c0456g = AbstractC0460k.f8723a;
                                    AbstractC0625s.f(pVarC, f16, j, j2, j10, function9, b12, f14, c0455f, c0456g, 0, z13, function10, function11, c0691n4, 905969664, 3078);
                                    AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function12, b13, f15, AbstractC0460k.f8725d, c0456g, ref$IntRef2.element, z14, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                                    androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                                }
                            };
                            k10 = null;
                            c0691n = c0691n2;
                            AbstractC0550c3.a(pVarF0, null, jN, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r10), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                            pVar3 = pVar2;
                        }
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            final K3 k13 = k10;
                            c0699r0S.f10839d = new Function2(function2, b10, f10, function3, b11, function4, oVar, q0Var, j3, f11, f12, k13, i3, i10, i11) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$4
                                final /* synthetic */ int $$changed;
                                final /* synthetic */ int $$changed1;
                                final /* synthetic */ int $$default;
                                final /* synthetic */ p051dc.o $actions;
                                final /* synthetic */ J3 $colors;
                                final /* synthetic */ float $maxHeight;
                                final /* synthetic */ Function2 $navigationIcon;
                                final /* synthetic */ float $pinnedHeight;
                                final /* synthetic */ K3 $scrollBehavior;
                                final /* synthetic */ Function2 $smallTitle;
                                final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                                final /* synthetic */ Function2 $title;
                                final /* synthetic */ float $titleBottomPadding;
                                final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                                final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                    this.$$changed = i3;
                                    this.$$changed1 = i10;
                                    this.$$default = i11;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                                    AbstractC0625s.e(this.$modifier, this.$title, this.$titleTextStyle, this.$titleBottomPadding, this.$smallTitle, this.$smallTitleTextStyle, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, this.$maxHeight, this.$pinnedHeight, interfaceC0683j2, C0663c.V(this.$$changed | 1), C0663c.V(this.$$changed1), this.$$default);
                                }
                            };
                        }
                    }
                    i12 |= 100663296;
                    if ((i11 & 512) != 0) {
                        i12 |= 805306368;
                    } else if ((i3 & 805306368) == 0) {
                        if (c0691n2.f(j3)) {
                            i20 = 536870912;
                        } else {
                            i20 = ClientDefaults.MAX_MSG_SIZE;
                        }
                        i12 |= i20;
                    }
                    if ((i11 & 1024) != 0) {
                        i21 = i10 | 6;
                    } else if ((i10 & 6) == 0) {
                        if (c0691n2.c(f11)) {
                            i22 = 4;
                        } else {
                            i22 = 2;
                        }
                        i21 = i10 | i22;
                    } else {
                        i21 = i10;
                    }
                    i23 = i21;
                    if ((i11 & 2048) != 0) {
                        i24 = i23 | 48;
                    } else if ((i10 & 48) == 0) {
                        i24 = i23 | (c0691n2.c(f12) ? 32 : 16);
                    } else {
                        i24 = i23;
                    }
                    if ((i11 & 4096) != 0) {
                        i24 |= 384;
                    } else if ((i10 & 384) == 0) {
                        i24 |= c0691n2.f(null) ? 256 : 128;
                    }
                    if ((306783379 & i12) != 306783378) {
                        mVar = androidx.compose.ui.m.f11532a;
                        if (i25 != 0) {
                            pVar2 = mVar;
                        }
                        if (Float.compare(f11, f12) <= 0) {
                            throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                        }
                        ref$FloatRef = new Ref$FloatRef();
                        ref$FloatRef2 = new Ref$FloatRef();
                        final Ref$IntRef ref$IntRef2 = new Ref$IntRef();
                        T.b bVar2 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                        ref$FloatRef.element = bVar2.k0(f12);
                        ref$FloatRef2.element = bVar2.k0(f11);
                        ref$IntRef2.element = bVar2.L(f10);
                        c0691n2.U(-1609641260);
                        if ((i24 & 896) == 256) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                        objJ = c0691n2.J();
                        if (zC) {
                            final K3 k14 = null;
                            objJ = new p051dc.a(k14, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                                final /* synthetic */ Ref$FloatRef $maxHeightPx;
                                final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                                final /* synthetic */ K3 $scrollBehavior;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                    this.$pinnedHeightPx = ref$FloatRef;
                                    this.$maxHeightPx = ref$FloatRef2;
                                }

                                @Override // p051dc.a
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m196invoke();
                                    return kotlin.m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m196invoke() {
                                    float f14 = this.$pinnedHeightPx.element;
                                    float f15 = this.$maxHeightPx.element;
                                }
                            };
                            c0691n2.d0(objJ);
                        } else {
                            final K3 k15 = null;
                            objJ = new p051dc.a(k15, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                                final /* synthetic */ Ref$FloatRef $maxHeightPx;
                                final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                                final /* synthetic */ K3 $scrollBehavior;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                    this.$pinnedHeightPx = ref$FloatRef;
                                    this.$maxHeightPx = ref$FloatRef2;
                                }

                                @Override // p051dc.a
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m196invoke();
                                    return kotlin.m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m196invoke() {
                                    float f14 = this.$pinnedHeightPx.element;
                                    float f15 = this.$maxHeightPx.element;
                                }
                            };
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        C0663c.g((p051dc.a) objJ, c0691n2);
                        long jN2 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                        final Function2 aVarB2 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                                if ((i26 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                C0456g c0456g = AbstractC0460k.f8724b;
                                androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                                p051dc.o oVar2 = oVar;
                                C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                c0691n4.U(693286680);
                                androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                                c0691n4.U(-1323940314);
                                int i27 = c0691n4.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                                c0691n4.X();
                                if (c0691n4.f10797O) {
                                    c0691n4.l(aVar);
                                } else {
                                    c0691n4.g0();
                                }
                                C0663c.R(c0691n4, hA, C0775g.f11722f);
                                C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function9 = C0775g.f11723g;
                                if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                    androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function9);
                                }
                                androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                                oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                                c0691n4.q(false);
                                androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                            }
                        });
                        final float fA2 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                        final float f14 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                        if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        final boolean z13 = !z11;
                        c0691n2.U(-1609639731);
                        c0691n2.q(false);
                        androidx.compose.ui.p pVarF1 = pVar2.f0(mVar);
                        final Function2 function9 = function5;
                        final Function2 function10 = function6;
                        final K3 k16 = null;
                        ?? r11 = new Function2(ref$FloatRef, j3, function10, b11, fA2, z11, function4, aVarB2, ref$FloatRef2, k16, function9, b10, f14, ref$IntRef2, z13) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                            final /* synthetic */ Function2 $actionsRow;
                            final /* synthetic */ float $bottomTitleAlpha;
                            final /* synthetic */ J3 $colors;
                            final /* synthetic */ boolean $hideBottomRowSemantics;
                            final /* synthetic */ boolean $hideTopRowSemantics;
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Function2 $navigationIcon;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;
                            final /* synthetic */ Function2 $smallTitle;
                            final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                            final /* synthetic */ Function2 $title;
                            final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                            final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                            final /* synthetic */ float $topTitleAlpha;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                                this.$title = function9;
                                this.$titleTextStyle = b10;
                                this.$bottomTitleAlpha = f14;
                                this.$titleBottomPaddingPx = ref$IntRef2;
                                this.$hideBottomRowSemantics = z13;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                                if ((i26 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                                Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                                J3 j9 = this.$colors;
                                Function2 function11 = this.$smallTitle;
                                androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                                float f15 = this.$topTitleAlpha;
                                boolean z14 = this.$hideTopRowSemantics;
                                Function2 function12 = this.$navigationIcon;
                                Function2 function13 = this.$actionsRow;
                                Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                                Function2 function14 = this.$title;
                                androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                                float f16 = this.$bottomTitleAlpha;
                                Ref$IntRef ref$IntRef3 = this.$titleBottomPaddingPx;
                                boolean z15 = this.$hideBottomRowSemantics;
                                C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                c0691n4.U(-483455358);
                                androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                                c0691n4.U(-1323940314);
                                int i27 = c0691n4.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                                c0691n4.X();
                                if (c0691n4.f10797O) {
                                    c0691n4.l(aVar);
                                } else {
                                    c0691n4.g0();
                                }
                                C0663c.R(c0691n4, hA, C0775g.f11722f);
                                C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function15 = C0775g.f11723g;
                                if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                    androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function15);
                                }
                                androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                                androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                                float f17 = ref$FloatRef3.element;
                                long j = j9.c;
                                long j2 = j9.f9915d;
                                long j10 = j9.f9916e;
                                C0455f c0455f = AbstractC0460k.f8726e;
                                C0456g c0456g = AbstractC0460k.f8723a;
                                AbstractC0625s.f(pVarC, f17, j, j2, j10, function11, b12, f15, c0455f, c0456g, 0, z14, function12, function13, c0691n4, 905969664, 3078);
                                AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function14, b13, f16, AbstractC0460k.f8725d, c0456g, ref$IntRef3.element, z15, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                                androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                            }
                        };
                        k10 = null;
                        c0691n = c0691n2;
                        AbstractC0550c3.a(pVarF1, null, jN2, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r11), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                        pVar3 = pVar2;
                    } else {
                        mVar = androidx.compose.ui.m.f11532a;
                        if (i25 != 0) {
                            pVar2 = mVar;
                        }
                        if (Float.compare(f11, f12) <= 0) {
                            throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                        }
                        ref$FloatRef = new Ref$FloatRef();
                        ref$FloatRef2 = new Ref$FloatRef();
                        final Ref$IntRef ref$IntRef3 = new Ref$IntRef();
                        T.b bVar3 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                        ref$FloatRef.element = bVar3.k0(f12);
                        ref$FloatRef2.element = bVar3.k0(f11);
                        ref$IntRef3.element = bVar3.L(f10);
                        c0691n2.U(-1609641260);
                        if ((i24 & 896) == 256) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                        objJ = c0691n2.J();
                        if (zC) {
                            final K3 k17 = null;
                            objJ = new p051dc.a(k17, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                                final /* synthetic */ Ref$FloatRef $maxHeightPx;
                                final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                                final /* synthetic */ K3 $scrollBehavior;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                    this.$pinnedHeightPx = ref$FloatRef;
                                    this.$maxHeightPx = ref$FloatRef2;
                                }

                                @Override // p051dc.a
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m196invoke();
                                    return kotlin.m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m196invoke() {
                                    float f15 = this.$pinnedHeightPx.element;
                                    float f16 = this.$maxHeightPx.element;
                                }
                            };
                            c0691n2.d0(objJ);
                        } else {
                            final K3 k18 = null;
                            objJ = new p051dc.a(k18, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                                final /* synthetic */ Ref$FloatRef $maxHeightPx;
                                final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                                final /* synthetic */ K3 $scrollBehavior;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                    this.$pinnedHeightPx = ref$FloatRef;
                                    this.$maxHeightPx = ref$FloatRef2;
                                }

                                @Override // p051dc.a
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m196invoke();
                                    return kotlin.m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m196invoke() {
                                    float f15 = this.$pinnedHeightPx.element;
                                    float f16 = this.$maxHeightPx.element;
                                }
                            };
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        C0663c.g((p051dc.a) objJ, c0691n2);
                        long jN3 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                        final Function2 aVarB3 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                                if ((i26 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                C0456g c0456g = AbstractC0460k.f8724b;
                                androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                                p051dc.o oVar2 = oVar;
                                C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                c0691n4.U(693286680);
                                androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                                c0691n4.U(-1323940314);
                                int i27 = c0691n4.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                                c0691n4.X();
                                if (c0691n4.f10797O) {
                                    c0691n4.l(aVar);
                                } else {
                                    c0691n4.g0();
                                }
                                C0663c.R(c0691n4, hA, C0775g.f11722f);
                                C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function11 = C0775g.f11723g;
                                if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                    androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function11);
                                }
                                androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                                oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                                c0691n4.q(false);
                                androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                            }
                        });
                        final float fA3 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                        final float f15 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                        if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        final boolean z14 = !z11;
                        c0691n2.U(-1609639731);
                        c0691n2.q(false);
                        androidx.compose.ui.p pVarF2 = pVar2.f0(mVar);
                        final Function2 function11 = function5;
                        final Function2 function12 = function6;
                        final K3 k19 = null;
                        ?? r12 = new Function2(ref$FloatRef, j3, function12, b11, fA3, z11, function4, aVarB3, ref$FloatRef2, k19, function11, b10, f15, ref$IntRef3, z14) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                            final /* synthetic */ Function2 $actionsRow;
                            final /* synthetic */ float $bottomTitleAlpha;
                            final /* synthetic */ J3 $colors;
                            final /* synthetic */ boolean $hideBottomRowSemantics;
                            final /* synthetic */ boolean $hideTopRowSemantics;
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Function2 $navigationIcon;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;
                            final /* synthetic */ Function2 $smallTitle;
                            final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                            final /* synthetic */ Function2 $title;
                            final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                            final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                            final /* synthetic */ float $topTitleAlpha;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                                this.$title = function11;
                                this.$titleTextStyle = b10;
                                this.$bottomTitleAlpha = f15;
                                this.$titleBottomPaddingPx = ref$IntRef3;
                                this.$hideBottomRowSemantics = z14;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                                if ((i26 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                                Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                                J3 j9 = this.$colors;
                                Function2 function13 = this.$smallTitle;
                                androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                                float f16 = this.$topTitleAlpha;
                                boolean z15 = this.$hideTopRowSemantics;
                                Function2 function14 = this.$navigationIcon;
                                Function2 function15 = this.$actionsRow;
                                Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                                Function2 function16 = this.$title;
                                androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                                float f17 = this.$bottomTitleAlpha;
                                Ref$IntRef ref$IntRef4 = this.$titleBottomPaddingPx;
                                boolean z16 = this.$hideBottomRowSemantics;
                                C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                c0691n4.U(-483455358);
                                androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                                c0691n4.U(-1323940314);
                                int i27 = c0691n4.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                                c0691n4.X();
                                if (c0691n4.f10797O) {
                                    c0691n4.l(aVar);
                                } else {
                                    c0691n4.g0();
                                }
                                C0663c.R(c0691n4, hA, C0775g.f11722f);
                                C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function17 = C0775g.f11723g;
                                if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                    androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function17);
                                }
                                androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                                androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                                float f18 = ref$FloatRef3.element;
                                long j = j9.c;
                                long j2 = j9.f9915d;
                                long j10 = j9.f9916e;
                                C0455f c0455f = AbstractC0460k.f8726e;
                                C0456g c0456g = AbstractC0460k.f8723a;
                                AbstractC0625s.f(pVarC, f18, j, j2, j10, function13, b12, f16, c0455f, c0456g, 0, z15, function14, function15, c0691n4, 905969664, 3078);
                                AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function16, b13, f17, AbstractC0460k.f8725d, c0456g, ref$IntRef4.element, z16, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                                androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                            }
                        };
                        k10 = null;
                        c0691n = c0691n2;
                        AbstractC0550c3.a(pVarF2, null, jN3, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r12), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                        pVar3 = pVar2;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        final K3 k110 = k10;
                        c0699r0S.f10839d = new Function2(function2, b10, f10, function3, b11, function4, oVar, q0Var, j3, f11, f12, k110, i3, i10, i11) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$4
                            final /* synthetic */ int $$changed;
                            final /* synthetic */ int $$changed1;
                            final /* synthetic */ int $$default;
                            final /* synthetic */ p051dc.o $actions;
                            final /* synthetic */ J3 $colors;
                            final /* synthetic */ float $maxHeight;
                            final /* synthetic */ Function2 $navigationIcon;
                            final /* synthetic */ float $pinnedHeight;
                            final /* synthetic */ K3 $scrollBehavior;
                            final /* synthetic */ Function2 $smallTitle;
                            final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                            final /* synthetic */ Function2 $title;
                            final /* synthetic */ float $titleBottomPadding;
                            final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                            final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                                this.$$changed = i3;
                                this.$$changed1 = i10;
                                this.$$default = i11;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                                AbstractC0625s.e(this.$modifier, this.$title, this.$titleTextStyle, this.$titleBottomPadding, this.$smallTitle, this.$smallTitleTextStyle, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, this.$maxHeight, this.$pinnedHeight, interfaceC0683j2, C0663c.V(this.$$changed | 1), C0663c.V(this.$$changed1), this.$$default);
                            }
                        };
                    }
                }
                i12 |= 24576;
                function6 = function3;
                if ((i11 & 32) != 0) {
                    i12 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (c0691n2.f(b11)) {
                        i16 = 131072;
                    } else {
                        i16 = DataUtil.SIZE_64K;
                    }
                    i12 |= i16;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (c0691n2.h(function4)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i12 |= i17;
                }
                if ((i11 & 128) != 0) {
                    i12 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (c0691n2.h(oVar)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i12 |= i18;
                }
                if ((i11 & 256) != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (c0691n2.f(q0Var)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i12 |= i19;
                    }
                    if ((i11 & 512) != 0) {
                        i12 |= 805306368;
                    } else if ((i3 & 805306368) == 0) {
                        if (c0691n2.f(j3)) {
                            i20 = 536870912;
                        } else {
                            i20 = ClientDefaults.MAX_MSG_SIZE;
                        }
                        i12 |= i20;
                    }
                    if ((i11 & 1024) != 0) {
                        i21 = i10 | 6;
                    } else if ((i10 & 6) == 0) {
                        if (c0691n2.c(f11)) {
                            i22 = 4;
                        } else {
                            i22 = 2;
                        }
                        i21 = i10 | i22;
                    } else {
                        i21 = i10;
                    }
                    i23 = i21;
                    if ((i11 & 2048) != 0) {
                        i24 = i23 | 48;
                    } else if ((i10 & 48) == 0) {
                        i24 = i23 | (c0691n2.c(f12) ? 32 : 16);
                    } else {
                        i24 = i23;
                    }
                    if ((i11 & 4096) != 0) {
                        i24 |= 384;
                    } else if ((i10 & 384) == 0) {
                        i24 |= c0691n2.f(null) ? 256 : 128;
                    }
                    if ((306783379 & i12) != 306783378) {
                        mVar = androidx.compose.ui.m.f11532a;
                        if (i25 != 0) {
                            pVar2 = mVar;
                        }
                        if (Float.compare(f11, f12) <= 0) {
                            throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                        }
                        ref$FloatRef = new Ref$FloatRef();
                        ref$FloatRef2 = new Ref$FloatRef();
                        final Ref$IntRef ref$IntRef4 = new Ref$IntRef();
                        T.b bVar4 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                        ref$FloatRef.element = bVar4.k0(f12);
                        ref$FloatRef2.element = bVar4.k0(f11);
                        ref$IntRef4.element = bVar4.L(f10);
                        c0691n2.U(-1609641260);
                        if ((i24 & 896) == 256) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                        objJ = c0691n2.J();
                        if (zC) {
                            final K3 k111 = null;
                            objJ = new p051dc.a(k111, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                                final /* synthetic */ Ref$FloatRef $maxHeightPx;
                                final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                                final /* synthetic */ K3 $scrollBehavior;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                    this.$pinnedHeightPx = ref$FloatRef;
                                    this.$maxHeightPx = ref$FloatRef2;
                                }

                                @Override // p051dc.a
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m196invoke();
                                    return kotlin.m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m196invoke() {
                                    float f16 = this.$pinnedHeightPx.element;
                                    float f17 = this.$maxHeightPx.element;
                                }
                            };
                            c0691n2.d0(objJ);
                        } else {
                            final K3 k112 = null;
                            objJ = new p051dc.a(k112, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                                final /* synthetic */ Ref$FloatRef $maxHeightPx;
                                final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                                final /* synthetic */ K3 $scrollBehavior;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                    this.$pinnedHeightPx = ref$FloatRef;
                                    this.$maxHeightPx = ref$FloatRef2;
                                }

                                @Override // p051dc.a
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m196invoke();
                                    return kotlin.m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m196invoke() {
                                    float f16 = this.$pinnedHeightPx.element;
                                    float f17 = this.$maxHeightPx.element;
                                }
                            };
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        C0663c.g((p051dc.a) objJ, c0691n2);
                        long jN4 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                        final Function2 aVarB4 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                                if ((i26 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                C0456g c0456g = AbstractC0460k.f8724b;
                                androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                                p051dc.o oVar2 = oVar;
                                C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                c0691n4.U(693286680);
                                androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                                c0691n4.U(-1323940314);
                                int i27 = c0691n4.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                                c0691n4.X();
                                if (c0691n4.f10797O) {
                                    c0691n4.l(aVar);
                                } else {
                                    c0691n4.g0();
                                }
                                C0663c.R(c0691n4, hA, C0775g.f11722f);
                                C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function13 = C0775g.f11723g;
                                if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                    androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function13);
                                }
                                androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                                oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                                c0691n4.q(false);
                                androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                            }
                        });
                        final float fA4 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                        final float f16 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                        if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        final boolean z15 = !z11;
                        c0691n2.U(-1609639731);
                        c0691n2.q(false);
                        androidx.compose.ui.p pVarF3 = pVar2.f0(mVar);
                        final Function2 function13 = function5;
                        final Function2 function14 = function6;
                        final K3 k113 = null;
                        ?? r13 = new Function2(ref$FloatRef, j3, function14, b11, fA4, z11, function4, aVarB4, ref$FloatRef2, k113, function13, b10, f16, ref$IntRef4, z15) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                            final /* synthetic */ Function2 $actionsRow;
                            final /* synthetic */ float $bottomTitleAlpha;
                            final /* synthetic */ J3 $colors;
                            final /* synthetic */ boolean $hideBottomRowSemantics;
                            final /* synthetic */ boolean $hideTopRowSemantics;
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Function2 $navigationIcon;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;
                            final /* synthetic */ Function2 $smallTitle;
                            final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                            final /* synthetic */ Function2 $title;
                            final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                            final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                            final /* synthetic */ float $topTitleAlpha;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                                this.$title = function13;
                                this.$titleTextStyle = b10;
                                this.$bottomTitleAlpha = f16;
                                this.$titleBottomPaddingPx = ref$IntRef4;
                                this.$hideBottomRowSemantics = z15;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                                if ((i26 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                                Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                                J3 j9 = this.$colors;
                                Function2 function15 = this.$smallTitle;
                                androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                                float f17 = this.$topTitleAlpha;
                                boolean z16 = this.$hideTopRowSemantics;
                                Function2 function16 = this.$navigationIcon;
                                Function2 function17 = this.$actionsRow;
                                Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                                Function2 function18 = this.$title;
                                androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                                float f18 = this.$bottomTitleAlpha;
                                Ref$IntRef ref$IntRef5 = this.$titleBottomPaddingPx;
                                boolean z17 = this.$hideBottomRowSemantics;
                                C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                c0691n4.U(-483455358);
                                androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                                c0691n4.U(-1323940314);
                                int i27 = c0691n4.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                                c0691n4.X();
                                if (c0691n4.f10797O) {
                                    c0691n4.l(aVar);
                                } else {
                                    c0691n4.g0();
                                }
                                C0663c.R(c0691n4, hA, C0775g.f11722f);
                                C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function19 = C0775g.f11723g;
                                if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                    androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function19);
                                }
                                androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                                androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                                float f19 = ref$FloatRef3.element;
                                long j = j9.c;
                                long j2 = j9.f9915d;
                                long j10 = j9.f9916e;
                                C0455f c0455f = AbstractC0460k.f8726e;
                                C0456g c0456g = AbstractC0460k.f8723a;
                                AbstractC0625s.f(pVarC, f19, j, j2, j10, function15, b12, f17, c0455f, c0456g, 0, z16, function16, function17, c0691n4, 905969664, 3078);
                                AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function18, b13, f18, AbstractC0460k.f8725d, c0456g, ref$IntRef5.element, z17, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                                androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                            }
                        };
                        k10 = null;
                        c0691n = c0691n2;
                        AbstractC0550c3.a(pVarF3, null, jN4, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r13), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                        pVar3 = pVar2;
                    } else {
                        mVar = androidx.compose.ui.m.f11532a;
                        if (i25 != 0) {
                            pVar2 = mVar;
                        }
                        if (Float.compare(f11, f12) <= 0) {
                            throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                        }
                        ref$FloatRef = new Ref$FloatRef();
                        ref$FloatRef2 = new Ref$FloatRef();
                        final Ref$IntRef ref$IntRef5 = new Ref$IntRef();
                        T.b bVar5 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                        ref$FloatRef.element = bVar5.k0(f12);
                        ref$FloatRef2.element = bVar5.k0(f11);
                        ref$IntRef5.element = bVar5.L(f10);
                        c0691n2.U(-1609641260);
                        if ((i24 & 896) == 256) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                        objJ = c0691n2.J();
                        if (zC) {
                            final K3 k114 = null;
                            objJ = new p051dc.a(k114, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                                final /* synthetic */ Ref$FloatRef $maxHeightPx;
                                final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                                final /* synthetic */ K3 $scrollBehavior;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                    this.$pinnedHeightPx = ref$FloatRef;
                                    this.$maxHeightPx = ref$FloatRef2;
                                }

                                @Override // p051dc.a
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m196invoke();
                                    return kotlin.m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m196invoke() {
                                    float f17 = this.$pinnedHeightPx.element;
                                    float f18 = this.$maxHeightPx.element;
                                }
                            };
                            c0691n2.d0(objJ);
                        } else {
                            final K3 k115 = null;
                            objJ = new p051dc.a(k115, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                                final /* synthetic */ Ref$FloatRef $maxHeightPx;
                                final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                                final /* synthetic */ K3 $scrollBehavior;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                    this.$pinnedHeightPx = ref$FloatRef;
                                    this.$maxHeightPx = ref$FloatRef2;
                                }

                                @Override // p051dc.a
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m196invoke();
                                    return kotlin.m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m196invoke() {
                                    float f17 = this.$pinnedHeightPx.element;
                                    float f18 = this.$maxHeightPx.element;
                                }
                            };
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        C0663c.g((p051dc.a) objJ, c0691n2);
                        long jN5 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                        final Function2 aVarB5 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                                if ((i26 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                C0456g c0456g = AbstractC0460k.f8724b;
                                androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                                p051dc.o oVar2 = oVar;
                                C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                c0691n4.U(693286680);
                                androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                                c0691n4.U(-1323940314);
                                int i27 = c0691n4.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                                c0691n4.X();
                                if (c0691n4.f10797O) {
                                    c0691n4.l(aVar);
                                } else {
                                    c0691n4.g0();
                                }
                                C0663c.R(c0691n4, hA, C0775g.f11722f);
                                C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function15 = C0775g.f11723g;
                                if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                    androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function15);
                                }
                                androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                                oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                                c0691n4.q(false);
                                androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                            }
                        });
                        final float fA5 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                        final float f17 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                        if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        final boolean z16 = !z11;
                        c0691n2.U(-1609639731);
                        c0691n2.q(false);
                        androidx.compose.ui.p pVarF4 = pVar2.f0(mVar);
                        final Function2 function15 = function5;
                        final Function2 function16 = function6;
                        final K3 k116 = null;
                        ?? r14 = new Function2(ref$FloatRef, j3, function16, b11, fA5, z11, function4, aVarB5, ref$FloatRef2, k116, function15, b10, f17, ref$IntRef5, z16) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                            final /* synthetic */ Function2 $actionsRow;
                            final /* synthetic */ float $bottomTitleAlpha;
                            final /* synthetic */ J3 $colors;
                            final /* synthetic */ boolean $hideBottomRowSemantics;
                            final /* synthetic */ boolean $hideTopRowSemantics;
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Function2 $navigationIcon;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;
                            final /* synthetic */ Function2 $smallTitle;
                            final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                            final /* synthetic */ Function2 $title;
                            final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                            final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                            final /* synthetic */ float $topTitleAlpha;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                                this.$title = function15;
                                this.$titleTextStyle = b10;
                                this.$bottomTitleAlpha = f17;
                                this.$titleBottomPaddingPx = ref$IntRef5;
                                this.$hideBottomRowSemantics = z16;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                                if ((i26 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                                Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                                J3 j9 = this.$colors;
                                Function2 function17 = this.$smallTitle;
                                androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                                float f18 = this.$topTitleAlpha;
                                boolean z17 = this.$hideTopRowSemantics;
                                Function2 function18 = this.$navigationIcon;
                                Function2 function19 = this.$actionsRow;
                                Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                                Function2 function110 = this.$title;
                                androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                                float f19 = this.$bottomTitleAlpha;
                                Ref$IntRef ref$IntRef6 = this.$titleBottomPaddingPx;
                                boolean z18 = this.$hideBottomRowSemantics;
                                C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                c0691n4.U(-483455358);
                                androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                                c0691n4.U(-1323940314);
                                int i27 = c0691n4.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                                c0691n4.X();
                                if (c0691n4.f10797O) {
                                    c0691n4.l(aVar);
                                } else {
                                    c0691n4.g0();
                                }
                                C0663c.R(c0691n4, hA, C0775g.f11722f);
                                C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function111 = C0775g.f11723g;
                                if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                    androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function111);
                                }
                                androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                                androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                                float f110 = ref$FloatRef3.element;
                                long j = j9.c;
                                long j2 = j9.f9915d;
                                long j10 = j9.f9916e;
                                C0455f c0455f = AbstractC0460k.f8726e;
                                C0456g c0456g = AbstractC0460k.f8723a;
                                AbstractC0625s.f(pVarC, f110, j, j2, j10, function17, b12, f18, c0455f, c0456g, 0, z17, function18, function19, c0691n4, 905969664, 3078);
                                AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function110, b13, f19, AbstractC0460k.f8725d, c0456g, ref$IntRef6.element, z18, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                                androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                            }
                        };
                        k10 = null;
                        c0691n = c0691n2;
                        AbstractC0550c3.a(pVarF4, null, jN5, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r14), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                        pVar3 = pVar2;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        final K3 k117 = k10;
                        c0699r0S.f10839d = new Function2(function2, b10, f10, function3, b11, function4, oVar, q0Var, j3, f11, f12, k117, i3, i10, i11) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$4
                            final /* synthetic */ int $$changed;
                            final /* synthetic */ int $$changed1;
                            final /* synthetic */ int $$default;
                            final /* synthetic */ p051dc.o $actions;
                            final /* synthetic */ J3 $colors;
                            final /* synthetic */ float $maxHeight;
                            final /* synthetic */ Function2 $navigationIcon;
                            final /* synthetic */ float $pinnedHeight;
                            final /* synthetic */ K3 $scrollBehavior;
                            final /* synthetic */ Function2 $smallTitle;
                            final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                            final /* synthetic */ Function2 $title;
                            final /* synthetic */ float $titleBottomPadding;
                            final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                            final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                                this.$$changed = i3;
                                this.$$changed1 = i10;
                                this.$$default = i11;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                                AbstractC0625s.e(this.$modifier, this.$title, this.$titleTextStyle, this.$titleBottomPadding, this.$smallTitle, this.$smallTitleTextStyle, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, this.$maxHeight, this.$pinnedHeight, interfaceC0683j2, C0663c.V(this.$$changed | 1), C0663c.V(this.$$changed1), this.$$default);
                            }
                        };
                    }
                }
                i12 |= 100663296;
                if ((i11 & 512) != 0) {
                    i12 |= 805306368;
                } else if ((i3 & 805306368) == 0) {
                    if (c0691n2.f(j3)) {
                        i20 = 536870912;
                    } else {
                        i20 = ClientDefaults.MAX_MSG_SIZE;
                    }
                    i12 |= i20;
                }
                if ((i11 & 1024) != 0) {
                    i21 = i10 | 6;
                } else if ((i10 & 6) == 0) {
                    if (c0691n2.c(f11)) {
                        i22 = 4;
                    } else {
                        i22 = 2;
                    }
                    i21 = i10 | i22;
                } else {
                    i21 = i10;
                }
                i23 = i21;
                if ((i11 & 2048) != 0) {
                    i24 = i23 | 48;
                } else if ((i10 & 48) == 0) {
                    i24 = i23 | (c0691n2.c(f12) ? 32 : 16);
                } else {
                    i24 = i23;
                }
                if ((i11 & 4096) != 0) {
                    i24 |= 384;
                } else if ((i10 & 384) == 0) {
                    i24 |= c0691n2.f(null) ? 256 : 128;
                }
                if ((306783379 & i12) != 306783378) {
                    mVar = androidx.compose.ui.m.f11532a;
                    if (i25 != 0) {
                        pVar2 = mVar;
                    }
                    if (Float.compare(f11, f12) <= 0) {
                        throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                    }
                    ref$FloatRef = new Ref$FloatRef();
                    ref$FloatRef2 = new Ref$FloatRef();
                    final Ref$IntRef ref$IntRef6 = new Ref$IntRef();
                    T.b bVar6 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                    ref$FloatRef.element = bVar6.k0(f12);
                    ref$FloatRef2.element = bVar6.k0(f11);
                    ref$IntRef6.element = bVar6.L(f10);
                    c0691n2.U(-1609641260);
                    if ((i24 & 896) == 256) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                    objJ = c0691n2.J();
                    if (zC) {
                        final K3 k118 = null;
                        objJ = new p051dc.a(k118, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                                this.$pinnedHeightPx = ref$FloatRef;
                                this.$maxHeightPx = ref$FloatRef2;
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m196invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m196invoke() {
                                float f18 = this.$pinnedHeightPx.element;
                                float f19 = this.$maxHeightPx.element;
                            }
                        };
                        c0691n2.d0(objJ);
                    } else {
                        final K3 k119 = null;
                        objJ = new p051dc.a(k119, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                                this.$pinnedHeightPx = ref$FloatRef;
                                this.$maxHeightPx = ref$FloatRef2;
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m196invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m196invoke() {
                                float f18 = this.$pinnedHeightPx.element;
                                float f19 = this.$maxHeightPx.element;
                            }
                        };
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    C0663c.g((p051dc.a) objJ, c0691n2);
                    long jN6 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                    final Function2 aVarB6 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0456g c0456g = AbstractC0460k.f8724b;
                            androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(693286680);
                            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                            c0691n4.U(-1323940314);
                            int i27 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function17 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function17);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        }
                    });
                    final float fA6 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                    final float f18 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                    if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    final boolean z17 = !z11;
                    c0691n2.U(-1609639731);
                    c0691n2.q(false);
                    androidx.compose.ui.p pVarF5 = pVar2.f0(mVar);
                    final Function2 function17 = function5;
                    final Function2 function18 = function6;
                    final K3 k1110 = null;
                    ?? r15 = new Function2(ref$FloatRef, j3, function18, b11, fA6, z11, function4, aVarB6, ref$FloatRef2, k1110, function17, b10, f18, ref$IntRef6, z17) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                        final /* synthetic */ Function2 $actionsRow;
                        final /* synthetic */ float $bottomTitleAlpha;
                        final /* synthetic */ J3 $colors;
                        final /* synthetic */ boolean $hideBottomRowSemantics;
                        final /* synthetic */ boolean $hideTopRowSemantics;
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Function2 $navigationIcon;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;
                        final /* synthetic */ Function2 $smallTitle;
                        final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                        final /* synthetic */ Function2 $title;
                        final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                        final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                        final /* synthetic */ float $topTitleAlpha;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$title = function17;
                            this.$titleTextStyle = b10;
                            this.$bottomTitleAlpha = f18;
                            this.$titleBottomPaddingPx = ref$IntRef6;
                            this.$hideBottomRowSemantics = z17;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                            Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                            J3 j9 = this.$colors;
                            Function2 function19 = this.$smallTitle;
                            androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                            float f19 = this.$topTitleAlpha;
                            boolean z18 = this.$hideTopRowSemantics;
                            Function2 function110 = this.$navigationIcon;
                            Function2 function111 = this.$actionsRow;
                            Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                            Function2 function112 = this.$title;
                            androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                            float f110 = this.$bottomTitleAlpha;
                            Ref$IntRef ref$IntRef7 = this.$titleBottomPaddingPx;
                            boolean z19 = this.$hideBottomRowSemantics;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(-483455358);
                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                            c0691n4.U(-1323940314);
                            int i27 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function113 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function113);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                            float f111 = ref$FloatRef3.element;
                            long j = j9.c;
                            long j2 = j9.f9915d;
                            long j10 = j9.f9916e;
                            C0455f c0455f = AbstractC0460k.f8726e;
                            C0456g c0456g = AbstractC0460k.f8723a;
                            AbstractC0625s.f(pVarC, f111, j, j2, j10, function19, b12, f19, c0455f, c0456g, 0, z18, function110, function111, c0691n4, 905969664, 3078);
                            AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function112, b13, f110, AbstractC0460k.f8725d, c0456g, ref$IntRef7.element, z19, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                            androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                        }
                    };
                    k10 = null;
                    c0691n = c0691n2;
                    AbstractC0550c3.a(pVarF5, null, jN6, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r15), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                    pVar3 = pVar2;
                } else {
                    mVar = androidx.compose.ui.m.f11532a;
                    if (i25 != 0) {
                        pVar2 = mVar;
                    }
                    if (Float.compare(f11, f12) <= 0) {
                        throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                    }
                    ref$FloatRef = new Ref$FloatRef();
                    ref$FloatRef2 = new Ref$FloatRef();
                    final Ref$IntRef ref$IntRef7 = new Ref$IntRef();
                    T.b bVar7 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                    ref$FloatRef.element = bVar7.k0(f12);
                    ref$FloatRef2.element = bVar7.k0(f11);
                    ref$IntRef7.element = bVar7.L(f10);
                    c0691n2.U(-1609641260);
                    if ((i24 & 896) == 256) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                    objJ = c0691n2.J();
                    if (zC) {
                        final K3 k1111 = null;
                        objJ = new p051dc.a(k1111, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                                this.$pinnedHeightPx = ref$FloatRef;
                                this.$maxHeightPx = ref$FloatRef2;
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m196invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m196invoke() {
                                float f19 = this.$pinnedHeightPx.element;
                                float f110 = this.$maxHeightPx.element;
                            }
                        };
                        c0691n2.d0(objJ);
                    } else {
                        final K3 k1112 = null;
                        objJ = new p051dc.a(k1112, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                                this.$pinnedHeightPx = ref$FloatRef;
                                this.$maxHeightPx = ref$FloatRef2;
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m196invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m196invoke() {
                                float f19 = this.$pinnedHeightPx.element;
                                float f110 = this.$maxHeightPx.element;
                            }
                        };
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    C0663c.g((p051dc.a) objJ, c0691n2);
                    long jN7 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                    final Function2 aVarB7 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0456g c0456g = AbstractC0460k.f8724b;
                            androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(693286680);
                            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                            c0691n4.U(-1323940314);
                            int i27 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function19 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function19);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        }
                    });
                    final float fA7 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                    final float f19 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                    if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    final boolean z18 = !z11;
                    c0691n2.U(-1609639731);
                    c0691n2.q(false);
                    androidx.compose.ui.p pVarF6 = pVar2.f0(mVar);
                    final Function2 function19 = function5;
                    final Function2 function110 = function6;
                    final K3 k1113 = null;
                    ?? r16 = new Function2(ref$FloatRef, j3, function110, b11, fA7, z11, function4, aVarB7, ref$FloatRef2, k1113, function19, b10, f19, ref$IntRef7, z18) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                        final /* synthetic */ Function2 $actionsRow;
                        final /* synthetic */ float $bottomTitleAlpha;
                        final /* synthetic */ J3 $colors;
                        final /* synthetic */ boolean $hideBottomRowSemantics;
                        final /* synthetic */ boolean $hideTopRowSemantics;
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Function2 $navigationIcon;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;
                        final /* synthetic */ Function2 $smallTitle;
                        final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                        final /* synthetic */ Function2 $title;
                        final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                        final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                        final /* synthetic */ float $topTitleAlpha;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$title = function19;
                            this.$titleTextStyle = b10;
                            this.$bottomTitleAlpha = f19;
                            this.$titleBottomPaddingPx = ref$IntRef7;
                            this.$hideBottomRowSemantics = z18;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                            Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                            J3 j9 = this.$colors;
                            Function2 function111 = this.$smallTitle;
                            androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                            float f110 = this.$topTitleAlpha;
                            boolean z19 = this.$hideTopRowSemantics;
                            Function2 function112 = this.$navigationIcon;
                            Function2 function113 = this.$actionsRow;
                            Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                            Function2 function114 = this.$title;
                            androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                            float f111 = this.$bottomTitleAlpha;
                            Ref$IntRef ref$IntRef8 = this.$titleBottomPaddingPx;
                            boolean z110 = this.$hideBottomRowSemantics;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(-483455358);
                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                            c0691n4.U(-1323940314);
                            int i27 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function115 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function115);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                            float f112 = ref$FloatRef3.element;
                            long j = j9.c;
                            long j2 = j9.f9915d;
                            long j10 = j9.f9916e;
                            C0455f c0455f = AbstractC0460k.f8726e;
                            C0456g c0456g = AbstractC0460k.f8723a;
                            AbstractC0625s.f(pVarC, f112, j, j2, j10, function111, b12, f110, c0455f, c0456g, 0, z19, function112, function113, c0691n4, 905969664, 3078);
                            AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function114, b13, f111, AbstractC0460k.f8725d, c0456g, ref$IntRef8.element, z110, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                            androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                        }
                    };
                    k10 = null;
                    c0691n = c0691n2;
                    AbstractC0550c3.a(pVarF6, null, jN7, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r16), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                    pVar3 = pVar2;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    final K3 k1114 = k10;
                    c0699r0S.f10839d = new Function2(function2, b10, f10, function3, b11, function4, oVar, q0Var, j3, f11, f12, k1114, i3, i10, i11) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$4
                        final /* synthetic */ int $$changed;
                        final /* synthetic */ int $$changed1;
                        final /* synthetic */ int $$default;
                        final /* synthetic */ p051dc.o $actions;
                        final /* synthetic */ J3 $colors;
                        final /* synthetic */ float $maxHeight;
                        final /* synthetic */ Function2 $navigationIcon;
                        final /* synthetic */ float $pinnedHeight;
                        final /* synthetic */ K3 $scrollBehavior;
                        final /* synthetic */ Function2 $smallTitle;
                        final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                        final /* synthetic */ Function2 $title;
                        final /* synthetic */ float $titleBottomPadding;
                        final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                        final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$$changed = i3;
                            this.$$changed1 = i10;
                            this.$$default = i11;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            AbstractC0625s.e(this.$modifier, this.$title, this.$titleTextStyle, this.$titleBottomPadding, this.$smallTitle, this.$smallTitleTextStyle, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, this.$maxHeight, this.$pinnedHeight, interfaceC0683j2, C0663c.V(this.$$changed | 1), C0663c.V(this.$$changed1), this.$$default);
                        }
                    };
                }
            }
            i12 |= 384;
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i3 & 3072) == 0) {
                if (c0691n2.c(f10)) {
                    i14 = 2048;
                } else {
                    i14 = 1024;
                }
                i12 |= i14;
            }
            if ((i11 & 16) != 0) {
                if ((i3 & 24576) == 0) {
                    function6 = function3;
                    if (c0691n2.h(function6)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i12 |= i15;
                }
                if ((i11 & 32) != 0) {
                    i12 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (c0691n2.f(b11)) {
                        i16 = 131072;
                    } else {
                        i16 = DataUtil.SIZE_64K;
                    }
                    i12 |= i16;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (c0691n2.h(function4)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i12 |= i17;
                }
                if ((i11 & 128) != 0) {
                    i12 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (c0691n2.h(oVar)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i12 |= i18;
                }
                if ((i11 & 256) != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (c0691n2.f(q0Var)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i12 |= i19;
                    }
                    if ((i11 & 512) != 0) {
                        i12 |= 805306368;
                    } else if ((i3 & 805306368) == 0) {
                        if (c0691n2.f(j3)) {
                            i20 = 536870912;
                        } else {
                            i20 = ClientDefaults.MAX_MSG_SIZE;
                        }
                        i12 |= i20;
                    }
                    if ((i11 & 1024) != 0) {
                        i21 = i10 | 6;
                    } else if ((i10 & 6) == 0) {
                        if (c0691n2.c(f11)) {
                            i22 = 4;
                        } else {
                            i22 = 2;
                        }
                        i21 = i10 | i22;
                    } else {
                        i21 = i10;
                    }
                    i23 = i21;
                    if ((i11 & 2048) != 0) {
                        i24 = i23 | 48;
                    } else if ((i10 & 48) == 0) {
                        i24 = i23 | (c0691n2.c(f12) ? 32 : 16);
                    } else {
                        i24 = i23;
                    }
                    if ((i11 & 4096) != 0) {
                        i24 |= 384;
                    } else if ((i10 & 384) == 0) {
                        i24 |= c0691n2.f(null) ? 256 : 128;
                    }
                    if ((306783379 & i12) != 306783378) {
                        mVar = androidx.compose.ui.m.f11532a;
                        if (i25 != 0) {
                            pVar2 = mVar;
                        }
                        if (Float.compare(f11, f12) <= 0) {
                            throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                        }
                        ref$FloatRef = new Ref$FloatRef();
                        ref$FloatRef2 = new Ref$FloatRef();
                        final Ref$IntRef ref$IntRef8 = new Ref$IntRef();
                        T.b bVar8 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                        ref$FloatRef.element = bVar8.k0(f12);
                        ref$FloatRef2.element = bVar8.k0(f11);
                        ref$IntRef8.element = bVar8.L(f10);
                        c0691n2.U(-1609641260);
                        if ((i24 & 896) == 256) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                        objJ = c0691n2.J();
                        if (zC) {
                            final K3 k1115 = null;
                            objJ = new p051dc.a(k1115, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                                final /* synthetic */ Ref$FloatRef $maxHeightPx;
                                final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                                final /* synthetic */ K3 $scrollBehavior;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                    this.$pinnedHeightPx = ref$FloatRef;
                                    this.$maxHeightPx = ref$FloatRef2;
                                }

                                @Override // p051dc.a
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m196invoke();
                                    return kotlin.m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m196invoke() {
                                    float f110 = this.$pinnedHeightPx.element;
                                    float f111 = this.$maxHeightPx.element;
                                }
                            };
                            c0691n2.d0(objJ);
                        } else {
                            final K3 k1116 = null;
                            objJ = new p051dc.a(k1116, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                                final /* synthetic */ Ref$FloatRef $maxHeightPx;
                                final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                                final /* synthetic */ K3 $scrollBehavior;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                    this.$pinnedHeightPx = ref$FloatRef;
                                    this.$maxHeightPx = ref$FloatRef2;
                                }

                                @Override // p051dc.a
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m196invoke();
                                    return kotlin.m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m196invoke() {
                                    float f110 = this.$pinnedHeightPx.element;
                                    float f111 = this.$maxHeightPx.element;
                                }
                            };
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        C0663c.g((p051dc.a) objJ, c0691n2);
                        long jN8 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                        final Function2 aVarB8 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                                if ((i26 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                C0456g c0456g = AbstractC0460k.f8724b;
                                androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                                p051dc.o oVar2 = oVar;
                                C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                c0691n4.U(693286680);
                                androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                                c0691n4.U(-1323940314);
                                int i27 = c0691n4.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                                c0691n4.X();
                                if (c0691n4.f10797O) {
                                    c0691n4.l(aVar);
                                } else {
                                    c0691n4.g0();
                                }
                                C0663c.R(c0691n4, hA, C0775g.f11722f);
                                C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function111 = C0775g.f11723g;
                                if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                    androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function111);
                                }
                                androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                                oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                                c0691n4.q(false);
                                androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                            }
                        });
                        final float fA8 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                        final float f110 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                        if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        final boolean z19 = !z11;
                        c0691n2.U(-1609639731);
                        c0691n2.q(false);
                        androidx.compose.ui.p pVarF7 = pVar2.f0(mVar);
                        final Function2 function111 = function5;
                        final Function2 function112 = function6;
                        final K3 k1117 = null;
                        ?? r17 = new Function2(ref$FloatRef, j3, function112, b11, fA8, z11, function4, aVarB8, ref$FloatRef2, k1117, function111, b10, f110, ref$IntRef8, z19) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                            final /* synthetic */ Function2 $actionsRow;
                            final /* synthetic */ float $bottomTitleAlpha;
                            final /* synthetic */ J3 $colors;
                            final /* synthetic */ boolean $hideBottomRowSemantics;
                            final /* synthetic */ boolean $hideTopRowSemantics;
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Function2 $navigationIcon;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;
                            final /* synthetic */ Function2 $smallTitle;
                            final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                            final /* synthetic */ Function2 $title;
                            final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                            final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                            final /* synthetic */ float $topTitleAlpha;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                                this.$title = function111;
                                this.$titleTextStyle = b10;
                                this.$bottomTitleAlpha = f110;
                                this.$titleBottomPaddingPx = ref$IntRef8;
                                this.$hideBottomRowSemantics = z19;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                                if ((i26 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                                Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                                J3 j9 = this.$colors;
                                Function2 function113 = this.$smallTitle;
                                androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                                float f111 = this.$topTitleAlpha;
                                boolean z110 = this.$hideTopRowSemantics;
                                Function2 function114 = this.$navigationIcon;
                                Function2 function115 = this.$actionsRow;
                                Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                                Function2 function116 = this.$title;
                                androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                                float f112 = this.$bottomTitleAlpha;
                                Ref$IntRef ref$IntRef9 = this.$titleBottomPaddingPx;
                                boolean z111 = this.$hideBottomRowSemantics;
                                C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                c0691n4.U(-483455358);
                                androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                                c0691n4.U(-1323940314);
                                int i27 = c0691n4.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                                c0691n4.X();
                                if (c0691n4.f10797O) {
                                    c0691n4.l(aVar);
                                } else {
                                    c0691n4.g0();
                                }
                                C0663c.R(c0691n4, hA, C0775g.f11722f);
                                C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function117 = C0775g.f11723g;
                                if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                    androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function117);
                                }
                                androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                                androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                                float f113 = ref$FloatRef3.element;
                                long j = j9.c;
                                long j2 = j9.f9915d;
                                long j10 = j9.f9916e;
                                C0455f c0455f = AbstractC0460k.f8726e;
                                C0456g c0456g = AbstractC0460k.f8723a;
                                AbstractC0625s.f(pVarC, f113, j, j2, j10, function113, b12, f111, c0455f, c0456g, 0, z110, function114, function115, c0691n4, 905969664, 3078);
                                AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function116, b13, f112, AbstractC0460k.f8725d, c0456g, ref$IntRef9.element, z111, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                                androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                            }
                        };
                        k10 = null;
                        c0691n = c0691n2;
                        AbstractC0550c3.a(pVarF7, null, jN8, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r17), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                        pVar3 = pVar2;
                    } else {
                        mVar = androidx.compose.ui.m.f11532a;
                        if (i25 != 0) {
                            pVar2 = mVar;
                        }
                        if (Float.compare(f11, f12) <= 0) {
                            throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                        }
                        ref$FloatRef = new Ref$FloatRef();
                        ref$FloatRef2 = new Ref$FloatRef();
                        final Ref$IntRef ref$IntRef9 = new Ref$IntRef();
                        T.b bVar9 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                        ref$FloatRef.element = bVar9.k0(f12);
                        ref$FloatRef2.element = bVar9.k0(f11);
                        ref$IntRef9.element = bVar9.L(f10);
                        c0691n2.U(-1609641260);
                        if ((i24 & 896) == 256) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                        objJ = c0691n2.J();
                        if (zC) {
                            final K3 k1118 = null;
                            objJ = new p051dc.a(k1118, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                                final /* synthetic */ Ref$FloatRef $maxHeightPx;
                                final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                                final /* synthetic */ K3 $scrollBehavior;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                    this.$pinnedHeightPx = ref$FloatRef;
                                    this.$maxHeightPx = ref$FloatRef2;
                                }

                                @Override // p051dc.a
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m196invoke();
                                    return kotlin.m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m196invoke() {
                                    float f111 = this.$pinnedHeightPx.element;
                                    float f112 = this.$maxHeightPx.element;
                                }
                            };
                            c0691n2.d0(objJ);
                        } else {
                            final K3 k1119 = null;
                            objJ = new p051dc.a(k1119, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                                final /* synthetic */ Ref$FloatRef $maxHeightPx;
                                final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                                final /* synthetic */ K3 $scrollBehavior;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                    this.$pinnedHeightPx = ref$FloatRef;
                                    this.$maxHeightPx = ref$FloatRef2;
                                }

                                @Override // p051dc.a
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m196invoke();
                                    return kotlin.m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m196invoke() {
                                    float f111 = this.$pinnedHeightPx.element;
                                    float f112 = this.$maxHeightPx.element;
                                }
                            };
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        C0663c.g((p051dc.a) objJ, c0691n2);
                        long jN9 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                        final Function2 aVarB9 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                                if ((i26 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                C0456g c0456g = AbstractC0460k.f8724b;
                                androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                                p051dc.o oVar2 = oVar;
                                C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                c0691n4.U(693286680);
                                androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                                c0691n4.U(-1323940314);
                                int i27 = c0691n4.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                                c0691n4.X();
                                if (c0691n4.f10797O) {
                                    c0691n4.l(aVar);
                                } else {
                                    c0691n4.g0();
                                }
                                C0663c.R(c0691n4, hA, C0775g.f11722f);
                                C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function113 = C0775g.f11723g;
                                if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                    androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function113);
                                }
                                androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                                oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                                c0691n4.q(false);
                                androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                            }
                        });
                        final float fA9 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                        final float f111 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                        if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        final boolean z110 = !z11;
                        c0691n2.U(-1609639731);
                        c0691n2.q(false);
                        androidx.compose.ui.p pVarF8 = pVar2.f0(mVar);
                        final Function2 function113 = function5;
                        final Function2 function114 = function6;
                        final K3 k11110 = null;
                        ?? r18 = new Function2(ref$FloatRef, j3, function114, b11, fA9, z11, function4, aVarB9, ref$FloatRef2, k11110, function113, b10, f111, ref$IntRef9, z110) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                            final /* synthetic */ Function2 $actionsRow;
                            final /* synthetic */ float $bottomTitleAlpha;
                            final /* synthetic */ J3 $colors;
                            final /* synthetic */ boolean $hideBottomRowSemantics;
                            final /* synthetic */ boolean $hideTopRowSemantics;
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Function2 $navigationIcon;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;
                            final /* synthetic */ Function2 $smallTitle;
                            final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                            final /* synthetic */ Function2 $title;
                            final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                            final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                            final /* synthetic */ float $topTitleAlpha;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                                this.$title = function113;
                                this.$titleTextStyle = b10;
                                this.$bottomTitleAlpha = f111;
                                this.$titleBottomPaddingPx = ref$IntRef9;
                                this.$hideBottomRowSemantics = z110;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                                if ((i26 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                                Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                                J3 j9 = this.$colors;
                                Function2 function115 = this.$smallTitle;
                                androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                                float f112 = this.$topTitleAlpha;
                                boolean z111 = this.$hideTopRowSemantics;
                                Function2 function116 = this.$navigationIcon;
                                Function2 function117 = this.$actionsRow;
                                Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                                Function2 function118 = this.$title;
                                androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                                float f113 = this.$bottomTitleAlpha;
                                Ref$IntRef ref$IntRef10 = this.$titleBottomPaddingPx;
                                boolean z112 = this.$hideBottomRowSemantics;
                                C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                c0691n4.U(-483455358);
                                androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                                c0691n4.U(-1323940314);
                                int i27 = c0691n4.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                                c0691n4.X();
                                if (c0691n4.f10797O) {
                                    c0691n4.l(aVar);
                                } else {
                                    c0691n4.g0();
                                }
                                C0663c.R(c0691n4, hA, C0775g.f11722f);
                                C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function119 = C0775g.f11723g;
                                if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                    androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function119);
                                }
                                androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                                androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                                float f114 = ref$FloatRef3.element;
                                long j = j9.c;
                                long j2 = j9.f9915d;
                                long j10 = j9.f9916e;
                                C0455f c0455f = AbstractC0460k.f8726e;
                                C0456g c0456g = AbstractC0460k.f8723a;
                                AbstractC0625s.f(pVarC, f114, j, j2, j10, function115, b12, f112, c0455f, c0456g, 0, z111, function116, function117, c0691n4, 905969664, 3078);
                                AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function118, b13, f113, AbstractC0460k.f8725d, c0456g, ref$IntRef10.element, z112, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                                androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                            }
                        };
                        k10 = null;
                        c0691n = c0691n2;
                        AbstractC0550c3.a(pVarF8, null, jN9, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r18), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                        pVar3 = pVar2;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        final K3 k11111 = k10;
                        c0699r0S.f10839d = new Function2(function2, b10, f10, function3, b11, function4, oVar, q0Var, j3, f11, f12, k11111, i3, i10, i11) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$4
                            final /* synthetic */ int $$changed;
                            final /* synthetic */ int $$changed1;
                            final /* synthetic */ int $$default;
                            final /* synthetic */ p051dc.o $actions;
                            final /* synthetic */ J3 $colors;
                            final /* synthetic */ float $maxHeight;
                            final /* synthetic */ Function2 $navigationIcon;
                            final /* synthetic */ float $pinnedHeight;
                            final /* synthetic */ K3 $scrollBehavior;
                            final /* synthetic */ Function2 $smallTitle;
                            final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                            final /* synthetic */ Function2 $title;
                            final /* synthetic */ float $titleBottomPadding;
                            final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                            final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                                this.$$changed = i3;
                                this.$$changed1 = i10;
                                this.$$default = i11;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                                AbstractC0625s.e(this.$modifier, this.$title, this.$titleTextStyle, this.$titleBottomPadding, this.$smallTitle, this.$smallTitleTextStyle, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, this.$maxHeight, this.$pinnedHeight, interfaceC0683j2, C0663c.V(this.$$changed | 1), C0663c.V(this.$$changed1), this.$$default);
                            }
                        };
                    }
                }
                i12 |= 100663296;
                if ((i11 & 512) != 0) {
                    i12 |= 805306368;
                } else if ((i3 & 805306368) == 0) {
                    if (c0691n2.f(j3)) {
                        i20 = 536870912;
                    } else {
                        i20 = ClientDefaults.MAX_MSG_SIZE;
                    }
                    i12 |= i20;
                }
                if ((i11 & 1024) != 0) {
                    i21 = i10 | 6;
                } else if ((i10 & 6) == 0) {
                    if (c0691n2.c(f11)) {
                        i22 = 4;
                    } else {
                        i22 = 2;
                    }
                    i21 = i10 | i22;
                } else {
                    i21 = i10;
                }
                i23 = i21;
                if ((i11 & 2048) != 0) {
                    i24 = i23 | 48;
                } else if ((i10 & 48) == 0) {
                    i24 = i23 | (c0691n2.c(f12) ? 32 : 16);
                } else {
                    i24 = i23;
                }
                if ((i11 & 4096) != 0) {
                    i24 |= 384;
                } else if ((i10 & 384) == 0) {
                    i24 |= c0691n2.f(null) ? 256 : 128;
                }
                if ((306783379 & i12) != 306783378) {
                    mVar = androidx.compose.ui.m.f11532a;
                    if (i25 != 0) {
                        pVar2 = mVar;
                    }
                    if (Float.compare(f11, f12) <= 0) {
                        throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                    }
                    ref$FloatRef = new Ref$FloatRef();
                    ref$FloatRef2 = new Ref$FloatRef();
                    final Ref$IntRef ref$IntRef10 = new Ref$IntRef();
                    T.b bVar10 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                    ref$FloatRef.element = bVar10.k0(f12);
                    ref$FloatRef2.element = bVar10.k0(f11);
                    ref$IntRef10.element = bVar10.L(f10);
                    c0691n2.U(-1609641260);
                    if ((i24 & 896) == 256) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                    objJ = c0691n2.J();
                    if (zC) {
                        final K3 k11112 = null;
                        objJ = new p051dc.a(k11112, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                                this.$pinnedHeightPx = ref$FloatRef;
                                this.$maxHeightPx = ref$FloatRef2;
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m196invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m196invoke() {
                                float f112 = this.$pinnedHeightPx.element;
                                float f113 = this.$maxHeightPx.element;
                            }
                        };
                        c0691n2.d0(objJ);
                    } else {
                        final K3 k11113 = null;
                        objJ = new p051dc.a(k11113, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                                this.$pinnedHeightPx = ref$FloatRef;
                                this.$maxHeightPx = ref$FloatRef2;
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m196invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m196invoke() {
                                float f112 = this.$pinnedHeightPx.element;
                                float f113 = this.$maxHeightPx.element;
                            }
                        };
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    C0663c.g((p051dc.a) objJ, c0691n2);
                    long jN10 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                    final Function2 aVarB10 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0456g c0456g = AbstractC0460k.f8724b;
                            androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(693286680);
                            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                            c0691n4.U(-1323940314);
                            int i27 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function115 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function115);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        }
                    });
                    final float fA10 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                    final float f112 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                    if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    final boolean z111 = !z11;
                    c0691n2.U(-1609639731);
                    c0691n2.q(false);
                    androidx.compose.ui.p pVarF9 = pVar2.f0(mVar);
                    final Function2 function115 = function5;
                    final Function2 function116 = function6;
                    final K3 k11114 = null;
                    ?? r19 = new Function2(ref$FloatRef, j3, function116, b11, fA10, z11, function4, aVarB10, ref$FloatRef2, k11114, function115, b10, f112, ref$IntRef10, z111) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                        final /* synthetic */ Function2 $actionsRow;
                        final /* synthetic */ float $bottomTitleAlpha;
                        final /* synthetic */ J3 $colors;
                        final /* synthetic */ boolean $hideBottomRowSemantics;
                        final /* synthetic */ boolean $hideTopRowSemantics;
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Function2 $navigationIcon;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;
                        final /* synthetic */ Function2 $smallTitle;
                        final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                        final /* synthetic */ Function2 $title;
                        final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                        final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                        final /* synthetic */ float $topTitleAlpha;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$title = function115;
                            this.$titleTextStyle = b10;
                            this.$bottomTitleAlpha = f112;
                            this.$titleBottomPaddingPx = ref$IntRef10;
                            this.$hideBottomRowSemantics = z111;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                            Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                            J3 j9 = this.$colors;
                            Function2 function117 = this.$smallTitle;
                            androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                            float f113 = this.$topTitleAlpha;
                            boolean z112 = this.$hideTopRowSemantics;
                            Function2 function118 = this.$navigationIcon;
                            Function2 function119 = this.$actionsRow;
                            Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                            Function2 function1110 = this.$title;
                            androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                            float f114 = this.$bottomTitleAlpha;
                            Ref$IntRef ref$IntRef11 = this.$titleBottomPaddingPx;
                            boolean z113 = this.$hideBottomRowSemantics;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(-483455358);
                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                            c0691n4.U(-1323940314);
                            int i27 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function1111 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function1111);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                            float f115 = ref$FloatRef3.element;
                            long j = j9.c;
                            long j2 = j9.f9915d;
                            long j10 = j9.f9916e;
                            C0455f c0455f = AbstractC0460k.f8726e;
                            C0456g c0456g = AbstractC0460k.f8723a;
                            AbstractC0625s.f(pVarC, f115, j, j2, j10, function117, b12, f113, c0455f, c0456g, 0, z112, function118, function119, c0691n4, 905969664, 3078);
                            AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function1110, b13, f114, AbstractC0460k.f8725d, c0456g, ref$IntRef11.element, z113, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                            androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                        }
                    };
                    k10 = null;
                    c0691n = c0691n2;
                    AbstractC0550c3.a(pVarF9, null, jN10, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r19), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                    pVar3 = pVar2;
                } else {
                    mVar = androidx.compose.ui.m.f11532a;
                    if (i25 != 0) {
                        pVar2 = mVar;
                    }
                    if (Float.compare(f11, f12) <= 0) {
                        throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                    }
                    ref$FloatRef = new Ref$FloatRef();
                    ref$FloatRef2 = new Ref$FloatRef();
                    final Ref$IntRef ref$IntRef11 = new Ref$IntRef();
                    T.b bVar11 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                    ref$FloatRef.element = bVar11.k0(f12);
                    ref$FloatRef2.element = bVar11.k0(f11);
                    ref$IntRef11.element = bVar11.L(f10);
                    c0691n2.U(-1609641260);
                    if ((i24 & 896) == 256) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                    objJ = c0691n2.J();
                    if (zC) {
                        final K3 k11115 = null;
                        objJ = new p051dc.a(k11115, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                                this.$pinnedHeightPx = ref$FloatRef;
                                this.$maxHeightPx = ref$FloatRef2;
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m196invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m196invoke() {
                                float f113 = this.$pinnedHeightPx.element;
                                float f114 = this.$maxHeightPx.element;
                            }
                        };
                        c0691n2.d0(objJ);
                    } else {
                        final K3 k11116 = null;
                        objJ = new p051dc.a(k11116, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                                this.$pinnedHeightPx = ref$FloatRef;
                                this.$maxHeightPx = ref$FloatRef2;
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m196invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m196invoke() {
                                float f113 = this.$pinnedHeightPx.element;
                                float f114 = this.$maxHeightPx.element;
                            }
                        };
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    C0663c.g((p051dc.a) objJ, c0691n2);
                    long jN11 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                    final Function2 aVarB11 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0456g c0456g = AbstractC0460k.f8724b;
                            androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(693286680);
                            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                            c0691n4.U(-1323940314);
                            int i27 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function117 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function117);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        }
                    });
                    final float fA11 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                    final float f113 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                    if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    final boolean z112 = !z11;
                    c0691n2.U(-1609639731);
                    c0691n2.q(false);
                    androidx.compose.ui.p pVarF10 = pVar2.f0(mVar);
                    final Function2 function117 = function5;
                    final Function2 function118 = function6;
                    final K3 k11117 = null;
                    ?? r110 = new Function2(ref$FloatRef, j3, function118, b11, fA11, z11, function4, aVarB11, ref$FloatRef2, k11117, function117, b10, f113, ref$IntRef11, z112) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                        final /* synthetic */ Function2 $actionsRow;
                        final /* synthetic */ float $bottomTitleAlpha;
                        final /* synthetic */ J3 $colors;
                        final /* synthetic */ boolean $hideBottomRowSemantics;
                        final /* synthetic */ boolean $hideTopRowSemantics;
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Function2 $navigationIcon;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;
                        final /* synthetic */ Function2 $smallTitle;
                        final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                        final /* synthetic */ Function2 $title;
                        final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                        final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                        final /* synthetic */ float $topTitleAlpha;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$title = function117;
                            this.$titleTextStyle = b10;
                            this.$bottomTitleAlpha = f113;
                            this.$titleBottomPaddingPx = ref$IntRef11;
                            this.$hideBottomRowSemantics = z112;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                            Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                            J3 j9 = this.$colors;
                            Function2 function119 = this.$smallTitle;
                            androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                            float f114 = this.$topTitleAlpha;
                            boolean z113 = this.$hideTopRowSemantics;
                            Function2 function1110 = this.$navigationIcon;
                            Function2 function1111 = this.$actionsRow;
                            Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                            Function2 function1112 = this.$title;
                            androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                            float f115 = this.$bottomTitleAlpha;
                            Ref$IntRef ref$IntRef12 = this.$titleBottomPaddingPx;
                            boolean z114 = this.$hideBottomRowSemantics;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(-483455358);
                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                            c0691n4.U(-1323940314);
                            int i27 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function1113 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function1113);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                            float f116 = ref$FloatRef3.element;
                            long j = j9.c;
                            long j2 = j9.f9915d;
                            long j10 = j9.f9916e;
                            C0455f c0455f = AbstractC0460k.f8726e;
                            C0456g c0456g = AbstractC0460k.f8723a;
                            AbstractC0625s.f(pVarC, f116, j, j2, j10, function119, b12, f114, c0455f, c0456g, 0, z113, function1110, function1111, c0691n4, 905969664, 3078);
                            AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function1112, b13, f115, AbstractC0460k.f8725d, c0456g, ref$IntRef12.element, z114, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                            androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                        }
                    };
                    k10 = null;
                    c0691n = c0691n2;
                    AbstractC0550c3.a(pVarF10, null, jN11, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r110), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                    pVar3 = pVar2;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    final K3 k11118 = k10;
                    c0699r0S.f10839d = new Function2(function2, b10, f10, function3, b11, function4, oVar, q0Var, j3, f11, f12, k11118, i3, i10, i11) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$4
                        final /* synthetic */ int $$changed;
                        final /* synthetic */ int $$changed1;
                        final /* synthetic */ int $$default;
                        final /* synthetic */ p051dc.o $actions;
                        final /* synthetic */ J3 $colors;
                        final /* synthetic */ float $maxHeight;
                        final /* synthetic */ Function2 $navigationIcon;
                        final /* synthetic */ float $pinnedHeight;
                        final /* synthetic */ K3 $scrollBehavior;
                        final /* synthetic */ Function2 $smallTitle;
                        final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                        final /* synthetic */ Function2 $title;
                        final /* synthetic */ float $titleBottomPadding;
                        final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                        final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$$changed = i3;
                            this.$$changed1 = i10;
                            this.$$default = i11;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            AbstractC0625s.e(this.$modifier, this.$title, this.$titleTextStyle, this.$titleBottomPadding, this.$smallTitle, this.$smallTitleTextStyle, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, this.$maxHeight, this.$pinnedHeight, interfaceC0683j2, C0663c.V(this.$$changed | 1), C0663c.V(this.$$changed1), this.$$default);
                        }
                    };
                }
            }
            i12 |= 24576;
            function6 = function3;
            if ((i11 & 32) != 0) {
                i12 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (c0691n2.f(b11)) {
                    i16 = 131072;
                } else {
                    i16 = DataUtil.SIZE_64K;
                }
                i12 |= i16;
            }
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (c0691n2.h(function4)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i12 |= i17;
            }
            if ((i11 & 128) != 0) {
                i12 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (c0691n2.h(oVar)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i12 |= i18;
            }
            if ((i11 & 256) != 0) {
                if ((i3 & 100663296) == 0) {
                    if (c0691n2.f(q0Var)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i12 |= i19;
                }
                if ((i11 & 512) != 0) {
                    i12 |= 805306368;
                } else if ((i3 & 805306368) == 0) {
                    if (c0691n2.f(j3)) {
                        i20 = 536870912;
                    } else {
                        i20 = ClientDefaults.MAX_MSG_SIZE;
                    }
                    i12 |= i20;
                }
                if ((i11 & 1024) != 0) {
                    i21 = i10 | 6;
                } else if ((i10 & 6) == 0) {
                    if (c0691n2.c(f11)) {
                        i22 = 4;
                    } else {
                        i22 = 2;
                    }
                    i21 = i10 | i22;
                } else {
                    i21 = i10;
                }
                i23 = i21;
                if ((i11 & 2048) != 0) {
                    i24 = i23 | 48;
                } else if ((i10 & 48) == 0) {
                    i24 = i23 | (c0691n2.c(f12) ? 32 : 16);
                } else {
                    i24 = i23;
                }
                if ((i11 & 4096) != 0) {
                    i24 |= 384;
                } else if ((i10 & 384) == 0) {
                    i24 |= c0691n2.f(null) ? 256 : 128;
                }
                if ((306783379 & i12) != 306783378) {
                    mVar = androidx.compose.ui.m.f11532a;
                    if (i25 != 0) {
                        pVar2 = mVar;
                    }
                    if (Float.compare(f11, f12) <= 0) {
                        throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                    }
                    ref$FloatRef = new Ref$FloatRef();
                    ref$FloatRef2 = new Ref$FloatRef();
                    final Ref$IntRef ref$IntRef12 = new Ref$IntRef();
                    T.b bVar12 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                    ref$FloatRef.element = bVar12.k0(f12);
                    ref$FloatRef2.element = bVar12.k0(f11);
                    ref$IntRef12.element = bVar12.L(f10);
                    c0691n2.U(-1609641260);
                    if ((i24 & 896) == 256) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                    objJ = c0691n2.J();
                    if (zC) {
                        final K3 k11119 = null;
                        objJ = new p051dc.a(k11119, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                                this.$pinnedHeightPx = ref$FloatRef;
                                this.$maxHeightPx = ref$FloatRef2;
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m196invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m196invoke() {
                                float f114 = this.$pinnedHeightPx.element;
                                float f115 = this.$maxHeightPx.element;
                            }
                        };
                        c0691n2.d0(objJ);
                    } else {
                        final K3 k111110 = null;
                        objJ = new p051dc.a(k111110, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                                this.$pinnedHeightPx = ref$FloatRef;
                                this.$maxHeightPx = ref$FloatRef2;
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m196invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m196invoke() {
                                float f114 = this.$pinnedHeightPx.element;
                                float f115 = this.$maxHeightPx.element;
                            }
                        };
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    C0663c.g((p051dc.a) objJ, c0691n2);
                    long jN12 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                    final Function2 aVarB12 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0456g c0456g = AbstractC0460k.f8724b;
                            androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(693286680);
                            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                            c0691n4.U(-1323940314);
                            int i27 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function119 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function119);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        }
                    });
                    final float fA12 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                    final float f114 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                    if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    final boolean z113 = !z11;
                    c0691n2.U(-1609639731);
                    c0691n2.q(false);
                    androidx.compose.ui.p pVarF11 = pVar2.f0(mVar);
                    final Function2 function119 = function5;
                    final Function2 function1110 = function6;
                    final K3 k111111 = null;
                    ?? r111 = new Function2(ref$FloatRef, j3, function1110, b11, fA12, z11, function4, aVarB12, ref$FloatRef2, k111111, function119, b10, f114, ref$IntRef12, z113) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                        final /* synthetic */ Function2 $actionsRow;
                        final /* synthetic */ float $bottomTitleAlpha;
                        final /* synthetic */ J3 $colors;
                        final /* synthetic */ boolean $hideBottomRowSemantics;
                        final /* synthetic */ boolean $hideTopRowSemantics;
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Function2 $navigationIcon;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;
                        final /* synthetic */ Function2 $smallTitle;
                        final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                        final /* synthetic */ Function2 $title;
                        final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                        final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                        final /* synthetic */ float $topTitleAlpha;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$title = function119;
                            this.$titleTextStyle = b10;
                            this.$bottomTitleAlpha = f114;
                            this.$titleBottomPaddingPx = ref$IntRef12;
                            this.$hideBottomRowSemantics = z113;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                            Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                            J3 j9 = this.$colors;
                            Function2 function1111 = this.$smallTitle;
                            androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                            float f115 = this.$topTitleAlpha;
                            boolean z114 = this.$hideTopRowSemantics;
                            Function2 function1112 = this.$navigationIcon;
                            Function2 function1113 = this.$actionsRow;
                            Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                            Function2 function1114 = this.$title;
                            androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                            float f116 = this.$bottomTitleAlpha;
                            Ref$IntRef ref$IntRef13 = this.$titleBottomPaddingPx;
                            boolean z115 = this.$hideBottomRowSemantics;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(-483455358);
                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                            c0691n4.U(-1323940314);
                            int i27 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function1115 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function1115);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                            float f117 = ref$FloatRef3.element;
                            long j = j9.c;
                            long j2 = j9.f9915d;
                            long j10 = j9.f9916e;
                            C0455f c0455f = AbstractC0460k.f8726e;
                            C0456g c0456g = AbstractC0460k.f8723a;
                            AbstractC0625s.f(pVarC, f117, j, j2, j10, function1111, b12, f115, c0455f, c0456g, 0, z114, function1112, function1113, c0691n4, 905969664, 3078);
                            AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function1114, b13, f116, AbstractC0460k.f8725d, c0456g, ref$IntRef13.element, z115, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                            androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                        }
                    };
                    k10 = null;
                    c0691n = c0691n2;
                    AbstractC0550c3.a(pVarF11, null, jN12, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r111), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                    pVar3 = pVar2;
                } else {
                    mVar = androidx.compose.ui.m.f11532a;
                    if (i25 != 0) {
                        pVar2 = mVar;
                    }
                    if (Float.compare(f11, f12) <= 0) {
                        throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                    }
                    ref$FloatRef = new Ref$FloatRef();
                    ref$FloatRef2 = new Ref$FloatRef();
                    final Ref$IntRef ref$IntRef13 = new Ref$IntRef();
                    T.b bVar13 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                    ref$FloatRef.element = bVar13.k0(f12);
                    ref$FloatRef2.element = bVar13.k0(f11);
                    ref$IntRef13.element = bVar13.L(f10);
                    c0691n2.U(-1609641260);
                    if ((i24 & 896) == 256) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                    objJ = c0691n2.J();
                    if (zC) {
                        final K3 k111112 = null;
                        objJ = new p051dc.a(k111112, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                                this.$pinnedHeightPx = ref$FloatRef;
                                this.$maxHeightPx = ref$FloatRef2;
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m196invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m196invoke() {
                                float f115 = this.$pinnedHeightPx.element;
                                float f116 = this.$maxHeightPx.element;
                            }
                        };
                        c0691n2.d0(objJ);
                    } else {
                        final K3 k111113 = null;
                        objJ = new p051dc.a(k111113, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                                this.$pinnedHeightPx = ref$FloatRef;
                                this.$maxHeightPx = ref$FloatRef2;
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m196invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m196invoke() {
                                float f115 = this.$pinnedHeightPx.element;
                                float f116 = this.$maxHeightPx.element;
                            }
                        };
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    C0663c.g((p051dc.a) objJ, c0691n2);
                    long jN13 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                    final Function2 aVarB13 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0456g c0456g = AbstractC0460k.f8724b;
                            androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(693286680);
                            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                            c0691n4.U(-1323940314);
                            int i27 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function1111 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function1111);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        }
                    });
                    final float fA13 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                    final float f115 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                    if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    final boolean z114 = !z11;
                    c0691n2.U(-1609639731);
                    c0691n2.q(false);
                    androidx.compose.ui.p pVarF12 = pVar2.f0(mVar);
                    final Function2 function1111 = function5;
                    final Function2 function1112 = function6;
                    final K3 k111114 = null;
                    ?? r112 = new Function2(ref$FloatRef, j3, function1112, b11, fA13, z11, function4, aVarB13, ref$FloatRef2, k111114, function1111, b10, f115, ref$IntRef13, z114) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                        final /* synthetic */ Function2 $actionsRow;
                        final /* synthetic */ float $bottomTitleAlpha;
                        final /* synthetic */ J3 $colors;
                        final /* synthetic */ boolean $hideBottomRowSemantics;
                        final /* synthetic */ boolean $hideTopRowSemantics;
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Function2 $navigationIcon;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;
                        final /* synthetic */ Function2 $smallTitle;
                        final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                        final /* synthetic */ Function2 $title;
                        final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                        final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                        final /* synthetic */ float $topTitleAlpha;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$title = function1111;
                            this.$titleTextStyle = b10;
                            this.$bottomTitleAlpha = f115;
                            this.$titleBottomPaddingPx = ref$IntRef13;
                            this.$hideBottomRowSemantics = z114;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                            Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                            J3 j9 = this.$colors;
                            Function2 function1113 = this.$smallTitle;
                            androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                            float f116 = this.$topTitleAlpha;
                            boolean z115 = this.$hideTopRowSemantics;
                            Function2 function1114 = this.$navigationIcon;
                            Function2 function1115 = this.$actionsRow;
                            Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                            Function2 function1116 = this.$title;
                            androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                            float f117 = this.$bottomTitleAlpha;
                            Ref$IntRef ref$IntRef14 = this.$titleBottomPaddingPx;
                            boolean z116 = this.$hideBottomRowSemantics;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(-483455358);
                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                            c0691n4.U(-1323940314);
                            int i27 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function1117 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function1117);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                            float f118 = ref$FloatRef3.element;
                            long j = j9.c;
                            long j2 = j9.f9915d;
                            long j10 = j9.f9916e;
                            C0455f c0455f = AbstractC0460k.f8726e;
                            C0456g c0456g = AbstractC0460k.f8723a;
                            AbstractC0625s.f(pVarC, f118, j, j2, j10, function1113, b12, f116, c0455f, c0456g, 0, z115, function1114, function1115, c0691n4, 905969664, 3078);
                            AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function1116, b13, f117, AbstractC0460k.f8725d, c0456g, ref$IntRef14.element, z116, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                            androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                        }
                    };
                    k10 = null;
                    c0691n = c0691n2;
                    AbstractC0550c3.a(pVarF12, null, jN13, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r112), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                    pVar3 = pVar2;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    final K3 k111115 = k10;
                    c0699r0S.f10839d = new Function2(function2, b10, f10, function3, b11, function4, oVar, q0Var, j3, f11, f12, k111115, i3, i10, i11) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$4
                        final /* synthetic */ int $$changed;
                        final /* synthetic */ int $$changed1;
                        final /* synthetic */ int $$default;
                        final /* synthetic */ p051dc.o $actions;
                        final /* synthetic */ J3 $colors;
                        final /* synthetic */ float $maxHeight;
                        final /* synthetic */ Function2 $navigationIcon;
                        final /* synthetic */ float $pinnedHeight;
                        final /* synthetic */ K3 $scrollBehavior;
                        final /* synthetic */ Function2 $smallTitle;
                        final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                        final /* synthetic */ Function2 $title;
                        final /* synthetic */ float $titleBottomPadding;
                        final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                        final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$$changed = i3;
                            this.$$changed1 = i10;
                            this.$$default = i11;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            AbstractC0625s.e(this.$modifier, this.$title, this.$titleTextStyle, this.$titleBottomPadding, this.$smallTitle, this.$smallTitleTextStyle, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, this.$maxHeight, this.$pinnedHeight, interfaceC0683j2, C0663c.V(this.$$changed | 1), C0663c.V(this.$$changed1), this.$$default);
                        }
                    };
                }
            }
            i12 |= 100663296;
            if ((i11 & 512) != 0) {
                i12 |= 805306368;
            } else if ((i3 & 805306368) == 0) {
                if (c0691n2.f(j3)) {
                    i20 = 536870912;
                } else {
                    i20 = ClientDefaults.MAX_MSG_SIZE;
                }
                i12 |= i20;
            }
            if ((i11 & 1024) != 0) {
                i21 = i10 | 6;
            } else if ((i10 & 6) == 0) {
                if (c0691n2.c(f11)) {
                    i22 = 4;
                } else {
                    i22 = 2;
                }
                i21 = i10 | i22;
            } else {
                i21 = i10;
            }
            i23 = i21;
            if ((i11 & 2048) != 0) {
                i24 = i23 | 48;
            } else if ((i10 & 48) == 0) {
                i24 = i23 | (c0691n2.c(f12) ? 32 : 16);
            } else {
                i24 = i23;
            }
            if ((i11 & 4096) != 0) {
                i24 |= 384;
            } else if ((i10 & 384) == 0) {
                i24 |= c0691n2.f(null) ? 256 : 128;
            }
            if ((306783379 & i12) != 306783378) {
                mVar = androidx.compose.ui.m.f11532a;
                if (i25 != 0) {
                    pVar2 = mVar;
                }
                if (Float.compare(f11, f12) <= 0) {
                    throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                }
                ref$FloatRef = new Ref$FloatRef();
                ref$FloatRef2 = new Ref$FloatRef();
                final Ref$IntRef ref$IntRef14 = new Ref$IntRef();
                T.b bVar14 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                ref$FloatRef.element = bVar14.k0(f12);
                ref$FloatRef2.element = bVar14.k0(f11);
                ref$IntRef14.element = bVar14.L(f10);
                c0691n2.U(-1609641260);
                if ((i24 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                objJ = c0691n2.J();
                if (zC) {
                    final K3 k111116 = null;
                    objJ = new p051dc.a(k111116, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                            this.$pinnedHeightPx = ref$FloatRef;
                            this.$maxHeightPx = ref$FloatRef2;
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m196invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m196invoke() {
                            float f116 = this.$pinnedHeightPx.element;
                            float f117 = this.$maxHeightPx.element;
                        }
                    };
                    c0691n2.d0(objJ);
                } else {
                    final K3 k111117 = null;
                    objJ = new p051dc.a(k111117, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                            this.$pinnedHeightPx = ref$FloatRef;
                            this.$maxHeightPx = ref$FloatRef2;
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m196invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m196invoke() {
                            float f116 = this.$pinnedHeightPx.element;
                            float f117 = this.$maxHeightPx.element;
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                C0663c.g((p051dc.a) objJ, c0691n2);
                long jN14 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                final Function2 aVarB14 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                        if ((i26 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        C0456g c0456g = AbstractC0460k.f8724b;
                        androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(693286680);
                        androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                        c0691n4.U(-1323940314);
                        int i27 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function1113 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                            androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function1113);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                        c0691n4.q(false);
                        androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                    }
                });
                final float fA14 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                final float f116 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                final boolean z115 = !z11;
                c0691n2.U(-1609639731);
                c0691n2.q(false);
                androidx.compose.ui.p pVarF13 = pVar2.f0(mVar);
                final Function2 function1113 = function5;
                final Function2 function1114 = function6;
                final K3 k111118 = null;
                ?? r113 = new Function2(ref$FloatRef, j3, function1114, b11, fA14, z11, function4, aVarB14, ref$FloatRef2, k111118, function1113, b10, f116, ref$IntRef14, z115) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                    final /* synthetic */ Function2 $actionsRow;
                    final /* synthetic */ float $bottomTitleAlpha;
                    final /* synthetic */ J3 $colors;
                    final /* synthetic */ boolean $hideBottomRowSemantics;
                    final /* synthetic */ boolean $hideTopRowSemantics;
                    final /* synthetic */ Ref$FloatRef $maxHeightPx;
                    final /* synthetic */ Function2 $navigationIcon;
                    final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                    final /* synthetic */ K3 $scrollBehavior;
                    final /* synthetic */ Function2 $smallTitle;
                    final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                    final /* synthetic */ Function2 $title;
                    final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                    final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                    final /* synthetic */ float $topTitleAlpha;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$title = function1113;
                        this.$titleTextStyle = b10;
                        this.$bottomTitleAlpha = f116;
                        this.$titleBottomPaddingPx = ref$IntRef14;
                        this.$hideBottomRowSemantics = z115;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                        if ((i26 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                        Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                        J3 j9 = this.$colors;
                        Function2 function1115 = this.$smallTitle;
                        androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                        float f117 = this.$topTitleAlpha;
                        boolean z116 = this.$hideTopRowSemantics;
                        Function2 function1116 = this.$navigationIcon;
                        Function2 function1117 = this.$actionsRow;
                        Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                        Function2 function1118 = this.$title;
                        androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                        float f118 = this.$bottomTitleAlpha;
                        Ref$IntRef ref$IntRef15 = this.$titleBottomPaddingPx;
                        boolean z117 = this.$hideBottomRowSemantics;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(-483455358);
                        androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                        c0691n4.U(-1323940314);
                        int i27 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function1119 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                            androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function1119);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                        float f119 = ref$FloatRef3.element;
                        long j = j9.c;
                        long j2 = j9.f9915d;
                        long j10 = j9.f9916e;
                        C0455f c0455f = AbstractC0460k.f8726e;
                        C0456g c0456g = AbstractC0460k.f8723a;
                        AbstractC0625s.f(pVarC, f119, j, j2, j10, function1115, b12, f117, c0455f, c0456g, 0, z116, function1116, function1117, c0691n4, 905969664, 3078);
                        AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function1118, b13, f118, AbstractC0460k.f8725d, c0456g, ref$IntRef15.element, z117, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                        androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                    }
                };
                k10 = null;
                c0691n = c0691n2;
                AbstractC0550c3.a(pVarF13, null, jN14, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r113), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                pVar3 = pVar2;
            } else {
                mVar = androidx.compose.ui.m.f11532a;
                if (i25 != 0) {
                    pVar2 = mVar;
                }
                if (Float.compare(f11, f12) <= 0) {
                    throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                }
                ref$FloatRef = new Ref$FloatRef();
                ref$FloatRef2 = new Ref$FloatRef();
                final Ref$IntRef ref$IntRef15 = new Ref$IntRef();
                T.b bVar15 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                ref$FloatRef.element = bVar15.k0(f12);
                ref$FloatRef2.element = bVar15.k0(f11);
                ref$IntRef15.element = bVar15.L(f10);
                c0691n2.U(-1609641260);
                if ((i24 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                objJ = c0691n2.J();
                if (zC) {
                    final K3 k111119 = null;
                    objJ = new p051dc.a(k111119, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                            this.$pinnedHeightPx = ref$FloatRef;
                            this.$maxHeightPx = ref$FloatRef2;
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m196invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m196invoke() {
                            float f117 = this.$pinnedHeightPx.element;
                            float f118 = this.$maxHeightPx.element;
                        }
                    };
                    c0691n2.d0(objJ);
                } else {
                    final K3 k1111110 = null;
                    objJ = new p051dc.a(k1111110, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                            this.$pinnedHeightPx = ref$FloatRef;
                            this.$maxHeightPx = ref$FloatRef2;
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m196invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m196invoke() {
                            float f117 = this.$pinnedHeightPx.element;
                            float f118 = this.$maxHeightPx.element;
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                C0663c.g((p051dc.a) objJ, c0691n2);
                long jN15 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                final Function2 aVarB15 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                        if ((i26 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        C0456g c0456g = AbstractC0460k.f8724b;
                        androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(693286680);
                        androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                        c0691n4.U(-1323940314);
                        int i27 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function1115 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                            androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function1115);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                        c0691n4.q(false);
                        androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                    }
                });
                final float fA15 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                final float f117 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                final boolean z116 = !z11;
                c0691n2.U(-1609639731);
                c0691n2.q(false);
                androidx.compose.ui.p pVarF14 = pVar2.f0(mVar);
                final Function2 function1115 = function5;
                final Function2 function1116 = function6;
                final K3 k1111111 = null;
                ?? r114 = new Function2(ref$FloatRef, j3, function1116, b11, fA15, z11, function4, aVarB15, ref$FloatRef2, k1111111, function1115, b10, f117, ref$IntRef15, z116) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                    final /* synthetic */ Function2 $actionsRow;
                    final /* synthetic */ float $bottomTitleAlpha;
                    final /* synthetic */ J3 $colors;
                    final /* synthetic */ boolean $hideBottomRowSemantics;
                    final /* synthetic */ boolean $hideTopRowSemantics;
                    final /* synthetic */ Ref$FloatRef $maxHeightPx;
                    final /* synthetic */ Function2 $navigationIcon;
                    final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                    final /* synthetic */ K3 $scrollBehavior;
                    final /* synthetic */ Function2 $smallTitle;
                    final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                    final /* synthetic */ Function2 $title;
                    final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                    final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                    final /* synthetic */ float $topTitleAlpha;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$title = function1115;
                        this.$titleTextStyle = b10;
                        this.$bottomTitleAlpha = f117;
                        this.$titleBottomPaddingPx = ref$IntRef15;
                        this.$hideBottomRowSemantics = z116;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                        if ((i26 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                        Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                        J3 j9 = this.$colors;
                        Function2 function1117 = this.$smallTitle;
                        androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                        float f118 = this.$topTitleAlpha;
                        boolean z117 = this.$hideTopRowSemantics;
                        Function2 function1118 = this.$navigationIcon;
                        Function2 function1119 = this.$actionsRow;
                        Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                        Function2 function11110 = this.$title;
                        androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                        float f119 = this.$bottomTitleAlpha;
                        Ref$IntRef ref$IntRef16 = this.$titleBottomPaddingPx;
                        boolean z118 = this.$hideBottomRowSemantics;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(-483455358);
                        androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                        c0691n4.U(-1323940314);
                        int i27 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function11111 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                            androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function11111);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                        float f1110 = ref$FloatRef3.element;
                        long j = j9.c;
                        long j2 = j9.f9915d;
                        long j10 = j9.f9916e;
                        C0455f c0455f = AbstractC0460k.f8726e;
                        C0456g c0456g = AbstractC0460k.f8723a;
                        AbstractC0625s.f(pVarC, f1110, j, j2, j10, function1117, b12, f118, c0455f, c0456g, 0, z117, function1118, function1119, c0691n4, 905969664, 3078);
                        AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function11110, b13, f119, AbstractC0460k.f8725d, c0456g, ref$IntRef16.element, z118, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                        androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                    }
                };
                k10 = null;
                c0691n = c0691n2;
                AbstractC0550c3.a(pVarF14, null, jN15, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r114), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                pVar3 = pVar2;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                final K3 k1111112 = k10;
                c0699r0S.f10839d = new Function2(function2, b10, f10, function3, b11, function4, oVar, q0Var, j3, f11, f12, k1111112, i3, i10, i11) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$4
                    final /* synthetic */ int $$changed;
                    final /* synthetic */ int $$changed1;
                    final /* synthetic */ int $$default;
                    final /* synthetic */ p051dc.o $actions;
                    final /* synthetic */ J3 $colors;
                    final /* synthetic */ float $maxHeight;
                    final /* synthetic */ Function2 $navigationIcon;
                    final /* synthetic */ float $pinnedHeight;
                    final /* synthetic */ K3 $scrollBehavior;
                    final /* synthetic */ Function2 $smallTitle;
                    final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                    final /* synthetic */ Function2 $title;
                    final /* synthetic */ float $titleBottomPadding;
                    final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                    final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$$changed = i3;
                        this.$$changed1 = i10;
                        this.$$default = i11;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                        AbstractC0625s.e(this.$modifier, this.$title, this.$titleTextStyle, this.$titleBottomPadding, this.$smallTitle, this.$smallTitleTextStyle, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, this.$maxHeight, this.$pinnedHeight, interfaceC0683j2, C0663c.V(this.$$changed | 1), C0663c.V(this.$$changed1), this.$$default);
                    }
                };
            }
        }
        i12 |= 48;
        function5 = function2;
        if ((i11 & 4) != 0) {
            if ((i3 & 384) == 0) {
                if (c0691n2.f(b10)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i12 |= i13;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i3 & 3072) == 0) {
                if (c0691n2.c(f10)) {
                    i14 = 2048;
                } else {
                    i14 = 1024;
                }
                i12 |= i14;
            }
            if ((i11 & 16) != 0) {
                if ((i3 & 24576) == 0) {
                    function6 = function3;
                    if (c0691n2.h(function6)) {
                        i15 = 16384;
                    } else {
                        i15 = 8192;
                    }
                    i12 |= i15;
                }
                if ((i11 & 32) != 0) {
                    i12 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (c0691n2.f(b11)) {
                        i16 = 131072;
                    } else {
                        i16 = DataUtil.SIZE_64K;
                    }
                    i12 |= i16;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (c0691n2.h(function4)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i12 |= i17;
                }
                if ((i11 & 128) != 0) {
                    i12 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (c0691n2.h(oVar)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i12 |= i18;
                }
                if ((i11 & 256) != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (c0691n2.f(q0Var)) {
                            i19 = 67108864;
                        } else {
                            i19 = 33554432;
                        }
                        i12 |= i19;
                    }
                    if ((i11 & 512) != 0) {
                        i12 |= 805306368;
                    } else if ((i3 & 805306368) == 0) {
                        if (c0691n2.f(j3)) {
                            i20 = 536870912;
                        } else {
                            i20 = ClientDefaults.MAX_MSG_SIZE;
                        }
                        i12 |= i20;
                    }
                    if ((i11 & 1024) != 0) {
                        i21 = i10 | 6;
                    } else if ((i10 & 6) == 0) {
                        if (c0691n2.c(f11)) {
                            i22 = 4;
                        } else {
                            i22 = 2;
                        }
                        i21 = i10 | i22;
                    } else {
                        i21 = i10;
                    }
                    i23 = i21;
                    if ((i11 & 2048) != 0) {
                        i24 = i23 | 48;
                    } else if ((i10 & 48) == 0) {
                        i24 = i23 | (c0691n2.c(f12) ? 32 : 16);
                    } else {
                        i24 = i23;
                    }
                    if ((i11 & 4096) != 0) {
                        i24 |= 384;
                    } else if ((i10 & 384) == 0) {
                        i24 |= c0691n2.f(null) ? 256 : 128;
                    }
                    if ((306783379 & i12) != 306783378) {
                        mVar = androidx.compose.ui.m.f11532a;
                        if (i25 != 0) {
                            pVar2 = mVar;
                        }
                        if (Float.compare(f11, f12) <= 0) {
                            throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                        }
                        ref$FloatRef = new Ref$FloatRef();
                        ref$FloatRef2 = new Ref$FloatRef();
                        final Ref$IntRef ref$IntRef16 = new Ref$IntRef();
                        T.b bVar16 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                        ref$FloatRef.element = bVar16.k0(f12);
                        ref$FloatRef2.element = bVar16.k0(f11);
                        ref$IntRef16.element = bVar16.L(f10);
                        c0691n2.U(-1609641260);
                        if ((i24 & 896) == 256) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                        objJ = c0691n2.J();
                        if (zC) {
                            final K3 k1111113 = null;
                            objJ = new p051dc.a(k1111113, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                                final /* synthetic */ Ref$FloatRef $maxHeightPx;
                                final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                                final /* synthetic */ K3 $scrollBehavior;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                    this.$pinnedHeightPx = ref$FloatRef;
                                    this.$maxHeightPx = ref$FloatRef2;
                                }

                                @Override // p051dc.a
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m196invoke();
                                    return kotlin.m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m196invoke() {
                                    float f118 = this.$pinnedHeightPx.element;
                                    float f119 = this.$maxHeightPx.element;
                                }
                            };
                            c0691n2.d0(objJ);
                        } else {
                            final K3 k1111114 = null;
                            objJ = new p051dc.a(k1111114, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                                final /* synthetic */ Ref$FloatRef $maxHeightPx;
                                final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                                final /* synthetic */ K3 $scrollBehavior;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                    this.$pinnedHeightPx = ref$FloatRef;
                                    this.$maxHeightPx = ref$FloatRef2;
                                }

                                @Override // p051dc.a
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m196invoke();
                                    return kotlin.m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m196invoke() {
                                    float f118 = this.$pinnedHeightPx.element;
                                    float f119 = this.$maxHeightPx.element;
                                }
                            };
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        C0663c.g((p051dc.a) objJ, c0691n2);
                        long jN16 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                        final Function2 aVarB16 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                                if ((i26 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                C0456g c0456g = AbstractC0460k.f8724b;
                                androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                                p051dc.o oVar2 = oVar;
                                C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                c0691n4.U(693286680);
                                androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                                c0691n4.U(-1323940314);
                                int i27 = c0691n4.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                                c0691n4.X();
                                if (c0691n4.f10797O) {
                                    c0691n4.l(aVar);
                                } else {
                                    c0691n4.g0();
                                }
                                C0663c.R(c0691n4, hA, C0775g.f11722f);
                                C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function1117 = C0775g.f11723g;
                                if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                    androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function1117);
                                }
                                androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                                oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                                c0691n4.q(false);
                                androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                            }
                        });
                        final float fA16 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                        final float f118 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                        if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        final boolean z117 = !z11;
                        c0691n2.U(-1609639731);
                        c0691n2.q(false);
                        androidx.compose.ui.p pVarF15 = pVar2.f0(mVar);
                        final Function2 function1117 = function5;
                        final Function2 function1118 = function6;
                        final K3 k1111115 = null;
                        ?? r115 = new Function2(ref$FloatRef, j3, function1118, b11, fA16, z11, function4, aVarB16, ref$FloatRef2, k1111115, function1117, b10, f118, ref$IntRef16, z117) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                            final /* synthetic */ Function2 $actionsRow;
                            final /* synthetic */ float $bottomTitleAlpha;
                            final /* synthetic */ J3 $colors;
                            final /* synthetic */ boolean $hideBottomRowSemantics;
                            final /* synthetic */ boolean $hideTopRowSemantics;
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Function2 $navigationIcon;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;
                            final /* synthetic */ Function2 $smallTitle;
                            final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                            final /* synthetic */ Function2 $title;
                            final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                            final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                            final /* synthetic */ float $topTitleAlpha;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                                this.$title = function1117;
                                this.$titleTextStyle = b10;
                                this.$bottomTitleAlpha = f118;
                                this.$titleBottomPaddingPx = ref$IntRef16;
                                this.$hideBottomRowSemantics = z117;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                                if ((i26 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                                Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                                J3 j9 = this.$colors;
                                Function2 function1119 = this.$smallTitle;
                                androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                                float f119 = this.$topTitleAlpha;
                                boolean z118 = this.$hideTopRowSemantics;
                                Function2 function11110 = this.$navigationIcon;
                                Function2 function11111 = this.$actionsRow;
                                Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                                Function2 function11112 = this.$title;
                                androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                                float f1110 = this.$bottomTitleAlpha;
                                Ref$IntRef ref$IntRef17 = this.$titleBottomPaddingPx;
                                boolean z119 = this.$hideBottomRowSemantics;
                                C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                c0691n4.U(-483455358);
                                androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                                c0691n4.U(-1323940314);
                                int i27 = c0691n4.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                                c0691n4.X();
                                if (c0691n4.f10797O) {
                                    c0691n4.l(aVar);
                                } else {
                                    c0691n4.g0();
                                }
                                C0663c.R(c0691n4, hA, C0775g.f11722f);
                                C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function11113 = C0775g.f11723g;
                                if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                    androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function11113);
                                }
                                androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                                androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                                float f1111 = ref$FloatRef3.element;
                                long j = j9.c;
                                long j2 = j9.f9915d;
                                long j10 = j9.f9916e;
                                C0455f c0455f = AbstractC0460k.f8726e;
                                C0456g c0456g = AbstractC0460k.f8723a;
                                AbstractC0625s.f(pVarC, f1111, j, j2, j10, function1119, b12, f119, c0455f, c0456g, 0, z118, function11110, function11111, c0691n4, 905969664, 3078);
                                AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function11112, b13, f1110, AbstractC0460k.f8725d, c0456g, ref$IntRef17.element, z119, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                                androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                            }
                        };
                        k10 = null;
                        c0691n = c0691n2;
                        AbstractC0550c3.a(pVarF15, null, jN16, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r115), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                        pVar3 = pVar2;
                    } else {
                        mVar = androidx.compose.ui.m.f11532a;
                        if (i25 != 0) {
                            pVar2 = mVar;
                        }
                        if (Float.compare(f11, f12) <= 0) {
                            throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                        }
                        ref$FloatRef = new Ref$FloatRef();
                        ref$FloatRef2 = new Ref$FloatRef();
                        final Ref$IntRef ref$IntRef17 = new Ref$IntRef();
                        T.b bVar17 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                        ref$FloatRef.element = bVar17.k0(f12);
                        ref$FloatRef2.element = bVar17.k0(f11);
                        ref$IntRef17.element = bVar17.L(f10);
                        c0691n2.U(-1609641260);
                        if ((i24 & 896) == 256) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                        objJ = c0691n2.J();
                        if (zC) {
                            final K3 k1111116 = null;
                            objJ = new p051dc.a(k1111116, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                                final /* synthetic */ Ref$FloatRef $maxHeightPx;
                                final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                                final /* synthetic */ K3 $scrollBehavior;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                    this.$pinnedHeightPx = ref$FloatRef;
                                    this.$maxHeightPx = ref$FloatRef2;
                                }

                                @Override // p051dc.a
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m196invoke();
                                    return kotlin.m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m196invoke() {
                                    float f119 = this.$pinnedHeightPx.element;
                                    float f1110 = this.$maxHeightPx.element;
                                }
                            };
                            c0691n2.d0(objJ);
                        } else {
                            final K3 k1111117 = null;
                            objJ = new p051dc.a(k1111117, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                                final /* synthetic */ Ref$FloatRef $maxHeightPx;
                                final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                                final /* synthetic */ K3 $scrollBehavior;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                    this.$pinnedHeightPx = ref$FloatRef;
                                    this.$maxHeightPx = ref$FloatRef2;
                                }

                                @Override // p051dc.a
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m196invoke();
                                    return kotlin.m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m196invoke() {
                                    float f119 = this.$pinnedHeightPx.element;
                                    float f1110 = this.$maxHeightPx.element;
                                }
                            };
                            c0691n2.d0(objJ);
                        }
                        c0691n2.q(false);
                        C0663c.g((p051dc.a) objJ, c0691n2);
                        long jN17 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                        final Function2 aVarB17 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                                if ((i26 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                C0456g c0456g = AbstractC0460k.f8724b;
                                androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                                p051dc.o oVar2 = oVar;
                                C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                c0691n4.U(693286680);
                                androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                                c0691n4.U(-1323940314);
                                int i27 = c0691n4.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                                c0691n4.X();
                                if (c0691n4.f10797O) {
                                    c0691n4.l(aVar);
                                } else {
                                    c0691n4.g0();
                                }
                                C0663c.R(c0691n4, hA, C0775g.f11722f);
                                C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function1119 = C0775g.f11723g;
                                if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                    androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function1119);
                                }
                                androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                                oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                                c0691n4.q(false);
                                androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                            }
                        });
                        final float fA17 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                        final float f119 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                        if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        final boolean z118 = !z11;
                        c0691n2.U(-1609639731);
                        c0691n2.q(false);
                        androidx.compose.ui.p pVarF16 = pVar2.f0(mVar);
                        final Function2 function1119 = function5;
                        final Function2 function11110 = function6;
                        final K3 k1111118 = null;
                        ?? r116 = new Function2(ref$FloatRef, j3, function11110, b11, fA17, z11, function4, aVarB17, ref$FloatRef2, k1111118, function1119, b10, f119, ref$IntRef17, z118) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                            final /* synthetic */ Function2 $actionsRow;
                            final /* synthetic */ float $bottomTitleAlpha;
                            final /* synthetic */ J3 $colors;
                            final /* synthetic */ boolean $hideBottomRowSemantics;
                            final /* synthetic */ boolean $hideTopRowSemantics;
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Function2 $navigationIcon;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;
                            final /* synthetic */ Function2 $smallTitle;
                            final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                            final /* synthetic */ Function2 $title;
                            final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                            final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                            final /* synthetic */ float $topTitleAlpha;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                                this.$title = function1119;
                                this.$titleTextStyle = b10;
                                this.$bottomTitleAlpha = f119;
                                this.$titleBottomPaddingPx = ref$IntRef17;
                                this.$hideBottomRowSemantics = z118;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                                if ((i26 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                                Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                                J3 j9 = this.$colors;
                                Function2 function11111 = this.$smallTitle;
                                androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                                float f1110 = this.$topTitleAlpha;
                                boolean z119 = this.$hideTopRowSemantics;
                                Function2 function11112 = this.$navigationIcon;
                                Function2 function11113 = this.$actionsRow;
                                Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                                Function2 function11114 = this.$title;
                                androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                                float f1111 = this.$bottomTitleAlpha;
                                Ref$IntRef ref$IntRef18 = this.$titleBottomPaddingPx;
                                boolean z1110 = this.$hideBottomRowSemantics;
                                C0691n c0691n4 = (C0691n) interfaceC0683j2;
                                c0691n4.U(-483455358);
                                androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                                c0691n4.U(-1323940314);
                                int i27 = c0691n4.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar = C0775g.f11719b;
                                androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                                c0691n4.X();
                                if (c0691n4.f10797O) {
                                    c0691n4.l(aVar);
                                } else {
                                    c0691n4.g0();
                                }
                                C0663c.R(c0691n4, hA, C0775g.f11722f);
                                C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                                Function2 function11115 = C0775g.f11723g;
                                if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                    androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function11115);
                                }
                                androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                                androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                                float f1112 = ref$FloatRef3.element;
                                long j = j9.c;
                                long j2 = j9.f9915d;
                                long j10 = j9.f9916e;
                                C0455f c0455f = AbstractC0460k.f8726e;
                                C0456g c0456g = AbstractC0460k.f8723a;
                                AbstractC0625s.f(pVarC, f1112, j, j2, j10, function11111, b12, f1110, c0455f, c0456g, 0, z119, function11112, function11113, c0691n4, 905969664, 3078);
                                AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function11114, b13, f1111, AbstractC0460k.f8725d, c0456g, ref$IntRef18.element, z1110, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                                androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                            }
                        };
                        k10 = null;
                        c0691n = c0691n2;
                        AbstractC0550c3.a(pVarF16, null, jN17, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r116), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                        pVar3 = pVar2;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        final K3 k1111119 = k10;
                        c0699r0S.f10839d = new Function2(function2, b10, f10, function3, b11, function4, oVar, q0Var, j3, f11, f12, k1111119, i3, i10, i11) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$4
                            final /* synthetic */ int $$changed;
                            final /* synthetic */ int $$changed1;
                            final /* synthetic */ int $$default;
                            final /* synthetic */ p051dc.o $actions;
                            final /* synthetic */ J3 $colors;
                            final /* synthetic */ float $maxHeight;
                            final /* synthetic */ Function2 $navigationIcon;
                            final /* synthetic */ float $pinnedHeight;
                            final /* synthetic */ K3 $scrollBehavior;
                            final /* synthetic */ Function2 $smallTitle;
                            final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                            final /* synthetic */ Function2 $title;
                            final /* synthetic */ float $titleBottomPadding;
                            final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                            final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                                this.$$changed = i3;
                                this.$$changed1 = i10;
                                this.$$default = i11;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                                AbstractC0625s.e(this.$modifier, this.$title, this.$titleTextStyle, this.$titleBottomPadding, this.$smallTitle, this.$smallTitleTextStyle, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, this.$maxHeight, this.$pinnedHeight, interfaceC0683j2, C0663c.V(this.$$changed | 1), C0663c.V(this.$$changed1), this.$$default);
                            }
                        };
                    }
                }
                i12 |= 100663296;
                if ((i11 & 512) != 0) {
                    i12 |= 805306368;
                } else if ((i3 & 805306368) == 0) {
                    if (c0691n2.f(j3)) {
                        i20 = 536870912;
                    } else {
                        i20 = ClientDefaults.MAX_MSG_SIZE;
                    }
                    i12 |= i20;
                }
                if ((i11 & 1024) != 0) {
                    i21 = i10 | 6;
                } else if ((i10 & 6) == 0) {
                    if (c0691n2.c(f11)) {
                        i22 = 4;
                    } else {
                        i22 = 2;
                    }
                    i21 = i10 | i22;
                } else {
                    i21 = i10;
                }
                i23 = i21;
                if ((i11 & 2048) != 0) {
                    i24 = i23 | 48;
                } else if ((i10 & 48) == 0) {
                    i24 = i23 | (c0691n2.c(f12) ? 32 : 16);
                } else {
                    i24 = i23;
                }
                if ((i11 & 4096) != 0) {
                    i24 |= 384;
                } else if ((i10 & 384) == 0) {
                    i24 |= c0691n2.f(null) ? 256 : 128;
                }
                if ((306783379 & i12) != 306783378) {
                    mVar = androidx.compose.ui.m.f11532a;
                    if (i25 != 0) {
                        pVar2 = mVar;
                    }
                    if (Float.compare(f11, f12) <= 0) {
                        throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                    }
                    ref$FloatRef = new Ref$FloatRef();
                    ref$FloatRef2 = new Ref$FloatRef();
                    final Ref$IntRef ref$IntRef18 = new Ref$IntRef();
                    T.b bVar18 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                    ref$FloatRef.element = bVar18.k0(f12);
                    ref$FloatRef2.element = bVar18.k0(f11);
                    ref$IntRef18.element = bVar18.L(f10);
                    c0691n2.U(-1609641260);
                    if ((i24 & 896) == 256) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                    objJ = c0691n2.J();
                    if (zC) {
                        final K3 k11111110 = null;
                        objJ = new p051dc.a(k11111110, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                                this.$pinnedHeightPx = ref$FloatRef;
                                this.$maxHeightPx = ref$FloatRef2;
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m196invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m196invoke() {
                                float f1110 = this.$pinnedHeightPx.element;
                                float f1111 = this.$maxHeightPx.element;
                            }
                        };
                        c0691n2.d0(objJ);
                    } else {
                        final K3 k11111111 = null;
                        objJ = new p051dc.a(k11111111, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                                this.$pinnedHeightPx = ref$FloatRef;
                                this.$maxHeightPx = ref$FloatRef2;
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m196invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m196invoke() {
                                float f1110 = this.$pinnedHeightPx.element;
                                float f1111 = this.$maxHeightPx.element;
                            }
                        };
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    C0663c.g((p051dc.a) objJ, c0691n2);
                    long jN18 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                    final Function2 aVarB18 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0456g c0456g = AbstractC0460k.f8724b;
                            androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(693286680);
                            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                            c0691n4.U(-1323940314);
                            int i27 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function11111 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function11111);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        }
                    });
                    final float fA18 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                    final float f1110 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                    if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    final boolean z119 = !z11;
                    c0691n2.U(-1609639731);
                    c0691n2.q(false);
                    androidx.compose.ui.p pVarF17 = pVar2.f0(mVar);
                    final Function2 function11111 = function5;
                    final Function2 function11112 = function6;
                    final K3 k11111112 = null;
                    ?? r117 = new Function2(ref$FloatRef, j3, function11112, b11, fA18, z11, function4, aVarB18, ref$FloatRef2, k11111112, function11111, b10, f1110, ref$IntRef18, z119) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                        final /* synthetic */ Function2 $actionsRow;
                        final /* synthetic */ float $bottomTitleAlpha;
                        final /* synthetic */ J3 $colors;
                        final /* synthetic */ boolean $hideBottomRowSemantics;
                        final /* synthetic */ boolean $hideTopRowSemantics;
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Function2 $navigationIcon;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;
                        final /* synthetic */ Function2 $smallTitle;
                        final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                        final /* synthetic */ Function2 $title;
                        final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                        final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                        final /* synthetic */ float $topTitleAlpha;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$title = function11111;
                            this.$titleTextStyle = b10;
                            this.$bottomTitleAlpha = f1110;
                            this.$titleBottomPaddingPx = ref$IntRef18;
                            this.$hideBottomRowSemantics = z119;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                            Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                            J3 j9 = this.$colors;
                            Function2 function11113 = this.$smallTitle;
                            androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                            float f1111 = this.$topTitleAlpha;
                            boolean z1110 = this.$hideTopRowSemantics;
                            Function2 function11114 = this.$navigationIcon;
                            Function2 function11115 = this.$actionsRow;
                            Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                            Function2 function11116 = this.$title;
                            androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                            float f1112 = this.$bottomTitleAlpha;
                            Ref$IntRef ref$IntRef19 = this.$titleBottomPaddingPx;
                            boolean z1111 = this.$hideBottomRowSemantics;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(-483455358);
                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                            c0691n4.U(-1323940314);
                            int i27 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function11117 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function11117);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                            float f1113 = ref$FloatRef3.element;
                            long j = j9.c;
                            long j2 = j9.f9915d;
                            long j10 = j9.f9916e;
                            C0455f c0455f = AbstractC0460k.f8726e;
                            C0456g c0456g = AbstractC0460k.f8723a;
                            AbstractC0625s.f(pVarC, f1113, j, j2, j10, function11113, b12, f1111, c0455f, c0456g, 0, z1110, function11114, function11115, c0691n4, 905969664, 3078);
                            AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function11116, b13, f1112, AbstractC0460k.f8725d, c0456g, ref$IntRef19.element, z1111, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                            androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                        }
                    };
                    k10 = null;
                    c0691n = c0691n2;
                    AbstractC0550c3.a(pVarF17, null, jN18, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r117), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                    pVar3 = pVar2;
                } else {
                    mVar = androidx.compose.ui.m.f11532a;
                    if (i25 != 0) {
                        pVar2 = mVar;
                    }
                    if (Float.compare(f11, f12) <= 0) {
                        throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                    }
                    ref$FloatRef = new Ref$FloatRef();
                    ref$FloatRef2 = new Ref$FloatRef();
                    final Ref$IntRef ref$IntRef19 = new Ref$IntRef();
                    T.b bVar19 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                    ref$FloatRef.element = bVar19.k0(f12);
                    ref$FloatRef2.element = bVar19.k0(f11);
                    ref$IntRef19.element = bVar19.L(f10);
                    c0691n2.U(-1609641260);
                    if ((i24 & 896) == 256) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                    objJ = c0691n2.J();
                    if (zC) {
                        final K3 k11111113 = null;
                        objJ = new p051dc.a(k11111113, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                                this.$pinnedHeightPx = ref$FloatRef;
                                this.$maxHeightPx = ref$FloatRef2;
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m196invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m196invoke() {
                                float f1111 = this.$pinnedHeightPx.element;
                                float f1112 = this.$maxHeightPx.element;
                            }
                        };
                        c0691n2.d0(objJ);
                    } else {
                        final K3 k11111114 = null;
                        objJ = new p051dc.a(k11111114, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                                this.$pinnedHeightPx = ref$FloatRef;
                                this.$maxHeightPx = ref$FloatRef2;
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m196invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m196invoke() {
                                float f1111 = this.$pinnedHeightPx.element;
                                float f1112 = this.$maxHeightPx.element;
                            }
                        };
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    C0663c.g((p051dc.a) objJ, c0691n2);
                    long jN19 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                    final Function2 aVarB19 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0456g c0456g = AbstractC0460k.f8724b;
                            androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(693286680);
                            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                            c0691n4.U(-1323940314);
                            int i27 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function11113 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function11113);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        }
                    });
                    final float fA19 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                    final float f1111 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                    if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    final boolean z1110 = !z11;
                    c0691n2.U(-1609639731);
                    c0691n2.q(false);
                    androidx.compose.ui.p pVarF18 = pVar2.f0(mVar);
                    final Function2 function11113 = function5;
                    final Function2 function11114 = function6;
                    final K3 k11111115 = null;
                    ?? r118 = new Function2(ref$FloatRef, j3, function11114, b11, fA19, z11, function4, aVarB19, ref$FloatRef2, k11111115, function11113, b10, f1111, ref$IntRef19, z1110) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                        final /* synthetic */ Function2 $actionsRow;
                        final /* synthetic */ float $bottomTitleAlpha;
                        final /* synthetic */ J3 $colors;
                        final /* synthetic */ boolean $hideBottomRowSemantics;
                        final /* synthetic */ boolean $hideTopRowSemantics;
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Function2 $navigationIcon;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;
                        final /* synthetic */ Function2 $smallTitle;
                        final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                        final /* synthetic */ Function2 $title;
                        final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                        final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                        final /* synthetic */ float $topTitleAlpha;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$title = function11113;
                            this.$titleTextStyle = b10;
                            this.$bottomTitleAlpha = f1111;
                            this.$titleBottomPaddingPx = ref$IntRef19;
                            this.$hideBottomRowSemantics = z1110;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                            Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                            J3 j9 = this.$colors;
                            Function2 function11115 = this.$smallTitle;
                            androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                            float f1112 = this.$topTitleAlpha;
                            boolean z1111 = this.$hideTopRowSemantics;
                            Function2 function11116 = this.$navigationIcon;
                            Function2 function11117 = this.$actionsRow;
                            Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                            Function2 function11118 = this.$title;
                            androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                            float f1113 = this.$bottomTitleAlpha;
                            Ref$IntRef ref$IntRef110 = this.$titleBottomPaddingPx;
                            boolean z1112 = this.$hideBottomRowSemantics;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(-483455358);
                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                            c0691n4.U(-1323940314);
                            int i27 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function11119 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function11119);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                            float f1114 = ref$FloatRef3.element;
                            long j = j9.c;
                            long j2 = j9.f9915d;
                            long j10 = j9.f9916e;
                            C0455f c0455f = AbstractC0460k.f8726e;
                            C0456g c0456g = AbstractC0460k.f8723a;
                            AbstractC0625s.f(pVarC, f1114, j, j2, j10, function11115, b12, f1112, c0455f, c0456g, 0, z1111, function11116, function11117, c0691n4, 905969664, 3078);
                            AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function11118, b13, f1113, AbstractC0460k.f8725d, c0456g, ref$IntRef110.element, z1112, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                            androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                        }
                    };
                    k10 = null;
                    c0691n = c0691n2;
                    AbstractC0550c3.a(pVarF18, null, jN19, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r118), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                    pVar3 = pVar2;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    final K3 k11111116 = k10;
                    c0699r0S.f10839d = new Function2(function2, b10, f10, function3, b11, function4, oVar, q0Var, j3, f11, f12, k11111116, i3, i10, i11) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$4
                        final /* synthetic */ int $$changed;
                        final /* synthetic */ int $$changed1;
                        final /* synthetic */ int $$default;
                        final /* synthetic */ p051dc.o $actions;
                        final /* synthetic */ J3 $colors;
                        final /* synthetic */ float $maxHeight;
                        final /* synthetic */ Function2 $navigationIcon;
                        final /* synthetic */ float $pinnedHeight;
                        final /* synthetic */ K3 $scrollBehavior;
                        final /* synthetic */ Function2 $smallTitle;
                        final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                        final /* synthetic */ Function2 $title;
                        final /* synthetic */ float $titleBottomPadding;
                        final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                        final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$$changed = i3;
                            this.$$changed1 = i10;
                            this.$$default = i11;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            AbstractC0625s.e(this.$modifier, this.$title, this.$titleTextStyle, this.$titleBottomPadding, this.$smallTitle, this.$smallTitleTextStyle, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, this.$maxHeight, this.$pinnedHeight, interfaceC0683j2, C0663c.V(this.$$changed | 1), C0663c.V(this.$$changed1), this.$$default);
                        }
                    };
                }
            }
            i12 |= 24576;
            function6 = function3;
            if ((i11 & 32) != 0) {
                i12 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (c0691n2.f(b11)) {
                    i16 = 131072;
                } else {
                    i16 = DataUtil.SIZE_64K;
                }
                i12 |= i16;
            }
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (c0691n2.h(function4)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i12 |= i17;
            }
            if ((i11 & 128) != 0) {
                i12 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (c0691n2.h(oVar)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i12 |= i18;
            }
            if ((i11 & 256) != 0) {
                if ((i3 & 100663296) == 0) {
                    if (c0691n2.f(q0Var)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i12 |= i19;
                }
                if ((i11 & 512) != 0) {
                    i12 |= 805306368;
                } else if ((i3 & 805306368) == 0) {
                    if (c0691n2.f(j3)) {
                        i20 = 536870912;
                    } else {
                        i20 = ClientDefaults.MAX_MSG_SIZE;
                    }
                    i12 |= i20;
                }
                if ((i11 & 1024) != 0) {
                    i21 = i10 | 6;
                } else if ((i10 & 6) == 0) {
                    if (c0691n2.c(f11)) {
                        i22 = 4;
                    } else {
                        i22 = 2;
                    }
                    i21 = i10 | i22;
                } else {
                    i21 = i10;
                }
                i23 = i21;
                if ((i11 & 2048) != 0) {
                    i24 = i23 | 48;
                } else if ((i10 & 48) == 0) {
                    i24 = i23 | (c0691n2.c(f12) ? 32 : 16);
                } else {
                    i24 = i23;
                }
                if ((i11 & 4096) != 0) {
                    i24 |= 384;
                } else if ((i10 & 384) == 0) {
                    i24 |= c0691n2.f(null) ? 256 : 128;
                }
                if ((306783379 & i12) != 306783378) {
                    mVar = androidx.compose.ui.m.f11532a;
                    if (i25 != 0) {
                        pVar2 = mVar;
                    }
                    if (Float.compare(f11, f12) <= 0) {
                        throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                    }
                    ref$FloatRef = new Ref$FloatRef();
                    ref$FloatRef2 = new Ref$FloatRef();
                    final Ref$IntRef ref$IntRef110 = new Ref$IntRef();
                    T.b bVar110 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                    ref$FloatRef.element = bVar110.k0(f12);
                    ref$FloatRef2.element = bVar110.k0(f11);
                    ref$IntRef110.element = bVar110.L(f10);
                    c0691n2.U(-1609641260);
                    if ((i24 & 896) == 256) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                    objJ = c0691n2.J();
                    if (zC) {
                        final K3 k11111117 = null;
                        objJ = new p051dc.a(k11111117, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                                this.$pinnedHeightPx = ref$FloatRef;
                                this.$maxHeightPx = ref$FloatRef2;
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m196invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m196invoke() {
                                float f1112 = this.$pinnedHeightPx.element;
                                float f1113 = this.$maxHeightPx.element;
                            }
                        };
                        c0691n2.d0(objJ);
                    } else {
                        final K3 k11111118 = null;
                        objJ = new p051dc.a(k11111118, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                                this.$pinnedHeightPx = ref$FloatRef;
                                this.$maxHeightPx = ref$FloatRef2;
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m196invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m196invoke() {
                                float f1112 = this.$pinnedHeightPx.element;
                                float f1113 = this.$maxHeightPx.element;
                            }
                        };
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    C0663c.g((p051dc.a) objJ, c0691n2);
                    long jN110 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                    final Function2 aVarB110 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0456g c0456g = AbstractC0460k.f8724b;
                            androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(693286680);
                            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                            c0691n4.U(-1323940314);
                            int i27 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function11115 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function11115);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        }
                    });
                    final float fA110 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                    final float f1112 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                    if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    final boolean z1111 = !z11;
                    c0691n2.U(-1609639731);
                    c0691n2.q(false);
                    androidx.compose.ui.p pVarF19 = pVar2.f0(mVar);
                    final Function2 function11115 = function5;
                    final Function2 function11116 = function6;
                    final K3 k11111119 = null;
                    ?? r119 = new Function2(ref$FloatRef, j3, function11116, b11, fA110, z11, function4, aVarB110, ref$FloatRef2, k11111119, function11115, b10, f1112, ref$IntRef110, z1111) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                        final /* synthetic */ Function2 $actionsRow;
                        final /* synthetic */ float $bottomTitleAlpha;
                        final /* synthetic */ J3 $colors;
                        final /* synthetic */ boolean $hideBottomRowSemantics;
                        final /* synthetic */ boolean $hideTopRowSemantics;
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Function2 $navigationIcon;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;
                        final /* synthetic */ Function2 $smallTitle;
                        final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                        final /* synthetic */ Function2 $title;
                        final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                        final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                        final /* synthetic */ float $topTitleAlpha;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$title = function11115;
                            this.$titleTextStyle = b10;
                            this.$bottomTitleAlpha = f1112;
                            this.$titleBottomPaddingPx = ref$IntRef110;
                            this.$hideBottomRowSemantics = z1111;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                            Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                            J3 j9 = this.$colors;
                            Function2 function11117 = this.$smallTitle;
                            androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                            float f1113 = this.$topTitleAlpha;
                            boolean z1112 = this.$hideTopRowSemantics;
                            Function2 function11118 = this.$navigationIcon;
                            Function2 function11119 = this.$actionsRow;
                            Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                            Function2 function111110 = this.$title;
                            androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                            float f1114 = this.$bottomTitleAlpha;
                            Ref$IntRef ref$IntRef111 = this.$titleBottomPaddingPx;
                            boolean z1113 = this.$hideBottomRowSemantics;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(-483455358);
                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                            c0691n4.U(-1323940314);
                            int i27 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function111111 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function111111);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                            float f1115 = ref$FloatRef3.element;
                            long j = j9.c;
                            long j2 = j9.f9915d;
                            long j10 = j9.f9916e;
                            C0455f c0455f = AbstractC0460k.f8726e;
                            C0456g c0456g = AbstractC0460k.f8723a;
                            AbstractC0625s.f(pVarC, f1115, j, j2, j10, function11117, b12, f1113, c0455f, c0456g, 0, z1112, function11118, function11119, c0691n4, 905969664, 3078);
                            AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function111110, b13, f1114, AbstractC0460k.f8725d, c0456g, ref$IntRef111.element, z1113, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                            androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                        }
                    };
                    k10 = null;
                    c0691n = c0691n2;
                    AbstractC0550c3.a(pVarF19, null, jN110, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r119), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                    pVar3 = pVar2;
                } else {
                    mVar = androidx.compose.ui.m.f11532a;
                    if (i25 != 0) {
                        pVar2 = mVar;
                    }
                    if (Float.compare(f11, f12) <= 0) {
                        throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                    }
                    ref$FloatRef = new Ref$FloatRef();
                    ref$FloatRef2 = new Ref$FloatRef();
                    final Ref$IntRef ref$IntRef111 = new Ref$IntRef();
                    T.b bVar111 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                    ref$FloatRef.element = bVar111.k0(f12);
                    ref$FloatRef2.element = bVar111.k0(f11);
                    ref$IntRef111.element = bVar111.L(f10);
                    c0691n2.U(-1609641260);
                    if ((i24 & 896) == 256) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                    objJ = c0691n2.J();
                    if (zC) {
                        final K3 k111111110 = null;
                        objJ = new p051dc.a(k111111110, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                                this.$pinnedHeightPx = ref$FloatRef;
                                this.$maxHeightPx = ref$FloatRef2;
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m196invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m196invoke() {
                                float f1113 = this.$pinnedHeightPx.element;
                                float f1114 = this.$maxHeightPx.element;
                            }
                        };
                        c0691n2.d0(objJ);
                    } else {
                        final K3 k111111111 = null;
                        objJ = new p051dc.a(k111111111, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                                this.$pinnedHeightPx = ref$FloatRef;
                                this.$maxHeightPx = ref$FloatRef2;
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m196invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m196invoke() {
                                float f1113 = this.$pinnedHeightPx.element;
                                float f1114 = this.$maxHeightPx.element;
                            }
                        };
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    C0663c.g((p051dc.a) objJ, c0691n2);
                    long jN111 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                    final Function2 aVarB111 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0456g c0456g = AbstractC0460k.f8724b;
                            androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(693286680);
                            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                            c0691n4.U(-1323940314);
                            int i27 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function11117 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function11117);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        }
                    });
                    final float fA111 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                    final float f1113 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                    if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    final boolean z1112 = !z11;
                    c0691n2.U(-1609639731);
                    c0691n2.q(false);
                    androidx.compose.ui.p pVarF110 = pVar2.f0(mVar);
                    final Function2 function11117 = function5;
                    final Function2 function11118 = function6;
                    final K3 k111111112 = null;
                    ?? r1110 = new Function2(ref$FloatRef, j3, function11118, b11, fA111, z11, function4, aVarB111, ref$FloatRef2, k111111112, function11117, b10, f1113, ref$IntRef111, z1112) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                        final /* synthetic */ Function2 $actionsRow;
                        final /* synthetic */ float $bottomTitleAlpha;
                        final /* synthetic */ J3 $colors;
                        final /* synthetic */ boolean $hideBottomRowSemantics;
                        final /* synthetic */ boolean $hideTopRowSemantics;
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Function2 $navigationIcon;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;
                        final /* synthetic */ Function2 $smallTitle;
                        final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                        final /* synthetic */ Function2 $title;
                        final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                        final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                        final /* synthetic */ float $topTitleAlpha;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$title = function11117;
                            this.$titleTextStyle = b10;
                            this.$bottomTitleAlpha = f1113;
                            this.$titleBottomPaddingPx = ref$IntRef111;
                            this.$hideBottomRowSemantics = z1112;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                            Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                            J3 j9 = this.$colors;
                            Function2 function11119 = this.$smallTitle;
                            androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                            float f1114 = this.$topTitleAlpha;
                            boolean z1113 = this.$hideTopRowSemantics;
                            Function2 function111110 = this.$navigationIcon;
                            Function2 function111111 = this.$actionsRow;
                            Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                            Function2 function111112 = this.$title;
                            androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                            float f1115 = this.$bottomTitleAlpha;
                            Ref$IntRef ref$IntRef112 = this.$titleBottomPaddingPx;
                            boolean z1114 = this.$hideBottomRowSemantics;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(-483455358);
                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                            c0691n4.U(-1323940314);
                            int i27 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function111113 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function111113);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                            float f1116 = ref$FloatRef3.element;
                            long j = j9.c;
                            long j2 = j9.f9915d;
                            long j10 = j9.f9916e;
                            C0455f c0455f = AbstractC0460k.f8726e;
                            C0456g c0456g = AbstractC0460k.f8723a;
                            AbstractC0625s.f(pVarC, f1116, j, j2, j10, function11119, b12, f1114, c0455f, c0456g, 0, z1113, function111110, function111111, c0691n4, 905969664, 3078);
                            AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function111112, b13, f1115, AbstractC0460k.f8725d, c0456g, ref$IntRef112.element, z1114, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                            androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                        }
                    };
                    k10 = null;
                    c0691n = c0691n2;
                    AbstractC0550c3.a(pVarF110, null, jN111, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r1110), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                    pVar3 = pVar2;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    final K3 k111111113 = k10;
                    c0699r0S.f10839d = new Function2(function2, b10, f10, function3, b11, function4, oVar, q0Var, j3, f11, f12, k111111113, i3, i10, i11) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$4
                        final /* synthetic */ int $$changed;
                        final /* synthetic */ int $$changed1;
                        final /* synthetic */ int $$default;
                        final /* synthetic */ p051dc.o $actions;
                        final /* synthetic */ J3 $colors;
                        final /* synthetic */ float $maxHeight;
                        final /* synthetic */ Function2 $navigationIcon;
                        final /* synthetic */ float $pinnedHeight;
                        final /* synthetic */ K3 $scrollBehavior;
                        final /* synthetic */ Function2 $smallTitle;
                        final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                        final /* synthetic */ Function2 $title;
                        final /* synthetic */ float $titleBottomPadding;
                        final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                        final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$$changed = i3;
                            this.$$changed1 = i10;
                            this.$$default = i11;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            AbstractC0625s.e(this.$modifier, this.$title, this.$titleTextStyle, this.$titleBottomPadding, this.$smallTitle, this.$smallTitleTextStyle, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, this.$maxHeight, this.$pinnedHeight, interfaceC0683j2, C0663c.V(this.$$changed | 1), C0663c.V(this.$$changed1), this.$$default);
                        }
                    };
                }
            }
            i12 |= 100663296;
            if ((i11 & 512) != 0) {
                i12 |= 805306368;
            } else if ((i3 & 805306368) == 0) {
                if (c0691n2.f(j3)) {
                    i20 = 536870912;
                } else {
                    i20 = ClientDefaults.MAX_MSG_SIZE;
                }
                i12 |= i20;
            }
            if ((i11 & 1024) != 0) {
                i21 = i10 | 6;
            } else if ((i10 & 6) == 0) {
                if (c0691n2.c(f11)) {
                    i22 = 4;
                } else {
                    i22 = 2;
                }
                i21 = i10 | i22;
            } else {
                i21 = i10;
            }
            i23 = i21;
            if ((i11 & 2048) != 0) {
                i24 = i23 | 48;
            } else if ((i10 & 48) == 0) {
                i24 = i23 | (c0691n2.c(f12) ? 32 : 16);
            } else {
                i24 = i23;
            }
            if ((i11 & 4096) != 0) {
                i24 |= 384;
            } else if ((i10 & 384) == 0) {
                i24 |= c0691n2.f(null) ? 256 : 128;
            }
            if ((306783379 & i12) != 306783378) {
                mVar = androidx.compose.ui.m.f11532a;
                if (i25 != 0) {
                    pVar2 = mVar;
                }
                if (Float.compare(f11, f12) <= 0) {
                    throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                }
                ref$FloatRef = new Ref$FloatRef();
                ref$FloatRef2 = new Ref$FloatRef();
                final Ref$IntRef ref$IntRef112 = new Ref$IntRef();
                T.b bVar112 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                ref$FloatRef.element = bVar112.k0(f12);
                ref$FloatRef2.element = bVar112.k0(f11);
                ref$IntRef112.element = bVar112.L(f10);
                c0691n2.U(-1609641260);
                if ((i24 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                objJ = c0691n2.J();
                if (zC) {
                    final K3 k111111114 = null;
                    objJ = new p051dc.a(k111111114, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                            this.$pinnedHeightPx = ref$FloatRef;
                            this.$maxHeightPx = ref$FloatRef2;
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m196invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m196invoke() {
                            float f1114 = this.$pinnedHeightPx.element;
                            float f1115 = this.$maxHeightPx.element;
                        }
                    };
                    c0691n2.d0(objJ);
                } else {
                    final K3 k111111115 = null;
                    objJ = new p051dc.a(k111111115, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                            this.$pinnedHeightPx = ref$FloatRef;
                            this.$maxHeightPx = ref$FloatRef2;
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m196invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m196invoke() {
                            float f1114 = this.$pinnedHeightPx.element;
                            float f1115 = this.$maxHeightPx.element;
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                C0663c.g((p051dc.a) objJ, c0691n2);
                long jN112 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                final Function2 aVarB112 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                        if ((i26 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        C0456g c0456g = AbstractC0460k.f8724b;
                        androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(693286680);
                        androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                        c0691n4.U(-1323940314);
                        int i27 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function11119 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                            androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function11119);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                        c0691n4.q(false);
                        androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                    }
                });
                final float fA112 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                final float f1114 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                final boolean z1113 = !z11;
                c0691n2.U(-1609639731);
                c0691n2.q(false);
                androidx.compose.ui.p pVarF111 = pVar2.f0(mVar);
                final Function2 function11119 = function5;
                final Function2 function111110 = function6;
                final K3 k111111116 = null;
                ?? r1111 = new Function2(ref$FloatRef, j3, function111110, b11, fA112, z11, function4, aVarB112, ref$FloatRef2, k111111116, function11119, b10, f1114, ref$IntRef112, z1113) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                    final /* synthetic */ Function2 $actionsRow;
                    final /* synthetic */ float $bottomTitleAlpha;
                    final /* synthetic */ J3 $colors;
                    final /* synthetic */ boolean $hideBottomRowSemantics;
                    final /* synthetic */ boolean $hideTopRowSemantics;
                    final /* synthetic */ Ref$FloatRef $maxHeightPx;
                    final /* synthetic */ Function2 $navigationIcon;
                    final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                    final /* synthetic */ K3 $scrollBehavior;
                    final /* synthetic */ Function2 $smallTitle;
                    final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                    final /* synthetic */ Function2 $title;
                    final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                    final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                    final /* synthetic */ float $topTitleAlpha;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$title = function11119;
                        this.$titleTextStyle = b10;
                        this.$bottomTitleAlpha = f1114;
                        this.$titleBottomPaddingPx = ref$IntRef112;
                        this.$hideBottomRowSemantics = z1113;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                        if ((i26 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                        Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                        J3 j9 = this.$colors;
                        Function2 function111111 = this.$smallTitle;
                        androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                        float f1115 = this.$topTitleAlpha;
                        boolean z1114 = this.$hideTopRowSemantics;
                        Function2 function111112 = this.$navigationIcon;
                        Function2 function111113 = this.$actionsRow;
                        Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                        Function2 function111114 = this.$title;
                        androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                        float f1116 = this.$bottomTitleAlpha;
                        Ref$IntRef ref$IntRef113 = this.$titleBottomPaddingPx;
                        boolean z1115 = this.$hideBottomRowSemantics;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(-483455358);
                        androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                        c0691n4.U(-1323940314);
                        int i27 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function111115 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                            androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function111115);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                        float f1117 = ref$FloatRef3.element;
                        long j = j9.c;
                        long j2 = j9.f9915d;
                        long j10 = j9.f9916e;
                        C0455f c0455f = AbstractC0460k.f8726e;
                        C0456g c0456g = AbstractC0460k.f8723a;
                        AbstractC0625s.f(pVarC, f1117, j, j2, j10, function111111, b12, f1115, c0455f, c0456g, 0, z1114, function111112, function111113, c0691n4, 905969664, 3078);
                        AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function111114, b13, f1116, AbstractC0460k.f8725d, c0456g, ref$IntRef113.element, z1115, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                        androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                    }
                };
                k10 = null;
                c0691n = c0691n2;
                AbstractC0550c3.a(pVarF111, null, jN112, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r1111), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                pVar3 = pVar2;
            } else {
                mVar = androidx.compose.ui.m.f11532a;
                if (i25 != 0) {
                    pVar2 = mVar;
                }
                if (Float.compare(f11, f12) <= 0) {
                    throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                }
                ref$FloatRef = new Ref$FloatRef();
                ref$FloatRef2 = new Ref$FloatRef();
                final Ref$IntRef ref$IntRef113 = new Ref$IntRef();
                T.b bVar113 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                ref$FloatRef.element = bVar113.k0(f12);
                ref$FloatRef2.element = bVar113.k0(f11);
                ref$IntRef113.element = bVar113.L(f10);
                c0691n2.U(-1609641260);
                if ((i24 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                objJ = c0691n2.J();
                if (zC) {
                    final K3 k111111117 = null;
                    objJ = new p051dc.a(k111111117, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                            this.$pinnedHeightPx = ref$FloatRef;
                            this.$maxHeightPx = ref$FloatRef2;
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m196invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m196invoke() {
                            float f1115 = this.$pinnedHeightPx.element;
                            float f1116 = this.$maxHeightPx.element;
                        }
                    };
                    c0691n2.d0(objJ);
                } else {
                    final K3 k111111118 = null;
                    objJ = new p051dc.a(k111111118, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                            this.$pinnedHeightPx = ref$FloatRef;
                            this.$maxHeightPx = ref$FloatRef2;
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m196invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m196invoke() {
                            float f1115 = this.$pinnedHeightPx.element;
                            float f1116 = this.$maxHeightPx.element;
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                C0663c.g((p051dc.a) objJ, c0691n2);
                long jN113 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                final Function2 aVarB113 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                        if ((i26 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        C0456g c0456g = AbstractC0460k.f8724b;
                        androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(693286680);
                        androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                        c0691n4.U(-1323940314);
                        int i27 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function111111 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                            androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function111111);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                        c0691n4.q(false);
                        androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                    }
                });
                final float fA113 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                final float f1115 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                final boolean z1114 = !z11;
                c0691n2.U(-1609639731);
                c0691n2.q(false);
                androidx.compose.ui.p pVarF112 = pVar2.f0(mVar);
                final Function2 function111111 = function5;
                final Function2 function111112 = function6;
                final K3 k111111119 = null;
                ?? r1112 = new Function2(ref$FloatRef, j3, function111112, b11, fA113, z11, function4, aVarB113, ref$FloatRef2, k111111119, function111111, b10, f1115, ref$IntRef113, z1114) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                    final /* synthetic */ Function2 $actionsRow;
                    final /* synthetic */ float $bottomTitleAlpha;
                    final /* synthetic */ J3 $colors;
                    final /* synthetic */ boolean $hideBottomRowSemantics;
                    final /* synthetic */ boolean $hideTopRowSemantics;
                    final /* synthetic */ Ref$FloatRef $maxHeightPx;
                    final /* synthetic */ Function2 $navigationIcon;
                    final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                    final /* synthetic */ K3 $scrollBehavior;
                    final /* synthetic */ Function2 $smallTitle;
                    final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                    final /* synthetic */ Function2 $title;
                    final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                    final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                    final /* synthetic */ float $topTitleAlpha;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$title = function111111;
                        this.$titleTextStyle = b10;
                        this.$bottomTitleAlpha = f1115;
                        this.$titleBottomPaddingPx = ref$IntRef113;
                        this.$hideBottomRowSemantics = z1114;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                        if ((i26 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                        Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                        J3 j9 = this.$colors;
                        Function2 function111113 = this.$smallTitle;
                        androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                        float f1116 = this.$topTitleAlpha;
                        boolean z1115 = this.$hideTopRowSemantics;
                        Function2 function111114 = this.$navigationIcon;
                        Function2 function111115 = this.$actionsRow;
                        Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                        Function2 function111116 = this.$title;
                        androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                        float f1117 = this.$bottomTitleAlpha;
                        Ref$IntRef ref$IntRef114 = this.$titleBottomPaddingPx;
                        boolean z1116 = this.$hideBottomRowSemantics;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(-483455358);
                        androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                        c0691n4.U(-1323940314);
                        int i27 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function111117 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                            androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function111117);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                        float f1118 = ref$FloatRef3.element;
                        long j = j9.c;
                        long j2 = j9.f9915d;
                        long j10 = j9.f9916e;
                        C0455f c0455f = AbstractC0460k.f8726e;
                        C0456g c0456g = AbstractC0460k.f8723a;
                        AbstractC0625s.f(pVarC, f1118, j, j2, j10, function111113, b12, f1116, c0455f, c0456g, 0, z1115, function111114, function111115, c0691n4, 905969664, 3078);
                        AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function111116, b13, f1117, AbstractC0460k.f8725d, c0456g, ref$IntRef114.element, z1116, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                        androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                    }
                };
                k10 = null;
                c0691n = c0691n2;
                AbstractC0550c3.a(pVarF112, null, jN113, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r1112), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                pVar3 = pVar2;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                final K3 k1111111110 = k10;
                c0699r0S.f10839d = new Function2(function2, b10, f10, function3, b11, function4, oVar, q0Var, j3, f11, f12, k1111111110, i3, i10, i11) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$4
                    final /* synthetic */ int $$changed;
                    final /* synthetic */ int $$changed1;
                    final /* synthetic */ int $$default;
                    final /* synthetic */ p051dc.o $actions;
                    final /* synthetic */ J3 $colors;
                    final /* synthetic */ float $maxHeight;
                    final /* synthetic */ Function2 $navigationIcon;
                    final /* synthetic */ float $pinnedHeight;
                    final /* synthetic */ K3 $scrollBehavior;
                    final /* synthetic */ Function2 $smallTitle;
                    final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                    final /* synthetic */ Function2 $title;
                    final /* synthetic */ float $titleBottomPadding;
                    final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                    final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$$changed = i3;
                        this.$$changed1 = i10;
                        this.$$default = i11;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                        AbstractC0625s.e(this.$modifier, this.$title, this.$titleTextStyle, this.$titleBottomPadding, this.$smallTitle, this.$smallTitleTextStyle, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, this.$maxHeight, this.$pinnedHeight, interfaceC0683j2, C0663c.V(this.$$changed | 1), C0663c.V(this.$$changed1), this.$$default);
                    }
                };
            }
        }
        i12 |= 384;
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i3 & 3072) == 0) {
            if (c0691n2.c(f10)) {
                i14 = 2048;
            } else {
                i14 = 1024;
            }
            i12 |= i14;
        }
        if ((i11 & 16) != 0) {
            if ((i3 & 24576) == 0) {
                function6 = function3;
                if (c0691n2.h(function6)) {
                    i15 = 16384;
                } else {
                    i15 = 8192;
                }
                i12 |= i15;
            }
            if ((i11 & 32) != 0) {
                i12 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (c0691n2.f(b11)) {
                    i16 = 131072;
                } else {
                    i16 = DataUtil.SIZE_64K;
                }
                i12 |= i16;
            }
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (c0691n2.h(function4)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i12 |= i17;
            }
            if ((i11 & 128) != 0) {
                i12 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (c0691n2.h(oVar)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i12 |= i18;
            }
            if ((i11 & 256) != 0) {
                if ((i3 & 100663296) == 0) {
                    if (c0691n2.f(q0Var)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i12 |= i19;
                }
                if ((i11 & 512) != 0) {
                    i12 |= 805306368;
                } else if ((i3 & 805306368) == 0) {
                    if (c0691n2.f(j3)) {
                        i20 = 536870912;
                    } else {
                        i20 = ClientDefaults.MAX_MSG_SIZE;
                    }
                    i12 |= i20;
                }
                if ((i11 & 1024) != 0) {
                    i21 = i10 | 6;
                } else if ((i10 & 6) == 0) {
                    if (c0691n2.c(f11)) {
                        i22 = 4;
                    } else {
                        i22 = 2;
                    }
                    i21 = i10 | i22;
                } else {
                    i21 = i10;
                }
                i23 = i21;
                if ((i11 & 2048) != 0) {
                    i24 = i23 | 48;
                } else if ((i10 & 48) == 0) {
                    i24 = i23 | (c0691n2.c(f12) ? 32 : 16);
                } else {
                    i24 = i23;
                }
                if ((i11 & 4096) != 0) {
                    i24 |= 384;
                } else if ((i10 & 384) == 0) {
                    i24 |= c0691n2.f(null) ? 256 : 128;
                }
                if ((306783379 & i12) != 306783378) {
                    mVar = androidx.compose.ui.m.f11532a;
                    if (i25 != 0) {
                        pVar2 = mVar;
                    }
                    if (Float.compare(f11, f12) <= 0) {
                        throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                    }
                    ref$FloatRef = new Ref$FloatRef();
                    ref$FloatRef2 = new Ref$FloatRef();
                    final Ref$IntRef ref$IntRef114 = new Ref$IntRef();
                    T.b bVar114 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                    ref$FloatRef.element = bVar114.k0(f12);
                    ref$FloatRef2.element = bVar114.k0(f11);
                    ref$IntRef114.element = bVar114.L(f10);
                    c0691n2.U(-1609641260);
                    if ((i24 & 896) == 256) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                    objJ = c0691n2.J();
                    if (zC) {
                        final K3 k1111111111 = null;
                        objJ = new p051dc.a(k1111111111, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                                this.$pinnedHeightPx = ref$FloatRef;
                                this.$maxHeightPx = ref$FloatRef2;
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m196invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m196invoke() {
                                float f1116 = this.$pinnedHeightPx.element;
                                float f1117 = this.$maxHeightPx.element;
                            }
                        };
                        c0691n2.d0(objJ);
                    } else {
                        final K3 k1111111112 = null;
                        objJ = new p051dc.a(k1111111112, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                                this.$pinnedHeightPx = ref$FloatRef;
                                this.$maxHeightPx = ref$FloatRef2;
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m196invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m196invoke() {
                                float f1116 = this.$pinnedHeightPx.element;
                                float f1117 = this.$maxHeightPx.element;
                            }
                        };
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    C0663c.g((p051dc.a) objJ, c0691n2);
                    long jN114 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                    final Function2 aVarB114 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0456g c0456g = AbstractC0460k.f8724b;
                            androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(693286680);
                            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                            c0691n4.U(-1323940314);
                            int i27 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function111113 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function111113);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        }
                    });
                    final float fA114 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                    final float f1116 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                    if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    final boolean z1115 = !z11;
                    c0691n2.U(-1609639731);
                    c0691n2.q(false);
                    androidx.compose.ui.p pVarF113 = pVar2.f0(mVar);
                    final Function2 function111113 = function5;
                    final Function2 function111114 = function6;
                    final K3 k1111111113 = null;
                    ?? r1113 = new Function2(ref$FloatRef, j3, function111114, b11, fA114, z11, function4, aVarB114, ref$FloatRef2, k1111111113, function111113, b10, f1116, ref$IntRef114, z1115) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                        final /* synthetic */ Function2 $actionsRow;
                        final /* synthetic */ float $bottomTitleAlpha;
                        final /* synthetic */ J3 $colors;
                        final /* synthetic */ boolean $hideBottomRowSemantics;
                        final /* synthetic */ boolean $hideTopRowSemantics;
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Function2 $navigationIcon;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;
                        final /* synthetic */ Function2 $smallTitle;
                        final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                        final /* synthetic */ Function2 $title;
                        final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                        final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                        final /* synthetic */ float $topTitleAlpha;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$title = function111113;
                            this.$titleTextStyle = b10;
                            this.$bottomTitleAlpha = f1116;
                            this.$titleBottomPaddingPx = ref$IntRef114;
                            this.$hideBottomRowSemantics = z1115;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                            Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                            J3 j9 = this.$colors;
                            Function2 function111115 = this.$smallTitle;
                            androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                            float f1117 = this.$topTitleAlpha;
                            boolean z1116 = this.$hideTopRowSemantics;
                            Function2 function111116 = this.$navigationIcon;
                            Function2 function111117 = this.$actionsRow;
                            Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                            Function2 function111118 = this.$title;
                            androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                            float f1118 = this.$bottomTitleAlpha;
                            Ref$IntRef ref$IntRef115 = this.$titleBottomPaddingPx;
                            boolean z1117 = this.$hideBottomRowSemantics;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(-483455358);
                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                            c0691n4.U(-1323940314);
                            int i27 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function111119 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function111119);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                            float f1119 = ref$FloatRef3.element;
                            long j = j9.c;
                            long j2 = j9.f9915d;
                            long j10 = j9.f9916e;
                            C0455f c0455f = AbstractC0460k.f8726e;
                            C0456g c0456g = AbstractC0460k.f8723a;
                            AbstractC0625s.f(pVarC, f1119, j, j2, j10, function111115, b12, f1117, c0455f, c0456g, 0, z1116, function111116, function111117, c0691n4, 905969664, 3078);
                            AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function111118, b13, f1118, AbstractC0460k.f8725d, c0456g, ref$IntRef115.element, z1117, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                            androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                        }
                    };
                    k10 = null;
                    c0691n = c0691n2;
                    AbstractC0550c3.a(pVarF113, null, jN114, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r1113), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                    pVar3 = pVar2;
                } else {
                    mVar = androidx.compose.ui.m.f11532a;
                    if (i25 != 0) {
                        pVar2 = mVar;
                    }
                    if (Float.compare(f11, f12) <= 0) {
                        throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                    }
                    ref$FloatRef = new Ref$FloatRef();
                    ref$FloatRef2 = new Ref$FloatRef();
                    final Ref$IntRef ref$IntRef115 = new Ref$IntRef();
                    T.b bVar115 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                    ref$FloatRef.element = bVar115.k0(f12);
                    ref$FloatRef2.element = bVar115.k0(f11);
                    ref$IntRef115.element = bVar115.L(f10);
                    c0691n2.U(-1609641260);
                    if ((i24 & 896) == 256) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                    objJ = c0691n2.J();
                    if (zC) {
                        final K3 k1111111114 = null;
                        objJ = new p051dc.a(k1111111114, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                                this.$pinnedHeightPx = ref$FloatRef;
                                this.$maxHeightPx = ref$FloatRef2;
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m196invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m196invoke() {
                                float f1117 = this.$pinnedHeightPx.element;
                                float f1118 = this.$maxHeightPx.element;
                            }
                        };
                        c0691n2.d0(objJ);
                    } else {
                        final K3 k1111111115 = null;
                        objJ = new p051dc.a(k1111111115, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                            final /* synthetic */ Ref$FloatRef $maxHeightPx;
                            final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                            final /* synthetic */ K3 $scrollBehavior;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                                this.$pinnedHeightPx = ref$FloatRef;
                                this.$maxHeightPx = ref$FloatRef2;
                            }

                            @Override // p051dc.a
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m196invoke();
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m196invoke() {
                                float f1117 = this.$pinnedHeightPx.element;
                                float f1118 = this.$maxHeightPx.element;
                            }
                        };
                        c0691n2.d0(objJ);
                    }
                    c0691n2.q(false);
                    C0663c.g((p051dc.a) objJ, c0691n2);
                    long jN115 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                    final Function2 aVarB115 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0456g c0456g = AbstractC0460k.f8724b;
                            androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                            p051dc.o oVar2 = oVar;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(693286680);
                            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                            c0691n4.U(-1323940314);
                            int i27 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function111115 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function111115);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                            c0691n4.q(false);
                            androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                        }
                    });
                    final float fA115 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                    final float f1117 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                    if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    final boolean z1116 = !z11;
                    c0691n2.U(-1609639731);
                    c0691n2.q(false);
                    androidx.compose.ui.p pVarF114 = pVar2.f0(mVar);
                    final Function2 function111115 = function5;
                    final Function2 function111116 = function6;
                    final K3 k1111111116 = null;
                    ?? r1114 = new Function2(ref$FloatRef, j3, function111116, b11, fA115, z11, function4, aVarB115, ref$FloatRef2, k1111111116, function111115, b10, f1117, ref$IntRef115, z1116) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                        final /* synthetic */ Function2 $actionsRow;
                        final /* synthetic */ float $bottomTitleAlpha;
                        final /* synthetic */ J3 $colors;
                        final /* synthetic */ boolean $hideBottomRowSemantics;
                        final /* synthetic */ boolean $hideTopRowSemantics;
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Function2 $navigationIcon;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;
                        final /* synthetic */ Function2 $smallTitle;
                        final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                        final /* synthetic */ Function2 $title;
                        final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                        final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                        final /* synthetic */ float $topTitleAlpha;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$title = function111115;
                            this.$titleTextStyle = b10;
                            this.$bottomTitleAlpha = f1117;
                            this.$titleBottomPaddingPx = ref$IntRef115;
                            this.$hideBottomRowSemantics = z1116;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            if ((i26 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                            Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                            J3 j9 = this.$colors;
                            Function2 function111117 = this.$smallTitle;
                            androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                            float f1118 = this.$topTitleAlpha;
                            boolean z1117 = this.$hideTopRowSemantics;
                            Function2 function111118 = this.$navigationIcon;
                            Function2 function111119 = this.$actionsRow;
                            Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                            Function2 function1111110 = this.$title;
                            androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                            float f1119 = this.$bottomTitleAlpha;
                            Ref$IntRef ref$IntRef116 = this.$titleBottomPaddingPx;
                            boolean z1118 = this.$hideBottomRowSemantics;
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(-483455358);
                            androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                            c0691n4.U(-1323940314);
                            int i27 = c0691n4.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar = C0775g.f11719b;
                            androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                            c0691n4.X();
                            if (c0691n4.f10797O) {
                                c0691n4.l(aVar);
                            } else {
                                c0691n4.g0();
                            }
                            C0663c.R(c0691n4, hA, C0775g.f11722f);
                            C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                            Function2 function1111111 = C0775g.f11723g;
                            if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                                androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function1111111);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                            androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                            float f11110 = ref$FloatRef3.element;
                            long j = j9.c;
                            long j2 = j9.f9915d;
                            long j10 = j9.f9916e;
                            C0455f c0455f = AbstractC0460k.f8726e;
                            C0456g c0456g = AbstractC0460k.f8723a;
                            AbstractC0625s.f(pVarC, f11110, j, j2, j10, function111117, b12, f1118, c0455f, c0456g, 0, z1117, function111118, function111119, c0691n4, 905969664, 3078);
                            AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function1111110, b13, f1119, AbstractC0460k.f8725d, c0456g, ref$IntRef116.element, z1118, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                            androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                        }
                    };
                    k10 = null;
                    c0691n = c0691n2;
                    AbstractC0550c3.a(pVarF114, null, jN115, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r1114), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                    pVar3 = pVar2;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    final K3 k1111111117 = k10;
                    c0699r0S.f10839d = new Function2(function2, b10, f10, function3, b11, function4, oVar, q0Var, j3, f11, f12, k1111111117, i3, i10, i11) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$4
                        final /* synthetic */ int $$changed;
                        final /* synthetic */ int $$changed1;
                        final /* synthetic */ int $$default;
                        final /* synthetic */ p051dc.o $actions;
                        final /* synthetic */ J3 $colors;
                        final /* synthetic */ float $maxHeight;
                        final /* synthetic */ Function2 $navigationIcon;
                        final /* synthetic */ float $pinnedHeight;
                        final /* synthetic */ K3 $scrollBehavior;
                        final /* synthetic */ Function2 $smallTitle;
                        final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                        final /* synthetic */ Function2 $title;
                        final /* synthetic */ float $titleBottomPadding;
                        final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                        final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                            this.$$changed = i3;
                            this.$$changed1 = i10;
                            this.$$default = i11;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                            AbstractC0625s.e(this.$modifier, this.$title, this.$titleTextStyle, this.$titleBottomPadding, this.$smallTitle, this.$smallTitleTextStyle, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, this.$maxHeight, this.$pinnedHeight, interfaceC0683j2, C0663c.V(this.$$changed | 1), C0663c.V(this.$$changed1), this.$$default);
                        }
                    };
                }
            }
            i12 |= 100663296;
            if ((i11 & 512) != 0) {
                i12 |= 805306368;
            } else if ((i3 & 805306368) == 0) {
                if (c0691n2.f(j3)) {
                    i20 = 536870912;
                } else {
                    i20 = ClientDefaults.MAX_MSG_SIZE;
                }
                i12 |= i20;
            }
            if ((i11 & 1024) != 0) {
                i21 = i10 | 6;
            } else if ((i10 & 6) == 0) {
                if (c0691n2.c(f11)) {
                    i22 = 4;
                } else {
                    i22 = 2;
                }
                i21 = i10 | i22;
            } else {
                i21 = i10;
            }
            i23 = i21;
            if ((i11 & 2048) != 0) {
                i24 = i23 | 48;
            } else if ((i10 & 48) == 0) {
                i24 = i23 | (c0691n2.c(f12) ? 32 : 16);
            } else {
                i24 = i23;
            }
            if ((i11 & 4096) != 0) {
                i24 |= 384;
            } else if ((i10 & 384) == 0) {
                i24 |= c0691n2.f(null) ? 256 : 128;
            }
            if ((306783379 & i12) != 306783378) {
                mVar = androidx.compose.ui.m.f11532a;
                if (i25 != 0) {
                    pVar2 = mVar;
                }
                if (Float.compare(f11, f12) <= 0) {
                    throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                }
                ref$FloatRef = new Ref$FloatRef();
                ref$FloatRef2 = new Ref$FloatRef();
                final Ref$IntRef ref$IntRef116 = new Ref$IntRef();
                T.b bVar116 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                ref$FloatRef.element = bVar116.k0(f12);
                ref$FloatRef2.element = bVar116.k0(f11);
                ref$IntRef116.element = bVar116.L(f10);
                c0691n2.U(-1609641260);
                if ((i24 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                objJ = c0691n2.J();
                if (zC) {
                    final K3 k1111111118 = null;
                    objJ = new p051dc.a(k1111111118, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                            this.$pinnedHeightPx = ref$FloatRef;
                            this.$maxHeightPx = ref$FloatRef2;
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m196invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m196invoke() {
                            float f1118 = this.$pinnedHeightPx.element;
                            float f1119 = this.$maxHeightPx.element;
                        }
                    };
                    c0691n2.d0(objJ);
                } else {
                    final K3 k1111111119 = null;
                    objJ = new p051dc.a(k1111111119, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                            this.$pinnedHeightPx = ref$FloatRef;
                            this.$maxHeightPx = ref$FloatRef2;
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m196invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m196invoke() {
                            float f1118 = this.$pinnedHeightPx.element;
                            float f1119 = this.$maxHeightPx.element;
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                C0663c.g((p051dc.a) objJ, c0691n2);
                long jN116 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                final Function2 aVarB116 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                        if ((i26 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        C0456g c0456g = AbstractC0460k.f8724b;
                        androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(693286680);
                        androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                        c0691n4.U(-1323940314);
                        int i27 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function111117 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                            androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function111117);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                        c0691n4.q(false);
                        androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                    }
                });
                final float fA116 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                final float f1118 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                final boolean z1117 = !z11;
                c0691n2.U(-1609639731);
                c0691n2.q(false);
                androidx.compose.ui.p pVarF115 = pVar2.f0(mVar);
                final Function2 function111117 = function5;
                final Function2 function111118 = function6;
                final K3 k11111111110 = null;
                ?? r1115 = new Function2(ref$FloatRef, j3, function111118, b11, fA116, z11, function4, aVarB116, ref$FloatRef2, k11111111110, function111117, b10, f1118, ref$IntRef116, z1117) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                    final /* synthetic */ Function2 $actionsRow;
                    final /* synthetic */ float $bottomTitleAlpha;
                    final /* synthetic */ J3 $colors;
                    final /* synthetic */ boolean $hideBottomRowSemantics;
                    final /* synthetic */ boolean $hideTopRowSemantics;
                    final /* synthetic */ Ref$FloatRef $maxHeightPx;
                    final /* synthetic */ Function2 $navigationIcon;
                    final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                    final /* synthetic */ K3 $scrollBehavior;
                    final /* synthetic */ Function2 $smallTitle;
                    final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                    final /* synthetic */ Function2 $title;
                    final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                    final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                    final /* synthetic */ float $topTitleAlpha;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$title = function111117;
                        this.$titleTextStyle = b10;
                        this.$bottomTitleAlpha = f1118;
                        this.$titleBottomPaddingPx = ref$IntRef116;
                        this.$hideBottomRowSemantics = z1117;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                        if ((i26 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                        Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                        J3 j9 = this.$colors;
                        Function2 function111119 = this.$smallTitle;
                        androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                        float f1119 = this.$topTitleAlpha;
                        boolean z1118 = this.$hideTopRowSemantics;
                        Function2 function1111110 = this.$navigationIcon;
                        Function2 function1111111 = this.$actionsRow;
                        Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                        Function2 function1111112 = this.$title;
                        androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                        float f11110 = this.$bottomTitleAlpha;
                        Ref$IntRef ref$IntRef117 = this.$titleBottomPaddingPx;
                        boolean z1119 = this.$hideBottomRowSemantics;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(-483455358);
                        androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                        c0691n4.U(-1323940314);
                        int i27 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function1111113 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                            androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function1111113);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                        float f11111 = ref$FloatRef3.element;
                        long j = j9.c;
                        long j2 = j9.f9915d;
                        long j10 = j9.f9916e;
                        C0455f c0455f = AbstractC0460k.f8726e;
                        C0456g c0456g = AbstractC0460k.f8723a;
                        AbstractC0625s.f(pVarC, f11111, j, j2, j10, function111119, b12, f1119, c0455f, c0456g, 0, z1118, function1111110, function1111111, c0691n4, 905969664, 3078);
                        AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function1111112, b13, f11110, AbstractC0460k.f8725d, c0456g, ref$IntRef117.element, z1119, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                        androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                    }
                };
                k10 = null;
                c0691n = c0691n2;
                AbstractC0550c3.a(pVarF115, null, jN116, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r1115), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                pVar3 = pVar2;
            } else {
                mVar = androidx.compose.ui.m.f11532a;
                if (i25 != 0) {
                    pVar2 = mVar;
                }
                if (Float.compare(f11, f12) <= 0) {
                    throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                }
                ref$FloatRef = new Ref$FloatRef();
                ref$FloatRef2 = new Ref$FloatRef();
                final Ref$IntRef ref$IntRef117 = new Ref$IntRef();
                T.b bVar117 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                ref$FloatRef.element = bVar117.k0(f12);
                ref$FloatRef2.element = bVar117.k0(f11);
                ref$IntRef117.element = bVar117.L(f10);
                c0691n2.U(-1609641260);
                if ((i24 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                objJ = c0691n2.J();
                if (zC) {
                    final K3 k11111111111 = null;
                    objJ = new p051dc.a(k11111111111, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                            this.$pinnedHeightPx = ref$FloatRef;
                            this.$maxHeightPx = ref$FloatRef2;
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m196invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m196invoke() {
                            float f1119 = this.$pinnedHeightPx.element;
                            float f11110 = this.$maxHeightPx.element;
                        }
                    };
                    c0691n2.d0(objJ);
                } else {
                    final K3 k11111111112 = null;
                    objJ = new p051dc.a(k11111111112, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                            this.$pinnedHeightPx = ref$FloatRef;
                            this.$maxHeightPx = ref$FloatRef2;
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m196invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m196invoke() {
                            float f1119 = this.$pinnedHeightPx.element;
                            float f11110 = this.$maxHeightPx.element;
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                C0663c.g((p051dc.a) objJ, c0691n2);
                long jN117 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                final Function2 aVarB117 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                        if ((i26 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        C0456g c0456g = AbstractC0460k.f8724b;
                        androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(693286680);
                        androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                        c0691n4.U(-1323940314);
                        int i27 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function111119 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                            androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function111119);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                        c0691n4.q(false);
                        androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                    }
                });
                final float fA117 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                final float f1119 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                final boolean z1118 = !z11;
                c0691n2.U(-1609639731);
                c0691n2.q(false);
                androidx.compose.ui.p pVarF116 = pVar2.f0(mVar);
                final Function2 function111119 = function5;
                final Function2 function1111110 = function6;
                final K3 k11111111113 = null;
                ?? r1116 = new Function2(ref$FloatRef, j3, function1111110, b11, fA117, z11, function4, aVarB117, ref$FloatRef2, k11111111113, function111119, b10, f1119, ref$IntRef117, z1118) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                    final /* synthetic */ Function2 $actionsRow;
                    final /* synthetic */ float $bottomTitleAlpha;
                    final /* synthetic */ J3 $colors;
                    final /* synthetic */ boolean $hideBottomRowSemantics;
                    final /* synthetic */ boolean $hideTopRowSemantics;
                    final /* synthetic */ Ref$FloatRef $maxHeightPx;
                    final /* synthetic */ Function2 $navigationIcon;
                    final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                    final /* synthetic */ K3 $scrollBehavior;
                    final /* synthetic */ Function2 $smallTitle;
                    final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                    final /* synthetic */ Function2 $title;
                    final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                    final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                    final /* synthetic */ float $topTitleAlpha;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$title = function111119;
                        this.$titleTextStyle = b10;
                        this.$bottomTitleAlpha = f1119;
                        this.$titleBottomPaddingPx = ref$IntRef117;
                        this.$hideBottomRowSemantics = z1118;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                        if ((i26 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                        Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                        J3 j9 = this.$colors;
                        Function2 function1111111 = this.$smallTitle;
                        androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                        float f11110 = this.$topTitleAlpha;
                        boolean z1119 = this.$hideTopRowSemantics;
                        Function2 function1111112 = this.$navigationIcon;
                        Function2 function1111113 = this.$actionsRow;
                        Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                        Function2 function1111114 = this.$title;
                        androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                        float f11111 = this.$bottomTitleAlpha;
                        Ref$IntRef ref$IntRef118 = this.$titleBottomPaddingPx;
                        boolean z11110 = this.$hideBottomRowSemantics;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(-483455358);
                        androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                        c0691n4.U(-1323940314);
                        int i27 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function1111115 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                            androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function1111115);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                        float f11112 = ref$FloatRef3.element;
                        long j = j9.c;
                        long j2 = j9.f9915d;
                        long j10 = j9.f9916e;
                        C0455f c0455f = AbstractC0460k.f8726e;
                        C0456g c0456g = AbstractC0460k.f8723a;
                        AbstractC0625s.f(pVarC, f11112, j, j2, j10, function1111111, b12, f11110, c0455f, c0456g, 0, z1119, function1111112, function1111113, c0691n4, 905969664, 3078);
                        AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function1111114, b13, f11111, AbstractC0460k.f8725d, c0456g, ref$IntRef118.element, z11110, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                        androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                    }
                };
                k10 = null;
                c0691n = c0691n2;
                AbstractC0550c3.a(pVarF116, null, jN117, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r1116), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                pVar3 = pVar2;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                final K3 k11111111114 = k10;
                c0699r0S.f10839d = new Function2(function2, b10, f10, function3, b11, function4, oVar, q0Var, j3, f11, f12, k11111111114, i3, i10, i11) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$4
                    final /* synthetic */ int $$changed;
                    final /* synthetic */ int $$changed1;
                    final /* synthetic */ int $$default;
                    final /* synthetic */ p051dc.o $actions;
                    final /* synthetic */ J3 $colors;
                    final /* synthetic */ float $maxHeight;
                    final /* synthetic */ Function2 $navigationIcon;
                    final /* synthetic */ float $pinnedHeight;
                    final /* synthetic */ K3 $scrollBehavior;
                    final /* synthetic */ Function2 $smallTitle;
                    final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                    final /* synthetic */ Function2 $title;
                    final /* synthetic */ float $titleBottomPadding;
                    final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                    final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$$changed = i3;
                        this.$$changed1 = i10;
                        this.$$default = i11;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                        AbstractC0625s.e(this.$modifier, this.$title, this.$titleTextStyle, this.$titleBottomPadding, this.$smallTitle, this.$smallTitleTextStyle, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, this.$maxHeight, this.$pinnedHeight, interfaceC0683j2, C0663c.V(this.$$changed | 1), C0663c.V(this.$$changed1), this.$$default);
                    }
                };
            }
        }
        i12 |= 24576;
        function6 = function3;
        if ((i11 & 32) != 0) {
            i12 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (c0691n2.f(b11)) {
                i16 = 131072;
            } else {
                i16 = DataUtil.SIZE_64K;
            }
            i12 |= i16;
        }
        if ((i11 & 64) != 0) {
            i12 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (c0691n2.h(function4)) {
                i17 = 1048576;
            } else {
                i17 = 524288;
            }
            i12 |= i17;
        }
        if ((i11 & 128) != 0) {
            i12 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (c0691n2.h(oVar)) {
                i18 = 8388608;
            } else {
                i18 = 4194304;
            }
            i12 |= i18;
        }
        if ((i11 & 256) != 0) {
            if ((i3 & 100663296) == 0) {
                if (c0691n2.f(q0Var)) {
                    i19 = 67108864;
                } else {
                    i19 = 33554432;
                }
                i12 |= i19;
            }
            if ((i11 & 512) != 0) {
                i12 |= 805306368;
            } else if ((i3 & 805306368) == 0) {
                if (c0691n2.f(j3)) {
                    i20 = 536870912;
                } else {
                    i20 = ClientDefaults.MAX_MSG_SIZE;
                }
                i12 |= i20;
            }
            if ((i11 & 1024) != 0) {
                i21 = i10 | 6;
            } else if ((i10 & 6) == 0) {
                if (c0691n2.c(f11)) {
                    i22 = 4;
                } else {
                    i22 = 2;
                }
                i21 = i10 | i22;
            } else {
                i21 = i10;
            }
            i23 = i21;
            if ((i11 & 2048) != 0) {
                i24 = i23 | 48;
            } else if ((i10 & 48) == 0) {
                i24 = i23 | (c0691n2.c(f12) ? 32 : 16);
            } else {
                i24 = i23;
            }
            if ((i11 & 4096) != 0) {
                i24 |= 384;
            } else if ((i10 & 384) == 0) {
                i24 |= c0691n2.f(null) ? 256 : 128;
            }
            if ((306783379 & i12) != 306783378) {
                mVar = androidx.compose.ui.m.f11532a;
                if (i25 != 0) {
                    pVar2 = mVar;
                }
                if (Float.compare(f11, f12) <= 0) {
                    throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                }
                ref$FloatRef = new Ref$FloatRef();
                ref$FloatRef2 = new Ref$FloatRef();
                final Ref$IntRef ref$IntRef118 = new Ref$IntRef();
                T.b bVar118 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                ref$FloatRef.element = bVar118.k0(f12);
                ref$FloatRef2.element = bVar118.k0(f11);
                ref$IntRef118.element = bVar118.L(f10);
                c0691n2.U(-1609641260);
                if ((i24 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                objJ = c0691n2.J();
                if (zC) {
                    final K3 k11111111115 = null;
                    objJ = new p051dc.a(k11111111115, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                            this.$pinnedHeightPx = ref$FloatRef;
                            this.$maxHeightPx = ref$FloatRef2;
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m196invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m196invoke() {
                            float f11110 = this.$pinnedHeightPx.element;
                            float f11111 = this.$maxHeightPx.element;
                        }
                    };
                    c0691n2.d0(objJ);
                } else {
                    final K3 k11111111116 = null;
                    objJ = new p051dc.a(k11111111116, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                            this.$pinnedHeightPx = ref$FloatRef;
                            this.$maxHeightPx = ref$FloatRef2;
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m196invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m196invoke() {
                            float f11110 = this.$pinnedHeightPx.element;
                            float f11111 = this.$maxHeightPx.element;
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                C0663c.g((p051dc.a) objJ, c0691n2);
                long jN118 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                final Function2 aVarB118 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                        if ((i26 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        C0456g c0456g = AbstractC0460k.f8724b;
                        androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(693286680);
                        androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                        c0691n4.U(-1323940314);
                        int i27 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function1111111 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                            androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function1111111);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                        c0691n4.q(false);
                        androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                    }
                });
                final float fA118 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                final float f11110 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                final boolean z1119 = !z11;
                c0691n2.U(-1609639731);
                c0691n2.q(false);
                androidx.compose.ui.p pVarF117 = pVar2.f0(mVar);
                final Function2 function1111111 = function5;
                final Function2 function1111112 = function6;
                final K3 k11111111117 = null;
                ?? r1117 = new Function2(ref$FloatRef, j3, function1111112, b11, fA118, z11, function4, aVarB118, ref$FloatRef2, k11111111117, function1111111, b10, f11110, ref$IntRef118, z1119) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                    final /* synthetic */ Function2 $actionsRow;
                    final /* synthetic */ float $bottomTitleAlpha;
                    final /* synthetic */ J3 $colors;
                    final /* synthetic */ boolean $hideBottomRowSemantics;
                    final /* synthetic */ boolean $hideTopRowSemantics;
                    final /* synthetic */ Ref$FloatRef $maxHeightPx;
                    final /* synthetic */ Function2 $navigationIcon;
                    final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                    final /* synthetic */ K3 $scrollBehavior;
                    final /* synthetic */ Function2 $smallTitle;
                    final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                    final /* synthetic */ Function2 $title;
                    final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                    final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                    final /* synthetic */ float $topTitleAlpha;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$title = function1111111;
                        this.$titleTextStyle = b10;
                        this.$bottomTitleAlpha = f11110;
                        this.$titleBottomPaddingPx = ref$IntRef118;
                        this.$hideBottomRowSemantics = z1119;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                        if ((i26 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                        Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                        J3 j9 = this.$colors;
                        Function2 function1111113 = this.$smallTitle;
                        androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                        float f11111 = this.$topTitleAlpha;
                        boolean z11110 = this.$hideTopRowSemantics;
                        Function2 function1111114 = this.$navigationIcon;
                        Function2 function1111115 = this.$actionsRow;
                        Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                        Function2 function1111116 = this.$title;
                        androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                        float f11112 = this.$bottomTitleAlpha;
                        Ref$IntRef ref$IntRef119 = this.$titleBottomPaddingPx;
                        boolean z11111 = this.$hideBottomRowSemantics;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(-483455358);
                        androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                        c0691n4.U(-1323940314);
                        int i27 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function1111117 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                            androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function1111117);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                        float f11113 = ref$FloatRef3.element;
                        long j = j9.c;
                        long j2 = j9.f9915d;
                        long j10 = j9.f9916e;
                        C0455f c0455f = AbstractC0460k.f8726e;
                        C0456g c0456g = AbstractC0460k.f8723a;
                        AbstractC0625s.f(pVarC, f11113, j, j2, j10, function1111113, b12, f11111, c0455f, c0456g, 0, z11110, function1111114, function1111115, c0691n4, 905969664, 3078);
                        AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function1111116, b13, f11112, AbstractC0460k.f8725d, c0456g, ref$IntRef119.element, z11111, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                        androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                    }
                };
                k10 = null;
                c0691n = c0691n2;
                AbstractC0550c3.a(pVarF117, null, jN118, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r1117), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                pVar3 = pVar2;
            } else {
                mVar = androidx.compose.ui.m.f11532a;
                if (i25 != 0) {
                    pVar2 = mVar;
                }
                if (Float.compare(f11, f12) <= 0) {
                    throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
                }
                ref$FloatRef = new Ref$FloatRef();
                ref$FloatRef2 = new Ref$FloatRef();
                final Ref$IntRef ref$IntRef119 = new Ref$IntRef();
                T.b bVar119 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
                ref$FloatRef.element = bVar119.k0(f12);
                ref$FloatRef2.element = bVar119.k0(f11);
                ref$IntRef119.element = bVar119.L(f10);
                c0691n2.U(-1609641260);
                if ((i24 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
                objJ = c0691n2.J();
                if (zC) {
                    final K3 k11111111118 = null;
                    objJ = new p051dc.a(k11111111118, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                            this.$pinnedHeightPx = ref$FloatRef;
                            this.$maxHeightPx = ref$FloatRef2;
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m196invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m196invoke() {
                            float f11111 = this.$pinnedHeightPx.element;
                            float f11112 = this.$maxHeightPx.element;
                        }
                    };
                    c0691n2.d0(objJ);
                } else {
                    final K3 k11111111119 = null;
                    objJ = new p051dc.a(k11111111119, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                        final /* synthetic */ Ref$FloatRef $maxHeightPx;
                        final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                        final /* synthetic */ K3 $scrollBehavior;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                            this.$pinnedHeightPx = ref$FloatRef;
                            this.$maxHeightPx = ref$FloatRef2;
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m196invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m196invoke() {
                            float f11111 = this.$pinnedHeightPx.element;
                            float f11112 = this.$maxHeightPx.element;
                        }
                    };
                    c0691n2.d0(objJ);
                }
                c0691n2.q(false);
                C0663c.g((p051dc.a) objJ, c0691n2);
                long jN119 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
                final Function2 aVarB119 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                        if ((i26 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        C0456g c0456g = AbstractC0460k.f8724b;
                        androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                        p051dc.o oVar2 = oVar;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(693286680);
                        androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                        c0691n4.U(-1323940314);
                        int i27 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function1111113 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                            androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function1111113);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                        c0691n4.q(false);
                        androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                    }
                });
                final float fA119 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
                final float f11111 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
                if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                final boolean z11110 = !z11;
                c0691n2.U(-1609639731);
                c0691n2.q(false);
                androidx.compose.ui.p pVarF118 = pVar2.f0(mVar);
                final Function2 function1111113 = function5;
                final Function2 function1111114 = function6;
                final K3 k111111111110 = null;
                ?? r1118 = new Function2(ref$FloatRef, j3, function1111114, b11, fA119, z11, function4, aVarB119, ref$FloatRef2, k111111111110, function1111113, b10, f11111, ref$IntRef119, z11110) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                    final /* synthetic */ Function2 $actionsRow;
                    final /* synthetic */ float $bottomTitleAlpha;
                    final /* synthetic */ J3 $colors;
                    final /* synthetic */ boolean $hideBottomRowSemantics;
                    final /* synthetic */ boolean $hideTopRowSemantics;
                    final /* synthetic */ Ref$FloatRef $maxHeightPx;
                    final /* synthetic */ Function2 $navigationIcon;
                    final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                    final /* synthetic */ K3 $scrollBehavior;
                    final /* synthetic */ Function2 $smallTitle;
                    final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                    final /* synthetic */ Function2 $title;
                    final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                    final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                    final /* synthetic */ float $topTitleAlpha;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$title = function1111113;
                        this.$titleTextStyle = b10;
                        this.$bottomTitleAlpha = f11111;
                        this.$titleBottomPaddingPx = ref$IntRef119;
                        this.$hideBottomRowSemantics = z11110;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                        if ((i26 & 3) == 2) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (c0691n3.z()) {
                                c0691n3.N();
                                return;
                            }
                        }
                        androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                        Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                        J3 j9 = this.$colors;
                        Function2 function1111115 = this.$smallTitle;
                        androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                        float f11112 = this.$topTitleAlpha;
                        boolean z11111 = this.$hideTopRowSemantics;
                        Function2 function1111116 = this.$navigationIcon;
                        Function2 function1111117 = this.$actionsRow;
                        Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                        Function2 function1111118 = this.$title;
                        androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                        float f11113 = this.$bottomTitleAlpha;
                        Ref$IntRef ref$IntRef1110 = this.$titleBottomPaddingPx;
                        boolean z11112 = this.$hideBottomRowSemantics;
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(-483455358);
                        androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                        c0691n4.U(-1323940314);
                        int i27 = c0691n4.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar = C0775g.f11719b;
                        androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                        c0691n4.X();
                        if (c0691n4.f10797O) {
                            c0691n4.l(aVar);
                        } else {
                            c0691n4.g0();
                        }
                        C0663c.R(c0691n4, hA, C0775g.f11722f);
                        C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                        Function2 function1111119 = C0775g.f11723g;
                        if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                            androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function1111119);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                        androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                        float f11114 = ref$FloatRef3.element;
                        long j = j9.c;
                        long j2 = j9.f9915d;
                        long j10 = j9.f9916e;
                        C0455f c0455f = AbstractC0460k.f8726e;
                        C0456g c0456g = AbstractC0460k.f8723a;
                        AbstractC0625s.f(pVarC, f11114, j, j2, j10, function1111115, b12, f11112, c0455f, c0456g, 0, z11111, function1111116, function1111117, c0691n4, 905969664, 3078);
                        AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function1111118, b13, f11113, AbstractC0460k.f8725d, c0456g, ref$IntRef1110.element, z11112, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                        androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                    }
                };
                k10 = null;
                c0691n = c0691n2;
                AbstractC0550c3.a(pVarF118, null, jN119, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r1118), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
                pVar3 = pVar2;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                final K3 k111111111111 = k10;
                c0699r0S.f10839d = new Function2(function2, b10, f10, function3, b11, function4, oVar, q0Var, j3, f11, f12, k111111111111, i3, i10, i11) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$4
                    final /* synthetic */ int $$changed;
                    final /* synthetic */ int $$changed1;
                    final /* synthetic */ int $$default;
                    final /* synthetic */ p051dc.o $actions;
                    final /* synthetic */ J3 $colors;
                    final /* synthetic */ float $maxHeight;
                    final /* synthetic */ Function2 $navigationIcon;
                    final /* synthetic */ float $pinnedHeight;
                    final /* synthetic */ K3 $scrollBehavior;
                    final /* synthetic */ Function2 $smallTitle;
                    final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                    final /* synthetic */ Function2 $title;
                    final /* synthetic */ float $titleBottomPadding;
                    final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                    final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$$changed = i3;
                        this.$$changed1 = i10;
                        this.$$default = i11;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                        AbstractC0625s.e(this.$modifier, this.$title, this.$titleTextStyle, this.$titleBottomPadding, this.$smallTitle, this.$smallTitleTextStyle, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, this.$maxHeight, this.$pinnedHeight, interfaceC0683j2, C0663c.V(this.$$changed | 1), C0663c.V(this.$$changed1), this.$$default);
                    }
                };
            }
        }
        i12 |= 100663296;
        if ((i11 & 512) != 0) {
            i12 |= 805306368;
        } else if ((i3 & 805306368) == 0) {
            if (c0691n2.f(j3)) {
                i20 = 536870912;
            } else {
                i20 = ClientDefaults.MAX_MSG_SIZE;
            }
            i12 |= i20;
        }
        if ((i11 & 1024) != 0) {
            i21 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            if (c0691n2.c(f11)) {
                i22 = 4;
            } else {
                i22 = 2;
            }
            i21 = i10 | i22;
        } else {
            i21 = i10;
        }
        i23 = i21;
        if ((i11 & 2048) != 0) {
            i24 = i23 | 48;
        } else if ((i10 & 48) == 0) {
            i24 = i23 | (c0691n2.c(f12) ? 32 : 16);
        } else {
            i24 = i23;
        }
        if ((i11 & 4096) != 0) {
            i24 |= 384;
        } else if ((i10 & 384) == 0) {
            i24 |= c0691n2.f(null) ? 256 : 128;
        }
        if ((306783379 & i12) != 306783378) {
            mVar = androidx.compose.ui.m.f11532a;
            if (i25 != 0) {
                pVar2 = mVar;
            }
            if (Float.compare(f11, f12) <= 0) {
                throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
            }
            ref$FloatRef = new Ref$FloatRef();
            ref$FloatRef2 = new Ref$FloatRef();
            final Ref$IntRef ref$IntRef1110 = new Ref$IntRef();
            T.b bVar1110 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
            ref$FloatRef.element = bVar1110.k0(f12);
            ref$FloatRef2.element = bVar1110.k0(f11);
            ref$IntRef1110.element = bVar1110.L(f10);
            c0691n2.U(-1609641260);
            if ((i24 & 896) == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
            objJ = c0691n2.J();
            if (zC) {
                final K3 k111111111112 = null;
                objJ = new p051dc.a(k111111111112, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                    final /* synthetic */ Ref$FloatRef $maxHeightPx;
                    final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                    final /* synthetic */ K3 $scrollBehavior;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                        this.$pinnedHeightPx = ref$FloatRef;
                        this.$maxHeightPx = ref$FloatRef2;
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m196invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m196invoke() {
                        float f11112 = this.$pinnedHeightPx.element;
                        float f11113 = this.$maxHeightPx.element;
                    }
                };
                c0691n2.d0(objJ);
            } else {
                final K3 k111111111113 = null;
                objJ = new p051dc.a(k111111111113, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                    final /* synthetic */ Ref$FloatRef $maxHeightPx;
                    final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                    final /* synthetic */ K3 $scrollBehavior;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                        this.$pinnedHeightPx = ref$FloatRef;
                        this.$maxHeightPx = ref$FloatRef2;
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m196invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m196invoke() {
                        float f11112 = this.$pinnedHeightPx.element;
                        float f11113 = this.$maxHeightPx.element;
                    }
                };
                c0691n2.d0(objJ);
            }
            c0691n2.q(false);
            C0663c.g((p051dc.a) objJ, c0691n2);
            long jN1110 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
            final Function2 aVarB1110 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                    if ((i26 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    C0456g c0456g = AbstractC0460k.f8724b;
                    androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                    p051dc.o oVar2 = oVar;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(693286680);
                    androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                    c0691n4.U(-1323940314);
                    int i27 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar);
                    } else {
                        c0691n4.g0();
                    }
                    C0663c.R(c0691n4, hA, C0775g.f11722f);
                    C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function1111115 = C0775g.f11723g;
                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                        androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function1111115);
                    }
                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                    oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                    c0691n4.q(false);
                    androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                }
            });
            final float fA1110 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
            final float f11112 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
            if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                z11 = true;
            } else {
                z11 = false;
            }
            final boolean z11111 = !z11;
            c0691n2.U(-1609639731);
            c0691n2.q(false);
            androidx.compose.ui.p pVarF119 = pVar2.f0(mVar);
            final Function2 function1111115 = function5;
            final Function2 function1111116 = function6;
            final K3 k111111111114 = null;
            ?? r1119 = new Function2(ref$FloatRef, j3, function1111116, b11, fA1110, z11, function4, aVarB1110, ref$FloatRef2, k111111111114, function1111115, b10, f11112, ref$IntRef1110, z11111) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                final /* synthetic */ Function2 $actionsRow;
                final /* synthetic */ float $bottomTitleAlpha;
                final /* synthetic */ J3 $colors;
                final /* synthetic */ boolean $hideBottomRowSemantics;
                final /* synthetic */ boolean $hideTopRowSemantics;
                final /* synthetic */ Ref$FloatRef $maxHeightPx;
                final /* synthetic */ Function2 $navigationIcon;
                final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                final /* synthetic */ K3 $scrollBehavior;
                final /* synthetic */ Function2 $smallTitle;
                final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                final /* synthetic */ Function2 $title;
                final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                final /* synthetic */ float $topTitleAlpha;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                    this.$title = function1111115;
                    this.$titleTextStyle = b10;
                    this.$bottomTitleAlpha = f11112;
                    this.$titleBottomPaddingPx = ref$IntRef1110;
                    this.$hideBottomRowSemantics = z11111;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                    if ((i26 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                    Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                    J3 j9 = this.$colors;
                    Function2 function1111117 = this.$smallTitle;
                    androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                    float f11113 = this.$topTitleAlpha;
                    boolean z11112 = this.$hideTopRowSemantics;
                    Function2 function1111118 = this.$navigationIcon;
                    Function2 function1111119 = this.$actionsRow;
                    Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                    Function2 function11111110 = this.$title;
                    androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                    float f11114 = this.$bottomTitleAlpha;
                    Ref$IntRef ref$IntRef1111 = this.$titleBottomPaddingPx;
                    boolean z11113 = this.$hideBottomRowSemantics;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(-483455358);
                    androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                    c0691n4.U(-1323940314);
                    int i27 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar);
                    } else {
                        c0691n4.g0();
                    }
                    C0663c.R(c0691n4, hA, C0775g.f11722f);
                    C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function11111111 = C0775g.f11723g;
                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                        androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function11111111);
                    }
                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                    androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                    float f11115 = ref$FloatRef3.element;
                    long j = j9.c;
                    long j2 = j9.f9915d;
                    long j10 = j9.f9916e;
                    C0455f c0455f = AbstractC0460k.f8726e;
                    C0456g c0456g = AbstractC0460k.f8723a;
                    AbstractC0625s.f(pVarC, f11115, j, j2, j10, function1111117, b12, f11113, c0455f, c0456g, 0, z11112, function1111118, function1111119, c0691n4, 905969664, 3078);
                    AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function11111110, b13, f11114, AbstractC0460k.f8725d, c0456g, ref$IntRef1111.element, z11113, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                    androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                }
            };
            k10 = null;
            c0691n = c0691n2;
            AbstractC0550c3.a(pVarF119, null, jN1110, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r1119), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
            pVar3 = pVar2;
        } else {
            mVar = androidx.compose.ui.m.f11532a;
            if (i25 != 0) {
                pVar2 = mVar;
            }
            if (Float.compare(f11, f12) <= 0) {
                throw new IllegalArgumentException("A TwoRowsTopAppBar max height should be greater than its pinned height");
            }
            ref$FloatRef = new Ref$FloatRef();
            ref$FloatRef2 = new Ref$FloatRef();
            final Ref$IntRef ref$IntRef1111 = new Ref$IntRef();
            T.b bVar1111 = (T.b) c0691n2.k(AbstractC0801d0.f11932e);
            ref$FloatRef.element = bVar1111.k0(f12);
            ref$FloatRef2.element = bVar1111.k0(f11);
            ref$IntRef1111.element = bVar1111.L(f10);
            c0691n2.U(-1609641260);
            if ((i24 & 896) == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            zC = z10 | c0691n2.c(ref$FloatRef.element) | c0691n2.c(ref$FloatRef2.element);
            objJ = c0691n2.J();
            if (zC) {
                final K3 k111111111115 = null;
                objJ = new p051dc.a(k111111111115, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                    final /* synthetic */ Ref$FloatRef $maxHeightPx;
                    final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                    final /* synthetic */ K3 $scrollBehavior;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                        this.$pinnedHeightPx = ref$FloatRef;
                        this.$maxHeightPx = ref$FloatRef2;
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m196invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m196invoke() {
                        float f11113 = this.$pinnedHeightPx.element;
                        float f11114 = this.$maxHeightPx.element;
                    }
                };
                c0691n2.d0(objJ);
            } else {
                final K3 k111111111116 = null;
                objJ = new p051dc.a(k111111111116, ref$FloatRef, ref$FloatRef2) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$2$1
                    final /* synthetic */ Ref$FloatRef $maxHeightPx;
                    final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                    final /* synthetic */ K3 $scrollBehavior;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                        this.$pinnedHeightPx = ref$FloatRef;
                        this.$maxHeightPx = ref$FloatRef2;
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m196invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m196invoke() {
                        float f11113 = this.$pinnedHeightPx.element;
                        float f11114 = this.$maxHeightPx.element;
                    }
                };
                c0691n2.d0(objJ);
            }
            c0691n2.q(false);
            C0663c.g((p051dc.a) objJ, c0691n2);
            long jN1111 = androidx.compose.ui.graphics.C.n(j3.f9913a, j3.f9914b, AbstractC0393v.c.a(CropImageView.DEFAULT_ASPECT_RATIO));
            final Function2 aVarB1111 = androidx.compose.runtime.internal.b.b(c0691n2, -1048401111, new Function2() { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                    if ((i26 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    C0456g c0456g = AbstractC0460k.f8724b;
                    androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                    p051dc.o oVar2 = oVar;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(693286680);
                    androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0456g, hVar, c0691n4);
                    c0691n4.U(-1323940314);
                    int i27 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar);
                    } else {
                        c0691n4.g0();
                    }
                    C0663c.R(c0691n4, hA, C0775g.f11722f);
                    C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function1111117 = C0775g.f11723g;
                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                        androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function1111117);
                    }
                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                    oVar2.invoke(androidx.compose.foundation.layout.f0.f8707a, c0691n4, 6);
                    c0691n4.q(false);
                    androidx.appcompat.widget.d1.z(c0691n4, true, false, false);
                }
            });
            final float fA1111 = f10479e.a(CropImageView.DEFAULT_ASPECT_RATIO);
            final float f11113 = 1.0f - CropImageView.DEFAULT_ASPECT_RATIO;
            if (CropImageView.DEFAULT_ASPECT_RATIO < 0.5f) {
                z11 = true;
            } else {
                z11 = false;
            }
            final boolean z11112 = !z11;
            c0691n2.U(-1609639731);
            c0691n2.q(false);
            androidx.compose.ui.p pVarF1110 = pVar2.f0(mVar);
            final Function2 function1111117 = function5;
            final Function2 function1111118 = function6;
            final K3 k111111111117 = null;
            ?? r11110 = new Function2(ref$FloatRef, j3, function1111118, b11, fA1111, z11, function4, aVarB1111, ref$FloatRef2, k111111111117, function1111117, b10, f11113, ref$IntRef1111, z11112) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$3
                final /* synthetic */ Function2 $actionsRow;
                final /* synthetic */ float $bottomTitleAlpha;
                final /* synthetic */ J3 $colors;
                final /* synthetic */ boolean $hideBottomRowSemantics;
                final /* synthetic */ boolean $hideTopRowSemantics;
                final /* synthetic */ Ref$FloatRef $maxHeightPx;
                final /* synthetic */ Function2 $navigationIcon;
                final /* synthetic */ Ref$FloatRef $pinnedHeightPx;
                final /* synthetic */ K3 $scrollBehavior;
                final /* synthetic */ Function2 $smallTitle;
                final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                final /* synthetic */ Function2 $title;
                final /* synthetic */ Ref$IntRef $titleBottomPaddingPx;
                final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                final /* synthetic */ float $topTitleAlpha;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                    this.$title = function1111117;
                    this.$titleTextStyle = b10;
                    this.$bottomTitleAlpha = f11113;
                    this.$titleBottomPaddingPx = ref$IntRef1111;
                    this.$hideBottomRowSemantics = z11112;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                    if ((i26 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    androidx.compose.foundation.layout.q0 q0Var2 = this.$windowInsets;
                    Ref$FloatRef ref$FloatRef3 = this.$pinnedHeightPx;
                    J3 j9 = this.$colors;
                    Function2 function1111119 = this.$smallTitle;
                    androidx.compose.ui.text.B b12 = this.$smallTitleTextStyle;
                    float f11114 = this.$topTitleAlpha;
                    boolean z11113 = this.$hideTopRowSemantics;
                    Function2 function11111110 = this.$navigationIcon;
                    Function2 function11111111 = this.$actionsRow;
                    Ref$FloatRef ref$FloatRef4 = this.$maxHeightPx;
                    Function2 function11111112 = this.$title;
                    androidx.compose.ui.text.B b13 = this.$titleTextStyle;
                    float f11115 = this.$bottomTitleAlpha;
                    Ref$IntRef ref$IntRef1112 = this.$titleBottomPaddingPx;
                    boolean z11114 = this.$hideBottomRowSemantics;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(-483455358);
                    androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                    c0691n4.U(-1323940314);
                    int i27 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar2);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar);
                    } else {
                        c0691n4.g0();
                    }
                    C0663c.R(c0691n4, hA, C0775g.f11722f);
                    C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function11111113 = C0775g.f11723g;
                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i27))) {
                        androidx.appcompat.widget.d1.v(i27, c0691n4, i27, function11111113);
                    }
                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                    androidx.compose.ui.p pVarC = androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, q0Var2));
                    float f11116 = ref$FloatRef3.element;
                    long j = j9.c;
                    long j2 = j9.f9915d;
                    long j10 = j9.f9916e;
                    C0455f c0455f = AbstractC0460k.f8726e;
                    C0456g c0456g = AbstractC0460k.f8723a;
                    AbstractC0625s.f(pVarC, f11116, j, j2, j10, function1111119, b12, f11114, c0455f, c0456g, 0, z11113, function11111110, function11111111, c0691n4, 905969664, 3078);
                    AbstractC0625s.f(androidx.compose.ui.draw.f.c(androidx.compose.foundation.layout.u0.c(mVar2, new androidx.compose.foundation.layout.P(q0Var2, AbstractC0451b.f8685e))), (ref$FloatRef4.element - ref$FloatRef3.element) + CropImageView.DEFAULT_ASPECT_RATIO, j9.c, j9.f9915d, j9.f9916e, function11111112, b13, f11115, AbstractC0460k.f8725d, c0456g, ref$IntRef1112.element, z11114, AbstractC0577i0.k, AbstractC0577i0.f10269l, c0691n4, 905969664, 3456);
                    androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                }
            };
            k10 = null;
            c0691n = c0691n2;
            AbstractC0550c3.a(pVarF1110, null, jN1111, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, androidx.compose.runtime.internal.b.b(c0691n2, 1985938853, r11110), c0691n, 12582912, LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL);
            pVar3 = pVar2;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            final K3 k111111111118 = k10;
            c0699r0S.f10839d = new Function2(function2, b10, f10, function3, b11, function4, oVar, q0Var, j3, f11, f12, k111111111118, i3, i10, i11) { // from class: androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$4
                final /* synthetic */ int $$changed;
                final /* synthetic */ int $$changed1;
                final /* synthetic */ int $$default;
                final /* synthetic */ p051dc.o $actions;
                final /* synthetic */ J3 $colors;
                final /* synthetic */ float $maxHeight;
                final /* synthetic */ Function2 $navigationIcon;
                final /* synthetic */ float $pinnedHeight;
                final /* synthetic */ K3 $scrollBehavior;
                final /* synthetic */ Function2 $smallTitle;
                final /* synthetic */ androidx.compose.ui.text.B $smallTitleTextStyle;
                final /* synthetic */ Function2 $title;
                final /* synthetic */ float $titleBottomPadding;
                final /* synthetic */ androidx.compose.ui.text.B $titleTextStyle;
                final /* synthetic */ androidx.compose.foundation.layout.q0 $windowInsets;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                    this.$$changed = i3;
                    this.$$changed1 = i10;
                    this.$$default = i11;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i26) {
                    AbstractC0625s.e(this.$modifier, this.$title, this.$titleTextStyle, this.$titleBottomPadding, this.$smallTitle, this.$smallTitleTextStyle, this.$navigationIcon, this.$actions, this.$windowInsets, this.$colors, this.$maxHeight, this.$pinnedHeight, interfaceC0683j2, C0663c.V(this.$$changed | 1), C0663c.V(this.$$changed1), this.$$default);
                }
            };
        }
    }

    public static final void f(final androidx.compose.ui.p pVar, final float f10, final long j, final long j2, long j3, final Function2 function2, final androidx.compose.ui.text.B b10, final float f11, final InterfaceC0459j interfaceC0459j, final InterfaceC0457h interfaceC0457h, final int i3, final boolean z10, final Function2 function3, Function2 function4, InterfaceC0683j interfaceC0683j, final int i10, final int i11) {
        int i12;
        int i13;
        C0691n c0691n;
        Function2 function5;
        final long j9 = j3;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-6794037);
        if ((i10 & 6) == 0) {
            i12 = i10 | (c0691n2.f(pVar) ? 4 : 2);
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c0691n2.c(f10) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= c0691n2.e(j) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c0691n2.e(j2) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c0691n2.e(j9) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i12 |= c0691n2.h(function2) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((i10 & 1572864) == 0) {
            i12 |= c0691n2.f(b10) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i12 |= c0691n2.c(f11) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= c0691n2.f(interfaceC0459j) ? 67108864 : 33554432;
        }
        if ((i10 & 805306368) == 0) {
            i12 |= c0691n2.f(interfaceC0457h) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (c0691n2.d(i3) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c0691n2.g(z10) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= c0691n2.h(function3) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= c0691n2.h(function4) ? 2048 : 1024;
        }
        int i14 = i13;
        if ((i12 & 306783379) == 306783378 && (i14 & 1171) == 1170 && c0691n2.z()) {
            c0691n2.N();
            function5 = function4;
            c0691n = c0691n2;
        } else {
            c0691n2.U(1019460550);
            boolean z11 = ((i12 & 1879048192) == 536870912) | ((i12 & 112) == 32) | ((i12 & 234881024) == 67108864) | ((i14 & 14) == 4);
            Object objJ = c0691n2.J();
            if (z11 || objJ == C0681i.f10754a) {
                objJ = new r(f10, interfaceC0457h, interfaceC0459j, i3);
                c0691n2.d0(objJ);
            }
            androidx.compose.ui.layout.H h10 = (androidx.compose.ui.layout.H) objJ;
            c0691n2.q(false);
            c0691n2.U(-1323940314);
            int i15 = c0691n2.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n2.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVar);
            c0691n2.X();
            if (c0691n2.f10797O) {
                c0691n2.l(aVar);
            } else {
                c0691n2.g0();
            }
            Function2 function6 = C0775g.f11722f;
            C0663c.R(c0691n2, h10, function6);
            Function2 function7 = C0775g.f11721e;
            C0663c.R(c0691n2, interfaceC0688l0M, function7);
            Function2 function8 = C0775g.f11723g;
            if (c0691n2.f10797O || !kotlin.jvm.internal.h.b(c0691n2.J(), Integer.valueOf(i15))) {
                androidx.appcompat.widget.d1.v(i15, c0691n2, i15, function8);
            }
            androidx.appcompat.widget.d1.y(c0691n2, aVarL, c0691n2, 0, 2058660585);
            androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
            androidx.compose.ui.p pVarK = AbstractC0760q.k(mVar, "navigationIcon");
            float f12 = f10482h;
            androidx.compose.ui.p pVarQ = AbstractC0451b.q(pVarK, f12, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 14);
            c0691n2.U(733328855);
            androidx.compose.ui.i iVar = androidx.compose.ui.b.f11017a;
            androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n2);
            c0691n2.U(-1323940314);
            int i16 = c0691n2.f10798P;
            InterfaceC0688l0 interfaceC0688l0M2 = c0691n2.m();
            androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarQ);
            c0691n2.X();
            if (c0691n2.f10797O) {
                c0691n2.l(aVar);
            } else {
                c0691n2.g0();
            }
            C0663c.R(c0691n2, hC, function6);
            C0663c.R(c0691n2, interfaceC0688l0M2, function7);
            if (c0691n2.f10797O || !kotlin.jvm.internal.h.b(c0691n2.J(), Integer.valueOf(i16))) {
                androidx.appcompat.widget.d1.v(i16, c0691n2, i16, function8);
            }
            androidx.appcompat.widget.d1.y(c0691n2, aVarL2, c0691n2, 0, 2058660585);
            androidx.compose.runtime.H h11 = AbstractC0640v0.f10525a;
            C0663c.a(androidx.compose.foundation.text.o.f(j, h11), function3, c0691n2, ((i14 >> 3) & 112) | 8);
            androidx.appcompat.widget.d1.A(c0691n2, false, true, false, false);
            androidx.compose.ui.p pVarM = androidx.compose.ui.graphics.C.m(AbstractC0451b.p(AbstractC0760q.k(mVar, "title"), f12, CropImageView.DEFAULT_ASPECT_RATIO, 2).f0(z10 ? androidx.compose.ui.semantics.n.a(mVar, new Function1() { // from class: androidx.compose.material3.AppBarKt$TopAppBarLayout$1$2
                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.semantics.v) obj);
                    return kotlin.m.f33901a;
                }
            }) : mVar), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, f11, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, false, 131067);
            c0691n2.U(733328855);
            androidx.compose.ui.layout.H hC2 = AbstractC0463n.c(iVar, false, c0691n2);
            c0691n2.U(-1323940314);
            int i17 = c0691n2.f10798P;
            InterfaceC0688l0 interfaceC0688l0M3 = c0691n2.m();
            androidx.compose.runtime.internal.a aVarL3 = AbstractC0760q.l(pVarM);
            c0691n2.X();
            if (c0691n2.f10797O) {
                c0691n2.l(aVar);
            } else {
                c0691n2.g0();
            }
            C0663c.R(c0691n2, hC2, function6);
            C0663c.R(c0691n2, interfaceC0688l0M3, function7);
            if (c0691n2.f10797O || !kotlin.jvm.internal.h.b(c0691n2.J(), Integer.valueOf(i17))) {
                androidx.appcompat.widget.d1.v(i17, c0691n2, i17, function8);
            }
            androidx.appcompat.widget.d1.y(c0691n2, aVarL3, c0691n2, 0, 2058660585);
            int i18 = i12 >> 9;
            AbstractC0581j.n(j2, b10, function2, c0691n2, (i18 & 14) | ((i12 >> 15) & 112) | (i18 & 896));
            c0691n = c0691n2;
            androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
            androidx.compose.ui.p pVarQ2 = AbstractC0451b.q(AbstractC0760q.k(mVar, "actionIcons"), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, f12, CropImageView.DEFAULT_ASPECT_RATIO, 11);
            c0691n.U(733328855);
            androidx.compose.ui.layout.H hC3 = AbstractC0463n.c(iVar, false, c0691n);
            c0691n.U(-1323940314);
            int i19 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M4 = c0691n.m();
            androidx.compose.runtime.internal.a aVarL4 = AbstractC0760q.l(pVarQ2);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hC3, function6);
            C0663c.R(c0691n, interfaceC0688l0M4, function7);
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i19))) {
                androidx.appcompat.widget.d1.v(i19, c0691n, i19, function8);
            }
            aVarL4.invoke(new androidx.compose.runtime.x0(c0691n), c0691n, 0);
            c0691n.U(2058660585);
            j9 = j3;
            int i20 = 8 | ((i14 >> 6) & 112);
            function5 = function4;
            C0663c.a(androidx.compose.foundation.text.o.f(j9, h11), function5, c0691n, i20);
            androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
            androidx.appcompat.widget.d1.z(c0691n, false, true, false);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            final Function2 function9 = function5;
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.AppBarKt$TopAppBarLayout$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i21) {
                    AbstractC0625s.f(pVar, f10, j, j2, j9, function2, b10, f11, interfaceC0459j, interfaceC0457h, i3, z10, function3, function9, interfaceC0683j2, C0663c.V(i10 | 1), C0663c.V(i11));
                }
            };
        }
    }
}
