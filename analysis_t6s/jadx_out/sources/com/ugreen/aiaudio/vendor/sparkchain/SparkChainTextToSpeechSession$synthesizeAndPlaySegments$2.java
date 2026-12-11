package com.ugreen.aiaudio.vendor.sparkchain;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/B;", "Lcom/ugreen/aiaudio/contract/G;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lcom/ugreen/aiaudio/contract/G;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.aiaudio.vendor.sparkchain.SparkChainTextToSpeechSession$synthesizeAndPlaySegments$2", f = "SparkChainSessions.kt", l = {727, 751, 764}, m = "invokeSuspend")
final class SparkChainTextToSpeechSession$synthesizeAndPlaySegments$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<String> $segments;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ H this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SparkChainTextToSpeechSession$synthesizeAndPlaySegments$2(List<String> list, H h10, Continuation<? super SparkChainTextToSpeechSession$synthesizeAndPlaySegments$2> continuation) {
        super(2, continuation);
        this.$segments = list;
        this.this$0 = h10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        SparkChainTextToSpeechSession$synthesizeAndPlaySegments$2 sparkChainTextToSpeechSession$synthesizeAndPlaySegments$2 = new SparkChainTextToSpeechSession$synthesizeAndPlaySegments$2(this.$segments, this.this$0, continuation);
        sparkChainTextToSpeechSession$synthesizeAndPlaySegments$2.L$0 = obj;
        return sparkChainTextToSpeechSession$synthesizeAndPlaySegments$2;
    }

    /* JADX WARN: Code duplicated, block: B:135:0x0119 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0098  */
    /* JADX WARN: Code duplicated, block: B:17:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:20:0x00af  */
    /* JADX WARN: Code duplicated, block: B:22:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:23:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:35:0x0109 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x010b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0123 A[Catch: all -> 0x013b, TRY_LEAVE, TryCatch #0 {, blocks: (B:38:0x0119, B:40:0x0123, B:45:0x013e, B:47:0x0144, B:50:0x014d, B:52:0x016d, B:55:0x0193, B:57:0x01a3, B:58:0x01cb, B:60:0x01cf, B:72:0x0218, B:73:0x021d), top: B:135:0x0119 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x013e A[Catch: all -> 0x013b, TRY_ENTER, TryCatch #0 {, blocks: (B:38:0x0119, B:40:0x0123, B:45:0x013e, B:47:0x0144, B:50:0x014d, B:52:0x016d, B:55:0x0193, B:57:0x01a3, B:58:0x01cb, B:60:0x01cf, B:72:0x0218, B:73:0x021d), top: B:135:0x0119 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0144 A[Catch: all -> 0x013b, TRY_LEAVE, TryCatch #0 {, blocks: (B:38:0x0119, B:40:0x0123, B:45:0x013e, B:47:0x0144, B:50:0x014d, B:52:0x016d, B:55:0x0193, B:57:0x01a3, B:58:0x01cb, B:60:0x01cf, B:72:0x0218, B:73:0x021d), top: B:135:0x0119 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x014d A[Catch: all -> 0x013b, TRY_ENTER, TryCatch #0 {, blocks: (B:38:0x0119, B:40:0x0123, B:45:0x013e, B:47:0x0144, B:50:0x014d, B:52:0x016d, B:55:0x0193, B:57:0x01a3, B:58:0x01cb, B:60:0x01cf, B:72:0x0218, B:73:0x021d), top: B:135:0x0119 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x016d A[Catch: all -> 0x013b, TRY_LEAVE, TryCatch #0 {, blocks: (B:38:0x0119, B:40:0x0123, B:45:0x013e, B:47:0x0144, B:50:0x014d, B:52:0x016d, B:55:0x0193, B:57:0x01a3, B:58:0x01cb, B:60:0x01cf, B:72:0x0218, B:73:0x021d), top: B:135:0x0119 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0193 A[Catch: all -> 0x013b, TRY_ENTER, TryCatch #0 {, blocks: (B:38:0x0119, B:40:0x0123, B:45:0x013e, B:47:0x0144, B:50:0x014d, B:52:0x016d, B:55:0x0193, B:57:0x01a3, B:58:0x01cb, B:60:0x01cf, B:72:0x0218, B:73:0x021d), top: B:135:0x0119 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x01a3 A[Catch: all -> 0x013b, TryCatch #0 {, blocks: (B:38:0x0119, B:40:0x0123, B:45:0x013e, B:47:0x0144, B:50:0x014d, B:52:0x016d, B:55:0x0193, B:57:0x01a3, B:58:0x01cb, B:60:0x01cf, B:72:0x0218, B:73:0x021d), top: B:135:0x0119 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x01cb A[Catch: all -> 0x013b, TryCatch #0 {, blocks: (B:38:0x0119, B:40:0x0123, B:45:0x013e, B:47:0x0144, B:50:0x014d, B:52:0x016d, B:55:0x0193, B:57:0x01a3, B:58:0x01cb, B:60:0x01cf, B:72:0x0218, B:73:0x021d), top: B:135:0x0119 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x01cf A[Catch: all -> 0x013b, TRY_LEAVE, TryCatch #0 {, blocks: (B:38:0x0119, B:40:0x0123, B:45:0x013e, B:47:0x0144, B:50:0x014d, B:52:0x016d, B:55:0x0193, B:57:0x01a3, B:58:0x01cb, B:60:0x01cf, B:72:0x0218, B:73:0x021d), top: B:135:0x0119 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:67:0x020d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0212  */
    /* JADX WARN: Code duplicated, block: B:72:0x0218 A[Catch: all -> 0x013b, TRY_ENTER, TryCatch #0 {, blocks: (B:38:0x0119, B:40:0x0123, B:45:0x013e, B:47:0x0144, B:50:0x014d, B:52:0x016d, B:55:0x0193, B:57:0x01a3, B:58:0x01cb, B:60:0x01cf, B:72:0x0218, B:73:0x021d), top: B:135:0x0119 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0220  */
    /* JADX WARN: Code duplicated, block: B:80:0x0249  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0101 -> B:13:0x0092). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x0249 -> B:81:0x0253). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 912
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.aiaudio.vendor.sparkchain.SparkChainTextToSpeechSession$synthesizeAndPlaySegments$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super com.ugreen.aiaudio.contract.G> continuation) {
        return ((SparkChainTextToSpeechSession$synthesizeAndPlaySegments$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
