package com.baidu.location.c;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final enum o extends l.b {
    public o(String str, int i3, String str2, String str3, String str4, int i10, int i11) {
        super(str, i3, str2, str3, str4, i10, i11);
    }

    @Override // com.baidu.location.c.l.b
    public List<String> a(JSONObject jSONObject, String str, int i3) {
        JSONArray jSONArray;
        String str2;
        String str3;
        String str4;
        String str5;
        Iterator<String> it;
        String str6;
        Iterator<String> it2;
        boolean z10;
        String str7 = "y";
        String str8 = "x";
        String str9 = "stn";
        String str10 = "st";
        Iterator<String> itKeys = jSONObject.keys();
        ArrayList arrayList = new ArrayList();
        StringBuffer stringBuffer = new StringBuffer();
        while (itKeys.hasNext()) {
            StringBuffer stringBuffer2 = new StringBuffer();
            String next = itKeys.next();
            l.b.b(stringBuffer, next, str, 0);
            try {
                jSONArray = jSONObject.getJSONArray(next);
            } catch (JSONException unused) {
                jSONArray = null;
            }
            if (jSONArray != null) {
                int i10 = 0;
                while (i10 < jSONArray.length()) {
                    try {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                        String string = jSONObject2.has(str10) ? jSONObject2.getString(str10) : null;
                        try {
                            String string2 = jSONObject2.has(str9) ? jSONObject2.getString(str9) : null;
                            try {
                                Double dValueOf = jSONObject2.has(str8) ? Double.valueOf(jSONObject2.getDouble(str8)) : null;
                                try {
                                    Double dValueOf2 = jSONObject2.has(str7) ? Double.valueOf(jSONObject2.getDouble(str7)) : null;
                                    str6 = str7;
                                    if (stringBuffer2.length() > 0) {
                                        try {
                                            stringBuffer2.append(",");
                                        } catch (JSONException unused2) {
                                            it2 = itKeys;
                                        }
                                    }
                                    it2 = itKeys;
                                    try {
                                        stringBuffer2.append("(NULL,\"");
                                        stringBuffer2.append(next);
                                        stringBuffer2.append("\",\"");
                                        stringBuffer2.append(string);
                                        stringBuffer2.append("\",\"");
                                        stringBuffer2.append(string2);
                                        stringBuffer2.append("\",");
                                        stringBuffer2.append(dValueOf);
                                        stringBuffer2.append(",");
                                        stringBuffer2.append(dValueOf2);
                                        stringBuffer2.append(")");
                                    } catch (JSONException unused3) {
                                    }
                                } catch (JSONException unused4) {
                                    str6 = str7;
                                }
                            } catch (JSONException unused5) {
                                str6 = str7;
                                str8 = str8;
                            }
                        } catch (JSONException unused6) {
                            str6 = str7;
                            str8 = str8;
                            str9 = str9;
                        }
                    } catch (JSONException unused7) {
                        str6 = str7;
                        str8 = str8;
                        str9 = str9;
                        str10 = str10;
                    }
                    if (i10 % 50 != 49 || stringBuffer2.length() <= 0) {
                        z10 = false;
                    } else {
                        Locale locale = Locale.US;
                        arrayList.add("INSERT OR REPLACE INTO RGCSITE VALUES " + stringBuffer2.toString());
                        z10 = false;
                        stringBuffer2.setLength(0);
                    }
                    i10++;
                    str10 = str10;
                    str9 = str9;
                    str8 = str8;
                    itKeys = it2;
                    str7 = str6;
                }
                str2 = str7;
                str3 = str8;
                str4 = str9;
                str5 = str10;
                it = itKeys;
                if (stringBuffer2.length() > 0) {
                    Locale locale2 = Locale.US;
                    arrayList.add("INSERT OR REPLACE INTO RGCSITE VALUES " + stringBuffer2.toString());
                }
            } else {
                str2 = str7;
                str3 = str8;
                str4 = str9;
                str5 = str10;
                it = itKeys;
            }
            str10 = str5;
            str9 = str4;
            str8 = str3;
            itKeys = it;
            str7 = str2;
        }
        if (stringBuffer.length() > 0) {
            Locale locale3 = Locale.US;
            arrayList.add("INSERT OR REPLACE INTO RGCUPDATE VALUES " + ((Object) stringBuffer));
        }
        Locale locale4 = Locale.US;
        arrayList.add("DELETE FROM RGCSITE WHERE _id NOT IN (SELECT _id FROM RGCSITE LIMIT " + i3 + ");");
        return arrayList;
    }
}
