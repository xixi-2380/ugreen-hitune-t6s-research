package com.baidu.location.indoor;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.util.Base64;
import com.baidu.mshield.x6.EngineImpl;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a extends com.baidu.location.e.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static HashMap<String, Long> f16914a = new HashMap<>();
    private static Object w = new Object();
    private static a x = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f16916d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f16918f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private InterfaceC0091a f16920s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Handler f16922u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Runnable f16923v;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f16915b = "https://loc.map.baidu.com/indoorlocbuildinginfo.php";
    private final SimpleDateFormat c = new SimpleDateFormat("yyyyMM");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f16921t = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private HashSet<String> f16919r = new HashSet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f16917e = false;

    /* JADX INFO: renamed from: com.baidu.location.indoor.a$a, reason: collision with other inner class name */
    public interface InterfaceC0091a {
        void a(boolean z10);
    }

    public a(Context context) {
        this.f16916d = context;
        this.k = new HashMap();
        this.f16922u = new Handler();
        this.f16923v = new b(this);
    }

    private Date d() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(2, -1);
        return calendar.getTime();
    }

    private void e() {
        try {
            File file = new File(this.f16916d.getCacheDir(), com.baidu.location.e.o.a((this.f16918f + this.c.format(d())).getBytes(), false));
            if (file.isFile()) {
                file.delete();
            }
        } catch (Exception unused) {
        }
    }

    private void f(String str) {
        try {
            FileWriter fileWriter = new FileWriter(new File(this.f16916d.getCacheDir(), "buildings"), true);
            fileWriter.write(str + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            fileWriter.flush();
            fileWriter.close();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    public void c() {
        this.f16918f = null;
        this.f16919r.clear();
    }

    private void c(String str) {
        for (String str2 : str.split(",")) {
            this.f16919r.add(str2.toLowerCase());
        }
    }

    private void d(String str) {
        try {
            FileWriter fileWriter = new FileWriter(new File(this.f16916d.getCacheDir(), com.baidu.location.e.o.a((this.f16918f + this.c.format(new Date())).getBytes(), false)));
            fileWriter.write(new String(Base64.encode(str.getBytes(), 0), "UTF-8"));
            fileWriter.flush();
            fileWriter.close();
        } catch (IOException unused) {
        }
    }

    @Override // com.baidu.location.e.g
    public void b() {
        this.f16842h = this.f16915b;
        this.k.clear();
        this.k.put(MapBundleKey.MapObjKey.OBJ_BID, "none");
        this.k.put("bldg", this.f16918f);
        this.k.put("mb", Build.MODEL);
        this.k.put("msdk", "2.0");
        this.k.put(EngineImpl.KEY_CUID, com.baidu.location.e.b.a().c);
        this.k.put("anchors", "v1");
    }

    private String a(Date date) {
        File file = new File(this.f16916d.getCacheDir(), com.baidu.location.e.o.a((this.f16918f + this.c.format(date)).getBytes(), false));
        if (!file.isFile()) {
            return null;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            String str = "";
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                str = str + line + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE;
            }
            bufferedReader.close();
            if (!str.equals("")) {
                return new String(Base64.decode(str.getBytes(), 0));
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public boolean b(String str) {
        HashSet<String> hashSet;
        return (this.f16918f == null || (hashSet = this.f16919r) == null || hashSet.isEmpty() || !this.f16919r.contains(str)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0040  */
    @Override // com.baidu.location.e.g
    public void a(boolean z10) {
        boolean z11;
        String str;
        String strOptString;
        if (!z10 || (str = this.j) == null) {
            z11 = false;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(new String(Base64.decode(str.getBytes(), 0)));
                if (!jSONObject.has("anchorinfo") || (strOptString = jSONObject.optString("anchorinfo")) == null || strOptString.equals("")) {
                    z11 = false;
                } else {
                    this.f16919r.clear();
                    c(strOptString);
                    d(strOptString);
                    try {
                        e();
                    } catch (Exception unused) {
                    }
                    z11 = true;
                }
            } catch (Exception unused2) {
            }
        }
        if (!z11 && this.f16921t == null) {
            this.f16921t = this.f16918f;
            this.f16922u.postDelayed(this.f16923v, 60000L);
        } else if (z11) {
            this.f16921t = null;
        } else {
            f(this.f16921t);
            this.f16921t = null;
            String strA = a(d());
            if (strA != null) {
                c(strA);
                InterfaceC0091a interfaceC0091a = this.f16920s;
                if (interfaceC0091a != null) {
                    interfaceC0091a.a(true);
                }
            }
        }
        this.f16917e = false;
        InterfaceC0091a interfaceC0091a2 = this.f16920s;
        if (interfaceC0091a2 != null) {
            interfaceC0091a2.a(z11);
        }
    }

    public boolean a() {
        HashSet<String> hashSet = this.f16919r;
        return (hashSet == null || hashSet.isEmpty()) ? false : true;
    }

    public boolean a(String str) {
        String str2 = this.f16918f;
        return (str2 == null || !str2.equalsIgnoreCase(str) || this.f16919r.isEmpty()) ? false : true;
    }

    public boolean a(String str, InterfaceC0091a interfaceC0091a) {
        if (!this.f16917e) {
            this.f16920s = interfaceC0091a;
            this.f16917e = true;
            this.f16918f = str;
            try {
                String strA = a(new Date());
                if (strA == null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (f16914a.get(str) == null || jCurrentTimeMillis - f16914a.get(str).longValue() > 86400000) {
                        f16914a.put(str, Long.valueOf(jCurrentTimeMillis));
                        ExecutorService executorServiceC = com.baidu.location.b.x.a().c();
                        if (executorServiceC != null) {
                            a(executorServiceC, this.f16915b);
                        } else {
                            e(this.f16915b);
                        }
                    }
                } else {
                    c(strA);
                    InterfaceC0091a interfaceC0091a2 = this.f16920s;
                    if (interfaceC0091a2 != null) {
                        interfaceC0091a2.a(true);
                    }
                    this.f16917e = false;
                }
            } catch (Exception unused) {
                this.f16917e = false;
            }
        }
        return false;
    }
}
