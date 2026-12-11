package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0460k;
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
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class J0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J0 f9906a = new J0();

    /* JADX WARN: Code duplicated, block: B:102:0x0160 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0162  */
    /* JADX WARN: Code duplicated, block: B:104:0x0164  */
    /* JADX WARN: Code duplicated, block: B:106:0x0167  */
    /* JADX WARN: Code duplicated, block: B:108:0x017b  */
    /* JADX WARN: Code duplicated, block: B:110:0x017f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0182  */
    /* JADX WARN: Code duplicated, block: B:113:0x0186  */
    /* JADX WARN: Code duplicated, block: B:114:0x0197  */
    /* JADX WARN: Code duplicated, block: B:115:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:118:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:120:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:123:0x022b  */
    /* JADX WARN: Code duplicated, block: B:124:0x022f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0242  */
    /* JADX WARN: Code duplicated, block: B:129:0x0250  */
    /* JADX WARN: Code duplicated, block: B:132:0x0261  */
    /* JADX WARN: Code duplicated, block: B:133:0x029d  */
    /* JADX WARN: Code duplicated, block: B:136:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:137:0x02f7  */
    public final void a(final Long l3, final Long l10, final int i3, final C0 c10, final androidx.compose.ui.p pVar, final String str, final String str2, final Function2 function2, final Function2 function3, final Function2 function4, InterfaceC0683j interfaceC0683j, final int i10, final int i11) {
        int i12;
        boolean z10;
        String str3;
        String strB;
        boolean z11;
        final String str4;
        final String str5;
        boolean zF;
        Object objJ;
        int i13;
        p051dc.a aVar;
        Function2 function5;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-820363420);
        if ((i10 & 6) == 0) {
            i12 = (c0691n.f(l3) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c0691n.f(l10) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= c0691n.d(i3) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= (i10 & 4096) == 0 ? c0691n.f(c10) : c0691n.h(c10) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c0691n.f(pVar) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i12 |= c0691n.f(str) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((1572864 & i10) == 0) {
            i12 |= c0691n.f(str2) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i12 |= c0691n.h(function2) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i12 |= c0691n.h(function3) ? 67108864 : 33554432;
        }
        if ((805306368 & i10) == 0) {
            i12 |= c0691n.h(function4) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
        }
        if ((306783379 & i12) == 306783378 && (i11 & 1) == 0 && c0691n.z()) {
            c0691n.N();
        } else {
            Locale localeF = AbstractC0581j.F(c0691n);
            String strB2 = ((D0) c10).b(l3, localeF, false);
            String strB3 = ((D0) c10).b(l10, localeF, false);
            D0 d10 = (D0) c10;
            String strB4 = d10.b(l3, localeF, true);
            c0691n.U(-1212631660);
            int i14 = i12;
            if (strB4 == null) {
                if (i3 == 0) {
                    c0691n.U(-1212631439);
                    strB4 = AbstractC0581j.L(c0691n, R.string.m3c_date_picker_no_selection_description);
                    z10 = false;
                    c0691n.q(false);
                } else {
                    z10 = false;
                    if (i3 == 1) {
                        c0691n.U(-1212631354);
                        strB4 = AbstractC0581j.L(c0691n, R.string.m3c_date_input_no_input_description);
                        c0691n.q(false);
                    } else {
                        c0691n.U(1063135767);
                        c0691n.q(false);
                        str3 = "";
                    }
                    c0691n.q(z10);
                    strB = d10.b(l10, localeF, true);
                    c0691n.U(-1212631233);
                    if (strB == null) {
                        if (i3 == 0) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (z14) {
                            c0691n.U(-1212631014);
                            String strL = AbstractC0581j.L(c0691n, R.string.m3c_date_picker_no_selection_description);
                            z11 = false;
                            c0691n.q(false);
                            strB = strL;
                        } else {
                            z11 = false;
                            if (i3 == 1) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if (z15) {
                                c0691n.U(-1212630929);
                                strB = AbstractC0581j.L(c0691n, R.string.m3c_date_input_no_input_description);
                                c0691n.q(false);
                            } else {
                                c0691n.U(1063148942);
                                c0691n.q(false);
                                strB = "";
                            }
                        }
                        c0691n.q(z11);
                        str4 = str + ": " + str3;
                        str5 = str2 + ": " + strB;
                        c0691n.U(-1212630615);
                        zF = c0691n.f(str4) | c0691n.f(str5);
                        objJ = c0691n.J();
                        if (zF || objJ == C0681i.f10754a) {
                            objJ = new Function1() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$4$1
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
                                    androidx.compose.ui.semantics.t.l(vVar, 0);
                                    androidx.compose.ui.semantics.t.k(vVar, str4 + ", " + str5);
                                }
                            };
                            c0691n.d0(objJ);
                        }
                        c0691n.q(false);
                        androidx.compose.ui.p pVarA = androidx.compose.ui.semantics.n.a(pVar, (Function1) objJ);
                        androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                        C0458i c0458iG = AbstractC0460k.g(4);
                        c0691n.U(693286680);
                        androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0458iG, hVar, c0691n);
                        c0691n.U(-1323940314);
                        i13 = c0691n.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
                        InterfaceC0776h.f11724n1.getClass();
                        aVar = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                        c0691n.X();
                        if (c0691n.f10797O) {
                            c0691n.l(aVar);
                        } else {
                            c0691n.g0();
                        }
                        C0663c.R(c0691n, hA, C0775g.f11722f);
                        C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
                        function5 = C0775g.f11723g;
                        if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i13))) {
                            androidx.appcompat.widget.d1.v(i13, c0691n, i13, function5);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n), c0691n, 2058660585);
                        if (strB2 != null) {
                            c0691n.U(1922100124);
                            z13 = true;
                            z12 = false;
                            z3.b(strB2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0691n, 0, 0, 131070);
                            c0691n.q(false);
                        } else {
                            z12 = false;
                            z13 = true;
                            c0691n.U(1922100193);
                            function2.invoke(c0691n, Integer.valueOf((i14 >> 21) & 14));
                            c0691n.q(false);
                        }
                        function4.invoke(c0691n, Integer.valueOf((i14 >> 27) & 14));
                        if (strB3 != null) {
                            c0691n.U(1922100319);
                            z3.b(strB3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0691n, 0, 0, 131070);
                            c0691n.q(z12);
                        } else {
                            c0691n.U(1922100386);
                            function3.invoke(c0691n, Integer.valueOf((i14 >> 24) & 14));
                            c0691n.q(z12);
                        }
                        androidx.appcompat.widget.d1.A(c0691n, z12, z13, z12, z12);
                    } else {
                        z11 = false;
                    }
                    c0691n.q(z11);
                    str4 = str + ": " + str3;
                    str5 = str2 + ": " + strB;
                    c0691n.U(-1212630615);
                    zF = c0691n.f(str4) | c0691n.f(str5);
                    objJ = c0691n.J();
                    if (zF) {
                        objJ = new Function1() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$4$1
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
                                androidx.compose.ui.semantics.t.l(vVar, 0);
                                androidx.compose.ui.semantics.t.k(vVar, str4 + ", " + str5);
                            }
                        };
                        c0691n.d0(objJ);
                    } else {
                        objJ = new Function1() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$4$1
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
                                androidx.compose.ui.semantics.t.l(vVar, 0);
                                androidx.compose.ui.semantics.t.k(vVar, str4 + ", " + str5);
                            }
                        };
                        c0691n.d0(objJ);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarA2 = androidx.compose.ui.semantics.n.a(pVar, (Function1) objJ);
                    androidx.compose.ui.h hVar2 = androidx.compose.ui.b.j;
                    C0458i c0458iG2 = AbstractC0460k.g(4);
                    c0691n.U(693286680);
                    androidx.compose.ui.layout.H hA2 = androidx.compose.foundation.layout.d0.a(c0458iG2, hVar2, c0691n);
                    c0691n.U(-1323940314);
                    i13 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M2 = c0691n.m();
                    InterfaceC0776h.f11724n1.getClass();
                    aVar = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarA2);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    C0663c.R(c0691n, hA2, C0775g.f11722f);
                    C0663c.R(c0691n, interfaceC0688l0M2, C0775g.f11721e);
                    function5 = C0775g.f11723g;
                    if (c0691n.f10797O) {
                        androidx.appcompat.widget.d1.v(i13, c0691n, i13, function5);
                    } else {
                        androidx.appcompat.widget.d1.v(i13, c0691n, i13, function5);
                    }
                    androidx.appcompat.widget.d1.w(0, aVarL2, new androidx.compose.runtime.x0(c0691n), c0691n, 2058660585);
                    if (strB2 != null) {
                        c0691n.U(1922100124);
                        z13 = true;
                        z12 = false;
                        z3.b(strB2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0691n, 0, 0, 131070);
                        c0691n.q(false);
                    } else {
                        z12 = false;
                        z13 = true;
                        c0691n.U(1922100193);
                        function2.invoke(c0691n, Integer.valueOf((i14 >> 21) & 14));
                        c0691n.q(false);
                    }
                    function4.invoke(c0691n, Integer.valueOf((i14 >> 27) & 14));
                    if (strB3 != null) {
                        c0691n.U(1922100319);
                        z3.b(strB3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0691n, 0, 0, 131070);
                        c0691n.q(z12);
                    } else {
                        c0691n.U(1922100386);
                        function3.invoke(c0691n, Integer.valueOf((i14 >> 24) & 14));
                        c0691n.q(z12);
                    }
                    androidx.appcompat.widget.d1.A(c0691n, z12, z13, z12, z12);
                }
            } else {
                z10 = false;
            }
            str3 = strB4;
            c0691n.q(z10);
            strB = d10.b(l10, localeF, true);
            c0691n.U(-1212631233);
            if (strB == null) {
                if (i3 == 0) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (z14) {
                    c0691n.U(-1212631014);
                    String strL2 = AbstractC0581j.L(c0691n, R.string.m3c_date_picker_no_selection_description);
                    z11 = false;
                    c0691n.q(false);
                    strB = strL2;
                } else {
                    z11 = false;
                    if (i3 == 1) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if (z15) {
                        c0691n.U(-1212630929);
                        strB = AbstractC0581j.L(c0691n, R.string.m3c_date_input_no_input_description);
                        c0691n.q(false);
                    } else {
                        c0691n.U(1063148942);
                        c0691n.q(false);
                        strB = "";
                    }
                }
                c0691n.q(z11);
                str4 = str + ": " + str3;
                str5 = str2 + ": " + strB;
                c0691n.U(-1212630615);
                zF = c0691n.f(str4) | c0691n.f(str5);
                objJ = c0691n.J();
                if (zF) {
                    objJ = new Function1() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$4$1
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
                            androidx.compose.ui.semantics.t.l(vVar, 0);
                            androidx.compose.ui.semantics.t.k(vVar, str4 + ", " + str5);
                        }
                    };
                    c0691n.d0(objJ);
                } else {
                    objJ = new Function1() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$4$1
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
                            androidx.compose.ui.semantics.t.l(vVar, 0);
                            androidx.compose.ui.semantics.t.k(vVar, str4 + ", " + str5);
                        }
                    };
                    c0691n.d0(objJ);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarA3 = androidx.compose.ui.semantics.n.a(pVar, (Function1) objJ);
                androidx.compose.ui.h hVar3 = androidx.compose.ui.b.j;
                C0458i c0458iG3 = AbstractC0460k.g(4);
                c0691n.U(693286680);
                androidx.compose.ui.layout.H hA3 = androidx.compose.foundation.layout.d0.a(c0458iG3, hVar3, c0691n);
                c0691n.U(-1323940314);
                i13 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M3 = c0691n.m();
                InterfaceC0776h.f11724n1.getClass();
                aVar = C0775g.f11719b;
                androidx.compose.runtime.internal.a aVarL3 = AbstractC0760q.l(pVarA3);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hA3, C0775g.f11722f);
                C0663c.R(c0691n, interfaceC0688l0M3, C0775g.f11721e);
                function5 = C0775g.f11723g;
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i13, c0691n, i13, function5);
                } else {
                    androidx.appcompat.widget.d1.v(i13, c0691n, i13, function5);
                }
                androidx.appcompat.widget.d1.w(0, aVarL3, new androidx.compose.runtime.x0(c0691n), c0691n, 2058660585);
                if (strB2 != null) {
                    c0691n.U(1922100124);
                    z13 = true;
                    z12 = false;
                    z3.b(strB2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0691n, 0, 0, 131070);
                    c0691n.q(false);
                } else {
                    z12 = false;
                    z13 = true;
                    c0691n.U(1922100193);
                    function2.invoke(c0691n, Integer.valueOf((i14 >> 21) & 14));
                    c0691n.q(false);
                }
                function4.invoke(c0691n, Integer.valueOf((i14 >> 27) & 14));
                if (strB3 != null) {
                    c0691n.U(1922100319);
                    z3.b(strB3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0691n, 0, 0, 131070);
                    c0691n.q(z12);
                } else {
                    c0691n.U(1922100386);
                    function3.invoke(c0691n, Integer.valueOf((i14 >> 24) & 14));
                    c0691n.q(z12);
                }
                androidx.appcompat.widget.d1.A(c0691n, z12, z13, z12, z12);
            } else {
                z11 = false;
            }
            c0691n.q(z11);
            str4 = str + ": " + str3;
            str5 = str2 + ": " + strB;
            c0691n.U(-1212630615);
            zF = c0691n.f(str4) | c0691n.f(str5);
            objJ = c0691n.J();
            if (zF) {
                objJ = new Function1() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$4$1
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
                        androidx.compose.ui.semantics.t.l(vVar, 0);
                        androidx.compose.ui.semantics.t.k(vVar, str4 + ", " + str5);
                    }
                };
                c0691n.d0(objJ);
            } else {
                objJ = new Function1() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$4$1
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
                        androidx.compose.ui.semantics.t.l(vVar, 0);
                        androidx.compose.ui.semantics.t.k(vVar, str4 + ", " + str5);
                    }
                };
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            androidx.compose.ui.p pVarA4 = androidx.compose.ui.semantics.n.a(pVar, (Function1) objJ);
            androidx.compose.ui.h hVar4 = androidx.compose.ui.b.j;
            C0458i c0458iG4 = AbstractC0460k.g(4);
            c0691n.U(693286680);
            androidx.compose.ui.layout.H hA4 = androidx.compose.foundation.layout.d0.a(c0458iG4, hVar4, c0691n);
            c0691n.U(-1323940314);
            i13 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M4 = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL4 = AbstractC0760q.l(pVarA4);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hA4, C0775g.f11722f);
            C0663c.R(c0691n, interfaceC0688l0M4, C0775g.f11721e);
            function5 = C0775g.f11723g;
            if (c0691n.f10797O) {
                androidx.appcompat.widget.d1.v(i13, c0691n, i13, function5);
            } else {
                androidx.appcompat.widget.d1.v(i13, c0691n, i13, function5);
            }
            androidx.appcompat.widget.d1.w(0, aVarL4, new androidx.compose.runtime.x0(c0691n), c0691n, 2058660585);
            if (strB2 != null) {
                c0691n.U(1922100124);
                z13 = true;
                z12 = false;
                z3.b(strB2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0691n, 0, 0, 131070);
                c0691n.q(false);
            } else {
                z12 = false;
                z13 = true;
                c0691n.U(1922100193);
                function2.invoke(c0691n, Integer.valueOf((i14 >> 21) & 14));
                c0691n.q(false);
            }
            function4.invoke(c0691n, Integer.valueOf((i14 >> 27) & 14));
            if (strB3 != null) {
                c0691n.U(1922100319);
                z3.b(strB3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0691n, 0, 0, 131070);
                c0691n.q(z12);
            } else {
                c0691n.U(1922100386);
                function3.invoke(c0691n, Integer.valueOf((i14 >> 24) & 14));
                c0691n.q(z12);
            }
            androidx.appcompat.widget.d1.A(c0691n, z12, z13, z12, z12);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$6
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
                    this.$tmp7_rcvr.a(l3, l10, i3, c10, pVar, str, str2, function2, function3, function4, interfaceC0683j2, C0663c.V(i10 | 1), C0663c.V(i11));
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:46:0x007c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x0097  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:67:0x00af  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:81:0x0116  */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v2, types: [androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r9v1, types: [androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$2, kotlin.jvm.internal.Lambda] */
    public final void b(final Long l3, final Long l10, final int i3, final C0 c10, androidx.compose.ui.p pVar, InterfaceC0683j interfaceC0683j, final int i10, final int i11) {
        Long l11;
        int i12;
        Long l12;
        int i13;
        int i14;
        boolean zH;
        int i15;
        int i16;
        final androidx.compose.ui.p pVar2;
        int i17;
        int i18;
        androidx.compose.ui.p pVar3;
        C0699r0 c0699r0S;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1611069472);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            l11 = l3;
        } else {
            l11 = l3;
            if ((i10 & 6) == 0) {
                i12 = (c0691n.f(l11) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) == 0) {
            if ((i10 & 48) == 0) {
                l12 = l10;
                i12 |= c0691n.f(l12) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                if ((i10 & 384) == 0) {
                    i13 = i3;
                    if (c0691n.d(i13)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                if ((i11 & 8) != 0) {
                    i12 |= 3072;
                } else if ((i10 & 3072) == 0) {
                    if ((i10 & 4096) == 0) {
                        zH = c0691n.f(c10);
                    } else {
                        zH = c0691n.h(c10);
                    }
                    if (zH) {
                        i15 = 2048;
                    } else {
                        i15 = 1024;
                    }
                    i12 |= i15;
                }
                i16 = i11 & 16;
                if (i16 != 0) {
                    if ((i10 & 24576) == 0) {
                        pVar2 = pVar;
                        if (c0691n.f(pVar2)) {
                            i17 = 16384;
                        } else {
                            i17 = 8192;
                        }
                        i12 |= i17;
                    }
                    if ((i11 & 32) != 0) {
                        i12 |= 196608;
                    } else if ((i10 & 196608) == 0) {
                        if (c0691n.f(this)) {
                            i18 = 131072;
                        } else {
                            i18 = DataUtil.SIZE_64K;
                        }
                        i12 |= i18;
                    }
                    if ((74899 & i12) == 74898 || !c0691n.z()) {
                        if (i16 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        final String strL = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_start_headline);
                        final String strL2 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_end_headline);
                        a(l11, l12, i13, c10, pVar3, strL, strL2, androidx.compose.runtime.internal.b.b(c0691n, 482821121, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                                if ((i19 & 3) == 2) {
                                    C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                    if (c0691n2.z()) {
                                        c0691n2.N();
                                        return;
                                    }
                                }
                                z3.b(strL, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                            }
                        }), androidx.compose.runtime.internal.b.b(c0691n, -1522669758, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                                if ((i19 & 3) == 2) {
                                    C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                    if (c0691n2.z()) {
                                        c0691n2.N();
                                        return;
                                    }
                                }
                                z3.b(strL2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                            }
                        }), AbstractC0592l0.f10319a, c0691n, (i12 & 14) | 918552576 | (i12 & 112) | (i12 & 896) | (i12 & 7168) | (57344 & i12), (i12 >> 15) & 14);
                        pVar2 = pVar3;
                    } else {
                        c0691n.N();
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                                this.$tmp0_rcvr.b(l3, l10, i3, c10, pVar2, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                            }
                        };
                    }
                }
                i12 |= 24576;
                pVar2 = pVar;
                if ((i11 & 32) != 0) {
                    i12 |= 196608;
                } else if ((i10 & 196608) == 0) {
                    if (c0691n.f(this)) {
                        i18 = 131072;
                    } else {
                        i18 = DataUtil.SIZE_64K;
                    }
                    i12 |= i18;
                }
                if ((74899 & i12) == 74898) {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    final String strL3 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_start_headline);
                    final String strL4 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_end_headline);
                    a(l11, l12, i13, c10, pVar3, strL3, strL4, androidx.compose.runtime.internal.b.b(c0691n, 482821121, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                            if ((i19 & 3) == 2) {
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            z3.b(strL3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                        }
                    }), androidx.compose.runtime.internal.b.b(c0691n, -1522669758, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                            if ((i19 & 3) == 2) {
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            z3.b(strL4, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                        }
                    }), AbstractC0592l0.f10319a, c0691n, (i12 & 14) | 918552576 | (i12 & 112) | (i12 & 896) | (i12 & 7168) | (57344 & i12), (i12 >> 15) & 14);
                    pVar2 = pVar3;
                } else {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    final String strL5 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_start_headline);
                    final String strL6 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_end_headline);
                    a(l11, l12, i13, c10, pVar3, strL5, strL6, androidx.compose.runtime.internal.b.b(c0691n, 482821121, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                            if ((i19 & 3) == 2) {
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            z3.b(strL5, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                        }
                    }), androidx.compose.runtime.internal.b.b(c0691n, -1522669758, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                            if ((i19 & 3) == 2) {
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            z3.b(strL6, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                        }
                    }), AbstractC0592l0.f10319a, c0691n, (i12 & 14) | 918552576 | (i12 & 112) | (i12 & 896) | (i12 & 7168) | (57344 & i12), (i12 >> 15) & 14);
                    pVar2 = pVar3;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                            this.$tmp0_rcvr.b(l3, l10, i3, c10, pVar2, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                        }
                    };
                }
            }
            i12 |= 384;
            i13 = i3;
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if ((i10 & 4096) == 0) {
                    zH = c0691n.f(c10);
                } else {
                    zH = c0691n.h(c10);
                }
                if (zH) {
                    i15 = 2048;
                } else {
                    i15 = 1024;
                }
                i12 |= i15;
            }
            i16 = i11 & 16;
            if (i16 != 0) {
                if ((i10 & 24576) == 0) {
                    pVar2 = pVar;
                    if (c0691n.f(pVar2)) {
                        i17 = 16384;
                    } else {
                        i17 = 8192;
                    }
                    i12 |= i17;
                }
                if ((i11 & 32) != 0) {
                    i12 |= 196608;
                } else if ((i10 & 196608) == 0) {
                    if (c0691n.f(this)) {
                        i18 = 131072;
                    } else {
                        i18 = DataUtil.SIZE_64K;
                    }
                    i12 |= i18;
                }
                if ((74899 & i12) == 74898) {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    final String strL7 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_start_headline);
                    final String strL8 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_end_headline);
                    a(l11, l12, i13, c10, pVar3, strL7, strL8, androidx.compose.runtime.internal.b.b(c0691n, 482821121, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                            if ((i19 & 3) == 2) {
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            z3.b(strL7, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                        }
                    }), androidx.compose.runtime.internal.b.b(c0691n, -1522669758, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                            if ((i19 & 3) == 2) {
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            z3.b(strL8, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                        }
                    }), AbstractC0592l0.f10319a, c0691n, (i12 & 14) | 918552576 | (i12 & 112) | (i12 & 896) | (i12 & 7168) | (57344 & i12), (i12 >> 15) & 14);
                    pVar2 = pVar3;
                } else {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    final String strL9 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_start_headline);
                    final String strL10 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_end_headline);
                    a(l11, l12, i13, c10, pVar3, strL9, strL10, androidx.compose.runtime.internal.b.b(c0691n, 482821121, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                            if ((i19 & 3) == 2) {
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            z3.b(strL9, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                        }
                    }), androidx.compose.runtime.internal.b.b(c0691n, -1522669758, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                            if ((i19 & 3) == 2) {
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            z3.b(strL10, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                        }
                    }), AbstractC0592l0.f10319a, c0691n, (i12 & 14) | 918552576 | (i12 & 112) | (i12 & 896) | (i12 & 7168) | (57344 & i12), (i12 >> 15) & 14);
                    pVar2 = pVar3;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                            this.$tmp0_rcvr.b(l3, l10, i3, c10, pVar2, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                        }
                    };
                }
            }
            i12 |= 24576;
            pVar2 = pVar;
            if ((i11 & 32) != 0) {
                i12 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if (c0691n.f(this)) {
                    i18 = 131072;
                } else {
                    i18 = DataUtil.SIZE_64K;
                }
                i12 |= i18;
            }
            if ((74899 & i12) == 74898) {
                if (i16 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                final String strL11 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_start_headline);
                final String strL12 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_end_headline);
                a(l11, l12, i13, c10, pVar3, strL11, strL12, androidx.compose.runtime.internal.b.b(c0691n, 482821121, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                        if ((i19 & 3) == 2) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        z3.b(strL11, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                    }
                }), androidx.compose.runtime.internal.b.b(c0691n, -1522669758, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                        if ((i19 & 3) == 2) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        z3.b(strL12, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                    }
                }), AbstractC0592l0.f10319a, c0691n, (i12 & 14) | 918552576 | (i12 & 112) | (i12 & 896) | (i12 & 7168) | (57344 & i12), (i12 >> 15) & 14);
                pVar2 = pVar3;
            } else {
                if (i16 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                final String strL13 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_start_headline);
                final String strL14 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_end_headline);
                a(l11, l12, i13, c10, pVar3, strL13, strL14, androidx.compose.runtime.internal.b.b(c0691n, 482821121, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                        if ((i19 & 3) == 2) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        z3.b(strL13, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                    }
                }), androidx.compose.runtime.internal.b.b(c0691n, -1522669758, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                        if ((i19 & 3) == 2) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        z3.b(strL14, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                    }
                }), AbstractC0592l0.f10319a, c0691n, (i12 & 14) | 918552576 | (i12 & 112) | (i12 & 896) | (i12 & 7168) | (57344 & i12), (i12 >> 15) & 14);
                pVar2 = pVar3;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                        this.$tmp0_rcvr.b(l3, l10, i3, c10, pVar2, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                    }
                };
            }
        }
        i12 |= 48;
        l12 = l10;
        if ((i11 & 4) != 0) {
            if ((i10 & 384) == 0) {
                i13 = i3;
                if (c0691n.d(i13)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if ((i10 & 4096) == 0) {
                    zH = c0691n.f(c10);
                } else {
                    zH = c0691n.h(c10);
                }
                if (zH) {
                    i15 = 2048;
                } else {
                    i15 = 1024;
                }
                i12 |= i15;
            }
            i16 = i11 & 16;
            if (i16 != 0) {
                if ((i10 & 24576) == 0) {
                    pVar2 = pVar;
                    if (c0691n.f(pVar2)) {
                        i17 = 16384;
                    } else {
                        i17 = 8192;
                    }
                    i12 |= i17;
                }
                if ((i11 & 32) != 0) {
                    i12 |= 196608;
                } else if ((i10 & 196608) == 0) {
                    if (c0691n.f(this)) {
                        i18 = 131072;
                    } else {
                        i18 = DataUtil.SIZE_64K;
                    }
                    i12 |= i18;
                }
                if ((74899 & i12) == 74898) {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    final String strL15 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_start_headline);
                    final String strL16 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_end_headline);
                    a(l11, l12, i13, c10, pVar3, strL15, strL16, androidx.compose.runtime.internal.b.b(c0691n, 482821121, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                            if ((i19 & 3) == 2) {
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            z3.b(strL15, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                        }
                    }), androidx.compose.runtime.internal.b.b(c0691n, -1522669758, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                            if ((i19 & 3) == 2) {
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            z3.b(strL16, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                        }
                    }), AbstractC0592l0.f10319a, c0691n, (i12 & 14) | 918552576 | (i12 & 112) | (i12 & 896) | (i12 & 7168) | (57344 & i12), (i12 >> 15) & 14);
                    pVar2 = pVar3;
                } else {
                    if (i16 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    final String strL17 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_start_headline);
                    final String strL18 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_end_headline);
                    a(l11, l12, i13, c10, pVar3, strL17, strL18, androidx.compose.runtime.internal.b.b(c0691n, 482821121, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                            if ((i19 & 3) == 2) {
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            z3.b(strL17, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                        }
                    }), androidx.compose.runtime.internal.b.b(c0691n, -1522669758, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                            if ((i19 & 3) == 2) {
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            z3.b(strL18, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                        }
                    }), AbstractC0592l0.f10319a, c0691n, (i12 & 14) | 918552576 | (i12 & 112) | (i12 & 896) | (i12 & 7168) | (57344 & i12), (i12 >> 15) & 14);
                    pVar2 = pVar3;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                            this.$tmp0_rcvr.b(l3, l10, i3, c10, pVar2, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                        }
                    };
                }
            }
            i12 |= 24576;
            pVar2 = pVar;
            if ((i11 & 32) != 0) {
                i12 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if (c0691n.f(this)) {
                    i18 = 131072;
                } else {
                    i18 = DataUtil.SIZE_64K;
                }
                i12 |= i18;
            }
            if ((74899 & i12) == 74898) {
                if (i16 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                final String strL19 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_start_headline);
                final String strL110 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_end_headline);
                a(l11, l12, i13, c10, pVar3, strL19, strL110, androidx.compose.runtime.internal.b.b(c0691n, 482821121, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                        if ((i19 & 3) == 2) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        z3.b(strL19, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                    }
                }), androidx.compose.runtime.internal.b.b(c0691n, -1522669758, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                        if ((i19 & 3) == 2) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        z3.b(strL110, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                    }
                }), AbstractC0592l0.f10319a, c0691n, (i12 & 14) | 918552576 | (i12 & 112) | (i12 & 896) | (i12 & 7168) | (57344 & i12), (i12 >> 15) & 14);
                pVar2 = pVar3;
            } else {
                if (i16 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                final String strL111 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_start_headline);
                final String strL112 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_end_headline);
                a(l11, l12, i13, c10, pVar3, strL111, strL112, androidx.compose.runtime.internal.b.b(c0691n, 482821121, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                        if ((i19 & 3) == 2) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        z3.b(strL111, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                    }
                }), androidx.compose.runtime.internal.b.b(c0691n, -1522669758, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                        if ((i19 & 3) == 2) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        z3.b(strL112, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                    }
                }), AbstractC0592l0.f10319a, c0691n, (i12 & 14) | 918552576 | (i12 & 112) | (i12 & 896) | (i12 & 7168) | (57344 & i12), (i12 >> 15) & 14);
                pVar2 = pVar3;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                        this.$tmp0_rcvr.b(l3, l10, i3, c10, pVar2, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                    }
                };
            }
        }
        i12 |= 384;
        i13 = i3;
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if ((i10 & 4096) == 0) {
                zH = c0691n.f(c10);
            } else {
                zH = c0691n.h(c10);
            }
            if (zH) {
                i15 = 2048;
            } else {
                i15 = 1024;
            }
            i12 |= i15;
        }
        i16 = i11 & 16;
        if (i16 != 0) {
            if ((i10 & 24576) == 0) {
                pVar2 = pVar;
                if (c0691n.f(pVar2)) {
                    i17 = 16384;
                } else {
                    i17 = 8192;
                }
                i12 |= i17;
            }
            if ((i11 & 32) != 0) {
                i12 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if (c0691n.f(this)) {
                    i18 = 131072;
                } else {
                    i18 = DataUtil.SIZE_64K;
                }
                i12 |= i18;
            }
            if ((74899 & i12) == 74898) {
                if (i16 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                final String strL113 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_start_headline);
                final String strL114 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_end_headline);
                a(l11, l12, i13, c10, pVar3, strL113, strL114, androidx.compose.runtime.internal.b.b(c0691n, 482821121, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                        if ((i19 & 3) == 2) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        z3.b(strL113, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                    }
                }), androidx.compose.runtime.internal.b.b(c0691n, -1522669758, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                        if ((i19 & 3) == 2) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        z3.b(strL114, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                    }
                }), AbstractC0592l0.f10319a, c0691n, (i12 & 14) | 918552576 | (i12 & 112) | (i12 & 896) | (i12 & 7168) | (57344 & i12), (i12 >> 15) & 14);
                pVar2 = pVar3;
            } else {
                if (i16 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                final String strL115 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_start_headline);
                final String strL116 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_end_headline);
                a(l11, l12, i13, c10, pVar3, strL115, strL116, androidx.compose.runtime.internal.b.b(c0691n, 482821121, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                        if ((i19 & 3) == 2) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        z3.b(strL115, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                    }
                }), androidx.compose.runtime.internal.b.b(c0691n, -1522669758, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                        if ((i19 & 3) == 2) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        z3.b(strL116, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                    }
                }), AbstractC0592l0.f10319a, c0691n, (i12 & 14) | 918552576 | (i12 & 112) | (i12 & 896) | (i12 & 7168) | (57344 & i12), (i12 >> 15) & 14);
                pVar2 = pVar3;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                        this.$tmp0_rcvr.b(l3, l10, i3, c10, pVar2, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                    }
                };
            }
        }
        i12 |= 24576;
        pVar2 = pVar;
        if ((i11 & 32) != 0) {
            i12 |= 196608;
        } else if ((i10 & 196608) == 0) {
            if (c0691n.f(this)) {
                i18 = 131072;
            } else {
                i18 = DataUtil.SIZE_64K;
            }
            i12 |= i18;
        }
        if ((74899 & i12) == 74898) {
            if (i16 != 0) {
                pVar3 = androidx.compose.ui.m.f11532a;
            } else {
                pVar3 = pVar2;
            }
            final String strL117 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_start_headline);
            final String strL118 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_end_headline);
            a(l11, l12, i13, c10, pVar3, strL117, strL118, androidx.compose.runtime.internal.b.b(c0691n, 482821121, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                    if ((i19 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    z3.b(strL117, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                }
            }), androidx.compose.runtime.internal.b.b(c0691n, -1522669758, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                    if ((i19 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    z3.b(strL118, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                }
            }), AbstractC0592l0.f10319a, c0691n, (i12 & 14) | 918552576 | (i12 & 112) | (i12 & 896) | (i12 & 7168) | (57344 & i12), (i12 >> 15) & 14);
            pVar2 = pVar3;
        } else {
            if (i16 != 0) {
                pVar3 = androidx.compose.ui.m.f11532a;
            } else {
                pVar3 = pVar2;
            }
            final String strL119 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_start_headline);
            final String strL1110 = AbstractC0581j.L(c0691n, R.string.m3c_date_range_picker_end_headline);
            a(l11, l12, i13, c10, pVar3, strL119, strL1110, androidx.compose.runtime.internal.b.b(c0691n, 482821121, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                    if ((i19 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    z3.b(strL119, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                }
            }), androidx.compose.runtime.internal.b.b(c0691n, -1522669758, new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                    if ((i19 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    z3.b(strL1110, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 131070);
                }
            }), AbstractC0592l0.f10319a, c0691n, (i12 & 14) | 918552576 | (i12 & 112) | (i12 & 896) | (i12 & 7168) | (57344 & i12), (i12 >> 15) & 14);
            pVar2 = pVar3;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i19) {
                    this.$tmp0_rcvr.b(l3, l10, i3, c10, pVar2, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0096  */
    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    public final void c(final int i3, androidx.compose.ui.p pVar, InterfaceC0683j interfaceC0683j, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.p pVar2;
        C0691n c0691n;
        C0699r0 c0699r0S;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-1412719908);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = i10 | (c0691n2.d(i3) ? 4 : 2);
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 == 0) {
            if ((i10 & 48) == 0) {
                pVar2 = pVar;
                i12 |= c0691n2.f(pVar2) ? 32 : 16;
            }
            if ((i12 & 19) == 18 || !c0691n2.z()) {
                if (i13 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i3 == 0) {
                    c0691n2.U(585816325);
                    z3.b(AbstractC0581j.L(c0691n2, R.string.m3c_date_range_picker_title), pVar2, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0691n2, i12 & 112, 0, 131068);
                    c0691n = c0691n2;
                    c0691n.q(false);
                } else {
                    c0691n = c0691n2;
                    if (i3 == 1) {
                        c0691n.U(585816481);
                        z3.b(AbstractC0581j.L(c0691n, R.string.m3c_date_range_input_title), pVar2, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0691n, i12 & 112, 0, 131068);
                        c0691n = c0691n;
                        c0691n.q(false);
                    } else {
                        c0691n.U(585816611);
                        c0691n.q(false);
                    }
                }
            } else {
                c0691n2.N();
                c0691n = c0691n2;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                final androidx.compose.ui.p pVar3 = pVar2;
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerTitle$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i14) {
                        this.$tmp0_rcvr.c(i3, pVar3, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                    }
                };
            }
        }
        i12 |= 48;
        pVar2 = pVar;
        if ((i12 & 19) == 18) {
            if (i13 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            }
            if (i3 == 0) {
                c0691n2.U(585816325);
                z3.b(AbstractC0581j.L(c0691n2, R.string.m3c_date_range_picker_title), pVar2, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0691n2, i12 & 112, 0, 131068);
                c0691n = c0691n2;
                c0691n.q(false);
            } else {
                c0691n = c0691n2;
                if (i3 == 1) {
                    c0691n.U(585816481);
                    z3.b(AbstractC0581j.L(c0691n, R.string.m3c_date_range_input_title), pVar2, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0691n, i12 & 112, 0, 131068);
                    c0691n = c0691n;
                    c0691n.q(false);
                } else {
                    c0691n.U(585816611);
                    c0691n.q(false);
                }
            }
        } else {
            if (i13 != 0) {
                pVar2 = androidx.compose.ui.m.f11532a;
            }
            if (i3 == 0) {
                c0691n2.U(585816325);
                z3.b(AbstractC0581j.L(c0691n2, R.string.m3c_date_range_picker_title), pVar2, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0691n2, i12 & 112, 0, 131068);
                c0691n = c0691n2;
                c0691n.q(false);
            } else {
                c0691n = c0691n2;
                if (i3 == 1) {
                    c0691n.U(585816481);
                    z3.b(AbstractC0581j.L(c0691n, R.string.m3c_date_range_input_title), pVar2, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0691n, i12 & 112, 0, 131068);
                    c0691n = c0691n;
                    c0691n.q(false);
                } else {
                    c0691n.U(585816611);
                    c0691n.q(false);
                }
            }
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            final androidx.compose.ui.p pVar4 = pVar2;
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerTitle$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i14) {
                    this.$tmp0_rcvr.c(i3, pVar4, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                }
            };
        }
    }
}
