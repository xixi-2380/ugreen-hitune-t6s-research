package com.baidu.location.c;

import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final enum m extends l.b {
    public m(String str, int i3, String str2, String str3, String str4, int i10, int i11) {
        super(str, i3, str2, str3, str4, i10, i11);
    }

    @Override // com.baidu.location.c.l.b
    public List<String> a(JSONObject jSONObject, String str, int i3) {
        String str2;
        String str3 = "dist";
        String str4 = LinkFormat.CONTENT_TYPE;
        String str5 = "ctc";
        String str6 = "prov";
        String str7 = "cyc";
        String str8 = "cy";
        Iterator<String> itKeys = jSONObject.keys();
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Iterator<String> it = itKeys;
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                String string = jSONObject2.has(str8) ? jSONObject2.getString(str8) : null;
                try {
                    String string2 = jSONObject2.has(str7) ? jSONObject2.getString(str7) : null;
                    try {
                        String string3 = jSONObject2.has(str6) ? jSONObject2.getString(str6) : null;
                        try {
                            String string4 = jSONObject2.has(str5) ? jSONObject2.getString(str5) : null;
                            try {
                                String string5 = jSONObject2.has(str4) ? jSONObject2.getString(str4) : null;
                                try {
                                    String string6 = jSONObject2.has(str3) ? jSONObject2.getString(str3) : null;
                                    if (stringBuffer.length() > 0) {
                                        str2 = str3;
                                        try {
                                            stringBuffer.append(",");
                                        } catch (JSONException unused) {
                                        }
                                    } else {
                                        str2 = str3;
                                    }
                                    stringBuffer.append("(\"");
                                    stringBuffer.append(next);
                                    stringBuffer.append("\",\"");
                                    stringBuffer.append(string);
                                    stringBuffer.append("\",\"");
                                    stringBuffer.append(string2);
                                    stringBuffer.append("\",\"");
                                    stringBuffer.append(string3);
                                    stringBuffer.append("\",\"");
                                    stringBuffer.append(string5);
                                    stringBuffer.append("\",\"");
                                    stringBuffer.append(string4);
                                    stringBuffer.append("\",\"");
                                    stringBuffer.append(string6);
                                    stringBuffer.append("\",");
                                    stringBuffer.append(System.currentTimeMillis() / 1000);
                                    stringBuffer.append(",\"\")");
                                    try {
                                        l.b.b(stringBuffer2, next, str, 0);
                                    } catch (JSONException unused2) {
                                    }
                                } catch (JSONException unused3) {
                                    str2 = str3;
                                }
                            } catch (JSONException unused4) {
                                str2 = str3;
                                str4 = str4;
                            }
                        } catch (JSONException unused5) {
                            str2 = str3;
                            str4 = str4;
                            str5 = str5;
                        }
                    } catch (JSONException unused6) {
                        str2 = str3;
                        str4 = str4;
                        str5 = str5;
                        str6 = str6;
                    }
                } catch (JSONException unused7) {
                    str2 = str3;
                    str4 = str4;
                    str5 = str5;
                    str6 = str6;
                    str7 = str7;
                }
            } catch (JSONException unused8) {
                str2 = str3;
                str4 = str4;
                str5 = str5;
                str6 = str6;
                str7 = str7;
                str8 = str8;
            }
            if (i10 % 50 == 49 && stringBuffer.length() > 0) {
                Locale locale = Locale.US;
                arrayList.add("INSERT OR REPLACE INTO RGCAREA VALUES " + ((Object) stringBuffer));
                arrayList.add("INSERT OR REPLACE INTO RGCUPDATE VALUES " + ((Object) stringBuffer2));
                stringBuffer.setLength(0);
            }
            i10++;
            itKeys = it;
            str8 = str8;
            str3 = str2;
            str7 = str7;
            str6 = str6;
            str5 = str5;
            str4 = str4;
        }
        if (stringBuffer.length() > 0) {
            Locale locale2 = Locale.US;
            arrayList.add("INSERT OR REPLACE INTO RGCAREA VALUES " + ((Object) stringBuffer));
            arrayList.add("INSERT OR REPLACE INTO RGCUPDATE VALUES " + ((Object) stringBuffer2));
            stringBuffer.setLength(0);
        }
        Locale locale3 = Locale.US;
        arrayList.add("DELETE FROM RGCAREA WHERE gridkey NOT IN (SELECT gridkey FROM RGCAREA LIMIT " + i3 + ");");
        return arrayList;
    }
}
