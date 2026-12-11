package com.ugreen.care.domain.repo;

import com.jieli.lib.gif.GifError;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.care.domain.repo.BasePagingRepository", f = "BasePagingRepository.kt", l = {GifError.ERR_NO_IMAG_DSCR}, m = "refresh-IoAF18A$suspendImpl")
final class BasePagingRepository$refresh$1<T> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ a this$0;

    public BasePagingRepository$refresh$1(a aVar, Continuation<? super BasePagingRepository$refresh$1> continuation) {
        super(continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        throw null;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
        /*
            r3 = this;
            r3.result = r4
            int r0 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 | r1
            int r0 = r0 - r1
            r3.label = r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            r1 = 0
            if (r0 == 0) goto L5f
            r2 = 1
            if (r0 != r2) goto L57
            java.lang.Object r0 = r3.L$0
            if (r0 != 0) goto L51
            kotlin.f.b(r4)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L50
            kotlin.Result r4 = (kotlin.Result) r4     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L50
            java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L50
            boolean r0 = kotlin.Result.m715isSuccessimpl(r4)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L50
            if (r0 != 0) goto L36
            boolean r0 = kotlin.Result.m715isSuccessimpl(r4)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L50
            if (r0 == 0) goto L2f
            kotlin.Pair r4 = (kotlin.Pair) r4     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L50
            kotlin.m r4 = kotlin.m.f33901a     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L50
        L2f:
            kotlin.Result.m708constructorimpl(r4)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L50
            goto L35
        L33:
            r4 = move-exception
            goto L48
        L35:
            throw r1
        L36:
            kotlin.Pair r4 = (kotlin.Pair) r4     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L50
            java.lang.Object r0 = r4.component1()     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L50
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L50
            java.lang.Object r4 = r4.component2()     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L50
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L50
            r4.getClass()     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L50
            throw r1     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L50
        L48:
            kotlin.Result$Failure r4 = kotlin.f.a(r4)     // Catch: java.lang.Throwable -> L50
            kotlin.Result.m708constructorimpl(r4)     // Catch: java.lang.Throwable -> L50
            throw r1
        L50:
            throw r1
        L51:
            java.lang.ClassCastException r4 = new java.lang.ClassCastException
            r4.<init>()
            throw r4
        L57:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L5f:
            kotlin.f.b(r4)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.care.domain.repo.BasePagingRepository$refresh$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
