package com.baidu.mshield.x6.d;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.x6.EngineImpl;
import java.util.Iterator;
import java.util.List;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f18553a;

    public h(Context context, int i3) {
        this.f18553a = context;
    }

    public JSONObject a() {
        try {
            return b();
        } catch (Throwable th) {
            a(th);
            return null;
        }
    }

    public final JSONObject b() {
        Throwable th;
        String strOptString;
        String str;
        String str2;
        String str3;
        String strOptString2 = "";
        try {
            JSONObject jSONObjectA = com.baidu.xclient.gdid.a.a();
            com.baidu.mshield.b.c.a.a("praseJsonData jsonObject=" + jSONObjectA);
            if (jSONObjectA != null) {
                com.baidu.mshield.x6.a.b bVar = new com.baidu.mshield.x6.a.b(this.f18553a);
                jSONObjectA.put("15004", com.baidu.mshield.x6.e.f.a());
                jSONObjectA.put("15101", EngineImpl.getInstance(this.f18553a).getPropertyByType(EngineImpl.KEY_CUID));
                jSONObjectA.put("15110", EngineImpl.getInstance(this.f18553a).getPropertyByType("aid"));
                jSONObjectA.put("15018", EngineImpl.getInstance(this.f18553a).getPropertyByType(EngineImpl.KEY_OAID));
                String propertyByType = EngineImpl.getInstance(this.f18553a).getPropertyByType("sl");
                jSONObjectA.put("07001", propertyByType);
                jSONObjectA.put("02037", com.baidu.mshield.x6.e.f.i(this.f18553a) ? "1" : "0");
                jSONObjectA.put("17001", com.baidu.mshield.x6.b.b.b());
                jSONObjectA.put("06005", a(this.f18553a));
                com.baidu.mshield.b.c.a.b("07001 sensor list=" + propertyByType);
                try {
                    jSONObjectA.put("15100", com.baidu.mshield.x6.e.f.h(this.f18553a));
                    boolean zA = a.a(this.f18553a, com.baidu.mshield.x6.a.b.f18528n);
                    jSONObjectA.put("15090", zA && a.a(this.f18553a, com.baidu.mshield.x6.a.b.f18528n, "2", true) ? "1" : "0");
                    jSONObjectA.put("15093", zA ? "1" : "0");
                    jSONObjectA.put("15099", bVar.P() ? "0" : "1");
                } catch (Throwable th2) {
                    com.baidu.mshield.x6.e.f.a(th2);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("3", EngineImpl.getInstance(this.f18553a).getPropertyByType("p"));
                jSONObject.put("4", EngineImpl.getInstance(this.f18553a).getPropertyByType("s"));
                EngineImpl.getInstance(this.f18553a).getSecApi().a(this.f18553a, jSONObject);
                jSONObjectA.put("1011105", jSONObject);
                try {
                    String strE = com.baidu.mshield.x6.e.f.e(this.f18553a);
                    if (TextUtils.isEmpty(strE)) {
                        str3 = "";
                        str2 = str3;
                    } else {
                        JSONObject jSONObject2 = new JSONObject(strE);
                        String strOptString3 = jSONObject2.optString("1");
                        if (TextUtils.isEmpty(strOptString3)) {
                            str = "";
                        } else {
                            str = new String(com.baidu.mshield.b.a.c.b(Base64.decode(strOptString3.getBytes(), 0)), "utf-8");
                            com.baidu.mshield.b.c.a.a("getJsonDataPart18 ungzDrf : ".concat(str));
                        }
                        try {
                            strOptString = jSONObject2.optString("3");
                            try {
                                strOptString2 = jSONObject2.optString("2");
                            } catch (Throwable th3) {
                                th = th3;
                                com.baidu.mshield.x6.e.f.a(th);
                                try {
                                    jSONObjectA.put("15094", com.baidu.mshield.x6.e.f.b(th));
                                } catch (Throwable th4) {
                                    com.baidu.mshield.x6.e.f.a(th4);
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            strOptString = "";
                        }
                        str2 = strOptString;
                        str3 = strOptString2;
                        strOptString2 = str;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    strOptString = "";
                    str = strOptString;
                }
                jSONObjectA.put("15091", TextUtils.isEmpty(strOptString2) ? "0" : "1");
                jSONObjectA.put("15082", str3 + MqttTopic.MULTI_LEVEL_WILDCARD + bVar.v());
                jSONObjectA.put("15083", str2);
                if (!TextUtils.isEmpty(strOptString2)) {
                    com.baidu.mshield.b.c.a.a("real machine sig is not empty");
                    com.baidu.mshield.b.c.a.a("getEmulatorResultPolicy datas===".concat(strOptString2));
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    List<String> listA = com.baidu.mshield.x6.b.a.a(strOptString2);
                    jSONObjectA.put("d0005", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    JSONArray jSONArray = new JSONArray();
                    if (listA != null && listA.size() > 0) {
                        Iterator<String> it = listA.iterator();
                        while (it.hasNext()) {
                            jSONArray.put(it.next());
                        }
                        com.baidu.mshield.b.c.a.a("getEmulatorResult 15084===" + jSONArray);
                    }
                    jSONObjectA.put("15084", jSONArray);
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    JSONObject jSONObjectF = com.baidu.mshield.x6.b.a.f(strOptString2);
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    com.baidu.mshield.b.c.a.a("cpp param 2 result : " + jSONObjectF);
                    jSONObjectA.put("d0006", String.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis2));
                    jSONObjectA.put("15085", jSONObjectF);
                }
                if (a.a(this.f18553a, com.baidu.mshield.x6.a.b.f18529o)) {
                    String strJ = com.baidu.mshield.x6.e.f.j(this.f18553a);
                    if (!TextUtils.isEmpty(strJ)) {
                        com.baidu.mshield.b.c.a.a("getEmulatorResultPolicy===" + strJ);
                        List<String> listA2 = com.baidu.mshield.x6.b.a.a(strJ);
                        JSONArray jSONArray2 = new JSONArray();
                        if (listA2 != null && listA2.size() > 0) {
                            Iterator<String> it2 = listA2.iterator();
                            while (it2.hasNext()) {
                                jSONArray2.put(it2.next());
                            }
                            com.baidu.mshield.b.c.a.a("getEmulatorResult 14001===" + jSONArray2);
                        }
                        jSONObjectA.put("14001", jSONArray2);
                    }
                }
                jSONObjectA.put("15086", com.baidu.mshield.x6.e.f.e() + MqttTopic.MULTI_LEVEL_WILDCARD + com.baidu.mshield.x6.e.f.d());
            }
            return jSONObjectA;
        } catch (Throwable th7) {
            a(th7);
            return null;
        }
    }

    public final void a(Throwable th) {
        com.baidu.mshield.x6.e.f.a(th);
    }

    public static String a(Context context) {
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver == null) {
                return null;
            }
            String stringExtra = intentRegisterReceiver.getStringExtra("technology");
            return TextUtils.isEmpty(stringExtra) ? "unknown" : stringExtra;
        } catch (Exception e10) {
            com.baidu.mshield.x6.e.f.a(e10);
            return null;
        }
    }
}
