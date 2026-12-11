package com.quick.qt.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import com.quick.qt.analytics.CoreProtocol;
import com.quick.qt.commonsdk.debug.UMLog;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.framework.UMEnvelopeBuild;
import com.quick.qt.commonsdk.framework.UMWorkDispatch;
import com.quick.qt.commonsdk.service.UMGlobalContext;
import com.quick.qt.commonsdk.statistics.common.HelperUtils;
import com.quick.qt.commonsdk.statistics.common.MLog;
import com.quick.qt.commonsdk.statistics.common.ULog;
import com.quick.qt.commonsdk.statistics.internal.PreferenceWrapper;
import com.quick.qt.commonsdk.utils.UMUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f24560a = "fs_lc_tl_uapp";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f24561g = "-1";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Context f24562h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f24563b;
    private final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f24564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f24565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f24566f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private JSONObject f24567i;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final y f24568a = new y();

        private a() {
        }
    }

    public static y a(Context context) {
        if (f24562h == null && context != null) {
            f24562h = context.getApplicationContext();
        }
        return a.f24568a;
    }

    private void b(Context context) {
        try {
            String string = PreferenceWrapper.getDefault(context).getString(f24560a, null);
            if (!TextUtils.isEmpty(string)) {
                this.f24567i = new JSONObject(string);
            }
            a();
        } catch (Exception unused) {
        }
    }

    private void c(Context context) {
        try {
            if (this.f24567i != null) {
                PreferenceWrapper.getDefault(f24562h).edit().putString(f24560a, this.f24567i.toString()).commit();
            }
        } catch (Throwable unused) {
        }
    }

    private y() {
        this.f24563b = 1024;
        this.c = 4096;
        this.f24564d = 1024;
        this.f24565e = 256;
        this.f24566f = 100;
        this.f24567i = null;
        try {
            b(f24562h);
        } catch (Throwable unused) {
        }
    }

    private boolean c(String str) {
        if (str == null) {
            return true;
        }
        try {
            return str.trim().getBytes().length <= 1024;
        } catch (Exception unused) {
            return false;
        }
    }

    public void a(String str, String str2, long j, int i3, String str3, String str4, String str5) {
        String strA;
        try {
            if (!a(str)) {
                UMLog.aq(p.f24452l, 0, "\\|");
                return;
            }
            if (Arrays.asList(j.bw).contains(str)) {
                MLog.e("key is " + str + ", please check key, illegal");
                UMLog.aq(p.f24453m, 0, "\\|");
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", str);
            jSONObject.put("ts", jCurrentTimeMillis);
            if (j > 0) {
                jSONObject.put("duration", j);
            }
            jSONObject.put("__t", o.f24398a);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put(j.f24305U, str2);
            }
            jSONObject.put("track_type", Integer.toString(0));
            if (UMUtils.isMainProgress(f24562h)) {
                strA = ah.a().d(UMGlobalContext.getAppContext(f24562h));
            } else {
                strA = ah.a().a(UMGlobalContext.getAppContext(f24562h), jCurrentTimeMillis);
            }
            if (TextUtils.isEmpty(strA)) {
                strA = f24561g;
            }
            jSONObject.put("__i", strA);
            if (!TextUtils.isEmpty(str3)) {
                try {
                    JSONObject jSONObject2 = new JSONObject(str3);
                    if (jSONObject2.length() > 0) {
                        jSONObject.put(j.aZ, jSONObject2);
                    }
                } catch (JSONException unused) {
                }
            }
            if (!TextUtils.isEmpty(str4)) {
                try {
                    JSONObject jSONObject3 = new JSONObject(str4);
                    if (jSONObject3.length() > 0) {
                        jSONObject.put(j.f24316bb, jSONObject3);
                    }
                } catch (JSONException unused2) {
                }
            }
            if (!TextUtils.isEmpty(str5)) {
                try {
                    JSONArray jSONArray = new JSONArray(str5);
                    if (jSONArray.length() > 0) {
                        jSONObject.put(j.bc, jSONArray);
                    }
                } catch (JSONException unused3) {
                }
            }
            jSONObject.put(j.aK, 0);
            jSONObject.put(j.aL, UMGlobalContext.getInstance(f24562h).getProcessName(f24562h));
            a();
            JSONObject jSONObject4 = this.f24567i;
            if (jSONObject4 != null && jSONObject4.has(str) && !((Boolean) this.f24567i.get(str)).booleanValue()) {
                jSONObject.put(j.aD, 1);
                this.f24567i.put(str, true);
                c(f24562h);
            }
            Context context = f24562h;
            UMWorkDispatch.sendEvent(context, 4097, CoreProtocol.getInstance(context), jSONObject);
        } catch (Throwable unused4) {
        }
    }

    private boolean c(Map<String, Object> map) {
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        if (!a(entry.getKey())) {
                            UMLog.aq(p.f24450h, 0, "\\|");
                            return false;
                        }
                        if (entry.getValue() != null && (entry.getValue() instanceof String)) {
                            if (j.bm.equals(entry.getKey())) {
                                if (!c(entry.getValue().toString())) {
                                    UMLog.aq(p.f24431P, 0, "\\|");
                                    return false;
                                }
                            } else if (!b(entry.getValue().toString())) {
                                UMLog.aq(p.j, 0, "\\|");
                                return false;
                            }
                        }
                    }
                    return true;
                }
            } catch (Exception unused) {
                return true;
            }
        }
        UMLog.aq(p.f24449g, 0, "\\|");
        return false;
    }

    private boolean b(String str) {
        if (str == null) {
            return true;
        }
        try {
            if (str.trim().getBytes().length <= 4096) {
                return true;
            }
        } catch (Exception unused) {
        }
        MLog.e("value is " + str + ", please check value, illegal");
        return false;
    }

    private void b(Map<String, Object> map) {
        try {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (entry.getValue() == null) {
                    arrayList.add(entry.getKey());
                }
            }
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                String str = (String) arrayList.get(i3);
                if (map.containsKey(str)) {
                    map.remove(str);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:157:0x03b1 A[Catch: all -> 0x0260, TryCatch #0 {all -> 0x0260, blocks: (B:59:0x0168, B:61:0x016e, B:63:0x0176, B:74:0x01c9, B:76:0x0264, B:77:0x0277, B:79:0x027d, B:81:0x0293, B:83:0x029b, B:85:0x029f, B:87:0x02a3, B:89:0x02a7, B:91:0x02ab, B:93:0x02af, B:96:0x02b9, B:99:0x02c7, B:101:0x02cb, B:103:0x02d1, B:104:0x02d5, B:105:0x02db, B:107:0x02de, B:108:0x02e6, B:149:0x039a, B:151:0x039e, B:153:0x03a3, B:154:0x03a8, B:155:0x03ae, B:157:0x03b1, B:159:0x03b5, B:109:0x02f1, B:111:0x02f5, B:113:0x02fb, B:114:0x0300, B:115:0x0306, B:117:0x0309, B:118:0x0311, B:119:0x031c, B:121:0x0320, B:123:0x0326, B:124:0x032b, B:125:0x0331, B:127:0x0334, B:128:0x033c, B:129:0x0346, B:131:0x034a, B:133:0x0350, B:134:0x0355, B:135:0x035b, B:137:0x035e, B:138:0x0367, B:139:0x0371, B:141:0x0375, B:143:0x037b, B:144:0x0380, B:145:0x0386, B:147:0x0389, B:148:0x0391), top: B:328:0x0168 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x03b5 A[Catch: all -> 0x0260, TRY_LEAVE, TryCatch #0 {all -> 0x0260, blocks: (B:59:0x0168, B:61:0x016e, B:63:0x0176, B:74:0x01c9, B:76:0x0264, B:77:0x0277, B:79:0x027d, B:81:0x0293, B:83:0x029b, B:85:0x029f, B:87:0x02a3, B:89:0x02a7, B:91:0x02ab, B:93:0x02af, B:96:0x02b9, B:99:0x02c7, B:101:0x02cb, B:103:0x02d1, B:104:0x02d5, B:105:0x02db, B:107:0x02de, B:108:0x02e6, B:149:0x039a, B:151:0x039e, B:153:0x03a3, B:154:0x03a8, B:155:0x03ae, B:157:0x03b1, B:159:0x03b5, B:109:0x02f1, B:111:0x02f5, B:113:0x02fb, B:114:0x0300, B:115:0x0306, B:117:0x0309, B:118:0x0311, B:119:0x031c, B:121:0x0320, B:123:0x0326, B:124:0x032b, B:125:0x0331, B:127:0x0334, B:128:0x033c, B:129:0x0346, B:131:0x034a, B:133:0x0350, B:134:0x0355, B:135:0x035b, B:137:0x035e, B:138:0x0367, B:139:0x0371, B:141:0x0375, B:143:0x037b, B:144:0x0380, B:145:0x0386, B:147:0x0389, B:148:0x0391), top: B:328:0x0168 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:164:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:165:0x03c6 A[Catch: all -> 0x076b, TryCatch #7 {all -> 0x076b, blocks: (B:166:0x03cb, B:162:0x03bf, B:165:0x03c6, B:167:0x03ce, B:168:0x03db, B:169:0x03f3, B:171:0x03f9, B:172:0x040a, B:174:0x040e, B:175:0x041f, B:177:0x0423, B:179:0x042b, B:180:0x0430, B:181:0x044c, B:183:0x0452, B:185:0x0458, B:186:0x045f, B:188:0x0463, B:193:0x0493, B:189:0x0483, B:192:0x048c, B:194:0x0496, B:196:0x04a3, B:197:0x04ba, B:199:0x04be, B:200:0x04ce, B:202:0x04d2, B:204:0x04dc, B:205:0x04ea, B:206:0x04f4, B:207:0x04fe, B:208:0x050d, B:210:0x0517, B:212:0x051e, B:234:0x057f, B:236:0x0586, B:255:0x05c6, B:257:0x05ce, B:259:0x05f1, B:262:0x05fb, B:264:0x0604, B:266:0x0611, B:267:0x0616, B:269:0x061c, B:271:0x0629, B:272:0x062e, B:274:0x0634, B:276:0x0641, B:279:0x064c, B:281:0x0652, B:283:0x0659, B:292:0x06a1, B:294:0x06a8, B:296:0x06b0, B:298:0x06be, B:299:0x06ce, B:301:0x06f0, B:303:0x0703, B:305:0x0709, B:307:0x0717, B:309:0x071d, B:311:0x072b, B:310:0x0722, B:312:0x072e, B:314:0x0736, B:315:0x0741, B:317:0x075b, B:318:0x0760, B:291:0x068a, B:258:0x05dd, B:214:0x0524, B:215:0x0531, B:217:0x0537, B:219:0x0545, B:221:0x0549, B:223:0x054d, B:225:0x0551, B:227:0x0555, B:230:0x055a, B:231:0x056f, B:232:0x0579), top: B:341:0x03cb, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:360:0x03db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x03a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:0x03a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:0x039e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x01bb  */
    public void a(String str, Map<String, Object> map, long j, String str2, String str3, String str4, Map<String, Object> map2, Map<String, Object> map3, Map<String, Object> map4) {
        boolean z10;
        String str5;
        JSONObject jSONObject;
        String strA;
        Object obj;
        JSONObject jSONObject2;
        String str6;
        String[] strArr;
        JSONArray jSONArray;
        int i3;
        String str7;
        try {
            boolean zIsMainProgress = UMUtils.isMainProgress(f24562h);
            String str8 = UMRTLog.RTLOG_TAG;
            if (zIsMainProgress) {
                z10 = false;
            } else {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "[子进程]事件id: " + str);
                z10 = true;
            }
            boolean z11 = z10;
            String str9 = "\\|";
            if (!a(str)) {
                UMLog.aq(p.f24448f, 0, "\\|");
                return;
            }
            if (c(map)) {
                if (map.size() > 256) {
                    MLog.e("map size is " + map.size() + ", please check");
                    return;
                }
                if (Arrays.asList(j.bw).contains(str)) {
                    MLog.e("key is " + str + ", please check key, illegal");
                    UMLog.aq(p.f24445b, 0, "\\|");
                    return;
                }
                if (z11) {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "[子进程]事件参数合法,事件id: " + str);
                }
                JSONObject jSONObject3 = new JSONObject();
                String str10 = "";
                if (map2 != null && map2.size() > 0 && map2.containsKey(j.ar)) {
                    str10 = (String) map2.get(j.ar);
                }
                jSONObject3.put("id", str);
                if (map2 == null || !map2.containsKey(j.bd)) {
                    jSONObject3.put("ts", System.currentTimeMillis());
                } else {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "H5桥接事件，不生成事件ts字段");
                }
                if (j > 0) {
                    jSONObject3.put("duration", j);
                }
                jSONObject3.put("__t", o.f24398a);
                ULog.i("befort ekv map, event is " + jSONObject3.toString());
                if (map.containsKey("$$_ignore")) {
                    map.remove("$$_ignore");
                }
                if (map.containsKey(j.f24304T)) {
                    map.remove(j.f24304T);
                }
                b(map);
                if (map2 != null && map2.size() > 0 && map2.containsKey(j.f24305U)) {
                    try {
                        jSONObject3.put(j.f24305U, (String) map2.get(j.f24305U));
                        map2.remove(j.f24305U);
                    } catch (Throwable unused) {
                    }
                }
                if (map2 != null) {
                    try {
                        if (map2.size() <= 0 || !map2.containsKey(j.f24297M)) {
                            str5 = j.aq;
                            jSONObject = jSONObject3;
                        } else if (!com.quick.qt.analytics.autotrack.b.f23764s.equalsIgnoreCase(str10) && !com.quick.qt.analytics.autotrack.b.f23765t.equalsIgnoreCase(str10)) {
                            String str11 = (String) map2.get(j.f24297M);
                            String str12 = (String) map2.get(j.f24296L);
                            map2.remove(j.f24297M);
                            map2.remove(j.f24296L);
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put(j.f24297M, str11);
                            jSONObject4.put(j.f24296L, str12);
                            jSONObject3.put(j.aq, jSONObject4);
                            if (map2.containsKey(j.ao)) {
                                JSONObject jSONObject5 = (JSONObject) map2.get(j.ao);
                                map2.remove(j.ao);
                                if (jSONObject5 != null) {
                                    UMUtils.JSonObj2Map(jSONObject5, map);
                                }
                            }
                            str5 = j.aq;
                            jSONObject = jSONObject3;
                        } else {
                            String str13 = (String) map2.get(j.f24296L);
                            map2.remove(j.f24296L);
                            String str14 = (String) map2.get(j.as);
                            map2.remove(j.as);
                            String str15 = (String) map2.get(j.f24297M);
                            map2.remove(j.f24297M);
                            String str16 = (String) map2.get(j.ax);
                            map2.remove(j.ax);
                            String str17 = (String) map2.get(j.at);
                            map2.remove(j.at);
                            String str18 = (String) map2.get(j.av);
                            map2.remove(j.av);
                            String str19 = (String) map2.get(j.au);
                            map2.remove(j.au);
                            String str20 = (String) map2.get(j.aw);
                            map2.remove(j.aw);
                            JSONObject jSONObject6 = new JSONObject();
                            jSONObject6.put(j.f24296L, str13);
                            jSONObject6.put(j.as, str14);
                            jSONObject6.put(j.f24297M, str15);
                            jSONObject6.put(j.ax, str16);
                            jSONObject6.put(j.at, str17);
                            jSONObject6.put(j.av, str18);
                            jSONObject6.put(j.au, str19);
                            jSONObject6.put(j.aw, str20);
                            str5 = j.aq;
                            JSONObject jSONObject7 = jSONObject3;
                            jSONObject7.put(str5, jSONObject6);
                            jSONObject = jSONObject7;
                        }
                    } catch (Throwable unused2) {
                        return;
                    }
                } else {
                    str5 = j.aq;
                    jSONObject = jSONObject3;
                }
                JSONObject jSONObject8 = new JSONObject();
                Locale locale = UMUtils.getLocale(f24562h);
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    if (!Arrays.asList(j.bw).contains(entry.getKey())) {
                        Object value = entry.getValue();
                        if (!(value instanceof String) && !(value instanceof Integer) && !(value instanceof Long) && !(value instanceof Short) && !(value instanceof Float) && !(value instanceof Double) && !(value instanceof Boolean)) {
                            if (value.getClass().isArray()) {
                                if (value instanceof int[]) {
                                    int[] iArr = (int[]) value;
                                    if (iArr.length > 100) {
                                        MLog.e("please check key or value, size overlength!");
                                    } else {
                                        JSONArray jSONArray2 = new JSONArray();
                                        for (int i10 : iArr) {
                                            jSONArray2.put(i10);
                                        }
                                        jSONObject8.put(entry.getKey(), jSONArray2);
                                        if (value instanceof String[]) {
                                            strArr = (String[]) value;
                                            if (strArr.length > 100) {
                                                MLog.e("please check key or value, size overlength!");
                                            } else {
                                                jSONArray = new JSONArray();
                                                for (i3 = 0; i3 < strArr.length; i3++) {
                                                    str7 = strArr[i3];
                                                    if (str7 == null) {
                                                        MLog.e("please check array, null item!");
                                                    } else if (b(str7)) {
                                                        jSONArray.put(strArr[i3]);
                                                    }
                                                    try {
                                                    } catch (Throwable unused3) {
                                                        return;
                                                    }
                                                }
                                                jSONObject8.put(entry.getKey(), jSONArray);
                                            }
                                        } else {
                                            MLog.e("please check key or value, illegal key or value: " + entry);
                                        }
                                    }
                                } else if (value instanceof double[]) {
                                    double[] dArr = (double[]) value;
                                    if (dArr.length > 100) {
                                        MLog.e("please check key or value, size overlength!");
                                    } else {
                                        JSONArray jSONArray3 = new JSONArray();
                                        for (double d10 : dArr) {
                                            jSONArray3.put(d10);
                                        }
                                        jSONObject8.put(entry.getKey(), jSONArray3);
                                        if (value instanceof String[]) {
                                            strArr = (String[]) value;
                                            if (strArr.length > 100) {
                                                MLog.e("please check key or value, size overlength!");
                                            } else {
                                                jSONArray = new JSONArray();
                                                while (i3 < strArr.length) {
                                                    str7 = strArr[i3];
                                                    if (str7 == null) {
                                                        MLog.e("please check array, null item!");
                                                    } else if (b(str7)) {
                                                        jSONArray.put(strArr[i3]);
                                                    }
                                                }
                                                jSONObject8.put(entry.getKey(), jSONArray);
                                            }
                                        } else {
                                            MLog.e("please check key or value, illegal key or value: " + entry);
                                        }
                                    }
                                } else if (value instanceof long[]) {
                                    long[] jArr = (long[]) value;
                                    if (jArr.length > 100) {
                                        MLog.e("please check key or value, size overlength!");
                                    } else {
                                        JSONArray jSONArray4 = new JSONArray();
                                        for (long j2 : jArr) {
                                            jSONArray4.put(j2);
                                        }
                                        jSONObject8.put(entry.getKey(), jSONArray4);
                                        if (value instanceof String[]) {
                                            strArr = (String[]) value;
                                            if (strArr.length > 100) {
                                                MLog.e("please check key or value, size overlength!");
                                            } else {
                                                jSONArray = new JSONArray();
                                                while (i3 < strArr.length) {
                                                    str7 = strArr[i3];
                                                    if (str7 == null) {
                                                        MLog.e("please check array, null item!");
                                                    } else if (b(str7)) {
                                                        jSONArray.put(strArr[i3]);
                                                    }
                                                }
                                                jSONObject8.put(entry.getKey(), jSONArray);
                                            }
                                        } else {
                                            MLog.e("please check key or value, illegal key or value: " + entry);
                                        }
                                    }
                                } else if (value instanceof float[]) {
                                    float[] fArr = (float[]) value;
                                    if (fArr.length > 100) {
                                        MLog.e("please check key or value, size overlength!");
                                    } else {
                                        JSONArray jSONArray5 = new JSONArray();
                                        for (float f10 : fArr) {
                                            jSONArray5.put(f10);
                                        }
                                        jSONObject8.put(entry.getKey(), jSONArray5);
                                        if (value instanceof String[]) {
                                            strArr = (String[]) value;
                                            if (strArr.length > 100) {
                                                MLog.e("please check key or value, size overlength!");
                                            } else {
                                                jSONArray = new JSONArray();
                                                while (i3 < strArr.length) {
                                                    str7 = strArr[i3];
                                                    if (str7 == null) {
                                                        MLog.e("please check array, null item!");
                                                    } else if (b(str7)) {
                                                        jSONArray.put(strArr[i3]);
                                                    }
                                                }
                                                jSONObject8.put(entry.getKey(), jSONArray);
                                            }
                                        } else {
                                            MLog.e("please check key or value, illegal key or value: " + entry);
                                        }
                                    }
                                } else {
                                    if (value instanceof short[]) {
                                        short[] sArr = (short[]) value;
                                        if (sArr.length > 100) {
                                            MLog.e("please check key or value, size overlength!");
                                        } else {
                                            JSONArray jSONArray6 = new JSONArray();
                                            for (short s10 : sArr) {
                                                jSONArray6.put((int) s10);
                                            }
                                            jSONObject8.put(entry.getKey(), jSONArray6);
                                        }
                                    }
                                    if (value instanceof String[]) {
                                        strArr = (String[]) value;
                                        if (strArr.length > 100) {
                                            MLog.e("please check key or value, size overlength!");
                                        } else {
                                            jSONArray = new JSONArray();
                                            while (i3 < strArr.length) {
                                                str7 = strArr[i3];
                                                if (str7 == null) {
                                                    MLog.e("please check array, null item!");
                                                } else if (b(str7)) {
                                                    jSONArray.put(strArr[i3]);
                                                }
                                            }
                                            jSONObject8.put(entry.getKey(), jSONArray);
                                        }
                                    } else {
                                        MLog.e("please check key or value, illegal key or value: " + entry);
                                    }
                                }
                            } else if (value instanceof Date) {
                                jSONObject8.put(entry.getKey(), ((Date) value).getTime());
                            } else if (value instanceof Boolean) {
                                jSONObject8.put(entry.getKey(), ((Boolean) value).booleanValue() ? 1 : 0);
                            } else if (value instanceof JSONArray) {
                                JSONArray jSONArray7 = (JSONArray) value;
                                if (jSONArray7.length() > 100) {
                                    MLog.e("please check key or value, size overlength!");
                                } else {
                                    str6 = str8;
                                    UMRTLog.i(str6, "cusp属性值类型为JSONArray，且该属性的键值对 === " + entry);
                                    JSONArray jSONArray8 = new JSONArray();
                                    for (int i11 = 0; i11 < jSONArray7.length(); i11++) {
                                        Object obj2 = jSONArray7.get(i11);
                                        if (obj2 == null) {
                                            MLog.e("please check array, null item!");
                                            return;
                                        }
                                        if (!(obj2 instanceof String)) {
                                            UMRTLog.e(str6, "cusp数组中，key为： " + entry.getKey() + " 的属性值不合法，应该为字符串");
                                        } else if (b((String) obj2)) {
                                            jSONArray8.put(jSONArray7.get(i11));
                                        }
                                    }
                                    jSONObject8.put(entry.getKey(), jSONArray8);
                                }
                            } else {
                                str6 = str8;
                                MLog.e("please check key or value, illegal key or value: " + entry);
                            }
                        } else {
                            str6 = str8;
                            if (value instanceof Boolean) {
                                jSONObject8.put(entry.getKey(), ((Boolean) value).booleanValue() ? 1 : 0);
                            } else if (value instanceof String) {
                                String str21 = (String) value;
                                if (com.quick.qt.analytics.autotrack.r.a(str21, locale) > 0) {
                                    jSONObject8.put(entry.getKey(), com.quick.qt.analytics.autotrack.r.a(str21, locale));
                                } else {
                                    jSONObject8.put(entry.getKey(), str21);
                                }
                            } else {
                                jSONObject8.put(entry.getKey(), value);
                            }
                        }
                    } else {
                        str6 = str8;
                        String str22 = str9;
                        UMLog.aq(p.f24447e, 0, str22);
                        str9 = str22;
                    }
                    str8 = str6;
                }
                String str23 = str8;
                if (jSONObject8.length() > 0) {
                    jSONObject.put(j.ao, jSONObject8);
                }
                if (map3 != null && map3.size() > 0) {
                    try {
                        JSONObject jSONObject9 = new JSONObject();
                        for (Map.Entry<String, Object> entry2 : map3.entrySet()) {
                            Object value2 = entry2.getValue();
                            if ((value2 instanceof String) || (value2 instanceof Integer) || (value2 instanceof Long) || (value2 instanceof Short) || (value2 instanceof Float) || (value2 instanceof Double)) {
                                jSONObject9.put(entry2.getKey(), value2);
                            } else {
                                UMRTLog.e(str23, "please check key or value, illegal transp type or value: " + entry2);
                            }
                        }
                        jSONObject.put(j.ap, jSONObject9);
                    } catch (Throwable unused4) {
                        UMRTLog.e(str23, "please check key or value, illegal transp type!");
                    }
                }
                if (map2 != null && map2.size() > 0) {
                    try {
                        for (Map.Entry<String, Object> entry3 : map2.entrySet()) {
                            Object value3 = entry3.getValue();
                            if ((value3 instanceof String) || (value3 instanceof Integer) || (value3 instanceof Long) || (value3 instanceof Short) || (value3 instanceof Float) || (value3 instanceof Double)) {
                                jSONObject.put(entry3.getKey(), value3);
                            }
                        }
                    } catch (Throwable unused5) {
                    }
                }
                if (!UMUtils.isMainProgress(f24562h)) {
                    strA = ah.a().a(UMGlobalContext.getAppContext(f24562h), jSONObject.getLong("ts"));
                } else {
                    strA = ah.a().d(UMGlobalContext.getAppContext(f24562h));
                }
                if (TextUtils.isEmpty(strA)) {
                    strA = f24561g;
                }
                jSONObject.put("__i", strA);
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        JSONObject jSONObject10 = new JSONObject(str2);
                        if (jSONObject10.length() > 0) {
                            jSONObject.put(j.aZ, jSONObject10);
                        }
                    } catch (JSONException unused6) {
                    }
                }
                if (!TextUtils.isEmpty(str3)) {
                    try {
                        JSONObject jSONObject11 = new JSONObject(str3);
                        if (jSONObject11.length() > 0) {
                            jSONObject.put(j.f24316bb, jSONObject11);
                        }
                    } catch (JSONException unused7) {
                    }
                }
                if (!TextUtils.isEmpty(str4)) {
                    try {
                        JSONArray jSONArray9 = new JSONArray(str4);
                        if (jSONArray9.length() > 0) {
                            jSONObject.put(j.bc, jSONArray9);
                        }
                    } catch (JSONException unused8) {
                    }
                }
                if (map2 != null && map2.containsKey(j.bd)) {
                    UMRTLog.i(str23, "H5桥接事件，不生成事件pn、ds字段");
                    if (map4 != null && map4.size() > 0) {
                        try {
                            JSONObject jSONObject12 = new JSONObject();
                            for (Map.Entry<String, Object> entry4 : map4.entrySet()) {
                                jSONObject12.put(entry4.getKey(), entry4.getValue());
                            }
                            jSONObject.put(str5, jSONObject12);
                        } catch (Throwable unused9) {
                        }
                    }
                } else {
                    jSONObject.put(j.aK, 0);
                    jSONObject.put(j.aL, UMGlobalContext.getInstance(f24562h).getProcessName(f24562h));
                }
                a();
                JSONObject jSONObject13 = this.f24567i;
                if (jSONObject13 != null && jSONObject13.has(str) && !((Boolean) this.f24567i.get(str)).booleanValue()) {
                    jSONObject.put(j.aD, 1);
                    this.f24567i.put(str, true);
                    c(f24562h);
                }
                ULog.i("----->>>>>ekv event json is " + jSONObject.toString());
                if (map.containsKey(j.bu)) {
                    jSONObject.put("track_type", (String) map.get(j.bu));
                    if (map.containsKey(j.f24296L) && (obj = map.get(j.f24296L)) != null && !obj.toString().trim().isEmpty()) {
                        if (jSONObject.has(str5)) {
                            jSONObject2 = jSONObject.getJSONObject(str5);
                        } else {
                            JSONObject jSONObject14 = new JSONObject();
                            jSONObject.put(str5, jSONObject14);
                            jSONObject2 = jSONObject14;
                        }
                        jSONObject2.put(j.f24296L, obj);
                    }
                    if (map.containsKey("page_route_name")) {
                        jSONObject.put("url", map.get("page_route_name"));
                    }
                    ULog.i("----->>>>>ekv event json is " + jSONObject.toString());
                }
                if (z11) {
                    UMRTLog.e(str23, "Dispatch: CoreConfig.EVENT事件已分派。");
                }
                Context context = f24562h;
                UMWorkDispatch.sendEvent(context, 4097, CoreProtocol.getInstance(context), jSONObject);
            }
        } catch (Throwable unused10) {
        }
    }

    public void a(String str, Map<String, Object> map, String str2, String str3) {
        try {
            if (a(str)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", str);
                jSONObject.put("ts", System.currentTimeMillis());
                jSONObject.put("duration", 0);
                jSONObject.put("__t", o.f24399b);
                ULog.i("befort gkv map, event is " + jSONObject.toString());
                Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
                for (int i3 = 0; i3 < 256 && it.hasNext(); i3++) {
                    Map.Entry<String, Object> next = it.next();
                    if (!j.aD.equals(next.getKey()) && !"duration".equals(next.getKey()) && !"id".equals(next.getKey()) && !"ts".equals(next.getKey())) {
                        Object value = next.getValue();
                        if ((value instanceof String) || (value instanceof Integer) || (value instanceof Long)) {
                            jSONObject.put(next.getKey(), value);
                        }
                    }
                }
                String strD = ah.a().d(UMGlobalContext.getAppContext(f24562h));
                if (TextUtils.isEmpty(strD)) {
                    strD = f24561g;
                }
                jSONObject.put("__i", strD);
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(str2);
                        if (jSONObject2.length() > 0) {
                            jSONObject.put(j.aZ, jSONObject2);
                        }
                    } catch (JSONException unused) {
                    }
                }
                if (!TextUtils.isEmpty(str3)) {
                    try {
                        JSONObject jSONObject3 = new JSONObject(str3);
                        if (jSONObject3.length() > 0) {
                            jSONObject.put(j.f24316bb, jSONObject3);
                        }
                    } catch (JSONException unused2) {
                    }
                }
                jSONObject.put(j.aK, 0);
                jSONObject.put(j.aL, UMGlobalContext.getInstance(f24562h).getProcessName(f24562h));
                ULog.i("----->>>>>gkv event json is " + jSONObject.toString());
                Context context = f24562h;
                UMWorkDispatch.sendEvent(context, 4098, CoreProtocol.getInstance(context), jSONObject);
            }
        } catch (Throwable unused3) {
        }
    }

    private void a() {
        try {
            String strImprintProperty = UMEnvelopeBuild.imprintProperty(f24562h, "track_list", "");
            if (TextUtils.isEmpty(strImprintProperty)) {
                return;
            }
            String[] strArrSplit = strImprintProperty.split("!");
            JSONObject jSONObject = new JSONObject();
            int i3 = 0;
            if (this.f24567i != null) {
                for (String str : strArrSplit) {
                    String strSubStr = HelperUtils.subStr(str, 1024);
                    if (this.f24567i.has(strSubStr)) {
                        jSONObject.put(strSubStr, this.f24567i.get(strSubStr));
                    }
                }
            }
            this.f24567i = new JSONObject();
            if (strArrSplit.length >= 10) {
                while (i3 < 10) {
                    a(strArrSplit[i3], jSONObject);
                    i3++;
                }
            } else {
                while (i3 < strArrSplit.length) {
                    a(strArrSplit[i3], jSONObject);
                    i3++;
                }
            }
            c(f24562h);
        } catch (Exception unused) {
        }
    }

    private void a(String str, JSONObject jSONObject) throws JSONException {
        String strSubStr = HelperUtils.subStr(str, 1024);
        if (jSONObject.has(strSubStr)) {
            a(strSubStr, ((Boolean) jSONObject.get(strSubStr)).booleanValue());
        } else {
            a(strSubStr, false);
        }
    }

    private void a(String str, boolean z10) {
        try {
            if (j.aD.equals(str) || "duration".equals(str) || "id".equals(str) || "ts".equals(str) || this.f24567i.has(str)) {
                return;
            }
            this.f24567i.put(str, z10);
        } catch (Exception unused) {
        }
    }

    public void a(List<String> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    a();
                    JSONObject jSONObject = this.f24567i;
                    if (jSONObject == null) {
                        this.f24567i = new JSONObject();
                        int size = list.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            JSONObject jSONObject2 = this.f24567i;
                            if (jSONObject2 == null) {
                                this.f24567i = new JSONObject();
                            } else if (jSONObject2.length() >= 5) {
                                break;
                            }
                            String str = list.get(i3);
                            if (!TextUtils.isEmpty(str)) {
                                a(HelperUtils.subStr(str, 1024), false);
                            }
                        }
                        c(f24562h);
                        return;
                    }
                    if (jSONObject.length() >= 5) {
                        MLog.d("already setFistLaunchEvent, igone.");
                        return;
                    }
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        if (this.f24567i.length() >= 5) {
                            MLog.d(" add setFistLaunchEvent over.");
                            return;
                        }
                        a(HelperUtils.subStr(list.get(i10), 1024), false);
                    }
                    c(f24562h);
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        UMLog.aq(p.ak, 0, "\\|");
    }

    private JSONObject a(Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                try {
                    String key = entry.getKey();
                    if (key != null) {
                        String strSubStr = HelperUtils.subStr(key, 1024);
                        Object value = entry.getValue();
                        if (value != null) {
                            int i3 = 0;
                            if (value.getClass().isArray()) {
                                if (value instanceof int[]) {
                                    int[] iArr = (int[]) value;
                                    JSONArray jSONArray = new JSONArray();
                                    while (i3 < iArr.length) {
                                        jSONArray.put(iArr[i3]);
                                        i3++;
                                    }
                                    jSONObject.put(strSubStr, jSONArray);
                                } else if (value instanceof double[]) {
                                    double[] dArr = (double[]) value;
                                    JSONArray jSONArray2 = new JSONArray();
                                    while (i3 < dArr.length) {
                                        jSONArray2.put(dArr[i3]);
                                        i3++;
                                    }
                                    jSONObject.put(strSubStr, jSONArray2);
                                } else if (value instanceof long[]) {
                                    long[] jArr = (long[]) value;
                                    JSONArray jSONArray3 = new JSONArray();
                                    while (i3 < jArr.length) {
                                        jSONArray3.put(jArr[i3]);
                                        i3++;
                                    }
                                    jSONObject.put(strSubStr, jSONArray3);
                                } else if (value instanceof float[]) {
                                    float[] fArr = (float[]) value;
                                    JSONArray jSONArray4 = new JSONArray();
                                    while (i3 < fArr.length) {
                                        jSONArray4.put(fArr[i3]);
                                        i3++;
                                    }
                                    jSONObject.put(strSubStr, jSONArray4);
                                } else if (value instanceof short[]) {
                                    short[] sArr = (short[]) value;
                                    JSONArray jSONArray5 = new JSONArray();
                                    while (i3 < sArr.length) {
                                        jSONArray5.put((int) sArr[i3]);
                                        i3++;
                                    }
                                    jSONObject.put(strSubStr, jSONArray5);
                                }
                            } else if (value instanceof List) {
                                List list = (List) value;
                                JSONArray jSONArray6 = new JSONArray();
                                while (i3 < list.size()) {
                                    Object obj = list.get(i3);
                                    if ((obj instanceof String) || (obj instanceof Long) || (obj instanceof Integer) || (obj instanceof Float) || (obj instanceof Double) || (obj instanceof Short)) {
                                        jSONArray6.put(list.get(i3));
                                    }
                                    i3++;
                                }
                                if (jSONArray6.length() > 0) {
                                    jSONObject.put(strSubStr, jSONArray6);
                                }
                            } else if (value instanceof String) {
                                jSONObject.put(strSubStr, HelperUtils.subStr(value.toString(), 4096));
                            } else if (!(value instanceof Long) && !(value instanceof Integer) && !(value instanceof Float) && !(value instanceof Double) && !(value instanceof Short)) {
                                MLog.e("The param has not support type. please check !");
                            } else {
                                jSONObject.put(strSubStr, value);
                            }
                        }
                    }
                } catch (Exception e10) {
                    MLog.e(e10);
                }
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private boolean a(String str) {
        if (str != null) {
            try {
                int length = str.trim().getBytes().length;
                if (length > 0 && length <= 1024) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        MLog.e("key is " + str + ", please check key, illegal");
        return false;
    }
}
