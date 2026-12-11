package com.ugreen.iot.base;

import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.IntentFilter;
import android.view.ViewStub;
import com.bumptech.glide.load.resource.bitmap.y;
import com.tencent.bugly.crashreport.CrashReport;
import com.tencent.mars.xlog.Log;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.text.x;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f28382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final E9.a f28383b = new E9.a(19);

    /* JADX WARN: Code duplicated, block: B:45:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:84:0x0177  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void a(String str) {
        Locale locale;
        String country;
        String strR0 = x.r0('_', kotlin.text.q.l1(str).toString(), Soundex.SILENT_MARKER);
        Locale ROOT = Locale.ROOT;
        kotlin.jvm.internal.h.f(ROOT, "ROOT");
        String lowerCase = strR0.toLowerCase(ROOT);
        kotlin.jvm.internal.h.f(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -371515459:
                if (!lowerCase.equals("zh-hans")) {
                    lowerCase = "en";
                } else {
                    lowerCase = "zh-Hans";
                }
                break;
            case 3121:
                if (!lowerCase.equals("ar")) {
                    lowerCase = "en";
                }
                break;
            case 3201:
                if (!lowerCase.equals("de")) {
                    lowerCase = "en";
                }
                break;
            case 3241:
                if (!lowerCase.equals("en")) {
                    lowerCase = "en";
                }
                break;
            case 3246:
                if (!lowerCase.equals("es")) {
                    lowerCase = "en";
                }
                break;
            case 3276:
                if (!lowerCase.equals("fr")) {
                    lowerCase = "en";
                }
                break;
            case 3355:
                if (!lowerCase.equals("id")) {
                    lowerCase = "en";
                } else {
                    lowerCase = "id";
                }
                break;
            case 3365:
                if (!lowerCase.equals("in")) {
                    lowerCase = "en";
                } else {
                    lowerCase = "id";
                }
                break;
            case 3383:
                if (!lowerCase.equals("ja")) {
                    lowerCase = "en";
                }
                break;
            case 3428:
                if (!lowerCase.equals("ko")) {
                    lowerCase = "en";
                }
                break;
            case 3588:
                if (!lowerCase.equals("pt")) {
                    lowerCase = "en";
                }
                break;
            case 3651:
                if (!lowerCase.equals("ru")) {
                    lowerCase = "en";
                }
                break;
            case 3700:
                if (!lowerCase.equals("th")) {
                    lowerCase = "en";
                }
                break;
            case 3710:
                if (!lowerCase.equals("tr")) {
                    lowerCase = "en";
                }
                break;
            case 3763:
                if (!lowerCase.equals("vi")) {
                    lowerCase = "en";
                }
                break;
            case 3886:
                if (!lowerCase.equals("zh")) {
                    lowerCase = "en";
                } else {
                    lowerCase = "zh-Hans";
                }
                break;
            case 106936505:
                lowerCase = !lowerCase.equals("pt-br") ? "en" : "pt-BR";
                break;
            case 115814250:
                if (!lowerCase.equals("zh-cn")) {
                    lowerCase = "en";
                } else {
                    lowerCase = "zh-Hans";
                }
                break;
            case 313729147:
                if (!lowerCase.equals("zh-hans-cn")) {
                    lowerCase = "en";
                } else {
                    lowerCase = "zh-Hans";
                }
                break;
            default:
                lowerCase = "en";
                break;
        }
        androidx.core.os.c cVarB = p107i.o.b();
        kotlin.jvm.internal.h.f(cVarB, "getApplicationLocales(...)");
        androidx.core.os.d dVar = cVarB.f12677a;
        if (dVar.f12678a.isEmpty() || (locale = dVar.f12678a.get(0)) == null) {
            locale = Locale.getDefault();
        }
        kotlin.jvm.internal.h.d(locale);
        Locale localeForLanguageTag = Locale.forLanguageTag(lowerCase);
        String language = localeForLanguageTag.getLanguage();
        kotlin.jvm.internal.h.f(language, "getLanguage(...)");
        String strB = b(language);
        String language2 = locale.getLanguage();
        kotlin.jvm.internal.h.f(language2, "getLanguage(...)");
        if (strB.equals(b(language2))) {
            if (!strB.equals("zh") || !x.n0(localeForLanguageTag.getScript(), "Hans", true)) {
                country = localeForLanguageTag.getCountry();
                kotlin.jvm.internal.h.d(country);
                if (kotlin.text.q.N0(country) || country.equalsIgnoreCase(locale.getCountry())) {
                    return;
                }
            } else if (!x.n0(locale.getScript(), "Hant", true)) {
                Set setU0 = kotlin.collections.p.U0(new String[]{"TW", "HK", "MO"});
                String country2 = locale.getCountry();
                kotlin.jvm.internal.h.f(country2, "getCountry(...)");
                String upperCase = country2.toUpperCase(ROOT);
                kotlin.jvm.internal.h.f(upperCase, "toUpperCase(...)");
                if (!setU0.contains(upperCase)) {
                    country = localeForLanguageTag.getCountry();
                    kotlin.jvm.internal.h.d(country);
                    if (kotlin.text.q.N0(country)) {
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
        p107i.o.l(androidx.core.os.c.a(lowerCase));
    }

    public static String b(String str) {
        Locale ROOT = Locale.ROOT;
        kotlin.jvm.internal.h.f(ROOT, "ROOT");
        String lowerCase = str.toLowerCase(ROOT);
        kotlin.jvm.internal.h.f(lowerCase, "toLowerCase(...)");
        if (lowerCase.equals("in")) {
            return "id";
        }
        String lowerCase2 = str.toLowerCase(ROOT);
        kotlin.jvm.internal.h.f(lowerCase2, "toLowerCase(...)");
        return lowerCase2;
    }

    public static void c(Application application) {
        if (f28382a) {
            return;
        }
        J5.e eVar = J5.d.f2913a;
        if (((Application) eVar.f2916b) == null) {
            eVar.f2916b = application;
            if (eVar.c()) {
                eVar.f2919f = (BluetoothManager) ((Application) eVar.f2916b).getSystemService("bluetooth");
            }
            eVar.f2917d = BluetoothAdapter.getDefaultAdapter();
            eVar.f2918e = new y(9);
            eVar.c = new p192p2.d(3);
        }
        String str = p128ja.k.f33531a;
        if (p128ja.k.f33532b == null) {
            p128ja.k.f33532b = new p128ja.a();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_STARTED");
            intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
            intentFilter.addAction("android.bluetooth.device.action.FOUND");
            intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
            intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
            application.registerReceiver(p128ja.k.f33532b, intentFilter);
            p128ja.k.p("registerReceiver");
        }
        if (p128ja.k.f33534e == null) {
            p128ja.k.f33534e = p128ja.k.i(application);
        }
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i("DiffCode", "domestic init");
        String str2 = "";
        CrashReport.initCrashReport(application, "882c825390", false);
        String strJ = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info").j("userId", "");
        if (strJ == null) {
            strJ = "";
        }
        if (!kotlin.text.q.N0(strJ)) {
            String strJ2 = p000a.b.J(strJ);
            str2 = strJ2 != null ? strJ2 : "";
            CrashReport.setUserId(str2);
        }
        Log.i("DiffCode", "domestic crashReport userIdHash: ".concat(str2));
        com.ugreen.iot.mimi.data.i iVar = new com.ugreen.iot.mimi.data.i();
        com.ugreen.mimi.api.f fVar = com.ugreen.mimi.api.f.f29328a;
        UGSDKInitializer$initMimiFeature$1 uGSDKInitializer$initMimiFeature$1 = new UGSDKInitializer$initMimiFeature$1(com.ugreen.iot.utils.r.f29098a);
        com.ugreen.iot.mimi.data.d dVar = com.ugreen.iot.mimi.data.d.f28412a;
        com.ugreen.mimi.api.g gVar = new com.ugreen.mimi.api.g(iVar, uGSDKInitializer$initMimiFeature$1);
        if (com.ugreen.mimi.api.f.f29329b == null) {
            synchronized (fVar) {
                if (com.ugreen.mimi.api.f.f29329b == null) {
                    com.ugreen.mimi.api.d dVar2 = new com.ugreen.mimi.api.d(application, gVar, iVar);
                    com.ugreen.mimi.api.f.c = uGSDKInitializer$initMimiFeature$1;
                    com.ugreen.mimi.api.f.f29329b = dVar2;
                }
            }
        }
        Lazy lazy = com.ugreen.common.session.c.f27675e;
        com.ugreen.common.session.c cVarM = p000a.a.M();
        cVarM.f27676a.add(iVar);
        cVarM.f27676a.add(com.ugreen.mimi.api.h.f29332a);
        com.ugreen.unisdk.h6magic.custom.ota.a.f29877b = dVar;
        com.ugreen.common.session.c cVarM2 = p000a.a.M();
        E9.a aVar = f28383b;
        cVarM2.getClass();
        cVarM2.f27678d.add(aVar);
        f28382a = true;
    }

    public static final void d(ViewStub viewStub, boolean z10) {
        kotlin.jvm.internal.h.g(viewStub, "<this>");
        if (z10 && viewStub.getParent() != null) {
            viewStub.inflate();
            return;
        }
        if (z10 && viewStub.getParent() == null) {
            viewStub.setVisibility(0);
        } else {
            if (z10 || viewStub.getParent() != null) {
                return;
            }
            viewStub.setVisibility(8);
        }
    }
}
