package androidx.compose.foundation;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.gestures.AbstractC0424e;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.AbstractC0451b;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.C0713x;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.platform.AbstractC0801d0;
import androidx.compose.ui.platform.AbstractC0825p0;
import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.foundation.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0446i {
    public static final C0491q a(float f10, long j) {
        return new C0491q(f10, new androidx.compose.ui.graphics.Y(j));
    }

    public static final void b(final androidx.compose.ui.p pVar, final Function1 function1, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-932836462);
        if ((i3 & 14) == 0) {
            i10 = (c0691n.f(pVar) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 112) == 0) {
            i10 |= c0691n.h(function1) ? 32 : 16;
        }
        if ((i10 & 91) == 18 && c0691n.z()) {
            c0691n.N();
        } else {
            AbstractC0451b.d(c0691n, androidx.compose.ui.draw.f.d(pVar, function1));
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.foundation.CanvasKt$Canvas$1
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
                    AbstractC0446i.b(pVar, function1, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    public static final androidx.compose.ui.p c(androidx.compose.ui.p pVar, long j, androidx.compose.ui.graphics.W w) {
        return pVar.f0(new BackgroundElement(j, w, AbstractC0825p0.f11982a));
    }

    public static final void d(long j, Orientation orientation) {
        if (orientation == Orientation.Vertical) {
            if (T.a.h(j) == Integer.MAX_VALUE) {
                throw new IllegalStateException("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
            }
        } else if (T.a.i(j) == Integer.MAX_VALUE) {
            throw new IllegalStateException("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        }
    }

    public static androidx.compose.ui.p e(androidx.compose.ui.p pVar, androidx.compose.foundation.interaction.m mVar, O o3, boolean z10, androidx.compose.ui.semantics.h hVar, p051dc.a aVar, int i3) {
        if ((i3 & 16) != 0) {
            hVar = null;
        }
        androidx.compose.ui.semantics.h hVar2 = hVar;
        Function1 function1 = AbstractC0825p0.f11982a;
        androidx.compose.ui.p pVarI = i(mVar, Q.a(androidx.compose.ui.m.f11532a, mVar, o3), z10);
        FocusableKt$FocusableInNonTouchModeElement$1 focusableKt$FocusableInNonTouchModeElement$1 = E.f8340a;
        return AbstractC0825p0.a(pVar, function1, AbstractC0825p0.a(pVarI, new FocusableKt$focusableInNonTouchMode$1(z10, mVar), E.a(mVar, E.f8340a, z10)).f0(new ClickableElement(mVar, z10, null, hVar2, aVar)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static androidx.compose.ui.p f(androidx.compose.ui.p pVar, final p051dc.a aVar) {
        Function1 function1 = AbstractC0825p0.f11982a;
        final boolean z10 = true;
        final String str = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        return androidx.compose.ui.a.b(pVar, function1, new p051dc.o() { // from class: androidx.compose.foundation.ClickableKt$clickable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // p051dc.o
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((androidx.compose.ui.p) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
            }

            public final androidx.compose.ui.p invoke(androidx.compose.ui.p pVar2, InterfaceC0683j interfaceC0683j, int i3) {
                C0691n c0691n = (C0691n) interfaceC0683j;
                c0691n.U(-756081143);
                O o3 = (O) c0691n.k(Q.f8367a);
                c0691n.U(-492369756);
                Object objJ = c0691n.J();
                if (objJ == C0681i.f10754a) {
                    objJ = d1.g(c0691n);
                }
                c0691n.q(false);
                androidx.compose.foundation.interaction.m mVar = (androidx.compose.foundation.interaction.m) objJ;
                boolean z11 = z10;
                String str2 = str;
                androidx.compose.ui.semantics.h hVar = objArr;
                p051dc.a aVar2 = aVar;
                Function1 function2 = AbstractC0825p0.f11982a;
                androidx.compose.ui.m mVar2 = androidx.compose.ui.m.f11532a;
                androidx.compose.ui.p pVarI = AbstractC0446i.i(mVar, Q.a(mVar2, mVar, o3), z11);
                FocusableKt$FocusableInNonTouchModeElement$1 focusableKt$FocusableInNonTouchModeElement$1 = E.f8340a;
                androidx.compose.ui.p pVarA = AbstractC0825p0.a(mVar2, function2, AbstractC0825p0.a(pVarI, new FocusableKt$focusableInNonTouchMode$1(z11, mVar), E.a(mVar, E.f8340a, z11)).f0(new ClickableElement(mVar, z11, str2, hVar, aVar2)));
                c0691n.q(false);
                return pVarA;
            }
        });
    }

    public static EdgeEffect g(Context context) {
        return Build.VERSION.SDK_INT >= 31 ? C0445h.f8565a.a(context, null) : new L(context);
    }

    public static float h(EdgeEffect edgeEffect) {
        return Build.VERSION.SDK_INT >= 31 ? C0445h.f8565a.b(edgeEffect) : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public static final androidx.compose.ui.p i(androidx.compose.foundation.interaction.m mVar, androidx.compose.ui.p pVar, boolean z10) {
        return pVar.f0(z10 ? new HoverableElement(mVar) : androidx.compose.ui.m.f11532a);
    }

    public static void j(EdgeEffect edgeEffect, float f10) {
        if (Build.VERSION.SDK_INT >= 31) {
            C0445h.f8565a.c(edgeEffect, f10, CropImageView.DEFAULT_ASPECT_RATIO);
        } else {
            edgeEffect.onPull(f10, CropImageView.DEFAULT_ASPECT_RATIO);
        }
    }

    public static final androidx.compose.ui.p k(androidx.compose.ui.p pVar) {
        return androidx.compose.ui.semantics.n.b(pVar, true, new Function1() { // from class: androidx.compose.foundation.ProgressSemanticsKt$progressSemantics$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.semantics.v) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(androidx.compose.ui.semantics.v vVar) {
                androidx.compose.ui.semantics.g gVar = androidx.compose.ui.semantics.g.f12100d;
                androidx.compose.ui.semantics.t.o(vVar, androidx.compose.ui.semantics.g.f12100d);
            }
        });
    }

    public static final androidx.compose.ui.p l(androidx.compose.ui.p pVar, final float f10, final p119ic.e eVar, final int i3) {
        return androidx.compose.ui.semantics.n.b(pVar, true, new Function1() { // from class: androidx.compose.foundation.ProgressSemanticsKt$progressSemantics$1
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
                androidx.compose.ui.semantics.t.o(vVar, new androidx.compose.ui.semantics.g(((Number) p000a.a.s(Float.valueOf(f10), eVar)).floatValue(), eVar, i3));
            }
        });
    }

    public static final k0 m(InterfaceC0683j interfaceC0683j) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(-1464256199);
        final int i3 = 0;
        Object[] objArr = new Object[0];
        X1.b bVar = k0.f8584i;
        c0691n.U(-699453458);
        boolean zD = c0691n.d(0);
        Object objJ = c0691n.J();
        if (zD || objJ == C0681i.f10754a) {
            objJ = new p051dc.a() { // from class: androidx.compose.foundation.ScrollKt$rememberScrollState$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public final k0 invoke() {
                    return new k0(i3);
                }
            };
            c0691n.d0(objJ);
        }
        c0691n.q(false);
        k0 k0Var = (k0) androidx.compose.runtime.saveable.a.d(objArr, bVar, (p051dc.a) objJ, c0691n, 72, 4);
        c0691n.q(false);
        return k0Var;
    }

    public static final androidx.compose.ui.p n(androidx.compose.ui.p pVar, final k0 k0Var, final boolean z10) {
        final boolean z11 = false;
        final boolean z12 = true;
        final androidx.compose.foundation.gestures.J j = null;
        return androidx.compose.ui.a.b(pVar, AbstractC0825p0.f11982a, new p051dc.o() { // from class: androidx.compose.foundation.ScrollKt$scroll$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // p051dc.o
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((androidx.compose.ui.p) obj, (InterfaceC0683j) obj2, ((Number) obj3).intValue());
            }

            public final androidx.compose.ui.p invoke(androidx.compose.ui.p pVar2, InterfaceC0683j interfaceC0683j, int i3) {
                C0691n c0691n = (C0691n) interfaceC0683j;
                c0691n.U(1478351300);
                d0 d0VarN = AbstractC0424e.n(c0691n);
                c0691n.U(773894976);
                c0691n.U(-492369756);
                Object objJ = c0691n.J();
                if (objJ == C0681i.f10754a) {
                    objJ = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n), c0691n);
                }
                c0691n.q(false);
                final kotlinx.coroutines.internal.e eVar = ((C0713x) objJ).f10992a;
                c0691n.q(false);
                final boolean z13 = z11;
                final boolean z14 = z10;
                final boolean z15 = z12;
                final k0 k0Var2 = k0Var;
                Function1 function1 = new Function1() { // from class: androidx.compose.foundation.ScrollKt$scroll$2$semantics$1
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
                        final k0 k0Var3 = k0Var2;
                        p051dc.a aVar = new p051dc.a() { // from class: androidx.compose.foundation.ScrollKt$scroll$2$semantics$1$accessibilityScrollState$1
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                return Float.valueOf(k0Var3.f8585a.k());
                            }
                        };
                        final k0 k0Var4 = k0Var2;
                        androidx.compose.ui.semantics.i iVar = new androidx.compose.ui.semantics.i(aVar, new p051dc.a() { // from class: androidx.compose.foundation.ScrollKt$scroll$2$semantics$1$accessibilityScrollState$2
                            {
                                super(0);
                            }

                            @Override // p051dc.a
                            public final Float invoke() {
                                return Float.valueOf(k0Var4.f8587d.k());
                            }
                        }, z13);
                        if (z14) {
                            androidx.compose.ui.semantics.t.t(vVar, iVar);
                        } else {
                            androidx.compose.ui.semantics.u uVar = androidx.compose.ui.semantics.r.f12153o;
                            kotlin.reflect.y yVar = androidx.compose.ui.semantics.t.f12164a[8];
                            uVar.a(vVar, iVar);
                        }
                        if (z15) {
                            final kotlinx.coroutines.B b10 = eVar;
                            final boolean z16 = z14;
                            final k0 k0Var5 = k0Var2;
                            androidx.compose.ui.semantics.k kVar = (androidx.compose.ui.semantics.k) vVar;
                            kVar.d(androidx.compose.ui.semantics.j.f12108d, new androidx.compose.ui.semantics.a(null, new Function2() { // from class: androidx.compose.foundation.ScrollKt$scroll$2$semantics$1.1

                                /* JADX INFO: renamed from: androidx.compose.foundation.ScrollKt$scroll$2$semantics$1$1$1, reason: invalid class name and collision with other inner class name */
                                /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
                                @Wb.c(c = "androidx.compose.foundation.ScrollKt$scroll$2$semantics$1$1$1", f = "Scroll.kt", l = {293, 295}, m = "invokeSuspend")
                                public static final class C00061 extends SuspendLambda implements Function2 {
                                    final /* synthetic */ boolean $isVertical;
                                    final /* synthetic */ k0 $state;
                                    final /* synthetic */ float $x;
                                    final /* synthetic */ float $y;
                                    int label;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public C00061(boolean z10, k0 k0Var, float f10, float f11, Continuation<? super C00061> continuation) {
                                        super(2, continuation);
                                        this.$isVertical = z10;
                                        this.$state = k0Var;
                                        this.$y = f10;
                                        this.$x = f11;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                                        return new C00061(this.$isVertical, this.$state, this.$y, this.$x, continuation);
                                    }

                                    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
                                    
                                        if (androidx.compose.foundation.gestures.AbstractC0424e.e(r5, r1, androidx.compose.animation.core.AbstractC0374b.w(7, null), r4) == r0) goto L17;
                                     */
                                    /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
                                    
                                        if (androidx.compose.foundation.gestures.AbstractC0424e.e(r5, r1, androidx.compose.animation.core.AbstractC0374b.w(7, null), r4) == r0) goto L17;
                                     */
                                    /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
                                    
                                        return r0;
                                     */
                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                        To view partially-correct add '--show-bad-code' argument
                                    */
                                    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                                        /*
                                            r4 = this;
                                            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                                            int r1 = r4.label
                                            r2 = 2
                                            r3 = 1
                                            if (r1 == 0) goto L19
                                            if (r1 == r3) goto L15
                                            if (r1 != r2) goto Ld
                                            goto L15
                                        Ld:
                                            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                                            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                            r5.<init>(r0)
                                            throw r5
                                        L15:
                                            kotlin.f.b(r5)
                                            goto L42
                                        L19:
                                            kotlin.f.b(r5)
                                            boolean r5 = r4.$isVertical
                                            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.foundation.gestures.ScrollableState"
                                            if (r5 == 0) goto L32
                                            androidx.compose.foundation.k0 r5 = r4.$state
                                            kotlin.jvm.internal.h.e(r5, r1)
                                            float r1 = r4.$y
                                            r4.label = r3
                                            java.lang.Object r5 = androidx.compose.foundation.gestures.AbstractC0424e.f(r5, r1, r4)
                                            if (r5 != r0) goto L42
                                            goto L41
                                        L32:
                                            androidx.compose.foundation.k0 r5 = r4.$state
                                            kotlin.jvm.internal.h.e(r5, r1)
                                            float r1 = r4.$x
                                            r4.label = r2
                                            java.lang.Object r5 = androidx.compose.foundation.gestures.AbstractC0424e.f(r5, r1, r4)
                                            if (r5 != r0) goto L42
                                        L41:
                                            return r0
                                        L42:
                                            kotlin.m r5 = kotlin.m.f33901a
                                            return r5
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.ScrollKt$scroll$2$semantics$1.AnonymousClass1.C00061.invokeSuspend(java.lang.Object):java.lang.Object");
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
                                        return ((C00061) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    return invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                                }

                                public final Boolean invoke(float f10, float f11) {
                                    kotlinx.coroutines.D.A(b10, null, null, new C00061(z16, k0Var5, f11, f10, null), 3);
                                    return Boolean.TRUE;
                                }
                            }));
                        }
                    }
                };
                androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
                androidx.compose.ui.p pVarB = androidx.compose.ui.semantics.n.b(mVar, false, function1);
                Orientation orientation = z10 ? Orientation.Vertical : Orientation.Horizontal;
                LayoutDirection layoutDirection = (LayoutDirection) c0691n.k(AbstractC0801d0.k);
                boolean z16 = z11;
                boolean z17 = !z16;
                if (layoutDirection == LayoutDirection.Rtl && orientation != Orientation.Vertical) {
                    z17 = z16;
                }
                k0 k0Var3 = k0Var;
                androidx.compose.ui.p pVarF0 = AbstractC0532w.a(pVarB, orientation).f0(d0VarN.b()).f0(androidx.compose.foundation.gestures.W.c(mVar, k0Var3, orientation, d0VarN, z12, z17, j, k0Var3.c)).f0(new ScrollingLayoutElement(k0Var, z11, z10));
                c0691n.q(false);
                return pVarF0;
            }
        });
    }

    public static final long o(float f10, long j) {
        return Q3.l.a(Math.max(CropImageView.DEFAULT_ASPECT_RATIO, F.a.b(j) - f10), Math.max(CropImageView.DEFAULT_ASPECT_RATIO, F.a.c(j) - f10));
    }
}
