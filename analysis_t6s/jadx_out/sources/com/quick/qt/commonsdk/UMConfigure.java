package com.quick.qt.commonsdk;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.exoplayer2.AbstractC1141j;
import com.quick.qt.analytics.AnalyticsConfig;
import com.quick.qt.analytics.autotrack.AutoTrackManager;
import com.quick.qt.analytics.middle.DevLog;
import com.quick.qt.analytics.pro.ak;
import com.quick.qt.analytics.pro.am;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.analytics.pro.bd;
import com.quick.qt.analytics.pro.be;
import com.quick.qt.analytics.pro.bg;
import com.quick.qt.analytics.pro.r;
import com.quick.qt.analytics.process.DBPathAdapter;
import com.quick.qt.commonsdk.config.FieldManager;
import com.quick.qt.commonsdk.debug.UMLog;
import com.quick.qt.commonsdk.debug.UMLogCommon;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.framework.UMEnvelopeBuild;
import com.quick.qt.commonsdk.framework.UMWorkDispatch;
import com.quick.qt.commonsdk.listener.OnGetOaidListener;
import com.quick.qt.commonsdk.service.UMGlobalContext;
import com.quick.qt.commonsdk.sm.CryptoProvider;
import com.quick.qt.commonsdk.statistics.AnalyticsConstants;
import com.quick.qt.commonsdk.statistics.SdkVersion;
import com.quick.qt.commonsdk.statistics.TagHelper;
import com.quick.qt.commonsdk.statistics.UMServerURL;
import com.quick.qt.commonsdk.statistics.common.DeviceConfig;
import com.quick.qt.commonsdk.statistics.common.MLog;
import com.quick.qt.commonsdk.utils.UMUtils;
import com.quick.qt.spm.SpmAgent;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class UMConfigure {
    public static final int DEVICE_TYPE_BOX = 2;
    public static final int DEVICE_TYPE_PHONE = 1;
    private static final String TAG = "QtConfigure";
    private static final String WRAPER_TYPE_COCOS2DX_X = "Cocos2d-x";
    private static final String WRAPER_TYPE_COCOS2DX_XLUA = "Cocos2d-x_lua";
    private static final String WRAPER_TYPE_FLUTTER = "flutter";
    private static final String WRAPER_TYPE_HYBRID = "hybrid";
    private static final String WRAPER_TYPE_NATIVE = "native";
    private static final String WRAPER_TYPE_PHONEGAP = "phonegap";
    private static final String WRAPER_TYPE_REACTNATIVE = "react-native";
    private static final String WRAPER_TYPE_UNITY = "Unity";
    private static final String WRAPER_TYPE_WEEX = "weex";
    private static boolean debugLog = false;
    private static OnGetOaidListener mOnGetOaidListener;
    public static UMLog umDebugLog = new UMLog();
    private static IDeviceInfo deviceInfo = null;
    private static Object deviceInfoLock = new Object();
    private static DBPathAdapter pathAdapter = null;
    private static Object pathAdapterLock = new Object();
    private static CryptoProvider cryptoProvider = null;
    private static Object cryptoProviderLock = new Object();
    private static boolean preInitComplete = false;
    private static Object PreInitLock = new Object();
    public static String sAppkey = "";
    public static String sChannel = "";
    public static transient String customDeviceId = "";
    public static boolean isInit = false;
    private static boolean devToolsEnable = false;
    private static boolean devLogClzExist = false;
    private static boolean needForward = false;
    private static int timeEventInterval = 15000;
    private static final String[] PROTECT_DOMAIN = {"https://ulogs.umeng.com", "https://ulogs.umengcloud.com", "https://aloguF.umeng.com", "https://alogsus.umeng.com"};
    private static final String[] BUSINESS_TYPE = {"apm", "push", "share", "ulink", "uverify", "usms", "urec", "abtest", "game", az.al};
    private static boolean isFinish = false;
    private static Object lockObject = new Object();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum BS_TYPE {
        APM,
        PUSH,
        SHARE,
        ULINK,
        UVERIFY,
        USMS,
        UREC,
        ABTEST,
        GAME,
        ZID
    }

    private static void deleteModuleTag(BS_TYPE bs_type, String str) {
        if (bs_type == null) {
            Log.e("UMLog", UMLogCommon.SC_10125);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.e("UMLog", UMLogCommon.SC_10120);
            return;
        }
        try {
            if (str.trim().getBytes().length > 64) {
                Log.e("UMLog", UMLogCommon.SC_10121);
                return;
            }
            int iOrdinal = bs_type.ordinal();
            String[] strArr = BUSINESS_TYPE;
            String str2 = iOrdinal < strArr.length ? strArr[iOrdinal] : "";
            if (TextUtils.isEmpty(str2)) {
                Log.e("UMLog", UMLogCommon.SC_10122);
                return;
            }
            TagHelper.deleteModuleTag(str2 + "_" + str);
        } catch (Throwable unused) {
        }
    }

    public static void enableLogNeedForward(boolean z10) {
        needForward = z10;
    }

    public static void enableSDKMonitor(boolean z10) {
        devToolsEnable = z10;
        if (UMUtils.isClassExists("com.quick.qt.analytics.middle.DevLog")) {
            DevLog.setDevToolsEnable(z10);
        }
    }

    private static Class<?> getClass(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static CryptoProvider getCryptoProvider(Context context) {
        CryptoProvider cryptoProvider2;
        synchronized (cryptoProviderLock) {
            try {
                if (cryptoProvider == null) {
                    MLog.i("用户自定义CryptoProvider接口对象未注册。");
                }
                cryptoProvider2 = cryptoProvider;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cryptoProvider2;
    }

    private static String getCurrentActivityName() {
        return r.f24465a;
    }

    public static DBPathAdapter getDBPathAdapter() {
        DBPathAdapter dBPathAdapter;
        synchronized (pathAdapterLock) {
            try {
                if (pathAdapter == null) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "用户自定义DBPathAdapter未设置，使用默认DBPathAdapter");
                    pathAdapter = new com.quick.qt.analytics.process.b();
                }
                dBPathAdapter = pathAdapter;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dBPathAdapter;
    }

    private static Object getDecInstanceObject(Class<?> cls) {
        Constructor<?> declaredConstructor;
        if (cls == null) {
            return null;
        }
        try {
            declaredConstructor = cls.getDeclaredConstructor(null);
        } catch (NoSuchMethodException unused) {
            declaredConstructor = null;
        }
        if (declaredConstructor == null) {
            return null;
        }
        declaredConstructor.setAccessible(true);
        try {
            return declaredConstructor.newInstance(null);
        } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException unused2) {
            return null;
        }
    }

    private static Method getDecMethod(Class<?> cls, String str, Class<?>[] clsArr) {
        Method declaredMethod = null;
        if (cls != null) {
            try {
                declaredMethod = cls.getDeclaredMethod(str, clsArr);
            } catch (NoSuchMethodException unused) {
            }
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
            }
        }
        return declaredMethod;
    }

    private static boolean getDevToolsEnable() {
        return devToolsEnable;
    }

    public static IDeviceInfo getDeviceInfo() {
        IDeviceInfo iDeviceInfo;
        synchronized (deviceInfoLock) {
            try {
                if (deviceInfo == null) {
                    MLog.i("用户自定义DeviceInfo工具类未设置，使用QtDeviceInfo工具类。");
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "用户自定义DeviceInfo工具类未设置，使用QtDeviceInfo工具类");
                    deviceInfo = new QtDeviceInfo();
                }
                iDeviceInfo = deviceInfo;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iDeviceInfo;
    }

    public static int getEventTimeInterval() {
        return timeEventInterval;
    }

    public static boolean getInitStatus() {
        boolean z10;
        synchronized (lockObject) {
            z10 = isFinish;
        }
        return z10;
    }

    private static Map<String, String> getModuleTags() {
        try {
            return TagHelper.getModuleTags();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void getOaid(Context context, OnGetOaidListener onGetOaidListener) {
        if (context == null) {
            if (debugLog) {
                Log.e(TAG, "context is null !!!");
            }
        } else {
            final Context applicationContext = context.getApplicationContext();
            mOnGetOaidListener = onGetOaidListener;
            new Thread(new Runnable() { // from class: com.quick.qt.commonsdk.UMConfigure.1
                @Override // java.lang.Runnable
                public void run() {
                    String strA = am.a(applicationContext);
                    if (UMConfigure.mOnGetOaidListener != null) {
                        UMConfigure.mOnGetOaidListener.onGetOaid(strA);
                    }
                }
            }).start();
        }
    }

    public static String[] getTestDeviceInfo(Context context) {
        String[] strArr = new String[2];
        if (context != null) {
            try {
                strArr[0] = DeviceConfig.getDeviceIdForGeneral(context);
                strArr[1] = DeviceConfig.getMac(context);
            } catch (Exception unused) {
            }
        }
        return strArr;
    }

    public static String getUMIDString(Context context) {
        if (context != null) {
            return UMUtils.getUMId(context.getApplicationContext());
        }
        return null;
    }

    public static String getUmengZID(Context context) {
        return null;
    }

    public static void init(Context context, int i3, String str) {
        init(context, null, null, i3, str);
    }

    private static void initSpm(Context context) {
        try {
            SpmAgent.init(context);
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> init spm module success.");
        } catch (Throwable unused) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> init spm module failed.");
        }
    }

    private static void invoke(Method method, Object obj, Object[] objArr) {
        if (method == null || obj == null) {
            return;
        }
        try {
            method.invoke(obj, objArr);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
        }
    }

    public static boolean isDebugLog() {
        return debugLog;
    }

    public static boolean isDevLogClzExist() {
        return devLogClzExist && devToolsEnable;
    }

    private static Boolean isInForeground() {
        return Boolean.valueOf(bg.a().b());
    }

    private static boolean isPreInit() {
        boolean z10;
        synchronized (PreInitLock) {
            z10 = preInitComplete;
        }
        return z10;
    }

    public static boolean needForward() {
        return needForward;
    }

    public static boolean needSendZcfgEnv(Context context) {
        File filesDir = context.getFilesDir();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(filesDir.getAbsolutePath());
        sb2.append(File.separator);
        sb2.append(bd.f24132l);
        return !new File(sb2.toString()).exists();
    }

    public static void preInit(Context context, String str, String str2) throws SdkDomainUndefined {
        if (TextUtils.isEmpty(UMServerURL.DEFAULT_URL) || TextUtils.isEmpty(UMServerURL.SECONDARY_URL) || TextUtils.isEmpty(com.quick.qt.commonsdk.stateless.a.f24826h)) {
            throw new SdkDomainUndefined("收数域名未设置，请在调用SDK预初始化函数前调用 setCustomDomain 函数设置收数域名!");
        }
        try {
            Method method = Class.forName("com.umeng.visual.VisualAgent").getMethod("getWssDomain", null);
            if (method != null) {
                method.setAccessible(true);
                Object objInvoke = method.invoke(null, null);
                if (objInvoke != null && (objInvoke instanceof String)) {
                    String str3 = (String) objInvoke;
                    if (TextUtils.isEmpty(str3)) {
                        throw new SdkDomainUndefined("websocket服务域名未设置，请在调用SDK预初始化函数前调用 VisualAgent.setWssDomain 函数设置websocket服务域名!");
                    }
                    if (!str3.startsWith("wss://")) {
                        throw new SdkDomainUndefined("websocket服务域名应用以 wss:// 开头，请检查VisualAgent.setWssDomain接口传入的域名是否正确。");
                    }
                }
            }
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException unused) {
        }
        if (context == null) {
            if (debugLog) {
                Log.e(TAG, "preInit: context is null, pls check!");
                return;
            }
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (TextUtils.isEmpty(str)) {
            str = UMUtils.getAppkeyByXML(applicationContext);
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = UMUtils.getChannelByXML(applicationContext);
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "Unknown";
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        sAppkey = str;
        sChannel = str2;
        devLogClzExist = UMUtils.isClassExists("com.quick.qt.analytics.middle.DevLog");
        UMGlobalContext.getInstance(applicationContext);
        r.a(applicationContext);
        AutoTrackManager.getInstance();
        if (!needSendZcfgEnv(applicationContext)) {
            FieldManager.a().a(applicationContext);
        }
        initSpm(applicationContext);
        synchronized (PreInitLock) {
            preInitComplete = true;
        }
    }

    public static void registerCryptoProvider(Context context, CryptoProvider cryptoProvider2) {
        synchronized (cryptoProviderLock) {
            if (cryptoProvider2 != null) {
                try {
                    cryptoProvider = cryptoProvider2;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void resetStorePath() {
        resetStorePrefix("qt_");
    }

    public static void resetStorePrefix(String str) {
        ak.b().a(str);
    }

    public static void setAppVersion(String str, int i3) {
        if (TextUtils.isEmpty(str) || i3 == 0) {
            return;
        }
        AnalyticsConfig.setCustomAppVersion(str, i3);
    }

    private static void setCheckDevice(boolean z10) {
        AnalyticsConstants.CHECK_DEVICE = z10;
    }

    public static void setCustomDeviceId(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        customDeviceId = str;
        UMUtils.setCustomDeviceId(context, str);
    }

    public static void setCustomDomain(String str, String str2) {
        Method declaredMethod;
        Method declaredMethod2;
        if (TextUtils.isEmpty(str)) {
            if (debugLog) {
                UMLog.mutlInfo(UMLogCommon.SC_10016, 2, "");
            }
            Log.e("UMLog", UMLogCommon.SC_10016);
            return;
        }
        String[] strArr = PROTECT_DOMAIN;
        if (Arrays.asList(strArr).contains(str)) {
            throw new a(UMLogCommon.SC_10018);
        }
        if (!TextUtils.isEmpty(str2) && Arrays.asList(strArr).contains(str2)) {
            throw new a(UMLogCommon.SC_10019);
        }
        UMServerURL.DEFAULT_URL = str;
        if (TextUtils.isEmpty(str2)) {
            if (debugLog) {
                UMLog.mutlInfo(UMLogCommon.SC_10017, 2, "");
            }
            UMLog.mutlInfo(UMLogCommon.SC_10017, 2, "");
            UMServerURL.SECONDARY_URL = str;
        } else {
            UMServerURL.SECONDARY_URL = str2;
        }
        try {
            Class<?> cls = getClass("com.umeng.umcrash.UMCrash");
            if (cls != null && (declaredMethod2 = cls.getDeclaredMethod("setCustomDomainCrash", String.class)) != null) {
                declaredMethod2.setAccessible(true);
                declaredMethod2.invoke(cls, str);
                Log.i("QtLog", "Crash sdk设置域名成功。");
            }
        } catch (Throwable unused) {
        }
        try {
            Class<?> cls2 = getClass("com.umeng.umefs.UMEfs");
            if (cls2 == null || (declaredMethod = cls2.getDeclaredMethod("setCustomDomainEfs", String.class)) == null) {
                return;
            }
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(cls2, str);
            Log.i("QtLog", "Efs sdk设置域名成功。");
        } catch (Throwable unused2) {
        }
    }

    public static void setDBPathAdapter(DBPathAdapter dBPathAdapter) {
        synchronized (pathAdapterLock) {
            if (dBPathAdapter != null) {
                try {
                    pathAdapter = dBPathAdapter;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void setDebugKey(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashMap map = new HashMap();
        map.put(AnalyticsConfig.DEBUG_KEY, str);
        AnalyticsConfig.turnOnRealTimeDebug(map);
    }

    public static void setDeviceInfo(IDeviceInfo iDeviceInfo) {
        synchronized (deviceInfoLock) {
            if (iDeviceInfo != null) {
                try {
                    deviceInfo = iDeviceInfo;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void setEncryptEnabled(boolean z10) {
        com.quick.qt.commonsdk.statistics.b.a(z10);
    }

    public static void setEventTimeInterval(int i3) {
        if (i3 < 1000 || i3 > 300000) {
            MLog.w("interval must be between 1000 and 300000");
        } else {
            timeEventInterval = i3;
        }
    }

    private static void setLatencyWindow(long j) {
        com.quick.qt.commonsdk.statistics.a.c = ((int) j) * 1000;
    }

    public static void setLogEnabled(boolean z10) {
        try {
            debugLog = z10;
            MLog.DEBUG = z10;
            invoke(getDecMethod(getClass("com.umeng.umcrash.UMCrash"), "setDebug", new Class[]{Boolean.TYPE}), new Object[]{Boolean.valueOf(z10)});
        } catch (Exception e10) {
            if (debugLog) {
                AbstractC1141j.y("set log enabled e is ", TAG, e10);
            }
        } catch (Throwable th) {
            if (debugLog) {
                AbstractC1141j.A("set log enabled e is ", TAG, th);
            }
        }
    }

    private static void setModuleTag(BS_TYPE bs_type, String str, String str2) {
        try {
            if (bs_type == null) {
                Log.e("UMLog", UMLogCommon.SC_10124);
                return;
            }
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                if (str.trim().getBytes().length > 64) {
                    Log.e("UMLog", UMLogCommon.SC_10117);
                    return;
                }
                if (str2.trim().getBytes().length > 128) {
                    Log.e("UMLog", UMLogCommon.SC_10118);
                    return;
                }
                int iOrdinal = bs_type.ordinal();
                String[] strArr = BUSINESS_TYPE;
                String str3 = iOrdinal < strArr.length ? strArr[iOrdinal] : "";
                if (TextUtils.isEmpty(str3)) {
                    Log.e("UMLog", UMLogCommon.SC_10119);
                    return;
                }
                TagHelper.setModuleTag(str3 + "_" + str, str2);
                return;
            }
            Log.e("UMLog", UMLogCommon.SC_10116);
        } catch (Throwable unused) {
        }
    }

    public static void setProcessEvent(boolean z10) {
        AnalyticsConstants.SUB_PROCESS_EVENT = z10;
    }

    private static void setWraperType(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            if (str.equals(WRAPER_TYPE_NATIVE)) {
                com.quick.qt.commonsdk.stateless.a.f24820a = WRAPER_TYPE_NATIVE;
                com.quick.qt.commonsdk.statistics.a.f24844a = WRAPER_TYPE_NATIVE;
            } else if (str.equals(WRAPER_TYPE_COCOS2DX_X)) {
                com.quick.qt.commonsdk.stateless.a.f24820a = WRAPER_TYPE_COCOS2DX_X;
                com.quick.qt.commonsdk.statistics.a.f24844a = WRAPER_TYPE_COCOS2DX_X;
            } else if (str.equals(WRAPER_TYPE_COCOS2DX_XLUA)) {
                com.quick.qt.commonsdk.stateless.a.f24820a = WRAPER_TYPE_COCOS2DX_XLUA;
                com.quick.qt.commonsdk.statistics.a.f24844a = WRAPER_TYPE_COCOS2DX_XLUA;
            } else if (str.equals(WRAPER_TYPE_UNITY)) {
                com.quick.qt.commonsdk.stateless.a.f24820a = WRAPER_TYPE_UNITY;
                com.quick.qt.commonsdk.statistics.a.f24844a = WRAPER_TYPE_UNITY;
            } else if (str.equals(WRAPER_TYPE_REACTNATIVE)) {
                com.quick.qt.commonsdk.stateless.a.f24820a = WRAPER_TYPE_REACTNATIVE;
                com.quick.qt.commonsdk.statistics.a.f24844a = WRAPER_TYPE_REACTNATIVE;
            } else if (str.equals(WRAPER_TYPE_PHONEGAP)) {
                com.quick.qt.commonsdk.stateless.a.f24820a = WRAPER_TYPE_PHONEGAP;
                com.quick.qt.commonsdk.statistics.a.f24844a = WRAPER_TYPE_PHONEGAP;
            } else if (str.equals(WRAPER_TYPE_WEEX)) {
                com.quick.qt.commonsdk.stateless.a.f24820a = WRAPER_TYPE_WEEX;
                com.quick.qt.commonsdk.statistics.a.f24844a = WRAPER_TYPE_WEEX;
            } else if (str.equals(WRAPER_TYPE_HYBRID)) {
                com.quick.qt.commonsdk.stateless.a.f24820a = WRAPER_TYPE_HYBRID;
                com.quick.qt.commonsdk.statistics.a.f24844a = WRAPER_TYPE_HYBRID;
            } else if (str.equals(WRAPER_TYPE_FLUTTER)) {
                com.quick.qt.commonsdk.stateless.a.f24820a = WRAPER_TYPE_FLUTTER;
                com.quick.qt.commonsdk.statistics.a.f24844a = WRAPER_TYPE_FLUTTER;
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        com.quick.qt.commonsdk.stateless.a.f24821b = str2;
        com.quick.qt.commonsdk.statistics.a.f24845b = str2;
    }

    public static void init(Context context, String str, String str2, int i3, String str3) {
        Method declaredMethod;
        try {
            if (debugLog) {
                Log.i(TAG, "common version is 1.9.2.PX");
                Log.i(TAG, "common type is " + SdkVersion.SDK_TYPE);
            }
            if (context == null) {
                if (debugLog) {
                    Log.e(TAG, "context is null !!!");
                    return;
                }
                return;
            }
            if (isInit) {
                if (debugLog) {
                    Log.e(TAG, "has inited !!!");
                    return;
                }
                return;
            }
            Context applicationContext = context.getApplicationContext();
            if (!isPreInit()) {
                preInit(applicationContext, str, str2);
                if (!isPreInit()) {
                    return;
                }
            }
            if (devLogClzExist && devToolsEnable) {
                be.a(str, sChannel);
            }
            UMEnvelopeBuild.registerNetReceiver(applicationContext);
            UMUtils.setAppkey(applicationContext, sAppkey);
            String lastAppkey = UMUtils.getLastAppkey(applicationContext);
            if (!TextUtils.isEmpty(sAppkey) && !sAppkey.equals(lastAppkey)) {
                if (!TextUtils.isEmpty(lastAppkey) && debugLog) {
                    UMLog.mutlInfo(UMLogCommon.SC_10008, 2, "");
                }
                UMUtils.setLastAppkey(applicationContext, sAppkey);
            }
            if (debugLog) {
                Log.i(TAG, "current appkey is " + sAppkey + ", last appkey is " + lastAppkey);
            }
            if (debugLog) {
                String appkeyByXML = UMUtils.getAppkeyByXML(applicationContext);
                if (!TextUtils.isEmpty(sAppkey) && !TextUtils.isEmpty(appkeyByXML) && !sAppkey.equals(appkeyByXML)) {
                    UMLog.mutlInfo(UMLogCommon.SC_10011, 3, "", new String[]{"@", MqttTopic.MULTI_LEVEL_WILDCARD}, new String[]{sAppkey, appkeyByXML});
                }
            }
            UMUtils.setChannel(applicationContext, sChannel);
            if (debugLog) {
                Log.i(TAG, "channel is " + sChannel);
            }
            try {
                com.quick.qt.analytics.b.b().e(applicationContext);
                if (debugLog) {
                    UMLog.mutlInfo(UMLogCommon.SC_10003, 2, "");
                }
            } catch (Throwable unused) {
            }
            AnalyticsConstants.setDeviceType(i3);
            try {
                Class<?> cls = Class.forName("com.umeng.umefs.UMEfs");
                Method declaredMethod2 = cls.getDeclaredMethod("init", Context.class, String.class, String.class);
                if (declaredMethod2 != null) {
                    declaredMethod2.setAccessible(true);
                    declaredMethod2.invoke(cls, applicationContext, sAppkey, sChannel);
                    if (debugLog) {
                        UMLog.mutlInfo(UMLogCommon.SC_10020, 2, "");
                    }
                }
                Class<?> cls2 = Class.forName("com.umeng.umcrash.UMCrash");
                if (SdkVersion.SDK_TYPE == 1 && (declaredMethod = cls2.getDeclaredMethod("useIntlServices", Boolean.TYPE)) != null) {
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(cls2, Boolean.TRUE);
                }
                Method declaredMethod3 = cls2.getDeclaredMethod("init", Context.class, String.class, String.class);
                if (declaredMethod3 != null) {
                    declaredMethod3.setAccessible(true);
                    declaredMethod3.invoke(cls2, applicationContext, sAppkey, sChannel);
                    if (debugLog) {
                        UMLog.mutlInfo(UMLogCommon.SC_10014, 2, "");
                    }
                }
            } catch (Throwable unused2) {
            }
            try {
                Method declaredMethod4 = Class.forName("com.umeng.vt.facade.EventFacade").getDeclaredMethod("init", Application.class, String.class, String.class, Integer.TYPE, String.class);
                if (declaredMethod4 != null) {
                    declaredMethod4.invoke(null, applicationContext, sAppkey, sChannel, Integer.valueOf(i3), str3);
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>初始化 EventFacade 成功.");
                }
            } catch (Throwable unused3) {
            }
            try {
                Method declaredMethod5 = Class.forName("com.umeng.vt.common.VTTracker").getDeclaredMethod("init", Application.class, String.class);
                if (declaredMethod5 != null) {
                    declaredMethod5.invoke(null, applicationContext, sAppkey);
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>初始化 VTTracker 成功.");
                }
            } catch (Throwable unused4) {
            }
            synchronized (lockObject) {
                isFinish = true;
            }
            if (needSendZcfgEnv(applicationContext)) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 走零号报文发送逻辑");
                UMWorkDispatch.sendEvent(applicationContext, com.quick.qt.commonsdk.internal.a.f24794p, com.quick.qt.commonsdk.internal.b.a(applicationContext).a(), null);
            } else {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 走正常逻辑.");
                if (FieldManager.b()) {
                    UMWorkDispatch.sendEvent(applicationContext, com.quick.qt.commonsdk.internal.a.f24801y, com.quick.qt.commonsdk.internal.b.a(applicationContext).a(), null);
                }
            }
            synchronized (lockObject) {
                isFinish = true;
            }
        } catch (Exception e10) {
            if (debugLog) {
                AbstractC1141j.y("init e is ", TAG, e10);
            }
        } catch (Throwable th) {
            if (debugLog) {
                AbstractC1141j.A("init e is ", TAG, th);
            }
        }
        if (!isInit) {
            isInit = true;
        }
        if (devLogClzExist && devToolsEnable) {
            be.a(str);
        }
    }

    private static void invoke(Method method, Object[] objArr) {
        if (method != null) {
            try {
                method.invoke(null, objArr);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
    }
}
