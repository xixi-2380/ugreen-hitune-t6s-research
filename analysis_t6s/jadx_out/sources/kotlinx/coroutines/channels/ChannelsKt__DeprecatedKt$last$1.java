package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@Wb.c(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {127, 130}, m = "last")
final class ChannelsKt__DeprecatedKt$last$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$last$1(Continuation<? super ChannelsKt__DeprecatedKt$last$1> continuation) {
        super(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0067 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0070 A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #0 {all -> 0x0034, blocks: (B:12:0x0030, B:26:0x0068, B:28:0x0070, B:23:0x0059), top: B:43:0x0030 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0065 -> B:26:0x0068). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            r7.result = r8
            int r8 = r7.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r8 | r0
            r7.label = r8
            r1 = r8 & r0
            if (r1 == 0) goto L12
            int r8 = r8 - r0
            r7.label = r8
            r8 = r7
            goto L17
        L12:
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$last$1 r8 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$last$1
            r8.<init>(r7)
        L17:
            java.lang.Object r0 = r8.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r8.label
            r3 = 0
            if (r2 == 0) goto L84
            r4 = 2
            r5 = 1
            if (r2 == r5) goto L3f
            if (r2 != r4) goto L37
            java.lang.Object r2 = r8.L$2
            java.lang.Object r5 = r8.L$1
            kotlinx.coroutines.channels.b r5 = (kotlinx.coroutines.channels.b) r5
            java.lang.Object r6 = r8.L$0
            kotlinx.coroutines.channels.r r6 = (kotlinx.coroutines.channels.r) r6
            kotlin.f.b(r0)     // Catch: java.lang.Throwable -> L34
            goto L68
        L34:
            r8 = move-exception
            r3 = r6
            goto L89
        L37:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L3f:
            java.lang.Object r2 = r8.L$1
            kotlinx.coroutines.channels.b r2 = (kotlinx.coroutines.channels.b) r2
            java.lang.Object r5 = r8.L$0
            kotlinx.coroutines.channels.r r5 = (kotlinx.coroutines.channels.r) r5
            kotlin.f.b(r0)     // Catch: java.lang.Throwable -> L79
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L79
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r2.c()     // Catch: java.lang.Throwable -> L79
            r6 = r5
            r5 = r2
            r2 = r0
        L59:
            r8.L$0 = r6     // Catch: java.lang.Throwable -> L34
            r8.L$1 = r5     // Catch: java.lang.Throwable -> L34
            r8.L$2 = r2     // Catch: java.lang.Throwable -> L34
            r8.label = r4     // Catch: java.lang.Throwable -> L34
            java.lang.Object r0 = r5.a(r8)     // Catch: java.lang.Throwable -> L34
            if (r0 != r1) goto L68
            return r1
        L68:
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L34
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L34
            if (r0 == 0) goto L75
            java.lang.Object r2 = r5.c()     // Catch: java.lang.Throwable -> L34
            goto L59
        L75:
            r6.a(r3)
            return r2
        L79:
            r8 = move-exception
            r3 = r5
            goto L89
        L7c:
            java.util.NoSuchElementException r8 = new java.util.NoSuchElementException     // Catch: java.lang.Throwable -> L79
            java.lang.String r0 = "ReceiveChannel is empty."
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L79
            throw r8     // Catch: java.lang.Throwable -> L79
        L84:
            kotlin.f.b(r0)
            throw r3     // Catch: java.lang.Throwable -> L88
        L88:
            r8 = move-exception
        L89:
            throw r8     // Catch: java.lang.Throwable -> L8a
        L8a:
            r0 = move-exception
            kotlinx.coroutines.channels.l.e(r3, r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$last$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
