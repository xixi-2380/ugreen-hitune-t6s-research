package com.baidu.location.developerextra;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.b.x;
import com.baidu.location.e.o;
import com.yalantis.ucrop.view.CropImageView;
import java.io.File;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static a c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Object f16733b = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f16734d = o.g() + "/gal.db";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Lock f16735f = new ReentrantLock();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SQLiteDatabase f16737e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f16738g = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    C0090a f16736a = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map<String, Integer> f16739h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f16740i = null;
    private int j = -1;
    private String k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private double f16741l = Double.MAX_VALUE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private double f16742m = Double.MAX_VALUE;

    /* JADX INFO: renamed from: com.baidu.location.developerextra.a$a, reason: collision with other inner class name */
    public class C0090a extends com.baidu.location.e.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f16743a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f16744b;
        int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f16745d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        double f16746e;

        public C0090a() {
            this.k = new HashMap();
        }

        public void a(double d10, double d11, double d12) {
            if (a.this.f16738g) {
                return;
            }
            double[] dArrCoorEncrypt = Jni.coorEncrypt(d10, d11, "gcj2wgs");
            this.f16743a = (int) Math.floor(dArrCoorEncrypt[0] * 100.0d);
            this.f16744b = (int) Math.floor(dArrCoorEncrypt[1] * 100.0d);
            this.c = (int) Math.floor(d10 * 100.0d);
            this.f16745d = (int) Math.floor(d11 * 100.0d);
            this.f16746e = d12;
            a.this.f16738g = true;
            if (o.b()) {
                return;
            }
            ExecutorService executorServiceC = x.a().c();
            if (executorServiceC != null) {
                a(executorServiceC, "https://loc.map.baidu.com/gpsz");
            } else {
                e("https://loc.map.baidu.com/gpsz");
            }
        }

        @Override // com.baidu.location.e.g
        public void b() {
            Map<String, Object> map;
            String str;
            this.f16842h = "https://loc.map.baidu.com/gpsz";
            String str2 = String.format(Locale.CHINESE, "&is_vdr=1&x=%d&y=%d%s", Integer.valueOf(this.f16743a), Integer.valueOf(this.f16744b), com.baidu.location.e.b.a().c());
            String strEncode = Jni.encode(str2);
            if (strEncode.contains("err!")) {
                try {
                    strEncode = new String(Base64.encode(str2.getBytes(), 0), "UTF-8");
                } catch (Exception unused) {
                    strEncode = "err2!";
                }
                map = this.k;
                str = "gpszb";
            } else {
                map = this.k;
                str = "gpsz";
            }
            map.put(str, strEncode);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x0151  */
        /* JADX WARN: Code duplicated, block: B:39:0x015a A[Catch: Exception -> 0x021b, TryCatch #1 {Exception -> 0x021b, blocks: (B:10:0x003d, B:12:0x0047, B:14:0x005e, B:18:0x0077, B:21:0x0094, B:29:0x00dd, B:22:0x009f, B:24:0x00a9, B:25:0x00b8, B:27:0x00c7, B:28:0x00d7, B:37:0x0154, B:39:0x015a, B:41:0x0164, B:43:0x0177, B:47:0x018d, B:51:0x01a0, B:52:0x01a4, B:54:0x01b2, B:53:0x01a8), top: B:77:0x003d }] */
        /* JADX WARN: Code duplicated, block: B:41:0x0164 A[Catch: Exception -> 0x021b, TryCatch #1 {Exception -> 0x021b, blocks: (B:10:0x003d, B:12:0x0047, B:14:0x005e, B:18:0x0077, B:21:0x0094, B:29:0x00dd, B:22:0x009f, B:24:0x00a9, B:25:0x00b8, B:27:0x00c7, B:28:0x00d7, B:37:0x0154, B:39:0x015a, B:41:0x0164, B:43:0x0177, B:47:0x018d, B:51:0x01a0, B:52:0x01a4, B:54:0x01b2, B:53:0x01a8), top: B:77:0x003d }] */
        /* JADX WARN: Code duplicated, block: B:43:0x0177 A[Catch: Exception -> 0x021b, TryCatch #1 {Exception -> 0x021b, blocks: (B:10:0x003d, B:12:0x0047, B:14:0x005e, B:18:0x0077, B:21:0x0094, B:29:0x00dd, B:22:0x009f, B:24:0x00a9, B:25:0x00b8, B:27:0x00c7, B:28:0x00d7, B:37:0x0154, B:39:0x015a, B:41:0x0164, B:43:0x0177, B:47:0x018d, B:51:0x01a0, B:52:0x01a4, B:54:0x01b2, B:53:0x01a8), top: B:77:0x003d }] */
        /* JADX WARN: Code duplicated, block: B:45:0x0189  */
        /* JADX WARN: Code duplicated, block: B:47:0x018d A[Catch: Exception -> 0x021b, TRY_LEAVE, TryCatch #1 {Exception -> 0x021b, blocks: (B:10:0x003d, B:12:0x0047, B:14:0x005e, B:18:0x0077, B:21:0x0094, B:29:0x00dd, B:22:0x009f, B:24:0x00a9, B:25:0x00b8, B:27:0x00c7, B:28:0x00d7, B:37:0x0154, B:39:0x015a, B:41:0x0164, B:43:0x0177, B:47:0x018d, B:51:0x01a0, B:52:0x01a4, B:54:0x01b2, B:53:0x01a8), top: B:77:0x003d }] */
        /* JADX WARN: Code duplicated, block: B:50:0x019f  */
        /* JADX WARN: Code duplicated, block: B:53:0x01a8 A[Catch: Exception -> 0x021b, TryCatch #1 {Exception -> 0x021b, blocks: (B:10:0x003d, B:12:0x0047, B:14:0x005e, B:18:0x0077, B:21:0x0094, B:29:0x00dd, B:22:0x009f, B:24:0x00a9, B:25:0x00b8, B:27:0x00c7, B:28:0x00d7, B:37:0x0154, B:39:0x015a, B:41:0x0164, B:43:0x0177, B:47:0x018d, B:51:0x01a0, B:52:0x01a4, B:54:0x01b2, B:53:0x01a8), top: B:77:0x003d }] */
        /* JADX WARN: Code duplicated, block: B:59:0x01ed A[Catch: Exception -> 0x0201, TRY_LEAVE, TryCatch #4 {Exception -> 0x0201, blocks: (B:57:0x01e7, B:59:0x01ed), top: B:83:0x01e7 }] */
        /* JADX WARN: Code duplicated, block: B:88:0x0201 A[SYNTHETIC] */
        @Override // com.baidu.location.e.g
        public void a(boolean z10) {
            boolean z11;
            String str;
            int i3;
            String str2;
            String string;
            String[] strArrSplit;
            int length;
            int iSqrt;
            int i10;
            int i11;
            int i12;
            int i13;
            ContentValues contentValues;
            int i14;
            Integer numValueOf;
            String str3;
            String[] strArr;
            int i15;
            String str4;
            String str5 = "locStateData";
            String str6 = ":";
            Double dValueOf = Double.valueOf(10000.0d);
            if (!z10 || this.j == null) {
                z11 = false;
            } else {
                a.f16735f.lock();
                try {
                    JSONObject jSONObject = new JSONObject(this.j);
                    z11 = false;
                    if (jSONObject.has("height")) {
                        try {
                            String string2 = jSONObject.getString("height");
                            if (string2.contains(",")) {
                                String[] strArrSplit2 = string2.trim().split(",");
                                int length2 = strArrSplit2.length;
                                int iSqrt2 = (int) Math.sqrt(length2);
                                if (iSqrt2 * iSqrt2 == length2) {
                                    int i16 = iSqrt2 - 1;
                                    int i17 = this.c - (i16 / 2);
                                    int i18 = 2;
                                    int i19 = this.f16745d - (i16 / 2);
                                    int i20 = 0;
                                    while (i20 < iSqrt2) {
                                        int i21 = i17;
                                        int i22 = 0;
                                        while (i22 < iSqrt2) {
                                            int i23 = iSqrt2;
                                            ContentValues contentValues2 = new ContentValues();
                                            int i24 = (i20 * i23) + i22;
                                            int i25 = i22;
                                            String[] strArr2 = strArrSplit2;
                                            if (strArrSplit2[i24].contains("E")) {
                                                contentValues2.put("aldata", dValueOf);
                                                contentValues2.put("sigma", dValueOf);
                                                str2 = str6;
                                                i3 = i20;
                                            } else {
                                                i3 = i20;
                                                if (strArr2[i24].contains(str6)) {
                                                    String[] strArrSplit3 = strArr2[i24].split(str6);
                                                    str2 = str6;
                                                    if (strArrSplit3.length == i18) {
                                                        contentValues2.put("aldata", Double.valueOf(strArrSplit3[0]));
                                                        contentValues2.put("sigma", strArrSplit3[1]);
                                                    } else {
                                                        contentValues2.put("aldata", dValueOf);
                                                        contentValues2.put("sigma", dValueOf);
                                                    }
                                                } else {
                                                    contentValues2.put("aldata", Double.valueOf(strArr2[i24]));
                                                    contentValues2.put("sigma", dValueOf);
                                                    str2 = str6;
                                                }
                                            }
                                            contentValues2.put("tt", Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
                                            String str7 = String.format(Locale.CHINESE, "%d,%d", Integer.valueOf(i21 + i25), Integer.valueOf(i19 + i3));
                                            try {
                                                if (a.this.f16737e.update("galdata_new", contentValues2, "id = \"" + str7 + "\"", null) <= 0) {
                                                    contentValues2.put("id", str7);
                                                    a.this.f16737e.insert("galdata_new", null, contentValues2);
                                                }
                                            } catch (Exception unused) {
                                            }
                                            i22 = i25 + 1;
                                            iSqrt2 = i23;
                                            str6 = str2;
                                            i20 = i3;
                                            strArrSplit2 = strArr2;
                                            i18 = 2;
                                        }
                                        i20++;
                                        i17 = i21;
                                        i18 = 2;
                                    }
                                }
                                str = "info";
                            } else {
                                str = "info";
                            }
                            if (jSONObject.has(str)) {
                                string = jSONObject.getString(str);
                                if (string.contains(",")) {
                                    strArrSplit = string.trim().split(",");
                                    length = strArrSplit.length;
                                    iSqrt = (int) Math.sqrt(length);
                                    if (iSqrt * iSqrt == length) {
                                        int i26 = iSqrt - 1;
                                        i10 = this.c - (i26 / 2);
                                        i11 = this.f16745d - (i26 / 2);
                                        i12 = 0;
                                        while (i12 < iSqrt) {
                                            i13 = 0;
                                            while (i13 < iSqrt) {
                                                contentValues = new ContentValues();
                                                i14 = (i12 * iSqrt) + i13;
                                                if (strArrSplit[i14].contains("E")) {
                                                    numValueOf = -1;
                                                } else {
                                                    numValueOf = Integer.valueOf(strArrSplit[i14]);
                                                    numValueOf.intValue();
                                                }
                                                contentValues.put("state", numValueOf);
                                                str3 = String.format(Locale.CHINESE, "%d,%d", Integer.valueOf(i10 + i13), Integer.valueOf(i11 + i12));
                                                try {
                                                    strArr = strArrSplit;
                                                    i15 = i10;
                                                    str4 = str5;
                                                    try {
                                                        if (a.this.f16737e.update(str4, contentValues, "id = \"" + str3 + "\"", null) <= 0) {
                                                            contentValues.put("id", str3);
                                                            a.this.f16737e.insert(str4, null, contentValues);
                                                        }
                                                    } catch (Exception unused2) {
                                                    }
                                                } catch (Exception unused3) {
                                                    strArr = strArrSplit;
                                                    i15 = i10;
                                                    str4 = str5;
                                                }
                                                i13++;
                                                i10 = i15;
                                                str5 = str4;
                                                strArrSplit = strArr;
                                            }
                                            i12++;
                                            i10 = i10;
                                            strArrSplit = strArrSplit;
                                        }
                                    }
                                }
                            }
                        } catch (Exception unused4) {
                        }
                        a.f16735f.unlock();
                    } else {
                        str = "info";
                        if (jSONObject.has(str)) {
                            string = jSONObject.getString(str);
                            if (string.contains(",")) {
                                strArrSplit = string.trim().split(",");
                                length = strArrSplit.length;
                                iSqrt = (int) Math.sqrt(length);
                                if (iSqrt * iSqrt == length) {
                                    int i27 = iSqrt - 1;
                                    i10 = this.c - (i27 / 2);
                                    i11 = this.f16745d - (i27 / 2);
                                    i12 = 0;
                                    while (i12 < iSqrt) {
                                        i13 = 0;
                                        while (i13 < iSqrt) {
                                            contentValues = new ContentValues();
                                            i14 = (i12 * iSqrt) + i13;
                                            if (strArrSplit[i14].contains("E")) {
                                                numValueOf = -1;
                                            } else {
                                                numValueOf = Integer.valueOf(strArrSplit[i14]);
                                                numValueOf.intValue();
                                            }
                                            contentValues.put("state", numValueOf);
                                            str3 = String.format(Locale.CHINESE, "%d,%d", Integer.valueOf(i10 + i13), Integer.valueOf(i11 + i12));
                                            strArr = strArrSplit;
                                            i15 = i10;
                                            str4 = str5;
                                            if (a.this.f16737e.update(str4, contentValues, "id = \"" + str3 + "\"", null) <= 0) {
                                                contentValues.put("id", str3);
                                                a.this.f16737e.insert(str4, null, contentValues);
                                            }
                                            i13++;
                                            i10 = i15;
                                            str5 = str4;
                                            strArrSplit = strArr;
                                        }
                                        i12++;
                                        i10 = i10;
                                        strArrSplit = strArrSplit;
                                    }
                                }
                            }
                        }
                        a.f16735f.unlock();
                    }
                } catch (Exception unused5) {
                    z11 = false;
                }
            }
            Map<String, Object> map = this.k;
            if (map != null) {
                map.clear();
            }
            a.this.f16738g = z11;
        }
    }

    public int a(BDLocation bDLocation) {
        float radius;
        double altitude;
        if (bDLocation != null) {
            radius = bDLocation.getRadius();
            altitude = bDLocation.getAltitude();
        } else {
            radius = 0.0f;
            altitude = 0.0d;
        }
        if (this.f16737e != null && radius > CropImageView.DEFAULT_ASPECT_RATIO && altitude > 0.0d && bDLocation != null) {
            double d10 = a(bDLocation.getLongitude(), bDLocation.getLatitude())[0];
            if (d10 != Double.MAX_VALUE) {
                double gpsSwiftRadius = Jni.getGpsSwiftRadius(radius, altitude, d10);
                if (gpsSwiftRadius > 50.0d) {
                    return 3;
                }
                return gpsSwiftRadius > 20.0d ? 2 : 1;
            }
        }
        return 0;
    }

    public void b() {
        try {
            File file = new File(f16734d);
            if (!file.exists()) {
                file.createNewFile();
            }
            if (file.exists()) {
                SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file, (SQLiteDatabase.CursorFactory) null);
                this.f16737e = sQLiteDatabaseOpenOrCreateDatabase;
                Cursor cursorRawQuery = sQLiteDatabaseOpenOrCreateDatabase.rawQuery("SELECT count(*) FROM sqlite_master WHERE type='table' AND name='galdata'", null);
                if (cursorRawQuery.moveToFirst()) {
                    if (cursorRawQuery.getInt(0) == 0) {
                        this.f16737e.execSQL("CREATE TABLE IF NOT EXISTS galdata_new(id CHAR(40) PRIMARY KEY,aldata DOUBLE, sigma DOUBLE,tt INT);");
                    } else {
                        this.f16737e.execSQL("DROP TABLE galdata");
                        this.f16737e.execSQL("CREATE TABLE galdata_new(id CHAR(40) PRIMARY KEY,aldata DOUBLE, sigma DOUBLE,tt INT);");
                    }
                    this.f16737e.execSQL("CREATE TABLE IF NOT EXISTS locStateData(id CHAR(40) PRIMARY KEY,state INT);");
                }
                this.f16737e.setVersion(1);
                cursorRawQuery.close();
            }
        } catch (Exception unused) {
            this.f16737e = null;
        }
    }

    public void c() {
        SQLiteDatabase sQLiteDatabase = this.f16737e;
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.close();
            } catch (Exception unused) {
            } finally {
                this.f16737e = null;
            }
        }
    }

    public static a a() {
        a aVar;
        synchronized (f16733b) {
            try {
                if (c == null) {
                    c = new a();
                }
                aVar = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    private void a(double d10, double d11, double d12) {
        if (this.f16736a == null) {
            this.f16736a = new C0090a();
        }
        this.f16736a.a(d10, d11, d12);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f7 A[Catch: all -> 0x00c2, Exception -> 0x00ed, TRY_LEAVE, TryCatch #1 {all -> 0x00c2, blocks: (B:16:0x007b, B:18:0x0081, B:19:0x0085, B:21:0x008a, B:29:0x009b, B:31:0x00a9, B:36:0x00be, B:41:0x00cc, B:52:0x00f3, B:54:0x00f7), top: B:87:0x007b }] */
    /* JADX WARN: Code duplicated, block: B:72:0x012e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0131  */
    /* JADX WARN: Code duplicated, block: B:76:0x0137  */
    /* JADX WARN: Code duplicated, block: B:77:0x013a  */
    /* JADX WARN: Code duplicated, block: B:90:0x011a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public double[] a(double d10, double d11) throws Throwable {
        double d12;
        double d13;
        double d14;
        double[] dArr = new double[2];
        char c10 = 1;
        double d15 = 10000.0d;
        double d16 = Double.MAX_VALUE;
        if (this.f16737e == null || d10 <= 0.1d || d11 <= 0.1d) {
            c10 = 1;
            d15 = 10000.0d;
            d12 = Double.MAX_VALUE;
        } else {
            String str = String.format(Locale.CHINESE, "%d,%d", Integer.valueOf((int) Math.floor(d10 * 100.0d)), Integer.valueOf((int) Math.floor(100.0d * d11)));
            String str2 = this.k;
            if (str2 == null || !str2.equals(str)) {
                f16735f.lock();
                Cursor cursor = null;
                try {
                    Cursor cursorRawQuery = this.f16737e.rawQuery("select * from galdata_new where id = \"" + str + "\";", null);
                    if (cursorRawQuery != null) {
                        try {
                            try {
                                if (cursorRawQuery.moveToFirst()) {
                                    double d17 = cursorRawQuery.getDouble(1);
                                    try {
                                        d13 = cursorRawQuery.getDouble(2);
                                        try {
                                            int i3 = cursorRawQuery.getInt(3);
                                            if (d17 == 10000.0d) {
                                                d17 = Double.MAX_VALUE;
                                            }
                                            d16 = d13 > 0.0d ? d13 : Double.MAX_VALUE;
                                            try {
                                                c10 = 1;
                                                d15 = 10000.0d;
                                                long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - ((long) i3);
                                                try {
                                                    if (this.f16738g || jCurrentTimeMillis <= 604800) {
                                                        d14 = d17;
                                                    } else {
                                                        d14 = d17;
                                                        try {
                                                            a(d10, d11, 9.401000022888184d);
                                                        } catch (Exception unused) {
                                                            d13 = d16;
                                                            cursor = cursorRawQuery;
                                                            d16 = d14;
                                                            if (cursor != null) {
                                                                try {
                                                                    cursor.close();
                                                                } catch (Exception unused2) {
                                                                }
                                                            }
                                                            d12 = d13;
                                                        }
                                                    }
                                                    this.k = str;
                                                    this.f16741l = d14;
                                                    this.f16742m = d16;
                                                    d12 = d16;
                                                    d16 = d14;
                                                } catch (Exception unused3) {
                                                    d14 = d17;
                                                    d13 = d16;
                                                    cursor = cursorRawQuery;
                                                    d16 = d14;
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                    d12 = d13;
                                                    f16735f.unlock();
                                                    if (d16 > d15) {
                                                        dArr[0] = d15;
                                                    } else {
                                                        dArr[0] = d16;
                                                    }
                                                    if (d12 > d15) {
                                                        dArr[c10] = d15;
                                                    } else {
                                                        dArr[c10] = d12;
                                                    }
                                                    return dArr;
                                                }
                                            } catch (Exception unused4) {
                                                c10 = 1;
                                                d15 = 10000.0d;
                                            }
                                        } catch (Exception unused5) {
                                            d16 = d17;
                                            cursor = cursorRawQuery;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            d12 = d13;
                                            f16735f.unlock();
                                            if (d16 > d15) {
                                                dArr[0] = d15;
                                            } else {
                                                dArr[0] = d16;
                                            }
                                            if (d12 > d15) {
                                                dArr[c10] = d15;
                                            } else {
                                                dArr[c10] = d12;
                                            }
                                            return dArr;
                                        }
                                    } catch (Exception unused6) {
                                        d13 = Double.MAX_VALUE;
                                    }
                                } else {
                                    c10 = 1;
                                    d15 = 10000.0d;
                                    try {
                                        if (!this.f16738g) {
                                            a(d10, d11, 9.401000022888184d);
                                        }
                                        d12 = Double.MAX_VALUE;
                                    } catch (Exception unused7) {
                                        d13 = Double.MAX_VALUE;
                                        cursor = cursorRawQuery;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        d12 = d13;
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                cursor = cursorRawQuery;
                                if (cursor != null) {
                                    try {
                                        cursor.close();
                                    } catch (Exception unused8) {
                                    }
                                }
                                throw th;
                            }
                        } catch (Exception unused9) {
                            c10 = 1;
                            d15 = 10000.0d;
                            d13 = Double.MAX_VALUE;
                            cursor = cursorRawQuery;
                            if (cursor != null) {
                                cursor.close();
                            }
                            d12 = d13;
                            f16735f.unlock();
                            if (d16 > d15) {
                                dArr[0] = d15;
                            } else {
                                dArr[0] = d16;
                            }
                            if (d12 > d15) {
                                dArr[c10] = d15;
                            } else {
                                dArr[c10] = d12;
                            }
                            return dArr;
                        }
                    } else {
                        c10 = 1;
                        d15 = 10000.0d;
                        if (!this.f16738g) {
                            a(d10, d11, 9.401000022888184d);
                        }
                        d12 = Double.MAX_VALUE;
                    }
                    if (cursorRawQuery != null) {
                        try {
                            cursorRawQuery.close();
                        } catch (Exception unused10) {
                        }
                    }
                } catch (Exception unused11) {
                    c10 = 1;
                    d15 = 10000.0d;
                    d13 = Double.MAX_VALUE;
                } catch (Throwable th2) {
                    th = th2;
                }
                f16735f.unlock();
            } else {
                d16 = this.f16741l;
                d12 = this.f16742m;
                c10 = 1;
                d15 = 10000.0d;
            }
        }
        if (d16 > d15) {
            dArr[0] = d15;
        } else {
            dArr[0] = d16;
        }
        if (d12 > d15) {
            dArr[c10] = d15;
        } else {
            dArr[c10] = d12;
        }
        return dArr;
    }
}
