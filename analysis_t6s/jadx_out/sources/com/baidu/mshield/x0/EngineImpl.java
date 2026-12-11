package com.baidu.mshield.x0;

import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.baidu.mshield.x0.b.g;
import com.baidu.mshield.x0.b.i;
import com.baidu.mshield.x0.receiver.ReceiverWork;
import java.util.HashMap;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class EngineImpl {
    public static final String KEY_ACCOUNT_ID = "aid";
    public static final String KEY_ANDROID_ID = "arid";
    public static final String KEY_ANDROID_LEVEL = "arl";
    public static final String KEY_ANDROID_VERSION = "arv";
    public static final String KEY_CUID = "cuid";
    public static final String KEY_MODEL = "mod";
    public static final String KEY_PACKAGE = "p";
    public static final String KEY_SENSOR_LIST = "sl";
    public static final String KEY_SIGNATURE = "s";
    public static final String KEY_WIFI_STATE = "ws";
    public static boolean isUnload = false;
    public static Context mContext = null;
    public static String sAppkey = "";
    private static EngineImpl sInstance = null;
    public static boolean sIsArm = true;
    public static boolean sIsX86 = false;
    public static String sSecKey = "";
    public String ids = "{}";
    private IntentFilter mSecAlarmFilter;
    private IntentFilter mSecSystemFilter;
    private com.baidu.mshield.x0.j.a pref;
    private ReceiverWork secReceiver;
    private com.baidu.mshield.x0.j.c sofirePreferences;
    public static final HashMap<String, String> PROPERTY_MAP = new HashMap<>();
    public static int sScreenStatus = 1;
    public static String sLoadVersion = d.c;
    public static String secName = d.f18481d;
    public static String secPackageName = d.f18479a;

    private EngineImpl(Context context) {
        mContext = context;
        this.pref = new com.baidu.mshield.x0.j.a(context);
        this.sofirePreferences = new com.baidu.mshield.x0.j.c(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doInit(int i3, boolean z10) {
        try {
            isUnload = false;
            com.baidu.mshield.x0.b.d.m(mContext);
            com.baidu.xclient.gdid.a.a(mContext, sAppkey, sSecKey);
            this.pref.e(sLoadVersion);
            registerReceiver();
            com.baidu.mshield.x0.b.b.a(mContext, true);
            initReport();
            setAlarms();
            com.baidu.mshield.x0.a.a.a(mContext);
            com.baidu.mshield.x0.a.d.a(mContext);
            com.baidu.mshield.x6.EngineImpl.getInstance(mContext).init(i3, z10);
            com.baidu.mshield.x6.EngineImpl.getInstance(mContext).setSecImpl(new e());
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
        }
    }

    public static synchronized EngineImpl getInstance(Context context) {
        try {
            if (sInstance == null) {
                sInstance = new EngineImpl(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return sInstance;
    }

    private void handleTokenLogic() {
        try {
            if (com.baidu.mshield.x0.b.d.a(mContext, "plc95", false, this.pref)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                com.baidu.mshield.x6.a.b bVar = new com.baidu.mshield.x6.a.b(mContext);
                String strF = bVar.F();
                int iL = bVar.L();
                int iM = bVar.M();
                JSONArray jSONArray = TextUtils.isEmpty(strF) ? new JSONArray() : new JSONArray(strF);
                if (jSONArray.length() + 1 > iL) {
                    jSONArray.remove(0);
                }
                StringBuilder sb2 = new StringBuilder();
                int i3 = iM + 1;
                sb2.append(i3);
                sb2.append(MqttTopic.MULTI_LEVEL_WILDCARD);
                sb2.append(this.sofirePreferences.a());
                sb2.append(MqttTopic.MULTI_LEVEL_WILDCARD);
                sb2.append(jCurrentTimeMillis);
                jSONArray.put(sb2.toString());
                bVar.m(i3);
                bVar.v(jSONArray.toString());
                String strB = this.sofirePreferences.b();
                long j = this.pref.j();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                com.baidu.mshield.x0.b.c cVar = new com.baidu.mshield.x0.b.c();
                com.baidu.mshield.x0.b.d.a(mContext, "plc95", cVar, this.pref);
                long j2 = ((long) cVar.f18466d) * 60000;
                if (TextUtils.isEmpty(strB)) {
                    new com.baidu.mshield.x0.f.a().a(mContext, 6, 1, j2);
                    this.pref.d(jCurrentTimeMillis2);
                } else if (jCurrentTimeMillis2 - j >= j2) {
                    this.sofirePreferences.a(strB);
                    this.sofirePreferences.b("");
                    this.pref.d(jCurrentTimeMillis2);
                    new com.baidu.mshield.x0.f.a().a(mContext, 6, 1, j2);
                }
            }
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
        }
    }

    private void initReport() {
        com.baidu.mshield.x0.b.a.d.a().a(new b(this));
    }

    private void registerReceiver() {
        try {
            this.secReceiver = new ReceiverWork();
            if (this.mSecAlarmFilter == null) {
                IntentFilter intentFilter = new IntentFilter();
                this.mSecAlarmFilter = intentFilter;
                intentFilter.addAction("com.baidu.mshield.x0.alarm.action");
                mContext.registerReceiver(this.secReceiver, this.mSecAlarmFilter);
            }
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
        }
    }

    private void setAlarms() {
        long jCurrentTimeMillis;
        try {
            com.baidu.mshield.x0.j.a aVar = new com.baidu.mshield.x0.j.a(mContext);
            com.baidu.mshield.x0.b.b.a(mContext, false);
            long jI = aVar.i();
            if (jI == 0) {
                jCurrentTimeMillis = ((long) com.baidu.mshield.x0.b.b.a(mContext)) * 60000;
                aVar.c(System.currentTimeMillis() + jCurrentTimeMillis);
            } else {
                jCurrentTimeMillis = jI - System.currentTimeMillis();
                if (jCurrentTimeMillis < 0) {
                    jCurrentTimeMillis = 50;
                }
            }
            com.baidu.mshield.x0.b.b.a(mContext, jCurrentTimeMillis);
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
        }
    }

    public int adm(String str) {
        return 0;
    }

    public int aen(String str) {
        return 0;
    }

    public String getAidFWM() {
        return g.b(mContext);
    }

    public String getIccFWM() {
        return "";
    }

    public String getIds() {
        return this.ids;
    }

    public String getImeFWM() {
        return "";
    }

    public String getImsFWM() {
        return "";
    }

    public String getMaFWM() {
        return "";
    }

    public String getNui() {
        return i.a(mContext);
    }

    public String getPropertyByType(String str) {
        try {
            HashMap<String, String> map = PROPERTY_MAP;
            if (map.size() <= 0) {
                return "";
            }
            synchronized (map) {
                try {
                    if (!map.containsKey(str)) {
                        return "";
                    }
                    return map.get(str);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            com.baidu.mshield.x0.b.d.a(th2);
            return "";
        }
    }

    public int gpol() {
        return com.baidu.mshield.x0.h.a.a(mContext).a((com.baidu.mshield.x0.h.a.InterfaceC0105a) null, false);
    }

    public String gtdid() {
        try {
            return com.baidu.xclient.gdid.a.b();
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
            return "";
        }
    }

    public String ice() {
        return ice(-1);
    }

    public synchronized boolean init(int i3, boolean z10) {
        new Thread(new a(this, i3, z10)).start();
        return true;
    }

    public String mqa(int i3, String str, int i10) {
        return "";
    }

    public void reportAlive() {
        com.baidu.mshield.x0.b.d.k(mContext);
    }

    public void sendWMCrashLog(int i3) {
        try {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("0", i3);
            jSONArray.put(jSONObject);
            com.baidu.mshield.x0.b.d.a(mContext, jSONArray, "1001133");
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
        }
    }

    public void setPkgNameVersion(String str, String str2) {
        try {
            com.baidu.mshield.b.c.a.b("p : " + str + " : v : " + str2);
            com.baidu.mshield.x6.EngineImpl.getInstance(mContext).setPkgNameVersion(str, str2);
            if (!TextUtils.isEmpty(str)) {
                d.f18479a = str;
            }
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            sLoadVersion = str2;
            this.pref.e(str2);
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
        }
    }

    public void setRunStatus(int i3) {
        try {
            this.pref.a(i3);
            com.baidu.mshield.x6.EngineImpl.getInstance(mContext).setRunStatus(i3);
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
        }
    }

    public void setSecurityVerifyInfo(String str, String str2, HashMap<String, String> map) {
        try {
            com.baidu.mshield.b.c.a.b("a : " + str + " s : " + str2);
            com.baidu.mshield.x6.EngineImpl.getInstance(mContext).setSecurityVerifyInfo(str, str2, map);
            com.baidu.xclient.gdid.a.a(mContext, str, str2, map);
            sAppkey = str;
            sSecKey = str2;
            if (map != null) {
                HashMap<String, String> map2 = PROPERTY_MAP;
                synchronized (map2) {
                    map2.putAll(map);
                }
            }
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
        }
    }

    public Boolean stop() {
        return Boolean.TRUE;
    }

    public void ud(HashMap<String, String> map) {
        if (map != null) {
            try {
                if (map.size() == 0) {
                    return;
                }
                synchronized (PROPERTY_MAP) {
                    try {
                        for (String str : map.keySet()) {
                            PROPERTY_MAP.put(str, map.get(str));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                com.baidu.mshield.x6.EngineImpl.getInstance(mContext).ud(map);
            } catch (Throwable th2) {
                com.baidu.mshield.x0.b.d.a(th2);
            }
        }
    }

    public void unload() {
        try {
            mContext.unregisterReceiver(this.secReceiver);
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
        }
        com.baidu.mshield.x0.b.b.b(mContext);
        stop();
        com.baidu.mshield.x0.c.a.a().b();
        com.baidu.xclient.gdid.a.c();
        com.baidu.mshield.x0.b.a.d.a().b();
        com.baidu.mshield.x6.EngineImpl.getInstance(mContext).unload();
        isUnload = true;
    }

    public String uqi() {
        return "";
    }

    public String xgz(String str) {
        return "";
    }

    public String ice(int i3) {
        return ice("", i3);
    }

    public String ice(String str, int i3) {
        return ice(str, i3, "");
    }

    public String ice(String str, int i3, String str2) {
        handleTokenLogic();
        return com.baidu.mshield.x0.e.a.a(mContext, str, i3, str2);
    }

    public void setBusy(boolean z10) {
    }
}
