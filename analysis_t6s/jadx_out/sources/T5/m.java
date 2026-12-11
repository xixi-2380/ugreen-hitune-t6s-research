package T5;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import com.mixpanel.android.mpmetrics.MPDbAdapter$Table;
import com.quick.qt.analytics.pro.bd;
import java.io.File;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f4869b = new HashMap();
    public static final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f4870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f4871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f4872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f4873g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f4874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f4875i;
    public static final String j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f4876a;

    static {
        StringBuilder sb2 = new StringBuilder("CREATE TABLE ");
        MPDbAdapter$Table mPDbAdapter$Table = MPDbAdapter$Table.EVENTS;
        sb2.append(mPDbAdapter$Table.getName());
        sb2.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT, data STRING NOT NULL, created_at INTEGER NOT NULL, automatic_data INTEGER DEFAULT 0, token STRING NOT NULL DEFAULT '')");
        c = sb2.toString();
        StringBuilder sb3 = new StringBuilder("CREATE TABLE ");
        MPDbAdapter$Table mPDbAdapter$Table2 = MPDbAdapter$Table.PEOPLE;
        sb3.append(mPDbAdapter$Table2.getName());
        sb3.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT, data STRING NOT NULL, created_at INTEGER NOT NULL, automatic_data INTEGER DEFAULT 0, token STRING NOT NULL DEFAULT '')");
        f4870d = sb3.toString();
        StringBuilder sb4 = new StringBuilder("CREATE TABLE ");
        MPDbAdapter$Table mPDbAdapter$Table3 = MPDbAdapter$Table.GROUPS;
        sb4.append(mPDbAdapter$Table3.getName());
        sb4.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT, data STRING NOT NULL, created_at INTEGER NOT NULL, automatic_data INTEGER DEFAULT 0, token STRING NOT NULL DEFAULT '')");
        f4871e = sb4.toString();
        StringBuilder sb5 = new StringBuilder("CREATE TABLE ");
        MPDbAdapter$Table mPDbAdapter$Table4 = MPDbAdapter$Table.ANONYMOUS_PEOPLE;
        sb5.append(mPDbAdapter$Table4.getName());
        sb5.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT, data STRING NOT NULL, created_at INTEGER NOT NULL, automatic_data INTEGER DEFAULT 0, token STRING NOT NULL DEFAULT '')");
        f4872f = sb5.toString();
        f4873g = "CREATE INDEX IF NOT EXISTS time_idx ON " + mPDbAdapter$Table.getName() + " (created_at);";
        f4874h = "CREATE INDEX IF NOT EXISTS time_idx ON " + mPDbAdapter$Table2.getName() + " (created_at);";
        f4875i = "CREATE INDEX IF NOT EXISTS time_idx ON " + mPDbAdapter$Table3.getName() + " (created_at);";
        j = "CREATE INDEX IF NOT EXISTS time_idx ON " + mPDbAdapter$Table4.getName() + " (created_at);";
    }

    public m(Context context, j jVar) {
        jVar.getClass();
        this.f4876a = new l(context, "mixpanel", jVar);
    }

    public static m f(Context context, j jVar) {
        m mVar;
        HashMap map = f4869b;
        synchronized (map) {
            try {
                Context applicationContext = context.getApplicationContext();
                jVar.getClass();
                if (map.containsKey(null)) {
                    mVar = (m) map.get(null);
                } else {
                    mVar = new m(applicationContext, jVar);
                    map.put(null, mVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mVar;
    }

    public final boolean a() {
        l lVar = this.f4876a;
        j jVar = lVar.f4868b;
        File file = lVar.f4867a;
        if (file.exists()) {
            return file.length() > Math.max(file.getUsableSpace(), (long) jVar.f4855e) || file.length() > ((long) jVar.f4856f);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007b A[PHI: r2
  0x007b: PHI (r2v5 android.database.Cursor) = (r2v4 android.database.Cursor), (r2v7 android.database.Cursor) binds: [B:18:0x0079, B:27:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v9 */
    public final int b(JSONObject jSONObject, String str, MPDbAdapter$Table mPDbAdapter$Table) throws Throwable {
        Cursor cursorRawQuery;
        l lVar = this.f4876a;
        if (a()) {
            com.th3rdwave.safeareacontext.g.w("MixpanelAPI.Database", "There is not enough space left on the device or the data was over the maximum size limit so it was discarded");
            return -2;
        }
        String name = mPDbAdapter$Table.getName();
        Cursor cursor = null;
        cursor = null;
        ?? r3 = 0;
        try {
            try {
                try {
                    SQLiteDatabase writableDatabase = lVar.getWritableDatabase();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("data", jSONObject.toString());
                    contentValues.put("created_at", Long.valueOf(System.currentTimeMillis()));
                    contentValues.put("token", str);
                    writableDatabase.insert(name, null, contentValues);
                    cursorRawQuery = writableDatabase.rawQuery("SELECT COUNT(*) FROM " + name + " WHERE token='" + str + "'", null);
                    try {
                        cursorRawQuery.moveToFirst();
                        int i3 = cursorRawQuery.getInt(0);
                        cursorRawQuery.close();
                        lVar.close();
                        return i3;
                    } catch (SQLiteException unused) {
                        com.th3rdwave.safeareacontext.g.w("MixpanelAPI.Database", "Could not add Mixpanel data to table");
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        } else {
                            cursor = cursorRawQuery;
                        }
                        lVar.a();
                        if (cursor != null) {
                            cursor.close();
                        }
                        lVar.close();
                        return -1;
                    } catch (OutOfMemoryError unused2) {
                        cursor = cursorRawQuery;
                        com.th3rdwave.safeareacontext.g.w("MixpanelAPI.Database", "Out of memory when adding Mixpanel data to table");
                        if (cursor != null) {
                            cursor.close();
                        }
                        lVar.close();
                        return -1;
                    }
                } catch (Throwable th) {
                    th = th;
                    if (r3 != 0) {
                        r3.close();
                    }
                    lVar.close();
                    throw th;
                }
            } catch (SQLiteException unused3) {
                cursorRawQuery = null;
            } catch (OutOfMemoryError unused4) {
            }
        } catch (Throwable th2) {
            th = th2;
            r3 = jSONObject;
        }
    }

    public final void c(MPDbAdapter$Table mPDbAdapter$Table, String str) {
        l lVar = this.f4876a;
        String name = mPDbAdapter$Table.getName();
        try {
            lVar.getWritableDatabase().delete(name, "token = '" + str + "'", null);
        } catch (SQLiteException e10) {
            com.th3rdwave.safeareacontext.g.x("MixpanelAPI.Database", "Could not clean timed-out Mixpanel records from " + name + ". Re-initializing database.", e10);
            lVar.a();
        } finally {
            lVar.close();
        }
    }

    public final void d(long j2, MPDbAdapter$Table mPDbAdapter$Table) {
        l lVar = this.f4876a;
        String name = mPDbAdapter$Table.getName();
        try {
            lVar.getWritableDatabase().delete(name, "created_at <= " + j2, null);
        } catch (SQLiteException e10) {
            com.th3rdwave.safeareacontext.g.x("MixpanelAPI.Database", "Could not clean timed-out Mixpanel records from " + name + ". Re-initializing database.", e10);
            lVar.a();
        } finally {
            lVar.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0108  */
    /* JADX WARN: Code duplicated, block: B:48:0x010d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0121  */
    /* JADX WARN: Code duplicated, block: B:59:0x0126  */
    /* JADX WARN: Multi-variable type inference failed */
    public final String[] e(MPDbAdapter$Table mPDbAdapter$Table, String str) throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursorRawQuery2;
        Object obj;
        String string;
        String string2;
        String str2;
        String name = mPDbAdapter$Table.getName();
        l lVar = this.f4876a;
        SQLiteDatabase readableDatabase = lVar.getReadableDatabase();
        Cursor cursor = null;
        try {
            StringBuffer stringBuffer = new StringBuffer("SELECT * FROM " + name + " WHERE token = '" + str + "' ");
            StringBuffer stringBuffer2 = new StringBuffer("SELECT COUNT(*) FROM " + name + " WHERE token = '" + str + "' ");
            StringBuilder sb2 = new StringBuilder("ORDER BY created_at ASC LIMIT ");
            sb2.append(Integer.toString(lVar.f4868b.f4860l));
            stringBuffer.append(sb2.toString());
            cursorRawQuery2 = readableDatabase.rawQuery(stringBuffer.toString(), null);
            try {
                cursorRawQuery = readableDatabase.rawQuery(stringBuffer2.toString(), null);
                try {
                    try {
                        cursorRawQuery.moveToFirst();
                        String strValueOf = String.valueOf(cursorRawQuery.getInt(0));
                        try {
                            JSONArray jSONArray = new JSONArray();
                            string2 = null;
                            while (cursorRawQuery2.moveToNext()) {
                                if (cursorRawQuery2.isLast()) {
                                    string2 = cursorRawQuery2.getString(cursorRawQuery2.getColumnIndex(bd.f24126d) >= 0 ? cursorRawQuery2.getColumnIndex(bd.f24126d) : 0);
                                }
                                try {
                                    jSONArray.put(new JSONObject(cursorRawQuery2.getString(cursorRawQuery2.getColumnIndex("data") >= 0 ? cursorRawQuery2.getColumnIndex("data") : 1)));
                                } catch (JSONException unused) {
                                }
                            }
                            string = jSONArray.length() > 0 ? jSONArray.toString() : null;
                            lVar.close();
                            cursorRawQuery2.close();
                            cursorRawQuery.close();
                            str2 = strValueOf;
                        } catch (SQLiteException e10) {
                            e = e10;
                            obj = strValueOf;
                            com.th3rdwave.safeareacontext.g.x("MixpanelAPI.Database", "Could not pull records for Mixpanel out of database " + name + ". Waiting to send.", e);
                            lVar.close();
                            if (cursorRawQuery2 != null) {
                                cursorRawQuery2.close();
                            }
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            string = null;
                            string2 = null;
                            str2 = obj;
                        }
                    } catch (SQLiteException e11) {
                        e = e11;
                        obj = null;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorRawQuery2;
                    lVar.close();
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e12) {
                e = e12;
                cursorRawQuery = null;
                obj = cursorRawQuery;
                com.th3rdwave.safeareacontext.g.x("MixpanelAPI.Database", "Could not pull records for Mixpanel out of database " + name + ". Waiting to send.", e);
                lVar.close();
                if (cursorRawQuery2 != null) {
                    cursorRawQuery2.close();
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                string = null;
                string2 = null;
                str2 = obj;
                if (string2 != null) {
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                cursorRawQuery = null;
                cursor = cursorRawQuery2;
                lVar.close();
                if (cursor != null) {
                    cursor.close();
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th;
            }
        } catch (SQLiteException e13) {
            e = e13;
            cursorRawQuery2 = null;
            cursorRawQuery = null;
        } catch (Throwable th3) {
            th = th3;
            cursorRawQuery = null;
            lVar.close();
            if (cursor != null) {
                cursor.close();
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        if (string2 != null || string == null) {
            return null;
        }
        return new String[]{string2, string, str2};
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0155  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [android.database.Cursor] */
    public final int g(String str, String str2) throws Throwable {
        Cursor cursorRawQuery;
        l lVar = this.f4876a;
        if (a()) {
            com.th3rdwave.safeareacontext.g.w("MixpanelAPI.Database", "There is not enough space left on the device or the data was over the maximum size limit so it was discarded");
            return -2;
        }
        ?? r10 = 0;
        String str3 = null;
        r10 = 0;
        int i3 = -1;
        try {
            try {
                try {
                    SQLiteDatabase writableDatabase = lVar.getWritableDatabase();
                    cursorRawQuery = writableDatabase.rawQuery(new StringBuffer("SELECT * FROM " + MPDbAdapter$Table.ANONYMOUS_PEOPLE.getName() + " WHERE token = '" + str + "'").toString(), null);
                    try {
                        writableDatabase.beginTransaction();
                        while (cursorRawQuery.moveToNext()) {
                            try {
                                try {
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("created_at", Long.valueOf(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("created_at") >= 0 ? cursorRawQuery.getColumnIndex("created_at") : 2)));
                                    contentValues.put("automatic_data", Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("automatic_data") >= 0 ? cursorRawQuery.getColumnIndex("automatic_data") : 3)));
                                    contentValues.put("token", cursorRawQuery.getString(cursorRawQuery.getColumnIndex("token") >= 0 ? cursorRawQuery.getColumnIndex("token") : 4));
                                    JSONObject jSONObject = new JSONObject(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("data") >= 0 ? cursorRawQuery.getColumnIndex("data") : 1));
                                    try {
                                        jSONObject.put("$distinct_id", str2);
                                        contentValues.put("data", jSONObject.toString());
                                        writableDatabase.insert(MPDbAdapter$Table.PEOPLE.getName(), str3, contentValues);
                                        int i10 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(bd.f24126d) >= 0 ? cursorRawQuery.getColumnIndex(bd.f24126d) : 0);
                                        String name = MPDbAdapter$Table.ANONYMOUS_PEOPLE.getName();
                                        StringBuilder sb2 = new StringBuilder();
                                        try {
                                            sb2.append("_id = ");
                                            sb2.append(i10);
                                            str3 = null;
                                            writableDatabase.delete(name, sb2.toString(), null);
                                            i3++;
                                        } catch (JSONException unused) {
                                            str3 = null;
                                        } catch (Throwable th) {
                                            th = th;
                                            writableDatabase.endTransaction();
                                            throw th;
                                        }
                                    } catch (JSONException unused2) {
                                    }
                                } catch (JSONException unused3) {
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                        cursorRawQuery.close();
                    } catch (SQLiteException e10) {
                        e = e10;
                        com.th3rdwave.safeareacontext.g.x("MixpanelAPI.Database", "Could not push anonymous updates records from " + MPDbAdapter$Table.ANONYMOUS_PEOPLE.getName() + ". Re-initializing database.", e);
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        } else {
                            r10 = cursorRawQuery;
                        }
                        lVar.a();
                        if (r10 != 0) {
                            r10.close();
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r10 = " WHERE token = '";
                    if (r10 != 0) {
                        r10.close();
                    }
                    lVar.close();
                    throw th;
                }
            } catch (SQLiteException e11) {
                e = e11;
                cursorRawQuery = null;
            }
            lVar.close();
            return i3;
        } catch (Throwable th4) {
            th = th4;
            if (r10 != 0) {
                r10.close();
            }
            lVar.close();
            throw th;
        }
    }
}
