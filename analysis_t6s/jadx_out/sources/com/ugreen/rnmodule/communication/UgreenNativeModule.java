package com.ugreen.rnmodule.communication;

import android.util.Log;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/ugreen/rnmodule/communication/UgreenNativeModule;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/bridge/Callback;", "callback", "Lkotlin/m;", "initialize", "(Lcom/facebook/react/bridge/Callback;)V", "Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;", "eventEmitter$delegate", "Lkotlin/Lazy;", "getEventEmitter", "()Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;", "eventEmitter", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isInitialized", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Companion", "com/ugreen/rnmodule/communication/j", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UgreenNativeModule extends ReactContextBaseJavaModule {
    public static final j Companion = new j();
    public static final String MODULE_NAME = "UgreenNativeModule";
    private static final String TAG = "UgreenNativeModule";

    /* JADX INFO: renamed from: eventEmitter$delegate, reason: from kotlin metadata */
    private final Lazy eventEmitter;
    private final AtomicBoolean isInitialized;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UgreenNativeModule(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
        this.eventEmitter = kotlin.d.b(new S8.a(this, 17));
        this.isInitialized = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DeviceEventManagerModule.RCTDeviceEventEmitter eventEmitter_delegate$lambda$0(UgreenNativeModule ugreenNativeModule) {
        return (DeviceEventManagerModule.RCTDeviceEventEmitter) ugreenNativeModule.getReactApplicationContext().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class);
    }

    private final DeviceEventManagerModule.RCTDeviceEventEmitter getEventEmitter() {
        Object value = this.eventEmitter.getValue();
        kotlin.jvm.internal.h.f(value, "getValue(...)");
        return (DeviceEventManagerModule.RCTDeviceEventEmitter) value;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "UgreenNativeModule";
    }

    @ReactMethod
    public final void initialize(Callback callback) {
        kotlin.jvm.internal.h.g(callback, "callback");
        Log.d("UgreenNativeModule", "UgreenNativeModule initializing...");
        try {
            this.isInitialized.set(true);
            callback.invoke("success", "UgreenNativeModule initialized with four data source bridges");
            Log.d("UgreenNativeModule", "UgreenNativeModule initialized successfully");
        } catch (Exception e10) {
            Log.e("UgreenNativeModule", "Error initializing module: " + e10.getMessage());
            callback.invoke(com.quick.qt.analytics.pro.j.ai, D0.c.k("Failed to initialize module: ", e10.getMessage()));
        }
    }
}
