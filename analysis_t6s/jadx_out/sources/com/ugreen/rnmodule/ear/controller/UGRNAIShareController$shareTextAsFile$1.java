package com.ugreen.rnmodule.ear.controller;

import android.app.Activity;
import com.jieli.lib.gif.GifError;
import com.ugreen.rnmodule.ear.model.ShareTextAsFileParams;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.rnmodule.ear.controller.UGRNAIShareController$shareTextAsFile$1", f = "UGRNAIShareController.kt", l = {91, 104, GifError.ERR_D_NOT_ENOUGH_MEM}, m = "invokeSuspend")
final class UGRNAIShareController$shareTextAsFile$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ String $checkoutFileName;
    final /* synthetic */ Function2 $onResult;
    final /* synthetic */ ShareTextAsFileParams $params;
    int label;

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.controller.UGRNAIShareController$shareTextAsFile$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.controller.UGRNAIShareController$shareTextAsFile$1$1", f = "UGRNAIShareController.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ String $checkoutFileName;
        final /* synthetic */ Function2 $onResult;
        final /* synthetic */ String $path;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Activity activity, String str, String str2, Function2 function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$activity = activity;
            this.$checkoutFileName = str;
            this.$path = str2;
            this.$onResult = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$activity, this.$checkoutFileName, this.$path, this.$onResult, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            Activity activity = this.$activity;
            p058e3.a.E(activity, activity, "*/*", null, this.$checkoutFileName, this.$path, 120);
            this.$onResult.invoke(Boolean.TRUE, null);
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.controller.UGRNAIShareController$shareTextAsFile$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.controller.UGRNAIShareController$shareTextAsFile$1$2", f = "UGRNAIShareController.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $onResult;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function2 function2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$onResult = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$onResult, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            this.$onResult.invoke(Boolean.FALSE, "saveTextFile returned null");
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.controller.UGRNAIShareController$shareTextAsFile$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.controller.UGRNAIShareController$shareTextAsFile$1$3", f = "UGRNAIShareController.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ Throwable $e;
        final /* synthetic */ Function2 $onResult;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Function2 function2, Throwable th, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$onResult = function2;
            this.$e = th;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$onResult, this.$e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            this.$onResult.invoke(Boolean.FALSE, this.$e.getMessage());
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass3) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNAIShareController$shareTextAsFile$1(Activity activity, ShareTextAsFileParams shareTextAsFileParams, String str, Function2 function2, Continuation<? super UGRNAIShareController$shareTextAsFile$1> continuation) {
        super(2, continuation);
        this.$activity = activity;
        this.$params = shareTextAsFileParams;
        this.$checkoutFileName = str;
        this.$onResult = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new UGRNAIShareController$shareTextAsFile$1(this.$activity, this.$params, this.$checkoutFileName, this.$onResult, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
    
        if (kotlinx.coroutines.D.N(r15, r0, r14) == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0076, code lost:
    
        if (kotlinx.coroutines.D.N(r0, r4, r14) == r1) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r14.label
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r0 == 0) goto L23
            if (r0 == r5) goto L1c
            if (r0 == r4) goto L1c
            if (r0 != r3) goto L14
            kotlin.f.b(r15)
            goto L79
        L14:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L1c:
            kotlin.f.b(r15)     // Catch: java.lang.Throwable -> L20
            goto L79
        L20:
            r0 = move-exception
            r15 = r0
            goto L65
        L23:
            kotlin.f.b(r15)
            android.app.Activity r15 = r14.$activity     // Catch: java.lang.Throwable -> L20
            com.ugreen.rnmodule.ear.model.ShareTextAsFileParams r0 = r14.$params     // Catch: java.lang.Throwable -> L20
            java.lang.String r0 = r0.getText()     // Catch: java.lang.Throwable -> L20
            java.lang.String r6 = "startburstsdk_XLog"
            java.lang.String r7 = r14.$checkoutFileName     // Catch: java.lang.Throwable -> L20
            java.lang.String r11 = com.ugreen.common.utils.f.f(r15, r0, r6, r7)     // Catch: java.lang.Throwable -> L20
            if (r11 == 0) goto L51
            Zc.e r15 = kotlinx.coroutines.L.f35054a     // Catch: java.lang.Throwable -> L20
            kotlinx.coroutines.android.d r15 = kotlinx.coroutines.internal.m.f35302a     // Catch: java.lang.Throwable -> L20
            com.ugreen.rnmodule.ear.controller.UGRNAIShareController$shareTextAsFile$1$1 r8 = new com.ugreen.rnmodule.ear.controller.UGRNAIShareController$shareTextAsFile$1$1     // Catch: java.lang.Throwable -> L20
            android.app.Activity r9 = r14.$activity     // Catch: java.lang.Throwable -> L20
            java.lang.String r10 = r14.$checkoutFileName     // Catch: java.lang.Throwable -> L20
            kotlin.jvm.functions.Function2 r12 = r14.$onResult     // Catch: java.lang.Throwable -> L20
            r13 = 0
            r8.<init>(r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L20
            r14.label = r5     // Catch: java.lang.Throwable -> L20
            java.lang.Object r15 = kotlinx.coroutines.D.N(r15, r8, r14)     // Catch: java.lang.Throwable -> L20
            if (r15 != r1) goto L79
            goto L78
        L51:
            Zc.e r15 = kotlinx.coroutines.L.f35054a     // Catch: java.lang.Throwable -> L20
            kotlinx.coroutines.android.d r15 = kotlinx.coroutines.internal.m.f35302a     // Catch: java.lang.Throwable -> L20
            com.ugreen.rnmodule.ear.controller.UGRNAIShareController$shareTextAsFile$1$2 r0 = new com.ugreen.rnmodule.ear.controller.UGRNAIShareController$shareTextAsFile$1$2     // Catch: java.lang.Throwable -> L20
            kotlin.jvm.functions.Function2 r5 = r14.$onResult     // Catch: java.lang.Throwable -> L20
            r0.<init>(r5, r2)     // Catch: java.lang.Throwable -> L20
            r14.label = r4     // Catch: java.lang.Throwable -> L20
            java.lang.Object r15 = kotlinx.coroutines.D.N(r15, r0, r14)     // Catch: java.lang.Throwable -> L20
            if (r15 != r1) goto L79
            goto L78
        L65:
            Zc.e r0 = kotlinx.coroutines.L.f35054a
            kotlinx.coroutines.android.d r0 = kotlinx.coroutines.internal.m.f35302a
            com.ugreen.rnmodule.ear.controller.UGRNAIShareController$shareTextAsFile$1$3 r4 = new com.ugreen.rnmodule.ear.controller.UGRNAIShareController$shareTextAsFile$1$3
            kotlin.jvm.functions.Function2 r5 = r14.$onResult
            r4.<init>(r5, r15, r2)
            r14.label = r3
            java.lang.Object r15 = kotlinx.coroutines.D.N(r0, r4, r14)
            if (r15 != r1) goto L79
        L78:
            return r1
        L79:
            kotlin.m r15 = kotlin.m.f33901a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.rnmodule.ear.controller.UGRNAIShareController$shareTextAsFile$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((UGRNAIShareController$shareTextAsFile$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
