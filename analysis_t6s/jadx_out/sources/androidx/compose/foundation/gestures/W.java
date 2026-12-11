package androidx.compose.foundation.gestures;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Function1 f8469a = new Function1() { // from class: androidx.compose.foundation.gestures.ScrollableKt$CanDragCalculation$1
        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(androidx.compose.ui.input.pointer.o oVar) {
            return Boolean.valueOf(!(oVar.f11418i == 2));
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p051dc.o f8470b = new ScrollableKt$NoOpOnDragStarted$1(null);
    public static final U c = new U();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.compose.ui.modifier.h f8471d = new androidx.compose.ui.modifier.h(new p051dc.a() { // from class: androidx.compose.foundation.gestures.ScrollableKt$ModifierLocalScrollableContainer$1
        @Override // p051dc.a
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final T f8472e = new T();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final V f8473f = new V();

    /* JADX WARN: Code duplicated, block: B:17:0x0040 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0048 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:18:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(androidx.compose.ui.input.pointer.b r5, kotlin.coroutines.jvm.internal.BaseContinuationImpl r6) {
        /*
            boolean r0 = r6 instanceof androidx.compose.foundation.gestures.ScrollableKt$awaitScrollEvent$1
            if (r0 == 0) goto L13
            r0 = r6
            androidx.compose.foundation.gestures.ScrollableKt$awaitScrollEvent$1 r0 = (androidx.compose.foundation.gestures.ScrollableKt$awaitScrollEvent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.ScrollableKt$awaitScrollEvent$1 r0 = new androidx.compose.foundation.gestures.ScrollableKt$awaitScrollEvent$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r5 = r0.L$0
            androidx.compose.ui.input.pointer.b r5 = (androidx.compose.ui.input.pointer.b) r5
            kotlin.f.b(r6)
            goto L41
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.f.b(r6)
        L36:
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = androidx.compose.ui.input.pointer.b.h0(r5, r0)
            if (r6 != r1) goto L41
            return r1
        L41:
            androidx.compose.ui.input.pointer.h r6 = (androidx.compose.ui.input.pointer.h) r6
            int r2 = r6.f11405d
            r4 = 6
            if (r2 != r4) goto L36
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.W.a(androidx.compose.ui.input.pointer.b, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    public static final androidx.compose.ui.p b(androidx.compose.ui.p pVar, Z z10, Orientation orientation, androidx.compose.foundation.d0 d0Var, boolean z11, boolean z12, J j, androidx.compose.foundation.interaction.m mVar, InterfaceC0431l interfaceC0431l) {
        return pVar.f0(new ScrollableElement(z10, orientation, d0Var, z11, z12, j, mVar, interfaceC0431l));
    }

    public static androidx.compose.ui.p c(androidx.compose.ui.p pVar, Z z10, Orientation orientation, androidx.compose.foundation.d0 d0Var, boolean z11, boolean z12, J j, androidx.compose.foundation.interaction.m mVar) {
        InterfaceC0431l.f8534j1.getClass();
        return b(pVar, z10, orientation, d0Var, z11, z12, j, mVar, C0430k.c);
    }
}
