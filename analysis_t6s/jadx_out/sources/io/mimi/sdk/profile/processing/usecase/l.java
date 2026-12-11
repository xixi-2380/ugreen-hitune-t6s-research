package io.mimi.sdk.profile.processing.usecase;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p051dc.a f31923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Na.c f31924b;

    public l(p051dc.a aVar, Na.c cVar) {
        this.f31923a = aVar;
        this.f31924b = cVar;
    }

    public static Object b(p118ib.a aVar, boolean z10, Continuation continuation) {
        io.mimi.sdk.processing.internal.suspension.c cVar;
        if (aVar == null || (cVar = aVar.f31140b) == null) {
            return null;
        }
        Object objE = cVar.e(Boolean.valueOf(z10), (ContinuationImpl) continuation);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : (io.mimi.sdk.processing.i) objE;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0095  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b3, code lost:
    
        if (r10 == r1) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(final boolean r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof io.mimi.sdk.profile.processing.usecase.SetProcessingEnabledUseCaseImpl$invoke$1
            if (r0 == 0) goto L13
            r0 = r10
            io.mimi.sdk.profile.processing.usecase.SetProcessingEnabledUseCaseImpl$invoke$1 r0 = (io.mimi.sdk.profile.processing.usecase.SetProcessingEnabledUseCaseImpl$invoke$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.mimi.sdk.profile.processing.usecase.SetProcessingEnabledUseCaseImpl$invoke$1 r0 = new io.mimi.sdk.profile.processing.usecase.SetProcessingEnabledUseCaseImpl$invoke$1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L58
            if (r2 == r4) goto L46
            if (r2 == r3) goto L39
            r9 = 3
            if (r2 != r9) goto L31
            kotlin.f.b(r10)
            io.mimi.sdk.processing.i r10 = (io.mimi.sdk.processing.i) r10
            goto Lb8
        L31:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L39:
            java.lang.Object r9 = r0.L$1
            io.mimi.sdk.processing.o r9 = (io.mimi.sdk.processing.o) r9
            java.lang.Object r9 = r0.L$0
            io.mimi.sdk.profile.processing.usecase.l r9 = (io.mimi.sdk.profile.processing.usecase.l) r9
            kotlin.f.b(r10)
            goto Lb6
        L46:
            boolean r9 = r0.Z$0
            java.lang.Object r2 = r0.L$2
            io.mimi.sdk.profile.processing.usecase.l r2 = (io.mimi.sdk.profile.processing.usecase.l) r2
            java.lang.Object r4 = r0.L$1
            io.mimi.sdk.processing.o r4 = (io.mimi.sdk.processing.o) r4
            java.lang.Object r6 = r0.L$0
            io.mimi.sdk.profile.processing.usecase.l r6 = (io.mimi.sdk.profile.processing.usecase.l) r6
            kotlin.f.b(r10)
            goto L82
        L58:
            kotlin.f.b(r10)
            dc.a r10 = r8.f31923a
            java.lang.Object r10 = r10.invoke()
            io.mimi.sdk.processing.o r10 = (io.mimi.sdk.processing.o) r10
            if (r10 == 0) goto L85
            h3.c r2 = r10.f31688a
            java.lang.Object r2 = r2.f30783b
            ib.a r2 = (p118ib.a) r2
            if (r2 == 0) goto L85
            r0.L$0 = r8
            r0.L$1 = r10
            r0.L$2 = r8
            r0.Z$0 = r9
            r0.label = r4
            java.lang.Object r2 = b(r2, r9, r0)
            if (r2 != r1) goto L7e
            goto Lb5
        L7e:
            r6 = r8
            r4 = r10
            r10 = r2
            r2 = r6
        L82:
            io.mimi.sdk.processing.i r10 = (io.mimi.sdk.processing.i) r10
            goto L89
        L85:
            r2 = r8
            r6 = r2
            r4 = r10
            r10 = r5
        L89:
            io.mimi.sdk.profile.processing.usecase.SetProcessingEnabledUseCaseImpl$invoke$2$1 r7 = new io.mimi.sdk.profile.processing.usecase.SetProcessingEnabledUseCaseImpl$invoke$2$1
            r7.<init>()
            r2.getClass()
            boolean r10 = r10 instanceof io.mimi.sdk.processing.h
            if (r10 == 0) goto L98
            r7.invoke()
        L98:
            if (r4 == 0) goto Lb8
            h3.c r10 = r4.f31688a
            java.lang.Object r10 = r10.c
            ib.a r10 = (p118ib.a) r10
            if (r10 == 0) goto Lb8
            r0.L$0 = r6
            r0.L$1 = r4
            r0.L$2 = r5
            r0.Z$0 = r9
            r0.label = r3
            r6.getClass()
            java.lang.Object r10 = b(r10, r9, r0)
            if (r10 != r1) goto Lb6
        Lb5:
            return r1
        Lb6:
            io.mimi.sdk.processing.i r10 = (io.mimi.sdk.processing.i) r10
        Lb8:
            kotlin.m r9 = kotlin.m.f33901a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.profile.processing.usecase.l.a(boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
