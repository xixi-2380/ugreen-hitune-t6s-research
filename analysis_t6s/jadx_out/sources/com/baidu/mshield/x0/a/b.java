package com.baidu.mshield.x0.a;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.baidu.mshield.x0.EngineImpl;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimerTask;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONObject f18447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f18448b;
    public final /* synthetic */ com.baidu.mshield.x0.j.a c;

    public b(JSONObject jSONObject, Context context, com.baidu.mshield.x0.j.a aVar) {
        this.f18447a = jSONObject;
        this.f18448b = context;
        this.c = aVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        String str;
        String str2;
        String str3;
        String str4 = "4";
        try {
            int iOptInt = this.f18447a.optInt("1", 0);
            String strOptString = this.f18447a.optString("4", "");
            String strOptString2 = this.f18447a.optString("5", "");
            String strOptString3 = this.f18447a.optString("6", "");
            int iOptInt2 = this.f18447a.has("7") ? this.f18447a.optJSONObject("7").optInt("1", 1) : 0;
            String strValueOf = String.valueOf(System.currentTimeMillis());
            com.baidu.mshield.b.c.a.b("detect app encryptStr====" + a.f18446a);
            String strB = com.baidu.xclient.gdid.a.b(a.f18446a);
            com.baidu.mshield.b.c.a.b("detect app decryptStr====" + strB);
            JSONObject jSONObject = !TextUtils.isEmpty(strB) ? new JSONObject(strB) : new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            String str5 = "8";
            String str6 = "0";
            if (jSONObject.length() > 0) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String str7 = strOptString2;
                    String next = itKeys.next();
                    String str8 = strOptString;
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                    JSONObject jSONObject3 = jSONObject;
                    String strOptString4 = jSONObjectOptJSONObject.optString("p");
                    String str9 = strValueOf;
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("f");
                    JSONObject jSONObject4 = new JSONObject();
                    JSONObject jSONObject5 = jSONObject2;
                    PackageInfo packageInfoA = c.a(this.f18448b, strOptString4);
                    if (packageInfoA != null) {
                        str2 = next;
                        if (iOptInt == 1) {
                            jSONObject4.put(str6, com.baidu.mshield.b.f.e.a(new File(packageInfoA.applicationInfo.sourceDir)));
                        }
                        jSONObject4.put("1", "1");
                        if (c.b(this.f18448b, strOptString4)) {
                            jSONObject4.put(str4, "1");
                        } else {
                            jSONObject4.put(str4, str6);
                        }
                        ArrayList arrayList = new ArrayList();
                        JSONObject jSONObject6 = new JSONObject();
                        str = str4;
                        if (jSONObjectOptJSONObject2 != null) {
                            Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                            while (itKeys2.hasNext()) {
                                iOptInt2 = iOptInt2;
                                StringBuffer stringBuffer = new StringBuffer();
                                str6 = str6;
                                String next2 = itKeys2.next();
                                str5 = str5;
                                String strOptString5 = jSONObjectOptJSONObject2.optString(next2);
                                if (!TextUtils.isEmpty(strOptString5)) {
                                    JSONObject jSONObject7 = jSONObjectOptJSONObject2;
                                    if (new File(strOptString5).exists()) {
                                        String[] strArrA = com.baidu.mshield.b.a.b.a(strOptString5);
                                        stringBuffer.append(strArrA[0]);
                                        stringBuffer.append(MqttTopic.MULTI_LEVEL_WILDCARD);
                                        stringBuffer.append(strArrA[1]);
                                        stringBuffer.append(MqttTopic.MULTI_LEVEL_WILDCARD);
                                        stringBuffer.append(strArrA[2]);
                                        stringBuffer.append(MqttTopic.MULTI_LEVEL_WILDCARD);
                                        stringBuffer.append(strArrA[3]);
                                    }
                                    arrayList.add(strOptString5);
                                    jSONObject6.put(next2, stringBuffer.toString());
                                    jSONObjectOptJSONObject2 = jSONObject7;
                                }
                            }
                        }
                        String str10 = str5;
                        JSONObject jSONObject8 = jSONObjectOptJSONObject2;
                        String str11 = str6;
                        int i3 = iOptInt2;
                        jSONObject4.put("3", String.valueOf(c.a(this.f18448b, strOptString4, arrayList)));
                        jSONObject4.put("5", jSONObject6.toString());
                        jSONObject4.put("6", packageInfoA.firstInstallTime);
                        jSONObject4.put("7", packageInfoA.lastUpdateTime);
                        if (jSONObject8 == null || jSONObject8.length() <= 0) {
                            str5 = str10;
                            str3 = str11;
                            jSONObject4.put(str5, str3);
                        } else {
                            str5 = str10;
                            jSONObject4.put(str5, "1");
                            str3 = str11;
                        }
                        jSONObject4.put("9", packageInfoA.versionName);
                        iOptInt2 = i3;
                        if (iOptInt2 == 1) {
                            String[] strArrC = c.c(this.f18448b, strOptString4);
                            for (int i10 = 0; i10 < strArrC.length; i10++) {
                                String str12 = strArrC[i10];
                                StringBuffer stringBuffer2 = new StringBuffer();
                                if (!TextUtils.isEmpty(str12)) {
                                    String[] strArrA2 = com.baidu.mshield.b.a.b.a(str12);
                                    stringBuffer2.append(strArrA2[0]);
                                    stringBuffer2.append(MqttTopic.MULTI_LEVEL_WILDCARD);
                                    stringBuffer2.append(strArrA2[1]);
                                    stringBuffer2.append(MqttTopic.MULTI_LEVEL_WILDCARD);
                                    stringBuffer2.append(strArrA2[2]);
                                    stringBuffer2.append(MqttTopic.MULTI_LEVEL_WILDCARD);
                                    stringBuffer2.append(strArrA2[3]);
                                }
                                jSONObject4.put(String.valueOf(i10 + 10), stringBuffer2.toString());
                            }
                        }
                    } else {
                        str = str4;
                        iOptInt = iOptInt;
                        str2 = next;
                        str3 = str6;
                        jSONObject4.put("1", str3);
                    }
                    jSONObject5.put(str2, jSONObject4);
                    jSONObject2 = jSONObject5;
                    str6 = str3;
                    strOptString = str8;
                    strOptString2 = str7;
                    jSONObject = jSONObject3;
                    strValueOf = str9;
                    iOptInt = iOptInt;
                    str4 = str;
                }
            }
            JSONObject jSONObject9 = jSONObject2;
            String str13 = strOptString;
            String str14 = strOptString2;
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject10 = new JSONObject();
            jSONObject10.put("3", jSONObject9);
            jSONObject10.put(str6, strValueOf);
            jSONObject10.put("5", str13);
            jSONObject10.put("6", str14);
            jSONObject10.put("7", strOptString3);
            jSONObject10.put(str5, EngineImpl.getInstance(this.f18448b).getPropertyByType("mod"));
            jSONArray.put(jSONObject10);
            com.baidu.mshield.b.c.a.b("handleNativeCollect: upArray=" + jSONArray);
            com.baidu.mshield.x0.b.d.b(this.f18448b, jSONArray, "1001159");
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(str13);
            stringBuffer3.append("_");
            stringBuffer3.append(str14);
            stringBuffer3.append("_");
            stringBuffer3.append(strOptString3);
            this.c.f(stringBuffer3.toString());
            a.f18446a = "";
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
        }
    }
}
