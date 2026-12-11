package com.ugreen.rnmodule.ear;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.ugreen.rnmodule.communication.BaseRNBridge;
import com.ugreen.rnmodule.ear.model.ApiBooleanResult;
import com.ugreen.rnmodule.ear.model.EarMappersKt;
import com.ugreen.rnmodule.ear.model.OtaCheckData;
import com.ugreen.rnmodule.ear.model.OtaCheckParams;
import com.ugreen.rnmodule.ear.model.OtaDownloadData;
import com.ugreen.rnmodule.ear.model.OtaDownloadParams;
import com.ugreen.rnmodule.ear.model.OtaReleaseParams;
import com.ugreen.rnmodule.ear.model.OtaStartParams;
import com.ugreen.rnmodule.ear.model.ParamParsersKt;
import com.ugreen.rnmodule.ear.model.StandardResponse;
import java.io.File;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000  2\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0014\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0016\u0010\u0011J!\u0010\u0017\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0017\u0010\u0011J\u000f\u0010\u0018\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0018\u0010\u000bR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/ugreen/rnmodule/ear/UGRNEarphoneOtaModule;", "Lcom/ugreen/rnmodule/communication/BaseRNBridge;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "getName", "()Ljava/lang/String;", "Lkotlin/m;", "onModuleResume", "()V", "Lcom/facebook/react/bridge/ReadableMap;", "params", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "checkUpdate", "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "Lcom/facebook/react/bridge/Callback;", "onProgress", "downloadFirmware", "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Callback;Lcom/facebook/react/bridge/Promise;)V", "startUpgrade", "releaseOta", "onModuleCleanup", "Lcom/ugreen/rnmodule/ear/controller/q;", "otaController", "Lcom/ugreen/rnmodule/ear/controller/q;", "Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;", "getEventEmitter", "()Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;", "eventEmitter", "Companion", "com/ugreen/rnmodule/ear/C", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UGRNEarphoneOtaModule extends BaseRNBridge {
    public static final C Companion = new C();
    public static final String MODULE_NAME = "UGRNEarphoneOtaModule";
    private static final String TAG = "UGRNEarphoneOtaModule";
    private com.ugreen.rnmodule.ear.controller.q otaController;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNEarphoneOtaModule(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
    }

    private static final kotlin.m checkUpdate$lambda$0(ApiBooleanResult result) {
        kotlin.jvm.internal.h.g(result, "result");
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap checkUpdate$lambda$1(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m downloadFirmware$lambda$3(Callback callback, int i3) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt(ReactProgressBarViewManager.PROP_PROGRESS, i3);
        if (callback != null) {
            callback.invoke(writableMapCreateMap);
        }
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m downloadFirmware$lambda$5(Promise promise, ApiBooleanResult result) {
        kotlin.jvm.internal.h.g(result, "result");
        promise.resolve(EarMappersKt.toWritableMap(result, new u(11)));
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap downloadFirmware$lambda$5$lambda$4(OtaDownloadData it) {
        kotlin.jvm.internal.h.g(it, "it");
        return EarMappersKt.toWritableMap(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap downloadFirmware$lambda$6(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    private final DeviceEventManagerModule.RCTDeviceEventEmitter getEventEmitter() {
        JavaScriptModule jSModule = getReactApplicationContext().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class);
        kotlin.jvm.internal.h.f(jSModule, "getJSModule(...)");
        return (DeviceEventManagerModule.RCTDeviceEventEmitter) jSModule;
    }

    private static final kotlin.m releaseOta$lambda$9(Promise promise, StandardResponse resp) {
        kotlin.jvm.internal.h.g(resp, "resp");
        promise.resolve(EarMappersKt.toWritableMap(resp, new u(14)));
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap releaseOta$lambda$9$lambda$8(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap startUpgrade$lambda$7(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    @ReactMethod
    public final void checkUpdate(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        if (this.otaController == null) {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            kotlin.jvm.internal.h.f(reactApplicationContext, "getReactApplicationContext(...)");
            this.otaController = new com.ugreen.rnmodule.ear.controller.q(reactApplicationContext, getModuleScope());
        }
        OtaCheckParams params2 = ParamParsersKt.toOtaCheckParams(params);
        com.ugreen.rnmodule.ear.controller.q qVar = this.otaController;
        if (qVar != null) {
            kotlin.jvm.internal.h.g(params2, "params");
            if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
            }
            S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
            if (aVar != null && aVar.f4700l) {
                qVar.f29564f.n(com.ugreen.common.g.f27625E, true);
            }
            checkUpdate$lambda$0(new ApiBooleanResult(true, new OtaCheckData(false, null, null, null, null, null, null, 124, null), null));
        }
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 0, "receive checkUpdate ok"), new u(12)));
    }

    @ReactMethod
    public final void downloadFirmware(ReadableMap params, Callback onProgress, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        if (this.otaController == null) {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            kotlin.jvm.internal.h.f(reactApplicationContext, "getReactApplicationContext(...)");
            this.otaController = new com.ugreen.rnmodule.ear.controller.q(reactApplicationContext, getModuleScope());
        }
        OtaDownloadParams otaDownloadParams = ParamParsersKt.toOtaDownloadParams(params);
        com.ugreen.rnmodule.ear.controller.q qVar = this.otaController;
        if (qVar != null) {
            qVar.a(otaDownloadParams, new K5.d(onProgress, 26), new K5.d(promise, 27));
        }
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 0, "receive downloadFirmware ok"), new u(10)));
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "UGRNEarphoneOtaModule";
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleResume() {
        super.onModuleResume();
        if (this.otaController == null) {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            kotlin.jvm.internal.h.f(reactApplicationContext, "getReactApplicationContext(...)");
            this.otaController = new com.ugreen.rnmodule.ear.controller.q(reactApplicationContext, getModuleScope());
        }
    }

    @ReactMethod
    public final void releaseOta(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        if (this.otaController == null) {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            kotlin.jvm.internal.h.f(reactApplicationContext, "getReactApplicationContext(...)");
            this.otaController = new com.ugreen.rnmodule.ear.controller.q(reactApplicationContext, getModuleScope());
        }
        OtaReleaseParams params2 = ParamParsersKt.toOtaReleaseParams(params);
        if (this.otaController != null) {
            kotlin.jvm.internal.h.g(params2, "params");
            String macAddress = params2.getMacAddress();
            if (macAddress == null) {
                if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                    com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
                }
                S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
                macAddress = aVar != null ? aVar.f4692a : null;
                if (macAddress == null) {
                    macAddress = "";
                }
            }
            if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
            }
            S9.a aVar2 = com.th3rdwave.safeareacontext.g.f26796b;
            String str = aVar2 != null ? aVar2.f4693b : null;
            String strA = com.ugreen.common.a.a(str != null ? str : "");
            if (macAddress.length() > 0 && strA.length() > 0) {
                Lazy lazy = p128ja.p.f33566a;
                V8.a.b(macAddress, strA);
            }
            p128ja.p.a();
            releaseOta$lambda$9(promise, new StandardResponse(null, 0, "ok"));
        }
    }

    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object, java.util.Map] */
    @ReactMethod
    public final void startUpgrade(ReadableMap params, Promise promise) {
        int iIntValue;
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        if (this.otaController == null) {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            kotlin.jvm.internal.h.f(reactApplicationContext, "getReactApplicationContext(...)");
            this.otaController = new com.ugreen.rnmodule.ear.controller.q(reactApplicationContext, getModuleScope());
        }
        OtaStartParams params2 = ParamParsersKt.toOtaStartParams(params);
        com.ugreen.rnmodule.ear.controller.q qVar = this.otaController;
        if (qVar != null) {
            DeviceEventManagerModule.RCTDeviceEventEmitter eventEmitter = getEventEmitter();
            kotlin.jvm.internal.h.g(params2, "params");
            kotlin.jvm.internal.h.g(eventEmitter, "eventEmitter");
            if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
            }
            S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
            String str = aVar != null ? aVar.f4692a : null;
            String md5 = "";
            String str2 = str == null ? "" : str;
            String productName = params2.getProductName();
            if (productName == null) {
                if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                    com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
                }
                S9.a aVar2 = com.th3rdwave.safeareacontext.g.f26796b;
                productName = aVar2 != null ? aVar2.f4693b : null;
                if (productName == null) {
                    productName = "";
                }
            }
            if (str2.length() == 0 || productName.length() == 0) {
                eventEmitter.emit("onOtaStateChanged", com.ugreen.rnmodule.communication.h.b(kotlin.collections.E.O(new Pair("status", Boolean.FALSE), new Pair("statusCode", -1))));
            } else {
                if (params2.getOtaUpgradeType() != 0) {
                    iIntValue = params2.getOtaUpgradeType();
                } else {
                    Pair pair = (Pair) com.ugreen.common.a.f27542b.get(productName);
                    iIntValue = pair != null ? ((Number) pair.getSecond()).intValue() : 0;
                }
                String strA = com.ugreen.common.a.a(productName);
                String filePath = params2.getFilePath();
                if (filePath == null) {
                    File file = qVar.f29562d;
                    filePath = file != null ? file.getAbsolutePath() : null;
                    if (filePath == null) {
                        filePath = "";
                    }
                }
                if (params2.getMd5().length() > 0) {
                    md5 = params2.getMd5();
                } else {
                    String str3 = qVar.f29563e;
                    if (str3 != null) {
                        md5 = str3;
                    }
                }
                if (filePath.length() == 0 || md5.length() == 0) {
                    eventEmitter.emit("onOtaStateChanged", com.ugreen.rnmodule.communication.h.b(kotlin.collections.E.O(new Pair("status", Boolean.FALSE), new Pair("statusCode", -1))));
                } else {
                    Lazy lazy = p128ja.p.f33566a;
                    int i3 = iIntValue;
                    ReactApplicationContext reactApplicationContext2 = qVar.f29560a;
                    String version = params2.getVersion();
                    if (version == null) {
                        version = "3.0.0";
                    }
                    p128ja.p.b(reactApplicationContext2, str2, i3, strA, filePath, md5, version, new com.ugreen.rnmodule.ear.controller.c(3, eventEmitter, qVar), new com.ugreen.rnmodule.ear.controller.t(productName, eventEmitter, qVar));
                }
            }
        }
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 0, "receive startUpgrade ok"), new u(13)));
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleCleanup() {
    }
}
