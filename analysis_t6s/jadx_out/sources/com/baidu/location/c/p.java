package com.baidu.location.c;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final enum p extends l.b {
    public p(String str, int i3, String str2, String str3, String str4, int i10, int i11) {
        super(str, i3, str2, str3, str4, i10, i11);
    }

    @Override // com.baidu.location.c.l.b
    public List<String> a(JSONObject jSONObject, String str, int i3) {
        JSONArray jSONArray;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Iterator<String> it;
        String str8;
        int i10;
        String str9 = "y";
        String str10 = "x";
        String str11 = "rk";
        String str12 = "tp";
        String str13 = "ne";
        String str14 = MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID;
        Iterator<String> itKeys = jSONObject.keys();
        ArrayList arrayList = new ArrayList();
        StringBuffer stringBuffer = new StringBuffer();
        while (itKeys.hasNext()) {
            StringBuffer stringBuffer2 = new StringBuffer();
            String next = itKeys.next();
            l.b.b(stringBuffer, next, str, 1);
            try {
                jSONArray = jSONObject.getJSONArray(next);
            } catch (JSONException unused) {
                jSONArray = null;
            }
            if (jSONArray != null) {
                it = itKeys;
                int i11 = 0;
                while (i11 < jSONArray.length()) {
                    try {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                        String string = jSONObject2.has(str14) ? jSONObject2.getString(str14) : null;
                        try {
                            String string2 = jSONObject2.has(str13) ? jSONObject2.getString(str13) : null;
                            try {
                                String string3 = jSONObject2.has(str12) ? jSONObject2.getString(str12) : null;
                                try {
                                    Integer numValueOf = jSONObject2.has(str11) ? Integer.valueOf(jSONObject2.getInt(str11)) : null;
                                    try {
                                        Double dValueOf = jSONObject2.has(str10) ? Double.valueOf(jSONObject2.getDouble(str10)) : null;
                                        try {
                                            Double dValueOf2 = jSONObject2.has(str9) ? Double.valueOf(jSONObject2.getDouble(str9)) : null;
                                            str8 = str9;
                                            if (stringBuffer2.length() > 0) {
                                                try {
                                                    stringBuffer2.append(",");
                                                } catch (JSONException unused2) {
                                                    i10 = i11;
                                                }
                                            }
                                            i10 = i11;
                                            try {
                                                stringBuffer2.append("(\"");
                                                stringBuffer2.append(string);
                                                stringBuffer2.append("\",\"");
                                                stringBuffer2.append(next);
                                                stringBuffer2.append("\",\"");
                                                stringBuffer2.append(string2);
                                                stringBuffer2.append("\",\"");
                                                stringBuffer2.append(string3);
                                                stringBuffer2.append("\",");
                                                stringBuffer2.append(dValueOf);
                                                stringBuffer2.append(",");
                                                stringBuffer2.append(dValueOf2);
                                                stringBuffer2.append(",");
                                                stringBuffer2.append(numValueOf);
                                                stringBuffer2.append(")");
                                            } catch (JSONException unused3) {
                                            }
                                        } catch (JSONException unused4) {
                                            str8 = str9;
                                        }
                                    } catch (JSONException unused5) {
                                        str8 = str9;
                                        str10 = str10;
                                    }
                                } catch (JSONException unused6) {
                                    str8 = str9;
                                    str10 = str10;
                                    str11 = str11;
                                }
                            } catch (JSONException unused7) {
                                str8 = str9;
                                str10 = str10;
                                str11 = str11;
                                str12 = str12;
                            }
                        } catch (JSONException unused8) {
                            str8 = str9;
                            str10 = str10;
                            str11 = str11;
                            str12 = str12;
                            str13 = str13;
                        }
                    } catch (JSONException unused9) {
                        str8 = str9;
                        str10 = str10;
                        str11 = str11;
                        str12 = str12;
                        str13 = str13;
                        str14 = str14;
                    }
                    if (i10 % 50 == 49) {
                        Locale locale = Locale.US;
                        arrayList.add("INSERT OR REPLACE INTO RGCPOI VALUES " + stringBuffer2.toString());
                        stringBuffer2.setLength(0);
                    }
                    i11 = i10 + 1;
                    str14 = str14;
                    str13 = str13;
                    str12 = str12;
                    str11 = str11;
                    str10 = str10;
                    str9 = str8;
                }
                str2 = str9;
                str3 = str10;
                str4 = str11;
                str5 = str12;
                str6 = str13;
                str7 = str14;
                if (stringBuffer2.length() > 0) {
                    Locale locale2 = Locale.US;
                    arrayList.add("INSERT OR REPLACE INTO RGCPOI VALUES " + stringBuffer2.toString());
                }
            } else {
                str2 = str9;
                str3 = str10;
                str4 = str11;
                str5 = str12;
                str6 = str13;
                str7 = str14;
                it = itKeys;
            }
            itKeys = it;
            str14 = str7;
            str13 = str6;
            str12 = str5;
            str11 = str4;
            str10 = str3;
            str9 = str2;
        }
        if (stringBuffer.length() > 0) {
            Locale locale3 = Locale.US;
            arrayList.add("INSERT OR REPLACE INTO RGCUPDATE VALUES " + ((Object) stringBuffer));
        }
        Locale locale4 = Locale.US;
        arrayList.add("DELETE FROM RGCPOI WHERE pid NOT IN (SELECT pid FROM RGCPOI LIMIT " + i3 + ");");
        return arrayList;
    }
}
