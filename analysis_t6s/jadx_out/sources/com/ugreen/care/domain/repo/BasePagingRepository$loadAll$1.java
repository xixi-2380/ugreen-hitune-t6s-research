package com.ugreen.care.domain.repo;

import com.alibaba.fastjson.asm.Opcodes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.care.domain.repo.BasePagingRepository", f = "BasePagingRepository.kt", l = {Opcodes.RETURN}, m = "loadAll-gIAlu-s$suspendImpl")
final class BasePagingRepository$loadAll$1<T> extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ a this$0;

    public BasePagingRepository$loadAll$1(a aVar, Continuation<? super BasePagingRepository$loadAll$1> continuation) {
        super(continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:?, code lost:
    
        throw null;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            r7.result = r8
            int r0 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 | r1
            int r0 = r0 - r1
            r7.label = r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            r1 = 0
            if (r0 == 0) goto L7e
            r2 = 1
            if (r0 != r2) goto L76
            int r0 = r7.I$1
            int r3 = r7.I$0
            java.lang.Object r4 = r7.L$1
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r5 = r7.L$0
            if (r5 != 0) goto L70
            kotlin.f.b(r8)     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L6f
            kotlin.Result r8 = (kotlin.Result) r8     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L6f
            java.lang.Object r8 = r8.getValue()     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L6f
            java.lang.Throwable r5 = kotlin.Result.m711exceptionOrNullimpl(r8)     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L6f
            if (r5 != 0) goto L5f
            boolean r5 = kotlin.Result.m714isFailureimpl(r8)     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L6f
            if (r5 == 0) goto L34
            r8 = r1
        L34:
            kotlin.Pair r8 = (kotlin.Pair) r8     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L6f
            if (r8 != 0) goto L45
            kotlin.collections.EmptyList r8 = kotlin.collections.EmptyList.INSTANCE     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L6f
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L6f
            kotlin.Pair r6 = new kotlin.Pair     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L6f
            r6.<init>(r8, r5)     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L6f
            r8 = r6
            goto L45
        L43:
            r8 = move-exception
            goto L67
        L45:
            java.lang.Object r5 = r8.component1()     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L6f
            java.util.List r5 = (java.util.List) r5     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L6f
            java.lang.Object r8 = r8.component2()     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L6f
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L6f
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L6f
            r4.addAll(r5)     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L6f
            int r0 = r0 + r2
            if (r8 == 0) goto L5e
            if (r0 >= r3) goto L5e
            throw r1     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L6f
        L5e:
            throw r1     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L6f
        L5f:
            kotlin.Result$Failure r8 = kotlin.f.a(r5)     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L6f
            kotlin.Result.m708constructorimpl(r8)     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L6f
            throw r1
        L67:
            kotlin.Result$Failure r8 = kotlin.f.a(r8)     // Catch: java.lang.Throwable -> L6f
            kotlin.Result.m708constructorimpl(r8)     // Catch: java.lang.Throwable -> L6f
            throw r1
        L6f:
            throw r1
        L70:
            java.lang.ClassCastException r8 = new java.lang.ClassCastException
            r8.<init>()
            throw r8
        L76:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L7e:
            kotlin.f.b(r8)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.care.domain.repo.BasePagingRepository$loadAll$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
