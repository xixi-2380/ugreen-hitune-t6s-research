package kotlinx.coroutines.channels;

import com.realsil.sdk.dfu.DfuException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"E", "Lkotlinx/coroutines/channels/p;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/channels/p;)V"}, k = 3, mv = {1, 9, 0})
@Wb.c(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$take$1", f = "Deprecated.kt", l = {DfuException.ERROR_DFU_ENABLE_BUFFER_CHECK_NO_RESPONSE, DfuException.ERROR_DFU_PUB_KEYS_CONFLICT}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$take$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $n;
    final /* synthetic */ r $this_take;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$take$1(int i3, r rVar, Continuation continuation) {
        super(2, continuation);
        this.$n = i3;
        this.$this_take = rVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        ChannelsKt__DeprecatedKt$take$1 channelsKt__DeprecatedKt$take$1 = new ChannelsKt__DeprecatedKt$take$1(this.$n, this.$this_take, continuation);
        channelsKt__DeprecatedKt$take$1.L$0 = obj;
        return channelsKt__DeprecatedKt$take$1;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
    
        if (r5.s(r8, r7) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0074, code lost:
    
        if (r1 == 0) goto L27;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x006f -> B:7:0x0019). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L31
            if (r1 == r3) goto L23
            if (r1 != r2) goto L1b
            int r1 = r7.I$0
            java.lang.Object r4 = r7.L$1
            kotlinx.coroutines.channels.b r4 = (kotlinx.coroutines.channels.b) r4
            java.lang.Object r5 = r7.L$0
            kotlinx.coroutines.channels.p r5 = (kotlinx.coroutines.channels.p) r5
            kotlin.f.b(r8)
        L19:
            r8 = r5
            goto L72
        L1b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L23:
            int r1 = r7.I$0
            java.lang.Object r4 = r7.L$1
            kotlinx.coroutines.channels.b r4 = (kotlinx.coroutines.channels.b) r4
            java.lang.Object r5 = r7.L$0
            kotlinx.coroutines.channels.p r5 = (kotlinx.coroutines.channels.p) r5
            kotlin.f.b(r8)
            goto L57
        L31:
            kotlin.f.b(r8)
            java.lang.Object r8 = r7.L$0
            kotlinx.coroutines.channels.p r8 = (kotlinx.coroutines.channels.p) r8
            int r1 = r7.$n
            if (r1 != 0) goto L3d
            goto L76
        L3d:
            if (r1 < 0) goto L79
            kotlinx.coroutines.channels.r r4 = r7.$this_take
            kotlinx.coroutines.channels.b r4 = r4.iterator()
        L45:
            r7.L$0 = r8
            r7.L$1 = r4
            r7.I$0 = r1
            r7.label = r3
            java.lang.Object r5 = r4.a(r7)
            if (r5 != r0) goto L54
            goto L71
        L54:
            r6 = r5
            r5 = r8
            r8 = r6
        L57:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L76
            java.lang.Object r8 = r4.c()
            r7.L$0 = r5
            r7.L$1 = r4
            r7.I$0 = r1
            r7.label = r2
            java.lang.Object r8 = r5.s(r8, r7)
            if (r8 != r0) goto L19
        L71:
            return r0
        L72:
            int r1 = r1 + (-1)
            if (r1 != 0) goto L45
        L76:
            kotlin.m r8 = kotlin.m.f33901a
            return r8
        L79:
            java.lang.String r8 = "Requested element count "
            java.lang.String r0 = " is less than zero."
            java.lang.String r8 = androidx.appcompat.widget.d1.m(r1, r8, r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r8 = r8.toString()
            r0.<init>(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$take$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(p pVar, Continuation continuation) {
        return ((ChannelsKt__DeprecatedKt$take$1) create(pVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
