package com.baidu.location.developerextra;

import android.net.wifi.WifiConfiguration;
import android.os.Handler;
import android.util.Base64;
import com.baidu.location.Jni;
import com.baidu.location.b.x;
import com.baidu.location.d.m;
import com.baidu.location.e.o;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Object f16774a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static g f16775b;
    private Handler c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f16776d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f16777e = 24;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f16778f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f16779g = 0;

    public class a extends com.baidu.location.e.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f16781b = false;
        private int c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private JSONArray f16782d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private JSONArray f16783e = null;

        public a() {
            this.k = new HashMap();
        }

        @Override // com.baidu.location.e.g
        public void a(boolean z10) {
            JSONObject jSONObject;
            boolean z11;
            if (z10 && this.j != null) {
                try {
                    jSONObject = new JSONObject(this.j);
                    z11 = true;
                } catch (Exception unused) {
                    jSONObject = null;
                    z11 = false;
                }
                if (z11 && jSONObject != null) {
                    try {
                        jSONObject.put("tt", System.currentTimeMillis());
                        jSONObject.put("data", this.f16783e);
                        try {
                            File file = new File(g.this.f16776d, "wcnf.dat");
                            if (!file.exists()) {
                                file.createNewFile();
                            }
                            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file, false));
                            bufferedWriter.write(new String(Base64.encode(jSONObject.toString().getBytes(), 0), "UTF-8"));
                            bufferedWriter.flush();
                            bufferedWriter.close();
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
            this.f16781b = false;
        }

        @Override // com.baidu.location.e.g
        public void b() {
            this.f16842h = o.d();
            this.k.clear();
            this.k.put("qt", "cltrw");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("data", this.f16782d);
                jSONObject.put("frt", this.c);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            String strEncodeOfflineLocationUpdateRequest = Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
            this.k.put("cltr[0]", "" + strEncodeOfflineLocationUpdateRequest);
            this.k.put("cfg", 1);
            this.k.put("info", Jni.encode(com.baidu.location.e.b.a().c()));
            this.k.put("trtm", String.format(Locale.CHINA, "%d", Long.valueOf(System.currentTimeMillis())));
        }

        public void a(boolean z10, JSONArray jSONArray, JSONArray jSONArray2) {
            if (this.f16781b) {
                return;
            }
            this.f16781b = true;
            if (z10) {
                this.c = 1;
            } else {
                this.c = 0;
            }
            this.f16782d = jSONArray;
            this.f16783e = jSONArray2;
            ExecutorService executorServiceC = x.a().c();
            if (executorServiceC != null) {
                a(executorServiceC, o.d());
            } else {
                e(o.d());
            }
        }
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f16784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f16785b;

        public b(String str, int i3) {
            this.f16784a = str;
            this.f16785b = i3;
        }
    }

    public static g a() {
        g gVar;
        synchronized (f16774a) {
            try {
                if (f16775b == null) {
                    f16775b = new g();
                }
                gVar = f16775b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e5 A[Catch: Exception -> 0x00dc, TryCatch #0 {Exception -> 0x00dc, blocks: (B:4:0x0010, B:53:0x00e5, B:54:0x00eb, B:56:0x00fb, B:59:0x010d, B:61:0x0113, B:62:0x0121, B:64:0x0127, B:89:0x01ba, B:67:0x0148, B:69:0x014e, B:71:0x0155, B:73:0x015b, B:74:0x0160, B:76:0x0166, B:78:0x0186, B:81:0x0196, B:82:0x019b, B:47:0x00d8), top: B:93:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00fb A[Catch: Exception -> 0x00dc, TryCatch #0 {Exception -> 0x00dc, blocks: (B:4:0x0010, B:53:0x00e5, B:54:0x00eb, B:56:0x00fb, B:59:0x010d, B:61:0x0113, B:62:0x0121, B:64:0x0127, B:89:0x01ba, B:67:0x0148, B:69:0x014e, B:71:0x0155, B:73:0x015b, B:74:0x0160, B:76:0x0166, B:78:0x0186, B:81:0x0196, B:82:0x019b, B:47:0x00d8), top: B:93:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x010b  */
    /* JADX WARN: Code duplicated, block: B:59:0x010d A[Catch: Exception -> 0x00dc, TryCatch #0 {Exception -> 0x00dc, blocks: (B:4:0x0010, B:53:0x00e5, B:54:0x00eb, B:56:0x00fb, B:59:0x010d, B:61:0x0113, B:62:0x0121, B:64:0x0127, B:89:0x01ba, B:67:0x0148, B:69:0x014e, B:71:0x0155, B:73:0x015b, B:74:0x0160, B:76:0x0166, B:78:0x0186, B:81:0x0196, B:82:0x019b, B:47:0x00d8), top: B:93:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0146  */
    /* JADX WARN: Code duplicated, block: B:67:0x0148 A[Catch: Exception -> 0x00dc, TryCatch #0 {Exception -> 0x00dc, blocks: (B:4:0x0010, B:53:0x00e5, B:54:0x00eb, B:56:0x00fb, B:59:0x010d, B:61:0x0113, B:62:0x0121, B:64:0x0127, B:89:0x01ba, B:67:0x0148, B:69:0x014e, B:71:0x0155, B:73:0x015b, B:74:0x0160, B:76:0x0166, B:78:0x0186, B:81:0x0196, B:82:0x019b, B:47:0x00d8), top: B:93:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b8 A[ADDED_TO_REGION] */
    public void d() {
        boolean z10;
        HashMap map;
        List<b> listA;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        if (this.f16776d != null) {
            try {
                File file = new File(this.f16776d, "wcnf.dat");
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean z11 = true;
                z11 = false;
                if (file.exists()) {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                        StringBuffer stringBuffer = new StringBuffer();
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            } else {
                                stringBuffer.append(line);
                            }
                            map = null;
                            e.printStackTrace();
                            if (!z10) {
                                this.f16777e *= 4;
                            }
                            if (System.currentTimeMillis() - jCurrentTimeMillis > this.f16777e * 3600000) {
                                listA = a(m.a().d());
                                if (jCurrentTimeMillis != 0) {
                                    if (listA != null || listA.size() <= 0) {
                                        jSONArray = null;
                                    } else {
                                        jSONArray = new JSONArray();
                                        if (map != null && map.size() > 0) {
                                            jSONArray2 = null;
                                            for (b bVar : listA) {
                                                JSONObject jSONObject = new JSONObject();
                                                jSONObject.put("ssid", bVar.f16784a);
                                                jSONObject.put("num", bVar.f16785b);
                                                jSONArray.put(jSONObject);
                                                if (!map.containsKey(bVar.f16784a) || bVar.f16785b != ((b) map.get(bVar.f16784a)).f16785b) {
                                                    if (jSONArray2 == null) {
                                                        jSONArray2 = new JSONArray();
                                                    }
                                                    JSONObject jSONObject2 = new JSONObject();
                                                    jSONObject2.put("ssid", bVar.f16784a);
                                                    jSONObject2.put("num", bVar.f16785b);
                                                    jSONArray2.put(jSONObject2);
                                                }
                                            }
                                            z11 = false;
                                        }
                                    }
                                    jSONArray2 = null;
                                } else if (listA != null || listA.size() <= 0) {
                                    jSONArray = null;
                                    jSONArray2 = null;
                                } else {
                                    jSONArray2 = new JSONArray();
                                    JSONArray jSONArray3 = new JSONArray();
                                    for (b bVar2 : listA) {
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("ssid", bVar2.f16784a);
                                        jSONObject3.put("num", bVar2.f16785b);
                                        jSONArray2.put(jSONObject3);
                                        jSONArray3.put(jSONObject3);
                                    }
                                    jSONArray = jSONArray3;
                                }
                                if (jSONArray2 != null || jSONArray == null) {
                                }
                                a(z11, jSONArray2, jSONArray);
                                return;
                            }
                        }
                        bufferedReader.close();
                        String string = stringBuffer.toString();
                        if (string != null) {
                            JSONObject jSONObject4 = new JSONObject(new String(Base64.decode(string.getBytes(), 0)));
                            z10 = (jSONObject4.has("ison") && jSONObject4.getInt("ison") == 0) ? false : true;
                            try {
                                if (jSONObject4.has("cfg")) {
                                    JSONObject jSONObject5 = jSONObject4.getJSONObject("cfg");
                                    if (jSONObject5.has("frq")) {
                                        this.f16777e = jSONObject5.getInt("frq");
                                    }
                                }
                                if (jSONObject4.has("tt")) {
                                    jCurrentTimeMillis = jSONObject4.getLong("tt");
                                }
                                if (jSONObject4.has("data")) {
                                    JSONArray jSONArray4 = jSONObject4.getJSONArray("data");
                                    map = new HashMap();
                                    try {
                                        int length = jSONArray4.length();
                                        for (int i3 = 0; i3 < length; i3++) {
                                            JSONObject jSONObject6 = jSONArray4.getJSONObject(i3);
                                            if (jSONObject6.has("ssid") && jSONObject6.has("num")) {
                                                map.put(jSONObject6.getString("ssid"), new b(jSONObject6.getString("ssid"), jSONObject6.getInt("num")));
                                            }
                                        }
                                    } catch (Exception e10) {
                                        e = e10;
                                        e.printStackTrace();
                                    }
                                }
                            } catch (Exception e11) {
                                e = e11;
                                map = null;
                            }
                            if (!z10) {
                                this.f16777e *= 4;
                            }
                            if (System.currentTimeMillis() - jCurrentTimeMillis > this.f16777e * 3600000) {
                                listA = a(m.a().d());
                                if (jCurrentTimeMillis != 0) {
                                    if (listA != null) {
                                    }
                                    jSONArray = null;
                                    jSONArray2 = null;
                                } else if (listA != null) {
                                    jSONArray = null;
                                    jSONArray2 = null;
                                } else {
                                    jSONArray = null;
                                    jSONArray2 = null;
                                }
                                if (jSONArray2 != null) {
                                }
                            }
                        }
                        z10 = true;
                    } catch (Exception e12) {
                        e = e12;
                        z10 = true;
                    }
                } else {
                    z10 = true;
                    jCurrentTimeMillis = 0;
                }
                map = null;
                if (!z10) {
                    this.f16777e *= 4;
                }
                if (System.currentTimeMillis() - jCurrentTimeMillis > this.f16777e * 3600000) {
                    listA = a(m.a().d());
                    if (jCurrentTimeMillis != 0) {
                        if (listA != null) {
                        }
                        jSONArray = null;
                        jSONArray2 = null;
                    } else if (listA != null) {
                        jSONArray = null;
                        jSONArray2 = null;
                    } else {
                        jSONArray = null;
                        jSONArray2 = null;
                    }
                    if (jSONArray2 != null) {
                    }
                }
            } catch (Exception e13) {
                e13.printStackTrace();
            }
        }
    }

    public void c() {
        Handler handler;
        if (System.currentTimeMillis() - this.f16779g <= 3600000 || (handler = this.c) == null) {
            return;
        }
        handler.sendEmptyMessage(1);
        this.f16779g = System.currentTimeMillis();
    }

    private List<b> a(List<WifiConfiguration> list) {
        int iIntValue;
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (WifiConfiguration wifiConfiguration : list) {
            String str = wifiConfiguration.SSID;
            try {
                iIntValue = ((Integer) o.b(wifiConfiguration, "numAssociation")).intValue();
            } catch (Throwable unused) {
                iIntValue = 0;
            }
            if (iIntValue > 0 && str != null) {
                arrayList.add(new b(str, iIntValue));
            }
        }
        return arrayList;
    }

    public void b() {
        if (this.c == null) {
            this.c = new h(this);
        }
        this.f16776d = o.f();
    }

    private void a(boolean z10, JSONArray jSONArray, JSONArray jSONArray2) {
        if (this.f16778f == null) {
            this.f16778f = new a();
        }
        if (o.b()) {
            return;
        }
        this.f16778f.a(z10, jSONArray, jSONArray2);
    }
}
