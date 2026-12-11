package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"E", "Lkotlinx/coroutines/channels/p;", "Lkotlin/collections/A;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/channels/p;)V"}, k = 3, mv = {1, 9, 0})
@Wb.c(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$withIndex$1", f = "Deprecated.kt", l = {400, 401}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$withIndex$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ r $this_withIndex;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$withIndex$1(r rVar, Continuation continuation) {
        super(2, continuation);
        this.$this_withIndex = rVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        ChannelsKt__DeprecatedKt$withIndex$1 channelsKt__DeprecatedKt$withIndex$1 = new ChannelsKt__DeprecatedKt$withIndex$1(this.$this_withIndex, continuation);
        channelsKt__DeprecatedKt$withIndex$1.L$0 = obj;
        return channelsKt__DeprecatedKt$withIndex$1;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0051  */
    /* JADX WARN: Code duplicated, block: B:18:0x005f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0079  */
    /* JADX WARN: Code duplicated, block: B:22:0x007c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0079 -> B:7:0x001c). Please report as a decompilation issue!!! */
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
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r9.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L34
            if (r1 == r3) goto L26
            if (r1 != r2) goto L1e
            int r1 = r9.I$0
            java.lang.Object r4 = r9.L$1
            kotlinx.coroutines.channels.b r4 = (kotlinx.coroutines.channels.b) r4
            java.lang.Object r5 = r9.L$0
            kotlinx.coroutines.channels.p r5 = (kotlinx.coroutines.channels.p) r5
            kotlin.f.b(r10)
            r10 = r4
            r4 = r1
            r1 = r10
        L1c:
            r10 = r5
            goto L42
        L1e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L26:
            int r1 = r9.I$0
            java.lang.Object r4 = r9.L$1
            kotlinx.coroutines.channels.b r4 = (kotlinx.coroutines.channels.b) r4
            java.lang.Object r5 = r9.L$0
            kotlinx.coroutines.channels.p r5 = (kotlinx.coroutines.channels.p) r5
            kotlin.f.b(r10)
            goto L57
        L34:
            kotlin.f.b(r10)
            java.lang.Object r10 = r9.L$0
            kotlinx.coroutines.channels.p r10 = (kotlinx.coroutines.channels.p) r10
            kotlinx.coroutines.channels.r r1 = r9.$this_withIndex
            kotlinx.coroutines.channels.b r1 = r1.iterator()
            r4 = 0
        L42:
            r9.L$0 = r10
            r9.L$1 = r1
            r9.I$0 = r4
            r9.label = r3
            java.lang.Object r5 = r1.a(r9)
            if (r5 != r0) goto L51
            goto L78
        L51:
            r8 = r5
            r5 = r10
            r10 = r8
            r8 = r4
            r4 = r1
            r1 = r8
        L57:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L7c
            java.lang.Object r10 = r4.c()
            kotlin.collections.A r6 = new kotlin.collections.A
            int r7 = r1 + 1
            r6.<init>(r1, r10)
            r9.L$0 = r5
            r9.L$1 = r4
            r9.I$0 = r7
            r9.label = r2
            java.lang.Object r10 = r5.s(r6, r9)
            if (r10 != r0) goto L79
        L78:
            return r0
        L79:
            r1 = r4
            r4 = r7
            goto L1c
        L7c:
            kotlin.m r10 = kotlin.m.f33901a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$withIndex$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(p pVar, Continuation continuation) {
        return ((ChannelsKt__DeprecatedKt$withIndex$1) create(pVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
