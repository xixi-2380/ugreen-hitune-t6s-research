package p306za;

import android.icu.number.NumberFormatter;
import android.icu.number.UnlocalizedNumberFormatter;
import android.icu.util.MeasureUnit;
import android.os.Build;
import android.os.LocaleList;
import androidx.core.os.c;
import androidx.core.os.d;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.collections.t;
import kotlin.jvm.internal.h;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f39608a = t.b0("BS", "BZ", "KY", "PR", "PW", "US");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f39609b = t.b0("LR", "MM", "US");

    public static String a(ReactApplicationContext reactApplicationContext) {
        String str;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            Object objInvoke = cls.getMethod(TmpConstant.PROPERTY_IDENTIFIER_GET, String.class).invoke(cls, "ro.miui.region");
            Objects.requireNonNull(objInvoke);
            str = (String) objInvoke;
        } catch (Exception unused) {
            str = "";
        }
        String strB = b(c(reactApplicationContext));
        if (str.length() > 0) {
            return str;
        }
        return strB.length() == 0 ? "US" : strB;
    }

    public static String b(Locale locale) {
        try {
            String country = locale.getCountry();
            if (h.b(country, "419")) {
                return "UN";
            }
            h.d(country);
            if (country.length() <= 0) {
                return "";
            }
            Locale locale2 = Locale.getDefault();
            h.f(locale2, "getDefault(...)");
            String upperCase = country.toUpperCase(locale2);
            h.f(upperCase, "toUpperCase(...)");
            return upperCase;
        } catch (Exception unused) {
            return "";
        }
    }

    public static Locale c(ReactApplicationContext reactApplicationContext) {
        Locale locale = reactApplicationContext.getResources().getConfiguration().getLocales().get(0);
        h.f(locale, "get(...)");
        return locale;
    }

    public static ArrayList d(ReactApplicationContext reactApplicationContext) {
        reactApplicationContext.getResources().getConfiguration();
        c cVar = c.f12676b;
        LocaleList localeList = LocaleList.getDefault();
        c cVar2 = new c(new d(localeList));
        int size = localeList.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            Locale locale = cVar2.f12677a.f12678a.get(i3);
            h.d(locale);
            arrayList.add(locale);
        }
        return arrayList;
    }

    public static String e(ReactApplicationContext reactApplicationContext) {
        if (Build.VERSION.SDK_INT < 33) {
            return f39608a.contains(a(reactApplicationContext)) ? "fahrenheit" : "celsius";
        }
        String identifier = ((UnlocalizedNumberFormatter) ((UnlocalizedNumberFormatter) NumberFormatter.with().usage("weather")).unit(MeasureUnit.CELSIUS)).locale(c(reactApplicationContext)).format(1L).getOutputUnit().getIdentifier();
        h.d(identifier);
        return x.v0(identifier, "fahrenhe", false) ? "fahrenheit" : "celsius";
    }
}
