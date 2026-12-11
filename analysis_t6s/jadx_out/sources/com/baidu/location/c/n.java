package com.baidu.location.c;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final enum n extends l.b {
    public n(String str, int i3, String str2, String str3, String str4, int i10, int i11) {
        super(str, i3, str2, str3, str4, i10, i11);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0148  */
    @Override // com.baidu.location.c.l.b
    public List<String> a(JSONObject jSONObject, String str, int i3) {
        JSONArray jSONArray;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Iterator<String> it;
        String str7;
        Iterator<String> it2;
        boolean z10;
        String str8 = "y2";
        String str9 = "x2";
        String str10 = "y1";
        String str11 = "x1";
        String str12 = "st";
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
                        String string = jSONObject2.has(str12) ? jSONObject2.getString(str12) : null;
                        try {
                            Double dValueOf = jSONObject2.has(str11) ? Double.valueOf(jSONObject2.getDouble(str11)) : null;
                            try {
                                Double dValueOf2 = jSONObject2.has(str10) ? Double.valueOf(jSONObject2.getDouble(str10)) : null;
                                try {
                                    Double dValueOf3 = jSONObject2.has(str9) ? Double.valueOf(jSONObject2.getDouble(str9)) : null;
                                    try {
                                        Double dValueOf4 = jSONObject2.has(str8) ? Double.valueOf(jSONObject2.getDouble(str8)) : null;
                                        if (string == null || dValueOf == null || dValueOf2 == null || dValueOf3 == null || dValueOf4 == null) {
                                            str7 = str8;
                                        } else {
                                            str7 = str8;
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
                                                stringBuffer2.append("\",");
                                                stringBuffer2.append(dValueOf);
                                                stringBuffer2.append(",");
                                                stringBuffer2.append(dValueOf2);
                                                stringBuffer2.append(",");
                                                stringBuffer2.append(dValueOf3);
                                                stringBuffer2.append(",");
                                                stringBuffer2.append(dValueOf4);
                                                stringBuffer2.append(")");
                                            } catch (JSONException unused3) {
                                            }
                                            if (i10 % 50 == 49 || stringBuffer2.length() <= 0) {
                                                z10 = false;
                                            } else {
                                                Locale locale = Locale.US;
                                                arrayList.add("INSERT OR REPLACE INTO RGCROAD VALUES " + stringBuffer2.toString());
                                                z10 = false;
                                                stringBuffer2.setLength(0);
                                            }
                                            i10++;
                                            str12 = str12;
                                            str11 = str11;
                                            str10 = str10;
                                            str9 = str9;
                                            itKeys = it2;
                                            str8 = str7;
                                        }
                                    } catch (JSONException unused4) {
                                    }
                                } catch (JSONException unused5) {
                                    str7 = str8;
                                    str9 = str9;
                                }
                            } catch (JSONException unused6) {
                                str7 = str8;
                                str9 = str9;
                                str10 = str10;
                            }
                        } catch (JSONException unused7) {
                            str7 = str8;
                            str9 = str9;
                            str10 = str10;
                            str11 = str11;
                        }
                    } catch (JSONException unused8) {
                        str7 = str8;
                        str9 = str9;
                        str10 = str10;
                        str11 = str11;
                        str12 = str12;
                    }
                    it2 = itKeys;
                    if (i10 % 50 == 49) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    i10++;
                    str12 = str12;
                    str11 = str11;
                    str10 = str10;
                    str9 = str9;
                    itKeys = it2;
                    str8 = str7;
                }
                str2 = str8;
                str3 = str9;
                str4 = str10;
                str5 = str11;
                str6 = str12;
                it = itKeys;
                if (stringBuffer2.length() > 0) {
                    Locale locale2 = Locale.US;
                    arrayList.add("INSERT OR REPLACE INTO RGCROAD VALUES " + stringBuffer2.toString());
                }
            } else {
                str2 = str8;
                str3 = str9;
                str4 = str10;
                str5 = str11;
                str6 = str12;
                it = itKeys;
            }
            str12 = str6;
            str11 = str5;
            str10 = str4;
            str9 = str3;
            itKeys = it;
            str8 = str2;
        }
        if (stringBuffer.length() > 0) {
            Locale locale3 = Locale.US;
            arrayList.add("INSERT OR REPLACE INTO RGCUPDATE VALUES " + ((Object) stringBuffer));
        }
        Locale locale4 = Locale.US;
        arrayList.add("DELETE FROM RGCROAD WHERE _id NOT IN (SELECT _id FROM RGCROAD LIMIT " + i3 + ");");
        return arrayList;
    }
}
