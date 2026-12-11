package kotlinx.coroutines.rx3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 9, 0})
@Wb.c(c = "kotlinx.coroutines.rx3.DispatcherScheduler$DispatcherWorker$1", f = "RxScheduler.kt", l = {186, 78}, m = "invokeSuspend")
final class DispatcherScheduler$DispatcherWorker$1 extends SuspendLambda implements Function2 {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DispatcherScheduler$DispatcherWorker$1(b bVar, Continuation<? super DispatcherScheduler$DispatcherWorker$1> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new DispatcherScheduler$DispatcherWorker$1(this.this$0, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d A[Catch: all -> 0x0018, PHI: r1 r4 r6
  0x002d: PHI (r1v3 kotlinx.coroutines.channels.b) = (r1v2 kotlinx.coroutines.channels.b), (r1v4 kotlinx.coroutines.channels.b) binds: [B:15:0x002a, B:22:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x002d: PHI (r4v5 kotlinx.coroutines.channels.r) = (r4v4 kotlinx.coroutines.channels.r), (r4v6 kotlinx.coroutines.channels.r) binds: [B:15:0x002a, B:22:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x002d: PHI (r6v6 java.lang.Object) = (r6v0 java.lang.Object), (r6v14 java.lang.Object) binds: [B:15:0x002a, B:22:0x0052] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0018, blocks: (B:8:0x0014, B:21:0x0048, B:16:0x002d, B:18:0x0035, B:15:0x002a), top: B:36:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0035 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:8:0x0014, B:21:0x0048, B:16:0x002d, B:18:0x0035, B:15:0x002a), top: B:36:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0047  */
    /* JADX WARN: Code duplicated, block: B:21:0x0048 A[Catch: all -> 0x0018, PHI: r1 r4
  0x0048: PHI (r1v4 kotlinx.coroutines.channels.b) = (r1v3 kotlinx.coroutines.channels.b), (r1v6 kotlinx.coroutines.channels.b) binds: [B:19:0x0045, B:8:0x0014] A[DONT_GENERATE, DONT_INLINE]
  0x0048: PHI (r4v6 kotlinx.coroutines.channels.r) = (r4v5 kotlinx.coroutines.channels.r), (r4v8 kotlinx.coroutines.channels.r) binds: [B:19:0x0045, B:8:0x0014] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {all -> 0x0018, blocks: (B:8:0x0014, B:21:0x0048, B:16:0x002d, B:18:0x0035, B:15:0x002a), top: B:36:0x0008 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0045 -> B:21:0x0048). Please report as a decompilation issue!!! */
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
            if (r1 == 0) goto L5c
            r2 = 2
            r3 = 1
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1a
            java.lang.Object r1 = r5.L$1
            kotlinx.coroutines.channels.b r1 = (kotlinx.coroutines.channels.b) r1
            java.lang.Object r4 = r5.L$0
            kotlinx.coroutines.channels.r r4 = (kotlinx.coroutines.channels.r) r4
            kotlin.f.b(r6)     // Catch: java.lang.Throwable -> L18
            goto L48
        L18:
            r6 = move-exception
            goto L68
        L1a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L22:
            java.lang.Object r1 = r5.L$1
            kotlinx.coroutines.channels.b r1 = (kotlinx.coroutines.channels.b) r1
            java.lang.Object r4 = r5.L$0
            kotlinx.coroutines.channels.r r4 = (kotlinx.coroutines.channels.r) r4
            kotlin.f.b(r6)     // Catch: java.lang.Throwable -> L18
        L2d:
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: java.lang.Throwable -> L18
            boolean r6 = r6.booleanValue()     // Catch: java.lang.Throwable -> L18
            if (r6 == 0) goto L55
            java.lang.Object r6 = r1.c()     // Catch: java.lang.Throwable -> L18
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6     // Catch: java.lang.Throwable -> L18
            r5.L$0 = r4     // Catch: java.lang.Throwable -> L18
            r5.L$1 = r1     // Catch: java.lang.Throwable -> L18
            r5.label = r2     // Catch: java.lang.Throwable -> L18
            java.lang.Object r6 = r6.invoke(r5)     // Catch: java.lang.Throwable -> L18
            if (r6 != r0) goto L48
            goto L54
        L48:
            r5.L$0 = r4     // Catch: java.lang.Throwable -> L18
            r5.L$1 = r1     // Catch: java.lang.Throwable -> L18
            r5.label = r3     // Catch: java.lang.Throwable -> L18
            java.lang.Object r6 = r1.a(r5)     // Catch: java.lang.Throwable -> L18
            if (r6 != r0) goto L2d
        L54:
            return r0
        L55:
            r6 = 0
            r4.a(r6)
            kotlin.m r6 = kotlin.m.f33901a
            return r6
        L5c:
            kotlin.f.b(r6)
            kotlinx.coroutines.rx3.b r6 = r5.this$0
            r6.getClass()
            r6 = 0
            throw r6     // Catch: java.lang.Throwable -> L66
        L66:
            r6 = move-exception
            r4 = 0
        L68:
            throw r6     // Catch: java.lang.Throwable -> L69
        L69:
            r0 = move-exception
            kotlinx.coroutines.channels.l.e(r4, r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.rx3.DispatcherScheduler$DispatcherWorker$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((DispatcherScheduler$DispatcherWorker$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
