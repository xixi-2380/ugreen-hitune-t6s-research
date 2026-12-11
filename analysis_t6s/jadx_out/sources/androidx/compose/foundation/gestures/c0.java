package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.PointerEventPass;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p051dc.o f8508a = new TapGestureDetectorKt$NoPressGesture$1(null);

    /* JADX WARN: Code duplicated, block: B:17:0x0040 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004d A[LOOP:0: B:19:0x004b->B:20:0x004d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x006c A[LOOP:1: B:22:0x005f->B:26:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0036 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:18:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x0061
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(androidx.compose.ui.input.pointer.b r8, kotlin.coroutines.jvm.internal.BaseContinuationImpl r9) {
        /*
            boolean r0 = r9 instanceof androidx.compose.foundation.gestures.TapGestureDetectorKt$consumeUntilUp$1
            if (r0 == 0) goto L13
            r0 = r9
            androidx.compose.foundation.gestures.TapGestureDetectorKt$consumeUntilUp$1 r0 = (androidx.compose.foundation.gestures.TapGestureDetectorKt$consumeUntilUp$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.TapGestureDetectorKt$consumeUntilUp$1 r0 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$consumeUntilUp$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r8 = r0.L$0
            androidx.compose.ui.input.pointer.b r8 = (androidx.compose.ui.input.pointer.b) r8
            kotlin.f.b(r9)
            goto L41
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            kotlin.f.b(r9)
        L36:
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r9 = androidx.compose.ui.input.pointer.b.h0(r8, r0)
            if (r9 != r1) goto L41
            return r1
        L41:
            androidx.compose.ui.input.pointer.h r9 = (androidx.compose.ui.input.pointer.h) r9
            java.util.List r2 = r9.f11403a
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L4b:
            if (r6 >= r4) goto L59
            java.lang.Object r7 = r2.get(r6)
            androidx.compose.ui.input.pointer.o r7 = (androidx.compose.ui.input.pointer.o) r7
            r7.a()
            int r6 = r6 + 1
            goto L4b
        L59:
            java.util.List r9 = r9.f11403a
            int r2 = r9.size()
        L5f:
            if (r5 >= r2) goto L6f
            java.lang.Object r4 = r9.get(r5)
            androidx.compose.ui.input.pointer.o r4 = (androidx.compose.ui.input.pointer.o) r4
            boolean r4 = r4.f11413d
            if (r4 == 0) goto L6c
            goto L36
        L6c:
            int r5 = r5 + 1
            goto L5f
        L6f:
            kotlin.m r8 = kotlin.m.f33901a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.c0.a(androidx.compose.ui.input.pointer.b, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    /* JADX WARN: Code duplicated, block: B:30:0x0077  */
    /* JADX WARN: Code duplicated, block: B:33:0x007f A[LOOP:0: B:19:0x005b->B:33:0x007f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x007d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004e -> B:18:0x0051). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(androidx.compose.ui.input.pointer.b r10, boolean r11, androidx.compose.ui.input.pointer.PointerEventPass r12, kotlin.coroutines.Continuation r13) {
        /*
            boolean r0 = r13 instanceof androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2
            if (r0 == 0) goto L13
            r0 = r13
            androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2 r0 = (androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2 r0 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            boolean r10 = r0.Z$0
            java.lang.Object r11 = r0.L$1
            androidx.compose.ui.input.pointer.PointerEventPass r11 = (androidx.compose.ui.input.pointer.PointerEventPass) r11
            java.lang.Object r12 = r0.L$0
            androidx.compose.ui.input.pointer.b r12 = (androidx.compose.ui.input.pointer.b) r12
            kotlin.f.b(r13)
            r9 = r11
            r11 = r10
            r10 = r12
            r12 = r9
            goto L51
        L35:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3d:
            kotlin.f.b(r13)
        L40:
            r0.L$0 = r10
            r0.L$1 = r12
            r0.Z$0 = r11
            r0.label = r3
            androidx.compose.ui.input.pointer.y r10 = (androidx.compose.ui.input.pointer.y) r10
            java.lang.Object r13 = r10.a(r12, r0)
            if (r13 != r1) goto L51
            return r1
        L51:
            androidx.compose.ui.input.pointer.h r13 = (androidx.compose.ui.input.pointer.h) r13
            java.util.List r2 = r13.f11403a
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L5b:
            if (r6 >= r4) goto L82
            java.lang.Object r7 = r2.get(r6)
            androidx.compose.ui.input.pointer.o r7 = (androidx.compose.ui.input.pointer.o) r7
            if (r11 == 0) goto L77
            boolean r8 = r7.b()
            if (r8 != 0) goto L75
            boolean r8 = r7.f11417h
            if (r8 != 0) goto L75
            boolean r7 = r7.f11413d
            if (r7 == 0) goto L75
            r7 = r3
            goto L7b
        L75:
            r7 = r5
            goto L7b
        L77:
            boolean r7 = androidx.compose.ui.input.pointer.m.a(r7)
        L7b:
            if (r7 != 0) goto L7f
            r2 = r5
            goto L83
        L7f:
            int r6 = r6 + 1
            goto L5b
        L82:
            r2 = r3
        L83:
            if (r2 == 0) goto L40
            java.util.List r10 = r13.f11403a
            java.lang.Object r10 = r10.get(r5)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.c0.b(androidx.compose.ui.input.pointer.b, boolean, androidx.compose.ui.input.pointer.PointerEventPass, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object c(androidx.compose.ui.input.pointer.b bVar, PointerEventPass pointerEventPass, Continuation continuation, int i3) {
        boolean z10 = (i3 & 1) != 0;
        if ((i3 & 2) != 0) {
            pointerEventPass = PointerEventPass.Main;
        }
        return b(bVar, z10, pointerEventPass, continuation);
    }

    public static final Object d(androidx.compose.ui.input.pointer.s sVar, p051dc.o oVar, Function1 function1, SuspendLambda suspendLambda) {
        Object objL = kotlinx.coroutines.D.l(new TapGestureDetectorKt$detectTapAndPress$2(sVar, oVar, function1, new O(sVar), null), suspendLambda);
        return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : kotlin.m.f33901a;
    }

    public static final Object e(androidx.compose.ui.input.pointer.s sVar, Function1 function1, Function1 function2, p051dc.o oVar, Function1 function3, SuspendLambda suspendLambda) {
        Object objL = kotlinx.coroutines.D.l(new TapGestureDetectorKt$detectTapGestures$2(sVar, oVar, function2, function1, function3, null), suspendLambda);
        return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : kotlin.m.f33901a;
    }

    public static /* synthetic */ Object f(androidx.compose.ui.input.pointer.s sVar, p051dc.o oVar, Function1 function1, SuspendLambda suspendLambda, int i3) {
        if ((i3 & 4) != 0) {
            oVar = f8508a;
        }
        return e(sVar, null, null, oVar, function1, suspendLambda);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0077  */
    /* JADX WARN: Code duplicated, block: B:28:0x008a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0096  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a8 A[LOOP:2: B:27:0x0088->B:33:0x00a8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x00db A[LOOP:1: B:23:0x0075->B:45:0x00db, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00b9 -> B:13:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static final java.lang.Object g(androidx.compose.ui.input.pointer.b r17, androidx.compose.ui.input.pointer.PointerEventPass r18, kotlin.coroutines.jvm.internal.BaseContinuationImpl r19) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.c0.g(androidx.compose.ui.input.pointer.b, androidx.compose.ui.input.pointer.PointerEventPass, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }
}
