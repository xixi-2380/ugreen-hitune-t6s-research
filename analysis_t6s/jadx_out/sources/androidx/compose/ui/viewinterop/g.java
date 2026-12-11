package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.d1;
import androidx.compose.runtime.AbstractC0695p;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0687l;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.runtime.saveable.i;
import androidx.compose.ui.node.B;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import androidx.compose.ui.node.f0;
import androidx.compose.ui.p;
import androidx.compose.ui.platform.AbstractC0801d0;
import androidx.compose.ui.platform.N;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.p011lifecycle.C;
import androidx.p012savedstate.h;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Function1 f12504a = new Function1() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$NoOpUpdate$1
        public final void invoke(View view) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((View) obj);
            return m.f33901a;
        }
    };

    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x005f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x0068  */
    /* JADX WARN: Code duplicated, block: B:43:0x0070  */
    /* JADX WARN: Code duplicated, block: B:44:0x0073  */
    /* JADX WARN: Code duplicated, block: B:48:0x007a  */
    /* JADX WARN: Code duplicated, block: B:50:0x007f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0085  */
    /* JADX WARN: Code duplicated, block: B:54:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0090  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:74:0x00be  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:79:0x0103  */
    /* JADX WARN: Code duplicated, block: B:80:0x010c  */
    /* JADX WARN: Code duplicated, block: B:82:0x012f  */
    /* JADX WARN: Code duplicated, block: B:84:0x014f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0158  */
    /* JADX WARN: Code duplicated, block: B:90:0x017e  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    public static final void a(final Function1 function1, p pVar, Function1 function2, Function1 function3, Function1 function4, InterfaceC0683j interfaceC0683j, final int i3, final int i10) throws Throwable {
        int i11;
        p pVar2;
        int i12;
        Function1 function5;
        int i13;
        int i14;
        Function1 function6;
        int i15;
        int i16;
        Function1 function7;
        int i17;
        p pVar3;
        Function1 function8;
        final Function1 function9;
        int i18;
        p pVarC;
        T.b bVar;
        LayoutDirection layoutDirection;
        InterfaceC0688l0 interfaceC0688l0M;
        C c;
        h hVar;
        final p051dc.a aVarC;
        final Function1 function10;
        final Function1 function11;
        final p pVar4;
        final p051dc.a aVarC2;
        C0699r0 c0699r0S;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-180024211);
        if ((i10 & 1) != 0) {
            i11 = i3 | 6;
        } else if ((i3 & 14) == 0) {
            i11 = (c0691n.h(function1) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        int i19 = i10 & 2;
        if (i19 == 0) {
            if ((i3 & 112) == 0) {
                pVar2 = pVar;
                i11 |= c0691n.f(pVar2) ? 32 : 16;
            }
            i12 = i10 & 4;
            if (i12 != 0) {
                if ((i3 & 896) == 0) {
                    function5 = function2;
                    if (c0691n.h(function5)) {
                        i13 = 256;
                    } else {
                        i13 = 128;
                    }
                    i11 |= i13;
                }
                i14 = i10 & 8;
                if (i14 != 0) {
                    if ((i3 & 7168) == 0) {
                        function6 = function3;
                        if (c0691n.h(function6)) {
                            i15 = 2048;
                        } else {
                            i15 = 1024;
                        }
                        i11 |= i15;
                    }
                    i16 = i10 & 16;
                    if (i16 != 0) {
                        if ((57344 & i3) == 0) {
                            function7 = function4;
                            if (c0691n.h(function7)) {
                                i17 = 16384;
                            } else {
                                i17 = 8192;
                            }
                            i11 |= i17;
                        }
                        if ((i11 & 46811) == 9362 || !c0691n.z()) {
                            if (i19 != 0) {
                                pVar3 = androidx.compose.ui.m.f11532a;
                            } else {
                                pVar3 = pVar2;
                            }
                            if (i12 != 0) {
                                function5 = null;
                            }
                            function8 = f12504a;
                            if (i14 != 0) {
                                function9 = function8;
                            } else {
                                function9 = function6;
                            }
                            if (i16 == 0) {
                                function8 = function7;
                            }
                            i18 = c0691n.f10798P;
                            pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                            bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                            layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                            interfaceC0688l0M = c0691n.m();
                            c = (C) c0691n.k(N.f11853d);
                            hVar = (h) c0691n.k(N.f11854e);
                            if (function5 != null) {
                                c0691n.U(-88753355);
                                aVarC2 = c(function1, c0691n);
                                c0691n.U(1405779621);
                                c0691n.X();
                                if (c0691n.f10797O) {
                                    c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                        {
                                            super(0);
                                        }

                                        /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                        @Override // p051dc.a
                                        public final B invoke() {
                                            return aVarC2.invoke();
                                        }
                                    });
                                } else {
                                    c0691n.g0();
                                }
                                d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                                C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((B) obj, (Function1) obj2);
                                        return m.f33901a;
                                    }

                                    public final void invoke(B b10, Function1 function12) {
                                        g.b(b10).setResetBlock(function12);
                                    }
                                });
                                C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((B) obj, (Function1) obj2);
                                        return m.f33901a;
                                    }

                                    public final void invoke(B b10, Function1 function12) {
                                        g.b(b10).setUpdateBlock(function12);
                                    }
                                });
                                C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((B) obj, (Function1) obj2);
                                        return m.f33901a;
                                    }

                                    public final void invoke(B b10, Function1 function12) {
                                        g.b(b10).setReleaseBlock(function12);
                                    }
                                });
                                c0691n.q(true);
                                c0691n.q(false);
                                c0691n.q(false);
                            } else {
                                c0691n.U(-88752490);
                                aVarC = c(function1, c0691n);
                                c0691n.U(1886828752);
                                c0691n.O(125, 1, null, null);
                                c0691n.f10812q = true;
                                if (c0691n.f10797O) {
                                    c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                        {
                                            super(0);
                                        }

                                        /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                        @Override // p051dc.a
                                        public final B invoke() {
                                            return aVarC.invoke();
                                        }
                                    });
                                } else {
                                    c0691n.g0();
                                }
                                d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                                C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((B) obj, (Function1) obj2);
                                        return m.f33901a;
                                    }

                                    public final void invoke(B b10, Function1 function12) {
                                        g.b(b10).setUpdateBlock(function12);
                                    }
                                });
                                C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((B) obj, (Function1) obj2);
                                        return m.f33901a;
                                    }

                                    public final void invoke(B b10, Function1 function12) {
                                        g.b(b10).setReleaseBlock(function12);
                                    }
                                });
                                c0691n.q(true);
                                c0691n.q(false);
                                c0691n.q(false);
                            }
                            Function1 function12 = function5;
                            function10 = function8;
                            function11 = function12;
                            pVar4 = pVar3;
                        } else {
                            c0691n.N();
                            pVar4 = pVar2;
                            function11 = function5;
                            function9 = function6;
                            function10 = function7;
                        }
                        c0699r0S = c0691n.s();
                        if (c0699r0S != null) {
                            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) throws Throwable {
                                    g.a(function1, pVar4, function11, function9, function10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                                }
                            };
                        }
                    }
                    i11 |= 24576;
                    function7 = function4;
                    if ((i11 & 46811) == 9362) {
                        if (i19 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if (i12 != 0) {
                            function5 = null;
                        }
                        function8 = f12504a;
                        if (i14 != 0) {
                            function9 = function8;
                        } else {
                            function9 = function6;
                        }
                        if (i16 == 0) {
                            function8 = function7;
                        }
                        i18 = c0691n.f10798P;
                        pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                        bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                        layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                        interfaceC0688l0M = c0691n.m();
                        c = (C) c0691n.k(N.f11853d);
                        hVar = (h) c0691n.k(N.f11854e);
                        if (function5 != null) {
                            c0691n.U(-88753355);
                            aVarC2 = c(function1, c0691n);
                            c0691n.U(1405779621);
                            c0691n.X();
                            if (c0691n.f10797O) {
                                c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                    @Override // p051dc.a
                                    public final B invoke() {
                                        return aVarC2.invoke();
                                    }
                                });
                            } else {
                                c0691n.g0();
                            }
                            d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                            C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function13) {
                                    g.b(b10).setResetBlock(function13);
                                }
                            });
                            C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function13) {
                                    g.b(b10).setUpdateBlock(function13);
                                }
                            });
                            C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function13) {
                                    g.b(b10).setReleaseBlock(function13);
                                }
                            });
                            c0691n.q(true);
                            c0691n.q(false);
                            c0691n.q(false);
                        } else {
                            c0691n.U(-88752490);
                            aVarC = c(function1, c0691n);
                            c0691n.U(1886828752);
                            c0691n.O(125, 1, null, null);
                            c0691n.f10812q = true;
                            if (c0691n.f10797O) {
                                c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                    @Override // p051dc.a
                                    public final B invoke() {
                                        return aVarC.invoke();
                                    }
                                });
                            } else {
                                c0691n.g0();
                            }
                            d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                            C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function13) {
                                    g.b(b10).setUpdateBlock(function13);
                                }
                            });
                            C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function13) {
                                    g.b(b10).setReleaseBlock(function13);
                                }
                            });
                            c0691n.q(true);
                            c0691n.q(false);
                            c0691n.q(false);
                        }
                        Function1 function13 = function5;
                        function10 = function8;
                        function11 = function13;
                        pVar4 = pVar3;
                    } else {
                        if (i19 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if (i12 != 0) {
                            function5 = null;
                        }
                        function8 = f12504a;
                        if (i14 != 0) {
                            function9 = function8;
                        } else {
                            function9 = function6;
                        }
                        if (i16 == 0) {
                            function8 = function7;
                        }
                        i18 = c0691n.f10798P;
                        pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                        bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                        layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                        interfaceC0688l0M = c0691n.m();
                        c = (C) c0691n.k(N.f11853d);
                        hVar = (h) c0691n.k(N.f11854e);
                        if (function5 != null) {
                            c0691n.U(-88753355);
                            aVarC2 = c(function1, c0691n);
                            c0691n.U(1405779621);
                            c0691n.X();
                            if (c0691n.f10797O) {
                                c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                    @Override // p051dc.a
                                    public final B invoke() {
                                        return aVarC2.invoke();
                                    }
                                });
                            } else {
                                c0691n.g0();
                            }
                            d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                            C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function14) {
                                    g.b(b10).setResetBlock(function14);
                                }
                            });
                            C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function14) {
                                    g.b(b10).setUpdateBlock(function14);
                                }
                            });
                            C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function14) {
                                    g.b(b10).setReleaseBlock(function14);
                                }
                            });
                            c0691n.q(true);
                            c0691n.q(false);
                            c0691n.q(false);
                        } else {
                            c0691n.U(-88752490);
                            aVarC = c(function1, c0691n);
                            c0691n.U(1886828752);
                            c0691n.O(125, 1, null, null);
                            c0691n.f10812q = true;
                            if (c0691n.f10797O) {
                                c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                    @Override // p051dc.a
                                    public final B invoke() {
                                        return aVarC.invoke();
                                    }
                                });
                            } else {
                                c0691n.g0();
                            }
                            d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                            C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function14) {
                                    g.b(b10).setUpdateBlock(function14);
                                }
                            });
                            C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function14) {
                                    g.b(b10).setReleaseBlock(function14);
                                }
                            });
                            c0691n.q(true);
                            c0691n.q(false);
                            c0691n.q(false);
                        }
                        Function1 function14 = function5;
                        function10 = function8;
                        function11 = function14;
                        pVar4 = pVar3;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) throws Throwable {
                                g.a(function1, pVar4, function11, function9, function10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                            }
                        };
                    }
                }
                i11 |= 3072;
                function6 = function3;
                i16 = i10 & 16;
                if (i16 != 0) {
                    if ((57344 & i3) == 0) {
                        function7 = function4;
                        if (c0691n.h(function7)) {
                            i17 = 16384;
                        } else {
                            i17 = 8192;
                        }
                        i11 |= i17;
                    }
                    if ((i11 & 46811) == 9362) {
                        if (i19 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if (i12 != 0) {
                            function5 = null;
                        }
                        function8 = f12504a;
                        if (i14 != 0) {
                            function9 = function8;
                        } else {
                            function9 = function6;
                        }
                        if (i16 == 0) {
                            function8 = function7;
                        }
                        i18 = c0691n.f10798P;
                        pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                        bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                        layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                        interfaceC0688l0M = c0691n.m();
                        c = (C) c0691n.k(N.f11853d);
                        hVar = (h) c0691n.k(N.f11854e);
                        if (function5 != null) {
                            c0691n.U(-88753355);
                            aVarC2 = c(function1, c0691n);
                            c0691n.U(1405779621);
                            c0691n.X();
                            if (c0691n.f10797O) {
                                c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                    @Override // p051dc.a
                                    public final B invoke() {
                                        return aVarC2.invoke();
                                    }
                                });
                            } else {
                                c0691n.g0();
                            }
                            d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                            C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function15) {
                                    g.b(b10).setResetBlock(function15);
                                }
                            });
                            C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function15) {
                                    g.b(b10).setUpdateBlock(function15);
                                }
                            });
                            C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function15) {
                                    g.b(b10).setReleaseBlock(function15);
                                }
                            });
                            c0691n.q(true);
                            c0691n.q(false);
                            c0691n.q(false);
                        } else {
                            c0691n.U(-88752490);
                            aVarC = c(function1, c0691n);
                            c0691n.U(1886828752);
                            c0691n.O(125, 1, null, null);
                            c0691n.f10812q = true;
                            if (c0691n.f10797O) {
                                c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                    @Override // p051dc.a
                                    public final B invoke() {
                                        return aVarC.invoke();
                                    }
                                });
                            } else {
                                c0691n.g0();
                            }
                            d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                            C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function15) {
                                    g.b(b10).setUpdateBlock(function15);
                                }
                            });
                            C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function15) {
                                    g.b(b10).setReleaseBlock(function15);
                                }
                            });
                            c0691n.q(true);
                            c0691n.q(false);
                            c0691n.q(false);
                        }
                        Function1 function15 = function5;
                        function10 = function8;
                        function11 = function15;
                        pVar4 = pVar3;
                    } else {
                        if (i19 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if (i12 != 0) {
                            function5 = null;
                        }
                        function8 = f12504a;
                        if (i14 != 0) {
                            function9 = function8;
                        } else {
                            function9 = function6;
                        }
                        if (i16 == 0) {
                            function8 = function7;
                        }
                        i18 = c0691n.f10798P;
                        pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                        bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                        layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                        interfaceC0688l0M = c0691n.m();
                        c = (C) c0691n.k(N.f11853d);
                        hVar = (h) c0691n.k(N.f11854e);
                        if (function5 != null) {
                            c0691n.U(-88753355);
                            aVarC2 = c(function1, c0691n);
                            c0691n.U(1405779621);
                            c0691n.X();
                            if (c0691n.f10797O) {
                                c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                    @Override // p051dc.a
                                    public final B invoke() {
                                        return aVarC2.invoke();
                                    }
                                });
                            } else {
                                c0691n.g0();
                            }
                            d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                            C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function16) {
                                    g.b(b10).setResetBlock(function16);
                                }
                            });
                            C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function16) {
                                    g.b(b10).setUpdateBlock(function16);
                                }
                            });
                            C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function16) {
                                    g.b(b10).setReleaseBlock(function16);
                                }
                            });
                            c0691n.q(true);
                            c0691n.q(false);
                            c0691n.q(false);
                        } else {
                            c0691n.U(-88752490);
                            aVarC = c(function1, c0691n);
                            c0691n.U(1886828752);
                            c0691n.O(125, 1, null, null);
                            c0691n.f10812q = true;
                            if (c0691n.f10797O) {
                                c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                    @Override // p051dc.a
                                    public final B invoke() {
                                        return aVarC.invoke();
                                    }
                                });
                            } else {
                                c0691n.g0();
                            }
                            d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                            C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function16) {
                                    g.b(b10).setUpdateBlock(function16);
                                }
                            });
                            C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function16) {
                                    g.b(b10).setReleaseBlock(function16);
                                }
                            });
                            c0691n.q(true);
                            c0691n.q(false);
                            c0691n.q(false);
                        }
                        Function1 function16 = function5;
                        function10 = function8;
                        function11 = function16;
                        pVar4 = pVar3;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) throws Throwable {
                                g.a(function1, pVar4, function11, function9, function10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                            }
                        };
                    }
                }
                i11 |= 24576;
                function7 = function4;
                if ((i11 & 46811) == 9362) {
                    if (i19 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        function5 = null;
                    }
                    function8 = f12504a;
                    if (i14 != 0) {
                        function9 = function8;
                    } else {
                        function9 = function6;
                    }
                    if (i16 == 0) {
                        function8 = function7;
                    }
                    i18 = c0691n.f10798P;
                    pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                    bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                    layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                    interfaceC0688l0M = c0691n.m();
                    c = (C) c0691n.k(N.f11853d);
                    hVar = (h) c0691n.k(N.f11854e);
                    if (function5 != null) {
                        c0691n.U(-88753355);
                        aVarC2 = c(function1, c0691n);
                        c0691n.U(1405779621);
                        c0691n.X();
                        if (c0691n.f10797O) {
                            c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                @Override // p051dc.a
                                public final B invoke() {
                                    return aVarC2.invoke();
                                }
                            });
                        } else {
                            c0691n.g0();
                        }
                        d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                        C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function17) {
                                g.b(b10).setResetBlock(function17);
                            }
                        });
                        C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function17) {
                                g.b(b10).setUpdateBlock(function17);
                            }
                        });
                        C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function17) {
                                g.b(b10).setReleaseBlock(function17);
                            }
                        });
                        c0691n.q(true);
                        c0691n.q(false);
                        c0691n.q(false);
                    } else {
                        c0691n.U(-88752490);
                        aVarC = c(function1, c0691n);
                        c0691n.U(1886828752);
                        c0691n.O(125, 1, null, null);
                        c0691n.f10812q = true;
                        if (c0691n.f10797O) {
                            c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                @Override // p051dc.a
                                public final B invoke() {
                                    return aVarC.invoke();
                                }
                            });
                        } else {
                            c0691n.g0();
                        }
                        d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                        C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function17) {
                                g.b(b10).setUpdateBlock(function17);
                            }
                        });
                        C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function17) {
                                g.b(b10).setReleaseBlock(function17);
                            }
                        });
                        c0691n.q(true);
                        c0691n.q(false);
                        c0691n.q(false);
                    }
                    Function1 function17 = function5;
                    function10 = function8;
                    function11 = function17;
                    pVar4 = pVar3;
                } else {
                    if (i19 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        function5 = null;
                    }
                    function8 = f12504a;
                    if (i14 != 0) {
                        function9 = function8;
                    } else {
                        function9 = function6;
                    }
                    if (i16 == 0) {
                        function8 = function7;
                    }
                    i18 = c0691n.f10798P;
                    pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                    bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                    layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                    interfaceC0688l0M = c0691n.m();
                    c = (C) c0691n.k(N.f11853d);
                    hVar = (h) c0691n.k(N.f11854e);
                    if (function5 != null) {
                        c0691n.U(-88753355);
                        aVarC2 = c(function1, c0691n);
                        c0691n.U(1405779621);
                        c0691n.X();
                        if (c0691n.f10797O) {
                            c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                @Override // p051dc.a
                                public final B invoke() {
                                    return aVarC2.invoke();
                                }
                            });
                        } else {
                            c0691n.g0();
                        }
                        d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                        C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function18) {
                                g.b(b10).setResetBlock(function18);
                            }
                        });
                        C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function18) {
                                g.b(b10).setUpdateBlock(function18);
                            }
                        });
                        C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function18) {
                                g.b(b10).setReleaseBlock(function18);
                            }
                        });
                        c0691n.q(true);
                        c0691n.q(false);
                        c0691n.q(false);
                    } else {
                        c0691n.U(-88752490);
                        aVarC = c(function1, c0691n);
                        c0691n.U(1886828752);
                        c0691n.O(125, 1, null, null);
                        c0691n.f10812q = true;
                        if (c0691n.f10797O) {
                            c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                @Override // p051dc.a
                                public final B invoke() {
                                    return aVarC.invoke();
                                }
                            });
                        } else {
                            c0691n.g0();
                        }
                        d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                        C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function18) {
                                g.b(b10).setUpdateBlock(function18);
                            }
                        });
                        C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function18) {
                                g.b(b10).setReleaseBlock(function18);
                            }
                        });
                        c0691n.q(true);
                        c0691n.q(false);
                        c0691n.q(false);
                    }
                    Function1 function18 = function5;
                    function10 = function8;
                    function11 = function18;
                    pVar4 = pVar3;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) throws Throwable {
                            g.a(function1, pVar4, function11, function9, function10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 384;
            function5 = function2;
            i14 = i10 & 8;
            if (i14 != 0) {
                if ((i3 & 7168) == 0) {
                    function6 = function3;
                    if (c0691n.h(function6)) {
                        i15 = 2048;
                    } else {
                        i15 = 1024;
                    }
                    i11 |= i15;
                }
                i16 = i10 & 16;
                if (i16 != 0) {
                    if ((57344 & i3) == 0) {
                        function7 = function4;
                        if (c0691n.h(function7)) {
                            i17 = 16384;
                        } else {
                            i17 = 8192;
                        }
                        i11 |= i17;
                    }
                    if ((i11 & 46811) == 9362) {
                        if (i19 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if (i12 != 0) {
                            function5 = null;
                        }
                        function8 = f12504a;
                        if (i14 != 0) {
                            function9 = function8;
                        } else {
                            function9 = function6;
                        }
                        if (i16 == 0) {
                            function8 = function7;
                        }
                        i18 = c0691n.f10798P;
                        pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                        bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                        layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                        interfaceC0688l0M = c0691n.m();
                        c = (C) c0691n.k(N.f11853d);
                        hVar = (h) c0691n.k(N.f11854e);
                        if (function5 != null) {
                            c0691n.U(-88753355);
                            aVarC2 = c(function1, c0691n);
                            c0691n.U(1405779621);
                            c0691n.X();
                            if (c0691n.f10797O) {
                                c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                    @Override // p051dc.a
                                    public final B invoke() {
                                        return aVarC2.invoke();
                                    }
                                });
                            } else {
                                c0691n.g0();
                            }
                            d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                            C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function19) {
                                    g.b(b10).setResetBlock(function19);
                                }
                            });
                            C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function19) {
                                    g.b(b10).setUpdateBlock(function19);
                                }
                            });
                            C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function19) {
                                    g.b(b10).setReleaseBlock(function19);
                                }
                            });
                            c0691n.q(true);
                            c0691n.q(false);
                            c0691n.q(false);
                        } else {
                            c0691n.U(-88752490);
                            aVarC = c(function1, c0691n);
                            c0691n.U(1886828752);
                            c0691n.O(125, 1, null, null);
                            c0691n.f10812q = true;
                            if (c0691n.f10797O) {
                                c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                    @Override // p051dc.a
                                    public final B invoke() {
                                        return aVarC.invoke();
                                    }
                                });
                            } else {
                                c0691n.g0();
                            }
                            d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                            C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function19) {
                                    g.b(b10).setUpdateBlock(function19);
                                }
                            });
                            C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function19) {
                                    g.b(b10).setReleaseBlock(function19);
                                }
                            });
                            c0691n.q(true);
                            c0691n.q(false);
                            c0691n.q(false);
                        }
                        Function1 function19 = function5;
                        function10 = function8;
                        function11 = function19;
                        pVar4 = pVar3;
                    } else {
                        if (i19 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if (i12 != 0) {
                            function5 = null;
                        }
                        function8 = f12504a;
                        if (i14 != 0) {
                            function9 = function8;
                        } else {
                            function9 = function6;
                        }
                        if (i16 == 0) {
                            function8 = function7;
                        }
                        i18 = c0691n.f10798P;
                        pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                        bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                        layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                        interfaceC0688l0M = c0691n.m();
                        c = (C) c0691n.k(N.f11853d);
                        hVar = (h) c0691n.k(N.f11854e);
                        if (function5 != null) {
                            c0691n.U(-88753355);
                            aVarC2 = c(function1, c0691n);
                            c0691n.U(1405779621);
                            c0691n.X();
                            if (c0691n.f10797O) {
                                c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                    @Override // p051dc.a
                                    public final B invoke() {
                                        return aVarC2.invoke();
                                    }
                                });
                            } else {
                                c0691n.g0();
                            }
                            d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                            C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function110) {
                                    g.b(b10).setResetBlock(function110);
                                }
                            });
                            C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function110) {
                                    g.b(b10).setUpdateBlock(function110);
                                }
                            });
                            C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function110) {
                                    g.b(b10).setReleaseBlock(function110);
                                }
                            });
                            c0691n.q(true);
                            c0691n.q(false);
                            c0691n.q(false);
                        } else {
                            c0691n.U(-88752490);
                            aVarC = c(function1, c0691n);
                            c0691n.U(1886828752);
                            c0691n.O(125, 1, null, null);
                            c0691n.f10812q = true;
                            if (c0691n.f10797O) {
                                c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                    @Override // p051dc.a
                                    public final B invoke() {
                                        return aVarC.invoke();
                                    }
                                });
                            } else {
                                c0691n.g0();
                            }
                            d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                            C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function110) {
                                    g.b(b10).setUpdateBlock(function110);
                                }
                            });
                            C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function110) {
                                    g.b(b10).setReleaseBlock(function110);
                                }
                            });
                            c0691n.q(true);
                            c0691n.q(false);
                            c0691n.q(false);
                        }
                        Function1 function110 = function5;
                        function10 = function8;
                        function11 = function110;
                        pVar4 = pVar3;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) throws Throwable {
                                g.a(function1, pVar4, function11, function9, function10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                            }
                        };
                    }
                }
                i11 |= 24576;
                function7 = function4;
                if ((i11 & 46811) == 9362) {
                    if (i19 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        function5 = null;
                    }
                    function8 = f12504a;
                    if (i14 != 0) {
                        function9 = function8;
                    } else {
                        function9 = function6;
                    }
                    if (i16 == 0) {
                        function8 = function7;
                    }
                    i18 = c0691n.f10798P;
                    pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                    bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                    layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                    interfaceC0688l0M = c0691n.m();
                    c = (C) c0691n.k(N.f11853d);
                    hVar = (h) c0691n.k(N.f11854e);
                    if (function5 != null) {
                        c0691n.U(-88753355);
                        aVarC2 = c(function1, c0691n);
                        c0691n.U(1405779621);
                        c0691n.X();
                        if (c0691n.f10797O) {
                            c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                @Override // p051dc.a
                                public final B invoke() {
                                    return aVarC2.invoke();
                                }
                            });
                        } else {
                            c0691n.g0();
                        }
                        d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                        C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function111) {
                                g.b(b10).setResetBlock(function111);
                            }
                        });
                        C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function111) {
                                g.b(b10).setUpdateBlock(function111);
                            }
                        });
                        C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function111) {
                                g.b(b10).setReleaseBlock(function111);
                            }
                        });
                        c0691n.q(true);
                        c0691n.q(false);
                        c0691n.q(false);
                    } else {
                        c0691n.U(-88752490);
                        aVarC = c(function1, c0691n);
                        c0691n.U(1886828752);
                        c0691n.O(125, 1, null, null);
                        c0691n.f10812q = true;
                        if (c0691n.f10797O) {
                            c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                @Override // p051dc.a
                                public final B invoke() {
                                    return aVarC.invoke();
                                }
                            });
                        } else {
                            c0691n.g0();
                        }
                        d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                        C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function111) {
                                g.b(b10).setUpdateBlock(function111);
                            }
                        });
                        C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function111) {
                                g.b(b10).setReleaseBlock(function111);
                            }
                        });
                        c0691n.q(true);
                        c0691n.q(false);
                        c0691n.q(false);
                    }
                    Function1 function111 = function5;
                    function10 = function8;
                    function11 = function111;
                    pVar4 = pVar3;
                } else {
                    if (i19 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        function5 = null;
                    }
                    function8 = f12504a;
                    if (i14 != 0) {
                        function9 = function8;
                    } else {
                        function9 = function6;
                    }
                    if (i16 == 0) {
                        function8 = function7;
                    }
                    i18 = c0691n.f10798P;
                    pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                    bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                    layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                    interfaceC0688l0M = c0691n.m();
                    c = (C) c0691n.k(N.f11853d);
                    hVar = (h) c0691n.k(N.f11854e);
                    if (function5 != null) {
                        c0691n.U(-88753355);
                        aVarC2 = c(function1, c0691n);
                        c0691n.U(1405779621);
                        c0691n.X();
                        if (c0691n.f10797O) {
                            c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                @Override // p051dc.a
                                public final B invoke() {
                                    return aVarC2.invoke();
                                }
                            });
                        } else {
                            c0691n.g0();
                        }
                        d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                        C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function112) {
                                g.b(b10).setResetBlock(function112);
                            }
                        });
                        C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function112) {
                                g.b(b10).setUpdateBlock(function112);
                            }
                        });
                        C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function112) {
                                g.b(b10).setReleaseBlock(function112);
                            }
                        });
                        c0691n.q(true);
                        c0691n.q(false);
                        c0691n.q(false);
                    } else {
                        c0691n.U(-88752490);
                        aVarC = c(function1, c0691n);
                        c0691n.U(1886828752);
                        c0691n.O(125, 1, null, null);
                        c0691n.f10812q = true;
                        if (c0691n.f10797O) {
                            c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                @Override // p051dc.a
                                public final B invoke() {
                                    return aVarC.invoke();
                                }
                            });
                        } else {
                            c0691n.g0();
                        }
                        d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                        C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function112) {
                                g.b(b10).setUpdateBlock(function112);
                            }
                        });
                        C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function112) {
                                g.b(b10).setReleaseBlock(function112);
                            }
                        });
                        c0691n.q(true);
                        c0691n.q(false);
                        c0691n.q(false);
                    }
                    Function1 function112 = function5;
                    function10 = function8;
                    function11 = function112;
                    pVar4 = pVar3;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) throws Throwable {
                            g.a(function1, pVar4, function11, function9, function10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 3072;
            function6 = function3;
            i16 = i10 & 16;
            if (i16 != 0) {
                if ((57344 & i3) == 0) {
                    function7 = function4;
                    if (c0691n.h(function7)) {
                        i17 = 16384;
                    } else {
                        i17 = 8192;
                    }
                    i11 |= i17;
                }
                if ((i11 & 46811) == 9362) {
                    if (i19 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        function5 = null;
                    }
                    function8 = f12504a;
                    if (i14 != 0) {
                        function9 = function8;
                    } else {
                        function9 = function6;
                    }
                    if (i16 == 0) {
                        function8 = function7;
                    }
                    i18 = c0691n.f10798P;
                    pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                    bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                    layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                    interfaceC0688l0M = c0691n.m();
                    c = (C) c0691n.k(N.f11853d);
                    hVar = (h) c0691n.k(N.f11854e);
                    if (function5 != null) {
                        c0691n.U(-88753355);
                        aVarC2 = c(function1, c0691n);
                        c0691n.U(1405779621);
                        c0691n.X();
                        if (c0691n.f10797O) {
                            c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                @Override // p051dc.a
                                public final B invoke() {
                                    return aVarC2.invoke();
                                }
                            });
                        } else {
                            c0691n.g0();
                        }
                        d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                        C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function113) {
                                g.b(b10).setResetBlock(function113);
                            }
                        });
                        C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function113) {
                                g.b(b10).setUpdateBlock(function113);
                            }
                        });
                        C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function113) {
                                g.b(b10).setReleaseBlock(function113);
                            }
                        });
                        c0691n.q(true);
                        c0691n.q(false);
                        c0691n.q(false);
                    } else {
                        c0691n.U(-88752490);
                        aVarC = c(function1, c0691n);
                        c0691n.U(1886828752);
                        c0691n.O(125, 1, null, null);
                        c0691n.f10812q = true;
                        if (c0691n.f10797O) {
                            c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                @Override // p051dc.a
                                public final B invoke() {
                                    return aVarC.invoke();
                                }
                            });
                        } else {
                            c0691n.g0();
                        }
                        d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                        C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function113) {
                                g.b(b10).setUpdateBlock(function113);
                            }
                        });
                        C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function113) {
                                g.b(b10).setReleaseBlock(function113);
                            }
                        });
                        c0691n.q(true);
                        c0691n.q(false);
                        c0691n.q(false);
                    }
                    Function1 function113 = function5;
                    function10 = function8;
                    function11 = function113;
                    pVar4 = pVar3;
                } else {
                    if (i19 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        function5 = null;
                    }
                    function8 = f12504a;
                    if (i14 != 0) {
                        function9 = function8;
                    } else {
                        function9 = function6;
                    }
                    if (i16 == 0) {
                        function8 = function7;
                    }
                    i18 = c0691n.f10798P;
                    pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                    bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                    layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                    interfaceC0688l0M = c0691n.m();
                    c = (C) c0691n.k(N.f11853d);
                    hVar = (h) c0691n.k(N.f11854e);
                    if (function5 != null) {
                        c0691n.U(-88753355);
                        aVarC2 = c(function1, c0691n);
                        c0691n.U(1405779621);
                        c0691n.X();
                        if (c0691n.f10797O) {
                            c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                @Override // p051dc.a
                                public final B invoke() {
                                    return aVarC2.invoke();
                                }
                            });
                        } else {
                            c0691n.g0();
                        }
                        d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                        C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function114) {
                                g.b(b10).setResetBlock(function114);
                            }
                        });
                        C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function114) {
                                g.b(b10).setUpdateBlock(function114);
                            }
                        });
                        C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function114) {
                                g.b(b10).setReleaseBlock(function114);
                            }
                        });
                        c0691n.q(true);
                        c0691n.q(false);
                        c0691n.q(false);
                    } else {
                        c0691n.U(-88752490);
                        aVarC = c(function1, c0691n);
                        c0691n.U(1886828752);
                        c0691n.O(125, 1, null, null);
                        c0691n.f10812q = true;
                        if (c0691n.f10797O) {
                            c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                @Override // p051dc.a
                                public final B invoke() {
                                    return aVarC.invoke();
                                }
                            });
                        } else {
                            c0691n.g0();
                        }
                        d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                        C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function114) {
                                g.b(b10).setUpdateBlock(function114);
                            }
                        });
                        C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function114) {
                                g.b(b10).setReleaseBlock(function114);
                            }
                        });
                        c0691n.q(true);
                        c0691n.q(false);
                        c0691n.q(false);
                    }
                    Function1 function114 = function5;
                    function10 = function8;
                    function11 = function114;
                    pVar4 = pVar3;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) throws Throwable {
                            g.a(function1, pVar4, function11, function9, function10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 24576;
            function7 = function4;
            if ((i11 & 46811) == 9362) {
                if (i19 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if (i12 != 0) {
                    function5 = null;
                }
                function8 = f12504a;
                if (i14 != 0) {
                    function9 = function8;
                } else {
                    function9 = function6;
                }
                if (i16 == 0) {
                    function8 = function7;
                }
                i18 = c0691n.f10798P;
                pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                interfaceC0688l0M = c0691n.m();
                c = (C) c0691n.k(N.f11853d);
                hVar = (h) c0691n.k(N.f11854e);
                if (function5 != null) {
                    c0691n.U(-88753355);
                    aVarC2 = c(function1, c0691n);
                    c0691n.U(1405779621);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                            @Override // p051dc.a
                            public final B invoke() {
                                return aVarC2.invoke();
                            }
                        });
                    } else {
                        c0691n.g0();
                    }
                    d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                    C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function115) {
                            g.b(b10).setResetBlock(function115);
                        }
                    });
                    C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function115) {
                            g.b(b10).setUpdateBlock(function115);
                        }
                    });
                    C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function115) {
                            g.b(b10).setReleaseBlock(function115);
                        }
                    });
                    c0691n.q(true);
                    c0691n.q(false);
                    c0691n.q(false);
                } else {
                    c0691n.U(-88752490);
                    aVarC = c(function1, c0691n);
                    c0691n.U(1886828752);
                    c0691n.O(125, 1, null, null);
                    c0691n.f10812q = true;
                    if (c0691n.f10797O) {
                        c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                            @Override // p051dc.a
                            public final B invoke() {
                                return aVarC.invoke();
                            }
                        });
                    } else {
                        c0691n.g0();
                    }
                    d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                    C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function115) {
                            g.b(b10).setUpdateBlock(function115);
                        }
                    });
                    C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function115) {
                            g.b(b10).setReleaseBlock(function115);
                        }
                    });
                    c0691n.q(true);
                    c0691n.q(false);
                    c0691n.q(false);
                }
                Function1 function115 = function5;
                function10 = function8;
                function11 = function115;
                pVar4 = pVar3;
            } else {
                if (i19 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if (i12 != 0) {
                    function5 = null;
                }
                function8 = f12504a;
                if (i14 != 0) {
                    function9 = function8;
                } else {
                    function9 = function6;
                }
                if (i16 == 0) {
                    function8 = function7;
                }
                i18 = c0691n.f10798P;
                pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                interfaceC0688l0M = c0691n.m();
                c = (C) c0691n.k(N.f11853d);
                hVar = (h) c0691n.k(N.f11854e);
                if (function5 != null) {
                    c0691n.U(-88753355);
                    aVarC2 = c(function1, c0691n);
                    c0691n.U(1405779621);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                            @Override // p051dc.a
                            public final B invoke() {
                                return aVarC2.invoke();
                            }
                        });
                    } else {
                        c0691n.g0();
                    }
                    d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                    C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function116) {
                            g.b(b10).setResetBlock(function116);
                        }
                    });
                    C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function116) {
                            g.b(b10).setUpdateBlock(function116);
                        }
                    });
                    C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function116) {
                            g.b(b10).setReleaseBlock(function116);
                        }
                    });
                    c0691n.q(true);
                    c0691n.q(false);
                    c0691n.q(false);
                } else {
                    c0691n.U(-88752490);
                    aVarC = c(function1, c0691n);
                    c0691n.U(1886828752);
                    c0691n.O(125, 1, null, null);
                    c0691n.f10812q = true;
                    if (c0691n.f10797O) {
                        c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                            @Override // p051dc.a
                            public final B invoke() {
                                return aVarC.invoke();
                            }
                        });
                    } else {
                        c0691n.g0();
                    }
                    d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                    C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function116) {
                            g.b(b10).setUpdateBlock(function116);
                        }
                    });
                    C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function116) {
                            g.b(b10).setReleaseBlock(function116);
                        }
                    });
                    c0691n.q(true);
                    c0691n.q(false);
                    c0691n.q(false);
                }
                Function1 function116 = function5;
                function10 = function8;
                function11 = function116;
                pVar4 = pVar3;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) throws Throwable {
                        g.a(function1, pVar4, function11, function9, function10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 48;
        pVar2 = pVar;
        i12 = i10 & 4;
        if (i12 != 0) {
            if ((i3 & 896) == 0) {
                function5 = function2;
                if (c0691n.h(function5)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i11 |= i13;
            }
            i14 = i10 & 8;
            if (i14 != 0) {
                if ((i3 & 7168) == 0) {
                    function6 = function3;
                    if (c0691n.h(function6)) {
                        i15 = 2048;
                    } else {
                        i15 = 1024;
                    }
                    i11 |= i15;
                }
                i16 = i10 & 16;
                if (i16 != 0) {
                    if ((57344 & i3) == 0) {
                        function7 = function4;
                        if (c0691n.h(function7)) {
                            i17 = 16384;
                        } else {
                            i17 = 8192;
                        }
                        i11 |= i17;
                    }
                    if ((i11 & 46811) == 9362) {
                        if (i19 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if (i12 != 0) {
                            function5 = null;
                        }
                        function8 = f12504a;
                        if (i14 != 0) {
                            function9 = function8;
                        } else {
                            function9 = function6;
                        }
                        if (i16 == 0) {
                            function8 = function7;
                        }
                        i18 = c0691n.f10798P;
                        pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                        bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                        layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                        interfaceC0688l0M = c0691n.m();
                        c = (C) c0691n.k(N.f11853d);
                        hVar = (h) c0691n.k(N.f11854e);
                        if (function5 != null) {
                            c0691n.U(-88753355);
                            aVarC2 = c(function1, c0691n);
                            c0691n.U(1405779621);
                            c0691n.X();
                            if (c0691n.f10797O) {
                                c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                    @Override // p051dc.a
                                    public final B invoke() {
                                        return aVarC2.invoke();
                                    }
                                });
                            } else {
                                c0691n.g0();
                            }
                            d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                            C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function117) {
                                    g.b(b10).setResetBlock(function117);
                                }
                            });
                            C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function117) {
                                    g.b(b10).setUpdateBlock(function117);
                                }
                            });
                            C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function117) {
                                    g.b(b10).setReleaseBlock(function117);
                                }
                            });
                            c0691n.q(true);
                            c0691n.q(false);
                            c0691n.q(false);
                        } else {
                            c0691n.U(-88752490);
                            aVarC = c(function1, c0691n);
                            c0691n.U(1886828752);
                            c0691n.O(125, 1, null, null);
                            c0691n.f10812q = true;
                            if (c0691n.f10797O) {
                                c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                    @Override // p051dc.a
                                    public final B invoke() {
                                        return aVarC.invoke();
                                    }
                                });
                            } else {
                                c0691n.g0();
                            }
                            d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                            C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function117) {
                                    g.b(b10).setUpdateBlock(function117);
                                }
                            });
                            C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function117) {
                                    g.b(b10).setReleaseBlock(function117);
                                }
                            });
                            c0691n.q(true);
                            c0691n.q(false);
                            c0691n.q(false);
                        }
                        Function1 function117 = function5;
                        function10 = function8;
                        function11 = function117;
                        pVar4 = pVar3;
                    } else {
                        if (i19 != 0) {
                            pVar3 = androidx.compose.ui.m.f11532a;
                        } else {
                            pVar3 = pVar2;
                        }
                        if (i12 != 0) {
                            function5 = null;
                        }
                        function8 = f12504a;
                        if (i14 != 0) {
                            function9 = function8;
                        } else {
                            function9 = function6;
                        }
                        if (i16 == 0) {
                            function8 = function7;
                        }
                        i18 = c0691n.f10798P;
                        pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                        bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                        layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                        interfaceC0688l0M = c0691n.m();
                        c = (C) c0691n.k(N.f11853d);
                        hVar = (h) c0691n.k(N.f11854e);
                        if (function5 != null) {
                            c0691n.U(-88753355);
                            aVarC2 = c(function1, c0691n);
                            c0691n.U(1405779621);
                            c0691n.X();
                            if (c0691n.f10797O) {
                                c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                    @Override // p051dc.a
                                    public final B invoke() {
                                        return aVarC2.invoke();
                                    }
                                });
                            } else {
                                c0691n.g0();
                            }
                            d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                            C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function118) {
                                    g.b(b10).setResetBlock(function118);
                                }
                            });
                            C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function118) {
                                    g.b(b10).setUpdateBlock(function118);
                                }
                            });
                            C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function118) {
                                    g.b(b10).setReleaseBlock(function118);
                                }
                            });
                            c0691n.q(true);
                            c0691n.q(false);
                            c0691n.q(false);
                        } else {
                            c0691n.U(-88752490);
                            aVarC = c(function1, c0691n);
                            c0691n.U(1886828752);
                            c0691n.O(125, 1, null, null);
                            c0691n.f10812q = true;
                            if (c0691n.f10797O) {
                                c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                    @Override // p051dc.a
                                    public final B invoke() {
                                        return aVarC.invoke();
                                    }
                                });
                            } else {
                                c0691n.g0();
                            }
                            d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                            C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function118) {
                                    g.b(b10).setUpdateBlock(function118);
                                }
                            });
                            C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((B) obj, (Function1) obj2);
                                    return m.f33901a;
                                }

                                public final void invoke(B b10, Function1 function118) {
                                    g.b(b10).setReleaseBlock(function118);
                                }
                            });
                            c0691n.q(true);
                            c0691n.q(false);
                            c0691n.q(false);
                        }
                        Function1 function118 = function5;
                        function10 = function8;
                        function11 = function118;
                        pVar4 = pVar3;
                    }
                    c0699r0S = c0691n.s();
                    if (c0699r0S != null) {
                        c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) throws Throwable {
                                g.a(function1, pVar4, function11, function9, function10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                            }
                        };
                    }
                }
                i11 |= 24576;
                function7 = function4;
                if ((i11 & 46811) == 9362) {
                    if (i19 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        function5 = null;
                    }
                    function8 = f12504a;
                    if (i14 != 0) {
                        function9 = function8;
                    } else {
                        function9 = function6;
                    }
                    if (i16 == 0) {
                        function8 = function7;
                    }
                    i18 = c0691n.f10798P;
                    pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                    bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                    layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                    interfaceC0688l0M = c0691n.m();
                    c = (C) c0691n.k(N.f11853d);
                    hVar = (h) c0691n.k(N.f11854e);
                    if (function5 != null) {
                        c0691n.U(-88753355);
                        aVarC2 = c(function1, c0691n);
                        c0691n.U(1405779621);
                        c0691n.X();
                        if (c0691n.f10797O) {
                            c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                @Override // p051dc.a
                                public final B invoke() {
                                    return aVarC2.invoke();
                                }
                            });
                        } else {
                            c0691n.g0();
                        }
                        d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                        C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function119) {
                                g.b(b10).setResetBlock(function119);
                            }
                        });
                        C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function119) {
                                g.b(b10).setUpdateBlock(function119);
                            }
                        });
                        C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function119) {
                                g.b(b10).setReleaseBlock(function119);
                            }
                        });
                        c0691n.q(true);
                        c0691n.q(false);
                        c0691n.q(false);
                    } else {
                        c0691n.U(-88752490);
                        aVarC = c(function1, c0691n);
                        c0691n.U(1886828752);
                        c0691n.O(125, 1, null, null);
                        c0691n.f10812q = true;
                        if (c0691n.f10797O) {
                            c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                @Override // p051dc.a
                                public final B invoke() {
                                    return aVarC.invoke();
                                }
                            });
                        } else {
                            c0691n.g0();
                        }
                        d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                        C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function119) {
                                g.b(b10).setUpdateBlock(function119);
                            }
                        });
                        C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function119) {
                                g.b(b10).setReleaseBlock(function119);
                            }
                        });
                        c0691n.q(true);
                        c0691n.q(false);
                        c0691n.q(false);
                    }
                    Function1 function119 = function5;
                    function10 = function8;
                    function11 = function119;
                    pVar4 = pVar3;
                } else {
                    if (i19 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        function5 = null;
                    }
                    function8 = f12504a;
                    if (i14 != 0) {
                        function9 = function8;
                    } else {
                        function9 = function6;
                    }
                    if (i16 == 0) {
                        function8 = function7;
                    }
                    i18 = c0691n.f10798P;
                    pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                    bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                    layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                    interfaceC0688l0M = c0691n.m();
                    c = (C) c0691n.k(N.f11853d);
                    hVar = (h) c0691n.k(N.f11854e);
                    if (function5 != null) {
                        c0691n.U(-88753355);
                        aVarC2 = c(function1, c0691n);
                        c0691n.U(1405779621);
                        c0691n.X();
                        if (c0691n.f10797O) {
                            c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                @Override // p051dc.a
                                public final B invoke() {
                                    return aVarC2.invoke();
                                }
                            });
                        } else {
                            c0691n.g0();
                        }
                        d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                        C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function1110) {
                                g.b(b10).setResetBlock(function1110);
                            }
                        });
                        C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function1110) {
                                g.b(b10).setUpdateBlock(function1110);
                            }
                        });
                        C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function1110) {
                                g.b(b10).setReleaseBlock(function1110);
                            }
                        });
                        c0691n.q(true);
                        c0691n.q(false);
                        c0691n.q(false);
                    } else {
                        c0691n.U(-88752490);
                        aVarC = c(function1, c0691n);
                        c0691n.U(1886828752);
                        c0691n.O(125, 1, null, null);
                        c0691n.f10812q = true;
                        if (c0691n.f10797O) {
                            c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                @Override // p051dc.a
                                public final B invoke() {
                                    return aVarC.invoke();
                                }
                            });
                        } else {
                            c0691n.g0();
                        }
                        d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                        C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function1110) {
                                g.b(b10).setUpdateBlock(function1110);
                            }
                        });
                        C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function1110) {
                                g.b(b10).setReleaseBlock(function1110);
                            }
                        });
                        c0691n.q(true);
                        c0691n.q(false);
                        c0691n.q(false);
                    }
                    Function1 function1110 = function5;
                    function10 = function8;
                    function11 = function1110;
                    pVar4 = pVar3;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) throws Throwable {
                            g.a(function1, pVar4, function11, function9, function10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 3072;
            function6 = function3;
            i16 = i10 & 16;
            if (i16 != 0) {
                if ((57344 & i3) == 0) {
                    function7 = function4;
                    if (c0691n.h(function7)) {
                        i17 = 16384;
                    } else {
                        i17 = 8192;
                    }
                    i11 |= i17;
                }
                if ((i11 & 46811) == 9362) {
                    if (i19 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        function5 = null;
                    }
                    function8 = f12504a;
                    if (i14 != 0) {
                        function9 = function8;
                    } else {
                        function9 = function6;
                    }
                    if (i16 == 0) {
                        function8 = function7;
                    }
                    i18 = c0691n.f10798P;
                    pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                    bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                    layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                    interfaceC0688l0M = c0691n.m();
                    c = (C) c0691n.k(N.f11853d);
                    hVar = (h) c0691n.k(N.f11854e);
                    if (function5 != null) {
                        c0691n.U(-88753355);
                        aVarC2 = c(function1, c0691n);
                        c0691n.U(1405779621);
                        c0691n.X();
                        if (c0691n.f10797O) {
                            c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                @Override // p051dc.a
                                public final B invoke() {
                                    return aVarC2.invoke();
                                }
                            });
                        } else {
                            c0691n.g0();
                        }
                        d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                        C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function1111) {
                                g.b(b10).setResetBlock(function1111);
                            }
                        });
                        C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function1111) {
                                g.b(b10).setUpdateBlock(function1111);
                            }
                        });
                        C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function1111) {
                                g.b(b10).setReleaseBlock(function1111);
                            }
                        });
                        c0691n.q(true);
                        c0691n.q(false);
                        c0691n.q(false);
                    } else {
                        c0691n.U(-88752490);
                        aVarC = c(function1, c0691n);
                        c0691n.U(1886828752);
                        c0691n.O(125, 1, null, null);
                        c0691n.f10812q = true;
                        if (c0691n.f10797O) {
                            c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                @Override // p051dc.a
                                public final B invoke() {
                                    return aVarC.invoke();
                                }
                            });
                        } else {
                            c0691n.g0();
                        }
                        d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                        C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function1111) {
                                g.b(b10).setUpdateBlock(function1111);
                            }
                        });
                        C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function1111) {
                                g.b(b10).setReleaseBlock(function1111);
                            }
                        });
                        c0691n.q(true);
                        c0691n.q(false);
                        c0691n.q(false);
                    }
                    Function1 function1111 = function5;
                    function10 = function8;
                    function11 = function1111;
                    pVar4 = pVar3;
                } else {
                    if (i19 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        function5 = null;
                    }
                    function8 = f12504a;
                    if (i14 != 0) {
                        function9 = function8;
                    } else {
                        function9 = function6;
                    }
                    if (i16 == 0) {
                        function8 = function7;
                    }
                    i18 = c0691n.f10798P;
                    pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                    bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                    layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                    interfaceC0688l0M = c0691n.m();
                    c = (C) c0691n.k(N.f11853d);
                    hVar = (h) c0691n.k(N.f11854e);
                    if (function5 != null) {
                        c0691n.U(-88753355);
                        aVarC2 = c(function1, c0691n);
                        c0691n.U(1405779621);
                        c0691n.X();
                        if (c0691n.f10797O) {
                            c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                @Override // p051dc.a
                                public final B invoke() {
                                    return aVarC2.invoke();
                                }
                            });
                        } else {
                            c0691n.g0();
                        }
                        d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                        C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function1112) {
                                g.b(b10).setResetBlock(function1112);
                            }
                        });
                        C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function1112) {
                                g.b(b10).setUpdateBlock(function1112);
                            }
                        });
                        C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function1112) {
                                g.b(b10).setReleaseBlock(function1112);
                            }
                        });
                        c0691n.q(true);
                        c0691n.q(false);
                        c0691n.q(false);
                    } else {
                        c0691n.U(-88752490);
                        aVarC = c(function1, c0691n);
                        c0691n.U(1886828752);
                        c0691n.O(125, 1, null, null);
                        c0691n.f10812q = true;
                        if (c0691n.f10797O) {
                            c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                @Override // p051dc.a
                                public final B invoke() {
                                    return aVarC.invoke();
                                }
                            });
                        } else {
                            c0691n.g0();
                        }
                        d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                        C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function1112) {
                                g.b(b10).setUpdateBlock(function1112);
                            }
                        });
                        C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function1112) {
                                g.b(b10).setReleaseBlock(function1112);
                            }
                        });
                        c0691n.q(true);
                        c0691n.q(false);
                        c0691n.q(false);
                    }
                    Function1 function1112 = function5;
                    function10 = function8;
                    function11 = function1112;
                    pVar4 = pVar3;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) throws Throwable {
                            g.a(function1, pVar4, function11, function9, function10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 24576;
            function7 = function4;
            if ((i11 & 46811) == 9362) {
                if (i19 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if (i12 != 0) {
                    function5 = null;
                }
                function8 = f12504a;
                if (i14 != 0) {
                    function9 = function8;
                } else {
                    function9 = function6;
                }
                if (i16 == 0) {
                    function8 = function7;
                }
                i18 = c0691n.f10798P;
                pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                interfaceC0688l0M = c0691n.m();
                c = (C) c0691n.k(N.f11853d);
                hVar = (h) c0691n.k(N.f11854e);
                if (function5 != null) {
                    c0691n.U(-88753355);
                    aVarC2 = c(function1, c0691n);
                    c0691n.U(1405779621);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                            @Override // p051dc.a
                            public final B invoke() {
                                return aVarC2.invoke();
                            }
                        });
                    } else {
                        c0691n.g0();
                    }
                    d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                    C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function1113) {
                            g.b(b10).setResetBlock(function1113);
                        }
                    });
                    C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function1113) {
                            g.b(b10).setUpdateBlock(function1113);
                        }
                    });
                    C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function1113) {
                            g.b(b10).setReleaseBlock(function1113);
                        }
                    });
                    c0691n.q(true);
                    c0691n.q(false);
                    c0691n.q(false);
                } else {
                    c0691n.U(-88752490);
                    aVarC = c(function1, c0691n);
                    c0691n.U(1886828752);
                    c0691n.O(125, 1, null, null);
                    c0691n.f10812q = true;
                    if (c0691n.f10797O) {
                        c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                            @Override // p051dc.a
                            public final B invoke() {
                                return aVarC.invoke();
                            }
                        });
                    } else {
                        c0691n.g0();
                    }
                    d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                    C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function1113) {
                            g.b(b10).setUpdateBlock(function1113);
                        }
                    });
                    C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function1113) {
                            g.b(b10).setReleaseBlock(function1113);
                        }
                    });
                    c0691n.q(true);
                    c0691n.q(false);
                    c0691n.q(false);
                }
                Function1 function1113 = function5;
                function10 = function8;
                function11 = function1113;
                pVar4 = pVar3;
            } else {
                if (i19 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if (i12 != 0) {
                    function5 = null;
                }
                function8 = f12504a;
                if (i14 != 0) {
                    function9 = function8;
                } else {
                    function9 = function6;
                }
                if (i16 == 0) {
                    function8 = function7;
                }
                i18 = c0691n.f10798P;
                pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                interfaceC0688l0M = c0691n.m();
                c = (C) c0691n.k(N.f11853d);
                hVar = (h) c0691n.k(N.f11854e);
                if (function5 != null) {
                    c0691n.U(-88753355);
                    aVarC2 = c(function1, c0691n);
                    c0691n.U(1405779621);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                            @Override // p051dc.a
                            public final B invoke() {
                                return aVarC2.invoke();
                            }
                        });
                    } else {
                        c0691n.g0();
                    }
                    d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                    C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function1114) {
                            g.b(b10).setResetBlock(function1114);
                        }
                    });
                    C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function1114) {
                            g.b(b10).setUpdateBlock(function1114);
                        }
                    });
                    C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function1114) {
                            g.b(b10).setReleaseBlock(function1114);
                        }
                    });
                    c0691n.q(true);
                    c0691n.q(false);
                    c0691n.q(false);
                } else {
                    c0691n.U(-88752490);
                    aVarC = c(function1, c0691n);
                    c0691n.U(1886828752);
                    c0691n.O(125, 1, null, null);
                    c0691n.f10812q = true;
                    if (c0691n.f10797O) {
                        c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                            @Override // p051dc.a
                            public final B invoke() {
                                return aVarC.invoke();
                            }
                        });
                    } else {
                        c0691n.g0();
                    }
                    d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                    C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function1114) {
                            g.b(b10).setUpdateBlock(function1114);
                        }
                    });
                    C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function1114) {
                            g.b(b10).setReleaseBlock(function1114);
                        }
                    });
                    c0691n.q(true);
                    c0691n.q(false);
                    c0691n.q(false);
                }
                Function1 function1114 = function5;
                function10 = function8;
                function11 = function1114;
                pVar4 = pVar3;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) throws Throwable {
                        g.a(function1, pVar4, function11, function9, function10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 384;
        function5 = function2;
        i14 = i10 & 8;
        if (i14 != 0) {
            if ((i3 & 7168) == 0) {
                function6 = function3;
                if (c0691n.h(function6)) {
                    i15 = 2048;
                } else {
                    i15 = 1024;
                }
                i11 |= i15;
            }
            i16 = i10 & 16;
            if (i16 != 0) {
                if ((57344 & i3) == 0) {
                    function7 = function4;
                    if (c0691n.h(function7)) {
                        i17 = 16384;
                    } else {
                        i17 = 8192;
                    }
                    i11 |= i17;
                }
                if ((i11 & 46811) == 9362) {
                    if (i19 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        function5 = null;
                    }
                    function8 = f12504a;
                    if (i14 != 0) {
                        function9 = function8;
                    } else {
                        function9 = function6;
                    }
                    if (i16 == 0) {
                        function8 = function7;
                    }
                    i18 = c0691n.f10798P;
                    pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                    bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                    layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                    interfaceC0688l0M = c0691n.m();
                    c = (C) c0691n.k(N.f11853d);
                    hVar = (h) c0691n.k(N.f11854e);
                    if (function5 != null) {
                        c0691n.U(-88753355);
                        aVarC2 = c(function1, c0691n);
                        c0691n.U(1405779621);
                        c0691n.X();
                        if (c0691n.f10797O) {
                            c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                @Override // p051dc.a
                                public final B invoke() {
                                    return aVarC2.invoke();
                                }
                            });
                        } else {
                            c0691n.g0();
                        }
                        d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                        C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function1115) {
                                g.b(b10).setResetBlock(function1115);
                            }
                        });
                        C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function1115) {
                                g.b(b10).setUpdateBlock(function1115);
                            }
                        });
                        C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function1115) {
                                g.b(b10).setReleaseBlock(function1115);
                            }
                        });
                        c0691n.q(true);
                        c0691n.q(false);
                        c0691n.q(false);
                    } else {
                        c0691n.U(-88752490);
                        aVarC = c(function1, c0691n);
                        c0691n.U(1886828752);
                        c0691n.O(125, 1, null, null);
                        c0691n.f10812q = true;
                        if (c0691n.f10797O) {
                            c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                @Override // p051dc.a
                                public final B invoke() {
                                    return aVarC.invoke();
                                }
                            });
                        } else {
                            c0691n.g0();
                        }
                        d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                        C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function1115) {
                                g.b(b10).setUpdateBlock(function1115);
                            }
                        });
                        C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function1115) {
                                g.b(b10).setReleaseBlock(function1115);
                            }
                        });
                        c0691n.q(true);
                        c0691n.q(false);
                        c0691n.q(false);
                    }
                    Function1 function1115 = function5;
                    function10 = function8;
                    function11 = function1115;
                    pVar4 = pVar3;
                } else {
                    if (i19 != 0) {
                        pVar3 = androidx.compose.ui.m.f11532a;
                    } else {
                        pVar3 = pVar2;
                    }
                    if (i12 != 0) {
                        function5 = null;
                    }
                    function8 = f12504a;
                    if (i14 != 0) {
                        function9 = function8;
                    } else {
                        function9 = function6;
                    }
                    if (i16 == 0) {
                        function8 = function7;
                    }
                    i18 = c0691n.f10798P;
                    pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                    bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                    layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                    interfaceC0688l0M = c0691n.m();
                    c = (C) c0691n.k(N.f11853d);
                    hVar = (h) c0691n.k(N.f11854e);
                    if (function5 != null) {
                        c0691n.U(-88753355);
                        aVarC2 = c(function1, c0691n);
                        c0691n.U(1405779621);
                        c0691n.X();
                        if (c0691n.f10797O) {
                            c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                @Override // p051dc.a
                                public final B invoke() {
                                    return aVarC2.invoke();
                                }
                            });
                        } else {
                            c0691n.g0();
                        }
                        d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                        C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function1116) {
                                g.b(b10).setResetBlock(function1116);
                            }
                        });
                        C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function1116) {
                                g.b(b10).setUpdateBlock(function1116);
                            }
                        });
                        C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function1116) {
                                g.b(b10).setReleaseBlock(function1116);
                            }
                        });
                        c0691n.q(true);
                        c0691n.q(false);
                        c0691n.q(false);
                    } else {
                        c0691n.U(-88752490);
                        aVarC = c(function1, c0691n);
                        c0691n.U(1886828752);
                        c0691n.O(125, 1, null, null);
                        c0691n.f10812q = true;
                        if (c0691n.f10797O) {
                            c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                                @Override // p051dc.a
                                public final B invoke() {
                                    return aVarC.invoke();
                                }
                            });
                        } else {
                            c0691n.g0();
                        }
                        d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                        C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function1116) {
                                g.b(b10).setUpdateBlock(function1116);
                            }
                        });
                        C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((B) obj, (Function1) obj2);
                                return m.f33901a;
                            }

                            public final void invoke(B b10, Function1 function1116) {
                                g.b(b10).setReleaseBlock(function1116);
                            }
                        });
                        c0691n.q(true);
                        c0691n.q(false);
                        c0691n.q(false);
                    }
                    Function1 function1116 = function5;
                    function10 = function8;
                    function11 = function1116;
                    pVar4 = pVar3;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) throws Throwable {
                            g.a(function1, pVar4, function11, function9, function10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 24576;
            function7 = function4;
            if ((i11 & 46811) == 9362) {
                if (i19 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if (i12 != 0) {
                    function5 = null;
                }
                function8 = f12504a;
                if (i14 != 0) {
                    function9 = function8;
                } else {
                    function9 = function6;
                }
                if (i16 == 0) {
                    function8 = function7;
                }
                i18 = c0691n.f10798P;
                pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                interfaceC0688l0M = c0691n.m();
                c = (C) c0691n.k(N.f11853d);
                hVar = (h) c0691n.k(N.f11854e);
                if (function5 != null) {
                    c0691n.U(-88753355);
                    aVarC2 = c(function1, c0691n);
                    c0691n.U(1405779621);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                            @Override // p051dc.a
                            public final B invoke() {
                                return aVarC2.invoke();
                            }
                        });
                    } else {
                        c0691n.g0();
                    }
                    d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                    C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function1117) {
                            g.b(b10).setResetBlock(function1117);
                        }
                    });
                    C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function1117) {
                            g.b(b10).setUpdateBlock(function1117);
                        }
                    });
                    C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function1117) {
                            g.b(b10).setReleaseBlock(function1117);
                        }
                    });
                    c0691n.q(true);
                    c0691n.q(false);
                    c0691n.q(false);
                } else {
                    c0691n.U(-88752490);
                    aVarC = c(function1, c0691n);
                    c0691n.U(1886828752);
                    c0691n.O(125, 1, null, null);
                    c0691n.f10812q = true;
                    if (c0691n.f10797O) {
                        c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                            @Override // p051dc.a
                            public final B invoke() {
                                return aVarC.invoke();
                            }
                        });
                    } else {
                        c0691n.g0();
                    }
                    d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                    C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function1117) {
                            g.b(b10).setUpdateBlock(function1117);
                        }
                    });
                    C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function1117) {
                            g.b(b10).setReleaseBlock(function1117);
                        }
                    });
                    c0691n.q(true);
                    c0691n.q(false);
                    c0691n.q(false);
                }
                Function1 function1117 = function5;
                function10 = function8;
                function11 = function1117;
                pVar4 = pVar3;
            } else {
                if (i19 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if (i12 != 0) {
                    function5 = null;
                }
                function8 = f12504a;
                if (i14 != 0) {
                    function9 = function8;
                } else {
                    function9 = function6;
                }
                if (i16 == 0) {
                    function8 = function7;
                }
                i18 = c0691n.f10798P;
                pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                interfaceC0688l0M = c0691n.m();
                c = (C) c0691n.k(N.f11853d);
                hVar = (h) c0691n.k(N.f11854e);
                if (function5 != null) {
                    c0691n.U(-88753355);
                    aVarC2 = c(function1, c0691n);
                    c0691n.U(1405779621);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                            @Override // p051dc.a
                            public final B invoke() {
                                return aVarC2.invoke();
                            }
                        });
                    } else {
                        c0691n.g0();
                    }
                    d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                    C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function1118) {
                            g.b(b10).setResetBlock(function1118);
                        }
                    });
                    C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function1118) {
                            g.b(b10).setUpdateBlock(function1118);
                        }
                    });
                    C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function1118) {
                            g.b(b10).setReleaseBlock(function1118);
                        }
                    });
                    c0691n.q(true);
                    c0691n.q(false);
                    c0691n.q(false);
                } else {
                    c0691n.U(-88752490);
                    aVarC = c(function1, c0691n);
                    c0691n.U(1886828752);
                    c0691n.O(125, 1, null, null);
                    c0691n.f10812q = true;
                    if (c0691n.f10797O) {
                        c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                            @Override // p051dc.a
                            public final B invoke() {
                                return aVarC.invoke();
                            }
                        });
                    } else {
                        c0691n.g0();
                    }
                    d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                    C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function1118) {
                            g.b(b10).setUpdateBlock(function1118);
                        }
                    });
                    C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function1118) {
                            g.b(b10).setReleaseBlock(function1118);
                        }
                    });
                    c0691n.q(true);
                    c0691n.q(false);
                    c0691n.q(false);
                }
                Function1 function1118 = function5;
                function10 = function8;
                function11 = function1118;
                pVar4 = pVar3;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) throws Throwable {
                        g.a(function1, pVar4, function11, function9, function10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 3072;
        function6 = function3;
        i16 = i10 & 16;
        if (i16 != 0) {
            if ((57344 & i3) == 0) {
                function7 = function4;
                if (c0691n.h(function7)) {
                    i17 = 16384;
                } else {
                    i17 = 8192;
                }
                i11 |= i17;
            }
            if ((i11 & 46811) == 9362) {
                if (i19 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if (i12 != 0) {
                    function5 = null;
                }
                function8 = f12504a;
                if (i14 != 0) {
                    function9 = function8;
                } else {
                    function9 = function6;
                }
                if (i16 == 0) {
                    function8 = function7;
                }
                i18 = c0691n.f10798P;
                pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                interfaceC0688l0M = c0691n.m();
                c = (C) c0691n.k(N.f11853d);
                hVar = (h) c0691n.k(N.f11854e);
                if (function5 != null) {
                    c0691n.U(-88753355);
                    aVarC2 = c(function1, c0691n);
                    c0691n.U(1405779621);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                            @Override // p051dc.a
                            public final B invoke() {
                                return aVarC2.invoke();
                            }
                        });
                    } else {
                        c0691n.g0();
                    }
                    d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                    C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function1119) {
                            g.b(b10).setResetBlock(function1119);
                        }
                    });
                    C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function1119) {
                            g.b(b10).setUpdateBlock(function1119);
                        }
                    });
                    C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function1119) {
                            g.b(b10).setReleaseBlock(function1119);
                        }
                    });
                    c0691n.q(true);
                    c0691n.q(false);
                    c0691n.q(false);
                } else {
                    c0691n.U(-88752490);
                    aVarC = c(function1, c0691n);
                    c0691n.U(1886828752);
                    c0691n.O(125, 1, null, null);
                    c0691n.f10812q = true;
                    if (c0691n.f10797O) {
                        c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                            @Override // p051dc.a
                            public final B invoke() {
                                return aVarC.invoke();
                            }
                        });
                    } else {
                        c0691n.g0();
                    }
                    d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                    C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function1119) {
                            g.b(b10).setUpdateBlock(function1119);
                        }
                    });
                    C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function1119) {
                            g.b(b10).setReleaseBlock(function1119);
                        }
                    });
                    c0691n.q(true);
                    c0691n.q(false);
                    c0691n.q(false);
                }
                Function1 function1119 = function5;
                function10 = function8;
                function11 = function1119;
                pVar4 = pVar3;
            } else {
                if (i19 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                if (i12 != 0) {
                    function5 = null;
                }
                function8 = f12504a;
                if (i14 != 0) {
                    function9 = function8;
                } else {
                    function9 = function6;
                }
                if (i16 == 0) {
                    function8 = function7;
                }
                i18 = c0691n.f10798P;
                pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
                bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
                layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                interfaceC0688l0M = c0691n.m();
                c = (C) c0691n.k(N.f11853d);
                hVar = (h) c0691n.k(N.f11854e);
                if (function5 != null) {
                    c0691n.U(-88753355);
                    aVarC2 = c(function1, c0691n);
                    c0691n.U(1405779621);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                            @Override // p051dc.a
                            public final B invoke() {
                                return aVarC2.invoke();
                            }
                        });
                    } else {
                        c0691n.g0();
                    }
                    d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                    C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function11110) {
                            g.b(b10).setResetBlock(function11110);
                        }
                    });
                    C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function11110) {
                            g.b(b10).setUpdateBlock(function11110);
                        }
                    });
                    C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function11110) {
                            g.b(b10).setReleaseBlock(function11110);
                        }
                    });
                    c0691n.q(true);
                    c0691n.q(false);
                    c0691n.q(false);
                } else {
                    c0691n.U(-88752490);
                    aVarC = c(function1, c0691n);
                    c0691n.U(1886828752);
                    c0691n.O(125, 1, null, null);
                    c0691n.f10812q = true;
                    if (c0691n.f10797O) {
                        c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                            @Override // p051dc.a
                            public final B invoke() {
                                return aVarC.invoke();
                            }
                        });
                    } else {
                        c0691n.g0();
                    }
                    d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                    C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function11110) {
                            g.b(b10).setUpdateBlock(function11110);
                        }
                    });
                    C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((B) obj, (Function1) obj2);
                            return m.f33901a;
                        }

                        public final void invoke(B b10, Function1 function11110) {
                            g.b(b10).setReleaseBlock(function11110);
                        }
                    });
                    c0691n.q(true);
                    c0691n.q(false);
                    c0691n.q(false);
                }
                Function1 function11110 = function5;
                function10 = function8;
                function11 = function11110;
                pVar4 = pVar3;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) throws Throwable {
                        g.a(function1, pVar4, function11, function9, function10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 24576;
        function7 = function4;
        if ((i11 & 46811) == 9362) {
            if (i19 != 0) {
                pVar3 = androidx.compose.ui.m.f11532a;
            } else {
                pVar3 = pVar2;
            }
            if (i12 != 0) {
                function5 = null;
            }
            function8 = f12504a;
            if (i14 != 0) {
                function9 = function8;
            } else {
                function9 = function6;
            }
            if (i16 == 0) {
                function8 = function7;
            }
            i18 = c0691n.f10798P;
            pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
            bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
            layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
            interfaceC0688l0M = c0691n.m();
            c = (C) c0691n.k(N.f11853d);
            hVar = (h) c0691n.k(N.f11854e);
            if (function5 != null) {
                c0691n.U(-88753355);
                aVarC2 = c(function1, c0691n);
                c0691n.U(1405779621);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                        {
                            super(0);
                        }

                        /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                        @Override // p051dc.a
                        public final B invoke() {
                            return aVarC2.invoke();
                        }
                    });
                } else {
                    c0691n.g0();
                }
                d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((B) obj, (Function1) obj2);
                        return m.f33901a;
                    }

                    public final void invoke(B b10, Function1 function11111) {
                        g.b(b10).setResetBlock(function11111);
                    }
                });
                C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((B) obj, (Function1) obj2);
                        return m.f33901a;
                    }

                    public final void invoke(B b10, Function1 function11111) {
                        g.b(b10).setUpdateBlock(function11111);
                    }
                });
                C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((B) obj, (Function1) obj2);
                        return m.f33901a;
                    }

                    public final void invoke(B b10, Function1 function11111) {
                        g.b(b10).setReleaseBlock(function11111);
                    }
                });
                c0691n.q(true);
                c0691n.q(false);
                c0691n.q(false);
            } else {
                c0691n.U(-88752490);
                aVarC = c(function1, c0691n);
                c0691n.U(1886828752);
                c0691n.O(125, 1, null, null);
                c0691n.f10812q = true;
                if (c0691n.f10797O) {
                    c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                        {
                            super(0);
                        }

                        /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                        @Override // p051dc.a
                        public final B invoke() {
                            return aVarC.invoke();
                        }
                    });
                } else {
                    c0691n.g0();
                }
                d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((B) obj, (Function1) obj2);
                        return m.f33901a;
                    }

                    public final void invoke(B b10, Function1 function11111) {
                        g.b(b10).setUpdateBlock(function11111);
                    }
                });
                C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((B) obj, (Function1) obj2);
                        return m.f33901a;
                    }

                    public final void invoke(B b10, Function1 function11111) {
                        g.b(b10).setReleaseBlock(function11111);
                    }
                });
                c0691n.q(true);
                c0691n.q(false);
                c0691n.q(false);
            }
            Function1 function11111 = function5;
            function10 = function8;
            function11 = function11111;
            pVar4 = pVar3;
        } else {
            if (i19 != 0) {
                pVar3 = androidx.compose.ui.m.f11532a;
            } else {
                pVar3 = pVar2;
            }
            if (i12 != 0) {
                function5 = null;
            }
            function8 = f12504a;
            if (i14 != 0) {
                function9 = function8;
            } else {
                function9 = function6;
            }
            if (i16 == 0) {
                function8 = function7;
            }
            i18 = c0691n.f10798P;
            pVarC = androidx.compose.ui.a.c(c0691n, pVar3);
            bVar = (T.b) c0691n.k(AbstractC0801d0.f11932e);
            layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
            interfaceC0688l0M = c0691n.m();
            c = (C) c0691n.k(N.f11853d);
            hVar = (h) c0691n.k(N.f11854e);
            if (function5 != null) {
                c0691n.U(-88753355);
                aVarC2 = c(function1, c0691n);
                c0691n.U(1405779621);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                        {
                            super(0);
                        }

                        /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                        @Override // p051dc.a
                        public final B invoke() {
                            return aVarC2.invoke();
                        }
                    });
                } else {
                    c0691n.g0();
                }
                d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                C0663c.R(c0691n, function5, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((B) obj, (Function1) obj2);
                        return m.f33901a;
                    }

                    public final void invoke(B b10, Function1 function11112) {
                        g.b(b10).setResetBlock(function11112);
                    }
                });
                C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((B) obj, (Function1) obj2);
                        return m.f33901a;
                    }

                    public final void invoke(B b10, Function1 function11112) {
                        g.b(b10).setUpdateBlock(function11112);
                    }
                });
                C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((B) obj, (Function1) obj2);
                        return m.f33901a;
                    }

                    public final void invoke(B b10, Function1 function11112) {
                        g.b(b10).setReleaseBlock(function11112);
                    }
                });
                c0691n.q(true);
                c0691n.q(false);
                c0691n.q(false);
            } else {
                c0691n.U(-88752490);
                aVarC = c(function1, c0691n);
                c0691n.U(1886828752);
                c0691n.O(125, 1, null, null);
                c0691n.f10812q = true;
                if (c0691n.f10797O) {
                    c0691n.l(new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                        {
                            super(0);
                        }

                        /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.B, java.lang.Object] */
                        @Override // p051dc.a
                        public final B invoke() {
                            return aVarC.invoke();
                        }
                    });
                } else {
                    c0691n.g0();
                }
                d(c0691n, pVarC, i18, bVar, c, hVar, layoutDirection, interfaceC0688l0M);
                C0663c.R(c0691n, function8, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((B) obj, (Function1) obj2);
                        return m.f33901a;
                    }

                    public final void invoke(B b10, Function1 function11112) {
                        g.b(b10).setUpdateBlock(function11112);
                    }
                });
                C0663c.R(c0691n, function9, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((B) obj, (Function1) obj2);
                        return m.f33901a;
                    }

                    public final void invoke(B b10, Function1 function11112) {
                        g.b(b10).setReleaseBlock(function11112);
                    }
                });
                c0691n.q(true);
                c0691n.q(false);
                c0691n.q(false);
            }
            Function1 function11112 = function5;
            function10 = function8;
            function11 = function11112;
            pVar4 = pVar3;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i20) throws Throwable {
                    g.a(function1, pVar4, function11, function9, function10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }

    public static final ViewFactoryHolder b(B b10) {
        c cVar = b10.k;
        if (cVar != null) {
            return (ViewFactoryHolder) cVar;
        }
        throw new IllegalStateException("Required value was null.");
    }

    public static final p051dc.a c(final Function1 function1, InterfaceC0683j interfaceC0683j) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(2030558801);
        final int i3 = c0691n.f10798P;
        final Context context = (Context) c0691n.k(N.f11852b);
        final C0687l c0687lM = C0663c.M(c0691n);
        final androidx.compose.runtime.saveable.g gVar = (androidx.compose.runtime.saveable.g) c0691n.k(i.f10892a);
        final View view = (View) c0691n.k(N.f11855f);
        p051dc.a aVar = new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$createAndroidViewNodeFactory$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final B invoke() {
                Context context2 = context;
                Function1 function2 = function1;
                AbstractC0695p abstractC0695p = c0687lM;
                androidx.compose.runtime.saveable.g gVar2 = gVar;
                int i10 = i3;
                KeyEvent.Callback callback = view;
                kotlin.jvm.internal.h.e(callback, "null cannot be cast to non-null type androidx.compose.ui.node.Owner");
                return new ViewFactoryHolder(context2, function2, abstractC0695p, gVar2, i10, (f0) callback).getLayoutNode();
            }
        };
        c0691n.q(false);
        return aVar;
    }

    public static final void d(InterfaceC0683j interfaceC0683j, p pVar, int i3, T.b bVar, C c, h hVar, LayoutDirection layoutDirection, InterfaceC0688l0 interfaceC0688l0) {
        InterfaceC0776h.f11724n1.getClass();
        C0663c.R(interfaceC0683j, interfaceC0688l0, C0775g.f11721e);
        C0663c.R(interfaceC0683j, pVar, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((B) obj, (p) obj2);
                return m.f33901a;
            }

            public final void invoke(B b10, p pVar2) {
                g.b(b10).setModifier(pVar2);
            }
        });
        C0663c.R(interfaceC0683j, bVar, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((B) obj, (T.b) obj2);
                return m.f33901a;
            }

            public final void invoke(B b10, T.b bVar2) {
                g.b(b10).setDensity(bVar2);
            }
        });
        C0663c.R(interfaceC0683j, c, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$3
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((B) obj, (C) obj2);
                return m.f33901a;
            }

            public final void invoke(B b10, C c10) {
                g.b(b10).setLifecycleOwner(c10);
            }
        });
        C0663c.R(interfaceC0683j, hVar, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$4
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((B) obj, (h) obj2);
                return m.f33901a;
            }

            public final void invoke(B b10, h hVar2) {
                g.b(b10).setSavedStateRegistryOwner(hVar2);
            }
        });
        C0663c.R(interfaceC0683j, layoutDirection, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$5
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((B) obj, (LayoutDirection) obj2);
                return m.f33901a;
            }

            public final void invoke(B b10, LayoutDirection layoutDirection2) {
                ViewFactoryHolder viewFactoryHolderB = g.b(b10);
                int i10 = f.f12503a[layoutDirection2.ordinal()];
                int i11 = 1;
                if (i10 == 1) {
                    i11 = 0;
                } else if (i10 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                viewFactoryHolderB.setLayoutDirection(i11);
            }
        });
        Function2 function2 = C0775g.f11723g;
        C0691n c0691n = (C0691n) interfaceC0683j;
        if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i3))) {
            d1.v(i3, c0691n, i3, function2);
        }
    }
}
