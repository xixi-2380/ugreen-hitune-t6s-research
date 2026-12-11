package com.zmxv.RNSound;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p133k3.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class NativeSoundAndroidSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "RNSound";

    public NativeSoundAndroidSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactMethod
    @a
    public abstract void addListener(String str);

    @ReactMethod
    @a
    public abstract void getCurrentTime(double d10, Callback callback);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNSound";
    }

    @ReactMethod
    @a
    public abstract void getSystemVolume(Callback callback);

    @ReactMethod
    @a
    public abstract void pause(double d10, Callback callback);

    @ReactMethod
    @a
    public abstract void play(double d10, Callback callback);

    @ReactMethod
    @a
    public abstract void prepare(String str, double d10, ReadableMap readableMap, Callback callback);

    @ReactMethod
    @a
    public abstract void release(double d10);

    @ReactMethod
    @a
    public abstract void removeListeners(double d10);

    @ReactMethod
    @a
    public abstract void reset(double d10);

    @ReactMethod
    @a
    public abstract void setCategory(String str, boolean z10);

    @ReactMethod
    @a
    public abstract void setCurrentTime(double d10, double d11);

    @ReactMethod
    @a
    public abstract void setLooping(double d10, boolean z10);

    @ReactMethod
    @a
    public abstract void setPitch(double d10, double d11);

    @ReactMethod
    @a
    public abstract void setSpeakerphoneOn(double d10, boolean z10);

    @ReactMethod
    @a
    public abstract void setSpeed(double d10, double d11);

    @ReactMethod
    @a
    public abstract void setSystemVolume(double d10);

    @ReactMethod
    @a
    public abstract void setVolume(double d10, double d11, double d12);

    @ReactMethod
    @a
    public abstract void stop(double d10, Callback callback);
}
