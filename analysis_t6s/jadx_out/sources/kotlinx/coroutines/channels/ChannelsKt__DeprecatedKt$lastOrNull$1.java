package kotlinx.coroutines.channels;

import com.alibaba.fastjson.asm.Opcodes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@Wb.c(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", f = "Deprecated.kt", l = {Opcodes.IFEQ, 156}, m = "lastOrNull")
final class ChannelsKt__DeprecatedKt$lastOrNull$1<E> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__DeprecatedKt$lastOrNull$1(Continuation<? super ChannelsKt__DeprecatedKt$lastOrNull$1> continuation) {
        super(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0074 A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #1 {all -> 0x0034, blocks: (B:12:0x0030, B:28:0x006c, B:30:0x0074, B:25:0x005d), top: B:45:0x0030 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0069 -> B:28:0x006c). Please report as a decompilation issue!!! */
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
            kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$lastOrNull$1 r8 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$lastOrNull$1
            r8.<init>(r7)
        L17:
            java.lang.Object r0 = r8.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r8.label
            r3 = 0
            if (r2 == 0) goto L80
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
            goto L6c
        L34:
            r8 = move-exception
            r3 = r6
            goto L85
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
            kotlin.f.b(r0)     // Catch: java.lang.Throwable -> L7d
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L7d
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L7d
            if (r0 != 0) goto L56
            r5.a(r3)
            return r3
        L56:
            java.lang.Object r0 = r2.c()     // Catch: java.lang.Throwable -> L7d
            r6 = r5
            r5 = r2
            r2 = r0
        L5d:
            r8.L$0 = r6     // Catch: java.lang.Throwable -> L34
            r8.L$1 = r5     // Catch: java.lang.Throwable -> L34
            r8.L$2 = r2     // Catch: java.lang.Throwable -> L34
            r8.label = r4     // Catch: java.lang.Throwable -> L34
            java.lang.Object r0 = r5.a(r8)     // Catch: java.lang.Throwable -> L34
            if (r0 != r1) goto L6c
            return r1
        L6c:
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L34
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L34
            if (r0 == 0) goto L79
            java.lang.Object r2 = r5.c()     // Catch: java.lang.Throwable -> L34
            goto L5d
        L79:
            r6.a(r3)
            return r2
        L7d:
            r8 = move-exception
            r3 = r5
            goto L85
        L80:
            kotlin.f.b(r0)
            throw r3     // Catch: java.lang.Throwable -> L84
        L84:
            r8 = move-exception
        L85:
            throw r8     // Catch: java.lang.Throwable -> L86
        L86:
            r0 = move-exception
            kotlinx.coroutines.channels.l.e(r3, r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$lastOrNull$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
