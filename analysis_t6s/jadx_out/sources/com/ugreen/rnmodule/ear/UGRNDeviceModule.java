package com.ugreen.rnmodule.ear;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.ugreen.rnmodule.communication.BaseRNBridge;
import com.ugreen.rnmodule.ear.model.DeleteDeviceParams;
import com.ugreen.rnmodule.ear.model.EarMappersKt;
import com.ugreen.rnmodule.ear.model.ParamParsersKt;
import com.ugreen.rnmodule.ear.model.RenameParams;
import com.ugreen.rnmodule.ear.model.StandardResponse;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0014\u0010\u0011J!\u0010\u0015\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0015\u0010\u0011J\u000f\u0010\u0016\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0016\u0010\u000bR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/ugreen/rnmodule/ear/UGRNDeviceModule;", "Lcom/ugreen/rnmodule/communication/BaseRNBridge;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "getName", "()Ljava/lang/String;", "Lkotlin/m;", "onModuleResume", "()V", "Lcom/facebook/react/bridge/ReadableMap;", "params", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "rename", "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "deleteDevice", "updateDeviceInfo", "getInstructions", "addDevice", "onModuleCleanup", "Lcom/ugreen/rnmodule/ear/controller/g;", "deviceConroller", "Lcom/ugreen/rnmodule/ear/controller/g;", "Companion", "com/ugreen/rnmodule/ear/A", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UGRNDeviceModule extends BaseRNBridge {
    public static final A Companion = new A();
    public static final String MODULE_NAME = "UGRNDeviceModule";
    private static final String TAG = "UGRNDeviceModule";
    private com.ugreen.rnmodule.ear.controller.g deviceConroller;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNDeviceModule(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap addDevice$lambda$3(boolean z10) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putBoolean("isInDeviceList", z10);
        return writableMapCreateMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap deleteDevice$lambda$1(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap rename$lambda$0(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    @ReactMethod
    public final void addDevice(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(Boolean.TRUE, 0, "receive addDevice ok"), new u(5)));
    }

    @ReactMethod
    public final void deleteDevice(ReadableMap params, Promise promise) {
        String str;
        kotlin.jvm.internal.h.g(promise, "promise");
        if (this.deviceConroller == null) {
            this.deviceConroller = new com.ugreen.rnmodule.ear.controller.g();
        }
        DeleteDeviceParams deleteDeviceParams = ParamParsersKt.toDeleteDeviceParams(params);
        if (this.deviceConroller != null) {
            String deviceUniqueCode = deleteDeviceParams.getDeviceUniqueCode();
            String str2 = "";
            if (deviceUniqueCode == null) {
                deviceUniqueCode = "";
            }
            if (com.th3rdwave.safeareacontext.g.f26797d == null) {
                com.th3rdwave.safeareacontext.g.f26797d = new S9.b();
            }
            S9.b bVar = com.th3rdwave.safeareacontext.g.f26797d;
            if (bVar != null) {
                if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                    com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
                }
                S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
                if (aVar != null && (str = aVar.f4693b) != null) {
                    str2 = str;
                }
                com.ugreen.aiaudio.vendor.sparkchain.B b10 = bVar.f4703b;
                if (b10 != null) {
                    b10.invoke(str2, deviceUniqueCode);
                }
            }
        }
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 0, "receive deleteDevice ok"), new u(4)));
    }

    @ReactMethod
    public final void getInstructions(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "getInstructions: 待实现");
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "UGRNDeviceModule";
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleResume() {
        super.onModuleResume();
        if (this.deviceConroller == null) {
            this.deviceConroller = new com.ugreen.rnmodule.ear.controller.g();
        }
    }

    @ReactMethod
    public final void rename(ReadableMap params, Promise promise) {
        com.ugreen.aiaudio.vendor.sparkchain.B b10;
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        if (this.deviceConroller == null) {
            this.deviceConroller = new com.ugreen.rnmodule.ear.controller.g();
        }
        RenameParams renameParams = ParamParsersKt.toRenameParams(params);
        if (this.deviceConroller != null) {
            String deviceUniqueCode = renameParams.getDeviceUniqueCode();
            if (deviceUniqueCode == null) {
                deviceUniqueCode = "";
            }
            String nickname = renameParams.getName();
            kotlin.jvm.internal.h.g(nickname, "nickname");
            if (com.th3rdwave.safeareacontext.g.f26797d == null) {
                com.th3rdwave.safeareacontext.g.f26797d = new S9.b();
            }
            S9.b bVar = com.th3rdwave.safeareacontext.g.f26797d;
            if (bVar != null && (b10 = bVar.f4702a) != null) {
                b10.invoke(deviceUniqueCode, nickname);
            }
        }
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 0, "receive rename ok"), new u(3)));
    }

    @ReactMethod
    public final void updateDeviceInfo(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.reject("NOT_IMPLEMENTED", "updateDeviceInfo: 待实现");
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleCleanup() {
    }
}
