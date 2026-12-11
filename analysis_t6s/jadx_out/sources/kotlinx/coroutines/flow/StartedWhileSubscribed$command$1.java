package kotlinx.coroutines.flow;

import com.alibaba.fastjson.asm.Opcodes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/j;", "Lkotlinx/coroutines/flow/SharingCommand;", "", "count", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/flow/j;I)V"}, k = 3, mv = {1, 9, 0})
@Wb.c(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", f = "SharingStarted.kt", l = {174, Opcodes.ARETURN, Opcodes.GETSTATIC, 179, Opcodes.PUTFIELD}, m = "invokeSuspend")
final class StartedWhileSubscribed$command$1 extends SuspendLambda implements p051dc.o {
    /* synthetic */ int I$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ S0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartedWhileSubscribed$command$1(S0 s10, Continuation<? super StartedWhileSubscribed$command$1> continuation) {
        super(3, continuation);
        this.this$0 = s10;
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((InterfaceC2084j) obj, ((Number) obj2).intValue(), (Continuation<? super kotlin.m>) obj3);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0072 A[PHI: r1
  0x0072: PHI (r1v4 kotlinx.coroutines.flow.j) = (r1v3 kotlinx.coroutines.flow.j), (r1v9 kotlinx.coroutines.flow.j) binds: [B:25:0x006f, B:13:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        if (r1.emit(r9, r8) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0092, code lost:
    
        if (r1.emit(r9, r8) == r0) goto L32;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r8.label
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L3a
            if (r1 == r6) goto L36
            if (r1 == r5) goto L2e
            if (r1 == r4) goto L26
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            goto L36
        L16:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1e:
            java.lang.Object r1 = r8.L$0
            kotlinx.coroutines.flow.j r1 = (kotlinx.coroutines.flow.InterfaceC2084j) r1
            kotlin.f.b(r9)
            goto L87
        L26:
            java.lang.Object r1 = r8.L$0
            kotlinx.coroutines.flow.j r1 = (kotlinx.coroutines.flow.InterfaceC2084j) r1
            kotlin.f.b(r9)
            goto L72
        L2e:
            java.lang.Object r1 = r8.L$0
            kotlinx.coroutines.flow.j r1 = (kotlinx.coroutines.flow.InterfaceC2084j) r1
            kotlin.f.b(r9)
            goto L60
        L36:
            kotlin.f.b(r9)
            goto L95
        L3a:
            kotlin.f.b(r9)
            java.lang.Object r9 = r8.L$0
            r1 = r9
            kotlinx.coroutines.flow.j r1 = (kotlinx.coroutines.flow.InterfaceC2084j) r1
            int r9 = r8.I$0
            if (r9 <= 0) goto L51
            kotlinx.coroutines.flow.SharingCommand r9 = kotlinx.coroutines.flow.SharingCommand.START
            r8.label = r6
            java.lang.Object r9 = r1.emit(r9, r8)
            if (r9 != r0) goto L95
            goto L94
        L51:
            kotlinx.coroutines.flow.S0 r9 = r8.this$0
            long r6 = r9.f35192a
            r8.L$0 = r1
            r8.label = r5
            java.lang.Object r9 = kotlinx.coroutines.D.m(r6, r8)
            if (r9 != r0) goto L60
            goto L94
        L60:
            kotlinx.coroutines.flow.S0 r9 = r8.this$0
            r9.getClass()
            kotlinx.coroutines.flow.SharingCommand r9 = kotlinx.coroutines.flow.SharingCommand.STOP
            r8.L$0 = r1
            r8.label = r4
            java.lang.Object r9 = r1.emit(r9, r8)
            if (r9 != r0) goto L72
            goto L94
        L72:
            kotlinx.coroutines.flow.S0 r9 = r8.this$0
            r9.getClass()
            r8.L$0 = r1
            r8.label = r3
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.Object r9 = kotlinx.coroutines.D.m(r3, r8)
            if (r9 != r0) goto L87
            goto L94
        L87:
            kotlinx.coroutines.flow.SharingCommand r9 = kotlinx.coroutines.flow.SharingCommand.STOP_AND_RESET_REPLAY_CACHE
            r3 = 0
            r8.L$0 = r3
            r8.label = r2
            java.lang.Object r9 = r1.emit(r9, r8)
            if (r9 != r0) goto L95
        L94:
            return r0
        L95:
            kotlin.m r9 = kotlin.m.f33901a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.StartedWhileSubscribed$command$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(InterfaceC2084j interfaceC2084j, int i3, Continuation<? super kotlin.m> continuation) {
        StartedWhileSubscribed$command$1 startedWhileSubscribed$command$1 = new StartedWhileSubscribed$command$1(this.this$0, continuation);
        startedWhileSubscribed$command$1.L$0 = interfaceC2084j;
        startedWhileSubscribed$command$1.I$0 = i3;
        return startedWhileSubscribed$command$1.invokeSuspend(kotlin.m.f33901a);
    }
}
