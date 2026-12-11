package androidx.compose.material3;

import android.content.res.Configuration;
import android.view.KeyEvent;
import androidx.compose.animation.AbstractC0398d;
import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.C0491q;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.AbstractC0463n;
import androidx.compose.foundation.layout.AbstractC0468t;
import androidx.compose.foundation.layout.C0455f;
import androidx.compose.foundation.text.AbstractC0498e;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0698q0;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.C0713x;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.ZIndexElement;
import androidx.compose.ui.focus.AbstractC0716a;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import androidx.compose.ui.platform.AbstractC0801d0;
import androidx.compose.ui.platform.AbstractC0825p0;
import com.iflytek.sparkchain.utils.DataUtil;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class C3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f9826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f9827e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f9829g;
    public static final List k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ArrayList f9832l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final float f9833m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f9824a = 101;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f9825b = 69;
    public static final float c = 36;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f9828f = 7;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f9830h = 74;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float f9831i = 48;
    public static final List j = kotlin.collections.t.b0(0, 5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55);

    static {
        float f10 = 24;
        f9826d = f10;
        f9827e = f10;
        f9829g = f10;
        List listB0 = kotlin.collections.t.b0(12, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11);
        k = listB0;
        ArrayList arrayList = new ArrayList(listB0.size());
        int size = listB0.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(Integer.valueOf((((Number) listB0.get(i3)).intValue() % 12) + 12));
        }
        f9832l = arrayList;
        f9833m = 12;
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [androidx.compose.material3.TimePickerKt$ClockDisplayNumbers$1, kotlin.jvm.internal.Lambda] */
    public static final void a(final D3 d10, final A3 a10, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-934561141);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.f(d10) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n.f(a10) ? 32 : 16;
        }
        if ((i10 & 19) == 18 && c0691n.z()) {
            c0691n.N();
        } else {
            C0663c.a(z3.f10598a.b(Q3.a((O3) c0691n.k(Q3.f9996a), p285y.d0.x)), androidx.compose.runtime.internal.b.b(c0691n, -477913269, new Function2() { // from class: androidx.compose.material3.TimePickerKt$ClockDisplayNumbers$1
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
                    D3 d11 = d10;
                    A3 a11 = a10;
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    c0691n3.U(693286680);
                    androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(AbstractC0460k.f8723a, androidx.compose.ui.b.f11024i, c0691n3);
                    c0691n3.U(-1323940314);
                    int i12 = c0691n3.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n3.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar);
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
                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n3), c0691n3, 2058660585);
                    float f10 = p285y.d0.w;
                    float f11 = p285y.d0.f38787u;
                    C3.h(androidx.compose.foundation.layout.j0.m(mVar, f10, f11), d11.d(), d11, 0, a11, c0691n3, 3078);
                    C3.o(androidx.compose.foundation.layout.j0.m(mVar, C3.f9827e, p285y.d0.f38785s), c0691n3, 6);
                    C3.h(androidx.compose.foundation.layout.j0.m(mVar, f10, f11), D3.j(d11.f9847h.k()), d11, 1, a11, c0691n3, 3078);
                    androidx.appcompat.widget.d1.A(c0691n3, false, true, false, false);
                }
            }), c0691n, 56);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TimePickerKt$ClockDisplayNumbers$2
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
                    C3.a(d10, a10, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.compose.material3.TimePickerKt$ClockFace$2, kotlin.jvm.internal.Lambda] */
    public static final void b(final D3 d10, final A3 a10, final boolean z10, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1525091100);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.f(d10) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n.f(a10) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n.g(z10) ? 256 : 128;
        }
        if ((i10 & 147) == 146 && c0691n.z()) {
            c0691n.N();
        } else {
            AbstractC0398d.j(d10.e() == 1 ? j : k, androidx.compose.ui.semantics.n.b(androidx.compose.foundation.layout.j0.l(AbstractC0446i.c(androidx.compose.ui.m.f11532a, a10.f9786a, p249u.f.f37768a), p285y.d0.f38771b), false, new Function1() { // from class: androidx.compose.material3.TimePickerKt$ClockFace$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.semantics.v) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                    kotlin.reflect.y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
                    ((androidx.compose.ui.semantics.k) vVar).d(androidx.compose.ui.semantics.r.f12145e, kotlin.m.f33901a);
                }
            }), AbstractC0374b.x(350, 0, null, 6), null, androidx.compose.runtime.internal.b.b(c0691n, 1628166511, new p051dc.o() { // from class: androidx.compose.material3.TimePickerKt$ClockFace$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((List<Integer>) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                /* JADX WARN: Type inference failed for: r12v3, types: [androidx.compose.material3.TimePickerKt$ClockFace$2$1, kotlin.jvm.internal.Lambda] */
                public final void invoke(final List<Integer> list, InterfaceC0683j interfaceC0683j2, int i11) {
                    androidx.compose.ui.p pVarL = androidx.compose.foundation.layout.j0.l(new ClockDialModifier(d10, z10), p285y.d0.f38771b);
                    final D3 d11 = d10;
                    final A3 a11 = a10;
                    float f10 = C3.f9824a;
                    androidx.compose.ui.p pVarF = androidx.compose.ui.draw.f.f(pVarL, new Function1() { // from class: androidx.compose.material3.TimePickerKt$drawSelector$1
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
                            androidx.compose.ui.node.D d12 = (androidx.compose.ui.node.D) cVar;
                            long jB = p000a.a.b(d12.k0(T.f.a(((T.f) d11.f9842b.getValue()).f4786a)), d12.k0(T.f.b(((T.f) d11.f9842b.getValue()).f4786a)));
                            float f11 = 2;
                            float fK0 = d12.k0(p285y.d0.f38775g) / f11;
                            long j2 = a11.f9787b;
                            G.e.Q(d12, C0737u.f11260b, fK0, jB, null, 0, 56);
                            d12.a();
                            G.e.Q(d12, j2, fK0, jB, null, 11, 56);
                            float fK1 = d12.k0(p285y.d0.f38776h);
                            long jF = F.c.f(jB, p000a.a.b(((float) Math.cos(((Number) d11.k.d()).floatValue())) * fK0, ((float) Math.sin(((Number) d11.k.d()).floatValue())) * fK0));
                            G.b bVar = d12.f11578a;
                            d12.z0(j2, com.bumptech.glide.d.E(bVar.c()), jF, fK1, (480 & 16) != 0 ? 0 : 0, 3);
                            G.e.Q(d12, j2, d12.k0(p285y.d0.f38773e) / f11, com.bumptech.glide.d.E(bVar.c()), null, 0, 120);
                            G.e.Q(d12, a11.f9789e, fK0, jB, null, 4, 56);
                        }
                    });
                    float f11 = C3.f9824a;
                    final A3 a12 = a10;
                    final D3 d12 = d10;
                    final boolean z11 = z10;
                    C3.m(pVarF, f11, androidx.compose.runtime.internal.b.b(interfaceC0683j2, -1385633737, new Function2() { // from class: androidx.compose.material3.TimePickerKt$ClockFace$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        /* JADX WARN: Type inference failed for: r0v3, types: [androidx.compose.material3.TimePickerKt$ClockFace$2$1$1, kotlin.jvm.internal.Lambda] */
                        public final void invoke(InterfaceC0683j interfaceC0683j3, int i12) {
                            if ((i12 & 3) == 2) {
                                C0691n c0691n2 = (C0691n) interfaceC0683j3;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            C0698q0 c0698q0F = androidx.compose.foundation.text.o.f(a12.f9790f, AbstractC0640v0.f10525a);
                            final List<Integer> list2 = list;
                            final D3 d13 = d12;
                            final boolean z12 = z11;
                            C0663c.a(c0698q0F, androidx.compose.runtime.internal.b.b(interfaceC0683j3, -2018362505, new Function2() { // from class: androidx.compose.material3.TimePickerKt.ClockFace.2.1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                /* JADX WARN: Type inference failed for: r10v11, types: [androidx.compose.material3.TimePickerKt$ClockFace$2$1$1$2, kotlin.jvm.internal.Lambda] */
                                public final void invoke(InterfaceC0683j interfaceC0683j4, int i13) {
                                    androidx.compose.ui.m mVar;
                                    if ((i13 & 3) == 2) {
                                        C0691n c0691n3 = (C0691n) interfaceC0683j4;
                                        if (c0691n3.z()) {
                                            c0691n3.N();
                                            return;
                                        }
                                    }
                                    C0691n c0691n4 = (C0691n) interfaceC0683j4;
                                    c0691n4.U(-504293055);
                                    int size = list2.size();
                                    D3 d14 = d13;
                                    List<Integer> list3 = list2;
                                    boolean z13 = z12;
                                    final int i14 = 0;
                                    while (true) {
                                        mVar = androidx.compose.ui.m.f11532a;
                                        if (i14 >= size) {
                                            break;
                                        }
                                        int iIntValue = (!d14.f9841a || d14.e() == 1) ? list3.get(i14).intValue() : list3.get(i14).intValue() % 12;
                                        c0691n4.U(-1916851139);
                                        boolean zD = c0691n4.d(i14);
                                        Object objJ = c0691n4.J();
                                        if (zD || objJ == C0681i.f10754a) {
                                            objJ = new Function1() { // from class: androidx.compose.material3.TimePickerKt$ClockFace$2$1$1$1$1$1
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
                                                    float f12 = i14;
                                                    kotlin.reflect.y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
                                                    androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12152n;
                                                    kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[7];
                                                    uVar.a(vVar, Float.valueOf(f12));
                                                }
                                            };
                                            c0691n4.d0(objJ);
                                        }
                                        c0691n4.q(false);
                                        C3.n(androidx.compose.ui.semantics.n.b(mVar, false, (Function1) objJ), d14, iIntValue, z13, c0691n4, 0);
                                        i14++;
                                    }
                                    c0691n4.q(false);
                                    if (d13.e() == 0 && d13.f9841a) {
                                        androidx.compose.ui.p pVarC = AbstractC0446i.c(androidx.compose.foundation.layout.j0.l(AbstractC0760q.k(mVar, LayoutId.InnerCircle), p285y.d0.f38771b), C0737u.f11262e, p249u.f.f37768a);
                                        float f12 = C3.f9825b;
                                        final D3 d15 = d13;
                                        final boolean z14 = z12;
                                        C3.m(pVarC, f12, androidx.compose.runtime.internal.b.b(c0691n4, -448649404, new Function2() { // from class: androidx.compose.material3.TimePickerKt.ClockFace.2.1.1.2
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                                return kotlin.m.f33901a;
                                            }

                                            public final void invoke(InterfaceC0683j interfaceC0683j5, int i15) {
                                                if ((i15 & 3) == 2) {
                                                    C0691n c0691n5 = (C0691n) interfaceC0683j5;
                                                    if (c0691n5.z()) {
                                                        c0691n5.N();
                                                        return;
                                                    }
                                                }
                                                int size2 = C3.f9832l.size();
                                                D3 d16 = d15;
                                                boolean z15 = z14;
                                                for (final int i16 = 0; i16 < size2; i16++) {
                                                    int iIntValue2 = ((Number) C3.f9832l.get(i16)).intValue();
                                                    C0691n c0691n6 = (C0691n) interfaceC0683j5;
                                                    c0691n6.U(-1469917176);
                                                    boolean zD2 = c0691n6.d(i16);
                                                    Object objJ2 = c0691n6.J();
                                                    if (zD2 || objJ2 == C0681i.f10754a) {
                                                        objJ2 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$ClockFace$2$1$1$2$1$1$1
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
                                                                float f13 = 12 + i16;
                                                                kotlin.reflect.y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
                                                                androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12152n;
                                                                kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[7];
                                                                uVar.a(vVar, Float.valueOf(f13));
                                                            }
                                                        };
                                                        c0691n6.d0(objJ2);
                                                    }
                                                    c0691n6.q(false);
                                                    C3.n(androidx.compose.ui.semantics.n.b(androidx.compose.ui.m.f11532a, false, (Function1) objJ2), d16, iIntValue2, z15, c0691n6, 0);
                                                }
                                            }
                                        }), c0691n4, 432, 0);
                                    }
                                }
                            }), interfaceC0683j3, 56);
                        }
                    }), interfaceC0683j2, 432, 0);
                }
            }), c0691n, 24576, 8);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TimePickerKt$ClockFace$3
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
                    C3.b(d10, a10, z10, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    public static final void c(final D3 d10, final A3 a10, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        boolean z10;
        boolean z11 = false;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(755539561);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.f(d10) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n.f(a10) ? 32 : 16;
        }
        if ((i10 & 19) == 18 && c0691n.z()) {
            c0691n.N();
        } else {
            C0455f c0455f = AbstractC0460k.f8726e;
            c0691n.U(-483455358);
            androidx.compose.ui.layout.H hA = AbstractC0468t.a(c0455f, androidx.compose.ui.b.f11025l, c0691n);
            c0691n.U(-1323940314);
            int i11 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            Function2 function2 = C0775g.f11722f;
            C0663c.R(c0691n, hA, function2);
            Function2 function3 = C0775g.f11721e;
            C0663c.R(c0691n, interfaceC0688l0M, function3);
            Function2 function4 = C0775g.f11723g;
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i11))) {
                androidx.appcompat.widget.d1.v(i11, c0691n, i11, function4);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL, c0691n, 0, 2058660585);
            a(d10, a10, c0691n, i10 & 126);
            c0691n.U(-552392411);
            if (d10.f9841a) {
                z10 = true;
            } else {
                androidx.compose.ui.p pVarQ = AbstractC0451b.q(mVar, CropImageView.DEFAULT_ASPECT_RATIO, f9833m, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 13);
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n);
                c0691n.U(-1323940314);
                int i12 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M2 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarQ);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hC, function2);
                C0663c.R(c0691n, interfaceC0688l0M2, function3);
                if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i12))) {
                    androidx.appcompat.widget.d1.v(i12, c0691n, i12, function4);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL2, c0691n, 0, 2058660585);
                int i13 = i10 << 3;
                d((i13 & 896) | (i13 & 112) | 6, a10, d10, c0691n, androidx.compose.foundation.layout.j0.m(mVar, p285y.d0.f38779m, p285y.d0.f38778l));
                z11 = false;
                z10 = true;
                androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
            }
            androidx.appcompat.widget.d1.A(c0691n, z11, z11, z10, z11);
            c0691n.q(z11);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TimePickerKt$HorizontalClockDisplay$2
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
                    C3.c(d10, a10, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    public static final void d(final int i3, final A3 a10, final D3 d10, InterfaceC0683j interfaceC0683j, final androidx.compose.ui.p pVar) {
        int i10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1261215927);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.f(pVar) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n.f(d10) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n.f(a10) ? 256 : 128;
        }
        if ((i10 & 147) == 146 && c0691n.z()) {
            c0691n.N();
        } else {
            c0691n.U(759555873);
            Object objJ = c0691n.J();
            if (objJ == C0681i.f10754a) {
                objJ = C0547c0.c;
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            androidx.compose.ui.graphics.W wA = J2.a(p285y.d0.k, c0691n);
            kotlin.jvm.internal.h.e(wA, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape");
            p249u.e eVar = (p249u.e) wA;
            float f10 = (float) 0.0d;
            f(pVar, d10, a10, (androidx.compose.ui.layout.H) objJ, p249u.e.b(eVar, null, new p249u.b(f10), new p249u.b(f10), null, 9), p249u.e.b(eVar, new p249u.b(f10), null, null, new p249u.b(f10), 6), c0691n, (i10 & 896) | (i10 & 14) | 3072 | (i10 & 112));
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TimePickerKt$HorizontalPeriodToggle$1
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
                    androidx.compose.ui.p pVar2 = pVar;
                    D3 d11 = d10;
                    C3.d(C0663c.V(i3 | 1), a10, d11, interfaceC0683j2, pVar2);
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x0068  */
    /* JADX WARN: Code duplicated, block: B:42:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:68:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:72:0x0102  */
    /* JADX WARN: Code duplicated, block: B:74:0x0110  */
    /* JADX WARN: Code duplicated, block: B:78:0x0145  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    public static final void e(final D3 d10, androidx.compose.ui.p pVar, A3 a10, final boolean z10, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        androidx.compose.ui.p pVar2;
        A3 a3C;
        int i12;
        int i13;
        androidx.compose.ui.m mVar;
        int i14;
        p051dc.a aVar;
        Function2 function2;
        final androidx.compose.ui.p pVar3;
        final A3 a11;
        C0699r0 c0699r0S;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(5079681);
        if ((i10 & 1) != 0) {
            i11 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i11 = (c0691n.f(d10) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        int i15 = i10 & 2;
        if (i15 == 0) {
            if ((i3 & 48) == 0) {
                pVar2 = pVar;
                i11 |= c0691n.f(pVar2) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i10 & 4) == 0) {
                    a3C = a10;
                    int i16 = c0691n.f(a3C) ? 256 : 128;
                    i11 |= i16;
                } else {
                    a3C = a10;
                }
                i11 |= i16;
            } else {
                a3C = a10;
            }
            if ((i10 & 8) != 0) {
                i11 |= 3072;
            } else if ((i3 & 3072) == 0) {
                if (c0691n.g(z10)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i11 |= i12;
            }
            if ((i11 & 1171) == 1170 || !c0691n.z()) {
                c0691n.P();
                i13 = i3 & 1;
                mVar = androidx.compose.ui.m.f11532a;
                if (i13 != 0 || c0691n.y()) {
                    if (i15 != 0) {
                        pVar2 = mVar;
                    }
                    if ((i10 & 4) != 0) {
                        i11 &= -897;
                        a3C = AbstractC0581j.C(c0691n);
                    }
                } else {
                    c0691n.N();
                    if ((i10 & 4) != 0) {
                        i11 &= -897;
                    }
                }
                androidx.compose.ui.p pVar4 = pVar2;
                c0691n.r();
                androidx.compose.ui.p pVarQ = AbstractC0451b.q(pVar4, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, f9826d, 7);
                androidx.compose.ui.h hVar = androidx.compose.ui.b.j;
                c0691n.U(693286680);
                androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(AbstractC0460k.f8723a, hVar, c0691n);
                c0691n.U(-1323940314);
                i14 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
                InterfaceC0776h.f11724n1.getClass();
                aVar = C0775g.f11719b;
                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarQ);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hA, C0775g.f11722f);
                C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
                function2 = C0775g.f11723g;
                if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i14))) {
                    androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
                }
                androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n), c0691n, 2058660585);
                int i17 = i11 & 14;
                int i18 = i11 >> 3;
                int i19 = i17 | (i18 & 112);
                c(d10, a3C, c0691n, i19);
                AbstractC0451b.d(c0691n, androidx.compose.foundation.layout.j0.o(mVar, c));
                b(d10, a3C, z10, c0691n, (i18 & 896) | i19);
                androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
                pVar3 = pVar4;
            } else {
                c0691n.N();
                pVar3 = pVar2;
            }
            a11 = a3C;
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TimePickerKt$HorizontalTimePicker$2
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
                        C3.e(d10, pVar3, a11, z10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 48;
        pVar2 = pVar;
        if ((i3 & 384) == 0) {
            if ((i10 & 4) == 0) {
                a3C = a10;
                if (c0691n.f(a3C)) {
                }
                i11 |= i16;
            } else {
                a3C = a10;
            }
            i11 |= i16;
        } else {
            a3C = a10;
        }
        if ((i10 & 8) != 0) {
            i11 |= 3072;
        } else if ((i3 & 3072) == 0) {
            if (c0691n.g(z10)) {
                i12 = 2048;
            } else {
                i12 = 1024;
            }
            i11 |= i12;
        }
        if ((i11 & 1171) == 1170) {
            c0691n.P();
            i13 = i3 & 1;
            mVar = androidx.compose.ui.m.f11532a;
            if (i13 != 0) {
                if (i15 != 0) {
                    pVar2 = mVar;
                }
                if ((i10 & 4) != 0) {
                    i11 &= -897;
                    a3C = AbstractC0581j.C(c0691n);
                }
            } else {
                if (i15 != 0) {
                    pVar2 = mVar;
                }
                if ((i10 & 4) != 0) {
                    i11 &= -897;
                    a3C = AbstractC0581j.C(c0691n);
                }
            }
            androidx.compose.ui.p pVar5 = pVar2;
            c0691n.r();
            androidx.compose.ui.p pVarQ2 = AbstractC0451b.q(pVar5, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, f9826d, 7);
            androidx.compose.ui.h hVar2 = androidx.compose.ui.b.j;
            c0691n.U(693286680);
            androidx.compose.ui.layout.H hA2 = androidx.compose.foundation.layout.d0.a(AbstractC0460k.f8723a, hVar2, c0691n);
            c0691n.U(-1323940314);
            i14 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M2 = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarQ2);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hA2, C0775g.f11722f);
            C0663c.R(c0691n, interfaceC0688l0M2, C0775g.f11721e);
            function2 = C0775g.f11723g;
            if (c0691n.f10797O) {
                androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
            } else {
                androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
            }
            androidx.appcompat.widget.d1.w(0, aVarL2, new androidx.compose.runtime.x0(c0691n), c0691n, 2058660585);
            int i110 = i11 & 14;
            int i111 = i11 >> 3;
            int i112 = i110 | (i111 & 112);
            c(d10, a3C, c0691n, i112);
            AbstractC0451b.d(c0691n, androidx.compose.foundation.layout.j0.o(mVar, c));
            b(d10, a3C, z10, c0691n, (i111 & 896) | i112);
            androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
            pVar3 = pVar5;
        } else {
            c0691n.P();
            i13 = i3 & 1;
            mVar = androidx.compose.ui.m.f11532a;
            if (i13 != 0) {
                if (i15 != 0) {
                    pVar2 = mVar;
                }
                if ((i10 & 4) != 0) {
                    i11 &= -897;
                    a3C = AbstractC0581j.C(c0691n);
                }
            } else {
                if (i15 != 0) {
                    pVar2 = mVar;
                }
                if ((i10 & 4) != 0) {
                    i11 &= -897;
                    a3C = AbstractC0581j.C(c0691n);
                }
            }
            androidx.compose.ui.p pVar6 = pVar2;
            c0691n.r();
            androidx.compose.ui.p pVarQ3 = AbstractC0451b.q(pVar6, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, f9826d, 7);
            androidx.compose.ui.h hVar3 = androidx.compose.ui.b.j;
            c0691n.U(693286680);
            androidx.compose.ui.layout.H hA3 = androidx.compose.foundation.layout.d0.a(AbstractC0460k.f8723a, hVar3, c0691n);
            c0691n.U(-1323940314);
            i14 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M3 = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL3 = AbstractC0760q.l(pVarQ3);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hA3, C0775g.f11722f);
            C0663c.R(c0691n, interfaceC0688l0M3, C0775g.f11721e);
            function2 = C0775g.f11723g;
            if (c0691n.f10797O) {
                androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
            } else {
                androidx.appcompat.widget.d1.v(i14, c0691n, i14, function2);
            }
            androidx.appcompat.widget.d1.w(0, aVarL3, new androidx.compose.runtime.x0(c0691n), c0691n, 2058660585);
            int i113 = i11 & 14;
            int i114 = i11 >> 3;
            int i115 = i113 | (i114 & 112);
            c(d10, a3C, c0691n, i115);
            AbstractC0451b.d(c0691n, androidx.compose.foundation.layout.j0.o(mVar, c));
            b(d10, a3C, z10, c0691n, (i114 & 896) | i115);
            androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
            pVar3 = pVar6;
        }
        a11 = a3C;
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TimePickerKt$HorizontalTimePicker$2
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
                    C3.e(d10, pVar3, a11, z10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }

    public static final void f(final androidx.compose.ui.p pVar, final D3 d10, final A3 a10, final androidx.compose.ui.layout.H h10, final androidx.compose.ui.graphics.W w, final androidx.compose.ui.graphics.W w3, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        androidx.compose.ui.graphics.W w10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1374241901);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.f(pVar) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n.f(d10) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n.f(a10) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i10 |= c0691n.f(h10) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            w10 = w;
            i10 |= c0691n.f(w10) ? 16384 : 8192;
        } else {
            w10 = w;
        }
        if ((196608 & i3) == 0) {
            i10 |= c0691n.f(w3) ? 131072 : DataUtil.SIZE_64K;
        }
        int i11 = i10;
        if ((74899 & i11) == 74898 && c0691n.z()) {
            c0691n.N();
        } else {
            C0491q c0491qA = AbstractC0446i.a(p285y.d0.f38781o, a10.f9788d);
            androidx.compose.ui.graphics.W wA = J2.a(p285y.d0.k, c0691n);
            kotlin.jvm.internal.h.e(wA, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape");
            p249u.e eVar = (p249u.e) wA;
            final String strL = AbstractC0581j.L(c0691n, R.string.m3c_time_picker_period_toggle_description);
            c0691n.U(-2008454294);
            boolean zF = c0691n.f(strL);
            Object objJ = c0691n.J();
            androidx.compose.runtime.T t3 = C0681i.f10754a;
            if (zF || objJ == t3) {
                objJ = new Function1() { // from class: androidx.compose.material3.TimePickerKt$PeriodToggleImpl$1$1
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
                        androidx.compose.ui.semantics.t.s(vVar);
                        androidx.compose.ui.semantics.t.k(vVar, strL);
                    }
                };
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            androidx.compose.ui.p pVarF0 = androidx.compose.foundation.selection.a.b(androidx.compose.ui.semantics.n.b(pVar, false, (Function1) objJ)).f0(new BorderModifierNodeElement(c0491qA.f9153a, c0491qA.f9154b, eVar));
            c0691n.U(-1323940314);
            int i12 = c0691n.f10798P;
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
            C0663c.R(c0691n, h10, C0775g.f11722f);
            C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
            Function2 function2 = C0775g.f11723g;
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i12))) {
                androidx.appcompat.widget.d1.v(i12, c0691n, i12, function2);
            }
            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n), c0691n, 2058660585);
            boolean z10 = !((Boolean) d10.f9844e.getValue()).booleanValue();
            c0691n.U(1654477599);
            int i13 = i11 & 112;
            boolean z11 = i13 == 32;
            Object objJ2 = c0691n.J();
            if (z11 || objJ2 == t3) {
                objJ2 = new p051dc.a() { // from class: androidx.compose.material3.TimePickerKt$PeriodToggleImpl$2$1$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m265invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m265invoke() {
                        d10.f9844e.setValue(Boolean.FALSE);
                    }
                };
                c0691n.d0(objJ2);
            }
            c0691n.q(false);
            int i14 = (i11 << 3) & 7168;
            i(z10, w10, (p051dc.a) objJ2, a10, AbstractC0636u0.f10508a, c0691n, ((i11 >> 9) & 112) | 24576 | i14);
            AbstractC0451b.d(c0691n, AbstractC0446i.c(AbstractC0760q.k(androidx.compose.ui.m.f11532a, "Spacer").f0(new ZIndexElement(2.0f)).f0(androidx.compose.foundation.layout.j0.c), a10.f9788d, androidx.compose.ui.graphics.C.f11108a));
            boolean zBooleanValue = ((Boolean) d10.f9844e.getValue()).booleanValue();
            c0691n.U(1654478145);
            boolean z12 = i13 == 32;
            Object objJ3 = c0691n.J();
            if (z12 || objJ3 == t3) {
                objJ3 = new p051dc.a() { // from class: androidx.compose.material3.TimePickerKt$PeriodToggleImpl$2$2$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m266invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m266invoke() {
                        d10.f9844e.setValue(Boolean.TRUE);
                    }
                };
                c0691n.d0(objJ3);
            }
            c0691n.q(false);
            i(zBooleanValue, w3, (p051dc.a) objJ3, a10, AbstractC0636u0.f10509b, c0691n, ((i11 >> 12) & 112) | 24576 | i14);
            androidx.appcompat.widget.d1.z(c0691n, false, true, false);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TimePickerKt$PeriodToggleImpl$3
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
                    C3.f(pVar, d10, a10, h10, w, w3, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x015d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0193  */
    /* JADX WARN: Code duplicated, block: B:62:0x0197  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:71:0x01da  */
    /* JADX WARN: Type inference failed for: r8v7, types: [androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1, kotlin.jvm.internal.Lambda] */
    public static final void g(final int i3, final A3 a10, final D3 d10, InterfaceC0683j interfaceC0683j, final androidx.compose.ui.p pVar) {
        int i10;
        int i11;
        boolean z10;
        boolean z11;
        int i12;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-475657989);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.f(pVar) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n.f(a10) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n.f(d10) ? 256 : 128;
        }
        int i13 = i10;
        if ((i13 & 147) == 146 && c0691n.z()) {
            c0691n.N();
        } else {
            Object[] objArr = new Object[0];
            X1.b bVar = androidx.compose.ui.text.input.w.f12343d;
            c0691n.U(565122579);
            int i14 = i13 & 896;
            boolean z12 = i14 == 256;
            Object objJ = c0691n.J();
            androidx.compose.runtime.T t3 = C0681i.f10754a;
            if (z12 || objJ == t3) {
                objJ = new p051dc.a() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$hourValue$2$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final InterfaceC0662b0 invoke() {
                        return C0663c.J(new androidx.compose.ui.text.input.w(AbstractC0536a.a(d10.d(), 6), 0L, 6), androidx.compose.runtime.T.f10671f);
                    }
                };
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            final InterfaceC0662b0 interfaceC0662b0C = androidx.compose.runtime.saveable.a.c(objArr, bVar, (p051dc.a) objJ, c0691n);
            Object[] objArr2 = new Object[0];
            c0691n.U(565122759);
            boolean z13 = i14 == 256;
            Object objJ2 = c0691n.J();
            if (z13 || objJ2 == t3) {
                objJ2 = new p051dc.a() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$minuteValue$2$1
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public final InterfaceC0662b0 invoke() {
                        return C0663c.J(new androidx.compose.ui.text.input.w(AbstractC0536a.a(D3.j(d10.f9847h.k()), 6), 0L, 6), androidx.compose.runtime.T.f10671f);
                    }
                };
                c0691n.d0(objJ2);
            }
            c0691n.q(false);
            final InterfaceC0662b0 interfaceC0662b0C2 = androidx.compose.runtime.saveable.a.c(objArr2, bVar, (p051dc.a) objJ2, c0691n);
            androidx.compose.ui.p pVarQ = AbstractC0451b.q(pVar, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, f9829g, 7);
            androidx.compose.ui.h hVar = androidx.compose.ui.b.f11024i;
            c0691n.U(693286680);
            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(AbstractC0460k.f8723a, hVar, c0691n);
            c0691n.U(-1323940314);
            int i15 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarQ);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            Function2 function2 = C0775g.f11722f;
            C0663c.R(c0691n, hA, function2);
            Function2 function3 = C0775g.f11721e;
            C0663c.R(c0691n, interfaceC0688l0M, function3);
            Function2 function4 = C0775g.f11723g;
            if (c0691n.f10797O) {
                i11 = i13;
            } else {
                i11 = i13;
                if (!kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i15))) {
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL, c0691n, 0, 2058660585);
                C0663c.a(z3.f10598a.b(androidx.compose.ui.text.B.a(Q3.a((O3) c0691n.k(Q3.f9996a), p285y.c0.f38759f), a10.f9795m, 0L, null, null, 0L, 0L, null, 16744446)), androidx.compose.runtime.internal.b.b(c0691n, 1306700887, new Function2() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i16) {
                        if ((i16 & 3) == 2) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        c0691n3.U(-1645133303);
                        boolean zF = c0691n3.f(interfaceC0662b0C) | c0691n3.f(d10);
                        final D3 d11 = d10;
                        final InterfaceC0662b0 interfaceC0662b0 = interfaceC0662b0C;
                        Object objJ3 = c0691n3.J();
                        androidx.compose.runtime.T t8 = C0681i.f10754a;
                        if (zF || objJ3 == t8) {
                            objJ3 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    return m267invokeZmokQxo(((J.b) obj).f2837a);
                                }

                                /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                                public final Boolean m267invokeZmokQxo(KeyEvent keyEvent) {
                                    int unicodeChar = keyEvent.getUnicodeChar();
                                    if (48 <= unicodeChar && unicodeChar < 58) {
                                        InterfaceC0662b0 interfaceC0662b1 = interfaceC0662b0;
                                        float f10 = C3.f9824a;
                                        long j2 = ((androidx.compose.ui.text.input.w) interfaceC0662b1.getValue()).f12345b;
                                        int i17 = androidx.compose.ui.text.A.c;
                                        if (((int) (j2 >> 32)) == 2 && ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a.length() == 2) {
                                            d11.h(1);
                                        }
                                    }
                                    return Boolean.FALSE;
                                }
                            };
                            c0691n3.d0(objJ3);
                        }
                        c0691n3.q(false);
                        androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
                        androidx.compose.ui.p pVarA = androidx.compose.ui.input.key.a.a(mVar, (Function1) objJ3);
                        InterfaceC0662b0 interfaceC0662b1 = interfaceC0662b0C;
                        float f10 = C3.f9824a;
                        androidx.compose.ui.text.input.w wVar = (androidx.compose.ui.text.input.w) interfaceC0662b1.getValue();
                        c0691n3.U(-1645132823);
                        boolean zF2 = c0691n3.f(d10) | c0691n3.f(interfaceC0662b0C);
                        final D3 d12 = d10;
                        final InterfaceC0662b0 interfaceC0662b2 = interfaceC0662b0C;
                        Object objJ4 = c0691n3.J();
                        if (zF2 || objJ4 == t8) {
                            objJ4 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar2) {
                                    D3 d13 = d12;
                                    InterfaceC0662b0 interfaceC0662b3 = interfaceC0662b2;
                                    float f11 = C3.f9824a;
                                    androidx.compose.ui.text.input.w wVar3 = (androidx.compose.ui.text.input.w) interfaceC0662b3.getValue();
                                    int i17 = d12.f9841a ? 23 : 12;
                                    final InterfaceC0662b0 interfaceC0662b4 = interfaceC0662b2;
                                    C3.q(0, d13, wVar2, wVar3, i17, new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$2$1.1
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((androidx.compose.ui.text.input.w) obj);
                                            return kotlin.m.f33901a;
                                        }

                                        public final void invoke(androidx.compose.ui.text.input.w wVar4) {
                                            InterfaceC0662b0 interfaceC0662b5 = interfaceC0662b4;
                                            float f12 = C3.f9824a;
                                            interfaceC0662b5.setValue(wVar4);
                                        }
                                    });
                                }
                            };
                            c0691n3.d0(objJ4);
                        }
                        Function1 function1 = (Function1) objJ4;
                        c0691n3.q(false);
                        D3 d13 = d10;
                        androidx.compose.foundation.text.w wVar2 = new androidx.compose.foundation.text.w(0, 3, 6, 19, false);
                        c0691n3.U(-1645132161);
                        boolean zF3 = c0691n3.f(d10);
                        final D3 d14 = d10;
                        Object objJ5 = c0691n3.J();
                        if (zF3 || objJ5 == t8) {
                            objJ5 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$3$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.foundation.text.u) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.foundation.text.u uVar) {
                                    d14.h(1);
                                }
                            };
                            c0691n3.d0(objJ5);
                        }
                        c0691n3.q(false);
                        C3.p(pVarA, wVar, function1, d13, 0, wVar2, new androidx.compose.foundation.text.v((Function1) objJ5, null, 59), a10, c0691n3, 24576, 0);
                        C3.o(androidx.compose.foundation.layout.j0.m(mVar, C3.f9827e, p285y.c0.f38755a), c0691n3, 6);
                        c0691n3.U(-1645131867);
                        boolean zF4 = c0691n3.f(interfaceC0662b0C2) | c0691n3.f(d10);
                        final D3 d15 = d10;
                        final InterfaceC0662b0 interfaceC0662b3 = interfaceC0662b0C2;
                        Object objJ6 = c0691n3.J();
                        if (zF4 || objJ6 == t8) {
                            objJ6 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* synthetic */ Object invoke(Object obj) {
                                    return m268invokeZmokQxo(((J.b) obj).f2837a);
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x001d  */
                                /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                                public final Boolean m268invokeZmokQxo(KeyEvent keyEvent) {
                                    boolean z14;
                                    if (keyEvent.getUnicodeChar() == 0) {
                                        InterfaceC0662b0 interfaceC0662b4 = interfaceC0662b3;
                                        float f11 = C3.f9824a;
                                        long j2 = ((androidx.compose.ui.text.input.w) interfaceC0662b4.getValue()).f12345b;
                                        int i17 = androidx.compose.ui.text.A.c;
                                        if (((int) (j2 >> 32)) == 0) {
                                            z14 = true;
                                        } else {
                                            z14 = false;
                                        }
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        d15.h(0);
                                    }
                                    return Boolean.valueOf(z14);
                                }
                            };
                            c0691n3.d0(objJ6);
                        }
                        c0691n3.q(false);
                        androidx.compose.ui.p pVarB = androidx.compose.ui.input.key.a.b(mVar, (Function1) objJ6);
                        androidx.compose.ui.text.input.w wVar3 = (androidx.compose.ui.text.input.w) interfaceC0662b0C2.getValue();
                        c0691n3.U(-1645131419);
                        boolean zF5 = c0691n3.f(d10) | c0691n3.f(interfaceC0662b0C2);
                        final D3 d16 = d10;
                        final InterfaceC0662b0 interfaceC0662b4 = interfaceC0662b0C2;
                        Object objJ7 = c0691n3.J();
                        if (zF5 || objJ7 == t8) {
                            objJ7 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.ui.text.input.w) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.ui.text.input.w wVar4) {
                                    D3 d17 = d16;
                                    InterfaceC0662b0 interfaceC0662b5 = interfaceC0662b4;
                                    float f11 = C3.f9824a;
                                    androidx.compose.ui.text.input.w wVar5 = (androidx.compose.ui.text.input.w) interfaceC0662b5.getValue();
                                    final InterfaceC0662b0 interfaceC0662b6 = interfaceC0662b4;
                                    C3.q(1, d17, wVar4, wVar5, 59, new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$5$1.1
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            invoke((androidx.compose.ui.text.input.w) obj);
                                            return kotlin.m.f33901a;
                                        }

                                        public final void invoke(androidx.compose.ui.text.input.w wVar6) {
                                            InterfaceC0662b0 interfaceC0662b7 = interfaceC0662b6;
                                            float f12 = C3.f9824a;
                                            interfaceC0662b7.setValue(wVar6);
                                        }
                                    });
                                }
                            };
                            c0691n3.d0(objJ7);
                        }
                        Function1 function5 = (Function1) objJ7;
                        c0691n3.q(false);
                        D3 d17 = d10;
                        androidx.compose.foundation.text.w wVar4 = new androidx.compose.foundation.text.w(0, 3, 7, 19, false);
                        c0691n3.U(-1645130777);
                        boolean zF6 = c0691n3.f(d10);
                        final D3 d18 = d10;
                        Object objJ8 = c0691n3.J();
                        if (zF6 || objJ8 == t8) {
                            objJ8 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$6$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((androidx.compose.foundation.text.u) obj);
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(androidx.compose.foundation.text.u uVar) {
                                    d18.h(1);
                                }
                            };
                            c0691n3.d0(objJ8);
                        }
                        c0691n3.q(false);
                        C3.p(pVarB, wVar3, function5, d17, 1, wVar4, new androidx.compose.foundation.text.v((Function1) objJ8, null, 59), a10, c0691n3, 24576, 0);
                    }
                }), c0691n, 56);
                c0691n.U(565126032);
                if (d10.f9841a) {
                    z10 = true;
                    z11 = false;
                } else {
                    androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
                    androidx.compose.ui.p pVarQ2 = AbstractC0451b.q(mVar, f9833m, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 14);
                    c0691n.U(733328855);
                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n);
                    c0691n.U(-1323940314);
                    i12 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M2 = c0691n.m();
                    androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarQ2);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    C0663c.R(c0691n, hC, function2);
                    C0663c.R(c0691n, interfaceC0688l0M2, function3);
                    if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i12))) {
                        androidx.appcompat.widget.d1.v(i12, c0691n, i12, function4);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL2, c0691n, 0, 2058660585);
                    k(((i11 >> 3) & 112) | 6 | ((i11 << 3) & 896), a10, d10, c0691n, androidx.compose.foundation.layout.j0.m(mVar, p285y.c0.f38756b, p285y.c0.f38755a));
                    z10 = true;
                    z11 = false;
                    androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
                }
                androidx.appcompat.widget.d1.A(c0691n, z11, z11, z10, z11);
                c0691n.q(z11);
            }
            androidx.appcompat.widget.d1.v(i15, c0691n, i15, function4);
            androidx.appcompat.widget.d1.y(c0691n, aVarL, c0691n, 0, 2058660585);
            C0663c.a(z3.f10598a.b(androidx.compose.ui.text.B.a(Q3.a((O3) c0691n.k(Q3.f9996a), p285y.c0.f38759f), a10.f9795m, 0L, null, null, 0L, 0L, null, 16744446)), androidx.compose.runtime.internal.b.b(c0691n, 1306700887, new Function2() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i16) {
                    if ((i16 & 3) == 2) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    c0691n3.U(-1645133303);
                    boolean zF = c0691n3.f(interfaceC0662b0C) | c0691n3.f(d10);
                    final D3 d11 = d10;
                    final InterfaceC0662b0 interfaceC0662b0 = interfaceC0662b0C;
                    Object objJ3 = c0691n3.J();
                    androidx.compose.runtime.T t8 = C0681i.f10754a;
                    if (zF || objJ3 == t8) {
                        objJ3 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return m267invokeZmokQxo(((J.b) obj).f2837a);
                            }

                            /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                            public final Boolean m267invokeZmokQxo(KeyEvent keyEvent) {
                                int unicodeChar = keyEvent.getUnicodeChar();
                                if (48 <= unicodeChar && unicodeChar < 58) {
                                    InterfaceC0662b0 interfaceC0662b1 = interfaceC0662b0;
                                    float f10 = C3.f9824a;
                                    long j2 = ((androidx.compose.ui.text.input.w) interfaceC0662b1.getValue()).f12345b;
                                    int i17 = androidx.compose.ui.text.A.c;
                                    if (((int) (j2 >> 32)) == 2 && ((androidx.compose.ui.text.input.w) interfaceC0662b0.getValue()).f12344a.f12237a.length() == 2) {
                                        d11.h(1);
                                    }
                                }
                                return Boolean.FALSE;
                            }
                        };
                        c0691n3.d0(objJ3);
                    }
                    c0691n3.q(false);
                    androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                    androidx.compose.ui.p pVarA = androidx.compose.ui.input.key.a.a(mVar2, (Function1) objJ3);
                    InterfaceC0662b0 interfaceC0662b1 = interfaceC0662b0C;
                    float f10 = C3.f9824a;
                    androidx.compose.ui.text.input.w wVar = (androidx.compose.ui.text.input.w) interfaceC0662b1.getValue();
                    c0691n3.U(-1645132823);
                    boolean zF2 = c0691n3.f(d10) | c0691n3.f(interfaceC0662b0C);
                    final D3 d12 = d10;
                    final InterfaceC0662b0 interfaceC0662b2 = interfaceC0662b0C;
                    Object objJ4 = c0691n3.J();
                    if (zF2 || objJ4 == t8) {
                        objJ4 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar2) {
                                D3 d13 = d12;
                                InterfaceC0662b0 interfaceC0662b3 = interfaceC0662b2;
                                float f11 = C3.f9824a;
                                androidx.compose.ui.text.input.w wVar3 = (androidx.compose.ui.text.input.w) interfaceC0662b3.getValue();
                                int i17 = d12.f9841a ? 23 : 12;
                                final InterfaceC0662b0 interfaceC0662b4 = interfaceC0662b2;
                                C3.q(0, d13, wVar2, wVar3, i17, new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$2$1.1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.input.w) obj);
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(androidx.compose.ui.text.input.w wVar4) {
                                        InterfaceC0662b0 interfaceC0662b5 = interfaceC0662b4;
                                        float f12 = C3.f9824a;
                                        interfaceC0662b5.setValue(wVar4);
                                    }
                                });
                            }
                        };
                        c0691n3.d0(objJ4);
                    }
                    Function1 function1 = (Function1) objJ4;
                    c0691n3.q(false);
                    D3 d13 = d10;
                    androidx.compose.foundation.text.w wVar2 = new androidx.compose.foundation.text.w(0, 3, 6, 19, false);
                    c0691n3.U(-1645132161);
                    boolean zF3 = c0691n3.f(d10);
                    final D3 d14 = d10;
                    Object objJ5 = c0691n3.J();
                    if (zF3 || objJ5 == t8) {
                        objJ5 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$3$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.foundation.text.u) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.foundation.text.u uVar) {
                                d14.h(1);
                            }
                        };
                        c0691n3.d0(objJ5);
                    }
                    c0691n3.q(false);
                    C3.p(pVarA, wVar, function1, d13, 0, wVar2, new androidx.compose.foundation.text.v((Function1) objJ5, null, 59), a10, c0691n3, 24576, 0);
                    C3.o(androidx.compose.foundation.layout.j0.m(mVar2, C3.f9827e, p285y.c0.f38755a), c0691n3, 6);
                    c0691n3.U(-1645131867);
                    boolean zF4 = c0691n3.f(interfaceC0662b0C2) | c0691n3.f(d10);
                    final D3 d15 = d10;
                    final InterfaceC0662b0 interfaceC0662b3 = interfaceC0662b0C2;
                    Object objJ6 = c0691n3.J();
                    if (zF4 || objJ6 == t8) {
                        objJ6 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* synthetic */ Object invoke(Object obj) {
                                return m268invokeZmokQxo(((J.b) obj).f2837a);
                            }

                            /* JADX WARN: Code duplicated, block: B:7:0x001d  */
                            /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                            public final Boolean m268invokeZmokQxo(KeyEvent keyEvent) {
                                boolean z14;
                                if (keyEvent.getUnicodeChar() == 0) {
                                    InterfaceC0662b0 interfaceC0662b4 = interfaceC0662b3;
                                    float f11 = C3.f9824a;
                                    long j2 = ((androidx.compose.ui.text.input.w) interfaceC0662b4.getValue()).f12345b;
                                    int i17 = androidx.compose.ui.text.A.c;
                                    if (((int) (j2 >> 32)) == 0) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    d15.h(0);
                                }
                                return Boolean.valueOf(z14);
                            }
                        };
                        c0691n3.d0(objJ6);
                    }
                    c0691n3.q(false);
                    androidx.compose.ui.p pVarB = androidx.compose.ui.input.key.a.b(mVar2, (Function1) objJ6);
                    androidx.compose.ui.text.input.w wVar3 = (androidx.compose.ui.text.input.w) interfaceC0662b0C2.getValue();
                    c0691n3.U(-1645131419);
                    boolean zF5 = c0691n3.f(d10) | c0691n3.f(interfaceC0662b0C2);
                    final D3 d16 = d10;
                    final InterfaceC0662b0 interfaceC0662b4 = interfaceC0662b0C2;
                    Object objJ7 = c0691n3.J();
                    if (zF5 || objJ7 == t8) {
                        objJ7 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.text.input.w) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.text.input.w wVar4) {
                                D3 d17 = d16;
                                InterfaceC0662b0 interfaceC0662b5 = interfaceC0662b4;
                                float f11 = C3.f9824a;
                                androidx.compose.ui.text.input.w wVar5 = (androidx.compose.ui.text.input.w) interfaceC0662b5.getValue();
                                final InterfaceC0662b0 interfaceC0662b6 = interfaceC0662b4;
                                C3.q(1, d17, wVar4, wVar5, 59, new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$5$1.1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((androidx.compose.ui.text.input.w) obj);
                                        return kotlin.m.f33901a;
                                    }

                                    public final void invoke(androidx.compose.ui.text.input.w wVar6) {
                                        InterfaceC0662b0 interfaceC0662b7 = interfaceC0662b6;
                                        float f12 = C3.f9824a;
                                        interfaceC0662b7.setValue(wVar6);
                                    }
                                });
                            }
                        };
                        c0691n3.d0(objJ7);
                    }
                    Function1 function5 = (Function1) objJ7;
                    c0691n3.q(false);
                    D3 d17 = d10;
                    androidx.compose.foundation.text.w wVar4 = new androidx.compose.foundation.text.w(0, 3, 7, 19, false);
                    c0691n3.U(-1645130777);
                    boolean zF6 = c0691n3.f(d10);
                    final D3 d18 = d10;
                    Object objJ8 = c0691n3.J();
                    if (zF6 || objJ8 == t8) {
                        objJ8 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$6$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.foundation.text.u) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.foundation.text.u uVar) {
                                d18.h(1);
                            }
                        };
                        c0691n3.d0(objJ8);
                    }
                    c0691n3.q(false);
                    C3.p(pVarB, wVar3, function5, d17, 1, wVar4, new androidx.compose.foundation.text.v((Function1) objJ8, null, 59), a10, c0691n3, 24576, 0);
                }
            }), c0691n, 56);
            c0691n.U(565126032);
            if (d10.f9841a) {
                androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                androidx.compose.ui.p pVarQ3 = AbstractC0451b.q(mVar2, f9833m, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 14);
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC2 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n);
                c0691n.U(-1323940314);
                i12 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M3 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL3 = AbstractC0760q.l(pVarQ3);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hC2, function2);
                C0663c.R(c0691n, interfaceC0688l0M3, function3);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i12, c0691n, i12, function4);
                } else {
                    androidx.appcompat.widget.d1.v(i12, c0691n, i12, function4);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL3, c0691n, 0, 2058660585);
                k(((i11 >> 3) & 112) | 6 | ((i11 << 3) & 896), a10, d10, c0691n, androidx.compose.foundation.layout.j0.m(mVar2, p285y.c0.f38756b, p285y.c0.f38755a));
                z10 = true;
                z11 = false;
                androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
            } else {
                z10 = true;
                z11 = false;
            }
            androidx.appcompat.widget.d1.A(c0691n, z11, z11, z10, z11);
            c0691n.q(z11);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i16) {
                    androidx.compose.ui.p pVar2 = pVar;
                    C3.g(C0663c.V(i3 | 1), a10, d10, interfaceC0683j2, pVar2);
                }
            };
        }
    }

    /* JADX WARN: Type inference failed for: r2v13, types: [androidx.compose.material3.TimePickerKt$TimeSelector$3, kotlin.jvm.internal.Lambda] */
    public static final void h(final androidx.compose.ui.p pVar, final int i3, final D3 d10, final int i10, final A3 a10, InterfaceC0683j interfaceC0683j, final int i11) {
        int i12;
        final int i13;
        C0691n c0691n;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(21099367);
        if ((i11 & 6) == 0) {
            i12 = (c0691n2.f(pVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 = i3;
            i12 |= c0691n2.d(i13) ? 32 : 16;
        } else {
            i13 = i3;
        }
        if ((i11 & 384) == 0) {
            i12 |= c0691n2.f(d10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c0691n2.d(i10) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c0691n2.f(a10) ? 16384 : 8192;
        }
        if ((i12 & 9363) == 9362 && c0691n2.z()) {
            c0691n2.N();
            c0691n = c0691n2;
        } else {
            boolean z10 = d10.e() == i10;
            final String strL = AbstractC0581j.L(c0691n2, i10 == 0 ? R.string.m3c_time_picker_hour_selection : R.string.m3c_time_picker_minute_selection);
            long j2 = z10 ? a10.k : a10.f9794l;
            long j3 = z10 ? a10.f9795m : a10.f9796n;
            Object objJ = androidx.appcompat.widget.d1.j(c0691n2, 773894976, -492369756);
            Object obj = C0681i.f10754a;
            if (objJ == obj) {
                objJ = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
            }
            c0691n2.q(false);
            final kotlinx.coroutines.internal.e eVar = ((C0713x) objJ).f10992a;
            c0691n2.q(false);
            c0691n2.U(-633372797);
            boolean zF = c0691n2.f(strL);
            Object objJ2 = c0691n2.J();
            if (zF || objJ2 == obj) {
                objJ2 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimeSelector$1$1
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
                        androidx.compose.ui.semantics.t.p(vVar, 3);
                        androidx.compose.ui.semantics.t.k(vVar, strL);
                    }
                };
                c0691n2.d0(objJ2);
            }
            c0691n2.q(false);
            androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(pVar, true, (Function1) objJ2);
            androidx.compose.ui.graphics.W wA = J2.a(p285y.d0.f38788v, c0691n2);
            c0691n2.U(-633372653);
            boolean zH = ((i12 & 7168) == 2048) | ((i12 & 896) == 256) | c0691n2.h(eVar);
            Object objJ3 = c0691n2.J();
            if (zH || objJ3 == obj) {
                objJ3 = new p051dc.a() { // from class: androidx.compose.material3.TimePickerKt$TimeSelector$2$1

                    /* JADX INFO: renamed from: androidx.compose.material3.TimePickerKt$TimeSelector$2$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                    @Wb.c(c = "androidx.compose.material3.TimePickerKt$TimeSelector$2$1$1", f = "TimePicker.kt", l = {1218}, m = "invokeSuspend")
                    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                        final /* synthetic */ D3 $state;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(D3 d10, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$state = d10;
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
                                D3 d10 = this.$state;
                                this.label = 1;
                                if (d10.a(this) == coroutineSingletons) {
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
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m269invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m269invoke() {
                        if (i10 == d10.e()) {
                            return;
                        }
                        d10.h(i10);
                        kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(d10, null), 3);
                    }
                };
                c0691n2.d0(objJ3);
            }
            c0691n2.q(false);
            final long j9 = j3;
            c0691n = c0691n2;
            AbstractC0550c3.b(z10, (p051dc.a) objJ3, pVarB, false, wA, j2, 0L, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, null, androidx.compose.runtime.internal.b.b(c0691n2, -1338709103, new Function2() { // from class: androidx.compose.material3.TimePickerKt$TimeSelector$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i14) {
                    if ((i14 & 3) == 2) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    final String strS = C3.s(i10, d10.f9841a, i13, interfaceC0683j2);
                    androidx.compose.ui.i iVar = androidx.compose.ui.b.f11019d;
                    int i15 = i13;
                    long j10 = j9;
                    C0691n c0691n4 = (C0691n) interfaceC0683j2;
                    c0691n4.U(733328855);
                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n4);
                    c0691n4.U(-1323940314);
                    int i16 = c0691n4.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M = c0691n4.m();
                    InterfaceC0776h.f11724n1.getClass();
                    p051dc.a aVar = C0775g.f11719b;
                    androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
                    androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar);
                    c0691n4.X();
                    if (c0691n4.f10797O) {
                        c0691n4.l(aVar);
                    } else {
                        c0691n4.g0();
                    }
                    C0663c.R(c0691n4, hC, C0775g.f11722f);
                    C0663c.R(c0691n4, interfaceC0688l0M, C0775g.f11721e);
                    Function2 function2 = C0775g.f11723g;
                    if (c0691n4.f10797O || !kotlin.jvm.internal.h.b(c0691n4.J(), Integer.valueOf(i16))) {
                        androidx.appcompat.widget.d1.v(i16, c0691n4, i16, function2);
                    }
                    androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n4), c0691n4, 2058660585);
                    c0691n4.U(992582240);
                    boolean zF2 = c0691n4.f(strS);
                    Object objJ4 = c0691n4.J();
                    if (zF2 || objJ4 == C0681i.f10754a) {
                        objJ4 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimeSelector$3$1$1$1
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
                                androidx.compose.ui.semantics.t.k(vVar, strS);
                            }
                        };
                        c0691n4.d0(objJ4);
                    }
                    c0691n4.q(false);
                    z3.b(AbstractC0536a.a(i15, 6), androidx.compose.ui.semantics.n.b(mVar, false, (Function1) objJ4), j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0691n4, 0, 0, 131064);
                    androidx.appcompat.widget.d1.A(c0691n4, false, true, false, false);
                }
            }), c0691n, 0, 1992);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TimePickerKt$TimeSelector$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i14) {
                    C3.h(pVar, i3, d10, i10, a10, interfaceC0683j2, C0663c.V(i11 | 1));
                }
            };
        }
    }

    public static final void i(final boolean z10, final androidx.compose.ui.graphics.W w, final p051dc.a aVar, final A3 a10, final p051dc.o oVar, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        androidx.compose.ui.graphics.W w3;
        p051dc.a aVar2;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1937408098);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.g(z10) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            w3 = w;
            i10 |= c0691n.f(w3) ? 32 : 16;
        } else {
            w3 = w;
        }
        if ((i3 & 384) == 0) {
            aVar2 = aVar;
            i10 |= c0691n.h(aVar2) ? 256 : 128;
        } else {
            aVar2 = aVar;
        }
        if ((i3 & 3072) == 0) {
            i10 |= c0691n.f(a10) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i10 |= c0691n.h(oVar) ? 16384 : 8192;
        }
        if ((i10 & 9363) == 9362 && c0691n.z()) {
            c0691n.N();
        } else {
            long j2 = z10 ? a10.f9793i : a10.j;
            long j3 = z10 ? a10.f9791g : a10.f9792h;
            androidx.compose.ui.p pVarF0 = new ZIndexElement(z10 ? CropImageView.DEFAULT_ASPECT_RATIO : 1.0f).f0(androidx.compose.foundation.layout.j0.c);
            c0691n.U(526522672);
            boolean z11 = (i10 & 14) == 4;
            Object objJ = c0691n.J();
            if (z11 || objJ == C0681i.f10754a) {
                objJ = new Function1() { // from class: androidx.compose.material3.TimePickerKt$ToggleItem$1$1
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
                        androidx.compose.ui.semantics.t.q(vVar, z10);
                    }
                };
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(pVarF0, false, (Function1) objJ);
            float f10 = 0;
            AbstractC0581j.q(aVar2, pVarB, false, w3, I.b(j3, j2, c0691n, 12), null, null, new androidx.compose.foundation.layout.W(f10, f10, f10, f10), null, oVar, c0691n, ((i10 >> 6) & 14) | 12582912 | ((i10 << 6) & 7168) | ((i10 << 15) & 1879048192), 356);
            c0691n = c0691n;
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TimePickerKt$ToggleItem$2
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
                    C3.i(z10, w, aVar, a10, oVar, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    public static final void j(final D3 d10, final A3 a10, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        boolean z10;
        boolean z11 = false;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(2054675515);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.f(d10) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n.f(a10) ? 32 : 16;
        }
        if ((i10 & 19) == 18 && c0691n.z()) {
            c0691n.N();
        } else {
            C0455f c0455f = AbstractC0460k.f8726e;
            c0691n.U(693286680);
            androidx.compose.ui.layout.H hA = androidx.compose.foundation.layout.d0.a(c0455f, androidx.compose.ui.b.f11024i, c0691n);
            c0691n.U(-1323940314);
            int i11 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(mVar);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            Function2 function2 = C0775g.f11722f;
            C0663c.R(c0691n, hA, function2);
            Function2 function3 = C0775g.f11721e;
            C0663c.R(c0691n, interfaceC0688l0M, function3);
            Function2 function4 = C0775g.f11723g;
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i11))) {
                androidx.appcompat.widget.d1.v(i11, c0691n, i11, function4);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL, c0691n, 0, 2058660585);
            a(d10, a10, c0691n, i10 & 126);
            c0691n.U(952914149);
            if (d10.f9841a) {
                z10 = true;
            } else {
                androidx.compose.ui.p pVarQ = AbstractC0451b.q(mVar, f9833m, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 14);
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n);
                c0691n.U(-1323940314);
                int i12 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M2 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(pVarQ);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hC, function2);
                C0663c.R(c0691n, interfaceC0688l0M2, function3);
                if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i12))) {
                    androidx.appcompat.widget.d1.v(i12, c0691n, i12, function4);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL2, c0691n, 0, 2058660585);
                int i13 = i10 << 3;
                k((i13 & 896) | (i13 & 112) | 6, a10, d10, c0691n, androidx.compose.foundation.layout.j0.m(mVar, p285y.d0.f38786t, p285y.d0.f38785s));
                z11 = false;
                z10 = true;
                androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
            }
            androidx.appcompat.widget.d1.A(c0691n, z11, z11, z10, z11);
            c0691n.q(z11);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TimePickerKt$VerticalClockDisplay$2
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
                    C3.j(d10, a10, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    public static final void k(final int i3, final A3 a10, final D3 d10, InterfaceC0683j interfaceC0683j, final androidx.compose.ui.p pVar) {
        int i10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1898918107);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.f(pVar) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n.f(d10) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n.f(a10) ? 256 : 128;
        }
        if ((i10 & 147) == 146 && c0691n.z()) {
            c0691n.N();
        } else {
            c0691n.U(-2030104119);
            Object objJ = c0691n.J();
            if (objJ == C0681i.f10754a) {
                objJ = C0547c0.f10120d;
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            androidx.compose.ui.graphics.W wA = J2.a(p285y.d0.k, c0691n);
            kotlin.jvm.internal.h.e(wA, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape");
            p249u.e eVar = (p249u.e) wA;
            float f10 = (float) 0.0d;
            f(pVar, d10, a10, (androidx.compose.ui.layout.H) objJ, J2.b(eVar), p249u.e.b(eVar, new p249u.b(f10), new p249u.b(f10), null, null, 12), c0691n, (i10 & 896) | (i10 & 14) | 3072 | (i10 & 112));
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TimePickerKt$VerticalPeriodToggle$1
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
                    androidx.compose.ui.p pVar2 = pVar;
                    D3 d11 = d10;
                    C3.k(C0663c.V(i3 | 1), a10, d11, interfaceC0683j2, pVar2);
                }
            };
        }
    }

    public static final void l(final D3 d10, androidx.compose.ui.p pVar, A3 a10, final boolean z10, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        A3 a3C;
        androidx.compose.ui.p pVar2;
        final androidx.compose.ui.p pVar3;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(310683247);
        if ((i10 & 1) != 0) {
            i11 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i11 = (c0691n.f(d10) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        int i12 = i10 & 2;
        if (i12 != 0) {
            i11 |= 48;
        } else if ((i3 & 48) == 0) {
            i11 |= c0691n.f(pVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            if ((i10 & 4) == 0) {
                a3C = a10;
                int i13 = c0691n.f(a3C) ? 256 : 128;
                i11 |= i13;
            } else {
                a3C = a10;
            }
            i11 |= i13;
        } else {
            a3C = a10;
        }
        if ((i10 & 8) != 0) {
            i11 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i11 |= c0691n.g(z10) ? 2048 : 1024;
        }
        if ((i11 & 1171) == 1170 && c0691n.z()) {
            c0691n.N();
            pVar3 = pVar;
        } else {
            c0691n.P();
            int i14 = i3 & 1;
            androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
            if (i14 == 0 || c0691n.y()) {
                pVar2 = i12 != 0 ? mVar : pVar;
                if ((i10 & 4) != 0) {
                    i11 &= -897;
                    a3C = AbstractC0581j.C(c0691n);
                }
            } else {
                c0691n.N();
                if ((i10 & 4) != 0) {
                    i11 &= -897;
                }
                pVar2 = pVar;
            }
            c0691n.r();
            androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(pVar2, false, new Function1() { // from class: androidx.compose.material3.TimePickerKt$VerticalTimePicker$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.semantics.v) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                    androidx.compose.ui.semantics.t.s(vVar);
                }
            });
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f11026m;
            c0691n.U(-483455358);
            androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, gVar, c0691n);
            c0691n.U(-1323940314);
            int i15 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarB);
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
            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n), c0691n, 2058660585);
            int i16 = i11 & 14;
            int i17 = i11 >> 3;
            int i18 = i16 | (i17 & 112);
            j(d10, a3C, c0691n, i18);
            AbstractC0451b.d(c0691n, androidx.compose.foundation.layout.j0.c(mVar, c));
            b(d10, a3C, z10, c0691n, (i17 & 896) | i18);
            AbstractC0451b.d(c0691n, androidx.compose.foundation.layout.j0.c(mVar, f9826d));
            c0691n.q(false);
            c0691n.q(true);
            c0691n.q(false);
            c0691n.q(false);
            pVar3 = pVar2;
        }
        final A3 a11 = a3C;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TimePickerKt$VerticalTimePicker$3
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
                    C3.l(d10, pVar3, a11, z10, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }

    public static final void m(androidx.compose.ui.p pVar, final float f10, final Function2 function2, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        int i11;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1548175696);
        int i12 = i10 & 1;
        if (i12 != 0) {
            i11 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i11 = (c0691n.f(pVar) ? 4 : 2) | i3;
        } else {
            i11 = i3;
        }
        if ((i10 & 2) != 0) {
            i11 |= 48;
        } else if ((i3 & 48) == 0) {
            i11 |= c0691n.c(f10) ? 32 : 16;
        }
        if ((i10 & 4) != 0) {
            i11 |= 384;
        } else if ((i3 & 384) == 0) {
            i11 |= c0691n.h(function2) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && c0691n.z()) {
            c0691n.N();
        } else {
            if (i12 != 0) {
                pVar = androidx.compose.ui.m.f11532a;
            }
            c0691n.U(1651957759);
            boolean z10 = (i11 & 112) == 32;
            Object objJ = c0691n.J();
            if (z10 || objJ == C0681i.f10754a) {
                objJ = new B3(f10);
                c0691n.d0(objJ);
            }
            androidx.compose.ui.layout.H h10 = (androidx.compose.ui.layout.H) objJ;
            c0691n.q(false);
            int i13 = ((i11 >> 6) & 14) | ((i11 << 3) & 112);
            c0691n.U(-1323940314);
            int i14 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVar);
            int i15 = ((i13 << 9) & 7168) | 6;
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, h10, C0775g.f11722f);
            C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
            Function2 function3 = C0775g.f11723g;
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i14))) {
                androidx.appcompat.widget.d1.v(i14, c0691n, i14, function3);
            }
            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n), c0691n, 2058660585);
            androidx.appcompat.widget.d1.x((i15 >> 9) & 14, function2, c0691n, false, true);
            c0691n.q(false);
        }
        final androidx.compose.ui.p pVar2 = pVar;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TimePickerKt$CircularLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i16) {
                    C3.m(pVar2, f10, function2, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }

    public static final void n(final androidx.compose.ui.p pVar, final D3 d10, final int i3, final boolean z10, InterfaceC0683j interfaceC0683j, final int i10) {
        int i11;
        boolean z11;
        C0691n c0691n;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-1420123631);
        if ((i10 & 6) == 0) {
            i11 = (c0691n2.f(pVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c0691n2.f(d10) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c0691n2.d(i3) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            z11 = z10;
            i11 |= c0691n2.g(z11) ? 2048 : 1024;
        } else {
            z11 = z10;
        }
        if ((i11 & 1171) == 1170 && c0691n2.z()) {
            c0691n2.N();
            c0691n = c0691n2;
        } else {
            androidx.compose.ui.text.B bA = Q3.a((O3) c0691n2.k(Q3.f9996a), p285y.d0.c);
            final float fK0 = ((T.b) c0691n2.k(AbstractC0801d0.f11932e)).k0(f9830h);
            c0691n2.U(-1652988653);
            Object objJ = c0691n2.J();
            androidx.compose.runtime.T t3 = C0681i.f10754a;
            if (objJ == t3) {
                objJ = C0663c.J(new F.c(F.c.f1550b), androidx.compose.runtime.T.f10671f);
                c0691n2.d0(objJ);
            }
            final InterfaceC0662b0 interfaceC0662b0 = (InterfaceC0662b0) objJ;
            c0691n2.q(false);
            c0691n2.U(773894976);
            c0691n2.U(-492369756);
            Object objJ2 = c0691n2.J();
            if (objJ2 == t3) {
                objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
            }
            c0691n2.q(false);
            final kotlinx.coroutines.internal.e eVar = ((C0713x) objJ2).f10992a;
            c0691n2.q(false);
            final String strS = s(d10.e(), d10.f9841a, i3, c0691n2);
            String strA = AbstractC0536a.a(i3, 7);
            boolean zB = d10.e() == 1 ? kotlin.jvm.internal.h.b(AbstractC0536a.a(D3.j(d10.f9847h.k()), 7), strA) : kotlin.jvm.internal.h.b(AbstractC0536a.a(d10.c(), 7), strA);
            androidx.compose.ui.i iVar = androidx.compose.ui.b.f11019d;
            androidx.compose.runtime.R0 r3 = AbstractC0627s1.f10485a;
            androidx.compose.ui.p pVarL = androidx.compose.foundation.layout.j0.l(pVar.f0(MinimumInteractiveModifier.f9944a), f9831i);
            c0691n2.U(-1652987978);
            Object objJ3 = c0691n2.J();
            if (objJ3 == t3) {
                objJ3 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$ClockText$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((InterfaceC0759p) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0759p interfaceC0759p) {
                        InterfaceC0662b0 interfaceC0662b1 = interfaceC0662b0;
                        long jC = AbstractC0760q.d(interfaceC0759p).c();
                        float f10 = C3.f9824a;
                        interfaceC0662b1.setValue(new F.c(jC));
                    }
                };
                c0691n2.d0(objJ3);
            }
            c0691n2.q(false);
            androidx.compose.ui.p pVarA = androidx.compose.foundation.E.a(null, AbstractC0760q.m(pVarL, (Function1) objJ3), true);
            c0691n2.U(-1652987865);
            boolean zH = c0691n2.h(eVar) | ((i11 & 112) == 32) | c0691n2.c(fK0) | ((i11 & 7168) == 2048) | c0691n2.g(zB);
            Object objJ4 = c0691n2.J();
            if (zH || objJ4 == t3) {
                final boolean z12 = zB;
                final boolean z13 = z11;
                Function1 function1 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$ClockText$2$1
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
                        final kotlinx.coroutines.B b10 = eVar;
                        final D3 d11 = d10;
                        final float f10 = fK0;
                        final boolean z14 = z13;
                        final InterfaceC0662b0 interfaceC0662b1 = interfaceC0662b0;
                        androidx.compose.ui.semantics.t.g(vVar, new p051dc.a() { // from class: androidx.compose.material3.TimePickerKt$ClockText$2$1.1

                            /* JADX INFO: renamed from: androidx.compose.material3.TimePickerKt$ClockText$2$1$1$1, reason: invalid class name and collision with other inner class name */
                            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                            @Wb.c(c = "androidx.compose.material3.TimePickerKt$ClockText$2$1$1$1", f = "TimePicker.kt", l = {1496}, m = "invokeSuspend")
                            public static final class C00471 extends SuspendLambda implements Function2 {
                                final /* synthetic */ boolean $autoSwitchToMinute;
                                final /* synthetic */ InterfaceC0662b0 $center$delegate;
                                final /* synthetic */ float $maxDist;
                                final /* synthetic */ D3 $state;
                                int label;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public C00471(D3 d10, float f10, boolean z10, InterfaceC0662b0 interfaceC0662b0, Continuation<? super C00471> continuation) {
                                    super(2, continuation);
                                    this.$state = d10;
                                    this.$maxDist = f10;
                                    this.$autoSwitchToMinute = z10;
                                    this.$center$delegate = interfaceC0662b0;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                    return new C00471(this.$state, this.$maxDist, this.$autoSwitchToMinute, this.$center$delegate, continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                    int i3 = this.label;
                                    if (i3 == 0) {
                                        kotlin.f.b(obj);
                                        D3 d10 = this.$state;
                                        InterfaceC0662b0 interfaceC0662b0 = this.$center$delegate;
                                        float f10 = C3.f9824a;
                                        float fD = F.c.d(((F.c) interfaceC0662b0.getValue()).f1553a);
                                        float fE = F.c.e(((F.c) this.$center$delegate.getValue()).f1553a);
                                        float f11 = this.$maxDist;
                                        boolean z10 = this.$autoSwitchToMinute;
                                        this.label = 1;
                                        if (d10.g(fD, fE, f11, z10, this) == coroutineSingletons) {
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
                                    return ((C00471) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Boolean invoke() {
                                kotlinx.coroutines.D.A(b10, null, null, new C00471(d11, f10, z14, interfaceC0662b1, null), 3);
                                return Boolean.TRUE;
                            }
                        });
                        androidx.compose.ui.semantics.t.q(vVar, z12);
                    }
                };
                c0691n2.d0(function1);
                objJ4 = function1;
            }
            c0691n2.q(false);
            androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(pVarA, true, (Function1) objJ4);
            c0691n2.U(733328855);
            androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n2);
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
            C0663c.R(c0691n2, hC, C0775g.f11722f);
            C0663c.R(c0691n2, interfaceC0688l0M, C0775g.f11721e);
            Function2 function2 = C0775g.f11723g;
            if (c0691n2.f10797O || !kotlin.jvm.internal.h.b(c0691n2.J(), Integer.valueOf(i12))) {
                androidx.appcompat.widget.d1.v(i12, c0691n2, i12, function2);
            }
            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n2), c0691n2, 2058660585);
            c0691n2.U(859631475);
            boolean zF = c0691n2.f(strS);
            Object objJ5 = c0691n2.J();
            if (zF || objJ5 == t3) {
                objJ5 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$ClockText$3$1$1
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
                        androidx.compose.ui.semantics.t.k(vVar, strS);
                    }
                };
                c0691n2.d0(objJ5);
            }
            c0691n2.q(false);
            z3.b(strA, androidx.compose.ui.semantics.n.a(androidx.compose.ui.m.f11532a, (Function1) objJ5), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bA, c0691n2, 0, 0, 65532);
            c0691n = c0691n2;
            androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TimePickerKt$ClockText$4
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
                    C3.n(pVar, d10, i3, z10, interfaceC0683j2, C0663c.V(i10 | 1));
                }
            };
        }
    }

    public static final void o(final androidx.compose.ui.p pVar, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(2100674302);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.f(pVar) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i10 & 3) == 2 && c0691n.z()) {
            c0691n.N();
        } else {
            androidx.compose.ui.text.B bA = androidx.compose.ui.text.B.a((androidx.compose.ui.text.B) c0691n.k(z3.f10598a), 0L, 0L, null, null, 0L, 0L, new androidx.compose.ui.text.style.g(androidx.compose.ui.text.style.f.f12409a, 17), 15695871);
            androidx.compose.ui.p pVarA = androidx.compose.ui.semantics.n.a(pVar, new Function1() { // from class: androidx.compose.material3.TimePickerKt$DisplaySeparator$1
                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.semantics.v) obj);
                    return kotlin.m.f33901a;
                }
            });
            androidx.compose.ui.i iVar = androidx.compose.ui.b.f11019d;
            c0691n.U(733328855);
            androidx.compose.ui.layout.H hC = AbstractC0463n.c(iVar, false, c0691n);
            c0691n.U(-1323940314);
            int i11 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hC, C0775g.f11722f);
            C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
            Function2 function2 = C0775g.f11723g;
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i11))) {
                androidx.appcompat.widget.d1.v(i11, c0691n, i11, function2);
            }
            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n), c0691n, 2058660585);
            z3.b(":", null, AbstractC0572h0.d(p285y.c0.f38760g, c0691n), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bA, c0691n, 6, 0, 65530);
            c0691n = c0691n;
            androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TimePickerKt$DisplaySeparator$3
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
                    C3.o(pVar, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0144  */
    /* JADX WARN: Code duplicated, block: B:104:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:105:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:108:0x0208  */
    /* JADX WARN: Code duplicated, block: B:109:0x020c  */
    /* JADX WARN: Code duplicated, block: B:112:0x0221  */
    /* JADX WARN: Code duplicated, block: B:115:0x0232  */
    /* JADX WARN: Code duplicated, block: B:119:0x024a  */
    /* JADX WARN: Code duplicated, block: B:121:0x0256  */
    /* JADX WARN: Code duplicated, block: B:122:0x025b  */
    /* JADX WARN: Code duplicated, block: B:125:0x0297  */
    /* JADX WARN: Code duplicated, block: B:128:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:129:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:132:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:133:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:136:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:140:0x030e  */
    /* JADX WARN: Code duplicated, block: B:143:0x0331 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:144:0x0333  */
    /* JADX WARN: Code duplicated, block: B:147:0x03da A[LOOP:0: B:146:0x03d8->B:147:0x03da, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:150:0x03f8 A[LOOP:1: B:149:0x03f6->B:150:0x03f8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:153:0x0485  */
    /* JADX WARN: Code duplicated, block: B:154:0x0489  */
    /* JADX WARN: Code duplicated, block: B:157:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:158:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:162:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:165:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:169:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:173:0x0519  */
    /* JADX WARN: Code duplicated, block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x007a  */
    /* JADX WARN: Code duplicated, block: B:37:0x007d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0081  */
    /* JADX WARN: Code duplicated, block: B:41:0x0087  */
    /* JADX WARN: Code duplicated, block: B:42:0x008a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0091  */
    /* JADX WARN: Code duplicated, block: B:47:0x0094  */
    /* JADX WARN: Code duplicated, block: B:49:0x0098  */
    /* JADX WARN: Code duplicated, block: B:51:0x009e  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:57:0x00af  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00be  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:91:0x0118 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x011a  */
    /* JADX WARN: Code duplicated, block: B:93:0x011f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0123  */
    /* JADX WARN: Code duplicated, block: B:98:0x0134  */
    /* JADX WARN: Type inference failed for: r0v18, types: [androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2, kotlin.jvm.internal.Lambda] */
    public static final void p(final androidx.compose.ui.p pVar, final androidx.compose.ui.text.input.w wVar, final Function1 function1, D3 d10, int i3, androidx.compose.foundation.text.w wVar2, androidx.compose.foundation.text.v vVar, final A3 a10, InterfaceC0683j interfaceC0683j, final int i10, final int i11) {
        androidx.compose.ui.p pVar2;
        int i12;
        int i13;
        int i14;
        int i15;
        androidx.compose.foundation.text.w wVar3;
        int i16;
        int i17;
        androidx.compose.foundation.text.v vVar2;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        androidx.compose.foundation.text.w wVar4;
        Object objJ;
        androidx.compose.runtime.T t3;
        Object objI;
        androidx.compose.ui.focus.p pVar3;
        boolean z10;
        int i23;
        boolean z11;
        p051dc.a aVar;
        Function2 function2;
        Function2 function3;
        Function2 function4;
        androidx.compose.ui.m mVar;
        androidx.compose.ui.m mVar2;
        int i24;
        int i25;
        final String strL;
        int i26;
        boolean zF;
        Object objJ2;
        ArrayList arrayList;
        int i27;
        ArrayList arrayList2;
        int i28;
        int i29;
        boolean z12;
        boolean z13;
        Object objJ3;
        final D3 d11;
        int iJ;
        C0699r0 c0699r0S;
        final int i30 = i3;
        Float fValueOf = Float.valueOf(0.9f);
        Float fValueOf2 = Float.valueOf(0.1f);
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-367523658);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            pVar2 = pVar;
        } else {
            pVar2 = pVar;
            i12 = (i10 & 6) == 0 ? (c0691n.f(pVar2) ? 4 : 2) | i10 : i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c0691n.f(wVar) ? 32 : 16;
        }
        if ((i11 & 4) == 0) {
            if ((i10 & 384) == 0) {
                i12 |= c0691n.h(function1) ? 256 : 128;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (c0691n.f(d10)) {
                    i13 = 2048;
                } else {
                    i13 = 1024;
                }
                i12 |= i13;
            }
            if ((i11 & 16) != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (c0691n.d(i30)) {
                    i14 = 16384;
                } else {
                    i14 = 8192;
                }
                i12 |= i14;
            }
            i15 = i11 & 32;
            if (i15 != 0) {
                i12 |= 196608;
                wVar3 = wVar2;
            } else {
                wVar3 = wVar2;
                if ((i10 & 196608) == 0) {
                    if (c0691n.f(wVar3)) {
                        i16 = 131072;
                    } else {
                        i16 = DataUtil.SIZE_64K;
                    }
                    i12 |= i16;
                }
            }
            i17 = i11 & 64;
            if (i17 != 0) {
                i12 |= 1572864;
                vVar2 = vVar;
            } else {
                vVar2 = vVar;
                if ((i10 & 1572864) == 0) {
                    if (c0691n.f(vVar2)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i12 |= i18;
                }
            }
            i19 = i12;
            if ((i11 & 128) != 0) {
                i20 = i19 | 12582912;
            } else if ((i10 & 12582912) == 0) {
                if (c0691n.f(a10)) {
                    i21 = 8388608;
                } else {
                    i21 = 4194304;
                }
                i20 = i19 | i21;
            } else {
                i20 = i19;
            }
            i22 = i20;
            if ((i22 & 4793491) == 4793490 || !c0691n.z()) {
                if (i15 != 0) {
                    wVar4 = androidx.compose.foundation.text.w.f9500e;
                } else {
                    wVar4 = wVar3;
                }
                if (i17 != 0) {
                    vVar2 = androidx.compose.foundation.text.v.f9494g;
                }
                c0691n.U(-525715937);
                objJ = c0691n.J();
                t3 = C0681i.f10754a;
                if (objJ == t3) {
                    objJ = androidx.appcompat.widget.d1.g(c0691n);
                }
                final androidx.compose.foundation.interaction.m mVar3 = (androidx.compose.foundation.interaction.m) objJ;
                objI = androidx.appcompat.widget.d1.i(-525715872, c0691n, false);
                if (objI == t3) {
                    objI = new androidx.compose.ui.focus.p();
                    c0691n.d0(objI);
                }
                pVar3 = (androidx.compose.ui.focus.p) objI;
                c0691n.q(false);
                C0574h2 c0574h2 = C0574h2.f10255a;
                long j2 = a10.k;
                long j3 = a10.f9795m;
                c0691n.U(1767617725);
                long j9 = C0737u.f11263f;
                androidx.compose.runtime.R0 r3 = AbstractC0572h0.f10251a;
                final C0624r3 c0624r3B = C0574h2.e((C0562f0) c0691n.k(r3), c0691n).b(j3, j9, j9, j9, j2, j2, j9, j9, j9, j9, null, j9, j9, j9, j9, j9, j9, j9, j9, j9, j9, j9, j9, j9, j9, j9, j9, j9, j9, j9, j9, j9, j9, j9, j9, j9, j9, j9, j9, j9, j9, j9, j9);
                c0691n.q(false);
                if (i30 == d10.e()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                c0691n.U(-483455358);
                androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n);
                c0691n.U(-1323940314);
                i23 = c0691n.f10798P;
                z11 = z10;
                InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
                InterfaceC0776h.f11724n1.getClass();
                aVar = C0775g.f11719b;
                androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVar2);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                function2 = C0775g.f11722f;
                C0663c.R(c0691n, hA, function2);
                Function2 function5 = C0775g.f11721e;
                C0663c.R(c0691n, interfaceC0688l0M, function5);
                function3 = C0775g.f11723g;
                if (c0691n.f10797O) {
                    function4 = function2;
                } else {
                    function4 = function2;
                    if (!kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i23))) {
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL, c0691n, 0, 2058660585);
                    c0691n.U(896157841);
                    mVar = androidx.compose.ui.m.f11532a;
                    if (z11) {
                        mVar2 = mVar;
                        i24 = i3;
                    } else {
                        androidx.compose.ui.p pVarM = androidx.compose.foundation.layout.j0.m(mVar, p285y.c0.f38758e, p285y.c0.c);
                        if (i3 == 0) {
                            iJ = d10.d();
                        } else {
                            iJ = D3.j(d10.f9847h.k());
                        }
                        int i31 = i22 >> 3;
                        mVar2 = mVar;
                        h(pVarM, iJ, d10, i3, a10, c0691n, (i31 & 896) | 6 | (i31 & 7168) | ((i22 >> 9) & 57344));
                        i24 = i3;
                    }
                    c0691n.q(false);
                    if (i24 == 1) {
                        i25 = R.string.m3c_time_picker_minute_text_field;
                    } else {
                        i25 = R.string.m3c_time_picker_hour_text_field;
                    }
                    strL = AbstractC0581j.L(c0691n, i25);
                    R3 r5 = new R3(z11, AbstractC0825p0.f11982a);
                    c0691n.U(733328855);
                    androidx.compose.ui.layout.H hC = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n);
                    c0691n.U(-1323940314);
                    i26 = c0691n.f10798P;
                    InterfaceC0688l0 interfaceC0688l0M2 = c0691n.m();
                    androidx.compose.runtime.internal.a aVarL2 = AbstractC0760q.l(r5);
                    c0691n.X();
                    if (c0691n.f10797O) {
                        c0691n.l(aVar);
                    } else {
                        c0691n.g0();
                    }
                    C0663c.R(c0691n, hC, function4);
                    C0663c.R(c0691n, interfaceC0688l0M2, function5);
                    if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i26))) {
                        androidx.appcompat.widget.d1.v(i26, c0691n, i26, function3);
                    }
                    androidx.appcompat.widget.d1.y(c0691n, aVarL2, c0691n, 0, 2058660585);
                    androidx.compose.ui.p pVarM2 = androidx.compose.foundation.layout.j0.m(AbstractC0716a.j(mVar2, r24), p285y.c0.f38758e, p285y.c0.c);
                    c0691n.U(-1694928032);
                    zF = c0691n.f(strL);
                    objJ2 = c0691n.J();
                    if (zF || objJ2 == t3) {
                        objJ2 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((androidx.compose.ui.semantics.v) obj);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.semantics.v vVar3) {
                                androidx.compose.ui.semantics.t.k(vVar3, strL);
                            }
                        };
                        c0691n.d0(objJ2);
                    }
                    c0691n.q(false);
                    androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(pVarM2, false, (Function1) objJ2);
                    androidx.compose.ui.text.B b10 = (androidx.compose.ui.text.B) c0691n.k(z3.f10598a);
                    Float fValueOf3 = Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
                    long j10 = C0737u.f11262e;
                    Pair[] pairArr = (Pair[]) Arrays.copyOf(new Pair[]{new Pair(fValueOf3, new C0737u(j10)), new Pair(fValueOf2, new C0737u(j10)), new Pair(fValueOf2, new C0737u(((C0562f0) c0691n.k(r3)).f10180a)), new Pair(fValueOf, new C0737u(((C0562f0) c0691n.k(r3)).f10180a)), new Pair(fValueOf, new C0737u(j10)), new Pair(Float.valueOf(1.0f), new C0737u(j10))}, 6);
                    long jB = p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
                    long jB2 = p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, Float.POSITIVE_INFINITY);
                    arrayList = new ArrayList(pairArr.length);
                    for (Pair pair : pairArr) {
                        arrayList.add(new C0737u(((C0737u) pair.getSecond()).f11265a));
                    }
                    arrayList2 = new ArrayList(pairArr.length);
                    for (Pair pair2 : pairArr) {
                        arrayList2.add(Float.valueOf(((Number) pair2.getFirst()).floatValue()));
                    }
                    int i32 = i22 >> 3;
                    int i33 = i22 << 3;
                    androidx.compose.foundation.text.w wVar5 = wVar4;
                    androidx.compose.foundation.text.v vVar3 = vVar2;
                    AbstractC0498e.c(wVar, function1, pVarB, true, false, b10, wVar5, vVar3, true, 0, 0, null, null, mVar3, new androidx.compose.ui.graphics.H(arrayList, arrayList2, jB, jB2), androidx.compose.runtime.internal.b.b(c0691n, 2133555260, new p051dc.o() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((Function2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        /* JADX WARN: Type inference failed for: r8v0, types: [androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2$1, kotlin.jvm.internal.Lambda] */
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
                        public final void invoke(Function2 function6, InterfaceC0683j interfaceC0683j2, int i34) {
                            Function2 function7;
                            int i35;
                            if ((i34 & 6) == 0) {
                                function7 = function6;
                                i35 = i34 | (((C0691n) interfaceC0683j2).h(function7) ? 4 : 2);
                            } else {
                                function7 = function6;
                                i35 = i34;
                            }
                            if ((i35 & 19) == 18) {
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            C0574h2 c0574h3 = C0574h2.f10255a;
                            String str = wVar.f12344a.f12237a;
                            float f10 = 0;
                            androidx.compose.foundation.layout.W w = new androidx.compose.foundation.layout.W(f10, f10, f10, f10);
                            final androidx.compose.foundation.interaction.m mVar4 = mVar3;
                            final C0624r3 c0624r3 = c0624r3B;
                            c0574h3.b(str, function7, true, true, androidx.compose.ui.text.input.F.f12295a, mVar4, false, null, null, null, null, null, null, null, c0624r3, w, androidx.compose.runtime.internal.b.b(interfaceC0683j2, -968963953, new Function2() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                    return kotlin.m.f33901a;
                                }

                                public final void invoke(InterfaceC0683j interfaceC0683j3, int i36) {
                                    if ((i36 & 3) == 2) {
                                        C0691n c0691n3 = (C0691n) interfaceC0683j3;
                                        if (c0691n3.z()) {
                                            c0691n3.N();
                                            return;
                                        }
                                    }
                                    C0574h2.f10255a.a(true, false, mVar4, c0624r3, J2.a(p285y.c0.f38757d, interfaceC0683j3), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, interfaceC0683j3, 12583350, 96);
                                }
                            }), interfaceC0683j2, ((i35 << 3) & 112) | 224640, 14352384, 16320);
                        }
                    }), c0691n, (i32 & 112) | (i32 & 14) | 100666368 | (3670016 & i33) | (i33 & 29360128), 199680, 7696);
                    vVar2 = vVar3;
                    wVar3 = wVar5;
                    c0691n = c0691n;
                    androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
                    androidx.compose.ui.p pVarA = androidx.compose.ui.semantics.n.a(AbstractC0451b.l(mVar2, CropImageView.DEFAULT_ASPECT_RATIO, 1), new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$2
                        public final void invoke(androidx.compose.ui.semantics.v vVar4) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }
                    });
                    i30 = i3;
                    if (i30 == 0) {
                        i29 = R.string.m3c_time_picker_hour;
                    } else {
                        i29 = R.string.m3c_time_picker_minute;
                    }
                    z3.b(AbstractC0581j.L(c0691n, i29), pVarA, AbstractC0572h0.d(p285y.c0.f38761h, c0691n), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, Q3.a((O3) c0691n.k(Q3.f9996a), p285y.c0.f38762i), c0691n, 0, 0, 65528);
                    androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
                    F2 f10 = new F2(d10.e());
                    c0691n.U(-525712206);
                    if ((i22 & 7168) == 2048) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = ((i22 & 57344) == 16384) | z12;
                    objJ3 = c0691n.J();
                    if (!z13 || objJ3 == r116) {
                        d11 = d10;
                        objJ3 = new TimePickerKt$TimePickerTextField$2$1(d11, i30, pVar3, null);
                        c0691n.d0(objJ3);
                    } else {
                        d11 = d10;
                    }
                    c0691n.q(false);
                    C0663c.e(c0691n, f10, (Function2) objJ3);
                }
                androidx.appcompat.widget.d1.v(i23, c0691n, i23, function3);
                androidx.appcompat.widget.d1.y(c0691n, aVarL, c0691n, 0, 2058660585);
                c0691n.U(896157841);
                mVar = androidx.compose.ui.m.f11532a;
                if (z11) {
                    androidx.compose.ui.p pVarM3 = androidx.compose.foundation.layout.j0.m(mVar, p285y.c0.f38758e, p285y.c0.c);
                    if (i3 == 0) {
                        iJ = d10.d();
                    } else {
                        iJ = D3.j(d10.f9847h.k());
                    }
                    int i34 = i22 >> 3;
                    mVar2 = mVar;
                    h(pVarM3, iJ, d10, i3, a10, c0691n, (i34 & 896) | 6 | (i34 & 7168) | ((i22 >> 9) & 57344));
                    i24 = i3;
                } else {
                    mVar2 = mVar;
                    i24 = i3;
                }
                c0691n.q(false);
                if (i24 == 1) {
                    i25 = R.string.m3c_time_picker_minute_text_field;
                } else {
                    i25 = R.string.m3c_time_picker_hour_text_field;
                }
                strL = AbstractC0581j.L(c0691n, i25);
                R3 r8 = new R3(z11, AbstractC0825p0.f11982a);
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC2 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n);
                c0691n.U(-1323940314);
                i26 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M3 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL3 = AbstractC0760q.l(r8);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hC2, function4);
                C0663c.R(c0691n, interfaceC0688l0M3, function5);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i26, c0691n, i26, function3);
                } else {
                    androidx.appcompat.widget.d1.v(i26, c0691n, i26, function3);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL3, c0691n, 0, 2058660585);
                androidx.compose.ui.p pVarM4 = androidx.compose.foundation.layout.j0.m(AbstractC0716a.j(mVar2, r24), p285y.c0.f38758e, p285y.c0.c);
                c0691n.U(-1694928032);
                zF = c0691n.f(strL);
                objJ2 = c0691n.J();
                if (zF) {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar4) {
                            androidx.compose.ui.semantics.t.k(vVar4, strL);
                        }
                    };
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar4) {
                            androidx.compose.ui.semantics.t.k(vVar4, strL);
                        }
                    };
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarB2 = androidx.compose.ui.semantics.n.b(pVarM4, false, (Function1) objJ2);
                androidx.compose.ui.text.B b11 = (androidx.compose.ui.text.B) c0691n.k(z3.f10598a);
                Float fValueOf4 = Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
                long j11 = C0737u.f11262e;
                Pair[] pairArr2 = (Pair[]) Arrays.copyOf(new Pair[]{new Pair(fValueOf4, new C0737u(j11)), new Pair(fValueOf2, new C0737u(j11)), new Pair(fValueOf2, new C0737u(((C0562f0) c0691n.k(r3)).f10180a)), new Pair(fValueOf, new C0737u(((C0562f0) c0691n.k(r3)).f10180a)), new Pair(fValueOf, new C0737u(j11)), new Pair(Float.valueOf(1.0f), new C0737u(j11))}, 6);
                long jB3 = p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
                long jB4 = p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, Float.POSITIVE_INFINITY);
                arrayList = new ArrayList(pairArr2.length);
                while (i27 < r3) {
                    arrayList.add(new C0737u(((C0737u) pair.getSecond()).f11265a));
                }
                arrayList2 = new ArrayList(pairArr2.length);
                while (i28 < r3) {
                    arrayList2.add(Float.valueOf(((Number) pair2.getFirst()).floatValue()));
                }
                int i35 = i22 >> 3;
                int i36 = i22 << 3;
                androidx.compose.foundation.text.w wVar6 = wVar4;
                androidx.compose.foundation.text.v vVar4 = vVar2;
                AbstractC0498e.c(wVar, function1, pVarB2, true, false, b11, wVar6, vVar4, true, 0, 0, null, null, mVar3, new androidx.compose.ui.graphics.H(arrayList, arrayList2, jB3, jB4), androidx.compose.runtime.internal.b.b(c0691n, 2133555260, new p051dc.o() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((Function2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                        return kotlin.m.f33901a;
                    }

                    /* JADX WARN: Type inference failed for: r8v0, types: [androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2$1, kotlin.jvm.internal.Lambda] */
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
                    public final void invoke(Function2 function6, InterfaceC0683j interfaceC0683j2, int i37) {
                        Function2 function7;
                        int i38;
                        if ((i37 & 6) == 0) {
                            function7 = function6;
                            i38 = i37 | (((C0691n) interfaceC0683j2).h(function7) ? 4 : 2);
                        } else {
                            function7 = function6;
                            i38 = i37;
                        }
                        if ((i38 & 19) == 18) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        C0574h2 c0574h3 = C0574h2.f10255a;
                        String str = wVar.f12344a.f12237a;
                        float f11 = 0;
                        androidx.compose.foundation.layout.W w = new androidx.compose.foundation.layout.W(f11, f11, f11, f11);
                        final androidx.compose.foundation.interaction.m mVar4 = mVar3;
                        final C0624r3 c0624r3 = c0624r3B;
                        c0574h3.b(str, function7, true, true, androidx.compose.ui.text.input.F.f12295a, mVar4, false, null, null, null, null, null, null, null, c0624r3, w, androidx.compose.runtime.internal.b.b(interfaceC0683j2, -968963953, new Function2() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i39) {
                                if ((i39 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j3;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                C0574h2.f10255a.a(true, false, mVar4, c0624r3, J2.a(p285y.c0.f38757d, interfaceC0683j3), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, interfaceC0683j3, 12583350, 96);
                            }
                        }), interfaceC0683j2, ((i38 << 3) & 112) | 224640, 14352384, 16320);
                    }
                }), c0691n, (i35 & 112) | (i35 & 14) | 100666368 | (3670016 & i36) | (i36 & 29360128), 199680, 7696);
                vVar2 = vVar4;
                wVar3 = wVar6;
                c0691n = c0691n;
                androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
                androidx.compose.ui.p pVarA2 = androidx.compose.ui.semantics.n.a(AbstractC0451b.l(mVar2, CropImageView.DEFAULT_ASPECT_RATIO, 1), new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$2
                    public final void invoke(androidx.compose.ui.semantics.v vVar5) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.semantics.v) obj);
                        return kotlin.m.f33901a;
                    }
                });
                i30 = i3;
                if (i30 == 0) {
                    i29 = R.string.m3c_time_picker_hour;
                } else {
                    i29 = R.string.m3c_time_picker_minute;
                }
                z3.b(AbstractC0581j.L(c0691n, i29), pVarA2, AbstractC0572h0.d(p285y.c0.f38761h, c0691n), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, Q3.a((O3) c0691n.k(Q3.f9996a), p285y.c0.f38762i), c0691n, 0, 0, 65528);
                androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
                F2 f11 = new F2(d10.e());
                c0691n.U(-525712206);
                if ((i22 & 7168) == 2048) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = ((i22 & 57344) == 16384) | z12;
                objJ3 = c0691n.J();
                if (z13) {
                    d11 = d10;
                    objJ3 = new TimePickerKt$TimePickerTextField$2$1(d11, i30, pVar3, null);
                    c0691n.d0(objJ3);
                } else {
                    d11 = d10;
                    objJ3 = new TimePickerKt$TimePickerTextField$2$1(d11, i30, pVar3, null);
                    c0691n.d0(objJ3);
                }
                c0691n.q(false);
                C0663c.e(c0691n, f11, (Function2) objJ3);
            } else {
                c0691n.N();
                d11 = d10;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                final androidx.compose.foundation.text.w wVar7 = wVar3;
                final androidx.compose.foundation.text.v vVar5 = vVar2;
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j2, int i37) {
                        C3.p(pVar, wVar, function1, d11, i30, wVar7, vVar5, a10, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                    }
                };
            }
        }
        i12 |= 384;
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (c0691n.f(d10)) {
                i13 = 2048;
            } else {
                i13 = 1024;
            }
            i12 |= i13;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            if (c0691n.d(i30)) {
                i14 = 16384;
            } else {
                i14 = 8192;
            }
            i12 |= i14;
        }
        i15 = i11 & 32;
        if (i15 != 0) {
            i12 |= 196608;
            wVar3 = wVar2;
        } else {
            wVar3 = wVar2;
            if ((i10 & 196608) == 0) {
                if (c0691n.f(wVar3)) {
                    i16 = 131072;
                } else {
                    i16 = DataUtil.SIZE_64K;
                }
                i12 |= i16;
            }
        }
        i17 = i11 & 64;
        if (i17 != 0) {
            i12 |= 1572864;
            vVar2 = vVar;
        } else {
            vVar2 = vVar;
            if ((i10 & 1572864) == 0) {
                if (c0691n.f(vVar2)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i12 |= i18;
            }
        }
        i19 = i12;
        if ((i11 & 128) != 0) {
            i20 = i19 | 12582912;
        } else if ((i10 & 12582912) == 0) {
            if (c0691n.f(a10)) {
                i21 = 8388608;
            } else {
                i21 = 4194304;
            }
            i20 = i19 | i21;
        } else {
            i20 = i19;
        }
        i22 = i20;
        if ((i22 & 4793491) == 4793490) {
            if (i15 != 0) {
                wVar4 = androidx.compose.foundation.text.w.f9500e;
            } else {
                wVar4 = wVar3;
            }
            if (i17 != 0) {
                vVar2 = androidx.compose.foundation.text.v.f9494g;
            }
            c0691n.U(-525715937);
            objJ = c0691n.J();
            t3 = C0681i.f10754a;
            if (objJ == t3) {
                objJ = androidx.appcompat.widget.d1.g(c0691n);
            }
            final androidx.compose.foundation.interaction.m mVar4 = (androidx.compose.foundation.interaction.m) objJ;
            objI = androidx.appcompat.widget.d1.i(-525715872, c0691n, false);
            if (objI == t3) {
                objI = new androidx.compose.ui.focus.p();
                c0691n.d0(objI);
            }
            pVar3 = (androidx.compose.ui.focus.p) objI;
            c0691n.q(false);
            C0574h2 c0574h3 = C0574h2.f10255a;
            long j12 = a10.k;
            long j13 = a10.f9795m;
            c0691n.U(1767617725);
            long j14 = C0737u.f11263f;
            androidx.compose.runtime.R0 r10 = AbstractC0572h0.f10251a;
            final C0624r3 c0624r3B2 = C0574h2.e((C0562f0) c0691n.k(r10), c0691n).b(j13, j14, j14, j14, j12, j12, j14, j14, j14, j14, null, j14, j14, j14, j14, j14, j14, j14, j14, j14, j14, j14, j14, j14, j14, j14, j14, j14, j14, j14, j14, j14, j14, j14, j14, j14, j14, j14, j14, j14, j14, j14, j14);
            c0691n.q(false);
            if (i30 == d10.e()) {
                z10 = true;
            } else {
                z10 = false;
            }
            c0691n.U(-483455358);
            androidx.compose.ui.layout.H hA2 = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n);
            c0691n.U(-1323940314);
            i23 = c0691n.f10798P;
            z11 = z10;
            InterfaceC0688l0 interfaceC0688l0M4 = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL4 = AbstractC0760q.l(pVar2);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            function2 = C0775g.f11722f;
            C0663c.R(c0691n, hA2, function2);
            Function2 function6 = C0775g.f11721e;
            C0663c.R(c0691n, interfaceC0688l0M4, function6);
            function3 = C0775g.f11723g;
            if (c0691n.f10797O) {
                function4 = function2;
                if (!kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i23))) {
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL4, c0691n, 0, 2058660585);
                c0691n.U(896157841);
                mVar = androidx.compose.ui.m.f11532a;
                if (z11) {
                    androidx.compose.ui.p pVarM5 = androidx.compose.foundation.layout.j0.m(mVar, p285y.c0.f38758e, p285y.c0.c);
                    if (i3 == 0) {
                        iJ = d10.d();
                    } else {
                        iJ = D3.j(d10.f9847h.k());
                    }
                    int i37 = i22 >> 3;
                    mVar2 = mVar;
                    h(pVarM5, iJ, d10, i3, a10, c0691n, (i37 & 896) | 6 | (i37 & 7168) | ((i22 >> 9) & 57344));
                    i24 = i3;
                } else {
                    mVar2 = mVar;
                    i24 = i3;
                }
                c0691n.q(false);
                if (i24 == 1) {
                    i25 = R.string.m3c_time_picker_minute_text_field;
                } else {
                    i25 = R.string.m3c_time_picker_hour_text_field;
                }
                strL = AbstractC0581j.L(c0691n, i25);
                R3 r11 = new R3(z11, AbstractC0825p0.f11982a);
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC3 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n);
                c0691n.U(-1323940314);
                i26 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M5 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL5 = AbstractC0760q.l(r11);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hC3, function4);
                C0663c.R(c0691n, interfaceC0688l0M5, function6);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i26, c0691n, i26, function3);
                } else {
                    androidx.appcompat.widget.d1.v(i26, c0691n, i26, function3);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL5, c0691n, 0, 2058660585);
                androidx.compose.ui.p pVarM6 = androidx.compose.foundation.layout.j0.m(AbstractC0716a.j(mVar2, r24), p285y.c0.f38758e, p285y.c0.c);
                c0691n.U(-1694928032);
                zF = c0691n.f(strL);
                objJ2 = c0691n.J();
                if (zF) {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar6) {
                            androidx.compose.ui.semantics.t.k(vVar6, strL);
                        }
                    };
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar6) {
                            androidx.compose.ui.semantics.t.k(vVar6, strL);
                        }
                    };
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarB3 = androidx.compose.ui.semantics.n.b(pVarM6, false, (Function1) objJ2);
                androidx.compose.ui.text.B b12 = (androidx.compose.ui.text.B) c0691n.k(z3.f10598a);
                Float fValueOf5 = Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
                long j15 = C0737u.f11262e;
                Pair[] pairArr3 = (Pair[]) Arrays.copyOf(new Pair[]{new Pair(fValueOf5, new C0737u(j15)), new Pair(fValueOf2, new C0737u(j15)), new Pair(fValueOf2, new C0737u(((C0562f0) c0691n.k(r10)).f10180a)), new Pair(fValueOf, new C0737u(((C0562f0) c0691n.k(r10)).f10180a)), new Pair(fValueOf, new C0737u(j15)), new Pair(Float.valueOf(1.0f), new C0737u(j15))}, 6);
                long jB5 = p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
                long jB6 = p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, Float.POSITIVE_INFINITY);
                arrayList = new ArrayList(pairArr3.length);
                while (i27 < r3) {
                    arrayList.add(new C0737u(((C0737u) pair.getSecond()).f11265a));
                }
                arrayList2 = new ArrayList(pairArr3.length);
                while (i28 < r3) {
                    arrayList2.add(Float.valueOf(((Number) pair2.getFirst()).floatValue()));
                }
                int i38 = i22 >> 3;
                int i39 = i22 << 3;
                androidx.compose.foundation.text.w wVar8 = wVar4;
                androidx.compose.foundation.text.v vVar6 = vVar2;
                AbstractC0498e.c(wVar, function1, pVarB3, true, false, b12, wVar8, vVar6, true, 0, 0, null, null, mVar4, new androidx.compose.ui.graphics.H(arrayList, arrayList2, jB5, jB6), androidx.compose.runtime.internal.b.b(c0691n, 2133555260, new p051dc.o() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((Function2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                        return kotlin.m.f33901a;
                    }

                    /* JADX WARN: Type inference failed for: r8v0, types: [androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2$1, kotlin.jvm.internal.Lambda] */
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
                    public final void invoke(Function2 function7, InterfaceC0683j interfaceC0683j2, int i310) {
                        Function2 function8;
                        int i311;
                        if ((i310 & 6) == 0) {
                            function8 = function7;
                            i311 = i310 | (((C0691n) interfaceC0683j2).h(function8) ? 4 : 2);
                        } else {
                            function8 = function7;
                            i311 = i310;
                        }
                        if ((i311 & 19) == 18) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        C0574h2 c0574h4 = C0574h2.f10255a;
                        String str = wVar.f12344a.f12237a;
                        float f12 = 0;
                        androidx.compose.foundation.layout.W w = new androidx.compose.foundation.layout.W(f12, f12, f12, f12);
                        final androidx.compose.foundation.interaction.m mVar5 = mVar4;
                        final C0624r3 c0624r3 = c0624r3B2;
                        c0574h4.b(str, function8, true, true, androidx.compose.ui.text.input.F.f12295a, mVar5, false, null, null, null, null, null, null, null, c0624r3, w, androidx.compose.runtime.internal.b.b(interfaceC0683j2, -968963953, new Function2() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i312) {
                                if ((i312 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j3;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                C0574h2.f10255a.a(true, false, mVar5, c0624r3, J2.a(p285y.c0.f38757d, interfaceC0683j3), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, interfaceC0683j3, 12583350, 96);
                            }
                        }), interfaceC0683j2, ((i311 << 3) & 112) | 224640, 14352384, 16320);
                    }
                }), c0691n, (i38 & 112) | (i38 & 14) | 100666368 | (3670016 & i39) | (i39 & 29360128), 199680, 7696);
                vVar2 = vVar6;
                wVar3 = wVar8;
                c0691n = c0691n;
                androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
                androidx.compose.ui.p pVarA3 = androidx.compose.ui.semantics.n.a(AbstractC0451b.l(mVar2, CropImageView.DEFAULT_ASPECT_RATIO, 1), new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$2
                    public final void invoke(androidx.compose.ui.semantics.v vVar7) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.semantics.v) obj);
                        return kotlin.m.f33901a;
                    }
                });
                i30 = i3;
                if (i30 == 0) {
                    i29 = R.string.m3c_time_picker_hour;
                } else {
                    i29 = R.string.m3c_time_picker_minute;
                }
                z3.b(AbstractC0581j.L(c0691n, i29), pVarA3, AbstractC0572h0.d(p285y.c0.f38761h, c0691n), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, Q3.a((O3) c0691n.k(Q3.f9996a), p285y.c0.f38762i), c0691n, 0, 0, 65528);
                androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
                F2 f12 = new F2(d10.e());
                c0691n.U(-525712206);
                if ((i22 & 7168) == 2048) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = ((i22 & 57344) == 16384) | z12;
                objJ3 = c0691n.J();
                if (z13) {
                    d11 = d10;
                    objJ3 = new TimePickerKt$TimePickerTextField$2$1(d11, i30, pVar3, null);
                    c0691n.d0(objJ3);
                } else {
                    d11 = d10;
                    objJ3 = new TimePickerKt$TimePickerTextField$2$1(d11, i30, pVar3, null);
                    c0691n.d0(objJ3);
                }
                c0691n.q(false);
                C0663c.e(c0691n, f12, (Function2) objJ3);
            } else {
                function4 = function2;
            }
            androidx.appcompat.widget.d1.v(i23, c0691n, i23, function3);
            androidx.appcompat.widget.d1.y(c0691n, aVarL4, c0691n, 0, 2058660585);
            c0691n.U(896157841);
            mVar = androidx.compose.ui.m.f11532a;
            if (z11) {
                androidx.compose.ui.p pVarM7 = androidx.compose.foundation.layout.j0.m(mVar, p285y.c0.f38758e, p285y.c0.c);
                if (i3 == 0) {
                    iJ = d10.d();
                } else {
                    iJ = D3.j(d10.f9847h.k());
                }
                int i310 = i22 >> 3;
                mVar2 = mVar;
                h(pVarM7, iJ, d10, i3, a10, c0691n, (i310 & 896) | 6 | (i310 & 7168) | ((i22 >> 9) & 57344));
                i24 = i3;
            } else {
                mVar2 = mVar;
                i24 = i3;
            }
            c0691n.q(false);
            if (i24 == 1) {
                i25 = R.string.m3c_time_picker_minute_text_field;
            } else {
                i25 = R.string.m3c_time_picker_hour_text_field;
            }
            strL = AbstractC0581j.L(c0691n, i25);
            R3 r12 = new R3(z11, AbstractC0825p0.f11982a);
            c0691n.U(733328855);
            androidx.compose.ui.layout.H hC4 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n);
            c0691n.U(-1323940314);
            i26 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M6 = c0691n.m();
            androidx.compose.runtime.internal.a aVarL6 = AbstractC0760q.l(r12);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hC4, function4);
            C0663c.R(c0691n, interfaceC0688l0M6, function6);
            if (c0691n.f10797O) {
                androidx.appcompat.widget.d1.v(i26, c0691n, i26, function3);
            } else {
                androidx.appcompat.widget.d1.v(i26, c0691n, i26, function3);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL6, c0691n, 0, 2058660585);
            androidx.compose.ui.p pVarM8 = androidx.compose.foundation.layout.j0.m(AbstractC0716a.j(mVar2, r24), p285y.c0.f38758e, p285y.c0.c);
            c0691n.U(-1694928032);
            zF = c0691n.f(strL);
            objJ2 = c0691n.J();
            if (zF) {
                objJ2 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.semantics.v) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.semantics.v vVar7) {
                        androidx.compose.ui.semantics.t.k(vVar7, strL);
                    }
                };
                c0691n.d0(objJ2);
            } else {
                objJ2 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.semantics.v) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.semantics.v vVar7) {
                        androidx.compose.ui.semantics.t.k(vVar7, strL);
                    }
                };
                c0691n.d0(objJ2);
            }
            c0691n.q(false);
            androidx.compose.ui.p pVarB4 = androidx.compose.ui.semantics.n.b(pVarM8, false, (Function1) objJ2);
            androidx.compose.ui.text.B b13 = (androidx.compose.ui.text.B) c0691n.k(z3.f10598a);
            Float fValueOf6 = Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
            long j16 = C0737u.f11262e;
            Pair[] pairArr4 = (Pair[]) Arrays.copyOf(new Pair[]{new Pair(fValueOf6, new C0737u(j16)), new Pair(fValueOf2, new C0737u(j16)), new Pair(fValueOf2, new C0737u(((C0562f0) c0691n.k(r10)).f10180a)), new Pair(fValueOf, new C0737u(((C0562f0) c0691n.k(r10)).f10180a)), new Pair(fValueOf, new C0737u(j16)), new Pair(Float.valueOf(1.0f), new C0737u(j16))}, 6);
            long jB7 = p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
            long jB8 = p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, Float.POSITIVE_INFINITY);
            arrayList = new ArrayList(pairArr4.length);
            while (i27 < r3) {
                arrayList.add(new C0737u(((C0737u) pair.getSecond()).f11265a));
            }
            arrayList2 = new ArrayList(pairArr4.length);
            while (i28 < r3) {
                arrayList2.add(Float.valueOf(((Number) pair2.getFirst()).floatValue()));
            }
            int i311 = i22 >> 3;
            int i312 = i22 << 3;
            androidx.compose.foundation.text.w wVar9 = wVar4;
            androidx.compose.foundation.text.v vVar7 = vVar2;
            AbstractC0498e.c(wVar, function1, pVarB4, true, false, b13, wVar9, vVar7, true, 0, 0, null, null, mVar4, new androidx.compose.ui.graphics.H(arrayList, arrayList2, jB7, jB8), androidx.compose.runtime.internal.b.b(c0691n, 2133555260, new p051dc.o() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((Function2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                /* JADX WARN: Type inference failed for: r8v0, types: [androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2$1, kotlin.jvm.internal.Lambda] */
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
                public final void invoke(Function2 function7, InterfaceC0683j interfaceC0683j2, int i313) {
                    Function2 function8;
                    int i314;
                    if ((i313 & 6) == 0) {
                        function8 = function7;
                        i314 = i313 | (((C0691n) interfaceC0683j2).h(function8) ? 4 : 2);
                    } else {
                        function8 = function7;
                        i314 = i313;
                    }
                    if ((i314 & 19) == 18) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    C0574h2 c0574h4 = C0574h2.f10255a;
                    String str = wVar.f12344a.f12237a;
                    float f13 = 0;
                    androidx.compose.foundation.layout.W w = new androidx.compose.foundation.layout.W(f13, f13, f13, f13);
                    final androidx.compose.foundation.interaction.m mVar5 = mVar4;
                    final C0624r3 c0624r3 = c0624r3B2;
                    c0574h4.b(str, function8, true, true, androidx.compose.ui.text.input.F.f12295a, mVar5, false, null, null, null, null, null, null, null, c0624r3, w, androidx.compose.runtime.internal.b.b(interfaceC0683j2, -968963953, new Function2() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j3, int i315) {
                            if ((i315 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j3;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0574h2.f10255a.a(true, false, mVar5, c0624r3, J2.a(p285y.c0.f38757d, interfaceC0683j3), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, interfaceC0683j3, 12583350, 96);
                        }
                    }), interfaceC0683j2, ((i314 << 3) & 112) | 224640, 14352384, 16320);
                }
            }), c0691n, (i311 & 112) | (i311 & 14) | 100666368 | (3670016 & i312) | (i312 & 29360128), 199680, 7696);
            vVar2 = vVar7;
            wVar3 = wVar9;
            c0691n = c0691n;
            androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
            androidx.compose.ui.p pVarA4 = androidx.compose.ui.semantics.n.a(AbstractC0451b.l(mVar2, CropImageView.DEFAULT_ASPECT_RATIO, 1), new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$2
                public final void invoke(androidx.compose.ui.semantics.v vVar8) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.semantics.v) obj);
                    return kotlin.m.f33901a;
                }
            });
            i30 = i3;
            if (i30 == 0) {
                i29 = R.string.m3c_time_picker_hour;
            } else {
                i29 = R.string.m3c_time_picker_minute;
            }
            z3.b(AbstractC0581j.L(c0691n, i29), pVarA4, AbstractC0572h0.d(p285y.c0.f38761h, c0691n), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, Q3.a((O3) c0691n.k(Q3.f9996a), p285y.c0.f38762i), c0691n, 0, 0, 65528);
            androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
            F2 f13 = new F2(d10.e());
            c0691n.U(-525712206);
            if ((i22 & 7168) == 2048) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = ((i22 & 57344) == 16384) | z12;
            objJ3 = c0691n.J();
            if (z13) {
                d11 = d10;
                objJ3 = new TimePickerKt$TimePickerTextField$2$1(d11, i30, pVar3, null);
                c0691n.d0(objJ3);
            } else {
                d11 = d10;
                objJ3 = new TimePickerKt$TimePickerTextField$2$1(d11, i30, pVar3, null);
                c0691n.d0(objJ3);
            }
            c0691n.q(false);
            C0663c.e(c0691n, f13, (Function2) objJ3);
        } else {
            if (i15 != 0) {
                wVar4 = androidx.compose.foundation.text.w.f9500e;
            } else {
                wVar4 = wVar3;
            }
            if (i17 != 0) {
                vVar2 = androidx.compose.foundation.text.v.f9494g;
            }
            c0691n.U(-525715937);
            objJ = c0691n.J();
            t3 = C0681i.f10754a;
            if (objJ == t3) {
                objJ = androidx.appcompat.widget.d1.g(c0691n);
            }
            final androidx.compose.foundation.interaction.m mVar5 = (androidx.compose.foundation.interaction.m) objJ;
            objI = androidx.appcompat.widget.d1.i(-525715872, c0691n, false);
            if (objI == t3) {
                objI = new androidx.compose.ui.focus.p();
                c0691n.d0(objI);
            }
            pVar3 = (androidx.compose.ui.focus.p) objI;
            c0691n.q(false);
            C0574h2 c0574h4 = C0574h2.f10255a;
            long j17 = a10.k;
            long j18 = a10.f9795m;
            c0691n.U(1767617725);
            long j19 = C0737u.f11263f;
            androidx.compose.runtime.R0 r13 = AbstractC0572h0.f10251a;
            final C0624r3 c0624r3B3 = C0574h2.e((C0562f0) c0691n.k(r13), c0691n).b(j18, j19, j19, j19, j17, j17, j19, j19, j19, j19, null, j19, j19, j19, j19, j19, j19, j19, j19, j19, j19, j19, j19, j19, j19, j19, j19, j19, j19, j19, j19, j19, j19, j19, j19, j19, j19, j19, j19, j19, j19, j19, j19);
            c0691n.q(false);
            if (i30 == d10.e()) {
                z10 = true;
            } else {
                z10 = false;
            }
            c0691n.U(-483455358);
            androidx.compose.ui.layout.H hA3 = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n);
            c0691n.U(-1323940314);
            i23 = c0691n.f10798P;
            z11 = z10;
            InterfaceC0688l0 interfaceC0688l0M7 = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL7 = AbstractC0760q.l(pVar2);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            function2 = C0775g.f11722f;
            C0663c.R(c0691n, hA3, function2);
            Function2 function7 = C0775g.f11721e;
            C0663c.R(c0691n, interfaceC0688l0M7, function7);
            function3 = C0775g.f11723g;
            if (c0691n.f10797O) {
                function4 = function2;
                if (!kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i23))) {
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL7, c0691n, 0, 2058660585);
                c0691n.U(896157841);
                mVar = androidx.compose.ui.m.f11532a;
                if (z11) {
                    androidx.compose.ui.p pVarM9 = androidx.compose.foundation.layout.j0.m(mVar, p285y.c0.f38758e, p285y.c0.c);
                    if (i3 == 0) {
                        iJ = d10.d();
                    } else {
                        iJ = D3.j(d10.f9847h.k());
                    }
                    int i313 = i22 >> 3;
                    mVar2 = mVar;
                    h(pVarM9, iJ, d10, i3, a10, c0691n, (i313 & 896) | 6 | (i313 & 7168) | ((i22 >> 9) & 57344));
                    i24 = i3;
                } else {
                    mVar2 = mVar;
                    i24 = i3;
                }
                c0691n.q(false);
                if (i24 == 1) {
                    i25 = R.string.m3c_time_picker_minute_text_field;
                } else {
                    i25 = R.string.m3c_time_picker_hour_text_field;
                }
                strL = AbstractC0581j.L(c0691n, i25);
                R3 r14 = new R3(z11, AbstractC0825p0.f11982a);
                c0691n.U(733328855);
                androidx.compose.ui.layout.H hC5 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n);
                c0691n.U(-1323940314);
                i26 = c0691n.f10798P;
                InterfaceC0688l0 interfaceC0688l0M8 = c0691n.m();
                androidx.compose.runtime.internal.a aVarL8 = AbstractC0760q.l(r14);
                c0691n.X();
                if (c0691n.f10797O) {
                    c0691n.l(aVar);
                } else {
                    c0691n.g0();
                }
                C0663c.R(c0691n, hC5, function4);
                C0663c.R(c0691n, interfaceC0688l0M8, function7);
                if (c0691n.f10797O) {
                    androidx.appcompat.widget.d1.v(i26, c0691n, i26, function3);
                } else {
                    androidx.appcompat.widget.d1.v(i26, c0691n, i26, function3);
                }
                androidx.appcompat.widget.d1.y(c0691n, aVarL8, c0691n, 0, 2058660585);
                androidx.compose.ui.p pVarM10 = androidx.compose.foundation.layout.j0.m(AbstractC0716a.j(mVar2, r24), p285y.c0.f38758e, p285y.c0.c);
                c0691n.U(-1694928032);
                zF = c0691n.f(strL);
                objJ2 = c0691n.J();
                if (zF) {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar8) {
                            androidx.compose.ui.semantics.t.k(vVar8, strL);
                        }
                    };
                    c0691n.d0(objJ2);
                } else {
                    objJ2 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((androidx.compose.ui.semantics.v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar8) {
                            androidx.compose.ui.semantics.t.k(vVar8, strL);
                        }
                    };
                    c0691n.d0(objJ2);
                }
                c0691n.q(false);
                androidx.compose.ui.p pVarB5 = androidx.compose.ui.semantics.n.b(pVarM10, false, (Function1) objJ2);
                androidx.compose.ui.text.B b14 = (androidx.compose.ui.text.B) c0691n.k(z3.f10598a);
                Float fValueOf7 = Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
                long j110 = C0737u.f11262e;
                Pair[] pairArr5 = (Pair[]) Arrays.copyOf(new Pair[]{new Pair(fValueOf7, new C0737u(j110)), new Pair(fValueOf2, new C0737u(j110)), new Pair(fValueOf2, new C0737u(((C0562f0) c0691n.k(r13)).f10180a)), new Pair(fValueOf, new C0737u(((C0562f0) c0691n.k(r13)).f10180a)), new Pair(fValueOf, new C0737u(j110)), new Pair(Float.valueOf(1.0f), new C0737u(j110))}, 6);
                long jB9 = p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
                long jB10 = p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, Float.POSITIVE_INFINITY);
                arrayList = new ArrayList(pairArr5.length);
                while (i27 < r3) {
                    arrayList.add(new C0737u(((C0737u) pair.getSecond()).f11265a));
                }
                arrayList2 = new ArrayList(pairArr5.length);
                while (i28 < r3) {
                    arrayList2.add(Float.valueOf(((Number) pair2.getFirst()).floatValue()));
                }
                int i314 = i22 >> 3;
                int i315 = i22 << 3;
                androidx.compose.foundation.text.w wVar10 = wVar4;
                androidx.compose.foundation.text.v vVar8 = vVar2;
                AbstractC0498e.c(wVar, function1, pVarB5, true, false, b14, wVar10, vVar8, true, 0, 0, null, null, mVar5, new androidx.compose.ui.graphics.H(arrayList, arrayList2, jB9, jB10), androidx.compose.runtime.internal.b.b(c0691n, 2133555260, new p051dc.o() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((Function2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                        return kotlin.m.f33901a;
                    }

                    /* JADX WARN: Type inference failed for: r8v0, types: [androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2$1, kotlin.jvm.internal.Lambda] */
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
                    public final void invoke(Function2 function8, InterfaceC0683j interfaceC0683j2, int i316) {
                        Function2 function9;
                        int i317;
                        if ((i316 & 6) == 0) {
                            function9 = function8;
                            i317 = i316 | (((C0691n) interfaceC0683j2).h(function9) ? 4 : 2);
                        } else {
                            function9 = function8;
                            i317 = i316;
                        }
                        if ((i317 & 19) == 18) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        C0574h2 c0574h5 = C0574h2.f10255a;
                        String str = wVar.f12344a.f12237a;
                        float f14 = 0;
                        androidx.compose.foundation.layout.W w = new androidx.compose.foundation.layout.W(f14, f14, f14, f14);
                        final androidx.compose.foundation.interaction.m mVar6 = mVar5;
                        final C0624r3 c0624r3 = c0624r3B3;
                        c0574h5.b(str, function9, true, true, androidx.compose.ui.text.input.F.f12295a, mVar6, false, null, null, null, null, null, null, null, c0624r3, w, androidx.compose.runtime.internal.b.b(interfaceC0683j2, -968963953, new Function2() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0683j interfaceC0683j3, int i318) {
                                if ((i318 & 3) == 2) {
                                    C0691n c0691n3 = (C0691n) interfaceC0683j3;
                                    if (c0691n3.z()) {
                                        c0691n3.N();
                                        return;
                                    }
                                }
                                C0574h2.f10255a.a(true, false, mVar6, c0624r3, J2.a(p285y.c0.f38757d, interfaceC0683j3), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, interfaceC0683j3, 12583350, 96);
                            }
                        }), interfaceC0683j2, ((i317 << 3) & 112) | 224640, 14352384, 16320);
                    }
                }), c0691n, (i314 & 112) | (i314 & 14) | 100666368 | (3670016 & i315) | (i315 & 29360128), 199680, 7696);
                vVar2 = vVar8;
                wVar3 = wVar10;
                c0691n = c0691n;
                androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
                androidx.compose.ui.p pVarA5 = androidx.compose.ui.semantics.n.a(AbstractC0451b.l(mVar2, CropImageView.DEFAULT_ASPECT_RATIO, 1), new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$2
                    public final void invoke(androidx.compose.ui.semantics.v vVar9) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.semantics.v) obj);
                        return kotlin.m.f33901a;
                    }
                });
                i30 = i3;
                if (i30 == 0) {
                    i29 = R.string.m3c_time_picker_hour;
                } else {
                    i29 = R.string.m3c_time_picker_minute;
                }
                z3.b(AbstractC0581j.L(c0691n, i29), pVarA5, AbstractC0572h0.d(p285y.c0.f38761h, c0691n), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, Q3.a((O3) c0691n.k(Q3.f9996a), p285y.c0.f38762i), c0691n, 0, 0, 65528);
                androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
                F2 f14 = new F2(d10.e());
                c0691n.U(-525712206);
                if ((i22 & 7168) == 2048) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = ((i22 & 57344) == 16384) | z12;
                objJ3 = c0691n.J();
                if (z13) {
                    d11 = d10;
                    objJ3 = new TimePickerKt$TimePickerTextField$2$1(d11, i30, pVar3, null);
                    c0691n.d0(objJ3);
                } else {
                    d11 = d10;
                    objJ3 = new TimePickerKt$TimePickerTextField$2$1(d11, i30, pVar3, null);
                    c0691n.d0(objJ3);
                }
                c0691n.q(false);
                C0663c.e(c0691n, f14, (Function2) objJ3);
            } else {
                function4 = function2;
            }
            androidx.appcompat.widget.d1.v(i23, c0691n, i23, function3);
            androidx.appcompat.widget.d1.y(c0691n, aVarL7, c0691n, 0, 2058660585);
            c0691n.U(896157841);
            mVar = androidx.compose.ui.m.f11532a;
            if (z11) {
                androidx.compose.ui.p pVarM11 = androidx.compose.foundation.layout.j0.m(mVar, p285y.c0.f38758e, p285y.c0.c);
                if (i3 == 0) {
                    iJ = d10.d();
                } else {
                    iJ = D3.j(d10.f9847h.k());
                }
                int i316 = i22 >> 3;
                mVar2 = mVar;
                h(pVarM11, iJ, d10, i3, a10, c0691n, (i316 & 896) | 6 | (i316 & 7168) | ((i22 >> 9) & 57344));
                i24 = i3;
            } else {
                mVar2 = mVar;
                i24 = i3;
            }
            c0691n.q(false);
            if (i24 == 1) {
                i25 = R.string.m3c_time_picker_minute_text_field;
            } else {
                i25 = R.string.m3c_time_picker_hour_text_field;
            }
            strL = AbstractC0581j.L(c0691n, i25);
            R3 r15 = new R3(z11, AbstractC0825p0.f11982a);
            c0691n.U(733328855);
            androidx.compose.ui.layout.H hC6 = AbstractC0463n.c(androidx.compose.ui.b.f11017a, false, c0691n);
            c0691n.U(-1323940314);
            i26 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M9 = c0691n.m();
            androidx.compose.runtime.internal.a aVarL9 = AbstractC0760q.l(r15);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hC6, function4);
            C0663c.R(c0691n, interfaceC0688l0M9, function7);
            if (c0691n.f10797O) {
                androidx.appcompat.widget.d1.v(i26, c0691n, i26, function3);
            } else {
                androidx.appcompat.widget.d1.v(i26, c0691n, i26, function3);
            }
            androidx.appcompat.widget.d1.y(c0691n, aVarL9, c0691n, 0, 2058660585);
            androidx.compose.ui.p pVarM12 = androidx.compose.foundation.layout.j0.m(AbstractC0716a.j(mVar2, r24), p285y.c0.f38758e, p285y.c0.c);
            c0691n.U(-1694928032);
            zF = c0691n.f(strL);
            objJ2 = c0691n.J();
            if (zF) {
                objJ2 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.semantics.v) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.semantics.v vVar9) {
                        androidx.compose.ui.semantics.t.k(vVar9, strL);
                    }
                };
                c0691n.d0(objJ2);
            } else {
                objJ2 = new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.ui.semantics.v) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(androidx.compose.ui.semantics.v vVar9) {
                        androidx.compose.ui.semantics.t.k(vVar9, strL);
                    }
                };
                c0691n.d0(objJ2);
            }
            c0691n.q(false);
            androidx.compose.ui.p pVarB6 = androidx.compose.ui.semantics.n.b(pVarM12, false, (Function1) objJ2);
            androidx.compose.ui.text.B b15 = (androidx.compose.ui.text.B) c0691n.k(z3.f10598a);
            Float fValueOf8 = Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
            long j111 = C0737u.f11262e;
            Pair[] pairArr6 = (Pair[]) Arrays.copyOf(new Pair[]{new Pair(fValueOf8, new C0737u(j111)), new Pair(fValueOf2, new C0737u(j111)), new Pair(fValueOf2, new C0737u(((C0562f0) c0691n.k(r13)).f10180a)), new Pair(fValueOf, new C0737u(((C0562f0) c0691n.k(r13)).f10180a)), new Pair(fValueOf, new C0737u(j111)), new Pair(Float.valueOf(1.0f), new C0737u(j111))}, 6);
            long jB11 = p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
            long jB12 = p000a.a.b(CropImageView.DEFAULT_ASPECT_RATIO, Float.POSITIVE_INFINITY);
            arrayList = new ArrayList(pairArr6.length);
            while (i27 < r3) {
                arrayList.add(new C0737u(((C0737u) pair.getSecond()).f11265a));
            }
            arrayList2 = new ArrayList(pairArr6.length);
            while (i28 < r3) {
                arrayList2.add(Float.valueOf(((Number) pair2.getFirst()).floatValue()));
            }
            int i317 = i22 >> 3;
            int i318 = i22 << 3;
            androidx.compose.foundation.text.w wVar11 = wVar4;
            androidx.compose.foundation.text.v vVar9 = vVar2;
            AbstractC0498e.c(wVar, function1, pVarB6, true, false, b15, wVar11, vVar9, true, 0, 0, null, null, mVar5, new androidx.compose.ui.graphics.H(arrayList, arrayList2, jB11, jB12), androidx.compose.runtime.internal.b.b(c0691n, 2133555260, new p051dc.o() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // p051dc.o
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((Function2) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                /* JADX WARN: Type inference failed for: r8v0, types: [androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2$1, kotlin.jvm.internal.Lambda] */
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
                public final void invoke(Function2 function8, InterfaceC0683j interfaceC0683j2, int i319) {
                    Function2 function9;
                    int i3110;
                    if ((i319 & 6) == 0) {
                        function9 = function8;
                        i3110 = i319 | (((C0691n) interfaceC0683j2).h(function9) ? 4 : 2);
                    } else {
                        function9 = function8;
                        i3110 = i319;
                    }
                    if ((i3110 & 19) == 18) {
                        C0691n c0691n2 = (C0691n) interfaceC0683j2;
                        if (c0691n2.z()) {
                            c0691n2.N();
                            return;
                        }
                    }
                    C0574h2 c0574h5 = C0574h2.f10255a;
                    String str = wVar.f12344a.f12237a;
                    float f15 = 0;
                    androidx.compose.foundation.layout.W w = new androidx.compose.foundation.layout.W(f15, f15, f15, f15);
                    final androidx.compose.foundation.interaction.m mVar6 = mVar5;
                    final C0624r3 c0624r3 = c0624r3B3;
                    c0574h5.b(str, function9, true, true, androidx.compose.ui.text.input.F.f12295a, mVar6, false, null, null, null, null, null, null, null, c0624r3, w, androidx.compose.runtime.internal.b.b(interfaceC0683j2, -968963953, new Function2() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$1$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0683j interfaceC0683j3, int i3111) {
                            if ((i3111 & 3) == 2) {
                                C0691n c0691n3 = (C0691n) interfaceC0683j3;
                                if (c0691n3.z()) {
                                    c0691n3.N();
                                    return;
                                }
                            }
                            C0574h2.f10255a.a(true, false, mVar6, c0624r3, J2.a(p285y.c0.f38757d, interfaceC0683j3), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, interfaceC0683j3, 12583350, 96);
                        }
                    }), interfaceC0683j2, ((i3110 << 3) & 112) | 224640, 14352384, 16320);
                }
            }), c0691n, (i317 & 112) | (i317 & 14) | 100666368 | (3670016 & i318) | (i318 & 29360128), 199680, 7696);
            vVar2 = vVar9;
            wVar3 = wVar11;
            c0691n = c0691n;
            androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
            androidx.compose.ui.p pVarA6 = androidx.compose.ui.semantics.n.a(AbstractC0451b.l(mVar2, CropImageView.DEFAULT_ASPECT_RATIO, 1), new Function1() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$1$2
                public final void invoke(androidx.compose.ui.semantics.v vVar10) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.semantics.v) obj);
                    return kotlin.m.f33901a;
                }
            });
            i30 = i3;
            if (i30 == 0) {
                i29 = R.string.m3c_time_picker_hour;
            } else {
                i29 = R.string.m3c_time_picker_minute;
            }
            z3.b(AbstractC0581j.L(c0691n, i29), pVarA6, AbstractC0572h0.d(p285y.c0.f38761h, c0691n), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, Q3.a((O3) c0691n.k(Q3.f9996a), p285y.c0.f38762i), c0691n, 0, 0, 65528);
            androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
            F2 f15 = new F2(d10.e());
            c0691n.U(-525712206);
            if ((i22 & 7168) == 2048) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = ((i22 & 57344) == 16384) | z12;
            objJ3 = c0691n.J();
            if (z13) {
                d11 = d10;
                objJ3 = new TimePickerKt$TimePickerTextField$2$1(d11, i30, pVar3, null);
                c0691n.d0(objJ3);
            } else {
                d11 = d10;
                objJ3 = new TimePickerKt$TimePickerTextField$2$1(d11, i30, pVar3, null);
                c0691n.d0(objJ3);
            }
            c0691n.q(false);
            C0663c.e(c0691n, f15, (Function2) objJ3);
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            final androidx.compose.foundation.text.w wVar12 = wVar3;
            final androidx.compose.foundation.text.v vVar10 = vVar2;
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.TimePickerKt$TimePickerTextField$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i319) {
                    C3.p(pVar, wVar, function1, d11, i30, wVar12, vVar10, a10, interfaceC0683j2, C0663c.V(i10 | 1), i11);
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0068 A[Catch: NumberFormatException | IllegalArgumentException -> 0x00b6, TryCatch #0 {NumberFormatException | IllegalArgumentException -> 0x00b6, blocks: (B:13:0x004d, B:15:0x0055, B:17:0x005f, B:21:0x0070, B:25:0x007a, B:27:0x008f, B:29:0x0093, B:31:0x009f, B:35:0x00b3, B:34:0x00a7, B:30:0x0097, B:18:0x0068), top: B:38:0x004d }] */
    public static final void q(int i3, D3 d10, androidx.compose.ui.text.input.w wVar, androidx.compose.ui.text.input.w wVar2, int i10, Function1 function1) {
        int iV;
        androidx.compose.ui.text.f fVar = wVar.f12344a;
        if (kotlin.jvm.internal.h.b(fVar.f12237a, wVar2.f12344a.f12237a)) {
            function1.invoke(wVar);
            return;
        }
        String str = fVar.f12237a;
        if (str.length() == 0) {
            if (i3 == 0) {
                d10.getClass();
                d10.f9845f.setValue(false);
                d10.f9846g.l((0 * 0.5235988f) - 1.5707964f);
            } else {
                d10.f9847h.l((0 * 0.10471976f) - 1.5707964f);
            }
            function1.invoke(androidx.compose.ui.text.input.w.b(wVar, ""));
            return;
        }
        try {
            if (str.length() == 3) {
                long j2 = wVar.f12345b;
                int i11 = androidx.compose.ui.text.A.c;
                if (((int) (j2 >> 32)) == 1) {
                    iV = F0.a.v(str.charAt(0));
                } else {
                    iV = Integer.parseInt(str);
                }
            } else {
                iV = Integer.parseInt(str);
            }
            if (iV <= i10) {
                if (i3 == 0) {
                    d10.getClass();
                    d10.f9845f.setValue(Boolean.valueOf(iV >= 12));
                    d10.f9846g.l(((iV % 12) * 0.5235988f) - 1.5707964f);
                    if (iV > 1 && !d10.f9841a) {
                        d10.h(1);
                    }
                } else {
                    d10.f9847h.l((iV * 0.10471976f) - 1.5707964f);
                }
                if (str.length() > 2) {
                    wVar = androidx.compose.ui.text.input.w.b(wVar, String.valueOf(str.charAt(0)));
                }
                function1.invoke(wVar);
            }
        } catch (NumberFormatException | IllegalArgumentException unused) {
        }
    }

    public static final Pair r(float f10, float f11) {
        if (Math.abs(f10 - f11) <= 3.141592653589793d) {
            return new Pair(Float.valueOf(f10), Float.valueOf(f11));
        }
        double d10 = f10;
        if (d10 > 3.141592653589793d && f11 < 3.141592653589793d) {
            f11 += 6.2831855f;
        } else if (d10 < 3.141592653589793d && f11 > 3.141592653589793d) {
            f10 += 6.2831855f;
        }
        return new Pair(Float.valueOf(f10), Float.valueOf(f11));
    }

    public static final String s(int i3, boolean z10, int i10, InterfaceC0683j interfaceC0683j) {
        int i11;
        if (i3 == 1) {
            i11 = R.string.m3c_time_picker_minute_suffix;
        } else {
            i11 = z10 ? R.string.m3c_time_picker_hour_24h_suffix : R.string.m3c_time_picker_hour_suffix;
        }
        Object[] objArr = {Integer.valueOf(i10)};
        String strL = AbstractC0581j.L(interfaceC0683j, i11);
        Locale locale = ((Configuration) ((C0691n) interfaceC0683j).k(androidx.compose.ui.platform.N.f11851a)).getLocales().get(0);
        if (locale == null) {
            locale = Locale.getDefault();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 1);
        return String.format(locale, strL, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }
}
