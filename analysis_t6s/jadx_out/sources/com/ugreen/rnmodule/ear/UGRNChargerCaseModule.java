package com.ugreen.rnmodule.ear;

import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.ugreen.rnmodule.communication.BaseRNBridge;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010#\n\u0002\b\u0005\u0018\u0000 +2\u00020\u0001:\u0001,B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\u000fJ!\u0010\u0011\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0011\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u000fJ\u001f\u0010\u0016\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0016\u0010\u000fJ\u001f\u0010\u0017\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0017\u0010\u000fJ\u001f\u0010\u0018\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0018\u0010\u000fJ\u001f\u0010\u0019\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0019\u0010\u000fJ'\u0010\u0019\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0019\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u001d\u0010\u000fJ'\u0010\u001d\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u001d\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u001e\u0010\u0014J\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u001f\u0010\u0014J\u0017\u0010 \u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b \u0010\u0014J\u0017\u0010!\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b!\u0010\u0014J\u0017\u0010\"\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\"\u0010\u0014J\u0017\u0010$\u001a\u00020\r2\u0006\u0010#\u001a\u00020\u001aH\u0007¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\rH\u0014¢\u0006\u0004\b&\u0010'R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001a0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/ugreen/rnmodule/ear/UGRNChargerCaseModule;", "Lcom/ugreen/rnmodule/communication/BaseRNBridge;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/bridge/ReadableMap;", "params", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "Lkotlin/m;", "connect", "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "setWallpaper", "chooseImage", "setRemoteControlMode", "getRemoteControlMode", "(Lcom/facebook/react/bridge/Promise;)V", "setRemoteControlPreset", "checkFeatureSupport", "setLyricColor", "checkCaseUpdate", "downloadCaseFirmware", "Lcom/facebook/react/bridge/Callback;", "onProgress", "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Callback;Lcom/facebook/react/bridge/Promise;)V", "startCaseUpgrade", "cancelCaseUpgrade", "getBattery", "getWallpaper", "getLyricColor", "getRemoteControlPreset", "callback", "onCaseInfoChanged", "(Lcom/facebook/react/bridge/Callback;)V", "onModuleCleanup", "()V", "", "caseInfoChangedCallbacks", "Ljava/util/Set;", "Companion", "com/ugreen/rnmodule/ear/x", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UGRNChargerCaseModule extends BaseRNBridge {
    public static final x Companion = new x();
    public static final String MODULE_NAME = "UGRNChargerCaseModule";
    private static final String TAG = "UGRNChargerCaseModule";
    private final Set<Callback> caseInfoChangedCallbacks;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNChargerCaseModule(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
        this.caseInfoChangedCallbacks = new LinkedHashSet();
    }

    @ReactMethod
    public final void cancelCaseUpgrade(Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "cancelCaseUpgrade: 待实现");
    }

    @ReactMethod
    public final void checkCaseUpdate(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "checkCaseUpdate: 待实现");
    }

    @ReactMethod
    public final void checkFeatureSupport(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "checkFeatureSupport: 待实现");
    }

    @ReactMethod
    public final void chooseImage(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "chooseImage: 待实现");
    }

    @ReactMethod
    public final void connect(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "connect: 待实现");
    }

    @ReactMethod
    public final void downloadCaseFirmware(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "downloadCaseFirmware: 待实现");
    }

    @ReactMethod
    public final void getBattery(Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "getBattery: 待实现");
    }

    @ReactMethod
    public final void getLyricColor(Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "getLyricColor: 待实现");
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "UGRNChargerCaseModule";
    }

    @ReactMethod
    public final void getRemoteControlMode(Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "getRemoteControlMode: 待实现");
    }

    @ReactMethod
    public final void getRemoteControlPreset(Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "getRemoteControlPreset: 待实现");
    }

    @ReactMethod
    public final void getWallpaper(Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "getWallpaper: 待实现");
    }

    @ReactMethod
    public final void onCaseInfoChanged(Callback callback) {
        kotlin.jvm.internal.h.g(callback, "callback");
        this.caseInfoChangedCallbacks.add(callback);
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleCleanup() {
        this.caseInfoChangedCallbacks.clear();
    }

    @ReactMethod
    public final void setLyricColor(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "setLyricColor: 待实现");
    }

    @ReactMethod
    public final void setRemoteControlMode(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "setRemoteControlMode: 待实现");
    }

    @ReactMethod
    public final void setRemoteControlPreset(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "setRemoteControlPreset: 待实现");
    }

    @ReactMethod
    public final void setWallpaper(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "setWallpaper: 待实现");
    }

    @ReactMethod
    public final void startCaseUpgrade(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "startCaseUpgrade: 待实现");
    }

    @ReactMethod
    public final void downloadCaseFirmware(ReadableMap params, Callback onProgress, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(onProgress, "onProgress");
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "downloadCaseFirmware(onProgress): 待实现");
    }

    @ReactMethod
    public final void startCaseUpgrade(ReadableMap params, Callback onProgress, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(onProgress, "onProgress");
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "startCaseUpgrade(onProgress): 待实现");
    }
}
