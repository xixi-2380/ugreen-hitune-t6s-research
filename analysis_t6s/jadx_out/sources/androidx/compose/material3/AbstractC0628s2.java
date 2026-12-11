package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.unit.LayoutDirection;
import com.iflytek.sparkchain.utils.DataUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.material3.s2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0628s2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0682i0 f10487a = C0663c.J(Boolean.TRUE, androidx.compose.runtime.T.f10671f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.compose.runtime.R0 f10488b = new androidx.compose.runtime.R0(new p051dc.a() { // from class: androidx.compose.material3.ScaffoldKt$LocalFabPlacement$1
        @Override // p051dc.a
        public final C0563f1 invoke() {
            return null;
        }
    });
    public static final float c = 16;

    public static final void a(final int i3, final Function2 function2, final p051dc.o oVar, final Function2 function3, final Function2 function4, final androidx.compose.foundation.layout.q0 q0Var, final Function2 function5, InterfaceC0683j interfaceC0683j, final int i10) {
        int i11;
        p051dc.o oVar2;
        androidx.compose.foundation.layout.q0 q0Var2;
        final Function2 function6;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1307205667);
        if ((i10 & 6) == 0) {
            i11 = (c0691n.d(i3) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c0691n.h(function2) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            oVar2 = oVar;
            i11 |= c0691n.h(oVar2) ? 256 : 128;
        } else {
            oVar2 = oVar;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c0691n.h(function3) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c0691n.h(function4) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            q0Var2 = q0Var;
            i11 |= c0691n.f(q0Var2) ? 131072 : DataUtil.SIZE_64K;
        } else {
            q0Var2 = q0Var;
        }
        if ((1572864 & i10) == 0) {
            function6 = function5;
            i11 |= c0691n.h(function6) ? 1048576 : 524288;
        } else {
            function6 = function5;
        }
        if ((i11 & 599187) == 599186 && c0691n.z()) {
            c0691n.N();
        } else {
            c0691n.U(1646578117);
            boolean z10 = ((i11 & 896) == 256) | ((i11 & 112) == 32) | ((i11 & 7168) == 2048) | ((458752 & i11) == 131072) | ((57344 & i11) == 16384) | ((i11 & 14) == 4) | ((3670016 & i11) == 1048576);
            Object objJ = c0691n.J();
            if (z10 || objJ == C0681i.f10754a) {
                final p051dc.o oVar3 = oVar2;
                final androidx.compose.foundation.layout.q0 q0Var3 = q0Var2;
                Function2 function7 = new Function2() { // from class: androidx.compose.material3.ScaffoldKt$LegacyScaffoldLayout$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m238invoke0kLqBqw((androidx.compose.ui.layout.c0) obj, ((T.a) obj2).f4778a);
                    }

                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final androidx.compose.ui.layout.I m238invoke0kLqBqw(final androidx.compose.ui.layout.c0 c0Var, long j) {
                        final int i12 = T.a.i(j);
                        final int iH = T.a.h(j);
                        final long jB = T.a.b(0, j, 0, 0, 0, 10);
                        final Function2 function8 = function2;
                        final Function2 function9 = function3;
                        final Function2 function10 = function4;
                        final int i13 = i3;
                        final androidx.compose.foundation.layout.q0 q0Var4 = q0Var3;
                        final Function2 function11 = function6;
                        final p051dc.o oVar4 = oVar3;
                        return c0Var.S(i12, iH, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.ScaffoldKt$LegacyScaffoldLayout$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.layout.U) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.layout.U u3) {
                                Object obj;
                                Object obj2;
                                Object obj3;
                                final C0563f1 c0563f1;
                                Object obj4;
                                Integer numValueOf;
                                int iIntValue;
                                Object obj5;
                                Object obj6;
                                int iL;
                                int i14;
                                int iL2;
                                List listF = c0Var.f(ScaffoldLayoutContent.TopBar, function8);
                                long j2 = jB;
                                final ArrayList arrayList = new ArrayList(listF.size());
                                for (int iF = 0; iF < listF.size(); iF = androidx.appcompat.widget.d1.f((androidx.compose.ui.layout.G) listF.get(iF), j2, arrayList, iF, 1)) {
                                }
                                int i15 = 1;
                                if (!arrayList.isEmpty()) {
                                    obj = arrayList.get(0);
                                    int i16 = ((androidx.compose.ui.layout.V) obj).f11484b;
                                    int iA0 = kotlin.collections.t.a0(arrayList);
                                    if (1 <= iA0) {
                                        int i17 = 1;
                                        while (true) {
                                            Object obj7 = arrayList.get(i17);
                                            int i18 = ((androidx.compose.ui.layout.V) obj7).f11484b;
                                            if (i16 < i18) {
                                                obj = obj7;
                                                i16 = i18;
                                            }
                                            if (i17 == iA0) {
                                                break;
                                            } else {
                                                i17++;
                                            }
                                        }
                                    }
                                } else {
                                    obj = null;
                                }
                                androidx.compose.ui.layout.V v3 = (androidx.compose.ui.layout.V) obj;
                                final int i19 = v3 != null ? v3.f11484b : 0;
                                List listF2 = c0Var.f(ScaffoldLayoutContent.Snackbar, function9);
                                androidx.compose.foundation.layout.q0 q0Var5 = q0Var4;
                                androidx.compose.ui.layout.c0 c0Var2 = c0Var;
                                long j3 = jB;
                                ArrayList arrayList2 = new ArrayList(listF2.size());
                                int size = listF2.size();
                                int iF2 = 0;
                                while (iF2 < size) {
                                    iF2 = androidx.appcompat.widget.d1.f((androidx.compose.ui.layout.G) listF2.get(iF2), kotlin.reflect.full.a.M((-q0Var5.c(c0Var2, c0Var2.getLayoutDirection())) - q0Var5.d(c0Var2, c0Var2.getLayoutDirection()), -q0Var5.a(c0Var2), j3), arrayList2, iF2, 1);
                                    i15 = 1;
                                }
                                ArrayList arrayList3 = arrayList2;
                                if (!arrayList3.isEmpty()) {
                                    obj2 = arrayList3.get(0);
                                    int i20 = ((androidx.compose.ui.layout.V) obj2).f11484b;
                                    int iA1 = kotlin.collections.t.a0(arrayList3);
                                    if (i15 <= iA1) {
                                        int i21 = i15;
                                        while (true) {
                                            Object obj8 = arrayList3.get(i21);
                                            int i22 = ((androidx.compose.ui.layout.V) obj8).f11484b;
                                            if (i20 < i22) {
                                                obj2 = obj8;
                                                i20 = i22;
                                            }
                                            if (i21 == iA1) {
                                                break;
                                            } else {
                                                i21++;
                                            }
                                        }
                                    }
                                } else {
                                    obj2 = null;
                                }
                                androidx.compose.ui.layout.V v8 = (androidx.compose.ui.layout.V) obj2;
                                int i23 = v8 != null ? v8.f11484b : 0;
                                if (!arrayList3.isEmpty()) {
                                    obj3 = arrayList3.get(0);
                                    int i24 = ((androidx.compose.ui.layout.V) obj3).f11483a;
                                    int iA2 = kotlin.collections.t.a0(arrayList3);
                                    if (i15 <= iA2) {
                                        int i25 = i15;
                                        while (true) {
                                            Object obj9 = arrayList3.get(i25);
                                            int i26 = ((androidx.compose.ui.layout.V) obj9).f11483a;
                                            if (i24 < i26) {
                                                obj3 = obj9;
                                                i24 = i26;
                                            }
                                            if (i25 == iA2) {
                                                break;
                                            } else {
                                                i25++;
                                            }
                                        }
                                    }
                                } else {
                                    obj3 = null;
                                }
                                androidx.compose.ui.layout.V v10 = (androidx.compose.ui.layout.V) obj3;
                                int i27 = v10 != null ? v10.f11483a : 0;
                                List listF3 = c0Var.f(ScaffoldLayoutContent.Fab, function10);
                                androidx.compose.foundation.layout.q0 q0Var6 = q0Var4;
                                androidx.compose.ui.layout.c0 c0Var3 = c0Var;
                                long j9 = jB;
                                ArrayList arrayList4 = new ArrayList(listF3.size());
                                int size2 = listF3.size();
                                int i28 = 0;
                                while (i28 < size2) {
                                    int i29 = i23;
                                    int i30 = i27;
                                    List list = listF3;
                                    androidx.compose.ui.layout.V vC = ((androidx.compose.ui.layout.G) listF3.get(i28)).C(kotlin.reflect.full.a.M((-q0Var6.c(c0Var3, c0Var3.getLayoutDirection())) - q0Var6.d(c0Var3, c0Var3.getLayoutDirection()), -q0Var6.a(c0Var3), j9));
                                    if (vC.f11484b == 0 || vC.f11483a == 0) {
                                        vC = null;
                                    }
                                    if (vC != null) {
                                        arrayList4.add(vC);
                                    }
                                    i28++;
                                    listF3 = list;
                                    i23 = i29;
                                    i27 = i30;
                                }
                                int i31 = i23;
                                int i32 = i27;
                                if (arrayList4.isEmpty()) {
                                    c0563f1 = null;
                                } else {
                                    if (!arrayList4.isEmpty()) {
                                        obj5 = arrayList4.get(0);
                                        int i33 = ((androidx.compose.ui.layout.V) obj5).f11483a;
                                        int iA3 = kotlin.collections.t.a0(arrayList4);
                                        if (1 <= iA3) {
                                            int i34 = 1;
                                            while (true) {
                                                Object obj10 = arrayList4.get(i34);
                                                int i35 = ((androidx.compose.ui.layout.V) obj10).f11483a;
                                                if (i33 < i35) {
                                                    obj5 = obj10;
                                                    i33 = i35;
                                                }
                                                if (i34 == iA3) {
                                                    break;
                                                } else {
                                                    i34++;
                                                }
                                            }
                                        }
                                    } else {
                                        obj5 = null;
                                    }
                                    kotlin.jvm.internal.h.d(obj5);
                                    int i36 = ((androidx.compose.ui.layout.V) obj5).f11483a;
                                    if (!arrayList4.isEmpty()) {
                                        obj6 = arrayList4.get(0);
                                        int i37 = ((androidx.compose.ui.layout.V) obj6).f11484b;
                                        int iA4 = kotlin.collections.t.a0(arrayList4);
                                        if (1 <= iA4) {
                                            int i38 = 1;
                                            while (true) {
                                                Object obj11 = arrayList4.get(i38);
                                                int i39 = ((androidx.compose.ui.layout.V) obj11).f11484b;
                                                if (i37 < i39) {
                                                    obj6 = obj11;
                                                    i37 = i39;
                                                }
                                                if (i38 == iA4) {
                                                    break;
                                                } else {
                                                    i38++;
                                                }
                                            }
                                        }
                                    } else {
                                        obj6 = null;
                                    }
                                    kotlin.jvm.internal.h.d(obj6);
                                    int i40 = ((androidx.compose.ui.layout.V) obj6).f11484b;
                                    int i41 = i13;
                                    if (i41 == 0) {
                                        if (c0Var.getLayoutDirection() == LayoutDirection.Ltr) {
                                            iL = c0Var.L(AbstractC0628s2.c);
                                        } else {
                                            i14 = i12;
                                            iL2 = c0Var.L(AbstractC0628s2.c);
                                            iL = (i14 - iL2) - i36;
                                        }
                                    } else if (i41 != 2) {
                                        iL = (i12 - i36) / 2;
                                    } else if (c0Var.getLayoutDirection() == LayoutDirection.Ltr) {
                                        i14 = i12;
                                        iL2 = c0Var.L(AbstractC0628s2.c);
                                        iL = (i14 - iL2) - i36;
                                    } else {
                                        iL = c0Var.L(AbstractC0628s2.c);
                                    }
                                    c0563f1 = new C0563f1(iL, i40);
                                }
                                androidx.compose.ui.layout.c0 c0Var4 = c0Var;
                                ScaffoldLayoutContent scaffoldLayoutContent = ScaffoldLayoutContent.BottomBar;
                                final Function2 function12 = function11;
                                List listF4 = c0Var4.f(scaffoldLayoutContent, new androidx.compose.runtime.internal.a(-791102355, new Function2() { // from class: androidx.compose.material3.ScaffoldKt$LegacyScaffoldLayout$1$1$1$bottomBarPlaceables$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj12, Object obj13) {
                                        invoke((InterfaceC0683j) obj12, ((Number) obj13).intValue());
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i42) {
                                        if ((i42 & 3) == 2) {
                                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                            if (c0691n2.z()) {
                                                c0691n2.N();
                                                return;
                                            }
                                        }
                                        C0663c.a(AbstractC0628s2.f10488b.b(c0563f1), function12, interfaceC0683j2, 8);
                                    }
                                }, true));
                                long j10 = jB;
                                final ArrayList arrayList5 = new ArrayList(listF4.size());
                                for (int iF3 = 0; iF3 < listF4.size(); iF3 = androidx.appcompat.widget.d1.f((androidx.compose.ui.layout.G) listF4.get(iF3), j10, arrayList5, iF3, 1)) {
                                }
                                int i42 = 1;
                                if (!arrayList5.isEmpty()) {
                                    obj4 = arrayList5.get(0);
                                    int i43 = ((androidx.compose.ui.layout.V) obj4).f11484b;
                                    int iA5 = kotlin.collections.t.a0(arrayList5);
                                    if (1 <= iA5) {
                                        int i44 = 1;
                                        while (true) {
                                            Object obj12 = arrayList5.get(i44);
                                            int i45 = ((androidx.compose.ui.layout.V) obj12).f11484b;
                                            if (i43 < i45) {
                                                obj4 = obj12;
                                                i43 = i45;
                                            }
                                            if (i44 == iA5) {
                                                break;
                                            } else {
                                                i44++;
                                            }
                                        }
                                    }
                                } else {
                                    obj4 = null;
                                }
                                androidx.compose.ui.layout.V v11 = (androidx.compose.ui.layout.V) obj4;
                                final Integer numValueOf2 = v11 != null ? Integer.valueOf(v11.f11484b) : null;
                                if (c0563f1 != null) {
                                    int i46 = c0563f1.f10218b;
                                    androidx.compose.ui.layout.c0 c0Var5 = c0Var;
                                    numValueOf = Integer.valueOf(numValueOf2 == null ? q0Var4.a(c0Var5) + c0Var5.L(AbstractC0628s2.c) + i46 : c0Var5.L(AbstractC0628s2.c) + numValueOf2.intValue() + i46);
                                } else {
                                    numValueOf = null;
                                }
                                if (i31 != 0) {
                                    iIntValue = i31 + (numValueOf != null ? numValueOf.intValue() : numValueOf2 != null ? numValueOf2.intValue() : q0Var4.a(c0Var));
                                } else {
                                    iIntValue = 0;
                                }
                                final androidx.compose.ui.layout.c0 c0Var6 = c0Var;
                                ScaffoldLayoutContent scaffoldLayoutContent2 = ScaffoldLayoutContent.MainContent;
                                final androidx.compose.foundation.layout.q0 q0Var7 = q0Var4;
                                final p051dc.o oVar5 = oVar4;
                                List listF5 = c0Var6.f(scaffoldLayoutContent2, new androidx.compose.runtime.internal.a(495329982, new Function2() { // from class: androidx.compose.material3.ScaffoldKt$LegacyScaffoldLayout$1$1$1$bodyContentPlaceables$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj13, Object obj14) {
                                        invoke((InterfaceC0683j) obj13, ((Number) obj14).intValue());
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i47) {
                                        Integer num;
                                        if ((i47 & 3) == 2) {
                                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                            if (c0691n2.z()) {
                                                c0691n2.N();
                                                return;
                                            }
                                        }
                                        androidx.compose.foundation.layout.I i48 = new androidx.compose.foundation.layout.I(q0Var7, c0Var6);
                                        oVar5.invoke(new androidx.compose.foundation.layout.W(AbstractC0451b.h(i48, c0Var6.getLayoutDirection()), arrayList.isEmpty() ? i48.d() : c0Var6.b0(i19), AbstractC0451b.g(i48, c0Var6.getLayoutDirection()), (arrayList5.isEmpty() || (num = numValueOf2) == null) ? i48.a() : c0Var6.b0(num.intValue())), interfaceC0683j2, 0);
                                    }
                                }, true));
                                long j11 = jB;
                                ArrayList arrayList6 = new ArrayList(listF5.size());
                                int size3 = listF5.size();
                                int iF4 = 0;
                                while (iF4 < size3) {
                                    int i47 = i42;
                                    iF4 = androidx.appcompat.widget.d1.f((androidx.compose.ui.layout.G) listF5.get(iF4), j11, arrayList6, iF4, i47);
                                    i42 = i47;
                                }
                                int size4 = arrayList6.size();
                                for (int i48 = 0; i48 < size4; i48++) {
                                    androidx.compose.ui.layout.U.d(u3, (androidx.compose.ui.layout.V) arrayList6.get(i48), 0, 0);
                                }
                                int i49 = 0;
                                int size5 = arrayList.size();
                                int i50 = 0;
                                while (i50 < size5) {
                                    androidx.compose.ui.layout.U.d(u3, (androidx.compose.ui.layout.V) arrayList.get(i50), i49, i49);
                                    i50++;
                                    i49 = 0;
                                }
                                int i51 = i12;
                                androidx.compose.foundation.layout.q0 q0Var8 = q0Var4;
                                androidx.compose.ui.layout.c0 c0Var7 = c0Var;
                                int i52 = iH;
                                int size6 = arrayList3.size();
                                int i53 = 0;
                                while (i53 < size6) {
                                    androidx.compose.ui.layout.U.d(u3, (androidx.compose.ui.layout.V) arrayList3.get(i53), q0Var8.c(c0Var7, c0Var7.getLayoutDirection()) + ((i51 - i32) / 2), i52 - iIntValue);
                                    i53++;
                                    arrayList3 = arrayList3;
                                }
                                int i54 = iH;
                                int size7 = arrayList5.size();
                                for (int i55 = 0; i55 < size7; i55++) {
                                    androidx.compose.ui.layout.U.d(u3, (androidx.compose.ui.layout.V) arrayList5.get(i55), 0, i54 - (numValueOf2 != null ? numValueOf2.intValue() : 0));
                                }
                                if (c0563f1 != null) {
                                    int i56 = iH;
                                    int size8 = arrayList4.size();
                                    for (int i57 = 0; i57 < size8; i57++) {
                                        androidx.compose.ui.layout.V v12 = (androidx.compose.ui.layout.V) arrayList4.get(i57);
                                        int i58 = c0563f1.f10217a;
                                        kotlin.jvm.internal.h.d(numValueOf);
                                        androidx.compose.ui.layout.U.d(u3, v12, i58, i56 - numValueOf.intValue());
                                    }
                                }
                            }
                        });
                    }
                };
                c0691n.d0(function7);
                objJ = function7;
            }
            c0691n.q(false);
            AbstractC0760q.b(null, (Function2) objJ, c0691n, 0, 1);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ScaffoldKt$LegacyScaffoldLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i12) {
                    AbstractC0628s2.a(i3, function2, oVar, function3, function4, q0Var, function5, interfaceC0683j2, C0663c.V(i10 | 1));
                }
            };
        }
    }

    public static final void b(final int i3, final Function2 function2, final p051dc.o oVar, final Function2 function3, final Function2 function4, final androidx.compose.foundation.layout.q0 q0Var, final Function2 function5, InterfaceC0683j interfaceC0683j, final int i10) {
        int i11;
        p051dc.o oVar2;
        androidx.compose.foundation.layout.q0 q0Var2;
        final Function2 function6;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-2037614249);
        if ((i10 & 6) == 0) {
            i11 = (c0691n.d(i3) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c0691n.h(function2) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            oVar2 = oVar;
            i11 |= c0691n.h(oVar2) ? 256 : 128;
        } else {
            oVar2 = oVar;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c0691n.h(function3) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c0691n.h(function4) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            q0Var2 = q0Var;
            i11 |= c0691n.f(q0Var2) ? 131072 : DataUtil.SIZE_64K;
        } else {
            q0Var2 = q0Var;
        }
        if ((1572864 & i10) == 0) {
            function6 = function5;
            i11 |= c0691n.h(function6) ? 1048576 : 524288;
        } else {
            function6 = function5;
        }
        if ((i11 & 599187) == 599186 && c0691n.z()) {
            c0691n.N();
        } else {
            c0691n.U(-273325894);
            boolean z10 = ((i11 & 896) == 256) | ((i11 & 112) == 32) | ((i11 & 7168) == 2048) | ((458752 & i11) == 131072) | ((57344 & i11) == 16384) | ((i11 & 14) == 4) | ((3670016 & i11) == 1048576);
            Object objJ = c0691n.J();
            if (z10 || objJ == C0681i.f10754a) {
                final p051dc.o oVar3 = oVar2;
                final androidx.compose.foundation.layout.q0 q0Var3 = q0Var2;
                Function2 function7 = new Function2() { // from class: androidx.compose.material3.ScaffoldKt$ScaffoldLayoutWithMeasureFix$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return m239invoke0kLqBqw((androidx.compose.ui.layout.c0) obj, ((T.a) obj2).f4778a);
                    }

                    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final androidx.compose.ui.layout.I m239invoke0kLqBqw(final androidx.compose.ui.layout.c0 c0Var, long j) {
                        Object obj;
                        Object obj2;
                        Object obj3;
                        final C0563f1 c0563f1;
                        Object obj4;
                        Integer numValueOf;
                        final int iIntValue;
                        int iL;
                        int iA;
                        Object obj5;
                        Object obj6;
                        int iL2;
                        int iL3;
                        final int i12 = T.a.i(j);
                        final int iH = T.a.h(j);
                        long jB = T.a.b(0, j, 0, 0, 0, 10);
                        List listF = c0Var.f(ScaffoldLayoutContent.TopBar, function2);
                        ArrayList arrayList = new ArrayList(listF.size());
                        for (int iF = 0; iF < listF.size(); iF = androidx.appcompat.widget.d1.f((androidx.compose.ui.layout.G) listF.get(iF), jB, arrayList, iF, 1)) {
                        }
                        int i13 = 1;
                        if (!arrayList.isEmpty()) {
                            obj = arrayList.get(0);
                            int i14 = ((androidx.compose.ui.layout.V) obj).f11484b;
                            int iA0 = kotlin.collections.t.a0(arrayList);
                            if (1 <= iA0) {
                                int i15 = 1;
                                while (true) {
                                    Object obj7 = arrayList.get(i15);
                                    int i16 = ((androidx.compose.ui.layout.V) obj7).f11484b;
                                    if (i14 < i16) {
                                        obj = obj7;
                                        i14 = i16;
                                    }
                                    if (i15 == iA0) {
                                        break;
                                    }
                                    i15++;
                                }
                            }
                        } else {
                            obj = null;
                        }
                        androidx.compose.ui.layout.V v3 = (androidx.compose.ui.layout.V) obj;
                        int i17 = v3 != null ? v3.f11484b : 0;
                        List listF2 = c0Var.f(ScaffoldLayoutContent.Snackbar, function3);
                        androidx.compose.foundation.layout.q0 q0Var4 = q0Var3;
                        final ArrayList arrayList2 = new ArrayList(listF2.size());
                        int size = listF2.size();
                        int iF2 = 0;
                        while (iF2 < size) {
                            iF2 = androidx.appcompat.widget.d1.f((androidx.compose.ui.layout.G) listF2.get(iF2), kotlin.reflect.full.a.M((-q0Var4.c(c0Var, c0Var.getLayoutDirection())) - q0Var4.d(c0Var, c0Var.getLayoutDirection()), -q0Var4.a(c0Var), jB), arrayList2, iF2, 1);
                            q0Var4 = q0Var4;
                            size = size;
                            i13 = 1;
                        }
                        int i18 = i13;
                        if (!arrayList2.isEmpty()) {
                            obj2 = arrayList2.get(0);
                            int i19 = ((androidx.compose.ui.layout.V) obj2).f11484b;
                            int iA1 = kotlin.collections.t.a0(arrayList2);
                            if (i18 <= iA1) {
                                int i20 = i18;
                                while (true) {
                                    Object obj8 = arrayList2.get(i20);
                                    int i21 = ((androidx.compose.ui.layout.V) obj8).f11484b;
                                    if (i19 < i21) {
                                        obj2 = obj8;
                                        i19 = i21;
                                    }
                                    if (i20 == iA1) {
                                        break;
                                    }
                                    i20++;
                                }
                            }
                        } else {
                            obj2 = null;
                        }
                        androidx.compose.ui.layout.V v8 = (androidx.compose.ui.layout.V) obj2;
                        int i22 = v8 != null ? v8.f11484b : 0;
                        if (!arrayList2.isEmpty()) {
                            obj3 = arrayList2.get(0);
                            int i23 = ((androidx.compose.ui.layout.V) obj3).f11483a;
                            int iA2 = kotlin.collections.t.a0(arrayList2);
                            if (i18 <= iA2) {
                                int i24 = i18;
                                while (true) {
                                    Object obj9 = arrayList2.get(i24);
                                    int i25 = ((androidx.compose.ui.layout.V) obj9).f11483a;
                                    if (i23 < i25) {
                                        i23 = i25;
                                        obj3 = obj9;
                                    }
                                    if (i24 == iA2) {
                                        break;
                                    }
                                    i24++;
                                }
                            }
                        } else {
                            obj3 = null;
                        }
                        androidx.compose.ui.layout.V v10 = (androidx.compose.ui.layout.V) obj3;
                        int i26 = v10 != null ? v10.f11483a : 0;
                        List listF3 = c0Var.f(ScaffoldLayoutContent.Fab, function4);
                        androidx.compose.foundation.layout.q0 q0Var5 = q0Var3;
                        final ArrayList arrayList3 = new ArrayList(listF3.size());
                        int size2 = listF3.size();
                        int i27 = 0;
                        while (i27 < size2) {
                            int i28 = i17;
                            int i29 = i22;
                            ArrayList arrayList4 = arrayList;
                            List list = listF3;
                            androidx.compose.ui.layout.V vC = ((androidx.compose.ui.layout.G) listF3.get(i27)).C(kotlin.reflect.full.a.M((-q0Var5.c(c0Var, c0Var.getLayoutDirection())) - q0Var5.d(c0Var, c0Var.getLayoutDirection()), -q0Var5.a(c0Var), jB));
                            if (vC.f11484b == 0 || vC.f11483a == 0) {
                                vC = null;
                            }
                            if (vC != null) {
                                arrayList3.add(vC);
                            }
                            i27++;
                            i22 = i29;
                            i17 = i28;
                            arrayList = arrayList4;
                            listF3 = list;
                        }
                        final int i30 = i17;
                        int i31 = i22;
                        final ArrayList arrayList5 = arrayList;
                        if (arrayList3.isEmpty()) {
                            c0563f1 = null;
                        } else {
                            if (!arrayList3.isEmpty()) {
                                obj5 = arrayList3.get(0);
                                int i32 = ((androidx.compose.ui.layout.V) obj5).f11483a;
                                int iA3 = kotlin.collections.t.a0(arrayList3);
                                if (1 <= iA3) {
                                    int i33 = 1;
                                    while (true) {
                                        Object obj10 = arrayList3.get(i33);
                                        int i34 = ((androidx.compose.ui.layout.V) obj10).f11483a;
                                        if (i32 < i34) {
                                            obj5 = obj10;
                                            i32 = i34;
                                        }
                                        if (i33 == iA3) {
                                            break;
                                        }
                                        i33++;
                                    }
                                }
                            } else {
                                obj5 = null;
                            }
                            kotlin.jvm.internal.h.d(obj5);
                            int i35 = ((androidx.compose.ui.layout.V) obj5).f11483a;
                            if (!arrayList3.isEmpty()) {
                                obj6 = arrayList3.get(0);
                                int i36 = ((androidx.compose.ui.layout.V) obj6).f11484b;
                                int iA4 = kotlin.collections.t.a0(arrayList3);
                                if (1 <= iA4) {
                                    int i37 = 1;
                                    while (true) {
                                        Object obj11 = arrayList3.get(i37);
                                        int i38 = ((androidx.compose.ui.layout.V) obj11).f11484b;
                                        if (i36 < i38) {
                                            i36 = i38;
                                            obj6 = obj11;
                                        }
                                        if (i37 == iA4) {
                                            break;
                                        }
                                        i37++;
                                    }
                                }
                            } else {
                                obj6 = null;
                            }
                            kotlin.jvm.internal.h.d(obj6);
                            int i39 = ((androidx.compose.ui.layout.V) obj6).f11484b;
                            int i40 = i3;
                            if (i40 == 0) {
                                if (c0Var.getLayoutDirection() == LayoutDirection.Ltr) {
                                    iL2 = c0Var.L(AbstractC0628s2.c);
                                } else {
                                    iL3 = c0Var.L(AbstractC0628s2.c);
                                    iL2 = (i12 - iL3) - i35;
                                }
                            } else if (i40 != 2 && i40 != 3) {
                                iL2 = (i12 - i35) / 2;
                            } else if (c0Var.getLayoutDirection() == LayoutDirection.Ltr) {
                                iL3 = c0Var.L(AbstractC0628s2.c);
                                iL2 = (i12 - iL3) - i35;
                            } else {
                                iL2 = c0Var.L(AbstractC0628s2.c);
                            }
                            c0563f1 = new C0563f1(iL2, i39);
                        }
                        ScaffoldLayoutContent scaffoldLayoutContent = ScaffoldLayoutContent.BottomBar;
                        final Function2 function8 = function6;
                        List listF4 = c0Var.f(scaffoldLayoutContent, new androidx.compose.runtime.internal.a(1843374446, new Function2() { // from class: androidx.compose.material3.ScaffoldKt$ScaffoldLayoutWithMeasureFix$1$1$bottomBarPlaceables$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj12, Object obj13) {
                                invoke((InterfaceC0683j) obj12, ((Number) obj13).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i41) {
                                if ((i41 & 3) == 2) {
                                    C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                    if (c0691n2.z()) {
                                        c0691n2.N();
                                        return;
                                    }
                                }
                                C0663c.a(AbstractC0628s2.f10488b.b(c0563f1), function8, interfaceC0683j2, 8);
                            }
                        }, true));
                        final ArrayList arrayList6 = new ArrayList(listF4.size());
                        for (int iF3 = 0; iF3 < listF4.size(); iF3 = androidx.appcompat.widget.d1.f((androidx.compose.ui.layout.G) listF4.get(iF3), jB, arrayList6, iF3, 1)) {
                        }
                        int i41 = 1;
                        if (!arrayList6.isEmpty()) {
                            obj4 = arrayList6.get(0);
                            int i42 = ((androidx.compose.ui.layout.V) obj4).f11484b;
                            int iA5 = kotlin.collections.t.a0(arrayList6);
                            if (1 <= iA5) {
                                int i43 = 1;
                                while (true) {
                                    Object obj12 = arrayList6.get(i43);
                                    int i44 = ((androidx.compose.ui.layout.V) obj12).f11484b;
                                    if (i42 < i44) {
                                        i42 = i44;
                                        obj4 = obj12;
                                    }
                                    if (i43 == iA5) {
                                        break;
                                    }
                                    i43++;
                                }
                            }
                        } else {
                            obj4 = null;
                        }
                        androidx.compose.ui.layout.V v11 = (androidx.compose.ui.layout.V) obj4;
                        final Integer numValueOf2 = v11 != null ? Integer.valueOf(v11.f11484b) : null;
                        if (c0563f1 != null) {
                            int i45 = c0563f1.f10218b;
                            int i46 = i3;
                            androidx.compose.foundation.layout.q0 q0Var6 = q0Var3;
                            if (numValueOf2 == null || i46 == 3) {
                                iL = c0Var.L(AbstractC0628s2.c) + i45;
                                iA = q0Var6.a(c0Var);
                            } else {
                                iL = numValueOf2.intValue() + i45;
                                iA = c0Var.L(AbstractC0628s2.c);
                            }
                            numValueOf = Integer.valueOf(iA + iL);
                        } else {
                            numValueOf = null;
                        }
                        if (i31 != 0) {
                            iIntValue = i31 + (numValueOf != null ? numValueOf.intValue() : numValueOf2 != null ? numValueOf2.intValue() : q0Var3.a(c0Var));
                        } else {
                            iIntValue = 0;
                        }
                        ScaffoldLayoutContent scaffoldLayoutContent2 = ScaffoldLayoutContent.MainContent;
                        final androidx.compose.foundation.layout.q0 q0Var7 = q0Var3;
                        final p051dc.o oVar4 = oVar3;
                        Function2 function9 = new Function2() { // from class: androidx.compose.material3.ScaffoldKt$ScaffoldLayoutWithMeasureFix$1$1$bodyContentPlaceables$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj13, Object obj14) {
                                invoke((InterfaceC0683j) obj13, ((Number) obj14).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i47) {
                                Integer num;
                                if ((i47 & 3) == 2) {
                                    C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                    if (c0691n2.z()) {
                                        c0691n2.N();
                                        return;
                                    }
                                }
                                androidx.compose.foundation.layout.I i48 = new androidx.compose.foundation.layout.I(q0Var7, c0Var);
                                oVar4.invoke(new androidx.compose.foundation.layout.W(AbstractC0451b.h(i48, c0Var.getLayoutDirection()), arrayList5.isEmpty() ? i48.d() : c0Var.b0(i30), AbstractC0451b.g(i48, c0Var.getLayoutDirection()), (arrayList6.isEmpty() || (num = numValueOf2) == null) ? i48.a() : c0Var.b0(num.intValue())), interfaceC0683j2, 0);
                            }
                        };
                        final Integer num = numValueOf2;
                        List listF5 = c0Var.f(scaffoldLayoutContent2, new androidx.compose.runtime.internal.a(1655277373, function9, true));
                        final ArrayList arrayList7 = new ArrayList(listF5.size());
                        int size3 = listF5.size();
                        int iF4 = 0;
                        while (iF4 < size3) {
                            int i47 = i41;
                            ArrayList arrayList8 = arrayList7;
                            iF4 = androidx.appcompat.widget.d1.f((androidx.compose.ui.layout.G) listF5.get(iF4), jB, arrayList8, iF4, i47);
                            arrayList7 = arrayList8;
                            listF5 = listF5;
                            size3 = size3;
                            i41 = i47;
                        }
                        final androidx.compose.foundation.layout.q0 q0Var8 = q0Var3;
                        final int i48 = i26;
                        final C0563f1 c0563f2 = c0563f1;
                        final Integer num2 = numValueOf;
                        return c0Var.S(i12, iH, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.ScaffoldKt$ScaffoldLayoutWithMeasureFix$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj13) {
                                invoke((androidx.compose.ui.layout.U) obj13);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.layout.U u3) {
                                List<androidx.compose.ui.layout.V> list2 = arrayList7;
                                int size4 = list2.size();
                                for (int i49 = 0; i49 < size4; i49++) {
                                    androidx.compose.ui.layout.U.d(u3, list2.get(i49), 0, 0);
                                }
                                List<androidx.compose.ui.layout.V> list3 = arrayList5;
                                int size5 = list3.size();
                                for (int i50 = 0; i50 < size5; i50++) {
                                    androidx.compose.ui.layout.U.d(u3, list3.get(i50), 0, 0);
                                }
                                List<androidx.compose.ui.layout.V> list4 = arrayList2;
                                int i51 = i12;
                                int i52 = i48;
                                androidx.compose.foundation.layout.q0 q0Var9 = q0Var8;
                                androidx.compose.ui.layout.c0 c0Var2 = c0Var;
                                int i53 = iH;
                                int i54 = iIntValue;
                                int size6 = list4.size();
                                for (int i55 = 0; i55 < size6; i55++) {
                                    androidx.compose.ui.layout.U.d(u3, list4.get(i55), q0Var9.c(c0Var2, c0Var2.getLayoutDirection()) + ((i51 - i52) / 2), i53 - i54);
                                }
                                List<androidx.compose.ui.layout.V> list5 = arrayList6;
                                int i56 = iH;
                                Integer num3 = num;
                                int size7 = list5.size();
                                for (int i57 = 0; i57 < size7; i57++) {
                                    androidx.compose.ui.layout.U.d(u3, list5.get(i57), 0, i56 - (num3 != null ? num3.intValue() : 0));
                                }
                                C0563f1 c0563f3 = c0563f2;
                                if (c0563f3 != null) {
                                    List<androidx.compose.ui.layout.V> list6 = arrayList3;
                                    int i58 = iH;
                                    Integer num4 = num2;
                                    int size8 = list6.size();
                                    for (int i59 = 0; i59 < size8; i59++) {
                                        androidx.compose.ui.layout.V v12 = list6.get(i59);
                                        int i60 = c0563f3.f10217a;
                                        kotlin.jvm.internal.h.d(num4);
                                        androidx.compose.ui.layout.U.d(u3, v12, i60, i58 - num4.intValue());
                                    }
                                }
                            }
                        });
                    }
                };
                c0691n.d0(function7);
                objJ = function7;
            }
            c0691n.q(false);
            AbstractC0760q.b(null, (Function2) objJ, c0691n, 0, 1);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ScaffoldKt$ScaffoldLayoutWithMeasureFix$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i12) {
                    AbstractC0628s2.b(i3, function2, oVar, function3, function4, q0Var, function5, interfaceC0683j2, C0663c.V(i10 | 1));
                }
            };
        }
    }

    public static final void c(final int i3, final Function2 function2, final p051dc.o oVar, final Function2 function3, final Function2 function4, final androidx.compose.foundation.layout.q0 q0Var, final Function2 function5, InterfaceC0683j interfaceC0683j, final int i10) {
        int i11;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-975511942);
        if ((i10 & 6) == 0) {
            i11 = (c0691n.d(i3) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c0691n.h(function2) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c0691n.h(oVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c0691n.h(function3) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c0691n.h(function4) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= c0691n.f(q0Var) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c0691n.h(function5) ? 1048576 : 524288;
        }
        if ((599187 & i11) == 599186 && c0691n.z()) {
            c0691n.N();
        } else if (((Boolean) f10487a.getValue()).booleanValue()) {
            c0691n.U(-915303637);
            b(i3, function2, oVar, function3, function4, q0Var, function5, c0691n, i11 & 4194302);
            c0691n.q(false);
        } else {
            c0691n.U(-915303332);
            a(i3, function2, oVar, function3, function4, q0Var, function5, c0691n, i11 & 4194302);
            c0691n.q(false);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.ScaffoldKt$ScaffoldLayout$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i12) {
                    AbstractC0628s2.c(i3, function2, oVar, function3, function4, q0Var, function5, interfaceC0683j2, C0663c.V(i10 | 1));
                }
            };
        }
    }
}
