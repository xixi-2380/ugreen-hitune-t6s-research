package com.quick.qt.analytics.pro;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
class l extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f24391b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f24392a;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final l f24393a = new l(l.f24391b, n.b(l.f24391b), k.f24338b, null, 2);

        private a() {
        }
    }

    public static l a(Context context) {
        if (f24391b == null) {
            f24391b = context.getApplicationContext();
        }
        return a.f24393a;
    }

    private void c(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f24392a = "create table if not exists __sd(id INTEGER primary key autoincrement, __ii TEXT unique, __a TEXT, __b TEXT, __c TEXT, __d TEXT, __e TEXT, __f TEXT, __g TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __sd(id INTEGER primary key autoincrement, __ii TEXT unique, __a TEXT, __b TEXT, __c TEXT, __d TEXT, __e TEXT, __f TEXT, __g TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    private void d(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f24392a = "create table if not exists __is(id INTEGER primary key autoincrement, __ii TEXT unique, __e TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __is(id INTEGER primary key autoincrement, __ii TEXT unique, __e TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    private void e(SQLiteDatabase sQLiteDatabase) {
        if (!n.a(sQLiteDatabase, k.d.f24372a, "__av")) {
            n.a(sQLiteDatabase, k.d.f24372a, "__sp", "TEXT");
            n.a(sQLiteDatabase, k.d.f24372a, "__pp", "TEXT");
            n.a(sQLiteDatabase, k.d.f24372a, "__av", "TEXT");
            n.a(sQLiteDatabase, k.d.f24372a, "__vc", "TEXT");
        }
        if (!n.a(sQLiteDatabase, k.b.f24350a, "__av")) {
            n.a(sQLiteDatabase, k.b.f24350a, "__av", "TEXT");
            n.a(sQLiteDatabase, k.b.f24350a, "__vc", "TEXT");
        }
        if (n.a(sQLiteDatabase, k.a.f24341a, "__av")) {
            return;
        }
        n.a(sQLiteDatabase, k.a.f24341a, "__av", "TEXT");
        n.a(sQLiteDatabase, k.a.f24341a, "__vc", "TEXT");
    }

    private void f(SQLiteDatabase sQLiteDatabase) {
        a(sQLiteDatabase, k.d.f24372a);
        a(sQLiteDatabase, k.b.f24350a);
        a(sQLiteDatabase, k.a.f24341a);
        a();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            try {
                try {
                    sQLiteDatabase.beginTransaction();
                    c(sQLiteDatabase);
                    d(sQLiteDatabase);
                    b(sQLiteDatabase);
                    a(sQLiteDatabase);
                    sQLiteDatabase.setTransactionSuccessful();
                    sQLiteDatabase.endTransaction();
                } catch (Throwable unused) {
                }
            } catch (Throwable th) {
                if (sQLiteDatabase != null) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Throwable unused2) {
                    }
                }
                throw th;
            }
        } catch (SQLiteDatabaseCorruptException unused3) {
            n.a(f24391b);
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.endTransaction();
        } catch (Throwable unused4) {
            if (sQLiteDatabase == null) {
                return;
            }
            sQLiteDatabase.endTransaction();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i10) {
        if (i10 <= i3 || i3 != 1) {
            return;
        }
        try {
            try {
                e(sQLiteDatabase);
            } catch (Exception unused) {
                f(sQLiteDatabase);
            }
        } catch (Exception unused2) {
            e(sQLiteDatabase);
        }
    }

    private l(Context context, String str, String str2, SQLiteDatabase.CursorFactory cursorFactory, int i3) {
        this(new i(context, str), str2, cursorFactory, i3);
    }

    private void b(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f24392a = "create table if not exists __et(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __et(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    private l(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i3) {
        super(context, TextUtils.isEmpty(str) ? k.f24338b : str, cursorFactory, i3);
        this.f24392a = null;
        a();
    }

    public void a() {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (!n.a(k.d.f24372a, writableDatabase)) {
                c(writableDatabase);
            }
            if (!n.a(k.c.f24361a, writableDatabase)) {
                d(writableDatabase);
            }
            if (!n.a(k.b.f24350a, writableDatabase)) {
                b(writableDatabase);
            }
            if (n.a(k.a.f24341a, writableDatabase)) {
                return;
            }
            a(writableDatabase);
        } catch (Exception unused) {
        }
    }

    private void a(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f24392a = "create table if not exists __er(id INTEGER primary key autoincrement, __i TEXT, __a TEXT, __t INTEGER, __av TEXT, __vc TEXT)";
            sQLiteDatabase.execSQL("create table if not exists __er(id INTEGER primary key autoincrement, __i TEXT, __a TEXT, __t INTEGER, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    private void a(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        } catch (SQLException unused) {
        }
    }
}
