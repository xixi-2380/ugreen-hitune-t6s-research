package com.quick.qt.analytics.pro;

import android.text.TextUtils;
import android.util.Base64;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.quick.qt.analytics.AnalyticsConfig;
import com.quick.qt.analytics.autotrack.AutoTrackManager;
import com.quick.qt.analytics.middle.DevLog;
import com.quick.qt.commonsdk.QtConfigure;
import com.quick.qt.commonsdk.UMConfigure;
import com.quick.qt.commonsdk.service.UMGlobalContext;
import com.quick.qt.commonsdk.statistics.UMServerURL;
import com.quick.qt.commonsdk.utils.UMUtils;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class be {
    public static void a(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("domain", UMServerURL.DEFAULT_URL);
            jSONObject.put("channel", str2);
            jSONObject.put("sdkVersion", "1.9.2.PX");
            a(str, "applog_info_init_begin", jSONObject);
        } catch (Exception unused) {
        }
    }

    public static void b(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            jSONObject.put("appKey", str);
            a(str, "applog_info_set_global_properties", jSONObject);
        } catch (Exception unused) {
        }
    }

    public static void c(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appKey", str);
            jSONObject.put(AutoTrackManager.SAMPLING_RATE, str2);
            DevLog.sendJson(str, "applog_info_sampling_config", jSONObject);
        } catch (Exception unused) {
        }
    }

    public static void b(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appKey", str);
            JSONObject jSONObject2 = new JSONObject();
            Map<String, String> mapE = ae.e();
            if (mapE.size() > 0) {
                for (Map.Entry<String, String> entry : mapE.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            }
            if (jSONObject2.length() > 0) {
                jSONObject.put("utmArgs", jSONObject2);
            }
            a(str, "applog_info_update_config", jSONObject);
        } catch (Exception unused) {
        }
    }

    public static void a(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appKey", str);
            String uMIDString = QtConfigure.getUMIDString(UMGlobalContext.getAppContext());
            if (!TextUtils.isEmpty(uMIDString)) {
                jSONObject.put(az.f24057g, uMIDString);
            }
            DevLog.sendJson(str, "applog_info_init_end", jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("appKey", str);
            jSONObject2.put("logEnabled", UMConfigure.isDebugLog());
            jSONObject2.put("activityAutoTrack", AnalyticsConfig.autoPageTrack);
            jSONObject2.put("fragmentAutoTrack", AutoTrackManager.getInstance().isFragmentPageCollectionEnabled());
            jSONObject2.put("clickAutoTrack", AutoTrackManager.getInstance().isAutoTrackEnabled());
            try {
                JSONObject jSONObject3 = new JSONObject();
                Map<String, String> mapE = ae.e();
                if (mapE.size() > 0) {
                    for (Map.Entry<String, String> entry : mapE.entrySet()) {
                        jSONObject3.put(entry.getKey(), entry.getValue());
                    }
                }
                if (jSONObject3.length() > 0) {
                    jSONObject2.put("utmArgs", jSONObject3);
                }
            } catch (Throwable unused) {
            }
            List<Class> ignoredViewTypeList = AutoTrackManager.getInstance().getIgnoredViewTypeList();
            if (ignoredViewTypeList != null && !ignoredViewTypeList.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                for (int i3 = 0; i3 < ignoredViewTypeList.size(); i3++) {
                    sb2.append(ignoredViewTypeList.get(i3).getSimpleName());
                    sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                }
                if (sb2.length() > 0) {
                    sb2.deleteCharAt(sb2.length() - 1);
                }
                jSONObject2.put("ignoreViewTypes", sb2.toString());
            }
            a(str, "applog_info_update_config", jSONObject2);
            String puid = UMUtils.getPuid(UMGlobalContext.getAppContext());
            if (!TextUtils.isEmpty(puid)) {
                a(str, true, puid);
            } else {
                a(str, false, "");
            }
        } catch (Exception unused2) {
        }
    }

    public static void a(String str, boolean z10, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appKey", str);
            jSONObject.put("$$puid", str2);
            jSONObject.put("$$isLogin", z10);
            a(str, "applog_info_set_user_profile", jSONObject);
        } catch (Exception unused) {
        }
    }

    public static void a(String str, String str2, Object obj) {
        if (UMConfigure.isDevLogClzExist()) {
            DevLog.sendJson(str, str2, obj);
        }
    }

    public static void a(String str, String str2, String str3) {
        if (!UMConfigure.isDevLogClzExist() || TextUtils.isEmpty(str3)) {
            return;
        }
        try {
            DevLog.sendJson(str, str2, new JSONObject(str3));
        } catch (Exception unused) {
        }
    }

    public static void a(String str, int i3, int i10, String str2, Throwable th) {
        if (UMConfigure.isDevLogClzExist()) {
            DevLog.postLogDebug(str, i3, i10, str2, th);
        }
    }

    public static void a(String str, String str2, long j, String str3, int i3, HttpsURLConnection httpsURLConnection, String str4) {
        if (UMConfigure.isDevLogClzExist()) {
            Map<String, List<String>> requestProperties = Collections.EMPTY_MAP;
            try {
                requestProperties = httpsURLConnection.getRequestProperties();
            } catch (Exception unused) {
            }
            DevLog.postRequestBegin(str, str2, j, str3, i3, requestProperties, str4);
        }
    }

    public static void a(String str, String str2, long j, String str3, int i3, HttpsURLConnection httpsURLConnection, byte[] bArr) {
        String str4;
        if (UMConfigure.isDevLogClzExist()) {
            String str5 = "";
            Map<String, List<String>> requestProperties = Collections.EMPTY_MAP;
            try {
                String str6 = new String(Base64.encode(bArr, 0));
                try {
                    requestProperties = httpsURLConnection.getRequestProperties();
                    str4 = str6;
                } catch (Exception unused) {
                    str5 = str6;
                    str4 = str5;
                }
            } catch (Exception unused2) {
            }
            DevLog.postRequestBegin(str, str2, j, str3, i3, requestProperties, str4);
        }
    }

    public static void a(String str, String str2, long j, Map<String, List<String>> map, int i3, String str3, byte[] bArr) {
        if (UMConfigure.isDevLogClzExist()) {
            DevLog.postRequestEnd(str, str2, j, map, i3, str3, bArr);
        }
    }

    public static void a(String str, boolean z10) {
        if (UMConfigure.isDevLogClzExist()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("isAttachedWebView", z10);
                a(str, "applog_info_sampling_web_attach", jSONObject);
            } catch (Exception unused) {
            }
        }
    }
}
