package com.ugreen.rnmodule.ear;

import android.os.StatFs;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.ugreen.rnmodule.communication.BaseRNBridge;
import com.ugreen.rnmodule.ear.model.AvailableStorageSpaceData;
import com.ugreen.rnmodule.ear.model.EarMappersKt;
import com.ugreen.rnmodule.ear.model.GetLocationInfoParams;
import com.ugreen.rnmodule.ear.model.LocationInfoData;
import com.ugreen.rnmodule.ear.model.ParamParsersKt;
import com.ugreen.rnmodule.ear.model.StandardResponse;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0014\u0010\u000bR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/ugreen/rnmodule/ear/UGRNUniversalModule;", "Lcom/ugreen/rnmodule/communication/BaseRNBridge;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "getName", "()Ljava/lang/String;", "Lkotlin/m;", "onModuleResume", "()V", "Lcom/facebook/react/bridge/ReadableMap;", "params", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "getLocationInfo", "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "getAvailableStorageSpace", "(Lcom/facebook/react/bridge/Promise;)V", "onModuleCleanup", "Lcom/ugreen/rnmodule/ear/controller/g;", "deviceConroller", "Lcom/ugreen/rnmodule/ear/controller/g;", "Companion", "com/ugreen/rnmodule/ear/N", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UGRNUniversalModule extends BaseRNBridge {
    public static final N Companion = new N();
    public static final String MODULE_NAME = "UGRNUniversalModule";
    private static final String TAG = "UGRNUniversalModule";
    private com.ugreen.rnmodule.ear.controller.g deviceConroller;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNUniversalModule(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap getAvailableStorageSpace$lambda$2(AvailableStorageSpaceData value) {
        kotlin.jvm.internal.h.g(value, "value");
        return EarMappersKt.toWritableMap(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap getAvailableStorageSpace$lambda$3(AvailableStorageSpaceData value) {
        kotlin.jvm.internal.h.g(value, "value");
        return EarMappersKt.toWritableMap(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m getLocationInfo$lambda$1(Promise promise, String latitude, String longitude, String address) {
        kotlin.jvm.internal.h.g(latitude, "latitude");
        kotlin.jvm.internal.h.g(longitude, "longitude");
        kotlin.jvm.internal.h.g(address, "address");
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(new LocationInfoData(longitude, latitude, address), 0, "receive getLocationInfo ok"), new u(26)));
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap getLocationInfo$lambda$1$lambda$0(LocationInfoData it) {
        kotlin.jvm.internal.h.g(it, "it");
        return EarMappersKt.toWritableMap(it);
    }

    @ReactMethod
    public final void getAvailableStorageSpace(Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        try {
            long availableBytes = new StatFs(getReactApplicationContext().getFilesDir().getAbsolutePath()).getAvailableBytes();
            if (0 > availableBytes || availableBytes >= 9007199254740992L) {
                throw new IllegalArgumentException("Available storage bytes are outside the JavaScript safe integer range");
            }
            StandardResponse standardResponse = new StandardResponse(new AvailableStorageSpaceData(availableBytes), 0, "getAvailableStorageSpace ok");
            showLog("UGRNUniversalModule", "storage_space_query success=true,availableBytes=" + availableBytes);
            promise.resolve(EarMappersKt.toWritableMap(standardResponse, new u(27)));
        } catch (Exception e10) {
            StandardResponse standardResponse2 = new StandardResponse(null, 2, "getAvailableStorageSpace failed: system error");
            showLog("UGRNUniversalModule", "storage_space_query success=false,errorType=".concat(e10.getClass().getSimpleName()));
            promise.resolve(EarMappersKt.toWritableMap(standardResponse2, new u(28)));
        }
    }

    @ReactMethod
    public final void getLocationInfo(ReadableMap params, Promise promise) {
        String str;
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        GetLocationInfoParams getLocationInfoParams = ParamParsersKt.toGetLocationInfoParams(params);
        if (this.deviceConroller == null) {
            this.deviceConroller = new com.ugreen.rnmodule.ear.controller.g();
        }
        com.ugreen.rnmodule.ear.controller.g gVar = this.deviceConroller;
        if (gVar != null) {
            s sVar = new s(promise, 1);
            if (com.th3rdwave.safeareacontext.g.f26797d == null) {
                com.th3rdwave.safeareacontext.g.f26797d = new S9.b();
            }
            S9.b bVar = com.th3rdwave.safeareacontext.g.f26797d;
            if (bVar != null) {
                bVar.f4706f = sVar;
            }
        }
        if (gVar != null) {
            String mac = getLocationInfoParams.getDeviceUniqueCode();
            kotlin.jvm.internal.h.g(mac, "mac");
            if (com.th3rdwave.safeareacontext.g.f26797d == null) {
                com.th3rdwave.safeareacontext.g.f26797d = new S9.b();
            }
            S9.b bVar2 = com.th3rdwave.safeareacontext.g.f26797d;
            if (bVar2 != null) {
                if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                    com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
                }
                S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
                if (aVar == null || (str = aVar.f4693b) == null) {
                    str = "";
                }
                com.ugreen.aiaudio.vendor.sparkchain.B b10 = bVar2.f4705e;
                if (b10 != null) {
                    b10.invoke(mac, str);
                }
            }
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "UGRNUniversalModule";
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleResume() {
        super.onModuleResume();
        if (this.deviceConroller == null) {
            this.deviceConroller = new com.ugreen.rnmodule.ear.controller.g();
        }
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleCleanup() {
    }
}
