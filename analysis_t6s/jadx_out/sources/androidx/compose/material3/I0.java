package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.C0456g;
import androidx.compose.foundation.layout.C0458i;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import com.iflytek.sparkchain.utils.DataUtil;
import com.ugreen.iot.R;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f9901a = 8;

    /* JADX WARN: Code duplicated, block: B:116:0x029a  */
    /* JADX WARN: Code duplicated, block: B:117:0x029c  */
    /* JADX WARN: Code duplicated, block: B:120:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:121:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:128:0x02b4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v21, types: [androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r3v11, types: [androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$5, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r3v12, types: [androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$6, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r6v14, types: [androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$3, kotlin.jvm.internal.Lambda] */
    public static final void a(final Long l3, final Long l10, Function2 function2, final M m2, final p119ic.i iVar, final C0 c10, final D2 d10, final C0656z0 c0656z0, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        p119ic.i iVar2;
        D2 d11;
        Object c0652y0;
        int i11;
        ?? r3;
        Object obj;
        C0691n c0691n;
        int i12;
        boolean z10;
        boolean z11;
        boolean z12;
        Object objJ;
        C0691n c0691n2;
        final Function2 function3 = function2;
        C0691n c0691n3 = (C0691n) interfaceC0683j;
        c0691n3.V(-607499086);
        if ((i3 & 6) == 0) {
            i10 = (c0691n3.f(l3) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n3.f(l10) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n3.h(function3) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i10 |= c0691n3.h(m2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            iVar2 = iVar;
            i10 |= c0691n3.h(iVar2) ? 16384 : 8192;
        } else {
            iVar2 = iVar;
        }
        if ((196608 & i3) == 0) {
            i10 |= (i3 & 262144) == 0 ? c0691n3.f(c10) : c0691n3.h(c10) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((1572864 & i3) == 0) {
            d11 = d10;
            i10 |= c0691n3.f(d11) ? 1048576 : 524288;
        } else {
            d11 = d10;
        }
        if ((12582912 & i3) == 0) {
            i10 |= c0691n3.f(c0656z0) ? 8388608 : 4194304;
        }
        if ((i10 & 4793491) == 4793490 && c0691n3.z()) {
            c0691n3.N();
            c0691n2 = c0691n3;
        } else {
            Locale localeF = AbstractC0581j.F(c0691n3);
            c0691n3.U(1694771901);
            boolean zF = c0691n3.f(localeF);
            Object objJ2 = c0691n3.J();
            androidx.compose.runtime.T t3 = C0681i.f10754a;
            if (zF || objJ2 == t3) {
                objJ2 = m2.c(localeF);
                c0691n3.d0(objJ2);
            }
            C0644w0 c0644w0 = (C0644w0) objJ2;
            c0691n3.q(false);
            String strL = AbstractC0581j.L(c0691n3, R.string.m3c_date_input_invalid_for_pattern);
            String strL2 = AbstractC0581j.L(c0691n3, R.string.m3c_date_input_invalid_year_range);
            String strL3 = AbstractC0581j.L(c0691n3, R.string.m3c_date_input_invalid_not_allowed);
            String strL4 = AbstractC0581j.L(c0691n3, R.string.m3c_date_range_input_invalid_range_input);
            c0691n3.U(1694772328);
            boolean zF2 = c0691n3.f(c0644w0) | ((i10 & 458752) == 131072 || ((i10 & 262144) != 0 && c0691n3.f(c10)));
            Object objJ3 = c0691n3.J();
            if (zF2 || objJ3 == t3) {
                i11 = i10;
                r3 = 0;
                c0652y0 = new C0652y0(iVar2, d11, c0644w0, c10, strL, strL2, strL3, strL4);
                c0644w0 = c0644w0;
                c0691n3.d0(c0652y0);
            } else {
                int i13 = i10;
                c0652y0 = objJ3;
                i11 = i13;
                r3 = 0;
            }
            C0652y0 c0652y1 = (C0652y0) c0652y0;
            c0691n3.q(r3);
            c0652y1.f10563f = l3;
            c0652y1.f10564g = l10;
            androidx.compose.foundation.layout.W w = AbstractC0648x0.f10543a;
            androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
            androidx.compose.ui.p pVarM = AbstractC0451b.m(mVar, w);
            C0456g c0456g = AbstractC0460k.f8723a;
            C0458i c0458iG = AbstractC0460k.g(f9901a);
            c0691n3.U(693286680);
            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0458iG, androidx.compose.ui.b.f11024i, c0691n3);
            c0691n3.U(-1323940314);
            int i14 = c0691n3.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarM);
            c0691n3.X();
            if (c0691n3.f10797O) {
                c0691n3.l(aVar);
            } else {
                c0691n3.g0();
            }
            C0663c.R(c0691n3, hA, C0775g.f11722f);
            C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
            Function2 function4 = C0775g.f11723g;
            if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i14))) {
                androidx.appcompat.widget.d1.v(i14, c0691n3, i14, function4);
            }
            androidx.appcompat.widget.d1.w(r3, aVarL, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
            final String upperCase = c0644w0.f10529a.toUpperCase(Locale.ROOT);
            kotlin.jvm.internal.h.f(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            final String strL5 = AbstractC0581j.L(c0691n3, R.string.m3c_date_range_picker_start_headline);
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.f8707a;
            androidx.compose.ui.p pVarA = f0Var.a(mVar, 0.5f);
            c0691n3.U(1849029901);
            int i15 = i11 & 896;
            int i16 = i11 & 112;
            boolean z13 = (i15 == 256) | (i16 == 32);
            Object objJ4 = c0691n3.J();
            if (z13) {
                obj = t3;
            } else {
                if (objJ4 == obj) {
                }
                obj = t3;
                c0691n3.q(false);
                int i17 = i11 & 7168;
                int i18 = (i11 >> 21) & 14;
                Object obj2 = obj;
                c0691n = c0691n3;
                i12 = i11;
                AbstractC0648x0.b(pVarA, l3, (Function1) objJ4, m2, androidx.compose.runtime.internal.b.b(c0691n3, 801434508, new Function2() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) {
                        invoke((InterfaceC0683j) obj3, ((Number) obj4).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                        if ((i19 & 3) == 2) {
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            if (c0691n4.z()) {
                                c0691n4.N();
                                return;
                            }
                        }
                        String str = strL5;
                        C0691n c0691n5 = (C0691n) interfaceC0683j2;
                        c0691n5.U(-2126787323);
                        boolean zF3 = c0691n5.f(strL5) | c0691n5.f(upperCase);
                        final String str2 = strL5;
                        final String str3 = upperCase;
                        Object objJ5 = c0691n5.J();
                        if (zF3 || objJ5 == C0681i.f10754a) {
                            objJ5 = new Function1() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                    invoke((androidx.compose.ui.semantics.v) obj3);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                    androidx.compose.ui.semantics.t.k(vVar, str2 + ", " + str3);
                                }
                            };
                            c0691n5.d0(objJ5);
                        }
                        c0691n5.q(false);
                        z3.b(str, androidx.compose.ui.semantics.n.b(androidx.compose.ui.m.f11532a, false, (Function1) objJ5), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0691n5, 0, 0, 131068);
                    }
                }), androidx.compose.runtime.internal.b.b(c0691n3, 665407211, new Function2() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) {
                        invoke((InterfaceC0683j) obj3, ((Number) obj4).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                        if ((i19 & 3) == 2) {
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            if (c0691n4.z()) {
                                c0691n4.N();
                                return;
                            }
                        }
                        z3.b(upperCase, androidx.compose.ui.semantics.n.a(androidx.compose.ui.m.f11532a, new Function1() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$3.1
                            public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                invoke((androidx.compose.ui.semantics.v) obj3);
                                return kotlin.m.f33901a;
                            }
                        }), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131068);
                    }
                }), 1, c0652y1, c0644w0, localeF, c0656z0, c0691n, ((i11 << 3) & 112) | 1794048 | i17, i18);
                final String strL6 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_end_headline);
                androidx.compose.ui.p pVarA2 = f0Var.a(mVar, 0.5f);
                c0691n.U(1849030941);
                if (i15 == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if ((i12 & 14) == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z10 | z11;
                objJ = c0691n.J();
                if (!z12 || objJ == obj2) {
                    function3 = function2;
                    objJ = new Function1() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                            invoke((Long) obj3);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(Long l11) {
                            function3.invoke(l3, l11);
                        }
                    };
                    c0691n.d0(objJ);
                } else {
                    function3 = function2;
                }
                c0691n.q(false);
                AbstractC0648x0.b(pVarA2, l10, (Function1) objJ, m2, androidx.compose.runtime.internal.b.b(c0691n, 911487285, new Function2() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) {
                        invoke((InterfaceC0683j) obj3, ((Number) obj4).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                        if ((i19 & 3) == 2) {
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            if (c0691n4.z()) {
                                c0691n4.N();
                                return;
                            }
                        }
                        String str = strL6;
                        C0691n c0691n5 = (C0691n) interfaceC0683j2;
                        c0691n5.U(-2126786279);
                        boolean zF3 = c0691n5.f(strL6) | c0691n5.f(upperCase);
                        final String str2 = strL6;
                        final String str3 = upperCase;
                        Object objJ5 = c0691n5.J();
                        if (zF3 || objJ5 == C0681i.f10754a) {
                            objJ5 = new Function1() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$5$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                    invoke((androidx.compose.ui.semantics.v) obj3);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                    androidx.compose.ui.semantics.t.k(vVar, str2 + ", " + str3);
                                }
                            };
                            c0691n5.d0(objJ5);
                        }
                        c0691n5.q(false);
                        z3.b(str, androidx.compose.ui.semantics.n.b(androidx.compose.ui.m.f11532a, false, (Function1) objJ5), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0691n5, 0, 0, 131068);
                    }
                }), androidx.compose.runtime.internal.b.b(c0691n, -961726252, new Function2() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4) {
                        invoke((InterfaceC0683j) obj3, ((Number) obj4).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                        if ((i19 & 3) == 2) {
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            if (c0691n4.z()) {
                                c0691n4.N();
                                return;
                            }
                        }
                        z3.b(upperCase, androidx.compose.ui.semantics.n.a(androidx.compose.ui.m.f11532a, new Function1() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$6.1
                            public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                invoke((androidx.compose.ui.semantics.v) obj3);
                                return kotlin.m.f33901a;
                            }
                        }), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131068);
                    }
                }), 2, c0652y1, c0644w0, localeF, c0656z0, c0691n, i16 | 1794048 | i17, i18);
                androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
                c0691n2 = c0691n;
            }
            obj = t3;
            objJ4 = new Function1() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                    invoke((Long) obj3);
                    return kotlin.m.f33901a;
                }

                public final void invoke(Long l11) {
                    function3.invoke(l11, l10);
                }
            };
            c0691n3.d0(objJ4);
            obj = t3;
            c0691n3.q(false);
            int i19 = i11 & 7168;
            int i110 = (i11 >> 21) & 14;
            Object obj3 = obj;
            c0691n = c0691n3;
            i12 = i11;
            AbstractC0648x0.b(pVarA, l3, (Function1) objJ4, m2, androidx.compose.runtime.internal.b.b(c0691n3, 801434508, new Function2() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj4, Object obj5) {
                    invoke((InterfaceC0683j) obj4, ((Number) obj5).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i111) {
                    if ((i111 & 3) == 2) {
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        if (c0691n4.z()) {
                            c0691n4.N();
                            return;
                        }
                    }
                    String str = strL5;
                    C0691n c0691n5 = (C0691n) interfaceC0683j2;
                    c0691n5.U(-2126787323);
                    boolean zF3 = c0691n5.f(strL5) | c0691n5.f(upperCase);
                    final String str2 = strL5;
                    final String str3 = upperCase;
                    Object objJ5 = c0691n5.J();
                    if (zF3 || objJ5 == C0681i.f10754a) {
                        objJ5 = new Function1() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                                invoke((androidx.compose.ui.semantics.v) obj4);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                androidx.compose.ui.semantics.t.k(vVar, str2 + ", " + str3);
                            }
                        };
                        c0691n5.d0(objJ5);
                    }
                    c0691n5.q(false);
                    z3.b(str, androidx.compose.ui.semantics.n.b(androidx.compose.ui.m.f11532a, false, (Function1) objJ5), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0691n5, 0, 0, 131068);
                }
            }), androidx.compose.runtime.internal.b.b(c0691n3, 665407211, new Function2() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj4, Object obj5) {
                    invoke((InterfaceC0683j) obj4, ((Number) obj5).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i111) {
                    if ((i111 & 3) == 2) {
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        if (c0691n4.z()) {
                            c0691n4.N();
                            return;
                        }
                    }
                    z3.b(upperCase, androidx.compose.ui.semantics.n.a(androidx.compose.ui.m.f11532a, new Function1() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$3.1
                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                            invoke((androidx.compose.ui.semantics.v) obj4);
                            return kotlin.m.f33901a;
                        }
                    }), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131068);
                }
            }), 1, c0652y1, c0644w0, localeF, c0656z0, c0691n, ((i11 << 3) & 112) | 1794048 | i19, i110);
            final String strL7 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_end_headline);
            androidx.compose.ui.p pVarA3 = f0Var.a(mVar, 0.5f);
            c0691n.U(1849030941);
            if (i15 == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            if ((i12 & 14) == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = z10 | z11;
            objJ = c0691n.J();
            if (z12) {
                function3 = function2;
                objJ = new Function1() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                        invoke((Long) obj4);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(Long l11) {
                        function3.invoke(l3, l11);
                    }
                };
                c0691n.d0(objJ);
            } else {
                function3 = function2;
                objJ = new Function1() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                        invoke((Long) obj4);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(Long l11) {
                        function3.invoke(l3, l11);
                    }
                };
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            AbstractC0648x0.b(pVarA3, l10, (Function1) objJ, m2, androidx.compose.runtime.internal.b.b(c0691n, 911487285, new Function2() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj4, Object obj5) {
                    invoke((InterfaceC0683j) obj4, ((Number) obj5).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i111) {
                    if ((i111 & 3) == 2) {
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        if (c0691n4.z()) {
                            c0691n4.N();
                            return;
                        }
                    }
                    String str = strL7;
                    C0691n c0691n5 = (C0691n) interfaceC0683j2;
                    c0691n5.U(-2126786279);
                    boolean zF3 = c0691n5.f(strL7) | c0691n5.f(upperCase);
                    final String str2 = strL7;
                    final String str3 = upperCase;
                    Object objJ5 = c0691n5.J();
                    if (zF3 || objJ5 == C0681i.f10754a) {
                        objJ5 = new Function1() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$5$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                                invoke((androidx.compose.ui.semantics.v) obj4);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                androidx.compose.ui.semantics.t.k(vVar, str2 + ", " + str3);
                            }
                        };
                        c0691n5.d0(objJ5);
                    }
                    c0691n5.q(false);
                    z3.b(str, androidx.compose.ui.semantics.n.b(androidx.compose.ui.m.f11532a, false, (Function1) objJ5), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0691n5, 0, 0, 131068);
                }
            }), androidx.compose.runtime.internal.b.b(c0691n, -961726252, new Function2() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj4, Object obj5) {
                    invoke((InterfaceC0683j) obj4, ((Number) obj5).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i111) {
                    if ((i111 & 3) == 2) {
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        if (c0691n4.z()) {
                            c0691n4.N();
                            return;
                        }
                    }
                    z3.b(upperCase, androidx.compose.ui.semantics.n.a(androidx.compose.ui.m.f11532a, new Function1() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$6.1
                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                            invoke((androidx.compose.ui.semantics.v) obj4);
                            return kotlin.m.f33901a;
                        }
                    }), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131068);
                }
            }), 2, c0652y1, c0644w0, localeF, c0656z0, c0691n, i16 | 1794048 | i19, i110);
            androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
            c0691n2 = c0691n;
        }
        C0699r0 c0699r0S = c0691n2.s();
        if (c0699r0S != null) {
            final Function2 function5 = function3;
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj4, Object obj5) {
                    invoke((InterfaceC0683j) obj4, ((Number) obj5).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                    I0.a(l3, l10, function5, m2, iVar, c10, d10, c0656z0, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }
}
