package kotlinx.coroutines.channels;

import com.jieli.jl_rcsp.constant.Command;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"E", "Lkotlinx/coroutines/channels/p;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/channels/p;)V"}, k = 3, mv = {1, 9, 0})
@Wb.c(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterIndexed$1", f = "Deprecated.kt", l = {Command.CMD_PHONE_NUMBER_PLAY_MODE, Command.CMD_NOTIFY_FILE_STRUCTURE_CHANGE, Command.CMD_NOTIFY_FILE_STRUCTURE_CHANGE}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$filterIndexed$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ p051dc.o $predicate;
    final /* synthetic */ r $this_filterIndexed;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$filterIndexed$1(r rVar, p051dc.o oVar, Continuation continuation) {
        super(2, continuation);
        this.$this_filterIndexed = rVar;
        this.$predicate = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        ChannelsKt__DeprecatedKt$filterIndexed$1 channelsKt__DeprecatedKt$filterIndexed$1 = new ChannelsKt__DeprecatedKt$filterIndexed$1(this.$this_filterIndexed, this.$predicate, continuation);
        channelsKt__DeprecatedKt$filterIndexed$1.L$0 = obj;
        return channelsKt__DeprecatedKt$filterIndexed$1;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006a A[PHI: r1 r6 r7 r13
  0x006a: PHI (r1v5 int) = (r1v8 int), (r1v9 int) binds: [B:14:0x0067, B:11:0x0039] A[DONT_GENERATE, DONT_INLINE]
  0x006a: PHI (r6v3 kotlinx.coroutines.channels.b) = (r6v4 kotlinx.coroutines.channels.b), (r6v6 kotlinx.coroutines.channels.b) binds: [B:14:0x0067, B:11:0x0039] A[DONT_GENERATE, DONT_INLINE]
  0x006a: PHI (r7v5 kotlinx.coroutines.channels.p) = (r7v7 kotlinx.coroutines.channels.p), (r7v9 kotlinx.coroutines.channels.p) binds: [B:14:0x0067, B:11:0x0039] A[DONT_GENERATE, DONT_INLINE]
  0x006a: PHI (r13v7 java.lang.Object) = (r13v13 java.lang.Object), (r13v0 java.lang.Object) binds: [B:14:0x0067, B:11:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x0072  */
    /* JADX WARN: Code duplicated, block: B:21:0x0090  */
    /* JADX WARN: Code duplicated, block: B:24:0x009c  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ad  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r12.label
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L47
            if (r1 == r5) goto L39
            if (r1 == r4) goto L26
            if (r1 != r3) goto L1e
            int r1 = r12.I$0
            java.lang.Object r6 = r12.L$1
            kotlinx.coroutines.channels.b r6 = (kotlinx.coroutines.channels.b) r6
            java.lang.Object r7 = r12.L$0
            kotlinx.coroutines.channels.p r7 = (kotlinx.coroutines.channels.p) r7
            kotlin.f.b(r13)
            goto L59
        L1e:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L26:
            int r1 = r12.I$0
            java.lang.Object r6 = r12.L$2
            java.lang.Object r7 = r12.L$1
            kotlinx.coroutines.channels.b r7 = (kotlinx.coroutines.channels.b) r7
            java.lang.Object r8 = r12.L$0
            kotlinx.coroutines.channels.p r8 = (kotlinx.coroutines.channels.p) r8
            kotlin.f.b(r13)
            r11 = r7
            r7 = r6
            r6 = r11
            goto L94
        L39:
            int r1 = r12.I$0
            java.lang.Object r6 = r12.L$1
            kotlinx.coroutines.channels.b r6 = (kotlinx.coroutines.channels.b) r6
            java.lang.Object r7 = r12.L$0
            kotlinx.coroutines.channels.p r7 = (kotlinx.coroutines.channels.p) r7
            kotlin.f.b(r13)
            goto L6a
        L47:
            kotlin.f.b(r13)
            java.lang.Object r13 = r12.L$0
            kotlinx.coroutines.channels.p r13 = (kotlinx.coroutines.channels.p) r13
            kotlinx.coroutines.channels.r r1 = r12.$this_filterIndexed
            kotlinx.coroutines.channels.b r1 = r1.iterator()
            r6 = 0
            r7 = r6
            r6 = r1
            r1 = r7
            r7 = r13
        L59:
            r12.L$0 = r7
            r12.L$1 = r6
            r12.L$2 = r2
            r12.I$0 = r1
            r12.label = r5
            java.lang.Object r13 = r6.a(r12)
            if (r13 != r0) goto L6a
            goto Lac
        L6a:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto Laf
            java.lang.Object r13 = r6.c()
            dc.o r8 = r12.$predicate
            int r9 = r1 + 1
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r1)
            r12.L$0 = r7
            r12.L$1 = r6
            r12.L$2 = r13
            r12.I$0 = r9
            r12.label = r4
            java.lang.Object r1 = r8.invoke(r10, r13, r12)
            if (r1 != r0) goto L90
            goto Lac
        L90:
            r8 = r7
            r7 = r13
            r13 = r1
            r1 = r9
        L94:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto Lad
            r12.L$0 = r8
            r12.L$1 = r6
            r12.L$2 = r2
            r12.I$0 = r1
            r12.label = r3
            java.lang.Object r13 = r8.s(r7, r12)
            if (r13 != r0) goto Lad
        Lac:
            return r0
        Lad:
            r7 = r8
            goto L59
        Laf:
            kotlin.m r13 = kotlin.m.f33901a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterIndexed$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(p pVar, Continuation continuation) {
        return ((ChannelsKt__DeprecatedKt$filterIndexed$1) create(pVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
