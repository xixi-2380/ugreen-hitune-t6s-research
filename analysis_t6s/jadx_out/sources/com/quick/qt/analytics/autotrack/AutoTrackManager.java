package com.quick.qt.analytics.autotrack;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.Window;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.quick.qt.commonsdk.R;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.framework.UMEnvelopeBuild;
import com.quick.qt.commonsdk.service.UMGlobalContext;
import com.quick.qt.commonsdk.statistics.UMServerURL;
import com.quick.qt.commonsdk.statistics.common.HelperUtils;
import com.quick.qt.commonsdk.statistics.idtracking.ImprintHandler;
import com.quick.qt.commonsdk.statistics.internal.UMImprintChangeCallback;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p107i.DialogInterfaceC1755h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class AutoTrackManager implements l, m {
    public static final String ACTIVITY_SWITCH = "codelessCollectorPageStatus";
    static String ANDROID_PLUGIN_VERSION = "";
    private static final String CFG_CACHE_FILE = "qt_remote_cache.cfg";
    public static final String CLICK_SWITCH = "codelessClickEventStatus";
    public static final String CODELESS_SWITCH = "codelessStatus";
    public static final String COMPONENT_BLACK_LIST = "codelessIgnoreComponent";
    public static final String DATA = "data";
    public static final String DEVICE_SWITCH = "currentDeviceEnable";
    public static final String EVENT_IDS = "eventIds";
    public static final String EVENT_REPORT_CONFIG = "eventSamplingRateVersion";
    public static final String EVENT_REPORT_CONFIG2 = "eventSamplingRateVersion2";
    public static final String EVENT_SAMPLING_RATE = "eventSamplingRate";
    public static final String EVENT_SAMPLING_RATE_VERSION = "version";
    public static final String FRAGMENT_SWITCH = "codelessCollectorFGPageStatus";
    public static final String MIN_PLUGIN_VERSION = "0.0.1";
    private static final int RETRY_TIME = 5;
    public static final String SAMPLING_RATE = "samplingRate";
    private static final String SP_LAST_CFG_REQUEST_PATH = "qt_last_cfg_path";
    private static final String TAG = "QT.AutoTrackManager";
    public static final String VERSION = "1.9.2.PX";
    protected boolean mAutoTrack;
    protected List<Integer> mAutoTrackIgnoredActivities;
    protected m mFragmentAPI;
    protected List<Class> mIgnoredViewTypeList;
    private static Object samplingRateCfgLock = new Object();
    private static Map<String, Integer> samplingRateTable = new HashMap();
    private static Object samplingRateTableLock = new Object();
    private static boolean firstLoadSamplingRateCfg = true;
    private static final Set<String> ignoreTypeTable = new HashSet();
    private static Object ignoreTypeLock = new Object();
    private static boolean firstLoadIgnoreTypeCfg = true;
    private static final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final AutoTrackManager f23738a = new AutoTrackManager();

        private a() {
        }
    }

    public static AutoTrackManager getInstance() {
        return a.f23738a;
    }

    public static Map<String, Integer> getSamplingRateTable() {
        Map<String, Integer> map;
        synchronized (samplingRateTableLock) {
            map = samplingRateTable;
        }
        return map;
    }

    private static void insertData2samplingRateTable(JSONArray jSONArray, Double d10) {
        if (jSONArray == null) {
            return;
        }
        synchronized (samplingRateTableLock) {
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                try {
                    try {
                        String string = jSONArray.getString(i3);
                        if (!TextUtils.isEmpty(string)) {
                            samplingRateTable.put(string, Integer.valueOf(Double.valueOf(d10.doubleValue() * 1000000.0d).intValue()));
                        }
                    } catch (JSONException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static boolean isComponetIgnored(String str) {
        boolean zContains;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        synchronized (ignoreTypeLock) {
            zContains = ignoreTypeTable.contains(str);
        }
        return zContains;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void loadIngoreTypeTable() {
        JSONArray jSONArray;
        try {
            Context appContext = UMGlobalContext.getAppContext();
            String strImprintProperty = UMEnvelopeBuild.imprintProperty(appContext, CODELESS_SWITCH, "");
            if (!TextUtils.isEmpty(strImprintProperty) && "0".equalsIgnoreCase(new String(Base64.decode(strImprintProperty.getBytes(), 0)))) {
                synchronized (ignoreTypeLock) {
                    ignoreTypeTable.clear();
                }
                return;
            }
            String strImprintProperty2 = UMEnvelopeBuild.imprintProperty(appContext, COMPONENT_BLACK_LIST, "");
            if (TextUtils.isEmpty(strImprintProperty2)) {
                if (firstLoadIgnoreTypeCfg) {
                    ImprintHandler.getImprintService(appContext).registImprintCallback(COMPONENT_BLACK_LIST, new UMImprintChangeCallback() { // from class: com.quick.qt.analytics.autotrack.AutoTrackManager.5
                        @Override // com.quick.qt.commonsdk.statistics.internal.UMImprintChangeCallback
                        public void onImprintValueChanged(String str, String str2) {
                            if (TextUtils.isEmpty(str2)) {
                                return;
                            }
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [云控]控件类型黑名单配置变化, 重新加载配置: " + str2);
                            AutoTrackManager.loadIngoreTypeTable();
                        }
                    });
                }
                firstLoadIgnoreTypeCfg = false;
                return;
            }
            String str = new String(Base64.decode(strImprintProperty2.getBytes(), 0));
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [云控]控件类型黑名单：".concat(str));
            try {
                jSONArray = new JSONArray(str);
            } catch (JSONException unused) {
                jSONArray = null;
            }
            if (jSONArray == null) {
                return;
            }
            if (jSONArray.length() <= 0) {
                synchronized (ignoreTypeLock) {
                    ignoreTypeTable.clear();
                }
                firstLoadIgnoreTypeCfg = false;
                return;
            }
            synchronized (ignoreTypeLock) {
                try {
                    ignoreTypeTable.clear();
                    for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                        ignoreTypeTable.add(jSONArray.getString(i3));
                    }
                    if (firstLoadIgnoreTypeCfg) {
                        ImprintHandler.getImprintService(appContext).registImprintCallback(COMPONENT_BLACK_LIST, new UMImprintChangeCallback() { // from class: com.quick.qt.analytics.autotrack.AutoTrackManager.4
                            @Override // com.quick.qt.commonsdk.statistics.internal.UMImprintChangeCallback
                            public void onImprintValueChanged(String str2, String str3) {
                                if (TextUtils.isEmpty(str3)) {
                                    return;
                                }
                                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [云控]控件类型黑名单配置变化, 重新加载配置: " + str3);
                                AutoTrackManager.loadIngoreTypeTable();
                            }
                        });
                    }
                    firstLoadIgnoreTypeCfg = false;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void loadSamplingRateCfg() {
        JSONArray jSONArray;
        try {
            final Context appContext = UMGlobalContext.getAppContext();
            String cfgFile = readCfgFile(appContext);
            if (TextUtils.isEmpty(cfgFile)) {
                String strImprintProperty = UMEnvelopeBuild.imprintProperty(appContext, "eventSamplingRateVersion", "");
                String strImprintProperty2 = UMEnvelopeBuild.imprintProperty(appContext, "eventSamplingRateVersion2", "");
                if (TextUtils.isEmpty(strImprintProperty)) {
                    if (firstLoadSamplingRateCfg) {
                        registerImprintCallbackForEvent(appContext, "eventSamplingRateVersion");
                        registerImprintCallbackForEvent(appContext, "eventSamplingRateVersion2");
                    }
                    firstLoadSamplingRateCfg = false;
                    return;
                }
                if (TextUtils.isEmpty(strImprintProperty2)) {
                    requestConfig(appContext, strImprintProperty, new String(Base64.decode(strImprintProperty.getBytes(), 0)));
                    return;
                } else {
                    requestConfig(appContext, strImprintProperty2, new String(Base64.decode(strImprintProperty2.getBytes(), 0)));
                    return;
                }
            }
            Object obj = new JSONObject(cfgFile).get("data");
            if (obj != null) {
                JSONArray jSONArrayOptJSONArray = null;
                if (obj instanceof JSONObject) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 解析EventSamplingRateVersion2的数据");
                    String strOptString = ((JSONObject) obj).optString("version");
                    final String lastRequestPath = readLastRequestPath(appContext);
                    final String str = new String(Base64.decode(lastRequestPath.getBytes(), 0));
                    int iLastIndexOf = str.lastIndexOf(61);
                    if (iLastIndexOf != -1 && iLastIndexOf + 1 < str.length()) {
                        String strSubstring = str.substring(str.lastIndexOf(61) + 1);
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 采样率版对比 requestPathVersion:" + strSubstring + " dataVersion:" + strOptString);
                        if (!TextUtils.isEmpty(strOptString) && Long.parseLong(strSubstring) > Long.parseLong(strOptString)) {
                            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 采样率版本不一致且请求地址的version比返回数据的version新，5分钟后从新拉取");
                            scheduler.schedule(new Runnable() { // from class: com.quick.qt.analytics.autotrack.AutoTrackManager.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 采样率版本不一致，开始从新拉取");
                                    AutoTrackManager.requestConfig(appContext, lastRequestPath, str);
                                }
                            }, 5L, TimeUnit.MINUTES);
                        }
                    }
                    jSONArray = ((JSONObject) obj).getJSONArray(EVENT_SAMPLING_RATE);
                } else if (obj instanceof JSONArray) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 解析EventSamplingRateVersion的数据");
                    jSONArray = (JSONArray) obj;
                } else {
                    jSONArray = null;
                }
                if (jSONArray != null) {
                    Double dValueOf = Double.valueOf(0.0d);
                    if (jSONArray.length() > 0) {
                        synchronized (samplingRateTableLock) {
                            samplingRateTable.clear();
                        }
                        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                            try {
                                JSONObject jSONObject = jSONArray.getJSONObject(i3);
                                if (jSONObject != null) {
                                    if (jSONObject.has(EVENT_IDS)) {
                                        jSONArrayOptJSONArray = jSONObject.optJSONArray(EVENT_IDS);
                                    }
                                    if (jSONObject.has(SAMPLING_RATE)) {
                                        dValueOf = Double.valueOf(jSONObject.optDouble(SAMPLING_RATE));
                                    }
                                    insertData2samplingRateTable(jSONArrayOptJSONArray, dValueOf);
                                }
                            } catch (JSONException unused) {
                            }
                        }
                        if (firstLoadSamplingRateCfg) {
                            registerImprintCallbackForEvent(appContext, "eventSamplingRateVersion");
                            registerImprintCallbackForEvent(appContext, "eventSamplingRateVersion2");
                        }
                        firstLoadSamplingRateCfg = false;
                    } else {
                        synchronized (samplingRateTableLock) {
                            samplingRateTable.clear();
                        }
                    }
                }
            }
            String strImprintProperty3 = UMEnvelopeBuild.imprintProperty(appContext, "eventSamplingRateVersion", "");
            String strImprintProperty4 = UMEnvelopeBuild.imprintProperty(appContext, "eventSamplingRateVersion2", "");
            if (TextUtils.isEmpty(strImprintProperty3)) {
                return;
            }
            String lastRequestPath2 = readLastRequestPath(appContext);
            if (lastRequestPath2.equalsIgnoreCase(strImprintProperty3)) {
                return;
            }
            if (TextUtils.isEmpty(strImprintProperty4)) {
                requestConfig(appContext, strImprintProperty3, new String(Base64.decode(strImprintProperty3.getBytes(), 0)));
            } else {
                if (lastRequestPath2.equalsIgnoreCase(strImprintProperty4)) {
                    return;
                }
                requestConfig(appContext, strImprintProperty4, new String(Base64.decode(strImprintProperty4.getBytes(), 0)));
            }
        } catch (Throwable unused2) {
        }
    }

    public static boolean needCheckSamplingRate() {
        synchronized (samplingRateTableLock) {
            try {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> samplingRateTable: " + samplingRateTable);
                return samplingRateTable.size() > 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static String readCfgFile(Context context) {
        File file = new File(context.getFilesDir(), CFG_CACHE_FILE);
        String str = null;
        if (!file.exists()) {
            return null;
        }
        synchronized (samplingRateCfgLock) {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] streamToByteArray = HelperUtils.readStreamToByteArray(fileInputStream);
            HelperUtils.safeClose(fileInputStream);
            str = new String(streamToByteArray, "UTF-8");
        }
        return str;
    }

    public static String readIgnoreTypeTables() {
        StringBuilder sb2 = new StringBuilder();
        synchronized (ignoreTypeLock) {
            try {
                Set<String> set = ignoreTypeTable;
                if (set.size() > 0) {
                    for (String str : set) {
                        if (sb2.length() > 0) {
                            sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                        }
                        sb2.append(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sb2.toString();
    }

    private static String readLastRequestPath(Context context) {
        try {
            return context.getApplicationContext().getSharedPreferences(SP_LAST_CFG_REQUEST_PATH, 0).getString("last_request_path", "");
        } catch (Throwable unused) {
            return "";
        }
    }

    private static void registerImprintCallbackForEvent(final Context context, String str) {
        ImprintHandler.getImprintService(context).registImprintCallback(str, new UMImprintChangeCallback() { // from class: com.quick.qt.analytics.autotrack.AutoTrackManager.3
            @Override // com.quick.qt.commonsdk.statistics.internal.UMImprintChangeCallback
            public void onImprintValueChanged(String str2, String str3) {
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                try {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> [云控]采样率配置变化, 重新请求配置数据: " + str2 + " " + str3);
                    AutoTrackManager.requestConfig(context, str3, new String(Base64.decode(str3.getBytes(), 0)));
                } catch (IllegalArgumentException e10) {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "Error decoding base64 string: " + e10.getMessage());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void requestConfig(final Context context, final String str, final String str2) {
        com.quick.qt.analytics.pro.h.a(new Runnable() { // from class: com.quick.qt.analytics.autotrack.AutoTrackManager.1
            @Override // java.lang.Runnable
            public void run() {
                final Context applicationContext = context.getApplicationContext();
                String str3 = UMServerURL.DEFAULT_URL + str2;
                HashMap map = new HashMap();
                map.put("Content-Type", HttpHeaders.Values.APPLICATION_JSON);
                new com.quick.qt.analytics.pro.e(str3, com.quick.qt.analytics.pro.e.a.GET, map, new com.quick.qt.analytics.pro.f() { // from class: com.quick.qt.analytics.autotrack.AutoTrackManager.1.1
                    @Override // com.quick.qt.analytics.pro.f
                    public void onRequestFailed(Throwable th) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> request : onRequestFailed: " + th.getMessage());
                    }

                    @Override // com.quick.qt.analytics.pro.f
                    public void onRequestSuccess(String str4) {
                        if (!TextUtils.isEmpty(str4)) {
                            AutoTrackManager.writeCfgFile(applicationContext, str4);
                            AutoTrackManager.writeLastRequestPath(applicationContext, str);
                        }
                        AutoTrackManager.loadSamplingRateCfg();
                    }

                    @Override // com.quick.qt.analytics.pro.f
                    public void onStartRequest() {
                    }
                }).a(3000, "");
            }
        });
    }

    public static boolean shouldReportEvent(String str, String str2) {
        synchronized (samplingRateTableLock) {
            try {
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> pageName: " + str2);
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> eventId: " + str);
                if (!samplingRateTable.containsKey(str) && !samplingRateTable.containsKey(str2)) {
                    return true;
                }
                Integer num = com.quick.qt.analytics.pro.j.f24288D.equals(str) ? samplingRateTable.get(str2) : samplingRateTable.get(str);
                if (num.intValue() == 0) {
                    return false;
                }
                if (1000000 == num.intValue()) {
                    return true;
                }
                return new Random().nextInt(1000001) <= num.intValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void writeCfgFile(Context context, String str) {
        try {
            synchronized (samplingRateCfgLock) {
                try {
                    File file = new File(context.getFilesDir(), CFG_CACHE_FILE);
                    if (file.exists()) {
                        file.delete();
                    }
                    HelperUtils.writeFile(file, str);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void writeLastRequestPath(Context context, String str) {
        try {
            context.getApplicationContext().getSharedPreferences(SP_LAST_CFG_REQUEST_PATH, 0).edit().putString("last_request_path", str).commit();
        } catch (Throwable unused) {
        }
    }

    @Override // com.quick.qt.analytics.autotrack.m
    public void enableAutoTrackFragment(Class<?> cls) {
        this.mFragmentAPI.enableAutoTrackFragment(cls);
    }

    @Override // com.quick.qt.analytics.autotrack.m
    public void enableAutoTrackFragments(List<Class<?>> list) {
        this.mFragmentAPI.enableAutoTrackFragments(list);
    }

    @Override // com.quick.qt.analytics.autotrack.m
    public void enableFragmentPageCollection(boolean z10) {
        this.mFragmentAPI.enableFragmentPageCollection(z10);
    }

    @Override // com.quick.qt.analytics.autotrack.l
    public List<Class> getIgnoredViewTypeList() {
        if (this.mIgnoredViewTypeList == null) {
            this.mIgnoredViewTypeList = new ArrayList();
        }
        return this.mIgnoredViewTypeList;
    }

    @Override // com.quick.qt.analytics.autotrack.m
    public void ignoreAutoTrackFragment(Class<?> cls) {
        this.mFragmentAPI.ignoreAutoTrackFragment(cls);
    }

    @Override // com.quick.qt.analytics.autotrack.m
    public void ignoreAutoTrackFragments(List<Class<?>> list) {
        this.mFragmentAPI.ignoreAutoTrackFragments(list);
    }

    @Override // com.quick.qt.analytics.autotrack.l
    public void ignoreView(View view) {
        if (view != null) {
            view.setTag(R.id.qt_analytics_tag_view_ignored, "1");
        }
    }

    @Override // com.quick.qt.analytics.autotrack.l
    public void ignoreViewType(Class cls) {
        if (cls == null) {
            return;
        }
        if (this.mIgnoredViewTypeList == null) {
            this.mIgnoredViewTypeList = new ArrayList();
        }
        if (this.mIgnoredViewTypeList.contains(cls)) {
            return;
        }
        this.mIgnoredViewTypeList.add(cls);
    }

    @Override // com.quick.qt.analytics.autotrack.l
    public boolean isActivityAutoTrackAppClickIgnored(Class<?> cls) {
        return false;
    }

    @Override // com.quick.qt.analytics.autotrack.l
    public boolean isAutoTrackEnabled() {
        return this.mAutoTrack;
    }

    @Override // com.quick.qt.analytics.autotrack.m
    public boolean isFragmentAutoTrackAppViewScreen(Class<?> cls) {
        return this.mFragmentAPI.isFragmentAutoTrackAppViewScreen(cls);
    }

    @Override // com.quick.qt.analytics.autotrack.m
    public boolean isFragmentPageCollectionEnabled() {
        return this.mFragmentAPI.isFragmentPageCollectionEnabled();
    }

    @Override // com.quick.qt.analytics.autotrack.m
    public boolean isTrackFragmentAppViewScreenEnabled() {
        return this.mFragmentAPI.isTrackFragmentAppViewScreenEnabled();
    }

    @Override // com.quick.qt.analytics.autotrack.m
    public void resumeIgnoredAutoTrackFragment(Class<?> cls) {
        this.mFragmentAPI.resumeIgnoredAutoTrackFragment(cls);
    }

    @Override // com.quick.qt.analytics.autotrack.m
    public void resumeIgnoredAutoTrackFragments(List<Class<?>> list) {
        this.mFragmentAPI.resumeIgnoredAutoTrackFragments(list);
    }

    public void setAutoEventEnabled(boolean z10) {
        this.mAutoTrack = z10;
    }

    @Override // com.quick.qt.analytics.autotrack.l
    public void setViewEventID(View view, String str) {
        if (view == null || TextUtils.isEmpty(str)) {
            return;
        }
        view.setTag(R.id.qt_analytics_tag_view_ekv_id, str);
    }

    @Override // com.quick.qt.analytics.autotrack.l
    public void setViewID(View view, String str) {
        if (view == null || TextUtils.isEmpty(str)) {
            return;
        }
        view.setTag(R.id.qt_analytics_tag_view_id, str);
    }

    @Override // com.quick.qt.analytics.autotrack.l
    public void setViewProperties(View view, JSONObject jSONObject) {
        if (view == null || jSONObject == null) {
            return;
        }
        view.setTag(R.id.qt_analytics_tag_view_properties, jSONObject);
    }

    private AutoTrackManager() {
        this.mIgnoredViewTypeList = new ArrayList();
        this.mAutoTrackIgnoredActivities = new ArrayList();
        this.mFragmentAPI = new g();
        FragmentTracker.addFragmentCallbacks(new k());
        FragmentTracker.addFragmentCallbacks(new i());
        loadIngoreTypeTable();
        loadSamplingRateCfg();
    }

    @Override // com.quick.qt.analytics.autotrack.l
    public void ignoreView(View view, boolean z10) {
        if (view != null) {
            view.setTag(R.id.qt_analytics_tag_view_ignored, z10 ? "1" : "0");
        }
    }

    @Override // com.quick.qt.analytics.autotrack.l
    public void setViewEventID(Dialog dialog, String str) {
        if (dialog != null) {
            try {
                if (TextUtils.isEmpty(str) || dialog.getWindow() == null) {
                    return;
                }
                dialog.getWindow().getDecorView().setTag(R.id.qt_analytics_tag_view_ekv_id, str);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    @Override // com.quick.qt.analytics.autotrack.l
    public void setViewID(Dialog dialog, String str) {
        if (dialog != null) {
            try {
                if (TextUtils.isEmpty(str) || dialog.getWindow() == null) {
                    return;
                }
                dialog.getWindow().getDecorView().setTag(R.id.qt_analytics_tag_view_id, str);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    @Override // com.quick.qt.analytics.autotrack.l
    public void setViewEventID(Object obj, String str) {
        Class<?> cls;
        Class<DialogInterfaceC1755h> cls2;
        Method method;
        Window window;
        if (obj == null) {
            return;
        }
        try {
            cls = Class.forName("android.support.v7.app.AlertDialog");
        } catch (Exception unused) {
            cls = null;
        }
        try {
            cls2 = DialogInterfaceC1755h.class;
            int i3 = DialogInterfaceC1755h.f30959g;
        } catch (Exception unused2) {
            cls2 = null;
        }
        if (cls == null) {
            cls = cls2;
        }
        if (cls == null) {
            return;
        }
        try {
            if (!cls.isInstance(obj) || TextUtils.isEmpty(str) || (method = obj.getClass().getMethod("getWindow", null)) == null || (window = (Window) method.invoke(obj, null)) == null) {
                return;
            }
            window.getDecorView().setTag(R.id.qt_analytics_tag_view_ekv_id, str);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.quick.qt.analytics.autotrack.l
    public void setViewID(Object obj, String str) {
        Class<?> cls;
        Class<DialogInterfaceC1755h> cls2;
        Method method;
        Window window;
        if (obj == null) {
            return;
        }
        try {
            cls = Class.forName("android.support.v7.app.AlertDialog");
        } catch (Exception unused) {
            cls = null;
        }
        try {
            cls2 = DialogInterfaceC1755h.class;
            int i3 = DialogInterfaceC1755h.f30959g;
        } catch (Exception unused2) {
            cls2 = null;
        }
        if (cls == null) {
            cls = cls2;
        }
        if (cls == null) {
            return;
        }
        try {
            if (!cls.isInstance(obj) || TextUtils.isEmpty(str) || (method = obj.getClass().getMethod("getWindow", null)) == null || (window = (Window) method.invoke(obj, null)) == null) {
                return;
            }
            window.getDecorView().setTag(R.id.qt_analytics_tag_view_id, str);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.quick.qt.analytics.autotrack.m
    public void trackFragmentAppViewScreen() {
    }

    @Override // com.quick.qt.analytics.autotrack.l
    public void ignoreAutoTrackActivities(List<Class<?>> list) {
    }

    @Override // com.quick.qt.analytics.autotrack.l
    public void ignoreAutoTrackActivity(Class<?> cls) {
    }

    @Override // com.quick.qt.analytics.autotrack.l
    public void resumeAutoTrackActivities(List<Class<?>> list) {
    }

    @Override // com.quick.qt.analytics.autotrack.l
    public void resumeAutoTrackActivity(Class<?> cls) {
    }
}
