package com.zoontek.rnlocalize;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p133k3.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class NativeRNLocalizeSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "RNLocalize";

    public NativeRNLocalizeSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    @a
    public abstract String getCalendar();

    @ReactMethod(isBlockingSynchronousMethod = true)
    @a
    public abstract String getCountry();

    @ReactMethod(isBlockingSynchronousMethod = true)
    @a
    public abstract WritableArray getCurrencies();

    @ReactMethod(isBlockingSynchronousMethod = true)
    @a
    public abstract WritableArray getLocales();

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    @a
    public abstract WritableMap getNumberFormatSettings();

    @ReactMethod(isBlockingSynchronousMethod = true)
    @a
    public abstract String getTemperatureUnit();

    @ReactMethod(isBlockingSynchronousMethod = true)
    @a
    public abstract String getTimeZone();

    @ReactMethod
    @a
    public abstract void openAppLanguageSettings(Promise promise);

    @ReactMethod(isBlockingSynchronousMethod = true)
    @a
    public abstract boolean uses24HourClock();

    @ReactMethod(isBlockingSynchronousMethod = true)
    @a
    public abstract Boolean usesAutoDateAndTime();

    @ReactMethod(isBlockingSynchronousMethod = true)
    @a
    public abstract Boolean usesAutoTimeZone();

    @ReactMethod(isBlockingSynchronousMethod = true)
    @a
    public abstract boolean usesMetricSystem();
}
