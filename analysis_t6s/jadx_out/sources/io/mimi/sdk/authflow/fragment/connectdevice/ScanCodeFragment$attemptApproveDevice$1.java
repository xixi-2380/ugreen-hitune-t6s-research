package io.mimi.sdk.authflow.fragment.connectdevice;

import Db.h0;
import androidx.p011lifecycle.A;
import com.jieli.jl_rcsp.constant.Command;
import com.ugreen.iot.R;
import io.mimi.sdk.core.MimiCoreException;
import io.mimi.sdk.ux.util.ActivityIndicator$State;
import kotlin.Metadata;
import kotlin.collections.E;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.authflow.fragment.connectdevice.ScanCodeFragment$attemptApproveDevice$1", f = "ScanCodeFragment.kt", l = {204, HttpStatusCodesKt.HTTP_RESET_CONTENT, Command.CMD_RECEIVE_SPEECH_CANCEL, 215}, m = "invokeSuspend")
final class ScanCodeFragment$attemptApproveDevice$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $userCode;
    int label;
    final /* synthetic */ ScanCodeFragment this$0;

    /* JADX INFO: renamed from: io.mimi.sdk.authflow.fragment.connectdevice.ScanCodeFragment$attemptApproveDevice$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.authflow.fragment.connectdevice.ScanCodeFragment$attemptApproveDevice$1$1", f = "ScanCodeFragment.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ ScanCodeFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ScanCodeFragment scanCodeFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = scanCodeFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            ScanCodeFragment scanCodeFragment = this.this$0;
            p183o6.a aVar = ScanCodeFragment.f31187e;
            Ka.d dVarK = scanCodeFragment.k();
            dVarK.j.setVisibility(0);
            dVarK.k.setVisibility(8);
            dVarK.f3122l.setVisibility(8);
            dVarK.f3123m.setText(R.string.mimi_device_auth_tv_scan_message_success);
            new io.mimi.sdk.ux.util.d(dVarK.j, 14).b(ActivityIndicator$State.SUCCESS, true);
            D.A(A.h(scanCodeFragment), null, null, new ScanCodeFragment$handleApprovalSuccess$2(scanCodeFragment, null), 3);
            h0 h0Var = this.this$0.l().f31221m;
            h0Var.getClass();
            ((io.mimi.sdk.core.internal.analytics.d) h0Var.f1012a).a(new i(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.J())), null);
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.authflow.fragment.connectdevice.ScanCodeFragment$attemptApproveDevice$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.authflow.fragment.connectdevice.ScanCodeFragment$attemptApproveDevice$1$2", f = "ScanCodeFragment.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ MimiCoreException.OAuth2Response $error;
        int label;
        final /* synthetic */ ScanCodeFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ScanCodeFragment scanCodeFragment, MimiCoreException.OAuth2Response oAuth2Response, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = scanCodeFragment;
            this.$error = oAuth2Response;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$error, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            ScanCodeFragment scanCodeFragment = this.this$0;
            MimiCoreException.OAuth2Response oAuth2Response = this.$error;
            p183o6.a aVar = ScanCodeFragment.f31187e;
            scanCodeFragment.getClass();
            p031c5.e eVar = Qa.b.f4319b;
            p031c5.e.t(p031c5.e.y(scanCodeFragment, ScanCodeFragment.f31188f[0]).f4320a, 4, "Could not approve device grant", oAuth2Response);
            scanCodeFragment.m(j.class);
            this.this$0.l().i(this.$error);
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.authflow.fragment.connectdevice.ScanCodeFragment$attemptApproveDevice$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {1, 8, 0})
    @Wb.c(c = "io.mimi.sdk.authflow.fragment.connectdevice.ScanCodeFragment$attemptApproveDevice$1$3", f = "ScanCodeFragment.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ MimiCoreException.Generic $error;
        int label;
        final /* synthetic */ ScanCodeFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(ScanCodeFragment scanCodeFragment, MimiCoreException.Generic generic, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = scanCodeFragment;
            this.$error = generic;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, this.$error, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            ScanCodeFragment scanCodeFragment = this.this$0;
            MimiCoreException.Generic generic = this.$error;
            p183o6.a aVar = ScanCodeFragment.f31187e;
            scanCodeFragment.getClass();
            p031c5.e eVar = Qa.b.f4319b;
            p031c5.e.t(p031c5.e.y(scanCodeFragment, ScanCodeFragment.f31188f[0]).f4320a, 5, "Error during device approval. Device is probably offline", generic);
            scanCodeFragment.m(j.class);
            this.this$0.l().i(this.$error);
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass3) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanCodeFragment$attemptApproveDevice$1(String str, ScanCodeFragment scanCodeFragment, Continuation<? super ScanCodeFragment$attemptApproveDevice$1> continuation) {
        super(2, continuation);
        this.$userCode = str;
        this.this$0 = scanCodeFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new ScanCodeFragment$attemptApproveDevice$1(this.$userCode, this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        if (kotlinx.coroutines.D.N(r8, r1, r7) == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
    
        if (kotlinx.coroutines.D.N(r1, r3, r7) == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007a, code lost:
    
        if (kotlinx.coroutines.D.N(r1, r2, r7) == r0) goto L30;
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
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L2b
            if (r1 == r5) goto L27
            if (r1 == r4) goto L1f
            if (r1 == r3) goto L13
            if (r1 != r2) goto L17
        L13:
            kotlin.f.b(r8)
            goto L7d
        L17:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1f:
            kotlin.f.b(r8)     // Catch: io.mimi.sdk.core.MimiCoreException.Generic -> L23 io.mimi.sdk.core.MimiCoreException.OAuth2Response -> L25
            goto L7d
        L23:
            r8 = move-exception
            goto L55
        L25:
            r8 = move-exception
            goto L69
        L27:
            kotlin.f.b(r8)     // Catch: io.mimi.sdk.core.MimiCoreException.Generic -> L23 io.mimi.sdk.core.MimiCoreException.OAuth2Response -> L25
            goto L41
        L2b:
            kotlin.f.b(r8)
            io.mimi.sdk.core.d r8 = io.mimi.sdk.core.d.f31337b     // Catch: io.mimi.sdk.core.MimiCoreException.Generic -> L23 io.mimi.sdk.core.MimiCoreException.OAuth2Response -> L25
            Sa.f r8 = r8.e()     // Catch: io.mimi.sdk.core.MimiCoreException.Generic -> L23 io.mimi.sdk.core.MimiCoreException.OAuth2Response -> L25
            java.lang.String r1 = r7.$userCode     // Catch: io.mimi.sdk.core.MimiCoreException.Generic -> L23 io.mimi.sdk.core.MimiCoreException.OAuth2Response -> L25
            r7.label = r5     // Catch: io.mimi.sdk.core.MimiCoreException.Generic -> L23 io.mimi.sdk.core.MimiCoreException.OAuth2Response -> L25
            io.mimi.sdk.core.internal.user.a r8 = (io.mimi.sdk.core.internal.user.a) r8     // Catch: io.mimi.sdk.core.MimiCoreException.Generic -> L23 io.mimi.sdk.core.MimiCoreException.OAuth2Response -> L25
            java.lang.Object r8 = r8.a(r1, r7)     // Catch: io.mimi.sdk.core.MimiCoreException.Generic -> L23 io.mimi.sdk.core.MimiCoreException.OAuth2Response -> L25
            if (r8 != r0) goto L41
            goto L7c
        L41:
            Zc.e r8 = kotlinx.coroutines.L.f35054a     // Catch: io.mimi.sdk.core.MimiCoreException.Generic -> L23 io.mimi.sdk.core.MimiCoreException.OAuth2Response -> L25
            kotlinx.coroutines.android.d r8 = kotlinx.coroutines.internal.m.f35302a     // Catch: io.mimi.sdk.core.MimiCoreException.Generic -> L23 io.mimi.sdk.core.MimiCoreException.OAuth2Response -> L25
            io.mimi.sdk.authflow.fragment.connectdevice.ScanCodeFragment$attemptApproveDevice$1$1 r1 = new io.mimi.sdk.authflow.fragment.connectdevice.ScanCodeFragment$attemptApproveDevice$1$1     // Catch: io.mimi.sdk.core.MimiCoreException.Generic -> L23 io.mimi.sdk.core.MimiCoreException.OAuth2Response -> L25
            io.mimi.sdk.authflow.fragment.connectdevice.ScanCodeFragment r5 = r7.this$0     // Catch: io.mimi.sdk.core.MimiCoreException.Generic -> L23 io.mimi.sdk.core.MimiCoreException.OAuth2Response -> L25
            r1.<init>(r5, r6)     // Catch: io.mimi.sdk.core.MimiCoreException.Generic -> L23 io.mimi.sdk.core.MimiCoreException.OAuth2Response -> L25
            r7.label = r4     // Catch: io.mimi.sdk.core.MimiCoreException.Generic -> L23 io.mimi.sdk.core.MimiCoreException.OAuth2Response -> L25
            java.lang.Object r8 = kotlinx.coroutines.D.N(r8, r1, r7)     // Catch: io.mimi.sdk.core.MimiCoreException.Generic -> L23 io.mimi.sdk.core.MimiCoreException.OAuth2Response -> L25
            if (r8 != r0) goto L7d
            goto L7c
        L55:
            Zc.e r1 = kotlinx.coroutines.L.f35054a
            kotlinx.coroutines.android.d r1 = kotlinx.coroutines.internal.m.f35302a
            io.mimi.sdk.authflow.fragment.connectdevice.ScanCodeFragment$attemptApproveDevice$1$3 r3 = new io.mimi.sdk.authflow.fragment.connectdevice.ScanCodeFragment$attemptApproveDevice$1$3
            io.mimi.sdk.authflow.fragment.connectdevice.ScanCodeFragment r4 = r7.this$0
            r3.<init>(r4, r8, r6)
            r7.label = r2
            java.lang.Object r8 = kotlinx.coroutines.D.N(r1, r3, r7)
            if (r8 != r0) goto L7d
            goto L7c
        L69:
            Zc.e r1 = kotlinx.coroutines.L.f35054a
            kotlinx.coroutines.android.d r1 = kotlinx.coroutines.internal.m.f35302a
            io.mimi.sdk.authflow.fragment.connectdevice.ScanCodeFragment$attemptApproveDevice$1$2 r2 = new io.mimi.sdk.authflow.fragment.connectdevice.ScanCodeFragment$attemptApproveDevice$1$2
            io.mimi.sdk.authflow.fragment.connectdevice.ScanCodeFragment r4 = r7.this$0
            r2.<init>(r4, r8, r6)
            r7.label = r3
            java.lang.Object r8 = kotlinx.coroutines.D.N(r1, r2, r7)
            if (r8 != r0) goto L7d
        L7c:
            return r0
        L7d:
            kotlin.m r8 = kotlin.m.f33901a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.authflow.fragment.connectdevice.ScanCodeFragment$attemptApproveDevice$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((ScanCodeFragment$attemptApproveDevice$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
