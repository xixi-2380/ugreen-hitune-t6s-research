package com.baidu.mshield.rp.b;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Base64;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.baidu.mshield.ac.F;
import com.quick.qt.analytics.pro.az;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f18395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0102a f18396b;
    public SQLiteDatabase c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f18397d;

    public a(Context context) {
        this.f18397d = context;
        this.f18396b = new C0102a(this, context);
        com.baidu.mshield.sharedpreferences.a.a(context);
        d();
    }

    public static synchronized a a(Context context) {
        try {
            if (f18395a == null) {
                f18395a = new a(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f18395a;
    }

    public boolean b(String str) {
        boolean z10 = true;
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.c.query(az.aF, null, "b=?", new String[]{str}, null, null, null);
                if (cursorQuery != null && cursorQuery.getCount() > 0) {
                    z10 = false;
                }
                if (cursorQuery == null) {
                    return z10;
                }
                cursorQuery.close();
                return z10;
            } catch (Throwable th) {
                com.baidu.mshield.utility.a.a(th);
                return true;
            }
        } catch (Throwable th2) {
            try {
                com.baidu.mshield.utility.a.a(th2);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return true;
            } catch (Throwable th3) {
                if (cursorQuery == null) {
                    throw th3;
                }
                try {
                    cursorQuery.close();
                    throw th3;
                } catch (Throwable th4) {
                    com.baidu.mshield.utility.a.a(th4);
                    throw th3;
                }
            }
        }
    }

    public int c() {
        com.baidu.mshield.sharedpreferences.a aVarA = com.baidu.mshield.sharedpreferences.a.a(this.f18397d);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            return this.c.delete("r", "(d <= ? or (d < (" + jCurrentTimeMillis + "-f*3600000) and f!= 0)) and b != '1001001'and i != 5 ", new String[]{String.valueOf(jCurrentTimeMillis - ((long) (aVarA.y() * 86400000)))});
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return -1;
        }
    }

    public final void d() {
        try {
            this.c = this.f18396b.getWritableDatabase();
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
    }

    public List<com.baidu.mshield.rp.c.a> a() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.c.query("r", null, "i=5", null, null, null, "d desc", "100");
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        com.baidu.mshield.rp.c.a aVar = new com.baidu.mshield.rp.c.a();
                        aVar.f18398a = cursorQuery.getInt(cursorQuery.getColumnIndex(az.av));
                        aVar.f18399b = cursorQuery.getString(cursorQuery.getColumnIndex("b"));
                        aVar.c = cursorQuery.getInt(cursorQuery.getColumnIndex(az.aF));
                        aVar.f18401e = cursorQuery.getLong(cursorQuery.getColumnIndex(LinkFormat.DOMAIN));
                        aVar.f18402f = cursorQuery.getInt(cursorQuery.getColumnIndex("g"));
                        aVar.f18403g = cursorQuery.getInt(cursorQuery.getColumnIndex("e"));
                        aVar.f18404h = cursorQuery.getInt(cursorQuery.getColumnIndex("f"));
                        aVar.f18405i = cursorQuery.getInt(cursorQuery.getColumnIndex(az.aC));
                        aVar.j = cursorQuery.getString(cursorQuery.getColumnIndex("j"));
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex(LinkFormat.HOST));
                        try {
                            string = new String(F.getInstance().ad(Base64.decode(string, 0), "xVOTuxgN3lkRN2v4".getBytes("utf-8")));
                        } catch (Exception e10) {
                            com.baidu.mshield.utility.a.a(e10);
                        }
                        aVar.f18400d = string;
                        arrayList.add(aVar);
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th) {
                try {
                    com.baidu.mshield.utility.a.a(th);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } catch (Throwable th2) {
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                            throw th2;
                        } catch (Throwable th3) {
                            com.baidu.mshield.utility.a.a(th3);
                            throw th2;
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th4) {
            com.baidu.mshield.utility.a.a(th4);
        }
        return arrayList;
    }

    public List<com.baidu.mshield.rp.c.a> b(int i3) {
        String str;
        Cursor cursor;
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.baidu.mshield.sharedpreferences.a aVarA = com.baidu.mshield.sharedpreferences.a.a(this.f18397d);
            int iX = aVarA.x() * 3600000;
            if (i3 == 2) {
                str = "(d <= (" + jCurrentTimeMillis + "-e*3600000) or e=0 )";
            } else {
                str = "(d <= (" + jCurrentTimeMillis + "-e*3600000) or e=0 ) and (g!=2 or d<=" + (jCurrentTimeMillis - ((long) iX)) + ")";
            }
            String str2 = str;
            try {
                try {
                    if (i3 == 2) {
                        cursorQuery = this.c.query("r", null, str2, null, null, null, "d desc", Integer.toString(100));
                    } else {
                        cursorQuery = this.c.query("r", null, str2, null, null, null, "d desc", Integer.toString(aVarA.z()));
                    }
                    cursor = cursorQuery;
                    if (cursor != null) {
                        while (cursor.moveToNext()) {
                            try {
                                com.baidu.mshield.rp.c.a aVar = new com.baidu.mshield.rp.c.a();
                                aVar.f18398a = cursor.getInt(cursor.getColumnIndex(az.av));
                                aVar.f18399b = cursor.getString(cursor.getColumnIndex("b"));
                                aVar.c = cursor.getInt(cursor.getColumnIndex(az.aF));
                                aVar.f18401e = cursor.getLong(cursor.getColumnIndex(LinkFormat.DOMAIN));
                                aVar.f18402f = cursor.getInt(cursor.getColumnIndex("g"));
                                aVar.f18403g = cursor.getInt(cursor.getColumnIndex("e"));
                                aVar.f18404h = cursor.getInt(cursor.getColumnIndex("f"));
                                aVar.f18405i = cursor.getInt(cursor.getColumnIndex(az.aC));
                                aVar.j = cursor.getString(cursor.getColumnIndex("j"));
                                String string = cursor.getString(cursor.getColumnIndex(LinkFormat.HOST));
                                try {
                                    string = new String(F.getInstance().ad(Base64.decode(string, 0), "xVOTuxgN3lkRN2v4".getBytes("utf-8")));
                                } catch (Exception e10) {
                                    com.baidu.mshield.utility.a.a(e10);
                                }
                                aVar.f18400d = string;
                                arrayList.add(aVar);
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    com.baidu.mshield.utility.a.a(th);
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    return arrayList;
                                } catch (Throwable th2) {
                                    if (cursor != null) {
                                        try {
                                            cursor.close();
                                            throw th2;
                                        } catch (Throwable th3) {
                                            com.baidu.mshield.utility.a.a(th3);
                                            throw th2;
                                        }
                                    }
                                    throw th2;
                                    return arrayList;
                                }
                            }
                        }
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                } catch (Throwable th4) {
                    com.baidu.mshield.utility.a.a(th4);
                }
            } catch (Throwable th5) {
                th = th5;
                cursor = null;
            }
        } catch (Throwable th6) {
            com.baidu.mshield.utility.a.a(th6);
        }
        return arrayList;
    }

    public long a(com.baidu.mshield.rp.c.a aVar) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("b", aVar.f18399b);
            contentValues.put(az.aF, Integer.valueOf(aVar.c));
            contentValues.put(LinkFormat.DOMAIN, Long.valueOf(aVar.f18401e));
            contentValues.put("e", Integer.valueOf(aVar.f18403g));
            contentValues.put("g", Integer.valueOf(aVar.f18402f));
            contentValues.put("f", Integer.valueOf(aVar.f18404h));
            contentValues.put(az.aC, Integer.valueOf(aVar.f18405i));
            contentValues.put("j", aVar.j);
            String strEncodeToString = aVar.f18400d;
            try {
                strEncodeToString = Base64.encodeToString(F.getInstance().ae(strEncodeToString.getBytes(), "xVOTuxgN3lkRN2v4".getBytes("utf-8")), 0);
            } catch (Exception e10) {
                com.baidu.mshield.utility.a.a(e10);
            }
            contentValues.put(LinkFormat.HOST, strEncodeToString);
            try {
                return this.c.insert("r", null, contentValues);
            } catch (Throwable th) {
                com.baidu.mshield.utility.a.a(th);
                return -1L;
            }
        } catch (Throwable th2) {
            com.baidu.mshield.utility.a.a(th2);
        }
    }

    public long a(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("b", str);
        try {
            return this.c.insert(az.aF, null, contentValues);
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return -1L;
        }
    }

    public int b() {
        Cursor cursorQuery = null;
        int count = 0;
        try {
            try {
                cursorQuery = this.c.query("r", null, null, null, null, null, null, null);
                if (cursorQuery != null) {
                    count = cursorQuery.getCount();
                }
                if (cursorQuery == null) {
                    return count;
                }
                cursorQuery.close();
                return count;
            } catch (Throwable th) {
                com.baidu.mshield.utility.a.a(th);
                return count;
            }
        } catch (Throwable th2) {
            try {
                com.baidu.mshield.utility.a.a(th2);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return count;
            } catch (Throwable th3) {
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                        throw th3;
                    } catch (Throwable th4) {
                        com.baidu.mshield.utility.a.a(th4);
                        throw th3;
                    }
                }
                throw th3;
            }
        }
    }

    public int a(int i3) {
        try {
            return this.c.delete("r", "a=?", new String[]{i3 + ""});
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return -1;
        }
    }

    public int a(List<Integer> list) {
        int iA = -1;
        try {
            this.c.beginTransaction();
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                iA = a(it.next().intValue());
                if (iA <= 0) {
                    com.baidu.mshield.rp.e.a.f18409a = System.currentTimeMillis();
                }
            }
            this.c.setTransactionSuccessful();
            try {
                this.c.endTransaction();
            } catch (Throwable th) {
                com.baidu.mshield.utility.a.a(th);
                com.baidu.mshield.rp.e.a.f18409a = System.currentTimeMillis();
            }
        } catch (Throwable th2) {
            try {
                com.baidu.mshield.utility.a.a(th2);
                com.baidu.mshield.rp.e.a.f18409a = System.currentTimeMillis();
            } finally {
                try {
                    this.c.endTransaction();
                } catch (Throwable th3) {
                    com.baidu.mshield.utility.a.a(th3);
                    com.baidu.mshield.rp.e.a.f18409a = System.currentTimeMillis();
                }
            }
        }
        return iA;
    }

    public List<com.baidu.mshield.rp.c.a> a(boolean z10, int i3) {
        String str;
        Cursor cursor;
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z10) {
                str = "(d < (" + jCurrentTimeMillis + "-f*3600000) and f!= 0)";
            } else {
                str = "d<=" + (jCurrentTimeMillis - 259200000);
            }
            String str2 = str;
            try {
                try {
                    if (i3 == 2) {
                        cursorQuery = this.c.query("r", null, str2, null, null, null, "d desc", "100");
                    } else {
                        int iZ = com.baidu.mshield.sharedpreferences.a.a(this.f18397d).z();
                        com.baidu.mshield.b.c.a.b("sj-trigger report 3g limit" + Integer.toString(iZ));
                        cursorQuery = this.c.query("r", null, str2, null, null, null, "d desc", Integer.toString(iZ));
                    }
                    cursor = cursorQuery;
                    if (cursor != null) {
                        while (cursor.moveToNext()) {
                            try {
                                com.baidu.mshield.rp.c.a aVar = new com.baidu.mshield.rp.c.a();
                                aVar.f18398a = cursor.getInt(cursor.getColumnIndex(az.av));
                                aVar.f18399b = cursor.getString(cursor.getColumnIndex("b"));
                                aVar.c = cursor.getInt(cursor.getColumnIndex(az.aF));
                                aVar.f18401e = cursor.getLong(cursor.getColumnIndex(LinkFormat.DOMAIN));
                                aVar.f18402f = cursor.getInt(cursor.getColumnIndex("g"));
                                aVar.f18403g = cursor.getInt(cursor.getColumnIndex("e"));
                                aVar.f18404h = cursor.getInt(cursor.getColumnIndex("f"));
                                aVar.f18405i = cursor.getInt(cursor.getColumnIndex(az.aC));
                                aVar.j = cursor.getString(cursor.getColumnIndex("j"));
                                String string = cursor.getString(cursor.getColumnIndex(LinkFormat.HOST));
                                try {
                                    string = new String(F.getInstance().ad(Base64.decode(string, 0), "xVOTuxgN3lkRN2v4".getBytes("utf-8")));
                                } catch (Exception e10) {
                                    com.baidu.mshield.utility.a.a(e10);
                                }
                                aVar.f18400d = string;
                                arrayList.add(aVar);
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    com.baidu.mshield.utility.a.a(th);
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    return arrayList;
                                } catch (Throwable th2) {
                                    if (cursor != null) {
                                        try {
                                            cursor.close();
                                            throw th2;
                                        } catch (Throwable th3) {
                                            com.baidu.mshield.utility.a.a(th3);
                                            throw th2;
                                        }
                                    }
                                    throw th2;
                                    return arrayList;
                                }
                            }
                        }
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                } catch (Throwable th4) {
                    com.baidu.mshield.utility.a.a(th4);
                }
            } catch (Throwable th5) {
                th = th5;
                cursor = null;
            }
        } catch (Throwable th6) {
            com.baidu.mshield.utility.a.a(th6);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: com.baidu.mshield.rp.b.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class C0102a extends SQLiteOpenHelper {
        public C0102a(a aVar, Context context) {
            super(context, "msre.db", (SQLiteDatabase.CursorFactory) null, 1);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL("create table if not exists r(a integer primary key autoincrement, b text, c integer, e integer,f integer,h text, g integer, i integer, j text, d long);");
            sQLiteDatabase.execSQL("create table if not exists c(a integer primary key autoincrement, b text); ");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i10) {
        }
    }
}
