package com.quick.qt.analytics.autotrack;

import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class o {
    public static String a(JSONObject jSONObject, String str) throws JSONException {
        if (!jSONObject.has(str) || jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.getString(str);
    }

    private static void a(StringBuilder sb2, int i3) {
        for (int i10 = 0; i10 < i3; i10++) {
            try {
                sb2.append('\t');
            } catch (Exception e10) {
                e10.printStackTrace();
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x003e A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:4:0x0004, B:7:0x000c, B:8:0x0015, B:10:0x001b, B:18:0x0033, B:19:0x0036, B:35:0x006d, B:23:0x003e, B:24:0x0046, B:25:0x004a, B:27:0x004f, B:28:0x0058, B:31:0x005f, B:33:0x0068, B:34:0x006a, B:36:0x0071), top: B:40:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x004a A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:4:0x0004, B:7:0x000c, B:8:0x0015, B:10:0x001b, B:18:0x0033, B:19:0x0036, B:35:0x006d, B:23:0x003e, B:24:0x0046, B:25:0x004a, B:27:0x004f, B:28:0x0058, B:31:0x005f, B:33:0x0068, B:34:0x006a, B:36:0x0071), top: B:40:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x004f A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:4:0x0004, B:7:0x000c, B:8:0x0015, B:10:0x001b, B:18:0x0033, B:19:0x0036, B:35:0x006d, B:23:0x003e, B:24:0x0046, B:25:0x004a, B:27:0x004f, B:28:0x0058, B:31:0x005f, B:33:0x0068, B:34:0x006a, B:36:0x0071), top: B:40:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x006d A[SYNTHETIC] */
    public static String a(String str) {
        if (str != null) {
            try {
                if (!"".equals(str)) {
                    StringBuilder sb2 = new StringBuilder();
                    int i3 = 0;
                    char c = 0;
                    boolean z10 = false;
                    int i10 = 0;
                    while (i3 < str.length()) {
                        char cCharAt = str.charAt(i3);
                        if (cCharAt != '\"') {
                            if (cCharAt != ',') {
                                if (cCharAt != '{') {
                                    if (cCharAt == '}') {
                                        if (!z10) {
                                            sb2.append('\n');
                                            i10--;
                                            a(sb2, i10);
                                        }
                                        sb2.append(cCharAt);
                                    } else {
                                        switch (cCharAt) {
                                            case '[':
                                                sb2.append(cCharAt);
                                                if (!z10) {
                                                    sb2.append('\n');
                                                    i10++;
                                                    a(sb2, i10);
                                                }
                                                break;
                                            case '\\':
                                                break;
                                            case ']':
                                                if (!z10) {
                                                    sb2.append('\n');
                                                    i10--;
                                                    a(sb2, i10);
                                                }
                                                sb2.append(cCharAt);
                                                break;
                                            default:
                                                sb2.append(cCharAt);
                                                break;
                                        }
                                    }
                                } else {
                                    sb2.append(cCharAt);
                                    if (!z10) {
                                        sb2.append('\n');
                                        i10++;
                                        a(sb2, i10);
                                    }
                                }
                            } else {
                                sb2.append(cCharAt);
                                if (c != '\\' && !z10) {
                                    sb2.append('\n');
                                    a(sb2, i10);
                                }
                            }
                        } else {
                            if (c != '\\') {
                                z10 = !z10;
                            }
                            sb2.append(cCharAt);
                        }
                        i3++;
                        c = cCharAt;
                    }
                    return sb2.toString();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return "";
    }

    public static void a(JSONObject jSONObject, Map<String, Object> map) {
        if (map == null || jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObject.opt(next));
        }
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!jSONObject2.has(next)) {
                    Object obj = jSONObject.get(next);
                    if ((obj instanceof Date) && !"$time".equals(next)) {
                        jSONObject2.put(next, r.a((Date) obj, Locale.CHINA));
                    } else {
                        jSONObject2.put(next, obj);
                    }
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
