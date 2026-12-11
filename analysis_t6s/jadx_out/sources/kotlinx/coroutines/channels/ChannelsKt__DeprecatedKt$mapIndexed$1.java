package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"E", "R", "Lkotlinx/coroutines/channels/p;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/channels/p;)V"}, k = 3, mv = {1, 9, 0})
@Wb.c(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$mapIndexed$1", f = "Deprecated.kt", l = {374, 375, 375}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$mapIndexed$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ r $this_mapIndexed;
    final /* synthetic */ p051dc.o $transform;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$mapIndexed$1(r rVar, p051dc.o oVar, Continuation<? super ChannelsKt__DeprecatedKt$mapIndexed$1> continuation) {
        super(2, continuation);
        this.$this_mapIndexed = rVar;
        this.$transform = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        ChannelsKt__DeprecatedKt$mapIndexed$1 channelsKt__DeprecatedKt$mapIndexed$1 = new ChannelsKt__DeprecatedKt$mapIndexed$1(this.$this_mapIndexed, this.$transform, continuation);
        channelsKt__DeprecatedKt$mapIndexed$1.L$0 = obj;
        return channelsKt__DeprecatedKt$mapIndexed$1;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0066  */
    /* JADX WARN: Code duplicated, block: B:19:0x0071  */
    /* JADX WARN: Code duplicated, block: B:22:0x008f  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00a5 -> B:13:0x0057). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L46
            if (r1 == r4) goto L38
            if (r1 == r3) goto L26
            if (r1 != r2) goto L1e
            int r1 = r11.I$0
            java.lang.Object r5 = r11.L$1
            kotlinx.coroutines.channels.b r5 = (kotlinx.coroutines.channels.b) r5
            java.lang.Object r6 = r11.L$0
            kotlinx.coroutines.channels.p r6 = (kotlinx.coroutines.channels.p) r6
            kotlin.f.b(r12)
            r12 = r6
            goto L57
        L1e:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L26:
            int r1 = r11.I$0
            java.lang.Object r5 = r11.L$2
            kotlinx.coroutines.channels.p r5 = (kotlinx.coroutines.channels.p) r5
            java.lang.Object r6 = r11.L$1
            kotlinx.coroutines.channels.b r6 = (kotlinx.coroutines.channels.b) r6
            java.lang.Object r7 = r11.L$0
            kotlinx.coroutines.channels.p r7 = (kotlinx.coroutines.channels.p) r7
            kotlin.f.b(r12)
            goto L93
        L38:
            int r1 = r11.I$0
            java.lang.Object r5 = r11.L$1
            kotlinx.coroutines.channels.b r5 = (kotlinx.coroutines.channels.b) r5
            java.lang.Object r6 = r11.L$0
            kotlinx.coroutines.channels.p r6 = (kotlinx.coroutines.channels.p) r6
            kotlin.f.b(r12)
            goto L69
        L46:
            kotlin.f.b(r12)
            java.lang.Object r12 = r11.L$0
            kotlinx.coroutines.channels.p r12 = (kotlinx.coroutines.channels.p) r12
            kotlinx.coroutines.channels.r r1 = r11.$this_mapIndexed
            kotlinx.coroutines.channels.b r1 = r1.iterator()
            r5 = 0
            r10 = r5
            r5 = r1
            r1 = r10
        L57:
            r11.L$0 = r12
            r11.L$1 = r5
            r11.I$0 = r1
            r11.label = r4
            java.lang.Object r6 = r5.a(r11)
            if (r6 != r0) goto L66
            goto La4
        L66:
            r10 = r6
            r6 = r12
            r12 = r10
        L69:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto La8
            java.lang.Object r12 = r5.c()
            dc.o r7 = r11.$transform
            int r8 = r1 + 1
            java.lang.Integer r9 = new java.lang.Integer
            r9.<init>(r1)
            r11.L$0 = r6
            r11.L$1 = r5
            r11.L$2 = r6
            r11.I$0 = r8
            r11.label = r3
            java.lang.Object r12 = r7.invoke(r9, r12, r11)
            if (r12 != r0) goto L8f
            goto La4
        L8f:
            r7 = r6
            r1 = r8
            r6 = r5
            r5 = r7
        L93:
            r11.L$0 = r7
            r11.L$1 = r6
            r8 = 0
            r11.L$2 = r8
            r11.I$0 = r1
            r11.label = r2
            java.lang.Object r12 = r5.s(r12, r11)
            if (r12 != r0) goto La5
        La4:
            return r0
        La5:
            r5 = r6
            r12 = r7
            goto L57
        La8:
            kotlin.m r12 = kotlin.m.f33901a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$mapIndexed$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(p pVar, Continuation<? super kotlin.m> continuation) {
        return ((ChannelsKt__DeprecatedKt$mapIndexed$1) create(pVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
