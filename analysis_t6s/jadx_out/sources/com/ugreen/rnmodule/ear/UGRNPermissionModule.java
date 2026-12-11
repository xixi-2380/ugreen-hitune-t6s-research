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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0005\u0018\u0000  2\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0016\u0010\u000fJ\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\rH\u0014¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00170\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/ugreen/rnmodule/ear/UGRNPermissionModule;", "Lcom/ugreen/rnmodule/communication/BaseRNBridge;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/bridge/ReadableMap;", "params", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "Lkotlin/m;", "checkPermission", "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "requestPermission", "requestMultiplePermissions", "openSettings", "(Lcom/facebook/react/bridge/Promise;)V", "checkLocationServices", "checkBluetoothState", "openSystemSettings", "Lcom/facebook/react/bridge/Callback;", "callback", "onPermissionChanged", "(Lcom/facebook/react/bridge/Callback;)V", "onModuleCleanup", "()V", "", "permissionChangedCallbacks", "Ljava/util/Set;", "Companion", "com/ugreen/rnmodule/ear/K", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UGRNPermissionModule extends BaseRNBridge {
    public static final K Companion = new K();
    public static final String MODULE_NAME = "UGRNPermissionModule";
    private static final String TAG = "UGRNPermissionModule";
    private final Set<Callback> permissionChangedCallbacks;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNPermissionModule(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
        this.permissionChangedCallbacks = new LinkedHashSet();
    }

    @ReactMethod
    public final void checkBluetoothState(Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "checkBluetoothState: 待实现");
    }

    @ReactMethod
    public final void checkLocationServices(Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "checkLocationServices: 待实现");
    }

    @ReactMethod
    public final void checkPermission(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "checkPermission: 待实现");
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "UGRNPermissionModule";
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleCleanup() {
        this.permissionChangedCallbacks.clear();
    }

    @ReactMethod
    public final void onPermissionChanged(Callback callback) {
        kotlin.jvm.internal.h.g(callback, "callback");
        this.permissionChangedCallbacks.add(callback);
    }

    @ReactMethod
    public final void openSettings(Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "openSettings: 待实现");
    }

    @ReactMethod
    public final void openSystemSettings(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "openSystemSettings: 待实现");
    }

    @ReactMethod
    public final void requestMultiplePermissions(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "requestMultiplePermissions: 待实现");
    }

    @ReactMethod
    public final void requestPermission(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "requestPermission: 待实现");
    }
}
