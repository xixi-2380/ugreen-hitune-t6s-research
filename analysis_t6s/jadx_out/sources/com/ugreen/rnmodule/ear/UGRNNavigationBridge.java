package com.ugreen.rnmodule.ear;

import android.app.Activity;
import android.content.Intent;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.ugreen.rnmodule.communication.BaseRNBridge;
import com.ugreen.rnmodule.ear.model.EarMappersKt;
import com.ugreen.rnmodule.ear.model.NavigationPageParams;
import com.ugreen.rnmodule.ear.model.ParamParsersKt;
import com.ugreen.rnmodule.ear.model.StandardResponse;
import kotlin.Metadata;
import kotlin.Result;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 #2\u00020\u0001:\u0001$B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0018\u0010\u000fR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/ugreen/rnmodule/ear/UGRNNavigationBridge;", "Lcom/ugreen/rnmodule/communication/BaseRNBridge;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Landroid/app/Activity;", "getCurrentActivityInstance", "()Landroid/app/Activity;", "", "launchMimiProfile", "()Ljava/lang/String;", "getName", "Lkotlin/m;", "onModuleResume", "()V", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "goBack", "(Lcom/facebook/react/bridge/Promise;)V", "Lcom/facebook/react/bridge/ReadableMap;", "params", "navigationPage", "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "onModuleCleanup", "Lcom/ugreen/rnmodule/ear/controller/g;", "deviceConroller", "Lcom/ugreen/rnmodule/ear/controller/g;", "Lcom/ugreen/rnmodule/ear/controller/o;", "whiteNoiseController", "Lcom/ugreen/rnmodule/ear/controller/o;", "Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;", "getEventEmitter", "()Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;", "eventEmitter", "Companion", "com/ugreen/rnmodule/ear/J", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UGRNNavigationBridge extends BaseRNBridge {
    public static final J Companion = new J();
    private static final String MIMI_PROFILE_ACTIVITY_CLASS = "com.ugreen.mimi.presentation.MimiProfileActivity";
    public static final String MODULE_NAME = "UGRNNavigationBridge";
    private static final String TAG = "UGRNNavigationBridge";
    private com.ugreen.rnmodule.ear.controller.g deviceConroller;
    private com.ugreen.rnmodule.ear.controller.o whiteNoiseController;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNNavigationBridge(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
    }

    private final Activity getCurrentActivityInstance() {
        return getReactApplicationContext().getCurrentActivity();
    }

    private final DeviceEventManagerModule.RCTDeviceEventEmitter getEventEmitter() {
        JavaScriptModule jSModule = getReactApplicationContext().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class);
        kotlin.jvm.internal.h.f(jSModule, "getJSModule(...)");
        return (DeviceEventManagerModule.RCTDeviceEventEmitter) jSModule;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap goBack$lambda$2(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    private final String launchMimiProfile() {
        ReactApplicationContext reactApplicationContext;
        Object objM708constructorimpl;
        Activity currentActivityInstance = getCurrentActivityInstance();
        if (currentActivityInstance != null) {
            reactApplicationContext = currentActivityInstance;
        } else {
            reactApplicationContext = getReactApplicationContext();
            kotlin.jvm.internal.h.f(reactApplicationContext, "getReactApplicationContext(...)");
        }
        Intent className = new Intent().setClassName(getReactApplicationContext().getPackageName(), MIMI_PROFILE_ACTIVITY_CLASS);
        kotlin.jvm.internal.h.f(className, "setClassName(...)");
        if (className.resolveActivity(reactApplicationContext.getPackageManager()) == null) {
            return "Mimi Profile page is not available in the current application";
        }
        if (currentActivityInstance == null) {
            className.addFlags(ClientDefaults.MAX_MSG_SIZE);
        }
        try {
            reactApplicationContext.startActivity(className);
            objM708constructorimpl = Result.m708constructorimpl(kotlin.m.f33901a);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl == null) {
            return null;
        }
        String message = thM711exceptionOrNullimpl.getMessage();
        if (message != null) {
            String str = kotlin.text.q.N0(message) ? null : message;
            if (str != null) {
                return str;
            }
        }
        return "Failed to open Mimi Profile page";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap navigationPage$lambda$3(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap navigationPage$lambda$4(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap navigationPage$lambda$5(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap navigationPage$lambda$6(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "UGRNNavigationBridge";
    }

    @ReactMethod
    public final void goBack(Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        showLog("UGRNNavigationBridge", "goBack...");
        Activity currentActivityInstance = getCurrentActivityInstance();
        if (currentActivityInstance != null) {
            currentActivityInstance.runOnUiThread(new com.ugreen.rnmodule.communication.e(currentActivityInstance, 1));
        }
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 0, "receive goBack ok"), new u(23)));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @ReactMethod
    public final void navigationPage(ReadableMap params, Promise promise) {
        String strLaunchMimiProfile;
        S8.a aVar;
        S8.a aVar2;
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        try {
            NavigationPageParams navigationPageParams = ParamParsersKt.toNavigationPageParams(params);
            if (kotlin.text.q.N0(navigationPageParams.getPageType())) {
                promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, -1, "navigationPage invalid params: pageType is empty"), new u(19)));
                return;
            }
            if (this.deviceConroller == null) {
                this.deviceConroller = new com.ugreen.rnmodule.ear.controller.g();
            }
            showLog("UGRNNavigationBridge", "navigationPage pageType: " + navigationPageParams.getPageType() + ", data: " + navigationPageParams.getData());
            String pageType = navigationPageParams.getPageType();
            switch (pageType.hashCode()) {
                case -1019222763:
                    if (pageType.equals("soundPersonalization") && (strLaunchMimiProfile = launchMimiProfile()) != null) {
                        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 1703, strLaunchMimiProfile), new u(20)));
                        return;
                    }
                    break;
                case 107868:
                    if (pageType.equals("map") && this.deviceConroller != null) {
                        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
                        kotlin.jvm.internal.h.f(reactApplicationContext, "getReactApplicationContext(...)");
                        com.ugreen.rnmodule.ear.controller.g.a(reactApplicationContext);
                    }
                    break;
                case 103149417:
                    if (pageType.equals("login") && this.deviceConroller != null) {
                        if (com.th3rdwave.safeareacontext.g.f26797d == null) {
                            com.th3rdwave.safeareacontext.g.f26797d = new S9.b();
                        }
                        S9.b bVar = com.th3rdwave.safeareacontext.g.f26797d;
                        if (bVar != null && (aVar = bVar.c) != null) {
                            aVar.invoke();
                        }
                    }
                    break;
                case 1562411384:
                    if (pageType.equals("whiteNoiseLogin")) {
                        if (this.whiteNoiseController == null) {
                            this.whiteNoiseController = new com.ugreen.rnmodule.ear.controller.o();
                        }
                        if (this.whiteNoiseController != null) {
                            if (com.th3rdwave.safeareacontext.g.f26798e == null) {
                                com.th3rdwave.safeareacontext.g.f26798e = new He.d();
                            }
                            He.d dVar = com.th3rdwave.safeareacontext.g.f26798e;
                            if (dVar != null && (aVar2 = (S8.a) dVar.c) != null) {
                                aVar2.invoke();
                            }
                        }
                    }
                    break;
            }
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 0, "receive navigationPage ok"), new u(21)));
        } catch (Exception e10) {
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, -1, D0.c.k("navigationPage exception: ", e10.getMessage())), new u(22)));
        }
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleResume() {
        super.onModuleResume();
        if (this.deviceConroller == null) {
            this.deviceConroller = new com.ugreen.rnmodule.ear.controller.g();
        }
        String sourceURL = getReactApplicationContext().getSourceURL();
        if (!kotlin.jvm.internal.h.b(sourceURL, "assets://white-noise.bundle")) {
            showLog("UGRNNavigationBridge", "skip white noise callback registration, sourceUrl=" + sourceURL);
            return;
        }
        if (this.whiteNoiseController == null) {
            com.ugreen.rnmodule.ear.controller.o oVar = new com.ugreen.rnmodule.ear.controller.o();
            this.whiteNoiseController = oVar;
            if (com.th3rdwave.safeareacontext.g.f26799f == null) {
                com.th3rdwave.safeareacontext.g.f26799f = oVar;
            }
        }
        com.ugreen.rnmodule.ear.controller.o oVar2 = this.whiteNoiseController;
        if (oVar2 != null) {
            DeviceEventManagerModule.RCTDeviceEventEmitter eventEmitter = getEventEmitter();
            kotlin.jvm.internal.h.g(eventEmitter, "eventEmitter");
            oVar2.f29557a = eventEmitter;
            if (com.th3rdwave.safeareacontext.g.f26798e == null) {
                com.th3rdwave.safeareacontext.g.f26798e = new He.d();
            }
            He.d dVar = com.th3rdwave.safeareacontext.g.f26798e;
            if (dVar != null) {
                dVar.f2554d = new com.ugreen.rnmodule.ear.controller.p(oVar2, 2);
            }
            if (dVar == null) {
                com.th3rdwave.safeareacontext.g.f26798e = new He.d();
            }
            He.d dVar2 = com.th3rdwave.safeareacontext.g.f26798e;
            if (dVar2 != null) {
                dVar2.f2555e = new com.ugreen.rnmodule.ear.controller.n(oVar2, 0);
            }
            if (dVar2 == null) {
                com.th3rdwave.safeareacontext.g.f26798e = new He.d();
            }
            He.d dVar3 = com.th3rdwave.safeareacontext.g.f26798e;
            if (dVar3 != null) {
                dVar3.f2556f = new com.ugreen.rnmodule.ear.controller.n(oVar2, 1);
            }
        }
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleCleanup() {
    }
}
