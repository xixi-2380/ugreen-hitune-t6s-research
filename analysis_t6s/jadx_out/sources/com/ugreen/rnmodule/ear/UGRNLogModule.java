package com.ugreen.rnmodule.ear;

import com.aliyun.alink.linksdk.tools.BuildConfig;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.tencent.mars.xlog.Log;
import com.ugreen.rnmodule.communication.BaseRNBridge;
import com.ugreen.rnmodule.ear.controller.AbstractC1688b;
import com.ugreen.rnmodule.ear.model.EarMappersKt;
import com.ugreen.rnmodule.ear.model.LogParams;
import com.ugreen.rnmodule.ear.model.LogUploadParams;
import com.ugreen.rnmodule.ear.model.ParamParsersKt;
import com.ugreen.rnmodule.ear.model.StandardResponse;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0014\u0010\u000bR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/ugreen/rnmodule/ear/UGRNLogModule;", "Lcom/ugreen/rnmodule/communication/BaseRNBridge;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "getName", "()Ljava/lang/String;", "Lkotlin/m;", "onModuleResume", "()V", "Lcom/facebook/react/bridge/ReadableMap;", "params", "log", "(Lcom/facebook/react/bridge/ReadableMap;)V", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "logUpload", "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "onModuleCleanup", "Lcom/ugreen/rnmodule/ear/controller/A;", "logController", "Lcom/ugreen/rnmodule/ear/controller/A;", "Companion", "com/ugreen/rnmodule/ear/F", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UGRNLogModule extends BaseRNBridge {
    public static final F Companion = new F();
    public static final String MODULE_NAME = "UGRNLogModule";
    private static final String TAG = "UGRNLogModule";
    private com.ugreen.rnmodule.ear.controller.A logController;

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNLogModule$logUpload$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNLogModule$logUpload$1", f = "UGRNLogModule.kt", l = {63}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ReactApplicationContext $context;
        final /* synthetic */ LogUploadParams $p;
        final /* synthetic */ Promise $promise;
        int label;
        final /* synthetic */ UGRNLogModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ReactApplicationContext reactApplicationContext, LogUploadParams logUploadParams, Promise promise, UGRNLogModule uGRNLogModule, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = reactApplicationContext;
            this.$p = logUploadParams;
            this.$promise = promise;
            this.this$0 = uGRNLogModule;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.m invokeSuspend$lambda$0(UGRNLogModule uGRNLogModule, List list, File file) {
            kotlin.m mVar = kotlin.m.f33901a;
            if (file == null) {
                return mVar;
            }
            kotlinx.coroutines.D.A(uGRNLogModule.getModuleScope(), null, null, new UGRNLogModule$logUpload$1$1$1(uGRNLogModule, file, list, null), 3);
            return mVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.m invokeSuspend$lambda$1(int i3) {
            return kotlin.m.f33901a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WritableMap invokeSuspend$lambda$2(kotlin.m mVar) {
            return null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$p, this.$promise, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                boolean z10 = com.ugreen.common.l.f27667a;
                ReactApplicationContext reactApplicationContext = this.$context;
                LogUploadParams logUploadParams = this.$p;
                Long startTime = logUploadParams != null ? logUploadParams.getStartTime() : null;
                LogUploadParams logUploadParams2 = this.$p;
                final ArrayList arrayListC = com.ugreen.common.k.c(reactApplicationContext, startTime, logUploadParams2 != null ? logUploadParams2.getEndTime() : null);
                ReactApplicationContext reactApplicationContext2 = this.$context;
                final UGRNLogModule uGRNLogModule = this.this$0;
                Function1 function1 = new Function1() { // from class: com.ugreen.rnmodule.ear.G
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return UGRNLogModule.AnonymousClass1.invokeSuspend$lambda$0(uGRNLogModule, arrayListC, (File) obj2);
                    }
                };
                C1691f c1691f = new C1691f(13);
                this.label = 1;
                if (com.ugreen.common.k.e(reactApplicationContext2, arrayListC, function1, c1691f, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            this.$promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 0, "uploadLog ok"), new C1691f(14)));
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNLogModule(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "UGRNLogModule";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @ReactMethod
    public final void log(ReadableMap params) {
        kotlin.jvm.internal.h.g(params, "params");
        if (this.logController == null) {
            this.logController = new com.ugreen.rnmodule.ear.controller.A(new com.ugreen.care.repo.c());
        }
        LogParams params2 = ParamParsersKt.toLogParams(params);
        if (this.logController != null) {
            kotlin.jvm.internal.h.g(params2, "params");
            Regex regex = AbstractC1688b.f29519a;
            String message = params2.getMessage();
            kotlin.jvm.internal.h.g(message, "message");
            String strReplace = AbstractC1688b.f29524g.replace(AbstractC1688b.f29523f.replace(AbstractC1688b.f29522e.replace(AbstractC1688b.c.replace(AbstractC1688b.f29519a.replace(AbstractC1688b.f29520b.replace(AbstractC1688b.f29521d.replace(message, new com.ugreen.common.dbmigr.e(26)), new com.ugreen.common.dbmigr.e(27)), new com.ugreen.common.dbmigr.e(28)), new com.ugreen.common.dbmigr.e(29)), "██"), "██"), "██");
            String lowerCase = params2.getType().toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.h.f(lowerCase, "toLowerCase(...)");
            switch (lowerCase.hashCode()) {
                case 3237038:
                    if (lowerCase.equals("info")) {
                        boolean z10 = com.ugreen.common.l.f27667a;
                        Log.i("UGRNLogController", strReplace);
                        return;
                    }
                    break;
                case 3641990:
                    if (lowerCase.equals("warn")) {
                        boolean z11 = com.ugreen.common.l.f27667a;
                        Log.w("UGRNLogController", strReplace);
                        return;
                    }
                    break;
                case 95458899:
                    if (lowerCase.equals(BuildConfig.BUILD_TYPE)) {
                        boolean z12 = com.ugreen.common.l.f27667a;
                        Log.d("UGRNLogController", strReplace);
                        return;
                    }
                    break;
                case 96784904:
                    if (lowerCase.equals(com.quick.qt.analytics.pro.j.ai)) {
                        boolean z13 = com.ugreen.common.l.f27667a;
                        Log.e("UGRNLogController", strReplace);
                        return;
                    }
                    break;
            }
            boolean z14 = com.ugreen.common.l.f27667a;
            Log.d("UGRNLogController", strReplace);
        }
    }

    @ReactMethod
    public final void logUpload(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        if (this.logController == null) {
            this.logController = new com.ugreen.rnmodule.ear.controller.A(new com.ugreen.care.repo.c());
        }
        LogUploadParams logUploadParams = params != null ? ParamParsersKt.toLogUploadParams(params) : null;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        kotlin.jvm.internal.h.f(reactApplicationContext, "getReactApplicationContext(...)");
        kotlinx.coroutines.D.A(getModuleScope(), null, null, new AnonymousClass1(reactApplicationContext, logUploadParams, promise, this, null), 3);
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleResume() {
        super.onModuleResume();
        if (this.logController == null) {
            this.logController = new com.ugreen.rnmodule.ear.controller.A(new com.ugreen.care.repo.c());
        }
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleCleanup() {
    }
}
