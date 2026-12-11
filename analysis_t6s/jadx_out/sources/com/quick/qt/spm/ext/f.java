package com.quick.qt.spm.ext;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.analytics.pro.be;
import com.quick.qt.commonsdk.UMConfigure;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.spm.SpmAgent;
import io.netty.util.internal.StringUtil;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f25125a = "U4AA";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f25126b = "Umeng4Aplus";
    private static final String c = "Umeng4Aplus/1.0.0";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f25127d = "if(window.Aplus4Native && window.Aplus4Native.isAvailable)";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f25128e = "javascript:";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f25129f = "Aplus4Native.onCallBack";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f25130g = "{\"result\":{},\"msg\":\"UA_SUCCESS\",\"code\":0}";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f25131h = "{\"result\":{},\"msg\":\"UNKNOWN_API\",\"code\":1}";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Map<String, com.quick.qt.spm.ext.b> f25132i = new HashMap();
    private static com.quick.qt.spm.ext.b j = new com.quick.qt.spm.ext.e();
    private static final Object k = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static WebView f25133n;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<IWebViewJSBridgeEventListener> f25134l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Context f25135m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Object f25136o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Handler f25137p;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final f f25141a = new f();

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f25142a;

        public b(Context context) {
            this.f25142a = context;
        }

        public void a(String str) {
            SpmAgent.CALL(str);
        }

        public String b() {
            return SpmAgent.version();
        }

        public String a() {
            return SpmAgent.env();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class c extends WebViewClient {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f25145b = false;

        private c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (this.f25145b) {
                return;
            }
            this.f25145b = true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class d extends com.quick.qt.spm.ext.e {
        private d() {
        }

        @Override // com.quick.qt.spm.ext.e, com.quick.qt.spm.ext.b
        public JSONObject a(String str, String str2, JSONObject jSONObject) {
            if (jSONObject != null) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>clearGlobalProperties: params = " + jSONObject.toString());
            } else {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>clearGlobalProperties: params = null");
            }
            return a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class e extends com.quick.qt.spm.ext.e {
        private e() {
        }

        @Override // com.quick.qt.spm.ext.e, com.quick.qt.spm.ext.b
        public JSONObject a(String str, String str2, JSONObject jSONObject) {
            if (jSONObject != null) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>getGlobalProperties: params = " + jSONObject.toString());
            } else {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>getGlobalProperties: params = null");
            }
            return a();
        }
    }

    /* JADX INFO: renamed from: com.quick.qt.spm.ext.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class C0139f extends com.quick.qt.spm.ext.e {
        private C0139f() {
        }

        @Override // com.quick.qt.spm.ext.e, com.quick.qt.spm.ext.b
        public JSONObject a(String str, String str2, JSONObject jSONObject) {
            if (jSONObject != null) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>getGlobalProperty: params = " + jSONObject.toString());
            } else {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>getGlobalProperty: params = null");
            }
            return a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class g extends com.quick.qt.spm.ext.e {
        private g() {
        }

        @Override // com.quick.qt.spm.ext.e, com.quick.qt.spm.ext.b
        public JSONObject a(String str, String str2, JSONObject jSONObject) {
            if (jSONObject != null) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>getNativePageTransp: params = " + jSONObject);
            } else {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>getNativePageTransp: params = null");
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>getNativePageTransp  callback = " + str2);
            JSONObject jSONObject2 = new JSONObject();
            try {
                Map<String, Object> mapI = com.quick.qt.spm.ext.d.a().i();
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>getNativePageTransp  transpMap = " + mapI);
                JSONObject jSONObject3 = new JSONObject(mapI);
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>getNativePageTransp  transpJSON = " + jSONObject3);
                jSONObject2.put(com.quick.qt.analytics.pro.j.ap, jSONObject3);
                jSONObject2.put(az.bq, str);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("msg", "UA_SUCCESS");
                jSONObject4.put(TmpConstant.PAYLOAD_CODE, 0);
                jSONObject4.put("result", jSONObject2);
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>getNativePageTransp  result = " + jSONObject2);
                String str3 = "try{" + str2 + "(" + str + StringUtil.COMMA + jSONObject4 + ")}catch(e){}";
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>getPageProperties  JSScript = " + str3);
                f.a().b(str3);
            } catch (Exception unused) {
            }
            return a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class h extends com.quick.qt.spm.ext.e {
        private h() {
        }

        @Override // com.quick.qt.spm.ext.e, com.quick.qt.spm.ext.b
        public JSONObject a(String str, String str2, JSONObject jSONObject) {
            StringBuilder sbO = androidx.media3.common.d.o("--->>>PageAppear: sid = ", str, " ; ", str2, "; obj = ");
            sbO.append(jSONObject.toString());
            UMRTLog.i(UMRTLog.RTLOG_TAG, sbO.toString());
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>PageAppear: params = " + jSONObject.toString());
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>registerGlobalProperties: params = " + jSONObject.toString());
            com.quick.qt.spm.ext.d.a().b(e(jSONObject));
            return a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class i extends com.quick.qt.spm.ext.e {
        private i() {
        }

        @Override // com.quick.qt.spm.ext.e, com.quick.qt.spm.ext.b
        public JSONObject a(String str, String str2, JSONObject jSONObject) {
            JSONObject jSONObjectOptJSONObject;
            StringBuilder sbO = androidx.media3.common.d.o("--->>>customEvent: sid = ", str, " ; ", str2, "; obj = ");
            sbO.append(jSONObject.toString());
            UMRTLog.i(UMRTLog.RTLOG_TAG, sbO.toString());
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>customEvent: params = " + jSONObject.toString());
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>sendEvent: params = " + jSONObject.toString());
            String strOptString = (!jSONObject.has("sdkArgs") || (jSONObjectOptJSONObject = jSONObject.optJSONObject("sdkArgs")) == null) ? "unknown" : jSONObjectOptJSONObject.optString("id");
            Map<String, Object> mapA = a(jSONObject);
            if (!mapA.containsKey("spm-cnt")) {
                mapA.put("spm-cnt", com.quick.qt.spm.ext.d.a().d());
            }
            if (!mapA.containsKey("spm-pre")) {
                mapA.put("spm-pre", com.quick.qt.spm.ext.d.a().b());
            }
            if (!mapA.containsKey("spm-url")) {
                mapA.put("spm-url", com.quick.qt.spm.ext.d.a().c());
            }
            com.quick.qt.spm.ext.d.a().a(strOptString, mapA, b(jSONObject), d(jSONObject));
            return a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class j extends com.quick.qt.spm.ext.e {
        private j() {
        }

        @Override // com.quick.qt.spm.ext.e, com.quick.qt.spm.ext.b
        public JSONObject a(String str, String str2, JSONObject jSONObject) {
            JSONObject jSONObjectOptJSONObject;
            if (jSONObject != null) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>sendPV: params = " + jSONObject.toString());
            } else {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>sendPV: params = null");
            }
            String strOptString = (!jSONObject.has("sdkArgs") || (jSONObjectOptJSONObject = jSONObject.optJSONObject("sdkArgs")) == null) ? "unknown" : jSONObjectOptJSONObject.optString("id");
            Map<String, Object> mapA = a(jSONObject);
            if (mapA.containsKey("spm-cnt")) {
                com.quick.qt.spm.ext.d.a().c((String) mapA.get("spm-cnt"));
            } else {
                mapA.put("spm-cnt", com.quick.qt.spm.ext.d.a().d());
            }
            if (mapA.containsKey("spm-pre")) {
                com.quick.qt.spm.ext.d.a().a((String) mapA.get("spm-pre"));
            } else {
                mapA.put("spm-pre", com.quick.qt.spm.ext.d.a().b());
            }
            if (mapA.containsKey("spm-url")) {
                com.quick.qt.spm.ext.d.a().b((String) mapA.get("spm-url"));
            } else {
                mapA.put("spm-url", com.quick.qt.spm.ext.d.a().c());
            }
            Map<String, Object> mapB = b(jSONObject);
            Map<String, Object> mapC = c(jSONObject);
            UMRTLog.i(UMRTLog.RTLOG_TAG, "sendPV 桥接：transferMap === " + mapC);
            com.quick.qt.spm.ext.d.a().a(strOptString, mapA, mapB, d(jSONObject), mapC);
            return a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class k extends com.quick.qt.spm.ext.e {
        private k() {
        }

        @Override // com.quick.qt.spm.ext.e, com.quick.qt.spm.ext.b
        public JSONObject a(String str, String str2, JSONObject jSONObject) {
            if (jSONObject != null) {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>unregisterGlobalProperty: params = " + jSONObject.toString());
            } else {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>unregisterGlobalProperty: params = null");
            }
            Map<String, Object> mapE = e(jSONObject);
            if (mapE.containsKey("key")) {
            }
            return a();
        }
    }

    static {
        f25132i.put("sendPV", new j());
        f25132i.put("sendEvent", new i());
        f25132i.put("registerGlobalProperties", new h());
        f25132i.put("clearGlobalProperties", new d());
        f25132i.put("getGlobalProperties", new e());
        f25132i.put("getGlobalProperty", new C0139f());
        f25132i.put("unregisterGlobalProperty", new k());
        f25132i.put("getNativePageTransp", new g());
        f25132i.put("updatePageUtparam", j);
        f25132i.put("updateNextPageUtparam", j);
        f25133n = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final String str) {
        Handler handler = this.f25137p;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.quick.qt.spm.ext.f.1
                @Override // java.lang.Runnable
                public void run() {
                    if (f.f25133n != null) {
                        f.f25133n.evaluateJavascript(str, new ValueCallback<String>() { // from class: com.quick.qt.spm.ext.f.1.1
                            @Override // android.webkit.ValueCallback
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public void onReceiveValue(String str2) {
                            }
                        });
                    }
                }
            });
        }
    }

    public String c() {
        return f25133n.getClass().getName();
    }

    private f() {
        this.f25134l = new ArrayList();
        this.f25135m = null;
        this.f25136o = null;
        this.f25137p = null;
    }

    private void a(String str, ValueCallback<String> valueCallback) {
        WebView webView = f25133n;
        if (webView != null) {
            webView.evaluateJavascript(str, valueCallback);
        }
    }

    public void b() {
        if (f25133n != null) {
            f25133n.removeJavascriptInterface(f25126b);
        }
        f25133n = null;
        if (this.f25136o != null) {
            this.f25136o = null;
        }
        be.a(UMConfigure.sAppkey, false);
    }

    public void a(Context context) {
        if (context != null) {
            this.f25135m = context.getApplicationContext();
            com.quick.qt.spm.ext.d.a().a(this.f25135m);
            this.f25137p = new Handler();
        }
    }

    public static f a() {
        return a.f25141a;
    }

    public void a(WebView webView) {
        if (this.f25135m == null) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> Umeng4AplusImpl:attach mAppContext is null, pls call init first.");
            return;
        }
        if (webView != null) {
            f25133n = webView;
            try {
                f25133n.removeJavascriptInterface("searchBoxJavaBridge_");
                f25133n.removeJavascriptInterface("accessibility");
                f25133n.removeJavascriptInterface("accessibilityTraversal");
                f25133n.getSettings().setDomStorageEnabled(true);
                f25133n.getSettings().setAllowFileAccess(true);
                f25133n.getSettings().setCacheMode(-1);
                f25133n.getSettings().setDatabaseEnabled(true);
                f25133n.getSettings().setJavaScriptEnabled(true);
                f25133n.getSettings().setUserAgentString(f25133n.getSettings().getUserAgentString() + ";Umeng4Aplus/1.0.0");
                f25133n.addJavascriptInterface(new b(this.f25135m), f25126b);
                be.a(UMConfigure.sAppkey, true);
                return;
            } catch (Exception e10) {
                e10.printStackTrace();
                return;
            }
        }
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> Umeng4AplusImpl:attach: parameter is null or it is not a webview object, pls check.");
    }

    public void a(Object obj) {
        Object objInvoke;
        String str;
        if (this.f25135m == null) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> Umeng4AplusImpl:attachX5 mAppContext is null, pls call init first.");
            return;
        }
        try {
            if (obj != null) {
                String name = obj.getClass().getName();
                boolean zIsAssignableFrom = Class.forName("com.tencent.smtt.sdk.WebView").isAssignableFrom(obj.getClass());
                if ("com.tencent.smtt.sdk.WebView".equals(name) || zIsAssignableFrom) {
                    this.f25136o = obj;
                    be.a(UMConfigure.sAppkey, true);
                    try {
                        Class<?> cls = Class.forName("com.tencent.smtt.sdk.WebView");
                        Method declaredMethod = cls.getDeclaredMethod("getSettings", null);
                        if (declaredMethod == null || (objInvoke = declaredMethod.invoke(this.f25136o, null)) == null) {
                            return;
                        }
                        Class<?> cls2 = Class.forName("com.tencent.smtt.sdk.WebSettings");
                        Method declaredMethod2 = cls2.getDeclaredMethod("getUserAgentString", null);
                        if (declaredMethod2 != null) {
                            str = (String) declaredMethod2.invoke(objInvoke, null);
                        } else {
                            str = "";
                        }
                        Method declaredMethod3 = cls2.getDeclaredMethod("setUserAgentString", String.class);
                        if (declaredMethod3 != null) {
                            declaredMethod3.invoke(objInvoke, str + ";Umeng4Aplus/1.0.0");
                        }
                        Method declaredMethod4 = cls.getDeclaredMethod("addJavascriptInterface", Object.class, String.class);
                        if (declaredMethod4 != null) {
                            declaredMethod4.invoke(obj, new b(this.f25135m), f25126b);
                            this.f25136o = null;
                            return;
                        }
                        return;
                    } catch (Throwable unused) {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> Umeng4AplusImpl:attachX5 addJavascriptInterface failed.");
                        return;
                    }
                }
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> Umeng4AplusImpl:attachX5 parameter v must be com.tencent.smtt.sdk.WebView Object.");
                return;
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> Umeng4AplusImpl:attachX5: parameter is null or it is not a com.tencent.smtt.sdk.WebView object, pls check.");
        } catch (Throwable unused2) {
        }
    }

    public void a(String str) {
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> action: " + str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("className");
            String strOptString2 = jSONObject.optString("methodName");
            String strOptString3 = jSONObject.optString(az.bq);
            String strOptString4 = jSONObject.optString("callback");
            JSONObject jSONObject2 = new JSONObject(jSONObject.optString("params"));
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                if (f25132i.containsKey(strOptString2)) {
                    if (strOptString2.equals("sendPV") || strOptString2.equals("sendEvent")) {
                        synchronized (k) {
                            try {
                                if (this.f25134l.size() > 0) {
                                    Iterator<IWebViewJSBridgeEventListener> it = this.f25134l.iterator();
                                    while (it.hasNext()) {
                                        it.next().onEvent(str);
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    f25132i.get(strOptString2).a(strOptString3, strOptString4, jSONObject2);
                    return;
                }
                return;
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> className or method is empty.");
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public void a(IWebViewJSBridgeEventListener iWebViewJSBridgeEventListener) {
        synchronized (k) {
            this.f25134l.add(iWebViewJSBridgeEventListener);
        }
    }
}
