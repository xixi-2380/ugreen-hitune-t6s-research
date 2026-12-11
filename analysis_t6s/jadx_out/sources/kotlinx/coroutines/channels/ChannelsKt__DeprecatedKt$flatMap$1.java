package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"E", "R", "Lkotlinx/coroutines/channels/p;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/channels/p;)V"}, k = 3, mv = {1, 9, 0})
@Wb.c(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$flatMap$1", f = "Deprecated.kt", l = {351, 352, 352}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$flatMap$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ r $this_flatMap;
    final /* synthetic */ Function2 $transform;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$flatMap$1(r rVar, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.$this_flatMap = rVar;
        this.$transform = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        ChannelsKt__DeprecatedKt$flatMap$1 channelsKt__DeprecatedKt$flatMap$1 = new ChannelsKt__DeprecatedKt$flatMap$1(this.$this_flatMap, this.$transform, continuation);
        channelsKt__DeprecatedKt$flatMap$1.L$0 = obj;
        return channelsKt__DeprecatedKt$flatMap$1;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0049 A[PHI: r1 r5
  0x0049: PHI (r1v5 kotlinx.coroutines.channels.b) = (r1v2 kotlinx.coroutines.channels.b), (r1v3 kotlinx.coroutines.channels.b), (r1v11 kotlinx.coroutines.channels.b) binds: [B:12:0x003b, B:22:0x007d, B:7:0x000f] A[DONT_GENERATE, DONT_INLINE]
  0x0049: PHI (r5v3 kotlinx.coroutines.channels.p) = (r5v0 kotlinx.coroutines.channels.p), (r5v1 kotlinx.coroutines.channels.p), (r5v9 kotlinx.coroutines.channels.p) binds: [B:12:0x003b, B:22:0x007d, B:7:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x0056 A[PHI: r1 r5 r8
  0x0056: PHI (r1v4 kotlinx.coroutines.channels.b) = (r1v5 kotlinx.coroutines.channels.b), (r1v7 kotlinx.coroutines.channels.b) binds: [B:14:0x0053, B:11:0x002f] A[DONT_GENERATE, DONT_INLINE]
  0x0056: PHI (r5v2 kotlinx.coroutines.channels.p) = (r5v3 kotlinx.coroutines.channels.p), (r5v5 kotlinx.coroutines.channels.p) binds: [B:14:0x0053, B:11:0x002f] A[DONT_GENERATE, DONT_INLINE]
  0x0056: PHI (r8v6 java.lang.Object) = (r8v12 java.lang.Object), (r8v0 java.lang.Object) binds: [B:14:0x0053, B:11:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x005e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0071 A[PHI: r1 r5 r8
  0x0071: PHI (r1v3 kotlinx.coroutines.channels.b) = (r1v4 kotlinx.coroutines.channels.b), (r1v9 kotlinx.coroutines.channels.b) binds: [B:19:0x006e, B:10:0x0023] A[DONT_GENERATE, DONT_INLINE]
  0x0071: PHI (r5v1 kotlinx.coroutines.channels.p) = (r5v2 kotlinx.coroutines.channels.p), (r5v7 kotlinx.coroutines.channels.p) binds: [B:19:0x006e, B:10:0x0023] A[DONT_GENERATE, DONT_INLINE]
  0x0071: PHI (r8v3 java.lang.Object) = (r8v11 java.lang.Object), (r8v0 java.lang.Object) binds: [B:19:0x006e, B:10:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x007d -> B:13:0x0049). Please report as a decompilation issue!!! */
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
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L3b
            if (r1 == r4) goto L2f
            if (r1 == r3) goto L23
            if (r1 != r2) goto L1b
            java.lang.Object r1 = r7.L$1
            kotlinx.coroutines.channels.b r1 = (kotlinx.coroutines.channels.b) r1
            java.lang.Object r5 = r7.L$0
            kotlinx.coroutines.channels.p r5 = (kotlinx.coroutines.channels.p) r5
            kotlin.f.b(r8)
            goto L49
        L1b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L23:
            java.lang.Object r1 = r7.L$1
            kotlinx.coroutines.channels.b r1 = (kotlinx.coroutines.channels.b) r1
            java.lang.Object r5 = r7.L$0
            kotlinx.coroutines.channels.p r5 = (kotlinx.coroutines.channels.p) r5
            kotlin.f.b(r8)
            goto L71
        L2f:
            java.lang.Object r1 = r7.L$1
            kotlinx.coroutines.channels.b r1 = (kotlinx.coroutines.channels.b) r1
            java.lang.Object r5 = r7.L$0
            kotlinx.coroutines.channels.p r5 = (kotlinx.coroutines.channels.p) r5
            kotlin.f.b(r8)
            goto L56
        L3b:
            kotlin.f.b(r8)
            java.lang.Object r8 = r7.L$0
            kotlinx.coroutines.channels.p r8 = (kotlinx.coroutines.channels.p) r8
            kotlinx.coroutines.channels.r r1 = r7.$this_flatMap
            kotlinx.coroutines.channels.b r1 = r1.iterator()
            r5 = r8
        L49:
            r7.L$0 = r5
            r7.L$1 = r1
            r7.label = r4
            java.lang.Object r8 = r1.a(r7)
            if (r8 != r0) goto L56
            goto L7f
        L56:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L80
            java.lang.Object r8 = r1.c()
            kotlin.jvm.functions.Function2 r6 = r7.$transform
            r7.L$0 = r5
            r7.L$1 = r1
            r7.label = r3
            java.lang.Object r8 = r6.invoke(r8, r7)
            if (r8 != r0) goto L71
            goto L7f
        L71:
            kotlinx.coroutines.channels.r r8 = (kotlinx.coroutines.channels.r) r8
            r7.L$0 = r5
            r7.L$1 = r1
            r7.label = r2
            java.lang.Object r8 = kotlinx.coroutines.channels.l.g(r8, r5, r7)
            if (r8 != r0) goto L49
        L7f:
            return r0
        L80:
            kotlin.m r8 = kotlin.m.f33901a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$flatMap$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(p pVar, Continuation continuation) {
        return ((ChannelsKt__DeprecatedKt$flatMap$1) create(pVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
