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
public final class e extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONObject f18451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f18452b;

    public e(JSONObject jSONObject, Context context) {
        this.f18451a = jSONObject;
        this.f18452b = context;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        String str;
        JSONObject jSONObject;
        String str2;
        int i3;
        String str3;
        boolean z10;
        String str4 = "4";
        try {
            int iOptInt = this.f18451a.optInt("1", 0);
            String strOptString = this.f18451a.optString("4", "");
            int iOptInt2 = this.f18451a.has("7") ? this.f18451a.optJSONObject("7").optInt("1", 1) : 0;
            String strValueOf = String.valueOf(System.currentTimeMillis());
            com.baidu.mshield.b.c.a.b("detect app encryptStr====" + d.f18450b);
            String strB = com.baidu.xclient.gdid.a.b(d.f18450b);
            com.baidu.mshield.b.c.a.b("detect app decryptStr====" + strB);
            JSONObject jSONObject2 = !TextUtils.isEmpty(strB) ? new JSONObject(strB) : new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            String str5 = "0";
            if (jSONObject2.length() > 0) {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Iterator<String> it = itKeys;
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(next);
                    JSONObject jSONObject4 = jSONObject2;
                    String strOptString2 = jSONObjectOptJSONObject.optString("p");
                    String str6 = strOptString;
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("f");
                    JSONObject jSONObject5 = new JSONObject();
                    String str7 = strValueOf;
                    PackageInfo packageInfoA = c.a(this.f18452b, strOptString2);
                    if (packageInfoA != null) {
                        jSONObject = jSONObject3;
                        if (iOptInt == 1) {
                            jSONObject5.put(str5, com.baidu.mshield.b.f.e.a(new File(packageInfoA.applicationInfo.sourceDir)));
                        }
                        jSONObject5.put("1", "1");
                        if (c.b(this.f18452b, strOptString2)) {
                            jSONObject5.put(str4, "1");
                        } else {
                            jSONObject5.put(str4, str5);
                        }
                        ArrayList arrayList = new ArrayList();
                        JSONObject jSONObject6 = new JSONObject();
                        str = str4;
                        if (jSONObjectOptJSONObject2 != null) {
                            Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                            while (itKeys2.hasNext()) {
                                next = next;
                                StringBuffer stringBuffer = new StringBuffer();
                                iOptInt2 = iOptInt2;
                                String next2 = itKeys2.next();
                                str5 = str5;
                                String strOptString3 = jSONObjectOptJSONObject2.optString(next2);
                                if (!TextUtils.isEmpty(strOptString3)) {
                                    JSONObject jSONObject7 = jSONObjectOptJSONObject2;
                                    if (new File(strOptString3).exists()) {
                                        String[] strArrA = com.baidu.mshield.b.a.b.a(strOptString3);
                                        stringBuffer.append(strArrA[0]);
                                        stringBuffer.append(MqttTopic.MULTI_LEVEL_WILDCARD);
                                        stringBuffer.append(strArrA[1]);
                                        stringBuffer.append(MqttTopic.MULTI_LEVEL_WILDCARD);
                                        stringBuffer.append(strArrA[2]);
                                        stringBuffer.append(MqttTopic.MULTI_LEVEL_WILDCARD);
                                        stringBuffer.append(strArrA[3]);
                                    }
                                    arrayList.add(strOptString3);
                                    jSONObject6.put(next2, stringBuffer.toString());
                                    jSONObjectOptJSONObject2 = jSONObject7;
                                }
                            }
                        }
                        String str8 = str5;
                        JSONObject jSONObject8 = jSONObjectOptJSONObject2;
                        int i10 = iOptInt2;
                        str3 = next;
                        jSONObject5.put("3", String.valueOf(c.a(this.f18452b, strOptString2, arrayList)));
                        jSONObject5.put("5", jSONObject6.toString());
                        jSONObject5.put("6", packageInfoA.firstInstallTime);
                        jSONObject5.put("7", packageInfoA.lastUpdateTime);
                        if (jSONObject8 == null || jSONObject8.length() <= 0) {
                            str2 = str8;
                            jSONObject5.put("8", str2);
                        } else {
                            jSONObject5.put("8", "1");
                            str2 = str8;
                        }
                        jSONObject5.put("9", packageInfoA.versionName);
                        i3 = i10;
                        if (i3 == 1) {
                            String[] strArrC = c.c(this.f18452b, strOptString2);
                            for (int i11 = 0; i11 < strArrC.length; i11++) {
                                String str9 = strArrC[i11];
                                StringBuffer stringBuffer2 = new StringBuffer();
                                if (!TextUtils.isEmpty(str9)) {
                                    String[] strArrA2 = com.baidu.mshield.b.a.b.a(str9);
                                    stringBuffer2.append(strArrA2[0]);
                                    stringBuffer2.append(MqttTopic.MULTI_LEVEL_WILDCARD);
                                    stringBuffer2.append(strArrA2[1]);
                                    stringBuffer2.append(MqttTopic.MULTI_LEVEL_WILDCARD);
                                    stringBuffer2.append(strArrA2[2]);
                                    stringBuffer2.append(MqttTopic.MULTI_LEVEL_WILDCARD);
                                    stringBuffer2.append(strArrA2[3]);
                                }
                                jSONObject5.put(String.valueOf(i11 + 10), stringBuffer2.toString());
                            }
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                    } else {
                        str = str4;
                        jSONObject = jSONObject3;
                        iOptInt = iOptInt;
                        str2 = str5;
                        i3 = iOptInt2;
                        str3 = next;
                        z10 = true;
                        jSONObject5.put("1", str2);
                    }
                    JSONObject jSONObject9 = jSONObject;
                    jSONObject9.put(str3, jSONObject5);
                    iOptInt2 = i3;
                    itKeys = it;
                    jSONObject2 = jSONObject4;
                    strOptString = str6;
                    strValueOf = str7;
                    iOptInt = iOptInt;
                    str5 = str2;
                    jSONObject3 = jSONObject9;
                    str4 = str;
                }
            }
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject10 = new JSONObject();
            jSONObject10.put("3", jSONObject3);
            jSONObject10.put(str5, strValueOf);
            jSONObject10.put("5", strOptString);
            jSONObject10.put("8", EngineImpl.getInstance(this.f18452b).getPropertyByType("mod"));
            jSONArray.put(jSONObject10);
            com.baidu.mshield.b.c.a.b("handleNativeCollect: upArray=" + jSONArray);
            com.baidu.mshield.x0.b.d.b(this.f18452b, jSONArray, "1001159");
        } catch (Throwable th) {
            com.baidu.mshield.x0.b.d.a(th);
        }
    }
}
