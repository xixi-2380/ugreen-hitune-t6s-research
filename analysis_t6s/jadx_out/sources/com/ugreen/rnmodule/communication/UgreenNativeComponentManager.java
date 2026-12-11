package com.ugreen.rnmodule.communication;

import android.graphics.Color;
import android.util.Log;
import android.view.View;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.E;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0005\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u0012\u0010\u0010J!\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u0013\u0010\u0010J\u001f\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u001d\u0010\u0010J!\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u001f\u0010\u0010J'\u0010!\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050 0 H\u0016¢\u0006\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/ugreen/rnmodule/communication/UgreenNativeComponentManager;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "Lcom/ugreen/rnmodule/communication/l;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/ThemedReactContext;", "reactContext", "createViewInstance", "(Lcom/facebook/react/uimanager/ThemedReactContext;)Lcom/ugreen/rnmodule/communication/l;", "view", "text", "Lkotlin/m;", "setText", "(Lcom/ugreen/rnmodule/communication/l;Ljava/lang/String;)V", ViewProps.COLOR, "setTextColor", "setBackgroundColor", "", ViewProps.FONT_SIZE, "setFontSize", "(Lcom/ugreen/rnmodule/communication/l;F)V", "", "clickable", "setClickable", "(Lcom/ugreen/rnmodule/communication/l;Z)V", "deviceId", "setDeviceId", "status", "setDeviceStatus", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "Companion", "com/ugreen/rnmodule/communication/i", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UgreenNativeComponentManager extends SimpleViewManager<l> {
    public static final i Companion = new i();
    public static final String REACT_CLASS = "UgreenNativeComponent";
    private static final String TAG = "UgreenNativeComponent";

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Map<String, String>> getExportedCustomDirectEventTypeConstants() {
        return E.P(new Pair("onPress", E.P(new Pair("registrationName", "onPress"))), new Pair("onLongPress", E.P(new Pair("registrationName", "onLongPress"))), new Pair("onStatusChange", E.P(new Pair("registrationName", "onStatusChange"))), new Pair("onDataReceived", E.P(new Pair("registrationName", "onDataReceived"))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "UgreenNativeComponent";
    }

    @ReactProp(name = ViewProps.BACKGROUND_COLOR)
    public final void setBackgroundColor(l view, String color) {
        kotlin.jvm.internal.h.g(view, "view");
        try {
            view.setBackgroundColor(Color.parseColor(color == null ? "#FFFFFF" : color));
        } catch (Exception unused) {
            Log.e("UgreenNativeComponent", "Invalid background color: " + color);
        }
    }

    @ReactProp(defaultBoolean = true, name = "clickable")
    public final void setClickable(l view, boolean clickable) {
        kotlin.jvm.internal.h.g(view, "view");
        view.setClickable(clickable);
    }

    @ReactProp(name = "deviceId")
    public final void setDeviceId(l view, String deviceId) {
        kotlin.jvm.internal.h.g(view, "view");
        if (deviceId == null) {
            deviceId = "";
        }
        view.setDeviceId(deviceId);
    }

    @ReactProp(name = "deviceStatus")
    public final void setDeviceStatus(l view, String status) {
        kotlin.jvm.internal.h.g(view, "view");
        if (status == null) {
            status = "unknown";
        }
        view.setDeviceStatus(status);
    }

    @ReactProp(defaultFloat = 16.0f, name = ViewProps.FONT_SIZE)
    public final void setFontSize(l view, float fontSize) {
        kotlin.jvm.internal.h.g(view, "view");
        view.setFontSize(fontSize);
    }

    @ReactProp(name = "text")
    public final void setText(l view, String text) {
        kotlin.jvm.internal.h.g(view, "view");
        if (text == null) {
            text = "";
        }
        view.setText(text);
    }

    @ReactProp(name = "textColor")
    public final void setTextColor(l view, String color) {
        kotlin.jvm.internal.h.g(view, "view");
        try {
            view.setTextColor(Color.parseColor(color == null ? "#000000" : color));
        } catch (Exception unused) {
            Log.e("UgreenNativeComponent", "Invalid color: " + color);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public l createViewInstance(ThemedReactContext reactContext) {
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
        final l lVar = new l(reactContext);
        lVar.f29432a = "";
        lVar.f29433b = "unknown";
        lVar.setPadding(16, 16, 16, 16);
        lVar.setTextSize(16.0f);
        lVar.setTextColor(-16777216);
        lVar.setBackgroundColor(-1);
        lVar.setOnClickListener(new J7.b(lVar, 15));
        lVar.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.ugreen.rnmodule.communication.k
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                l lVar2 = lVar;
                Log.d("UgreenNativeView", "View long pressed for device: " + lVar2.f29432a);
                RCTEventEmitter rCTEventEmitter = lVar2.c;
                if (rCTEventEmitter == null) {
                    return true;
                }
                rCTEventEmitter.receiveEvent(lVar2.getId(), "onLongPress", lVar2.a());
                return true;
            }
        });
        return lVar;
    }
}
