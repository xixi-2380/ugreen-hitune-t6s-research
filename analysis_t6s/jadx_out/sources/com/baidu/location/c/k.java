package com.baidu.location.c;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.location.Jni;
import com.baidu.location.b.x;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f16549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f16550e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SQLiteDatabase f16552b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f16551a = null;
    private final a c = new a(this);

    public class a extends com.baidu.location.e.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f16554b;
        private long c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f16555d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f16556e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f16557f = false;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private k f16558r;

        public a(k kVar) {
            this.f16558r = kVar;
            this.k = new HashMap();
            this.f16554b = 0;
            this.c = -1L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            if (this.f16556e) {
                return;
            }
            this.f16555d = this.f16558r.b();
            long j = this.c;
            if (j != -1 && j + 86400000 <= System.currentTimeMillis()) {
                this.f16554b = 0;
                this.c = -1L;
            }
            if (this.f16555d == null || this.f16554b >= 2) {
                return;
            }
            this.f16556e = true;
            ExecutorService executorServiceC = x.a().c();
            if (executorServiceC != null) {
                a(executorServiceC, "https://ofloc.map.baidu.com/offline_loc");
            } else {
                e("https://ofloc.map.baidu.com/offline_loc");
            }
        }

        @Override // com.baidu.location.e.g
        public void b() {
            this.k.clear();
            this.k.put("qt", "ofbh");
            this.k.put(TmpConstant.KEY_IOT_PERFORMANCE_EVENT_REQ, this.f16555d);
            this.f16842h = h.f16521a;
        }

        @Override // com.baidu.location.e.g
        public void a(boolean z10) {
            String str;
            this.f16557f = false;
            if (z10 && (str = this.j) != null) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.has(com.quick.qt.analytics.pro.j.ai) && jSONObject.getInt(com.quick.qt.analytics.pro.j.ai) == 161) {
                        this.f16557f = true;
                    }
                } catch (Exception unused) {
                }
            }
            if (!this.f16557f) {
                this.f16554b++;
                this.c = System.currentTimeMillis();
            }
            this.f16558r.a(this.f16557f);
            this.f16556e = false;
        }
    }

    static {
        Locale locale = Locale.US;
        f16549d = "DELETE FROM LOG WHERE timestamp NOT IN (SELECT timestamp FROM LOG ORDER BY timestamp DESC LIMIT 3000);";
        f16550e = "SELECT * FROM LOG ORDER BY timestamp DESC LIMIT 3;";
    }

    public k(SQLiteDatabase sQLiteDatabase) {
        this.f16552b = sQLiteDatabase;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            return;
        }
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS LOG(timestamp LONG PRIMARY KEY, log VARCHAR(4000))");
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b() throws Throwable {
        String str;
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        Cursor cursor = null;
        string = null;
        string = null;
        string = null;
        String string = null;
        Cursor cursor2 = null;
        try {
            Cursor cursorRawQuery = this.f16552b.rawQuery(f16550e, null);
            if (cursorRawQuery != null) {
                try {
                    if (cursorRawQuery.getCount() > 0) {
                        StringBuffer stringBuffer = new StringBuffer();
                        cursorRawQuery.moveToFirst();
                        while (!cursorRawQuery.isAfterLast()) {
                            jSONArray.put(cursorRawQuery.getString(1));
                            if (stringBuffer.length() != 0) {
                                stringBuffer.append(",");
                            }
                            stringBuffer.append(cursorRawQuery.getLong(0));
                            cursorRawQuery.moveToNext();
                        }
                        try {
                            jSONObject.put("ofloc", jSONArray);
                            string = jSONObject.toString();
                        } catch (JSONException unused) {
                        }
                        this.f16551a = stringBuffer.toString();
                    }
                } catch (Exception unused2) {
                    str = string;
                    cursor2 = cursorRawQuery;
                    if (cursor2 != null) {
                        try {
                            cursor2.close();
                        } catch (Exception unused3) {
                        }
                    }
                    return str;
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
            }
            if (cursorRawQuery == null) {
                return string;
            }
            try {
                cursorRawQuery.close();
                return string;
            } catch (Exception unused5) {
                return string;
            }
        } catch (Exception unused6) {
            str = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public void a() {
        this.c.a();
    }

    public void a(String str) {
        String strEncodeOfflineLocationUpdateRequest = Jni.encodeOfflineLocationUpdateRequest(str);
        Locale locale = Locale.US;
        try {
            this.f16552b.execSQL("INSERT OR IGNORE INTO LOG VALUES (" + System.currentTimeMillis() + ",\"" + strEncodeOfflineLocationUpdateRequest + "\");");
            this.f16552b.execSQL(f16549d);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z10) {
        String str;
        if (z10 && (str = this.f16551a) != null) {
            String strC = androidx.compose.foundation.text.o.C("DELETE FROM LOG WHERE timestamp in (", str, ");");
            try {
                if (this.f16551a.length() > 0) {
                    this.f16552b.execSQL(strC);
                }
            } catch (Exception unused) {
            }
        }
        this.f16551a = null;
    }
}
