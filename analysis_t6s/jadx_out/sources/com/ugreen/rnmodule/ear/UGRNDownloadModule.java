package com.ugreen.rnmodule.ear;

import com.alibaba.fastjson.asm.Opcodes;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.ugreen.rnmodule.communication.BaseRNBridge;
import com.ugreen.rnmodule.ear.model.CancelDownloadTaskData;
import com.ugreen.rnmodule.ear.model.DownloadBusinessType;
import com.ugreen.rnmodule.ear.model.EarMappersKt;
import com.ugreen.rnmodule.ear.model.NativeDownloadTaskData;
import com.ugreen.rnmodule.ear.model.NativeDownloadTaskParams;
import com.ugreen.rnmodule.ear.model.ParamParsersKt;
import com.ugreen.rnmodule.ear.model.StandardResponse;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\f\u0010\bJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0016\u0010\bR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/ugreen/rnmodule/ear/UGRNDownloadModule;", "Lcom/ugreen/rnmodule/communication/BaseRNBridge;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Lkotlin/m;", "initControllerIfNeeded", "()V", "", "getName", "()Ljava/lang/String;", "onModuleResume", "Lcom/facebook/react/bridge/ReadableMap;", "params", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "downloadFile", "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "requestId", "cancelDownload", "(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "onModuleCleanup", "Lcom/ugreen/rnmodule/ear/controller/z;", "downloadController", "Lcom/ugreen/rnmodule/ear/controller/z;", "Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;", "getEventEmitter", "()Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;", "eventEmitter", "Companion", "com/ugreen/rnmodule/ear/B", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UGRNDownloadModule extends BaseRNBridge {
    public static final B Companion = new B();
    public static final String MODULE_NAME = "UGRNDownloadModule";
    private static final String TAG = "UGRNDownloadModule";
    private com.ugreen.rnmodule.ear.controller.z downloadController;

    /* JADX INFO: renamed from: com.ugreen.rnmodule.ear.UGRNDownloadModule$downloadFile$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.rnmodule.ear.UGRNDownloadModule$downloadFile$2", f = "UGRNDownloadModule.kt", l = {Opcodes.DUP}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ NativeDownloadTaskParams $p;
        final /* synthetic */ Promise $promise;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(NativeDownloadTaskParams nativeDownloadTaskParams, Promise promise, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$p = nativeDownloadTaskParams;
            this.$promise = promise;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WritableMap invokeSuspend$lambda$3$lambda$2(NativeDownloadTaskData nativeDownloadTaskData) {
            return null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = UGRNDownloadModule.this.new AnonymousClass2(this.$p, this.$promise, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Code duplicated, block: B:41:0x010e  */
        /* JADX WARN: Code duplicated, block: B:43:0x0111  */
        /* JADX WARN: Code duplicated, block: B:45:0x0115  */
        /* JADX WARN: Code duplicated, block: B:46:0x0117  */
        /* JADX WARN: Code duplicated, block: B:47:0x011a  */
        /* JADX WARN: Code duplicated, block: B:48:0x011d  */
        /* JADX WARN: Code duplicated, block: B:51:0x0123 A[Catch: all -> 0x0029, TryCatch #0 {all -> 0x0029, blocks: (B:6:0x0020, B:37:0x00eb, B:39:0x00fd, B:49:0x011f, B:51:0x0123, B:53:0x012d, B:13:0x0041, B:16:0x0049, B:18:0x005f, B:21:0x006d, B:23:0x0078, B:24:0x007b, B:27:0x0089, B:29:0x008f, B:31:0x00a1, B:33:0x00a7, B:30:0x0094, B:20:0x0065), top: B:64:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:52:0x012c  */
        /* JADX WARN: Code duplicated, block: B:58:0x0155  */
        /* JADX WARN: Code duplicated, block: B:61:0x0174  */
        /* JADX WARN: Instruction removed from duplicated block: B:58:0x0155, please report this as an issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM708constructorimpl;
            UGRNDownloadModule uGRNDownloadModule;
            Promise promise;
            Throwable thM711exceptionOrNullimpl;
            String absolutePath;
            String fileName;
            UGRNDownloadModule uGRNDownloadModule2;
            int iIntValue;
            Promise promise2;
            String str;
            Object objD;
            String absolutePath2;
            String str2;
            NativeDownloadTaskData nativeDownloadTaskData;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            kotlin.m mVar = kotlin.m.f33901a;
            try {
                if (i3 == 0) {
                    kotlin.f.b(obj);
                    UGRNDownloadModule uGRNDownloadModule3 = UGRNDownloadModule.this;
                    NativeDownloadTaskParams nativeDownloadTaskParams = this.$p;
                    Promise promise3 = this.$promise;
                    if (uGRNDownloadModule3.downloadController != null) {
                        ReactApplicationContext reactApplicationContext = uGRNDownloadModule3.getReactApplicationContext();
                        kotlin.jvm.internal.h.f(reactApplicationContext, "access$getReactApplicationContext(...)");
                        String fileDir = nativeDownloadTaskParams.getFileDir();
                        kotlin.jvm.internal.h.g(fileDir, "fileDir");
                        File externalFilesDir = reactApplicationContext.getExternalFilesDir(null);
                        if (externalFilesDir == null || (absolutePath2 = externalFilesDir.getAbsolutePath()) == null) {
                            absolutePath2 = reactApplicationContext.getFilesDir().getAbsolutePath();
                        }
                        File file = new File(absolutePath2, fileDir);
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        absolutePath = file.getAbsolutePath();
                        kotlin.jvm.internal.h.f(absolutePath, "getAbsolutePath(...)");
                    } else {
                        absolutePath = "";
                    }
                    String str3 = absolutePath;
                    fileName = str3.length() == 0 ? nativeDownloadTaskParams.getFileName() : new File(str3, nativeDownloadTaskParams.getFileName()).getAbsolutePath();
                    com.ugreen.rnmodule.ear.controller.z zVar = uGRNDownloadModule3.downloadController;
                    if (zVar != null) {
                        ReactApplicationContext reactApplicationContext2 = uGRNDownloadModule3.getReactApplicationContext();
                        kotlin.jvm.internal.h.f(reactApplicationContext2, "access$getReactApplicationContext(...)");
                        kotlinx.coroutines.B moduleScope = uGRNDownloadModule3.getModuleScope();
                        String requestId = nativeDownloadTaskParams.getRequestId();
                        String url = nativeDownloadTaskParams.getUrl();
                        String fileName2 = nativeDownloadTaskParams.getFileName();
                        DownloadBusinessType downloadBusinessTypeFrom = DownloadBusinessType.INSTANCE.from(nativeDownloadTaskParams.getAppName());
                        this.L$0 = uGRNDownloadModule3;
                        this.L$1 = promise3;
                        this.L$2 = fileName;
                        this.label = 1;
                        str = fileName;
                        objD = zVar.d(reactApplicationContext2, moduleScope, requestId, url, str3, fileName2, downloadBusinessTypeFrom, this);
                        if (objD == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        uGRNDownloadModule2 = uGRNDownloadModule3;
                        promise2 = promise3;
                    } else {
                        uGRNDownloadModule2 = uGRNDownloadModule3;
                        iIntValue = 1;
                        promise2 = promise3;
                    }
                    uGRNDownloadModule2.showLog("UGRNDownloadModule", "downloadFile result code: " + iIntValue);
                    if (iIntValue != 0) {
                        str2 = "Download started successfully";
                    } else if (iIntValue != 3) {
                        str2 = "Network error";
                    } else if (iIntValue != 1401) {
                        str2 = "Unknown error";
                    } else {
                        str2 = "Storage space insufficient";
                    }
                    if (iIntValue == 0) {
                        kotlin.jvm.internal.h.d(fileName);
                        nativeDownloadTaskData = new NativeDownloadTaskData(fileName);
                    } else {
                        nativeDownloadTaskData = null;
                    }
                    promise2.resolve(EarMappersKt.toWritableMap(new StandardResponse(nativeDownloadTaskData, iIntValue, str2), new C1691f(11)));
                    objM708constructorimpl = Result.m708constructorimpl(mVar);
                    uGRNDownloadModule = UGRNDownloadModule.this;
                    promise = this.$promise;
                    thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                    if (thM711exceptionOrNullimpl != null) {
                        uGRNDownloadModule.showLog("UGRNDownloadModule", "downloadFile error: " + thM711exceptionOrNullimpl.getMessage());
                        String message = thM711exceptionOrNullimpl.getMessage();
                        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 1, message != null ? message : "Unknown error"), new C1691f(12)));
                    }
                    return mVar;
                }
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str4 = (String) this.L$2;
                promise2 = (Promise) this.L$1;
                uGRNDownloadModule2 = (UGRNDownloadModule) this.L$0;
                kotlin.f.b(obj);
                str = str4;
                objD = obj;
                iIntValue = ((Number) objD).intValue();
                fileName = str;
                uGRNDownloadModule2.showLog("UGRNDownloadModule", "downloadFile result code: " + iIntValue);
                if (iIntValue != 0) {
                    str2 = "Download started successfully";
                } else if (iIntValue != 3) {
                    str2 = "Network error";
                } else if (iIntValue != 1401) {
                    str2 = "Unknown error";
                } else {
                    str2 = "Storage space insufficient";
                }
                if (iIntValue == 0) {
                    kotlin.jvm.internal.h.d(fileName);
                    nativeDownloadTaskData = new NativeDownloadTaskData(fileName);
                } else {
                    nativeDownloadTaskData = null;
                }
                promise2.resolve(EarMappersKt.toWritableMap(new StandardResponse(nativeDownloadTaskData, iIntValue, str2), new C1691f(11)));
                objM708constructorimpl = Result.m708constructorimpl(mVar);
            } catch (Throwable th) {
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
            }
            uGRNDownloadModule = UGRNDownloadModule.this;
            promise = this.$promise;
            thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
            if (thM711exceptionOrNullimpl != null) {
                uGRNDownloadModule.showLog("UGRNDownloadModule", "downloadFile error: " + thM711exceptionOrNullimpl.getMessage());
                String message2 = thM711exceptionOrNullimpl.getMessage();
                promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 1, message2 != null ? message2 : "Unknown error"), new C1691f(12)));
            }
            return mVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNDownloadModule(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap cancelDownload$lambda$1(CancelDownloadTaskData it) {
        kotlin.jvm.internal.h.g(it, "it");
        return EarMappersKt.toWritableMap(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap cancelDownload$lambda$3$lambda$2(CancelDownloadTaskData it) {
        kotlin.jvm.internal.h.g(it, "it");
        return EarMappersKt.toWritableMap(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap cancelDownload$lambda$5$lambda$4(CancelDownloadTaskData it) {
        kotlin.jvm.internal.h.g(it, "it");
        return EarMappersKt.toWritableMap(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap downloadFile$lambda$0(NativeDownloadTaskData it) {
        kotlin.jvm.internal.h.g(it, "it");
        return EarMappersKt.toWritableMap(it);
    }

    private final DeviceEventManagerModule.RCTDeviceEventEmitter getEventEmitter() {
        JavaScriptModule jSModule = getReactApplicationContext().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class);
        kotlin.jvm.internal.h.f(jSModule, "getJSModule(...)");
        return (DeviceEventManagerModule.RCTDeviceEventEmitter) jSModule;
    }

    private final void initControllerIfNeeded() {
        if (this.downloadController == null) {
            this.downloadController = new com.ugreen.rnmodule.ear.controller.z(new com.ugreen.care.repo.download.c());
        }
        com.ugreen.rnmodule.ear.controller.z zVar = this.downloadController;
        if (zVar != null) {
            zVar.f29586b = getEventEmitter();
        }
    }

    @ReactMethod
    public final void cancelDownload(String requestId, Promise promise) {
        Object objM708constructorimpl;
        kotlin.jvm.internal.h.g(requestId, "requestId");
        kotlin.jvm.internal.h.g(promise, "promise");
        showLog("UGRNDownloadModule", "cancelDownload called ".concat(requestId));
        if (requestId.length() == 0) {
            showLog("UGRNDownloadModule", "cancelDownload error: The parameters are incomplete");
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(new CancelDownloadTaskData(false, ""), 100, "requestId is required"), new u(7)));
            return;
        }
        initControllerIfNeeded();
        try {
            com.ugreen.rnmodule.ear.controller.z zVar = this.downloadController;
            CancelDownloadTaskData cancelDownloadTaskDataC = zVar != null ? zVar.c(requestId) : new CancelDownloadTaskData(false, "");
            promise.resolve(EarMappersKt.toWritableMap(cancelDownloadTaskDataC.getSuccess() ? new StandardResponse(cancelDownloadTaskDataC, 0, "Download cancel successfully") : new StandardResponse(cancelDownloadTaskDataC, 1, "Failed to cancel download"), new u(8)));
            objM708constructorimpl = Result.m708constructorimpl(kotlin.m.f33901a);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            showLog("UGRNDownloadModule", "cancelDownload error: " + thM711exceptionOrNullimpl.getMessage());
            CancelDownloadTaskData cancelDownloadTaskData = new CancelDownloadTaskData(false, "");
            String message = thM711exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(cancelDownloadTaskData, 1, message), new u(9)));
        }
    }

    @ReactMethod
    public final void downloadFile(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        showLog("UGRNDownloadModule", "downloadFile called");
        NativeDownloadTaskParams nativeDownloadTaskParams = ParamParsersKt.toNativeDownloadTaskParams(params);
        if (nativeDownloadTaskParams.getRequestId().length() == 0 || nativeDownloadTaskParams.getUrl().length() == 0 || nativeDownloadTaskParams.getFileDir().length() == 0 || nativeDownloadTaskParams.getFileName().length() == 0) {
            showLog("UGRNDownloadModule", "downloadFile error: The parameters are incomplete");
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 100, "The parameters are incomplete"), new u(6)));
        } else {
            initControllerIfNeeded();
            kotlinx.coroutines.D.A(getModuleScope(), null, null, new AnonymousClass2(nativeDownloadTaskParams, promise, null), 3);
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "UGRNDownloadModule";
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleCleanup() {
        showLog("UGRNDownloadModule", "onModuleCleanup");
        com.ugreen.rnmodule.ear.controller.z zVar = this.downloadController;
        if (zVar != null) {
            zVar.c.clear();
            zVar.f29587d.clear();
            zVar.f29588e.clear();
        }
        this.downloadController = null;
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleResume() {
        super.onModuleResume();
        initControllerIfNeeded();
    }
}
