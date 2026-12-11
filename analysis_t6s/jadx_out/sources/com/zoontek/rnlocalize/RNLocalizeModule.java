package com.zoontek.rnlocalize;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.text.format.DateFormat;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.module.annotations.ReactModule;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Currency;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import p306za.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@ReactModule(name = NativeRNLocalizeSpec.NAME)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\bJ\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\bJ\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/zoontek/rnlocalize/RNLocalizeModule;", "Lcom/zoontek/rnlocalize/NativeRNLocalizeSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "getName", "()Ljava/lang/String;", "getCalendar", "getCountry", "Lcom/facebook/react/bridge/WritableArray;", "getCurrencies", "()Lcom/facebook/react/bridge/WritableArray;", "getLocales", "Lcom/facebook/react/bridge/WritableMap;", "getNumberFormatSettings", "()Lcom/facebook/react/bridge/WritableMap;", "getTemperatureUnit", "getTimeZone", "", "uses24HourClock", "()Z", "usesMetricSystem", "usesAutoDateAndTime", "()Ljava/lang/Boolean;", "usesAutoTimeZone", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "Lkotlin/m;", "openAppLanguageSettings", "(Lcom/facebook/react/bridge/Promise;)V", "react-native-localize_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RNLocalizeModule extends NativeRNLocalizeSpec {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RNLocalizeModule(ReactApplicationContext reactContext) {
        super(reactContext);
        h.g(reactContext, "reactContext");
    }

    @Override // com.zoontek.rnlocalize.NativeRNLocalizeSpec
    public String getCalendar() {
        List list = a.f39608a;
        return "gregorian";
    }

    @Override // com.zoontek.rnlocalize.NativeRNLocalizeSpec
    public String getCountry() {
        List list = a.f39608a;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        h.f(reactApplicationContext, "getReactApplicationContext(...)");
        return a.a(reactApplicationContext);
    }

    @Override // com.zoontek.rnlocalize.NativeRNLocalizeSpec
    public WritableArray getCurrencies() {
        String currencyCode;
        List list = a.f39608a;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        h.f(reactApplicationContext, "getReactApplicationContext(...)");
        ArrayList arrayListD = a.d(reactApplicationContext);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator it = arrayListD.iterator();
        while (it.hasNext()) {
            String str = "";
            try {
                Currency currency = Currency.getInstance((Locale) it.next());
                if (currency != null && (currencyCode = currency.getCurrencyCode()) != null) {
                    str = currencyCode;
                }
            } catch (Exception unused) {
            }
            if (str.length() > 0 && linkedHashSet.add(str)) {
                writableArrayCreateArray.pushString(str);
            }
        }
        if (writableArrayCreateArray.size() == 0) {
            writableArrayCreateArray.pushString("USD");
        }
        return writableArrayCreateArray;
    }

    @Override // com.zoontek.rnlocalize.NativeRNLocalizeSpec
    public WritableArray getLocales() {
        List list = a.f39608a;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        h.f(reactApplicationContext, "getReactApplicationContext(...)");
        ArrayList<Locale> arrayListD = a.d(reactApplicationContext);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        WritableArray writableArrayCreateArray = Arguments.createArray();
        String strA = a.a(reactApplicationContext);
        for (Locale locale : arrayListD) {
            String language = locale.getLanguage();
            if (language != null) {
                int iHashCode = language.hashCode();
                if (iHashCode != 3365) {
                    if (iHashCode != 3374) {
                        if (iHashCode == 3391 && language.equals("ji")) {
                            language = "yi";
                        }
                    } else if (language.equals("iw")) {
                        language = "he";
                    }
                } else if (language.equals("in")) {
                    language = "id";
                }
            }
            String script = locale.getScript();
            if (script.length() == 0) {
                script = "";
            }
            String strB = a.b(locale);
            if (strB.length() == 0) {
                strB = strA;
            }
            h.d(language);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(language);
            if (script.length() > 0) {
                sb2.append("-".concat(script));
            }
            sb2.append("-".concat(strB));
            String string = sb2.toString();
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("languageCode", language);
            writableMapCreateMap.putString("countryCode", strB);
            writableMapCreateMap.putString("languageTag", string);
            writableMapCreateMap.putBoolean("isRTL", TextUtils.getLayoutDirectionFromLocale(locale) == 1);
            if (script.length() > 0) {
                writableMapCreateMap.putString("scriptCode", script);
            }
            if (linkedHashSet.add(string)) {
                writableArrayCreateArray.pushMap(writableMapCreateMap);
            }
        }
        return writableArrayCreateArray;
    }

    @Override // com.zoontek.rnlocalize.NativeRNLocalizeSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return NativeRNLocalizeSpec.NAME;
    }

    @Override // com.zoontek.rnlocalize.NativeRNLocalizeSpec
    public WritableMap getNumberFormatSettings() {
        List list = a.f39608a;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        h.f(reactApplicationContext, "getReactApplicationContext(...)");
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(a.c(reactApplicationContext));
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("decimalSeparator", String.valueOf(decimalFormatSymbols.getDecimalSeparator()));
        writableMapCreateMap.putString("groupingSeparator", String.valueOf(decimalFormatSymbols.getGroupingSeparator()));
        return writableMapCreateMap;
    }

    @Override // com.zoontek.rnlocalize.NativeRNLocalizeSpec
    public String getTemperatureUnit() {
        List list = a.f39608a;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        h.f(reactApplicationContext, "getReactApplicationContext(...)");
        return a.e(reactApplicationContext);
    }

    @Override // com.zoontek.rnlocalize.NativeRNLocalizeSpec
    public String getTimeZone() {
        List list = a.f39608a;
        String id2 = TimeZone.getDefault().getID();
        h.f(id2, "getID(...)");
        return id2;
    }

    @Override // com.zoontek.rnlocalize.NativeRNLocalizeSpec
    public void openAppLanguageSettings(Promise promise) {
        h.g(promise, "promise");
        List list = a.f39608a;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        h.f(reactApplicationContext, "getReactApplicationContext(...)");
        if (Build.VERSION.SDK_INT < 33) {
            promise.reject("unsupported", "openAppLanguageSettings is supported only on Android 13+");
            return;
        }
        try {
            String packageName = reactApplicationContext.getPackageName();
            Intent intent = new Intent();
            intent.setAction("android.settings.APP_LOCALE_SETTINGS");
            intent.setData(Uri.fromParts("package", packageName, null));
            Activity currentActivity = reactApplicationContext.getCurrentActivity();
            if (currentActivity != null) {
                currentActivity.startActivity(intent);
            }
            promise.resolve(Boolean.TRUE);
        } catch (Exception e10) {
            promise.reject("E_INVALID_ACTIVITY", e10);
        }
    }

    @Override // com.zoontek.rnlocalize.NativeRNLocalizeSpec
    public boolean uses24HourClock() {
        List list = a.f39608a;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        h.f(reactApplicationContext, "getReactApplicationContext(...)");
        return DateFormat.is24HourFormat(reactApplicationContext);
    }

    @Override // com.zoontek.rnlocalize.NativeRNLocalizeSpec
    public Boolean usesAutoDateAndTime() {
        List list = a.f39608a;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        h.f(reactApplicationContext, "getReactApplicationContext(...)");
        return Boolean.valueOf(Settings.Global.getInt(reactApplicationContext.getContentResolver(), "auto_time", 0) != 0);
    }

    @Override // com.zoontek.rnlocalize.NativeRNLocalizeSpec
    public Boolean usesAutoTimeZone() {
        List list = a.f39608a;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        h.f(reactApplicationContext, "getReactApplicationContext(...)");
        return Boolean.valueOf(Settings.Global.getInt(reactApplicationContext.getContentResolver(), "auto_time_zone", 0) != 0);
    }

    @Override // com.zoontek.rnlocalize.NativeRNLocalizeSpec
    public boolean usesMetricSystem() {
        List list = a.f39608a;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        h.f(reactApplicationContext, "getReactApplicationContext(...)");
        return !a.f39609b.contains(a.a(reactApplicationContext));
    }
}
