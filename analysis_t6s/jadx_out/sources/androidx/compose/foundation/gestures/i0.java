package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.C0381i;
import androidx.compose.animation.core.InterfaceC0379g;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0381i f8526f = new C0381i(CropImageView.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.animation.core.c0 f8527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f8528b = Long.MIN_VALUE;
    public C0381i c = f8526f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f8530e;

    public i0(InterfaceC0379g interfaceC0379g) {
        this.f8527a = interfaceC0379g.a(androidx.compose.animation.core.b0.f8220a);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0082 A[Catch: all -> 0x00ee, PHI: r0 r2 r13 r14 r15
  0x0082: PHI (r0v9 ??) = (r0v3 ??), (r0v15 ??) binds: [B:30:0x007b, B:39:0x00b7] A[DONT_GENERATE, DONT_INLINE]
  0x0082: PHI (r2v4 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1) = 
  (r2v2 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1)
  (r2v5 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1)
 binds: [B:30:0x007b, B:39:0x00b7] A[DONT_GENERATE, DONT_INLINE]
  0x0082: PHI (r13v7 float) = (r13v4 float), (r13v8 float) binds: [B:30:0x007b, B:39:0x00b7] A[DONT_GENERATE, DONT_INLINE]
  0x0082: PHI (r14v7 kotlin.jvm.functions.Function1) = (r14v4 kotlin.jvm.functions.Function1), (r14v8 kotlin.jvm.functions.Function1) binds: [B:30:0x007b, B:39:0x00b7] A[DONT_GENERATE, DONT_INLINE]
  0x0082: PHI (r15v16 androidx.compose.foundation.gestures.i0) = (r15v8 androidx.compose.foundation.gestures.i0), (r15v17 androidx.compose.foundation.gestures.i0) binds: [B:30:0x007b, B:39:0x00b7] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #2 {all -> 0x00ee, blocks: (B:37:0x00b2, B:31:0x0082, B:34:0x0094), top: B:60:0x00b2 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x008f A[PHI: r0 r2 r14 r15
  0x008f: PHI (r0v4 ??) = (r0v16 ??), (r0v17 ??) binds: [B:32:0x008d, B:39:0x00b7] A[DONT_GENERATE, DONT_INLINE]
  0x008f: PHI (r2v3 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1) = 
  (r2v4 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1)
  (r2v5 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1)
 binds: [B:32:0x008d, B:39:0x00b7] A[DONT_GENERATE, DONT_INLINE]
  0x008f: PHI (r14v5 kotlin.jvm.functions.Function1) = (r14v7 kotlin.jvm.functions.Function1), (r14v8 kotlin.jvm.functions.Function1) binds: [B:32:0x008d, B:39:0x00b7] A[DONT_GENERATE, DONT_INLINE]
  0x008f: PHI (r15v10 androidx.compose.foundation.gestures.i0) = (r15v16 androidx.compose.foundation.gestures.i0), (r15v17 androidx.compose.foundation.gestures.i0) binds: [B:32:0x008d, B:39:0x00b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x0094 A[Catch: all -> 0x00ee, TryCatch #2 {all -> 0x00ee, blocks: (B:37:0x00b2, B:31:0x0082, B:34:0x0094), top: B:60:0x00b2 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c5 A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:13:0x0034, B:47:0x00e2, B:41:0x00ba, B:44:0x00c5), top: B:56:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b2 A[EXC_TOP_SPLITTER, PHI: r0 r2 r13 r14 r15
  0x00b2: PHI (r0v10 ??) = (r0v14 ??), (r0v11 ??) binds: [B:35:0x00af, B:21:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x00b2: PHI (r2v5 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1) = 
  (r2v4 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1)
  (r2v8 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1)
 binds: [B:35:0x00af, B:21:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x00b2: PHI (r13v8 float) = (r13v7 float), (r13v12 float) binds: [B:35:0x00af, B:21:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x00b2: PHI (r14v8 kotlin.jvm.functions.Function1) = (r14v7 kotlin.jvm.functions.Function1), (r14v15 kotlin.jvm.functions.Function1) binds: [B:35:0x00af, B:21:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x00b2: PHI (r15v17 androidx.compose.foundation.gestures.i0) = (r15v16 androidx.compose.foundation.gestures.i0), (r15v19 androidx.compose.foundation.gestures.i0) binds: [B:35:0x00af, B:21:0x0055] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [dc.a] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v11, types: [dc.a] */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v0, types: [dc.a] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [androidx.compose.foundation.gestures.i0] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2, types: [androidx.compose.foundation.gestures.i0] */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00af -> B:60:0x00b2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(kotlin.jvm.functions.Function1 r13, p051dc.a r14, kotlin.coroutines.jvm.internal.ContinuationImpl r15) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.i0.a(kotlin.jvm.functions.Function1, dc.a, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
