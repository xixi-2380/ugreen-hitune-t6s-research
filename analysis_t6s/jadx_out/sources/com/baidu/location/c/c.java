package com.baidu.location.c;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.Poi;
import com.baidu.location.b.x;
import com.baidu.mshield.x6.EngineImpl;
import com.tencent.bugly.BuglyStrategy;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.util.internal.StringUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f16460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16461b;
    private double c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f16462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Long f16463e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final SQLiteDatabase f16466h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final SQLiteDatabase f16467i;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f16472p = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C0087c f16464f = new C0087c(this, true);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C0087c f16465g = new C0087c(this, false);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private StringBuffer f16471o = new StringBuffer();
    private StringBuffer j = null;
    private StringBuffer k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private HashSet<Long> f16468l = new HashSet<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ConcurrentMap<Long, Integer> f16469m = new ConcurrentHashMap();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ConcurrentMap<Long, String> f16470n = new ConcurrentHashMap();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        double f16473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        double f16474b;
        double c;

        private a(double d10, double d11, double d12) {
            this.f16473a = d10;
            this.f16474b = d11;
            this.c = d12;
        }

        public /* synthetic */ a(double d10, double d11, double d12, d dVar) {
            this(d10, d11, d12);
        }
    }

    public class b extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f16475a;
        private Long c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private BDLocation f16477d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private BDLocation f16478e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private BDLocation f16479f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f16480g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private LinkedHashMap<String, Integer> f16481h;

        private b(String str, Long l3, BDLocation bDLocation, BDLocation bDLocation2, BDLocation bDLocation3, String str2, LinkedHashMap<String, Integer> linkedHashMap) {
            this.f16475a = str;
            this.c = l3;
            this.f16477d = bDLocation;
            this.f16478e = bDLocation2;
            this.f16479f = bDLocation3;
            this.f16480g = str2;
            this.f16481h = linkedHashMap;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                c.this.a(this.f16475a, this.c, this.f16477d);
                c.this.j = null;
                c.this.k = null;
                c.this.a(this.f16481h);
                c.this.a(this.f16479f, this.f16477d, this.f16478e, this.f16475a, this.c);
                if (this.f16480g != null) {
                    c.this.f16460a.j().a(this.f16480g);
                }
            } catch (Exception unused) {
            }
            this.f16481h = null;
            this.f16475a = null;
            this.f16480g = null;
            this.c = null;
            this.f16477d = null;
            this.f16478e = null;
            this.f16479f = null;
        }

        public /* synthetic */ b(c cVar, String str, Long l3, BDLocation bDLocation, BDLocation bDLocation2, BDLocation bDLocation3, String str2, LinkedHashMap linkedHashMap, d dVar) {
            this(str, l3, bDLocation, bDLocation2, bDLocation3, str2, linkedHashMap);
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.c.c$c, reason: collision with other inner class name */
    public final class C0087c extends com.baidu.location.e.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f16483b;
        private final String c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f16484d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private c f16485e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f16486f = false;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f16487r = 0;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private long f16488s = -1;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private long f16489t = -1;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private long f16490u = -1;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private long f16491v = -1;

        public C0087c(c cVar, boolean z10) {
            this.f16485e = cVar;
            this.c = z10 ? "load" : "update";
            this.k = new HashMap();
            this.f16483b = h.f16521a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c() {
            this.f16487r++;
            this.f16488s = System.currentTimeMillis();
        }

        private boolean d() {
            if (this.f16487r < 2) {
                return true;
            }
            if (this.f16488s + 43200000 >= System.currentTimeMillis()) {
                return false;
            }
            this.f16487r = 0;
            this.f16488s = -1L;
            return true;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x002d  */
        /* JADX WARN: Code duplicated, block: B:17:0x003c  */
        /* JADX WARN: Code duplicated, block: B:19:0x004c  */
        /* JADX WARN: Code duplicated, block: B:21:0x0053  */
        /* JADX WARN: Code duplicated, block: B:24:0x005c  */
        /* JADX WARN: Code duplicated, block: B:26:0x0068  */
        /* JADX WARN: Code duplicated, block: B:28:0x006c  */
        /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
        private void e() throws Throwable {
            String strG;
            ExecutorService executorServiceC;
            long j;
            String strI;
            this.f16484d = null;
            if (j()) {
                long j2 = this.f16489t;
                if (j2 == -1 || j2 + 86400000 <= System.currentTimeMillis()) {
                    strG = f();
                }
                if (this.f16484d == null) {
                    j = this.f16490u;
                    if (j != -1 || j + 86400000 <= System.currentTimeMillis()) {
                        if (c.this.f16460a.k().a()) {
                            strI = h();
                        } else {
                            strI = i();
                        }
                        this.f16484d = strI;
                    }
                }
                if (this.f16484d != null) {
                    executorServiceC = x.a().c();
                    if (executorServiceC != null) {
                        a(executorServiceC, "https://ofloc.map.baidu.com/offline_loc");
                    } else {
                        e("https://ofloc.map.baidu.com/offline_loc");
                    }
                }
            }
            strG = g();
            this.f16484d = strG;
            if (this.f16484d == null) {
                j = this.f16490u;
                if (j != -1) {
                    if (c.this.f16460a.k().a()) {
                        strI = h();
                    } else {
                        strI = i();
                    }
                    this.f16484d = strI;
                } else {
                    if (c.this.f16460a.k().a()) {
                        strI = h();
                    } else {
                        strI = i();
                    }
                    this.f16484d = strI;
                }
            }
            if (this.f16484d != null) {
                executorServiceC = x.a().c();
                if (executorServiceC != null) {
                    a(executorServiceC, "https://ofloc.map.baidu.com/offline_loc");
                } else {
                    e("https://ofloc.map.baidu.com/offline_loc");
                }
            }
        }

        private String f() {
            JSONObject jSONObject;
            try {
                jSONObject = new JSONObject();
                jSONObject.put("type", "0");
                jSONObject.put(EngineImpl.KEY_CUID, com.baidu.location.e.b.a().c);
                jSONObject.put("ver", "1");
                jSONObject.put("prod", com.baidu.location.e.b.f16806f + ":" + com.baidu.location.e.b.f16805e);
            } catch (Exception unused) {
                jSONObject = null;
            }
            if (jSONObject != null) {
                return Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0060  */
        /* JADX WARN: Code duplicated, block: B:22:0x007d A[Catch: all -> 0x0097, Exception -> 0x00f8, TryCatch #11 {Exception -> 0x00f8, all -> 0x0097, blocks: (B:20:0x0077, B:22:0x007d, B:23:0x0086, B:25:0x008c, B:28:0x009a, B:29:0x009f, B:32:0x00d5), top: B:86:0x0077 }] */
        /* JADX WARN: Code duplicated, block: B:25:0x008c A[Catch: all -> 0x0097, Exception -> 0x00f8, LOOP:0: B:23:0x0086->B:25:0x008c, LOOP_END, TryCatch #11 {Exception -> 0x00f8, all -> 0x0097, blocks: (B:20:0x0077, B:22:0x007d, B:23:0x0086, B:25:0x008c, B:28:0x009a, B:29:0x009f, B:32:0x00d5), top: B:86:0x0077 }] */
        /* JADX WARN: Code duplicated, block: B:32:0x00d5 A[Catch: all -> 0x0097, Exception -> 0x00f8, TRY_LEAVE, TryCatch #11 {Exception -> 0x00f8, all -> 0x0097, blocks: (B:20:0x0077, B:22:0x007d, B:23:0x0086, B:25:0x008c, B:28:0x009a, B:29:0x009f, B:32:0x00d5), top: B:86:0x0077 }] */
        /* JADX WARN: Code duplicated, block: B:58:0x011c  */
        /* JADX WARN: Code duplicated, block: B:70:0x00df A[EXC_TOP_SPLITTER, PHI: r7 r8
  0x00df: PHI (r7v2 org.json.JSONObject) = (r7v1 org.json.JSONObject), (r7v4 org.json.JSONObject) binds: [B:49:0x00fd, B:35:0x00dd] A[DONT_GENERATE, DONT_INLINE]
  0x00df: PHI (r8v4 android.database.Cursor) = (r8v3 android.database.Cursor), (r8v8 android.database.Cursor) binds: [B:49:0x00fd, B:35:0x00dd] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:72:0x00fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:74:0x00da A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:79:0x00f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:82:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:86:0x0077 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:90:? A[SYNTHETIC] */
        private String g() throws Throwable {
            Cursor cursorRawQuery;
            JSONObject jSONObject;
            Cursor cursorRawQuery2;
            long j;
            int count;
            JSONArray jSONArray;
            Cursor cursor = null;
            cursor = null;
            strEncodeOfflineLocationUpdateRequest = null;
            strEncodeOfflineLocationUpdateRequest = null;
            String strEncodeOfflineLocationUpdateRequest = null;
            try {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject = new JSONObject();
                    try {
                        cursorRawQuery2 = c.this.f16467i.rawQuery(String.format("SELECT * FROM %s WHERE frequency>%d ORDER BY frequency DESC LIMIT %d;", "CL", 5, 50), null);
                        int count2 = 0;
                        if (cursorRawQuery2 != null) {
                            try {
                                if (cursorRawQuery2.moveToFirst()) {
                                    count = cursorRawQuery2.getCount();
                                    JSONArray jSONArray2 = new JSONArray();
                                    while (!cursorRawQuery2.isAfterLast()) {
                                        jSONArray2.put(cursorRawQuery2.getString(1));
                                        cursorRawQuery2.moveToNext();
                                    }
                                    jSONObject2.put("cell", jSONArray2);
                                } else {
                                    count = 0;
                                }
                                cursorRawQuery = c.this.f16467i.rawQuery(String.format("SELECT * FROM %s WHERE frequency>%d ORDER BY frequency DESC LIMIT %d;", "AP", 5, 50), null);
                                if (cursorRawQuery != null) {
                                    try {
                                        if (cursorRawQuery.moveToFirst()) {
                                            count2 = cursorRawQuery.getCount();
                                            jSONArray = new JSONArray();
                                            while (!cursorRawQuery.isAfterLast()) {
                                                jSONArray.put(cursorRawQuery.getString(1));
                                                cursorRawQuery.moveToNext();
                                            }
                                            jSONObject2.put(com.quick.qt.analytics.pro.j.aq, jSONArray);
                                        }
                                    } catch (Exception unused) {
                                        if (cursorRawQuery != null) {
                                            try {
                                                cursorRawQuery.close();
                                            } catch (Exception unused2) {
                                            }
                                        }
                                        if (cursorRawQuery2 != null) {
                                            try {
                                                cursorRawQuery2.close();
                                            } catch (Exception unused3) {
                                            }
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        cursor = cursorRawQuery;
                                        if (cursor != null) {
                                            try {
                                                cursor.close();
                                            } catch (Exception unused4) {
                                            }
                                        }
                                        if (cursorRawQuery2 != null) {
                                            throw th;
                                        }
                                        try {
                                            cursorRawQuery2.close();
                                            throw th;
                                        } catch (Exception unused5) {
                                            throw th;
                                        }
                                    }
                                }
                                jSONObject.put("type", "1");
                                jSONObject.put(EngineImpl.KEY_CUID, com.baidu.location.e.b.a().c);
                                jSONObject.put("ver", "1");
                                jSONObject.put("prod", com.baidu.location.e.b.f16806f + ":" + com.baidu.location.e.b.f16805e);
                                if (count == 0 || count2 != 0) {
                                    jSONObject.put("model", jSONObject2);
                                }
                                if (cursorRawQuery != null) {
                                    try {
                                        cursorRawQuery.close();
                                    } catch (Exception unused6) {
                                    }
                                }
                                if (cursorRawQuery2 != null) {
                                    cursorRawQuery2.close();
                                }
                            } catch (Exception unused7) {
                                cursorRawQuery = null;
                                if (cursorRawQuery != null) {
                                    cursorRawQuery.close();
                                }
                                if (cursorRawQuery2 != null) {
                                    cursorRawQuery2.close();
                                }
                                if (jSONObject != null) {
                                    j = this.f16491v;
                                    if (j != -1) {
                                        strEncodeOfflineLocationUpdateRequest = Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
                                        this.f16491v = System.currentTimeMillis();
                                    } else {
                                        strEncodeOfflineLocationUpdateRequest = Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
                                        this.f16491v = System.currentTimeMillis();
                                    }
                                }
                                return jSONObject == null ? strEncodeOfflineLocationUpdateRequest : strEncodeOfflineLocationUpdateRequest;
                            } catch (Throwable th2) {
                                th = th2;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                if (cursorRawQuery2 != null) {
                                    throw th;
                                }
                                cursorRawQuery2.close();
                                throw th;
                            }
                        } else {
                            count = 0;
                            cursorRawQuery = c.this.f16467i.rawQuery(String.format("SELECT * FROM %s WHERE frequency>%d ORDER BY frequency DESC LIMIT %d;", "AP", 5, 50), null);
                            if (cursorRawQuery != null) {
                                if (cursorRawQuery.moveToFirst()) {
                                    count2 = cursorRawQuery.getCount();
                                    jSONArray = new JSONArray();
                                    while (!cursorRawQuery.isAfterLast()) {
                                        jSONArray.put(cursorRawQuery.getString(1));
                                        cursorRawQuery.moveToNext();
                                    }
                                    jSONObject2.put(com.quick.qt.analytics.pro.j.aq, jSONArray);
                                }
                            }
                            jSONObject.put("type", "1");
                            jSONObject.put(EngineImpl.KEY_CUID, com.baidu.location.e.b.a().c);
                            jSONObject.put("ver", "1");
                            jSONObject.put("prod", com.baidu.location.e.b.f16806f + ":" + com.baidu.location.e.b.f16805e);
                            if (count == 0) {
                                jSONObject.put("model", jSONObject2);
                            } else {
                                jSONObject.put("model", jSONObject2);
                            }
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            if (cursorRawQuery2 != null) {
                                cursorRawQuery2.close();
                            }
                        }
                    } catch (Exception unused8) {
                        cursorRawQuery = null;
                        cursorRawQuery2 = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    cursorRawQuery2 = null;
                }
            } catch (Exception unused9) {
                cursorRawQuery = null;
                jSONObject = null;
                cursorRawQuery2 = null;
            }
            if (jSONObject != null && !jSONObject.has("model")) {
                j = this.f16491v;
                if (j != -1 || j + 86400000 < System.currentTimeMillis()) {
                    strEncodeOfflineLocationUpdateRequest = Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
                    this.f16491v = System.currentTimeMillis();
                }
            }
            if (jSONObject == null && jSONObject.has("model")) {
                return Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
            }
        }

        private String h() {
            JSONObject jSONObject;
            try {
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("type", "2");
                    jSONObject.put("ver", "1");
                    jSONObject.put(EngineImpl.KEY_CUID, com.baidu.location.e.b.a().c);
                    jSONObject.put("prod", com.baidu.location.e.b.f16806f + ":" + com.baidu.location.e.b.f16805e);
                    this.f16490u = System.currentTimeMillis();
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                jSONObject = null;
            }
            if (jSONObject != null) {
                return Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
            }
            return null;
        }

        private String i() throws Throwable {
            JSONObject jSONObject;
            try {
                JSONObject jSONObjectB = c.this.f16460a.k().b();
                if (jSONObjectB != null) {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("type", "3");
                        jSONObject.put("ver", "1");
                        jSONObject.put(EngineImpl.KEY_CUID, com.baidu.location.e.b.a().c);
                        jSONObject.put("prod", com.baidu.location.e.b.f16806f + ":" + com.baidu.location.e.b.f16805e);
                        jSONObject.put("rgc", jSONObjectB);
                        this.f16490u = System.currentTimeMillis();
                    } catch (Exception unused) {
                    }
                } else {
                    jSONObject = null;
                }
            } catch (Exception unused2) {
            }
            if (jSONObject != null) {
                return Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
            }
            return null;
        }

        private boolean j() throws Throwable {
            Throwable th;
            Cursor cursor;
            Cursor cursor2;
            Cursor cursorRawQuery = null;
            boolean z10 = true;
            try {
                try {
                    Cursor cursorRawQuery2 = c.this.f16466h.rawQuery("SELECT COUNT(*) FROM AP;", null);
                    try {
                        cursorRawQuery = c.this.f16466h.rawQuery("SELECT COUNT(*) FROM CL", null);
                        if (cursorRawQuery2 != null && cursorRawQuery2.moveToFirst() && cursorRawQuery != null && cursorRawQuery.moveToFirst() && (cursorRawQuery2.getInt(0) != 0 || cursorRawQuery.getInt(0) != 0)) {
                            z10 = false;
                        }
                        if (cursorRawQuery2 != null) {
                            try {
                                cursorRawQuery2.close();
                            } catch (Exception unused) {
                            }
                        }
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    } catch (Exception unused2) {
                        cursor2 = cursorRawQuery;
                        cursorRawQuery = cursorRawQuery2;
                        if (cursorRawQuery != null) {
                            try {
                                cursorRawQuery.close();
                            } catch (Exception unused3) {
                            }
                        }
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        return z10;
                    } catch (Throwable th2) {
                        cursor = cursorRawQuery;
                        cursorRawQuery = cursorRawQuery2;
                        th = th2;
                        if (cursorRawQuery != null) {
                            try {
                                cursorRawQuery.close();
                            } catch (Exception unused4) {
                            }
                        }
                        if (cursor == null) {
                            throw th;
                        }
                        try {
                            cursor.close();
                            throw th;
                        } catch (Exception unused5) {
                            throw th;
                        }
                    }
                } catch (Exception unused6) {
                }
            } catch (Exception unused7) {
                cursor2 = null;
            } catch (Throwable th3) {
                th = th3;
                cursor = null;
            }
            return z10;
        }

        @Override // com.baidu.location.e.g
        public void b() {
            this.f16486f = true;
            this.f16842h = this.f16483b;
            this.k.clear();
            this.k.put("qt", this.c);
            this.k.put(TmpConstant.KEY_IOT_PERFORMANCE_EVENT_REQ, this.f16484d);
        }

        public void a() throws Throwable {
            if (!d() || this.f16486f) {
                return;
            }
            c.this.f16465g.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(String str, String str2, String str3) {
            this.f16484d = str3;
            this.f16483b = androidx.media3.common.d.h("http://", str, "/", str2);
            a(false, "ofloc.map.baidu.com");
        }

        @Override // com.baidu.location.e.g
        public void a(boolean z10) {
            if (z10 && this.j != null) {
                new e(this).start();
            } else {
                this.f16486f = false;
                c();
            }
        }
    }

    public c(h hVar) {
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase;
        this.f16460a = hVar;
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase2 = null;
        try {
            File file = new File(hVar.c(), "ofl_location.db");
            if (!file.exists()) {
                file.createNewFile();
            }
            sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file, (SQLiteDatabase.CursorFactory) null);
        } catch (Exception unused) {
            sQLiteDatabaseOpenOrCreateDatabase = null;
        }
        this.f16466h = sQLiteDatabaseOpenOrCreateDatabase;
        if (sQLiteDatabaseOpenOrCreateDatabase != null) {
            try {
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS AP (id LONG PRIMARY KEY,x DOUBLE,y DOUBLE,r INTEGER,cl DOUBLE,timestamp INTEGER, frequency INTEGER DEFAULT 0);");
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS CL (id LONG PRIMARY KEY,x DOUBLE,y DOUBLE,r INTEGER,cl DOUBLE,timestamp INTEGER, frequency INTEGER DEFAULT 0);");
            } catch (Exception unused2) {
            }
        }
        try {
            File file2 = new File(this.f16460a.c(), "ofl_statistics.db");
            if (!file2.exists()) {
                file2.createNewFile();
            }
            sQLiteDatabaseOpenOrCreateDatabase2 = SQLiteDatabase.openOrCreateDatabase(file2, (SQLiteDatabase.CursorFactory) null);
        } catch (Exception unused3) {
        }
        this.f16467i = sQLiteDatabaseOpenOrCreateDatabase2;
        if (sQLiteDatabaseOpenOrCreateDatabase2 != null) {
            try {
                sQLiteDatabaseOpenOrCreateDatabase2.execSQL("CREATE TABLE IF NOT EXISTS AP (id LONG PRIMARY KEY, originid VARCHAR(15), frequency INTEGER DEFAULT 0);");
                sQLiteDatabaseOpenOrCreateDatabase2.execSQL("CREATE TABLE IF NOT EXISTS CL (id LONG PRIMARY KEY, originid VARCHAR(40), frequency INTEGER DEFAULT 0);");
            } catch (Exception unused4) {
            }
        }
    }

    private double a(double d10, double d11, double d12, double d13) {
        double d14 = d13 - d11;
        double d15 = d12 - d10;
        double radians = Math.toRadians(d10);
        Math.toRadians(d11);
        double radians2 = Math.toRadians(d12);
        Math.toRadians(d13);
        double radians3 = Math.toRadians(d14);
        double radians4 = Math.toRadians(d15) / 2.0d;
        double d16 = radians3 / 2.0d;
        double dSin = (Math.sin(d16) * Math.sin(d16) * Math.cos(radians2) * Math.cos(radians)) + (Math.sin(radians4) * Math.sin(radians4));
        return Math.atan2(Math.sqrt(dSin), Math.sqrt(1.0d - dSin)) * 2.0d * 6378137.0d;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    private int a(ArrayList<a> arrayList, double d10) {
        boolean z10;
        int i3 = 0;
        if (arrayList.size() == 0) {
            return 0;
        }
        int i10 = 0;
        while (true) {
            if (arrayList.size() >= 3) {
                double d11 = 0.0d;
                double d12 = 0.0d;
                for (int i11 = i3; i11 < arrayList.size(); i11++) {
                    d11 += arrayList.get(i11).f16473a;
                    d12 += arrayList.get(i11).f16474b;
                }
                double size = d11 / ((double) arrayList.size());
                double size2 = d12 / ((double) arrayList.size());
                double d13 = -1.0d;
                int i12 = -1;
                for (int i13 = i3; i13 < arrayList.size(); i13++) {
                    double d14 = d13;
                    double dA = a(size2, size, arrayList.get(i13).f16474b, arrayList.get(i13).f16473a);
                    if (dA > d14) {
                        d13 = dA;
                        i12 = i13;
                    } else {
                        d13 = d14;
                    }
                }
                if (d13 <= d10 || i12 < 0 || i12 >= arrayList.size()) {
                    z10 = false;
                } else {
                    i10++;
                    arrayList.remove(i12);
                    z10 = true;
                }
            } else {
                z10 = false;
            }
            if (!z10) {
                return i10;
            }
            i3 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x010a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0110  */
    /* JADX WARN: Code duplicated, block: B:56:0x0112  */
    public Cursor a(j.a aVar) throws Throwable {
        BDLocation bDLocationA;
        int i3;
        int i10;
        Double dValueOf;
        Double dValueOf2;
        Double dValueOf3;
        Double dValueOf4;
        int i11;
        BDLocation bDLocation;
        List<Poi> listB;
        int i12;
        String str;
        int i13;
        BDLocation bDLocation2;
        String string;
        BDLocation bDLocation3 = new BDLocation();
        bDLocation3.setLocType(67);
        if (aVar.c) {
            String str2 = aVar.f16542b;
            LinkedHashMap<String, Integer> linkedHashMap = aVar.f16548i;
            int i14 = aVar.f16545f;
            BDLocation bDLocation4 = aVar.f16546g;
            long jEncode3 = Long.MIN_VALUE;
            BDLocation bDLocationA2 = (str2 == null || this.f16466h == null || (jEncode3 = Jni.encode3(str2)) == null) ? null : a(jEncode3);
            if (linkedHashMap == null || linkedHashMap.size() <= 0 || this.f16466h == null) {
                bDLocationA = null;
            } else {
                this.f16469m.clear();
                this.f16468l.clear();
                this.f16470n.clear();
                bDLocationA = a(linkedHashMap, bDLocationA2, i14);
            }
            if (bDLocationA2 != null) {
                dValueOf = Double.valueOf(bDLocationA2.getLongitude());
                dValueOf2 = Double.valueOf(bDLocationA2.getLatitude());
                i3 = 1;
                i10 = 0;
                double[] dArrCoorEncrypt = Jni.coorEncrypt(bDLocationA2.getLongitude(), bDLocationA2.getLatitude(), BDLocation.BDLOCATION_BD09LL_TO_GCJ02);
                bDLocationA2.setCoorType("gcj02");
                bDLocationA2.setLatitude(dArrCoorEncrypt[1]);
                bDLocationA2.setLongitude(dArrCoorEncrypt[0]);
                bDLocationA2.setNetworkLocationType("cl");
            } else {
                i3 = 1;
                i10 = 0;
                dValueOf = null;
                dValueOf2 = null;
            }
            if (bDLocationA != null) {
                dValueOf3 = Double.valueOf(bDLocationA.getLongitude());
                dValueOf4 = Double.valueOf(bDLocationA.getLatitude());
                double[] dArrCoorEncrypt2 = Jni.coorEncrypt(bDLocationA.getLongitude(), bDLocationA.getLatitude(), BDLocation.BDLOCATION_BD09LL_TO_GCJ02);
                bDLocationA.setCoorType("gcj02");
                bDLocationA.setLatitude(dArrCoorEncrypt2[i3]);
                bDLocationA.setLongitude(dArrCoorEncrypt2[i10]);
                bDLocationA.setNetworkLocationType("wf");
            } else {
                dValueOf3 = null;
                dValueOf4 = null;
            }
            if (bDLocationA2 != null && bDLocationA == null) {
                i11 = i3;
            } else if (bDLocationA2 != null || bDLocationA == null) {
                i11 = (bDLocationA2 == null || bDLocationA == null) ? i10 : 4;
            } else {
                i11 = 2;
            }
            int i15 = aVar.f16545f > 0 ? i3 : i10;
            int i16 = (linkedHashMap == 0 || linkedHashMap.size() <= 0) ? i3 : i10;
            if (i15 != 0) {
                if (bDLocationA != null) {
                    dValueOf = dValueOf3;
                    dValueOf2 = dValueOf4;
                    bDLocation = bDLocationA;
                } else if (i16 == 0 || bDLocationA2 == null) {
                    bDLocation = r3;
                    dValueOf = null;
                    dValueOf2 = null;
                } else {
                    bDLocation = bDLocationA2;
                }
            } else if (bDLocationA != null) {
                dValueOf = dValueOf3;
                dValueOf2 = dValueOf4;
                bDLocation = bDLocationA;
            } else if (bDLocationA2 != null) {
                bDLocation = bDLocationA2;
            } else {
                bDLocation = r3;
                dValueOf = null;
                dValueOf2 = null;
            }
            if (aVar.f16544e && this.f16460a.l().l() && dValueOf2 != null && dValueOf != null) {
                bDLocation.setAddr(this.f16460a.k().a(dValueOf.doubleValue(), dValueOf2.doubleValue()));
            }
            if (i15 != 0 && aVar.f16544e && bDLocation.getAddrStr() == null) {
                i11 = i10;
                bDLocation = bDLocation3;
                dValueOf = null;
                dValueOf2 = null;
            }
            if ((!aVar.f16543d && !aVar.f16547h) || dValueOf2 == null || dValueOf == null) {
                listB = null;
            } else {
                listB = this.f16460a.k().b(dValueOf.doubleValue(), dValueOf2.doubleValue());
                if (aVar.f16543d) {
                    bDLocation.setPoiList(listB);
                }
            }
            if (i15 != 0 && aVar.f16543d && (listB == null || listB.size() <= 0)) {
                i11 = i10;
                bDLocation = r3;
            }
            if (!aVar.f16547h || listB == null || listB.size() <= 0) {
                i12 = i10;
                str = null;
            } else {
                Locale locale = Locale.CHINA;
                i12 = i10;
                str = "在" + listB.get(i12).getName() + "附近";
                bDLocation.setLocationDescribe(str);
            }
            if (i15 != 0 && aVar.f16547h && str == null) {
                i13 = i12;
                bDLocation2 = r3;
            } else {
                i13 = i11;
                bDLocation2 = bDLocation;
            }
            StringBuffer stringBuffer = new StringBuffer();
            String str3 = aVar.f16541a;
            if (str3 != null) {
                stringBuffer.append(str3);
                stringBuffer.append(j.a(bDLocationA, bDLocationA2, aVar));
                stringBuffer.append(j.a(bDLocation2, i13));
                string = stringBuffer.toString();
            } else {
                string = null;
            }
            new d(this, str2, jEncode3, bDLocationA2, bDLocationA, bDLocation4, string, linkedHashMap).start();
            bDLocation3 = bDLocation2;
        }
        return j.a(bDLocation3);
    }

    public void b() throws Throwable {
        this.f16465g.a();
    }

    public SQLiteDatabase a() {
        return this.f16467i;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    private BDLocation a(Long l3) throws Throwable {
        double d10;
        Cursor cursorRawQuery;
        double d11;
        int i3;
        double d12;
        double d13;
        int i10 = 0;
        this.f16472p = false;
        Long l10 = this.f16463e;
        Cursor cursor = null;
        boolean z10 = true;
        if (l10 == null || !l10.equals(l3)) {
            Locale locale = Locale.US;
            d10 = 0.0d;
            try {
                cursorRawQuery = this.f16466h.rawQuery("SELECT * FROM CL WHERE id = " + l3 + " AND timestamp + 15552000 > " + (System.currentTimeMillis() / 1000) + ";", null);
                if (cursorRawQuery != null) {
                    try {
                        try {
                            if (!cursorRawQuery.moveToFirst() || cursorRawQuery.getDouble(cursorRawQuery.getColumnIndex("cl")) <= 0.0d) {
                                z10 = false;
                                d13 = 0.0d;
                            } else {
                                try {
                                    d11 = cursorRawQuery.getDouble(cursorRawQuery.getColumnIndex("x"));
                                    try {
                                        d10 = cursorRawQuery.getDouble(cursorRawQuery.getColumnIndex("y"));
                                        i10 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("r"));
                                        if (cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("timestamp")) + 604800 < System.currentTimeMillis() / 1000) {
                                            this.f16472p = true;
                                        }
                                        int i11 = 300;
                                        if (i10 < 300) {
                                            i10 = i11;
                                        } else {
                                            i11 = 2000;
                                            if (2000 < i10) {
                                                i10 = i11;
                                            }
                                        }
                                        this.c = d11;
                                        this.f16462d = d10;
                                        this.f16461b = i10;
                                        this.f16463e = l3;
                                        d13 = d10;
                                        d10 = d11;
                                    } catch (Exception unused) {
                                        if (cursorRawQuery != null) {
                                            try {
                                                cursorRawQuery.close();
                                            } catch (Exception unused2) {
                                            }
                                        }
                                        i3 = i10;
                                        d12 = d11;
                                    }
                                } catch (Exception unused3) {
                                    d11 = 0.0d;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    i3 = i10;
                                    d12 = d11;
                                    if (z10) {
                                        return null;
                                    }
                                    BDLocation bDLocation = new BDLocation();
                                    bDLocation.setRadius(i3);
                                    bDLocation.setLatitude(d10);
                                    bDLocation.setLongitude(d12);
                                    bDLocation.setNetworkLocationType("cl");
                                    bDLocation.setLocType(66);
                                    return bDLocation;
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            cursor = cursorRawQuery;
                            if (cursor != null) {
                                try {
                                    cursor.close();
                                } catch (Exception unused4) {
                                }
                            }
                            throw th;
                        }
                    } catch (Exception unused5) {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                    d13 = 0.0d;
                }
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception unused6) {
                    }
                }
                i3 = i10;
                d12 = d10;
                d10 = d13;
            } catch (Exception unused7) {
                z10 = false;
                cursorRawQuery = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            d12 = this.c;
            d10 = this.f16462d;
            i3 = this.f16461b;
        }
        if (z10) {
            return null;
        }
        BDLocation bDLocation2 = new BDLocation();
        bDLocation2.setRadius(i3);
        bDLocation2.setLatitude(d10);
        bDLocation2.setLongitude(d12);
        bDLocation2.setNetworkLocationType("cl");
        bDLocation2.setLocType(66);
        return bDLocation2;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x02de  */
    /* JADX WARN: Code duplicated, block: B:135:0x0302  */
    /* JADX WARN: Code duplicated, block: B:136:0x031c A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:148:0x02fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x02f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private BDLocation a(LinkedHashMap<String, Integer> linkedHashMap, BDLocation bDLocation, int i3) throws Throwable {
        int i10;
        double latitude;
        double longitude;
        Cursor cursor;
        Cursor cursorRawQuery;
        boolean z10;
        int i11;
        int i12;
        double d10;
        Cursor cursor2;
        double d11;
        boolean z11;
        double d12;
        double d13;
        ArrayList<a> arrayList;
        double d14;
        double d15;
        int i13;
        c cVar = this;
        int i14 = 0;
        cVar.f16471o.setLength(0);
        int i15 = 1;
        if (bDLocation != null) {
            latitude = bDLocation.getLatitude();
            longitude = bDLocation.getLongitude();
            i10 = 1;
        } else {
            i10 = 0;
            latitude = 0.0d;
            longitude = 0.0d;
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<Map.Entry<String, Integer>> it = linkedHashMap.entrySet().iterator();
        boolean z12 = true;
        for (int i16 = 0; i16 < Math.min(linkedHashMap.size(), 30); i16++) {
            Map.Entry<String, Integer> next = it.next();
            String key = next.getKey();
            Integer value = next.getValue();
            if (value.intValue() < 0) {
                value = Integer.valueOf(-value.intValue());
            }
            Long lEncode3 = Jni.encode3(key);
            if (lEncode3 != null) {
                cVar.f16470n.put(lEncode3, key);
                if (z12) {
                    z12 = false;
                } else {
                    stringBuffer.append(StringUtil.COMMA);
                }
                cVar.f16469m.put(lEncode3, value);
                stringBuffer.append(lEncode3);
            }
        }
        double d16 = 0.0d;
        Locale locale = Locale.US;
        long j = 1000;
        try {
            cursorRawQuery = cVar.f16466h.rawQuery("SELECT * FROM AP WHERE id IN (" + ((Object) stringBuffer) + ") AND timestamp+7776000>" + (System.currentTimeMillis() / 1000) + ";", null);
            if (cursorRawQuery != null) {
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        ArrayList<a> arrayList2 = new ArrayList<>();
                        while (!cursorRawQuery.isAfterLast()) {
                            Long lValueOf = Long.valueOf(cursorRawQuery.getLong(i14));
                            double d17 = cursorRawQuery.getDouble(i15);
                            double d18 = cursorRawQuery.getDouble(2);
                            int i17 = cursorRawQuery.getInt(3);
                            double d19 = cursorRawQuery.getDouble(4);
                            int i18 = cursorRawQuery.getInt(5);
                            j = j;
                            cVar.f16468l.add(lValueOf);
                            if (i18 + 604800 < System.currentTimeMillis() / j) {
                                try {
                                    if (cVar.f16471o.length() > 0) {
                                        cVar.f16471o.append(",");
                                    }
                                    cVar.f16471o.append(String.format(Locale.US, "(%d,\"%s\",%d)", lValueOf, cVar.f16470n.get(lValueOf), Integer.valueOf(BuglyStrategy.a.MAX_USERDATA_VALUE_LENGTH)));
                                } catch (Exception unused) {
                                    i11 = 0;
                                    z10 = false;
                                    if (cursorRawQuery != null) {
                                        try {
                                            cursorRawQuery.close();
                                        } catch (Exception unused2) {
                                        }
                                    }
                                    i12 = i11;
                                    d10 = d16;
                                    if (z10) {
                                        return null;
                                    }
                                    BDLocation bDLocation2 = new BDLocation();
                                    bDLocation2.setRadius(i12);
                                    bDLocation2.setLatitude(d10);
                                    bDLocation2.setLongitude(d16);
                                    bDLocation2.setNetworkLocationType("wf");
                                    bDLocation2.setLocType(66);
                                    return bDLocation2;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor = cursorRawQuery;
                                    if (cursor != null) {
                                        try {
                                            cursor.close();
                                        } catch (Exception unused3) {
                                        }
                                    }
                                    throw th;
                                }
                            }
                            if (d19 <= 0.0d) {
                                cursorRawQuery.moveToNext();
                            } else {
                                if (d17 <= 0.0d || d18 <= 0.0d || i17 <= 0 || i17 >= 1000) {
                                    d12 = latitude;
                                    d13 = longitude;
                                    cursor2 = cursorRawQuery;
                                    arrayList = arrayList2;
                                } else {
                                    if (i10 == i15) {
                                        cursor2 = cursorRawQuery;
                                        arrayList = arrayList2;
                                        d14 = d17;
                                        d15 = d18;
                                        i13 = 100;
                                        try {
                                            try {
                                                d12 = latitude;
                                                d13 = longitude;
                                                if (cVar.a(latitude, longitude, d15, d14) > 10000.0d) {
                                                    cursor2.moveToNext();
                                                    cursorRawQuery = cursor2;
                                                    arrayList2 = arrayList;
                                                    longitude = d13;
                                                    latitude = d12;
                                                }
                                            } catch (Exception unused4) {
                                                cursorRawQuery = cursor2;
                                                i11 = 0;
                                                z10 = false;
                                                if (cursorRawQuery != null) {
                                                    cursorRawQuery.close();
                                                }
                                                i12 = i11;
                                                d10 = d16;
                                                if (z10) {
                                                    return null;
                                                }
                                                BDLocation bDLocation3 = new BDLocation();
                                                bDLocation3.setRadius(i12);
                                                bDLocation3.setLatitude(d10);
                                                bDLocation3.setLongitude(d16);
                                                bDLocation3.setNetworkLocationType("wf");
                                                bDLocation3.setLocType(66);
                                                return bDLocation3;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            cursor = cursor2;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            throw th;
                                        }
                                    } else {
                                        d12 = latitude;
                                        d13 = longitude;
                                        cursor2 = cursorRawQuery;
                                        arrayList = arrayList2;
                                        d14 = d17;
                                        d15 = d18;
                                        i13 = 100;
                                    }
                                    int iMin = Math.min(i13, Math.max(30, cVar.f16469m.get(lValueOf).intValue()));
                                    arrayList.add(new a(d14, d15, Math.exp(Math.pow(Math.max(50.0d, i17), 0.6d) * (-0.065d) * ((iMin > 70 ? ((double) (iMin - 70)) / 30.0d : ((double) (iMin - 70)) / 50.0d) + 1.0d)), null));
                                }
                                cursor2.moveToNext();
                                cVar = this;
                                cursorRawQuery = cursor2;
                                arrayList2 = arrayList;
                                longitude = d13;
                                latitude = d12;
                                i15 = 1;
                            }
                            i14 = 0;
                        }
                        double d20 = latitude;
                        double d21 = longitude;
                        cursor2 = cursorRawQuery;
                        ArrayList<a> arrayList3 = arrayList2;
                        i12 = 100;
                        a(arrayList3, 1000.0d);
                        double d22 = 0.0d;
                        double d23 = 0.0d;
                        double d24 = 0.0d;
                        int i19 = 0;
                        while (i19 < arrayList3.size()) {
                            a aVar = arrayList3.get(i19);
                            int i20 = i10;
                            double d25 = aVar.c;
                            if (d25 > 0.0d) {
                                double d26 = d22;
                                d23 += aVar.f16473a * d25;
                                d24 += aVar.f16474b * d25;
                                d22 = d26 + d25;
                            }
                            i19++;
                            i10 = i20;
                        }
                        double d27 = d22;
                        int i21 = i10;
                        if (d27 <= 0.0d || d23 <= 0.0d || d24 <= 0.0d) {
                            d10 = 0.0d;
                            d11 = 0.0d;
                            z11 = false;
                            i12 = 0;
                        } else {
                            double d28 = d23 / d27;
                            double d29 = d24 / d27;
                            float fA = CropImageView.DEFAULT_ASPECT_RATIO;
                            for (int i22 = 0; i22 < arrayList3.size(); i22++) {
                                try {
                                    fA = (float) (((double) fA) + a(d28, d29, arrayList3.get(i22).f16473a, arrayList3.get(i22).f16474b));
                                } catch (Exception unused5) {
                                    d16 = d28;
                                    d16 = d29;
                                    cursorRawQuery = cursor2;
                                    i11 = 0;
                                    z10 = true;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    i12 = i11;
                                    d10 = d16;
                                    if (z10) {
                                        return null;
                                    }
                                    BDLocation bDLocation4 = new BDLocation();
                                    bDLocation4.setRadius(i12);
                                    bDLocation4.setLatitude(d10);
                                    bDLocation4.setLongitude(d16);
                                    bDLocation4.setNetworkLocationType("wf");
                                    bDLocation4.setLocType(66);
                                    return bDLocation4;
                                }
                            }
                            int iRound = Math.round(fA / arrayList3.size());
                            if (iRound < 30) {
                                i12 = 30;
                            } else if (100 >= iRound) {
                                i12 = iRound;
                            }
                            d11 = d28;
                            d10 = d29;
                            z11 = true;
                        }
                        if (i21 == 0) {
                            try {
                                if (arrayList3.size() <= 1) {
                                    z11 = false;
                                }
                            } catch (Exception unused6) {
                                z10 = z11;
                                d16 = d10;
                                d16 = d11;
                                cursorRawQuery = cursor2;
                                i11 = i12;
                                if (cursorRawQuery != null) {
                                    cursorRawQuery.close();
                                }
                                i12 = i11;
                                d10 = d16;
                            }
                        }
                        if (arrayList3.size() < i3 && (((double) arrayList3.size()) * 1.0d) / ((double) linkedHashMap.size()) < 0.5d) {
                            z11 = false;
                        }
                        if (i21 == 1 && z11 && a(d20, d21, d10, d11) > 10000.0d) {
                            d16 = d11;
                        } else {
                            z10 = z11;
                            d16 = d11;
                        }
                    } else {
                        cursor2 = cursorRawQuery;
                        d10 = 0.0d;
                        d16 = 0.0d;
                        i12 = 0;
                    }
                    z10 = false;
                } catch (Exception unused7) {
                } catch (Throwable th3) {
                    th = th3;
                    cursor2 = cursorRawQuery;
                }
            } else {
                cursor2 = cursorRawQuery;
                d10 = 0.0d;
                d16 = 0.0d;
                i12 = 0;
                z10 = false;
            }
            if (cursor2 != null) {
                try {
                    cursor2.close();
                } catch (Exception unused8) {
                }
            }
        } catch (Exception unused9) {
            cursorRawQuery = null;
        } catch (Throwable th4) {
            th = th4;
            cursor = null;
        }
        if (z10) {
            return null;
        }
        BDLocation bDLocation5 = new BDLocation();
        bDLocation5.setRadius(i12);
        bDLocation5.setLatitude(d10);
        bDLocation5.setLongitude(d16);
        bDLocation5.setNetworkLocationType("wf");
        bDLocation5.setLocType(66);
        return bDLocation5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BDLocation bDLocation, BDLocation bDLocation2, BDLocation bDLocation3, String str, Long l3) {
        if (bDLocation == null || bDLocation.getLocType() != 161) {
            return;
        }
        if (bDLocation2 != null && bDLocation.getNetworkLocationType() != null && bDLocation.getNetworkLocationType().equals("cl") && a(bDLocation2.getLatitude(), bDLocation2.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude()) > 300.0d) {
            Locale locale = Locale.US;
            String str2 = "INSERT OR REPLACE INTO CL VALUES (" + l3 + ",\"" + str + "\",100000);";
            try {
                this.f16466h.execSQL("UPDATE CL SET cl = 0 WHERE id = " + l3 + ";");
                this.f16467i.execSQL(str2);
            } catch (Exception unused) {
            }
        }
        if (bDLocation3 == null || bDLocation.getNetworkLocationType() == null || !bDLocation.getNetworkLocationType().equals("wf") || a(bDLocation3.getLatitude(), bDLocation3.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude()) <= 100.0d) {
            return;
        }
        try {
            String str3 = "UPDATE AP SET cl = 0 WHERE id In (" + this.j.toString() + ");";
            String str4 = "INSERT OR REPLACE INTO AP VALUES " + this.k.toString() + ";";
            this.f16466h.execSQL(str3);
            this.f16467i.execSQL(str4);
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Long l3, BDLocation bDLocation) {
        if (str != null) {
            try {
                if (bDLocation != null) {
                    Locale locale = Locale.US;
                    this.f16466h.execSQL("UPDATE CL SET frequency=frequency+1 WHERE id = " + l3 + ";");
                } else {
                    Locale locale2 = Locale.US;
                    String str2 = "UPDATE CL SET frequency=frequency+1 WHERE id = " + l3 + ";";
                    this.f16467i.execSQL("INSERT OR IGNORE INTO CL VALUES (" + l3 + ",\"" + str + "\",0);");
                    this.f16467i.execSQL(str2);
                }
            } catch (Exception unused) {
            }
            if (this.f16472p) {
                Locale locale3 = Locale.US;
                try {
                    this.f16467i.execSQL("INSERT OR IGNORE INTO CL VALUES (" + l3 + ",\"" + str + "\",100000);");
                } catch (Exception unused2) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, String str3) {
        this.f16464f.a(str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(LinkedHashMap<String, Integer> linkedHashMap) {
        if (linkedHashMap == null || linkedHashMap.size() <= 0) {
            return;
        }
        this.j = new StringBuffer();
        this.k = new StringBuffer();
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        ConcurrentMap<Long, Integer> concurrentMap = this.f16469m;
        if (concurrentMap != null && concurrentMap.keySet() != null) {
            boolean z10 = true;
            boolean z11 = true;
            for (Long l3 : this.f16469m.keySet()) {
                try {
                    if (this.f16468l.contains(l3)) {
                        if (z10) {
                            z10 = false;
                        } else {
                            this.j.append(StringUtil.COMMA);
                            this.k.append(StringUtil.COMMA);
                        }
                        this.j.append(l3);
                        String str = this.f16470n.get(l3);
                        StringBuffer stringBuffer3 = this.k;
                        stringBuffer3.append('(');
                        stringBuffer3.append(l3);
                        stringBuffer3.append(StringUtil.COMMA);
                        stringBuffer3.append(StringUtil.DOUBLE_QUOTE);
                        stringBuffer3.append(str);
                        stringBuffer3.append(StringUtil.DOUBLE_QUOTE);
                        stringBuffer3.append(StringUtil.COMMA);
                        stringBuffer3.append(BuglyStrategy.a.MAX_USERDATA_VALUE_LENGTH);
                        stringBuffer3.append(')');
                    } else {
                        String str2 = this.f16470n.get(l3);
                        if (z11) {
                            z11 = false;
                        } else {
                            stringBuffer.append(StringUtil.COMMA);
                            stringBuffer2.append(StringUtil.COMMA);
                        }
                        stringBuffer.append(l3);
                        stringBuffer2.append('(');
                        stringBuffer2.append(l3);
                        stringBuffer2.append(StringUtil.COMMA);
                        stringBuffer2.append(StringUtil.DOUBLE_QUOTE);
                        stringBuffer2.append(str2);
                        stringBuffer2.append(StringUtil.DOUBLE_QUOTE);
                        stringBuffer2.append(",0)");
                    }
                } catch (Exception unused) {
                }
            }
        }
        Locale locale = Locale.US;
        try {
            this.f16466h.execSQL(androidx.compose.foundation.text.o.C("UPDATE AP SET frequency=frequency+1 WHERE id IN(", this.j.toString(), ")"));
        } catch (Exception unused2) {
        }
        StringBuffer stringBuffer4 = this.f16471o;
        if (stringBuffer4 != null && stringBuffer4.length() > 0) {
            if (stringBuffer2.length() > 0) {
                stringBuffer2.append(",");
            }
            stringBuffer2.append(this.f16471o);
        }
        try {
            String str3 = "INSERT OR IGNORE INTO AP VALUES " + stringBuffer2.toString() + ";";
            String str4 = "UPDATE AP SET frequency=frequency+1 WHERE id in (" + stringBuffer.toString() + ");";
            if (stringBuffer2.length() > 0) {
                this.f16467i.execSQL(str3);
            }
            if (stringBuffer.length() > 0) {
                this.f16467i.execSQL(str4);
            }
        } catch (Exception unused3) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String[] strArr) {
        this.f16460a.l().a(strArr);
    }
}
