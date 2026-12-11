package com.baidu.mshield.x0.d;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import com.baidu.mshield.x0.b.d;
import com.quick.qt.analytics.pro.az;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f18482a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0104a f18484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SQLiteDatabase f18485e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f18483b = "msvolcano.db";
    public int c = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f18486f = "msal";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f18487g = d1.p(this.f18486f, "(a TEXT PRIMARY KEY ON CONFLICT ABORT,b INTEGER,c TEXT)", new StringBuilder("CREATE TABLE IF NOT EXISTS "));

    public a(Context context) {
        try {
            context.getApplicationContext();
            C0104a c0104a = new C0104a(context.getApplicationContext());
            this.f18484d = c0104a;
            this.f18485e = c0104a.getWritableDatabase();
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public static synchronized a a(Context context) {
        try {
            if (f18482a == null) {
                f18482a = new a(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f18482a;
    }

    public final boolean b(String str) {
        SQLiteDatabase sQLiteDatabase = this.f18485e;
        boolean z10 = false;
        if (sQLiteDatabase == null) {
            return false;
        }
        Cursor cursorQuery = null;
        try {
            cursorQuery = sQLiteDatabase.query(this.f18486f, null, "a=?", new String[]{str}, null, null, null);
            if (cursorQuery != null && cursorQuery.getCount() > 0) {
                z10 = true;
            }
            if (cursorQuery == null || cursorQuery.isClosed()) {
                return z10;
            }
        } catch (Throwable th) {
            try {
                d.a(th);
                return z10;
            } finally {
                if (cursorQuery != null && !cursorQuery.isClosed()) {
                    cursorQuery.close();
                }
            }
        }
        return z10;
    }

    public int a(com.baidu.mshield.x0.b.a aVar) {
        if (aVar != null && this.f18485e != null) {
            try {
                String strB = d.b(aVar.f18454a);
                if (!TextUtils.isEmpty(strB)) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(az.av, strB);
                    contentValues.put("b", Integer.valueOf(aVar.f18455b));
                    contentValues.put(az.aF, Long.valueOf(aVar.c));
                    if (b(strB)) {
                        return this.f18485e.update(this.f18486f, contentValues, "a= ?", new String[]{strB});
                    }
                    return (int) this.f18485e.insert(this.f18486f, null, contentValues);
                }
            } catch (Throwable th) {
                d.a(th);
            }
        }
        return 0;
    }

    public com.baidu.mshield.x0.b.a a(String str) {
        com.baidu.mshield.x0.b.a aVar;
        boolean zIsClosed;
        Cursor cursor = null;
        aVar = null;
        aVar = null;
        aVar = null;
        com.baidu.mshield.x0.b.a aVar2 = null;
        if (this.f18485e != null) {
            try {
                String strB = d.b(str);
                if (!TextUtils.isEmpty(strB)) {
                    Cursor cursorQuery = this.f18485e.query(this.f18486f, null, "a=?", new String[]{strB}, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.getCount() > 0) {
                                while (cursorQuery.moveToNext()) {
                                    aVar = new com.baidu.mshield.x0.b.a();
                                    try {
                                        aVar.f18454a = d.a(cursorQuery.getString(cursorQuery.getColumnIndex(az.av)));
                                        aVar.f18455b = cursorQuery.getInt(cursorQuery.getColumnIndex("b"));
                                        aVar.c = Long.parseLong(cursorQuery.getString(cursorQuery.getColumnIndex(az.aF)));
                                        aVar2 = aVar;
                                    } catch (Throwable th) {
                                        th = th;
                                        cursor = cursorQuery;
                                        try {
                                            d.a(th);
                                            if (cursor == null) {
                                                return aVar;
                                            }
                                            if (zIsClosed) {
                                                return aVar;
                                            }
                                            cursorQuery = cursor;
                                            aVar2 = aVar;
                                            return aVar2;
                                        } finally {
                                            if (cursor != null && !cursor.isClosed()) {
                                                cursor.close();
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            aVar = aVar2;
                        }
                    }
                    if (cursorQuery == null || cursorQuery.isClosed()) {
                        return aVar2;
                    }
                    return aVar2;
                }
            } catch (Throwable th3) {
                th = th3;
                aVar = null;
            }
        }
        return null;
    }

    public List<com.baidu.mshield.x0.b.a> a() {
        Cursor cursorQuery = null;
        if (this.f18485e == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            cursorQuery = this.f18485e.query(this.f18486f, null, null, null, null, null, "b DESC");
            if (cursorQuery != null && cursorQuery.getCount() > 0) {
                while (cursorQuery.moveToNext()) {
                    com.baidu.mshield.x0.b.a aVar = new com.baidu.mshield.x0.b.a();
                    aVar.f18454a = d.a(cursorQuery.getString(cursorQuery.getColumnIndex(az.av)));
                    aVar.f18455b = cursorQuery.getInt(cursorQuery.getColumnIndex("b"));
                    aVar.c = Long.parseLong(cursorQuery.getString(cursorQuery.getColumnIndex(az.aF)));
                    arrayList.add(aVar);
                }
            }
            if (cursorQuery != null && !cursorQuery.isClosed()) {
            }
        } catch (Throwable th) {
            try {
                d.a(th);
            } finally {
                if (cursorQuery != null && !cursorQuery.isClosed()) {
                    cursorQuery.close();
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: com.baidu.mshield.x0.d.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class C0104a extends SQLiteOpenHelper {
        public C0104a(Context context) {
            super(context, a.this.f18483b, (SQLiteDatabase.CursorFactory) null, a.this.c);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                sQLiteDatabase.execSQL(a.this.f18487g);
            } catch (Throwable th) {
                d.a(th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i10) {
        }
    }
}
