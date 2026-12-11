package androidx.compose.foundation.gestures;

import android.content.Context;
import androidx.compose.animation.core.InterfaceC0379g;
import androidx.compose.foundation.AbstractC0419g;
import androidx.compose.foundation.C0416d;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: renamed from: androidx.compose.foundation.gestures.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0424e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F f8511a = new F();

    /* JADX WARN: Code duplicated, block: B:45:0x0182  */
    /* JADX WARN: Code duplicated, block: B:48:0x019c A[LOOP:0: B:44:0x0180->B:48:0x019c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a9 A[EDGE_INSN: B:88:0x01a9->B:50:0x01a9 BREAK  A[LOOP:0: B:44:0x0180->B:48:0x019c], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x01df -> B:69:0x01ea). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x0223 -> B:76:0x0226). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x0258 -> B:79:0x022d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.io.Serializable a(androidx.compose.ui.input.pointer.b r19, kotlin.jvm.functions.Function1 r20, p051dc.a r21, K.d r22, androidx.compose.foundation.gestures.A r23, kotlin.coroutines.jvm.internal.BaseContinuationImpl r24) {
        /*
            Method dump skipped, instruction units count: 605
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractC0424e.a(androidx.compose.ui.input.pointer.b, kotlin.jvm.functions.Function1, dc.a, K.d, androidx.compose.foundation.gestures.A, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.io.Serializable");
    }

    public static final Object b(androidx.compose.ui.input.pointer.b bVar, androidx.compose.ui.input.pointer.o oVar, long j, final K.d dVar, final kotlinx.coroutines.channels.c cVar, final boolean z10, Function1 function1, Continuation continuation) {
        float fSignum = Math.signum(F.c.d(oVar.c));
        long j2 = oVar.c;
        cVar.g(new C0443y(F.c.f(j2, p000a.a.b(F.c.d(j) * fSignum, F.c.e(j) * Math.signum(F.c.e(j2))))));
        if (z10) {
            j = F.c.h(-1.0f, j);
        }
        cVar.g(new C0442x(j));
        return m(bVar, function1, oVar.f11411a, new Function1() { // from class: androidx.compose.foundation.gestures.DraggableKt$awaitDrag$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.input.pointer.o) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(androidx.compose.ui.input.pointer.o oVar2) {
                K.e.a(dVar, oVar2);
                if (androidx.compose.ui.input.pointer.m.c(oVar2)) {
                    return;
                }
                long jG = androidx.compose.ui.input.pointer.m.g(oVar2, false);
                oVar2.a();
                kotlinx.coroutines.channels.s sVar = cVar;
                if (z10) {
                    jG = F.c.h(-1.0f, jG);
                }
                sVar.g(new C0442x(jG));
            }
        }, (BaseContinuationImpl) continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(p051dc.a aVar, Function2 function2, ContinuationImpl continuationImpl) {
        AnchoredDraggableKt$restartable$1 anchoredDraggableKt$restartable$1;
        if (continuationImpl instanceof AnchoredDraggableKt$restartable$1) {
            anchoredDraggableKt$restartable$1 = (AnchoredDraggableKt$restartable$1) continuationImpl;
            int i3 = anchoredDraggableKt$restartable$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anchoredDraggableKt$restartable$1.label = i3 - Integer.MIN_VALUE;
            } else {
                anchoredDraggableKt$restartable$1 = new AnchoredDraggableKt$restartable$1(continuationImpl);
            }
        } else {
            anchoredDraggableKt$restartable$1 = new AnchoredDraggableKt$restartable$1(continuationImpl);
        }
        Object obj = anchoredDraggableKt$restartable$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anchoredDraggableKt$restartable$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(obj);
                AnchoredDraggableKt$restartable$2 anchoredDraggableKt$restartable$2 = new AnchoredDraggableKt$restartable$2(aVar, function2, null);
                anchoredDraggableKt$restartable$1.label = 1;
                if (kotlinx.coroutines.D.l(anchoredDraggableKt$restartable$2, anchoredDraggableKt$restartable$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
        } catch (AnchoredDragFinishedSignal unused) {
        }
        return kotlin.m.f33901a;
    }

    public static final float d(long j) {
        return (F.c.d(j) == CropImageView.DEFAULT_ASPECT_RATIO && F.c.e(j) == CropImageView.DEFAULT_ASPECT_RATIO) ? CropImageView.DEFAULT_ASPECT_RATIO : ((-((float) Math.atan2(F.c.d(j), F.c.e(j)))) * 180.0f) / 3.1415927f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object e(Z z10, float f10, InterfaceC0379g interfaceC0379g, ContinuationImpl continuationImpl) {
        ScrollExtensionsKt$animateScrollBy$1 scrollExtensionsKt$animateScrollBy$1;
        Ref$FloatRef ref$FloatRef;
        if (continuationImpl instanceof ScrollExtensionsKt$animateScrollBy$1) {
            scrollExtensionsKt$animateScrollBy$1 = (ScrollExtensionsKt$animateScrollBy$1) continuationImpl;
            int i3 = scrollExtensionsKt$animateScrollBy$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                scrollExtensionsKt$animateScrollBy$1.label = i3 - Integer.MIN_VALUE;
            } else {
                scrollExtensionsKt$animateScrollBy$1 = new ScrollExtensionsKt$animateScrollBy$1(continuationImpl);
            }
        } else {
            scrollExtensionsKt$animateScrollBy$1 = new ScrollExtensionsKt$animateScrollBy$1(continuationImpl);
        }
        Object obj = scrollExtensionsKt$animateScrollBy$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = scrollExtensionsKt$animateScrollBy$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
            Function2 scrollExtensionsKt$animateScrollBy$2 = new ScrollExtensionsKt$animateScrollBy$2(f10, interfaceC0379g, ref$FloatRef2, null);
            scrollExtensionsKt$animateScrollBy$1.L$0 = ref$FloatRef2;
            scrollExtensionsKt$animateScrollBy$1.label = 1;
            if (z10.d(MutatePriority.Default, scrollExtensionsKt$animateScrollBy$2, scrollExtensionsKt$animateScrollBy$1) == obj2) {
                return obj2;
            }
            ref$FloatRef = ref$FloatRef2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ref$FloatRef = (Ref$FloatRef) scrollExtensionsKt$animateScrollBy$1.L$0;
            kotlin.f.b(obj);
        }
        return new Float(ref$FloatRef.element);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0076 A[LOOP:0: B:22:0x0069->B:26:0x0076, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x007c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0051 A[EDGE_INSN: B:31:0x0051->B:18:0x0051 BREAK  A[LOOP:0: B:22:0x0069->B:26:0x0076], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005d -> B:21:0x0060). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object g(androidx.compose.ui.input.pointer.b r7, kotlin.coroutines.jvm.internal.BaseContinuationImpl r8) {
        /*
            boolean r0 = r8 instanceof androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$3
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$3 r0 = (androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$3 r0 = new androidx.compose.foundation.gestures.ForEachGestureKt$awaitAllPointersUp$3
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            java.lang.Object r7 = r0.L$0
            androidx.compose.ui.input.pointer.b r7 = (androidx.compose.ui.input.pointer.b) r7
            kotlin.f.b(r8)
            goto L60
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            kotlin.f.b(r8)
            r8 = r7
            androidx.compose.ui.input.pointer.y r8 = (androidx.compose.ui.input.pointer.y) r8
            androidx.compose.ui.input.pointer.A r8 = r8.f11447f
            androidx.compose.ui.input.pointer.h r8 = r8.f11377p
            java.util.List r8 = r8.f11403a
            int r2 = r8.size()
            r5 = r3
        L45:
            if (r5 >= r2) goto L7c
            java.lang.Object r6 = r8.get(r5)
            androidx.compose.ui.input.pointer.o r6 = (androidx.compose.ui.input.pointer.o) r6
            boolean r6 = r6.f11413d
            if (r6 == 0) goto L79
        L51:
            androidx.compose.ui.input.pointer.PointerEventPass r8 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r0.L$0 = r7
            r0.label = r4
            androidx.compose.ui.input.pointer.y r7 = (androidx.compose.ui.input.pointer.y) r7
            java.lang.Object r8 = r7.a(r8, r0)
            if (r8 != r1) goto L60
            return r1
        L60:
            androidx.compose.ui.input.pointer.h r8 = (androidx.compose.ui.input.pointer.h) r8
            java.util.List r8 = r8.f11403a
            int r2 = r8.size()
            r5 = r3
        L69:
            if (r5 >= r2) goto L7c
            java.lang.Object r6 = r8.get(r5)
            androidx.compose.ui.input.pointer.o r6 = (androidx.compose.ui.input.pointer.o) r6
            boolean r6 = r6.f11413d
            if (r6 == 0) goto L76
            goto L51
        L76:
            int r5 = r5 + 1
            goto L69
        L79:
            int r5 = r5 + 1
            goto L45
        L7c:
            kotlin.m r7 = kotlin.m.f33901a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractC0424e.g(androidx.compose.ui.input.pointer.b, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    public static final Object h(androidx.compose.ui.input.pointer.s sVar, Function2 function2, Continuation continuation) {
        Object objM0 = ((androidx.compose.ui.input.pointer.A) sVar).M0(new ForEachGestureKt$awaitEachGesture$2(continuation.getContext(), function2, null), continuation);
        return objM0 == CoroutineSingletons.COROUTINE_SUSPENDED ? objM0 : kotlin.m.f33901a;
    }

    public static final long i(androidx.compose.ui.input.pointer.h hVar, boolean z10) {
        long jG = F.c.f1550b;
        List list = hVar.f11403a;
        int size = list.size();
        int i3 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            androidx.compose.ui.input.pointer.o oVar = (androidx.compose.ui.input.pointer.o) list.get(i10);
            if (oVar.f11413d && oVar.f11417h) {
                jG = F.c.g(jG, z10 ? oVar.c : oVar.f11416g);
                i3++;
            }
        }
        if (i3 == 0) {
            return F.c.f1551d;
        }
        float f10 = i3;
        return p000a.a.b(F.c.d(jG) / f10, F.c.e(jG) / f10);
    }

    public static final float j(androidx.compose.ui.input.pointer.h hVar, boolean z10) {
        long jI = i(hVar, z10);
        boolean zB = F.c.b(jI, F.c.f1551d);
        float fC = CropImageView.DEFAULT_ASPECT_RATIO;
        if (zB) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        List list = hVar.f11403a;
        int size = list.size();
        int i3 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            androidx.compose.ui.input.pointer.o oVar = (androidx.compose.ui.input.pointer.o) list.get(i10);
            if (oVar.f11413d && oVar.f11417h) {
                i3++;
                fC = F.c.c(F.c.f(z10 ? oVar.c : oVar.f11416g, jI)) + fC;
            }
        }
        return fC / i3;
    }

    public static final float k(androidx.compose.ui.input.pointer.h hVar) {
        List list = hVar.f11403a;
        int size = list.size();
        int i3 = 0;
        int i10 = 0;
        while (true) {
            int i11 = 1;
            if (i3 >= size) {
                break;
            }
            androidx.compose.ui.input.pointer.o oVar = (androidx.compose.ui.input.pointer.o) list.get(i3);
            if (!oVar.f11417h || !oVar.f11413d) {
                i11 = 0;
            }
            i10 += i11;
            i3++;
        }
        if (i10 >= 2) {
            long jI = i(hVar, true);
            long jI2 = i(hVar, false);
            int size2 = list.size();
            float f10 = 0.0f;
            float f11 = 0.0f;
            for (int i12 = 0; i12 < size2; i12++) {
                androidx.compose.ui.input.pointer.o oVar2 = (androidx.compose.ui.input.pointer.o) list.get(i12);
                if (oVar2.f11413d && oVar2.f11417h) {
                    long j = oVar2.c;
                    long jF = F.c.f(oVar2.f11416g, jI2);
                    long jF2 = F.c.f(j, jI);
                    float fD = d(jF2) - d(jF);
                    float fC = F.c.c(F.c.g(jF2, jF)) / 2.0f;
                    if (fD > 180.0f) {
                        fD -= 360.0f;
                    } else if (fD < -180.0f) {
                        fD += 360.0f;
                    }
                    f11 += fD * fC;
                    f10 += fC;
                }
            }
            if (f10 != CropImageView.DEFAULT_ASPECT_RATIO) {
                return f11 / f10;
            }
        }
        return CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public static androidx.compose.ui.p l(androidx.compose.ui.p pVar, I i3, Orientation orientation, boolean z10, androidx.compose.foundation.interaction.m mVar, boolean z11, p051dc.o oVar, boolean z12, int i10) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        boolean z13 = z10;
        androidx.compose.foundation.interaction.m mVar2 = (i10 & 8) != 0 ? null : mVar;
        final boolean z14 = (i10 & 16) != 0 ? false : z11;
        return pVar.f0(new DraggableElement(i3, new Function1() { // from class: androidx.compose.foundation.gestures.DraggableKt$draggable$3
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(androidx.compose.ui.input.pointer.o oVar2) {
                return Boolean.TRUE;
            }
        }, orientation, z13, mVar2, new p051dc.a() { // from class: androidx.compose.foundation.gestures.DraggableKt$draggable$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final Boolean invoke() {
                return Boolean.valueOf(z14);
            }
        }, new DraggableKt$draggable$1(null), new DraggableKt$draggable$5(oVar, orientation, null), (i10 & 128) != 0 ? false : z12));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0096  */
    /* JADX WARN: Code duplicated, block: B:29:0x00aa A[LOOP:0: B:25:0x0094->B:29:0x00aa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b3 A[EDGE_INSN: B:67:0x00b3->B:31:0x00b3 BREAK  A[LOOP:0: B:25:0x0094->B:29:0x00aa], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0086 -> B:24:0x008b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object m(androidx.compose.ui.input.pointer.b r17, kotlin.jvm.functions.Function1 r18, long r19, kotlin.jvm.functions.Function1 r21, kotlin.coroutines.jvm.internal.BaseContinuationImpl r22) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AbstractC0424e.m(androidx.compose.ui.input.pointer.b, kotlin.jvm.functions.Function1, long, kotlin.jvm.functions.Function1, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    public static androidx.compose.foundation.d0 n(InterfaceC0683j interfaceC0683j) {
        androidx.compose.foundation.d0 d0Var;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(1809802212);
        androidx.compose.ui.p pVar = AbstractC0419g.f8426a;
        c0691n.U(-1476348564);
        Context context = (Context) c0691n.k(androidx.compose.ui.platform.N.f11852b);
        androidx.compose.foundation.b0 b0Var = (androidx.compose.foundation.b0) c0691n.k(androidx.compose.foundation.c0.f8405a);
        if (b0Var != null) {
            c0691n.U(511388516);
            boolean zF = c0691n.f(context) | c0691n.f(b0Var);
            Object objJ = c0691n.J();
            if (zF || objJ == C0681i.f10754a) {
                objJ = new C0416d(context, b0Var);
                c0691n.d0(objJ);
            }
            c0691n.q(false);
            d0Var = (androidx.compose.foundation.d0) objJ;
        } else {
            d0Var = androidx.compose.foundation.a0.f8392a;
        }
        c0691n.q(false);
        c0691n.q(false);
        return d0Var;
    }

    public static final Z o(C0691n c0691n, Function1 function1) {
        c0691n.U(-180460798);
        final InterfaceC0662b0 interfaceC0662b0N = C0663c.N(function1, c0691n);
        c0691n.U(-492369756);
        Object objJ = c0691n.J();
        if (objJ == C0681i.f10754a) {
            C0438t c0438t = new C0438t(new Function1() { // from class: androidx.compose.foundation.gestures.ScrollableStateKt$rememberScrollableState$1$1
                {
                    super(1);
                }

                public final Float invoke(float f10) {
                    return (Float) ((Function1) interfaceC0662b0N.getValue()).invoke(Float.valueOf(f10));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke(((Number) obj).floatValue());
                }
            });
            c0691n.d0(c0438t);
            objJ = c0438t;
        }
        c0691n.q(false);
        Z z10 = (Z) objJ;
        c0691n.q(false);
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object p(Z z10, float f10, ContinuationImpl continuationImpl) {
        ScrollExtensionsKt$scrollBy$1 scrollExtensionsKt$scrollBy$1;
        Ref$FloatRef ref$FloatRef;
        if (continuationImpl instanceof ScrollExtensionsKt$scrollBy$1) {
            scrollExtensionsKt$scrollBy$1 = (ScrollExtensionsKt$scrollBy$1) continuationImpl;
            int i3 = scrollExtensionsKt$scrollBy$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                scrollExtensionsKt$scrollBy$1.label = i3 - Integer.MIN_VALUE;
            } else {
                scrollExtensionsKt$scrollBy$1 = new ScrollExtensionsKt$scrollBy$1(continuationImpl);
            }
        } else {
            scrollExtensionsKt$scrollBy$1 = new ScrollExtensionsKt$scrollBy$1(continuationImpl);
        }
        Object obj = scrollExtensionsKt$scrollBy$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = scrollExtensionsKt$scrollBy$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
            Function2 scrollExtensionsKt$scrollBy$2 = new ScrollExtensionsKt$scrollBy$2(ref$FloatRef2, f10, null);
            scrollExtensionsKt$scrollBy$1.L$0 = ref$FloatRef2;
            scrollExtensionsKt$scrollBy$1.label = 1;
            if (z10.d(MutatePriority.Default, scrollExtensionsKt$scrollBy$2, scrollExtensionsKt$scrollBy$1) == obj2) {
                return obj2;
            }
            ref$FloatRef = ref$FloatRef2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ref$FloatRef = (Ref$FloatRef) scrollExtensionsKt$scrollBy$1.L$0;
            kotlin.f.b(obj);
        }
        return new Float(ref$FloatRef.element);
    }
}
