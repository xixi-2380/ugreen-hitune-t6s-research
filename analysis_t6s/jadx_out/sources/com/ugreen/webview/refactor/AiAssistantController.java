package com.ugreen.webview.refactor;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.alibaba.fastjson.asm.Opcodes;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.gson.Gson;
import com.quick.qt.analytics.pro.ak;
import com.quick.qt.analytics.pro.az;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.common.model.ToWebBean;
import com.ugreen.iot.R;
import com.ugreen.webview.ArgBean;
import com.ugreen.webview.LoadingDialog;
import com.ugreen.webview.WebRepository;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.io.File;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.x;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\b2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\b2\b\b\u0002\u0010\u001b\u001a\u00020\bH\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\bH\u0002¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0013¢\u0006\u0004\b(\u0010\u0017J\r\u0010)\u001a\u00020\u0013¢\u0006\u0004\b)\u0010\u0017J9\u0010.\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020!2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00130*2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00130,H\u0007¢\u0006\u0004\b.\u0010/J+\u00100\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020!2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00130*H\u0007¢\u0006\u0004\b0\u00101J\u0019\u00103\u001a\u00020\u00132\b\b\u0002\u00102\u001a\u00020\u0018H\u0007¢\u0006\u0004\b3\u00104J\u0015\u00106\u001a\u00020\u00132\u0006\u00105\u001a\u00020\u0018¢\u0006\u0004\b6\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00108R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00109R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010:R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010;R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0019\u0010@\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b@\u0010:\u001a\u0004\bA\u0010BR\u0017\u0010C\u001a\u00020=8\u0006¢\u0006\f\n\u0004\bC\u0010?\u001a\u0004\bD\u0010ER\u0016\u0010G\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006I"}, d2 = {"Lcom/ugreen/webview/refactor/AiAssistantController;", "", "Landroid/app/Activity;", "activity", "Lkotlinx/coroutines/B;", "scope", "Lcom/ugreen/webview/WebRepository;", "repository", "", com.quick.qt.analytics.pro.j.f24301Q, "Lcom/ugreen/webview/refactor/NetworkStateController;", "network", "Lcom/ugreen/webview/refactor/WebLogService;", "log", "<init>", "(Landroid/app/Activity;Lkotlinx/coroutines/B;Lcom/ugreen/webview/WebRepository;Ljava/lang/String;Lcom/ugreen/webview/refactor/NetworkStateController;Lcom/ugreen/webview/refactor/WebLogService;)V", "type", "", "content", "Lkotlin/m;", "post", "(Ljava/lang/String;Ljava/util/Map;)V", "reAuthIfNeeded", "()V", "", "isBluetooth", "from", "to", "startRecordEvent", "(ZLjava/lang/String;Ljava/lang/String;)V", "ok", "onAuthenticationsNotify", "(Ljava/lang/String;Z)V", "Lcom/ugreen/webview/ArgBean;", "arg", "handleShareAndDelete", "(Lcom/ugreen/webview/ArgBean;)V", "jsonString", "parseJsonString", "(Ljava/lang/String;)Z", "cleanup", "checkJoyAiAuthThenNotify", "Lkotlin/Function1;", "postToWeb", "Lkotlin/Function0;", "sendConfigCallback", "dispatch", "(Lcom/ugreen/webview/ArgBean;Lkotlin/jvm/functions/Function1;Ldc/a;)V", "dispatchXf", "(Lcom/ugreen/webview/ArgBean;Lkotlin/jvm/functions/Function1;)V", "force", "stopRecording", "(Z)V", "successFromWeb", "cleanAiDb", "Landroid/app/Activity;", "Lkotlinx/coroutines/B;", "Lcom/ugreen/webview/WebRepository;", "Ljava/lang/String;", "Lcom/ugreen/webview/refactor/NetworkStateController;", "Lcom/ugreen/webview/refactor/WebLogService;", "Lcom/tencent/mmkv/MMKV;", "curInfoMkv", "Lcom/tencent/mmkv/MMKV;", "curEnv", "getCurEnv", "()Ljava/lang/String;", "envInfo", "getEnvInfo", "()Lcom/tencent/mmkv/MMKV;", "Lz9/a;", "backgroundRecordingManager", "Lz9/a;", "webView_domesticRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AiAssistantController {
    private final Activity activity;
    private p305z9.a backgroundRecordingManager;
    private final String curEnv;
    private final MMKV curInfoMkv;
    private final MMKV envInfo;
    private final WebLogService log;
    private final NetworkStateController network;
    private final WebRepository repository;
    private final B scope;
    private final String uuid;

    /* JADX INFO: renamed from: com.ugreen.webview.refactor.AiAssistantController$handleShareAndDelete$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.webview.refactor.AiAssistantController$handleShareAndDelete$1", f = "AiAssistantController.kt", l = {150, Opcodes.IFEQ}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ArgBean $arg;
        final /* synthetic */ String $checkoutFileName;
        final /* synthetic */ LoadingDialog $loading;
        int label;

        /* JADX INFO: renamed from: com.ugreen.webview.refactor.AiAssistantController$handleShareAndDelete$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
        @Wb.c(c = "com.ugreen.webview.refactor.AiAssistantController$handleShareAndDelete$1$1", f = "AiAssistantController.kt", l = {}, m = "invokeSuspend")
        public static final class C01481 extends SuspendLambda implements Function2 {
            final /* synthetic */ String $checkoutFileName;
            final /* synthetic */ LoadingDialog $loading;
            final /* synthetic */ String $path;
            int label;
            final /* synthetic */ AiAssistantController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01481(AiAssistantController aiAssistantController, String str, String str2, LoadingDialog loadingDialog, Continuation<? super C01481> continuation) {
                super(2, continuation);
                this.this$0 = aiAssistantController;
                this.$checkoutFileName = str;
                this.$path = str2;
                this.$loading = loadingDialog;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                return new C01481(this.this$0, this.$checkoutFileName, this.$path, this.$loading, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                Activity activity = this.this$0.activity;
                Activity activity2 = this.this$0.activity;
                String str = this.$checkoutFileName;
                String str2 = this.$path;
                kotlin.jvm.internal.h.d(str2);
                p058e3.a.E(activity, activity2, "*/*", null, str, str2, 120);
                this.$loading.dismiss();
                return kotlin.m.f33901a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
                return ((C01481) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ArgBean argBean, String str, LoadingDialog loadingDialog, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$arg = argBean;
            this.$checkoutFileName = str;
            this.$loading = loadingDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return AiAssistantController.this.new AnonymousClass1(this.$arg, this.$checkoutFileName, this.$loading, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x006c, code lost:
        
            if (kotlinx.coroutines.D.N(r12, r5, r11) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r11.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                kotlin.f.b(r12)
                goto L6f
            L10:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L18:
                kotlin.f.b(r12)
                goto L2a
            L1c:
                kotlin.f.b(r12)
                r11.label = r3
                r4 = 500(0x1f4, double:2.47E-321)
                java.lang.Object r12 = kotlinx.coroutines.D.m(r4, r11)
                if (r12 != r0) goto L2a
                goto L6e
            L2a:
                java.io.File r12 = new java.io.File
                com.ugreen.webview.refactor.AiAssistantController r1 = com.ugreen.webview.refactor.AiAssistantController.this
                android.app.Activity r1 = com.ugreen.webview.refactor.AiAssistantController.access$getActivity$p(r1)
                java.lang.String r4 = ""
                java.io.File r1 = r1.getExternalFilesDir(r4)
                java.lang.String r4 = "/startburstsdk_XLog/audio_files/"
                r12.<init>(r1, r4)
                com.ugreen.webview.ArgBean r1 = r11.$arg
                com.ugreen.webview.ContentBean r1 = r1.getContent()
                java.lang.String r1 = r1.getSourceFilePath()
                java.lang.String r12 = r12.getPath()
                java.lang.String r4 = "getPath(...)"
                kotlin.jvm.internal.h.f(r12, r4)
                java.lang.String r4 = r11.$checkoutFileName
                java.lang.String r8 = com.ugreen.common.utils.f.b(r1, r12, r4, r3)
                Zc.e r12 = kotlinx.coroutines.L.f35054a
                kotlinx.coroutines.android.d r12 = kotlinx.coroutines.internal.m.f35302a
                com.ugreen.webview.refactor.AiAssistantController$handleShareAndDelete$1$1 r5 = new com.ugreen.webview.refactor.AiAssistantController$handleShareAndDelete$1$1
                com.ugreen.webview.refactor.AiAssistantController r6 = com.ugreen.webview.refactor.AiAssistantController.this
                java.lang.String r7 = r11.$checkoutFileName
                com.ugreen.webview.LoadingDialog r9 = r11.$loading
                r10 = 0
                r5.<init>(r6, r7, r8, r9, r10)
                r11.label = r2
                java.lang.Object r12 = kotlinx.coroutines.D.N(r12, r5, r11)
                if (r12 != r0) goto L6f
            L6e:
                return r0
            L6f:
                kotlin.m r12 = kotlin.m.f33901a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ugreen.webview.refactor.AiAssistantController.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.webview.refactor.AiAssistantController$handleShareAndDelete$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.webview.refactor.AiAssistantController$handleShareAndDelete$2", f = "AiAssistantController.kt", l = {168, 172}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ArgBean $arg;
        final /* synthetic */ String $checkoutFileName;
        final /* synthetic */ LoadingDialog $loading;
        int label;

        /* JADX INFO: renamed from: com.ugreen.webview.refactor.AiAssistantController$handleShareAndDelete$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
        @Wb.c(c = "com.ugreen.webview.refactor.AiAssistantController$handleShareAndDelete$2$1", f = "AiAssistantController.kt", l = {}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ String $checkoutFileName;
            final /* synthetic */ LoadingDialog $loading;
            final /* synthetic */ String $path;
            int label;
            final /* synthetic */ AiAssistantController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AiAssistantController aiAssistantController, String str, String str2, LoadingDialog loadingDialog, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = aiAssistantController;
                this.$checkoutFileName = str;
                this.$path = str2;
                this.$loading = loadingDialog;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$checkoutFileName, this.$path, this.$loading, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                Activity activity = this.this$0.activity;
                Activity activity2 = this.this$0.activity;
                String str = this.$checkoutFileName;
                String str2 = this.$path;
                kotlin.jvm.internal.h.d(str2);
                p058e3.a.E(activity, activity2, "*/*", null, str, str2, 120);
                this.$loading.dismiss();
                return kotlin.m.f33901a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
                return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ArgBean argBean, String str, LoadingDialog loadingDialog, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$arg = argBean;
            this.$checkoutFileName = str;
            this.$loading = loadingDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return AiAssistantController.this.new AnonymousClass2(this.$arg, this.$checkoutFileName, this.$loading, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0058, code lost:
        
            if (kotlinx.coroutines.D.N(r12, r5, r11) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r11.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                kotlin.f.b(r12)
                goto L5b
            L10:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L18:
                kotlin.f.b(r12)
                goto L2a
            L1c:
                kotlin.f.b(r12)
                r11.label = r3
                r3 = 500(0x1f4, double:2.47E-321)
                java.lang.Object r12 = kotlinx.coroutines.D.m(r3, r11)
                if (r12 != r0) goto L2a
                goto L5a
            L2a:
                com.ugreen.webview.refactor.AiAssistantController r12 = com.ugreen.webview.refactor.AiAssistantController.this
                android.app.Activity r12 = com.ugreen.webview.refactor.AiAssistantController.access$getActivity$p(r12)
                com.ugreen.webview.ArgBean r1 = r11.$arg
                com.ugreen.webview.ContentBean r1 = r1.getContent()
                java.lang.String r1 = r1.getText()
                java.lang.String r3 = "startburstsdk_XLog"
                java.lang.String r4 = r11.$checkoutFileName
                java.lang.String r8 = com.ugreen.common.utils.f.f(r12, r1, r3, r4)
                Zc.e r12 = kotlinx.coroutines.L.f35054a
                kotlinx.coroutines.android.d r12 = kotlinx.coroutines.internal.m.f35302a
                com.ugreen.webview.refactor.AiAssistantController$handleShareAndDelete$2$1 r5 = new com.ugreen.webview.refactor.AiAssistantController$handleShareAndDelete$2$1
                com.ugreen.webview.refactor.AiAssistantController r6 = com.ugreen.webview.refactor.AiAssistantController.this
                java.lang.String r7 = r11.$checkoutFileName
                com.ugreen.webview.LoadingDialog r9 = r11.$loading
                r10 = 0
                r5.<init>(r6, r7, r8, r9, r10)
                r11.label = r2
                java.lang.Object r12 = kotlinx.coroutines.D.N(r12, r5, r11)
                if (r12 != r0) goto L5b
            L5a:
                return r0
            L5b:
                kotlin.m r12 = kotlin.m.f33901a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ugreen.webview.refactor.AiAssistantController.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.webview.refactor.AiAssistantController$handleShareAndDelete$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.webview.refactor.AiAssistantController$handleShareAndDelete$3", f = "AiAssistantController.kt", l = {Opcodes.NEW, 192}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ ArgBean $arg;
        final /* synthetic */ String $checkoutFileName;
        final /* synthetic */ LoadingDialog $loading;
        int label;

        /* JADX INFO: renamed from: com.ugreen.webview.refactor.AiAssistantController$handleShareAndDelete$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
        @Wb.c(c = "com.ugreen.webview.refactor.AiAssistantController$handleShareAndDelete$3$1", f = "AiAssistantController.kt", l = {}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ ArgBean $arg;
            final /* synthetic */ String $audioFilePath;
            final /* synthetic */ String $checkoutFileName;
            final /* synthetic */ LoadingDialog $loading;
            final /* synthetic */ String $outFilePath;
            int label;
            final /* synthetic */ AiAssistantController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AiAssistantController aiAssistantController, ArgBean argBean, String str, String str2, String str3, LoadingDialog loadingDialog, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = aiAssistantController;
                this.$arg = argBean;
                this.$checkoutFileName = str;
                this.$audioFilePath = str2;
                this.$outFilePath = str3;
                this.$loading = loadingDialog;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final kotlin.m invokeSuspend$lambda$0(AiAssistantController aiAssistantController, String str, LoadingDialog loadingDialog, String str2) {
                p058e3.a.E(aiAssistantController.activity, aiAssistantController.activity, "*/*", null, str, String.valueOf(str2), 120);
                loadingDialog.dismiss();
                return kotlin.m.f33901a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$arg, this.$checkoutFileName, this.$audioFilePath, this.$outFilePath, this.$loading, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                Activity activity = this.this$0.activity;
                String text = this.$arg.getContent().getText();
                final String str = this.$checkoutFileName;
                String str2 = this.$audioFilePath;
                String str3 = this.$outFilePath;
                final AiAssistantController aiAssistantController = this.this$0;
                final LoadingDialog loadingDialog = this.$loading;
                com.ugreen.common.utils.g.c(activity, text, str, str2, str3, str, new Function1() { // from class: com.ugreen.webview.refactor.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return AiAssistantController.AnonymousClass3.AnonymousClass1.invokeSuspend$lambda$0(aiAssistantController, str, loadingDialog, (String) obj2);
                    }
                });
                return kotlin.m.f33901a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
                return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(ArgBean argBean, String str, LoadingDialog loadingDialog, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$arg = argBean;
            this.$checkoutFileName = str;
            this.$loading = loadingDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return AiAssistantController.this.new AnonymousClass3(this.$arg, this.$checkoutFileName, this.$loading, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x005e, code lost:
        
            if (kotlinx.coroutines.D.N(r12, r3, r11) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r11.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                kotlin.f.b(r12)
                goto L61
            L10:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L18:
                kotlin.f.b(r12)
                goto L2a
            L1c:
                kotlin.f.b(r12)
                r11.label = r3
                r3 = 500(0x1f4, double:2.47E-321)
                java.lang.Object r12 = kotlinx.coroutines.D.m(r3, r11)
                if (r12 != r0) goto L2a
                goto L60
            L2a:
                com.ugreen.webview.refactor.AiAssistantController r12 = com.ugreen.webview.refactor.AiAssistantController.this
                android.app.Activity r12 = com.ugreen.webview.refactor.AiAssistantController.access$getActivity$p(r12)
                com.ugreen.webview.ArgBean r1 = r11.$arg
                com.ugreen.webview.ContentBean r1 = r1.getContent()
                java.lang.String r1 = r1.getSourceFilePath()
                java.lang.String r7 = com.ugreen.common.utils.f.d(r12, r1)
                com.ugreen.webview.refactor.AiAssistantController r12 = com.ugreen.webview.refactor.AiAssistantController.this
                android.app.Activity r12 = com.ugreen.webview.refactor.AiAssistantController.access$getActivity$p(r12)
                java.lang.String r8 = com.ugreen.common.utils.f.e(r12)
                Zc.d r12 = kotlinx.coroutines.L.f35055b
                com.ugreen.webview.refactor.AiAssistantController$handleShareAndDelete$3$1 r3 = new com.ugreen.webview.refactor.AiAssistantController$handleShareAndDelete$3$1
                com.ugreen.webview.refactor.AiAssistantController r4 = com.ugreen.webview.refactor.AiAssistantController.this
                com.ugreen.webview.ArgBean r5 = r11.$arg
                java.lang.String r6 = r11.$checkoutFileName
                com.ugreen.webview.LoadingDialog r9 = r11.$loading
                r10 = 0
                r3.<init>(r4, r5, r6, r7, r8, r9, r10)
                r11.label = r2
                java.lang.Object r12 = kotlinx.coroutines.D.N(r12, r3, r11)
                if (r12 != r0) goto L61
            L60:
                return r0
            L61:
                kotlin.m r12 = kotlin.m.f33901a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ugreen.webview.refactor.AiAssistantController.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass3) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    public AiAssistantController(Activity activity, B scope, WebRepository repository, String uuid, NetworkStateController network, WebLogService log) {
        kotlin.jvm.internal.h.g(activity, "activity");
        kotlin.jvm.internal.h.g(scope, "scope");
        kotlin.jvm.internal.h.g(repository, "repository");
        kotlin.jvm.internal.h.g(uuid, "uuid");
        kotlin.jvm.internal.h.g(network, "network");
        kotlin.jvm.internal.h.g(log, "log");
        this.activity = activity;
        this.scope = scope;
        this.repository = repository;
        this.uuid = uuid;
        this.network = network;
        this.log = log;
        w2.c cVar = com.ugreen.common.h.f27662b;
        MMKV mmkvB = com.ugreen.common.h.b(cVar.q(), "cur_info");
        this.curInfoMkv = mmkvB;
        String strI = mmkvB.i(ak.f23976a);
        this.curEnv = strI;
        this.envInfo = AbstractC1141j.i(strI, "-info", cVar.q());
        p031c5.e eVar = p305z9.a.f39606b;
        p305z9.a aVar = p305z9.a.c;
        if (aVar == null) {
            synchronized (eVar) {
                aVar = p305z9.a.c;
                if (aVar == null) {
                    Context applicationContext = activity.getApplicationContext();
                    kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
                    aVar = new p305z9.a(applicationContext);
                    p305z9.a.c = aVar;
                }
            }
        }
        this.backgroundRecordingManager = aVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void handleShareAndDelete(ArgBean arg) {
        String action = arg.getAction();
        switch (action.hashCode()) {
            case -1049014606:
                if (action.equals("textShare")) {
                    Activity activity = this.activity;
                    p058e3.a.E(activity, activity, HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE, arg.getContent().getText(), "分享文本", "", -1);
                    break;
                }
                break;
            case -824130692:
                if (action.equals("audioTextShare")) {
                    String name = arg.getContent().getName();
                    if (kotlin.text.q.z0(name, ":", false)) {
                        name = x.s0(name, ":", "_");
                    }
                    String str = name;
                    Activity activity2 = this.activity;
                    LoadingDialog loadingDialog = new LoadingDialog(activity2, activity2.getString(R.string.file_loading));
                    loadingDialog.show();
                    D.A(this.scope, L.f35055b, null, new AnonymousClass3(arg, str, loadingDialog, null), 2);
                    break;
                }
                break;
            case -716150707:
                if (action.equals("textWriteShare")) {
                    String name2 = arg.getContent().getName();
                    if (kotlin.text.q.z0(name2, ":", false)) {
                        name2 = x.s0(name2, ":", "_");
                    }
                    String str2 = name2;
                    Activity activity3 = this.activity;
                    LoadingDialog loadingDialog2 = new LoadingDialog(activity3, activity3.getString(R.string.file_loading));
                    loadingDialog2.show();
                    D.A(this.scope, L.f35055b, null, new AnonymousClass2(arg, str2, loadingDialog2, null), 2);
                    break;
                }
                break;
            case 1537915305:
                if (action.equals("audioShare")) {
                    String name3 = arg.getContent().getName();
                    if (kotlin.text.q.z0(name3, ":", false)) {
                        name3 = x.s0(name3, ":", "_");
                    }
                    String str3 = name3;
                    Activity activity4 = this.activity;
                    LoadingDialog loadingDialog3 = new LoadingDialog(activity4, activity4.getString(R.string.file_loading));
                    loadingDialog3.show();
                    D.A(this.scope, L.f35055b, null, new AnonymousClass1(arg, str3, loadingDialog3, null), 2);
                    break;
                }
                break;
            case 1764172231:
                if (action.equals("deleteFile")) {
                    com.ugreen.common.utils.f.c(new File(arg.getFilePath()));
                    break;
                }
                break;
        }
    }

    private final void onAuthenticationsNotify(String type, boolean ok) {
        post(type, E.O(new Pair("action", "connectState"), new Pair("data", Integer.valueOf(ok ? 10 : -1))));
    }

    private final boolean parseJsonString(String jsonString) {
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            int i3 = jSONObject.getInt(az.f24045Z);
            int i10 = jSONObject.getInt("right_battery");
            this.log.d("parseJsonString battery: " + i3 + ", rightBattery: " + i10);
            if (i3 < 0 || i3 >= 101) {
                return i10 >= 0 && i10 < 101;
            }
            return true;
        } catch (Exception e10) {
            this.log.d("parseJsonString 解析JSON失败: " + e10.getMessage());
            return false;
        }
    }

    private final void post(String type, Map<String, ? extends Object> content) {
        we.d.b().e(new com.ugreen.common.c("POST_INFO_TO_WEB", E.P(new Pair("json", new Gson().toJson(new ToWebBean(type, content)))), 4));
    }

    private final void reAuthIfNeeded() {
        this.log.d("reAuthIfNeeded: AI capability disabled in webView");
        onAuthenticationsNotify("aiXF", false);
    }

    private final void startRecordEvent(boolean isBluetooth, String from, String to) {
        post("aiXF", E.O(new Pair("action", "recordingStart"), new Pair("data", 0)));
    }

    public static /* synthetic */ void startRecordEvent$default(AiAssistantController aiAssistantController, boolean z10, String str, String str2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str = "cn";
        }
        if ((i3 & 4) != 0) {
            str2 = "en";
        }
        aiAssistantController.startRecordEvent(z10, str, str2);
    }

    public static /* synthetic */ void stopRecording$default(AiAssistantController aiAssistantController, boolean z10, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z10 = false;
        }
        aiAssistantController.stopRecording(z10);
    }

    public final void checkJoyAiAuthThenNotify() {
        this.log.d("checkJoyAiAuthThenNotify: AI capability disabled in webView, see aiisolate modules");
        post("aiAssistant", E.O(new Pair("action", "connectState"), new Pair("data", 1)));
    }

    public final void cleanAiDb(boolean successFromWeb) {
        Q3.l.G(1);
        if (successFromWeb) {
            we.d.b().e(new com.ugreen.common.c("DELETE_AI_FILE_SUCCESS", null, 6));
        } else {
            we.d.b().e(new com.ugreen.common.c("DELETE_AI_FAIL", null, 6));
        }
        Activity activity = this.activity;
        RefactoredWebViewActivity refactoredWebViewActivity = activity instanceof RefactoredWebViewActivity ? (RefactoredWebViewActivity) activity : null;
        if (refactoredWebViewActivity != null) {
            refactoredWebViewActivity.finish();
        }
    }

    public final void cleanup() {
        this.backgroundRecordingManager.getClass();
        p305z9.a.c = null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @SuppressLint({"ImplicitSamInstance"})
    public final void dispatch(ArgBean arg, Function1 postToWeb, p051dc.a sendConfigCallback) {
        kotlin.jvm.internal.h.g(arg, "arg");
        kotlin.jvm.internal.h.g(postToWeb, "postToWeb");
        kotlin.jvm.internal.h.g(sendConfigCallback, "sendConfigCallback");
        String action = arg.getAction();
        switch (action.hashCode()) {
            case -1992087324:
                if (!action.equals("startSummary")) {
                }
                this.log.d("AiAssistantController(Doubao) " + arg.getAction() + ": disabled, use EarAiIsolate in rnmodule");
                post("aiAssistant", E.O(new Pair("action", "recordingStop"), new Pair("data", E.N(new Pair("reason", -1)))));
                break;
            case -1581470752:
                if (!action.equals("connectDevice")) {
                }
                sendConfigCallback.invoke();
                checkJoyAiAuthThenNotify();
                break;
            case -1053486258:
                if (action.equals("checkMicPermission")) {
                    MMKV mmkv = com.ugreen.common.utils.n.f27696a;
                    Context applicationContext = this.activity.getApplicationContext();
                    kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
                    post("aiAssistant", E.O(new Pair("action", "micPermission"), new Pair("data", Integer.valueOf(com.ugreen.common.utils.n.c(applicationContext) ? 1 : 0))));
                    break;
                }
                break;
            case -1049014606:
                if (!action.equals("textShare")) {
                }
                handleShareAndDelete(arg);
                break;
            case -1018136561:
                if (!action.equals("stopRecording")) {
                }
                this.log.d("AiAssistantController(Doubao) " + arg.getAction() + ": disabled, use EarAiIsolate in rnmodule");
                post("aiAssistant", E.O(new Pair("action", "recordingStop"), new Pair("data", E.N(new Pair("reason", -1)))));
                break;
            case -981208474:
                if (action.equals("toSystemSetting")) {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + this.activity.getPackageName()));
                    this.activity.startActivity(intent);
                    break;
                }
                break;
            case -904361400:
                if (!action.equals("reAuthentications")) {
                }
                sendConfigCallback.invoke();
                checkJoyAiAuthThenNotify();
                break;
            case -824130692:
                if (!action.equals("audioTextShare")) {
                }
                handleShareAndDelete(arg);
                break;
            case -716150707:
                if (!action.equals("textWriteShare")) {
                }
                handleShareAndDelete(arg);
                break;
            case -684178235:
                if (!action.equals("stopPhoneRecording")) {
                }
                this.log.d("AiAssistantController(Doubao) " + arg.getAction() + ": disabled, use EarAiIsolate in rnmodule");
                post("aiAssistant", E.O(new Pair("action", "recordingStop"), new Pair("data", E.N(new Pair("reason", -1)))));
                break;
            case -534465588:
                if (!action.equals("cancelSummary")) {
                }
                this.log.d("AiAssistantController(Doubao) " + arg.getAction() + ": disabled, use EarAiIsolate in rnmodule");
                post("aiAssistant", E.O(new Pair("action", "recordingStop"), new Pair("data", E.N(new Pair("reason", -1)))));
                break;
            case 249288997:
                if (!action.equals("startPhoneRecording")) {
                }
                this.log.d("AiAssistantController(Doubao) " + arg.getAction() + ": disabled, use EarAiIsolate in rnmodule");
                post("aiAssistant", E.O(new Pair("action", "recordingStop"), new Pair("data", E.N(new Pair("reason", -1)))));
                break;
            case 639215535:
                if (!action.equals("startRecording")) {
                }
                this.log.d("AiAssistantController(Doubao) " + arg.getAction() + ": disabled, use EarAiIsolate in rnmodule");
                post("aiAssistant", E.O(new Pair("action", "recordingStop"), new Pair("data", E.N(new Pair("reason", -1)))));
                break;
            case 698489612:
                if (!action.equals("startTranslate")) {
                }
                this.log.d("AiAssistantController(Doubao) " + arg.getAction() + ": disabled, use EarAiIsolate in rnmodule");
                post("aiAssistant", E.O(new Pair("action", "recordingStop"), new Pair("data", E.N(new Pair("reason", -1)))));
                break;
            case 1313639412:
                if (!action.equals("cancelTranslate")) {
                }
                this.log.d("AiAssistantController(Doubao) " + arg.getAction() + ": disabled, use EarAiIsolate in rnmodule");
                post("aiAssistant", E.O(new Pair("action", "recordingStop"), new Pair("data", E.N(new Pair("reason", -1)))));
                break;
            case 1537915305:
                if (!action.equals("audioShare")) {
                }
                handleShareAndDelete(arg);
                break;
            case 1764172231:
                if (!action.equals("deleteFile")) {
                }
                handleShareAndDelete(arg);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @SuppressLint({"MissingPermission"})
    public final void dispatchXf(ArgBean arg, Function1 postToWeb) {
        kotlin.jvm.internal.h.g(arg, "arg");
        kotlin.jvm.internal.h.g(postToWeb, "postToWeb");
        String action = arg.getAction();
        switch (action.hashCode()) {
            case -1992087324:
                if (!action.equals("startSummary")) {
                    return;
                }
                this.log.d("AiAssistantController(XF) " + arg.getAction() + ": disabled, use EarAiIsolate in rnmodule");
                post("aiXF", E.O(new Pair("action", "recordingStart"), new Pair("data", 0)));
                return;
            case -1581470752:
                if (!action.equals("connectDevice")) {
                    return;
                }
                break;
            case -1018136561:
                if (!action.equals("stopRecording")) {
                    return;
                }
                this.log.d("AiAssistantController(XF) " + arg.getAction() + ": disabled, use EarAiIsolate in rnmodule");
                post("aiXF", E.O(new Pair("action", "recordingStart"), new Pair("data", 0)));
                return;
            case -904361400:
                if (!action.equals("reAuthentications")) {
                    return;
                }
                break;
            case -684178235:
                if (!action.equals("stopPhoneRecording")) {
                    return;
                }
                this.log.d("AiAssistantController(XF) " + arg.getAction() + ": disabled, use EarAiIsolate in rnmodule");
                post("aiXF", E.O(new Pair("action", "recordingStart"), new Pair("data", 0)));
                return;
            case -534465588:
                if (!action.equals("cancelSummary")) {
                    return;
                }
                this.log.d("AiAssistantController(XF) " + arg.getAction() + ": disabled, use EarAiIsolate in rnmodule");
                post("aiXF", E.O(new Pair("action", "recordingStart"), new Pair("data", 0)));
                return;
            case 249288997:
                if (!action.equals("startPhoneRecording")) {
                    return;
                }
                this.log.d("AiAssistantController(XF) " + arg.getAction() + ": disabled, use EarAiIsolate in rnmodule");
                post("aiXF", E.O(new Pair("action", "recordingStart"), new Pair("data", 0)));
                return;
            case 639215535:
                if (!action.equals("startRecording")) {
                    return;
                }
                this.log.d("AiAssistantController(XF) " + arg.getAction() + ": disabled, use EarAiIsolate in rnmodule");
                post("aiXF", E.O(new Pair("action", "recordingStart"), new Pair("data", 0)));
                return;
            case 698489612:
                if (!action.equals("startTranslate")) {
                    return;
                }
                this.log.d("AiAssistantController(XF) " + arg.getAction() + ": disabled, use EarAiIsolate in rnmodule");
                post("aiXF", E.O(new Pair("action", "recordingStart"), new Pair("data", 0)));
                return;
            case 1313639412:
                if (!action.equals("cancelTranslate")) {
                    return;
                }
                this.log.d("AiAssistantController(XF) " + arg.getAction() + ": disabled, use EarAiIsolate in rnmodule");
                post("aiXF", E.O(new Pair("action", "recordingStart"), new Pair("data", 0)));
                return;
            default:
                return;
        }
        reAuthIfNeeded();
    }

    public final String getCurEnv() {
        return this.curEnv;
    }

    public final MMKV getEnvInfo() {
        return this.envInfo;
    }

    @SuppressLint({"ImplicitSamInstance"})
    public final void stopRecording(boolean force) {
        Context context = this.backgroundRecordingManager.f39607a;
        try {
            context.stopService(new Intent(context, (Class<?>) p117ia.b.class));
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.i("BackgroundRecordingManager", "后台录音服务停止成功");
        } catch (Exception e10) {
            String strK = D0.c.k("停止后台录音服务失败: ", e10.getMessage());
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.i("BackgroundRecordingManager", strK);
        }
    }
}
