package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"E", "R", "V", "Lkotlinx/coroutines/channels/p;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/channels/p;)V"}, k = 3, mv = {1, 9, 0})
@Wb.c(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$zip$2", f = "Deprecated.kt", l = {517, 499, 501}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$zip$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ r $other;
    final /* synthetic */ r $this_zip;
    final /* synthetic */ Function2 $transform;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$zip$2(r rVar, r rVar2, Function2 function2, Continuation<? super ChannelsKt__DeprecatedKt$zip$2> continuation) {
        super(2, continuation);
        this.$other = rVar;
        this.$this_zip = rVar2;
        this.$transform = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        ChannelsKt__DeprecatedKt$zip$2 channelsKt__DeprecatedKt$zip$2 = new ChannelsKt__DeprecatedKt$zip$2(this.$other, this.$this_zip, this.$transform, continuation);
        channelsKt__DeprecatedKt$zip$2.L$0 = obj;
        return channelsKt__DeprecatedKt$zip$2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009a  */
    /* JADX WARN: Code duplicated, block: B:27:0x009b A[Catch: all -> 0x0028, PHI: r1 r6 r7 r8 r9 r13
  0x009b: PHI (r1v5 kotlinx.coroutines.channels.b) = (r1v6 kotlinx.coroutines.channels.b), (r1v8 kotlinx.coroutines.channels.b) binds: [B:25:0x0098, B:20:0x0069] A[DONT_GENERATE, DONT_INLINE]
  0x009b: PHI (r6v7 kotlinx.coroutines.channels.r) = (r6v9 kotlinx.coroutines.channels.r), (r6v11 kotlinx.coroutines.channels.r) binds: [B:25:0x0098, B:20:0x0069] A[DONT_GENERATE, DONT_INLINE]
  0x009b: PHI (r7v5 kotlin.jvm.functions.Function2) = (r7v7 kotlin.jvm.functions.Function2), (r7v9 kotlin.jvm.functions.Function2) binds: [B:25:0x0098, B:20:0x0069] A[DONT_GENERATE, DONT_INLINE]
  0x009b: PHI (r8v5 kotlinx.coroutines.channels.b) = (r8v7 kotlinx.coroutines.channels.b), (r8v9 kotlinx.coroutines.channels.b) binds: [B:25:0x0098, B:20:0x0069] A[DONT_GENERATE, DONT_INLINE]
  0x009b: PHI (r9v5 kotlinx.coroutines.channels.p) = (r9v7 kotlinx.coroutines.channels.p), (r9v9 kotlinx.coroutines.channels.p) binds: [B:25:0x0098, B:20:0x0069] A[DONT_GENERATE, DONT_INLINE]
  0x009b: PHI (r13v12 java.lang.Object) = (r13v18 java.lang.Object), (r13v0 java.lang.Object) binds: [B:25:0x0098, B:20:0x0069] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x0028, blocks: (B:8:0x0024, B:24:0x0086, B:27:0x009b, B:29:0x00a3, B:20:0x0069, B:23:0x007e), top: B:49:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a3 A[Catch: all -> 0x0028, TRY_LEAVE, TryCatch #2 {all -> 0x0028, blocks: (B:8:0x0024, B:24:0x0086, B:27:0x009b, B:29:0x00a3, B:20:0x0069, B:23:0x007e), top: B:49:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cb A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #0 {all -> 0x0051, blocks: (B:33:0x00c3, B:35:0x00cb, B:15:0x0049), top: B:45:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00e8  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$zip$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(p pVar, Continuation<? super kotlin.m> continuation) {
        return ((ChannelsKt__DeprecatedKt$zip$2) create(pVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
