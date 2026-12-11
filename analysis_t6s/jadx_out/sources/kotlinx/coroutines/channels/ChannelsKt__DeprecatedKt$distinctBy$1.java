package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"E", "K", "Lkotlinx/coroutines/channels/p;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/channels/p;)V"}, k = 3, mv = {1, 9, 0})
@Wb.c(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$distinctBy$1", f = "Deprecated.kt", l = {HttpStatusCodesKt.HTTP_EXPECTATION_FAILED, 418, HttpStatusCodesKt.HTTP_METHOD_FAILURE}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$distinctBy$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $selector;
    final /* synthetic */ r $this_distinctBy;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$distinctBy$1(r rVar, Function2 function2, Continuation<? super ChannelsKt__DeprecatedKt$distinctBy$1> continuation) {
        super(2, continuation);
        this.$this_distinctBy = rVar;
        this.$selector = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        ChannelsKt__DeprecatedKt$distinctBy$1 channelsKt__DeprecatedKt$distinctBy$1 = new ChannelsKt__DeprecatedKt$distinctBy$1(this.$this_distinctBy, this.$selector, continuation);
        channelsKt__DeprecatedKt$distinctBy$1.L$0 = obj;
        return channelsKt__DeprecatedKt$distinctBy$1;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0077 A[PHI: r1 r5 r6 r11
  0x0077: PHI (r1v5 kotlinx.coroutines.channels.b) = (r1v6 kotlinx.coroutines.channels.b), (r1v11 kotlinx.coroutines.channels.b) binds: [B:14:0x0074, B:11:0x003f] A[DONT_GENERATE, DONT_INLINE]
  0x0077: PHI (r5v6 java.util.HashSet) = (r5v8 java.util.HashSet), (r5v12 java.util.HashSet) binds: [B:14:0x0074, B:11:0x003f] A[DONT_GENERATE, DONT_INLINE]
  0x0077: PHI (r6v3 kotlinx.coroutines.channels.p) = (r6v5 kotlinx.coroutines.channels.p), (r6v10 kotlinx.coroutines.channels.p) binds: [B:14:0x0074, B:11:0x003f] A[DONT_GENERATE, DONT_INLINE]
  0x0077: PHI (r11v4 java.lang.Object) = (r11v11 java.lang.Object), (r11v0 java.lang.Object) binds: [B:14:0x0074, B:11:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x007f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0096  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b8 A[PHI: r1 r6 r7
  0x00b8: PHI (r1v7 kotlinx.coroutines.channels.b) = (r1v3 kotlinx.coroutines.channels.b), (r1v9 kotlinx.coroutines.channels.b) binds: [B:23:0x009f, B:28:0x00b4] A[DONT_GENERATE, DONT_INLINE]
  0x00b8: PHI (r6v6 java.util.HashSet) = (r6v2 java.util.HashSet), (r6v8 java.util.HashSet) binds: [B:23:0x009f, B:28:0x00b4] A[DONT_GENERATE, DONT_INLINE]
  0x00b8: PHI (r7v4 kotlinx.coroutines.channels.p) = (r7v0 kotlinx.coroutines.channels.p), (r7v5 kotlinx.coroutines.channels.p) binds: [B:23:0x009f, B:28:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x009f -> B:29:0x00b8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00b2 -> B:28:0x00b4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r10.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L4f
            if (r1 == r4) goto L3f
            if (r1 == r3) goto L2a
            if (r1 != r2) goto L22
            java.lang.Object r1 = r10.L$3
            java.lang.Object r5 = r10.L$2
            kotlinx.coroutines.channels.b r5 = (kotlinx.coroutines.channels.b) r5
            java.lang.Object r6 = r10.L$1
            java.util.HashSet r6 = (java.util.HashSet) r6
            java.lang.Object r7 = r10.L$0
            kotlinx.coroutines.channels.p r7 = (kotlinx.coroutines.channels.p) r7
            kotlin.f.b(r11)
            goto Lb4
        L22:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L2a:
            java.lang.Object r1 = r10.L$3
            java.lang.Object r5 = r10.L$2
            kotlinx.coroutines.channels.b r5 = (kotlinx.coroutines.channels.b) r5
            java.lang.Object r6 = r10.L$1
            java.util.HashSet r6 = (java.util.HashSet) r6
            java.lang.Object r7 = r10.L$0
            kotlinx.coroutines.channels.p r7 = (kotlinx.coroutines.channels.p) r7
            kotlin.f.b(r11)
            r9 = r5
            r5 = r1
            r1 = r9
            goto L9b
        L3f:
            java.lang.Object r1 = r10.L$2
            kotlinx.coroutines.channels.b r1 = (kotlinx.coroutines.channels.b) r1
            java.lang.Object r5 = r10.L$1
            java.util.HashSet r5 = (java.util.HashSet) r5
            java.lang.Object r6 = r10.L$0
            kotlinx.coroutines.channels.p r6 = (kotlinx.coroutines.channels.p) r6
            kotlin.f.b(r11)
            goto L77
        L4f:
            kotlin.f.b(r11)
            java.lang.Object r11 = r10.L$0
            kotlinx.coroutines.channels.p r11 = (kotlinx.coroutines.channels.p) r11
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            kotlinx.coroutines.channels.r r5 = r10.$this_distinctBy
            kotlinx.coroutines.channels.b r5 = r5.iterator()
            r6 = r5
            r5 = r1
            r1 = r6
            r6 = r11
        L65:
            r10.L$0 = r6
            r10.L$1 = r5
            r10.L$2 = r1
            r11 = 0
            r10.L$3 = r11
            r10.label = r4
            java.lang.Object r11 = r1.a(r10)
            if (r11 != r0) goto L77
            goto Lb1
        L77:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto Lbb
            java.lang.Object r11 = r1.c()
            kotlin.jvm.functions.Function2 r7 = r10.$selector
            r10.L$0 = r6
            r10.L$1 = r5
            r10.L$2 = r1
            r10.L$3 = r11
            r10.label = r3
            java.lang.Object r7 = r7.invoke(r11, r10)
            if (r7 != r0) goto L96
            goto Lb1
        L96:
            r9 = r5
            r5 = r11
            r11 = r7
            r7 = r6
            r6 = r9
        L9b:
            boolean r8 = r6.contains(r11)
            if (r8 != 0) goto Lb8
            r10.L$0 = r7
            r10.L$1 = r6
            r10.L$2 = r1
            r10.L$3 = r11
            r10.label = r2
            java.lang.Object r5 = r7.s(r5, r10)
            if (r5 != r0) goto Lb2
        Lb1:
            return r0
        Lb2:
            r5 = r1
            r1 = r11
        Lb4:
            r6.add(r1)
            r1 = r5
        Lb8:
            r5 = r6
            r6 = r7
            goto L65
        Lbb:
            kotlin.m r11 = kotlin.m.f33901a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$distinctBy$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(p pVar, Continuation<? super kotlin.m> continuation) {
        return ((ChannelsKt__DeprecatedKt$distinctBy$1) create(pVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
