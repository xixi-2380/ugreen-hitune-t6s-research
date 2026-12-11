package com.ugreen.rnmodule.ear;

import android.annotation.SuppressLint;
import com.alibaba.fastjson.asm.Opcodes;
import com.aliyun.alink.dm.api.DMErrorCode;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.hermes.intl.Constants;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.realsil.sdk.dfu.DfuException;
import com.ugreen.aiaudio.contract.C1460o;
import com.ugreen.aiaudio.contract.C1464q;
import com.ugreen.aiaudio.contract.C1469t;
import com.ugreen.aiaudio.contract.C1471u;
import com.ugreen.aiaudio.contract.C1477x;
import com.ugreen.aiaudio.contract.InterfaceC1473v;
import com.ugreen.data.AiLanguageMappingData;
import com.ugreen.data.AiLanguageMappingGroupData;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.HttpResult;
import com.ugreen.rnmodule.communication.BaseRNBridge;
import com.ugreen.rnmodule.ear.model.AiCancelSummaryParams;
import com.ugreen.rnmodule.ear.model.AiChatParams;
import com.ugreen.rnmodule.ear.model.AiDeviceUsageMonthlyParams;
import com.ugreen.rnmodule.ear.model.AiInitParams;
import com.ugreen.rnmodule.ear.model.AiLanguageListParams;
import com.ugreen.rnmodule.ear.model.AiModelCodeValidityParams;
import com.ugreen.rnmodule.ear.model.AiStartRecordingParams;
import com.ugreen.rnmodule.ear.model.AiStopRecordingParams;
import com.ugreen.rnmodule.ear.model.AiSummaryParams;
import com.ugreen.rnmodule.ear.model.AiSummaryTemplateListParams;
import com.ugreen.rnmodule.ear.model.AiTranslateParams;
import com.ugreen.rnmodule.ear.model.DeleteFileParams;
import com.ugreen.rnmodule.ear.model.EarMappersKt;
import com.ugreen.rnmodule.ear.model.ParamParsersKt;
import com.ugreen.rnmodule.ear.model.StandardResponse;
import com.ugreen.rnmodule.ear.model.TTSParams;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.InterfaceC2117g0;
import kotlinx.coroutines.flow.L0;
import kotlinx.coroutines.x0;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 @2\u00020\u0001:\u0001AB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000e\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0015\u0010\fJ\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0018\u0010\fJ\u001f\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0019\u0010\fJ\u001f\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u001a\u0010\fJ\u001f\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u001b\u0010\fJ\u001f\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u001c\u0010\fJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u001d\u0010\u0017J\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u001e\u0010\u0017J\u001f\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u001f\u0010\fJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b \u0010\u0017J\u001f\u0010!\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b!\u0010\fJ\u001f\u0010\"\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\"\u0010\fJ\u001f\u0010#\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b#\u0010\fJ\u0017\u0010$\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b$\u0010\u0017J\u000f\u0010%\u001a\u00020\nH\u0014¢\u0006\u0004\b%\u0010\u0011J\u001b\u0010)\u001a\u00020\n*\u00020&2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010.R\u001a\u00101\u001a\b\u0012\u0004\u0012\u0002000+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010.R\u0018\u00102\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00104\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00103R\u0018\u00105\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0018\u00106\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00103R\u0018\u00107\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00103R\u0018\u00108\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00103R\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010?\u001a\u00020<8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>¨\u0006B"}, d2 = {"Lcom/ugreen/rnmodule/ear/UGRNAIAssistantModule;", "Lcom/ugreen/rnmodule/communication/BaseRNBridge;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Lcom/facebook/react/bridge/ReadableMap;", "params", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "Lkotlin/m;", "queryLanguageList", "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "checkAIModelCodeValidity", "querySummaryTemplatesList", "getDeviceAiUsageMonthly", "onModuleResume", "()V", "", "getName", "()Ljava/lang/String;", "init", "startAuthentication", "(Lcom/facebook/react/bridge/Promise;)V", "startRecording", "startAIChat", "stopAIChat", "stopRecording", "startTranslate", "pauseRecording", "resumeRecording", "deleteByFilePath", "cancelTranslate", "startSummary", "cancelSummary", "playWithText", "stopPlayWithText", "onModuleCleanup", "Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/aiaudio/contract/v;", com.quick.qt.analytics.pro.j.ai, "putCatalogFailure", "(Lcom/facebook/react/bridge/WritableMap;Lcom/ugreen/aiaudio/contract/v;)V", "", "Lcom/facebook/react/bridge/Callback;", "authenticationCallbacks", "Ljava/util/Set;", "recordingErrorCallbacks", "Lkotlinx/coroutines/g0;", "timeoutJobs", "recordingCollectorJob", "Lkotlinx/coroutines/g0;", "aiChatCollectorJob", "stopRecordingCollectorJob", "summaryCollectorJob", "ttsCollectorJob", "translateCollectorJob", "Lcom/ugreen/rnmodule/ear/controller/r;", "controller", "Lcom/ugreen/rnmodule/ear/controller/r;", "Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;", "getEventEmitter", "()Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;", "eventEmitter", "Companion", "com/ugreen/rnmodule/ear/e", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UGRNAIAssistantModule extends BaseRNBridge {
    public static final C1690e Companion = new C1690e();
    private static final boolean ENABLE_JOYGEM_DEVICE_VALIDATION = true;
    public static final String MODULE_NAME = "UGRNAIAssistantModule";
    private static final String TAG = "UGRNAIAssistantModule";
    private InterfaceC2117g0 aiChatCollectorJob;
    private final Set<Callback> authenticationCallbacks;
    private com.ugreen.rnmodule.ear.controller.r controller;
    private InterfaceC2117g0 recordingCollectorJob;
    private final Set<Callback> recordingErrorCallbacks;
    private InterfaceC2117g0 stopRecordingCollectorJob;
    private InterfaceC2117g0 summaryCollectorJob;
    private final Set<InterfaceC2117g0> timeoutJobs;
    private InterfaceC2117g0 translateCollectorJob;
    private InterfaceC2117g0 ttsCollectorJob;

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNAIAssistantModule$cancelSummary$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNAIAssistantModule$cancelSummary$1", f = "UGRNAIAssistantModule.kt", l = {DfuException.ERROR_OPCODE_RESPONSE_NOT_SUPPORTED}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ AiCancelSummaryParams $p;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AiCancelSummaryParams aiCancelSummaryParams, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$p = aiCancelSummaryParams;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return UGRNAIAssistantModule.this.new AnonymousClass1(this.$p, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objA;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                com.ugreen.rnmodule.ear.controller.r rVar = UGRNAIAssistantModule.this.controller;
                if (rVar != null) {
                    String recordId = this.$p.getRecordId();
                    String summaryTemplateId = this.$p.getSummaryTemplateId();
                    this.label = 1;
                    objA = rVar.a(recordId, summaryTemplateId, this);
                    if (objA == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return kotlin.m.f33901a;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            objA = ((Result) obj).getValue();
            Result.m707boximpl(objA);
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNAIAssistantModule$cancelTranslate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNAIAssistantModule$cancelTranslate$1", f = "UGRNAIAssistantModule.kt", l = {668}, m = "invokeSuspend")
    public static final class C16451 extends SuspendLambda implements Function2 {
        int label;

        public C16451(Continuation<? super C16451> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return UGRNAIAssistantModule.this.new C16451(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objB;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                com.ugreen.rnmodule.ear.controller.r rVar = UGRNAIAssistantModule.this.controller;
                if (rVar != null) {
                    this.label = 1;
                    objB = rVar.b(this);
                    if (objB == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return kotlin.m.f33901a;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            objB = ((Result) obj).getValue();
            Result.m707boximpl(objB);
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((C16451) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNAIAssistantModule$checkAIModelCodeValidity$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNAIAssistantModule$checkAIModelCodeValidity$1", f = "UGRNAIAssistantModule.kt", l = {155}, m = "invokeSuspend")
    public static final class C16461 extends SuspendLambda implements Function2 {
        final /* synthetic */ Promise $promise;
        final /* synthetic */ AiModelCodeValidityParams $request;
        int label;
        final /* synthetic */ UGRNAIAssistantModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16461(AiModelCodeValidityParams aiModelCodeValidityParams, Promise promise, UGRNAIAssistantModule uGRNAIAssistantModule, Continuation<? super C16461> continuation) {
            super(2, continuation);
            this.$request = aiModelCodeValidityParams;
            this.$promise = promise;
            this.this$0 = uGRNAIAssistantModule;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WritableMap invokeSuspend$lambda$0(kotlin.m mVar) {
            return null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new C16461(this.$request, this.$promise, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C16461 c16461;
            String str;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                int type = this.$request.getType();
                String languageCode = this.$request.getLanguageCode();
                UGRNAIAssistantModule$checkAIModelCodeValidity$1$code$1 uGRNAIAssistantModule$checkAIModelCodeValidity$1$code$1 = new UGRNAIAssistantModule$checkAIModelCodeValidity$1$code$1(this.this$0, this.$request, null);
                this.label = 1;
                c16461 = this;
                obj = C1685b.f29510a.a(type, languageCode, AbstractTrafficShapingHandler.DEFAULT_MAX_TIME, uGRNAIAssistantModule$checkAIModelCodeValidity$1$code$1, c16461);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                c16461 = this;
            }
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue == 0) {
                str = "checkAIModelCodeValidity ok";
            } else if (iIntValue != 510) {
                str = iIntValue != 522 ? "Tuya SDK language query failed" : "AI model code invalid";
            } else {
                str = "checkAIModelCodeValidity timeout";
            }
            c16461.$promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, iIntValue, str), new C1691f(0)));
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((C16461) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNAIAssistantModule$deleteByFilePath$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNAIAssistantModule$deleteByFilePath$1", f = "UGRNAIAssistantModule.kt", l = {}, m = "invokeSuspend")
    public static final class C16471 extends SuspendLambda implements Function2 {
        final /* synthetic */ DeleteFileParams $p;
        final /* synthetic */ Promise $promise;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16471(DeleteFileParams deleteFileParams, Promise promise, Continuation<? super C16471> continuation) {
            super(2, continuation);
            this.$p = deleteFileParams;
            this.$promise = promise;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WritableMap invokeSuspend$lambda$0(kotlin.m mVar) {
            return null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return UGRNAIAssistantModule.this.new C16471(this.$p, this.$promise, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Boolean boolValueOf;
            boolean zDelete;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            com.ugreen.rnmodule.ear.controller.r rVar = UGRNAIAssistantModule.this.controller;
            if (rVar != null) {
                String filePath = this.$p.getFilePath();
                kotlin.jvm.internal.h.g(filePath, "filePath");
                rVar.f29565a.getClass();
                if (filePath.length() == 0) {
                    zDelete = false;
                } else {
                    try {
                        zDelete = new File(filePath).delete();
                        com.ugreen.rnmodule.ear.ai.isolate.n.m("deleteFile path=" + filePath + ", deleted=" + zDelete);
                    } catch (Exception e10) {
                        com.ugreen.rnmodule.ear.ai.isolate.n.m("deleteFile error: " + e10.getMessage());
                        zDelete = false;
                    }
                }
                boolValueOf = Boolean.valueOf(zDelete);
            } else {
                boolValueOf = null;
            }
            this.$promise.resolve(EarMappersKt.toWritableMap(kotlin.jvm.internal.h.b(boolValueOf, Boolean.TRUE) ? new StandardResponse(null, 0, "deleteByFilePath ok") : new StandardResponse(null, -1, "deleteByFilePath failed"), new C1691f(1)));
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((C16471) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNAIAssistantModule$getDeviceAiUsageMonthly$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNAIAssistantModule$getDeviceAiUsageMonthly$1", f = "UGRNAIAssistantModule.kt", l = {231}, m = "invokeSuspend")
    public static final class C16481 extends SuspendLambda implements Function2 {
        final /* synthetic */ Promise $promise;
        final /* synthetic */ AiDeviceUsageMonthlyParams $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16481(AiDeviceUsageMonthlyParams aiDeviceUsageMonthlyParams, Promise promise, Continuation<? super C16481> continuation) {
            super(2, continuation);
            this.$request = aiDeviceUsageMonthlyParams;
            this.$promise = promise;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return UGRNAIAssistantModule.this.new C16481(this.$request, this.$promise, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x003b  */
        /* JADX WARN: Code duplicated, block: B:18:0x0068  */
        /* JADX WARN: Code duplicated, block: B:20:0x006c  */
        /* JADX WARN: Code duplicated, block: B:21:0x0074  */
        /* JADX WARN: Code duplicated, block: B:23:0x007a  */
        /* JADX WARN: Code duplicated, block: B:26:0x0081 A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:24:0x007b, B:26:0x0081, B:27:0x0086, B:28:0x0087, B:29:0x008c), top: B:44:0x007b }] */
        /* JADX WARN: Code duplicated, block: B:28:0x0087 A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:24:0x007b, B:26:0x0081, B:27:0x0086, B:28:0x0087, B:29:0x008c), top: B:44:0x007b }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object e10;
            boolean z10;
            WritableMap writableMapCreateMap;
            UGRNAIAssistantModule uGRNAIAssistantModule;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                com.ugreen.rnmodule.ear.controller.r rVar = UGRNAIAssistantModule.this.controller;
                if (rVar != null) {
                    int type = this.$request.getType();
                    String deviceUniqueCode = this.$request.getDeviceUniqueCode();
                    this.label = 1;
                    obj = rVar.f29565a.e(type, deviceUniqueCode, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    e10 = new com.ugreen.aiaudio.contract.E(new com.ugreen.aiaudio.contract.r("UGRNAIAssistantController not initialized"));
                }
                z10 = e10 instanceof com.ugreen.aiaudio.contract.F;
                UGRNAIAssistantModule.this.showLog("UGRNAIAssistantModule", "AI_RN_CATALOG usage success=" + z10);
                Promise promise = this.$promise;
                writableMapCreateMap = Arguments.createMap();
                uGRNAIAssistantModule = UGRNAIAssistantModule.this;
                if (!z10) {
                    try {
                        if (((com.ugreen.aiaudio.contract.F) e10).f26982a == null) {
                            throw new ClassCastException();
                        }
                        kotlin.jvm.internal.h.g(null, Constants.COLLATION_OPTION_USAGE);
                        throw null;
                    } catch (Throwable th) {
                        Object objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                        if (thM711exceptionOrNullimpl == null) {
                            if (objM708constructorimpl != null) {
                                throw new ClassCastException();
                            }
                            writableMapCreateMap.putInt(TmpConstant.PAYLOAD_CODE, 0);
                            writableMapCreateMap.putString("message", "getDeviceAiUsageMonthly ok");
                            Arguments.createMap();
                            throw null;
                        }
                        String message = thM711exceptionOrNullimpl.getMessage();
                        if (message == null) {
                            message = "Invalid AI usage response";
                        }
                        uGRNAIAssistantModule.putCatalogFailure(writableMapCreateMap, new C1464q(message));
                    }
                } else {
                    if (e10 instanceof com.ugreen.aiaudio.contract.E) {
                        throw new NoWhenBranchMatchedException();
                    }
                    uGRNAIAssistantModule.putCatalogFailure(writableMapCreateMap, ((com.ugreen.aiaudio.contract.E) e10).f26980a);
                }
                promise.resolve(writableMapCreateMap);
                return kotlin.m.f33901a;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            e10 = (com.ugreen.aiaudio.contract.G) obj;
            if (e10 == null) {
                e10 = new com.ugreen.aiaudio.contract.E(new com.ugreen.aiaudio.contract.r("UGRNAIAssistantController not initialized"));
            }
            z10 = e10 instanceof com.ugreen.aiaudio.contract.F;
            UGRNAIAssistantModule.this.showLog("UGRNAIAssistantModule", "AI_RN_CATALOG usage success=" + z10);
            Promise promise2 = this.$promise;
            writableMapCreateMap = Arguments.createMap();
            uGRNAIAssistantModule = UGRNAIAssistantModule.this;
            if (!z10) {
                if (((com.ugreen.aiaudio.contract.F) e10).f26982a == null) {
                    throw new ClassCastException();
                }
                kotlin.jvm.internal.h.g(null, Constants.COLLATION_OPTION_USAGE);
                throw null;
            }
            if (e10 instanceof com.ugreen.aiaudio.contract.E) {
                throw new NoWhenBranchMatchedException();
            }
            uGRNAIAssistantModule.putCatalogFailure(writableMapCreateMap, ((com.ugreen.aiaudio.contract.E) e10).f26980a);
            promise2.resolve(writableMapCreateMap);
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((C16481) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNAIAssistantModule$init$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNAIAssistantModule$init$1", f = "UGRNAIAssistantModule.kt", l = {336}, m = "invokeSuspend")
    public static final class C16491 extends SuspendLambda implements Function2 {
        final /* synthetic */ AiInitParams $p;
        final /* synthetic */ Promise $promise;
        final /* synthetic */ InterfaceC2117g0 $timeoutJob;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16491(AiInitParams aiInitParams, InterfaceC2117g0 interfaceC2117g0, Promise promise, Continuation<? super C16491> continuation) {
            super(2, continuation);
            this.$p = aiInitParams;
            this.$timeoutJob = interfaceC2117g0;
            this.$promise = promise;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WritableMap invokeSuspend$lambda$0(kotlin.m mVar) {
            return null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            C16491 c16491 = UGRNAIAssistantModule.this.new C16491(this.$p, this.$timeoutJob, this.$promise, continuation);
            c16491.L$0 = obj;
            return c16491;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0086  */
        /* JADX WARN: Code duplicated, block: B:23:0x0093  */
        /* JADX WARN: Code duplicated, block: B:26:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:27:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:29:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:30:0x00bc  */
        /* JADX WARN: Code duplicated, block: B:36:0x00d0  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Result resultM707boximpl;
            Object objC;
            Boolean boolValueOf;
            boolean zM715isSuccessimpl;
            String message;
            StandardResponse standardResponse;
            Throwable thM711exceptionOrNullimpl;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                UGRNAIAssistantModule.this.showLog("UGRNAIAssistantModule", "UGRNAIAssistantModule 开始初始化");
                com.ugreen.rnmodule.ear.controller.r rVar = UGRNAIAssistantModule.this.controller;
                if (rVar != null) {
                    String deviceUniqueCode = this.$p.getDeviceUniqueCode();
                    com.ugreen.rnmodule.ear.controller.r rVar2 = UGRNAIAssistantModule.this.controller;
                    if (rVar2 != null) {
                        rVar2.f29565a.getClass();
                        if (com.th3rdwave.safeareacontext.g.c == null) {
                            com.th3rdwave.safeareacontext.g.c = new com.ugreen.unisdk.h6magic.jl.operate.c(5, false);
                        }
                    }
                    Map mapJ = kotlin.collections.E.J();
                    ReactApplicationContext reactApplicationContext = UGRNAIAssistantModule.this.getReactApplicationContext();
                    kotlin.jvm.internal.h.f(reactApplicationContext, "access$getReactApplicationContext(...)");
                    this.label = 1;
                    objC = rVar.c(deviceUniqueCode, mapJ, reactApplicationContext, this);
                    if (objC == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    resultM707boximpl = null;
                }
                this.$timeoutJob.a(null);
                UGRNAIAssistantModule.this.timeoutJobs.remove(this.$timeoutJob);
                UGRNAIAssistantModule uGRNAIAssistantModule = UGRNAIAssistantModule.this;
                if (resultM707boximpl != null) {
                    boolValueOf = Boolean.valueOf(Result.m715isSuccessimpl(resultM707boximpl.getValue()));
                } else {
                    boolValueOf = null;
                }
                uGRNAIAssistantModule.showLog("UGRNAIAssistantModule", "UGRNAIAssistantModule 初始化结果: " + boolValueOf);
                if (resultM707boximpl != null) {
                    zM715isSuccessimpl = Result.m715isSuccessimpl(resultM707boximpl.getValue());
                } else {
                    zM715isSuccessimpl = false;
                }
                if (zM715isSuccessimpl) {
                    standardResponse = new StandardResponse(null, 0, "UGRNAIAssistantModule init ok");
                } else {
                    if (resultM707boximpl != null || (thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(resultM707boximpl.getValue())) == null || (message = thM711exceptionOrNullimpl.getMessage()) == null) {
                        message = "UGRNAIAssistantModule init failed";
                    }
                    standardResponse = new StandardResponse(null, -1, message);
                }
                this.$promise.resolve(EarMappersKt.toWritableMap(standardResponse, new C1691f(2)));
                return kotlin.m.f33901a;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            objC = ((Result) obj).getValue();
            resultM707boximpl = Result.m707boximpl(objC);
            this.$timeoutJob.a(null);
            UGRNAIAssistantModule.this.timeoutJobs.remove(this.$timeoutJob);
            UGRNAIAssistantModule uGRNAIAssistantModule2 = UGRNAIAssistantModule.this;
            if (resultM707boximpl != null) {
                boolValueOf = Boolean.valueOf(Result.m715isSuccessimpl(resultM707boximpl.getValue()));
            } else {
                boolValueOf = null;
            }
            uGRNAIAssistantModule2.showLog("UGRNAIAssistantModule", "UGRNAIAssistantModule 初始化结果: " + boolValueOf);
            if (resultM707boximpl != null) {
                zM715isSuccessimpl = Result.m715isSuccessimpl(resultM707boximpl.getValue());
            } else {
                zM715isSuccessimpl = false;
            }
            if (zM715isSuccessimpl) {
                standardResponse = new StandardResponse(null, 0, "UGRNAIAssistantModule init ok");
            } else {
                if (resultM707boximpl != null) {
                    message = "UGRNAIAssistantModule init failed";
                } else {
                    message = "UGRNAIAssistantModule init failed";
                }
                standardResponse = new StandardResponse(null, -1, message);
            }
            this.$promise.resolve(EarMappersKt.toWritableMap(standardResponse, new C1691f(2)));
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((C16491) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNAIAssistantModule$onModuleCleanup$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNAIAssistantModule$onModuleCleanup$2", f = "UGRNAIAssistantModule.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ com.ugreen.rnmodule.ear.controller.r $controllerToRelease;
        int label;
        final /* synthetic */ UGRNAIAssistantModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(com.ugreen.rnmodule.ear.controller.r rVar, UGRNAIAssistantModule uGRNAIAssistantModule, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$controllerToRelease = rVar;
            this.this$0 = uGRNAIAssistantModule;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$controllerToRelease, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            try {
                com.ugreen.rnmodule.ear.ai.isolate.n nVar = this.$controllerToRelease.f29565a;
                nVar.getClass();
                if (com.th3rdwave.safeareacontext.g.c == null) {
                    com.th3rdwave.safeareacontext.g.c = new com.ugreen.unisdk.h6magic.jl.operate.c(5, false);
                }
                com.ugreen.unisdk.h6magic.jl.operate.c cVar = com.th3rdwave.safeareacontext.g.c;
                if (cVar != null) {
                    cVar.f29911d = null;
                }
                x0 x0Var = nVar.c;
                if (x0Var != null) {
                    x0Var.a(null);
                }
                nVar.c = null;
                com.ugreen.aiisolate.c cVar2 = kotlin.reflect.full.a.f33916a;
                if (cVar2 != null) {
                    cVar2.h();
                }
            } catch (Exception e10) {
                this.this$0.showLog("UGRNAIAssistantModule", "UGRNAIAssistantModule controller release failed: " + e10.getMessage());
            }
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNAIAssistantModule$pauseRecording$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNAIAssistantModule$pauseRecording$1", f = "UGRNAIAssistantModule.kt", l = {619}, m = "invokeSuspend")
    public static final class C16501 extends SuspendLambda implements Function2 {
        final /* synthetic */ Promise $promise;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16501(Promise promise, Continuation<? super C16501> continuation) {
            super(2, continuation);
            this.$promise = promise;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WritableMap invokeSuspend$lambda$0(kotlin.m mVar) {
            return null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return UGRNAIAssistantModule.this.new C16501(this.$promise, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM708constructorimpl;
            String message;
            StandardResponse standardResponse;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                com.ugreen.rnmodule.ear.controller.r rVar = UGRNAIAssistantModule.this.controller;
                if (rVar != null) {
                    this.label = 1;
                    objM708constructorimpl = rVar.d(this);
                    if (objM708constructorimpl == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(new IllegalStateException("UGRNAIAssistantController not initialized")));
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                objM708constructorimpl = ((Result) obj).getValue();
            }
            if (Result.m715isSuccessimpl(objM708constructorimpl)) {
                standardResponse = new StandardResponse(null, 0, "pauseRecording ok");
            } else {
                Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                if (thM711exceptionOrNullimpl == null || (message = thM711exceptionOrNullimpl.getMessage()) == null) {
                    message = "pauseRecording failed";
                }
                standardResponse = new StandardResponse(null, -1, message);
            }
            this.$promise.resolve(EarMappersKt.toWritableMap(standardResponse, new C1691f(3)));
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((C16501) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNAIAssistantModule$queryLanguageList$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNAIAssistantModule$queryLanguageList$1", f = "UGRNAIAssistantModule.kt", l = {82}, m = "invokeSuspend")
    public static final class C16511 extends SuspendLambda implements Function2 {
        final /* synthetic */ Promise $promise;
        final /* synthetic */ AiLanguageListParams $request;
        Object L$0;
        int label;
        final /* synthetic */ UGRNAIAssistantModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16511(AiLanguageListParams aiLanguageListParams, UGRNAIAssistantModule uGRNAIAssistantModule, Promise promise, Continuation<? super C16511> continuation) {
            super(2, continuation);
            this.$request = aiLanguageListParams;
            this.this$0 = uGRNAIAssistantModule;
            this.$promise = promise;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return new C16511(this.$request, this.this$0, this.$promise, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:102:0x0242  */
        /* JADX WARN: Code duplicated, block: B:105:0x025a  */
        /* JADX WARN: Code duplicated, block: B:107:0x025e  */
        /* JADX WARN: Code duplicated, block: B:110:0x026b  */
        /* JADX WARN: Code duplicated, block: B:114:0x0277  */
        /* JADX WARN: Code duplicated, block: B:118:0x024b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:25:0x006f  */
        /* JADX WARN: Code duplicated, block: B:27:0x0073  */
        /* JADX WARN: Code duplicated, block: B:29:0x008d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:30:0x008e  */
        /* JADX WARN: Code duplicated, block: B:94:0x01f1  */
        /* JADX WARN: Code duplicated, block: B:97:0x0216  */
        /* JADX WARN: Code duplicated, block: B:99:0x0239  */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i3;
            com.ugreen.aiaudio.contract.G f10;
            Object objQ;
            com.ugreen.aiaudio.contract.G g3;
            boolean z10;
            WritableMap writableMapCreateMap;
            UGRNAIAssistantModule uGRNAIAssistantModule;
            WritableArray writableArrayCreateArray;
            WritableMap writableMapCreateMap2;
            String str;
            Integer num;
            Object next;
            com.ugreen.aiaudio.contract.E e10;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                kotlin.f.b(obj);
                int type = this.$request.getType();
                int aiFunction = this.$request.getAiFunction();
                if (type == 0) {
                    i3 = 4;
                } else {
                    if (type != 1 && type != 2) {
                        if (type != 3) {
                            f10 = new com.ugreen.aiaudio.contract.E(new C1464q(p167n.B.b(type, "Unknown AI service type: ")));
                        } else {
                            i3 = 5;
                        }
                        if (!(f10 instanceof com.ugreen.aiaudio.contract.E)) {
                            if (f10 instanceof com.ugreen.aiaudio.contract.F) {
                                throw new NoWhenBranchMatchedException();
                            }
                            C1684a c1684a = (C1684a) ((com.ugreen.aiaudio.contract.F) f10).f26982a;
                            int i11 = c1684a.f29439a;
                            Integer num2 = new Integer(c1684a.f29440b);
                            this.L$0 = f10;
                            this.label = 1;
                            objQ = com.ugreen.net.b.q(i11, num2, this);
                            if (objQ == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            g3 = f10;
                            obj = objQ;
                        }
                        z10 = f10 instanceof com.ugreen.aiaudio.contract.F;
                        this.this$0.showLog("UGRNAIAssistantModule", "AI_RN_CATALOG language success=" + z10);
                        Promise promise = this.$promise;
                        writableMapCreateMap = Arguments.createMap();
                        uGRNAIAssistantModule = this.this$0;
                        if (z10) {
                            writableMapCreateMap.putInt(TmpConstant.PAYLOAD_CODE, 0);
                            writableMapCreateMap.putString("message", "queryLanguageList ok");
                            WritableMap writableMapCreateMap3 = Arguments.createMap();
                            writableArrayCreateArray = Arguments.createArray();
                            for (C1477x c1477x : (Iterable) ((com.ugreen.aiaudio.contract.F) f10).f26982a) {
                                writableMapCreateMap2 = Arguments.createMap();
                                writableMapCreateMap2.putString("platformLanguageCode", c1477x.f27105a);
                                writableMapCreateMap2.putString("languageCode", c1477x.f27106b);
                                writableMapCreateMap2.putString("languageName", c1477x.c);
                                str = c1477x.f27107d;
                                if (str != null) {
                                    writableMapCreateMap2.putString("nativeLanguageName", str);
                                }
                                num = c1477x.f27108e;
                                if (num != null) {
                                    writableMapCreateMap2.putInt(Constants.SORT, num.intValue());
                                }
                                writableArrayCreateArray.pushMap(writableMapCreateMap2);
                            }
                            writableMapCreateMap3.putArray("list", writableArrayCreateArray);
                            writableMapCreateMap.putMap("data", writableMapCreateMap3);
                        } else {
                            if (!(f10 instanceof com.ugreen.aiaudio.contract.E)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            uGRNAIAssistantModule.putCatalogFailure(writableMapCreateMap, ((com.ugreen.aiaudio.contract.E) f10).f26980a);
                        }
                        promise.resolve(writableMapCreateMap);
                        return kotlin.m.f33901a;
                    }
                    i3 = 2;
                }
                f10 = (aiFunction == 1 || aiFunction == 2 || aiFunction == 3) ? new com.ugreen.aiaudio.contract.F(new C1684a(i3, aiFunction + 1)) : new com.ugreen.aiaudio.contract.E(new C1464q("Unknown AI language function"));
                if (!(f10 instanceof com.ugreen.aiaudio.contract.E)) {
                    if (f10 instanceof com.ugreen.aiaudio.contract.F) {
                        throw new NoWhenBranchMatchedException();
                    }
                    C1684a c1684a2 = (C1684a) ((com.ugreen.aiaudio.contract.F) f10).f26982a;
                    int i12 = c1684a2.f29439a;
                    Integer num3 = new Integer(c1684a2.f29440b);
                    this.L$0 = f10;
                    this.label = 1;
                    objQ = com.ugreen.net.b.q(i12, num3, this);
                    if (objQ == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    g3 = f10;
                    obj = objQ;
                }
                z10 = f10 instanceof com.ugreen.aiaudio.contract.F;
                this.this$0.showLog("UGRNAIAssistantModule", "AI_RN_CATALOG language success=" + z10);
                Promise promise2 = this.$promise;
                writableMapCreateMap = Arguments.createMap();
                uGRNAIAssistantModule = this.this$0;
                if (z10) {
                    writableMapCreateMap.putInt(TmpConstant.PAYLOAD_CODE, 0);
                    writableMapCreateMap.putString("message", "queryLanguageList ok");
                    WritableMap writableMapCreateMap4 = Arguments.createMap();
                    writableArrayCreateArray = Arguments.createArray();
                    while (r12.hasNext()) {
                        writableMapCreateMap2 = Arguments.createMap();
                        writableMapCreateMap2.putString("platformLanguageCode", c1477x.f27105a);
                        writableMapCreateMap2.putString("languageCode", c1477x.f27106b);
                        writableMapCreateMap2.putString("languageName", c1477x.c);
                        str = c1477x.f27107d;
                        if (str != null) {
                            writableMapCreateMap2.putString("nativeLanguageName", str);
                        }
                        num = c1477x.f27108e;
                        if (num != null) {
                            writableMapCreateMap2.putInt(Constants.SORT, num.intValue());
                        }
                        writableArrayCreateArray.pushMap(writableMapCreateMap2);
                    }
                    writableMapCreateMap4.putArray("list", writableArrayCreateArray);
                    writableMapCreateMap.putMap("data", writableMapCreateMap4);
                } else {
                    if (!(f10 instanceof com.ugreen.aiaudio.contract.E)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    uGRNAIAssistantModule.putCatalogFailure(writableMapCreateMap, ((com.ugreen.aiaudio.contract.E) f10).f26980a);
                }
                promise2.resolve(writableMapCreateMap);
                return kotlin.m.f33901a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g3 = (com.ugreen.aiaudio.contract.G) this.L$0;
            kotlin.f.b(obj);
            HttpResult httpResult = (HttpResult) obj;
            if (httpResult instanceof HttpResult.Error) {
                f10 = new com.ugreen.aiaudio.contract.E(new C1471u("NETWORK", "Language mapping request failed"));
            } else {
                if (!(httpResult instanceof HttpResult.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                BaseResponse baseResponse = (BaseResponse) ((HttpResult.Success) httpResult).getData();
                List list = (List) baseResponse.getData();
                if (baseResponse.getCode() == 100000) {
                    if (list != null) {
                        int i13 = ((C1684a) ((com.ugreen.aiaudio.contract.F) g3).f26982a).f29440b;
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            Integer aiFunction2 = ((AiLanguageMappingGroupData) next).getAiFunction();
                            if (aiFunction2 != null && aiFunction2.intValue() == i13) {
                                break;
                            }
                        }
                        AiLanguageMappingGroupData aiLanguageMappingGroupData = (AiLanguageMappingGroupData) next;
                        if (aiLanguageMappingGroupData != null) {
                            List<AiLanguageMappingData> languageMappingList = aiLanguageMappingGroupData.getLanguageMappingList();
                            if (languageMappingList != null) {
                                ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(languageMappingList));
                                Iterator<T> it2 = languageMappingList.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        f10 = new com.ugreen.aiaudio.contract.F(arrayList);
                                        break;
                                    }
                                    AiLanguageMappingData aiLanguageMappingData = (AiLanguageMappingData) it2.next();
                                    String languageCode = aiLanguageMappingData.getLanguageCode();
                                    if (languageCode == null) {
                                        languageCode = "";
                                    }
                                    String string = kotlin.text.q.l1(languageCode).toString();
                                    String platformLanguageCode = aiLanguageMappingData.getPlatformLanguageCode();
                                    if (platformLanguageCode == null) {
                                        platformLanguageCode = "";
                                    }
                                    String string2 = kotlin.text.q.l1(platformLanguageCode).toString();
                                    String languageName = aiLanguageMappingData.getLanguageName();
                                    if (languageName == null) {
                                        languageName = "";
                                    }
                                    String string3 = kotlin.text.q.l1(languageName).toString();
                                    String nativeLanguageName = aiLanguageMappingData.getNativeLanguageName();
                                    String string4 = kotlin.text.q.l1(nativeLanguageName != null ? nativeLanguageName : "").toString();
                                    if (string.length() == 0 || string2.length() == 0 || string3.length() == 0 || string4.length() == 0) {
                                        e10 = new com.ugreen.aiaudio.contract.E(new C1471u("INVALID_LANGUAGE_MAPPING_RESPONSE", "Language mapping response is invalid: language_field_missing"));
                                    } else {
                                        arrayList.add(new C1477x(string2, string, string3, string4, null));
                                    }
                                }
                            } else {
                                e10 = new com.ugreen.aiaudio.contract.E(new C1471u("INVALID_LANGUAGE_MAPPING_RESPONSE", "Language mapping response is invalid: language_list_missing"));
                            }
                        } else {
                            e10 = new com.ugreen.aiaudio.contract.E(new C1471u("INVALID_LANGUAGE_MAPPING_RESPONSE", "Language mapping response is invalid: function_group_missing"));
                        }
                    } else {
                        e10 = new com.ugreen.aiaudio.contract.E(new C1471u("INVALID_LANGUAGE_MAPPING_RESPONSE", "Language mapping response is invalid: data_missing"));
                    }
                    f10 = e10;
                    break;
                }
                String strValueOf = String.valueOf(baseResponse.getCode());
                String msg = baseResponse.getMsg();
                if (kotlin.text.q.N0(msg)) {
                    msg = "Language mapping query failed";
                }
                f10 = new com.ugreen.aiaudio.contract.E(new C1471u(strValueOf, msg));
            }
            z10 = f10 instanceof com.ugreen.aiaudio.contract.F;
            this.this$0.showLog("UGRNAIAssistantModule", "AI_RN_CATALOG language success=" + z10);
            Promise promise3 = this.$promise;
            writableMapCreateMap = Arguments.createMap();
            uGRNAIAssistantModule = this.this$0;
            if (z10) {
                writableMapCreateMap.putInt(TmpConstant.PAYLOAD_CODE, 0);
                writableMapCreateMap.putString("message", "queryLanguageList ok");
                WritableMap writableMapCreateMap5 = Arguments.createMap();
                writableArrayCreateArray = Arguments.createArray();
                while (r12.hasNext()) {
                    writableMapCreateMap2 = Arguments.createMap();
                    writableMapCreateMap2.putString("platformLanguageCode", c1477x.f27105a);
                    writableMapCreateMap2.putString("languageCode", c1477x.f27106b);
                    writableMapCreateMap2.putString("languageName", c1477x.c);
                    str = c1477x.f27107d;
                    if (str != null) {
                        writableMapCreateMap2.putString("nativeLanguageName", str);
                    }
                    num = c1477x.f27108e;
                    if (num != null) {
                        writableMapCreateMap2.putInt(Constants.SORT, num.intValue());
                    }
                    writableArrayCreateArray.pushMap(writableMapCreateMap2);
                }
                writableMapCreateMap5.putArray("list", writableArrayCreateArray);
                writableMapCreateMap.putMap("data", writableMapCreateMap5);
            } else {
                if (!(f10 instanceof com.ugreen.aiaudio.contract.E)) {
                    throw new NoWhenBranchMatchedException();
                }
                uGRNAIAssistantModule.putCatalogFailure(writableMapCreateMap, ((com.ugreen.aiaudio.contract.E) f10).f26980a);
            }
            promise3.resolve(writableMapCreateMap);
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((C16511) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNAIAssistantModule$querySummaryTemplatesList$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNAIAssistantModule$querySummaryTemplatesList$1", f = "UGRNAIAssistantModule.kt", l = {Opcodes.INVOKESTATIC}, m = "invokeSuspend")
    public static final class C16521 extends SuspendLambda implements Function2 {
        final /* synthetic */ Promise $promise;
        final /* synthetic */ AiSummaryTemplateListParams $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16521(AiSummaryTemplateListParams aiSummaryTemplateListParams, Promise promise, Continuation<? super C16521> continuation) {
            super(2, continuation);
            this.$request = aiSummaryTemplateListParams;
            this.$promise = promise;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return UGRNAIAssistantModule.this.new C16521(this.$request, this.$promise, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x003f  */
        /* JADX WARN: Code duplicated, block: B:18:0x006c  */
        /* JADX WARN: Code duplicated, block: B:21:0x009b  */
        /* JADX WARN: Code duplicated, block: B:23:0x00a3  */
        /* JADX WARN: Code duplicated, block: B:26:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:28:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:29:0x00be  */
        /* JADX WARN: Code duplicated, block: B:30:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:31:0x00c4  */
        /* JADX WARN: Code duplicated, block: B:34:0x00dd  */
        /* JADX WARN: Code duplicated, block: B:36:0x00ef  */
        /* JADX WARN: Code duplicated, block: B:44:0x012f  */
        /* JADX WARN: Code duplicated, block: B:47:0x0157  */
        /* JADX WARN: Code duplicated, block: B:50:0x0192 A[LOOP:4: B:48:0x018c->B:50:0x0192, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:54:0x01c3  */
        /* JADX WARN: Code duplicated, block: B:56:0x01c7  */
        /* JADX WARN: Code duplicated, block: B:59:0x01d4  */
        /* JADX WARN: Code duplicated, block: B:62:0x0120 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:65:0x00f1 A[SYNTHETIC] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objJ;
            Object e10;
            boolean z10;
            WritableMap writableMapCreateMap;
            UGRNAIAssistantModule uGRNAIAssistantModule;
            int i3;
            WritableArray writableArrayCreateArray;
            ArrayList<com.ugreen.rnmodule.ear.ai.isolate.i> arrayList;
            WritableArray writableArrayCreateArray2;
            WritableArray writableArrayCreateArray3;
            Iterator it;
            int i10;
            String nodeCode;
            ArrayList arrayList2;
            String str;
            String str2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = this.label;
            if (i11 == 0) {
                kotlin.f.b(obj);
                com.ugreen.rnmodule.ear.controller.r rVar = UGRNAIAssistantModule.this.controller;
                if (rVar != null) {
                    int type = this.$request.getType();
                    String productSerialNo = this.$request.getProductSerialNo();
                    this.label = 1;
                    objJ = rVar.f29565a.j(type, productSerialNo, this);
                    if (objJ == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    e10 = new com.ugreen.aiaudio.contract.E(new com.ugreen.aiaudio.contract.r("UGRNAIAssistantController not initialized"));
                }
                z10 = e10 instanceof com.ugreen.aiaudio.contract.F;
                UGRNAIAssistantModule.this.showLog("UGRNAIAssistantModule", "AI_RN_CATALOG templates success=" + z10);
                Promise promise = this.$promise;
                writableMapCreateMap = Arguments.createMap();
                uGRNAIAssistantModule = UGRNAIAssistantModule.this;
                if (z10) {
                    i3 = 0;
                    writableMapCreateMap.putInt(TmpConstant.PAYLOAD_CODE, 0);
                    writableMapCreateMap.putString("message", "querySummaryTemplatesList ok");
                    writableArrayCreateArray = Arguments.createArray();
                    List list = (List) ((com.ugreen.aiaudio.contract.F) e10).f26982a;
                    kotlin.jvm.internal.h.g(list, "<this>");
                    arrayList = new ArrayList(kotlin.collections.u.h0(list));
                    for (Object obj2 : list) {
                        i10 = i3 + 1;
                        if (i3 >= 0) {
                            kotlin.collections.t.g0();
                            throw null;
                        }
                        com.ugreen.aiaudio.contract.J j = (com.ugreen.aiaudio.contract.J) obj2;
                        nodeCode = j.f26991a;
                        kotlin.jvm.internal.h.g(nodeCode, "nodeCode");
                        switch (nodeCode.hashCode()) {
                            case -1717797573:
                                str2 = "content_interview";
                                break;
                            case -1607568469:
                                str2 = "industry_expert";
                                break;
                            case -409534901:
                                str2 = "universal";
                                break;
                            case 989204668:
                                str2 = "recommend";
                                break;
                            default:
                                String str3 = j.f26992b;
                                int i12 = j.f26993d;
                                List<com.ugreen.aiaudio.contract.K> list2 = j.c;
                                arrayList2 = new ArrayList(kotlin.collections.u.h0(list2));
                                for (com.ugreen.aiaudio.contract.K k : list2) {
                                    String str4 = k.f26999a;
                                    String str5 = k.c;
                                    str = k.f27002e;
                                    if (kotlin.text.q.N0(str)) {
                                        str = "";
                                    }
                                    arrayList2.add(new com.ugreen.rnmodule.ear.ai.isolate.j(str4, str5, str, k.f27003f, k.f27001d, k.f27004g, k.f27005h.intValue(), k.f27000b));
                                }
                                arrayList.add(new com.ugreen.rnmodule.ear.ai.isolate.i(i12, str3, arrayList2));
                                i3 = i10;
                                break;
                        }
                        nodeCode.equals(str2);
                        String str6 = j.f26992b;
                        int i13 = j.f26993d;
                        List<com.ugreen.aiaudio.contract.K> list3 = j.c;
                        arrayList2 = new ArrayList(kotlin.collections.u.h0(list3));
                        while (r7.hasNext()) {
                            String str7 = k.f26999a;
                            String str8 = k.c;
                            str = k.f27002e;
                            if (kotlin.text.q.N0(str)) {
                                str = "";
                            }
                            arrayList2.add(new com.ugreen.rnmodule.ear.ai.isolate.j(str7, str8, str, k.f27003f, k.f27001d, k.f27004g, k.f27005h.intValue(), k.f27000b));
                        }
                        arrayList.add(new com.ugreen.rnmodule.ear.ai.isolate.i(i13, str6, arrayList2));
                        i3 = i10;
                    }
                    for (com.ugreen.rnmodule.ear.ai.isolate.i iVar : arrayList) {
                        WritableMap writableMapCreateMap2 = Arguments.createMap();
                        writableMapCreateMap2.putString("name", iVar.f29476a);
                        writableMapCreateMap2.putInt("type", iVar.f29477b);
                        writableArrayCreateArray2 = Arguments.createArray();
                        for (com.ugreen.rnmodule.ear.ai.isolate.j jVar : iVar.c) {
                            WritableMap writableMapCreateMap3 = Arguments.createMap();
                            writableMapCreateMap3.putString("id", jVar.f29478a);
                            writableMapCreateMap3.putString("title", jVar.f29479b);
                            writableMapCreateMap3.putString("content", jVar.c);
                            writableMapCreateMap3.putInt("type", jVar.f29480d);
                            writableMapCreateMap3.putInt(Constants.SORT, jVar.f29481e);
                            writableArrayCreateArray3 = Arguments.createArray();
                            it = jVar.f29482f.iterator();
                            while (it.hasNext()) {
                                writableArrayCreateArray3.pushString((String) it.next());
                            }
                            writableMapCreateMap3.putArray("keywords", writableArrayCreateArray3);
                            writableMapCreateMap3.putInt("categoryId", jVar.f29483g);
                            writableMapCreateMap3.putString("templateCode", jVar.f29484h);
                            writableArrayCreateArray2.pushMap(writableMapCreateMap3);
                        }
                        writableMapCreateMap2.putArray("templates", writableArrayCreateArray2);
                        writableArrayCreateArray.pushMap(writableMapCreateMap2);
                    }
                    writableMapCreateMap.putArray("data", writableArrayCreateArray);
                } else {
                    if (e10 instanceof com.ugreen.aiaudio.contract.E) {
                        throw new NoWhenBranchMatchedException();
                    }
                    uGRNAIAssistantModule.putCatalogFailure(writableMapCreateMap, ((com.ugreen.aiaudio.contract.E) e10).f26980a);
                }
                promise.resolve(writableMapCreateMap);
                return kotlin.m.f33901a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            objJ = obj;
            e10 = (com.ugreen.aiaudio.contract.G) objJ;
            if (e10 == null) {
                e10 = new com.ugreen.aiaudio.contract.E(new com.ugreen.aiaudio.contract.r("UGRNAIAssistantController not initialized"));
            }
            z10 = e10 instanceof com.ugreen.aiaudio.contract.F;
            UGRNAIAssistantModule.this.showLog("UGRNAIAssistantModule", "AI_RN_CATALOG templates success=" + z10);
            Promise promise2 = this.$promise;
            writableMapCreateMap = Arguments.createMap();
            uGRNAIAssistantModule = UGRNAIAssistantModule.this;
            if (z10) {
                i3 = 0;
                writableMapCreateMap.putInt(TmpConstant.PAYLOAD_CODE, 0);
                writableMapCreateMap.putString("message", "querySummaryTemplatesList ok");
                writableArrayCreateArray = Arguments.createArray();
                List list4 = (List) ((com.ugreen.aiaudio.contract.F) e10).f26982a;
                kotlin.jvm.internal.h.g(list4, "<this>");
                arrayList = new ArrayList(kotlin.collections.u.h0(list4));
                while (r2.hasNext()) {
                    i10 = i3 + 1;
                    if (i3 >= 0) {
                        kotlin.collections.t.g0();
                        throw null;
                    }
                    com.ugreen.aiaudio.contract.J j2 = (com.ugreen.aiaudio.contract.J) obj2;
                    nodeCode = j2.f26991a;
                    kotlin.jvm.internal.h.g(nodeCode, "nodeCode");
                    switch (nodeCode.hashCode()) {
                        case -1717797573:
                            str2 = "content_interview";
                            break;
                        case -1607568469:
                            str2 = "industry_expert";
                            break;
                        case -409534901:
                            str2 = "universal";
                            break;
                        case 989204668:
                            str2 = "recommend";
                            break;
                        default:
                            String str9 = j2.f26992b;
                            int i14 = j2.f26993d;
                            List<com.ugreen.aiaudio.contract.K> list5 = j2.c;
                            arrayList2 = new ArrayList(kotlin.collections.u.h0(list5));
                            while (r7.hasNext()) {
                                String str10 = k.f26999a;
                                String str11 = k.c;
                                str = k.f27002e;
                                if (kotlin.text.q.N0(str)) {
                                    str = "";
                                }
                                arrayList2.add(new com.ugreen.rnmodule.ear.ai.isolate.j(str10, str11, str, k.f27003f, k.f27001d, k.f27004g, k.f27005h.intValue(), k.f27000b));
                            }
                            arrayList.add(new com.ugreen.rnmodule.ear.ai.isolate.i(i14, str9, arrayList2));
                            i3 = i10;
                            break;
                    }
                    nodeCode.equals(str2);
                    String str12 = j2.f26992b;
                    int i15 = j2.f26993d;
                    List<com.ugreen.aiaudio.contract.K> list6 = j2.c;
                    arrayList2 = new ArrayList(kotlin.collections.u.h0(list6));
                    while (r7.hasNext()) {
                        String str13 = k.f26999a;
                        String str14 = k.c;
                        str = k.f27002e;
                        if (kotlin.text.q.N0(str)) {
                            str = "";
                        }
                        arrayList2.add(new com.ugreen.rnmodule.ear.ai.isolate.j(str13, str14, str, k.f27003f, k.f27001d, k.f27004g, k.f27005h.intValue(), k.f27000b));
                    }
                    arrayList.add(new com.ugreen.rnmodule.ear.ai.isolate.i(i15, str12, arrayList2));
                    i3 = i10;
                }
                while (r0.hasNext()) {
                    WritableMap writableMapCreateMap4 = Arguments.createMap();
                    writableMapCreateMap4.putString("name", iVar.f29476a);
                    writableMapCreateMap4.putInt("type", iVar.f29477b);
                    writableArrayCreateArray2 = Arguments.createArray();
                    while (r2.hasNext()) {
                        WritableMap writableMapCreateMap5 = Arguments.createMap();
                        writableMapCreateMap5.putString("id", jVar.f29478a);
                        writableMapCreateMap5.putString("title", jVar.f29479b);
                        writableMapCreateMap5.putString("content", jVar.c);
                        writableMapCreateMap5.putInt("type", jVar.f29480d);
                        writableMapCreateMap5.putInt(Constants.SORT, jVar.f29481e);
                        writableArrayCreateArray3 = Arguments.createArray();
                        it = jVar.f29482f.iterator();
                        while (it.hasNext()) {
                            writableArrayCreateArray3.pushString((String) it.next());
                        }
                        writableMapCreateMap5.putArray("keywords", writableArrayCreateArray3);
                        writableMapCreateMap5.putInt("categoryId", jVar.f29483g);
                        writableMapCreateMap5.putString("templateCode", jVar.f29484h);
                        writableArrayCreateArray2.pushMap(writableMapCreateMap5);
                    }
                    writableMapCreateMap4.putArray("templates", writableArrayCreateArray2);
                    writableArrayCreateArray.pushMap(writableMapCreateMap4);
                }
                writableMapCreateMap.putArray("data", writableArrayCreateArray);
            } else {
                if (e10 instanceof com.ugreen.aiaudio.contract.E) {
                    throw new NoWhenBranchMatchedException();
                }
                uGRNAIAssistantModule.putCatalogFailure(writableMapCreateMap, ((com.ugreen.aiaudio.contract.E) e10).f26980a);
            }
            promise2.resolve(writableMapCreateMap);
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((C16521) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNAIAssistantModule$resumeRecording$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNAIAssistantModule$resumeRecording$1", f = "UGRNAIAssistantModule.kt", l = {636}, m = "invokeSuspend")
    public static final class C16531 extends SuspendLambda implements Function2 {
        final /* synthetic */ Promise $promise;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16531(Promise promise, Continuation<? super C16531> continuation) {
            super(2, continuation);
            this.$promise = promise;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WritableMap invokeSuspend$lambda$0(kotlin.m mVar) {
            return null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return UGRNAIAssistantModule.this.new C16531(this.$promise, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM708constructorimpl;
            String message;
            StandardResponse standardResponse;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                com.ugreen.rnmodule.ear.controller.r rVar = UGRNAIAssistantModule.this.controller;
                if (rVar != null) {
                    this.label = 1;
                    objM708constructorimpl = rVar.e(this);
                    if (objM708constructorimpl == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(new IllegalStateException("UGRNAIAssistantController not initialized")));
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                objM708constructorimpl = ((Result) obj).getValue();
            }
            if (Result.m715isSuccessimpl(objM708constructorimpl)) {
                standardResponse = new StandardResponse(null, 0, "resumeRecording ok");
            } else {
                Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                if (thM711exceptionOrNullimpl == null || (message = thM711exceptionOrNullimpl.getMessage()) == null) {
                    message = "resumeRecording failed";
                }
                standardResponse = new StandardResponse(null, -1, message);
            }
            this.$promise.resolve(EarMappersKt.toWritableMap(standardResponse, new C1691f(4)));
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((C16531) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNAIAssistantModule$startAIChat$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNAIAssistantModule$startAIChat$1", f = "UGRNAIAssistantModule.kt", l = {458}, m = "invokeSuspend")
    public static final class C16541 extends SuspendLambda implements Function2 {
        int label;

        public C16541(Continuation<? super C16541> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return UGRNAIAssistantModule.this.new C16541(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            L0 l3;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                com.ugreen.rnmodule.ear.controller.r rVar = UGRNAIAssistantModule.this.controller;
                if (rVar == null || (l3 = rVar.f29565a.f29490b) == null) {
                    return kotlin.m.f33901a;
                }
                C1693h c1693h = new C1693h(UGRNAIAssistantModule.this);
                this.label = 1;
                if (L0.l(l3, c1693h, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((C16541) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNAIAssistantModule$startAuthentication$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNAIAssistantModule$startAuthentication$1", f = "UGRNAIAssistantModule.kt", l = {358}, m = "invokeSuspend")
    public static final class C16551 extends SuspendLambda implements Function2 {
        int label;

        public C16551(Continuation<? super C16551> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return UGRNAIAssistantModule.this.new C16551(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            kotlin.m mVar = kotlin.m.f33901a;
            if (i3 != 0) {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                return mVar;
            }
            kotlin.f.b(obj);
            com.ugreen.rnmodule.ear.controller.r rVar = UGRNAIAssistantModule.this.controller;
            if (rVar != null) {
                DeviceEventManagerModule.RCTDeviceEventEmitter eventEmitter = UGRNAIAssistantModule.this.getEventEmitter();
                this.label = 1;
                Object objO = rVar.f29565a.o(eventEmitter, this);
                if (objO != coroutineSingletons) {
                    objO = mVar;
                }
                if (objO == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return mVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((C16551) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNAIAssistantModule$startRecording$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNAIAssistantModule$startRecording$1", f = "UGRNAIAssistantModule.kt", l = {371}, m = "invokeSuspend")
    public static final class C16561 extends SuspendLambda implements Function2 {
        int label;

        public C16561(Continuation<? super C16561> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return UGRNAIAssistantModule.this.new C16561(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            L0 l3;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                com.ugreen.rnmodule.ear.controller.r rVar = UGRNAIAssistantModule.this.controller;
                if (rVar == null || (l3 = rVar.f29565a.f29490b) == null) {
                    return kotlin.m.f33901a;
                }
                C1694i c1694i = new C1694i(UGRNAIAssistantModule.this);
                this.label = 1;
                if (L0.l(l3, c1694i, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((C16561) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNAIAssistantModule$startRecording$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNAIAssistantModule$startRecording$2", f = "UGRNAIAssistantModule.kt", l = {HttpStatusCodesKt.HTTP_INSUFFICIENT_SPACE_ON_RESOURCE}, m = "invokeSuspend")
    public static final class C16572 extends SuspendLambda implements Function2 {
        final /* synthetic */ AiStartRecordingParams $p;
        final /* synthetic */ Promise $promise;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16572(AiStartRecordingParams aiStartRecordingParams, Promise promise, Continuation<? super C16572> continuation) {
            super(2, continuation);
            this.$p = aiStartRecordingParams;
            this.$promise = promise;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WritableMap invokeSuspend$lambda$0(kotlin.m mVar) {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.m invokeSuspend$lambda$2(Integer num, Promise promise, UGRNAIAssistantModule uGRNAIAssistantModule, AiStartRecordingParams aiStartRecordingParams, boolean z10) {
            kotlin.m mVar = kotlin.m.f33901a;
            if (z10) {
                kotlinx.coroutines.D.A(uGRNAIAssistantModule.getModuleScope(), null, null, new UGRNAIAssistantModule$startRecording$2$2$2(uGRNAIAssistantModule, aiStartRecordingParams, promise, null), 3);
                return mVar;
            }
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, num.intValue(), "mic permission granted"), new C1691f(7)));
            return mVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WritableMap invokeSuspend$lambda$2$lambda$1(kotlin.m mVar) {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WritableMap invokeSuspend$lambda$3(kotlin.m mVar) {
            return null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return UGRNAIAssistantModule.this.new C16572(this.$p, this.$promise, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x006d  */
        /* JADX WARN: Code duplicated, block: B:23:0x0071  */
        /* JADX WARN: Code duplicated, block: B:30:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:36:0x00b3  */
        /* JADX WARN: Code duplicated, block: B:38:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:41:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:42:0x00de  */
        /* JADX WARN: Code duplicated, block: B:44:0x00e2  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C16572 c16572;
            Integer num;
            com.ugreen.rnmodule.ear.controller.r rVar;
            C1695j c1695j;
            com.ugreen.unisdk.h6magic.jl.operate.c cVar;
            He.d dVar;
            com.ugreen.rnmodule.ear.controller.n nVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                com.ugreen.rnmodule.ear.controller.r rVar2 = UGRNAIAssistantModule.this.controller;
                if (rVar2 != null) {
                    kotlinx.coroutines.B moduleScope = UGRNAIAssistantModule.this.getModuleScope();
                    ReactApplicationContext reactApplicationContext = UGRNAIAssistantModule.this.getReactApplicationContext();
                    kotlin.jvm.internal.h.f(reactApplicationContext, "access$getReactApplicationContext(...)");
                    int recordingType = this.$p.getRecordingType();
                    int type = this.$p.getType();
                    String from = this.$p.getFrom();
                    String to = this.$p.getTo();
                    this.label = 1;
                    c16572 = this;
                    obj = rVar2.f29565a.p(moduleScope, reactApplicationContext, recordingType, type, from, to, c16572);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    c16572 = this;
                    num = null;
                }
                if (num != null && num.intValue() == 0) {
                    if (UGRNAIAssistantModule.this.controller != null) {
                        if (com.th3rdwave.safeareacontext.g.f26798e == null) {
                            com.th3rdwave.safeareacontext.g.f26798e = new He.d();
                        }
                        dVar = com.th3rdwave.safeareacontext.g.f26798e;
                        if (dVar != null && (nVar = (com.ugreen.rnmodule.ear.controller.n) dVar.f2555e) != null) {
                            nVar.invoke();
                        }
                    }
                    c16572.$promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, num.intValue(), "receive startRecording ok"), new C1691f(5)));
                } else if (num == null && num.intValue() == 900) {
                    rVar = UGRNAIAssistantModule.this.controller;
                    if (rVar != null) {
                        c1695j = new C1695j(num, c16572.$promise, UGRNAIAssistantModule.this, c16572.$p);
                        rVar.f29565a.getClass();
                        if (com.th3rdwave.safeareacontext.g.c == null) {
                            com.th3rdwave.safeareacontext.g.c = new com.ugreen.unisdk.h6magic.jl.operate.c(5, false);
                        }
                        cVar = com.th3rdwave.safeareacontext.g.c;
                        if (cVar != null) {
                            cVar.f29911d = new K5.d(c1695j, 28);
                        }
                    }
                } else {
                    c16572.$promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, num != null ? num.intValue() : 1, "startRecording failed"), new C1691f(6)));
                }
                return kotlin.m.f33901a;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            c16572 = this;
            num = (Integer) obj;
            if (num != null) {
                if (UGRNAIAssistantModule.this.controller != null) {
                    if (com.th3rdwave.safeareacontext.g.f26798e == null) {
                        com.th3rdwave.safeareacontext.g.f26798e = new He.d();
                    }
                    dVar = com.th3rdwave.safeareacontext.g.f26798e;
                    if (dVar != null) {
                        nVar.invoke();
                    }
                }
                c16572.$promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, num.intValue(), "receive startRecording ok"), new C1691f(5)));
            } else if (num == null) {
                c16572.$promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, num != null ? num.intValue() : 1, "startRecording failed"), new C1691f(6)));
            } else {
                rVar = UGRNAIAssistantModule.this.controller;
                if (rVar != null) {
                    c1695j = new C1695j(num, c16572.$promise, UGRNAIAssistantModule.this, c16572.$p);
                    rVar.f29565a.getClass();
                    if (com.th3rdwave.safeareacontext.g.c == null) {
                        com.th3rdwave.safeareacontext.g.c = new com.ugreen.unisdk.h6magic.jl.operate.c(5, false);
                    }
                    cVar = com.th3rdwave.safeareacontext.g.c;
                    if (cVar != null) {
                        cVar.f29911d = new K5.d(c1695j, 28);
                    }
                }
            }
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((C16572) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNAIAssistantModule$stopAIChat$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNAIAssistantModule$stopAIChat$1", f = "UGRNAIAssistantModule.kt", l = {487}, m = "invokeSuspend")
    public static final class C16581 extends SuspendLambda implements Function2 {
        final /* synthetic */ AiChatParams $p;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16581(AiChatParams aiChatParams, Continuation<? super C16581> continuation) {
            super(2, continuation);
            this.$p = aiChatParams;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return UGRNAIAssistantModule.this.new C16581(this.$p, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objI;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                com.ugreen.rnmodule.ear.controller.r rVar = UGRNAIAssistantModule.this.controller;
                if (rVar != null) {
                    boolean onceChat = this.$p.getOnceChat();
                    this.label = 1;
                    objI = rVar.i(onceChat, this);
                    if (objI == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return kotlin.m.f33901a;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            objI = ((Result) obj).getValue();
            Result.m707boximpl(objI);
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((C16581) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNAIAssistantModule$stopPlayWithText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNAIAssistantModule$stopPlayWithText$1", f = "UGRNAIAssistantModule.kt", l = {805}, m = "invokeSuspend")
    public static final class C16591 extends SuspendLambda implements Function2 {
        final /* synthetic */ Promise $promise;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16591(Promise promise, Continuation<? super C16591> continuation) {
            super(2, continuation);
            this.$promise = promise;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WritableMap invokeSuspend$lambda$0(kotlin.m mVar) {
            return null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return UGRNAIAssistantModule.this.new C16591(this.$promise, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM708constructorimpl;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            kotlin.m mVar = kotlin.m.f33901a;
            if (i3 == 0) {
                kotlin.f.b(obj);
                com.ugreen.rnmodule.ear.controller.r rVar = UGRNAIAssistantModule.this.controller;
                if (rVar != null) {
                    this.label = 1;
                    objM708constructorimpl = rVar.k(this);
                    if (objM708constructorimpl == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    objM708constructorimpl = Result.m708constructorimpl(mVar);
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                objM708constructorimpl = ((Result) obj).getValue();
            }
            this.$promise.resolve(EarMappersKt.toWritableMap(Result.m715isSuccessimpl(objM708constructorimpl) ? new StandardResponse(null, 0, "receive stopPlayWithText ok") : new StandardResponse(null, -1, "stopPlayWithText failed"), new C1691f(9)));
            return mVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((C16591) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNAIAssistantModule$stopRecording$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNAIAssistantModule$stopRecording$1", f = "UGRNAIAssistantModule.kt", l = {DMErrorCode.ERROR_CMP_REGISTER_CONNECT_IS_REGISTERING}, m = "invokeSuspend")
    public static final class C16601 extends SuspendLambda implements Function2 {
        final /* synthetic */ AiStopRecordingParams $p;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16601(AiStopRecordingParams aiStopRecordingParams, Continuation<? super C16601> continuation) {
            super(2, continuation);
            this.$p = aiStopRecordingParams;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return UGRNAIAssistantModule.this.new C16601(this.$p, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objJ;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                kotlin.f.b(obj);
                com.ugreen.rnmodule.ear.controller.r rVar = UGRNAIAssistantModule.this.controller;
                if (rVar != null) {
                    int type = this.$p.getType();
                    int recordingType = this.$p.getRecordingType();
                    this.label = 1;
                    objJ = rVar.j(type, recordingType, this);
                    if (objJ == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return kotlin.m.f33901a;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            objJ = ((Result) obj).getValue();
            Result.m707boximpl(objJ);
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((C16601) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNAIAssistantModule(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
        this.authenticationCallbacks = new LinkedHashSet();
        this.recordingErrorCallbacks = new LinkedHashSet();
        this.timeoutJobs = new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap cancelSummary$lambda$13(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap cancelTranslate$lambda$9(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeviceEventManagerModule.RCTDeviceEventEmitter getEventEmitter() {
        JavaScriptModule jSModule = getReactApplicationContext().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class);
        kotlin.jvm.internal.h.f(jSModule, "getJSModule(...)");
        return (DeviceEventManagerModule.RCTDeviceEventEmitter) jSModule;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m init$lambda$1(Promise promise) {
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, -1, "UGRNAIAssistantModule init timeout"), new C1691f(29)));
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap init$lambda$1$lambda$0(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap playWithText$lambda$15(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void putCatalogFailure(WritableMap writableMap, InterfaceC1473v interfaceC1473v) {
        int i3;
        if (interfaceC1473v instanceof C1460o) {
            i3 = -4;
        } else if (interfaceC1473v instanceof C1469t) {
            i3 = -3;
        } else {
            i3 = interfaceC1473v instanceof C1464q ? -2 : -1;
        }
        writableMap.putInt(TmpConstant.PAYLOAD_CODE, i3);
        writableMap.putString("message", interfaceC1473v.getMessage());
        writableMap.putNull("data");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap startAIChat$lambda$3(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap startAIChat$lambda$4(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap startAuthentication$lambda$2(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap startSummary$lambda$10(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap startSummary$lambda$12(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap startTranslate$lambda$6(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap startTranslate$lambda$8(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap stopAIChat$lambda$5(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    @ReactMethod
    public final void cancelSummary(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        showLog("UGRNAIAssistantModule", "cancelSummary...");
        AiCancelSummaryParams aiCancelSummaryParams = ParamParsersKt.toAiCancelSummaryParams(params);
        showLog("UGRNAIAssistantModule", "cancelSummary recordPresent=" + (!kotlin.text.q.N0(aiCancelSummaryParams.getRecordId())) + ", templatePresent=" + (!kotlin.text.q.N0(aiCancelSummaryParams.getSummaryTemplateId())));
        kotlinx.coroutines.D.A(getModuleScope(), null, null, new AnonymousClass1(aiCancelSummaryParams, null), 3);
        InterfaceC2117g0 interfaceC2117g0 = this.summaryCollectorJob;
        if (interfaceC2117g0 != null) {
            interfaceC2117g0.a(null);
        }
        this.summaryCollectorJob = null;
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 0, "receive cancelSummary ok"), new C1691f(26)));
    }

    @ReactMethod
    public final void cancelTranslate(Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        showLog("UGRNAIAssistantModule", "cancelTranslate...");
        kotlinx.coroutines.D.A(getModuleScope(), null, null, new C16451(null), 3);
        InterfaceC2117g0 interfaceC2117g0 = this.translateCollectorJob;
        if (interfaceC2117g0 != null) {
            interfaceC2117g0.a(null);
        }
        this.translateCollectorJob = null;
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 0, "receive cancelTranslate ok"), new C1691f(23)));
    }

    @ReactMethod
    public final void checkAIModelCodeValidity(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        AiModelCodeValidityParams aiModelCodeValidityParams = ParamParsersKt.toAiModelCodeValidityParams(params);
        if (this.controller == null && aiModelCodeValidityParams.getType() == 3) {
            this.controller = new com.ugreen.rnmodule.ear.controller.r();
        }
        kotlinx.coroutines.D.A(getModuleScope(), null, null, new C16461(aiModelCodeValidityParams, promise, this, null), 3);
    }

    @ReactMethod
    public final void deleteByFilePath(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        showLog("UGRNAIAssistantModule", "deleteByFilePath...");
        kotlinx.coroutines.D.A(getModuleScope(), null, null, new C16471(ParamParsersKt.toDeleteFileParams(params), promise, null), 3);
    }

    @ReactMethod
    public final void getDeviceAiUsageMonthly(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        AiDeviceUsageMonthlyParams aiDeviceUsageMonthlyParams = ParamParsersKt.toAiDeviceUsageMonthlyParams(params);
        if (this.controller == null) {
            this.controller = new com.ugreen.rnmodule.ear.controller.r();
        }
        kotlinx.coroutines.D.A(getModuleScope(), null, null, new C16481(aiDeviceUsageMonthlyParams, promise, null), 3);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "UGRNAIAssistantModule";
    }

    @ReactMethod
    @SuppressLint({"SuspiciousIndentation"})
    public final void init(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        AiInitParams aiInitParams = ParamParsersKt.toAiInitParams(params);
        if (this.controller == null) {
            this.controller = new com.ugreen.rnmodule.ear.controller.r();
        }
        showLog("UGRNAIAssistantModule", "AI_RN_INIT requestedType=" + aiInitParams.getType());
        showLog("UGRNAIAssistantModule", "AI_RN_INIT validationOverride=true effectiveType=" + aiInitParams.getType());
        com.ugreen.rnmodule.ear.controller.r rVar = this.controller;
        if (rVar != null) {
            int type = aiInitParams.getType();
            rVar.f29565a.getClass();
            if (com.th3rdwave.safeareacontext.g.c == null) {
                com.th3rdwave.safeareacontext.g.c = new com.ugreen.unisdk.h6magic.jl.operate.c(5, false);
            }
            com.ugreen.aiisolate.c cVar = kotlin.reflect.full.a.f33916a;
            if (cVar == null) {
                com.ugreen.rnmodule.ear.ai.isolate.n.m("setAiType(" + type + ") failed: no IsolateAiProvider registered");
            } else {
                com.ugreen.rnmodule.ear.ai.isolate.n.m("setAiType(" + type + ") result=" + cVar.f27486a.z(type));
            }
        }
        x0 x0VarA = com.ugreen.rnmodule.ear.util.a.a(getModuleScope(), aiInitParams.getTimeout(), new S8.a(promise, 18));
        this.timeoutJobs.add(x0VarA);
        kotlinx.coroutines.D.A(getModuleScope(), null, null, new C16491(aiInitParams, x0VarA, promise, null), 3);
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleCleanup() {
        showLog("UGRNAIAssistantModule", "UGRNAIAssistantModule onModuleCleanup");
        InterfaceC2117g0 interfaceC2117g0 = this.recordingCollectorJob;
        if (interfaceC2117g0 != null) {
            interfaceC2117g0.a(null);
        }
        this.recordingCollectorJob = null;
        InterfaceC2117g0 interfaceC2117g1 = this.aiChatCollectorJob;
        if (interfaceC2117g1 != null) {
            interfaceC2117g1.a(null);
        }
        this.aiChatCollectorJob = null;
        InterfaceC2117g0 interfaceC2117g2 = this.stopRecordingCollectorJob;
        if (interfaceC2117g2 != null) {
            interfaceC2117g2.a(null);
        }
        this.stopRecordingCollectorJob = null;
        InterfaceC2117g0 interfaceC2117g3 = this.summaryCollectorJob;
        if (interfaceC2117g3 != null) {
            interfaceC2117g3.a(null);
        }
        this.summaryCollectorJob = null;
        InterfaceC2117g0 interfaceC2117g4 = this.ttsCollectorJob;
        if (interfaceC2117g4 != null) {
            interfaceC2117g4.a(null);
        }
        this.ttsCollectorJob = null;
        InterfaceC2117g0 interfaceC2117g5 = this.translateCollectorJob;
        if (interfaceC2117g5 != null) {
            interfaceC2117g5.a(null);
        }
        this.translateCollectorJob = null;
        Iterator<T> it = this.timeoutJobs.iterator();
        while (it.hasNext()) {
            ((InterfaceC2117g0) it.next()).a(null);
        }
        this.timeoutJobs.clear();
        this.authenticationCallbacks.clear();
        this.recordingErrorCallbacks.clear();
        com.ugreen.rnmodule.ear.controller.r rVar = this.controller;
        this.controller = null;
        if (rVar != null) {
            kotlinx.coroutines.D.A(getModuleScope(), kotlinx.coroutines.L.f35055b, null, new AnonymousClass2(rVar, this, null), 2);
        }
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleResume() {
        super.onModuleResume();
        if (this.controller == null) {
            this.controller = new com.ugreen.rnmodule.ear.controller.r();
        }
        com.ugreen.rnmodule.ear.controller.r rVar = this.controller;
        if (rVar != null) {
            DeviceEventManagerModule.RCTDeviceEventEmitter eventEmitter = getEventEmitter();
            kotlin.jvm.internal.h.g(eventEmitter, "eventEmitter");
            com.ugreen.rnmodule.ear.ai.isolate.n nVar = rVar.f29565a;
            nVar.getClass();
            if (com.th3rdwave.safeareacontext.g.c == null) {
                com.th3rdwave.safeareacontext.g.c = new com.ugreen.unisdk.h6magic.jl.operate.c(5, false);
            }
            com.ugreen.unisdk.h6magic.jl.operate.c cVar = com.th3rdwave.safeareacontext.g.c;
            if (cVar != null) {
                cVar.f29910b = new com.ugreen.rnmodule.ear.ai.isolate.l(0, nVar, eventEmitter);
            }
        }
    }

    @ReactMethod
    public final void pauseRecording(Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        showLog("UGRNAIAssistantModule", "pauseRecording...");
        kotlinx.coroutines.D.A(getModuleScope(), null, null, new C16501(promise, null), 3);
    }

    @ReactMethod
    public final void playWithText(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        showLog("UGRNAIAssistantModule", "playWithText...");
        TTSParams tTSParams = ParamParsersKt.toTTSParams(params);
        InterfaceC2117g0 interfaceC2117g0 = this.ttsCollectorJob;
        if (interfaceC2117g0 != null) {
            interfaceC2117g0.a(null);
        }
        x0 x0VarA = kotlinx.coroutines.D.A(getModuleScope(), null, CoroutineStart.UNDISPATCHED, new UGRNAIAssistantModule$playWithText$job$1(this, null), 1);
        this.ttsCollectorJob = x0VarA;
        this.timeoutJobs.add(x0VarA);
        com.ugreen.rnmodule.ear.controller.r rVar = this.controller;
        if (rVar != null) {
            kotlinx.coroutines.B scope = getModuleScope();
            int type = tTSParams.getType();
            String text = tTSParams.getText();
            String language = tTSParams.getLanguage();
            kotlin.jvm.internal.h.g(scope, "scope");
            kotlin.jvm.internal.h.g(text, "text");
            kotlin.jvm.internal.h.g(language, "language");
            rVar.f29565a.h(scope, type, text, language);
        }
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 0, "receive playWithText ok"), new C1691f(28)));
    }

    @ReactMethod
    public final void queryLanguageList(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        kotlinx.coroutines.D.A(getModuleScope(), null, null, new C16511(ParamParsersKt.toAiLanguageListParams(params), this, promise, null), 3);
    }

    @ReactMethod
    public final void querySummaryTemplatesList(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        AiSummaryTemplateListParams aiSummaryTemplateListParams = ParamParsersKt.toAiSummaryTemplateListParams(params);
        if (this.controller == null) {
            this.controller = new com.ugreen.rnmodule.ear.controller.r();
        }
        kotlinx.coroutines.D.A(getModuleScope(), null, null, new C16521(aiSummaryTemplateListParams, promise, null), 3);
    }

    @ReactMethod
    public final void resumeRecording(Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        showLog("UGRNAIAssistantModule", "resumeRecording...");
        kotlinx.coroutines.D.A(getModuleScope(), null, null, new C16531(promise, null), 3);
    }

    @ReactMethod
    public final void startAIChat(ReadableMap params, Promise promise) {
        Boolean boolValueOf;
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        showLog("UGRNAIAssistantModule", "startAiChat...");
        AiChatParams aiChatParams = ParamParsersKt.toAiChatParams(params);
        InterfaceC2117g0 interfaceC2117g0 = this.aiChatCollectorJob;
        if (interfaceC2117g0 != null) {
            interfaceC2117g0.a(null);
        }
        this.aiChatCollectorJob = kotlinx.coroutines.D.A(getModuleScope(), null, CoroutineStart.UNDISPATCHED, new C16541(null), 1);
        com.ugreen.rnmodule.ear.controller.r rVar = this.controller;
        if (rVar != null) {
            kotlinx.coroutines.B scope = getModuleScope();
            boolean onceChat = aiChatParams.getOnceChat();
            kotlin.jvm.internal.h.g(scope, "scope");
            boolValueOf = Boolean.valueOf(rVar.f29565a.n(scope, onceChat));
        } else {
            boolValueOf = null;
        }
        if (boolValueOf != null ? boolValueOf.booleanValue() : false) {
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 0, "receive startAiChat ok"), new C1689d(2)));
        } else {
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, -1, "receive startAiChat ok, start startAiChat fail"), new C1689d(3)));
        }
    }

    @ReactMethod
    public final void startAuthentication(Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        showLog("UGRNAIAssistantModule", "startAuthentication...");
        kotlinx.coroutines.D.A(getModuleScope(), null, null, new C16551(null), 3);
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 0, "receive startAuthentication"), new C1691f(27)));
    }

    @ReactMethod
    public final void startRecording(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        showLog("UGRNAIAssistantModule", "startRecording...");
        AiStartRecordingParams aiStartRecordingParams = ParamParsersKt.toAiStartRecordingParams(params);
        InterfaceC2117g0 interfaceC2117g0 = this.recordingCollectorJob;
        if (interfaceC2117g0 != null) {
            interfaceC2117g0.a(null);
        }
        this.recordingCollectorJob = kotlinx.coroutines.D.A(getModuleScope(), null, CoroutineStart.UNDISPATCHED, new C16561(null), 1);
        kotlinx.coroutines.D.A(getModuleScope(), null, null, new C16572(aiStartRecordingParams, promise, null), 3);
    }

    @ReactMethod
    public final void startSummary(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        showLog("UGRNAIAssistantModule", "startSummary...");
        AiSummaryParams aiSummaryParams = ParamParsersKt.toAiSummaryParams(params);
        com.ugreen.rnmodule.ear.controller.r rVar = this.controller;
        if (rVar == null) {
            showLog("UGRNAIAssistantModule", "startSummary rejected reason=controller_unavailable");
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, -1, "UGRNAIAssistantController not initialized"), new C1691f(24)));
            return;
        }
        boolean z10 = !kotlin.text.q.N0(aiSummaryParams.getRecordId());
        boolean z11 = aiSummaryParams.getText().length() > 0;
        boolean z12 = !kotlin.text.q.N0(aiSummaryParams.getLanguage());
        String targetLanguage = aiSummaryParams.getTargetLanguage();
        boolean z13 = targetLanguage == null || kotlin.text.q.N0(targetLanguage);
        boolean z14 = !kotlin.text.q.N0(aiSummaryParams.getSummaryTemplateId());
        int type = aiSummaryParams.getType();
        StringBuilder sbQ = androidx.media3.common.d.q("startSummary request recordIdPresent=", ",textPresent=", ",languagePresent=", z10, z11);
        sbQ.append(z12);
        sbQ.append(",targetPresent=");
        sbQ.append(!z13);
        sbQ.append(",templatePresent=");
        sbQ.append(z14);
        sbQ.append(",aiType=");
        sbQ.append(type);
        showLog("UGRNAIAssistantModule", sbQ.toString());
        InterfaceC2117g0 interfaceC2117g0 = this.summaryCollectorJob;
        if (interfaceC2117g0 != null) {
            interfaceC2117g0.a(null);
        }
        x0 x0VarA = kotlinx.coroutines.D.A(getModuleScope(), null, CoroutineStart.UNDISPATCHED, new UGRNAIAssistantModule$startSummary$job$1(rVar, this, null), 1);
        this.summaryCollectorJob = x0VarA;
        this.timeoutJobs.add(x0VarA);
        showLog("UGRNAIAssistantModule", "startSummary collectorReady=true");
        kotlinx.coroutines.B scope = getModuleScope();
        String recordId = aiSummaryParams.getRecordId();
        String text = aiSummaryParams.getText();
        String language = aiSummaryParams.getLanguage();
        String summaryTemplateId = aiSummaryParams.getSummaryTemplateId();
        String targetLanguage2 = aiSummaryParams.getTargetLanguage();
        int type2 = aiSummaryParams.getType();
        kotlin.jvm.internal.h.g(scope, "scope");
        kotlin.jvm.internal.h.g(recordId, "recordId");
        kotlin.jvm.internal.h.g(text, "text");
        kotlin.jvm.internal.h.g(language, "language");
        kotlin.jvm.internal.h.g(summaryTemplateId, "summaryTemplateId");
        rVar.f29565a.q(scope, recordId, text, language, summaryTemplateId, targetLanguage2, type2);
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 0, "receive startSummary ok"), new C1691f(25)));
        showLog("UGRNAIAssistantModule", "startSummary accepted promiseResolved=true");
    }

    @ReactMethod
    public final void startTranslate(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        showLog("UGRNAIAssistantModule", "startTranslate...");
        AiTranslateParams aiTranslateParams = ParamParsersKt.toAiTranslateParams(params);
        com.ugreen.rnmodule.ear.controller.r rVar = this.controller;
        if (rVar == null) {
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, -1, "UGRNAIAssistantController not initialized"), new C1689d(0)));
            return;
        }
        InterfaceC2117g0 interfaceC2117g0 = this.translateCollectorJob;
        if (interfaceC2117g0 != null) {
            interfaceC2117g0.a(null);
        }
        x0 x0VarA = kotlinx.coroutines.D.A(getModuleScope(), null, CoroutineStart.UNDISPATCHED, new UGRNAIAssistantModule$startTranslate$job$1(rVar, this, null), 1);
        this.translateCollectorJob = x0VarA;
        this.timeoutJobs.add(x0VarA);
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 0, "startTranslate ok"), new C1689d(1)));
        boolean z10 = aiTranslateParams.getText().length() > 0;
        boolean z11 = !kotlin.text.q.N0(aiTranslateParams.getFrom());
        boolean z12 = !kotlin.text.q.N0(aiTranslateParams.getTo());
        StringBuilder sbQ = androidx.media3.common.d.q("startTranslate accepted collectorReady=true,textPresent=", ",sourcePresent=", ",targetPresent=", z10, z11);
        sbQ.append(z12);
        showLog("UGRNAIAssistantModule", sbQ.toString());
        kotlinx.coroutines.B scope = getModuleScope();
        String text = aiTranslateParams.getText();
        String from = aiTranslateParams.getFrom();
        String to = aiTranslateParams.getTo();
        kotlin.jvm.internal.h.g(scope, "scope");
        kotlin.jvm.internal.h.g(text, "text");
        kotlin.jvm.internal.h.g(from, "from");
        kotlin.jvm.internal.h.g(to, "to");
        rVar.f29565a.r(scope, text, from, to);
    }

    @ReactMethod
    public final void stopAIChat(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        showLog("UGRNAIAssistantModule", "stopAiChat...");
        AiChatParams aiChatParams = ParamParsersKt.toAiChatParams(params);
        InterfaceC2117g0 interfaceC2117g0 = this.aiChatCollectorJob;
        if (interfaceC2117g0 != null) {
            interfaceC2117g0.a(null);
        }
        this.aiChatCollectorJob = null;
        kotlinx.coroutines.D.A(getModuleScope(), null, null, new C16581(aiChatParams, null), 3);
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 0, "receive stopAiChat ok"), new C1689d(4)));
    }

    @ReactMethod
    public final void stopPlayWithText(Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        showLog("UGRNAIAssistantModule", "stopPlayWithText...");
        InterfaceC2117g0 interfaceC2117g0 = this.ttsCollectorJob;
        if (interfaceC2117g0 != null) {
            interfaceC2117g0.a(null);
        }
        this.ttsCollectorJob = null;
        kotlinx.coroutines.D.A(getModuleScope(), null, null, new C16591(promise, null), 3);
    }

    @ReactMethod
    public final void stopRecording(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        showLog("UGRNAIAssistantModule", "stopRecording...");
        AiStopRecordingParams aiStopRecordingParams = ParamParsersKt.toAiStopRecordingParams(params);
        aiStopRecordingParams.getTimeout();
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        InterfaceC2117g0 interfaceC2117g0 = this.stopRecordingCollectorJob;
        if (interfaceC2117g0 != null) {
            interfaceC2117g0.a(null);
        }
        x0 x0VarA = kotlinx.coroutines.D.A(getModuleScope(), null, CoroutineStart.UNDISPATCHED, new UGRNAIAssistantModule$stopRecording$collector$1(this, ref$BooleanRef, promise, null), 1);
        this.stopRecordingCollectorJob = x0VarA;
        this.timeoutJobs.add(x0VarA);
        kotlinx.coroutines.D.A(getModuleScope(), null, null, new C16601(aiStopRecordingParams, null), 3);
    }
}
