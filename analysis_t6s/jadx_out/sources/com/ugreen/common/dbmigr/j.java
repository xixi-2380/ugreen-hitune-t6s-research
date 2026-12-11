package com.ugreen.common.dbmigr;

import android.database.sqlite.SQLiteFullException;
import android.os.Build;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.quick.qt.analytics.autotrack.r;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.webbridge.WebPromiseBridge;
import com.ugreen.iot.base.MyApplication;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.PriorityQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.EmptyList;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.text.x;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MyApplication f27576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WebView f27577b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public H5MigrationManager$H5JavascriptBridge f27579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WebPromiseBridge f27580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f27581g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashSet f27582h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.internal.e f27583i;
    public final PriorityQueue j;
    public final AtomicInteger k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f27584l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AtomicInteger f27585m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f27586n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final LinkedHashSet f27587o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final AtomicBoolean f27588p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AtomicBoolean f27589q;

    public j(MyApplication myApplication) {
        WebView webView = new WebView(myApplication);
        this.f27576a = myApplication;
        this.f27577b = webView;
        this.c = "CN";
        this.f27578d = "H5MigrationManager";
        g gVar = new g();
        gVar.f27570a = 0;
        gVar.f27571b = 0;
        this.f27581g = gVar;
        this.f27582h = new LinkedHashSet();
        this.f27583i = D.c(L.f35054a);
        this.j = new PriorityQueue();
        this.k = new AtomicInteger(0);
        this.f27584l = new LinkedHashMap();
        this.f27585m = new AtomicInteger(0);
        this.f27587o = new LinkedHashSet();
        this.f27588p = new AtomicBoolean(false);
        this.f27589q = new AtomicBoolean(false);
        k();
    }

    public static final boolean a(j jVar, Throwable th) {
        jVar.getClass();
        if (!(th instanceof SQLiteFullException)) {
            return false;
        }
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.e(jVar.f27578d, "db is SQLiteFullException ,fail");
        jVar.h(p162m9.d.f35917b);
        return true;
    }

    public static final void b(j jVar, String str, Integer num) {
        jVar.getClass();
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i(jVar.f27578d, str + " " + ("progress: " + num));
    }

    public static final void c(j jVar, Function1 function1) {
        if (jVar.f27588p.get()) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.d(jVar.f27578d, "✓ 迁移任务队列处理器已关闭");
            return;
        }
        int iIncrementAndGet = jVar.k.incrementAndGet();
        synchronized (jVar.j) {
            jVar.j.offer(new h("__COMPLETION__", H5MigrationManager$TaskPriority.COMPLETION, Integer.MAX_VALUE, iIncrementAndGet, function1));
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.d(jVar.f27578d, "📝 完成任务入队: seq=" + iIncrementAndGet + ", 队列大小=" + jVar.j.size());
            jVar.g();
        }
    }

    public static final void d(j jVar, String str, Function1 function1) {
        if (jVar.f27588p.get()) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.d(jVar.f27578d, "✓ 迁移任务队列处理器已关闭");
            return;
        }
        int iIncrementAndGet = jVar.k.incrementAndGet();
        LinkedHashMap linkedHashMap = jVar.f27584l;
        Object objValueOf = linkedHashMap.get(str);
        if (objValueOf == null) {
            objValueOf = Integer.valueOf(jVar.f27585m.incrementAndGet());
            linkedHashMap.put(str, objValueOf);
        }
        int iIntValue = ((Number) objValueOf).intValue();
        boolean zContains = jVar.f27582h.contains(str);
        synchronized (jVar.j) {
            if (!zContains) {
                try {
                    jVar.f27582h.add(str);
                    jVar.j.offer(new h(str, H5MigrationManager$TaskPriority.RECORDINGS, iIntValue, (jVar.k.incrementAndGet() - iIncrementAndGet) - 1, new H5MigrationManager$queueRecordingsMigrationTask$1$cleanupTask$1(jVar, str, null)));
                    boolean z11 = com.ugreen.common.l.f27667a;
                    Log.d(jVar.f27578d, "📋 清理任务已入队: userId=".concat(str));
                    Log.d(jVar.f27578d, "🆕 userId=" + str + " 首次入队 (RECORDINGS)");
                } catch (Throwable th) {
                    throw th;
                }
            }
            jVar.j.offer(new h(str, H5MigrationManager$TaskPriority.RECORDINGS, iIntValue, iIncrementAndGet, function1));
            boolean z12 = com.ugreen.common.l.f27667a;
            Log.d(jVar.f27578d, "📝 录音任务入队: userId=" + str + ", userIdSeq=" + iIntValue + ", seq=" + iIncrementAndGet + ", 队列大小=" + jVar.j.size());
            jVar.g();
        }
    }

    public static final void e(j jVar, String str, Function1 function1) {
        if (jVar.f27588p.get()) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.d(jVar.f27578d, "✓ 迁移任务队列处理器已关闭");
            return;
        }
        int iIncrementAndGet = jVar.k.incrementAndGet();
        LinkedHashMap linkedHashMap = jVar.f27584l;
        Object objValueOf = linkedHashMap.get(str);
        if (objValueOf == null) {
            objValueOf = Integer.valueOf(jVar.f27585m.incrementAndGet());
            linkedHashMap.put(str, objValueOf);
        }
        int iIntValue = ((Number) objValueOf).intValue();
        jVar.f27582h.contains(str);
        synchronized (jVar.j) {
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.d(jVar.f27578d, "🆕 userId=" + str + " 首次入队 (TRANSLATIONS)");
            jVar.j.offer(new h(str, H5MigrationManager$TaskPriority.TRANSLATIONS, iIntValue, iIncrementAndGet, function1));
            Log.d(jVar.f27578d, "📝 翻译任务入队: userId=" + str + ", userIdSeq=" + iIntValue + ", seq=" + iIncrementAndGet + ", 队列大小=" + jVar.j.size());
            jVar.g();
        }
    }

    public static final void f(j jVar) {
        jVar.getClass();
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.d(jVar.f27578d, "🛑 开始释放迁移管理器资源...");
        jVar.f27586n = false;
        synchronized (jVar.j) {
            int size = jVar.j.size();
            jVar.j.clear();
            if (size > 0) {
                Log.d(jVar.f27578d, "已清空 " + size + " 个未执行的任务");
            }
        }
        jVar.f27584l.clear();
        jVar.f27582h.clear();
        jVar.f27585m.set(0);
        jVar.k.set(0);
        g gVar = jVar.f27581g;
        gVar.getClass();
        gVar.f27570a = 0;
        gVar.f27571b = 0;
        jVar.f27589q.set(false);
    }

    public final void g() {
        if (this.f27586n) {
            return;
        }
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.d(this.f27578d, "🚀 唤醒轮询处理器");
        k();
    }

    public final void h(p162m9.f fVar) {
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.e(this.f27578d, "❌ 迁移失败");
        p162m9.k.f35923d.b(fVar);
        i();
    }

    public final void i() {
        Zc.e eVar = L.f35054a;
        D.A(this.f27583i, kotlinx.coroutines.internal.m.f35302a, null, new H5MigrationManager$release$1(this, null), 2);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.ugreen.common.dbmigr.H5MigrationManager$H5JavascriptBridge] */
    public final void j() {
        this.f27588p.set(false);
        p162m9.k.f35923d.b(p162m9.g.f35919b);
        this.f27589q.set(false);
        WebView webView = this.f27577b;
        WebSettings settings = webView.getSettings();
        int i3 = 1;
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setCacheMode(2);
        settings.setAllowUniversalAccessFromFileURLs(true);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            settings.setSafeBrowsingEnabled(false);
        }
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        this.f27579e = new Object() { // from class: com.ugreen.common.dbmigr.H5MigrationManager$H5JavascriptBridge
            public static String b(String str, List list) {
                List list2;
                String strI0;
                String str2 = new SimpleDateFormat(r.f23799b, Locale.getDefault()).format(new Date());
                try {
                    list2 = list;
                    try {
                        strI0 = s.I0(list2, " ", null, null, new F7.c(29), 30);
                    } catch (Exception unused) {
                        strI0 = s.I0(list2, " ", null, null, new e(0), 30);
                    }
                } catch (Exception unused2) {
                    list2 = list;
                }
                StringBuilder sbO = androidx.media3.common.d.o("[", str2, "] [", str, "] ");
                sbO.append(strI0);
                return sbO.toString();
            }

            public final void a(File file) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis() - 604800000;
                    File[] fileArrListFiles = file.listFiles();
                    if (fileArrListFiles != null) {
                        for (File file2 : fileArrListFiles) {
                            String name = file2.getName();
                            kotlin.jvm.internal.h.f(name, "getName(...)");
                            if (x.v0(name, "webview_log_", false)) {
                                String name2 = file2.getName();
                                kotlin.jvm.internal.h.f(name2, "getName(...)");
                                if (x.m0(name2, ".txt", false) && file2.lastModified() < jCurrentTimeMillis && file2.delete()) {
                                    d("cleanOldWebViewLogs 删除过期日志文件: " + file2.getName());
                                }
                            }
                        }
                    }
                } catch (Exception e10) {
                    d("cleanOldWebViewLogs 清理过期日志文件失败: " + e10.getMessage());
                }
            }

            /* JADX WARN: Code duplicated, block: B:20:0x003f A[Catch: Exception -> 0x0013, TryCatch #0 {Exception -> 0x0013, blocks: (B:3:0x0004, B:5:0x000a, B:11:0x0017, B:13:0x001d, B:15:0x0025, B:17:0x002b, B:21:0x0041, B:20:0x003f), top: B:25:0x0004 }] */
            public final void c(JSONObject jSONObject) {
                String strOptString;
                List list;
                JSONArray jSONArrayOptJSONArray;
                String string;
                try {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("payload");
                    if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("type")) == null) {
                        strOptString = "unknown";
                    }
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("payload");
                    if (jSONObjectOptJSONObject2 == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("args")) == null || (string = jSONArrayOptJSONArray.toString()) == null) {
                        list = EmptyList.INSTANCE;
                    } else {
                        list = (List) com.ugreen.common.utils.i.f27690a.fromJson(string, new f().getType());
                        if (list == null) {
                            list = EmptyList.INSTANCE;
                        }
                    }
                    String strB = b(strOptString, list);
                    e(strB);
                    d("handleWebViewLog logMessage: " + strB);
                } catch (Exception e10) {
                    d("handleWebViewLog 处理前端日志失败: " + e10.getMessage());
                }
            }

            public final void d(String str) {
                boolean z10 = com.ugreen.common.l.f27667a;
                Log.d(this.f27562a.f27578d, str);
            }

            public final void e(String str) {
                try {
                    boolean z10 = com.ugreen.common.l.f27667a;
                    File fileA = com.ugreen.common.k.a(this.f27562a.f27576a);
                    if (!fileA.exists()) {
                        fileA.mkdirs();
                    }
                    a(fileA);
                    File file = new File(fileA, "webview_log_" + new SimpleDateFormat(r.f23798a, Locale.getDefault()).format(new Date()) + ".txt");
                    synchronized (this) {
                        FileWriter fileWriter = new FileWriter(file, true);
                        try {
                            fileWriter.append((CharSequence) str);
                            fileWriter.append((CharSequence) ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                            fileWriter.close();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                R5.a.k(fileWriter, th);
                                throw th2;
                            }
                        }
                    }
                    d("writeWebViewLogToFile 日志写入成功, 日志文件: " + file.getAbsolutePath());
                } catch (Exception e10) {
                    d("writeWebViewLogToFile 写入前端日志文件失败: " + e10.getMessage());
                    e10.printStackTrace();
                }
            }

            @JavascriptInterface
            public final String getWasmData() {
                String strEncodeToString;
                MyApplication context = this.f27562a.f27576a;
                kotlin.jvm.internal.h.g(context, "context");
                try {
                    InputStream inputStreamOpen = context.getAssets().open("static/device/assets/sql-wasm.wasm");
                    try {
                        kotlin.jvm.internal.h.d(inputStreamOpen);
                        byte[] bArrU = Q3.l.U(inputStreamOpen);
                        inputStreamOpen.close();
                        strEncodeToString = Base64.encodeToString(bArrU, 0);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            R5.a.k(inputStreamOpen, th);
                            throw th2;
                        }
                    }
                } catch (IOException unused) {
                    strEncodeToString = null;
                }
                return strEncodeToString != null ? "data:application/wasm;base64,".concat(strEncodeToString) : "";
            }

            @JavascriptInterface
            public final void postMessage(String json) {
                JSONObject jSONObjectOptJSONObject;
                p162m9.e eVar = p162m9.e.f35918b;
                j jVar = this.f27562a;
                String str = jVar.f27578d;
                kotlin.jvm.internal.h.g(json, "json");
                try {
                    boolean z10 = com.ugreen.common.l.f27667a;
                    Log.d(str, "收到 H5 消息：".concat(json));
                    jVar.f27589q.set(true);
                    JSONObject jSONObjectOptJSONObject2 = new JSONObject(json).optJSONObject("args");
                    JSONObject jSONObjectOptJSONObject3 = (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("data")) == null) ? null : jSONObjectOptJSONObject.optJSONObject("arg");
                    if (kotlin.jvm.internal.h.b(jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("type") : null, "webViewLog")) {
                        c(jSONObjectOptJSONObject3);
                    }
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optJSONObject("data") : null;
                    String strOptString = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("type") : null;
                    String strOptString2 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("userId") : null;
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optJSONArray("list") : null;
                    if (strOptString != null) {
                        switch (strOptString.hashCode()) {
                            case -1857640538:
                                if (strOptString.equals("summary") && jSONObjectOptJSONObject4.optInt("dbCount") <= 0) {
                                    Log.d(str, "没有迁移数据");
                                    p162m9.k.f35923d.b(p162m9.c.f35916b);
                                    jVar.i();
                                }
                                break;
                            case -1225497630:
                                if (!strOptString.equals("translations")) {
                                    break;
                                } else {
                                    String string = jSONObjectOptJSONObject4.getString("userId");
                                    JSONArray jSONArray = jSONObjectOptJSONObject4.getJSONArray("list");
                                    int iOptInt = jSONObjectOptJSONObject4.optInt("page");
                                    int iOptInt2 = jSONObjectOptJSONObject4.optInt("totalPages");
                                    if (string != null && jSONArray != null) {
                                        j.e(jVar, string, new H5MigrationManager$H5JavascriptBridge$postMessage$2(jVar, jSONArray, iOptInt, iOptInt2, string, null));
                                        break;
                                    }
                                }
                                break;
                            case -599445191:
                                if (strOptString.equals("complete")) {
                                    Log.e(str, "complete jsonObject is :" + jSONObjectOptJSONObject4);
                                    j.c(jVar, new H5MigrationManager$H5JavascriptBridge$postMessage$3(jVar, jSONObjectOptJSONObject4.optInt("successCount"), jSONObjectOptJSONObject4.optInt("errorCount"), null));
                                }
                                break;
                            case -199118900:
                                String str2 = strOptString2;
                                if (strOptString.equals("db-delete-complete")) {
                                    Log.e(str, "db is delete complete userId:" + str2);
                                    Log.d(str, "✓ 迁移成功");
                                    p162m9.k.f35923d.b(p162m9.h.f35920b);
                                    jVar.i();
                                }
                                break;
                            case 96784904:
                                String str3 = strOptString2;
                                if (strOptString.equals(com.quick.qt.analytics.pro.j.ai)) {
                                    Log.e(str, "is error userId:" + str3);
                                    Log.e(str, "reload is 0, maxReLoad is 0");
                                    Log.e(str, "reload(0) > maxReload(0),set status fail");
                                    jVar.h(eVar);
                                }
                                break;
                            case 648335166:
                                String str4 = strOptString2;
                                if (strOptString.equals("db-empty")) {
                                    Log.e(str, "db is Empty userId:" + str4);
                                }
                                break;
                            case 648485881:
                                String str5 = strOptString2;
                                if (strOptString.equals("db-error")) {
                                    Log.e(str, "db is db-error userId:" + str5);
                                    Log.e(str, "dbReTry is 0, maxDBReTry is 0");
                                    Log.e(str, "dbReTry(0) > maxDBReTry(0),set status fail");
                                }
                                break;
                            case 735527074:
                                if (!strOptString.equals("recordings")) {
                                    break;
                                } else {
                                    int iOptInt3 = jSONObjectOptJSONObject4.optInt("page");
                                    int iOptInt4 = jSONObjectOptJSONObject4.optInt("totalPages");
                                    if (strOptString2 != null && jSONArrayOptJSONArray != null) {
                                        String str6 = strOptString2;
                                        j.d(jVar, str6, new H5MigrationManager$H5JavascriptBridge$postMessage$1(jVar, jSONArrayOptJSONArray, iOptInt3, iOptInt4, str6, null));
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                } catch (Exception e10) {
                    if (j.a(jVar, e10)) {
                        return;
                    }
                    boolean z11 = com.ugreen.common.l.f27667a;
                    String message = e10.getMessage();
                    e10.printStackTrace();
                    Log.e(str, "exception postMessage: " + message + ", printStackTrace: " + kotlin.m.f33901a);
                    jVar.h(eVar);
                }
            }
        };
        this.f27580f = new WebPromiseBridge(webView);
        H5MigrationManager$H5JavascriptBridge h5MigrationManager$H5JavascriptBridge = this.f27579e;
        if (h5MigrationManager$H5JavascriptBridge == null) {
            kotlin.jvm.internal.h.n("h5JavascriptBridge");
            throw null;
        }
        webView.addJavascriptInterface(h5MigrationManager$H5JavascriptBridge, "androidBridge");
        boolean z10 = com.ugreen.common.l.f27667a;
        String str = this.f27578d;
        Log.d(str, "✓ androidBridge 接口已注册到 WebView");
        Log.d(str, "  - 接口名称: androidBridge");
        webView.setWebViewClient(new com.reactnativecommunity.webview.b(this, i3));
        webView.setWebChromeClient(new i());
        WebPromiseBridge webPromiseBridge = this.f27580f;
        if (webPromiseBridge == null) {
            kotlin.jvm.internal.h.n("webPromiseBridge");
            throw null;
        }
        webPromiseBridge.f27717b.put("getDeviceInfo", new H5MigrationManager$configureWebView$4(null));
        Log.d(str, "加载 H5 页面...");
        try {
            webView.loadUrl("file:///android_asset/static/device/" + (i10 <= 28 ? "index-legacy" : MapBundleKey.MapObjKey.OBJ_SL_INDEX) + ".html#/database-migration");
        } catch (Exception unused) {
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.e(str, "加载 H5 页面失败");
            h(p162m9.e.f35918b);
        }
    }

    public final void k() {
        if (this.f27588p.get()) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.d(this.f27578d, "✓ 迁移任务队列处理器已关闭");
        } else {
            D.A(this.f27583i, new coil.h(this), null, new H5MigrationManager$startMigrationTaskQueue$2(this, null), 2);
        }
    }
}
