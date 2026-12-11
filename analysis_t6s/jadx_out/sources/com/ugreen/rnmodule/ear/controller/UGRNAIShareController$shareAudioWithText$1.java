package com.ugreen.rnmodule.ear.controller;

import android.app.Activity;
import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import com.ugreen.rnmodule.ear.model.ShareAudioWithTextParams;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.rnmodule.ear.controller.UGRNAIShareController$shareAudioWithText$1", f = "UGRNAIShareController.kt", l = {OptionNumberRegistry.RESERVED_3, 161}, m = "invokeSuspend")
final class UGRNAIShareController$shareAudioWithText$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ String $checkoutFileName;
    final /* synthetic */ Function2 $onResult;
    final /* synthetic */ ShareAudioWithTextParams $params;
    int label;

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.controller.UGRNAIShareController$shareAudioWithText$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.controller.UGRNAIShareController$shareAudioWithText$1$1", f = "UGRNAIShareController.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ String $audioFilePath;
        final /* synthetic */ String $checkoutFileName;
        final /* synthetic */ Function2 $onResult;
        final /* synthetic */ String $outFilePath;
        final /* synthetic */ ShareAudioWithTextParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Activity activity, ShareAudioWithTextParams shareAudioWithTextParams, String str, String str2, String str3, Function2 function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$activity = activity;
            this.$params = shareAudioWithTextParams;
            this.$checkoutFileName = str;
            this.$audioFilePath = str2;
            this.$outFilePath = str3;
            this.$onResult = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.m invokeSuspend$lambda$1(final Activity activity, final String str, final Function2 function2, final String str2) {
            activity.runOnUiThread(new Runnable() { // from class: com.ugreen.rnmodule.ear.controller.u
                @Override // java.lang.Runnable
                public final void run() {
                    UGRNAIShareController$shareAudioWithText$1.AnonymousClass1.invokeSuspend$lambda$1$lambda$0(activity, str, str2, function2);
                }
            });
            return kotlin.m.f33901a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1$lambda$0(Activity activity, String str, String str2, Function2 function2) {
            p058e3.a.E(activity, activity, "*/*", null, str, String.valueOf(str2), 120);
            function2.invoke(Boolean.TRUE, null);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$activity, this.$params, this.$checkoutFileName, this.$audioFilePath, this.$outFilePath, this.$onResult, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            Activity activity = this.$activity;
            String text = this.$params.getText();
            String str = this.$checkoutFileName;
            com.ugreen.common.utils.g.c(activity, text, str, this.$audioFilePath, this.$outFilePath, str, new t(this.$activity, str, this.$onResult));
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.controller.UGRNAIShareController$shareAudioWithText$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.controller.UGRNAIShareController$shareAudioWithText$1$2", f = "UGRNAIShareController.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Throwable $e;
        final /* synthetic */ Function2 $onResult;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function2 function2, Throwable th, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$onResult = function2;
            this.$e = th;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$onResult, this.$e, continuation);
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
            return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNAIShareController$shareAudioWithText$1(Activity activity, ShareAudioWithTextParams shareAudioWithTextParams, String str, Function2 function2, Continuation<? super UGRNAIShareController$shareAudioWithText$1> continuation) {
        super(2, continuation);
        this.$activity = activity;
        this.$params = shareAudioWithTextParams;
        this.$checkoutFileName = str;
        this.$onResult = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new UGRNAIShareController$shareAudioWithText$1(this.$activity, this.$params, this.$checkoutFileName, this.$onResult, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004a, code lost:
    
        if (kotlinx.coroutines.D.N(r13, r4, r12) == r1) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005f, code lost:
    
        if (kotlinx.coroutines.D.N(r0, r3, r12) == r1) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
    
        return r1;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r12.label
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L1f
            if (r0 == r3) goto L18
            if (r0 != r2) goto L10
            kotlin.f.b(r13)
            goto L62
        L10:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L18:
            kotlin.f.b(r13)     // Catch: java.lang.Throwable -> L1c
            goto L62
        L1c:
            r0 = move-exception
            r13 = r0
            goto L4d
        L1f:
            kotlin.f.b(r13)
            android.app.Activity r13 = r12.$activity     // Catch: java.lang.Throwable -> L1c
            com.ugreen.rnmodule.ear.model.ShareAudioWithTextParams r0 = r12.$params     // Catch: java.lang.Throwable -> L1c
            java.lang.String r0 = r0.getSourceFilePath()     // Catch: java.lang.Throwable -> L1c
            java.lang.String r8 = com.ugreen.common.utils.f.d(r13, r0)     // Catch: java.lang.Throwable -> L1c
            android.app.Activity r13 = r12.$activity     // Catch: java.lang.Throwable -> L1c
            java.lang.String r9 = com.ugreen.common.utils.f.e(r13)     // Catch: java.lang.Throwable -> L1c
            Zc.d r13 = kotlinx.coroutines.L.f35055b     // Catch: java.lang.Throwable -> L1c
            com.ugreen.rnmodule.ear.controller.UGRNAIShareController$shareAudioWithText$1$1 r4 = new com.ugreen.rnmodule.ear.controller.UGRNAIShareController$shareAudioWithText$1$1     // Catch: java.lang.Throwable -> L1c
            android.app.Activity r5 = r12.$activity     // Catch: java.lang.Throwable -> L1c
            com.ugreen.rnmodule.ear.model.ShareAudioWithTextParams r6 = r12.$params     // Catch: java.lang.Throwable -> L1c
            java.lang.String r7 = r12.$checkoutFileName     // Catch: java.lang.Throwable -> L1c
            kotlin.jvm.functions.Function2 r10 = r12.$onResult     // Catch: java.lang.Throwable -> L1c
            r11 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L1c
            r12.label = r3     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r13 = kotlinx.coroutines.D.N(r13, r4, r12)     // Catch: java.lang.Throwable -> L1c
            if (r13 != r1) goto L62
            goto L61
        L4d:
            Zc.e r0 = kotlinx.coroutines.L.f35054a
            kotlinx.coroutines.android.d r0 = kotlinx.coroutines.internal.m.f35302a
            com.ugreen.rnmodule.ear.controller.UGRNAIShareController$shareAudioWithText$1$2 r3 = new com.ugreen.rnmodule.ear.controller.UGRNAIShareController$shareAudioWithText$1$2
            kotlin.jvm.functions.Function2 r4 = r12.$onResult
            r5 = 0
            r3.<init>(r4, r13, r5)
            r12.label = r2
            java.lang.Object r13 = kotlinx.coroutines.D.N(r0, r3, r12)
            if (r13 != r1) goto L62
        L61:
            return r1
        L62:
            kotlin.m r13 = kotlin.m.f33901a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.rnmodule.ear.controller.UGRNAIShareController$shareAudioWithText$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((UGRNAIShareController$shareAudioWithText$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
