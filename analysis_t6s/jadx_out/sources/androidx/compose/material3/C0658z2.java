package androidx.compose.material3;

import androidx.compose.animation.AbstractC0398d;
import androidx.compose.animation.C0411q;
import androidx.compose.animation.InterfaceC0408n;
import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.graphics.C0737u;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.material3.z2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0658z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0658z2 f10596a = new C0658z2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f10597b;
    public static final float c;

    static {
        float f10 = p285y.J.f38570a;
        f10597b = p285y.J.f38575g;
        c = p285y.J.k;
    }

    public static C0650x2 c(C0691n c0691n) {
        c0691n.U(679457321);
        C0562f0 c0562f0 = (C0562f0) c0691n.k(AbstractC0572h0.f10251a);
        C0650x2 c0650x2 = c0562f0.k0;
        if (c0650x2 == null) {
            ColorSchemeKeyTokens colorSchemeKeyTokens = p285y.J.f38576h;
            long jC = AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens);
            long jC2 = AbstractC0572h0.c(c0562f0, p285y.J.f38577i);
            ColorSchemeKeyTokens colorSchemeKeyTokens2 = p285y.J.f38574f;
            long jC3 = AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens2);
            long j = c0562f0.f10206p;
            long jC4 = AbstractC0572h0.c(c0562f0, p285y.J.j);
            long jC5 = AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens2);
            long jC6 = AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens);
            ColorSchemeKeyTokens colorSchemeKeyTokens3 = p285y.J.f38571b;
            C0650x2 c0650x3 = new C0650x2(jC, jC2, jC3, j, jC4, jC5, jC6, C0737u.b(p285y.J.c, AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens3)), C0737u.b(p285y.J.f38572d, AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens2)), c0562f0.f10206p, AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens3), AbstractC0572h0.c(c0562f0, colorSchemeKeyTokens2));
            c0562f0.k0 = c0650x3;
            c0650x2 = c0650x3;
        }
        c0691n.q(false);
        return c0650x2;
    }

    public final void a(InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1273041460);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.f(this) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i10 & 3) == 2 && c0691n.z()) {
            c0691n.N();
        } else {
            androidx.compose.ui.graphics.vector.e eVarB = Q3.l.f4205a;
            if (eVarB == null) {
                androidx.compose.ui.graphics.vector.d dVar = new androidx.compose.ui.graphics.vector.d("Filled.Check", false);
                EmptyList emptyList = androidx.compose.ui.graphics.vector.v.f11349a;
                androidx.compose.ui.graphics.Y y6 = new androidx.compose.ui.graphics.Y(C0737u.f11260b);
                ArrayList arrayList = new ArrayList(32);
                arrayList.add(new androidx.compose.ui.graphics.vector.i(9.0f, 16.17f));
                arrayList.add(new androidx.compose.ui.graphics.vector.h(4.83f, 12.0f));
                arrayList.add(new androidx.compose.ui.graphics.vector.l(-1.42f, 1.41f));
                arrayList.add(new androidx.compose.ui.graphics.vector.h(9.0f, 19.0f));
                arrayList.add(new androidx.compose.ui.graphics.vector.h(21.0f, 7.0f));
                arrayList.add(new androidx.compose.ui.graphics.vector.l(-1.41f, -1.41f));
                arrayList.add(androidx.compose.ui.graphics.vector.g.f11321a);
                androidx.compose.ui.graphics.vector.d.a(dVar, arrayList, y6);
                eVarB = dVar.b();
                Q3.l.f4205a = eVarB;
            }
            AbstractC0613p1.b(eVarB, null, androidx.compose.foundation.layout.j0.l(androidx.compose.ui.m.f11532a, c), 0L, c0691n, 48, 8);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SegmentedButtonDefaults$ActiveIcon$1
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
                    this.$tmp0_rcvr.a(interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:46:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:55:0x010f  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v3, types: [androidx.compose.material3.SegmentedButtonDefaults$Icon$1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.compose.material3.SegmentedButtonDefaults$Icon$2, kotlin.jvm.internal.Lambda] */
    public final void b(final boolean z10, Function2 function2, Function2 function3, InterfaceC0683j interfaceC0683j, final int i3, final int i10) {
        boolean z11;
        int i11;
        Function2 function4;
        int i12;
        Function2 function5;
        int i13;
        final Function2 function6;
        final Function2 function7;
        final Function2 function8;
        C0699r0 c0699r0S;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(683517296);
        if ((i10 & 1) != 0) {
            i11 = i3 | 6;
            z11 = z10;
        } else {
            z11 = z10;
            if ((i3 & 6) == 0) {
                i11 = (c0691n.g(z11) ? 4 : 2) | i3;
            } else {
                i11 = i3;
            }
        }
        int i14 = i10 & 2;
        if (i14 == 0) {
            if ((i3 & 48) == 0) {
                function4 = function2;
                i11 |= c0691n.h(function4) ? 32 : 16;
            }
            i12 = i10 & 4;
            if (i12 != 0) {
                if ((i3 & 384) == 0) {
                    function5 = function3;
                    if (c0691n.h(function5)) {
                        i13 = 256;
                    } else {
                        i13 = 128;
                    }
                    i11 |= i13;
                }
                if ((i11 & 147) == 146 || !c0691n.z()) {
                    if (i14 != 0) {
                        function6 = AbstractC0617q0.f10409a;
                    } else {
                        function6 = function4;
                    }
                    if (i12 != 0) {
                        function7 = null;
                    } else {
                        function7 = function5;
                    }
                    if (function7 == null) {
                        c0691n.U(-905565055);
                        AbstractC0398d.g(z11, null, androidx.compose.animation.x.f(AbstractC0374b.x(350, 0, null, 6), 2).a(new androidx.compose.animation.B(new androidx.compose.animation.S((androidx.compose.animation.E) null, (androidx.compose.animation.O) null, (C0411q) null, new androidx.compose.animation.J(CropImageView.DEFAULT_ASPECT_RATIO, androidx.compose.ui.graphics.C.h(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), AbstractC0374b.x(350, 0, null, 6)), (LinkedHashMap) null, 55))), androidx.compose.animation.C.f8099a, null, androidx.compose.runtime.internal.b.b(c0691n, -750750819, new p051dc.o() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$1
                            {
                                super(3);
                            }

                            @Override // p051dc.o
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((InterfaceC0408n) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(InterfaceC0408n interfaceC0408n, InterfaceC0683j interfaceC0683j2, int i15) {
                                function6.invoke(interfaceC0683j2, 0);
                            }
                        }), c0691n, (i11 & 14) | 196608, 18);
                        c0691n = c0691n;
                        c0691n.q(false);
                    } else {
                        c0691n.U(-905564577);
                        AbstractC0398d.j(Boolean.valueOf(z10), null, null, null, androidx.compose.runtime.internal.b.b(c0691n, -1364873619, new p051dc.o() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // p051dc.o
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke(((Boolean) obj).booleanValue(), (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(boolean z12, InterfaceC0683j interfaceC0683j2, int i15) {
                                Function2 function9;
                                if ((i15 & 6) == 0) {
                                    i15 |= ((C0691n) interfaceC0683j2).g(z12) ? 4 : 2;
                                }
                                if ((i15 & 19) == 18) {
                                    C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                    if (c0691n2.z()) {
                                        c0691n2.N();
                                        return;
                                    }
                                }
                                C0691n c0691n3 = (C0691n) interfaceC0683j2;
                                if (z12) {
                                    c0691n3.U(-412602680);
                                    function9 = function6;
                                } else {
                                    c0691n3.U(-412602659);
                                    function9 = function7;
                                }
                                function9.invoke(c0691n3, 0);
                                c0691n3.q(false);
                            }
                        }), c0691n, (i11 & 14) | 24576, 14);
                        c0691n.q(false);
                    }
                    function8 = function7;
                } else {
                    c0691n.N();
                    function6 = function4;
                    function8 = function5;
                }
                c0699r0S = c0691n.s();
                if (c0699r0S != null) {
                    c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$3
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
                            this.$tmp0_rcvr.b(z10, function6, function8, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                        }
                    };
                }
            }
            i11 |= 384;
            function5 = function3;
            if ((i11 & 147) == 146) {
                if (i14 != 0) {
                    function6 = AbstractC0617q0.f10409a;
                } else {
                    function6 = function4;
                }
                if (i12 != 0) {
                    function7 = null;
                } else {
                    function7 = function5;
                }
                if (function7 == null) {
                    c0691n.U(-905565055);
                    AbstractC0398d.g(z11, null, androidx.compose.animation.x.f(AbstractC0374b.x(350, 0, null, 6), 2).a(new androidx.compose.animation.B(new androidx.compose.animation.S((androidx.compose.animation.E) null, (androidx.compose.animation.O) null, (C0411q) null, new androidx.compose.animation.J(CropImageView.DEFAULT_ASPECT_RATIO, androidx.compose.ui.graphics.C.h(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), AbstractC0374b.x(350, 0, null, 6)), (LinkedHashMap) null, 55))), androidx.compose.animation.C.f8099a, null, androidx.compose.runtime.internal.b.b(c0691n, -750750819, new p051dc.o() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$1
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((InterfaceC0408n) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0408n interfaceC0408n, InterfaceC0683j interfaceC0683j2, int i15) {
                            function6.invoke(interfaceC0683j2, 0);
                        }
                    }), c0691n, (i11 & 14) | 196608, 18);
                    c0691n = c0691n;
                    c0691n.q(false);
                } else {
                    c0691n.U(-905564577);
                    AbstractC0398d.j(Boolean.valueOf(z10), null, null, null, androidx.compose.runtime.internal.b.b(c0691n, -1364873619, new p051dc.o() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke(((Boolean) obj).booleanValue(), (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(boolean z12, InterfaceC0683j interfaceC0683j2, int i15) {
                            Function2 function9;
                            if ((i15 & 6) == 0) {
                                i15 |= ((C0691n) interfaceC0683j2).g(z12) ? 4 : 2;
                            }
                            if ((i15 & 19) == 18) {
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (z12) {
                                c0691n3.U(-412602680);
                                function9 = function6;
                            } else {
                                c0691n3.U(-412602659);
                                function9 = function7;
                            }
                            function9.invoke(c0691n3, 0);
                            c0691n3.q(false);
                        }
                    }), c0691n, (i11 & 14) | 24576, 14);
                    c0691n.q(false);
                }
                function8 = function7;
            } else {
                if (i14 != 0) {
                    function6 = AbstractC0617q0.f10409a;
                } else {
                    function6 = function4;
                }
                if (i12 != 0) {
                    function7 = null;
                } else {
                    function7 = function5;
                }
                if (function7 == null) {
                    c0691n.U(-905565055);
                    AbstractC0398d.g(z11, null, androidx.compose.animation.x.f(AbstractC0374b.x(350, 0, null, 6), 2).a(new androidx.compose.animation.B(new androidx.compose.animation.S((androidx.compose.animation.E) null, (androidx.compose.animation.O) null, (C0411q) null, new androidx.compose.animation.J(CropImageView.DEFAULT_ASPECT_RATIO, androidx.compose.ui.graphics.C.h(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), AbstractC0374b.x(350, 0, null, 6)), (LinkedHashMap) null, 55))), androidx.compose.animation.C.f8099a, null, androidx.compose.runtime.internal.b.b(c0691n, -750750819, new p051dc.o() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$1
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((InterfaceC0408n) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0408n interfaceC0408n, InterfaceC0683j interfaceC0683j2, int i15) {
                            function6.invoke(interfaceC0683j2, 0);
                        }
                    }), c0691n, (i11 & 14) | 196608, 18);
                    c0691n = c0691n;
                    c0691n.q(false);
                } else {
                    c0691n.U(-905564577);
                    AbstractC0398d.j(Boolean.valueOf(z10), null, null, null, androidx.compose.runtime.internal.b.b(c0691n, -1364873619, new p051dc.o() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke(((Boolean) obj).booleanValue(), (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(boolean z12, InterfaceC0683j interfaceC0683j2, int i15) {
                            Function2 function9;
                            if ((i15 & 6) == 0) {
                                i15 |= ((C0691n) interfaceC0683j2).g(z12) ? 4 : 2;
                            }
                            if ((i15 & 19) == 18) {
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (z12) {
                                c0691n3.U(-412602680);
                                function9 = function6;
                            } else {
                                c0691n3.U(-412602659);
                                function9 = function7;
                            }
                            function9.invoke(c0691n3, 0);
                            c0691n3.q(false);
                        }
                    }), c0691n, (i11 & 14) | 24576, 14);
                    c0691n.q(false);
                }
                function8 = function7;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$3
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
                        this.$tmp0_rcvr.b(z10, function6, function8, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 48;
        function4 = function2;
        i12 = i10 & 4;
        if (i12 != 0) {
            if ((i3 & 384) == 0) {
                function5 = function3;
                if (c0691n.h(function5)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i11 |= i13;
            }
            if ((i11 & 147) == 146) {
                if (i14 != 0) {
                    function6 = AbstractC0617q0.f10409a;
                } else {
                    function6 = function4;
                }
                if (i12 != 0) {
                    function7 = null;
                } else {
                    function7 = function5;
                }
                if (function7 == null) {
                    c0691n.U(-905565055);
                    AbstractC0398d.g(z11, null, androidx.compose.animation.x.f(AbstractC0374b.x(350, 0, null, 6), 2).a(new androidx.compose.animation.B(new androidx.compose.animation.S((androidx.compose.animation.E) null, (androidx.compose.animation.O) null, (C0411q) null, new androidx.compose.animation.J(CropImageView.DEFAULT_ASPECT_RATIO, androidx.compose.ui.graphics.C.h(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), AbstractC0374b.x(350, 0, null, 6)), (LinkedHashMap) null, 55))), androidx.compose.animation.C.f8099a, null, androidx.compose.runtime.internal.b.b(c0691n, -750750819, new p051dc.o() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$1
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((InterfaceC0408n) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0408n interfaceC0408n, InterfaceC0683j interfaceC0683j2, int i15) {
                            function6.invoke(interfaceC0683j2, 0);
                        }
                    }), c0691n, (i11 & 14) | 196608, 18);
                    c0691n = c0691n;
                    c0691n.q(false);
                } else {
                    c0691n.U(-905564577);
                    AbstractC0398d.j(Boolean.valueOf(z10), null, null, null, androidx.compose.runtime.internal.b.b(c0691n, -1364873619, new p051dc.o() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke(((Boolean) obj).booleanValue(), (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(boolean z12, InterfaceC0683j interfaceC0683j2, int i15) {
                            Function2 function9;
                            if ((i15 & 6) == 0) {
                                i15 |= ((C0691n) interfaceC0683j2).g(z12) ? 4 : 2;
                            }
                            if ((i15 & 19) == 18) {
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (z12) {
                                c0691n3.U(-412602680);
                                function9 = function6;
                            } else {
                                c0691n3.U(-412602659);
                                function9 = function7;
                            }
                            function9.invoke(c0691n3, 0);
                            c0691n3.q(false);
                        }
                    }), c0691n, (i11 & 14) | 24576, 14);
                    c0691n.q(false);
                }
                function8 = function7;
            } else {
                if (i14 != 0) {
                    function6 = AbstractC0617q0.f10409a;
                } else {
                    function6 = function4;
                }
                if (i12 != 0) {
                    function7 = null;
                } else {
                    function7 = function5;
                }
                if (function7 == null) {
                    c0691n.U(-905565055);
                    AbstractC0398d.g(z11, null, androidx.compose.animation.x.f(AbstractC0374b.x(350, 0, null, 6), 2).a(new androidx.compose.animation.B(new androidx.compose.animation.S((androidx.compose.animation.E) null, (androidx.compose.animation.O) null, (C0411q) null, new androidx.compose.animation.J(CropImageView.DEFAULT_ASPECT_RATIO, androidx.compose.ui.graphics.C.h(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), AbstractC0374b.x(350, 0, null, 6)), (LinkedHashMap) null, 55))), androidx.compose.animation.C.f8099a, null, androidx.compose.runtime.internal.b.b(c0691n, -750750819, new p051dc.o() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$1
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((InterfaceC0408n) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(InterfaceC0408n interfaceC0408n, InterfaceC0683j interfaceC0683j2, int i15) {
                            function6.invoke(interfaceC0683j2, 0);
                        }
                    }), c0691n, (i11 & 14) | 196608, 18);
                    c0691n = c0691n;
                    c0691n.q(false);
                } else {
                    c0691n.U(-905564577);
                    AbstractC0398d.j(Boolean.valueOf(z10), null, null, null, androidx.compose.runtime.internal.b.b(c0691n, -1364873619, new p051dc.o() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // p051dc.o
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke(((Boolean) obj).booleanValue(), (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(boolean z12, InterfaceC0683j interfaceC0683j2, int i15) {
                            Function2 function9;
                            if ((i15 & 6) == 0) {
                                i15 |= ((C0691n) interfaceC0683j2).g(z12) ? 4 : 2;
                            }
                            if ((i15 & 19) == 18) {
                                C0691n c0691n2 = (C0691n) interfaceC0683j2;
                                if (c0691n2.z()) {
                                    c0691n2.N();
                                    return;
                                }
                            }
                            C0691n c0691n3 = (C0691n) interfaceC0683j2;
                            if (z12) {
                                c0691n3.U(-412602680);
                                function9 = function6;
                            } else {
                                c0691n3.U(-412602659);
                                function9 = function7;
                            }
                            function9.invoke(c0691n3, 0);
                            c0691n3.q(false);
                        }
                    }), c0691n, (i11 & 14) | 24576, 14);
                    c0691n.q(false);
                }
                function8 = function7;
            }
            c0699r0S = c0691n.s();
            if (c0699r0S != null) {
                c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$3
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
                        this.$tmp0_rcvr.b(z10, function6, function8, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                    }
                };
            }
        }
        i11 |= 384;
        function5 = function3;
        if ((i11 & 147) == 146) {
            if (i14 != 0) {
                function6 = AbstractC0617q0.f10409a;
            } else {
                function6 = function4;
            }
            if (i12 != 0) {
                function7 = null;
            } else {
                function7 = function5;
            }
            if (function7 == null) {
                c0691n.U(-905565055);
                AbstractC0398d.g(z11, null, androidx.compose.animation.x.f(AbstractC0374b.x(350, 0, null, 6), 2).a(new androidx.compose.animation.B(new androidx.compose.animation.S((androidx.compose.animation.E) null, (androidx.compose.animation.O) null, (C0411q) null, new androidx.compose.animation.J(CropImageView.DEFAULT_ASPECT_RATIO, androidx.compose.ui.graphics.C.h(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), AbstractC0374b.x(350, 0, null, 6)), (LinkedHashMap) null, 55))), androidx.compose.animation.C.f8099a, null, androidx.compose.runtime.internal.b.b(c0691n, -750750819, new p051dc.o() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$1
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((InterfaceC0408n) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0408n interfaceC0408n, InterfaceC0683j interfaceC0683j2, int i15) {
                        function6.invoke(interfaceC0683j2, 0);
                    }
                }), c0691n, (i11 & 14) | 196608, 18);
                c0691n = c0691n;
                c0691n.q(false);
            } else {
                c0691n.U(-905564577);
                AbstractC0398d.j(Boolean.valueOf(z10), null, null, null, androidx.compose.runtime.internal.b.b(c0691n, -1364873619, new p051dc.o() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke(((Boolean) obj).booleanValue(), (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(boolean z12, InterfaceC0683j interfaceC0683j2, int i15) {
                        Function2 function9;
                        if ((i15 & 6) == 0) {
                            i15 |= ((C0691n) interfaceC0683j2).g(z12) ? 4 : 2;
                        }
                        if ((i15 & 19) == 18) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (z12) {
                            c0691n3.U(-412602680);
                            function9 = function6;
                        } else {
                            c0691n3.U(-412602659);
                            function9 = function7;
                        }
                        function9.invoke(c0691n3, 0);
                        c0691n3.q(false);
                    }
                }), c0691n, (i11 & 14) | 24576, 14);
                c0691n.q(false);
            }
            function8 = function7;
        } else {
            if (i14 != 0) {
                function6 = AbstractC0617q0.f10409a;
            } else {
                function6 = function4;
            }
            if (i12 != 0) {
                function7 = null;
            } else {
                function7 = function5;
            }
            if (function7 == null) {
                c0691n.U(-905565055);
                AbstractC0398d.g(z11, null, androidx.compose.animation.x.f(AbstractC0374b.x(350, 0, null, 6), 2).a(new androidx.compose.animation.B(new androidx.compose.animation.S((androidx.compose.animation.E) null, (androidx.compose.animation.O) null, (C0411q) null, new androidx.compose.animation.J(CropImageView.DEFAULT_ASPECT_RATIO, androidx.compose.ui.graphics.C.h(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), AbstractC0374b.x(350, 0, null, 6)), (LinkedHashMap) null, 55))), androidx.compose.animation.C.f8099a, null, androidx.compose.runtime.internal.b.b(c0691n, -750750819, new p051dc.o() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$1
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((InterfaceC0408n) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0408n interfaceC0408n, InterfaceC0683j interfaceC0683j2, int i15) {
                        function6.invoke(interfaceC0683j2, 0);
                    }
                }), c0691n, (i11 & 14) | 196608, 18);
                c0691n = c0691n;
                c0691n.q(false);
            } else {
                c0691n.U(-905564577);
                AbstractC0398d.j(Boolean.valueOf(z10), null, null, null, androidx.compose.runtime.internal.b.b(c0691n, -1364873619, new p051dc.o() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // p051dc.o
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke(((Boolean) obj).booleanValue(), (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(boolean z12, InterfaceC0683j interfaceC0683j2, int i15) {
                        Function2 function9;
                        if ((i15 & 6) == 0) {
                            i15 |= ((C0691n) interfaceC0683j2).g(z12) ? 4 : 2;
                        }
                        if ((i15 & 19) == 18) {
                            C0691n c0691n2 = (C0691n) interfaceC0683j2;
                            if (c0691n2.z()) {
                                c0691n2.N();
                                return;
                            }
                        }
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (z12) {
                            c0691n3.U(-412602680);
                            function9 = function6;
                        } else {
                            c0691n3.U(-412602659);
                            function9 = function7;
                        }
                        function9.invoke(c0691n3, 0);
                        c0691n3.q(false);
                    }
                }), c0691n, (i11 & 14) | 24576, 14);
                c0691n.q(false);
            }
            function8 = function7;
        }
        c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.SegmentedButtonDefaults$Icon$3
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
                    this.$tmp0_rcvr.b(z10, function6, function8, interfaceC0683j2, C0663c.V(i3 | 1), i10);
                }
            };
        }
    }
}
