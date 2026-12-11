package com.quick.qt.spm.ext;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.quick.qt.analytics.pro.j;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.spm.SpmAgent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final String f25086D = "pre";

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final String f25087E = "spm-pre";

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final String f25088F = "spm-url";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f25089a = "$$_ignore";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f25090b = "track_type";
    private static final String c = "PM";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f25091d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f25092e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f25093f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f25094g = "unknown";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f25095h = "$$_page_end";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f25096i = "page_start";
    private static final String j = "duration";
    private static final String k = "page_name";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f25097l = "ref_page_name";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f25098m = "url";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f25099n = "ref_url";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f25100o = "spm-cnt";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f25101p = "spm-url";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f25102q = "spm-pre";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private com.quick.qt.spm.ext.a<String> f25103A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Object f25104B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private com.quick.qt.spm.ext.a<String> f25105C;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private Object f25106G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private com.quick.qt.spm.ext.a<String> f25107H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private Context f25108I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private Handler f25109J;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Object f25110r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Map<String, b> f25111s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Object f25112t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Map<String, Object> f25113u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Map<String, Object> f25114v;
    private boolean w;
    private Object x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private com.quick.qt.spm.ext.a<String> f25115y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Object f25116z;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final d f25120a = new d();

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f25122b;
        private Long c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Map<String, Object> f25123d;

        public b(Long l3, Long l10, Map<String, Object> map) {
            this.f25122b = l3;
            this.c = l10;
            this.f25123d = map;
        }

        public long a() {
            return this.f25122b.longValue();
        }

        public long b() {
            return this.c.longValue();
        }

        public Map<String, Object> c() {
            return this.f25123d;
        }

        public Map<String, Object> d() {
            HashMap map = new HashMap();
            if (this.f25123d.size() > 0) {
                Iterator<Map.Entry<String, Object>> it = this.f25123d.entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    map.put(key, this.f25123d.get(key));
                }
            }
            return map;
        }
    }

    private void i(String str) {
        synchronized (this.f25116z) {
            this.f25103A.a(0, str);
        }
    }

    private void j(String str) {
        synchronized (this.f25116z) {
            this.f25103A.a(1, str);
        }
    }

    private void k(String str) {
        synchronized (this.x) {
            this.f25115y.a(1, str);
        }
    }

    private void l(String str) {
        synchronized (this.x) {
            this.f25115y.a(0, str);
        }
    }

    private void m(String str) {
        k(str);
    }

    private Map<String, Object> n() {
        Map<String, Object> map;
        synchronized (this.f25112t) {
            map = this.f25114v;
            this.f25114v = null;
        }
        return map;
    }

    public String b() {
        String strA;
        synchronized (this.f25106G) {
            strA = this.f25107H.a(0);
        }
        return strA;
    }

    public String c() {
        String strA;
        synchronized (this.f25106G) {
            strA = this.f25107H.a(1);
        }
        return strA;
    }

    public String d() {
        String strA;
        synchronized (this.f25106G) {
            strA = this.f25107H.a(2);
        }
        return strA;
    }

    public String e() {
        String strA;
        synchronized (this.f25116z) {
            strA = this.f25103A.a(0);
        }
        return strA;
    }

    public String f() {
        String strA;
        synchronized (this.f25116z) {
            strA = this.f25103A.a(1);
        }
        return strA;
    }

    public String g() {
        String strA;
        synchronized (this.x) {
            strA = this.f25115y.a(0);
        }
        return strA;
    }

    public String h() {
        String strA;
        synchronized (this.x) {
            strA = this.f25115y.a(1);
        }
        return strA;
    }

    private d() {
        this.f25110r = new Object();
        this.f25111s = new HashMap();
        this.f25112t = new Object();
        this.f25113u = null;
        this.f25114v = null;
        this.w = false;
        this.x = new Object();
        this.f25115y = new com.quick.qt.spm.ext.a<>(2);
        this.f25116z = new Object();
        this.f25103A = new com.quick.qt.spm.ext.a<>(2);
        this.f25104B = new Object();
        this.f25105C = new com.quick.qt.spm.ext.a<>(2);
        this.f25106G = new Object();
        this.f25107H = new com.quick.qt.spm.ext.a<>(3);
        this.f25108I = null;
        this.f25109J = null;
        for (int i3 = 0; i3 < 2; i3++) {
            synchronized (this.x) {
                this.f25115y.offer("");
            }
        }
        for (int i10 = 0; i10 < 2; i10++) {
            synchronized (this.f25104B) {
                this.f25105C.offer("");
            }
        }
        for (int i11 = 0; i11 < 3; i11++) {
            synchronized (this.f25106G) {
                this.f25107H.offer("");
            }
        }
    }

    private Map<String, Object> m() {
        String strA;
        String strA2;
        String strA3;
        String strA4;
        String strA5;
        String strA6;
        String strA7;
        HashMap map = new HashMap();
        synchronized (this.x) {
            strA = this.f25115y.a(0);
            strA2 = this.f25115y.a(1);
        }
        synchronized (this.f25116z) {
            strA3 = this.f25103A.a(0);
            strA4 = this.f25103A.a(1);
        }
        synchronized (this.f25106G) {
            strA5 = this.f25107H.a(0);
            strA6 = this.f25107H.a(1);
            strA7 = this.f25107H.a(2);
        }
        map.put("ref_page_name", strA);
        map.put("page_name", strA2);
        map.put("ref_url", strA3);
        map.put("url", strA4);
        map.put("spm-pre", strA5);
        map.put("spm-url", strA6);
        map.put(f25100o, strA7);
        return map;
    }

    public static d a() {
        return a.f25120a;
    }

    public void a(Context context) {
        this.f25108I = context;
        if (this.f25109J == null) {
            this.f25109J = new Handler();
        }
    }

    public void b(String str) {
        synchronized (this.f25106G) {
            this.f25107H.a(1, str);
        }
    }

    public void c(String str) {
        synchronized (this.f25106G) {
            this.f25107H.a(2, str);
        }
    }

    public void d(String str) {
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> call offerPageUrl: " + str);
        synchronized (this.f25116z) {
            this.f25103A.offer(str);
        }
    }

    public void e(String str) {
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> call offerEkvUrl: " + str);
        synchronized (this.f25104B) {
            this.f25105C.offer(str);
        }
    }

    public void f(String str) {
        c(str);
    }

    public Map<String, Object> g(String str) {
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> really getPageProperty for page: " + str);
        return h(str);
    }

    public Map<String, Object> h(String str) {
        HashMap map = new HashMap();
        Map<String, Object> mapN = n(str);
        Map<String, Object> mapI = i();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        map2.put(j.ao, mapN);
        map3.put(j.ap, mapI);
        map.putAll(map2);
        map.putAll(map3);
        return map;
    }

    public Map<String, Object> i() {
        HashMap map = new HashMap();
        synchronized (this.f25112t) {
            try {
                Map<String, Object> map2 = this.f25113u;
                if (map2 != null) {
                    this.f25114v = map2;
                }
                Map<String, Object> map3 = this.f25114v;
                if (map3 != null) {
                    map.putAll(map3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return map;
    }

    public Map<String, Object> j() {
        Map<String, Object> mapM = m();
        synchronized (this.f25110r) {
            try {
                String strH = h();
                if (!TextUtils.isEmpty(strH) && !this.f25111s.containsKey(strH)) {
                    mapM.put("page_name", "");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mapM;
    }

    public Map<String, Object> k() {
        String strA;
        String strA2;
        HashMap map = new HashMap();
        synchronized (this.f25104B) {
            strA = this.f25105C.a(0);
            strA2 = this.f25105C.a(1);
        }
        map.put("url", strA2);
        map.put("ref_url", strA);
        return map;
    }

    public Map<String, Object> l() {
        String strA;
        String strA2;
        HashMap map = new HashMap();
        synchronized (this.f25116z) {
            strA = this.f25103A.a(0);
            strA2 = this.f25103A.a(1);
        }
        map.put("url", strA2);
        map.put("ref_url", strA);
        return map;
    }

    private Map<String, Object> n(String str) {
        b bVar;
        HashMap map = new HashMap();
        synchronized (this.f25110r) {
            try {
                if (this.f25111s.containsKey(str) && (bVar = this.f25111s.get(str)) != null) {
                    map.putAll(bVar.c());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, String str, Map<String, Object> map, Map<String, Object> map2, Map<String, Object> map3) {
        try {
            com.quick.qt.analytics.b.b().a(context, str, map, -1L, map2, map3, null);
        } catch (Throwable unused) {
        }
    }

    private Map<String, Object> c(Map<String, Object> map) {
        HashMap map2 = new HashMap(map);
        map2.put("$$_ignore", "1");
        return map2;
    }

    public void b(String str, String str2, String str3, Map<String, Object> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        UMRTLog.i(UMRTLog.RTLOG_TAG, "pageBegin: " + str);
        synchronized (this.f25110r) {
            try {
                if (this.f25111s.containsKey(str)) {
                    this.f25111s.remove(str);
                }
                Long lValueOf = Long.valueOf(System.currentTimeMillis());
                Long lValueOf2 = Long.valueOf(SystemClock.elapsedRealtime());
                synchronized (this.f25112t) {
                    try {
                        this.w = false;
                        Map<String, Object> map2 = this.f25113u;
                        if (map2 != null) {
                            String str4 = (String) map2.get("spm-pre");
                            if (!TextUtils.isEmpty(str4)) {
                                b(str4);
                            }
                            String str5 = (String) this.f25113u.get("spm-url");
                            if (!TextUtils.isEmpty(str5)) {
                                c(str5);
                            }
                            this.f25114v = this.f25113u;
                            this.f25113u = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                synchronized (this.x) {
                    try {
                        if (TextUtils.isEmpty(str)) {
                            this.f25115y.offer("");
                        } else {
                            this.f25115y.offer(str);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                synchronized (this.f25106G) {
                    try {
                        if (TextUtils.isEmpty(str3)) {
                            this.f25107H.offer("");
                        } else {
                            this.f25107H.offer(str3);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> pv_ref_url: " + this.f25103A.a(0) + ";  pv_url: " + this.f25103A.a(1) + ";");
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> ekv_ref_url: " + this.f25105C.a(0) + ";  ekv_url: " + this.f25105C.a(1) + ";");
                HashMap map3 = new HashMap();
                if (map != null && map.size() > 0) {
                    Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        String key = it.next().getKey();
                        synchronized (this.f25110r) {
                            map3.put(key, map.get(key));
                        }
                    }
                }
                this.f25111s.put(str, new b(lValueOf, lValueOf2, map3));
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    private void a(Context context, String str, Map<String, Object> map, Map<String, Object> map2, Map<String, Object> map3, Map<String, Object> map4) {
        try {
            com.quick.qt.analytics.b.b().a(context, str, map, -1L, map2, map3, map4);
        } catch (Throwable unused) {
        }
    }

    public void a(String str) {
        synchronized (this.f25106G) {
            this.f25107H.a(0, str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003a A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:5:0x0007, B:7:0x000d, B:9:0x0011, B:15:0x0021, B:17:0x003d, B:18:0x0040, B:14:0x001a, B:16:0x003a), top: B:22:0x0007 }] */
    public void a(Map<String, Object> map) {
        synchronized (this.f25112t) {
            if (map != null) {
                try {
                    if (map.size() > 0) {
                        Map<String, Object> map2 = this.f25113u;
                        if (map2 == null || map2.size() == 0) {
                            this.f25113u = new HashMap();
                        }
                        this.f25113u.putAll(map);
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "mNextPageParams" + this.f25113u);
                    } else {
                        this.f25113u = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                this.f25113u = null;
            }
            this.w = true;
        }
    }

    public void a(String str, String str2, String str3, Map<String, Object> map) {
        b(str, str2, str3, map);
    }

    public void a(Context context, String str) {
        b(context, str);
    }

    public void a(String str, Map<String, Object> map) {
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> really setPageProperty for page: " + str);
        b(str, map);
    }

    public <T> T a(String str, String str2, SpmAgent.a aVar) {
        if (aVar == SpmAgent.a.CustomProperties) {
            return (T) n(str).get(str2);
        }
        if (aVar == SpmAgent.a.TransProperties) {
            return (T) i().get(str2);
        }
        return null;
    }

    public void a(String str, Map<String, Object> map, Map<String, Object> map2, Map<String, Object> map3, Map<String, Object> map4) {
        synchronized (this.f25112t) {
            try {
                Map<String, Object> map5 = this.f25113u;
                if (map5 != null) {
                    this.f25114v = map5;
                    this.f25113u = null;
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "sendPv mNextPageParams 被设为null");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        a(this.f25108I, str, map2, map, map4, map3);
    }

    public void a(String str, Map<String, Object> map, Map<String, Object> map2, Map<String, Object> map3) {
        a(this.f25108I, str, map2, map, (Map<String, Object>) null, map3);
    }

    private void b(String str, final Map<String, Object> map, final Map<String, Object> map2, final Map<String, Object> map3) {
        long j2;
        try {
            j2 = Long.parseLong(str);
        } catch (NumberFormatException unused) {
            j2 = 0;
        }
        if (j2 >= 200) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> directly fireEvent $$_page_end ...");
            a(this.f25108I, "$$_page_end", map2, map, map3);
        } else if (this.f25109J != null) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> fireEvent delay...");
            this.f25109J.postDelayed(new Runnable() { // from class: com.quick.qt.spm.ext.d.1
                @Override // java.lang.Runnable
                public void run() {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> really fireEvent $$_page_end ...");
                    d dVar = d.this;
                    dVar.a(dVar.f25108I, "$$_page_end", (Map<String, Object>) map2, (Map<String, Object>) map, (Map<String, Object>) map3);
                }
            }, 500L);
        }
    }

    public void b(Context context, String str) {
        UMRTLog.i(UMRTLog.RTLOG_TAG, "pageEnd: " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            synchronized (this.f25110r) {
                try {
                    if (this.f25111s.containsKey(str)) {
                        if (this.f25108I != null) {
                            b bVar = this.f25111s.get(str);
                            long jA = bVar.a();
                            String string = Long.toString(SystemClock.elapsedRealtime() - bVar.b());
                            Map<String, Object> mapM = m();
                            Map<String, Object> mapD = bVar.d();
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "pv args size: " + mapD.size());
                            Map<String, Object> mapC = c(mapD);
                            if (mapM != null) {
                                mapM.put("track_type", Integer.toString(0));
                                mapM.put("page_start", Long.valueOf(jA));
                                mapM.put("duration", string);
                                mapM.put("page_name", str);
                                synchronized (this.f25112t) {
                                    b(string, mapM, mapC, n());
                                }
                            }
                        }
                        this.f25111s.remove(str);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public void b(String str, Map<String, Object> map) {
        b bVar;
        synchronized (this.f25110r) {
            try {
                if (this.f25111s.containsKey(str) && map != null && map.size() > 0 && (bVar = this.f25111s.get(str)) != null) {
                    Map<String, Object> mapC = bVar.c();
                    Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        String key = it.next().getKey();
                        mapC.put(key, map.get(key));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(Map<String, Object> map) {
        try {
            com.quick.qt.analytics.b.b().c(this.f25108I, map);
        } catch (Throwable unused) {
        }
    }
}
