package com.quick.qt.analytics.pro;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.quick.qt.analytics.MobclickAgent;
import com.quick.qt.commonsdk.config.FieldManager;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.service.UMGlobalContext;
import com.quick.qt.commonsdk.statistics.common.DataHelper;
import com.quick.qt.commonsdk.statistics.internal.PreferenceWrapper;
import com.quick.qt.commonsdk.utils.UMUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f24398a = 2049;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f24399b = 2050;
    private static final int c = 1000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Context f24400d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f24401e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f24402f = "umeng+";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f24403g = "ek__id";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f24404h = "ek_key";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<String> f24405i;
    private List<Integer> j;
    private String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List<String> f24406l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f24407m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private CountDownLatch f24408n;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum a {
        AUTOPAGE,
        PAGE,
        BEGIN,
        END,
        NEWSESSION,
        INSTANTSESSIONBEGIN
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final o f24415a = new o();

        private b() {
        }
    }

    public static o a(Context context) {
        o oVar = b.f24415a;
        if (f24400d == null && context != null) {
            f24400d = context.getApplicationContext();
            oVar.k();
        }
        return oVar;
    }

    private void k() {
        synchronized (this) {
            l();
            this.f24405i.clear();
            this.f24406l.clear();
            this.j.clear();
        }
    }

    private void l() {
        try {
            if (TextUtils.isEmpty(f24401e)) {
                String multiProcessSP = UMUtils.getMultiProcessSP(f24400d, f24403g);
                if (TextUtils.isEmpty(multiProcessSP)) {
                    multiProcessSP = PreferenceWrapper.getDefault(f24400d).getString(f24403g, null);
                    if (TextUtils.isEmpty(multiProcessSP)) {
                        multiProcessSP = UMUtils.genId();
                    }
                    if (!TextUtils.isEmpty(multiProcessSP)) {
                        UMUtils.setMultiProcessSP(f24400d, f24403g, multiProcessSP);
                    }
                }
                if (!TextUtils.isEmpty(multiProcessSP)) {
                    String strSubstring = multiProcessSP.substring(1, 9);
                    StringBuilder sb2 = new StringBuilder();
                    for (int i3 = 0; i3 < strSubstring.length(); i3++) {
                        char cCharAt = strSubstring.charAt(i3);
                        if (!Character.isDigit(cCharAt)) {
                            sb2.append(cCharAt);
                        } else if (Integer.parseInt(Character.toString(cCharAt)) == 0) {
                            sb2.append(0);
                        } else {
                            sb2.append(10 - Integer.parseInt(Character.toString(cCharAt)));
                        }
                    }
                    f24401e = sb2.toString();
                }
                if (TextUtils.isEmpty(f24401e)) {
                    return;
                }
                f24401e += new StringBuilder(f24401e).reverse().toString();
                String multiProcessSP2 = UMUtils.getMultiProcessSP(f24400d, f24404h);
                if (TextUtils.isEmpty(multiProcessSP2)) {
                    UMUtils.setMultiProcessSP(f24400d, f24404h, c(f24402f));
                } else {
                    if (f24402f.equals(d(multiProcessSP2))) {
                        return;
                    }
                    b(true, false);
                    a(true, false);
                    h();
                    i();
                }
            }
        } catch (Throwable unused) {
        }
    }

    public void b() {
        this.f24406l.clear();
    }

    public boolean c() {
        return this.f24406l.isEmpty();
    }

    public void d() {
        SQLiteDatabase sQLiteDatabaseA = null;
        try {
            try {
                try {
                    sQLiteDatabaseA = m.a(f24400d).a();
                    sQLiteDatabaseA.beginTransaction();
                    String strC = aa.a().c();
                    if (TextUtils.isEmpty(strC)) {
                        try {
                            sQLiteDatabaseA.endTransaction();
                        } catch (Throwable unused) {
                        }
                        m.a(f24400d).b();
                        return;
                    }
                    String[] strArr = {"", "-1"};
                    for (int i3 = 0; i3 < 2; i3++) {
                        sQLiteDatabaseA.execSQL("update __et set __i=\"" + strC + "\" where __i=\"" + strArr[i3] + "\"");
                    }
                    sQLiteDatabaseA.setTransactionSuccessful();
                } finally {
                    if (sQLiteDatabaseA != null) {
                        try {
                            sQLiteDatabaseA.endTransaction();
                        } catch (Throwable unused2) {
                        }
                    }
                    m.a(f24400d).b();
                }
            } catch (SQLiteDatabaseCorruptException unused3) {
                n.a(f24400d);
            } catch (Throwable unused4) {
                if (sQLiteDatabaseA != null) {
                }
            }
        } catch (Throwable unused5) {
        }
    }

    public boolean e() {
        return this.f24405i.isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0089 A[DONT_GENERATE, EXC_TOP_SPLITTER, PHI: r4 r6
  0x0089: PHI (r4v3 org.json.JSONObject) = (r4v2 org.json.JSONObject), (r4v5 org.json.JSONObject) binds: [B:28:0x0087, B:34:0x00a1] A[DONT_GENERATE, DONT_INLINE]
  0x0089: PHI (r6v3 android.database.sqlite.SQLiteDatabase) = (r6v2 android.database.sqlite.SQLiteDatabase), (r6v4 android.database.sqlite.SQLiteDatabase) binds: [B:28:0x0087, B:34:0x00a1] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public JSONObject f() {
        JSONObject jSONObject;
        SQLiteDatabase sQLiteDatabaseA;
        Cursor cursor = null;
        jSONObject = null;
        jSONObject = null;
        jSONObject = null;
        JSONObject jSONObject2 = null;
        cursor = null;
        cursor = null;
        Cursor cursor2 = null;
        if (this.f24406l.isEmpty()) {
            return null;
        }
        try {
            sQLiteDatabaseA = m.a(f24400d).a();
            try {
                sQLiteDatabaseA.beginTransaction();
                Cursor cursorA = a(k.c.f24361a, sQLiteDatabaseA, null, "__ii=? ", new String[]{this.f24406l.get(0)}, null, null, null, null);
                if (cursorA != null) {
                    try {
                        if (cursorA.moveToNext()) {
                            jSONObject = new JSONObject();
                            try {
                                String string = cursorA.getString(cursorA.getColumnIndex("__av"));
                                String string2 = cursorA.getString(cursorA.getColumnIndex("__vc"));
                                jSONObject.put("__av", string);
                                jSONObject.put("__vc", string2);
                                jSONObject2 = jSONObject;
                            } catch (SQLiteDatabaseCorruptException unused) {
                                cursor2 = cursorA;
                                try {
                                    n.a(f24400d);
                                    return jSONObject;
                                } finally {
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    if (sQLiteDatabaseA != null) {
                                        try {
                                            sQLiteDatabaseA.endTransaction();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    m.a(f24400d).b();
                                }
                            } catch (Throwable unused3) {
                                cursor = cursorA;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                if (sQLiteDatabaseA != null) {
                                }
                                return jSONObject;
                            }
                        }
                    } catch (SQLiteDatabaseCorruptException unused4) {
                        jSONObject = jSONObject2;
                    } catch (Throwable unused5) {
                        jSONObject = jSONObject2;
                    }
                }
                sQLiteDatabaseA.setTransactionSuccessful();
                if (cursorA != null) {
                    cursorA.close();
                }
                try {
                    sQLiteDatabaseA.endTransaction();
                } catch (Throwable unused6) {
                }
                m.a(f24400d).b();
                return jSONObject2;
            } catch (SQLiteDatabaseCorruptException unused7) {
                jSONObject = null;
            } catch (Throwable unused8) {
                jSONObject = null;
            }
        } catch (SQLiteDatabaseCorruptException unused9) {
            jSONObject = null;
            sQLiteDatabaseA = null;
        } catch (Throwable unused10) {
            jSONObject = null;
            sQLiteDatabaseA = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0089 A[DONT_GENERATE, EXC_TOP_SPLITTER, PHI: r4 r6
  0x0089: PHI (r4v3 org.json.JSONObject) = (r4v2 org.json.JSONObject), (r4v5 org.json.JSONObject) binds: [B:28:0x0087, B:34:0x00a1] A[DONT_GENERATE, DONT_INLINE]
  0x0089: PHI (r6v3 android.database.sqlite.SQLiteDatabase) = (r6v2 android.database.sqlite.SQLiteDatabase), (r6v4 android.database.sqlite.SQLiteDatabase) binds: [B:28:0x0087, B:34:0x00a1] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public JSONObject g() {
        JSONObject jSONObject;
        SQLiteDatabase sQLiteDatabaseA;
        Cursor cursor = null;
        jSONObject = null;
        jSONObject = null;
        jSONObject = null;
        JSONObject jSONObject2 = null;
        cursor = null;
        cursor = null;
        Cursor cursor2 = null;
        if (this.f24405i.isEmpty()) {
            return null;
        }
        try {
            sQLiteDatabaseA = m.a(f24400d).a();
            try {
                sQLiteDatabaseA.beginTransaction();
                Cursor cursorA = a(k.d.f24372a, sQLiteDatabaseA, null, "__ii=? ", new String[]{this.f24405i.get(0)}, null, null, null, null);
                if (cursorA != null) {
                    try {
                        if (cursorA.moveToNext()) {
                            jSONObject = new JSONObject();
                            try {
                                String string = cursorA.getString(cursorA.getColumnIndex("__av"));
                                String string2 = cursorA.getString(cursorA.getColumnIndex("__vc"));
                                jSONObject.put("__av", string);
                                jSONObject.put("__vc", string2);
                                jSONObject2 = jSONObject;
                            } catch (SQLiteDatabaseCorruptException unused) {
                                cursor2 = cursorA;
                                try {
                                    n.a(f24400d);
                                    return jSONObject;
                                } finally {
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    if (sQLiteDatabaseA != null) {
                                        try {
                                            sQLiteDatabaseA.endTransaction();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    m.a(f24400d).b();
                                }
                            } catch (Throwable unused3) {
                                cursor = cursorA;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                if (sQLiteDatabaseA != null) {
                                }
                                return jSONObject;
                            }
                        }
                    } catch (SQLiteDatabaseCorruptException unused4) {
                        jSONObject = jSONObject2;
                    } catch (Throwable unused5) {
                        jSONObject = jSONObject2;
                    }
                }
                sQLiteDatabaseA.setTransactionSuccessful();
                if (cursorA != null) {
                    cursorA.close();
                }
                try {
                    sQLiteDatabaseA.endTransaction();
                } catch (Throwable unused6) {
                }
                m.a(f24400d).b();
                return jSONObject2;
            } catch (SQLiteDatabaseCorruptException unused7) {
                jSONObject = null;
            } catch (Throwable unused8) {
                jSONObject = null;
            }
        } catch (SQLiteDatabaseCorruptException unused9) {
            jSONObject = null;
            sQLiteDatabaseA = null;
        } catch (Throwable unused10) {
            jSONObject = null;
            sQLiteDatabaseA = null;
        }
    }

    public void h() {
        SQLiteDatabase sQLiteDatabaseA = null;
        try {
            try {
                try {
                    sQLiteDatabaseA = m.a(f24400d).a();
                    sQLiteDatabaseA.beginTransaction();
                    if (this.j.size() > 0) {
                        for (int i3 = 0; i3 < this.j.size(); i3++) {
                            sQLiteDatabaseA.execSQL("delete from __et where rowid=" + this.j.get(i3));
                        }
                    }
                    this.j.clear();
                    sQLiteDatabaseA.setTransactionSuccessful();
                } finally {
                    if (sQLiteDatabaseA != null) {
                        try {
                            sQLiteDatabaseA.endTransaction();
                        } catch (Throwable unused) {
                        }
                    }
                    m.a(f24400d).b();
                }
            } catch (SQLiteDatabaseCorruptException unused2) {
                n.a(f24400d);
            } catch (Throwable unused3) {
                if (sQLiteDatabaseA != null) {
                }
            }
        } catch (Throwable unused4) {
        }
    }

    public void i() {
        SQLiteDatabase sQLiteDatabaseA = null;
        try {
            try {
                try {
                    sQLiteDatabaseA = m.a(f24400d).a();
                    sQLiteDatabaseA.beginTransaction();
                    sQLiteDatabaseA.execSQL("delete from __er");
                    sQLiteDatabaseA.setTransactionSuccessful();
                } finally {
                    if (sQLiteDatabaseA != null) {
                        try {
                            sQLiteDatabaseA.endTransaction();
                        } catch (Throwable unused) {
                        }
                    }
                    m.a(f24400d).b();
                }
            } catch (SQLiteDatabaseCorruptException unused2) {
                n.a(f24400d);
            } catch (Throwable unused3) {
                if (sQLiteDatabaseA != null) {
                }
            }
        } catch (Throwable unused4) {
        }
    }

    public void j() {
        SQLiteDatabase sQLiteDatabaseA;
        if (!TextUtils.isEmpty(this.k)) {
            try {
                try {
                    sQLiteDatabaseA = m.a(f24400d).a();
                    try {
                        sQLiteDatabaseA.beginTransaction();
                        sQLiteDatabaseA.execSQL("delete from __er where __i=\"" + this.k + "\"");
                        sQLiteDatabaseA.execSQL("delete from __et where __i=\"" + this.k + "\"");
                        sQLiteDatabaseA.setTransactionSuccessful();
                    } catch (SQLiteDatabaseCorruptException unused) {
                        try {
                            n.a(f24400d);
                            if (sQLiteDatabaseA != null) {
                            }
                            m.a(f24400d).b();
                            this.k = null;
                        } catch (Throwable th) {
                            if (sQLiteDatabaseA != null) {
                                try {
                                    sQLiteDatabaseA.endTransaction();
                                } catch (Throwable unused2) {
                                }
                            }
                            m.a(f24400d).b();
                            throw th;
                        }
                    } catch (Throwable unused3) {
                        if (sQLiteDatabaseA != null) {
                        }
                        m.a(f24400d).b();
                        this.k = null;
                    }
                } catch (SQLiteDatabaseCorruptException unused4) {
                    sQLiteDatabaseA = null;
                } catch (Throwable unused5) {
                    sQLiteDatabaseA = null;
                }
                sQLiteDatabaseA.endTransaction();
            } catch (Throwable unused6) {
            }
            m.a(f24400d).b();
        }
        this.k = null;
    }

    private o() {
        this.f24405i = new ArrayList();
        this.j = new ArrayList();
        this.k = null;
        this.f24406l = new ArrayList();
        this.f24407m = "";
        this.f24408n = null;
    }

    private void b(String str, JSONObject jSONObject, SQLiteDatabase sQLiteDatabase) {
        try {
            long jLongValue = ((Long) jSONObject.get("__e")).longValue();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("__sp");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("__pp");
            String strC = "";
            String strC2 = (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.length() <= 0) ? "" : c(jSONObjectOptJSONObject.toString());
            if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.length() > 0) {
                strC = c(jSONObjectOptJSONObject2.toString());
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("__ii", str);
            contentValues.put("__e", String.valueOf(jLongValue));
            contentValues.put("__sp", strC2);
            contentValues.put("__pp", strC);
            contentValues.put("__av", UMGlobalContext.getInstance(f24400d).getAppVersion());
            contentValues.put("__vc", UMUtils.getAppVersionCode(f24400d));
            sQLiteDatabase.insert(k.c.f24361a, null, contentValues);
        } catch (Throwable unused) {
        }
    }

    private void c(String str, JSONObject jSONObject, SQLiteDatabase sQLiteDatabase) {
        SQLiteDatabase sQLiteDatabase2;
        Cursor cursorA;
        Cursor cursor = null;
        strD = null;
        strD = null;
        String strD = null;
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(k.d.a.f24376e);
            if (jSONObjectOptJSONObject != null) {
                sQLiteDatabase2 = sQLiteDatabase;
                cursorA = a(k.d.f24372a, sQLiteDatabase2, new String[]{k.d.a.f24376e}, "__ii=? ", new String[]{str}, null, null, null, null);
                if (cursorA != null) {
                    while (cursorA.moveToNext()) {
                        try {
                            strD = d(cursorA.getString(cursorA.getColumnIndex(k.d.a.f24376e)));
                        } catch (Throwable unused) {
                            cursor = cursorA;
                            if (cursor != null) {
                                cursor.close();
                                return;
                            }
                            return;
                        }
                    }
                }
            } else {
                sQLiteDatabase2 = sQLiteDatabase;
                cursorA = null;
            }
            if (jSONObjectOptJSONObject != null) {
                JSONArray jSONArray = new JSONArray();
                if (!TextUtils.isEmpty(strD)) {
                    jSONArray = new JSONArray(strD);
                }
                jSONArray.put(jSONObjectOptJSONObject);
                String strC = c(jSONArray.toString());
                if (!TextUtils.isEmpty(strC)) {
                    sQLiteDatabase2.execSQL("update  __sd set __d=\"" + strC + "\" where __ii=\"" + str + "\"");
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(k.d.a.f24375d);
            if (jSONObjectOptJSONObject2 != null) {
                String strC2 = c(jSONObjectOptJSONObject2.toString());
                if (!TextUtils.isEmpty(strC2)) {
                    sQLiteDatabase2.execSQL("update  __sd set __c=\"" + strC2 + "\" where __ii=\"" + str + "\"");
                }
            }
            sQLiteDatabase2.execSQL("update  __sd set __f=\"" + String.valueOf(jSONObject.optLong(k.d.a.f24378g)) + "\" where __ii=\"" + str + "\"");
            if (cursorA != null) {
                cursorA.close();
            }
        } catch (Throwable unused2) {
        }
    }

    public void a(String str, CountDownLatch countDownLatch) {
        this.f24407m = str;
        this.f24408n = countDownLatch;
    }

    private Cursor a(String str, SQLiteDatabase sQLiteDatabase, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
        if (sQLiteDatabase == null) {
            return null;
        }
        try {
            if (sQLiteDatabase.isOpen()) {
                return sQLiteDatabase.query(str, strArr, str2, strArr2, str3, str4, str5, str6);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public void a() {
        this.f24405i.clear();
    }

    public void a(JSONArray jSONArray) {
        CountDownLatch countDownLatch;
        SQLiteDatabase sQLiteDatabase = null;
        int i3 = 0;
        try {
            SQLiteDatabase sQLiteDatabaseA = m.a(f24400d).a();
            try {
                sQLiteDatabaseA.beginTransaction();
                int i10 = 0;
                while (i3 < jSONArray.length()) {
                    try {
                        try {
                            try {
                                JSONObject jSONObject = jSONArray.getJSONObject(i3);
                                ContentValues contentValues = new ContentValues();
                                String strOptString = jSONObject.optString("__i");
                                if (TextUtils.isEmpty(strOptString) || "-1".equals(strOptString)) {
                                    strOptString = aa.a().b();
                                    if (TextUtils.isEmpty(strOptString)) {
                                        strOptString = "-1";
                                    }
                                }
                                int iOptInt = jSONObject.optInt("__t");
                                String strOptString2 = jSONObject.optString("id");
                                if (!TextUtils.isEmpty(this.f24407m) && this.f24407m.equalsIgnoreCase(strOptString2)) {
                                    i10 = 1;
                                }
                                contentValues.put("__i", strOptString);
                                contentValues.put("__e", strOptString2);
                                contentValues.put("__t", Integer.valueOf(iOptInt));
                                contentValues.put("__av", UMUtils.getAppVersionName(f24400d));
                                contentValues.put("__vc", UMUtils.getAppVersionCode(f24400d));
                                jSONObject.remove("__i");
                                jSONObject.remove("__t");
                                contentValues.put("__s", c(jSONObject.toString()));
                                sQLiteDatabaseA.insert(k.b.f24350a, null, contentValues);
                            } catch (Exception unused) {
                            }
                            i3++;
                        } catch (Throwable unused2) {
                            sQLiteDatabase = sQLiteDatabaseA;
                            i3 = i10;
                            if (sQLiteDatabase != null) {
                                try {
                                    sQLiteDatabase.endTransaction();
                                } catch (Throwable unused3) {
                                }
                            }
                            m.a(f24400d).b();
                            if (this.f24408n == null || i3 == 0) {
                                return;
                            }
                        }
                    } catch (SQLiteDatabaseCorruptException unused4) {
                        sQLiteDatabase = sQLiteDatabaseA;
                        i3 = i10;
                        try {
                            n.a(f24400d);
                            if (countDownLatch == null || i3 == 0) {
                                return;
                            }
                        } finally {
                            if (sQLiteDatabase != null) {
                                try {
                                    sQLiteDatabase.endTransaction();
                                } catch (Throwable unused5) {
                                }
                            }
                            m.a(f24400d).b();
                            if (this.f24408n != null && i3 != 0) {
                                u.a(f24400d).d();
                                this.f24408n.countDown();
                                this.f24407m = "";
                            }
                        }
                    }
                }
                sQLiteDatabaseA.setTransactionSuccessful();
                try {
                    sQLiteDatabaseA.endTransaction();
                } catch (Throwable unused6) {
                }
                m.a(f24400d).b();
                if (this.f24408n == null || i10 == 0) {
                }
            } catch (SQLiteDatabaseCorruptException unused7) {
                sQLiteDatabase = sQLiteDatabaseA;
            } catch (Throwable unused8) {
                sQLiteDatabase = sQLiteDatabaseA;
            }
        } catch (SQLiteDatabaseCorruptException unused9) {
        } catch (Throwable unused10) {
        }
    }

    public JSONObject b(boolean z10) {
        JSONObject jSONObject = new JSONObject();
        b(jSONObject, z10);
        return jSONObject;
    }

    public String d(String str) {
        try {
            return TextUtils.isEmpty(f24401e) ? str : new String(DataHelper.decrypt(Base64.decode(str.getBytes(), 0), f24401e.getBytes()));
        } catch (Exception unused) {
            if (Build.VERSION.SDK_INT >= 29 && !TextUtils.isEmpty(str)) {
                try {
                    new JSONObject(str);
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> UMStoreManager decrypt failed, return origin data.");
                    return str;
                } catch (Throwable unused2) {
                    return null;
                }
            }
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r13v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r13v7, types: [android.database.Cursor] */
    private void b(JSONObject jSONObject, String str) {
        SQLiteDatabase sQLiteDatabaseA;
        Cursor cursorA;
        Cursor cursor = null;
        try {
            try {
                sQLiteDatabaseA = m.a(f24400d).a();
                try {
                    sQLiteDatabaseA.beginTransaction();
                    if (!TextUtils.isEmpty(str)) {
                        cursorA = a(k.a.f24341a, sQLiteDatabaseA, null, "__i=? ", new String[]{str}, null, null, null, null);
                    } else {
                        try {
                            cursorA = a(k.a.f24341a, sQLiteDatabaseA, null, null, null, null, null, null, null);
                        } catch (SQLiteDatabaseCorruptException unused) {
                            jSONObject = cursor;
                            n.a(f24400d);
                            if (jSONObject != 0) {
                                jSONObject.close();
                            }
                            if (sQLiteDatabaseA != null) {
                            }
                            m.a(f24400d).b();
                        } catch (Throwable unused2) {
                            jSONObject = cursor;
                            n.a(f24400d);
                            if (jSONObject != 0) {
                                jSONObject.close();
                            }
                            if (sQLiteDatabaseA != null) {
                            }
                            m.a(f24400d).b();
                        }
                    }
                    cursor = cursorA;
                    if (cursor != null) {
                        JSONArray jSONArray = new JSONArray();
                        while (cursor.moveToNext()) {
                            String string = cursor.getString(cursor.getColumnIndex("__a"));
                            if (!TextUtils.isEmpty(string)) {
                                jSONArray.put(new JSONObject(d(string)));
                            }
                        }
                        if (jSONArray.length() > 0) {
                            jSONObject.put(j.ai, jSONArray);
                        }
                    }
                    sQLiteDatabaseA.setTransactionSuccessful();
                    if (cursor != null) {
                        cursor.close();
                    }
                } catch (SQLiteDatabaseCorruptException unused3) {
                } catch (Throwable unused4) {
                }
            } catch (Throwable th) {
                if (jSONObject != 0) {
                    jSONObject.close();
                }
                if (sQLiteDatabaseA != null) {
                    try {
                        sQLiteDatabaseA.endTransaction();
                    } catch (Throwable unused5) {
                    }
                }
                m.a(f24400d).b();
                throw th;
            }
        } catch (SQLiteDatabaseCorruptException unused6) {
            jSONObject = 0;
            sQLiteDatabaseA = null;
        } catch (Throwable unused7) {
            jSONObject = 0;
            sQLiteDatabaseA = null;
        }
        try {
            sQLiteDatabaseA.endTransaction();
        } catch (Throwable unused8) {
        }
        m.a(f24400d).b();
    }

    public String c(String str) {
        try {
            return TextUtils.isEmpty(f24401e) ? str : Base64.encodeToString(DataHelper.encrypt(str.getBytes(), f24401e.getBytes()), 0);
        } catch (Exception unused) {
            return null;
        }
    }

    private JSONArray b(JSONArray jSONArray) {
        JSONArray jSONArray2 = new JSONArray();
        int length = jSONArray.length();
        for (int i3 = 0; i3 < length; i3++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optLong("duration") > 0) {
                jSONArray2.put(jSONObjectOptJSONObject);
            }
        }
        return jSONArray2;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1 A[EXC_TOP_SPLITTER, PHI: r0 r1 r4
  0x00b1: PHI (r0v6 java.lang.String) = (r0v2 java.lang.String), (r0v3 java.lang.String), (r0v12 java.lang.String), (r0v12 java.lang.String) binds: [B:40:0x00d8, B:47:0x00e8, B:27:0x00ac, B:28:0x00ae] A[DONT_GENERATE, DONT_INLINE]
  0x00b1: PHI (r1v6 android.database.Cursor) = 
  (r1v3 android.database.Cursor)
  (r1v4 android.database.Cursor)
  (r1v11 android.database.Cursor)
  (r1v11 android.database.Cursor)
 binds: [B:40:0x00d8, B:47:0x00e8, B:27:0x00ac, B:28:0x00ae] A[DONT_GENERATE, DONT_INLINE]
  0x00b1: PHI (r4v6 android.database.sqlite.SQLiteDatabase) = 
  (r4v3 android.database.sqlite.SQLiteDatabase)
  (r4v4 android.database.sqlite.SQLiteDatabase)
  (r4v7 android.database.sqlite.SQLiteDatabase)
  (r4v7 android.database.sqlite.SQLiteDatabase)
 binds: [B:40:0x00d8, B:47:0x00e8, B:27:0x00ac, B:28:0x00ae] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    private String b(JSONObject jSONObject, boolean z10) {
        Cursor cursorA;
        SQLiteDatabase sQLiteDatabaseA;
        String string = null;
        try {
            try {
                try {
                    sQLiteDatabaseA = m.a(f24400d).a();
                    try {
                        sQLiteDatabaseA.beginTransaction();
                        try {
                            cursorA = a(k.c.f24361a, sQLiteDatabaseA, null, null, null, null, null, null, null);
                            if (cursorA != null) {
                                try {
                                    JSONArray jSONArray = new JSONArray();
                                    while (cursorA.moveToNext()) {
                                        JSONObject jSONObject2 = new JSONObject();
                                        String string2 = cursorA.getString(cursorA.getColumnIndex("__e"));
                                        string = cursorA.getString(cursorA.getColumnIndex("__ii"));
                                        this.f24406l.add(string);
                                        String string3 = cursorA.getString(cursorA.getColumnIndex("__sp"));
                                        String string4 = cursorA.getString(cursorA.getColumnIndex("__pp"));
                                        if (!TextUtils.isEmpty(string3)) {
                                            jSONObject2.put(j.aZ, new JSONObject(d(string3)));
                                        }
                                        if (!TextUtils.isEmpty(string4)) {
                                            jSONObject2.put(j.f24316bb, new JSONObject(d(string4)));
                                        }
                                        if (!TextUtils.isEmpty(string2)) {
                                            jSONObject2.put("id", string);
                                            jSONObject2.put(j.f24328p, string2);
                                            if (jSONObject2.length() > 0) {
                                                jSONArray.put(jSONObject2);
                                            }
                                            if (z10) {
                                                break;
                                            }
                                        }
                                    }
                                    if (jSONArray.length() > 0) {
                                        jSONObject.put(j.f24326n, jSONArray);
                                    }
                                    sQLiteDatabaseA.setTransactionSuccessful();
                                    if (cursorA != null) {
                                        cursorA.close();
                                    }
                                } catch (SQLiteDatabaseCorruptException unused) {
                                    n.a(f24400d);
                                    if (cursorA != null) {
                                        cursorA.close();
                                    }
                                    if (sQLiteDatabaseA != null) {
                                    }
                                    m.a(f24400d).b();
                                    return string;
                                } catch (Throwable unused2) {
                                    n.a(f24400d);
                                    if (cursorA != null) {
                                        cursorA.close();
                                    }
                                    if (sQLiteDatabaseA != null) {
                                    }
                                    m.a(f24400d).b();
                                    return string;
                                }
                            } else {
                                sQLiteDatabaseA.setTransactionSuccessful();
                                if (cursorA != null) {
                                    cursorA.close();
                                }
                            }
                        } catch (SQLiteDatabaseCorruptException unused3) {
                            cursorA = null;
                            n.a(f24400d);
                            if (cursorA != null) {
                                cursorA.close();
                            }
                            if (sQLiteDatabaseA != null) {
                                sQLiteDatabaseA.endTransaction();
                            }
                            m.a(f24400d).b();
                            return string;
                        } catch (Throwable unused4) {
                            cursorA = null;
                            n.a(f24400d);
                            if (cursorA != null) {
                                cursorA.close();
                            }
                            if (sQLiteDatabaseA != null) {
                                sQLiteDatabaseA.endTransaction();
                            }
                            m.a(f24400d).b();
                            return string;
                        }
                    } catch (SQLiteDatabaseCorruptException unused5) {
                    } catch (Throwable unused6) {
                    }
                } catch (Throwable th) {
                    if (cursorA != null) {
                        cursorA.close();
                    }
                    if (sQLiteDatabaseA != null) {
                        try {
                            sQLiteDatabaseA.endTransaction();
                        } catch (Throwable unused7) {
                        }
                    }
                    m.a(f24400d).b();
                    throw th;
                }
            } catch (SQLiteDatabaseCorruptException unused8) {
                cursorA = null;
                sQLiteDatabaseA = null;
            } catch (Throwable unused9) {
                cursorA = null;
                sQLiteDatabaseA = null;
            }
            sQLiteDatabaseA.endTransaction();
        } catch (Throwable unused10) {
        }
        m.a(f24400d).b();
        return string;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0060, code lost:
    
        if (r0 != null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0062, code lost:
    
        r0.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006b, code lost:
    
        if (r0 != null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(java.lang.String r5, java.lang.String r6, int r7) {
        /*
            r4 = this;
            r0 = 0
            android.content.Context r1 = com.quick.qt.analytics.pro.o.f24400d     // Catch: java.lang.Throwable -> L60 android.database.sqlite.SQLiteDatabaseCorruptException -> L66
            com.quick.qt.analytics.pro.m r1 = com.quick.qt.analytics.pro.m.a(r1)     // Catch: java.lang.Throwable -> L60 android.database.sqlite.SQLiteDatabaseCorruptException -> L66
            android.database.sqlite.SQLiteDatabase r1 = r1.a()     // Catch: java.lang.Throwable -> L60 android.database.sqlite.SQLiteDatabaseCorruptException -> L66
            r1.beginTransaction()     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteDatabaseCorruptException -> L4e
            android.content.ContentValues r2 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteDatabaseCorruptException -> L4e
            r2.<init>()     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteDatabaseCorruptException -> L4e
            java.lang.String r3 = "__i"
            r2.put(r3, r5)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteDatabaseCorruptException -> L4e
            java.lang.String r5 = r4.c(r6)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteDatabaseCorruptException -> L4e
            boolean r6 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteDatabaseCorruptException -> L4e
            if (r6 != 0) goto L50
            java.lang.String r6 = "__a"
            r2.put(r6, r5)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteDatabaseCorruptException -> L4e
            java.lang.String r5 = "__t"
            java.lang.Integer r6 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteDatabaseCorruptException -> L4e
            r2.put(r5, r6)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteDatabaseCorruptException -> L4e
            java.lang.String r5 = "__av"
            android.content.Context r6 = com.quick.qt.analytics.pro.o.f24400d     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteDatabaseCorruptException -> L4e
            java.lang.String r6 = com.quick.qt.commonsdk.utils.UMUtils.getAppVersionName(r6)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteDatabaseCorruptException -> L4e
            r2.put(r5, r6)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteDatabaseCorruptException -> L4e
            java.lang.String r5 = "__vc"
            android.content.Context r6 = com.quick.qt.analytics.pro.o.f24400d     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteDatabaseCorruptException -> L4e
            java.lang.String r6 = com.quick.qt.commonsdk.utils.UMUtils.getAppVersionCode(r6)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteDatabaseCorruptException -> L4e
            r2.put(r5, r6)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteDatabaseCorruptException -> L4e
            java.lang.String r5 = "__er"
            r1.insert(r5, r0, r2)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteDatabaseCorruptException -> L4e
            goto L50
        L4c:
            r0 = r1
            goto L60
        L4e:
            r0 = r1
            goto L66
        L50:
            r1.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteDatabaseCorruptException -> L4e
            r1.endTransaction()     // Catch: java.lang.Throwable -> L56
        L56:
            android.content.Context r5 = com.quick.qt.analytics.pro.o.f24400d
            com.quick.qt.analytics.pro.m r5 = com.quick.qt.analytics.pro.m.a(r5)
            r5.b()
            goto L6e
        L60:
            if (r0 == 0) goto L56
        L62:
            r0.endTransaction()     // Catch: java.lang.Throwable -> L56
            goto L56
        L66:
            android.content.Context r5 = com.quick.qt.analytics.pro.o.f24400d     // Catch: java.lang.Throwable -> L70
            com.quick.qt.analytics.pro.n.a(r5)     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto L56
            goto L62
        L6e:
            r5 = 0
            return r5
        L70:
            r5 = move-exception
            if (r0 == 0) goto L76
            r0.endTransaction()     // Catch: java.lang.Throwable -> L76
        L76:
            android.content.Context r6 = com.quick.qt.analytics.pro.o.f24400d
            com.quick.qt.analytics.pro.m r6 = com.quick.qt.analytics.pro.m.a(r6)
            r6.b()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quick.qt.analytics.pro.o.a(java.lang.String, java.lang.String, int):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x008e, code lost:
    
        if (r2 != null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0090, code lost:
    
        r2.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0099, code lost:
    
        if (r2 != null) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(java.lang.String r7, org.json.JSONObject r8, com.quick.qt.analytics.pro.o.a r9) {
        /*
            r6 = this;
            java.lang.String r0 = "__e"
            r1 = 0
            if (r8 != 0) goto L6
            return r1
        L6:
            r2 = 0
            android.content.Context r3 = com.quick.qt.analytics.pro.o.f24400d     // Catch: java.lang.Throwable -> L8e android.database.sqlite.SQLiteDatabaseCorruptException -> L94
            com.quick.qt.analytics.pro.m r3 = com.quick.qt.analytics.pro.m.a(r3)     // Catch: java.lang.Throwable -> L8e android.database.sqlite.SQLiteDatabaseCorruptException -> L94
            android.database.sqlite.SQLiteDatabase r3 = r3.a()     // Catch: java.lang.Throwable -> L8e android.database.sqlite.SQLiteDatabaseCorruptException -> L94
            r3.beginTransaction()     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            com.quick.qt.analytics.pro.o$a r4 = com.quick.qt.analytics.pro.o.a.BEGIN     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            if (r9 != r4) goto L53
            java.lang.Object r8 = r8.opt(r0)     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            java.lang.Long r8 = (java.lang.Long) r8     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            long r8 = r8.longValue()     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            android.content.ContentValues r4 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            r4.<init>()     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            java.lang.String r5 = "__ii"
            r4.put(r5, r7)     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            java.lang.String r7 = java.lang.String.valueOf(r8)     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            r4.put(r0, r7)     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            java.lang.String r7 = "__av"
            android.content.Context r8 = com.quick.qt.analytics.pro.o.f24400d     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            java.lang.String r8 = com.quick.qt.commonsdk.utils.UMUtils.getAppVersionName(r8)     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            r4.put(r7, r8)     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            java.lang.String r7 = "__vc"
            android.content.Context r8 = com.quick.qt.analytics.pro.o.f24400d     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            java.lang.String r8 = com.quick.qt.commonsdk.utils.UMUtils.getAppVersionCode(r8)     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            r4.put(r7, r8)     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            java.lang.String r7 = "__sd"
            r3.insert(r7, r2, r4)     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            goto L7e
        L4f:
            r2 = r3
            goto L8e
        L51:
            r2 = r3
            goto L94
        L53:
            com.quick.qt.analytics.pro.o$a r0 = com.quick.qt.analytics.pro.o.a.INSTANTSESSIONBEGIN     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            if (r9 != r0) goto L5b
            r6.b(r7, r8, r3)     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            goto L7e
        L5b:
            com.quick.qt.analytics.pro.o$a r0 = com.quick.qt.analytics.pro.o.a.END     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            if (r9 != r0) goto L63
            r6.a(r7, r8, r3)     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            goto L7e
        L63:
            com.quick.qt.analytics.pro.o$a r0 = com.quick.qt.analytics.pro.o.a.PAGE     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            if (r9 != r0) goto L6d
            java.lang.String r9 = "__a"
            r6.a(r7, r8, r3, r9)     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            goto L7e
        L6d:
            com.quick.qt.analytics.pro.o$a r0 = com.quick.qt.analytics.pro.o.a.AUTOPAGE     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            if (r9 != r0) goto L77
            java.lang.String r9 = "__b"
            r6.a(r7, r8, r3, r9)     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            goto L7e
        L77:
            com.quick.qt.analytics.pro.o$a r0 = com.quick.qt.analytics.pro.o.a.NEWSESSION     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            if (r9 != r0) goto L7e
            r6.c(r7, r8, r3)     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
        L7e:
            r3.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L4f android.database.sqlite.SQLiteDatabaseCorruptException -> L51
            r3.endTransaction()     // Catch: java.lang.Throwable -> L84
        L84:
            android.content.Context r7 = com.quick.qt.analytics.pro.o.f24400d
            com.quick.qt.analytics.pro.m r7 = com.quick.qt.analytics.pro.m.a(r7)
            r7.b()
            goto L9c
        L8e:
            if (r2 == 0) goto L84
        L90:
            r2.endTransaction()     // Catch: java.lang.Throwable -> L84
            goto L84
        L94:
            android.content.Context r7 = com.quick.qt.analytics.pro.o.f24400d     // Catch: java.lang.Throwable -> L9d
            com.quick.qt.analytics.pro.n.a(r7)     // Catch: java.lang.Throwable -> L9d
            if (r2 == 0) goto L84
            goto L90
        L9c:
            return r1
        L9d:
            r7 = move-exception
            if (r2 == 0) goto La3
            r2.endTransaction()     // Catch: java.lang.Throwable -> La3
        La3:
            android.content.Context r8 = com.quick.qt.analytics.pro.o.f24400d
            com.quick.qt.analytics.pro.m r8 = com.quick.qt.analytics.pro.m.a(r8)
            r8.b()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quick.qt.analytics.pro.o.a(java.lang.String, org.json.JSONObject, com.quick.qt.analytics.pro.o$a):boolean");
    }

    public void b(boolean z10, boolean z11) {
        SQLiteDatabase sQLiteDatabaseA = null;
        try {
            try {
                try {
                    sQLiteDatabaseA = m.a(f24400d).a();
                    sQLiteDatabaseA.beginTransaction();
                    if (z11) {
                        if (z10) {
                            sQLiteDatabaseA.execSQL("delete from __sd");
                        }
                    } else if (this.f24405i.size() > 0) {
                        for (int i3 = 0; i3 < this.f24405i.size(); i3++) {
                            sQLiteDatabaseA.execSQL("delete from __sd where __ii=\"" + this.f24405i.get(i3) + "\"");
                        }
                    }
                    sQLiteDatabaseA.setTransactionSuccessful();
                } finally {
                    if (sQLiteDatabaseA != null) {
                        try {
                            sQLiteDatabaseA.endTransaction();
                        } catch (Throwable unused) {
                        }
                    }
                    m.a(f24400d).b();
                }
            } catch (SQLiteDatabaseCorruptException unused2) {
                n.a(f24400d);
            } catch (Throwable unused3) {
                if (sQLiteDatabaseA != null) {
                }
            }
        } catch (Throwable unused4) {
        }
    }

    public void b(String str) {
        SQLiteDatabase sQLiteDatabaseA = null;
        try {
            try {
                try {
                    sQLiteDatabaseA = m.a(f24400d).a();
                    sQLiteDatabaseA.beginTransaction();
                    if (!TextUtils.isEmpty(str)) {
                        sQLiteDatabaseA.execSQL("delete from __is where __ii=\"" + str + "\"");
                    }
                    sQLiteDatabaseA.setTransactionSuccessful();
                } finally {
                    if (sQLiteDatabaseA != null) {
                        try {
                            sQLiteDatabaseA.endTransaction();
                        } catch (Throwable unused) {
                        }
                    }
                    m.a(f24400d).b();
                }
            } catch (SQLiteDatabaseCorruptException unused2) {
                n.a(f24400d);
            } catch (Throwable unused3) {
                if (sQLiteDatabaseA != null) {
                }
            }
        } catch (Throwable unused4) {
        }
    }

    private void a(String str, JSONObject jSONObject, SQLiteDatabase sQLiteDatabase) {
        String strC;
        try {
            long jLongValue = ((Long) jSONObject.opt(k.d.a.f24378g)).longValue();
            Object objOpt = jSONObject.opt(k.d.a.f24379h);
            long jLongValue2 = (objOpt == null || !(objOpt instanceof Long)) ? 0L : ((Long) objOpt).longValue();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("__sp");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("__pp");
            String strC2 = "";
            if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.length() <= 0) {
                strC = "";
            } else {
                strC = c(jSONObjectOptJSONObject.toString());
            }
            if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.length() > 0) {
                strC2 = c(jSONObjectOptJSONObject2.toString());
            }
            sQLiteDatabase.execSQL("update __sd set __f=\"" + jLongValue + "\", __g=\"" + jLongValue2 + "\", __sp=\"" + strC + "\", __pp=\"" + strC2 + "\" where __ii=\"" + str + "\"");
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0055 A[Catch: Exception -> 0x0058, TRY_LEAVE, TryCatch #3 {Exception -> 0x0058, blocks: (B:18:0x0050, B:20:0x0055), top: B:33:0x0050 }] */
    public long a(String str) throws Throwable {
        SQLiteDatabase sQLiteDatabaseA;
        Cursor cursorA = null;
        long j = 0;
        try {
            try {
                sQLiteDatabaseA = m.a(f24400d).a();
                try {
                    sQLiteDatabaseA.beginTransaction();
                    cursorA = a(k.d.f24372a, sQLiteDatabaseA, new String[]{k.d.a.f24378g}, "__ii=? ", new String[]{str}, null, null, null, null);
                    if (cursorA != null) {
                        cursorA.moveToFirst();
                        j = cursorA.getLong(cursorA.getColumnIndex(k.d.a.f24378g));
                    }
                    if (cursorA != null) {
                        cursorA.close();
                    }
                } catch (Exception unused) {
                    if (cursorA != null) {
                        cursorA.close();
                    }
                    if (sQLiteDatabaseA != null) {
                    }
                    m.a(f24400d).b();
                    return j;
                } catch (Throwable th) {
                    th = th;
                    if (cursorA != null) {
                        try {
                            cursorA.close();
                            if (sQLiteDatabaseA != null) {
                                sQLiteDatabaseA.endTransaction();
                            }
                        } catch (Exception unused2) {
                            m.a(f24400d).b();
                            throw th;
                        }
                    } else if (sQLiteDatabaseA != null) {
                        sQLiteDatabaseA.endTransaction();
                    }
                    m.a(f24400d).b();
                    throw th;
                }
            } catch (Exception unused3) {
            }
        } catch (Exception unused4) {
            sQLiteDatabaseA = null;
        } catch (Throwable th2) {
            th = th2;
            sQLiteDatabaseA = null;
        }
        sQLiteDatabaseA.endTransaction();
        m.a(f24400d).b();
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0055 A[Catch: all -> 0x0062, LOOP:1: B:53:0x004f->B:23:0x0055, LOOP_END, TryCatch #1 {all -> 0x0062, blocks: (B:21:0x004f, B:23:0x0055, B:25:0x0065, B:27:0x0070, B:28:0x0075, B:35:0x0084, B:37:0x008a, B:39:0x0090, B:41:0x0096, B:43:0x00a4, B:40:0x0093), top: B:53:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0070 A[Catch: all -> 0x0062, TryCatch #1 {all -> 0x0062, blocks: (B:21:0x004f, B:23:0x0055, B:25:0x0065, B:27:0x0070, B:28:0x0075, B:35:0x0084, B:37:0x008a, B:39:0x0090, B:41:0x0096, B:43:0x00a4, B:40:0x0093), top: B:53:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:31:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x007f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0083  */
    /* JADX WARN: Code duplicated, block: B:39:0x0090 A[Catch: all -> 0x0062, TRY_ENTER, TryCatch #1 {all -> 0x0062, blocks: (B:21:0x004f, B:23:0x0055, B:25:0x0065, B:27:0x0070, B:28:0x0075, B:35:0x0084, B:37:0x008a, B:39:0x0090, B:41:0x0096, B:43:0x00a4, B:40:0x0093), top: B:53:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a4 A[Catch: all -> 0x0062, TRY_LEAVE, TryCatch #1 {all -> 0x0062, blocks: (B:21:0x004f, B:23:0x0055, B:25:0x0065, B:27:0x0070, B:28:0x0075, B:35:0x0084, B:37:0x008a, B:39:0x0090, B:41:0x0096, B:43:0x00a4, B:40:0x0093), top: B:53:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x004f A[EXC_TOP_SPLITTER, LOOP:1: B:53:0x004f->B:23:0x0055, LOOP_START, PHI: r12
  0x004f: PHI (r12v2 java.lang.String) = (r12v7 java.lang.String), (r12v3 java.lang.String) binds: [B:20:0x004d, B:23:0x0055] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x00a4, please report this as an issue */
    private void a(String str, JSONObject jSONObject, SQLiteDatabase sQLiteDatabase, String str2) throws JSONException {
        JSONArray jSONArray;
        JSONArray jSONArrayOptJSONArray;
        Cursor cursorA;
        JSONArray jSONArray2;
        int i3;
        String strC;
        JSONObject jSONObject2;
        Cursor cursor = null;
        strD = null;
        String strD = null;
        try {
            if ("__a".equals(str2)) {
                jSONArrayOptJSONArray = jSONObject.optJSONArray("__a");
                if (jSONArrayOptJSONArray == null) {
                    return;
                }
                if (jSONArrayOptJSONArray.length() <= 0) {
                    return;
                }
            } else {
                if (k.d.a.c.equals(str2)) {
                    jSONArrayOptJSONArray = jSONObject.optJSONArray(k.d.a.c);
                    if (jSONArrayOptJSONArray == null) {
                        return;
                    }
                    if (jSONArrayOptJSONArray.length() <= 0) {
                        return;
                    }
                } else {
                    jSONArray = null;
                }
                cursorA = a(k.d.f24372a, sQLiteDatabase, new String[]{str2}, "__ii=? ", new String[]{str}, null, null, null, null);
                if (cursorA != null) {
                    while (cursorA.moveToNext()) {
                        try {
                            strD = d(cursorA.getString(cursorA.getColumnIndex(str2)));
                        } catch (Throwable unused) {
                            cursor = cursorA;
                            if (cursor != null) {
                                cursor.close();
                                return;
                            }
                            return;
                        }
                    }
                }
                jSONArray2 = new JSONArray();
                if (!TextUtils.isEmpty(strD)) {
                    jSONArray2 = new JSONArray(strD);
                }
                if (jSONArray2.length() > 1000) {
                    if (cursorA != null) {
                        cursorA.close();
                        return;
                    }
                    return;
                }
                for (i3 = 0; i3 < jSONArray.length(); i3++) {
                    try {
                        jSONObject2 = jSONArray.getJSONObject(i3);
                        if (jSONObject2 != null) {
                            jSONArray2.put(jSONObject2);
                        }
                    } catch (JSONException unused2) {
                    }
                }
                strC = c(jSONArray2.toString());
                if (!TextUtils.isEmpty(strC)) {
                    sQLiteDatabase.execSQL("update __sd set " + str2 + "=\"" + strC + "\" where __ii=\"" + str + "\"");
                }
                if (cursorA != null) {
                    cursorA.close();
                }
            }
            jSONArray = jSONArrayOptJSONArray;
            cursorA = a(k.d.f24372a, sQLiteDatabase, new String[]{str2}, "__ii=? ", new String[]{str}, null, null, null, null);
            if (cursorA != null) {
                while (cursorA.moveToNext()) {
                    strD = d(cursorA.getString(cursorA.getColumnIndex(str2)));
                }
            }
            jSONArray2 = new JSONArray();
            if (!TextUtils.isEmpty(strD)) {
                jSONArray2 = new JSONArray(strD);
            }
            if (jSONArray2.length() > 1000) {
                if (cursorA != null) {
                    cursorA.close();
                    return;
                }
                return;
            }
            while (i3 < jSONArray.length()) {
                jSONObject2 = jSONArray.getJSONObject(i3);
                if (jSONObject2 != null) {
                    jSONArray2.put(jSONObject2);
                }
            }
            strC = c(jSONArray2.toString());
            if (!TextUtils.isEmpty(strC)) {
                sQLiteDatabase.execSQL("update __sd set " + str2 + "=\"" + strC + "\" where __ii=\"" + str + "\"");
            }
            if (cursorA != null) {
                cursorA.close();
            }
        } catch (Throwable unused3) {
        }
    }

    public JSONObject a(boolean z10) {
        a();
        this.j.clear();
        JSONObject jSONObject = new JSONObject();
        if (!z10) {
            a(jSONObject, z10);
            b(jSONObject, (String) null);
            a(jSONObject, (String) null);
            return jSONObject;
        }
        String strA = a(jSONObject, z10);
        if (!TextUtils.isEmpty(strA)) {
            b(jSONObject, strA);
            a(jSONObject, strA);
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r2v11, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    private void a(JSONObject jSONObject, String str) {
        Cursor cursor;
        SQLiteDatabase sQLiteDatabaseA;
        Cursor cursor2;
        String string;
        ?? r3;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        Cursor cursorA = null;
        try {
            try {
                try {
                    sQLiteDatabaseA = m.a(f24400d).a();
                    try {
                        sQLiteDatabaseA.beginTransaction();
                        if (!TextUtils.isEmpty(str)) {
                            cursorA = a(k.b.f24350a, sQLiteDatabaseA, null, "__i=? ", new String[]{str}, null, null, "id desc ", "400");
                        } else {
                            cursorA = a(k.b.f24350a, sQLiteDatabaseA, null, null, null, null, null, "id desc ", "400");
                        }
                        if (cursorA != null) {
                            JSONObject jSONObject2 = new JSONObject();
                            JSONObject jSONObject3 = new JSONObject();
                            String strB = aa.a().b();
                            while (cursorA.moveToNext()) {
                                int i3 = cursorA.getInt(cursorA.getColumnIndex("__t"));
                                String string2 = cursorA.getString(cursorA.getColumnIndex("__i"));
                                String string3 = cursorA.getString(cursorA.getColumnIndex("__s"));
                                if (TextUtils.isEmpty(string2) || "-1".equals(string2)) {
                                    if (!TextUtils.isEmpty(strB)) {
                                        string2 = strB;
                                    }
                                }
                                this.j.add(Integer.valueOf(cursorA.getInt(0)));
                                if (i3 != 2049) {
                                    if (i3 == 2050 && !TextUtils.isEmpty(string3)) {
                                        JSONObject jSONObject4 = new JSONObject(d(string3));
                                        if (jSONObject3.has(string2)) {
                                            jSONArray = jSONObject3.optJSONArray(string2);
                                        } else {
                                            jSONArray = new JSONArray();
                                        }
                                        jSONArray.put(jSONObject4);
                                        jSONObject3.put(string2, jSONArray);
                                    }
                                } else if (!TextUtils.isEmpty(string3)) {
                                    JSONObject jSONObject5 = new JSONObject(d(string3));
                                    if (jSONObject2.has(string2)) {
                                        jSONArray2 = jSONObject2.optJSONArray(string2);
                                    } else {
                                        jSONArray2 = new JSONArray();
                                    }
                                    jSONArray2.put(jSONObject5);
                                    jSONObject2.put(string2, jSONArray2);
                                }
                            }
                            if (jSONObject2.length() > 0) {
                                JSONArray jSONArray3 = new JSONArray();
                                Iterator<String> itKeys = jSONObject2.keys();
                                while (itKeys.hasNext()) {
                                    JSONObject jSONObject6 = new JSONObject();
                                    String next = itKeys.next();
                                    jSONObject6.put(next, new JSONArray(jSONObject2.optString(next)));
                                    if (jSONObject6.length() > 0) {
                                        jSONArray3.put(jSONObject6);
                                    }
                                }
                                if (jSONArray3.length() > 0) {
                                    jSONObject.put(j.am, jSONArray3);
                                }
                            }
                            if (jSONObject3.length() > 0) {
                                JSONArray jSONArray4 = new JSONArray();
                                Iterator<String> itKeys2 = jSONObject3.keys();
                                while (itKeys2.hasNext()) {
                                    JSONObject jSONObject7 = new JSONObject();
                                    String next2 = itKeys2.next();
                                    jSONObject7.put(next2, new JSONArray(jSONObject3.optString(next2)));
                                    if (jSONObject7.length() > 0) {
                                        jSONArray4.put(jSONObject7);
                                    }
                                }
                                if (jSONArray4.length() > 0) {
                                    jSONObject.put(j.ay, jSONArray4);
                                }
                            }
                        }
                        sQLiteDatabaseA.setTransactionSuccessful();
                        if (cursorA != null) {
                            cursorA.close();
                        }
                        sQLiteDatabaseA.endTransaction();
                        string = "--->>> readEventsFromDB complete , json length: " + jSONObject.toString().getBytes().length + "B";
                    } catch (SQLiteDatabaseCorruptException unused) {
                        cursor2 = cursorA;
                        n.a(f24400d);
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        if (sQLiteDatabaseA != null) {
                            sQLiteDatabaseA.endTransaction();
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("--->>> readEventsFromDB complete , json length: ");
                        int length = jSONObject.toString().getBytes().length;
                        sb2.append(length);
                        sb2.append("B");
                        string = sb2.toString();
                        r3 = length;
                    } catch (Throwable unused2) {
                        cursor = cursorA;
                        n.a(f24400d);
                        if (cursor != null) {
                            cursor.close();
                        }
                        if (sQLiteDatabaseA != null) {
                            sQLiteDatabaseA.endTransaction();
                        }
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("--->>> readEventsFromDB complete , json length: ");
                        int length2 = jSONObject.toString().getBytes().length;
                        sb3.append(length2);
                        sb3.append("B");
                        string = sb3.toString();
                        r3 = length2;
                    }
                } catch (Throwable unused3) {
                }
            } catch (SQLiteDatabaseCorruptException unused4) {
                cursor2 = null;
                sQLiteDatabaseA = null;
            } catch (Throwable unused5) {
                cursor = null;
                sQLiteDatabaseA = null;
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, string);
            m.a(f24400d).b();
        } catch (Throwable th) {
            if (r3 != 0) {
                r3.close();
            }
            if (sQLiteDatabaseA != null) {
                try {
                    sQLiteDatabaseA.endTransaction();
                } catch (Throwable unused6) {
                    m.a(f24400d).b();
                    throw th;
                }
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> readEventsFromDB complete , json length: " + jSONObject.toString().getBytes().length + "B");
            m.a(f24400d).b();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x024c  */
    /* JADX WARN: Code duplicated, block: B:126:0x020f A[EXC_TOP_SPLITTER, PHI: r0 r12 r16
  0x020f: PHI (r0v6 java.lang.String) = (r0v2 java.lang.String), (r0v3 java.lang.String), (r0v37 java.lang.String), (r0v37 java.lang.String) binds: [B:94:0x0240, B:101:0x024f, B:81:0x020a, B:82:0x020c] A[DONT_GENERATE, DONT_INLINE]
  0x020f: PHI (r12v6 android.database.Cursor) = 
  (r12v3 android.database.Cursor)
  (r12v4 android.database.Cursor)
  (r12v33 android.database.Cursor)
  (r12v33 android.database.Cursor)
 binds: [B:94:0x0240, B:101:0x024f, B:81:0x020a, B:82:0x020c] A[DONT_GENERATE, DONT_INLINE]
  0x020f: PHI (r16v6 android.database.sqlite.SQLiteDatabase) = 
  (r16v3 android.database.sqlite.SQLiteDatabase)
  (r16v4 android.database.sqlite.SQLiteDatabase)
  (r16v29 android.database.sqlite.SQLiteDatabase)
  (r16v29 android.database.sqlite.SQLiteDatabase)
 binds: [B:94:0x0240, B:101:0x024f, B:81:0x020a, B:82:0x020c] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x023d  */
    private String a(JSONObject jSONObject, boolean z10) {
        Cursor cursorA;
        SQLiteDatabase sQLiteDatabaseA;
        String str;
        String string = null;
        try {
            try {
                sQLiteDatabaseA = m.a(f24400d).a();
                try {
                    sQLiteDatabaseA.beginTransaction();
                    try {
                        cursorA = a(k.d.f24372a, sQLiteDatabaseA, null, null, null, null, null, null, null);
                        if (cursorA != null) {
                            try {
                                JSONArray jSONArray = new JSONArray();
                                while (true) {
                                    if (!cursorA.moveToNext()) {
                                        cursorA = cursorA;
                                        sQLiteDatabaseA = sQLiteDatabaseA;
                                        break;
                                    }
                                    JSONObject jSONObject2 = new JSONObject();
                                    String string2 = cursorA.getString(cursorA.getColumnIndex(k.d.a.f24378g));
                                    String string3 = cursorA.getString(cursorA.getColumnIndex("__e"));
                                    String string4 = cursorA.getString(cursorA.getColumnIndex(k.d.a.f24379h));
                                    string = cursorA.getString(cursorA.getColumnIndex("__ii"));
                                    try {
                                        if (TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) {
                                            str = string;
                                            cursorA = cursorA;
                                            sQLiteDatabaseA = sQLiteDatabaseA;
                                        } else {
                                            if (Long.parseLong(string2) - Long.parseLong(string3) > 0) {
                                                String string5 = cursorA.getString(cursorA.getColumnIndex("__a"));
                                                String string6 = cursorA.getString(cursorA.getColumnIndex(k.d.a.c));
                                                String string7 = cursorA.getString(cursorA.getColumnIndex(k.d.a.f24375d));
                                                String string8 = cursorA.getString(cursorA.getColumnIndex(k.d.a.f24376e));
                                                this.f24405i.add(string);
                                                String string9 = cursorA.getString(cursorA.getColumnIndex("__sp"));
                                                String string10 = cursorA.getString(cursorA.getColumnIndex("__pp"));
                                                jSONObject2.put("id", string);
                                                jSONObject2.put(j.f24328p, string3);
                                                jSONObject2.put(j.f24329q, string2);
                                                str = string;
                                                if (!FieldManager.allow(com.quick.qt.commonsdk.utils.b.f25035E)) {
                                                    jSONObject2.put("duration", Long.parseLong(string2) - Long.parseLong(string3));
                                                } else {
                                                    try {
                                                        if (Long.parseLong(string4) <= 0) {
                                                            jSONObject2.put("duration", Long.parseLong(string2) - Long.parseLong(string3));
                                                        } else {
                                                            jSONObject2.put("duration", Long.parseLong(string4));
                                                            jSONObject2.put(j.f24331s, Long.parseLong(string2) - Long.parseLong(string3));
                                                        }
                                                    } catch (SQLiteDatabaseCorruptException unused) {
                                                        cursorA = cursorA;
                                                        sQLiteDatabaseA = sQLiteDatabaseA;
                                                        string = str;
                                                        n.a(f24400d);
                                                        if (cursorA != null) {
                                                            cursorA.close();
                                                        }
                                                        if (sQLiteDatabaseA != null) {
                                                            sQLiteDatabaseA.endTransaction();
                                                        }
                                                        m.a(f24400d).b();
                                                        return string;
                                                    } catch (Throwable unused2) {
                                                        cursorA = cursorA;
                                                        sQLiteDatabaseA = sQLiteDatabaseA;
                                                        string = str;
                                                        n.a(f24400d);
                                                        if (cursorA != null) {
                                                            cursorA.close();
                                                        }
                                                        if (sQLiteDatabaseA != null) {
                                                            sQLiteDatabaseA.endTransaction();
                                                        }
                                                        m.a(f24400d).b();
                                                        return string;
                                                    }
                                                }
                                                try {
                                                    if (!TextUtils.isEmpty(string5)) {
                                                        jSONObject2.put(j.f24333u, new JSONArray(d(string5)));
                                                    }
                                                    if (!TextUtils.isEmpty(string6) && r.f24466b == MobclickAgent.PageMode.AUTO) {
                                                        JSONArray jSONArray2 = new JSONArray(d(string6));
                                                        JSONArray jSONArray3 = new JSONArray();
                                                        if (jSONArray2.length() > 0) {
                                                            jSONArray3 = b(jSONArray2);
                                                        }
                                                        jSONObject2.put(j.f24334v, jSONArray3);
                                                    }
                                                    if (!TextUtils.isEmpty(string7)) {
                                                        jSONObject2.put(j.f24309Z, new JSONObject(d(string7)));
                                                    }
                                                    if (!TextUtils.isEmpty(string8)) {
                                                        jSONObject2.put("locations", new JSONArray(d(string8)));
                                                    }
                                                    if (!TextUtils.isEmpty(string9)) {
                                                        jSONObject2.put(j.aZ, new JSONObject(d(string9)));
                                                    }
                                                    if (!TextUtils.isEmpty(string10)) {
                                                        jSONObject2.put(j.f24316bb, new JSONObject(d(string10)));
                                                    }
                                                    if (jSONObject2.length() > 0) {
                                                        jSONArray.put(jSONObject2);
                                                    }
                                                } catch (SQLiteDatabaseCorruptException unused3) {
                                                    string = str;
                                                    n.a(f24400d);
                                                    if (cursorA != null) {
                                                        cursorA.close();
                                                    }
                                                    if (sQLiteDatabaseA != null) {
                                                    }
                                                    m.a(f24400d).b();
                                                    return string;
                                                } catch (Throwable unused4) {
                                                    string = str;
                                                    n.a(f24400d);
                                                    if (cursorA != null) {
                                                        cursorA.close();
                                                    }
                                                    if (sQLiteDatabaseA != null) {
                                                    }
                                                    m.a(f24400d).b();
                                                    return string;
                                                }
                                            } else {
                                                str = string;
                                                cursorA = cursorA;
                                                sQLiteDatabaseA = sQLiteDatabaseA;
                                            }
                                            if (z10) {
                                                string = str;
                                                break;
                                            }
                                        }
                                        cursorA = cursorA;
                                        sQLiteDatabaseA = sQLiteDatabaseA;
                                        string = str;
                                    } catch (SQLiteDatabaseCorruptException unused5) {
                                        cursorA = cursorA;
                                        sQLiteDatabaseA = sQLiteDatabaseA;
                                        n.a(f24400d);
                                        if (cursorA != null) {
                                            cursorA.close();
                                        }
                                        if (sQLiteDatabaseA != null) {
                                            sQLiteDatabaseA.endTransaction();
                                        }
                                        m.a(f24400d).b();
                                        return string;
                                    } catch (Throwable unused6) {
                                        cursorA = cursorA;
                                        sQLiteDatabaseA = sQLiteDatabaseA;
                                        n.a(f24400d);
                                        if (cursorA != null) {
                                            cursorA.close();
                                        }
                                        if (sQLiteDatabaseA != null) {
                                            sQLiteDatabaseA.endTransaction();
                                        }
                                        m.a(f24400d).b();
                                        return string;
                                    }
                                }
                                try {
                                    if (this.f24405i.size() < 1) {
                                        cursorA.close();
                                        try {
                                            sQLiteDatabaseA.endTransaction();
                                        } catch (Throwable unused7) {
                                        }
                                        m.a(f24400d).b();
                                        return string;
                                    }
                                    if (jSONArray.length() > 0) {
                                        jSONObject.put(j.f24326n, jSONArray);
                                    }
                                } catch (SQLiteDatabaseCorruptException unused8) {
                                    n.a(f24400d);
                                    if (cursorA != null) {
                                        cursorA.close();
                                    }
                                    if (sQLiteDatabaseA != null) {
                                    }
                                    m.a(f24400d).b();
                                    return string;
                                } catch (Throwable unused9) {
                                    n.a(f24400d);
                                    if (cursorA != null) {
                                        cursorA.close();
                                    }
                                    if (sQLiteDatabaseA != null) {
                                    }
                                    m.a(f24400d).b();
                                    return string;
                                }
                            } catch (SQLiteDatabaseCorruptException unused10) {
                            } catch (Throwable unused11) {
                            }
                        } else {
                            cursorA = cursorA;
                            sQLiteDatabaseA = sQLiteDatabaseA;
                        }
                        sQLiteDatabaseA.setTransactionSuccessful();
                        if (cursorA != null) {
                            cursorA.close();
                        }
                    } catch (SQLiteDatabaseCorruptException unused12) {
                        sQLiteDatabaseA = sQLiteDatabaseA;
                        cursorA = null;
                        n.a(f24400d);
                        if (cursorA != null) {
                            cursorA.close();
                        }
                        if (sQLiteDatabaseA != null) {
                            sQLiteDatabaseA.endTransaction();
                        }
                        m.a(f24400d).b();
                        return string;
                    } catch (Throwable unused13) {
                        sQLiteDatabaseA = sQLiteDatabaseA;
                        cursorA = null;
                        n.a(f24400d);
                        if (cursorA != null) {
                            cursorA.close();
                        }
                        if (sQLiteDatabaseA != null) {
                            sQLiteDatabaseA.endTransaction();
                        }
                        m.a(f24400d).b();
                        return string;
                    }
                } catch (SQLiteDatabaseCorruptException unused14) {
                } catch (Throwable unused15) {
                }
            } catch (Throwable th) {
                if (cursorA != null) {
                    cursorA.close();
                }
                if (sQLiteDatabaseA != null) {
                    try {
                        sQLiteDatabaseA.endTransaction();
                    } catch (Throwable unused16) {
                    }
                }
                m.a(f24400d).b();
                throw th;
            }
        } catch (SQLiteDatabaseCorruptException unused17) {
            cursorA = null;
            sQLiteDatabaseA = null;
        } catch (Throwable unused18) {
            cursorA = null;
            sQLiteDatabaseA = null;
        }
        try {
            sQLiteDatabaseA.endTransaction();
        } catch (Throwable unused19) {
        }
        m.a(f24400d).b();
        return string;
    }

    public void a(boolean z10, boolean z11) {
        SQLiteDatabase sQLiteDatabaseA = null;
        try {
            try {
                try {
                    sQLiteDatabaseA = m.a(f24400d).a();
                    sQLiteDatabaseA.beginTransaction();
                    if (!z11) {
                        int size = this.f24406l.size();
                        int i3 = 0;
                        if (size > 0) {
                            int i10 = 0;
                            while (i3 < size) {
                                String str = this.f24406l.get(i3);
                                if (str == null) {
                                    i10 = 1;
                                }
                                sQLiteDatabaseA.execSQL("delete from __is where __ii=\"" + str + "\"");
                                i3++;
                            }
                            i3 = i10;
                        }
                        if (i3 != 0) {
                            sQLiteDatabaseA.execSQL("delete from __is where __ii is null");
                        }
                    } else if (z10) {
                        sQLiteDatabaseA.execSQL("delete from __is");
                    }
                    sQLiteDatabaseA.setTransactionSuccessful();
                } catch (Throwable th) {
                    if (sQLiteDatabaseA != null) {
                        try {
                            sQLiteDatabaseA.endTransaction();
                        } catch (Throwable unused) {
                        }
                    }
                    m.a(f24400d).b();
                    throw th;
                }
            } catch (SQLiteDatabaseCorruptException unused2) {
                n.a(f24400d);
                if (sQLiteDatabaseA != null) {
                }
                m.a(f24400d).b();
            } catch (Throwable unused3) {
                n.a(f24400d);
                if (sQLiteDatabaseA != null) {
                }
                m.a(f24400d).b();
            }
            sQLiteDatabaseA.endTransaction();
        } catch (Throwable unused4) {
        }
        m.a(f24400d).b();
    }

    public void a(boolean z10, String str) {
        SQLiteDatabase sQLiteDatabaseA = null;
        try {
            try {
                try {
                    sQLiteDatabaseA = m.a(f24400d).a();
                    sQLiteDatabaseA.beginTransaction();
                    if (!TextUtils.isEmpty(str)) {
                        sQLiteDatabaseA.execSQL("delete from __er where __i=\"" + str + "\"");
                        sQLiteDatabaseA.execSQL("delete from __et where __i=\"" + str + "\"");
                        this.j.clear();
                        sQLiteDatabaseA.execSQL("delete from __sd where __ii=\"" + str + "\"");
                    }
                    sQLiteDatabaseA.setTransactionSuccessful();
                } finally {
                    if (sQLiteDatabaseA != null) {
                        try {
                            sQLiteDatabaseA.endTransaction();
                        } catch (Throwable unused) {
                        }
                    }
                    m.a(f24400d).b();
                }
            } catch (SQLiteDatabaseCorruptException unused2) {
                n.a(f24400d);
            } catch (Throwable unused3) {
                if (sQLiteDatabaseA != null) {
                }
            }
        } catch (Throwable unused4) {
        }
    }
}
