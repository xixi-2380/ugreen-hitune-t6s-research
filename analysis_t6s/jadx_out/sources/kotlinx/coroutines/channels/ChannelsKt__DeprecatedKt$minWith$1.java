package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@Wb.c(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {464, 466}, m = "minWith")
final class ChannelsKt__DeprecatedKt$minWith$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$minWith$1(Continuation<? super ChannelsKt__DeprecatedKt$minWith$1> continuation) {
        super(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0065 A[PHI: r0 r5 r6 r7
  0x0065: PHI (r0v6 java.lang.Object) = (r0v5 java.lang.Object), (r0v11 java.lang.Object) binds: [B:24:0x0062, B:32:0x0087] A[DONT_GENERATE, DONT_INLINE]
  0x0065: PHI (r5v4 kotlinx.coroutines.channels.b) = (r5v3 kotlinx.coroutines.channels.b), (r5v6 kotlinx.coroutines.channels.b) binds: [B:24:0x0062, B:32:0x0087] A[DONT_GENERATE, DONT_INLINE]
  0x0065: PHI (r6v4 kotlinx.coroutines.channels.r) = (r6v2 kotlinx.coroutines.channels.r), (r6v6 kotlinx.coroutines.channels.r) binds: [B:24:0x0062, B:32:0x0087] A[DONT_GENERATE, DONT_INLINE]
  0x0065: PHI (r7v1 java.util.Comparator) = (r7v0 java.util.Comparator), (r7v3 java.util.Comparator) binds: [B:24:0x0062, B:32:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x0076 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x007f A[Catch: all -> 0x0038, TRY_LEAVE, TryCatch #2 {all -> 0x0038, blocks: (B:12:0x0034, B:29:0x0077, B:31:0x007f, B:26:0x0066), top: B:49:0x0034 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0074 -> B:29:0x0077). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            r9.result = r10
            int r10 = r9.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r10 = r10 | r0
            r9.label = r10
            r1 = r10 & r0
            if (r1 == 0) goto L12
            int r10 = r10 - r0
            r9.label = r10
            r10 = r9
            goto L17
        L12:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$minWith$1 r10 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$minWith$1
            r10.<init>(r9)
        L17:
            java.lang.Object r0 = r10.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r10.label
            r3 = 0
            if (r2 == 0) goto L91
            r4 = 2
            r5 = 1
            if (r2 == r5) goto L43
            if (r2 != r4) goto L3b
            java.lang.Object r2 = r10.L$3
            java.lang.Object r5 = r10.L$2
            kotlinx.coroutines.channels.b r5 = (kotlinx.coroutines.channels.b) r5
            java.lang.Object r6 = r10.L$1
            kotlinx.coroutines.channels.r r6 = (kotlinx.coroutines.channels.r) r6
            java.lang.Object r7 = r10.L$0
            java.util.Comparator r7 = (java.util.Comparator) r7
            kotlin.f.b(r0)     // Catch: java.lang.Throwable -> L38
            goto L77
        L38:
            r10 = move-exception
            r3 = r6
            goto L96
        L3b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L43:
            java.lang.Object r2 = r10.L$2
            kotlinx.coroutines.channels.b r2 = (kotlinx.coroutines.channels.b) r2
            java.lang.Object r5 = r10.L$1
            kotlinx.coroutines.channels.r r5 = (kotlinx.coroutines.channels.r) r5
            java.lang.Object r6 = r10.L$0
            java.util.Comparator r6 = (java.util.Comparator) r6
            kotlin.f.b(r0)     // Catch: java.lang.Throwable -> L8e
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L8e
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L8e
            if (r0 != 0) goto L5e
            r5.a(r3)
            return r3
        L5e:
            java.lang.Object r0 = r2.c()     // Catch: java.lang.Throwable -> L8e
            r7 = r6
            r6 = r5
            r5 = r2
        L65:
            r2 = r0
        L66:
            r10.L$0 = r7     // Catch: java.lang.Throwable -> L38
            r10.L$1 = r6     // Catch: java.lang.Throwable -> L38
            r10.L$2 = r5     // Catch: java.lang.Throwable -> L38
            r10.L$3 = r2     // Catch: java.lang.Throwable -> L38
            r10.label = r4     // Catch: java.lang.Throwable -> L38
            java.lang.Object r0 = r5.a(r10)     // Catch: java.lang.Throwable -> L38
            if (r0 != r1) goto L77
            return r1
        L77:
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L38
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L38
            if (r0 == 0) goto L8a
            java.lang.Object r0 = r5.c()     // Catch: java.lang.Throwable -> L38
            int r8 = r7.compare(r2, r0)     // Catch: java.lang.Throwable -> L38
            if (r8 <= 0) goto L66
            goto L65
        L8a:
            r6.a(r3)
            return r2
        L8e:
            r10 = move-exception
            r3 = r5
            goto L96
        L91:
            kotlin.f.b(r0)
            throw r3     // Catch: java.lang.Throwable -> L95
        L95:
            r10 = move-exception
        L96:
            throw r10     // Catch: java.lang.Throwable -> L97
        L97:
            r0 = move-exception
            kotlinx.coroutines.channels.l.e(r3, r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$minWith$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
