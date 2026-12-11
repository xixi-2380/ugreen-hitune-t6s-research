package androidx.compose.animation.core;

import androidx.appcompat.widget.d1;
import androidx.compose.animation.EnterExitState;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.platform.C0817l0;
import com.yalantis.ucrop.view.CropImageView;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: renamed from: androidx.compose.animation.core.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0374b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0381i f8213a = new C0381i(Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0382j f8214b = new C0382j(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final C0383k c = new C0383k(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0384l f8215d = new C0384l(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0381i f8216e = new C0381i(Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0382j f8217f = new C0382j(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0383k f8218g = new C0383k(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0384l f8219h = new C0384l(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    public static final W A(Object obj, String str, InterfaceC0683j interfaceC0683j, int i3, int i10) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(2029166765);
        if ((i10 & 2) != 0) {
            str = null;
        }
        c0691n.U(-492369756);
        Object objJ = c0691n.J();
        Object obj2 = C0681i.f10754a;
        if (objJ == obj2) {
            objJ = new W(new I(obj), str, 0);
            c0691n.d0(objJ);
        }
        c0691n.q(false);
        final W w = (W) objJ;
        w.a(obj, c0691n, (i3 & 8) | 48 | (i3 & 14));
        c0691n.U(1951093734);
        boolean zF = c0691n.f(w);
        Object objJ2 = c0691n.J();
        if (zF || objJ2 == obj2) {
            objJ2 = new Function1() { // from class: androidx.compose.animation.core.TransitionKt$updateTransition$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final androidx.compose.runtime.F invoke(androidx.compose.runtime.G g3) {
                    return new X(w, 1);
                }
            };
            c0691n.d0(objJ2);
        }
        c0691n.q(false);
        C0663c.d(w, (Function1) objJ2, c0691n);
        c0691n.q(false);
        return w;
    }

    public static C0373a a(float f10) {
        return new C0373a(Float.valueOf(f10), b0.f8220a, Float.valueOf(0.01f), 8);
    }

    public static C0380h b(int i3, float f10, float f11) {
        if ((i3 & 2) != 0) {
            f11 = CropImageView.DEFAULT_ASPECT_RATIO;
        }
        return new C0380h(b0.f8220a, Float.valueOf(f10), new C0381i(f11), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public static final Object c(float f10, float f11, float f12, InterfaceC0379g interfaceC0379g, final Function2 function2, ContinuationImpl continuationImpl) {
        final a0 a0Var = b0.f8220a;
        Float f13 = new Float(f10);
        Float f14 = new Float(f11);
        AbstractC0385m abstractC0385mC = (AbstractC0385m) a0Var.f8211a.invoke(new Float(f12));
        if (abstractC0385mC == null) {
            abstractC0385mC = ((AbstractC0385m) a0Var.f8211a.invoke(f13)).c();
        }
        AbstractC0385m abstractC0385m = abstractC0385mC;
        Object objD = d(new C0380h(a0Var, f13, abstractC0385m, 56), new P(interfaceC0379g, a0Var, f13, f14, abstractC0385m), Long.MIN_VALUE, new Function1() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animate$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((C0378f) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(C0378f c0378f) {
                function2.invoke(c0378f.f8236e.getValue(), ((a0) a0Var).f8212b.invoke(c0378f.f8237f));
            }
        }, continuationImpl);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.m mVar = kotlin.m.f33901a;
        if (objD != coroutineSingletons) {
            objD = mVar;
        }
        return objD == coroutineSingletons ? objD : mVar;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0196  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [T, androidx.compose.animation.core.f] */
    public static final Object d(final C0380h c0380h, InterfaceC0376d interfaceC0376d, long j, final Function1 function1, ContinuationImpl continuationImpl) {
        SuspendAnimationKt$animate$4 suspendAnimationKt$animate$4;
        final Ref$ObjectRef ref$ObjectRef;
        final C0380h c0380h2;
        C0380h c0380h3;
        Ref$ObjectRef ref$ObjectRef2;
        Object objB;
        Function1 function2;
        C0378f c0378f;
        C0378f c0378f2;
        Object objB2;
        final InterfaceC0376d interfaceC0376d2 = interfaceC0376d;
        C0817l0 c0817l0 = C0817l0.f11971a;
        if (continuationImpl instanceof SuspendAnimationKt$animate$4) {
            suspendAnimationKt$animate$4 = (SuspendAnimationKt$animate$4) continuationImpl;
            int i3 = suspendAnimationKt$animate$4.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                suspendAnimationKt$animate$4.label = i3 - Integer.MIN_VALUE;
            } else {
                suspendAnimationKt$animate$4 = new SuspendAnimationKt$animate$4(continuationImpl);
            }
        } else {
            suspendAnimationKt$animate$4 = new SuspendAnimationKt$animate$4(continuationImpl);
        }
        SuspendAnimationKt$animate$4 suspendAnimationKt$animate$5 = suspendAnimationKt$animate$4;
        Object obj = suspendAnimationKt$animate$5.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = suspendAnimationKt$animate$5.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            final Object objF = interfaceC0376d2.f(0L);
            final AbstractC0385m abstractC0385mB = interfaceC0376d2.b(0L);
            ref$ObjectRef = new Ref$ObjectRef();
            if (j == Long.MIN_VALUE) {
                try {
                    final float fS = s(suspendAnimationKt$animate$5.getContext());
                    c0380h2 = c0380h;
                    try {
                        final Function1 function3 = new Function1() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animate$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke(((Number) obj2).longValue());
                                return kotlin.m.f33901a;
                            }

                            /* JADX WARN: Type inference failed for: r1v0, types: [T, androidx.compose.animation.core.f] */
                            public final void invoke(long j2) {
                                Ref$ObjectRef<C0378f> ref$ObjectRef3 = ref$ObjectRef;
                                Object obj2 = objF;
                                Z zE = interfaceC0376d2.e();
                                AbstractC0385m abstractC0385m = abstractC0385mB;
                                Object objG = interfaceC0376d2.g();
                                final C0380h c0380h4 = c0380h2;
                                ?? c0378f3 = new C0378f(obj2, zE, abstractC0385m, j2, objG, j2, new p051dc.a() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animate$6.1
                                    {
                                        super(0);
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m37invoke() {
                                        c0380h4.f8249f = false;
                                    }

                                    @Override // p051dc.a
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m37invoke();
                                        return kotlin.m.f33901a;
                                    }
                                });
                                AbstractC0374b.r(c0378f3, j2, fS, interfaceC0376d2, c0380h2, function1);
                                ref$ObjectRef3.element = c0378f3;
                            }
                        };
                        ref$ObjectRef2 = ref$ObjectRef;
                        try {
                            suspendAnimationKt$animate$5.L$0 = c0380h2;
                            suspendAnimationKt$animate$5.L$1 = interfaceC0376d2;
                            suspendAnimationKt$animate$5.L$2 = function1;
                            suspendAnimationKt$animate$5.L$3 = ref$ObjectRef2;
                            suspendAnimationKt$animate$5.label = 1;
                            if (!interfaceC0376d2.a()) {
                                objB = C0663c.C(suspendAnimationKt$animate$5.getContext()).B(new Function1() { // from class: androidx.compose.animation.core.SuspendAnimationKt$callWithFrameNanos$2
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        return invoke(((Number) obj2).longValue());
                                    }

                                    public final Object invoke(long j2) {
                                        return function3.invoke(Long.valueOf(j2));
                                    }
                                }, suspendAnimationKt$animate$5);
                            } else {
                                if (suspendAnimationKt$animate$5.getContext().get(c0817l0) != null) {
                                    throw new ClassCastException();
                                }
                                objB = C0663c.C(suspendAnimationKt$animate$5.getContext()).B(function3, suspendAnimationKt$animate$5);
                            }
                            if (objB != coroutineSingletons) {
                                c0380h3 = c0380h2;
                                function2 = function1;
                                ref$ObjectRef = ref$ObjectRef2;
                            }
                            return coroutineSingletons;
                        } catch (CancellationException e10) {
                            e = e10;
                            c0380h3 = c0380h2;
                            ref$ObjectRef = ref$ObjectRef2;
                            c0378f = (C0378f) ref$ObjectRef.element;
                            if (c0378f != null) {
                                c0378f.f8240i.setValue(Boolean.FALSE);
                            }
                            c0378f2 = (C0378f) ref$ObjectRef.element;
                            if (c0378f2 != null) {
                                c0380h3.f8249f = false;
                            }
                            throw e;
                        }
                    } catch (CancellationException e11) {
                        e = e11;
                        c0380h3 = c0380h2;
                        c0378f = (C0378f) ref$ObjectRef.element;
                        if (c0378f != null) {
                            c0378f.f8240i.setValue(Boolean.FALSE);
                        }
                        c0378f2 = (C0378f) ref$ObjectRef.element;
                        if (c0378f2 != null) {
                            c0380h3.f8249f = false;
                        }
                        throw e;
                    }
                } catch (CancellationException e12) {
                    e = e12;
                    c0380h2 = c0380h;
                }
            } else {
                ref$ObjectRef2 = ref$ObjectRef;
                try {
                    ?? c0378f3 = new C0378f(objF, interfaceC0376d2.e(), abstractC0385mB, j, interfaceC0376d2.g(), j, new p051dc.a() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animate$7
                        {
                            super(0);
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m38invoke() {
                            c0380h.f8249f = false;
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m38invoke();
                            return kotlin.m.f33901a;
                        }
                    });
                    r(c0378f3, j, s(suspendAnimationKt$animate$5.getContext()), interfaceC0376d2, c0380h, function1);
                    ref$ObjectRef2.element = c0378f3;
                    c0380h3 = c0380h;
                    interfaceC0376d2 = interfaceC0376d;
                    function2 = function1;
                    ref$ObjectRef = ref$ObjectRef2;
                } catch (CancellationException e13) {
                    e = e13;
                    c0380h3 = c0380h;
                    ref$ObjectRef = ref$ObjectRef2;
                    c0378f = (C0378f) ref$ObjectRef.element;
                    if (c0378f != null) {
                        c0378f.f8240i.setValue(Boolean.FALSE);
                    }
                    c0378f2 = (C0378f) ref$ObjectRef.element;
                    if (c0378f2 != null) {
                        c0380h3.f8249f = false;
                    }
                    throw e;
                }
            }
        } else {
            if (i10 != 1 && i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ref$ObjectRef = (Ref$ObjectRef) suspendAnimationKt$animate$5.L$3;
            function2 = (Function1) suspendAnimationKt$animate$5.L$2;
            interfaceC0376d2 = (InterfaceC0376d) suspendAnimationKt$animate$5.L$1;
            c0380h3 = (C0380h) suspendAnimationKt$animate$5.L$0;
            try {
                kotlin.f.b(obj);
            } catch (CancellationException e14) {
                e = e14;
                c0378f = (C0378f) ref$ObjectRef.element;
                if (c0378f != null) {
                    c0378f.f8240i.setValue(Boolean.FALSE);
                }
                c0378f2 = (C0378f) ref$ObjectRef.element;
                if (c0378f2 != null) {
                    c0380h3.f8249f = false;
                }
                throw e;
            }
        }
        do {
            T t3 = ref$ObjectRef.element;
            kotlin.jvm.internal.h.d(t3);
            if (!((Boolean) ((C0378f) t3).f8240i.getValue()).booleanValue()) {
                return kotlin.m.f33901a;
            }
            final float fS2 = s(suspendAnimationKt$animate$5.getContext());
            final Ref$ObjectRef ref$ObjectRef3 = ref$ObjectRef;
            final Function1 function4 = function2;
            final InterfaceC0376d interfaceC0376d3 = interfaceC0376d2;
            final C0380h c0380h4 = c0380h3;
            try {
                final Function1 function5 = new Function1() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animate$9
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke(((Number) obj2).longValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(long j2) {
                        C0378f c0378f4 = ref$ObjectRef3.element;
                        kotlin.jvm.internal.h.d(c0378f4);
                        AbstractC0374b.r(c0378f4, j2, fS2, interfaceC0376d3, c0380h4, function4);
                    }
                };
                ref$ObjectRef = ref$ObjectRef3;
                interfaceC0376d2 = interfaceC0376d3;
                c0380h3 = c0380h4;
                function2 = function4;
                suspendAnimationKt$animate$5.L$0 = c0380h3;
                suspendAnimationKt$animate$5.L$1 = interfaceC0376d2;
                suspendAnimationKt$animate$5.L$2 = function2;
                suspendAnimationKt$animate$5.L$3 = ref$ObjectRef;
                suspendAnimationKt$animate$5.label = 2;
                if (!interfaceC0376d2.a()) {
                    objB2 = C0663c.C(suspendAnimationKt$animate$5.getContext()).B(new Function1() { // from class: androidx.compose.animation.core.SuspendAnimationKt$callWithFrameNanos$2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            return invoke(((Number) obj2).longValue());
                        }

                        public final Object invoke(long j2) {
                            return function5.invoke(Long.valueOf(j2));
                        }
                    }, suspendAnimationKt$animate$5);
                } else {
                    if (suspendAnimationKt$animate$5.getContext().get(c0817l0) != null) {
                        throw new ClassCastException();
                    }
                    objB2 = C0663c.C(suspendAnimationKt$animate$5.getContext()).B(function5, suspendAnimationKt$animate$5);
                }
            } catch (CancellationException e15) {
                e = e15;
                ref$ObjectRef = ref$ObjectRef3;
                c0380h3 = c0380h4;
                c0378f = (C0378f) ref$ObjectRef.element;
                if (c0378f != null) {
                    c0378f.f8240i.setValue(Boolean.FALSE);
                }
                c0378f2 = (C0378f) ref$ObjectRef.element;
                if (c0378f2 != null && c0378f2.f8238g == c0380h3.f8247d) {
                    c0380h3.f8249f = false;
                }
                throw e;
            }
        } while (objB2 != coroutineSingletons);
        return coroutineSingletons;
    }

    public static /* synthetic */ Object e(float f10, float f11, InterfaceC0379g interfaceC0379g, Function2 function2, ContinuationImpl continuationImpl, int i3) {
        if ((i3 & 8) != 0) {
            interfaceC0379g = w(7, null);
        }
        return c(f10, f11, CropImageView.DEFAULT_ASPECT_RATIO, interfaceC0379g, function2, continuationImpl);
    }

    public static final Object f(float f10, float f11, InterfaceC0396y interfaceC0396y, final Function2 function2, Continuation continuation) {
        Object objD = d(b(28, f10, f11), new C0389q(new r(interfaceC0396y), b0.f8220a, Float.valueOf(f10), new C0381i(f11)), Long.MIN_VALUE, new Function1() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animateDecay$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((C0378f) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(C0378f c0378f) {
                function2.invoke(c0378f.f8236e.getValue(), Float.valueOf(((C0381i) c0378f.f8237f).f8252a));
            }
        }, (ContinuationImpl) continuation);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : kotlin.m.f33901a;
    }

    public static final Object g(C0380h c0380h, r rVar, boolean z10, Function1 function1, ContinuationImpl continuationImpl) {
        Object objD = d(c0380h, new C0389q(rVar, c0380h.f8245a, c0380h.f8246b.getValue(), c0380h.c), z10 ? c0380h.f8247d : Long.MIN_VALUE, function1, continuationImpl);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : kotlin.m.f33901a;
    }

    public static final C h(D d10, float f10, B b10, InterfaceC0683j interfaceC0683j) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(-644770905);
        C cK = k(d10, Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO), Float.valueOf(f10), b0.f8220a, b10, c0691n, 0);
        c0691n.q(false);
        return cK;
    }

    public static final Object i(C0380h c0380h, Object obj, InterfaceC0379g interfaceC0379g, boolean z10, Function1 function1, ContinuationImpl continuationImpl) {
        Object objD = d(c0380h, new P(interfaceC0379g, c0380h.f8245a, c0380h.f8246b.getValue(), obj, c0380h.c), z10 ? c0380h.f8247d : Long.MIN_VALUE, function1, continuationImpl);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : kotlin.m.f33901a;
    }

    public static /* synthetic */ Object j(C0380h c0380h, Object obj, InterfaceC0379g interfaceC0379g, boolean z10, Function1 function1, ContinuationImpl continuationImpl, int i3) {
        if ((i3 & 2) != 0) {
            interfaceC0379g = w(7, null);
        }
        InterfaceC0379g interfaceC0379g2 = interfaceC0379g;
        if ((i3 & 4) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i3 & 8) != 0) {
            function1 = new Function1() { // from class: androidx.compose.animation.core.SuspendAnimationKt$animateTo$2
                public final void invoke(C0378f c0378f) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((C0378f) obj2);
                    return kotlin.m.f33901a;
                }
            };
        }
        return i(c0380h, obj, interfaceC0379g2, z11, function1, continuationImpl);
    }

    public static final C k(D d10, Number number, Number number2, Z z10, B b10, InterfaceC0683j interfaceC0683j, int i3) {
        final D d11;
        final Number number3;
        final Number number4;
        final B b11;
        C0691n c0691n = (C0691n) interfaceC0683j;
        Object objJ = d1.j(c0691n, -1062847727, -492369756);
        if (objJ == C0681i.f10754a) {
            d11 = d10;
            number3 = number;
            number4 = number2;
            b11 = b10;
            C c10 = new C(d11, number3, number4, z10, b11);
            c0691n.d0(c10);
            objJ = c10;
        } else {
            d11 = d10;
            number3 = number;
            number4 = number2;
            b11 = b10;
        }
        c0691n.q(false);
        final C c11 = (C) objJ;
        C0663c.g(new p051dc.a() { // from class: androidx.compose.animation.core.InfiniteTransitionKt$animateValue$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m35invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m35invoke() {
                if (kotlin.jvm.internal.h.b(number3, c11.f8134a) && kotlin.jvm.internal.h.b(number4, c11.f8135b)) {
                    return;
                }
                C c12 = c11;
                Object obj = number3;
                Object obj2 = number4;
                B b12 = b11;
                c12.f8134a = obj;
                c12.f8135b = obj2;
                c12.f8137e = new P(b12, c12.c, obj, obj2, null);
                c12.f8141i.f8143b.setValue(Boolean.TRUE);
                c12.f8138f = false;
                c12.f8139g = true;
            }
        }, c0691n);
        C0663c.d(c11, new Function1() { // from class: androidx.compose.animation.core.InfiniteTransitionKt$animateValue$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final androidx.compose.runtime.F invoke(androidx.compose.runtime.G g3) {
                D d12 = d11;
                d12.f8142a.b(c11);
                d12.f8143b.setValue(Boolean.TRUE);
                return new E(0, d11, c11);
            }
        }, c0691n);
        c0691n.q(false);
        return c11;
    }

    public static final float l(r rVar, float f10) {
        a0 a0Var = b0.f8220a;
        InterfaceC0396y interfaceC0396y = rVar.f8272a;
        interfaceC0396y.c();
        C0381i c0381i = new C0381i(CropImageView.DEFAULT_ASPECT_RATIO);
        int iB = c0381i.b();
        int i3 = 0;
        while (i3 < iB) {
            c0381i.e(interfaceC0396y.e(CropImageView.DEFAULT_ASPECT_RATIO, i3 == 0 ? f10 : 0.0f), i3);
            i3++;
        }
        return c0381i.f8252a;
    }

    public static final AbstractC0385m m(AbstractC0385m abstractC0385m) {
        AbstractC0385m abstractC0385mC = abstractC0385m.c();
        int iB = abstractC0385mC.b();
        for (int i3 = 0; i3 < iB; i3++) {
            abstractC0385mC.e(abstractC0385m.a(i3), i3);
        }
        return abstractC0385mC;
    }

    public static C0380h n(C0380h c0380h, float f10, float f11, int i3) {
        if ((i3 & 1) != 0) {
            f10 = ((Number) c0380h.f8246b.getValue()).floatValue();
        }
        if ((i3 & 2) != 0) {
            f11 = ((C0381i) c0380h.c).f8252a;
        }
        return new C0380h(c0380h.f8245a, Float.valueOf(f10), new C0381i(f11), c0380h.f8247d, c0380h.f8248e, c0380h.f8249f);
    }

    public static final W o(final W w, EnterExitState enterExitState, EnterExitState enterExitState2, InterfaceC0683j interfaceC0683j, int i3) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(-198307638);
        c0691n.U(1157296644);
        boolean zF = c0691n.f(w);
        Object objJ = c0691n.J();
        Object obj = C0681i.f10754a;
        if (zF || objJ == obj) {
            objJ = new W(new I(enterExitState), d1.p(w.f8190b, " > EnterExitTransition", new StringBuilder()), 0);
            c0691n.d0(objJ);
        }
        c0691n.q(false);
        final W w3 = (W) objJ;
        c0691n.U(1951131101);
        boolean zF2 = c0691n.f(w) | c0691n.f(w3);
        Object objJ2 = c0691n.J();
        if (zF2 || objJ2 == obj) {
            objJ2 = new Function1() { // from class: androidx.compose.animation.core.TransitionKt$createChildTransitionInternal$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final androidx.compose.runtime.F invoke(androidx.compose.runtime.G g3) {
                    W w10 = w;
                    w10.f8196i.add(w3);
                    return new E(1, w, w3);
                }
            };
            c0691n.d0(objJ2);
        }
        c0691n.q(false);
        C0663c.d(w3, (Function1) objJ2, c0691n);
        if (w.d()) {
            w3.g(enterExitState, enterExitState2);
        } else {
            w3.h(enterExitState2, c0691n, ((i3 >> 3) & 8) | ((i3 >> 6) & 14));
            w3.j.setValue(Boolean.FALSE);
        }
        c0691n.q(false);
        return w3;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public static final S p(final W w, Z z10, String str, InterfaceC0683j interfaceC0683j, int i3) {
        Q q3;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(-1714122528);
        if ((i3 & 2) != 0) {
            str = "DeferredAnimation";
        }
        c0691n.U(1157296644);
        boolean zF = c0691n.f(w);
        Object objJ = c0691n.J();
        if (zF || objJ == C0681i.f10754a) {
            objJ = new S(w, z10, str);
            c0691n.d0(objJ);
        }
        c0691n.q(false);
        final S s10 = (S) objJ;
        C0663c.d(s10, new Function1() { // from class: androidx.compose.animation.core.TransitionKt$createDeferredAnimation$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final androidx.compose.runtime.F invoke(androidx.compose.runtime.G g3) {
                return new E(2, w, s10);
            }
        }, c0691n);
        if (w.d() && (q3 = (Q) s10.f8178b.getValue()) != null) {
            W w3 = s10.c;
            q3.f8174a.e(q3.c.invoke(w3.c().b()), q3.c.invoke(w3.c().a()), (InterfaceC0394w) q3.f8175b.invoke(w3.c()));
        }
        c0691n.q(false);
        return s10;
    }

    public static final V q(final W w, Object obj, Object obj2, InterfaceC0394w interfaceC0394w, Z z10, InterfaceC0683j interfaceC0683j) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(-304821198);
        c0691n.U(1157296644);
        boolean zF = c0691n.f(w);
        Object objJ = c0691n.J();
        androidx.compose.runtime.T t3 = C0681i.f10754a;
        if (zF || objJ == t3) {
            AbstractC0385m abstractC0385m = (AbstractC0385m) ((a0) z10).f8211a.invoke(obj2);
            abstractC0385m.d();
            objJ = new V(w, obj, abstractC0385m, z10);
            c0691n.d0(objJ);
        }
        c0691n.q(false);
        final V v3 = (V) objJ;
        if (w.d()) {
            v3.e(obj, obj2, interfaceC0394w);
        } else {
            v3.f(obj2, interfaceC0394w);
        }
        c0691n.U(1951134899);
        boolean zF2 = c0691n.f(w) | c0691n.f(v3);
        Object objJ2 = c0691n.J();
        if (zF2 || objJ2 == t3) {
            objJ2 = new Function1() { // from class: androidx.compose.animation.core.TransitionKt$createTransitionAnimation$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final androidx.compose.runtime.F invoke(androidx.compose.runtime.G g3) {
                    W w3 = w;
                    w3.f8195h.add(v3);
                    return new E(3, w, v3);
                }
            };
            c0691n.d0(objJ2);
        }
        c0691n.q(false);
        C0663c.d(v3, (Function1) objJ2, c0691n);
        c0691n.q(false);
        return v3;
    }

    public static final void r(C0378f c0378f, long j, float f10, InterfaceC0376d interfaceC0376d, C0380h c0380h, Function1 function1) {
        long jD = f10 == CropImageView.DEFAULT_ASPECT_RATIO ? interfaceC0376d.d() : (long) ((j - c0378f.c) / f10);
        c0378f.f8238g = j;
        c0378f.f8236e.setValue(interfaceC0376d.f(jD));
        c0378f.f8237f = interfaceC0376d.b(jD);
        if (interfaceC0376d.c(jD)) {
            c0378f.f8239h = c0378f.f8238g;
            c0378f.f8240i.setValue(Boolean.FALSE);
        }
        y(c0378f, c0380h);
        function1.invoke(c0378f);
    }

    public static final float s(kotlin.coroutines.h hVar) {
        androidx.compose.ui.q qVar = (androidx.compose.ui.q) hVar.get(androidx.compose.ui.b.f11028o);
        float fV = qVar != null ? qVar.v() : 1.0f;
        if (fV >= CropImageView.DEFAULT_ASPECT_RATIO) {
            return fV;
        }
        throw new IllegalStateException("negative scale factor");
    }

    public static B t(InterfaceC0390s interfaceC0390s, long j, int i3) {
        RepeatMode repeatMode = RepeatMode.Restart;
        if ((i3 & 4) != 0) {
            j = 0;
        }
        return new B(interfaceC0390s, repeatMode, j);
    }

    public static final H u(Function1 function1) {
        G g3 = new G();
        function1.invoke(g3);
        return new H(g3);
    }

    public static final D v(InterfaceC0683j interfaceC0683j) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        Object objJ = d1.j(c0691n, 1013651573, -492369756);
        if (objJ == C0681i.f10754a) {
            objJ = new D();
            c0691n.d0(objJ);
        }
        c0691n.q(false);
        D d10 = (D) objJ;
        d10.a(c0691n, 8);
        c0691n.q(false);
        return d10;
    }

    public static O w(int i3, Object obj) {
        float f10 = (i3 & 2) != 0 ? 1500.0f : 400.0f;
        if ((i3 & 4) != 0) {
            obj = null;
        }
        return new O(1.0f, f10, obj);
    }

    public static Y x(int i3, int i10, InterfaceC0391t interfaceC0391t, int i11) {
        if ((i11 & 1) != 0) {
            i3 = 300;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            interfaceC0391t = AbstractC0393v.f8273a;
        }
        return new Y(i3, i10, interfaceC0391t);
    }

    public static final void y(C0378f c0378f, C0380h c0380h) {
        c0380h.f8246b.setValue(c0378f.f8236e.getValue());
        AbstractC0385m abstractC0385m = c0380h.c;
        AbstractC0385m abstractC0385m2 = c0378f.f8237f;
        int iB = abstractC0385m.b();
        for (int i3 = 0; i3 < iB; i3++) {
            abstractC0385m.e(abstractC0385m2.a(i3), i3);
        }
        c0380h.f8248e = c0378f.f8239h;
        c0380h.f8247d = c0378f.f8238g;
        c0380h.f8249f = ((Boolean) c0378f.f8240i.getValue()).booleanValue();
    }

    public static final W z(I i3, String str, InterfaceC0683j interfaceC0683j) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(882913843);
        c0691n.U(1643203617);
        c0691n.U(1157296644);
        boolean zF = c0691n.f(i3);
        Object objJ = c0691n.J();
        Object obj = C0681i.f10754a;
        if (zF || objJ == obj) {
            objJ = new W(i3, str, 0);
            c0691n.d0(objJ);
        }
        c0691n.q(false);
        final W w = (W) objJ;
        w.a(i3.f8152d.getValue(), c0691n, 0);
        c0691n.U(1951103416);
        boolean zF2 = c0691n.f(w);
        Object objJ2 = c0691n.J();
        if (zF2 || objJ2 == obj) {
            objJ2 = new Function1() { // from class: androidx.compose.animation.core.TransitionKt$rememberTransition$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final androidx.compose.runtime.F invoke(androidx.compose.runtime.G g3) {
                    return new X(w, 0);
                }
            };
            c0691n.d0(objJ2);
        }
        c0691n.q(false);
        C0663c.d(w, (Function1) objJ2, c0691n);
        c0691n.q(false);
        c0691n.q(false);
        return w;
    }
}
