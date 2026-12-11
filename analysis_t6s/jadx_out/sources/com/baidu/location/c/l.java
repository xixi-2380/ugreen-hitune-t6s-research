package com.baidu.location.c;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import com.aliyun.alink.linksdk.alcs.api.utils.AlcsConstUtils;
import com.baidu.location.Address;
import com.baidu.location.Jni;
import com.baidu.location.LocationClientOption;
import com.baidu.location.Poi;
import com.quick.qt.analytics.pro.az;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final double[] f16559b = {45.0d, 135.0d, 225.0d, 315.0d};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f16560a;
    private final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SQLiteDatabase f16561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f16562e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f16563f = -1;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private double f16564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private double f16565b;

        private a(double d10, double d11) {
            this.f16564a = d10;
            this.f16565b = d11;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f16566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f16567b;
        public static final b c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f16568d;
        private static final /* synthetic */ b[] j;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f16569e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f16570f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f16571g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final String f16572h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f16573i;

        static {
            m mVar = new m("AREA", 0, "RGCAREA", "area", "addrv", 0, 1000);
            f16566a = mVar;
            n nVar = new n("ROAD", 1, "RGCROAD", "road", "addrv", 1000, LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL);
            f16567b = nVar;
            o oVar = new o("SITE", 2, "RGCSITE", "site", "addrv", 100, 50000);
            c = oVar;
            p pVar = new p("POI", 3, "RGCPOI", "poi", "poiv", 1000, 5000);
            f16568d = pVar;
            j = new b[]{mVar, nVar, oVar, pVar};
        }

        private b(String str, int i3, String str2, String str3, String str4, int i10, int i11) {
            super(str, i3);
            this.f16570f = str2;
            this.f16571g = str3;
            this.f16572h = str4;
            this.f16569e = i10;
            this.f16573i = i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String a(int i3, double d10, double d11) {
            HashSet<String> hashSet = new HashSet();
            hashSet.add(l.b(i3, d10, d11));
            int i10 = this.f16569e;
            double d12 = ((double) i10) * 1.414d;
            boolean z10 = true;
            if (i10 > 0) {
                for (int i11 = 0; i11 < l.f16559b.length; i11++) {
                    double[] dArrB = l.b(d11, d10, d12, l.f16559b[i11]);
                    hashSet.add(l.b(i3, dArrB[1], dArrB[0]));
                }
            }
            StringBuffer stringBuffer = new StringBuffer();
            for (String str : hashSet) {
                if (z10) {
                    z10 = false;
                } else {
                    stringBuffer.append(StringUtil.COMMA);
                }
                stringBuffer.append("\"");
                stringBuffer.append(str);
                stringBuffer.append("\"");
            }
            return androidx.media3.common.d.i("SELECT * FROM ", this.f16570f, " WHERE gridkey IN (", stringBuffer.toString(), ");");
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) j.clone();
        }

        public abstract List<String> a(JSONObject jSONObject, String str, int i3);

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(StringBuffer stringBuffer, String str, String str2, int i3) {
            if (stringBuffer.length() > 0) {
                stringBuffer.append(",");
            }
            stringBuffer.append("(\"");
            stringBuffer.append(str);
            stringBuffer.append("\",\"");
            stringBuffer.append(str2);
            stringBuffer.append("\",");
            stringBuffer.append(i3);
            stringBuffer.append(",");
            stringBuffer.append(System.currentTimeMillis() / 86400000);
            stringBuffer.append(")");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String a(JSONObject jSONObject) {
            Iterator<String> itKeys = jSONObject.keys();
            StringBuffer stringBuffer = new StringBuffer();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (stringBuffer.length() != 0) {
                    stringBuffer.append(",");
                }
                stringBuffer.append("\"");
                stringBuffer.append(next);
                stringBuffer.append("\"");
            }
            Locale locale = Locale.US;
            return "DELETE FROM " + this.f16570f + " WHERE gridkey IN (" + ((Object) stringBuffer) + ")";
        }
    }

    public l(h hVar, SQLiteDatabase sQLiteDatabase, int i3) {
        this.f16560a = hVar;
        this.f16561d = sQLiteDatabase;
        this.c = i3;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            return;
        }
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS RGCAREA(gridkey VARCHAR(10) PRIMARY KEY, country VARCHAR(100),countrycode VARCHAR(100), province VARCHAR(100), city VARCHAR(100), citycode VARCHAR(100), district VARCHAR(100), timestamp INTEGER, version VARCHAR(50))");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS RGCROAD(_id INTEGER PRIMARY KEY AUTOINCREMENT, gridkey VARCHAR(10), street VARCHAR(100), x1 DOUBLE, y1 DOUBLE, x2 DOUBLE, y2 DOUBLE)");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS RGCSITE(_id INTEGER PRIMARY KEY AUTOINCREMENT, gridkey VARCHAR(10), street VARCHAR(100), streetnumber VARCHAR(100), x DOUBLE, y DOUBLE)");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS RGCPOI(pid VARCHAR(50) PRIMARY KEY , gridkey VARCHAR(10), name VARCHAR(100), type VARCHAR(50), x DOUBLE, y DOUBLE, rank INTEGER)");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS RGCUPDATE(gridkey VARCHAR(10), version VARCHAR(50), type INTEGER, timestamp INTEGER, PRIMARY KEY(gridkey, type))");
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private double a(double d10, double d11, double d12, double d13, double d14, double d15) {
        double d16 = d14 - d12;
        double d17 = d10 - d12;
        double d18 = d15 - d13;
        double d19 = d11 - d13;
        double d20 = (d18 * d19) + (d16 * d17);
        if (d20 <= 0.0d) {
            return Math.sqrt((d19 * d19) + (d17 * d17));
        }
        double d21 = (d18 * d18) + (d16 * d16);
        if (d20 >= d21) {
            double d22 = d10 - d14;
            double d23 = d11 - d15;
            return Math.sqrt((d23 * d23) + (d22 * d22));
        }
        double d24 = d20 / d21;
        double d25 = d10 - ((d16 * d24) + d12);
        double d26 = ((d18 * d24) + d13) - d11;
        return Math.sqrt((d26 * d26) + (d25 * d25));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(int i3, double d10, double d11) {
        double d12;
        a aVar;
        int i10 = i3 * 5;
        char[] cArr = new char[i3 + 1];
        a aVar2 = new a(90.0d, -90.0d);
        a aVar3 = new a(180.0d, -180.0d);
        int i11 = 1;
        int i12 = 1;
        boolean z10 = true;
        int i13 = 0;
        while (i12 <= i10) {
            if (z10) {
                d12 = d10;
                aVar = aVar3;
            } else {
                d12 = d11;
                aVar = aVar2;
            }
            double d13 = (aVar.f16565b + aVar.f16564a) / 2.0d;
            i13 <<= i11;
            int i14 = i11;
            if (((int) (d12 * 1000000.0d)) > ((int) (d13 * 1000000.0d))) {
                aVar.f16565b = d13;
                i13 |= 1;
            } else {
                aVar.f16564a = d13;
            }
            if (i12 % 5 == 0) {
                cArr[(i12 / 5) - 1] = "0123456789bcdefghjkmnpqrstuvwxyz".charAt(i13);
                i13 = 0;
            }
            z10 = !z10;
            i12++;
            i11 = i14;
        }
        cArr[i3] = 0;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i15 = 0; i15 < i3; i15++) {
            stringBuffer.append(cArr[i15]);
        }
        return stringBuffer.toString();
    }

    private double c(double d10, double d11, double d12, double d13) {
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

    private static int a(int i3, int i10) {
        double d10;
        int i11;
        if (100 > i10) {
            d10 = -0.1d;
            i11 = AlcsConstUtils.HEARTBEAT_DEFAULT_TIME;
        } else if (500 > i10) {
            d10 = -0.75d;
            i11 = 55500;
        } else {
            d10 = -0.5d;
            i11 = 0;
        }
        return ((int) ((d10 * ((double) i10)) + ((double) i11))) + i3;
    }

    public List<Poi> b(double d10, double d11) throws Throwable {
        Poi poi;
        l lVar = this;
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        Poi poi2 = null;
        Cursor cursor2 = null;
        try {
            Cursor cursorRawQuery = lVar.f16561d.rawQuery(b.f16568d.a(lVar.c, d10, d11), null);
            try {
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        poi = null;
                        int i3 = 0;
                        while (!cursorRawQuery.isAfterLast()) {
                            try {
                                String string = cursorRawQuery.getString(0);
                                String string2 = cursorRawQuery.getString(2);
                                double d12 = cursorRawQuery.getDouble(4);
                                double d13 = cursorRawQuery.getDouble(5);
                                int i10 = cursorRawQuery.getInt(6);
                                double dC = lVar.c(d11, d10, d13, d12);
                                if (dC < b.f16568d.f16569e) {
                                    Poi poi3 = new Poi(new String(Base64.decode(string.getBytes(), 0)), new String(Base64.decode(string2.getBytes(), 0)), 1.0d, "", "");
                                    int iA = a(i10, Math.round((float) dC));
                                    if (iA > i3) {
                                        i3 = iA;
                                        poi = poi3;
                                    }
                                }
                                cursorRawQuery.moveToNext();
                                lVar = this;
                            } catch (Exception unused) {
                                cursor2 = cursorRawQuery;
                                if (cursor2 != null) {
                                    try {
                                        cursor2.close();
                                    } catch (Exception unused2) {
                                    }
                                }
                                poi2 = poi;
                            }
                        }
                        poi2 = poi;
                    }
                    try {
                        cursorRawQuery.close();
                    } catch (Exception unused3) {
                    }
                } catch (Exception unused4) {
                    poi = null;
                }
            } catch (Throwable th) {
                th = th;
                cursor = cursorRawQuery;
                if (cursor != null) {
                    try {
                        cursor.close();
                    } catch (Exception unused5) {
                    }
                }
                throw th;
            }
        } catch (Exception unused6) {
            poi = null;
        } catch (Throwable th2) {
            th = th2;
        }
        if (poi2 != null) {
            arrayList.add(poi2);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:116:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:118:0x020c  */
    /* JADX WARN: Code duplicated, block: B:120:0x021c  */
    /* JADX WARN: Code duplicated, block: B:122:0x022c  */
    /* JADX WARN: Code duplicated, block: B:124:0x023c  */
    /* JADX WARN: Code duplicated, block: B:126:0x024c  */
    /* JADX WARN: Code duplicated, block: B:128:0x025c  */
    /* JADX WARN: Code duplicated, block: B:129:0x026a  */
    /* JADX WARN: Code duplicated, block: B:131:0x026e  */
    /* JADX WARN: Code duplicated, block: B:132:0x027c  */
    /* JADX WARN: Code duplicated, block: B:149:0x01f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c0 A[Catch: all -> 0x0142, Exception -> 0x0155, TRY_LEAVE, TryCatch #20 {all -> 0x0142, blocks: (B:40:0x00ba, B:42:0x00c0, B:44:0x00cc, B:46:0x00d2, B:48:0x00ea), top: B:172:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d2 A[Catch: all -> 0x0142, Exception -> 0x014b, TRY_LEAVE, TryCatch #20 {all -> 0x0142, blocks: (B:40:0x00ba, B:42:0x00c0, B:44:0x00cc, B:46:0x00d2, B:48:0x00ea), top: B:172:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:79:0x016f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0188 A[Catch: all -> 0x01cc, Exception -> 0x01d9, TryCatch #13 {Exception -> 0x01d9, blocks: (B:82:0x0182, B:84:0x0188, B:86:0x018e), top: B:160:0x0182 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v17, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v22, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v10, types: [com.baidu.location.Address$Builder] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.baidu.location.Address$Builder] */
    /* JADX WARN: Type inference failed for: r3v8, types: [com.baidu.location.Address$Builder] */
    /* JADX WARN: Type inference failed for: r3v9, types: [com.baidu.location.Address$Builder] */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.baidu.location.Address$Builder] */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.baidu.location.Address$Builder] */
    public Address a(double d10, double d11) throws Throwable {
        String[] strArr;
        String str;
        String str2;
        ?? RawQuery;
        Object obj;
        ?? r3;
        Object obj2;
        Object obj3;
        Object obj4;
        ?? r5;
        Object obj5;
        Object string;
        Object string2;
        Object string3;
        Object string4;
        ?? str3;
        ?? str4;
        ?? str5;
        ?? str6;
        ?? str7;
        ?? str8;
        String str9;
        String str10;
        Object string5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        ?? r8;
        ?? r10;
        Cursor cursorRawQuery;
        Cursor cursor;
        double[] dArrCoorEncrypt;
        String str11;
        double d12;
        String string6;
        double dA;
        String[] strArr2;
        Cursor cursor2;
        int i3 = 4;
        int i10 = 5;
        int i11 = 3;
        int i12 = 2;
        Cursor cursor3 = null;
        String[] strArr3 = null;
        String str12 = null;
        Cursor cursor4 = null;
        try {
            Cursor cursorRawQuery2 = this.f16561d.rawQuery(b.c.a(this.c, d10, d11), null);
            try {
                try {
                    if (cursorRawQuery2.moveToFirst()) {
                        str = null;
                        str2 = null;
                        double d13 = Double.MAX_VALUE;
                        while (!cursorRawQuery2.isAfterLast()) {
                            try {
                                String string7 = cursorRawQuery2.getString(2);
                                String string8 = cursorRawQuery2.getString(3);
                                double d14 = cursorRawQuery2.getDouble(i10);
                                strArr2 = strArr3;
                                cursor2 = cursorRawQuery2;
                                try {
                                    double dC = c(d11, d10, d14, cursorRawQuery2.getDouble(4));
                                    if (dC < d13 && dC <= b.c.f16569e) {
                                        d13 = dC;
                                        str2 = string7;
                                        str = string8;
                                    }
                                    cursor2.moveToNext();
                                    strArr3 = strArr2;
                                    cursorRawQuery2 = cursor2;
                                    i10 = 5;
                                } catch (Exception unused) {
                                    cursor4 = cursor2;
                                    strArr = strArr2;
                                    if (cursor4 != null) {
                                        try {
                                            cursor4.close();
                                        } catch (Exception unused2) {
                                        }
                                    }
                                    if (str == null) {
                                        try {
                                            cursorRawQuery = this.f16561d.rawQuery(b.f16567b.a(this.c, d10, d11), strArr);
                                            try {
                                                try {
                                                    if (cursorRawQuery.moveToFirst()) {
                                                        dArrCoorEncrypt = Jni.coorEncrypt(d10, d11, "wgs842mc");
                                                        str11 = str2;
                                                        d12 = Double.MAX_VALUE;
                                                        while (!cursorRawQuery.isAfterLast()) {
                                                            try {
                                                                string6 = cursorRawQuery.getString(i12);
                                                                double[] dArrCoorEncrypt2 = Jni.coorEncrypt(cursorRawQuery.getDouble(i11), cursorRawQuery.getDouble(i3), "wgs842mc");
                                                                try {
                                                                    double[] dArrCoorEncrypt3 = Jni.coorEncrypt(cursorRawQuery.getDouble(5), cursorRawQuery.getDouble(6), "wgs842mc");
                                                                    i3 = 0;
                                                                    cursor = cursorRawQuery;
                                                                    int i13 = i12;
                                                                    try {
                                                                        dA = a(dArrCoorEncrypt[0], dArrCoorEncrypt[1], dArrCoorEncrypt2[0], dArrCoorEncrypt2[1], dArrCoorEncrypt3[0], dArrCoorEncrypt3[1]);
                                                                        if (dA < d12) {
                                                                            d12 = dA;
                                                                            str11 = string6;
                                                                        }
                                                                        cursor.moveToNext();
                                                                        cursorRawQuery = cursor;
                                                                        i11 = 3;
                                                                        i12 = i13;
                                                                        i3 = 4;
                                                                    } catch (Exception unused3) {
                                                                        str2 = str11;
                                                                        r10 = cursor;
                                                                        if (r10 != 0) {
                                                                            r10.close();
                                                                        }
                                                                        RawQuery = this.f16561d.rawQuery(b.f16566a.a(this.c, d10, d11), strArr);
                                                                        try {
                                                                            if (RawQuery.moveToFirst()) {
                                                                                Object obj11 = strArr;
                                                                                Object obj12 = obj11;
                                                                                Object obj13 = obj12;
                                                                                Object obj14 = obj13;
                                                                                string5 = obj14;
                                                                                obj10 = obj11;
                                                                                obj9 = obj12;
                                                                                obj8 = obj13;
                                                                                obj7 = obj14;
                                                                                obj6 = strArr;
                                                                            } else {
                                                                                Object obj15 = strArr;
                                                                                Object obj16 = obj15;
                                                                                Object obj17 = obj16;
                                                                                Object obj18 = obj17;
                                                                                string5 = obj18;
                                                                                obj10 = obj15;
                                                                                obj9 = obj16;
                                                                                obj8 = obj17;
                                                                                obj7 = obj18;
                                                                                obj6 = strArr;
                                                                            }
                                                                            try {
                                                                                RawQuery.close();
                                                                            } catch (Exception unused4) {
                                                                            }
                                                                            str3 = string5;
                                                                            str8 = obj10;
                                                                            str7 = obj9;
                                                                            str6 = obj8;
                                                                            str5 = obj7;
                                                                            str4 = obj6;
                                                                        } catch (Exception unused5) {
                                                                            Object obj19 = strArr;
                                                                            obj = obj19;
                                                                            obj2 = obj19;
                                                                            r3 = RawQuery;
                                                                        }
                                                                        if (str4 != 0) {
                                                                            str4 = new String(Base64.decode(str4.getBytes(), i3));
                                                                        }
                                                                        if (str8 != 0) {
                                                                            str8 = new String(Base64.decode(str8.getBytes(), i3));
                                                                        }
                                                                        if (str7 != 0) {
                                                                            str7 = new String(Base64.decode(str7.getBytes(), i3));
                                                                        }
                                                                        if (str6 != 0) {
                                                                            str6 = new String(Base64.decode(str6.getBytes(), i3));
                                                                        }
                                                                        if (str5 != 0) {
                                                                            str5 = new String(Base64.decode(str5.getBytes(), i3));
                                                                        }
                                                                        if (str3 != 0) {
                                                                            str3 = new String(Base64.decode(str3.getBytes(), i3));
                                                                        }
                                                                        if (str2 != null) {
                                                                            str9 = new String(Base64.decode(str2.getBytes(), i3));
                                                                        } else {
                                                                            str9 = str2;
                                                                        }
                                                                        if (str != null) {
                                                                            str10 = new String(Base64.decode(str.getBytes(), i3));
                                                                        } else {
                                                                            str10 = str;
                                                                        }
                                                                        return new Address.Builder().country(str4).countryCode(str8).province(str7).city(str6).cityCode(str5).district(str3).street(str9).streetNumber(str10).build();
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        r8 = cursor;
                                                                        if (r8 != 0) {
                                                                            try {
                                                                                r8.close();
                                                                            } catch (Exception unused6) {
                                                                            }
                                                                        }
                                                                        throw th;
                                                                    }
                                                                } catch (Exception unused7) {
                                                                    i3 = 0;
                                                                    cursor = cursorRawQuery;
                                                                }
                                                            } catch (Exception unused8) {
                                                                cursor = cursorRawQuery;
                                                                i3 = 0;
                                                            }
                                                        }
                                                        str2 = str11;
                                                    }
                                                    i3 = 0;
                                                    cursorRawQuery.close();
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    cursor = cursorRawQuery;
                                                }
                                            } catch (Exception unused9) {
                                                cursor = cursorRawQuery;
                                                i3 = 0;
                                            }
                                        } catch (Exception unused10) {
                                            i3 = 0;
                                            r10 = strArr;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            r8 = strArr;
                                        }
                                    } else {
                                        i3 = 0;
                                    }
                                    RawQuery = this.f16561d.rawQuery(b.f16566a.a(this.c, d10, d11), strArr);
                                    try {
                                        if (RawQuery.moveToFirst()) {
                                            Object obj110 = strArr;
                                            Object obj111 = obj110;
                                            Object obj112 = obj111;
                                            Object obj113 = obj112;
                                            string5 = obj113;
                                            obj10 = obj110;
                                            obj9 = obj111;
                                            obj8 = obj112;
                                            obj7 = obj113;
                                            obj6 = strArr;
                                        } else {
                                            Object obj114 = strArr;
                                            Object obj115 = obj114;
                                            Object obj116 = obj115;
                                            Object obj117 = obj116;
                                            string5 = obj117;
                                            obj10 = obj114;
                                            obj9 = obj115;
                                            obj8 = obj116;
                                            obj7 = obj117;
                                            obj6 = strArr;
                                        }
                                        RawQuery.close();
                                        str3 = string5;
                                        str8 = obj10;
                                        str7 = obj9;
                                        str6 = obj8;
                                        str5 = obj7;
                                        str4 = obj6;
                                        if (str4 != 0) {
                                            str4 = new String(Base64.decode(str4.getBytes(), i3));
                                        }
                                        if (str8 != 0) {
                                            str8 = new String(Base64.decode(str8.getBytes(), i3));
                                        }
                                        if (str7 != 0) {
                                            str7 = new String(Base64.decode(str7.getBytes(), i3));
                                        }
                                        if (str6 != 0) {
                                            str6 = new String(Base64.decode(str6.getBytes(), i3));
                                        }
                                        if (str5 != 0) {
                                            str5 = new String(Base64.decode(str5.getBytes(), i3));
                                        }
                                        if (str3 != 0) {
                                            str3 = new String(Base64.decode(str3.getBytes(), i3));
                                        }
                                        if (str2 != null) {
                                            str9 = new String(Base64.decode(str2.getBytes(), i3));
                                        } else {
                                            str9 = str2;
                                        }
                                        if (str != null) {
                                            str10 = new String(Base64.decode(str.getBytes(), i3));
                                        } else {
                                            str10 = str;
                                        }
                                        return new Address.Builder().country(str4).countryCode(str8).province(str7).city(str6).cityCode(str5).district(str3).street(str9).streetNumber(str10).build();
                                    } catch (Throwable th4) {
                                        th = th4;
                                        if (RawQuery != 0) {
                                            try {
                                                RawQuery.close();
                                            } catch (Exception unused11) {
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    cursor3 = cursor2;
                                    if (cursor3 != null) {
                                        try {
                                            cursor3.close();
                                        } catch (Exception unused12) {
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Exception unused13) {
                                strArr2 = strArr3;
                                cursor2 = cursorRawQuery2;
                            }
                        }
                        strArr = strArr3;
                        str12 = str;
                    } else {
                        strArr = null;
                        str2 = null;
                    }
                    try {
                        cursorRawQuery2.close();
                    } catch (Exception unused14) {
                    }
                    str = str12;
                } catch (Throwable th6) {
                    th = th6;
                    cursor2 = cursorRawQuery2;
                }
            } catch (Exception unused15) {
                strArr2 = null;
                cursor2 = cursorRawQuery2;
                str = null;
                str2 = null;
            }
        } catch (Exception unused16) {
            strArr = null;
            str = null;
            str2 = null;
        } catch (Throwable th7) {
            th = th7;
        }
        try {
            if (str == null) {
                cursorRawQuery = this.f16561d.rawQuery(b.f16567b.a(this.c, d10, d11), strArr);
                if (cursorRawQuery.moveToFirst()) {
                    dArrCoorEncrypt = Jni.coorEncrypt(d10, d11, "wgs842mc");
                    str11 = str2;
                    d12 = Double.MAX_VALUE;
                    while (!cursorRawQuery.isAfterLast()) {
                        string6 = cursorRawQuery.getString(i12);
                        double[] dArrCoorEncrypt4 = Jni.coorEncrypt(cursorRawQuery.getDouble(i11), cursorRawQuery.getDouble(i3), "wgs842mc");
                        double[] dArrCoorEncrypt5 = Jni.coorEncrypt(cursorRawQuery.getDouble(5), cursorRawQuery.getDouble(6), "wgs842mc");
                        i3 = 0;
                        cursor = cursorRawQuery;
                        int i14 = i12;
                        dA = a(dArrCoorEncrypt[0], dArrCoorEncrypt[1], dArrCoorEncrypt4[0], dArrCoorEncrypt4[1], dArrCoorEncrypt5[0], dArrCoorEncrypt5[1]);
                        if (dA < d12 && dA <= b.f16567b.f16569e) {
                            d12 = dA;
                            str11 = string6;
                        }
                        cursor.moveToNext();
                        cursorRawQuery = cursor;
                        i11 = 3;
                        i12 = i14;
                        i3 = 4;
                    }
                    str2 = str11;
                }
                i3 = 0;
                cursorRawQuery.close();
            } else {
                i3 = 0;
            }
        } catch (Exception unused17) {
        }
        try {
            RawQuery = this.f16561d.rawQuery(b.f16566a.a(this.c, d10, d11), strArr);
            if (RawQuery.moveToFirst() || RawQuery.isAfterLast()) {
                Object obj118 = strArr;
                Object obj119 = obj118;
                Object obj1110 = obj119;
                Object obj1111 = obj1110;
                string5 = obj1111;
                obj10 = obj118;
                obj9 = obj119;
                obj8 = obj1110;
                obj7 = obj1111;
                obj6 = strArr;
            } else {
                Object string9 = RawQuery.getString(RawQuery.getColumnIndex(az.f24035O));
                try {
                    string3 = RawQuery.getString(RawQuery.getColumnIndex("countrycode"));
                    try {
                        string2 = RawQuery.getString(RawQuery.getColumnIndex("province"));
                        try {
                            string = RawQuery.getString(RawQuery.getColumnIndex("city"));
                            try {
                                string4 = RawQuery.getString(RawQuery.getColumnIndex("citycode"));
                                try {
                                    obj6 = string9;
                                    obj10 = string3;
                                    obj9 = string2;
                                    obj8 = string;
                                    obj7 = string4;
                                    string5 = RawQuery.getString(RawQuery.getColumnIndex("district"));
                                } catch (Exception unused18) {
                                    if (RawQuery != 0) {
                                        try {
                                            RawQuery.close();
                                        } catch (Exception unused19) {
                                        }
                                    }
                                    str3 = strArr;
                                    str4 = string9;
                                    str8 = string3;
                                    str7 = string2;
                                    str6 = string;
                                    str5 = string4;
                                }
                            } catch (Exception unused20) {
                                string4 = strArr;
                            }
                        } catch (Exception unused21) {
                            string = strArr;
                            string9 = string9;
                            RawQuery = RawQuery;
                            string3 = string3;
                            string2 = string2;
                            string4 = string;
                            if (RawQuery != 0) {
                                RawQuery.close();
                            }
                            str3 = strArr;
                            str4 = string9;
                            str8 = string3;
                            str7 = string2;
                            str6 = string;
                            str5 = string4;
                            if (str4 != 0) {
                                str4 = new String(Base64.decode(str4.getBytes(), i3));
                            }
                            if (str8 != 0) {
                                str8 = new String(Base64.decode(str8.getBytes(), i3));
                            }
                            if (str7 != 0) {
                                str7 = new String(Base64.decode(str7.getBytes(), i3));
                            }
                            if (str6 != 0) {
                                str6 = new String(Base64.decode(str6.getBytes(), i3));
                            }
                            if (str5 != 0) {
                                str5 = new String(Base64.decode(str5.getBytes(), i3));
                            }
                            if (str3 != 0) {
                                str3 = new String(Base64.decode(str3.getBytes(), i3));
                            }
                            if (str2 != null) {
                                str9 = new String(Base64.decode(str2.getBytes(), i3));
                            } else {
                                str9 = str2;
                            }
                            if (str != null) {
                                str10 = new String(Base64.decode(str.getBytes(), i3));
                            } else {
                                str10 = str;
                            }
                            return new Address.Builder().country(str4).countryCode(str8).province(str7).city(str6).cityCode(str5).district(str3).street(str9).streetNumber(str10).build();
                        }
                    } catch (Exception unused22) {
                        obj3 = strArr;
                        obj5 = string9;
                        r5 = RawQuery;
                        obj4 = string3;
                        string = obj3;
                        string9 = obj5;
                        RawQuery = r5;
                        string3 = obj4;
                        string2 = obj3;
                        string4 = string;
                        if (RawQuery != 0) {
                            RawQuery.close();
                        }
                        str3 = strArr;
                        str4 = string9;
                        str8 = string3;
                        str7 = string2;
                        str6 = string;
                        str5 = string4;
                        if (str4 != 0) {
                            str4 = new String(Base64.decode(str4.getBytes(), i3));
                        }
                        if (str8 != 0) {
                            str8 = new String(Base64.decode(str8.getBytes(), i3));
                        }
                        if (str7 != 0) {
                            str7 = new String(Base64.decode(str7.getBytes(), i3));
                        }
                        if (str6 != 0) {
                            str6 = new String(Base64.decode(str6.getBytes(), i3));
                        }
                        if (str5 != 0) {
                            str5 = new String(Base64.decode(str5.getBytes(), i3));
                        }
                        if (str3 != 0) {
                            str3 = new String(Base64.decode(str3.getBytes(), i3));
                        }
                        if (str2 != null) {
                            str9 = new String(Base64.decode(str2.getBytes(), i3));
                        } else {
                            str9 = str2;
                        }
                        if (str != null) {
                            str10 = new String(Base64.decode(str.getBytes(), i3));
                        } else {
                            str10 = str;
                        }
                        return new Address.Builder().country(str4).countryCode(str8).province(str7).city(str6).cityCode(str5).district(str3).street(str9).streetNumber(str10).build();
                    }
                } catch (Exception unused23) {
                    obj = strArr;
                    obj2 = string9;
                    r3 = RawQuery;
                    obj3 = obj;
                    obj5 = obj2;
                    r5 = r3;
                    obj4 = obj;
                    string = obj3;
                    string9 = obj5;
                    RawQuery = r5;
                    string3 = obj4;
                    string2 = obj3;
                    string4 = string;
                    if (RawQuery != 0) {
                        RawQuery.close();
                    }
                    str3 = strArr;
                    str4 = string9;
                    str8 = string3;
                    str7 = string2;
                    str6 = string;
                    str5 = string4;
                    if (str4 != 0) {
                        str4 = new String(Base64.decode(str4.getBytes(), i3));
                    }
                    if (str8 != 0) {
                        str8 = new String(Base64.decode(str8.getBytes(), i3));
                    }
                    if (str7 != 0) {
                        str7 = new String(Base64.decode(str7.getBytes(), i3));
                    }
                    if (str6 != 0) {
                        str6 = new String(Base64.decode(str6.getBytes(), i3));
                    }
                    if (str5 != 0) {
                        str5 = new String(Base64.decode(str5.getBytes(), i3));
                    }
                    if (str3 != 0) {
                        str3 = new String(Base64.decode(str3.getBytes(), i3));
                    }
                    if (str2 != null) {
                        str9 = new String(Base64.decode(str2.getBytes(), i3));
                    } else {
                        str9 = str2;
                    }
                    if (str != null) {
                        str10 = new String(Base64.decode(str.getBytes(), i3));
                    } else {
                        str10 = str;
                    }
                    return new Address.Builder().country(str4).countryCode(str8).province(str7).city(str6).cityCode(str5).district(str3).street(str9).streetNumber(str10).build();
                }
            }
            RawQuery.close();
            str3 = string5;
            str8 = obj10;
            str7 = obj9;
            str6 = obj8;
            str5 = obj7;
            str4 = obj6;
        } catch (Exception unused24) {
            Object obj20 = strArr;
            Object obj21 = obj20;
            obj = obj21;
            obj2 = obj20;
            r3 = obj21;
        } catch (Throwable th8) {
            th = th8;
            RawQuery = strArr;
        }
        if (str4 != 0) {
            str4 = new String(Base64.decode(str4.getBytes(), i3));
        }
        if (str8 != 0) {
            str8 = new String(Base64.decode(str8.getBytes(), i3));
        }
        if (str7 != 0) {
            str7 = new String(Base64.decode(str7.getBytes(), i3));
        }
        if (str6 != 0) {
            str6 = new String(Base64.decode(str6.getBytes(), i3));
        }
        if (str5 != 0) {
            str5 = new String(Base64.decode(str5.getBytes(), i3));
        }
        if (str3 != 0) {
            str3 = new String(Base64.decode(str3.getBytes(), i3));
        }
        if (str2 != null) {
            str9 = new String(Base64.decode(str2.getBytes(), i3));
        } else {
            str9 = str2;
        }
        if (str != null) {
            str10 = new String(Base64.decode(str.getBytes(), i3));
        } else {
            str10 = str;
        }
        return new Address.Builder().country(str4).countryCode(str8).province(str7).city(str6).cityCode(str5).district(str3).street(str9).streetNumber(str10).build();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x022b  */
    /* JADX WARN: Code duplicated, block: B:112:0x0213 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x020e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x021d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x01ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0195  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a4 A[Catch: all -> 0x00bd, Exception -> 0x0175, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x0175, blocks: (B:54:0x0171, B:66:0x0198, B:69:0x01a4), top: B:114:0x0171 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01c9 A[Catch: Exception -> 0x00e1, all -> 0x01cd, TryCatch #16 {Exception -> 0x00e1, all -> 0x01cd, blocks: (B:71:0x01c5, B:73:0x01c9, B:77:0x01d1, B:79:0x01d7, B:81:0x01fa), top: B:138:0x01c5 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:79:0x01d7 A[Catch: Exception -> 0x00e1, all -> 0x01cd, TryCatch #16 {Exception -> 0x00e1, all -> 0x01cd, blocks: (B:71:0x01c5, B:73:0x01c9, B:77:0x01d1, B:79:0x01d7, B:81:0x01fa), top: B:138:0x01c5 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01fa A[Catch: Exception -> 0x00e1, all -> 0x01cd, TRY_LEAVE, TryCatch #16 {Exception -> 0x00e1, all -> 0x01cd, blocks: (B:71:0x01c5, B:73:0x01c9, B:77:0x01d1, B:79:0x01d7, B:81:0x01fa), top: B:138:0x01c5 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0204 A[Catch: Exception -> 0x0225, TRY_ENTER, TRY_LEAVE, TryCatch #13 {Exception -> 0x0225, blocks: (B:98:0x0222, B:85:0x0204), top: B:127:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0222 A[Catch: Exception -> 0x0225, TRY_ENTER, TRY_LEAVE, TryCatch #13 {Exception -> 0x0225, blocks: (B:98:0x0222, B:85:0x0204), top: B:127:0x0020 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x01a4, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:79:0x01d7, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.baidu.location.c.l] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [org.json.JSONObject] */
    public JSONObject b() throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursorRawQuery2;
        Cursor cursor;
        Cursor cursor2;
        ?? r3;
        String str;
        l lVar;
        String str2;
        SQLiteDatabase sQLiteDatabase;
        String str3;
        SQLiteDatabase sQLiteDatabase2;
        ?? r5 = this;
        String str4 = "poi";
        ?? jSONObject = new JSONObject();
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 86400000);
        try {
            try {
                SQLiteDatabase sQLiteDatabase3 = r5.f16561d;
                if (sQLiteDatabase3 != null) {
                    try {
                        if (sQLiteDatabase3.isOpen()) {
                            JSONArray jSONArray = new JSONArray();
                            JSONArray jSONArray2 = new JSONArray();
                            JSONArray jSONArray3 = new JSONArray();
                            JSONArray jSONArray4 = new JSONArray();
                            int i3 = 1;
                            cursorRawQuery = r5.f16561d.rawQuery(String.format("SELECT * FROM RGCUPDATE WHERE type=%d AND %d > timestamp+%d ORDER BY gridkey", 0, Integer.valueOf(iCurrentTimeMillis), Integer.valueOf(r5.f16560a.l().p())), null);
                            try {
                                cursorRawQuery2 = r5.f16561d.rawQuery(String.format("SELECT * FROM RGCUPDATE WHERE type=%d AND %d > timestamp+%d ORDER BY gridkey", 1, Integer.valueOf(iCurrentTimeMillis), Integer.valueOf(r5.f16560a.l().q())), null);
                                try {
                                    try {
                                        if (cursorRawQuery.moveToFirst()) {
                                            try {
                                                HashSet hashSet = new HashSet();
                                                while (!cursorRawQuery.isAfterLast()) {
                                                    String string = cursorRawQuery.getString(0);
                                                    str = str4;
                                                    try {
                                                        String string2 = cursorRawQuery.getString(i3);
                                                        jSONArray3.put(string);
                                                        hashSet.add(string2);
                                                        if (stringBuffer2.length() > 0) {
                                                            stringBuffer2.append(",");
                                                        }
                                                        stringBuffer2.append("\"");
                                                        stringBuffer2.append(string);
                                                        stringBuffer2.append("\"");
                                                        cursorRawQuery.moveToNext();
                                                        str4 = str;
                                                        i3 = 1;
                                                    } catch (Exception unused) {
                                                        cursor = cursorRawQuery2;
                                                        r3 = str;
                                                        cursor2 = cursorRawQuery;
                                                        r5 = r3;
                                                        if (cursor2 != null) {
                                                            try {
                                                                cursor2.close();
                                                            } catch (Exception unused2) {
                                                            }
                                                        }
                                                        if (cursor != null) {
                                                            cursor.close();
                                                            r5 = r5;
                                                        }
                                                        if (jSONObject.has(r5)) {
                                                            return jSONObject;
                                                        }
                                                        return jSONObject;
                                                    }
                                                }
                                                str = str4;
                                                int size = hashSet.size();
                                                String[] strArr = new String[size];
                                                hashSet.toArray(strArr);
                                                for (int i10 = 0; i10 < size; i10++) {
                                                    jSONArray4.put(strArr[i10]);
                                                }
                                            } catch (Exception unused3) {
                                                r5 = str4;
                                                cursor = cursorRawQuery2;
                                                r3 = r5;
                                                cursor2 = cursorRawQuery;
                                                r5 = r3;
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                                if (cursor != null) {
                                                    cursor.close();
                                                    r5 = r5;
                                                }
                                                if (jSONObject.has(r5)) {
                                                    return jSONObject;
                                                }
                                                return jSONObject;
                                            }
                                        } else {
                                            str = "poi";
                                        }
                                        try {
                                            if (cursorRawQuery2.moveToFirst()) {
                                                HashSet hashSet2 = new HashSet();
                                                while (!cursorRawQuery2.isAfterLast()) {
                                                    String string3 = cursorRawQuery2.getString(0);
                                                    String string4 = cursorRawQuery2.getString(1);
                                                    jSONArray.put(string3);
                                                    hashSet2.add(string4);
                                                    if (stringBuffer.length() > 0) {
                                                        stringBuffer.append(",");
                                                    }
                                                    stringBuffer.append("\"");
                                                    stringBuffer.append(string3);
                                                    stringBuffer.append("\"");
                                                    cursorRawQuery2.moveToNext();
                                                }
                                                int size2 = hashSet2.size();
                                                String[] strArr2 = new String[size2];
                                                hashSet2.toArray(strArr2);
                                                for (int i11 = 0; i11 < size2; i11++) {
                                                    jSONArray2.put(strArr2[i11]);
                                                }
                                            }
                                            if (jSONArray3.length() != 0) {
                                                JSONObject jSONObject2 = new JSONObject();
                                                jSONObject2.put("gk", jSONArray3);
                                                jSONObject2.put("ver", jSONArray4);
                                                jSONObject.put("addr", jSONObject2);
                                            }
                                            if (jSONArray.length() != 0) {
                                                JSONObject jSONObject3 = new JSONObject();
                                                jSONObject3.put("gk", jSONArray);
                                                jSONObject3.put("ver", jSONArray2);
                                                r5 = str;
                                                try {
                                                    jSONObject.put(r5, jSONObject3);
                                                    r5 = r5;
                                                } catch (Exception unused4) {
                                                    cursor = cursorRawQuery2;
                                                    r3 = r5;
                                                    cursor2 = cursorRawQuery;
                                                    r5 = r3;
                                                    if (cursor2 != null) {
                                                        cursor2.close();
                                                    }
                                                    if (cursor != null) {
                                                        cursor.close();
                                                        r5 = r5;
                                                    }
                                                    if (jSONObject.has(r5)) {
                                                        return jSONObject;
                                                    }
                                                    return jSONObject;
                                                }
                                            } else {
                                                r5 = str;
                                            }
                                        } catch (Exception unused5) {
                                            r5 = str;
                                            cursor = cursorRawQuery2;
                                            r3 = r5;
                                            cursor2 = cursorRawQuery;
                                            r5 = r3;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            if (cursor != null) {
                                                cursor.close();
                                                r5 = r5;
                                            }
                                            if (jSONObject.has(r5)) {
                                                return jSONObject;
                                            }
                                            return jSONObject;
                                        }
                                    } catch (Exception unused6) {
                                        r5 = "poi";
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    if (cursorRawQuery != null) {
                                        try {
                                            cursorRawQuery.close();
                                        } catch (Exception unused7) {
                                        }
                                    }
                                    if (cursorRawQuery2 == null) {
                                        throw th;
                                    }
                                    try {
                                        cursorRawQuery2.close();
                                        throw th;
                                    } catch (Exception unused8) {
                                        throw th;
                                    }
                                }
                            } catch (Exception unused9) {
                                r3 = "poi";
                                cursor = null;
                            } catch (Throwable th2) {
                                th = th2;
                                cursorRawQuery2 = null;
                                if (cursorRawQuery != null) {
                                    cursorRawQuery.close();
                                }
                                if (cursorRawQuery2 == null) {
                                    throw th;
                                }
                                cursorRawQuery2.close();
                                throw th;
                            }
                        } else {
                            r5 = "poi";
                            cursorRawQuery = null;
                            cursorRawQuery2 = null;
                        }
                        if (stringBuffer2.length() > 0) {
                            Locale locale = Locale.US;
                            str3 = "UPDATE RGCUPDATE SET timestamp=timestamp+1 WHERE type = 0 AND gridkey IN (" + stringBuffer2.toString() + ")";
                            lVar = this;
                            try {
                                sQLiteDatabase2 = lVar.f16561d;
                                if (sQLiteDatabase2 != null) {
                                    sQLiteDatabase2.execSQL(str3);
                                }
                            } catch (Exception unused10) {
                                cursor = cursorRawQuery2;
                                r3 = r5;
                                cursor2 = cursorRawQuery;
                                r5 = r3;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                if (cursor != null) {
                                    cursor.close();
                                    r5 = r5;
                                }
                                if (jSONObject.has(r5)) {
                                    return jSONObject;
                                }
                                return jSONObject;
                            } catch (Throwable th3) {
                                th = th3;
                                if (cursorRawQuery != null) {
                                    cursorRawQuery.close();
                                }
                                if (cursorRawQuery2 == null) {
                                    throw th;
                                }
                                cursorRawQuery2.close();
                                throw th;
                            }
                        } else {
                            lVar = this;
                        }
                        if (stringBuffer.length() > 0) {
                            Locale locale2 = Locale.US;
                            str2 = "UPDATE RGCUPDATE SET timestamp=timestamp+1 WHERE type = 1 AND gridkey IN (" + stringBuffer.toString() + ")";
                            sQLiteDatabase = lVar.f16561d;
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.execSQL(str2);
                            }
                        }
                        if (cursorRawQuery != null) {
                            try {
                                cursorRawQuery.close();
                            } catch (Exception unused11) {
                            }
                        }
                        if (cursorRawQuery2 != null) {
                            cursorRawQuery2.close();
                            r5 = r5;
                        }
                    } catch (Exception unused12) {
                        r5 = "poi";
                        cursor = null;
                        cursor2 = null;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        if (cursor != null) {
                            cursor.close();
                            r5 = r5;
                        }
                        if (jSONObject.has(r5)) {
                            return jSONObject;
                        }
                        return jSONObject;
                    } catch (Throwable th4) {
                        th = th4;
                        cursorRawQuery = null;
                    }
                } else {
                    r5 = "poi";
                    cursorRawQuery = null;
                    cursorRawQuery2 = null;
                    if (stringBuffer2.length() > 0) {
                        Locale locale3 = Locale.US;
                        str3 = "UPDATE RGCUPDATE SET timestamp=timestamp+1 WHERE type = 0 AND gridkey IN (" + stringBuffer2.toString() + ")";
                        lVar = this;
                        sQLiteDatabase2 = lVar.f16561d;
                        if (sQLiteDatabase2 != null) {
                            sQLiteDatabase2.execSQL(str3);
                        }
                    } else {
                        lVar = this;
                    }
                    if (stringBuffer.length() > 0) {
                        Locale locale4 = Locale.US;
                        str2 = "UPDATE RGCUPDATE SET timestamp=timestamp+1 WHERE type = 1 AND gridkey IN (" + stringBuffer.toString() + ")";
                        sQLiteDatabase = lVar.f16561d;
                        if (sQLiteDatabase != null) {
                            sQLiteDatabase.execSQL(str2);
                        }
                    }
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    if (cursorRawQuery2 != null) {
                        cursorRawQuery2.close();
                        r5 = r5;
                    }
                }
            } catch (Exception unused13) {
            }
        } catch (Exception unused14) {
            r5 = "poi";
            cursor = null;
            cursor2 = null;
        } catch (Throwable th5) {
            th = th5;
            cursorRawQuery = null;
            cursorRawQuery2 = null;
        }
        if (jSONObject.has(r5) || jSONObject.has("addr")) {
            return jSONObject;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double[] b(double d10, double d11, double d12, double d13) {
        double radians = Math.toRadians(d10);
        double radians2 = Math.toRadians(d11);
        double radians3 = Math.toRadians(d13);
        double d14 = d12 / 6378137.0d;
        double dAsin = Math.asin((Math.cos(radians3) * Math.sin(d14) * Math.cos(radians)) + (Math.cos(d14) * Math.sin(radians)));
        return new double[]{Math.toDegrees(dAsin), Math.toDegrees(Math.atan2(Math.cos(radians) * Math.sin(d14) * Math.sin(radians3), Math.cos(d14) - (Math.sin(dAsin) * Math.sin(radians))) + radians2)};
    }

    public void a(JSONObject jSONObject) {
        SQLiteDatabase sQLiteDatabase = this.f16561d;
        if (sQLiteDatabase != null) {
            try {
                if (sQLiteDatabase.isOpen()) {
                    try {
                        this.f16561d.beginTransaction();
                        for (b bVar : b.values()) {
                            if (jSONObject.has(bVar.f16571g)) {
                                String string = jSONObject.has(bVar.f16572h) ? jSONObject.getString(bVar.f16572h) : "";
                                ArrayList arrayList = new ArrayList();
                                JSONObject jSONObject2 = jSONObject.getJSONObject(bVar.f16571g);
                                arrayList.add(bVar.a(jSONObject2));
                                arrayList.addAll(bVar.a(jSONObject2, string, bVar.f16573i));
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    this.f16561d.execSQL((String) it.next());
                                }
                            }
                        }
                        this.f16561d.setTransactionSuccessful();
                        this.f16562e = -1;
                        this.f16563f = -1;
                        this.f16561d.endTransaction();
                    } catch (Exception unused) {
                        this.f16561d.endTransaction();
                    } catch (Throwable th) {
                        try {
                            this.f16561d.endTransaction();
                        } catch (Exception unused2) {
                        }
                        throw th;
                    }
                }
            } catch (Exception unused3) {
            }
        }
    }

    public boolean a() throws Throwable {
        SQLiteDatabase sQLiteDatabase;
        Throwable th;
        Cursor cursor;
        Cursor cursor2;
        if (this.f16560a.l().l() && this.f16563f == -1 && this.f16562e == -1 && (sQLiteDatabase = this.f16561d) != null && sQLiteDatabase.isOpen()) {
            Cursor cursorRawQuery = null;
            try {
                try {
                    Cursor cursorRawQuery2 = this.f16561d.rawQuery("SELECT COUNT(*) FROM RGCSITE;", null);
                    try {
                        cursorRawQuery2.moveToFirst();
                        this.f16563f = cursorRawQuery2.getInt(0);
                        cursorRawQuery = this.f16561d.rawQuery("SELECT COUNT(*) FROM RGCAREA;", null);
                        cursorRawQuery.moveToFirst();
                        this.f16562e = cursorRawQuery.getInt(0);
                        try {
                            cursorRawQuery2.close();
                        } catch (Exception unused) {
                        }
                        cursorRawQuery.close();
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
                        if (this.f16563f != 0) {
                        }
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
        }
        return this.f16563f != 0 && this.f16562e == 0;
    }
}
