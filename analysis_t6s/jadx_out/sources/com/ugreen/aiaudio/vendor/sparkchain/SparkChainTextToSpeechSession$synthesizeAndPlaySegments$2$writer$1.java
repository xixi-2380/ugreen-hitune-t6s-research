package com.ugreen.aiaudio.vendor.sparkchain;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/B;", "Lcom/ugreen/aiaudio/contract/G;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)Lcom/ugreen/aiaudio/contract/G;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.aiaudio.vendor.sparkchain.SparkChainTextToSpeechSession$synthesizeAndPlaySegments$2$writer$1", f = "SparkChainSessions.kt", l = {704}, m = "invokeSuspend")
public final class SparkChainTextToSpeechSession$synthesizeAndPlaySegments$2$writer$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ kotlinx.coroutines.channels.f $pcmQueue;
    final /* synthetic */ AtomicReference<com.ugreen.aiaudio.contract.E> $writeFailure;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ H this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SparkChainTextToSpeechSession$synthesizeAndPlaySegments$2$writer$1(kotlinx.coroutines.channels.f fVar, AtomicReference<com.ugreen.aiaudio.contract.E> atomicReference, H h10, Continuation<? super SparkChainTextToSpeechSession$synthesizeAndPlaySegments$2$writer$1> continuation) {
        super(2, continuation);
        this.$pcmQueue = fVar;
        this.$writeFailure = atomicReference;
        this.this$0 = h10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new SparkChainTextToSpeechSession$synthesizeAndPlaySegments$2$writer$1(this.$pcmQueue, this.$writeFailure, this.this$0, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x003b  */
    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    /* JADX WARN: Code duplicated, block: B:20:0x0062 A[Catch: all -> 0x0070, TRY_LEAVE, TryCatch #0 {, blocks: (B:18:0x0058, B:20:0x0062, B:25:0x0073, B:27:0x0079), top: B:56:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0073 A[Catch: all -> 0x0070, TRY_ENTER, TryCatch #0 {, blocks: (B:18:0x0058, B:20:0x0062, B:25:0x0073, B:27:0x0079), top: B:56:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0079 A[Catch: all -> 0x0070, TRY_LEAVE, TryCatch #0 {, blocks: (B:18:0x0058, B:20:0x0062, B:25:0x0073, B:27:0x0079), top: B:56:0x0058 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0087 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:33:0x0090  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:56:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0030 -> B:12:0x0033). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:30:0x0087
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.aiaudio.vendor.sparkchain.SparkChainTextToSpeechSession$synthesizeAndPlaySegments$2$writer$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super com.ugreen.aiaudio.contract.G> continuation) {
        return ((SparkChainTextToSpeechSession$synthesizeAndPlaySegments$2$writer$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
