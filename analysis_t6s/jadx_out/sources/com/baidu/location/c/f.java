package com.baidu.location.c;

import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.location.Jni;
import com.baidu.location.service.LocationService;
import com.facebook.react.uimanager.ViewProps;
import com.quick.qt.analytics.pro.ak;
import com.quick.qt.analytics.pro.az;
import java.io.File;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Scanner;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f16494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SQLiteDatabase f16495b;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f16511u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f16512v = 8000;
    private long w = 5000;
    private long x = 5000;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f16513y = 5000;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f16514z = 5000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f16496d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f16497e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f16498f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f16499g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f16500h = false;
    private boolean j = false;
    private boolean k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f16502l = 6;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f16503m = 30;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f16504n = 30;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private double f16505o = 0.0d;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private double f16506p = 0.0d;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private double f16507q = 0.0d;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private double f16508r = 0.0d;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private double f16509s = 0.0d;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f16510t = 8;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String[] f16501i = new String[0];
    private final a c = new a();

    public final class a extends com.baidu.location.e.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f16516b;
        private long c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f16517d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f16518e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f16519f;

        private a() {
            this.f16516b = 0;
            this.f16518e = false;
            this.c = -1L;
            this.f16517d = -1L;
            this.k = new HashMap();
            this.f16519f = Jni.encodeOfflineLocationUpdateRequest(String.format(Locale.US, "&ver=%s&cuid=%s&prod=%s:%s&sdk=%.2f&mb=%s&os=A%s", "1", com.baidu.location.e.b.a().c, com.baidu.location.e.b.f16806f, com.baidu.location.e.b.f16805e, Float.valueOf(9.401f), Build.MODEL, Build.VERSION.SDK));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            long j;
            boolean z10;
            File file;
            if (this.f16518e) {
                return;
            }
            try {
                j = -1;
                try {
                    File file2 = new File(f.this.f16494a.c(), "ofl.config");
                    if (this.f16517d == -1 && file2.exists()) {
                        Scanner scanner = new Scanner(file2);
                        String next = scanner.next();
                        scanner.close();
                        JSONObject jSONObject = new JSONObject(next);
                        f.this.f16496d = jSONObject.getBoolean("ol");
                        f.this.f16497e = jSONObject.getBoolean(ak.f23982h);
                        f.this.f16498f = jSONObject.getBoolean(ViewProps.ON);
                        f.this.f16499g = jSONObject.getBoolean("wn");
                        f.this.f16500h = jSONObject.getBoolean("oc");
                        file = file2;
                        this.f16517d = jSONObject.getLong(az.aH);
                        if (jSONObject.has("ol")) {
                            f.this.k = jSONObject.getBoolean("olv2");
                        }
                        if (jSONObject.has("cplist")) {
                            f.this.f16501i = jSONObject.getString("cplist").split(";");
                        }
                        if (jSONObject.has("rgcgp")) {
                            f.this.f16502l = jSONObject.getInt("rgcgp");
                        }
                        if (jSONObject.has("rgcon")) {
                            f.this.j = jSONObject.getBoolean("rgcon");
                        }
                        if (jSONObject.has("addrup")) {
                            f.this.f16504n = jSONObject.getInt("addrup");
                        }
                        if (jSONObject.has("poiup")) {
                            f.this.f16503m = jSONObject.getInt("poiup");
                        }
                        if (jSONObject.has("oflp")) {
                            JSONObject jSONObject2 = jSONObject.getJSONObject("oflp");
                            if (jSONObject2.has("0")) {
                                f.this.f16505o = jSONObject2.getDouble("0");
                            }
                            if (jSONObject2.has("1")) {
                                f.this.f16506p = jSONObject2.getDouble("1");
                            }
                            if (jSONObject2.has("2")) {
                                f.this.f16507q = jSONObject2.getDouble("2");
                            }
                            if (jSONObject2.has("3")) {
                                f.this.f16508r = jSONObject2.getDouble("3");
                            }
                            if (jSONObject2.has("4")) {
                                f.this.f16509s = jSONObject2.getDouble("4");
                            }
                        }
                        if (jSONObject.has("onlt")) {
                            JSONObject jSONObject3 = jSONObject.getJSONObject("onlt");
                            if (jSONObject3.has("0")) {
                                f.this.f16514z = jSONObject3.getLong("0");
                            }
                            if (jSONObject3.has("1")) {
                                f.this.f16513y = jSONObject3.getLong("1");
                            }
                            if (jSONObject3.has("2")) {
                                f.this.f16512v = jSONObject3.getLong("2");
                            }
                            if (jSONObject3.has("3")) {
                                f.this.w = jSONObject3.getLong("3");
                            }
                            if (jSONObject3.has("4")) {
                                f.this.x = jSONObject3.getLong("4");
                            }
                        }
                        if (jSONObject.has("minapn")) {
                            f.this.f16510t = jSONObject.getInt("minapn");
                        }
                    } else {
                        file = file2;
                    }
                    if (this.f16517d == -1) {
                        file.exists();
                    }
                    long j2 = this.f16517d;
                    z10 = j2 != -1 && j2 + 86400000 <= System.currentTimeMillis();
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                j = -1;
            }
            if ((this.f16517d == j || z10) && c() && com.baidu.location.e.o.a(f.this.f16494a.b())) {
                this.f16518e = true;
                if (com.baidu.location.e.o.b()) {
                    return;
                }
                LocationService.a().postDelayed(new g(this), 1000L);
            }
        }

        private boolean c() {
            if (this.f16516b < 2) {
                return true;
            }
            if (this.c + 86400000 >= System.currentTimeMillis()) {
                return false;
            }
            this.f16516b = 0;
            this.c = -1L;
            return true;
        }

        @Override // com.baidu.location.e.g
        public void b() {
            this.k.clear();
            this.k.put("qt", "conf");
            this.k.put(TmpConstant.KEY_IOT_PERFORMANCE_EVENT_REQ, this.f16519f);
            this.f16842h = h.f16521a;
        }

        @Override // com.baidu.location.e.g
        public void a(boolean z10) {
            String str;
            String str2;
            String str3 = "ver";
            if (!z10 || (str = this.j) == null) {
                this.f16516b++;
                this.c = System.currentTimeMillis();
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    long j = jSONObject.has("ofl") ? jSONObject.getLong("ofl") : 0L;
                    String string = jSONObject.has("ver") ? jSONObject.getString("ver") : "1";
                    if ((j & 1) == 1) {
                        f.this.f16496d = true;
                    }
                    if ((j & 2) == 2) {
                        f.this.f16497e = true;
                    }
                    if ((j & 4) == 4) {
                        f.this.f16498f = true;
                    }
                    if ((j & 8) == 8) {
                        f.this.f16499g = true;
                    }
                    if ((j & 16) == 16) {
                        f.this.f16500h = true;
                    }
                    if ((j & 32) == 32) {
                        f.this.j = true;
                    }
                    if ((j & 64) == 64) {
                        f.this.k = true;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    if (jSONObject.has("cplist")) {
                        f.this.f16501i = jSONObject.getString("cplist").split(";");
                        jSONObject2.put("cplist", jSONObject.getString("cplist"));
                    }
                    if (jSONObject.has("bklist")) {
                        f.this.a(jSONObject.getString("bklist").split(";"));
                    }
                    String str4 = "poiup";
                    String str5 = "addrup";
                    if (jSONObject.has("para")) {
                        str2 = string;
                        try {
                            JSONObject jSONObject3 = jSONObject.getJSONObject("para");
                            if (jSONObject3.has("rgcgp")) {
                                f.this.f16502l = jSONObject3.getInt("rgcgp");
                            }
                            if (jSONObject3.has("addrup")) {
                                f.this.f16504n = jSONObject3.getInt("addrup");
                            }
                            if (jSONObject3.has("poiup")) {
                                f.this.f16503m = jSONObject3.getInt("poiup");
                            }
                            if (jSONObject3.has("oflp")) {
                                JSONObject jSONObject4 = jSONObject3.getJSONObject("oflp");
                                if (jSONObject4.has("0")) {
                                    f.this.f16505o = jSONObject4.getDouble("0");
                                }
                                if (jSONObject4.has("1")) {
                                    f.this.f16506p = jSONObject4.getDouble("1");
                                }
                                if (jSONObject4.has("2")) {
                                    f.this.f16507q = jSONObject4.getDouble("2");
                                }
                                if (jSONObject4.has("3")) {
                                    f.this.f16508r = jSONObject4.getDouble("3");
                                }
                                if (jSONObject4.has("4")) {
                                    f.this.f16509s = jSONObject4.getDouble("4");
                                }
                            } else {
                                str4 = "poiup";
                                str5 = "addrup";
                            }
                            if (jSONObject3.has("onlt")) {
                                JSONObject jSONObject5 = jSONObject3.getJSONObject("onlt");
                                if (jSONObject5.has("0")) {
                                    f.this.f16514z = jSONObject5.getLong("0");
                                }
                                if (jSONObject5.has("1")) {
                                    f.this.f16513y = jSONObject5.getLong("1");
                                }
                                if (jSONObject5.has("2")) {
                                    f.this.f16512v = jSONObject5.getLong("2");
                                }
                                if (jSONObject5.has("3")) {
                                    f.this.w = jSONObject5.getLong("3");
                                }
                                if (jSONObject5.has("4")) {
                                    f.this.x = jSONObject5.getLong("4");
                                }
                            }
                            if (jSONObject3.has("minapn")) {
                                f.this.f16510t = jSONObject3.getInt("minapn");
                            }
                        } catch (Exception unused) {
                            this.f16516b++;
                            this.c = System.currentTimeMillis();
                        }
                    } else {
                        str2 = string;
                        str3 = "ver";
                        str4 = "poiup";
                        str5 = "addrup";
                    }
                    jSONObject2.put("ol", f.this.f16496d);
                    jSONObject2.put("olv2", f.this.k);
                    jSONObject2.put(ak.f23982h, f.this.f16497e);
                    jSONObject2.put(ViewProps.ON, f.this.f16498f);
                    jSONObject2.put("wn", f.this.f16499g);
                    jSONObject2.put("oc", f.this.f16500h);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.f16517d = jCurrentTimeMillis;
                    jSONObject2.put(az.aH, jCurrentTimeMillis);
                    jSONObject2.put(str3, str2);
                    jSONObject2.put("rgcon", f.this.j);
                    jSONObject2.put("rgcgp", f.this.f16502l);
                    JSONObject jSONObject6 = new JSONObject();
                    jSONObject6.put("0", f.this.f16505o);
                    jSONObject6.put("1", f.this.f16506p);
                    jSONObject6.put("2", f.this.f16507q);
                    jSONObject6.put("3", f.this.f16508r);
                    jSONObject6.put("4", f.this.f16509s);
                    jSONObject2.put("oflp", jSONObject6);
                    JSONObject jSONObject7 = new JSONObject();
                    jSONObject7.put("0", f.this.f16514z);
                    jSONObject7.put("1", f.this.f16513y);
                    jSONObject7.put("2", f.this.f16512v);
                    jSONObject7.put("3", f.this.w);
                    jSONObject7.put("4", f.this.x);
                    jSONObject2.put("onlt", jSONObject7);
                    jSONObject2.put(str5, f.this.f16504n);
                    jSONObject2.put(str4, f.this.f16503m);
                    jSONObject2.put("minapn", f.this.f16510t);
                    File file = new File(f.this.f16494a.c(), "ofl.config");
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    FileWriter fileWriter = new FileWriter(file);
                    fileWriter.write(jSONObject2.toString());
                    fileWriter.close();
                } catch (Exception unused2) {
                }
            }
            this.f16518e = false;
        }
    }

    public f(h hVar, SQLiteDatabase sQLiteDatabase) {
        this.f16494a = hVar;
        this.f16495b = sQLiteDatabase;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            try {
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS BLACK (name VARCHAR(100) PRIMARY KEY);");
            } catch (Exception unused) {
            }
        }
        g();
    }

    public double b() {
        return this.f16505o;
    }

    public double c() {
        return this.f16506p;
    }

    public double d() {
        return this.f16507q;
    }

    public double e() {
        return this.f16508r;
    }

    public double f() {
        return this.f16509s;
    }

    public void g() {
        a aVar = this.c;
        if (aVar != null) {
            aVar.a();
        }
    }

    public int n() {
        return this.f16502l;
    }

    public int p() {
        return this.f16504n;
    }

    public int q() {
        return this.f16503m;
    }

    public int a() {
        return this.f16510t;
    }

    public boolean h() {
        return this.f16496d;
    }

    public boolean i() {
        return this.f16498f;
    }

    public boolean j() {
        return this.f16499g;
    }

    public boolean k() {
        return this.f16497e;
    }

    public boolean l() {
        return this.j;
    }

    public boolean m() {
        return this.f16511u;
    }

    public String[] o() {
        return this.f16501i;
    }

    public long a(String str) {
        if (str.equals("2G")) {
            return this.f16512v;
        }
        if (str.equals("3G")) {
            return this.w;
        }
        if (str.equals("4G")) {
            return this.x;
        }
        if (str.equals("WIFI")) {
            return this.f16513y;
        }
        if (str.equals("unknown")) {
            return this.f16514z;
        }
        return 5000L;
    }

    public void a(String[] strArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i3 = 0; i3 < strArr.length; i3++) {
            if (i3 > 0) {
                stringBuffer.append(",");
            }
            stringBuffer.append("(\"");
            stringBuffer.append(strArr[i3]);
            stringBuffer.append("\")");
        }
        SQLiteDatabase sQLiteDatabase = this.f16495b;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen() || stringBuffer.length() <= 0) {
            return;
        }
        Locale locale = Locale.US;
        try {
            this.f16495b.execSQL(androidx.compose.foundation.text.o.C("INSERT OR IGNORE INTO BLACK VALUES ", stringBuffer.toString(), ";"));
        } catch (Exception unused) {
        }
    }
}
