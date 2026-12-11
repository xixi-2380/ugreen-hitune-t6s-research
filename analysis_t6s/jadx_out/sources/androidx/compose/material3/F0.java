package androidx.compose.material3;

import androidx.compose.animation.AbstractC0398d;
import androidx.compose.animation.C0405k;
import androidx.compose.animation.C0412s;
import androidx.compose.animation.InterfaceC0400f;
import androidx.compose.animation.InterfaceC0402h;
import androidx.compose.animation.InterfaceC0408n;
import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.InterfaceC0394w;
import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.foundation.C0491q;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.foundation.layout.AbstractC0468t;
import androidx.compose.foundation.layout.C0455f;
import androidx.compose.foundation.layout.C0458i;
import androidx.compose.foundation.layout.C0466q;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.InterfaceC0457h;
import androidx.compose.foundation.lazy.grid.C0475a;
import androidx.compose.foundation.lazy.layout.AbstractC0483f;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.C0713x;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import androidx.compose.ui.platform.AbstractC0801d0;
import androidx.compose.ui.unit.LayoutDirection;
import com.iflytek.sparkchain.utils.DataUtil;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;
import p285y.AbstractC2192g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class F0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f9860a = 48;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f9861b = 56;
    public static final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.compose.foundation.layout.W f9862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.compose.foundation.layout.W f9863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.compose.foundation.layout.W f9864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f9865g;

    static {
        float f10 = 12;
        c = f10;
        f9862d = AbstractC0451b.c(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, f10, f10, 3);
        float f11 = 24;
        float f12 = 16;
        f9863e = AbstractC0451b.c(f11, f12, f10, CropImageView.DEFAULT_ASPECT_RATIO, 8);
        f9864f = AbstractC0451b.c(f11, CropImageView.DEFAULT_ASPECT_RATIO, f10, f10, 2);
        f9865g = f12;
    }

    /* JADX WARN: Type inference failed for: r2v17, types: [androidx.compose.material3.DatePickerKt$DateEntryContainer$2$1, kotlin.jvm.internal.Lambda] */
    public static final void a(final androidx.compose.ui.p pVar, final Function2 function2, final Function2 function3, final Function2 function4, final C0656z0 c0656z0, final androidx.compose.ui.text.B b10, final float f10, final Function2 function5, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        final Function2 function6;
        final Function2 function7;
        C0691n c0691n;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(1507356255);
        if ((i3 & 6) == 0) {
            i10 = (c0691n2.f(pVar) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n2.h(function2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            function6 = function3;
            i10 |= c0691n2.h(function6) ? 256 : 128;
        } else {
            function6 = function3;
        }
        if ((i3 & 3072) == 0) {
            function7 = function4;
            i10 |= c0691n2.h(function7) ? 2048 : 1024;
        } else {
            function7 = function4;
        }
        if ((i3 & 24576) == 0) {
            i10 |= c0691n2.f(c0656z0) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i10 |= c0691n2.f(b10) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((1572864 & i3) == 0) {
            i10 |= c0691n2.c(f10) ? 1048576 : 524288;
        }
        if ((12582912 & i3) == 0) {
            i10 |= c0691n2.h(function5) ? 8388608 : 4194304;
        }
        int i11 = i10;
        if ((i11 & 4793491) == 4793490 && c0691n2.z()) {
            c0691n2.N();
            c0691n = c0691n2;
        } else {
            androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(androidx.compose.foundation.layout.j0.n(pVar, AbstractC2192g.f38845e, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 14), false, new Function1() { // from class: androidx.compose.material3.DatePickerKt$DateEntryContainer$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.semantics.v) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                    androidx.compose.ui.semantics.t.j(vVar);
                }
            });
            c0691n2.U(-483455358);
            androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n2);
            c0691n2.U(-1323940314);
            int i12 = c0691n2.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n2.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarB);
            c0691n2.X();
            if (c0691n2.f10797O) {
                c0691n2.l(aVar);
            } else {
                c0691n2.g0();
            }
            C0663c.R(c0691n2, hA, C0775g.f11722f);
            C0663c.R(c0691n2, interfaceC0688l0M, C0775g.f11721e);
            Function2 function8 = C0775g.f11723g;
            if (c0691n2.f10797O || !kotlin.jvm.internal.h.b(c0691n2.J(), Integer.valueOf(i12))) {
                androidx.appcompat.widget.d1.v(i12, c0691n2, i12, function8);
            }
            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n2), c0691n2, 2058660585);
            b(androidx.compose.ui.m.f11532a, function2, c0656z0.f10576b, c0656z0.c, f10, androidx.compose.runtime.internal.b.b(c0691n2, -229007058, new Function2() { // from class: androidx.compose.material3.DatePickerKt$DateEntryContainer$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                /* JADX WARN: Type inference failed for: r0v9, types: [androidx.compose.material3.DatePickerKt$DateEntryContainer$2$1$1$1$1, kotlin.jvm.internal.Lambda] */
                public final void invoke(InterfaceC0683j interfaceC0683j2, int i13) {
                    InterfaceC0457h interfaceC0457h;
                    if ((i13 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    FillElement fillElement = androidx.compose.foundation.layout.j0.f8717a;
                    final Function2 function9 = function6;
                    Function2 function10 = function7;
                    Function2 function11 = function2;
                    C0656z0 c0656z1 = c0656z0;
                    androidx.compose.ui.text.B b11 = b10;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(-483455358);
                    androidx.compose.ui.layout.H hA2 = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n4);
                    c0691n4.U(-1323940314);
                    int i14 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M2 = c0691n4.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar2 = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(fillElement);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar2);
                    } else {
                        c0691n4.g0();
                    }
                    Function2 function12 = C0775g.f11722f;
                    C0663c.R(c0691n4, hA2, function12);
                    Function2 function13 = C0775g.f11721e;
                    C0663c.R(c0691n4, interfaceC0688l0M2, function13);
                    Function2 function14 = C0775g.f11723g;
                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i14))) {
                        androidx.appcompat.widget.d1.v(i14, c0691n4, i14, function14);
                    }
                    androidx.appcompat.widget.d1.y(c0691n4, aVarL2, c0691n4, 0, 2058660585);
                    if (function9 == null || function10 == null) {
                        interfaceC0457h = function9 != null ? AbstractC0460k.f8723a : AbstractC0460k.f8724b;
                    } else {
                        interfaceC0457h = AbstractC0460k.f8728g;
                    }
                    androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                    c0691n4.U(693286680);
                    androidx.compose.ui.layout.H hA3 = androidx.compose.foundation.layout.d0.a(interfaceC0457h, hVar, c0691n4);
                    c0691n4.U(-1323940314);
                    int i15 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M3 = c0691n4.m();
                    androidx.compose.runtime.internal.a aVarL3 = AbstractC0760q.l(fillElement);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar2);
                    } else {
                        c0691n4.g0();
                    }
                    C0663c.R(c0691n4, hA3, function12);
                    C0663c.R(c0691n4, interfaceC0688l0M3, function13);
                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i15))) {
                        androidx.appcompat.widget.d1.v(i15, c0691n4, i15, function14);
                    }
                    androidx.appcompat.widget.d1.y(c0691n4, aVarL3, c0691n4, 0, 2058660585);
                    c0691n4.U(-1011363262);
                    if (function9 != null) {
                        final androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.f8707a;
                        z3.a(b11, androidx.compose.runtime.internal.b.b(c0691n4, -962031352, new Function2() { // from class: androidx.compose.material3.DatePickerKt$DateEntryContainer$2$1$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i16) {
                                if ((i16 & 3) == 2) {
                                    C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                    if (c0691n5.z()) {
                                        c0691n5.N();
                                        return;
                                    }
                                }
                                androidx.compose.ui.p pVarA = f0Var.a(androidx.compose.ui.m.f11532a, 1.0f);
                                Function2 function15 = function9;
                                C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                c0691n6.U(733328855);
                                androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n6);
                                c0691n6.U(-1323940314);
                                int i17 = c0691n6.f10798P;
                                InterfaceC0688l0 interfaceC0688l0M4 = c0691n6.m();
                                InterfaceC0776h.f11724n1.getClass();
                                p051dc.a aVar3 = C0775g.f11719b;
                                androidx.compose.runtime.internal.a aVarL4 = AbstractC0760q.l(pVarA);
                                c0691n6.X();
                                if (c0691n6.f10797O) {
                                    c0691n6.l(aVar3);
                                } else {
                                    c0691n6.g0();
                                }
                                C0663c.R(c0691n6, hC, C0775g.f11722f);
                                C0663c.R(c0691n6, interfaceC0688l0M4, C0775g.f11721e);
                                Function2 function16 = C0775g.f11723g;
                                if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i17))) {
                                    androidx.appcompat.widget.d1.v(i17, c0691n6, i17, function16);
                                }
                                androidx.appcompat.widget.d1.y(c0691n6, aVarL4, c0691n6, 0, 2058660585);
                                androidx.appcompat.widget.d1.D(function15, c0691n6, 0, false, true);
                                c0691n6.q(false);
                                c0691n6.q(false);
                            }
                        }), c0691n4, 48);
                    }
                    c0691n4.q(false);
                    c0691n4.U(1449827808);
                    if (function10 != null) {
                        function10.invoke(c0691n4, 0);
                    }
                    androidx.appcompat.widget.d1.A(c0691n4, false, false, true, false);
                    c0691n4.q(false);
                    c0691n4.U(1680523079);
                    if (function11 != null || function9 != null || function10 != null) {
                        AbstractC0581j.j(null, CropImageView.DEFAULT_ASPECT_RATIO, c0656z1.x, c0691n4, 0, 3);
                    }
                    androidx.appcompat.widget.d1.A(c0691n4, false, false, true, false);
                    c0691n4.q(false);
                }
            }), c0691n2, (i11 & 112) | 196614 | (57344 & (i11 >> 6)));
            c0691n = c0691n2;
            androidx.appcompat.widget.d1.x(14 & (i11 >> 21), function5, c0691n, false, true);
            c0691n.q(false);
            c0691n.q(false);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DatePickerKt$DateEntryContainer$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i13) {
                    F0.a(pVar, function2, function3, function4, c0656z0, b10, f10, function5, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    /* JADX WARN: Type inference failed for: r3v16, types: [androidx.compose.material3.DatePickerKt$DatePickerHeader$1$1, kotlin.jvm.internal.Lambda] */
    public static final void b(final androidx.compose.ui.p pVar, final Function2 function2, final long j, final long j2, final float f10, final Function2 function3, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        boolean z10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-996037719);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.f(pVar) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n.h(function2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n.e(j) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i10 |= c0691n.e(j2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i10 |= c0691n.c(f10) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i10 |= c0691n.h(function3) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((74899 & i10) == 74898 && c0691n.z()) {
            c0691n.N();
        } else {
            androidx.compose.ui.p pVarB = androidx.compose.ui.m.f11532a;
            if (function2 != null) {
                pVarB = androidx.compose.foundation.layout.j0.b(pVarB, CropImageView.DEFAULT_ASPECT_RATIO, f10, 1);
            }
            androidx.compose.ui.p pVarF0 = pVar.f0(androidx.compose.foundation.layout.j0.f8717a).f0(pVarB);
            C0455f c0455f = AbstractC0460k.f8728g;
            c0691n.U(-483455358);
            androidx.compose.ui.layout.H hA = AbstractC0468t.a(c0455f, androidx.compose.ui.b.f11025l, c0691n);
            c0691n.U(-1323940314);
            int i11 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF0);
            c0691n.X();
            int i12 = i10;
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hA, C0775g.f11722f);
            C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
            Function2 function4 = C0775g.f11723g;
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i11))) {
                androidx.appcompat.widget.d1.v(i11, c0691n, i11, function4);
            }
            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n), c0691n, 2058660585);
            c0691n.U(1127544336);
            if (function2 != null) {
                z10 = false;
                AbstractC0581j.n(j, Q3.a((O3) c0691n.k(Q3.f9996a), AbstractC2192g.f38858t), androidx.compose.runtime.internal.b.b(c0691n, 1936268514, new Function2() { // from class: androidx.compose.material3.DatePickerKt$DatePickerHeader$1$1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i13) {
                        if ((i13 & 3) == 2) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        androidx.compose.ui.i iVar = androidx.compose.ui.b.f11021f;
                        Function2 function5 = function2;
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        c0691n3.U(733328855);
                        androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n3);
                        c0691n3.U(-1323940314);
                        int i14 = c0691n3.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M2 = c0691n3.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar2 = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                        c0691n3.X();
                        if (c0691n3.f10797O) {
                            c0691n3.l(aVar2);
                        } else {
                            c0691n3.g0();
                        }
                        C0663c.R(c0691n3, hC, C0775g.f11722f);
                        C0663c.R(c0691n3, interfaceC0688l0M2, C0775g.f11721e);
                        Function2 function6 = C0775g.f11723g;
                        if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i14))) {
                            androidx.appcompat.widget.d1.v(i14, c0691n3, i14, function6);
                        }
                        androidx.appcompat.widget.d1.y(c0691n3, aVarL2, c0691n3, 0, 2058660585);
                        androidx.appcompat.widget.d1.D(function5, c0691n3, 0, false, true);
                        c0691n3.q(false);
                        c0691n3.q(false);
                    }
                }), c0691n, ((i12 >> 6) & 14) | 384);
            } else {
                z10 = false;
            }
            c0691n.q(z10);
            C0663c.a(androidx.compose.foundation.text.o.f(j2, AbstractC0640v0.f10525a), function3, c0691n, ((i12 >> 12) & 112) | 8);
            androidx.appcompat.widget.d1.A(c0691n, z10, true, z10, z10);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DatePickerKt$DatePickerHeader$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i13) {
                    F0.b(pVar, function2, j, j2, f10, function3, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [androidx.compose.material3.DatePickerKt$Day$2, kotlin.jvm.internal.Lambda] */
    public static final void c(final androidx.compose.ui.p pVar, final boolean z10, final p051dc.a aVar, final boolean z11, final boolean z12, final boolean z13, final boolean z14, final String str, final C0656z0 c0656z0, final Function2 function2, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        long j;
        boolean z15;
        androidx.compose.runtime.Q0 q0N;
        boolean z16;
        C0491q c0491q;
        androidx.compose.runtime.Q0 q0A;
        C0691n c0691n;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-1434777861);
        if ((i3 & 6) == 0) {
            i10 = (c0691n2.f(pVar) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n2.g(z10) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n2.h(aVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i10 |= c0691n2.g(z11) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i10 |= c0691n2.g(z12) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i10 |= c0691n2.g(z13) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((1572864 & i3) == 0) {
            i10 |= c0691n2.g(z14) ? 1048576 : 524288;
        }
        if ((12582912 & i3) == 0) {
            i10 |= c0691n2.f(str) ? 8388608 : 4194304;
        }
        if ((100663296 & i3) == 0) {
            i10 |= c0691n2.f(c0656z0) ? 67108864 : 33554432;
        }
        if ((805306368 & i3) == 0) {
            i10 |= c0691n2.h(function2) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
        }
        if ((306783379 & i10) == 306783378 && c0691n2.z()) {
            c0691n2.N();
            c0691n = c0691n2;
        } else {
            c0691n2.U(1664739143);
            boolean z17 = (29360128 & i10) == 8388608;
            Object objJ = c0691n2.J();
            if (z17 || objJ == C0681i.f10754a) {
                objJ = new Function1() { // from class: androidx.compose.material3.DatePickerKt$Day$1$1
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
                        androidx.compose.ui.semantics.t.r(vVar, new androidx.compose.ui.text.f(6, str, null));
                        androidx.compose.ui.semantics.t.p(vVar, 0);
                    }
                };
                c0691n2.d0(objJ);
            }
            c0691n2.q(false);
            androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(pVar, true, (Function1) objJ);
            androidx.compose.ui.graphics.W wA = J2.a(AbstractC2192g.f38846f, c0691n2);
            int i11 = i10 >> 3;
            c0656z0.getClass();
            c0691n2.U(-1240482658);
            if (z10) {
                j = z12 ? c0656z0.f10589r : c0656z0.f10590s;
            } else {
                j = C0737u.f11262e;
            }
            if (z11) {
                c0691n2.U(1577421952);
                z15 = false;
                q0N = androidx.compose.animation.K.a(j, AbstractC0374b.x(100, 0, null, 6), c0691n2, 0);
                c0691n2.q(false);
            } else {
                z15 = false;
                c0691n2.U(1577422116);
                q0N = C0663c.N(new C0737u(j), c0691n2);
                c0691n2.q(false);
            }
            c0691n2.q(z15);
            long j2 = ((C0737u) q0N.getValue()).f11265a;
            long j3 = c0656z0.f10586o;
            c0691n2.U(-1233694918);
            if (z10 && z12) {
                j3 = c0656z0.f10587p;
            } else if (z10 && !z12) {
                j3 = c0656z0.f10588q;
            } else if (z14 && z12) {
                j3 = c0656z0.w;
            } else if (!z14 || z12) {
                if (z13) {
                    j3 = c0656z0.f10591t;
                } else if (z12) {
                    j3 = c0656z0.f10585n;
                }
            }
            if (z14) {
                c0691n2.U(379022200);
                q0A = C0663c.N(new C0737u(j3), c0691n2);
                z16 = false;
                c0691n2.q(false);
                c0491q = null;
            } else {
                z16 = false;
                c0691n2.U(379022258);
                c0491q = null;
                q0A = androidx.compose.animation.K.a(j3, AbstractC0374b.x(100, 0, null, 6), c0691n2, 0);
                c0691n2.q(false);
            }
            c0691n2.q(z16);
            c0691n = c0691n2;
            AbstractC0550c3.b(z10, aVar, pVarB, z12, wA, j2, ((C0737u) q0A.getValue()).f11265a, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, (!z13 || z10) ? c0491q : AbstractC0446i.a(AbstractC2192g.f38851m, c0656z0.f10592u), null, androidx.compose.runtime.internal.b.b(c0691n2, -2031780827, new Function2() { // from class: androidx.compose.material3.DatePickerKt$Day$2
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i12) {
                    if ((i12 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    androidx.compose.ui.p pVarI = androidx.compose.foundation.layout.j0.i(androidx.compose.ui.m.f11532a, AbstractC2192g.k, AbstractC2192g.j);
                    androidx.compose.ui.i iVar = androidx.compose.ui.b.f11019d;
                    Function2 function3 = function2;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(733328855);
                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n4);
                    c0691n4.U(-1323940314);
                    int i13 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar2 = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarI);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar2);
                    } else {
                        c0691n4.g0();
                    }
                    C0663c.R(c0691n4, hC, C0775g.f11722f);
                    C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function4 = C0775g.f11723g;
                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i13))) {
                        androidx.appcompat.widget.d1.v(i13, c0691n4, i13, function4);
                    }
                    androidx.appcompat.widget.d1.y(c0691n4, aVarL, c0691n4, 0, 2058660585);
                    androidx.appcompat.widget.d1.D(function3, c0691n4, 0, false, true);
                    c0691n4.q(false);
                    c0691n4.q(false);
                }
            }), c0691n, i11 & 7294, 1408);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DatePickerKt$Day$3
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
                    F0.c(pVar, z10, aVar, z11, z12, z13, z14, str, c0656z0, function2, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    public static final void d(androidx.compose.ui.p pVar, final int i3, final Function1 function1, InterfaceC0683j interfaceC0683j, final int i10) {
        int i11;
        boolean z10;
        final androidx.compose.ui.p pVar2;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1393846115);
        if ((i10 & 6) == 0) {
            i11 = (c0691n.f(pVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c0691n.d(i3) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c0691n.h(function1) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && c0691n.z()) {
            c0691n.N();
            pVar2 = pVar;
        } else {
            androidx.compose.runtime.T t3 = C0681i.f10754a;
            if (i3 == 0) {
                c0691n.U(-1814955688);
                c0691n.U(-1814955657);
                z10 = (i11 & 896) == 256;
                Object objJ = c0691n.J();
                if (z10 || objJ == t3) {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.DatePickerKt$DisplayModeToggleButton$1$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m212invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m212invoke() {
                            function1.invoke(new P0(1));
                        }
                    };
                    c0691n.d0(objJ);
                }
                c0691n.q(false);
                pVar2 = pVar;
                AbstractC0581j.k((p051dc.a) objJ, pVar2, false, null, null, AbstractC0587k0.f10309a, c0691n, ((i11 << 3) & 112) | 196608, 28);
                c0691n.q(false);
            } else {
                c0691n.U(-1814955404);
                c0691n.U(-1814955373);
                z10 = (i11 & 896) == 256;
                Object objJ2 = c0691n.J();
                if (z10 || objJ2 == t3) {
                    objJ2 = new p051dc.a() { // from class: androidx.compose.material3.DatePickerKt$DisplayModeToggleButton$2$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m213invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m213invoke() {
                            function1.invoke(new P0(0));
                        }
                    };
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                pVar2 = pVar;
                AbstractC0581j.k((p051dc.a) objJ2, pVar2, false, null, null, AbstractC0587k0.f10310b, c0691n, ((i11 << 3) & 112) | 196608, 28);
                c0691n.q(false);
            }
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DatePickerKt$DisplayModeToggleButton$3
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
                    F0.d(pVar2, i3, function1, interfaceC0683j2, C0663c.V(i10 | 1));
                }
            };
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [androidx.compose.material3.DatePickerKt$HorizontalMonthsList$1, kotlin.jvm.internal.Lambda] */
    public static final void e(androidx.compose.foundation.lazy.r rVar, final Long l3, final Function1 function1, final Function1 function2, final M m2, final p119ic.i iVar, final C0 c10, final D2 d10, final C0656z0 c0656z0, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        Long l10;
        Object datePickerKt$HorizontalMonthsList$2$1;
        final androidx.compose.foundation.lazy.r rVar2 = rVar;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1994757941);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.f(rVar2) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            l10 = l3;
            i10 |= c0691n.f(l10) ? 32 : 16;
        } else {
            l10 = l3;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n.h(function1) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i10 |= c0691n.h(function2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i10 |= c0691n.h(m2) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i10 |= c0691n.h(iVar) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((1572864 & i3) == 0) {
            i10 |= (2097152 & i3) == 0 ? c0691n.f(c10) : c0691n.h(c10) ? 1048576 : 524288;
        }
        if ((12582912 & i3) == 0) {
            i10 |= c0691n.f(d10) ? 8388608 : 4194304;
        }
        if ((100663296 & i3) == 0) {
            i10 |= c0691n.f(c0656z0) ? 67108864 : 33554432;
        }
        if ((38347923 & i10) == 38347922 && c0691n.z()) {
            c0691n.N();
        } else {
            final L lH = m2.h();
            c0691n.U(1346192500);
            boolean zF = c0691n.f(iVar);
            Object objJ = c0691n.J();
            androidx.compose.runtime.T t3 = C0681i.f10754a;
            if (zF || objJ == t3) {
                objJ = m2.e(iVar.f31153a, 1);
                c0691n.d0(objJ);
            }
            final O o3 = (O) objJ;
            c0691n.q(false);
            int i11 = i10;
            final Long l11 = l10;
            z3.a(Q3.a((O3) c0691n.k(Q3.f9996a), AbstractC2192g.f38847g), androidx.compose.runtime.internal.b.b(c0691n, 1504086906, new Function2() { // from class: androidx.compose.material3.DatePickerKt$HorizontalMonthsList$1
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
                    if ((i12 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(androidx.compose.ui.m.f11532a, false, new Function1() { // from class: androidx.compose.material3.DatePickerKt$HorizontalMonthsList$1.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.i iVar2 = new androidx.compose.ui.semantics.i(new p051dc.a() { // from class: androidx.compose.material3.DatePickerKt.HorizontalMonthsList.1.1.1
                                @Override // p051dc.a
                                public final Float invoke() {
                                    return Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
                                }
                            }, new p051dc.a() { // from class: androidx.compose.material3.DatePickerKt.HorizontalMonthsList.1.1.2
                                @Override // p051dc.a
                                public final Float invoke() {
                                    return Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
                                }
                            }, false);
                            kotlin.reflect.y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
                            androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12153o;
                            kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[8];
                            uVar.a(vVar, iVar2);
                        }
                    });
                    androidx.compose.foundation.lazy.r rVar3 = rVar2;
                    A0 a2 = A0.f9781a;
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    c0691n3.U(-2036003494);
                    androidx.compose.animation.core.r rVar4 = new androidx.compose.animation.core.r(new O4.f(2));
                    T.b bVar = (T.b) c0691n3.k(AbstractC0801d0.f11932e);
                    c0691n3.U(-1872611444);
                    boolean zF2 = c0691n3.f(bVar);
                    Object objJ2 = c0691n3.J();
                    androidx.compose.runtime.T t8 = C0681i.f10754a;
                    if (zF2 || objJ2 == t8) {
                        objJ2 = new C0540a3(rVar3, rVar4, AbstractC0374b.w(5, null), bVar);
                        c0691n3.d0(objJ2);
                    }
                    C0540a3 c0540a3 = (C0540a3) objJ2;
                    c0691n3.q(false);
                    c0691n3.q(false);
                    c0691n3.U(1286688325);
                    boolean zH = c0691n3.h(iVar) | c0691n3.h(m2) | c0691n3.f(o3) | c0691n3.f(function1) | c0691n3.f(lH) | c0691n3.f(l11) | c0691n3.h(c10) | c0691n3.f(d10) | c0691n3.f(c0656z0);
                    final p119ic.i iVar2 = iVar;
                    final M m3 = m2;
                    final O o5 = o3;
                    final Function1 function3 = function1;
                    final L l12 = lH;
                    final Long l13 = l11;
                    final C0 c11 = c10;
                    final D2 d11 = d10;
                    final C0656z0 c0656z1 = c0656z0;
                    Object objJ3 = c0691n3.J();
                    if (zH || objJ3 == t8) {
                        Function1 function4 = new Function1() { // from class: androidx.compose.material3.DatePickerKt$HorizontalMonthsList$1$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.foundation.lazy.o) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.foundation.lazy.o oVar) {
                                p119ic.i iVar3 = iVar2;
                                float f10 = F0.f9860a;
                                int i13 = ((iVar3.f31154b - iVar3.f31153a) + 1) * 12;
                                final M m10 = m3;
                                final O o8 = o5;
                                final Function1 function5 = function3;
                                final L l14 = l12;
                                final Long l15 = l13;
                                final C0 c12 = c11;
                                final D2 d12 = d11;
                                final C0656z0 c0656z2 = c0656z1;
                                androidx.compose.foundation.lazy.o.a(oVar, i13, new androidx.compose.runtime.internal.a(1137566309, new p051dc.p() { // from class: androidx.compose.material3.DatePickerKt$HorizontalMonthsList$1$2$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(4);
                                    }

                                    @Override // p051dc.p
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                        invoke((androidx.compose.foundation.lazy.b) obj, ((Number) obj2).intValue(), (InterfaceC0683j) obj3, ((Number) obj4).intValue());
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(androidx.compose.foundation.lazy.b bVar2, int i14, InterfaceC0683j interfaceC0683j3, int i15) {
                                        androidx.compose.foundation.lazy.b bVar3;
                                        int i16;
                                        if ((i15 & 6) == 0) {
                                            bVar3 = bVar2;
                                            i16 = i15 | (((C0691n) interfaceC0683j3).f(bVar3) ? 4 : 2);
                                        } else {
                                            bVar3 = bVar2;
                                            i16 = i15;
                                        }
                                        if ((i15 & 48) == 0) {
                                            i16 |= ((C0691n) interfaceC0683j3).d(i14) ? 32 : 16;
                                        }
                                        if ((i16 & 147) == 146) {
                                            C0691n c0691n4 = (C0691n) interfaceC0683j3;
                                            if (c0691n4.z()) {
                                                c0691n4.N();
                                                return;
                                            }
                                        }
                                        O oK = m10.k(o8, i14);
                                        androidx.compose.ui.p pVarA = androidx.compose.foundation.lazy.b.a(bVar3);
                                        Function1 function6 = function5;
                                        L l16 = l14;
                                        Long l17 = l15;
                                        C0 c13 = c12;
                                        D2 d13 = d12;
                                        C0656z0 c0656z3 = c0656z2;
                                        C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                        c0691n5.U(733328855);
                                        androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n5);
                                        c0691n5.U(-1323940314);
                                        int i17 = c0691n5.f10798P;
                                        InterfaceC0688l0 interfaceC0688l0M = c0691n5.m();
                                        InterfaceC0776h.f11724n1.getClass();
                                        p051dc.a aVar = C0775g.f11719b;
                                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                                        c0691n5.X();
                                        if (c0691n5.f10797O) {
                                            c0691n5.l(aVar);
                                        } else {
                                            c0691n5.g0();
                                        }
                                        C0663c.R(c0691n5, hC, C0775g.f11722f);
                                        C0663c.R(c0691n5, interfaceC0688l0M, C0775g.f11721e);
                                        Function2 function7 = C0775g.f11723g;
                                        if (c0691n5.f10797O || !kotlin.jvm.internal.h.b(c0691n5.J(), Integer.valueOf(i17))) {
                                            androidx.appcompat.widget.d1.v(i17, c0691n5, i17, function7);
                                        }
                                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n5), c0691n5, 2058660585);
                                        F0.f(oK, function6, l16.f9932d, l17, null, null, c13, d13, c0656z3, c0691n5, 221184);
                                        androidx.appcompat.widget.d1.A(c0691n5, false, true, false, false);
                                    }
                                }, true));
                            }
                        };
                        c0691n3.d0(function4);
                        objJ3 = function4;
                    }
                    c0691n3.q(false);
                    androidx.compose.foundation.lazy.a.c(pVarB, rVar3, null, false, null, null, c0540a3, false, (Function1) objJ3, c0691n3, 0, 188);
                }
            }), c0691n, 48);
            c0691n.U(1346194369);
            boolean zH = ((i11 & 14) == 4) | ((i11 & 7168) == 2048) | c0691n.h(m2) | c0691n.h(iVar);
            Object objJ2 = c0691n.J();
            if (zH || objJ2 == t3) {
                rVar2 = rVar;
                datePickerKt$HorizontalMonthsList$2$1 = new DatePickerKt$HorizontalMonthsList$2$1(rVar2, function2, m2, iVar, null);
                c0691n.d0(datePickerKt$HorizontalMonthsList$2$1);
            } else {
                datePickerKt$HorizontalMonthsList$2$1 = objJ2;
                rVar2 = rVar;
            }
            c0691n.q(false);
            C0663c.e(c0691n, rVar2, (Function2) datePickerKt$HorizontalMonthsList$2$1);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DatePickerKt$HorizontalMonthsList$3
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
                    F0.e(rVar2, l3, function1, function2, m2, iVar, c10, d10, c0656z0, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x02b1  */
    /* JADX WARN: Type inference failed for: r1v14, types: [androidx.compose.material3.DatePickerKt$Month$1$1$3, kotlin.jvm.internal.Lambda] */
    public static final void f(final O o3, final Function1 function1, final long j, final Long l3, final Long l10, final E2 e10, final C0 c10, final D2 d10, final C0656z0 c0656z0, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        boolean z10;
        androidx.compose.ui.p pVarF;
        C0691n c0691n;
        androidx.compose.ui.m mVar;
        Integer num;
        C0691n c0691n2;
        androidx.compose.runtime.T t3;
        boolean z11;
        boolean zBooleanValue;
        boolean z12;
        boolean z13;
        O o5 = o3;
        Integer num2 = 0;
        C0691n c0691n3 = (C0691n) interfaceC0683j;
        c0691n3.V(-1912870997);
        if ((i3 & 6) == 0) {
            i10 = (c0691n3.f(o5) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n3.h(function1) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n3.e(j) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i10 |= c0691n3.f(l3) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i10 |= c0691n3.f(l10) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i10 |= c0691n3.f(e10) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((1572864 & i3) == 0) {
            i10 |= (2097152 & i3) == 0 ? c0691n3.f(c10) : c0691n3.h(c10) ? 1048576 : 524288;
        }
        if ((12582912 & i3) == 0) {
            i10 |= c0691n3.f(d10) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i10 |= c0691n3.f(c0656z0) ? 67108864 : 33554432;
        }
        int i11 = i10;
        if ((i11 & 38347923) == 38347922 && c0691n3.z()) {
            c0691n3.N();
            c0691n = c0691n3;
        } else {
            c0691n3.U(-2019459922);
            androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
            androidx.compose.runtime.T t8 = C0681i.f10754a;
            if (e10 != null) {
                c0691n3.U(-2019459855);
                boolean z14 = ((i11 & 458752) == 131072) | ((i11 & 234881024) == 67108864);
                Object objJ = c0691n3.J();
                if (z14 || objJ == t8) {
                    objJ = new Function1() { // from class: androidx.compose.material3.DatePickerKt$Month$rangeSelectionDrawModifier$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((G.c) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(G.c cVar) {
                            E2 e11 = e10;
                            long j2 = c0656z0.f10593v;
                            androidx.compose.foundation.layout.W w = K0.f9921a;
                            float f10 = F0.f9860a;
                            androidx.compose.ui.node.D d11 = (androidx.compose.ui.node.D) cVar;
                            float fK0 = d11.k0(f10);
                            float fK1 = d11.k0(f10);
                            float fK2 = d11.k0(AbstractC2192g.j);
                            float f11 = 2;
                            float f12 = (fK1 - fK2) / f11;
                            G.b bVar = d11.f11578a;
                            float f13 = 7;
                            float fA = androidx.compose.foundation.text.o.a(f13, fK0, F.f.d(bVar.c()), f13);
                            long j3 = e11.f9855a;
                            int i12 = T.i.c;
                            int i13 = (int) (j3 >> 32);
                            int i14 = (int) (j3 & 4294967295L);
                            long j9 = e11.f9856b;
                            int i15 = (int) (j9 >> 32);
                            int i16 = (int) (j9 & 4294967295L);
                            float f14 = fK0 + fA;
                            float f15 = fA / f11;
                            float fD = (i13 * f14) + (e11.c ? fK0 / f11 : CropImageView.DEFAULT_ASPECT_RATIO) + f15;
                            float f16 = (i14 * fK1) + f12;
                            float f17 = i15 * f14;
                            if (e11.f9857d) {
                                fK0 /= f11;
                            }
                            float fD2 = f17 + fK0 + f15;
                            float f18 = (i16 * fK1) + f12;
                            boolean z15 = d11.getLayoutDirection() == LayoutDirection.Rtl;
                            if (z15) {
                                fD = F.f.d(bVar.c()) - fD;
                                fD2 = F.f.d(bVar.c()) - fD2;
                            }
                            G.e.m0(d11, j2, p000a.a.b(fD, f16), com.bumptech.glide.d.a(i14 == i16 ? fD2 - fD : z15 ? -fD : F.f.d(bVar.c()) - fD, fK2), CropImageView.DEFAULT_ASPECT_RATIO, 120);
                            if (i14 != i16) {
                                for (int i17 = (i16 - i14) - 1; i17 > 0; i17--) {
                                    G.e.m0(d11, j2, p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, (i17 * fK1) + f16), com.bumptech.glide.d.a(F.f.d(bVar.c()), fK2), CropImageView.DEFAULT_ASPECT_RATIO, 120);
                                }
                                float fD3 = CropImageView.DEFAULT_ASPECT_RATIO;
                                if (d11.getLayoutDirection() != LayoutDirection.Ltr) {
                                    fD3 = F.f.d(bVar.c());
                                }
                                long jB = p000a.a.b(fD3, f18);
                                if (z15) {
                                    fD2 -= F.f.d(bVar.c());
                                }
                                G.e.m0(d11, j2, jB, com.bumptech.glide.d.a(fD2, fK2), CropImageView.DEFAULT_ASPECT_RATIO, 120);
                            }
                            d11.a();
                        }
                    };
                    c0691n3.d0(objJ);
                }
                z10 = false;
                c0691n3.q(false);
                pVarF = androidx.compose.ui.draw.f.f(mVar2, (Function1) objJ);
            } else {
                z10 = false;
                pVarF = mVar2;
            }
            c0691n3.q(z10);
            Locale localeF = AbstractC0581j.F(c0691n3);
            float f10 = f9860a;
            androidx.compose.ui.p pVarF0 = androidx.compose.foundation.layout.j0.f(mVar2, 6 * f10).f0(pVarF);
            C0455f c0455f = AbstractC0460k.f8727f;
            c0691n3.U(-483455358);
            androidx.compose.ui.layout.H hA = AbstractC0468t.a(c0455f, androidx.compose.ui.b.f11025l, c0691n3);
            c0691n3.U(-1323940314);
            int i12 = c0691n3.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF0);
            c0691n3.X();
            if (c0691n3.f10797O) {
                c0691n3.l(aVar);
            } else {
                c0691n3.g0();
            }
            C0663c.R(c0691n3, hA, C0775g.f11722f);
            C0663c.R(c0691n3, interfaceC0688l0M, C0775g.f11721e);
            Function2 function2 = C0775g.f11723g;
            if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i12))) {
                androidx.appcompat.widget.d1.v(i12, c0691n3, i12, function2);
            }
            androidx.appcompat.widget.d1.y(c0691n3, aVarL, c0691n3, num2, 2058660585);
            c0691n3.U(-2019459388);
            int i13 = 0;
            int i14 = 0;
            while (i13 < 6) {
                FillElement fillElement = androidx.compose.foundation.layout.j0.f8717a;
                C0455f c0455f2 = AbstractC0460k.f8727f;
                androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                c0691n3.U(693286680);
                androidx.compose.ui.layout.H hA2 = androidx.compose.foundation.layout.d0.a(c0455f2, hVar, c0691n3);
                c0691n3.U(-1323940314);
                int i15 = c0691n3.f10798P;
                InterfaceC0688l0 interfaceC0688l0M2 = c0691n3.m();
                InterfaceC0776h.f11724n1.getClass();
                int i16 = i13;
                p051dc.a aVar2 = C0775g.f11719b;
                androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(fillElement);
                c0691n3.X();
                int i17 = i14;
                if (c0691n3.f10797O) {
                    c0691n3.l(aVar2);
                } else {
                    c0691n3.g0();
                }
                C0663c.R(c0691n3, hA2, C0775g.f11722f);
                C0663c.R(c0691n3, interfaceC0688l0M2, C0775g.f11721e);
                Function2 function3 = C0775g.f11723g;
                if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i15))) {
                    androidx.appcompat.widget.d1.v(i15, c0691n3, i15, function3);
                }
                androidx.appcompat.widget.d1.y(c0691n3, aVarL2, c0691n3, num2, 2058660585);
                c0691n3.U(-713628297);
                int i18 = i17;
                int i19 = 0;
                while (i19 < 7) {
                    int i20 = o5.f9952d;
                    if (i18 < i20 || i18 >= i20 + o5.c) {
                        i18 = i18;
                        mVar = mVar2;
                        num = num2;
                        c0691n2 = c0691n3;
                        t3 = t8;
                        c0691n2.U(-1111235936);
                        AbstractC0451b.d(c0691n2, androidx.compose.foundation.layout.j0.i(mVar, f10, f10));
                        c0691n2.q(false);
                    } else {
                        c0691n3.U(-1111235573);
                        final int i21 = i18 - o5.f9952d;
                        final long j2 = (((long) i21) * 86400000) + o5.f9953e;
                        boolean z15 = j2 == j;
                        boolean z16 = l3 != null && j2 == l3.longValue();
                        boolean z17 = l10 != null && j2 == l10.longValue();
                        c0691n3.U(-1111235085);
                        if (e10 != null) {
                            c0691n3.U(-1111235023);
                            boolean zE = ((i11 & 458752) == 131072) | c0691n3.e(j2);
                            Object objJ2 = c0691n3.J();
                            if (zE || objJ2 == t8) {
                                if (j2 < (l3 != null ? l3.longValue() : Long.MAX_VALUE)) {
                                    z13 = false;
                                } else {
                                    if (j2 <= (l10 != null ? l10.longValue() : Long.MIN_VALUE)) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                }
                                objJ2 = C0663c.J(Boolean.valueOf(z13), androidx.compose.runtime.T.f10671f);
                                c0691n3.d0(objJ2);
                            }
                            z11 = false;
                            c0691n3.q(false);
                            zBooleanValue = ((Boolean) ((InterfaceC0662b0) objJ2).getValue()).booleanValue();
                        } else {
                            z11 = false;
                            zBooleanValue = false;
                        }
                        c0691n3.q(z11);
                        boolean z18 = e10 != null;
                        c0691n3.U(502032503);
                        StringBuilder sb2 = new StringBuilder();
                        boolean z19 = z16;
                        c0691n3.U(-852185051);
                        if (!z18) {
                            z12 = false;
                        } else if (z19) {
                            c0691n3.U(-852184961);
                            sb2.append(AbstractC0581j.L(c0691n3, R.string.m3c_date_range_picker_start_headline));
                            z12 = false;
                            c0691n3.q(false);
                        } else {
                            z12 = false;
                            if (z17) {
                                c0691n3.U(-852184821);
                                sb2.append(AbstractC0581j.L(c0691n3, R.string.m3c_date_range_picker_end_headline));
                                z12 = false;
                                c0691n3.q(false);
                            } else if (zBooleanValue) {
                                c0691n3.U(-852184683);
                                sb2.append(AbstractC0581j.L(c0691n3, R.string.m3c_date_range_picker_day_in_range));
                                z12 = false;
                                c0691n3.q(false);
                            } else {
                                c0691n3.U(-852184582);
                                c0691n3.q(false);
                            }
                        }
                        c0691n3.q(z12);
                        if (z15) {
                            if (sb2.length() > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(AbstractC0581j.L(c0691n3, R.string.m3c_date_picker_today_description));
                        }
                        String string = sb2.length() == 0 ? null : sb2.toString();
                        c0691n3.q(false);
                        androidx.compose.ui.m mVar3 = mVar2;
                        boolean z20 = true;
                        String strB = ((D0) c10).b(Long.valueOf(j2), localeF, true);
                        if (strB == null) {
                            strB = "";
                        }
                        if (!z19 && !z17) {
                            z20 = false;
                        }
                        c0691n3.U(-1111233694);
                        boolean zE2 = ((i11 & 112) == 32 ? z20 : false) | c0691n3.e(j2);
                        Object objJ3 = c0691n3.J();
                        if (zE2 || objJ3 == t8) {
                            objJ3 = new p051dc.a() { // from class: androidx.compose.material3.DatePickerKt$Month$1$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m214invoke();
                                    return kotlin.m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m214invoke() {
                                    function1.invoke(Long.valueOf(j2));
                                }
                            };
                            c0691n3.d0(objJ3);
                        }
                        p051dc.a aVar3 = (p051dc.a) objJ3;
                        c0691n3.q(false);
                        c0691n3.U(-1111233319);
                        boolean zE3 = c0691n3.e(j2);
                        Object objJ4 = c0691n3.J();
                        if (zE3 || objJ4 == t8) {
                            d10.getClass();
                            objJ4 = Boolean.TRUE;
                            c0691n3.d0(objJ4);
                        }
                        boolean zBooleanValue2 = ((Boolean) objJ4).booleanValue();
                        c0691n3.q(false);
                        if (string != null) {
                            strB = androidx.compose.foundation.text.o.o(string, ", ", strB);
                        }
                        num = num2;
                        t3 = t8;
                        C0691n c0691n4 = c0691n3;
                        c(mVar3, z20, aVar3, z19, zBooleanValue2, z15, zBooleanValue, strB, c0656z0, androidx.compose.runtime.internal.b.b(c0691n3, -2095706591, new Function2() { // from class: androidx.compose.material3.DatePickerKt$Month$1$1$3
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
                                    C0691n c0691n5 = (C0691n) interfaceC0683j2;
                                    if (c0691n5.z()) {
                                        c0691n5.N();
                                        return;
                                    }
                                }
                                z3.b(AbstractC0536a.a(i21 + 1, 7), androidx.compose.ui.semantics.n.a(androidx.compose.ui.m.f11532a, new Function1() { // from class: androidx.compose.material3.DatePickerKt$Month$1$1$3.1
                                    public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.semantics.v) obj);
                                        return kotlin.m.f33901a;
                                    }
                                }), 0L, 0L, null, null, null, 0L, null, new androidx.compose.ui.text.style.h(3), 0L, 0, false, 0, 0, null, null, interfaceC0683j2, 0, 0, 130556);
                            }
                        }), c0691n4, 805306374 | (i11 & 234881024));
                        mVar = mVar3;
                        c0691n2 = c0691n4;
                        c0691n2.q(false);
                    }
                    o5 = o3;
                    t8 = t3;
                    i18++;
                    i19++;
                    num2 = num;
                    c0691n3 = c0691n2;
                    mVar2 = mVar;
                    localeF = localeF;
                }
                androidx.compose.ui.m mVar4 = mVar2;
                C0691n c0691n5 = c0691n3;
                androidx.appcompat.widget.d1.A(c0691n5, false, false, true, false);
                c0691n5.q(false);
                o5 = o3;
                mVar2 = mVar4;
                i13 = i16 + 1;
                i14 = i18;
                num2 = num2;
                localeF = localeF;
            }
            c0691n = c0691n3;
            androidx.appcompat.widget.d1.A(c0691n, false, false, true, false);
            c0691n.q(false);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DatePickerKt$Month$2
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
                    F0.f(o3, function1, j, l3, l10, e10, c10, d10, c0656z0, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    /* JADX WARN: Type inference failed for: r2v17, types: [androidx.compose.material3.DatePickerKt$MonthsNavigation$1$1, kotlin.jvm.internal.Lambda] */
    public static final void g(final androidx.compose.ui.p pVar, final boolean z10, final boolean z11, final boolean z12, final String str, final p051dc.a aVar, final p051dc.a aVar2, final p051dc.a aVar3, final C0656z0 c0656z0, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        p051dc.a aVar4;
        p051dc.a aVar5;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-773929258);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.f(pVar) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n.g(z10) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n.g(z11) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i10 |= c0691n.g(z12) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i10 |= c0691n.f(str) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i10 |= c0691n.h(aVar) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((1572864 & i3) == 0) {
            aVar4 = aVar2;
            i10 |= c0691n.h(aVar4) ? 1048576 : 524288;
        } else {
            aVar4 = aVar2;
        }
        if ((12582912 & i3) == 0) {
            aVar5 = aVar3;
            i10 |= c0691n.h(aVar5) ? 8388608 : 4194304;
        } else {
            aVar5 = aVar3;
        }
        if ((100663296 & i3) == 0) {
            i10 |= c0691n.f(c0656z0) ? 67108864 : 33554432;
        }
        if ((i10 & 38347923) == 38347922 && c0691n.z()) {
            c0691n.N();
        } else {
            androidx.compose.ui.p pVarF = androidx.compose.foundation.layout.j0.f(pVar.f0(androidx.compose.foundation.layout.j0.f8717a), f9861b);
            InterfaceC0457h interfaceC0457h = z12 ? AbstractC0460k.f8723a : AbstractC0460k.f8728g;
            androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
            c0691n.U(693286680);
            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(interfaceC0457h, hVar, c0691n);
            c0691n.U(-1323940314);
            int i11 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar6 = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar6);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hA, C0775g.f11722f);
            C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
            Function2 function2 = C0775g.f11723g;
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i11))) {
                androidx.appcompat.widget.d1.v(i11, c0691n, i11, function2);
            }
            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n), c0691n, 2058660585);
            final p051dc.a aVar7 = aVar4;
            final p051dc.a aVar8 = aVar5;
            C0663c.a(androidx.compose.foundation.text.o.f(c0656z0.f10579f, AbstractC0640v0.f10525a), androidx.compose.runtime.internal.b.b(c0691n, -962805198, new Function2() { // from class: androidx.compose.material3.DatePickerKt$MonthsNavigation$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                /* JADX WARN: Type inference failed for: r15v2, types: [androidx.compose.material3.DatePickerKt$MonthsNavigation$1$1$1, kotlin.jvm.internal.Lambda] */
                public final void invoke(InterfaceC0683j interfaceC0683j2, int i12) {
                    if ((i12 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    p051dc.a aVar9 = aVar8;
                    boolean z13 = z12;
                    final String str2 = str;
                    F0.m(aVar9, z13, null, androidx.compose.runtime.internal.b.b(interfaceC0683j2, 1377272806, new Function2() { // from class: androidx.compose.material3.DatePickerKt$MonthsNavigation$1$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j3, int i13) {
                            if ((i13 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j3;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            String str3 = str2;
                            C0691n c0691n4 = (C0691n) interfaceC0683j3;
                            c0691n4.U(1090374478);
                            boolean zF = c0691n4.f(str2);
                            final String str4 = str2;
                            Object objJ = c0691n4.J();
                            if (zF || objJ == C0681i.f10754a) {
                                objJ = new Function1() { // from class: androidx.compose.material3.DatePickerKt$MonthsNavigation$1$1$1$1$1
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
                                        androidx.compose.ui.semantics.t.k(vVar, str4);
                                    }
                                };
                                c0691n4.d0(objJ);
                            }
                            c0691n4.q(false);
                            z3.b(str3, androidx.compose.ui.semantics.n.b(androidx.compose.ui.m.f11532a, false, (Function1) objJ), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0691n4, 0, 0, 131068);
                        }
                    }), interfaceC0683j2, 3072, 4);
                    if (z12) {
                        return;
                    }
                    p051dc.a aVar10 = aVar7;
                    boolean z14 = z11;
                    p051dc.a aVar11 = aVar;
                    boolean z15 = z10;
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    c0691n3.U(693286680);
                    androidx.compose.ui.layout.H hA2 = androidx.compose.foundation.layout.d0.a(AbstractC0460k.f8723a, androidx.compose.ui.b.f11024i, c0691n3);
                    c0691n3.U(-1323940314);
                    int i13 = c0691n3.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M2 = c0691n3.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar12 = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(androidx.compose.ui.m.f11532a);
                    c0691n3.X();
                    if (c0691n3.f10797O) {
                        c0691n3.l(aVar12);
                    } else {
                        c0691n3.g0();
                    }
                    C0663c.R(c0691n3, hA2, C0775g.f11722f);
                    C0663c.R(c0691n3, interfaceC0688l0M2, C0775g.f11721e);
                    Function2 function3 = C0775g.f11723g;
                    if (c0691n3.f10797O || !kotlin.jvm.internal.h.b(c0691n3.J(), Integer.valueOf(i13))) {
                        androidx.appcompat.widget.d1.v(i13, c0691n3, i13, function3);
                    }
                    androidx.appcompat.widget.d1.w(0, aVarL2, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
                    AbstractC0581j.k(aVar10, null, z14, null, null, AbstractC0587k0.c, c0691n3, 196608, 26);
                    AbstractC0581j.k(aVar11, null, z15, null, null, AbstractC0587k0.f10311d, c0691n3, 196608, 26);
                    androidx.appcompat.widget.d1.A(c0691n3, false, true, false, false);
                }
            }), c0691n, 56);
            androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DatePickerKt$MonthsNavigation$2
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
                    F0.g(pVar, z10, z11, z12, str, aVar, aVar2, aVar3, c0656z0, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    public static final void h(final C0656z0 c0656z0, final M m2, InterfaceC0683j interfaceC0683j, final int i3) {
        boolean z10 = false;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1849465391);
        int i10 = (i3 & 6) == 0 ? (c0691n.f(c0656z0) ? 4 : 2) | i3 : i3;
        if ((i3 & 48) == 0) {
            i10 |= c0691n.h(m2) ? 32 : 16;
        }
        if ((i10 & 19) == 18 && c0691n.z()) {
            c0691n.N();
        } else {
            int iD = m2.d();
            List listI = m2.i();
            ArrayList arrayList = new ArrayList();
            int i11 = iD - 1;
            int size = listI.size();
            for (int i12 = i11; i12 < size; i12++) {
                arrayList.add(listI.get(i12));
            }
            for (int i13 = 0; i13 < i11; i13++) {
                arrayList.add(listI.get(i13));
            }
            androidx.compose.ui.text.B bA = Q3.a((O3) c0691n.k(Q3.f9996a), AbstractC2192g.f38834B);
            androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
            float f10 = f9860a;
            androidx.compose.ui.p pVarF0 = androidx.compose.foundation.layout.j0.b(mVar, CropImageView.DEFAULT_ASPECT_RATIO, f10, 1).f0(androidx.compose.foundation.layout.j0.f8717a);
            C0455f c0455f = AbstractC0460k.f8727f;
            androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
            c0691n.U(693286680);
            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0455f, hVar, c0691n);
            int i14 = -1323940314;
            c0691n.U(-1323940314);
            int i15 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarF0);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hA, C0775g.f11722f);
            C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
            Function2 function2 = C0775g.f11723g;
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i15))) {
                androidx.appcompat.widget.d1.v(i15, c0691n, i15, function2);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL, c0691n, 0, 2058660585);
            c0691n.U(-971954356);
            int size2 = arrayList.size();
            int i16 = 0;
            while (i16 < size2) {
                final Pair pair = (Pair) arrayList.get(i16);
                c0691n.U(784223355);
                boolean zF = c0691n.f(pair);
                Object objJ = c0691n.J();
                if (zF || objJ == C0681i.f10754a) {
                    objJ = new Function1() { // from class: androidx.compose.material3.DatePickerKt$WeekDays$1$1$1$1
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
                            androidx.compose.ui.semantics.t.k(vVar, pair.getFirst());
                        }
                    };
                    c0691n.d0(objJ);
                }
                c0691n.q(z10);
                androidx.compose.ui.p pVarM = androidx.compose.foundation.layout.j0.m(androidx.compose.ui.semantics.n.a(mVar, (Function1) objJ), f10, f10);
                androidx.compose.ui.i iVar = androidx.compose.ui.b.f11019d;
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, z10, c0691n);
                c0691n.U(i14);
                int i17 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M2 = c0691n.m();
                InterfaceC0776h.f11724n1.getClass();
                p051dc.a aVar2 = C0775g.f11719b;
                androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarM);
                c0691n.X();
                int i18 = size2;
                if (c0691n.f10797O) {
                    c0691n.l(aVar2);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hC, C0775g.f11722f);
                C0663c.R(c0691n, interfaceC0688l0M2, C0775g.f11721e);
                Function2 function3 = C0775g.f11723g;
                if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i17))) {
                    androidx.appcompat.widget.d1.v(i17, c0691n, i17, function3);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL2, c0691n, 0, 2058660585);
                C0691n c0691n2 = c0691n;
                z3.b((String) pair.getSecond(), androidx.compose.foundation.layout.j0.r(mVar, null, 3), c0656z0.f10577d, 0L, null, null, null, 0L, null, new androidx.compose.ui.text.style.h(3), 0L, 0, false, 0, 0, null, bA, c0691n2, 48, 0, 65016);
                c0691n = c0691n2;
                c0691n.q(false);
                c0691n.q(true);
                c0691n.q(false);
                c0691n.q(false);
                i16++;
                z10 = false;
                arrayList = arrayList;
                i14 = -1323940314;
                f10 = f10;
                size2 = i18;
                mVar = mVar;
            }
            boolean z11 = z10;
            androidx.appcompat.widget.d1.A(c0691n, z11, z11, true, z11);
            c0691n.q(z11);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DatePickerKt$WeekDays$2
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
                    F0.h(c0656z0, m2, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0211  */
    /* JADX WARN: Code duplicated, block: B:106:0x0233  */
    /* JADX WARN: Code duplicated, block: B:109:0x027b  */
    /* JADX WARN: Code duplicated, block: B:111:0x0281  */
    /* JADX WARN: Code duplicated, block: B:114:0x0291  */
    /* JADX WARN: Code duplicated, block: B:118:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:122:0x02da  */
    /* JADX WARN: Code duplicated, block: B:123:0x02de  */
    /* JADX WARN: Code duplicated, block: B:126:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:130:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ea  */
    /* JADX WARN: Type inference failed for: r0v29, types: [androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2, kotlin.jvm.internal.Lambda] */
    public static final void i(final Long l3, final long j, final Function1 function1, final Function1 function2, final M m2, final p119ic.i iVar, final C0 c10, final D2 d10, final C0656z0 c0656z0, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        Function2 function3;
        String strK;
        boolean zH;
        Object objJ;
        boolean zH2;
        Object objJ2;
        boolean zF;
        Object objJ3;
        int i11;
        int i12;
        int i13;
        int i14;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-434467002);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.f(l3) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n.e(j) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n.h(function1) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i10 |= c0691n.h(function2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i10 |= c0691n.h(m2) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i10 |= c0691n.h(iVar) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((1572864 & i3) == 0) {
            i10 |= (2097152 & i3) == 0 ? c0691n.f(c10) : c0691n.h(c10) ? 1048576 : 524288;
        }
        if ((12582912 & i3) == 0) {
            i10 |= c0691n.f(d10) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i10 |= c0691n.f(c0656z0) ? 67108864 : 33554432;
        }
        if ((i10 & 38347923) == 38347922 && c0691n.z()) {
            c0691n.N();
        } else {
            final O oF = m2.f(j);
            final androidx.compose.foundation.lazy.r rVarA = androidx.compose.foundation.lazy.t.a((((oF.f9950a - iVar.f31153a) * 12) + oF.f9951b) - 1, c0691n, 2);
            Object objJ4 = androidx.appcompat.widget.d1.j(c0691n, 773894976, -492369756);
            Object obj = C0681i.f10754a;
            if (objJ4 == obj) {
                objJ4 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n), c0691n);
            }
            c0691n.q(false);
            final kotlinx.coroutines.internal.e eVar = ((C0713x) objJ4).f10992a;
            c0691n.q(false);
            final InterfaceC0662b0 interfaceC0662b0 = (InterfaceC0662b0) androidx.compose.runtime.saveable.a.d(new Object[0], null, new p051dc.a() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$yearPickerVisible$2
                @Override // p051dc.a
                public final InterfaceC0662b0 invoke() {
                    return C0663c.J(Boolean.FALSE, androidx.compose.runtime.T.f10671f);
                }
            }, c0691n, 3072, 6);
            Locale localeF = AbstractC0581j.F(c0691n);
            c0691n.U(-483455358);
            C0466q c0466q = AbstractC0460k.c;
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f11025l;
            androidx.compose.ui.layout.H hA = AbstractC0468t.a(c0466q, gVar, c0691n);
            c0691n.U(-1323940314);
            int i15 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            int i16 = i10;
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            Function2 function4 = C0775g.f11722f;
            C0663c.R(c0691n, hA, function4);
            Function2 function5 = C0775g.f11721e;
            C0663c.R(c0691n, interfaceC0688l0M, function5);
            Function2 function6 = C0775g.f11723g;
            if (c0691n.f10797O) {
                function3 = function4;
            } else {
                function3 = function4;
                if (!kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i15))) {
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL, c0691n, 0, 2058660585);
                float f10 = c;
                androidx.compose.ui.p pVarP = AbstractC0451b.p(mVar, f10, CropImageView.DEFAULT_ASPECT_RATIO, 2);
                boolean zA = rVarA.a();
                boolean zC = rVarA.c();
                boolean zBooleanValue = ((Boolean) interfaceC0662b0.getValue()).booleanValue();
                D0 d11 = (D0) c10;
                d11.getClass();
                strK = AbstractC0581j.K(j, "yMMMM", localeF, d11.f9839a);
                if (strK == null) {
                    strK = "-";
                }
                c0691n.U(-269656881);
                zH = c0691n.h(eVar) | c0691n.f(rVarA);
                objJ = c0691n.J();
                if (zH || objJ == obj) {
                    objJ = new p051dc.a() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$1$1

                        /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$DatePickerContent$1$1$1$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                        @Wb.c(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$1$1$1", f = "DatePicker.kt", l = {1498}, m = "invokeSuspend")
                        public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                            final /* synthetic */ androidx.compose.foundation.lazy.r $monthsListState;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(androidx.compose.foundation.lazy.r rVar, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$monthsListState = rVar;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass1(this.$monthsListState, continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                int i3 = this.label;
                                kotlin.m mVar = kotlin.m.f33901a;
                                try {
                                    if (i3 == 0) {
                                        kotlin.f.b(obj);
                                        androidx.compose.foundation.lazy.r rVar = this.$monthsListState;
                                        int iG = rVar.g() + 1;
                                        this.label = 1;
                                        Object objA = AbstractC0483f.a(rVar.f9007d, iG, rVar.f9011h, this);
                                        if (objA != coroutineSingletons) {
                                            objA = mVar;
                                        }
                                        if (objA == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i3 != 1) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        kotlin.f.b(obj);
                                    }
                                } catch (IllegalArgumentException unused) {
                                }
                                return mVar;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m209invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m209invoke() {
                            kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(rVarA, null), 3);
                        }
                    };
                    c0691n.d0(objJ);
                }
                p051dc.a aVar2 = (p051dc.a) objJ;
                c0691n.q(false);
                c0691n.U(-269656336);
                zH2 = c0691n.h(eVar) | c0691n.f(rVarA);
                objJ2 = c0691n.J();
                if (zH2 || objJ2 == obj) {
                    objJ2 = new p051dc.a() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$2$1

                        /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$DatePickerContent$1$2$1$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                        @Wb.c(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$2$1$1", f = "DatePicker.kt", l = {1510}, m = "invokeSuspend")
                        public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                            final /* synthetic */ androidx.compose.foundation.lazy.r $monthsListState;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(androidx.compose.foundation.lazy.r rVar, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$monthsListState = rVar;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass1(this.$monthsListState, continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                int i3 = this.label;
                                kotlin.m mVar = kotlin.m.f33901a;
                                try {
                                    if (i3 == 0) {
                                        kotlin.f.b(obj);
                                        androidx.compose.foundation.lazy.r rVar = this.$monthsListState;
                                        int iG = rVar.g() - 1;
                                        this.label = 1;
                                        Object objA = AbstractC0483f.a(rVar.f9007d, iG, rVar.f9011h, this);
                                        if (objA != coroutineSingletons) {
                                            objA = mVar;
                                        }
                                        if (objA == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i3 != 1) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        kotlin.f.b(obj);
                                    }
                                } catch (IllegalArgumentException unused) {
                                }
                                return mVar;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m210invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m210invoke() {
                            kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(rVarA, null), 3);
                        }
                    };
                    c0691n.d0(objJ2);
                }
                p051dc.a aVar3 = (p051dc.a) objJ2;
                c0691n.q(false);
                c0691n.U(-269655774);
                zF = c0691n.f(interfaceC0662b0);
                objJ3 = c0691n.J();
                if (zF || objJ3 == obj) {
                    objJ3 = new p051dc.a() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$3$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m211invoke();
                            return kotlin.m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m211invoke() {
                            InterfaceC0662b0 interfaceC0662b1 = interfaceC0662b0;
                            float f11 = F0.f9860a;
                            interfaceC0662b1.setValue(Boolean.valueOf(!((Boolean) interfaceC0662b1.getValue()).booleanValue()));
                        }
                    };
                    c0691n.d0(objJ3);
                }
                c0691n.q(false);
                i11 = i16 & 234881024;
                g(pVarP, zA, zC, zBooleanValue, strK, aVar2, aVar3, (p051dc.a) objJ3, c0656z0, c0691n, i11 | 6);
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n);
                c0691n.U(-1323940314);
                i12 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M2 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(mVar);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                Function2 function7 = function3;
                C0663c.R(c0691n, hC, function7);
                C0663c.R(c0691n, interfaceC0688l0M2, function5);
                if (c0691n.f10797O) {
                    i13 = i11;
                } else {
                    i13 = i11;
                    if (!kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i12))) {
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL2, c0691n, 0, 2058660585);
                    androidx.compose.ui.p pVarP2 = AbstractC0451b.p(mVar, f10, CropImageView.DEFAULT_ASPECT_RATIO, 2);
                    c0691n.U(-483455358);
                    androidx.compose.ui.layout.H hA2 = AbstractC0468t.a(c0466q, gVar, c0691n);
                    c0691n.U(-1323940314);
                    i14 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M3 = c0691n.m();
                    androidx.compose.runtime.internal.a aVarL3 = AbstractC0760q.l(pVarP2);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    C0663c.R(c0691n, hA2, function7);
                    C0663c.R(c0691n, interfaceC0688l0M3, function5);
                    if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i14))) {
                        androidx.appcompat.widget.d1.v(i14, c0691n, i14, function6);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL3, c0691n, 0, 2058660585);
                    h(c0656z0, m2, c0691n, ((i16 >> 24) & 14) | ((i16 >> 9) & 112));
                    e(rVarA, l3, function1, function2, m2, iVar, d11, d10, c0656z0, c0691n, ((i16 << 3) & 112) | (i16 & 896) | (i16 & 7168) | (57344 & i16) | (458752 & i16) | (3670016 & i16) | (29360128 & i16) | i13);
                    c0691n = c0691n;
                    androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
                    AbstractC0398d.g(((Boolean) interfaceC0662b0.getValue()).booleanValue(), androidx.compose.ui.draw.f.c(mVar), androidx.compose.animation.x.e(null, 15).a(androidx.compose.animation.x.f(null, 1)), androidx.compose.animation.x.l(null, 15).a(androidx.compose.animation.x.g(null, 3)), null, androidx.compose.runtime.internal.b.b(c0691n, 1193716082, new p051dc.o() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                            invoke((InterfaceC0408n) obj2, (InterfaceC0683j) obj3, ((Number) obj4).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0408n interfaceC0408n, InterfaceC0683j interfaceC0683j2, int i17) {
                            final String strL = AbstractC0581j.L(interfaceC0683j2, R.string.m3c_date_picker_year_picker_pane_title);
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            c0691n2.U(1247395025);
                            boolean zF2 = c0691n2.f(strL);
                            Object objJ5 = c0691n2.J();
                            androidx.compose.runtime.T t3 = C0681i.f10754a;
                            if (zF2 || objJ5 == t3) {
                                objJ5 = new Function1() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        invoke((androidx.compose.ui.semantics.v) obj2);
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                        androidx.compose.ui.semantics.t.m(vVar, strL);
                                    }
                                };
                                c0691n2.d0(objJ5);
                            }
                            c0691n2.q(false);
                            androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                            androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(mVar2, false, (Function1) objJ5);
                            long j2 = j;
                            final InterfaceC0662b0 interfaceC0662b1 = interfaceC0662b0;
                            final kotlinx.coroutines.B b10 = eVar;
                            final androidx.compose.foundation.lazy.r rVar = rVarA;
                            final p119ic.i iVar2 = iVar;
                            final O o3 = oF;
                            D2 d12 = d10;
                            M m3 = m2;
                            C0656z0 c0656z1 = c0656z0;
                            c0691n2.U(-483455358);
                            androidx.compose.ui.layout.H hA3 = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n2);
                            c0691n2.U(-1323940314);
                            int i18 = c0691n2.f10798P;
                            InterfaceC0688l0 interfaceC0688l0M4 = c0691n2.m();
                            InterfaceC0776h.f11724n1.getClass();
                            p051dc.a aVar4 = C0775g.f11719b;
                            androidx.compose.runtime.internal.a aVarL4 = AbstractC0760q.l(pVarB);
                            c0691n2.X();
                            if (c0691n2.f10797O) {
                                c0691n2.l(aVar4);
                            } else {
                                c0691n2.g0();
                            }
                            C0663c.R(c0691n2, hA3, C0775g.f11722f);
                            C0663c.R(c0691n2, interfaceC0688l0M4, C0775g.f11721e);
                            Function2 function8 = C0775g.f11723g;
                            if (c0691n2.f10797O || !kotlin.jvm.internal.h.b(c0691n2.J(), Integer.valueOf(i18))) {
                                androidx.appcompat.widget.d1.v(i18, c0691n2, i18, function8);
                            }
                            androidx.appcompat.widget.d1.w(0, aVarL4, new androidx.compose.runtime.x0(c0691n2), c0691n2, 2058660585);
                            androidx.compose.ui.p pVarP3 = AbstractC0451b.p(androidx.compose.foundation.layout.j0.f(mVar2, (F0.f9860a * 7) - Q0.f9994a), F0.c, CropImageView.DEFAULT_ASPECT_RATIO, 2);
                            c0691n2.U(-1036317591);
                            boolean zF3 = c0691n2.f(interfaceC0662b1) | c0691n2.h(b10) | c0691n2.f(rVar) | c0691n2.h(iVar2) | c0691n2.f(o3);
                            Object objJ6 = c0691n2.J();
                            if (zF3 || objJ6 == t3) {
                                Function1 function9 = new Function1() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$2$1$1

                                    /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$2$1$1$1, reason: invalid class name */
                                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                    @Wb.c(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$2$1$1$1", f = "DatePicker.kt", l = {1568}, m = "invokeSuspend")
                                    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                                        final /* synthetic */ O $displayedMonth;
                                        final /* synthetic */ androidx.compose.foundation.lazy.r $monthsListState;
                                        final /* synthetic */ int $year;
                                        final /* synthetic */ p119ic.i $yearRange;
                                        int label;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        public AnonymousClass1(androidx.compose.foundation.lazy.r rVar, int i3, p119ic.i iVar, O o3, Continuation<? super AnonymousClass1> continuation) {
                                            super(2, continuation);
                                            this.$monthsListState = rVar;
                                            this.$year = i3;
                                            this.$yearRange = iVar;
                                            this.$displayedMonth = o3;
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                            return new AnonymousClass1(this.$monthsListState, this.$year, this.$yearRange, this.$displayedMonth, continuation);
                                        }

                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object obj) {
                                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                            int i3 = this.label;
                                            if (i3 == 0) {
                                                kotlin.f.b(obj);
                                                androidx.compose.foundation.lazy.r rVar = this.$monthsListState;
                                                int i10 = (((this.$year - this.$yearRange.f31153a) * 12) + this.$displayedMonth.f9951b) - 1;
                                                this.label = 1;
                                                if (androidx.compose.foundation.lazy.r.j(rVar, i10, this) == coroutineSingletons) {
                                                    return coroutineSingletons;
                                                }
                                            } else {
                                                if (i3 != 1) {
                                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                }
                                                kotlin.f.b(obj);
                                            }
                                            return kotlin.m.f33901a;
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        invoke(((Number) obj2).intValue());
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(int i19) {
                                        InterfaceC0662b0 interfaceC0662b2 = interfaceC0662b1;
                                        float f11 = F0.f9860a;
                                        interfaceC0662b2.setValue(Boolean.valueOf(!((Boolean) interfaceC0662b2.getValue()).booleanValue()));
                                        kotlinx.coroutines.D.A(b10, null, null, new AnonymousClass1(rVar, i19, iVar2, o3, null), 3);
                                    }
                                };
                                c0691n2.d0(function9);
                                objJ6 = function9;
                            }
                            c0691n2.q(false);
                            F0.l(pVarP3, j2, (Function1) objJ6, d12, m3, iVar2, c0656z1, c0691n2, 6);
                            AbstractC0581j.j(null, CropImageView.DEFAULT_ASPECT_RATIO, c0656z1.x, c0691n2, 0, 3);
                            androidx.appcompat.widget.d1.A(c0691n2, false, true, false, false);
                        }
                    }), c0691n, 200112, 16);
                    androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
                    androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
                }
                androidx.appcompat.widget.d1.v(i12, c0691n, i12, function6);
                androidx.appcompat.widget.d1.y(c0691n, aVarL2, c0691n, 0, 2058660585);
                androidx.compose.ui.p pVarP3 = AbstractC0451b.p(mVar, f10, CropImageView.DEFAULT_ASPECT_RATIO, 2);
                c0691n.U(-483455358);
                androidx.compose.ui.layout.H hA3 = AbstractC0468t.a(c0466q, gVar, c0691n);
                c0691n.U(-1323940314);
                i14 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M4 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL4 = AbstractC0760q.l(pVarP3);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hA3, function7);
                C0663c.R(c0691n, interfaceC0688l0M4, function5);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i14, c0691n, i14, function6);
                } else {
                    androidx.appcompat.widget.d1.v(i14, c0691n, i14, function6);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL4, c0691n, 0, 2058660585);
                h(c0656z0, m2, c0691n, ((i16 >> 24) & 14) | ((i16 >> 9) & 112));
                e(rVarA, l3, function1, function2, m2, iVar, d11, d10, c0656z0, c0691n, ((i16 << 3) & 112) | (i16 & 896) | (i16 & 7168) | (57344 & i16) | (458752 & i16) | (3670016 & i16) | (29360128 & i16) | i13);
                c0691n = c0691n;
                androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
                AbstractC0398d.g(((Boolean) interfaceC0662b0.getValue()).booleanValue(), androidx.compose.ui.draw.f.c(mVar), androidx.compose.animation.x.e(null, 15).a(androidx.compose.animation.x.f(null, 1)), androidx.compose.animation.x.l(null, 15).a(androidx.compose.animation.x.g(null, 3)), null, androidx.compose.runtime.internal.b.b(c0691n, 1193716082, new p051dc.o() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                        invoke((InterfaceC0408n) obj2, (InterfaceC0683j) obj3, ((Number) obj4).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0408n interfaceC0408n, InterfaceC0683j interfaceC0683j2, int i17) {
                        final String strL = AbstractC0581j.L(interfaceC0683j2, R.string.m3c_date_picker_year_picker_pane_title);
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        c0691n2.U(1247395025);
                        boolean zF2 = c0691n2.f(strL);
                        Object objJ5 = c0691n2.J();
                        androidx.compose.runtime.T t3 = C0681i.f10754a;
                        if (zF2 || objJ5 == t3) {
                            objJ5 = new Function1() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((androidx.compose.ui.semantics.v) obj2);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                    androidx.compose.ui.semantics.t.m(vVar, strL);
                                }
                            };
                            c0691n2.d0(objJ5);
                        }
                        c0691n2.q(false);
                        androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                        androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(mVar2, false, (Function1) objJ5);
                        long j2 = j;
                        final InterfaceC0662b0 interfaceC0662b1 = interfaceC0662b0;
                        final kotlinx.coroutines.B b10 = eVar;
                        final androidx.compose.foundation.lazy.r rVar = rVarA;
                        final p119ic.i iVar2 = iVar;
                        final O o3 = oF;
                        D2 d12 = d10;
                        M m3 = m2;
                        C0656z0 c0656z1 = c0656z0;
                        c0691n2.U(-483455358);
                        androidx.compose.ui.layout.H hA4 = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n2);
                        c0691n2.U(-1323940314);
                        int i18 = c0691n2.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M5 = c0691n2.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar4 = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL5 = AbstractC0760q.l(pVarB);
                        c0691n2.X();
                        if (c0691n2.f10797O) {
                            c0691n2.l(aVar4);
                        } else {
                            c0691n2.g0();
                        }
                        C0663c.R(c0691n2, hA4, C0775g.f11722f);
                        C0663c.R(c0691n2, interfaceC0688l0M5, C0775g.f11721e);
                        Function2 function8 = C0775g.f11723g;
                        if (c0691n2.f10797O || !kotlin.jvm.internal.h.b(c0691n2.J(), Integer.valueOf(i18))) {
                            androidx.appcompat.widget.d1.v(i18, c0691n2, i18, function8);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL5, new androidx.compose.runtime.x0(c0691n2), c0691n2, 2058660585);
                        androidx.compose.ui.p pVarP4 = AbstractC0451b.p(androidx.compose.foundation.layout.j0.f(mVar2, (F0.f9860a * 7) - Q0.f9994a), F0.c, CropImageView.DEFAULT_ASPECT_RATIO, 2);
                        c0691n2.U(-1036317591);
                        boolean zF3 = c0691n2.f(interfaceC0662b1) | c0691n2.h(b10) | c0691n2.f(rVar) | c0691n2.h(iVar2) | c0691n2.f(o3);
                        Object objJ6 = c0691n2.J();
                        if (zF3 || objJ6 == t3) {
                            Function1 function9 = new Function1() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$2$1$1

                                /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$2$1$1$1, reason: invalid class name */
                                /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                @Wb.c(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$2$1$1$1", f = "DatePicker.kt", l = {1568}, m = "invokeSuspend")
                                public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                                    final /* synthetic */ O $displayedMonth;
                                    final /* synthetic */ androidx.compose.foundation.lazy.r $monthsListState;
                                    final /* synthetic */ int $year;
                                    final /* synthetic */ p119ic.i $yearRange;
                                    int label;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public AnonymousClass1(androidx.compose.foundation.lazy.r rVar, int i3, p119ic.i iVar, O o3, Continuation<? super AnonymousClass1> continuation) {
                                        super(2, continuation);
                                        this.$monthsListState = rVar;
                                        this.$year = i3;
                                        this.$yearRange = iVar;
                                        this.$displayedMonth = o3;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                        return new AnonymousClass1(this.$monthsListState, this.$year, this.$yearRange, this.$displayedMonth, continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                        int i3 = this.label;
                                        if (i3 == 0) {
                                            kotlin.f.b(obj);
                                            androidx.compose.foundation.lazy.r rVar = this.$monthsListState;
                                            int i10 = (((this.$year - this.$yearRange.f31153a) * 12) + this.$displayedMonth.f9951b) - 1;
                                            this.label = 1;
                                            if (androidx.compose.foundation.lazy.r.j(rVar, i10, this) == coroutineSingletons) {
                                                return coroutineSingletons;
                                            }
                                        } else {
                                            if (i3 != 1) {
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            kotlin.f.b(obj);
                                        }
                                        return kotlin.m.f33901a;
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                        return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke(((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(int i19) {
                                    InterfaceC0662b0 interfaceC0662b2 = interfaceC0662b1;
                                    float f11 = F0.f9860a;
                                    interfaceC0662b2.setValue(Boolean.valueOf(!((Boolean) interfaceC0662b2.getValue()).booleanValue()));
                                    kotlinx.coroutines.D.A(b10, null, null, new AnonymousClass1(rVar, i19, iVar2, o3, null), 3);
                                }
                            };
                            c0691n2.d0(function9);
                            objJ6 = function9;
                        }
                        c0691n2.q(false);
                        F0.l(pVarP4, j2, (Function1) objJ6, d12, m3, iVar2, c0656z1, c0691n2, 6);
                        AbstractC0581j.j(null, CropImageView.DEFAULT_ASPECT_RATIO, c0656z1.x, c0691n2, 0, 3);
                        androidx.appcompat.widget.d1.A(c0691n2, false, true, false, false);
                    }
                }), c0691n, 200112, 16);
                androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
                androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
            }
            androidx.appcompat.widget.d1.v(i15, c0691n, i15, function6);
            androidx.appcompat.widget.d1.y(c0691n, aVarL, c0691n, 0, 2058660585);
            float f11 = c;
            androidx.compose.ui.p pVarP4 = AbstractC0451b.p(mVar, f11, CropImageView.DEFAULT_ASPECT_RATIO, 2);
            boolean zA2 = rVarA.a();
            boolean zC2 = rVarA.c();
            boolean zBooleanValue2 = ((Boolean) interfaceC0662b0.getValue()).booleanValue();
            D0 d12 = (D0) c10;
            d12.getClass();
            strK = AbstractC0581j.K(j, "yMMMM", localeF, d12.f9839a);
            if (strK == null) {
                strK = "-";
            }
            c0691n.U(-269656881);
            zH = c0691n.h(eVar) | c0691n.f(rVarA);
            objJ = c0691n.J();
            if (zH) {
                objJ = new p051dc.a() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$1$1

                    /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$DatePickerContent$1$1$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                    @Wb.c(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$1$1$1", f = "DatePicker.kt", l = {1498}, m = "invokeSuspend")
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                        final /* synthetic */ androidx.compose.foundation.lazy.r $monthsListState;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(androidx.compose.foundation.lazy.r rVar, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$monthsListState = rVar;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$monthsListState, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i3 = this.label;
                            kotlin.m mVar = kotlin.m.f33901a;
                            try {
                                if (i3 == 0) {
                                    kotlin.f.b(obj);
                                    androidx.compose.foundation.lazy.r rVar = this.$monthsListState;
                                    int iG = rVar.g() + 1;
                                    this.label = 1;
                                    Object objA = AbstractC0483f.a(rVar.f9007d, iG, rVar.f9011h, this);
                                    if (objA != coroutineSingletons) {
                                        objA = mVar;
                                    }
                                    if (objA == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i3 != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    kotlin.f.b(obj);
                                }
                            } catch (IllegalArgumentException unused) {
                            }
                            return mVar;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m209invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m209invoke() {
                        kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(rVarA, null), 3);
                    }
                };
                c0691n.d0(objJ);
            } else {
                objJ = new p051dc.a() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$1$1

                    /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$DatePickerContent$1$1$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                    @Wb.c(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$1$1$1", f = "DatePicker.kt", l = {1498}, m = "invokeSuspend")
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                        final /* synthetic */ androidx.compose.foundation.lazy.r $monthsListState;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(androidx.compose.foundation.lazy.r rVar, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$monthsListState = rVar;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$monthsListState, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i3 = this.label;
                            kotlin.m mVar = kotlin.m.f33901a;
                            try {
                                if (i3 == 0) {
                                    kotlin.f.b(obj);
                                    androidx.compose.foundation.lazy.r rVar = this.$monthsListState;
                                    int iG = rVar.g() + 1;
                                    this.label = 1;
                                    Object objA = AbstractC0483f.a(rVar.f9007d, iG, rVar.f9011h, this);
                                    if (objA != coroutineSingletons) {
                                        objA = mVar;
                                    }
                                    if (objA == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i3 != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    kotlin.f.b(obj);
                                }
                            } catch (IllegalArgumentException unused) {
                            }
                            return mVar;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m209invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m209invoke() {
                        kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(rVarA, null), 3);
                    }
                };
                c0691n.d0(objJ);
            }
            p051dc.a aVar4 = (p051dc.a) objJ;
            c0691n.q(false);
            c0691n.U(-269656336);
            zH2 = c0691n.h(eVar) | c0691n.f(rVarA);
            objJ2 = c0691n.J();
            if (zH2) {
                objJ2 = new p051dc.a() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$2$1

                    /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$DatePickerContent$1$2$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                    @Wb.c(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$2$1$1", f = "DatePicker.kt", l = {1510}, m = "invokeSuspend")
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                        final /* synthetic */ androidx.compose.foundation.lazy.r $monthsListState;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(androidx.compose.foundation.lazy.r rVar, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$monthsListState = rVar;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$monthsListState, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i3 = this.label;
                            kotlin.m mVar = kotlin.m.f33901a;
                            try {
                                if (i3 == 0) {
                                    kotlin.f.b(obj);
                                    androidx.compose.foundation.lazy.r rVar = this.$monthsListState;
                                    int iG = rVar.g() - 1;
                                    this.label = 1;
                                    Object objA = AbstractC0483f.a(rVar.f9007d, iG, rVar.f9011h, this);
                                    if (objA != coroutineSingletons) {
                                        objA = mVar;
                                    }
                                    if (objA == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i3 != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    kotlin.f.b(obj);
                                }
                            } catch (IllegalArgumentException unused) {
                            }
                            return mVar;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m210invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m210invoke() {
                        kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(rVarA, null), 3);
                    }
                };
                c0691n.d0(objJ2);
            } else {
                objJ2 = new p051dc.a() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$2$1

                    /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$DatePickerContent$1$2$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                    @Wb.c(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$2$1$1", f = "DatePicker.kt", l = {1510}, m = "invokeSuspend")
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                        final /* synthetic */ androidx.compose.foundation.lazy.r $monthsListState;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(androidx.compose.foundation.lazy.r rVar, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$monthsListState = rVar;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.$monthsListState, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i3 = this.label;
                            kotlin.m mVar = kotlin.m.f33901a;
                            try {
                                if (i3 == 0) {
                                    kotlin.f.b(obj);
                                    androidx.compose.foundation.lazy.r rVar = this.$monthsListState;
                                    int iG = rVar.g() - 1;
                                    this.label = 1;
                                    Object objA = AbstractC0483f.a(rVar.f9007d, iG, rVar.f9011h, this);
                                    if (objA != coroutineSingletons) {
                                        objA = mVar;
                                    }
                                    if (objA == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } else {
                                    if (i3 != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    kotlin.f.b(obj);
                                }
                            } catch (IllegalArgumentException unused) {
                            }
                            return mVar;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m210invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m210invoke() {
                        kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(rVarA, null), 3);
                    }
                };
                c0691n.d0(objJ2);
            }
            p051dc.a aVar5 = (p051dc.a) objJ2;
            c0691n.q(false);
            c0691n.U(-269655774);
            zF = c0691n.f(interfaceC0662b0);
            objJ3 = c0691n.J();
            if (zF) {
                objJ3 = new p051dc.a() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$3$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m211invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m211invoke() {
                        InterfaceC0662b0 interfaceC0662b1 = interfaceC0662b0;
                        float f12 = F0.f9860a;
                        interfaceC0662b1.setValue(Boolean.valueOf(!((Boolean) interfaceC0662b1.getValue()).booleanValue()));
                    }
                };
                c0691n.d0(objJ3);
            } else {
                objJ3 = new p051dc.a() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$3$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m211invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m211invoke() {
                        InterfaceC0662b0 interfaceC0662b1 = interfaceC0662b0;
                        float f12 = F0.f9860a;
                        interfaceC0662b1.setValue(Boolean.valueOf(!((Boolean) interfaceC0662b1.getValue()).booleanValue()));
                    }
                };
                c0691n.d0(objJ3);
            }
            c0691n.q(false);
            i11 = i16 & 234881024;
            g(pVarP4, zA2, zC2, zBooleanValue2, strK, aVar4, aVar5, (p051dc.a) objJ3, c0656z0, c0691n, i11 | 6);
            c0691n.U(733328855);
            androidx.compose.ui.layout.H hC2 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n);
            c0691n.U(-1323940314);
            i12 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M5 = c0691n.m();
            androidx.compose.runtime.internal.a aVarL5 = AbstractC0760q.l(mVar);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            Function2 function8 = function3;
            C0663c.R(c0691n, hC2, function8);
            C0663c.R(c0691n, interfaceC0688l0M5, function5);
            if (c0691n.f10797O) {
                i13 = i11;
                if (!kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i12))) {
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL5, c0691n, 0, 2058660585);
                androidx.compose.ui.p pVarP5 = AbstractC0451b.p(mVar, f11, CropImageView.DEFAULT_ASPECT_RATIO, 2);
                c0691n.U(-483455358);
                androidx.compose.ui.layout.H hA4 = AbstractC0468t.a(c0466q, gVar, c0691n);
                c0691n.U(-1323940314);
                i14 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M6 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL6 = AbstractC0760q.l(pVarP5);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hA4, function8);
                C0663c.R(c0691n, interfaceC0688l0M6, function5);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i14, c0691n, i14, function6);
                } else {
                    androidx.appcompat.widget.d1.v(i14, c0691n, i14, function6);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL6, c0691n, 0, 2058660585);
                h(c0656z0, m2, c0691n, ((i16 >> 24) & 14) | ((i16 >> 9) & 112));
                e(rVarA, l3, function1, function2, m2, iVar, d12, d10, c0656z0, c0691n, ((i16 << 3) & 112) | (i16 & 896) | (i16 & 7168) | (57344 & i16) | (458752 & i16) | (3670016 & i16) | (29360128 & i16) | i13);
                c0691n = c0691n;
                androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
                AbstractC0398d.g(((Boolean) interfaceC0662b0.getValue()).booleanValue(), androidx.compose.ui.draw.f.c(mVar), androidx.compose.animation.x.e(null, 15).a(androidx.compose.animation.x.f(null, 1)), androidx.compose.animation.x.l(null, 15).a(androidx.compose.animation.x.g(null, 3)), null, androidx.compose.runtime.internal.b.b(c0691n, 1193716082, new p051dc.o() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                        invoke((InterfaceC0408n) obj2, (InterfaceC0683j) obj3, ((Number) obj4).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0408n interfaceC0408n, InterfaceC0683j interfaceC0683j2, int i17) {
                        final String strL = AbstractC0581j.L(interfaceC0683j2, R.string.m3c_date_picker_year_picker_pane_title);
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        c0691n2.U(1247395025);
                        boolean zF2 = c0691n2.f(strL);
                        Object objJ5 = c0691n2.J();
                        androidx.compose.runtime.T t3 = C0681i.f10754a;
                        if (zF2 || objJ5 == t3) {
                            objJ5 = new Function1() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((androidx.compose.ui.semantics.v) obj2);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                    androidx.compose.ui.semantics.t.m(vVar, strL);
                                }
                            };
                            c0691n2.d0(objJ5);
                        }
                        c0691n2.q(false);
                        androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                        androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(mVar2, false, (Function1) objJ5);
                        long j2 = j;
                        final InterfaceC0662b0 interfaceC0662b1 = interfaceC0662b0;
                        final kotlinx.coroutines.B b10 = eVar;
                        final androidx.compose.foundation.lazy.r rVar = rVarA;
                        final p119ic.i iVar2 = iVar;
                        final O o3 = oF;
                        D2 d13 = d10;
                        M m3 = m2;
                        C0656z0 c0656z1 = c0656z0;
                        c0691n2.U(-483455358);
                        androidx.compose.ui.layout.H hA5 = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n2);
                        c0691n2.U(-1323940314);
                        int i18 = c0691n2.f10798P;
                        InterfaceC0688l0 interfaceC0688l0M7 = c0691n2.m();
                        InterfaceC0776h.f11724n1.getClass();
                        p051dc.a aVar6 = C0775g.f11719b;
                        androidx.compose.runtime.internal.a aVarL7 = AbstractC0760q.l(pVarB);
                        c0691n2.X();
                        if (c0691n2.f10797O) {
                            c0691n2.l(aVar6);
                        } else {
                            c0691n2.g0();
                        }
                        C0663c.R(c0691n2, hA5, C0775g.f11722f);
                        C0663c.R(c0691n2, interfaceC0688l0M7, C0775g.f11721e);
                        Function2 function9 = C0775g.f11723g;
                        if (c0691n2.f10797O || !kotlin.jvm.internal.h.b(c0691n2.J(), Integer.valueOf(i18))) {
                            androidx.appcompat.widget.d1.v(i18, c0691n2, i18, function9);
                        }
                        androidx.appcompat.widget.d1.w(0, aVarL7, new androidx.compose.runtime.x0(c0691n2), c0691n2, 2058660585);
                        androidx.compose.ui.p pVarP6 = AbstractC0451b.p(androidx.compose.foundation.layout.j0.f(mVar2, (F0.f9860a * 7) - Q0.f9994a), F0.c, CropImageView.DEFAULT_ASPECT_RATIO, 2);
                        c0691n2.U(-1036317591);
                        boolean zF3 = c0691n2.f(interfaceC0662b1) | c0691n2.h(b10) | c0691n2.f(rVar) | c0691n2.h(iVar2) | c0691n2.f(o3);
                        Object objJ6 = c0691n2.J();
                        if (zF3 || objJ6 == t3) {
                            Function1 function10 = new Function1() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$2$1$1

                                /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$2$1$1$1, reason: invalid class name */
                                /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                @Wb.c(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$2$1$1$1", f = "DatePicker.kt", l = {1568}, m = "invokeSuspend")
                                public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                                    final /* synthetic */ O $displayedMonth;
                                    final /* synthetic */ androidx.compose.foundation.lazy.r $monthsListState;
                                    final /* synthetic */ int $year;
                                    final /* synthetic */ p119ic.i $yearRange;
                                    int label;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public AnonymousClass1(androidx.compose.foundation.lazy.r rVar, int i3, p119ic.i iVar, O o3, Continuation<? super AnonymousClass1> continuation) {
                                        super(2, continuation);
                                        this.$monthsListState = rVar;
                                        this.$year = i3;
                                        this.$yearRange = iVar;
                                        this.$displayedMonth = o3;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                        return new AnonymousClass1(this.$monthsListState, this.$year, this.$yearRange, this.$displayedMonth, continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                        int i3 = this.label;
                                        if (i3 == 0) {
                                            kotlin.f.b(obj);
                                            androidx.compose.foundation.lazy.r rVar = this.$monthsListState;
                                            int i10 = (((this.$year - this.$yearRange.f31153a) * 12) + this.$displayedMonth.f9951b) - 1;
                                            this.label = 1;
                                            if (androidx.compose.foundation.lazy.r.j(rVar, i10, this) == coroutineSingletons) {
                                                return coroutineSingletons;
                                            }
                                        } else {
                                            if (i3 != 1) {
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            kotlin.f.b(obj);
                                        }
                                        return kotlin.m.f33901a;
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                        return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke(((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(int i19) {
                                    InterfaceC0662b0 interfaceC0662b2 = interfaceC0662b1;
                                    float f12 = F0.f9860a;
                                    interfaceC0662b2.setValue(Boolean.valueOf(!((Boolean) interfaceC0662b2.getValue()).booleanValue()));
                                    kotlinx.coroutines.D.A(b10, null, null, new AnonymousClass1(rVar, i19, iVar2, o3, null), 3);
                                }
                            };
                            c0691n2.d0(function10);
                            objJ6 = function10;
                        }
                        c0691n2.q(false);
                        F0.l(pVarP6, j2, (Function1) objJ6, d13, m3, iVar2, c0656z1, c0691n2, 6);
                        AbstractC0581j.j(null, CropImageView.DEFAULT_ASPECT_RATIO, c0656z1.x, c0691n2, 0, 3);
                        androidx.appcompat.widget.d1.A(c0691n2, false, true, false, false);
                    }
                }), c0691n, 200112, 16);
                androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
                androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
            } else {
                i13 = i11;
            }
            androidx.appcompat.widget.d1.v(i12, c0691n, i12, function6);
            androidx.appcompat.widget.d1.y(c0691n, aVarL5, c0691n, 0, 2058660585);
            androidx.compose.ui.p pVarP6 = AbstractC0451b.p(mVar, f11, CropImageView.DEFAULT_ASPECT_RATIO, 2);
            c0691n.U(-483455358);
            androidx.compose.ui.layout.H hA5 = AbstractC0468t.a(c0466q, gVar, c0691n);
            c0691n.U(-1323940314);
            i14 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M7 = c0691n.m();
            androidx.compose.runtime.internal.a aVarL7 = AbstractC0760q.l(pVarP6);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hA5, function8);
            C0663c.R(c0691n, interfaceC0688l0M7, function5);
            if (c0691n.f10797O) {
                androidx.appcompat.widget.d1.v(i14, c0691n, i14, function6);
            } else {
                androidx.appcompat.widget.d1.v(i14, c0691n, i14, function6);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL7, c0691n, 0, 2058660585);
            h(c0656z0, m2, c0691n, ((i16 >> 24) & 14) | ((i16 >> 9) & 112));
            e(rVarA, l3, function1, function2, m2, iVar, d12, d10, c0656z0, c0691n, ((i16 << 3) & 112) | (i16 & 896) | (i16 & 7168) | (57344 & i16) | (458752 & i16) | (3670016 & i16) | (29360128 & i16) | i13);
            c0691n = c0691n;
            androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
            AbstractC0398d.g(((Boolean) interfaceC0662b0.getValue()).booleanValue(), androidx.compose.ui.draw.f.c(mVar), androidx.compose.animation.x.e(null, 15).a(androidx.compose.animation.x.f(null, 1)), androidx.compose.animation.x.l(null, 15).a(androidx.compose.animation.x.g(null, 3)), null, androidx.compose.runtime.internal.b.b(c0691n, 1193716082, new p051dc.o() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                    invoke((InterfaceC0408n) obj2, (InterfaceC0683j) obj3, ((Number) obj4).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0408n interfaceC0408n, InterfaceC0683j interfaceC0683j2, int i17) {
                    final String strL = AbstractC0581j.L(interfaceC0683j2, R.string.m3c_date_picker_year_picker_pane_title);
                    C0691n c0691n2 = (C0691n) interfaceC0683j2;
                    c0691n2.U(1247395025);
                    boolean zF2 = c0691n2.f(strL);
                    Object objJ5 = c0691n2.J();
                    androidx.compose.runtime.T t3 = C0681i.f10754a;
                    if (zF2 || objJ5 == t3) {
                        objJ5 = new Function1() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.ui.semantics.v) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                androidx.compose.ui.semantics.t.m(vVar, strL);
                            }
                        };
                        c0691n2.d0(objJ5);
                    }
                    c0691n2.q(false);
                    androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                    androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(mVar2, false, (Function1) objJ5);
                    long j2 = j;
                    final InterfaceC0662b0 interfaceC0662b1 = interfaceC0662b0;
                    final kotlinx.coroutines.B b10 = eVar;
                    final androidx.compose.foundation.lazy.r rVar = rVarA;
                    final p119ic.i iVar2 = iVar;
                    final O o3 = oF;
                    D2 d13 = d10;
                    M m3 = m2;
                    C0656z0 c0656z1 = c0656z0;
                    c0691n2.U(-483455358);
                    androidx.compose.ui.layout.H hA6 = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n2);
                    c0691n2.U(-1323940314);
                    int i18 = c0691n2.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M8 = c0691n2.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar6 = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL8 = AbstractC0760q.l(pVarB);
                    c0691n2.X();
                    if (c0691n2.f10797O) {
                        c0691n2.l(aVar6);
                    } else {
                        c0691n2.g0();
                    }
                    C0663c.R(c0691n2, hA6, C0775g.f11722f);
                    C0663c.R(c0691n2, interfaceC0688l0M8, C0775g.f11721e);
                    Function2 function9 = C0775g.f11723g;
                    if (c0691n2.f10797O || !kotlin.jvm.internal.h.b(c0691n2.J(), Integer.valueOf(i18))) {
                        androidx.appcompat.widget.d1.v(i18, c0691n2, i18, function9);
                    }
                    androidx.appcompat.widget.d1.w(0, aVarL8, new androidx.compose.runtime.x0(c0691n2), c0691n2, 2058660585);
                    androidx.compose.ui.p pVarP7 = AbstractC0451b.p(androidx.compose.foundation.layout.j0.f(mVar2, (F0.f9860a * 7) - Q0.f9994a), F0.c, CropImageView.DEFAULT_ASPECT_RATIO, 2);
                    c0691n2.U(-1036317591);
                    boolean zF3 = c0691n2.f(interfaceC0662b1) | c0691n2.h(b10) | c0691n2.f(rVar) | c0691n2.h(iVar2) | c0691n2.f(o3);
                    Object objJ6 = c0691n2.J();
                    if (zF3 || objJ6 == t3) {
                        Function1 function10 = new Function1() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$2$1$1

                            /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$2$1$1$1, reason: invalid class name */
                            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                            @Wb.c(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$2$1$1$1", f = "DatePicker.kt", l = {1568}, m = "invokeSuspend")
                            public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                                final /* synthetic */ O $displayedMonth;
                                final /* synthetic */ androidx.compose.foundation.lazy.r $monthsListState;
                                final /* synthetic */ int $year;
                                final /* synthetic */ p119ic.i $yearRange;
                                int label;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public AnonymousClass1(androidx.compose.foundation.lazy.r rVar, int i3, p119ic.i iVar, O o3, Continuation<? super AnonymousClass1> continuation) {
                                    super(2, continuation);
                                    this.$monthsListState = rVar;
                                    this.$year = i3;
                                    this.$yearRange = iVar;
                                    this.$displayedMonth = o3;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                    return new AnonymousClass1(this.$monthsListState, this.$year, this.$yearRange, this.$displayedMonth, continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                    int i3 = this.label;
                                    if (i3 == 0) {
                                        kotlin.f.b(obj);
                                        androidx.compose.foundation.lazy.r rVar = this.$monthsListState;
                                        int i10 = (((this.$year - this.$yearRange.f31153a) * 12) + this.$displayedMonth.f9951b) - 1;
                                        this.label = 1;
                                        if (androidx.compose.foundation.lazy.r.j(rVar, i10, this) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        if (i3 != 1) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        kotlin.f.b(obj);
                                    }
                                    return kotlin.m.f33901a;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                    return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke(((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(int i19) {
                                InterfaceC0662b0 interfaceC0662b2 = interfaceC0662b1;
                                float f12 = F0.f9860a;
                                interfaceC0662b2.setValue(Boolean.valueOf(!((Boolean) interfaceC0662b2.getValue()).booleanValue()));
                                kotlinx.coroutines.D.A(b10, null, null, new AnonymousClass1(rVar, i19, iVar2, o3, null), 3);
                            }
                        };
                        c0691n2.d0(function10);
                        objJ6 = function10;
                    }
                    c0691n2.q(false);
                    F0.l(pVarP7, j2, (Function1) objJ6, d13, m3, iVar2, c0656z1, c0691n2, 6);
                    AbstractC0581j.j(null, CropImageView.DEFAULT_ASPECT_RATIO, c0656z1.x, c0691n2, 0, 3);
                    androidx.appcompat.widget.d1.A(c0691n2, false, true, false, false);
                }
            }), c0691n, 200112, 16);
            androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
            androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i17) {
                    F0.i(l3, j, function1, function2, m2, iVar, c10, d10, c0656z0, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$3, kotlin.jvm.internal.Lambda] */
    public static final void j(final Long l3, final long j, final int i3, final Function1 function1, final Function1 function2, final M m2, final p119ic.i iVar, final C0 c10, final D2 d10, final C0656z0 c0656z0, InterfaceC0683j interfaceC0683j, final int i10) {
        int i11;
        C0691n c0691n;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-895379221);
        if ((i10 & 6) == 0) {
            i11 = (c0691n2.f(l3) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c0691n2.e(j) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c0691n2.d(i3) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c0691n2.h(function1) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c0691n2.h(function2) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= c0691n2.h(m2) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c0691n2.h(iVar) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= (16777216 & i10) == 0 ? c0691n2.f(c10) : c0691n2.h(c10) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= c0691n2.f(d10) ? 67108864 : 33554432;
        }
        if ((805306368 & i10) == 0) {
            i11 |= c0691n2.f(c0656z0) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
        }
        if ((306783379 & i11) == 306783378 && c0691n2.z()) {
            c0691n2.N();
            c0691n = c0691n2;
        } else {
            final int i12 = -((T.b) c0691n2.k(AbstractC0801d0.f11932e)).L(48);
            P0 p3 = new P0(i3);
            int i13 = i11;
            androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(androidx.compose.ui.m.f11532a, false, new Function1() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.semantics.v) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                    androidx.compose.ui.semantics.t.j(vVar);
                }
            });
            c0691n2.U(1777156755);
            boolean zD = c0691n2.d(i12);
            Object objJ = c0691n2.J();
            if (zD || objJ == C0681i.f10754a) {
                objJ = new Function1() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final C0412s invoke(InterfaceC0402h interfaceC0402h) {
                        C0412s c0412s;
                        if (((P0) ((C0405k) interfaceC0402h).a()).f9978a == 1) {
                            AnonymousClass1 anonymousClass1 = new Function1() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$2$1.1
                                public final Integer invoke(int i14) {
                                    return Integer.valueOf(i14);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return invoke(((Number) obj).intValue());
                                }
                            };
                            androidx.compose.animation.core.a0 a0Var = androidx.compose.animation.x.f8307a;
                            int i14 = T.i.c;
                            F.d dVar = androidx.compose.animation.core.h0.f8250a;
                            androidx.compose.animation.B bA = androidx.compose.animation.x.m(AbstractC0374b.w(1, new T.i(ve.a.k(1, 1))), anonymousClass1).a(androidx.compose.animation.x.f(AbstractC0374b.x(100, 100, null, 4), 2));
                            androidx.compose.animation.D dG = androidx.compose.animation.x.g(AbstractC0374b.x(100, 0, null, 6), 2);
                            final int i15 = i12;
                            c0412s = new C0412s(bA, dG.a(androidx.compose.animation.x.n(new Function1() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$2$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final Integer invoke(int i16) {
                                    return Integer.valueOf(i15);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return invoke(((Number) obj).intValue());
                                }
                            })));
                        } else {
                            androidx.compose.animation.core.Y yX = AbstractC0374b.x(0, 50, null, 5);
                            final int i16 = i12;
                            c0412s = new C0412s(androidx.compose.animation.x.m(yX, new Function1() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$2$1.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return invoke(((Number) obj).intValue());
                                }

                                public final Integer invoke(int i17) {
                                    return Integer.valueOf(i16);
                                }
                            }).a(androidx.compose.animation.x.f(AbstractC0374b.x(100, 100, null, 4), 2)), androidx.compose.animation.x.n(new Function1() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$2$1.4
                                public final Integer invoke(int i17) {
                                    return Integer.valueOf(i17);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    return invoke(((Number) obj).intValue());
                                }
                            }).a(androidx.compose.animation.x.g(AbstractC0374b.x(100, 0, null, 6), 2)));
                        }
                        c0412s.f8298d = new androidx.compose.animation.N(new Function2() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$2$1.5
                            @Override // kotlin.jvm.functions.Function2
                            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m215invokeTemP2vQ(((T.k) obj).f4796a, ((T.k) obj2).f4796a);
                            }

                            /* JADX INFO: renamed from: invoke-TemP2vQ, reason: not valid java name */
                            public final InterfaceC0394w m215invokeTemP2vQ(long j2, long j3) {
                                return AbstractC0374b.x(500, 0, p285y.C.f38525b, 2);
                            }
                        });
                        return c0412s;
                    }
                };
                c0691n2.d0(objJ);
            }
            c0691n2.q(false);
            c0691n = c0691n2;
            AbstractC0398d.b(p3, pVarB, (Function1) objJ, null, "DatePickerDisplayModeAnimation", null, androidx.compose.runtime.internal.b.b(c0691n2, -459778869, new p051dc.p() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                @Override // p051dc.p
                public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    m216invokefYndouo((InterfaceC0400f) obj, ((P0) obj2).f9978a, (InterfaceC0683j) obj3, ((Number) obj4).intValue());
                    return kotlin.m.f33901a;
                }

                /* JADX INFO: renamed from: invoke-fYndouo, reason: not valid java name */
                public final void m216invokefYndouo(InterfaceC0400f interfaceC0400f, int i14, InterfaceC0683j interfaceC0683j2, int i15) {
                    if (i14 == 0) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        c0691n3.U(-1168710170);
                        F0.i(l3, j, function1, function2, m2, iVar, c10, d10, c0656z0, c0691n3, 0);
                        c0691n3.q(false);
                        return;
                    }
                    if (i14 != 1) {
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(-1168709264);
                        c0691n4.q(false);
                    } else {
                        C0691n c0691n5 = (C0691n) interfaceC0683j2;
                        c0691n5.U(-1168709641);
                        AbstractC0648x0.a(l3, function1, m2, iVar, c10, d10, c0656z0, c0691n5, 0);
                        c0691n5.q(false);
                    }
                }
            }), c0691n, ((i13 >> 6) & 14) | 1597440, 40);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$4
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
                    F0.j(l3, j, i3, function1, function2, m2, iVar, c10, d10, c0656z0, interfaceC0683j2, C0663c.V(i10 | 1));
                }
            };
        }
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [androidx.compose.material3.DatePickerKt$Year$2, kotlin.jvm.internal.Lambda] */
    public static final void k(final androidx.compose.ui.p pVar, final boolean z10, final boolean z11, final p051dc.a aVar, final boolean z12, final String str, final C0656z0 c0656z0, final Function2 function2, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        p051dc.a aVar2;
        Object objA;
        long j;
        long j2;
        C0691n c0691n;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(238547184);
        if ((i3 & 6) == 0) {
            i10 = (c0691n2.f(pVar) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n2.g(z10) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n2.g(z11) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            aVar2 = aVar;
            i10 |= c0691n2.h(aVar2) ? 2048 : 1024;
        } else {
            aVar2 = aVar;
        }
        if ((i3 & 24576) == 0) {
            i10 |= c0691n2.g(z12) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i10 |= c0691n2.f(str) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((1572864 & i3) == 0) {
            i10 |= c0691n2.f(c0656z0) ? 1048576 : 524288;
        }
        if ((12582912 & i3) == 0) {
            i10 |= c0691n2.h(function2) ? 8388608 : 4194304;
        }
        if ((4793491 & i10) == 4793490 && c0691n2.z()) {
            c0691n2.N();
            c0691n = c0691n2;
        } else {
            c0691n2.U(84263149);
            boolean z13 = ((i10 & 112) == 32) | ((i10 & 896) == 256);
            Object objJ = c0691n2.J();
            androidx.compose.runtime.T t3 = C0681i.f10754a;
            if (z13 || objJ == t3) {
                objA = (!z11 || z10) ? null : AbstractC0446i.a(AbstractC2192g.f38851m, c0656z0.f10592u);
                c0691n2.d0(objA);
            } else {
                objA = objJ;
            }
            C0491q c0491q = (C0491q) objA;
            c0691n2.q(false);
            c0691n2.U(84263865);
            boolean z14 = (458752 & i10) == 131072;
            Object objJ2 = c0691n2.J();
            if (z14 || objJ2 == t3) {
                objJ2 = new Function1() { // from class: androidx.compose.material3.DatePickerKt$Year$1$1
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
                        androidx.compose.ui.semantics.t.r(vVar, new androidx.compose.ui.text.f(6, str, null));
                        androidx.compose.ui.semantics.t.p(vVar, 0);
                    }
                };
                c0691n2.d0(objJ2);
            }
            c0691n2.q(false);
            androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(pVar, true, (Function1) objJ2);
            androidx.compose.ui.graphics.W wA = J2.a(AbstractC2192g.f38840H, c0691n2);
            int i11 = i10 >> 3;
            int i12 = i11 & 14;
            c0656z0.getClass();
            c0691n2.U(-1306331107);
            if (z10) {
                j = z12 ? c0656z0.f10583l : c0656z0.f10584m;
            } else {
                j = C0737u.f11262e;
            }
            androidx.compose.runtime.Q0 q0A = androidx.compose.animation.K.a(j, AbstractC0374b.x(100, 0, null, 6), c0691n2, 0);
            c0691n2.q(false);
            long j3 = ((C0737u) q0A.getValue()).f11265a;
            int i13 = i10 >> 6;
            c0691n2.U(874111097);
            if (z10 && z12) {
                j2 = c0656z0.j;
            } else if (z10 && !z12) {
                j2 = c0656z0.k;
            } else if (z11) {
                j2 = c0656z0.f10582i;
            } else {
                j2 = z12 ? c0656z0.f10580g : c0656z0.f10581h;
            }
            androidx.compose.runtime.Q0 q0A2 = androidx.compose.animation.K.a(j2, AbstractC0374b.x(100, 0, null, 6), c0691n2, 0);
            c0691n2.q(false);
            int i14 = i12 | (i13 & 112) | (i11 & 7168);
            c0691n = c0691n2;
            AbstractC0550c3.b(z10, aVar2, pVarB, z12, wA, j3, ((C0737u) q0A2.getValue()).f11265a, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, c0491q, null, androidx.compose.runtime.internal.b.b(c0691n2, -1573188346, new Function2() { // from class: androidx.compose.material3.DatePickerKt$Year$2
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
                    FillElement fillElement = androidx.compose.foundation.layout.j0.f8717a;
                    androidx.compose.ui.i iVar = androidx.compose.ui.b.f11019d;
                    Function2 function3 = function2;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(733328855);
                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n4);
                    c0691n4.U(-1323940314);
                    int i16 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar3 = C0775g.f11719b;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(fillElement);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar3);
                    } else {
                        c0691n4.g0();
                    }
                    C0663c.R(c0691n4, hC, C0775g.f11722f);
                    C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function4 = C0775g.f11723g;
                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i16))) {
                        androidx.appcompat.widget.d1.v(i16, c0691n4, i16, function4);
                    }
                    androidx.appcompat.widget.d1.y(c0691n4, aVarL, c0691n4, 0, 2058660585);
                    androidx.appcompat.widget.d1.D(function3, c0691n4, 0, false, true);
                    c0691n4.q(false);
                    c0691n4.q(false);
                }
            }), c0691n, i14, 1408);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DatePickerKt$Year$3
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
                    F0.k(pVar, z10, z11, aVar, z12, str, c0656z0, function2, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [androidx.compose.material3.DatePickerKt$YearPicker$1, kotlin.jvm.internal.Lambda] */
    public static final void l(final androidx.compose.ui.p pVar, final long j, final Function1 function1, final D2 d10, final M m2, final p119ic.i iVar, final C0656z0 c0656z0, InterfaceC0683j interfaceC0683j, final int i3) {
        androidx.compose.ui.p pVar2;
        int i10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1286899812);
        if ((i3 & 6) == 0) {
            pVar2 = pVar;
            i10 = (c0691n.f(pVar2) ? 4 : 2) | i3;
        } else {
            pVar2 = pVar;
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n.e(j) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n.h(function1) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i10 |= c0691n.f(d10) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i10 |= c0691n.h(m2) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i10 |= c0691n.h(iVar) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((1572864 & i3) == 0) {
            i10 |= c0691n.f(c0656z0) ? 1048576 : 524288;
        }
        if ((i10 & 599187) == 599186 && c0691n.z()) {
            c0691n.N();
        } else {
            final androidx.compose.ui.p pVar3 = pVar2;
            z3.a(Q3.a((O3) c0691n.k(Q3.f9996a), AbstractC2192g.f38837E), androidx.compose.runtime.internal.b.b(c0691n, 1301915789, new Function2() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i11) {
                    if ((i11 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    M m3 = m2;
                    final int i12 = m3.g(m3.h()).f9950a;
                    final int i13 = m2.f(j).f9950a;
                    final androidx.compose.foundation.lazy.grid.A a2 = androidx.compose.foundation.lazy.grid.B.a(Math.max(0, (i13 - iVar.f31153a) - 3), interfaceC0683j2, 2);
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    C0562f0 c0562f0 = (C0562f0) c0691n3.k(AbstractC0572h0.f10251a);
                    long jE = c0656z0.f10575a;
                    float f10 = ((T.e) c0691n3.k(AbstractC0550c3.f10122a)).f4783a;
                    boolean zBooleanValue = ((Boolean) c0691n3.k(AbstractC0572h0.f10252b)).booleanValue();
                    if (C0737u.c(jE, c0562f0.f10206p) && zBooleanValue) {
                        jE = AbstractC0572h0.e(c0562f0, f10);
                    }
                    Object objJ = androidx.appcompat.widget.d1.j(c0691n3, 773894976, -492369756);
                    Object obj = C0681i.f10754a;
                    if (objJ == obj) {
                        objJ = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n3), c0691n3);
                    }
                    c0691n3.q(false);
                    final kotlinx.coroutines.internal.e eVar = ((C0713x) objJ).f10992a;
                    c0691n3.q(false);
                    final String strL = AbstractC0581j.L(c0691n3, R.string.m3c_date_picker_scroll_to_earlier_years);
                    final String strL2 = AbstractC0581j.L(c0691n3, R.string.m3c_date_picker_scroll_to_later_years);
                    C0475a c0475a = new C0475a();
                    androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(AbstractC0446i.c(pVar3, jE, androidx.compose.ui.graphics.C.f11108a), false, new Function1() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$1.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.semantics.v) obj2);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.t(vVar, new androidx.compose.ui.semantics.i(new p051dc.a() { // from class: androidx.compose.material3.DatePickerKt.YearPicker.1.1.1
                                @Override // p051dc.a
                                public final Float invoke() {
                                    return Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
                                }
                            }, new p051dc.a() { // from class: androidx.compose.material3.DatePickerKt.YearPicker.1.1.2
                                @Override // p051dc.a
                                public final Float invoke() {
                                    return Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
                                }
                            }, false));
                        }
                    });
                    C0455f c0455f = AbstractC0460k.f8727f;
                    C0458i c0458iG = AbstractC0460k.g(F0.f9865g);
                    c0691n3.U(-969328877);
                    boolean zH = c0691n3.h(iVar) | c0691n3.f(a2) | c0691n3.h(eVar) | c0691n3.f(strL) | c0691n3.f(strL2) | c0691n3.d(i13) | c0691n3.d(i12) | c0691n3.f(function1) | c0691n3.f(d10) | c0691n3.f(c0656z0);
                    final p119ic.i iVar2 = iVar;
                    final Function1 function2 = function1;
                    final D2 d11 = d10;
                    final C0656z0 c0656z1 = c0656z0;
                    Object objJ2 = c0691n3.J();
                    if (zH || objJ2 == obj) {
                        objJ2 = new Function1() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$1$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.foundation.lazy.grid.t) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.foundation.lazy.grid.t tVar) {
                                int size;
                                Iterable iterable = iVar2;
                                kotlin.jvm.internal.h.g(iterable, "<this>");
                                if (iterable instanceof Collection) {
                                    size = ((Collection) iterable).size();
                                } else {
                                    Iterator it = iterable.iterator();
                                    int i14 = 0;
                                    while (((p119ic.h) it).c) {
                                        ((kotlin.collections.C) it).next();
                                        i14++;
                                        if (i14 < 0) {
                                            kotlin.collections.t.f0();
                                            throw null;
                                        }
                                    }
                                    size = i14;
                                }
                                final p119ic.i iVar3 = iVar2;
                                final androidx.compose.foundation.lazy.grid.A a10 = a2;
                                final kotlinx.coroutines.B b10 = eVar;
                                final String str = strL;
                                final String str2 = strL2;
                                final int i15 = i13;
                                final int i16 = i12;
                                final Function1 function3 = function2;
                                final D2 d12 = d11;
                                final C0656z0 c0656z2 = c0656z1;
                                androidx.compose.foundation.lazy.grid.t.b(tVar, size, new androidx.compose.runtime.internal.a(1040623618, new p051dc.p() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$1$2$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(4);
                                    }

                                    @Override // p051dc.p
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                                        invoke((androidx.compose.foundation.lazy.grid.l) obj2, ((Number) obj3).intValue(), (InterfaceC0683j) obj4, ((Number) obj5).intValue());
                                        return kotlin.m.f33901a;
                                    }

                                    /* JADX WARN: Type inference failed for: r5v7, types: [androidx.compose.material3.DatePickerKt$YearPicker$1$2$1$1$3, kotlin.jvm.internal.Lambda] */
                                    public final void invoke(androidx.compose.foundation.lazy.grid.l lVar, final int i17, InterfaceC0683j interfaceC0683j3, int i18) {
                                        int i19;
                                        if ((i18 & 48) == 0) {
                                            i19 = i18 | (((C0691n) interfaceC0683j3).d(i17) ? 32 : 16);
                                        } else {
                                            i19 = i18;
                                        }
                                        if ((i19 & 145) == 144) {
                                            C0691n c0691n4 = (C0691n) interfaceC0683j3;
                                            if (c0691n4.z()) {
                                                c0691n4.N();
                                                return;
                                            }
                                        }
                                        final int i20 = i17 + iVar3.f31153a;
                                        final String strA = AbstractC0536a.a(i20, 7);
                                        androidx.compose.ui.p pVarI = androidx.compose.foundation.layout.j0.i(androidx.compose.ui.m.f11532a, AbstractC2192g.f38836D, AbstractC2192g.f38835C);
                                        C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                        c0691n5.U(-1669466775);
                                        boolean zF = ((i19 & 112) == 32) | c0691n5.f(a10) | c0691n5.h(b10) | c0691n5.f(str) | c0691n5.f(str2);
                                        final androidx.compose.foundation.lazy.grid.A a11 = a10;
                                        final kotlinx.coroutines.B b11 = b10;
                                        final String str3 = str;
                                        final String str4 = str2;
                                        Object objJ3 = c0691n5.J();
                                        androidx.compose.runtime.T t3 = C0681i.f10754a;
                                        if (zF || objJ3 == t3) {
                                            Function1 function4 = new Function1() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$1$2$1$1$1$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                                    invoke((androidx.compose.ui.semantics.v) obj2);
                                                    return kotlin.m.f33901a;
                                                }

                                                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                                    Object objB0;
                                                    androidx.compose.foundation.lazy.grid.r rVar;
                                                    if (a11.g() == i17 || ((rVar = (androidx.compose.foundation.lazy.grid.r) kotlin.collections.s.M0(((androidx.compose.foundation.lazy.grid.q) a11.f8804b.getValue()).f8857f)) != null && rVar.f8861a == i17)) {
                                                        final androidx.compose.foundation.lazy.grid.A a12 = a11;
                                                        final kotlinx.coroutines.B b12 = b11;
                                                        String str5 = str3;
                                                        String str6 = str4;
                                                        float f11 = F0.f9860a;
                                                        objB0 = kotlin.collections.t.b0(new androidx.compose.ui.semantics.d(str5, new p051dc.a() { // from class: androidx.compose.material3.DatePickerKt$customScrollActions$scrollUpAction$1

                                                            /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$customScrollActions$scrollUpAction$1$1, reason: invalid class name */
                                                            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                                            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                                            @Wb.c(c = "androidx.compose.material3.DatePickerKt$customScrollActions$scrollUpAction$1$1", f = "DatePicker.kt", l = {2228}, m = "invokeSuspend")
                                                            public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                                                                final /* synthetic */ androidx.compose.foundation.lazy.grid.A $state;
                                                                int label;

                                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                public AnonymousClass1(androidx.compose.foundation.lazy.grid.A a2, Continuation<? super AnonymousClass1> continuation) {
                                                                    super(2, continuation);
                                                                    this.$state = a2;
                                                                }

                                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                                                    return new AnonymousClass1(this.$state, continuation);
                                                                }

                                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                public final Object invokeSuspend(Object obj) {
                                                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                                                    int i3 = this.label;
                                                                    if (i3 == 0) {
                                                                        kotlin.f.b(obj);
                                                                        androidx.compose.foundation.lazy.grid.A a2 = this.$state;
                                                                        int iG = a2.g() - 3;
                                                                        this.label = 1;
                                                                        if (androidx.compose.foundation.lazy.grid.A.i(a2, iG, this) == coroutineSingletons) {
                                                                            return coroutineSingletons;
                                                                        }
                                                                    } else {
                                                                        if (i3 != 1) {
                                                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                        }
                                                                        kotlin.f.b(obj);
                                                                    }
                                                                    return kotlin.m.f33901a;
                                                                }

                                                                @Override // kotlin.jvm.functions.Function2
                                                                public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                                                    return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                                                }
                                                            }

                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            {
                                                                super(0);
                                                            }

                                                            @Override // p051dc.a
                                                            public final Boolean invoke() {
                                                                boolean z10;
                                                                if (a12.c()) {
                                                                    kotlinx.coroutines.D.A(b12, null, null, new AnonymousClass1(a12, null), 3);
                                                                    z10 = true;
                                                                } else {
                                                                    z10 = false;
                                                                }
                                                                return Boolean.valueOf(z10);
                                                            }
                                                        }), new androidx.compose.ui.semantics.d(str6, new p051dc.a() { // from class: androidx.compose.material3.DatePickerKt$customScrollActions$scrollDownAction$1

                                                            /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$customScrollActions$scrollDownAction$1$1, reason: invalid class name */
                                                            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                                            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                                            @Wb.c(c = "androidx.compose.material3.DatePickerKt$customScrollActions$scrollDownAction$1$1", f = "DatePicker.kt", l = {2238}, m = "invokeSuspend")
                                                            public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                                                                final /* synthetic */ androidx.compose.foundation.lazy.grid.A $state;
                                                                int label;

                                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                public AnonymousClass1(androidx.compose.foundation.lazy.grid.A a2, Continuation<? super AnonymousClass1> continuation) {
                                                                    super(2, continuation);
                                                                    this.$state = a2;
                                                                }

                                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                                                    return new AnonymousClass1(this.$state, continuation);
                                                                }

                                                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                public final Object invokeSuspend(Object obj) {
                                                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                                                    int i3 = this.label;
                                                                    if (i3 == 0) {
                                                                        kotlin.f.b(obj);
                                                                        androidx.compose.foundation.lazy.grid.A a2 = this.$state;
                                                                        int iG = a2.g() + 3;
                                                                        this.label = 1;
                                                                        if (androidx.compose.foundation.lazy.grid.A.i(a2, iG, this) == coroutineSingletons) {
                                                                            return coroutineSingletons;
                                                                        }
                                                                    } else {
                                                                        if (i3 != 1) {
                                                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                        }
                                                                        kotlin.f.b(obj);
                                                                    }
                                                                    return kotlin.m.f33901a;
                                                                }

                                                                @Override // kotlin.jvm.functions.Function2
                                                                public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                                                    return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                                                }
                                                            }

                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            {
                                                                super(0);
                                                            }

                                                            @Override // p051dc.a
                                                            public final Boolean invoke() {
                                                                boolean z10;
                                                                if (a12.a()) {
                                                                    kotlinx.coroutines.D.A(b12, null, null, new AnonymousClass1(a12, null), 3);
                                                                    z10 = true;
                                                                } else {
                                                                    z10 = false;
                                                                }
                                                                return Boolean.valueOf(z10);
                                                            }
                                                        }));
                                                    } else {
                                                        objB0 = EmptyList.INSTANCE;
                                                    }
                                                    kotlin.reflect.y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
                                                    androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.j.f12123u;
                                                    kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[21];
                                                    uVar.a(vVar, objB0);
                                                }
                                            };
                                            c0691n5.d0(function4);
                                            objJ3 = function4;
                                        }
                                        c0691n5.q(false);
                                        androidx.compose.ui.p pVarB2 = androidx.compose.ui.semantics.n.b(pVarI, false, (Function1) objJ3);
                                        boolean z10 = i20 == i15;
                                        boolean z11 = i20 == i16;
                                        c0691n5.U(-1669465643);
                                        boolean zF2 = c0691n5.f(function3) | c0691n5.d(i20);
                                        final Function1 function5 = function3;
                                        Object objJ4 = c0691n5.J();
                                        if (zF2 || objJ4 == t3) {
                                            objJ4 = new p051dc.a() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$1$2$1$1$2$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(0);
                                                }

                                                @Override // p051dc.a
                                                public /* bridge */ /* synthetic */ Object invoke() {
                                                    m217invoke();
                                                    return kotlin.m.f33901a;
                                                }

                                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                public final void m217invoke() {
                                                    function5.invoke(Integer.valueOf(i20));
                                                }
                                            };
                                            c0691n5.d0(objJ4);
                                        }
                                        c0691n5.q(false);
                                        d12.getClass();
                                        F0.k(pVarB2, z10, z11, (p051dc.a) objJ4, true, String.format(AbstractC0581j.L(c0691n5, R.string.m3c_date_picker_navigate_to_year_description), Arrays.copyOf(new Object[]{strA}, 1)), c0656z2, androidx.compose.runtime.internal.b.b(c0691n5, 882189459, new Function2() { // from class: androidx.compose.material3.DatePickerKt.YearPicker.1.2.1.1.3
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                                invoke((InterfaceC0683j) obj2, ((Number) obj3).intValue());
                                                return kotlin.m.f33901a;
                                            }

                                            public final void invoke(InterfaceC0683j interfaceC0683j4, int i21) {
                                                if ((i21 & 3) == 2) {
                                                    C0691n c0691n6 = (C0691n) interfaceC0683j4;
                                                    if (c0691n6.z()) {
                                                        c0691n6.N();
                                                        return;
                                                    }
                                                }
                                                z3.b(strA, androidx.compose.ui.semantics.n.a(androidx.compose.ui.m.f11532a, new Function1() { // from class: androidx.compose.material3.DatePickerKt.YearPicker.1.2.1.1.3.1
                                                    public final void invoke(androidx.compose.ui.semantics.v vVar) {
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                                        invoke((androidx.compose.ui.semantics.v) obj2);
                                                        return kotlin.m.f33901a;
                                                    }
                                                }), 0L, 0L, null, null, null, 0L, null, new androidx.compose.ui.text.style.h(3), 0L, 0, false, 0, 0, null, null, interfaceC0683j4, 0, 0, 130556);
                                            }
                                        }), c0691n5, 12582912);
                                    }
                                }, true));
                            }
                        };
                        c0691n3.d0(objJ2);
                    }
                    c0691n3.q(false);
                    androidx.compose.foundation.lazy.grid.g.b(c0475a, pVarB, a2, null, false, c0458iG, c0455f, null, false, (Function1) objJ2, c0691n3, 1769472, 408);
                }
            }), c0691n, 48);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i11) {
                    F0.l(pVar, j, function1, d10, m2, iVar, c0656z0, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v11, types: [androidx.compose.material3.DatePickerKt$YearPickerMenuButton$1, kotlin.jvm.internal.Lambda] */
    public static final void m(final p051dc.a aVar, final boolean z10, androidx.compose.ui.p pVar, final Function2 function2, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        p051dc.a aVar2;
        int i11;
        androidx.compose.ui.p pVar2;
        int i12;
        final androidx.compose.ui.p pVar3;
        C0699r0 c0699r0S;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(409654418);
        if ((i10 & 1) != 0) {
            i11 = i3 | 6;
            aVar2 = aVar;
        } else {
            aVar2 = aVar;
            if ((i3 & 6) == 0) {
                i11 = (c0691n.h(aVar2) ? 4 : 2) | i3;
            } else {
                i11 = i3;
            }
        }
        if ((i10 & 2) != 0) {
            i11 |= 48;
        } else if ((i3 & 48) == 0) {
            i11 |= c0691n.g(z10) ? 32 : 16;
        }
        int i13 = i10 & 4;
        if (i13 == 0) {
            if ((i3 & 384) == 0) {
                pVar2 = pVar;
                i11 |= c0691n.f(pVar2) ? 256 : 128;
            }
            if ((i10 & 8) != 0) {
                i11 |= 3072;
            } else if ((i3 & 3072) == 0) {
                if (c0691n.h(function2)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i11 |= i12;
            }
            if ((i11 & 1171) == 1170 || !c0691n.z()) {
                if (i13 != 0) {
                    pVar3 = androidx.compose.ui.m.f11532a;
                } else {
                    pVar3 = pVar2;
                }
                p249u.e eVar = p249u.f.f37768a;
                androidx.compose.foundation.layout.W w = I.f9897a;
                AbstractC0581j.q(aVar2, pVar3, false, eVar, I.b(0L, ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a, c0691n, 13), null, null, null, null, androidx.compose.runtime.internal.b.b(c0691n, 1899012021, new p051dc.o() { // from class: androidx.compose.material3.DatePickerKt$YearPickerMenuButton$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((androidx.compose.foundation.layout.e0) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.foundation.layout.e0 e0Var, InterfaceC0683j interfaceC0683j2, int i14) {
                        String strL;
                        if ((i14 & 17) == 16) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        function2.invoke(interfaceC0683j2, 0);
                        float f10 = I.f9900e;
                        androidx.compose.ui.p pVarM = androidx.compose.ui.m.f11532a;
                        AbstractC0451b.d(interfaceC0683j2, androidx.compose.foundation.layout.j0.l(pVarM, f10));
                        androidx.compose.ui.graphics.vector.e eVarB = J.c.f2843g;
                        if (eVarB == null) {
                            androidx.compose.ui.graphics.vector.d dVar = new androidx.compose.ui.graphics.vector.d("Filled.ArrowDropDown", false);
                            EmptyList emptyList = androidx.compose.ui.graphics.vector.v.f11349a;
                            androidx.compose.ui.graphics.Y y6 = new androidx.compose.ui.graphics.Y(C0737u.f11260b);
                            ArrayList arrayList = new ArrayList(32);
                            arrayList.add(new androidx.compose.ui.graphics.vector.i(7.0f, 10.0f));
                            arrayList.add(new androidx.compose.ui.graphics.vector.l(5.0f, 5.0f));
                            arrayList.add(new androidx.compose.ui.graphics.vector.l(5.0f, -5.0f));
                            arrayList.add(androidx.compose.ui.graphics.vector.g.f11321a);
                            androidx.compose.ui.graphics.vector.d.a(dVar, arrayList, y6);
                            eVarB = dVar.b();
                            J.c.f2843g = eVarB;
                        }
                        if (z10) {
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            c0691n3.U(1071201785);
                            strL = AbstractC0581j.L(c0691n3, R.string.m3c_date_picker_switch_to_day_selection);
                            c0691n3.q(false);
                        } else {
                            C0691n c0691n4 = (C0691n) interfaceC0683j2;
                            c0691n4.U(1071201872);
                            strL = AbstractC0581j.L(c0691n4, R.string.m3c_date_picker_switch_to_year_selection);
                            c0691n4.q(false);
                        }
                        String str = strL;
                        float f11 = z10 ? 180.0f : 0.0f;
                        if (f11 != CropImageView.DEFAULT_ASPECT_RATIO) {
                            pVarM = androidx.compose.ui.graphics.C.m(pVarM, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, f11, null, false, 130815);
                        }
                        AbstractC0613p1.b(eVarB, str, pVarM, 0L, interfaceC0683j2, 0, 8);
                    }
                }), c0691n, (i11 & 14) | 807075840 | ((i11 >> 3) & 112), 388);
                c0691n = c0691n;
            } else {
                c0691n.N();
                pVar3 = pVar2;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DatePickerKt$YearPickerMenuButton$2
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
                        F0.m(aVar, z10, pVar3, function2, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 384;
        pVar2 = pVar;
        if ((i10 & 8) != 0) {
            i11 |= 3072;
        } else if ((i3 & 3072) == 0) {
            if (c0691n.h(function2)) {
                i12 = 2048;
            } else {
                i12 = 1024;
            }
            i11 |= i12;
        }
        if ((i11 & 1171) == 1170) {
            if (i13 != 0) {
                pVar3 = androidx.compose.ui.m.f11532a;
            } else {
                pVar3 = pVar2;
            }
            p249u.e eVar2 = p249u.f.f37768a;
            androidx.compose.foundation.layout.W w3 = I.f9897a;
            AbstractC0581j.q(aVar2, pVar3, false, eVar2, I.b(0L, ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a, c0691n, 13), null, null, null, null, androidx.compose.runtime.internal.b.b(c0691n, 1899012021, new p051dc.o() { // from class: androidx.compose.material3.DatePickerKt$YearPickerMenuButton$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((androidx.compose.foundation.layout.e0) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.foundation.layout.e0 e0Var, InterfaceC0683j interfaceC0683j2, int i14) {
                    String strL;
                    if ((i14 & 17) == 16) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    function2.invoke(interfaceC0683j2, 0);
                    float f10 = I.f9900e;
                    androidx.compose.ui.p pVarM = androidx.compose.ui.m.f11532a;
                    AbstractC0451b.d(interfaceC0683j2, androidx.compose.foundation.layout.j0.l(pVarM, f10));
                    androidx.compose.ui.graphics.vector.e eVarB = J.c.f2843g;
                    if (eVarB == null) {
                        androidx.compose.ui.graphics.vector.d dVar = new androidx.compose.ui.graphics.vector.d("Filled.ArrowDropDown", false);
                        EmptyList emptyList = androidx.compose.ui.graphics.vector.v.f11349a;
                        androidx.compose.ui.graphics.Y y6 = new androidx.compose.ui.graphics.Y(C0737u.f11260b);
                        ArrayList arrayList = new ArrayList(32);
                        arrayList.add(new androidx.compose.ui.graphics.vector.i(7.0f, 10.0f));
                        arrayList.add(new androidx.compose.ui.graphics.vector.l(5.0f, 5.0f));
                        arrayList.add(new androidx.compose.ui.graphics.vector.l(5.0f, -5.0f));
                        arrayList.add(androidx.compose.ui.graphics.vector.g.f11321a);
                        androidx.compose.ui.graphics.vector.d.a(dVar, arrayList, y6);
                        eVarB = dVar.b();
                        J.c.f2843g = eVarB;
                    }
                    if (z10) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        c0691n3.U(1071201785);
                        strL = AbstractC0581j.L(c0691n3, R.string.m3c_date_picker_switch_to_day_selection);
                        c0691n3.q(false);
                    } else {
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(1071201872);
                        strL = AbstractC0581j.L(c0691n4, R.string.m3c_date_picker_switch_to_year_selection);
                        c0691n4.q(false);
                    }
                    String str = strL;
                    float f11 = z10 ? 180.0f : 0.0f;
                    if (f11 != CropImageView.DEFAULT_ASPECT_RATIO) {
                        pVarM = androidx.compose.ui.graphics.C.m(pVarM, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, f11, null, false, 130815);
                    }
                    AbstractC0613p1.b(eVarB, str, pVarM, 0L, interfaceC0683j2, 0, 8);
                }
            }), c0691n, (i11 & 14) | 807075840 | ((i11 >> 3) & 112), 388);
            c0691n = c0691n;
        } else {
            if (i13 != 0) {
                pVar3 = androidx.compose.ui.m.f11532a;
            } else {
                pVar3 = pVar2;
            }
            p249u.e eVar3 = p249u.f.f37768a;
            androidx.compose.foundation.layout.W w10 = I.f9897a;
            AbstractC0581j.q(aVar2, pVar3, false, eVar3, I.b(0L, ((C0737u) c0691n.k(AbstractC0640v0.f10525a)).f11265a, c0691n, 13), null, null, null, null, androidx.compose.runtime.internal.b.b(c0691n, 1899012021, new p051dc.o() { // from class: androidx.compose.material3.DatePickerKt$YearPickerMenuButton$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((androidx.compose.foundation.layout.e0) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.foundation.layout.e0 e0Var, InterfaceC0683j interfaceC0683j2, int i14) {
                    String strL;
                    if ((i14 & 17) == 16) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    function2.invoke(interfaceC0683j2, 0);
                    float f10 = I.f9900e;
                    androidx.compose.ui.p pVarM = androidx.compose.ui.m.f11532a;
                    AbstractC0451b.d(interfaceC0683j2, androidx.compose.foundation.layout.j0.l(pVarM, f10));
                    androidx.compose.ui.graphics.vector.e eVarB = J.c.f2843g;
                    if (eVarB == null) {
                        androidx.compose.ui.graphics.vector.d dVar = new androidx.compose.ui.graphics.vector.d("Filled.ArrowDropDown", false);
                        EmptyList emptyList = androidx.compose.ui.graphics.vector.v.f11349a;
                        androidx.compose.ui.graphics.Y y6 = new androidx.compose.ui.graphics.Y(C0737u.f11260b);
                        ArrayList arrayList = new ArrayList(32);
                        arrayList.add(new androidx.compose.ui.graphics.vector.i(7.0f, 10.0f));
                        arrayList.add(new androidx.compose.ui.graphics.vector.l(5.0f, 5.0f));
                        arrayList.add(new androidx.compose.ui.graphics.vector.l(5.0f, -5.0f));
                        arrayList.add(androidx.compose.ui.graphics.vector.g.f11321a);
                        androidx.compose.ui.graphics.vector.d.a(dVar, arrayList, y6);
                        eVarB = dVar.b();
                        J.c.f2843g = eVarB;
                    }
                    if (z10) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        c0691n3.U(1071201785);
                        strL = AbstractC0581j.L(c0691n3, R.string.m3c_date_picker_switch_to_day_selection);
                        c0691n3.q(false);
                    } else {
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(1071201872);
                        strL = AbstractC0581j.L(c0691n4, R.string.m3c_date_picker_switch_to_year_selection);
                        c0691n4.q(false);
                    }
                    String str = strL;
                    float f11 = z10 ? 180.0f : 0.0f;
                    if (f11 != CropImageView.DEFAULT_ASPECT_RATIO) {
                        pVarM = androidx.compose.ui.graphics.C.m(pVarM, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, f11, null, false, 130815);
                    }
                    AbstractC0613p1.b(eVarB, str, pVarM, 0L, interfaceC0683j2, 0, 8);
                }
            }), c0691n, (i11 & 14) | 807075840 | ((i11 >> 3) & 112), 388);
            c0691n = c0691n;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DatePickerKt$YearPickerMenuButton$2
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
                    F0.m(aVar, z10, pVar3, function2, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }
}
