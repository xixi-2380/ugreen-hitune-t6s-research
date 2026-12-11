package com.ugreen.fitcloudsdk;

import android.net.Uri;
import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuType;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 7, 1})
@Wb.c(c = "com.ugreen.fitcloudsdk.FcOTAManager$startDfu$1", f = "FcOTAManager.kt", l = {45, 46, 50}, m = "invokeSuspend")
final class FcOTAManager$startDfu$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ byte $binFlag;
    final /* synthetic */ p210q8.i $dfuManager;
    final /* synthetic */ FcDfuManager$DfuType $dfuType;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FcOTAManager$startDfu$1(p210q8.i iVar, FcDfuManager$DfuType fcDfuManager$DfuType, Uri uri, byte b10, Continuation<? super FcOTAManager$startDfu$1> continuation) {
        super(2, continuation);
        this.$dfuManager = iVar;
        this.$dfuType = fcDfuManager$DfuType;
        this.$uri = uri;
        this.$binFlag = b10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new FcOTAManager$startDfu$1(this.$dfuManager, this.$dfuType, this.$uri, this.$binFlag, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        if (r8.s(r1, r7) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        if (r8.s(r1, r7) == r0) goto L28;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L25
            if (r1 == r4) goto L21
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            kotlin.f.b(r8)
            goto L63
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1b:
            kotlin.f.b(r8)     // Catch: java.lang.Exception -> L1f
            goto L63
        L1f:
            r8 = move-exception
            goto L4c
        L21:
            kotlin.f.b(r8)     // Catch: java.lang.Exception -> L1f
            goto L3f
        L25:
            kotlin.f.b(r8)
            q8.i r8 = r7.$dfuManager     // Catch: java.lang.Exception -> L1f
            if (r8 == 0) goto L3f
            com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuType r1 = r7.$dfuType     // Catch: java.lang.Exception -> L1f
            android.net.Uri r5 = r7.$uri     // Catch: java.lang.Exception -> L1f
            byte r6 = r7.$binFlag     // Catch: java.lang.Exception -> L1f
            Nb.a r8 = p210q8.i.b(r8, r1, r5, r6)     // Catch: java.lang.Exception -> L1f
            r7.label = r4     // Catch: java.lang.Exception -> L1f
            java.lang.Object r8 = kotlinx.coroutines.rx3.f.c(r8, r7)     // Catch: java.lang.Exception -> L1f
            if (r8 != r0) goto L3f
            goto L62
        L3f:
            kotlinx.coroutines.channels.c r8 = com.ugreen.fitcloudsdk.b.f28205b     // Catch: java.lang.Exception -> L1f
            com.ugreen.fitcloudsdk.a r1 = com.ugreen.fitcloudsdk.a.f28203d     // Catch: java.lang.Exception -> L1f
            r7.label = r3     // Catch: java.lang.Exception -> L1f
            java.lang.Object r8 = r8.s(r1, r7)     // Catch: java.lang.Exception -> L1f
            if (r8 != r0) goto L63
            goto L62
        L4c:
            r8.printStackTrace()
            boolean r8 = r8 instanceof java.util.concurrent.CancellationException
            if (r8 != 0) goto L63
            kotlinx.coroutines.channels.c r8 = com.ugreen.fitcloudsdk.b.f28205b
            com.ugreen.fitcloudsdk.a r1 = new com.ugreen.fitcloudsdk.a
            r1.<init>()
            r7.label = r2
            java.lang.Object r8 = r8.s(r1, r7)
            if (r8 != r0) goto L63
        L62:
            return r0
        L63:
            kotlin.m r8 = kotlin.m.f33901a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.fitcloudsdk.FcOTAManager$startDfu$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((FcOTAManager$startDfu$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
