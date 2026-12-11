package androidx.compose.material3;

import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.graphics.AbstractC0720c;
import androidx.compose.ui.graphics.AbstractC0738v;
import androidx.compose.ui.graphics.C0729l;
import androidx.compose.ui.graphics.C0731n;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.layout.C0750g;
import androidx.compose.ui.platform.AbstractC0801d0;
import androidx.compose.ui.platform.AbstractC0825p0;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p285y.AbstractC2208x;

/* JADX INFO: renamed from: androidx.compose.material3.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0613p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.ui.p f10390a = androidx.compose.foundation.layout.j0.l(androidx.compose.ui.m.f11532a, AbstractC2208x.f39084a);

    /* JADX WARN: Code duplicated, block: B:102:0x015b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0169  */
    /* JADX WARN: Code duplicated, block: B:106:0x0173  */
    /* JADX WARN: Code duplicated, block: B:110:0x0198  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00dc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:75:0x00de  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:89:0x0120  */
    /* JADX WARN: Code duplicated, block: B:91:0x012a  */
    /* JADX WARN: Code duplicated, block: B:92:0x012c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0133  */
    /* JADX WARN: Code duplicated, block: B:97:0x0137  */
    /* JADX WARN: Code duplicated, block: B:99:0x0149  */
    public static final void a(final androidx.compose.ui.graphics.painter.b bVar, final String str, androidx.compose.ui.p pVar, long j, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        androidx.compose.ui.graphics.painter.b bVar2;
        int i11;
        androidx.compose.ui.p pVar2;
        long j2;
        int i12;
        androidx.compose.ui.p pVar3;
        long j3;
        boolean z10;
        Object objJ;
        C0729l c0729l;
        ColorFilter porterDuffColorFilter;
        androidx.compose.ui.p pVarB;
        final androidx.compose.ui.p pVar4;
        final long j9;
        long jC;
        boolean z11;
        Object objJ2;
        C0699r0 c0699r0S;
        int i13;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-2142239481);
        if ((i10 & 1) != 0) {
            i11 = i3 | 6;
            bVar2 = bVar;
        } else {
            bVar2 = bVar;
            if ((i3 & 6) == 0) {
                i11 = (c0691n.h(bVar2) ? 4 : 2) | i3;
            } else {
                i11 = i3;
            }
        }
        if ((i10 & 2) != 0) {
            i11 |= 48;
        } else if ((i3 & 48) == 0) {
            i11 |= c0691n.f(str) ? 32 : 16;
        }
        int i14 = i10 & 4;
        if (i14 == 0) {
            if ((i3 & 384) == 0) {
                pVar2 = pVar;
                i11 |= c0691n.f(pVar2) ? 256 : 128;
            }
            if ((i3 & 3072) == 0) {
                j2 = j;
                if ((i10 & 8) == 0 || !c0691n.e(j2)) {
                    i13 = 1024;
                } else {
                    i13 = 2048;
                }
                i11 |= i13;
            } else {
                j2 = j;
            }
            if ((i11 & 1171) == 1170 || !c0691n.z()) {
                c0691n.P();
                i12 = i3 & 1;
                pVar3 = androidx.compose.ui.m.f11532a;
                if (i12 != 0 || c0691n.y()) {
                    if (i14 != 0) {
                        pVar2 = pVar3;
                    }
                    if ((i10 & 8) != 0) {
                        j2 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                        i11 &= -7169;
                    }
                } else {
                    c0691n.N();
                    if ((i10 & 8) != 0) {
                        i11 &= -7169;
                    }
                }
                j3 = j2;
                c0691n.r();
                c0691n.U(69356724);
                z10 = (((i11 & 7168) ^ 3072) <= 2048 && c0691n.e(j3)) || (i11 & 3072) == 2048;
                objJ = c0691n.J();
                androidx.compose.runtime.T t3 = C0681i.f10754a;
                if (z10 || objJ == t3) {
                    if (C0737u.c(j3, C0737u.f11263f)) {
                        c0729l = null;
                    } else {
                        if (Build.VERSION.SDK_INT >= 29) {
                            porterDuffColorFilter = C0731n.f11246a.a(j3, 5);
                        } else {
                            porterDuffColorFilter = new PorterDuffColorFilter(androidx.compose.ui.graphics.C.s(j3), AbstractC0720c.b(5));
                        }
                        c0729l = new C0729l(j3, 5, porterDuffColorFilter);
                    }
                    objJ = c0729l;
                    c0691n.d0(objJ);
                }
                AbstractC0738v abstractC0738v = (AbstractC0738v) objJ;
                c0691n.q(false);
                c0691n.U(69356847);
                if (str != null) {
                    c0691n.U(69356912);
                    if ((i11 & 112) == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objJ2 = c0691n.J();
                    if (z11 || objJ2 == t3) {
                        objJ2 = new Function1() { // from class: androidx.compose.material3.IconKt$Icon$semantics$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.semantics.v) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                androidx.compose.ui.semantics.t.k(vVar, str);
                                androidx.compose.ui.semantics.t.p(vVar, 5);
                            }
                        };
                        c0691n.d0(objJ2);
                    }
                    c0691n.q(false);
                    pVarB = androidx.compose.ui.semantics.n.b(pVar3, false, (Function1) objJ2);
                } else {
                    pVarB = pVar3;
                }
                c0691n.q(false);
                Function1 function1 = AbstractC0825p0.f11982a;
                if (F.f.a(bVar2.c(), F.f.c)) {
                    pVar3 = f10390a;
                } else {
                    jC = bVar2.c();
                    if (Float.isInfinite(F.f.d(jC)) && Float.isInfinite(F.f.b(jC))) {
                        pVar3 = f10390a;
                    }
                }
                AbstractC0463n.a(androidx.compose.ui.draw.f.g(pVar2.f0(pVar3), bVar2, null, C0750g.f11503a, CropImageView.DEFAULT_ASPECT_RATIO, abstractC0738v, 22).f0(pVarB), c0691n, 0);
                pVar4 = pVar2;
                j9 = j3;
            } else {
                c0691n.N();
                pVar4 = pVar2;
                j9 = j2;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.IconKt$Icon$3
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
                        AbstractC0613p1.a(bVar, str, pVar4, j9, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 384;
        pVar2 = pVar;
        if ((i3 & 3072) == 0) {
            j2 = j;
            if ((i10 & 8) == 0) {
                i13 = 1024;
            } else {
                i13 = 1024;
            }
            i11 |= i13;
        } else {
            j2 = j;
        }
        if ((i11 & 1171) == 1170) {
            c0691n.P();
            i12 = i3 & 1;
            pVar3 = androidx.compose.ui.m.f11532a;
            if (i12 != 0) {
                if (i14 != 0) {
                    pVar2 = pVar3;
                }
                if ((i10 & 8) != 0) {
                    j2 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                    i11 &= -7169;
                }
            } else {
                if (i14 != 0) {
                    pVar2 = pVar3;
                }
                if ((i10 & 8) != 0) {
                    j2 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                    i11 &= -7169;
                }
            }
            j3 = j2;
            c0691n.r();
            c0691n.U(69356724);
            if (((i11 & 7168) ^ 3072) <= 2048) {
            }
            objJ = c0691n.J();
            androidx.compose.runtime.T t8 = C0681i.f10754a;
            if (z10) {
                if (C0737u.c(j3, C0737u.f11263f)) {
                    c0729l = null;
                } else {
                    if (Build.VERSION.SDK_INT >= 29) {
                        porterDuffColorFilter = C0731n.f11246a.a(j3, 5);
                    } else {
                        porterDuffColorFilter = new PorterDuffColorFilter(androidx.compose.ui.graphics.C.s(j3), AbstractC0720c.b(5));
                    }
                    c0729l = new C0729l(j3, 5, porterDuffColorFilter);
                }
                objJ = c0729l;
                c0691n.d0(objJ);
            } else {
                if (C0737u.c(j3, C0737u.f11263f)) {
                    c0729l = null;
                } else {
                    if (Build.VERSION.SDK_INT >= 29) {
                        porterDuffColorFilter = C0731n.f11246a.a(j3, 5);
                    } else {
                        porterDuffColorFilter = new PorterDuffColorFilter(androidx.compose.ui.graphics.C.s(j3), AbstractC0720c.b(5));
                    }
                    c0729l = new C0729l(j3, 5, porterDuffColorFilter);
                }
                objJ = c0729l;
                c0691n.d0(objJ);
            }
            AbstractC0738v abstractC0738v2 = (AbstractC0738v) objJ;
            c0691n.q(false);
            c0691n.U(69356847);
            if (str != null) {
                c0691n.U(69356912);
                if ((i11 & 112) == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objJ2 = c0691n.J();
                if (z11) {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.IconKt$Icon$semantics$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.k(vVar, str);
                            androidx.compose.ui.semantics.t.p(vVar, 5);
                        }
                    };
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.IconKt$Icon$semantics$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.k(vVar, str);
                            androidx.compose.ui.semantics.t.p(vVar, 5);
                        }
                    };
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                pVarB = androidx.compose.ui.semantics.n.b(pVar3, false, (Function1) objJ2);
            } else {
                pVarB = pVar3;
            }
            c0691n.q(false);
            Function1 function2 = AbstractC0825p0.f11982a;
            if (F.f.a(bVar2.c(), F.f.c)) {
                jC = bVar2.c();
                if (Float.isInfinite(F.f.d(jC))) {
                    pVar3 = f10390a;
                }
            } else {
                pVar3 = f10390a;
            }
            AbstractC0463n.a(androidx.compose.ui.draw.f.g(pVar2.f0(pVar3), bVar2, null, C0750g.f11503a, CropImageView.DEFAULT_ASPECT_RATIO, abstractC0738v2, 22).f0(pVarB), c0691n, 0);
            pVar4 = pVar2;
            j9 = j3;
        } else {
            c0691n.P();
            i12 = i3 & 1;
            pVar3 = androidx.compose.ui.m.f11532a;
            if (i12 != 0) {
                if (i14 != 0) {
                    pVar2 = pVar3;
                }
                if ((i10 & 8) != 0) {
                    j2 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                    i11 &= -7169;
                }
            } else {
                if (i14 != 0) {
                    pVar2 = pVar3;
                }
                if ((i10 & 8) != 0) {
                    j2 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                    i11 &= -7169;
                }
            }
            j3 = j2;
            c0691n.r();
            c0691n.U(69356724);
            if (((i11 & 7168) ^ 3072) <= 2048) {
            }
            objJ = c0691n.J();
            androidx.compose.runtime.T t10 = C0681i.f10754a;
            if (z10) {
                if (C0737u.c(j3, C0737u.f11263f)) {
                    c0729l = null;
                } else {
                    if (Build.VERSION.SDK_INT >= 29) {
                        porterDuffColorFilter = C0731n.f11246a.a(j3, 5);
                    } else {
                        porterDuffColorFilter = new PorterDuffColorFilter(androidx.compose.ui.graphics.C.s(j3), AbstractC0720c.b(5));
                    }
                    c0729l = new C0729l(j3, 5, porterDuffColorFilter);
                }
                objJ = c0729l;
                c0691n.d0(objJ);
            } else {
                if (C0737u.c(j3, C0737u.f11263f)) {
                    c0729l = null;
                } else {
                    if (Build.VERSION.SDK_INT >= 29) {
                        porterDuffColorFilter = C0731n.f11246a.a(j3, 5);
                    } else {
                        porterDuffColorFilter = new PorterDuffColorFilter(androidx.compose.ui.graphics.C.s(j3), AbstractC0720c.b(5));
                    }
                    c0729l = new C0729l(j3, 5, porterDuffColorFilter);
                }
                objJ = c0729l;
                c0691n.d0(objJ);
            }
            AbstractC0738v abstractC0738v3 = (AbstractC0738v) objJ;
            c0691n.q(false);
            c0691n.U(69356847);
            if (str != null) {
                c0691n.U(69356912);
                if ((i11 & 112) == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objJ2 = c0691n.J();
                if (z11) {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.IconKt$Icon$semantics$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.k(vVar, str);
                            androidx.compose.ui.semantics.t.p(vVar, 5);
                        }
                    };
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.IconKt$Icon$semantics$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.k(vVar, str);
                            androidx.compose.ui.semantics.t.p(vVar, 5);
                        }
                    };
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                pVarB = androidx.compose.ui.semantics.n.b(pVar3, false, (Function1) objJ2);
            } else {
                pVarB = pVar3;
            }
            c0691n.q(false);
            Function1 function3 = AbstractC0825p0.f11982a;
            if (F.f.a(bVar2.c(), F.f.c)) {
                jC = bVar2.c();
                if (Float.isInfinite(F.f.d(jC))) {
                    pVar3 = f10390a;
                }
            } else {
                pVar3 = f10390a;
            }
            AbstractC0463n.a(androidx.compose.ui.draw.f.g(pVar2.f0(pVar3), bVar2, null, C0750g.f11503a, CropImageView.DEFAULT_ASPECT_RATIO, abstractC0738v3, 22).f0(pVarB), c0691n, 0);
            pVar4 = pVar2;
            j9 = j3;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.IconKt$Icon$3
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
                    AbstractC0613p1.a(bVar, str, pVar4, j9, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:76:0x0118  */
    /* JADX WARN: Code duplicated, block: B:79:0x0122  */
    /* JADX WARN: Code duplicated, block: B:82:0x013b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0147  */
    /* JADX WARN: Code duplicated, block: B:85:0x014e  */
    /* JADX WARN: Code duplicated, block: B:87:0x015f  */
    /* JADX WARN: Code duplicated, block: B:92:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    public static final void b(final androidx.compose.ui.graphics.vector.e eVar, final String str, androidx.compose.ui.p pVar, long j, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        final androidx.compose.ui.p pVar2;
        final long j2;
        androidx.compose.ui.p pVar3;
        androidx.compose.ui.p pVar4;
        long j3;
        T.b bVar;
        boolean zF;
        Object objJ;
        long jA;
        float fD;
        float fB;
        long j9;
        int i12;
        C0729l c0729l;
        ColorFilter porterDuffColorFilter;
        C0699r0 c0699r0S;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-126890956);
        if ((i10 & 1) != 0) {
            i11 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i11 = (c0691n.f(eVar) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        if ((i10 & 2) != 0) {
            i11 |= 48;
        } else if ((i3 & 48) == 0) {
            i11 |= c0691n.f(str) ? 32 : 16;
        }
        int i13 = i10 & 4;
        if (i13 == 0) {
            if ((i3 & 384) == 0) {
                pVar2 = pVar;
                i11 |= c0691n.f(pVar2) ? 256 : 128;
            }
            if ((i3 & 3072) == 0) {
                if ((i10 & 8) == 0) {
                    j2 = j;
                    int i14 = c0691n.e(j2) ? 2048 : 1024;
                    i11 |= i14;
                } else {
                    j2 = j;
                }
                i11 |= i14;
            } else {
                j2 = j;
            }
            if ((i11 & 1171) == 1170 || !c0691n.z()) {
                c0691n.P();
                if ((i3 & 1) != 0 || c0691n.y()) {
                    if (i13 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if ((i10 & 8) != 0) {
                        i11 &= -7169;
                        pVar4 = pVar3;
                        j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                    } else {
                        pVar4 = pVar3;
                    }
                    c0691n.r();
                    c0691n.U(1413834416);
                    bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                    Integer numValueOf = Integer.valueOf(eVar.j);
                    c0691n.U(511388516);
                    zF = c0691n.f(numValueOf) | c0691n.f(bVar);
                    objJ = c0691n.J();
                    if (!zF || objJ == C0681i.f10754a) {
                        androidx.compose.ui.graphics.vector.b bVar2 = new androidx.compose.ui.graphics.vector.b();
                        androidx.compose.ui.graphics.vector.r.d(bVar2, eVar.f11301f);
                        jA = com.bumptech.glide.d.a(bVar.k0(eVar.f11298b), bVar.k0(eVar.c));
                        fD = eVar.f11299d;
                        fB = eVar.f11300e;
                        if (Float.isNaN(fD)) {
                            fD = F.f.d(jA);
                        }
                        if (Float.isNaN(fB)) {
                            fB = F.f.b(jA);
                        }
                        long jA2 = com.bumptech.glide.d.a(fD, fB);
                        androidx.compose.ui.graphics.vector.x xVar = new androidx.compose.ui.graphics.vector.x(bVar2);
                        String str2 = eVar.f11297a;
                        j9 = eVar.f11302g;
                        i12 = eVar.f11303h;
                        if (j9 != C0737u.f11263f) {
                            if (Build.VERSION.SDK_INT >= 29) {
                                porterDuffColorFilter = C0731n.f11246a.a(j9, i12);
                            } else {
                                porterDuffColorFilter = new PorterDuffColorFilter(androidx.compose.ui.graphics.C.s(j9), AbstractC0720c.b(i12));
                            }
                            c0729l = new C0729l(j9, i12, porterDuffColorFilter);
                        } else {
                            c0729l = null;
                        }
                        boolean z10 = eVar.f11304i;
                        xVar.f11350f.setValue(new F.f(jA));
                        xVar.f11351g.setValue(Boolean.valueOf(z10));
                        androidx.compose.ui.graphics.vector.q qVar = xVar.f11352h;
                        qVar.f11340g.setValue(c0729l);
                        qVar.f11342i.setValue(new F.f(jA2));
                        qVar.c = str2;
                        c0691n.d0(xVar);
                        objJ = xVar;
                    } else {
                        pVar4 = pVar4;
                        j3 = j3;
                    }
                    c0691n.q(false);
                    c0691n.q(false);
                    androidx.compose.ui.p pVar5 = pVar4;
                    long j10 = j3;
                    a((androidx.compose.ui.graphics.vector.x) objJ, str, pVar5, j10, c0691n, (i11 & 112) | 8 | (i11 & 896) | (i11 & 7168), 0);
                    pVar2 = pVar5;
                    j2 = j10;
                } else {
                    c0691n.N();
                    if ((i10 & 8) != 0) {
                        i11 &= -7169;
                    }
                    pVar4 = pVar2;
                }
                j3 = j2;
                c0691n.r();
                c0691n.U(1413834416);
                bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                Integer numValueOf2 = Integer.valueOf(eVar.j);
                c0691n.U(511388516);
                zF = c0691n.f(numValueOf2) | c0691n.f(bVar);
                objJ = c0691n.J();
                if (zF) {
                    androidx.compose.ui.graphics.vector.b bVar3 = new androidx.compose.ui.graphics.vector.b();
                    androidx.compose.ui.graphics.vector.r.d(bVar3, eVar.f11301f);
                    jA = com.bumptech.glide.d.a(bVar.k0(eVar.f11298b), bVar.k0(eVar.c));
                    fD = eVar.f11299d;
                    fB = eVar.f11300e;
                    if (Float.isNaN(fD)) {
                        fD = F.f.d(jA);
                    }
                    if (Float.isNaN(fB)) {
                        fB = F.f.b(jA);
                    }
                    long jA3 = com.bumptech.glide.d.a(fD, fB);
                    androidx.compose.ui.graphics.vector.x xVar2 = new androidx.compose.ui.graphics.vector.x(bVar3);
                    String str3 = eVar.f11297a;
                    j9 = eVar.f11302g;
                    i12 = eVar.f11303h;
                    if (j9 != C0737u.f11263f) {
                        if (Build.VERSION.SDK_INT >= 29) {
                            porterDuffColorFilter = C0731n.f11246a.a(j9, i12);
                        } else {
                            porterDuffColorFilter = new PorterDuffColorFilter(androidx.compose.ui.graphics.C.s(j9), AbstractC0720c.b(i12));
                        }
                        c0729l = new C0729l(j9, i12, porterDuffColorFilter);
                    } else {
                        c0729l = null;
                    }
                    boolean z11 = eVar.f11304i;
                    xVar2.f11350f.setValue(new F.f(jA));
                    xVar2.f11351g.setValue(Boolean.valueOf(z11));
                    androidx.compose.ui.graphics.vector.q qVar2 = xVar2.f11352h;
                    qVar2.f11340g.setValue(c0729l);
                    qVar2.f11342i.setValue(new F.f(jA3));
                    qVar2.c = str3;
                    c0691n.d0(xVar2);
                    objJ = xVar2;
                } else {
                    androidx.compose.ui.graphics.vector.b bVar4 = new androidx.compose.ui.graphics.vector.b();
                    androidx.compose.ui.graphics.vector.r.d(bVar4, eVar.f11301f);
                    jA = com.bumptech.glide.d.a(bVar.k0(eVar.f11298b), bVar.k0(eVar.c));
                    fD = eVar.f11299d;
                    fB = eVar.f11300e;
                    if (Float.isNaN(fD)) {
                        fD = F.f.d(jA);
                    }
                    if (Float.isNaN(fB)) {
                        fB = F.f.b(jA);
                    }
                    long jA4 = com.bumptech.glide.d.a(fD, fB);
                    androidx.compose.ui.graphics.vector.x xVar3 = new androidx.compose.ui.graphics.vector.x(bVar4);
                    String str4 = eVar.f11297a;
                    j9 = eVar.f11302g;
                    i12 = eVar.f11303h;
                    if (j9 != C0737u.f11263f) {
                        if (Build.VERSION.SDK_INT >= 29) {
                            porterDuffColorFilter = C0731n.f11246a.a(j9, i12);
                        } else {
                            porterDuffColorFilter = new PorterDuffColorFilter(androidx.compose.ui.graphics.C.s(j9), AbstractC0720c.b(i12));
                        }
                        c0729l = new C0729l(j9, i12, porterDuffColorFilter);
                    } else {
                        c0729l = null;
                    }
                    boolean z12 = eVar.f11304i;
                    xVar3.f11350f.setValue(new F.f(jA));
                    xVar3.f11351g.setValue(Boolean.valueOf(z12));
                    androidx.compose.ui.graphics.vector.q qVar3 = xVar3.f11352h;
                    qVar3.f11340g.setValue(c0729l);
                    qVar3.f11342i.setValue(new F.f(jA4));
                    qVar3.c = str4;
                    c0691n.d0(xVar3);
                    objJ = xVar3;
                }
                c0691n.q(false);
                c0691n.q(false);
                androidx.compose.ui.p pVar6 = pVar4;
                long j11 = j3;
                a((androidx.compose.ui.graphics.vector.x) objJ, str, pVar6, j11, c0691n, (i11 & 112) | 8 | (i11 & 896) | (i11 & 7168), 0);
                pVar2 = pVar6;
                j2 = j11;
            } else {
                c0691n.N();
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.IconKt$Icon$1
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
                        AbstractC0613p1.b(eVar, str, pVar2, j2, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 384;
        pVar2 = pVar;
        if ((i3 & 3072) == 0) {
            if ((i10 & 8) == 0) {
                j2 = j;
                if (c0691n.e(j2)) {
                }
                i11 |= i14;
            } else {
                j2 = j;
            }
            i11 |= i14;
        } else {
            j2 = j;
        }
        if ((i11 & 1171) == 1170) {
            c0691n.P();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i10 & 8) != 0) {
                    i11 &= -7169;
                    pVar4 = pVar3;
                    j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                } else {
                    pVar4 = pVar3;
                    j3 = j2;
                }
            } else {
                if (i13 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i10 & 8) != 0) {
                    i11 &= -7169;
                    pVar4 = pVar3;
                    j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                } else {
                    pVar4 = pVar3;
                    j3 = j2;
                }
            }
            c0691n.r();
            c0691n.U(1413834416);
            bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
            Integer numValueOf3 = Integer.valueOf(eVar.j);
            c0691n.U(511388516);
            zF = c0691n.f(numValueOf3) | c0691n.f(bVar);
            objJ = c0691n.J();
            if (zF) {
                androidx.compose.ui.graphics.vector.b bVar5 = new androidx.compose.ui.graphics.vector.b();
                androidx.compose.ui.graphics.vector.r.d(bVar5, eVar.f11301f);
                jA = com.bumptech.glide.d.a(bVar.k0(eVar.f11298b), bVar.k0(eVar.c));
                fD = eVar.f11299d;
                fB = eVar.f11300e;
                if (Float.isNaN(fD)) {
                    fD = F.f.d(jA);
                }
                if (Float.isNaN(fB)) {
                    fB = F.f.b(jA);
                }
                long jA5 = com.bumptech.glide.d.a(fD, fB);
                androidx.compose.ui.graphics.vector.x xVar4 = new androidx.compose.ui.graphics.vector.x(bVar5);
                String str5 = eVar.f11297a;
                j9 = eVar.f11302g;
                i12 = eVar.f11303h;
                if (j9 != C0737u.f11263f) {
                    if (Build.VERSION.SDK_INT >= 29) {
                        porterDuffColorFilter = C0731n.f11246a.a(j9, i12);
                    } else {
                        porterDuffColorFilter = new PorterDuffColorFilter(androidx.compose.ui.graphics.C.s(j9), AbstractC0720c.b(i12));
                    }
                    c0729l = new C0729l(j9, i12, porterDuffColorFilter);
                } else {
                    c0729l = null;
                }
                boolean z13 = eVar.f11304i;
                xVar4.f11350f.setValue(new F.f(jA));
                xVar4.f11351g.setValue(Boolean.valueOf(z13));
                androidx.compose.ui.graphics.vector.q qVar4 = xVar4.f11352h;
                qVar4.f11340g.setValue(c0729l);
                qVar4.f11342i.setValue(new F.f(jA5));
                qVar4.c = str5;
                c0691n.d0(xVar4);
                objJ = xVar4;
            } else {
                androidx.compose.ui.graphics.vector.b bVar6 = new androidx.compose.ui.graphics.vector.b();
                androidx.compose.ui.graphics.vector.r.d(bVar6, eVar.f11301f);
                jA = com.bumptech.glide.d.a(bVar.k0(eVar.f11298b), bVar.k0(eVar.c));
                fD = eVar.f11299d;
                fB = eVar.f11300e;
                if (Float.isNaN(fD)) {
                    fD = F.f.d(jA);
                }
                if (Float.isNaN(fB)) {
                    fB = F.f.b(jA);
                }
                long jA6 = com.bumptech.glide.d.a(fD, fB);
                androidx.compose.ui.graphics.vector.x xVar5 = new androidx.compose.ui.graphics.vector.x(bVar6);
                String str6 = eVar.f11297a;
                j9 = eVar.f11302g;
                i12 = eVar.f11303h;
                if (j9 != C0737u.f11263f) {
                    if (Build.VERSION.SDK_INT >= 29) {
                        porterDuffColorFilter = C0731n.f11246a.a(j9, i12);
                    } else {
                        porterDuffColorFilter = new PorterDuffColorFilter(androidx.compose.ui.graphics.C.s(j9), AbstractC0720c.b(i12));
                    }
                    c0729l = new C0729l(j9, i12, porterDuffColorFilter);
                } else {
                    c0729l = null;
                }
                boolean z14 = eVar.f11304i;
                xVar5.f11350f.setValue(new F.f(jA));
                xVar5.f11351g.setValue(Boolean.valueOf(z14));
                androidx.compose.ui.graphics.vector.q qVar5 = xVar5.f11352h;
                qVar5.f11340g.setValue(c0729l);
                qVar5.f11342i.setValue(new F.f(jA6));
                qVar5.c = str6;
                c0691n.d0(xVar5);
                objJ = xVar5;
            }
            c0691n.q(false);
            c0691n.q(false);
            androidx.compose.ui.p pVar7 = pVar4;
            long j12 = j3;
            a((androidx.compose.ui.graphics.vector.x) objJ, str, pVar7, j12, c0691n, (i11 & 112) | 8 | (i11 & 896) | (i11 & 7168), 0);
            pVar2 = pVar7;
            j2 = j12;
        } else {
            c0691n.P();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i10 & 8) != 0) {
                    i11 &= -7169;
                    pVar4 = pVar3;
                    j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                } else {
                    pVar4 = pVar3;
                    j3 = j2;
                }
            } else {
                if (i13 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if ((i10 & 8) != 0) {
                    i11 &= -7169;
                    pVar4 = pVar3;
                    j3 = ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a;
                } else {
                    pVar4 = pVar3;
                    j3 = j2;
                }
            }
            c0691n.r();
            c0691n.U(1413834416);
            bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
            Integer numValueOf4 = Integer.valueOf(eVar.j);
            c0691n.U(511388516);
            zF = c0691n.f(numValueOf4) | c0691n.f(bVar);
            objJ = c0691n.J();
            if (zF) {
                androidx.compose.ui.graphics.vector.b bVar7 = new androidx.compose.ui.graphics.vector.b();
                androidx.compose.ui.graphics.vector.r.d(bVar7, eVar.f11301f);
                jA = com.bumptech.glide.d.a(bVar.k0(eVar.f11298b), bVar.k0(eVar.c));
                fD = eVar.f11299d;
                fB = eVar.f11300e;
                if (Float.isNaN(fD)) {
                    fD = F.f.d(jA);
                }
                if (Float.isNaN(fB)) {
                    fB = F.f.b(jA);
                }
                long jA7 = com.bumptech.glide.d.a(fD, fB);
                androidx.compose.ui.graphics.vector.x xVar6 = new androidx.compose.ui.graphics.vector.x(bVar7);
                String str7 = eVar.f11297a;
                j9 = eVar.f11302g;
                i12 = eVar.f11303h;
                if (j9 != C0737u.f11263f) {
                    if (Build.VERSION.SDK_INT >= 29) {
                        porterDuffColorFilter = C0731n.f11246a.a(j9, i12);
                    } else {
                        porterDuffColorFilter = new PorterDuffColorFilter(androidx.compose.ui.graphics.C.s(j9), AbstractC0720c.b(i12));
                    }
                    c0729l = new C0729l(j9, i12, porterDuffColorFilter);
                } else {
                    c0729l = null;
                }
                boolean z15 = eVar.f11304i;
                xVar6.f11350f.setValue(new F.f(jA));
                xVar6.f11351g.setValue(Boolean.valueOf(z15));
                androidx.compose.ui.graphics.vector.q qVar6 = xVar6.f11352h;
                qVar6.f11340g.setValue(c0729l);
                qVar6.f11342i.setValue(new F.f(jA7));
                qVar6.c = str7;
                c0691n.d0(xVar6);
                objJ = xVar6;
            } else {
                androidx.compose.ui.graphics.vector.b bVar8 = new androidx.compose.ui.graphics.vector.b();
                androidx.compose.ui.graphics.vector.r.d(bVar8, eVar.f11301f);
                jA = com.bumptech.glide.d.a(bVar.k0(eVar.f11298b), bVar.k0(eVar.c));
                fD = eVar.f11299d;
                fB = eVar.f11300e;
                if (Float.isNaN(fD)) {
                    fD = F.f.d(jA);
                }
                if (Float.isNaN(fB)) {
                    fB = F.f.b(jA);
                }
                long jA8 = com.bumptech.glide.d.a(fD, fB);
                androidx.compose.ui.graphics.vector.x xVar7 = new androidx.compose.ui.graphics.vector.x(bVar8);
                String str8 = eVar.f11297a;
                j9 = eVar.f11302g;
                i12 = eVar.f11303h;
                if (j9 != C0737u.f11263f) {
                    if (Build.VERSION.SDK_INT >= 29) {
                        porterDuffColorFilter = C0731n.f11246a.a(j9, i12);
                    } else {
                        porterDuffColorFilter = new PorterDuffColorFilter(androidx.compose.ui.graphics.C.s(j9), AbstractC0720c.b(i12));
                    }
                    c0729l = new C0729l(j9, i12, porterDuffColorFilter);
                } else {
                    c0729l = null;
                }
                boolean z16 = eVar.f11304i;
                xVar7.f11350f.setValue(new F.f(jA));
                xVar7.f11351g.setValue(Boolean.valueOf(z16));
                androidx.compose.ui.graphics.vector.q qVar7 = xVar7.f11352h;
                qVar7.f11340g.setValue(c0729l);
                qVar7.f11342i.setValue(new F.f(jA8));
                qVar7.c = str8;
                c0691n.d0(xVar7);
                objJ = xVar7;
            }
            c0691n.q(false);
            c0691n.q(false);
            androidx.compose.ui.p pVar8 = pVar4;
            long j13 = j3;
            a((androidx.compose.ui.graphics.vector.x) objJ, str, pVar8, j13, c0691n, (i11 & 112) | 8 | (i11 & 896) | (i11 & 7168), 0);
            pVar2 = pVar8;
            j2 = j13;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.IconKt$Icon$1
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
                    AbstractC0613p1.b(eVar, str, pVar2, j2, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }
}
