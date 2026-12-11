package com.quick.qt.commonsdk.statistics;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.AnalyticsConfig;
import com.quick.qt.analytics.pro.ae;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.analytics.pro.bt;
import com.quick.qt.analytics.pro.j;
import com.quick.qt.commonsdk.framework.UMEnvelopeBuild;
import com.quick.qt.commonsdk.framework.UMFrUtils;
import com.quick.qt.commonsdk.internal.crash.UMCrashManager;
import com.quick.qt.commonsdk.stateless.d;
import com.quick.qt.commonsdk.statistics.common.DataHelper;
import com.quick.qt.commonsdk.statistics.common.DeviceConfig;
import com.quick.qt.commonsdk.statistics.common.ULog;
import com.quick.qt.commonsdk.statistics.idtracking.Envelope;
import com.quick.qt.commonsdk.statistics.idtracking.ImprintHandler;
import com.quick.qt.commonsdk.statistics.idtracking.g;
import com.quick.qt.commonsdk.statistics.internal.PreferenceWrapper;
import com.quick.qt.commonsdk.utils.UMUtils;
import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f24846a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f24847b = "";
    private static final String c = "EnvelopeManager";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f24848d = "debug.umeng.umTaskId";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f24849e = "debug.umeng.umCaseId";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f24850f = "empty";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f24851g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f24852h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f24853i;
    private static boolean k;
    private int j = 0;

    public static void a() {
        if (f24853i != null) {
            f24853i = null;
            g.a();
        }
    }

    private static boolean b() {
        f24851g = UMUtils.getSystemProperty(f24848d, "");
        f24852h = UMUtils.getSystemProperty(f24849e, "");
        return (!TextUtils.isEmpty(f24851g) && !f24850f.equals(f24851g)) && (!TextUtils.isEmpty(f24852h) && !f24850f.equals(f24852h));
    }

    public static long a(Context context) {
        long j = DataHelper.ENVELOPE_ENTITY_RAW_LENGTH_MAX - DataHelper.ENVELOPE_EXTRA_LENGTH;
        if (ULog.DEBUG) {
            Log.i(c, "free size is " + j);
        }
        return j;
    }

    private static JSONObject b(Context context) {
        JSONObject jSONObject;
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (!TextUtils.isEmpty(f24853i)) {
                try {
                    jSONObject = new JSONObject(f24853i);
                } catch (Exception unused) {
                    jSONObject = null;
                }
            } else {
                UMUtils.saveSDKComponent();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(az.f24064p, DeviceConfig.getAppMD5Signature(context));
                jSONObject2.put(az.f24065q, DeviceConfig.getAppSHA1Key(context));
                jSONObject2.put(az.f24066r, DeviceConfig.getAppHashKey(context));
                jSONObject2.put("app_version", DeviceConfig.getAppVersionName(context));
                jSONObject2.put("version_code", Integer.parseInt(DeviceConfig.getAppVersionCode(context)));
                jSONObject2.put(az.f24070v, DeviceConfig.getDeviceIdUmengMD5(context));
                jSONObject2.put(az.w, DeviceConfig.getCPU());
                String mccmnc = DeviceConfig.getMCCMNC(context);
                if (!TextUtils.isEmpty(mccmnc)) {
                    jSONObject2.put(az.f24022B, mccmnc);
                    f24847b = mccmnc;
                } else {
                    jSONObject2.put(az.f24022B, "");
                }
                String subOSName = DeviceConfig.getSubOSName(context);
                if (!TextUtils.isEmpty(subOSName)) {
                    jSONObject2.put(az.f24031K, subOSName);
                }
                String subOSVersion = DeviceConfig.getSubOSVersion(context);
                if (!TextUtils.isEmpty(subOSVersion)) {
                    jSONObject2.put(az.f24032L, subOSVersion);
                }
                String deviceType = DeviceConfig.getDeviceType(context);
                if (!TextUtils.isEmpty(deviceType)) {
                    jSONObject2.put(az.ai, deviceType);
                }
                jSONObject2.put(az.f24063o, DeviceConfig.getPackageName(context));
                jSONObject2.put(az.f24069u, AnalyticsConstants.SDK_TYPE);
                jSONObject2.put("device_id", DeviceConfig.getDeviceId(context));
                jSONObject2.put(az.f24025E, Build.BOARD);
                jSONObject2.put("device_model", DeviceConfig.getDeviceModel());
                jSONObject2.put(az.f24026F, DeviceConfig.getDeviceBrand());
                jSONObject2.put(az.f24027G, Build.TIME);
                jSONObject2.put(az.f24028H, DeviceConfig.getDeviceManufacturer());
                jSONObject2.put(az.f24029I, Build.ID);
                jSONObject2.put("device_name", Build.DEVICE);
                jSONObject2.put(az.f24071y, DeviceConfig.getOSVersion());
                jSONObject2.put(az.x, AnalyticsConstants.SDK_TYPE);
                int[] resolutionArray = DeviceConfig.getResolutionArray(context);
                if (resolutionArray != null) {
                    jSONObject2.put(az.f24072z, resolutionArray[1] + WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD + resolutionArray[0]);
                }
                jSONObject2.put(az.f24021A, DeviceConfig.getMac(context));
                jSONObject2.put(az.f24033M, DeviceConfig.getTimeZone(context));
                String[] localeInfo = DeviceConfig.getLocaleInfo(context);
                jSONObject2.put(az.f24035O, localeInfo[0]);
                jSONObject2.put(az.f24034N, localeInfo[1]);
                jSONObject2.put(az.f24036P, DeviceConfig.getNetworkOperatorName(context));
                jSONObject2.put(az.f24067s, DeviceConfig.getAppName(context));
                String[] networkAccessMode = DeviceConfig.getNetworkAccessMode(context);
                if ("Wi-Fi".equals(networkAccessMode[0])) {
                    jSONObject2.put(az.f24037Q, TmpConstant.TMP_MODEL_TYPE_ALI_WIFI);
                } else if ("2G/3G".equals(networkAccessMode[0])) {
                    jSONObject2.put(az.f24037Q, "2G/3G");
                } else {
                    jSONObject2.put(az.f24037Q, "unknown");
                }
                if (!"".equals(networkAccessMode[1])) {
                    jSONObject2.put(az.f24038R, networkAccessMode[1]);
                }
                if (DeviceConfig.isHarmony(context)) {
                    jSONObject2.put(az.ao, "harmony");
                } else {
                    jSONObject2.put(az.ao, AnalyticsConstants.SDK_TYPE);
                }
                jSONObject2.put(az.f24040T, DeviceConfig.getNetworkType(context));
                jSONObject2.put(az.f24050b, "1.9.2.PX");
                jSONObject2.put(az.c, SdkVersion.SDK_TYPE);
                jSONObject2.put(az.f24054d, "2");
                if (!TextUtils.isEmpty(f24846a)) {
                    jSONObject2.put("module", f24846a);
                }
                jSONObject2.put(az.aj, Build.VERSION.SDK_INT);
                if (!TextUtils.isEmpty(UMUtils.VALUE_REC_VERSION_NAME)) {
                    jSONObject2.put(az.af, UMUtils.VALUE_REC_VERSION_NAME);
                }
                try {
                    String uUIDForZid = UMUtils.getUUIDForZid(context);
                    if (TextUtils.isEmpty(uUIDForZid)) {
                        UMUtils.setUUIDForZid(context);
                        uUIDForZid = UMUtils.getUUIDForZid(context);
                    }
                    jSONObject2.put("session_id", uUIDForZid);
                } catch (Throwable unused2) {
                }
                f24853i = jSONObject2.toString();
                jSONObject = jSONObject2;
            }
            if (jSONObject == null) {
                return null;
            }
            try {
                jSONObject.put(az.ak, UMUtils.getOaidRequiredTime(context));
            } catch (Exception unused3) {
            }
            try {
                jSONObject.put(az.f24041U, sharedPreferences.getInt("successful_request", 0));
                jSONObject.put(az.V, sharedPreferences.getInt(az.V, 0));
                jSONObject.put(az.f24042W, sharedPreferences.getInt("last_request_spent_ms", 0));
                String zid = UMUtils.getZid(context);
                if (!TextUtils.isEmpty(zid)) {
                    jSONObject.put(az.al, zid);
                }
                if (!TextUtils.isEmpty(UMUtils.VALUE_ASMS_VERSION)) {
                    jSONObject.put(az.am, UMUtils.VALUE_ASMS_VERSION);
                }
            } catch (Exception unused4) {
            }
            jSONObject.put("channel", UMUtils.getChannel(context));
            jSONObject.put("appkey", UMUtils.getAppkey(context));
            try {
                String strImprintProperty = UMEnvelopeBuild.imprintProperty(context, az.f24057g, null);
                if (!TextUtils.isEmpty(strImprintProperty)) {
                    jSONObject.put(az.f24057g, strImprintProperty);
                }
            } catch (Exception e10) {
                UMCrashManager.reportCrash(context, e10);
            }
            try {
                jSONObject.put("wrapper_type", a.f24844a);
                jSONObject.put("wrapper_version", a.f24845b);
            } catch (Exception unused5) {
            }
            int targetSdkVersion = UMUtils.getTargetSdkVersion(context);
            boolean zCheckPermission = UMUtils.checkPermission(context, "android.permission.READ_PHONE_STATE");
            jSONObject.put(az.aU, targetSdkVersion);
            if (zCheckPermission) {
                jSONObject.put(az.aV, "yes");
            } else {
                jSONObject.put(az.aV, "no");
            }
            try {
                if (b()) {
                    jSONObject.put("umTaskId", f24851g);
                    jSONObject.put("umCaseId", f24852h);
                }
            } catch (Throwable unused6) {
            }
            try {
                Map<String, String> moduleTags = TagHelper.getModuleTags();
                if (moduleTags != null && moduleTags.size() > 0) {
                    JSONObject jSONObject3 = new JSONObject();
                    for (Map.Entry<String, String> entry : moduleTags.entrySet()) {
                        jSONObject3.put(entry.getKey(), entry.getValue());
                    }
                    jSONObject.put(az.ap, jSONObject3);
                }
            } catch (Throwable unused7) {
            }
            try {
                String realTimeDebugKey = AnalyticsConfig.getRealTimeDebugKey();
                if (!TextUtils.isEmpty(realTimeDebugKey)) {
                    jSONObject.put(az.bo, realTimeDebugKey);
                }
            } catch (Throwable unused8) {
            }
            try {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put(az.aZ, com.quick.qt.commonsdk.internal.a.f24785e);
                if (!TextUtils.isEmpty(UMUtils.VALUE_ANALYTICS_VERSION)) {
                    jSONObject4.put(az.f24051ba, UMUtils.VALUE_ANALYTICS_VERSION);
                }
                if (!TextUtils.isEmpty(UMUtils.VALUE_GAME_VERSION)) {
                    jSONObject4.put(az.f24052bb, UMUtils.VALUE_GAME_VERSION);
                }
                if (!TextUtils.isEmpty(UMUtils.VALUE_PUSH_VERSION)) {
                    jSONObject4.put(az.bc, UMUtils.VALUE_PUSH_VERSION);
                }
                if (!TextUtils.isEmpty(UMUtils.VALUE_SHARE_VERSION)) {
                    jSONObject4.put(az.bd, UMUtils.VALUE_SHARE_VERSION);
                }
                if (!TextUtils.isEmpty(UMUtils.VALUE_APM_VERSION)) {
                    jSONObject4.put(az.f24053be, UMUtils.VALUE_APM_VERSION);
                }
                if (!TextUtils.isEmpty(UMUtils.VALUE_EFS_VERSION)) {
                    jSONObject4.put(az.bf, UMUtils.VALUE_EFS_VERSION);
                }
                if (!TextUtils.isEmpty(UMUtils.VALUE_VERIFY_VERSION)) {
                    jSONObject4.put(az.bg, UMUtils.VALUE_VERIFY_VERSION);
                }
                if (!TextUtils.isEmpty(UMUtils.VALUE_SMS_VERSION)) {
                    jSONObject4.put(az.bh, UMUtils.VALUE_SMS_VERSION);
                }
                if (!TextUtils.isEmpty(UMUtils.VALUE_REC_VERSION_NAME)) {
                    jSONObject4.put(az.bi, UMUtils.VALUE_REC_VERSION_NAME);
                }
                if (!TextUtils.isEmpty(UMUtils.VALUE_VISUAL_VERSION)) {
                    jSONObject4.put(az.bj, UMUtils.VALUE_VISUAL_VERSION);
                }
                if (!TextUtils.isEmpty(UMUtils.VALUE_ASMS_VERSION)) {
                    jSONObject4.put(az.bk, UMUtils.VALUE_ASMS_VERSION);
                }
                if (!TextUtils.isEmpty(UMUtils.VALUE_LINK_VERSION)) {
                    jSONObject4.put(az.bl, UMUtils.VALUE_LINK_VERSION);
                }
                if (!TextUtils.isEmpty(UMUtils.VALUE_ABTEST_VERSION)) {
                    jSONObject4.put(az.bm, UMUtils.VALUE_ABTEST_VERSION);
                }
                jSONObject.put(az.aY, jSONObject4);
            } catch (Throwable unused9) {
            }
            try {
                JSONObject jSONObject5 = new JSONObject();
                Map<String, String> mapE = ae.e();
                if (mapE.size() > 0) {
                    for (Map.Entry<String, String> entry2 : mapE.entrySet()) {
                        jSONObject5.put(entry2.getKey(), entry2.getValue());
                    }
                }
                if (jSONObject5.length() > 0) {
                    jSONObject.put(az.bp, jSONObject5);
                }
            } catch (Throwable unused10) {
            }
            try {
                JSONObject jSONObject6 = new JSONObject();
                Map<String, String> mapE2 = com.quick.qt.analytics.share.c.e();
                if (mapE2.size() > 0) {
                    for (Map.Entry<String, String> entry3 : mapE2.entrySet()) {
                        jSONObject6.put(entry3.getKey(), entry3.getValue());
                    }
                }
                if (jSONObject6.length() > 0) {
                    jSONObject.put(az.bq, jSONObject6);
                }
            } catch (Throwable unused11) {
            }
            try {
                String apmFlag = UMUtils.getApmFlag();
                if (!TextUtils.isEmpty(apmFlag)) {
                    jSONObject.put(az.bn, apmFlag);
                }
            } catch (Throwable unused12) {
            }
            byte[] bArrA = ImprintHandler.getImprintService(context).a();
            if (bArrA != null && bArrA.length > 0) {
                try {
                    jSONObject.put(az.f24043X, Base64.encodeToString(bArrA, 0));
                } catch (JSONException e11) {
                    UMCrashManager.reportCrash(context, e11);
                }
            }
            if (jSONObject.length() > 0) {
                return new JSONObject().put("header", jSONObject);
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
        }
        return null;
    }

    private JSONObject a(int i3, JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                jSONObject.put("exception", i3);
            } catch (Exception unused) {
            }
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("exception", i3);
        } catch (Exception unused2) {
        }
        return jSONObject2;
    }

    public JSONObject a(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str, String str2, String str3) {
        int i3;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        String strSubstring;
        Envelope envelope;
        if (ULog.DEBUG && jSONObject != null && jSONObject2 != null) {
            Log.i(c, "headerJSONObject size is " + jSONObject.toString().getBytes().length);
            Log.i(c, "bodyJSONObject size is " + jSONObject2.toString().getBytes().length);
        }
        if (context == null) {
            i3 = 110;
            jSONObject3 = null;
        } else {
            if (jSONObject2 != null) {
                try {
                    JSONObject jSONObjectB = b(context);
                    if (jSONObjectB != null && jSONObject != null) {
                        jSONObjectB = a(jSONObjectB, jSONObject);
                    }
                    JSONObject jSONObject5 = jSONObjectB;
                    if (jSONObject5 != null) {
                        Iterator<String> itKeys = jSONObject2.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            if (next != null && (next instanceof String)) {
                                String str4 = next;
                                if (jSONObject2.opt(str4) != null) {
                                    try {
                                        jSONObject5.put(str4, jSONObject2.opt(str4));
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                        }
                    }
                    String str5 = az.aG;
                    if (!TextUtils.isEmpty(str2)) {
                        str5 = str2;
                    }
                    String str6 = TextUtils.isEmpty(str3) ? "1.0.0" : str3;
                    if (jSONObject5 != null) {
                        strSubstring = str5 + "==" + str6 + "&=";
                        if (TextUtils.isEmpty(strSubstring)) {
                            return a(101, jSONObject5);
                        }
                        if (strSubstring.endsWith("&=")) {
                            strSubstring = strSubstring.substring(0, strSubstring.length() - 2);
                        }
                    } else {
                        strSubstring = null;
                    }
                    if (jSONObject5 != null) {
                        try {
                            g gVarA = g.a(context);
                            if (gVarA != null) {
                                gVarA.b();
                                com.quick.qt.commonsdk.statistics.proto.c cVarC = gVarA.c();
                                if (cVarC != null) {
                                    String strEncodeToString = Base64.encodeToString(new bt().a(cVarC), 0);
                                    if (!TextUtils.isEmpty(strEncodeToString)) {
                                        JSONObject jSONObject6 = jSONObject5.getJSONObject("header");
                                        jSONObject6.put(az.f24044Y, strEncodeToString);
                                        jSONObject5.put("header", jSONObject6);
                                    }
                                }
                            }
                        } catch (Exception unused2) {
                        }
                    }
                    if (jSONObject5 != null && DataHelper.largeThanMaxSize(jSONObject5.toString().getBytes().length, DataHelper.ENVELOPE_ENTITY_RAW_LENGTH_MAX)) {
                        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
                        if (sharedPreferences != null) {
                            sharedPreferences.edit().putInt("serial", sharedPreferences.getInt("serial", 1) + 1).commit();
                        }
                        return a(113, jSONObject5);
                    }
                    if (jSONObject5 != null) {
                        Envelope envelopeA = a(context, jSONObject5.toString().getBytes());
                        if (envelopeA == null) {
                            return a(111, jSONObject5);
                        }
                        envelope = envelopeA;
                    } else {
                        envelope = null;
                    }
                    if (envelope != null && DataHelper.largeThanMaxSize(envelope.toBinary().length, DataHelper.ENVELOPE_LENGTH_MAX)) {
                        return a(UMErrorCode.E_UM_BE_FILE_OVERSIZE, jSONObject5);
                    }
                    String strOptString = jSONObject5 != null ? jSONObject5.optJSONObject("header").optString("app_version") : null;
                    String strA = a(context, envelope, strSubstring, strOptString, str);
                    int iA = a(context, envelope, strSubstring, strOptString, str, strA);
                    if (iA != 0) {
                        return a(iA, jSONObject5);
                    }
                    if (ULog.DEBUG) {
                        Log.i(c, "constructHeader size is " + jSONObject5.toString().getBytes().length);
                    }
                    if (!strSubstring.startsWith("z") && !strSubstring.startsWith(az.aC) && !strSubstring.startsWith(az.aH) && !strSubstring.startsWith(az.av) && !com.quick.qt.commonsdk.stateless.b.a()) {
                        new com.quick.qt.commonsdk.stateless.b(context);
                        com.quick.qt.commonsdk.stateless.b.b();
                    }
                    if (jSONObject5 != null) {
                        jSONObject5.put("envFileName", strA);
                    }
                    return jSONObject5;
                } catch (Throwable th) {
                    UMCrashManager.reportCrash(context, th);
                    if (jSONObject != null) {
                        try {
                            JSONObject jSONObject7 = new JSONObject();
                            try {
                                jSONObject7.put("header", jSONObject);
                            } catch (JSONException unused3) {
                            } catch (Exception e10) {
                                e = e10;
                                jSONObject4 = jSONObject7;
                                UMCrashManager.reportCrash(context, e);
                                return a(110, jSONObject4);
                            }
                            jSONObject4 = jSONObject7;
                        } catch (Exception e11) {
                            e = e11;
                            jSONObject4 = null;
                        }
                    } else {
                        jSONObject4 = null;
                    }
                    if (jSONObject4 == null) {
                        try {
                            jSONObject4 = new JSONObject();
                        } catch (Exception e12) {
                            e = e12;
                            UMCrashManager.reportCrash(context, e);
                            return a(110, jSONObject4);
                        }
                    }
                    Iterator<String> itKeys2 = jSONObject2.keys();
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        if (next2 != null && (next2 instanceof String)) {
                            String str7 = next2;
                            if (jSONObject2.opt(str7) != null) {
                                try {
                                    jSONObject4.put(str7, jSONObject2.opt(str7));
                                } catch (Exception unused4) {
                                }
                            }
                        }
                    }
                    return a(110, jSONObject4);
                }
            }
            jSONObject3 = null;
            i3 = 110;
        }
        return a(i3, jSONObject3);
    }

    public JSONObject a(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str) {
        Context context2;
        Throwable th;
        Envelope envelope;
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("header", new JSONObject());
            try {
                if (b()) {
                    jSONObject.put("umTaskId", f24851g);
                    jSONObject.put("umCaseId", f24852h);
                }
            } catch (Throwable unused) {
            }
            if (jSONObject != null) {
                try {
                    jSONObject3 = a(jSONObject3, jSONObject);
                } catch (Throwable th2) {
                    th = th2;
                    context2 = context;
                    UMCrashManager.reportCrash(context2, th);
                    return a(110, new JSONObject());
                }
            }
            if (jSONObject3 != null && jSONObject2 != null) {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (next != null && (next instanceof String)) {
                        String str2 = next;
                        if (jSONObject2.opt(str2) != null) {
                            try {
                                jSONObject3.put(str2, jSONObject2.opt(str2));
                            } catch (Exception unused2) {
                            }
                        }
                    }
                }
            }
            if (jSONObject3 != null && DataHelper.largeThanMaxSize(jSONObject3.toString().getBytes().length, DataHelper.ENVELOPE_ENTITY_RAW_LENGTH_MAX)) {
                SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
                if (sharedPreferences != null) {
                    sharedPreferences.edit().putInt("serial", sharedPreferences.getInt("serial", 1) + 1).commit();
                }
                return a(113, jSONObject3);
            }
            if (jSONObject3 != null) {
                Envelope envelopeA = a(context, jSONObject3.toString().getBytes());
                if (envelopeA == null) {
                    return a(111, jSONObject3);
                }
                envelope = envelopeA;
            } else {
                envelope = null;
            }
            if (envelope != null && DataHelper.largeThanMaxSize(envelope.toBinary().length, DataHelper.ENVELOPE_LENGTH_MAX)) {
                return a(UMErrorCode.E_UM_BE_FILE_OVERSIZE, jSONObject3);
            }
            context2 = context;
            String strOptString = jSONObject3 != null ? jSONObject3.optJSONObject("header").optString("app_version") : null;
            try {
                String strA = a(context2, envelope, "z==1.2.0", strOptString, str);
                int iA = a(context2, envelope, "z==1.2.0", strOptString, str, strA);
                if (iA != 0) {
                    return a(iA, jSONObject3);
                }
                if (ULog.DEBUG) {
                    Log.i(c, "constructHeader size is " + jSONObject3.toString().getBytes().length);
                }
                if (jSONObject3 != null) {
                    jSONObject3.put("envFileName", strA);
                }
                return jSONObject3;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                UMCrashManager.reportCrash(context2, th);
                return a(110, new JSONObject());
            }
        } catch (Throwable th4) {
            th = th4;
            context2 = context;
        }
    }

    private JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null && jSONObject2 != null && jSONObject.opt("header") != null && (jSONObject.opt("header") instanceof JSONObject)) {
            JSONObject jSONObject3 = (JSONObject) jSONObject.opt("header");
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next != null && (next instanceof String)) {
                    String str = next;
                    if (jSONObject2.opt(str) != null) {
                        try {
                            jSONObject3.put(str, jSONObject2.opt(str));
                            if (str.equals(j.f24323i) && (jSONObject2.opt(str) instanceof Integer)) {
                                this.j = ((Integer) jSONObject2.opt(str)).intValue();
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
        return jSONObject;
    }

    private Envelope a(Context context, byte[] bArr) {
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(context, "codex", null);
        int iIntValue = -1;
        try {
            if (!TextUtils.isEmpty(strImprintProperty)) {
                iIntValue = Integer.valueOf(strImprintProperty).intValue();
            }
        } catch (NumberFormatException e10) {
            UMCrashManager.reportCrash(context, e10);
        }
        if (iIntValue == 0) {
            return Envelope.genEnvelope(context, UMUtils.getAppkey(context), bArr);
        }
        if (iIntValue == 1) {
            return Envelope.genEncryptEnvelope(context, UMUtils.getAppkey(context), bArr);
        }
        if (k) {
            return Envelope.genEncryptEnvelope(context, UMUtils.getAppkey(context), bArr);
        }
        return Envelope.genEnvelope(context, UMUtils.getAppkey(context), bArr);
    }

    private int a(Context context, Envelope envelope, String str, String str2, String str3, String str4) {
        if (context == null || envelope == null || TextUtils.isEmpty(str)) {
            return 101;
        }
        byte[] binary = envelope.toBinary();
        if (!str.startsWith("z") && !str.startsWith(az.aC) && !str.startsWith(az.av) && !str.startsWith(az.aH)) {
            return d.a(context, com.quick.qt.commonsdk.stateless.a.f24824f, str4, binary);
        }
        return UMFrUtils.saveEnvelopeFile(context, str4, binary);
    }

    private String a(Context context, Envelope envelope, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            str2 = DeviceConfig.getAppVersionName(context);
        }
        return str + "&&" + str2 + "_" + System.currentTimeMillis() + "_" + d.b(str3) + ".log";
    }

    public static void a(boolean z10) {
        k = z10;
    }
}
