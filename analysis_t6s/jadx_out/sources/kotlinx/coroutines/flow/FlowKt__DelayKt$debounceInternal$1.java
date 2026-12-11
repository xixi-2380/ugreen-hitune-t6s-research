package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlinx/coroutines/B;", "Lkotlinx/coroutines/flow/j;", "downstream", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {1, 9, 0})
@Wb.c(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1", f = "Delay.kt", l = {215, 418}, m = "invokeSuspend")
final class FlowKt__DelayKt$debounceInternal$1 extends SuspendLambda implements p051dc.o {
    final /* synthetic */ InterfaceC2082i $this_debounceInternal;
    final /* synthetic */ Function1 $timeoutMillisSelector;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$debounceInternal$1(Function1 function1, InterfaceC2082i interfaceC2082i, Continuation<? super FlowKt__DelayKt$debounceInternal$1> continuation) {
        super(3, continuation);
        this.$timeoutMillisSelector = function1;
        this.$this_debounceInternal = interfaceC2082i;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0061  */
    /* JADX WARN: Code duplicated, block: B:16:0x006a  */
    /* JADX WARN: Code duplicated, block: B:18:0x0070  */
    /* JADX WARN: Code duplicated, block: B:21:0x0083  */
    /* JADX WARN: Code duplicated, block: B:22:0x0085  */
    /* JADX WARN: Code duplicated, block: B:24:0x0089  */
    /* JADX WARN: Code duplicated, block: B:29:0x009d A[PHI: r1 r5 r6 r7
  0x009d: PHI (r1v3 kotlin.jvm.internal.Ref$LongRef) = (r1v5 kotlin.jvm.internal.Ref$LongRef), (r1v7 kotlin.jvm.internal.Ref$LongRef), (r1v7 kotlin.jvm.internal.Ref$LongRef) binds: [B:28:0x009b, B:15:0x0068, B:21:0x0083] A[DONT_GENERATE, DONT_INLINE]
  0x009d: PHI (r5v2 kotlin.jvm.internal.Ref$ObjectRef) = 
  (r5v4 kotlin.jvm.internal.Ref$ObjectRef)
  (r5v5 kotlin.jvm.internal.Ref$ObjectRef)
  (r5v5 kotlin.jvm.internal.Ref$ObjectRef)
 binds: [B:28:0x009b, B:15:0x0068, B:21:0x0083] A[DONT_GENERATE, DONT_INLINE]
  0x009d: PHI (r6v3 kotlinx.coroutines.channels.r) = (r6v5 kotlinx.coroutines.channels.r), (r6v6 kotlinx.coroutines.channels.r), (r6v6 kotlinx.coroutines.channels.r) binds: [B:28:0x009b, B:15:0x0068, B:21:0x0083] A[DONT_GENERATE, DONT_INLINE]
  0x009d: PHI (r7v2 kotlinx.coroutines.flow.j) = (r7v4 kotlinx.coroutines.flow.j), (r7v5 kotlinx.coroutines.flow.j), (r7v5 kotlinx.coroutines.flow.j) binds: [B:28:0x009b, B:15:0x0068, B:21:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00de  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0098, code lost:
    
        if (r7.emit(r15, r14) == r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00db, code lost:
    
        if (r7.g(r14) == r0) goto L37;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00db -> B:7:0x001c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // p051dc.o
    public final Object invoke(kotlinx.coroutines.B b10, InterfaceC2084j interfaceC2084j, Continuation<? super kotlin.m> continuation) {
        FlowKt__DelayKt$debounceInternal$1 flowKt__DelayKt$debounceInternal$1 = new FlowKt__DelayKt$debounceInternal$1(this.$timeoutMillisSelector, this.$this_debounceInternal, continuation);
        flowKt__DelayKt$debounceInternal$1.L$0 = b10;
        flowKt__DelayKt$debounceInternal$1.L$1 = interfaceC2084j;
        return flowKt__DelayKt$debounceInternal$1.invokeSuspend(kotlin.m.f33901a);
    }
}
