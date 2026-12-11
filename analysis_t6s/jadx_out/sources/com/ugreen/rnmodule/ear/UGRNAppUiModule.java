package com.ugreen.rnmodule.ear;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.tencent.mars.xlog.Log;
import com.ugreen.codegen.NativeAppUiModuleSpec;
import com.ugreen.rnmodule.ear.model.HomeBarRectType;
import com.ugreen.rnmodule.ear.model.StandardResponse;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/ugreen/rnmodule/ear/UGRNAppUiModule;", "Lcom/ugreen/codegen/NativeAppUiModuleSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "getName", "()Ljava/lang/String;", "", "visible", "Lkotlin/m;", "setHomeTabBarVisible", "(Z)V", "Lcom/facebook/react/bridge/WritableMap;", "getHomeTabBarRect", "()Lcom/facebook/react/bridge/WritableMap;", "Lcom/ugreen/rnmodule/ear/controller/o;", "whiteNoiseController", "Lcom/ugreen/rnmodule/ear/controller/o;", "Companion", "com/ugreen/rnmodule/ear/r", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UGRNAppUiModule extends NativeAppUiModuleSpec {
    public static final r Companion = new r();
    public static final String MODULE_NAME = "UGRNAppUiModule";
    private static final String TAG = "UGRNAppUiModule";
    private com.ugreen.rnmodule.ear.controller.o whiteNoiseController;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNAppUiModule(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
    }

    @Override // com.ugreen.codegen.NativeAppUiModuleSpec
    public WritableMap getHomeTabBarRect() {
        HomeBarRectType homeBarRectType;
        if (this.whiteNoiseController == null) {
            this.whiteNoiseController = new com.ugreen.rnmodule.ear.controller.o();
        }
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i("UGRNAppUiModule", "getHomeTabBarRect...");
        if (this.whiteNoiseController != null) {
            if (com.th3rdwave.safeareacontext.g.f26798e == null) {
                com.th3rdwave.safeareacontext.g.f26798e = new He.d();
            }
            He.d dVar = com.th3rdwave.safeareacontext.g.f26798e;
            if (dVar != null) {
                S8.a aVar = (S8.a) dVar.f2553b;
                homeBarRectType = aVar != null ? (HomeBarRectType) aVar.invoke() : new HomeBarRectType(0, 0, 0, 0);
            } else {
                homeBarRectType = null;
            }
            kotlin.jvm.internal.h.d(homeBarRectType);
        } else {
            homeBarRectType = null;
        }
        Log.i("UGRNAppUiModule", "getHomeTabBarRect(px) height: " + (homeBarRectType != null ? Integer.valueOf(homeBarRectType.getHeight()) : null) + ", width: " + (homeBarRectType != null ? Integer.valueOf(homeBarRectType.getWidth()) : null) + ", x: " + (homeBarRectType != null ? Integer.valueOf(homeBarRectType.getX()) : null) + ", y: " + (homeBarRectType != null ? Integer.valueOf(homeBarRectType.getY()) : null));
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        kotlin.jvm.internal.h.f(reactApplicationContext, "getReactApplicationContext(...)");
        int height = homeBarRectType != null ? (int) ((homeBarRectType.getHeight() / reactApplicationContext.getResources().getDisplayMetrics().density) + 0.5f) : 0;
        int width = homeBarRectType != null ? (int) ((homeBarRectType.getWidth() / reactApplicationContext.getResources().getDisplayMetrics().density) + 0.5f) : 0;
        int x = homeBarRectType != null ? (int) ((homeBarRectType.getX() / reactApplicationContext.getResources().getDisplayMetrics().density) + 0.5f) : 0;
        int y6 = homeBarRectType != null ? (int) ((homeBarRectType.getY() / reactApplicationContext.getResources().getDisplayMetrics().density) + 0.5f) : 0;
        StringBuilder sbL = androidx.media3.common.d.l(height, width, "getHomeTabBarRect(dp) height: ", ", width: ", ", x: ");
        sbL.append(x);
        sbL.append(", y: ");
        sbL.append(y6);
        Log.i("UGRNAppUiModule", sbL.toString());
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("height", height);
        writableMapCreateMap.putInt("width", width);
        writableMapCreateMap.putInt("x", x);
        writableMapCreateMap.putInt("y", y6);
        return writableMapCreateMap;
    }

    @Override // com.ugreen.codegen.NativeAppUiModuleSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "UGRNAppUiModule";
    }

    @Override // com.ugreen.codegen.NativeAppUiModuleSpec
    public void setHomeTabBarVisible(boolean visible) {
        K5.d dVar;
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i("UGRNAppUiModule", "setHomeTabBarVisible isVisible: " + visible);
        if (this.whiteNoiseController == null) {
            this.whiteNoiseController = new com.ugreen.rnmodule.ear.controller.o();
        }
        if (this.whiteNoiseController != null) {
            if (com.th3rdwave.safeareacontext.g.f26798e == null) {
                com.th3rdwave.safeareacontext.g.f26798e = new He.d();
            }
            He.d dVar2 = com.th3rdwave.safeareacontext.g.f26798e;
            if (dVar2 != null && (dVar = (K5.d) dVar2.f2552a) != null) {
                dVar.invoke(Boolean.valueOf(visible));
            }
        }
        new StandardResponse(null, 0, "receive setHomeTabBarVisible isVisible: " + visible + ", ok");
    }
}
