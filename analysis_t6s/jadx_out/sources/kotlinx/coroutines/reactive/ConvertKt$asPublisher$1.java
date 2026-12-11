package kotlinx.coroutines.reactive;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.channels.p;
import kotlinx.coroutines.channels.r;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/channels/p;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/channels/p;)V"}, k = 3, mv = {1, 9, 0})
@Wb.c(c = "kotlinx.coroutines.reactive.ConvertKt$asPublisher$1", f = "Convert.kt", l = {12, 13}, m = "invokeSuspend")
final class ConvertKt$asPublisher$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ r $this_asPublisher;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConvertKt$asPublisher$1(r rVar, Continuation continuation) {
        super(2, continuation);
        this.$this_asPublisher = rVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        ConvertKt$asPublisher$1 convertKt$asPublisher$1 = new ConvertKt$asPublisher$1(this.$this_asPublisher, continuation);
        convertKt$asPublisher$1.L$0 = obj;
        return convertKt$asPublisher$1;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0047  */
    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    /* JADX WARN: Code duplicated, block: B:21:0x0063  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0060, code lost:
    
        if (r4.s(r7, r6) == r0) goto L20;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0060 -> B:7:0x0017). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2d
            if (r1 == r3) goto L21
            if (r1 != r2) goto L19
            java.lang.Object r1 = r6.L$1
            kotlinx.coroutines.channels.b r1 = (kotlinx.coroutines.channels.b) r1
            java.lang.Object r4 = r6.L$0
            kotlinx.coroutines.channels.p r4 = (kotlinx.coroutines.channels.p) r4
            kotlin.f.b(r7)
        L17:
            r7 = r4
            goto L3a
        L19:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L21:
            java.lang.Object r1 = r6.L$1
            kotlinx.coroutines.channels.b r1 = (kotlinx.coroutines.channels.b) r1
            java.lang.Object r4 = r6.L$0
            kotlinx.coroutines.channels.p r4 = (kotlinx.coroutines.channels.p) r4
            kotlin.f.b(r7)
            goto L4a
        L2d:
            kotlin.f.b(r7)
            java.lang.Object r7 = r6.L$0
            kotlinx.coroutines.channels.p r7 = (kotlinx.coroutines.channels.p) r7
            kotlinx.coroutines.channels.r r1 = r6.$this_asPublisher
            kotlinx.coroutines.channels.b r1 = r1.iterator()
        L3a:
            r6.L$0 = r7
            r6.L$1 = r1
            r6.label = r3
            java.lang.Object r4 = r1.a(r6)
            if (r4 != r0) goto L47
            goto L62
        L47:
            r5 = r4
            r4 = r7
            r7 = r5
        L4a:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L63
            java.lang.Object r7 = r1.c()
            r6.L$0 = r4
            r6.L$1 = r1
            r6.label = r2
            java.lang.Object r7 = r4.s(r7, r6)
            if (r7 != r0) goto L17
        L62:
            return r0
        L63:
            kotlin.m r7 = kotlin.m.f33901a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.reactive.ConvertKt$asPublisher$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(p pVar, Continuation continuation) {
        return ((ConvertKt$asPublisher$1) create(pVar, continuation)).invokeSuspend(m.f33901a);
    }
}
