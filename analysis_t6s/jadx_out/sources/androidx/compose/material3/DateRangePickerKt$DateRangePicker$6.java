package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import com.iflytek.sparkchain.utils.DataUtil;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p285y.AbstractC2192g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class DateRangePickerKt$DateRangePicker$6 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0656z0 $colors;
    final /* synthetic */ C0 $dateFormatter;
    final /* synthetic */ Function2 $headline;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ boolean $showModeToggle;
    final /* synthetic */ L0 $state;
    final /* synthetic */ Function2 $title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateRangePickerKt$DateRangePicker$6(L0 l3, androidx.compose.ui.p pVar, C0 c10, Function2 function2, Function2 function3, boolean z10, C0656z0 c0656z0, int i3, int i10) {
        super(2);
        this.$state = l3;
        this.$modifier = pVar;
        this.$dateFormatter = c10;
        this.$title = function2;
        this.$headline = function3;
        this.$showModeToggle = z10;
        this.$colors = c0656z0;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006e  */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.compose.material3.DateRangePickerKt$DateRangePicker$4, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.compose.material3.DateRangePickerKt$DateRangePicker$5, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.compose.material3.DateRangePickerKt$DateRangePicker$2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r5v2, types: [androidx.compose.material3.DateRangePickerKt$DateRangePicker$3, kotlin.jvm.internal.Lambda] */
    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
        int i10;
        Function2 function2;
        int i11;
        androidx.compose.ui.p pVar;
        Function2 function3;
        C0691n c0691n;
        C0 c10;
        boolean z10;
        androidx.compose.ui.p pVar2;
        Function2 function4;
        Function2 function5;
        C0656z0 c0656z0;
        int i12;
        final L0 l3 = this.$state;
        androidx.compose.ui.p pVar3 = this.$modifier;
        final C0 c11 = this.$dateFormatter;
        Function2 function2B = this.$title;
        Function2 function2B2 = this.$headline;
        boolean z11 = this.$showModeToggle;
        final C0656z0 c0656z0C = this.$colors;
        int iV = C0663c.V(this.$$changed | 1);
        int i13 = this.$$default;
        androidx.compose.foundation.layout.W w = K0.f9921a;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(650830774);
        if ((i13 & 1) != 0) {
            i10 = iV | 6;
        } else if ((iV & 6) == 0) {
            i10 = (c0691n2.f(l3) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i14 = i13 & 2;
        if (i14 != 0) {
            i10 |= 48;
        } else if ((iV & 48) == 0) {
            i10 |= c0691n2.f(pVar3) ? 32 : 16;
        }
        if ((iV & 384) == 0) {
            if ((i13 & 4) != 0) {
                i12 = 128;
            } else {
                if ((iV & 512) == 0 ? c0691n2.f(c11) : c0691n2.h(c11)) {
                    i12 = 256;
                } else {
                    i12 = 128;
                }
            }
            i10 |= i12;
        }
        int i15 = i13 & 8;
        if (i15 != 0) {
            i10 |= 3072;
        } else if ((iV & 3072) == 0) {
            i10 |= c0691n2.h(function2B) ? 2048 : 1024;
        }
        int i16 = i13 & 16;
        if (i16 != 0) {
            i10 |= 24576;
        } else if ((iV & 24576) == 0) {
            i10 |= c0691n2.h(function2B2) ? 16384 : 8192;
        }
        int i17 = i13 & 32;
        int i18 = 196608;
        if (i17 != 0) {
            i10 |= i18;
        } else if ((iV & 196608) == 0) {
            i18 = c0691n2.g(z11) ? 131072 : DataUtil.SIZE_64K;
            i10 |= i18;
        }
        if ((iV & 1572864) == 0) {
            i10 |= ((i13 & 64) == 0 && c0691n2.f(c0656z0C)) ? 1048576 : 524288;
        }
        if ((i10 & 599187) == 599186 && c0691n2.z()) {
            c0691n2.N();
            c0691n = c0691n2;
            c0656z0 = c0656z0C;
            z10 = z11;
            function5 = function2B2;
            function4 = function2B;
            c10 = c11;
            pVar2 = pVar3;
        } else {
            c0691n2.P();
            int i19 = iV & 1;
            androidx.compose.runtime.T t3 = C0681i.f10754a;
            if (i19 == 0 || c0691n2.y()) {
                androidx.compose.ui.p pVar4 = i14 != 0 ? androidx.compose.ui.m.f11532a : pVar3;
                if ((i13 & 4) != 0) {
                    c0691n2.U(-1155307541);
                    Object objJ = c0691n2.J();
                    if (objJ == t3) {
                        A0 a2 = A0.f9781a;
                        objJ = new D0();
                        c0691n2.d0(objJ);
                    }
                    c11 = (C0) objJ;
                    c0691n2.q(false);
                    i10 &= -897;
                }
                if (i15 != 0) {
                    function2B = androidx.compose.runtime.internal.b.b(c0691n2, -162164694, new Function2() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$2
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                            if ((i20 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            J0.f9906a.c(((M0) l3).c(), AbstractC0451b.m(androidx.compose.ui.m.f11532a, K0.f9922b), interfaceC0683j2, 432, 0);
                        }
                    });
                }
                if (i16 != 0) {
                    function2B2 = androidx.compose.runtime.internal.b.b(c0691n2, -185279404, new Function2() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                            if ((i20 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            J0.f9906a.b(((M0) l3).e(), ((M0) l3).d(), ((M0) l3).c(), c11, AbstractC0451b.m(androidx.compose.ui.m.f11532a, K0.c), interfaceC0683j2, 221184, 0);
                        }
                    });
                }
                if (i17 != 0) {
                    z11 = true;
                }
                if ((i13 & 64) != 0) {
                    A0 a10 = A0.f9781a;
                    c0656z0C = A0.c(c0691n2);
                    i10 &= -3670017;
                }
                androidx.compose.ui.p pVar5 = pVar4;
                function2 = function2B;
                i11 = i10;
                pVar = pVar5;
                function3 = function2B2;
            } else {
                c0691n2.N();
                if ((i13 & 4) != 0) {
                    i10 &= -897;
                }
                if ((i13 & 64) != 0) {
                    i10 &= -3670017;
                }
                function2 = function2B;
                function3 = function2B2;
                i11 = i10;
                pVar = pVar3;
            }
            c0691n2.r();
            Locale localeF = AbstractC0581j.F(c0691n2);
            c0691n2.U(-1155306707);
            boolean zF = c0691n2.f(localeF);
            Object objJ2 = c0691n2.J();
            if (zF || objJ2 == t3) {
                objJ2 = AbstractC0581j.D(localeF);
                c0691n2.d0(objJ2);
            }
            final M m2 = (M) objJ2;
            c0691n2.q(false);
            androidx.compose.runtime.internal.a aVarB = z11 ? androidx.compose.runtime.internal.b.b(c0691n2, -1490010652, new Function2() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) {
                    if ((i20 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    androidx.compose.ui.p pVarM = AbstractC0451b.m(androidx.compose.ui.m.f11532a, F0.f9862d);
                    int iC = ((M0) l3).c();
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(-1467496949);
                    boolean zF2 = c0691n4.f(l3);
                    final L0 l10 = l3;
                    Object objJ3 = c0691n4.J();
                    if (zF2 || objJ3 == C0681i.f10754a) {
                        objJ3 = new Function1() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$4$1$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                m218invokevCnGnXg(((P0) obj).f9978a);
                                return kotlin.m.f33901a;
                            }

                            /* JADX INFO: renamed from: invoke-vCnGnXg, reason: not valid java name */
                            public final void m218invokevCnGnXg(int i21) {
                                M0 m3 = (M0) l10;
                                Long lE = m3.e();
                                if (lE != null) {
                                    m3.b(((M) m3.c).f(lE.longValue()).f9953e);
                                }
                                m3.f9939g.setValue(new P0(i21));
                            }
                        };
                        c0691n4.d0(objJ3);
                    }
                    c0691n4.q(false);
                    F0.d(pVarM, iC, (Function1) objJ3, c0691n4, 6);
                }
            }) : null;
            int i20 = ((i11 >> 3) & 14) | 14155776;
            int i21 = i11 >> 6;
            C0656z0 c0656z1 = c0656z0C;
            c0691n = c0691n2;
            F0.a(pVar, function2, function3, aVarB, c0656z1, Q3.a((O3) c0691n2.k(Q3.f9996a), AbstractC2192g.x), AbstractC2192g.w - K0.f9923d, androidx.compose.runtime.internal.b.b(c0691n2, -57534331, new Function2() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i22) {
                    if ((i22 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    Long lE = ((M0) l3).e();
                    Long lD = ((M0) l3).d();
                    long j = ((O) ((C0682i0) ((L5.a) l3).f3201d).getValue()).f9953e;
                    int iC = ((M0) l3).c();
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(-1467496213);
                    boolean zF2 = c0691n4.f(l3);
                    final L0 l10 = l3;
                    Object objJ3 = c0691n4.J();
                    androidx.compose.runtime.T t8 = C0681i.f10754a;
                    if (zF2 || objJ3 == t8) {
                        objJ3 = new Function2() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$1$1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Long) obj, (Long) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(Long l11, Long l12) {
                                try {
                                    ((M0) l10).f(l11, l12);
                                } catch (IllegalArgumentException unused) {
                                }
                            }
                        };
                        c0691n4.d0(objJ3);
                    }
                    Function2 function6 = (Function2) objJ3;
                    c0691n4.q(false);
                    c0691n4.U(-1467495707);
                    boolean zF3 = c0691n4.f(l3);
                    final L0 l11 = l3;
                    Object objJ4 = c0691n4.J();
                    if (zF3 || objJ4 == t8) {
                        objJ4 = new Function1() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePicker$5$2$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke(((Number) obj).longValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(long j2) {
                                ((L5.a) l11).b(j2);
                            }
                        };
                        c0691n4.d0(objJ4);
                    }
                    c0691n4.q(false);
                    K0.c(lE, lD, j, iC, function6, (Function1) objJ4, m2, (p119ic.i) ((L5.a) l3).f3200b, c11, null, c0656z0C, c0691n4, 0, 0);
                }
            }), c0691n, i20 | (i21 & 112) | (i21 & 896) | (i21 & 57344));
            c10 = c11;
            z10 = z11;
            pVar2 = pVar;
            function4 = function2;
            function5 = function3;
            c0656z0 = c0656z1;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new DateRangePickerKt$DateRangePicker$6(l3, pVar2, c10, function4, function5, z10, c0656z0, iV, i13);
        }
    }
}
