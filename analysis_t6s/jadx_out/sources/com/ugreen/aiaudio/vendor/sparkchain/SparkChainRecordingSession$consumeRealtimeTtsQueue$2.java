package com.ugreen.aiaudio.vendor.sparkchain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.aiaudio.vendor.sparkchain.SparkChainRecordingSession$consumeRealtimeTtsQueue$2", f = "SparkChainSessions.kt", l = {396, 404, HttpStatusCodesKt.HTTP_REQUEST_TOO_LONG}, m = "invokeSuspend")
final class SparkChainRecordingSession$consumeRealtimeTtsQueue$2 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ y this$0;

    /* JADX INFO: renamed from: com.ugreen.aiaudio.vendor.sparkchain.SparkChainRecordingSession$consumeRealtimeTtsQueue$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.aiaudio.vendor.sparkchain.SparkChainRecordingSession$consumeRealtimeTtsQueue$2$1", f = "SparkChainSessions.kt", l = {389}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ kotlinx.coroutines.channels.f $pcmQueue;
        Object L$0;
        int label;
        final /* synthetic */ y this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(kotlinx.coroutines.channels.f fVar, y yVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$pcmQueue = fVar;
            this.this$0 = yVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$pcmQueue, this.this$0, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0030 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x0039  */
        /* JADX WARN: Code duplicated, block: B:16:0x004b  */
        /* JADX WARN: Code duplicated, block: B:20:0x006a  */
        /* JADX WARN: Code duplicated, block: B:22:0x007a  */
        /* JADX WARN: Code duplicated, block: B:31:0x0098 A[Catch: all -> 0x0095, TRY_ENTER, TryCatch #0 {, blocks: (B:24:0x007d, B:26:0x0087, B:31:0x0098, B:36:0x00a4, B:38:0x00b9, B:41:0x00cd, B:43:0x00d1, B:45:0x00e2, B:47:0x00e8, B:49:0x00ec, B:52:0x0103, B:53:0x0108, B:54:0x0109, B:55:0x010e, B:56:0x010f), top: B:91:0x007d }] */
        /* JADX WARN: Code duplicated, block: B:33:0x009f  */
        /* JADX WARN: Code duplicated, block: B:34:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:36:0x00a4 A[Catch: all -> 0x0095, TryCatch #0 {, blocks: (B:24:0x007d, B:26:0x0087, B:31:0x0098, B:36:0x00a4, B:38:0x00b9, B:41:0x00cd, B:43:0x00d1, B:45:0x00e2, B:47:0x00e8, B:49:0x00ec, B:52:0x0103, B:53:0x0108, B:54:0x0109, B:55:0x010e, B:56:0x010f), top: B:91:0x007d }] */
        /* JADX WARN: Code duplicated, block: B:38:0x00b9 A[Catch: all -> 0x0095, TRY_LEAVE, TryCatch #0 {, blocks: (B:24:0x007d, B:26:0x0087, B:31:0x0098, B:36:0x00a4, B:38:0x00b9, B:41:0x00cd, B:43:0x00d1, B:45:0x00e2, B:47:0x00e8, B:49:0x00ec, B:52:0x0103, B:53:0x0108, B:54:0x0109, B:55:0x010e, B:56:0x010f), top: B:91:0x007d }] */
        /* JADX WARN: Code duplicated, block: B:41:0x00cd A[Catch: all -> 0x0095, TRY_ENTER, TryCatch #0 {, blocks: (B:24:0x007d, B:26:0x0087, B:31:0x0098, B:36:0x00a4, B:38:0x00b9, B:41:0x00cd, B:43:0x00d1, B:45:0x00e2, B:47:0x00e8, B:49:0x00ec, B:52:0x0103, B:53:0x0108, B:54:0x0109, B:55:0x010e, B:56:0x010f), top: B:91:0x007d }] */
        /* JADX WARN: Code duplicated, block: B:43:0x00d1 A[Catch: all -> 0x0095, TryCatch #0 {, blocks: (B:24:0x007d, B:26:0x0087, B:31:0x0098, B:36:0x00a4, B:38:0x00b9, B:41:0x00cd, B:43:0x00d1, B:45:0x00e2, B:47:0x00e8, B:49:0x00ec, B:52:0x0103, B:53:0x0108, B:54:0x0109, B:55:0x010e, B:56:0x010f), top: B:91:0x007d }] */
        /* JADX WARN: Code duplicated, block: B:45:0x00e2 A[Catch: all -> 0x0095, TryCatch #0 {, blocks: (B:24:0x007d, B:26:0x0087, B:31:0x0098, B:36:0x00a4, B:38:0x00b9, B:41:0x00cd, B:43:0x00d1, B:45:0x00e2, B:47:0x00e8, B:49:0x00ec, B:52:0x0103, B:53:0x0108, B:54:0x0109, B:55:0x010e, B:56:0x010f), top: B:91:0x007d }] */
        /* JADX WARN: Code duplicated, block: B:46:0x00e6 A[PHI: r9
  0x00e6: PHI (r9v5 java.lang.Object) = (r9v4 java.lang.Object), (r9v18 java.lang.Object) binds: [B:35:0x00a2, B:45:0x00e2] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:47:0x00e8 A[Catch: all -> 0x0095, TryCatch #0 {, blocks: (B:24:0x007d, B:26:0x0087, B:31:0x0098, B:36:0x00a4, B:38:0x00b9, B:41:0x00cd, B:43:0x00d1, B:45:0x00e2, B:47:0x00e8, B:49:0x00ec, B:52:0x0103, B:53:0x0108, B:54:0x0109, B:55:0x010e, B:56:0x010f), top: B:91:0x007d }] */
        /* JADX WARN: Code duplicated, block: B:49:0x00ec A[Catch: all -> 0x0095, TRY_LEAVE, TryCatch #0 {, blocks: (B:24:0x007d, B:26:0x0087, B:31:0x0098, B:36:0x00a4, B:38:0x00b9, B:41:0x00cd, B:43:0x00d1, B:45:0x00e2, B:47:0x00e8, B:49:0x00ec, B:52:0x0103, B:53:0x0108, B:54:0x0109, B:55:0x010e, B:56:0x010f), top: B:91:0x007d }] */
        /* JADX WARN: Code duplicated, block: B:52:0x0103 A[Catch: all -> 0x0095, TRY_ENTER, TryCatch #0 {, blocks: (B:24:0x007d, B:26:0x0087, B:31:0x0098, B:36:0x00a4, B:38:0x00b9, B:41:0x00cd, B:43:0x00d1, B:45:0x00e2, B:47:0x00e8, B:49:0x00ec, B:52:0x0103, B:53:0x0108, B:54:0x0109, B:55:0x010e, B:56:0x010f), top: B:91:0x007d }] */
        /* JADX WARN: Code duplicated, block: B:54:0x0109 A[Catch: all -> 0x0095, TryCatch #0 {, blocks: (B:24:0x007d, B:26:0x0087, B:31:0x0098, B:36:0x00a4, B:38:0x00b9, B:41:0x00cd, B:43:0x00d1, B:45:0x00e2, B:47:0x00e8, B:49:0x00ec, B:52:0x0103, B:53:0x0108, B:54:0x0109, B:55:0x010e, B:56:0x010f), top: B:91:0x007d }] */
        /* JADX WARN: Code duplicated, block: B:59:0x0117  */
        /* JADX WARN: Code duplicated, block: B:60:0x011a  */
        /* JADX WARN: Code duplicated, block: B:62:0x0120  */
        /* JADX WARN: Code duplicated, block: B:63:0x0124  */
        /* JADX WARN: Code duplicated, block: B:66:0x0167  */
        /* JADX WARN: Code duplicated, block: B:67:0x0170  */
        /* JADX WARN: Code duplicated, block: B:69:0x0173  */
        /* JADX WARN: Code duplicated, block: B:70:0x0175  */
        /* JADX WARN: Code duplicated, block: B:73:0x018b  */
        /* JADX WARN: Code duplicated, block: B:76:0x0195  */
        /* JADX WARN: Code duplicated, block: B:77:0x019e  */
        /* JADX WARN: Code duplicated, block: B:80:0x01c0  */
        /* JADX WARN: Code duplicated, block: B:81:0x01df  */
        /* JADX WARN: Code duplicated, block: B:83:0x01e3  */
        /* JADX WARN: Code duplicated, block: B:85:0x0233  */
        /* JADX WARN: Code duplicated, block: B:91:0x007d A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002e -> B:12:0x0031). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            /*
                Method dump skipped, instruction units count: 574
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ugreen.aiaudio.vendor.sparkchain.SparkChainRecordingSession$consumeRealtimeTtsQueue$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SparkChainRecordingSession$consumeRealtimeTtsQueue$2(y yVar, Continuation<? super SparkChainRecordingSession$consumeRealtimeTtsQueue$2> continuation) {
        super(2, continuation);
        this.this$0 = yVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        SparkChainRecordingSession$consumeRealtimeTtsQueue$2 sparkChainRecordingSession$consumeRealtimeTtsQueue$2 = new SparkChainRecordingSession$consumeRealtimeTtsQueue$2(this.this$0, continuation);
        sparkChainRecordingSession$consumeRealtimeTtsQueue$2.L$0 = obj;
        return sparkChainRecordingSession$consumeRealtimeTtsQueue$2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:27:0x0084 A[Catch: all -> 0x001f, PHI: r2 r8 r9
  0x0084: PHI (r2v14 kotlinx.coroutines.channels.b) = (r2v16 kotlinx.coroutines.channels.b), (r2v18 kotlinx.coroutines.channels.b) binds: [B:25:0x0080, B:21:0x004c] A[DONT_GENERATE, DONT_INLINE]
  0x0084: PHI (r8v7 kotlinx.coroutines.channels.f) = (r8v9 kotlinx.coroutines.channels.f), (r8v11 kotlinx.coroutines.channels.f) binds: [B:25:0x0080, B:21:0x004c] A[DONT_GENERATE, DONT_INLINE]
  0x0084: PHI (r9v4 java.lang.Object) = (r9v10 java.lang.Object), (r9v11 java.lang.Object) binds: [B:25:0x0080, B:21:0x004c] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x001f, blocks: (B:8:0x001b, B:24:0x0074, B:27:0x0084, B:29:0x008c, B:31:0x009e, B:37:0x00b3, B:40:0x00e7, B:20:0x0049, B:23:0x0067), top: B:68:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:29:0x008c A[Catch: all -> 0x001f, TryCatch #1 {all -> 0x001f, blocks: (B:8:0x001b, B:24:0x0074, B:27:0x0084, B:29:0x008c, B:31:0x009e, B:37:0x00b3, B:40:0x00e7, B:20:0x0049, B:23:0x0067), top: B:68:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:31:0x009e A[Catch: all -> 0x001f, TryCatch #1 {all -> 0x001f, blocks: (B:8:0x001b, B:24:0x0074, B:27:0x0084, B:29:0x008c, B:31:0x009e, B:37:0x00b3, B:40:0x00e7, B:20:0x0049, B:23:0x0067), top: B:68:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b3 A[Catch: all -> 0x001f, TryCatch #1 {all -> 0x001f, blocks: (B:8:0x001b, B:24:0x0074, B:27:0x0084, B:29:0x008c, B:31:0x009e, B:37:0x00b3, B:40:0x00e7, B:20:0x0049, B:23:0x0067), top: B:68:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:46:0x0103 A[Catch: all -> 0x003d, TryCatch #0 {all -> 0x003d, blocks: (B:44:0x00fd, B:46:0x0103, B:47:0x0130, B:49:0x0134, B:51:0x0140, B:56:0x0153, B:60:0x0173, B:61:0x0178, B:15:0x0036), top: B:66:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0130 A[Catch: all -> 0x003d, TryCatch #0 {all -> 0x003d, blocks: (B:44:0x00fd, B:46:0x0103, B:47:0x0130, B:49:0x0134, B:51:0x0140, B:56:0x0153, B:60:0x0173, B:61:0x0178, B:15:0x0036), top: B:66:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0134 A[Catch: all -> 0x003d, TryCatch #0 {all -> 0x003d, blocks: (B:44:0x00fd, B:46:0x0103, B:47:0x0130, B:49:0x0134, B:51:0x0140, B:56:0x0153, B:60:0x0173, B:61:0x0178, B:15:0x0036), top: B:66:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0140 A[Catch: all -> 0x003d, TryCatch #0 {all -> 0x003d, blocks: (B:44:0x00fd, B:46:0x0103, B:47:0x0130, B:49:0x0134, B:51:0x0140, B:56:0x0153, B:60:0x0173, B:61:0x0178, B:15:0x0036), top: B:66:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x014e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0150  */
    /* JADX WARN: Code duplicated, block: B:56:0x0153 A[Catch: all -> 0x003d, TryCatch #0 {all -> 0x003d, blocks: (B:44:0x00fd, B:46:0x0103, B:47:0x0130, B:49:0x0134, B:51:0x0140, B:56:0x0153, B:60:0x0173, B:61:0x0178, B:15:0x0036), top: B:66:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0173 A[Catch: all -> 0x003d, TryCatch #0 {all -> 0x003d, blocks: (B:44:0x00fd, B:46:0x0103, B:47:0x0130, B:49:0x0134, B:51:0x0140, B:56:0x0153, B:60:0x0173, B:61:0x0178, B:15:0x0036), top: B:66:0x0036 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x016f -> B:24:0x0074). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.aiaudio.vendor.sparkchain.SparkChainRecordingSession$consumeRealtimeTtsQueue$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((SparkChainRecordingSession$consumeRealtimeTtsQueue$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
