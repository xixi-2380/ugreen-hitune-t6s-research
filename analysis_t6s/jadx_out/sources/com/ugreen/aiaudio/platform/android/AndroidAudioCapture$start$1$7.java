package com.ugreen.aiaudio.platform.android;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.aiaudio.platform.android.AndroidAudioCapture$start$1$7", f = "AndroidAudioCapture.kt", l = {110}, m = "invokeSuspend")
final class AndroidAudioCapture$start$1$7 extends SuspendLambda implements Function2 {
    final /* synthetic */ d $this_runCatching;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidAudioCapture$start$1$7(d dVar, Continuation<? super AndroidAudioCapture$start$1$7> continuation) {
        super(2, continuation);
        this.$this_runCatching = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        AndroidAudioCapture$start$1$7 androidAudioCapture$start$1$7 = new AndroidAudioCapture$start$1$7(this.$this_runCatching, continuation);
        androidAudioCapture$start$1$7.L$0 = obj;
        return androidAudioCapture$start$1$7;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0136 A[PHI: r7 r8
  0x0136: PHI (r7v2 com.ugreen.aiaudio.platform.android.C) = (r7v1 com.ugreen.aiaudio.platform.android.C), (r7v6 com.ugreen.aiaudio.platform.android.C) binds: [B:58:0x0142, B:54:0x0134] A[DONT_GENERATE, DONT_INLINE]
  0x0136: PHI (r8v4 kotlinx.coroutines.B) = (r8v3 kotlinx.coroutines.B), (r8v5 kotlinx.coroutines.B) binds: [B:58:0x0142, B:54:0x0134] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x0142 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x0144  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00c6 -> B:37:0x00c9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0142 -> B:55:0x0136). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.aiaudio.platform.android.AndroidAudioCapture$start$1$7.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((AndroidAudioCapture$start$1$7) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
