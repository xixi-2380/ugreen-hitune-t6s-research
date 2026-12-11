package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/sequences/l;", "Lkotlinx/coroutines/g0;", "Lkotlin/m;", "<anonymous>", "(Lkotlin/sequences/l;)V"}, k = 3, mv = {1, 9, 0})
@Wb.c(c = "kotlinx.coroutines.JobSupport$children$1", f = "JobSupport.kt", l = {963, 965}, m = "invokeSuspend")
final class JobSupport$children$1 extends RestrictedSuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ p0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JobSupport$children$1(p0 p0Var, Continuation<? super JobSupport$children$1> continuation) {
        super(2, continuation);
        this.this$0 = p0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        JobSupport$children$1 jobSupport$children$1 = new JobSupport$children$1(this.this$0, continuation);
        jobSupport$children$1.L$0 = obj;
        return jobSupport$children$1;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0069 -> B:27:0x007f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007c -> B:27:0x007f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L28
            if (r1 == r3) goto L24
            if (r1 != r2) goto L1c
            java.lang.Object r1 = r5.L$2
            kotlinx.coroutines.internal.i r1 = (kotlinx.coroutines.internal.i) r1
            java.lang.Object r3 = r5.L$1
            kotlinx.coroutines.s0 r3 = (kotlinx.coroutines.s0) r3
            java.lang.Object r4 = r5.L$0
            kotlin.sequences.l r4 = (kotlin.sequences.l) r4
            kotlin.f.b(r6)
            goto L7f
        L1c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L24:
            kotlin.f.b(r6)
            goto L84
        L28:
            kotlin.f.b(r6)
            java.lang.Object r6 = r5.L$0
            kotlin.sequences.l r6 = (kotlin.sequences.l) r6
            kotlinx.coroutines.p0 r1 = r5.this$0
            java.lang.Object r1 = r1.R()
            boolean r4 = r1 instanceof kotlinx.coroutines.C2126o
            if (r4 == 0) goto L46
            kotlinx.coroutines.o r1 = (kotlinx.coroutines.C2126o) r1
            kotlinx.coroutines.p0 r1 = r1.f35337e
            r5.label = r3
            kotlin.coroutines.intrinsics.CoroutineSingletons r6 = r6.a(r1, r5)
            if (r6 != r0) goto L84
            goto L7e
        L46:
            boolean r3 = r1 instanceof kotlinx.coroutines.InterfaceC2057b0
            if (r3 == 0) goto L84
            kotlinx.coroutines.b0 r1 = (kotlinx.coroutines.InterfaceC2057b0) r1
            kotlinx.coroutines.s0 r1 = r1.c()
            if (r1 == 0) goto L84
            java.lang.Object r3 = r1.f()
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"
            kotlin.jvm.internal.h.e(r3, r4)
            kotlinx.coroutines.internal.i r3 = (kotlinx.coroutines.internal.i) r3
            r4 = r3
            r3 = r1
            r1 = r4
            r4 = r6
        L61:
            boolean r6 = r1.equals(r3)
            if (r6 != 0) goto L84
            boolean r6 = r1 instanceof kotlinx.coroutines.C2126o
            if (r6 == 0) goto L7f
            r6 = r1
            kotlinx.coroutines.o r6 = (kotlinx.coroutines.C2126o) r6
            kotlinx.coroutines.p0 r6 = r6.f35337e
            r5.L$0 = r4
            r5.L$1 = r3
            r5.L$2 = r1
            r5.label = r2
            kotlin.coroutines.intrinsics.CoroutineSingletons r6 = r4.a(r6, r5)
            if (r6 != r0) goto L7f
        L7e:
            return r0
        L7f:
            kotlinx.coroutines.internal.i r1 = r1.g()
            goto L61
        L84:
            kotlin.m r6 = kotlin.m.f33901a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobSupport$children$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlin.sequences.l lVar, Continuation<? super kotlin.m> continuation) {
        return ((JobSupport$children$1) create(lVar, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
