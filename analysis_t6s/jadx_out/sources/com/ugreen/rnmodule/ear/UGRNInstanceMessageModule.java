package com.ugreen.rnmodule.ear;

import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableMap;
import com.ugreen.rnmodule.communication.BaseRNBridge;
import com.ugreen.rnmodule.ear.model.EarMappersKt;
import com.ugreen.rnmodule.ear.model.StandardResponse;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/ugreen/rnmodule/ear/UGRNInstanceMessageModule;", "Lcom/ugreen/rnmodule/communication/BaseRNBridge;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Lkotlin/m;", "onModuleCleanup", "()V", "", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "registerApp", "(Lcom/facebook/react/bridge/Promise;)V", "postMessage", "Companion", "com/ugreen/rnmodule/ear/E", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UGRNInstanceMessageModule extends BaseRNBridge {
    public static final E Companion = new E();
    public static final String MODULE_NAME = "UGRNInstanceMessageModule";
    private static final String TAG = "UGRNInstanceMessageModule";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNInstanceMessageModule(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap postMessage$lambda$1(boolean z10) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap registerApp$lambda$0(boolean z10) {
        return null;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "UGRNInstanceMessageModule";
    }

    @ReactMethod
    public final void postMessage(Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(Boolean.TRUE, 0, "postMessage ok"), new u(15)));
    }

    @ReactMethod
    public final void registerApp(Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(Boolean.TRUE, 0, "registerApp ok"), new u(16)));
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleCleanup() {
    }
}
