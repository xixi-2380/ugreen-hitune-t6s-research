package com.ugreen.rnmodule.ear;

import android.app.Activity;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.ugreen.rnmodule.communication.BaseRNBridge;
import com.ugreen.rnmodule.ear.model.EarMappersKt;
import com.ugreen.rnmodule.ear.model.ParamParsersKt;
import com.ugreen.rnmodule.ear.model.ShareAudioWithTextParams;
import com.ugreen.rnmodule.ear.model.ShareFileParams;
import com.ugreen.rnmodule.ear.model.ShareTextAsFileParams;
import com.ugreen.rnmodule.ear.model.ShareTextParams;
import com.ugreen.rnmodule.ear.model.StandardResponse;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0016\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0017\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0018\u0010\u000eR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/ugreen/rnmodule/ear/UGRNAIShareModule;", "Lcom/ugreen/rnmodule/communication/BaseRNBridge;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Landroid/app/Activity;", "getCurrentActivityInstance", "()Landroid/app/Activity;", "", "getName", "()Ljava/lang/String;", "Lkotlin/m;", "onModuleResume", "()V", "Lcom/facebook/react/bridge/ReadableMap;", "params", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "shareFile", "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "shareText", "shareTextAsFile", "shareAudioWithText", "onModuleCleanup", "Lcom/ugreen/rnmodule/ear/controller/v;", "controller", "Lcom/ugreen/rnmodule/ear/controller/v;", "Companion", "com/ugreen/rnmodule/ear/o", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UGRNAIShareModule extends BaseRNBridge {
    public static final C1700o Companion = new C1700o();
    public static final String MODULE_NAME = "UGRNAIShareModule";
    private static final String TAG = "UGRNAIShareModule";
    private com.ugreen.rnmodule.ear.controller.v controller;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNAIShareModule(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
    }

    private final Activity getCurrentActivityInstance() {
        return getReactApplicationContext().getCurrentActivity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap shareAudioWithText$lambda$12(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m shareAudioWithText$lambda$15(Promise promise, boolean z10, String str) {
        if (z10) {
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 0, "shareAudioWithText ok"), new C1689d(9)));
        } else {
            if (str == null) {
                str = "shareAudioWithText failed";
            }
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, -1, str), new C1689d(10)));
        }
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap shareAudioWithText$lambda$15$lambda$13(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap shareAudioWithText$lambda$15$lambda$14(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap shareFile$lambda$0(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m shareFile$lambda$3(Promise promise, boolean z10, String str) {
        if (z10) {
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 0, "shareFile ok"), new C1689d(16)));
        } else {
            if (str == null) {
                str = "shareFile failed";
            }
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, -1, str), new C1689d(17)));
        }
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap shareFile$lambda$3$lambda$1(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap shareFile$lambda$3$lambda$2(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap shareText$lambda$4(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m shareText$lambda$7(Promise promise, boolean z10, String str) {
        if (z10) {
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 0, "shareText ok"), new C1689d(6)));
        } else {
            if (str == null) {
                str = "shareText failed";
            }
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, -1, str), new C1689d(11)));
        }
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap shareText$lambda$7$lambda$5(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap shareText$lambda$7$lambda$6(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m shareTextAsFile$lambda$11(Promise promise, boolean z10, String str) {
        if (z10) {
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 0, "shareTextAsFile ok"), new C1689d(14)));
        } else {
            if (str == null) {
                str = "shareTextAsFile failed";
            }
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, -1, str), new C1689d(15)));
        }
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap shareTextAsFile$lambda$11$lambda$10(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap shareTextAsFile$lambda$11$lambda$9(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap shareTextAsFile$lambda$8(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "UGRNAIShareModule";
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleResume() {
        super.onModuleResume();
        if (this.controller == null) {
            this.controller = new com.ugreen.rnmodule.ear.controller.v();
        }
    }

    @ReactMethod
    public final void shareAudioWithText(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        if (this.controller == null) {
            this.controller = new com.ugreen.rnmodule.ear.controller.v();
        }
        Activity currentActivityInstance = getCurrentActivityInstance();
        if (currentActivityInstance == null) {
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, -1, "shareAudioWithText failed: no top Activity"), new C1689d(13)));
            return;
        }
        ShareAudioWithTextParams shareAudioWithTextParams = ParamParsersKt.toShareAudioWithTextParams(params);
        if (this.controller != null) {
            com.ugreen.rnmodule.ear.controller.v.a(getModuleScope(), currentActivityInstance, shareAudioWithTextParams, new C1699n(promise, 3));
        }
    }

    @ReactMethod
    public final void shareFile(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        if (this.controller == null) {
            this.controller = new com.ugreen.rnmodule.ear.controller.v();
        }
        Activity currentActivityInstance = getCurrentActivityInstance();
        if (currentActivityInstance == null) {
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, -1, "shareFile failed: no top Activity"), new C1689d(12)));
            return;
        }
        ShareFileParams params2 = ParamParsersKt.toShareFileParams(params);
        if (this.controller != null) {
            C1699n c1699n = new C1699n(promise, 2);
            kotlin.jvm.internal.h.g(params2, "params");
            currentActivityInstance.runOnUiThread(new com.ugreen.rnmodule.ear.controller.s(currentActivityInstance, params2, c1699n, 1));
        }
    }

    @ReactMethod
    public final void shareText(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        if (this.controller == null) {
            this.controller = new com.ugreen.rnmodule.ear.controller.v();
        }
        Activity currentActivityInstance = getCurrentActivityInstance();
        if (currentActivityInstance == null) {
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, -1, "shareText failed: no top Activity"), new C1689d(8)));
            return;
        }
        ShareTextParams params2 = ParamParsersKt.toShareTextParams(params);
        if (this.controller != null) {
            C1699n c1699n = new C1699n(promise, 1);
            kotlin.jvm.internal.h.g(params2, "params");
            currentActivityInstance.runOnUiThread(new com.ugreen.rnmodule.ear.controller.s(currentActivityInstance, params2, c1699n, 0));
        }
    }

    @ReactMethod
    public final void shareTextAsFile(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        if (this.controller == null) {
            this.controller = new com.ugreen.rnmodule.ear.controller.v();
        }
        Activity currentActivityInstance = getCurrentActivityInstance();
        if (currentActivityInstance == null) {
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, -1, "shareTextAsFile failed: no top Activity"), new C1689d(7)));
            return;
        }
        ShareTextAsFileParams shareTextAsFileParams = ParamParsersKt.toShareTextAsFileParams(params);
        if (this.controller != null) {
            com.ugreen.rnmodule.ear.controller.v.b(getModuleScope(), currentActivityInstance, shareTextAsFileParams, new C1699n(promise, 0));
        }
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleCleanup() {
    }
}
