package com.ugreen.iot.ui.user;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.io.File;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.ui.user.UserWebViewActivity$processFeedbackCameraFile$1", f = "UserWebViewActivity.kt", l = {807, 810}, m = "invokeSuspend")
final class UserWebViewActivity$processFeedbackCameraFile$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ File $file;
    int label;
    final /* synthetic */ UserWebViewActivity this$0;

    /* JADX INFO: renamed from: com.ugreen.iot.ui.user.UserWebViewActivity$processFeedbackCameraFile$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.iot.ui.user.UserWebViewActivity$processFeedbackCameraFile$1$1", f = "UserWebViewActivity.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Exception $e;
        int label;
        final /* synthetic */ UserWebViewActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UserWebViewActivity userWebViewActivity, Exception exc, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = userWebViewActivity;
            this.$e = exc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            UserWebViewActivity userWebViewActivity = this.this$0;
            Map mapO = kotlin.collections.E.O(new Pair("action", "selectFeedbackImages"), new Pair(TmpConstant.PAYLOAD_CODE, new Integer(41002)), new Pair("message", D0.c.k("camera image processing failed: ", this.$e.getMessage())));
            int i3 = UserWebViewActivity.w;
            userWebViewActivity.C(mapO);
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserWebViewActivity$processFeedbackCameraFile$1(UserWebViewActivity userWebViewActivity, File file, Continuation<? super UserWebViewActivity$processFeedbackCameraFile$1> continuation) {
        super(2, continuation);
        this.this$0 = userWebViewActivity;
        this.$file = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new UserWebViewActivity$processFeedbackCameraFile$1(this.this$0, this.$file, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
    
        if (com.ugreen.iot.ui.user.UserWebViewActivity.x(r0, r8, r2, "image/jpeg", r7) == r1) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0061, code lost:
    
        if (kotlinx.coroutines.D.N(r0, r2, r7) == r1) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
    
        return r1;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.String r0 = "feedback-img-"
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r7.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L20
            if (r2 == r4) goto L1a
            if (r2 != r3) goto L12
            kotlin.f.b(r8)
            goto L64
        L12:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1a:
            kotlin.f.b(r8)     // Catch: java.lang.Exception -> L1e
            goto L64
        L1e:
            r8 = move-exception
            goto L42
        L20:
            kotlin.f.b(r8)
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L1e
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L1e
            r8.<init>(r0)     // Catch: java.lang.Exception -> L1e
            r8.append(r5)     // Catch: java.lang.Exception -> L1e
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Exception -> L1e
            com.ugreen.iot.ui.user.UserWebViewActivity r0 = r7.this$0     // Catch: java.lang.Exception -> L1e
            java.io.File r2 = r7.$file     // Catch: java.lang.Exception -> L1e
            java.lang.String r5 = "image/jpeg"
            r7.label = r4     // Catch: java.lang.Exception -> L1e
            java.lang.Object r8 = com.ugreen.iot.ui.user.UserWebViewActivity.x(r0, r8, r2, r5, r7)     // Catch: java.lang.Exception -> L1e
            if (r8 != r1) goto L64
            goto L63
        L42:
            boolean r0 = com.ugreen.common.l.f27667a
            java.lang.String r0 = r8.getMessage()
            java.lang.String r2 = "processFeedbackCamera error: "
            java.lang.String r4 = "UserWebViewActivity"
            com.google.android.exoplayer2.AbstractC1141j.z(r2, r0, r4)
            Zc.e r0 = kotlinx.coroutines.L.f35054a
            kotlinx.coroutines.android.d r0 = kotlinx.coroutines.internal.m.f35302a
            com.ugreen.iot.ui.user.UserWebViewActivity$processFeedbackCameraFile$1$1 r2 = new com.ugreen.iot.ui.user.UserWebViewActivity$processFeedbackCameraFile$1$1
            com.ugreen.iot.ui.user.UserWebViewActivity r4 = r7.this$0
            r5 = 0
            r2.<init>(r4, r8, r5)
            r7.label = r3
            java.lang.Object r8 = kotlinx.coroutines.D.N(r0, r2, r7)
            if (r8 != r1) goto L64
        L63:
            return r1
        L64:
            kotlin.m r8 = kotlin.m.f33901a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.ui.user.UserWebViewActivity$processFeedbackCameraFile$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((UserWebViewActivity$processFeedbackCameraFile$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
