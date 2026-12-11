package com.baidu.location.b;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.wifi.WifiInfo;
import android.os.Bundle;
import com.baidu.location.Jni;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import okhttp3.internal.http.HttpStatusCodesKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static l f16278d;
    private static Object c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f16279e = com.baidu.location.e.o.g() + "/hst.db";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SQLiteDatabase f16282f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f16283g = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    a f16280a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f16281b = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f16284h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f16285i = -2;

    public class a extends com.baidu.location.e.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f16287b = null;
        private String c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f16288d = true;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f16289e = false;

        public a() {
            this.k = new HashMap();
        }

        public void a(String str, String str2) {
            if (l.this.f16283g) {
                return;
            }
            l.this.f16283g = true;
            this.f16287b = str;
            this.c = str2;
            ExecutorService executorServiceC = x.a().c();
            if (executorServiceC != null) {
                a(executorServiceC, com.baidu.location.e.d.c);
            } else {
                e(com.baidu.location.e.d.c);
            }
        }

        @Override // com.baidu.location.e.g
        public void b() {
            this.f16843i = 1;
            String strEncodeTp4 = Jni.encodeTp4(this.c);
            this.c = null;
            this.k.put("bloc", strEncodeTp4);
        }

        @Override // com.baidu.location.e.g
        public void a(boolean z10) {
            String str;
            if (z10 && (str = this.j) != null) {
                try {
                    if (this.f16288d) {
                        JSONObject jSONObject = new JSONObject(str);
                        JSONObject jSONObject2 = jSONObject.has("content") ? jSONObject.getJSONObject("content") : null;
                        if (jSONObject2 != null && jSONObject2.has("imo")) {
                            Long lValueOf = Long.valueOf(jSONObject2.getJSONObject("imo").getString("mac"));
                            int i3 = jSONObject2.getJSONObject("imo").getInt("mv");
                            if (Jni.encode3(this.f16287b).longValue() == lValueOf.longValue()) {
                                ContentValues contentValues = new ContentValues();
                                contentValues.put("tt", Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
                                contentValues.put("hst", Integer.valueOf(i3));
                                try {
                                    if (l.this.f16282f.update("hstdata", contentValues, "id = \"" + lValueOf + "\"", null) <= 0) {
                                        contentValues.put("id", lValueOf);
                                        l.this.f16282f.insert("hstdata", null, contentValues);
                                    }
                                } catch (Exception unused) {
                                }
                                Bundle bundle = new Bundle();
                                bundle.putByteArray("mac", this.f16287b.getBytes());
                                bundle.putInt("hotspot", i3);
                                l.this.a(bundle);
                            }
                        }
                    }
                } catch (Exception unused2) {
                }
            } else if (this.f16288d) {
                l.this.f();
            }
            Map<String, Object> map = this.k;
            if (map != null) {
                map.clear();
            }
            l.this.f16283g = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        Bundle bundle = new Bundle();
        bundle.putInt("hotspot", -1);
        a(bundle);
    }

    public void b() {
        try {
            File file = new File(f16279e);
            if (!file.exists()) {
                file.createNewFile();
            }
            if (file.exists()) {
                SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file, (SQLiteDatabase.CursorFactory) null);
                this.f16282f = sQLiteDatabaseOpenOrCreateDatabase;
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS hstdata(id Long PRIMARY KEY,hst INT,tt INT);");
                this.f16282f.setVersion(1);
            }
        } catch (Exception unused) {
            this.f16282f = null;
        }
    }

    public void c() {
        SQLiteDatabase sQLiteDatabase = this.f16282f;
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.close();
            } catch (Exception unused) {
            } finally {
                this.f16282f = null;
            }
        }
    }

    public synchronized int d() {
        WifiInfo wifiInfoM;
        int i3;
        int i10 = -3;
        if (this.f16283g) {
            return -3;
        }
        try {
            if (com.baidu.location.d.m.a().k() && this.f16282f != null && (wifiInfoM = com.baidu.location.d.m.a().m()) != null && wifiInfoM.getBSSID() != null) {
                String strReplace = wifiInfoM.getBSSID().replace(":", "");
                Long lEncode3 = Jni.encode3(strReplace);
                String str = this.f16284h;
                if (str == null || !strReplace.equals(str) || (i3 = this.f16285i) <= -2) {
                    Cursor cursorRawQuery = null;
                    try {
                        cursorRawQuery = this.f16282f.rawQuery("select * from hstdata where id = ?", new String[]{String.valueOf(lEncode3)});
                        if (cursorRawQuery == null || !cursorRawQuery.moveToFirst()) {
                            i10 = -2;
                        } else {
                            i10 = cursorRawQuery.getInt(1);
                            this.f16284h = strReplace;
                            this.f16285i = i10;
                        }
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    } catch (Exception unused) {
                        if (cursorRawQuery != null) {
                        }
                    } catch (Throwable th) {
                        if (cursorRawQuery != null) {
                            try {
                                cursorRawQuery.close();
                            } catch (Exception unused2) {
                            }
                        }
                        throw th;
                    }
                } else {
                    i10 = i3;
                }
            }
        } catch (Exception unused3) {
        }
        this.f16285i = i10;
        return i10;
    }

    public void e() {
        WifiInfo wifiInfoM;
        if (this.f16283g) {
            return;
        }
        try {
            if (!com.baidu.location.d.m.a().k() || this.f16282f == null || (wifiInfoM = com.baidu.location.d.m.a().m()) == null || wifiInfoM.getBSSID() == null) {
                f();
                return;
            }
            String strReplace = wifiInfoM.getBSSID().replace(":", "");
            Cursor cursorRawQuery = null;
            boolean z10 = false;
            try {
                cursorRawQuery = this.f16282f.rawQuery("select * from hstdata where id = ?", new String[]{String.valueOf(Jni.encode3(strReplace))});
                if (cursorRawQuery == null || !cursorRawQuery.moveToFirst()) {
                    z10 = true;
                } else {
                    int i3 = cursorRawQuery.getInt(1);
                    if ((System.currentTimeMillis() / 1000) - ((long) cursorRawQuery.getInt(2)) > 259200) {
                        z10 = true;
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("mac", strReplace.getBytes());
                        bundle.putInt("hotspot", i3);
                        a(bundle);
                    }
                }
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception unused3) {
                    }
                }
                throw th;
            }
            if (z10) {
                if (this.f16280a == null) {
                    this.f16280a = new a();
                }
                a aVar = this.f16280a;
                if (aVar != null) {
                    aVar.a(strReplace, a(true));
                }
            }
        } catch (Exception unused4) {
        }
    }

    public static l a() {
        l lVar;
        synchronized (c) {
            try {
                if (f16278d == null) {
                    f16278d = new l();
                }
                lVar = f16278d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return lVar;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0095  */
    private String a(boolean z10) {
        String strN;
        int iC;
        com.baidu.location.d.a aVarF = com.baidu.location.d.b.a().f();
        com.baidu.location.d.l lVarQ = com.baidu.location.d.m.a().q();
        StringBuffer stringBuffer = new StringBuffer(1024);
        if (aVarF != null && aVarF.b()) {
            stringBuffer.append(aVarF.i());
        }
        if (lVarQ == null || lVarQ.a() <= 1) {
            if (com.baidu.location.d.m.a().n() != null) {
                strN = com.baidu.location.d.m.a().n();
            }
            if (z10) {
                stringBuffer.append("&imo=1");
            }
            stringBuffer.append(com.baidu.location.d.g.a().m());
            stringBuffer.append(com.baidu.location.e.b.a().a(false));
            stringBuffer.append(b.a().d());
            stringBuffer.append(c.a().c());
            stringBuffer.append(com.baidu.location.e.o.e(com.baidu.location.f.getServiceContext()));
            iC = com.baidu.location.e.o.c(com.baidu.location.f.getServiceContext());
            if (iC >= 0) {
                stringBuffer.append("&lmd=");
                stringBuffer.append(iC);
            }
            return stringBuffer.toString();
        }
        strN = lVarQ.a(15);
        stringBuffer.append(strN);
        if (z10) {
            stringBuffer.append("&imo=1");
        }
        stringBuffer.append(com.baidu.location.d.g.a().m());
        stringBuffer.append(com.baidu.location.e.b.a().a(false));
        stringBuffer.append(b.a().d());
        stringBuffer.append(c.a().c());
        stringBuffer.append(com.baidu.location.e.o.e(com.baidu.location.f.getServiceContext()));
        iC = com.baidu.location.e.o.c(com.baidu.location.f.getServiceContext());
        if (iC >= 0) {
            stringBuffer.append("&lmd=");
            stringBuffer.append(iC);
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Bundle bundle) {
        b.a().a(bundle, HttpStatusCodesKt.HTTP_NOT_ACCEPTABLE);
    }

    public void a(String str) {
        if (this.f16283g) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = jSONObject.has("content") ? jSONObject.getJSONObject("content") : null;
            if (jSONObject2 == null || !jSONObject2.has("imo")) {
                return;
            }
            Long lValueOf = Long.valueOf(jSONObject2.getJSONObject("imo").getString("mac"));
            int i3 = jSONObject2.getJSONObject("imo").getInt("mv");
            ContentValues contentValues = new ContentValues();
            contentValues.put("tt", Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
            contentValues.put("hst", Integer.valueOf(i3));
            if (this.f16282f.update("hstdata", contentValues, "id = \"" + lValueOf + "\"", null) <= 0) {
                contentValues.put("id", lValueOf);
                this.f16282f.insert("hstdata", null, contentValues);
            }
        } catch (Exception unused) {
        }
    }
}
