package androidx.compose.material3;

import androidx.compose.animation.AbstractC0398d;
import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.foundation.AbstractC0446i;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.AbstractC0468t;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.C0713x;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.InterfaceC0688l0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.C0775g;
import androidx.compose.ui.node.InterfaceC0776h;
import com.iflytek.sparkchain.utils.DataUtil;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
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
public abstract class K0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.compose.foundation.layout.W f9922b;
    public static final androidx.compose.foundation.layout.W c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.foundation.layout.W f9921a = AbstractC0451b.c(24, 20, CropImageView.DEFAULT_ASPECT_RATIO, 8, 4);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f9923d = 60;

    static {
        float f10 = 64;
        float f11 = 12;
        f9922b = AbstractC0451b.c(f10, CropImageView.DEFAULT_ASPECT_RATIO, f11, CropImageView.DEFAULT_ASPECT_RATIO, 10);
        c = AbstractC0451b.c(f10, CropImageView.DEFAULT_ASPECT_RATIO, f11, f11, 2);
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1, kotlin.jvm.internal.Lambda] */
    public static final void a(androidx.compose.foundation.lazy.r rVar, final Long l3, final Long l10, final Function2 function2, final Function1 function1, final M m2, final p119ic.i iVar, final C0 c10, final D2 d10, final C0656z0 c0656z0, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        Long l11;
        Long l12;
        Function2 function3;
        D2 d11;
        Object dateRangePickerKt$VerticalMonthsList$2$1;
        final androidx.compose.foundation.lazy.r rVar2 = rVar;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(1257365001);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.f(rVar2) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            l11 = l3;
            i10 |= c0691n.f(l11) ? 32 : 16;
        } else {
            l11 = l3;
        }
        if ((i3 & 384) == 0) {
            l12 = l10;
            i10 |= c0691n.f(l12) ? 256 : 128;
        } else {
            l12 = l10;
        }
        if ((i3 & 3072) == 0) {
            function3 = function2;
            i10 |= c0691n.h(function3) ? 2048 : 1024;
        } else {
            function3 = function2;
        }
        if ((i3 & 24576) == 0) {
            i10 |= c0691n.h(function1) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i10 |= c0691n.h(m2) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((1572864 & i3) == 0) {
            i10 |= c0691n.h(iVar) ? 1048576 : 524288;
        }
        if ((12582912 & i3) == 0) {
            i10 |= (16777216 & i3) == 0 ? c0691n.f(c10) : c0691n.h(c10) ? 8388608 : 4194304;
        }
        if ((100663296 & i3) == 0) {
            d11 = d10;
            i10 |= c0691n.f(d11) ? 67108864 : 33554432;
        } else {
            d11 = d10;
        }
        if ((805306368 & i3) == 0) {
            i10 |= c0691n.f(c0656z0) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
        }
        int i11 = i10;
        if ((i11 & 306783379) == 306783378 && c0691n.z()) {
            c0691n.N();
        } else {
            final L lH = m2.h();
            c0691n.U(1454981403);
            boolean zF = c0691n.f(iVar);
            Object objJ = c0691n.J();
            androidx.compose.runtime.T t3 = C0681i.f10754a;
            if (zF || objJ == t3) {
                objJ = m2.e(iVar.f31153a, 1);
                c0691n.d0(objJ);
            }
            final O o3 = (O) objJ;
            c0691n.q(false);
            final Long l13 = l11;
            final Long l14 = l12;
            final Function2 function4 = function3;
            final D2 d12 = d11;
            z3.a(Q3.a((O3) c0691n.k(Q3.f9996a), AbstractC2192g.f38847g), androidx.compose.runtime.internal.b.b(c0691n, 1090773432, new Function2() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1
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
                    C0691n c0691n3 = (C0691n) interfaceC0683j2;
                    Object objJ2 = androidx.appcompat.widget.d1.j(c0691n3, 773894976, -492369756);
                    Object obj = C0681i.f10754a;
                    if (objJ2 == obj) {
                        objJ2 = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n3), c0691n3);
                    }
                    c0691n3.q(false);
                    final kotlinx.coroutines.internal.e eVar = ((C0713x) objJ2).f10992a;
                    c0691n3.q(false);
                    String strL = AbstractC0581j.L(c0691n3, R.string.m3c_date_range_picker_scroll_to_previous_month);
                    String strL2 = AbstractC0581j.L(c0691n3, R.string.m3c_date_range_picker_scroll_to_next_month);
                    c0691n3.U(1645720805);
                    boolean zF2 = c0691n3.f(l13) | c0691n3.f(l14) | c0691n3.f(function4);
                    final Long l15 = l13;
                    final Long l16 = l14;
                    final Function2 function5 = function4;
                    Object objJ3 = c0691n3.J();
                    if (zF2 || objJ3 == obj) {
                        objJ3 = new Function1() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$onDateSelectionChange$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke(((Number) obj2).longValue());
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(long j) {
                                Long l17 = l15;
                                Long l18 = l16;
                                Function2 function6 = function5;
                                androidx.compose.foundation.layout.W w = K0.f9921a;
                                if ((l17 == null && l18 == null) || (l17 != null && l18 != null)) {
                                    function6.invoke(Long.valueOf(j), null);
                                } else if (l17 == null || j < l17.longValue()) {
                                    function6.invoke(Long.valueOf(j), null);
                                } else {
                                    function6.invoke(l17, Long.valueOf(j));
                                }
                            }
                        };
                        c0691n3.d0(objJ3);
                    }
                    final Function1 function6 = (Function1) objJ3;
                    c0691n3.q(false);
                    final androidx.compose.foundation.lazy.r rVar3 = rVar2;
                    androidx.compose.foundation.layout.W w = K0.f9921a;
                    final List listB0 = kotlin.collections.t.b0(new androidx.compose.ui.semantics.d(strL, new p051dc.a() { // from class: androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollUpAction$1

                        /* JADX INFO: renamed from: androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollUpAction$1$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                        @Wb.c(c = "androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollUpAction$1$1", f = "DateRangePicker.kt", l = {1064}, m = "invokeSuspend")
                        public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                            final /* synthetic */ androidx.compose.foundation.lazy.r $state;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(androidx.compose.foundation.lazy.r rVar, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$state = rVar;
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
                                    androidx.compose.foundation.lazy.r rVar = this.$state;
                                    int iG = rVar.g() - 1;
                                    this.label = 1;
                                    if (androidx.compose.foundation.lazy.r.j(rVar, iG, this) == coroutineSingletons) {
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
                            if (rVar3.c()) {
                                kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(rVar3, null), 3);
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            return Boolean.valueOf(z10);
                        }
                    }), new androidx.compose.ui.semantics.d(strL2, new p051dc.a() { // from class: androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollDownAction$1

                        /* JADX INFO: renamed from: androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollDownAction$1$1, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                        @Wb.c(c = "androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollDownAction$1$1", f = "DateRangePicker.kt", l = {1074}, m = "invokeSuspend")
                        public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
                            final /* synthetic */ androidx.compose.foundation.lazy.r $state;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(androidx.compose.foundation.lazy.r rVar, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$state = rVar;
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
                                    androidx.compose.foundation.lazy.r rVar = this.$state;
                                    int iG = rVar.g() + 1;
                                    this.label = 1;
                                    if (androidx.compose.foundation.lazy.r.j(rVar, iG, this) == coroutineSingletons) {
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
                            if (rVar3.a()) {
                                kotlinx.coroutines.D.A(eVar, null, null, new AnonymousClass1(rVar3, null), 3);
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            return Boolean.valueOf(z10);
                        }
                    }));
                    androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(androidx.compose.ui.m.f11532a, false, new Function1() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((androidx.compose.ui.semantics.v) obj2);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(androidx.compose.ui.semantics.v vVar) {
                            androidx.compose.ui.semantics.t.t(vVar, new androidx.compose.ui.semantics.i(new p051dc.a() { // from class: androidx.compose.material3.DateRangePickerKt.VerticalMonthsList.1.1.1
                                @Override // p051dc.a
                                public final Float invoke() {
                                    return Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
                                }
                            }, new p051dc.a() { // from class: androidx.compose.material3.DateRangePickerKt.VerticalMonthsList.1.1.2
                                @Override // p051dc.a
                                public final Float invoke() {
                                    return Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
                                }
                            }, false));
                        }
                    });
                    androidx.compose.foundation.lazy.r rVar4 = rVar2;
                    c0691n3.U(1645721776);
                    boolean zH = c0691n3.h(iVar) | c0691n3.h(m2) | c0691n3.f(o3) | c0691n3.h(c10) | c0691n3.h(listB0) | c0691n3.f(c0656z0) | c0691n3.f(l13) | c0691n3.f(l14) | c0691n3.f(function6) | c0691n3.f(lH) | c0691n3.f(d12);
                    final p119ic.i iVar2 = iVar;
                    final M m3 = m2;
                    final O o5 = o3;
                    final Long l17 = l13;
                    final Long l18 = l14;
                    final L l19 = lH;
                    final C0 c11 = c10;
                    final D2 d13 = d12;
                    final C0656z0 c0656z1 = c0656z0;
                    Object objJ4 = c0691n3.J();
                    if (zH || objJ4 == obj) {
                        Function1 function7 = new Function1() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((androidx.compose.foundation.lazy.o) obj2);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.foundation.lazy.o oVar) {
                                p119ic.i iVar3 = iVar2;
                                float f10 = F0.f9860a;
                                int i13 = ((iVar3.f31154b - iVar3.f31153a) + 1) * 12;
                                final M m10 = m3;
                                final O o8 = o5;
                                final Long l20 = l17;
                                final Long l21 = l18;
                                final Function1 function8 = function6;
                                final L l22 = l19;
                                final C0 c12 = c11;
                                final D2 d14 = d13;
                                final C0656z0 c0656z2 = c0656z1;
                                final List<androidx.compose.ui.semantics.d> list = listB0;
                                androidx.compose.foundation.lazy.o.a(oVar, i13, new androidx.compose.runtime.internal.a(-1413501381, new p051dc.p() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$2$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(4);
                                    }

                                    @Override // p051dc.p
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                                        invoke((androidx.compose.foundation.lazy.b) obj2, ((Number) obj3).intValue(), (InterfaceC0683j) obj4, ((Number) obj5).intValue());
                                        return kotlin.m.f33901a;
                                    }

                                    /* JADX WARN: Code duplicated, block: B:64:0x0180  */
                                    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$2$1$1$1$1, kotlin.jvm.internal.Lambda] */
                                    public final void invoke(androidx.compose.foundation.lazy.b bVar, int i14, InterfaceC0683j interfaceC0683j3, int i15) {
                                        androidx.compose.foundation.lazy.b bVar2;
                                        int i16;
                                        boolean z10;
                                        C0691n c0691n4;
                                        boolean z11;
                                        E2 e10;
                                        E2 e11;
                                        if ((i15 & 6) == 0) {
                                            bVar2 = bVar;
                                            i16 = i15 | (((C0691n) interfaceC0683j3).f(bVar2) ? 4 : 2);
                                        } else {
                                            bVar2 = bVar;
                                            i16 = i15;
                                        }
                                        if ((i15 & 48) == 0) {
                                            i16 |= ((C0691n) interfaceC0683j3).d(i14) ? 32 : 16;
                                        }
                                        if ((i16 & 147) == 146) {
                                            C0691n c0691n5 = (C0691n) interfaceC0683j3;
                                            if (c0691n5.z()) {
                                                c0691n5.N();
                                                return;
                                            }
                                        }
                                        final O oK = m10.k(o8, i14);
                                        androidx.compose.ui.p pVarA = androidx.compose.foundation.lazy.b.a(bVar2);
                                        Long l23 = l20;
                                        Long l24 = l21;
                                        Function1 function9 = function8;
                                        L l25 = l22;
                                        final C0 c13 = c12;
                                        D2 d15 = d14;
                                        final C0656z0 c0656z3 = c0656z2;
                                        final List<androidx.compose.ui.semantics.d> list2 = list;
                                        M m11 = m10;
                                        C0691n c0691n6 = (C0691n) interfaceC0683j3;
                                        c0691n6.U(-483455358);
                                        androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n6);
                                        c0691n6.U(-1323940314);
                                        int i17 = c0691n6.f10798P;
                                        InterfaceC0688l0 interfaceC0688l0M = c0691n6.m();
                                        InterfaceC0776h.f11724n1.getClass();
                                        p051dc.a aVar = C0775g.f11719b;
                                        androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarA);
                                        c0691n6.X();
                                        if (c0691n6.f10797O) {
                                            c0691n6.l(aVar);
                                        } else {
                                            c0691n6.g0();
                                        }
                                        C0663c.R(c0691n6, hA, C0775g.f11722f);
                                        C0663c.R(c0691n6, interfaceC0688l0M, C0775g.f11721e);
                                        Function2 function10 = C0775g.f11723g;
                                        if (c0691n6.f10797O || !kotlin.jvm.internal.h.b(c0691n6.J(), Integer.valueOf(i17))) {
                                            androidx.appcompat.widget.d1.v(i17, c0691n6, i17, function10);
                                        }
                                        androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n6), c0691n6, 2058660585);
                                        z3.a(Q3.a((O3) c0691n6.k(Q3.f9996a), AbstractC2192g.f38862z), androidx.compose.runtime.internal.b.b(c0691n6, 1622100276, new Function2() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$2$1$1$1$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                                invoke((InterfaceC0683j) obj2, ((Number) obj3).intValue());
                                                return kotlin.m.f33901a;
                                            }

                                            public final void invoke(InterfaceC0683j interfaceC0683j4, int i18) {
                                                if ((i18 & 3) == 2) {
                                                    C0691n c0691n7 = (C0691n) interfaceC0683j4;
                                                    if (c0691n7.z()) {
                                                        c0691n7.N();
                                                        return;
                                                    }
                                                }
                                                C0 c14 = c13;
                                                long j = oK.f9953e;
                                                Locale localeF = AbstractC0581j.F(interfaceC0683j4);
                                                D0 d16 = (D0) c14;
                                                d16.getClass();
                                                String strK = AbstractC0581j.K(j, "yMMMM", localeF, d16.f9839a);
                                                if (strK == null) {
                                                    strK = "-";
                                                }
                                                String str = strK;
                                                androidx.compose.ui.p pVarF = AbstractC0446i.f(AbstractC0451b.m(androidx.compose.ui.m.f11532a, K0.f9921a), new p051dc.a() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$2$1$1$1$1.1
                                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                    public final void m220invoke() {
                                                    }

                                                    @Override // p051dc.a
                                                    public /* bridge */ /* synthetic */ Object invoke() {
                                                        m220invoke();
                                                        return kotlin.m.f33901a;
                                                    }
                                                });
                                                C0691n c0691n8 = (C0691n) interfaceC0683j4;
                                                c0691n8.U(413139989);
                                                boolean zH2 = c0691n8.h(list2);
                                                final List<androidx.compose.ui.semantics.d> list3 = list2;
                                                Object objJ5 = c0691n8.J();
                                                if (zH2 || objJ5 == C0681i.f10754a) {
                                                    objJ5 = new Function1() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$2$1$1$1$1$2$1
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
                                                            List<androidx.compose.ui.semantics.d> list4 = list3;
                                                            kotlin.reflect.y[] yVarArr = androidx.compose.ui.semantics.t.f12164a;
                                                            androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.j.f12123u;
                                                            kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[21];
                                                            uVar.a(vVar, list4);
                                                        }
                                                    };
                                                    c0691n8.d0(objJ5);
                                                }
                                                c0691n8.q(false);
                                                z3.b(str, androidx.compose.ui.semantics.n.b(pVarF, false, (Function1) objJ5), c0656z3.f10578e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0691n8, 0, 0, 131064);
                                            }
                                        }), c0691n6, 48);
                                        c0691n6.U(-1455463505);
                                        if (l23 == null || l24 == null) {
                                            z10 = false;
                                            c0691n4 = c0691n6;
                                            z11 = true;
                                            e10 = null;
                                        } else {
                                            c0691n6.U(-1455463352);
                                            boolean zF3 = c0691n6.f(l23) | c0691n6.f(l24);
                                            Object objJ5 = c0691n6.J();
                                            if (zF3 || objJ5 == C0681i.f10754a) {
                                                L lB = m11.b(l23.longValue());
                                                z11 = true;
                                                L lB2 = m11.b(l24.longValue());
                                                long j = lB.f9932d;
                                                long j2 = oK.f9954f;
                                                int i18 = oK.f9952d;
                                                if (j <= j2) {
                                                    long j3 = lB2.f9932d;
                                                    long j9 = oK.f9953e;
                                                    if (j3 < j9) {
                                                        e11 = null;
                                                    } else {
                                                        boolean z12 = j >= j9;
                                                        boolean z13 = j3 <= j2;
                                                        int i19 = z12 ? (lB.c + i18) - 1 : i18;
                                                        int i20 = (i18 + (z13 ? lB2.c : oK.c)) - 1;
                                                        e11 = new E2(ve.a.k(i19 % 7, i19 / 7), ve.a.k(i20 % 7, i20 / 7), z12, z13);
                                                    }
                                                } else {
                                                    e11 = null;
                                                }
                                                c0691n4 = c0691n6;
                                                c0691n4.d0(e11);
                                                objJ5 = e11;
                                            } else {
                                                c0691n4 = c0691n6;
                                                z11 = true;
                                            }
                                            z10 = false;
                                            c0691n4.q(false);
                                            e10 = (E2) objJ5;
                                        }
                                        c0691n4.q(z10);
                                        F0.f(oK, function9, l25.f9932d, l23, l24, e10, c13, d15, c0656z3, c0691n4, 0);
                                        androidx.appcompat.widget.d1.A(c0691n4, z10, z11, z10, z10);
                                    }
                                }, true));
                            }
                        };
                        c0691n3.d0(function7);
                        objJ4 = function7;
                    }
                    c0691n3.q(false);
                    androidx.compose.foundation.lazy.a.a(pVarB, rVar4, null, false, null, null, null, false, (Function1) objJ4, c0691n3, 0, 252);
                }
            }), c0691n, 48);
            c0691n.U(1454985957);
            boolean zH = ((i11 & 14) == 4) | ((i11 & 57344) == 16384) | c0691n.h(m2) | c0691n.h(iVar);
            Object objJ2 = c0691n.J();
            if (zH || objJ2 == t3) {
                rVar2 = rVar;
                dateRangePickerKt$VerticalMonthsList$2$1 = new DateRangePickerKt$VerticalMonthsList$2$1(rVar2, function1, m2, iVar, null);
                c0691n.d0(dateRangePickerKt$VerticalMonthsList$2$1);
            } else {
                dateRangePickerKt$VerticalMonthsList$2$1 = objJ2;
                rVar2 = rVar;
            }
            c0691n.q(false);
            C0663c.e(c0691n, rVar2, (Function2) dateRangePickerKt$VerticalMonthsList$2$1);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$3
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
                    K0.a(rVar2, l3, l10, function2, function1, m2, iVar, c10, d10, c0656z0, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    public static final void b(final Long l3, final Long l10, final long j, final Function2 function2, final Function1 function1, final M m2, final p119ic.i iVar, final C0 c10, final D2 d10, final C0656z0 c0656z0, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        Function2 function3;
        Function1 function4;
        D2 d11;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-787063721);
        if ((i3 & 6) == 0) {
            i10 = (c0691n.f(l3) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 48) == 0) {
            i10 |= c0691n.f(l10) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i10 |= c0691n.e(j) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            function3 = function2;
            i10 |= c0691n.h(function3) ? 2048 : 1024;
        } else {
            function3 = function2;
        }
        if ((i3 & 24576) == 0) {
            function4 = function1;
            i10 |= c0691n.h(function4) ? 16384 : 8192;
        } else {
            function4 = function1;
        }
        if ((196608 & i3) == 0) {
            i10 |= c0691n.h(m2) ? 131072 : DataUtil.SIZE_64K;
        }
        if ((1572864 & i3) == 0) {
            i10 |= c0691n.h(iVar) ? 1048576 : 524288;
        }
        if ((12582912 & i3) == 0) {
            i10 |= (16777216 & i3) == 0 ? c0691n.f(c10) : c0691n.h(c10) ? 8388608 : 4194304;
        }
        if ((100663296 & i3) == 0) {
            d11 = d10;
            i10 |= c0691n.f(d11) ? 67108864 : 33554432;
        } else {
            d11 = d10;
        }
        if ((805306368 & i3) == 0) {
            i10 |= c0691n.f(c0656z0) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
        }
        if ((306783379 & i10) == 306783378 && c0691n.z()) {
            c0691n.N();
        } else {
            O oF = m2.f(j);
            androidx.compose.foundation.lazy.r rVarA = androidx.compose.foundation.lazy.t.a((((oF.f9950a - iVar.f31153a) * 12) + oF.f9951b) - 1, c0691n, 2);
            androidx.compose.ui.p pVarP = AbstractC0451b.p(androidx.compose.ui.m.f11532a, F0.c, CropImageView.DEFAULT_ASPECT_RATIO, 2);
            c0691n.U(-483455358);
            androidx.compose.ui.layout.H hA = AbstractC0468t.a(AbstractC0460k.c, androidx.compose.ui.b.f11025l, c0691n);
            c0691n.U(-1323940314);
            int i11 = c0691n.f10798P;
            InterfaceC0688l0 interfaceC0688l0M = c0691n.m();
            InterfaceC0776h.f11724n1.getClass();
            p051dc.a aVar = C0775g.f11719b;
            androidx.compose.runtime.internal.a aVarL = AbstractC0760q.l(pVarP);
            c0691n.X();
            if (c0691n.f10797O) {
                c0691n.l(aVar);
            } else {
                c0691n.g0();
            }
            C0663c.R(c0691n, hA, C0775g.f11722f);
            C0663c.R(c0691n, interfaceC0688l0M, C0775g.f11721e);
            Function2 function5 = C0775g.f11723g;
            if (c0691n.f10797O || !kotlin.jvm.internal.h.b(c0691n.J(), Integer.valueOf(i11))) {
                androidx.appcompat.widget.d1.v(i11, c0691n, i11, function5);
            }
            androidx.appcompat.widget.d1.w(0, aVarL, new androidx.compose.runtime.x0(c0691n), c0691n, 2058660585);
            F0.h(c0656z0, m2, c0691n, ((i10 >> 27) & 14) | ((i10 >> 12) & 112));
            a(rVarA, l3, l10, function3, function4, m2, iVar, c10, d11, c0656z0, c0691n, ((i10 << 3) & 1008) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | (29360128 & i10) | (234881024 & i10) | (i10 & 1879048192));
            androidx.appcompat.widget.d1.A(c0691n, false, true, false, false);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePickerContent$2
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
                    K0.b(l3, l10, j, function2, function1, m2, iVar, c10, d10, c0656z0, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    /* JADX WARN: Type inference failed for: r6v5, types: [androidx.compose.material3.DateRangePickerKt$SwitchableDateEntryContent$2, kotlin.jvm.internal.Lambda] */
    public static final void c(final Long l3, final Long l10, final long j, final int i3, final Function2 function2, final Function1 function1, final M m2, final p119ic.i iVar, final C0 c10, final D2 d10, final C0656z0 c0656z0, InterfaceC0683j interfaceC0683j, final int i10, final int i11) {
        int i12;
        Function1 function3;
        final M m3;
        final p119ic.i iVar2;
        D2 d11;
        int i13;
        C0691n c0691n;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(-532789335);
        if ((i10 & 6) == 0) {
            i12 = (c0691n2.f(l3) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c0691n2.f(l10) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= c0691n2.e(j) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c0691n2.d(i3) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c0691n2.h(function2) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            function3 = function1;
            i12 |= c0691n2.h(function3) ? 131072 : DataUtil.SIZE_64K;
        } else {
            function3 = function1;
        }
        if ((1572864 & i10) == 0) {
            m3 = m2;
            i12 |= c0691n2.h(m3) ? 1048576 : 524288;
        } else {
            m3 = m2;
        }
        if ((12582912 & i10) == 0) {
            iVar2 = iVar;
            i12 |= c0691n2.h(iVar2) ? 8388608 : 4194304;
        } else {
            iVar2 = iVar;
        }
        if ((100663296 & i10) == 0) {
            i12 |= (134217728 & i10) == 0 ? c0691n2.f(c10) : c0691n2.h(c10) ? 67108864 : 33554432;
        }
        if ((805306368 & i10) == 0) {
            d11 = d10;
            i12 |= c0691n2.f(d11) ? 536870912 : ClientDefaults.MAX_MSG_SIZE;
        } else {
            d11 = d10;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (c0691n2.f(c0656z0) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i12 & 306783379) == 306783378 && (i13 & 3) == 2 && c0691n2.z()) {
            c0691n2.N();
            c0691n = c0691n2;
        } else {
            androidx.compose.animation.core.O oW = AbstractC0374b.w(7, null);
            final D2 d12 = d11;
            final Function1 function4 = function3;
            c0691n = c0691n2;
            AbstractC0398d.j(new P0(i3), androidx.compose.ui.semantics.n.b(androidx.compose.ui.m.f11532a, false, new Function1() { // from class: androidx.compose.material3.DateRangePickerKt$SwitchableDateEntryContent$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.semantics.v) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.ui.semantics.v vVar) {
                    androidx.compose.ui.semantics.t.j(vVar);
                }
            }), oW, null, androidx.compose.runtime.internal.b.b(c0691n2, -1026642619, new p051dc.o() { // from class: androidx.compose.material3.DateRangePickerKt$SwitchableDateEntryContent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // p051dc.o
                public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m219invokeQujVXRc(((P0) obj).f9978a, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                /* JADX INFO: renamed from: invoke-QujVXRc, reason: not valid java name */
                public final void m219invokeQujVXRc(int i14, InterfaceC0683j interfaceC0683j2, int i15) {
                    int i16;
                    if ((i15 & 6) == 0) {
                        i16 = i15 | (((C0691n) interfaceC0683j2).d(i14) ? 4 : 2);
                    } else {
                        i16 = i15;
                    }
                    if ((i16 & 19) == 18) {
                        C0691n c0691n3 = (C0691n) interfaceC0683j2;
                        if (c0691n3.z()) {
                            c0691n3.N();
                            return;
                        }
                    }
                    if (i14 == 0) {
                        C0691n c0691n4 = (C0691n) interfaceC0683j2;
                        c0691n4.U(-1168744807);
                        K0.b(l3, l10, j, function2, function4, m3, iVar2, c10, d12, c0656z0, c0691n4, 0);
                        c0691n4.q(false);
                        return;
                    }
                    if (i14 != 1) {
                        C0691n c0691n5 = (C0691n) interfaceC0683j2;
                        c0691n5.U(-1168743741);
                        c0691n5.q(false);
                    } else {
                        C0691n c0691n6 = (C0691n) interfaceC0683j2;
                        c0691n6.U(-1168744198);
                        I0.a(l3, l10, function2, m3, iVar2, c10, d12, c0656z0, c0691n6, 0);
                        c0691n6.q(false);
                    }
                }
            }), c0691n, ((i12 >> 9) & 14) | 24960, 8);
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.material3.DateRangePickerKt$SwitchableDateEntryContent$3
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
                    K0.c(l3, l10, j, i3, function2, function1, m2, iVar, c10, d10, c0656z0, interfaceC0683j2, C0663c.V(i10 | 1), C0663c.V(i11));
                }
            };
        }
    }
}
