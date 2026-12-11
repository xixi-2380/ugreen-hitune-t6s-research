package androidx.compose.ui.platform;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$1", f = "GlobalSnapshotManager.android.kt", l = {67}, m = "invokeSuspend")
final class GlobalSnapshotManager$ensureStarted$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ kotlinx.coroutines.channels.f $channel;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlobalSnapshotManager$ensureStarted$1(kotlinx.coroutines.channels.f fVar, Continuation<? super GlobalSnapshotManager$ensureStarted$1> continuation) {
        super(2, continuation);
        this.$channel = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new GlobalSnapshotManager$ensureStarted$1(this.$channel, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x003e A[Catch: all -> 0x0015, TryCatch #2 {all -> 0x0015, blocks: (B:6:0x0011, B:17:0x0036, B:19:0x003e, B:20:0x004c, B:28:0x0063, B:14:0x0029, B:30:0x0066, B:31:0x006a, B:32:0x006b, B:13:0x0024, B:21:0x004d, B:23:0x0059), top: B:43:0x0005, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {, blocks: (B:21:0x004d, B:23:0x0059), top: B:39:0x004d, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0066 A[Catch: all -> 0x0015, TryCatch #2 {all -> 0x0015, blocks: (B:6:0x0011, B:17:0x0036, B:19:0x003e, B:20:0x004c, B:28:0x0063, B:14:0x0029, B:30:0x0066, B:31:0x006a, B:32:0x006b, B:13:0x0024, B:21:0x004d, B:23:0x0059), top: B:43:0x0005, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x004d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0033 -> B:17:0x0036). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L1f
            if (r1 != r2) goto L17
            java.lang.Object r1 = r6.L$1
            kotlinx.coroutines.channels.b r1 = (kotlinx.coroutines.channels.b) r1
            java.lang.Object r3 = r6.L$0
            kotlinx.coroutines.channels.r r3 = (kotlinx.coroutines.channels.r) r3
            kotlin.f.b(r7)     // Catch: java.lang.Throwable -> L15
            goto L36
        L15:
            r7 = move-exception
            goto L73
        L17:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1f:
            kotlin.f.b(r7)
            kotlinx.coroutines.channels.f r3 = r6.$channel
            kotlinx.coroutines.channels.b r7 = r3.iterator()     // Catch: java.lang.Throwable -> L15
            r1 = r7
        L29:
            r6.L$0 = r3     // Catch: java.lang.Throwable -> L15
            r6.L$1 = r1     // Catch: java.lang.Throwable -> L15
            r6.label = r2     // Catch: java.lang.Throwable -> L15
            java.lang.Object r7 = r1.a(r6)     // Catch: java.lang.Throwable -> L15
            if (r7 != r0) goto L36
            return r0
        L36:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L15
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L15
            if (r7 == 0) goto L6c
            java.lang.Object r7 = r1.c()     // Catch: java.lang.Throwable -> L15
            kotlin.m r7 = (kotlin.m) r7     // Catch: java.lang.Throwable -> L15
            java.util.concurrent.atomic.AtomicBoolean r7 = androidx.compose.ui.platform.AbstractC0815k0.f11969b     // Catch: java.lang.Throwable -> L15
            r4 = 0
            r7.set(r4)     // Catch: java.lang.Throwable -> L15
            java.lang.Object r7 = androidx.compose.runtime.snapshots.l.c     // Catch: java.lang.Throwable -> L15
            monitor-enter(r7)     // Catch: java.lang.Throwable -> L15
            java.util.concurrent.atomic.AtomicReference r5 = androidx.compose.runtime.snapshots.l.j     // Catch: java.lang.Throwable -> L61
            java.lang.Object r5 = r5.get()     // Catch: java.lang.Throwable -> L61
            androidx.compose.runtime.snapshots.a r5 = (androidx.compose.runtime.snapshots.C0702a) r5     // Catch: java.lang.Throwable -> L61
            androidx.collection.w r5 = r5.f10914h     // Catch: java.lang.Throwable -> L61
            if (r5 == 0) goto L63
            boolean r5 = r5.c()     // Catch: java.lang.Throwable -> L61
            if (r5 != r2) goto L63
            r4 = r2
            goto L63
        L61:
            r0 = move-exception
            goto L6a
        L63:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L15
            if (r4 == 0) goto L29
            androidx.compose.runtime.snapshots.l.a()     // Catch: java.lang.Throwable -> L15
            goto L29
        L6a:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L15
            throw r0     // Catch: java.lang.Throwable -> L15
        L6c:
            r7 = 0
            r3.a(r7)
            kotlin.m r7 = kotlin.m.f33901a
            return r7
        L73:
            throw r7     // Catch: java.lang.Throwable -> L74
        L74:
            r0 = move-exception
            kotlinx.coroutines.channels.l.e(r3, r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((GlobalSnapshotManager$ensureStarted$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
