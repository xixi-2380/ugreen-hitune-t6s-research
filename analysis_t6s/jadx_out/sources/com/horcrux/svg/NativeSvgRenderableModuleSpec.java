package com.horcrux.svg;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class NativeSvgRenderableModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "RNSVGRenderableModule";

    public NativeSvgRenderableModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    @p133k3.a
    public abstract WritableMap getBBox(Double d10, ReadableMap readableMap);

    @ReactMethod(isBlockingSynchronousMethod = true)
    @p133k3.a
    public abstract WritableMap getCTM(Double d10);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNSVGRenderableModule";
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    @p133k3.a
    public abstract WritableMap getPointAtLength(Double d10, ReadableMap readableMap);

    @ReactMethod
    @p133k3.a
    public abstract void getRawResource(String str, Promise promise);

    @ReactMethod(isBlockingSynchronousMethod = true)
    @p133k3.a
    public abstract WritableMap getScreenCTM(Double d10);

    @ReactMethod(isBlockingSynchronousMethod = true)
    @p133k3.a
    public abstract double getTotalLength(Double d10);

    @ReactMethod(isBlockingSynchronousMethod = true)
    @p133k3.a
    public abstract boolean isPointInFill(Double d10, ReadableMap readableMap);

    @ReactMethod(isBlockingSynchronousMethod = true)
    @p133k3.a
    public abstract boolean isPointInStroke(Double d10, ReadableMap readableMap);
}
