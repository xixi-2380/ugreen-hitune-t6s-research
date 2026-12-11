package com.tencent.bugly.proguard;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.tencent.bugly.proguard.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1428w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f26765a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static C1428w f26766b;
    private static C1429x c;

    private C1428w(Context context, List<AbstractC1421o> list) {
        c = new C1429x(context, list);
    }

    private synchronized boolean b(C1430y c1430y) {
        ContentValues contentValuesD;
        SQLiteDatabase writableDatabase = null;
        try {
            writableDatabase = c.getWritableDatabase();
            if (writableDatabase == null || (contentValuesD = d(c1430y)) == null) {
                if (f26765a && writableDatabase != null) {
                    writableDatabase.close();
                }
                return false;
            }
            long jReplace = writableDatabase.replace("t_pf", com.quick.qt.analytics.pro.bd.f24126d, contentValuesD);
            if (jReplace < 0) {
                if (f26765a) {
                    writableDatabase.close();
                }
                return false;
            }
            al.c("[Database] insert %s success.", "t_pf");
            c1430y.f26770a = jReplace;
            if (f26765a) {
                writableDatabase.close();
            }
            return true;
        } catch (Throwable th) {
            try {
                if (!al.a(th)) {
                    th.printStackTrace();
                }
                return false;
            } finally {
                if (f26765a && writableDatabase != null) {
                    writableDatabase.close();
                }
            }
        }
    }

    private static ContentValues c(C1430y c1430y) {
        if (c1430y == null) {
            return null;
        }
        try {
            ContentValues contentValues = new ContentValues();
            long j = c1430y.f26770a;
            if (j > 0) {
                contentValues.put(com.quick.qt.analytics.pro.bd.f24126d, Long.valueOf(j));
            }
            contentValues.put(com.quick.qt.analytics.pro.bd.f24127e, Integer.valueOf(c1430y.f26771b));
            contentValues.put("_pc", c1430y.c);
            contentValues.put("_th", c1430y.f26772d);
            contentValues.put("_tm", Long.valueOf(c1430y.f26773e));
            byte[] bArr = c1430y.f26775g;
            if (bArr != null) {
                contentValues.put("_dt", bArr);
            }
            return contentValues;
        } catch (Throwable th) {
            if (!al.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    private static ContentValues d(C1430y c1430y) {
        if (c1430y != null && !ap.b(c1430y.f26774f)) {
            try {
                ContentValues contentValues = new ContentValues();
                long j = c1430y.f26770a;
                if (j > 0) {
                    contentValues.put(com.quick.qt.analytics.pro.bd.f24126d, Long.valueOf(j));
                }
                contentValues.put(com.quick.qt.analytics.pro.bd.f24127e, c1430y.f26774f);
                contentValues.put("_tm", Long.valueOf(c1430y.f26773e));
                byte[] bArr = c1430y.f26775g;
                if (bArr != null) {
                    contentValues.put("_dt", bArr);
                }
                return contentValues;
            } catch (Throwable th) {
                if (!al.a(th)) {
                    th.printStackTrace();
                }
            }
        }
        return null;
    }

    public static synchronized C1428w a(Context context, List<AbstractC1421o> list) {
        try {
            if (f26766b == null) {
                f26766b = new C1428w(context, list);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f26766b;
    }

    public static synchronized C1428w a() {
        return f26766b;
    }

    public final Cursor a(String str, String[] strArr, String str2) {
        return a(str, strArr, str2, (String) null, (String) null);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00c8 A[Catch: all -> 0x0027, PHI: r2
  0x00c8: PHI (r2v2 android.database.sqlite.SQLiteDatabase) = (r2v1 android.database.sqlite.SQLiteDatabase), (r2v3 android.database.sqlite.SQLiteDatabase) binds: [B:55:0x00c6, B:41:0x00a9] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {all -> 0x0027, blocks: (B:9:0x0023, B:12:0x002b, B:14:0x002f, B:32:0x0095, B:34:0x009c, B:52:0x00bf, B:53:0x00c2, B:56:0x00c8, B:60:0x00cf, B:61:0x00d2, B:64:0x00d8, B:65:0x00db, B:39:0x00a5, B:45:0x00b0, B:47:0x00b6), top: B:72:0x0002, inners: #3 }] */
    private synchronized List<C1430y> c(int i3) {
        Throwable th;
        SQLiteDatabase writableDatabase;
        Cursor cursorQuery;
        try {
            try {
                writableDatabase = c.getWritableDatabase();
                if (writableDatabase != null) {
                    try {
                        String strConcat = "_id = ".concat(String.valueOf(i3));
                        cursorQuery = writableDatabase.query("t_pf", null, strConcat, null, null, null, null);
                        if (cursorQuery == null) {
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            if (f26765a) {
                                writableDatabase.close();
                            }
                            return null;
                        }
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            ArrayList arrayList = new ArrayList();
                            while (cursorQuery.moveToNext()) {
                                C1430y c1430yB = b(cursorQuery);
                                if (c1430yB != null) {
                                    arrayList.add(c1430yB);
                                } else {
                                    try {
                                        String string = cursorQuery.getString(cursorQuery.getColumnIndex(com.quick.qt.analytics.pro.bd.f24127e));
                                        sb2.append(" or _tp = ");
                                        sb2.append(string);
                                    } catch (Throwable unused) {
                                        al.d("[Database] unknown id.", new Object[0]);
                                    }
                                }
                            }
                            if (sb2.length() > 0) {
                                sb2.append(" and _id = ");
                                sb2.append(i3);
                                al.d("[Database] deleted %s illegal data %d.", "t_pf", Integer.valueOf(writableDatabase.delete("t_pf", strConcat.substring(4), null)));
                            }
                            cursorQuery.close();
                            if (f26765a) {
                                writableDatabase.close();
                            }
                            return arrayList;
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                if (!al.a(th)) {
                                    th.printStackTrace();
                                }
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                if (f26765a && writableDatabase != null) {
                                    writableDatabase.close();
                                }
                                return null;
                            } catch (Throwable th3) {
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                if (f26765a && writableDatabase != null) {
                                    writableDatabase.close();
                                    throw th3;
                                }
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        cursorQuery = null;
                    }
                } else {
                    if (f26765a && writableDatabase != null) {
                        writableDatabase.close();
                    }
                    return null;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        } catch (Throwable th6) {
            th = th6;
            writableDatabase = null;
            cursorQuery = null;
        }
    }

    public final Cursor a(String str, String[] strArr, String str2, String str3, String str4) {
        return a(false, str, strArr, str2, null, null, null, str3, str4, null);
    }

    public final int a(String str, String str2) {
        return a(str, str2, (String[]) null, (InterfaceC1427v) null);
    }

    public final synchronized long a(String str, ContentValues contentValues, InterfaceC1427v interfaceC1427v) {
        long j;
        j = -1;
        SQLiteDatabase writableDatabase = null;
        try {
            writableDatabase = c.getWritableDatabase();
            if (writableDatabase != null && contentValues != null) {
                long jReplace = writableDatabase.replace(str, com.quick.qt.analytics.pro.bd.f24126d, contentValues);
                if (jReplace >= 0) {
                    al.c("[Database] insert %s success.", str);
                } else {
                    al.d("[Database] replace %s error.", str);
                }
                j = jReplace;
            }
            if (f26765a && writableDatabase != null) {
                writableDatabase.close();
            }
        } catch (Throwable th) {
            try {
                if (!al.a(th)) {
                    th.printStackTrace();
                }
                if (f26765a && 0 != 0) {
                }
            } catch (Throwable th2) {
                if (f26765a && 0 != 0) {
                    writableDatabase.close();
                }
                throw th2;
            }
        }
        return j;
    }

    public final synchronized void b(int i3) {
        String strConcat;
        SQLiteDatabase writableDatabase = c.getWritableDatabase();
        if (writableDatabase != null) {
            if (i3 >= 0) {
                try {
                    strConcat = "_tp = ".concat(String.valueOf(i3));
                } catch (Throwable th) {
                    try {
                        if (!al.a(th)) {
                            th.printStackTrace();
                        }
                        if (f26765a) {
                            return;
                        }
                    } finally {
                        if (f26765a) {
                            writableDatabase.close();
                        }
                    }
                }
            } else {
                strConcat = null;
            }
            al.c("[Database] deleted %s data %d", "t_lr", Integer.valueOf(writableDatabase.delete("t_lr", strConcat, null)));
            if (f26765a) {
                writableDatabase.close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized Cursor a(boolean z10, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6, InterfaceC1427v interfaceC1427v) {
        Cursor cursorQuery;
        cursorQuery = null;
        try {
            SQLiteDatabase writableDatabase = c.getWritableDatabase();
            if (writableDatabase != null) {
                cursorQuery = writableDatabase.query(z10, str, strArr, str2, strArr2, str3, str4, str5, str6);
            }
        } catch (Throwable th) {
            if (!al.a(th)) {
                th.printStackTrace();
            }
        }
        return cursorQuery;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized int a(String str, String str2, String[] strArr, InterfaceC1427v interfaceC1427v) {
        int iDelete;
        iDelete = 0;
        SQLiteDatabase writableDatabase = null;
        try {
            writableDatabase = c.getWritableDatabase();
            iDelete = writableDatabase != null ? writableDatabase.delete(str, str2, strArr) : 0;
            if (f26765a && writableDatabase != null) {
                writableDatabase.close();
            }
        } catch (Throwable th) {
            try {
                if (!al.a(th)) {
                    th.printStackTrace();
                }
                if (f26765a && writableDatabase != null) {
                }
            } catch (Throwable th2) {
                if (f26765a && writableDatabase != null) {
                    writableDatabase.close();
                }
                throw th2;
            }
        }
        return iDelete;
    }

    private static C1430y b(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            C1430y c1430y = new C1430y();
            c1430y.f26770a = cursor.getLong(cursor.getColumnIndex(com.quick.qt.analytics.pro.bd.f24126d));
            c1430y.f26773e = cursor.getLong(cursor.getColumnIndex("_tm"));
            c1430y.f26774f = cursor.getString(cursor.getColumnIndex(com.quick.qt.analytics.pro.bd.f24127e));
            c1430y.f26775g = cursor.getBlob(cursor.getColumnIndex("_dt"));
            return c1430y;
        } catch (Throwable th) {
            if (!al.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    public final boolean a(int i3, String str, byte[] bArr, boolean z10) {
        if (!z10) {
            h0 h0Var = new h0(this);
            h0Var.f26722b = i3;
            h0Var.c = str;
            h0Var.f26723d = bArr;
            ak.a().a(h0Var);
            return true;
        }
        return a(i3, str, bArr, (InterfaceC1427v) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(int i3, String str, byte[] bArr, InterfaceC1427v interfaceC1427v) {
        try {
            C1430y c1430y = new C1430y();
            c1430y.f26770a = i3;
            c1430y.f26774f = str;
            c1430y.f26773e = System.currentTimeMillis();
            c1430y.f26775g = bArr;
            return b(c1430y);
        } catch (Throwable th) {
            if (al.a(th)) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    public final Map<String, byte[]> a(int i3, InterfaceC1427v interfaceC1427v) {
        HashMap map = null;
        try {
            List<C1430y> listC = c(i3);
            if (listC == null) {
                return null;
            }
            HashMap map2 = new HashMap();
            try {
                for (C1430y c1430y : listC) {
                    byte[] bArr = c1430y.f26775g;
                    if (bArr != null) {
                        map2.put(c1430y.f26774f, bArr);
                    }
                }
                return map2;
            } catch (Throwable th) {
                th = th;
                map = map2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (!al.a(th)) {
            th.printStackTrace();
        }
        return map;
    }

    public final synchronized boolean a(C1430y c1430y) {
        ContentValues contentValuesC;
        SQLiteDatabase writableDatabase = null;
        try {
            writableDatabase = c.getWritableDatabase();
            if (writableDatabase != null && (contentValuesC = c(c1430y)) != null) {
                long jReplace = writableDatabase.replace("t_lr", com.quick.qt.analytics.pro.bd.f24126d, contentValuesC);
                if (jReplace >= 0) {
                    al.c("[Database] insert %s success.", "t_lr");
                    c1430y.f26770a = jReplace;
                    if (f26765a) {
                        writableDatabase.close();
                    }
                    return true;
                }
                if (f26765a) {
                    writableDatabase.close();
                }
                return false;
            }
            if (f26765a && writableDatabase != null) {
                writableDatabase.close();
            }
            return false;
        } catch (Throwable th) {
            try {
                if (!al.a(th)) {
                    th.printStackTrace();
                }
                return false;
            } finally {
                if (f26765a && writableDatabase != null) {
                    writableDatabase.close();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ae A[Catch: all -> 0x00b2, TRY_LEAVE, TryCatch #1 {all -> 0x00b2, blocks: (B:42:0x00a8, B:44:0x00ae), top: B:64:0x00a8, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b7 A[Catch: all -> 0x0031, TRY_ENTER, TryCatch #0 {all -> 0x0031, blocks: (B:3:0x0001, B:14:0x002d, B:17:0x0035, B:19:0x0039, B:37:0x009c, B:39:0x00a3, B:49:0x00b7, B:50:0x00ba, B:52:0x00be, B:54:0x00c4, B:55:0x00c7, B:57:0x00cb, B:58:0x00ce, B:42:0x00a8, B:44:0x00ae), top: B:63:0x0001, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00be A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:3:0x0001, B:14:0x002d, B:17:0x0035, B:19:0x0039, B:37:0x009c, B:39:0x00a3, B:49:0x00b7, B:50:0x00ba, B:52:0x00be, B:54:0x00c4, B:55:0x00c7, B:57:0x00cb, B:58:0x00ce, B:42:0x00a8, B:44:0x00ae), top: B:63:0x0001, inners: #1 }] */
    public final synchronized List<C1430y> a(int i3) {
        String strConcat;
        Throwable th;
        Cursor cursor;
        try {
            SQLiteDatabase writableDatabase = c.getWritableDatabase();
            if (writableDatabase != null) {
                if (i3 >= 0) {
                    try {
                        strConcat = "_tp = ".concat(String.valueOf(i3));
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = null;
                        try {
                            if (!al.a(th)) {
                                th.printStackTrace();
                            }
                            if (cursor != null) {
                                cursor.close();
                            }
                            if (f26765a) {
                                writableDatabase.close();
                            }
                            return null;
                        } catch (Throwable th3) {
                            if (cursor != null) {
                                cursor.close();
                            }
                            if (f26765a) {
                                writableDatabase.close();
                                throw th3;
                            }
                            throw th3;
                        }
                    }
                } else {
                    strConcat = null;
                }
                Cursor cursorQuery = writableDatabase.query("t_lr", null, strConcat, null, null, null, null);
                if (cursorQuery == null) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    if (f26765a) {
                        writableDatabase.close();
                    }
                    return null;
                }
                try {
                    StringBuilder sb2 = new StringBuilder();
                    ArrayList arrayList = new ArrayList();
                    while (cursorQuery.moveToNext()) {
                        C1430y c1430yA = a(cursorQuery);
                        if (c1430yA != null) {
                            arrayList.add(c1430yA);
                        } else {
                            try {
                                long j = cursorQuery.getLong(cursorQuery.getColumnIndex(com.quick.qt.analytics.pro.bd.f24126d));
                                sb2.append(" or _id = ");
                                sb2.append(j);
                            } catch (Throwable unused) {
                                al.d("[Database] unknown id.", new Object[0]);
                            }
                        }
                    }
                    String string = sb2.toString();
                    if (string.length() > 0) {
                        al.d("[Database] deleted %s illegal data %d", "t_lr", Integer.valueOf(writableDatabase.delete("t_lr", string.substring(4), null)));
                    }
                    cursorQuery.close();
                    if (f26765a) {
                        writableDatabase.close();
                    }
                    return arrayList;
                } catch (Throwable th4) {
                    cursor = cursorQuery;
                    th = th4;
                    if (!al.a(th)) {
                        th.printStackTrace();
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (f26765a) {
                        writableDatabase.close();
                    }
                    return null;
                }
            }
            return null;
        } catch (Throwable th5) {
            throw th5;
        }
    }

    public final synchronized void a(List<C1430y> list) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    SQLiteDatabase writableDatabase = c.getWritableDatabase();
                    if (writableDatabase != null) {
                        StringBuilder sb2 = new StringBuilder();
                        for (C1430y c1430y : list) {
                            sb2.append(" or _id = ");
                            sb2.append(c1430y.f26770a);
                        }
                        String string = sb2.toString();
                        if (string.length() > 0) {
                            string = string.substring(4);
                        }
                        sb2.setLength(0);
                        try {
                            al.c("[Database] deleted %s data %d", "t_lr", Integer.valueOf(writableDatabase.delete("t_lr", string, null)));
                            if (f26765a) {
                                writableDatabase.close();
                            }
                        } catch (Throwable th) {
                            try {
                                if (!al.a(th)) {
                                    th.printStackTrace();
                                }
                                if (f26765a) {
                                }
                            } finally {
                                if (f26765a) {
                                    writableDatabase.close();
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static C1430y a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            C1430y c1430y = new C1430y();
            c1430y.f26770a = cursor.getLong(cursor.getColumnIndex(com.quick.qt.analytics.pro.bd.f24126d));
            c1430y.f26771b = cursor.getInt(cursor.getColumnIndex(com.quick.qt.analytics.pro.bd.f24127e));
            c1430y.c = cursor.getString(cursor.getColumnIndex("_pc"));
            c1430y.f26772d = cursor.getString(cursor.getColumnIndex("_th"));
            c1430y.f26773e = cursor.getLong(cursor.getColumnIndex("_tm"));
            c1430y.f26775g = cursor.getBlob(cursor.getColumnIndex("_dt"));
            return c1430y;
        } catch (Throwable th) {
            if (!al.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean a(int i3, String str, InterfaceC1427v interfaceC1427v) {
        boolean z10;
        String strConcat;
        z10 = false;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            SQLiteDatabase writableDatabase = c.getWritableDatabase();
            if (writableDatabase != null) {
                try {
                    if (ap.b(str)) {
                        strConcat = "_id = ".concat(String.valueOf(i3));
                    } else {
                        strConcat = "_id = " + i3 + " and _tp = \"" + str + "\"";
                    }
                    int iDelete = writableDatabase.delete("t_pf", strConcat, null);
                    al.c("[Database] deleted %s data %d", "t_pf", Integer.valueOf(iDelete));
                    if (iDelete > 0) {
                        z10 = true;
                    }
                } catch (Throwable th) {
                    th = th;
                    sQLiteDatabase = writableDatabase;
                    try {
                        if (!al.a(th)) {
                            th.printStackTrace();
                        }
                        if (f26765a && sQLiteDatabase != null) {
                            sQLiteDatabase.close();
                        }
                    } catch (Throwable th2) {
                        if (f26765a && sQLiteDatabase != null) {
                            sQLiteDatabase.close();
                        }
                        throw th2;
                    }
                }
            }
            if (f26765a && writableDatabase != null) {
                writableDatabase.close();
            }
        } catch (Throwable th3) {
            th = th3;
        }
        return z10;
    }
}
