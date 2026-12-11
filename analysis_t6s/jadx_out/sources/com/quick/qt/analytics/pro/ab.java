package com.quick.qt.analytics.pro;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.quick.qt.analytics.CoreProtocol;
import com.quick.qt.analytics.vshelper.PageNameMonitor;
import com.quick.qt.commonsdk.UMConfigure;
import com.quick.qt.commonsdk.debug.UMLog;
import com.quick.qt.commonsdk.framework.UMWorkDispatch;
import com.quick.qt.commonsdk.service.UMGlobalContext;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class ab {
    private static final int c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static JSONArray f23926d = new JSONArray();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Object f23927e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<String, a> f23930f = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Stack<String> f23928a = new Stack<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    com.quick.qt.analytics.vshelper.a f23929b = PageNameMonitor.getInstance();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f23932b;
        private Long c;

        private a() {
        }

        public Long a() {
            return this.f23932b;
        }

        public Long b() {
            return this.c;
        }

        public void a(Long l3) {
            this.f23932b = l3;
        }

        public void b(Long l3) {
            this.c = l3;
        }
    }

    public int a() {
        return 0;
    }

    public void b(String str) {
        Long lB;
        Context appContext;
        Long lA = 0L;
        this.f23929b.customPageEnd(str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!this.f23930f.containsKey(str)) {
            if (UMConfigure.isDebugLog() && this.f23928a.size() == 0) {
                UMLog.aq(p.f24422G, 0, "\\|", new String[]{"@"}, new String[]{str}, null, null);
                return;
            }
            return;
        }
        synchronized (this.f23930f) {
            try {
                a aVar = this.f23930f.get(str);
                if (aVar != null) {
                    lA = aVar.a();
                    lB = aVar.b();
                } else {
                    lB = lA;
                }
                this.f23930f.remove(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (lA.longValue() <= 0) {
            return;
        }
        if (UMConfigure.isDebugLog() && this.f23928a.size() > 0 && str.equals(this.f23928a.peek())) {
            this.f23928a.pop();
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - lB.longValue();
        synchronized (f23927e) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("page_name", str);
                jSONObject.put("duration", jElapsedRealtime);
                jSONObject.put("page_start", lA);
                jSONObject.put("track_type", a());
                f23926d.put(jSONObject);
                if (f23926d.length() >= 1 && (appContext = UMGlobalContext.getAppContext(null)) != null) {
                    UMWorkDispatch.sendEvent(appContext, 4099, CoreProtocol.getInstance(appContext), null);
                }
            } catch (Throwable unused) {
            }
        }
        if (!UMConfigure.isDebugLog() || this.f23928a.size() == 0) {
            return;
        }
        UMLog.aq(p.f24420E, 0, "\\|", new String[]{"@"}, new String[]{str}, null, null);
    }

    public static void a(Context context) {
        String string;
        if (context != null) {
            try {
                synchronized (f23927e) {
                    string = f23926d.toString();
                    f23926d = new JSONArray();
                }
                if (string.length() > 0) {
                    JSONArray jSONArray = new JSONArray(string);
                    if (jSONArray.length() > 0) {
                        UMWorkDispatch.sendEvent(context, 4118, CoreProtocol.getInstance(context), jSONArray);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (UMConfigure.isDebugLog() && this.f23928a.size() != 0) {
            String[] strArr = {this.f23928a.peek()};
            UMLog.aq(p.f24421F, 0, "\\|", new String[]{"@"}, strArr, null, null);
        }
        this.f23929b.customPageBegin(str);
        synchronized (this.f23930f) {
            try {
                a aVar = new a();
                aVar.a(Long.valueOf(System.currentTimeMillis()));
                aVar.b(Long.valueOf(SystemClock.elapsedRealtime()));
                this.f23930f.put(str, aVar);
                if (UMConfigure.isDebugLog()) {
                    this.f23928a.push(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b() {
        String key;
        synchronized (this.f23930f) {
            try {
                key = null;
                long j = 0;
                for (Map.Entry<String, a> entry : this.f23930f.entrySet()) {
                    Long lB = entry.getValue().b();
                    if (lB.longValue() > j) {
                        long jLongValue = lB.longValue();
                        key = entry.getKey();
                        j = jLongValue;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (key != null) {
            b(key);
        }
    }
}
