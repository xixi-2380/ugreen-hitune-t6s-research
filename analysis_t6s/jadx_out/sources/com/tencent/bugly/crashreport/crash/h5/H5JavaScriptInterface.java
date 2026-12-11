package com.tencent.bugly.crashreport.crash.h5;

import android.webkit.JavascriptInterface;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.analytics.pro.j;
import com.tencent.bugly.crashreport.CrashReport;
import com.tencent.bugly.crashreport.inner.InnerApi;
import com.tencent.bugly.proguard.al;
import com.tencent.bugly.proguard.ap;
import com.tencent.bugly.proguard.bb;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class H5JavaScriptInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static HashSet<Integer> f26334a = new HashSet<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f26335b = null;
    private Thread c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f26336d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, String> f26337e = null;

    private H5JavaScriptInterface() {
    }

    private static bb a(String str) {
        String string;
        if (str != null && str.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                bb bbVar = new bb();
                String string2 = jSONObject.getString("projectRoot");
                bbVar.f26573a = string2;
                if (string2 == null) {
                    return null;
                }
                String string3 = jSONObject.getString(j.al);
                bbVar.f26574b = string3;
                if (string3 == null) {
                    return null;
                }
                String string4 = jSONObject.getString("url");
                bbVar.c = string4;
                if (string4 == null) {
                    return null;
                }
                String string5 = jSONObject.getString("userAgent");
                bbVar.f26575d = string5;
                if (string5 == null) {
                    return null;
                }
                String string6 = jSONObject.getString(az.f24034N);
                bbVar.f26576e = string6;
                if (string6 == null) {
                    return null;
                }
                String string7 = jSONObject.getString("name");
                bbVar.f26577f = string7;
                if (string7 == null || string7.equals(TmpConstant.GROUP_ROLE_UNKNOWN) || (string = jSONObject.getString("stacktrace")) == null) {
                    return null;
                }
                int iIndexOf = string.indexOf(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                if (iIndexOf < 0) {
                    al.d("H5 crash stack's format is wrong!", new Object[0]);
                    return null;
                }
                bbVar.f26579h = string.substring(iIndexOf + 1);
                String strSubstring = string.substring(0, iIndexOf);
                bbVar.f26578g = strSubstring;
                int iIndexOf2 = strSubstring.indexOf(":");
                if (iIndexOf2 > 0) {
                    bbVar.f26578g = bbVar.f26578g.substring(iIndexOf2 + 1);
                }
                bbVar.f26580i = jSONObject.getString("file");
                if (bbVar.f26577f == null) {
                    return null;
                }
                long j = jSONObject.getLong("lineNumber");
                bbVar.j = j;
                if (j < 0) {
                    return null;
                }
                long j2 = jSONObject.getLong("columnNumber");
                bbVar.k = j2;
                if (j2 < 0) {
                    return null;
                }
                al.a("H5 crash information is following: ", new Object[0]);
                al.a("[projectRoot]: " + bbVar.f26573a, new Object[0]);
                al.a("[context]: " + bbVar.f26574b, new Object[0]);
                al.a("[url]: " + bbVar.c, new Object[0]);
                al.a("[userAgent]: " + bbVar.f26575d, new Object[0]);
                al.a("[language]: " + bbVar.f26576e, new Object[0]);
                al.a("[name]: " + bbVar.f26577f, new Object[0]);
                al.a("[message]: " + bbVar.f26578g, new Object[0]);
                al.a("[stacktrace]: \n" + bbVar.f26579h, new Object[0]);
                al.a("[file]: " + bbVar.f26580i, new Object[0]);
                al.a("[lineNumber]: " + bbVar.j, new Object[0]);
                al.a("[columnNumber]: " + bbVar.k, new Object[0]);
                return bbVar;
            } catch (Throwable th) {
                if (!al.a(th)) {
                    th.printStackTrace();
                }
            }
        }
        return null;
    }

    public static H5JavaScriptInterface getInstance(CrashReport.a aVar) {
        String string = null;
        if (aVar == null || f26334a.contains(Integer.valueOf(aVar.hashCode()))) {
            return null;
        }
        H5JavaScriptInterface h5JavaScriptInterface = new H5JavaScriptInterface();
        f26334a.add(Integer.valueOf(aVar.hashCode()));
        Thread threadCurrentThread = Thread.currentThread();
        h5JavaScriptInterface.c = threadCurrentThread;
        if (threadCurrentThread != null) {
            StringBuilder sb2 = new StringBuilder(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            for (int i3 = 2; i3 < threadCurrentThread.getStackTrace().length; i3++) {
                StackTraceElement stackTraceElement = threadCurrentThread.getStackTrace()[i3];
                if (!stackTraceElement.toString().contains("crashreport")) {
                    sb2.append(stackTraceElement.toString());
                    sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                }
            }
            string = sb2.toString();
        }
        h5JavaScriptInterface.f26336d = string;
        HashMap map = new HashMap();
        StringBuilder sb3 = new StringBuilder();
        sb3.append((Object) aVar.c());
        map.put("[WebView] ContentDescription", sb3.toString());
        h5JavaScriptInterface.f26337e = map;
        return h5JavaScriptInterface;
    }

    @JavascriptInterface
    public void printLog(String str) {
        al.d("Log from js: %s", str);
    }

    @JavascriptInterface
    public void reportJSException(String str) {
        if (str == null) {
            al.d("Payload from JS is null.", new Object[0]);
            return;
        }
        String strC = ap.c(str.getBytes());
        String str2 = this.f26335b;
        if (str2 != null && str2.equals(strC)) {
            al.d("Same payload from js. Please check whether you've injected bugly.js more than one times.", new Object[0]);
            return;
        }
        this.f26335b = strC;
        al.d("Handling JS exception ...", new Object[0]);
        bb bbVarA = a(str);
        if (bbVarA == null) {
            al.d("Failed to parse payload.", new Object[0]);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String str3 = bbVarA.f26573a;
        if (str3 != null) {
            linkedHashMap2.put("[JS] projectRoot", str3);
        }
        String str4 = bbVarA.f26574b;
        if (str4 != null) {
            linkedHashMap2.put("[JS] context", str4);
        }
        String str5 = bbVarA.c;
        if (str5 != null) {
            linkedHashMap2.put("[JS] url", str5);
        }
        String str6 = bbVarA.f26575d;
        if (str6 != null) {
            linkedHashMap2.put("[JS] userAgent", str6);
        }
        String str7 = bbVarA.f26580i;
        if (str7 != null) {
            linkedHashMap2.put("[JS] file", str7);
        }
        long j = bbVarA.j;
        if (j != 0) {
            linkedHashMap2.put("[JS] lineNumber", Long.toString(j));
        }
        linkedHashMap.putAll(linkedHashMap2);
        linkedHashMap.putAll(this.f26337e);
        linkedHashMap.put("Java Stack", this.f26336d);
        InnerApi.postH5CrashAsync(this.c, bbVarA.f26577f, bbVarA.f26578g, bbVarA.f26579h, linkedHashMap);
    }
}
