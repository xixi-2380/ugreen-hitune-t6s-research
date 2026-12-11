package com.quick.qt.commonsdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.android.exoplayer2.AbstractC1141j;
import com.quick.qt.analytics.AnalyticsConfig;
import com.quick.qt.analytics.c;
import com.quick.qt.analytics.pro.ak;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.commonsdk.UMConfigure;
import com.quick.qt.commonsdk.config.FieldManager;
import com.quick.qt.commonsdk.debug.UMLog;
import com.quick.qt.commonsdk.debug.UMLogCommon;
import com.quick.qt.commonsdk.framework.UMEnvelopeBuild;
import com.quick.qt.commonsdk.framework.UMFrUtils;
import com.quick.qt.commonsdk.internal.crash.UMCrashManager;
import com.quick.qt.commonsdk.statistics.AnalyticsConstants;
import com.quick.qt.commonsdk.statistics.UMServerURL;
import com.quick.qt.commonsdk.statistics.common.DeviceConfig;
import com.quick.qt.commonsdk.statistics.common.MLog;
import com.quick.qt.commonsdk.statistics.idtracking.j;
import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.microedition.khronos.opengles.GL10;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class UMUtils {
    public static final int DEFAULT_TIMEZONE = 8;
    private static final String KEY_APP_KEY = "appkey";
    private static final String KEY_CHANNEL = "channel";
    private static final String KEY_CUSTOM_DEVICE_ID = "custom_device_id";
    private static final String KEY_LAST_APP_KEY = "last_appkey";
    private static final String KEY_MIUI_VERSION_NAME = "ro.miui.ui.version.name";
    private static final String KEY_SESSION_ID = "session_id";
    public static final String MOBILE_NETWORK = "2G/3G";
    private static final String SD_PERMISSION = "android.permission.WRITE_EXTERNAL_STORAGE";
    private static final String TAG = "UMUtils";
    public static final String UNKNOWN = "";
    public static final String WIFI = "Wi-Fi";
    private static final String KEY_SHARED_PREFERENCES_NAME = ak.b().b(ak.j);
    private static final Pattern pattern = Pattern.compile("UTDID\">([^<]+)");
    private static final String SP_FILE_NAME = ak.b().b(ak.f23984l);
    private static Object spLock = new Object();
    public static volatile String VALUE_ANALYTICS_VERSION = "";
    public static volatile String VALUE_GAME_VERSION = "";
    public static volatile String VALUE_PUSH_VERSION = "";
    public static volatile String VALUE_SHARE_VERSION = "";
    public static volatile String VALUE_APM_VERSION = "";
    public static volatile String VALUE_EFS_VERSION = "";
    public static volatile String VALUE_VERIFY_VERSION = "";
    public static volatile String VALUE_SMS_VERSION = "";
    public static volatile String VALUE_REC_VERSION_NAME = "";
    public static volatile String VALUE_VISUAL_VERSION = "";
    public static volatile String VALUE_ASMS_VERSION = "";
    public static volatile String VALUE_LINK_VERSION = "";
    public static volatile String VALUE_ABTEST_VERSION = "";
    private static volatile String sAppVersionName = "";
    private static volatile String sAppVersionCode = "";

    public static void JSonObj2Map(JSONObject jSONObject, Map<String, Object> map) {
        if (jSONObject == null || map == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                String strValueOf = String.valueOf(itKeys.next());
                if (!TextUtils.isEmpty(strValueOf)) {
                    Object obj = jSONObject.get(strValueOf);
                    if (isSupportType(obj)) {
                        map.put(strValueOf, obj);
                    } else if (obj instanceof Boolean) {
                        map.put(strValueOf, Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0));
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static String MD5(String str) {
        try {
            if (str == null) {
                return null;
            }
            try {
                try {
                    byte[] bytes = str.getBytes();
                    MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
                    messageDigest.reset();
                    messageDigest.update(bytes);
                    byte[] bArrDigest = messageDigest.digest();
                    StringBuffer stringBuffer = new StringBuffer();
                    for (byte b10 : bArrDigest) {
                        stringBuffer.append(String.format("%02X", Byte.valueOf(b10)));
                    }
                    return stringBuffer.toString();
                } catch (Exception e10) {
                    if (AnalyticsConstants.UM_DEBUG) {
                        AbstractC1141j.y("MD5 e is ", TAG, e10);
                    }
                    return null;
                }
            } catch (Exception unused) {
                return str.replaceAll("[^[a-z][A-Z][0-9][.][_]]", "");
            }
        } catch (Throwable th) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.A("MD5 e is ", TAG, th);
            }
            return null;
        }
    }

    private static String byte2HexFormatted(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (int i3 = 0; i3 < bArr.length; i3++) {
            String hexString = Integer.toHexString(bArr[i3]);
            int length = hexString.length();
            if (length == 1) {
                hexString = "0".concat(hexString);
            }
            if (length > 2) {
                hexString = hexString.substring(length - 2, length);
            }
            sb2.append(hexString.toUpperCase());
            if (i3 < bArr.length - 1) {
                sb2.append(':');
            }
        }
        return sb2.toString();
    }

    private static String bytes2Hex(byte[] bArr) {
        String strM = "";
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            if (hexString.length() == 1) {
                strM = o.m(strM, "0");
            }
            strM = o.m(strM, hexString);
        }
        return strM;
    }

    public static boolean checkPermission(Context context, String str) {
        if (context == null) {
            return false;
        }
        try {
            return ((Integer) Class.forName("android.content.Context").getMethod("checkSelfPermission", String.class).invoke(context, str)).intValue() == 0;
        } catch (Exception e10) {
            UMCrashManager.reportCrash(context, e10);
            return false;
        }
    }

    public static void createFlagFile(Context context, String str) {
        File filesDir = context.getFilesDir();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(filesDir.getAbsolutePath());
        File file = new File(d1.p(File.separator, str, sb2));
        if (file.exists()) {
            return;
        }
        try {
            file.createNewFile();
        } catch (Throwable unused) {
        }
    }

    public static String encryptBySHA1(String str) {
        try {
            try {
                byte[] bytes = str.getBytes();
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                    messageDigest.update(bytes);
                    return bytes2Hex(messageDigest.digest());
                } catch (Exception unused) {
                    return null;
                }
            } catch (Exception e10) {
                if (AnalyticsConstants.UM_DEBUG) {
                    AbstractC1141j.y("encrypt by SHA1 e is ", TAG, e10);
                }
                return null;
            }
        } catch (Throwable th) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.A("encrypt by SHA1 e is ", TAG, th);
            }
            return null;
        }
    }

    public static boolean flagFileExist(Context context, String str) {
        File filesDir = context.getFilesDir();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(filesDir.getAbsolutePath());
        return new File(d1.p(File.separator, str, sb2)).exists();
    }

    public static String genId() {
        return "1234567890";
    }

    public static byte[] genIv() {
        byte[] miniArray = getMiniArray();
        return new byte[]{10, 1, (byte) (10 + 1), 5, 4, (byte) (10 + 5), 7, 9, BinaryMemcacheOpcodes.QUITQ, 3, miniArray[0], miniArray[1], miniArray[2], miniArray[3], miniArray[4], (byte) (100 - 9)};
    }

    public static String[] getActiveUser(Context context) {
        return c.a(context);
    }

    public static String getApmFlag() {
        Method declaredMethod;
        try {
            Class<?> cls = getClass("com.umeng.umcrash.UMCrash");
            if (cls == null || (declaredMethod = cls.getDeclaredMethod("getUMAPMFlag", null)) == null) {
                return "";
            }
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(cls, null);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String getAppName(Context context) {
        return DeviceConfig.getAppName(context);
    }

    public static String getAppVersinoCode(Context context, String str) {
        if (context != null && str != null) {
            try {
                PackageInfo packageInfoA = a.a().a(context, str, 64);
                if (packageInfoA != null) {
                    return String.valueOf(packageInfoA.versionCode);
                }
            } catch (Exception e10) {
                if (AnalyticsConstants.UM_DEBUG) {
                    AbstractC1141j.y("get app version code e is ", TAG, e10);
                }
            } catch (Throwable th) {
                if (AnalyticsConstants.UM_DEBUG) {
                    AbstractC1141j.A("get app version code e is ", TAG, th);
                }
            }
        }
        return "";
    }

    public static String getAppVersionCode(Context context) {
        if (context == null) {
            return "";
        }
        int customAppVersionCode = AnalyticsConfig.getCustomAppVersionCode();
        if (customAppVersionCode > 0) {
            return String.valueOf(customAppVersionCode);
        }
        try {
            PackageInfo packageInfoA = a.a().a(context, context.getPackageName(), 64);
            if (packageInfoA == null) {
                return "";
            }
            String strValueOf = String.valueOf(packageInfoA.versionCode);
            sAppVersionCode = strValueOf;
            return strValueOf;
        } catch (Exception e10) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.y("get app version code e is ", TAG, e10);
            }
            return "";
        } catch (Throwable th) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.A("get app version code e is ", TAG, th);
            }
            return "";
        }
    }

    public static String getAppVersionName(Context context) {
        if (context == null) {
            return "";
        }
        try {
            String customAppVersionName = AnalyticsConfig.getCustomAppVersionName();
            if (!TextUtils.isEmpty(customAppVersionName)) {
                return customAppVersionName;
            }
        } catch (Throwable unused) {
        }
        try {
            PackageInfo packageInfoA = a.a().a(context, context.getPackageName(), 64);
            if (packageInfoA == null) {
                return "";
            }
            String str = packageInfoA.versionName;
            sAppVersionName = str;
            return str;
        } catch (Throwable th) {
            if (!AnalyticsConstants.UM_DEBUG) {
                return "";
            }
            AbstractC1141j.A("get app version name e is ", TAG, th);
            return "";
        }
    }

    public static String getAppkey(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return !TextUtils.isEmpty(UMConfigure.sAppkey) ? UMConfigure.sAppkey : getMultiProcessSP(context, "appkey");
        } catch (Exception e10) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.y("get app key e is ", TAG, e10);
            }
            UMCrashManager.reportCrash(context, e10);
            return null;
        } catch (Throwable th) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.A("get app key e is ", TAG, th);
            }
            UMCrashManager.reportCrash(context, th);
            return null;
        }
    }

    public static String getAppkeyByXML(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null) {
                return null;
            }
            String string = applicationInfo.metaData.getString("UMENG_APPKEY");
            if (string != null) {
                return string.trim();
            }
            if (!AnalyticsConstants.UM_DEBUG) {
                return null;
            }
            MLog.i(AnalyticsConstants.LOG_TAG, "Could not read UMENG_APPKEY meta-data from AndroidManifest.xml.");
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Properties getBuildProp() throws Throwable {
        Properties properties = new Properties();
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(new File(Environment.getRootDirectory(), "build.prop"));
                try {
                    properties.load(fileInputStream2);
                    fileInputStream2.close();
                    return properties;
                } catch (IOException unused) {
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    return properties;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused3) {
                return properties;
            }
        } catch (IOException unused4) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String getCPU() {
        String line = null;
        try {
            try {
                FileReader fileReader = new FileReader("/proc/cpuinfo");
                try {
                    BufferedReader bufferedReader = new BufferedReader(fileReader, 1024);
                    line = bufferedReader.readLine();
                    bufferedReader.close();
                    fileReader.close();
                } catch (IOException e10) {
                    if (AnalyticsConstants.UM_DEBUG) {
                        Log.e(TAG, "Could not read from file /proc/cpuinfo, e is " + e10);
                    }
                }
            } catch (FileNotFoundException e11) {
                if (AnalyticsConstants.UM_DEBUG) {
                    Log.e(TAG, "Could not read from file /proc/cpuinfo, e is " + e11);
                }
            }
            return line != null ? line.substring(line.indexOf(58) + 1).trim() : "";
        } catch (Exception e12) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.y("get cpu e is ", TAG, e12);
            }
            return "";
        } catch (Throwable th) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.A("get cpu e is ", TAG, th);
            }
            return "";
        }
    }

    public static String getChannel(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return !TextUtils.isEmpty(UMConfigure.sChannel) ? UMConfigure.sChannel : getMultiProcessSP(context, "channel");
        } catch (Exception e10) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.y("get channel e is ", TAG, e10);
            }
            UMCrashManager.reportCrash(context, e10);
            return null;
        } catch (Throwable th) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.A("get channel e is ", TAG, th);
            }
            UMCrashManager.reportCrash(context, th);
            return null;
        }
    }

    public static String getChannelByXML(Context context) {
        Bundle bundle;
        Object obj;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null || (obj = bundle.get("UMENG_CHANNEL")) == null) {
                return null;
            }
            String string = obj.toString();
            if (string != null) {
                return string.trim();
            }
            if (!AnalyticsConstants.UM_DEBUG) {
                return null;
            }
            MLog.i(AnalyticsConstants.LOG_TAG, "Could not read UMENG_CHANNEL meta-data from AndroidManifest.xml.");
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> getClass(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String getCustomDeviceId(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return !TextUtils.isEmpty(UMConfigure.customDeviceId) ? UMConfigure.customDeviceId : getMultiProcessSP(context, KEY_CUSTOM_DEVICE_ID);
        } catch (Exception e10) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.y("get CustomDeviceId key e is ", TAG, e10);
            }
            UMCrashManager.reportCrash(context, e10);
            return null;
        } catch (Throwable th) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.A("get CustomDeviceId key e is ", TAG, th);
            }
            UMCrashManager.reportCrash(context, th);
            return null;
        }
    }

    public static String getDeviceType(Context context) {
        if (context == null) {
            return "Phone";
        }
        try {
            return (context.getResources().getConfiguration().screenLayout & 15) >= 3 ? "Tablet" : "Phone";
        } catch (Exception e10) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.y("get device type e is ", TAG, e10);
            }
            UMCrashManager.reportCrash(context, e10);
            return null;
        } catch (Throwable th) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.A("get device type e is ", TAG, th);
            }
            UMCrashManager.reportCrash(context, th);
            return null;
        }
    }

    public static String getDisplayResolution(Context context) {
        if (context == null) {
            return "";
        }
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager == null) {
                return "";
            }
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            int i3 = displayMetrics.widthPixels;
            return String.valueOf(displayMetrics.heightPixels) + WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD + String.valueOf(i3);
        } catch (Exception e10) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.y("get display resolution e is ", TAG, e10);
            }
            UMCrashManager.reportCrash(context, e10);
            return "";
        } catch (Throwable th) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.A("get display resolution e is ", TAG, th);
            }
            UMCrashManager.reportCrash(context, th);
            return "";
        }
    }

    public static String getFileMD5(File file) {
        try {
            try {
                byte[] bArr = new byte[1024];
                try {
                    if (!file.isFile()) {
                        return "";
                    }
                    MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
                    FileInputStream fileInputStream = new FileInputStream(file);
                    while (true) {
                        int i3 = fileInputStream.read(bArr, 0, 1024);
                        if (i3 == -1) {
                            fileInputStream.close();
                            return String.format("%1$032x", new BigInteger(1, messageDigest.digest()));
                        }
                        messageDigest.update(bArr, 0, i3);
                    }
                } catch (Exception unused) {
                    return null;
                }
            } catch (Throwable th) {
                if (AnalyticsConstants.UM_DEBUG) {
                    AbstractC1141j.A("get file MD5 e is ", TAG, th);
                }
                return null;
            }
        } catch (Exception e10) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.y("get file MD5 e is ", TAG, e10);
            }
            return null;
        }
    }

    private static String getFlymeVersion(Properties properties) {
        try {
            String lowerCase = properties.getProperty("ro.build.display.id").toLowerCase(Locale.getDefault());
            if (lowerCase.contains("flyme os")) {
                return lowerCase.split(" ")[2];
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String[] getGPU(GL10 gl10) {
        try {
            return new String[]{gl10.glGetString(7936), gl10.glGetString(7937)};
        } catch (Exception e10) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.y("Could not read gpu infor, e is ", TAG, e10);
            }
            return new String[0];
        } catch (Throwable th) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.A("Could not read gpu infor, e is ", TAG, th);
            }
            return new String[0];
        }
    }

    public static String getLastAppkey(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return getMultiProcessSP(context, KEY_LAST_APP_KEY);
        } catch (Exception e10) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.y("get last app key e is ", TAG, e10);
            }
            UMCrashManager.reportCrash(context, e10);
            return null;
        } catch (Throwable th) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.A("get last app key e is ", TAG, th);
            }
            UMCrashManager.reportCrash(context, th);
            return null;
        }
    }

    public static Locale getLocale(Context context) {
        Locale locale;
        if (context == null) {
            return null;
        }
        try {
            try {
                Configuration configuration = new Configuration();
                configuration.setToDefaults();
                Settings.System.getConfiguration(context.getContentResolver(), configuration);
                locale = configuration.locale;
            } catch (Exception e10) {
                try {
                    if (AnalyticsConstants.UM_DEBUG) {
                        Log.e(TAG, "fail to read user config locale, e is " + e10);
                    }
                    locale = null;
                } catch (Exception e11) {
                    if (AnalyticsConstants.UM_DEBUG) {
                        AbstractC1141j.y("get locale e is ", TAG, e11);
                    }
                    UMCrashManager.reportCrash(context, e11);
                    return null;
                }
            }
            return locale == null ? Locale.getDefault() : locale;
        } catch (Throwable th) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.A("get locale e is ", TAG, th);
            }
            UMCrashManager.reportCrash(context, th);
            return null;
        }
    }

    public static String getMac(Context context) {
        if (context == null) {
            return null;
        }
        try {
            WifiManager wifiManager = (WifiManager) context.getSystemService(TmpConstant.TMP_MODEL_TYPE_ALI_WIFI);
            if (wifiManager == null) {
                return null;
            }
            if (checkPermission(context, "android.permission.ACCESS_WIFI_STATE")) {
                return wifiManager.getConnectionInfo().getMacAddress();
            }
            if (!AnalyticsConstants.UM_DEBUG) {
                return "";
            }
            Log.e(TAG, "Could not get mac address.[no permission android.permission.ACCESS_WIFI_STATE");
            return "";
        } catch (Exception e10) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.y("get mac e is ", TAG, e10);
            }
            UMCrashManager.reportCrash(context, e10);
            return null;
        } catch (Throwable th) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.A("get mac e is ", TAG, th);
            }
            UMCrashManager.reportCrash(context, th);
            return null;
        }
    }

    private static byte[] getMiniArray() {
        return new byte[]{1, 6, 8, 12, 13};
    }

    public static String getMultiProcessSP(Context context, String str) {
        SharedPreferences sharedPreferences;
        try {
            synchronized (spLock) {
                if (context != null) {
                    try {
                        if (!TextUtils.isEmpty(str)) {
                            if (isMainProgress(context)) {
                                sharedPreferences = context.getApplicationContext().getSharedPreferences(KEY_SHARED_PREFERENCES_NAME, 0);
                            } else {
                                String subProcessName = UMFrUtils.getSubProcessName(context);
                                sharedPreferences = context.getApplicationContext().getSharedPreferences(subProcessName + "_" + KEY_SHARED_PREFERENCES_NAME, 0);
                            }
                            if (sharedPreferences == null) {
                                return null;
                            }
                            return sharedPreferences.getString(str, null);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String[] getNetworkAccessMode(Context context) {
        String[] strArr = {"", ""};
        if (context != null) {
            try {
                if (!checkPermission(context, "android.permission.ACCESS_NETWORK_STATE")) {
                    strArr[0] = "";
                    return strArr;
                }
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager == null) {
                    strArr[0] = "";
                    return strArr;
                }
                NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
                if (networkInfo != null && networkInfo.getState() == NetworkInfo.State.CONNECTED) {
                    strArr[0] = "Wi-Fi";
                    return strArr;
                }
                NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(0);
                if (networkInfo2 != null && networkInfo2.getState() == NetworkInfo.State.CONNECTED) {
                    strArr[0] = "2G/3G";
                    strArr[1] = networkInfo2.getSubtypeName();
                    return strArr;
                }
            } catch (Exception e10) {
                if (AnalyticsConstants.UM_DEBUG) {
                    AbstractC1141j.y("get network access mode e is ", TAG, e10);
                }
                UMCrashManager.reportCrash(context, e10);
            } catch (Throwable th) {
                if (AnalyticsConstants.UM_DEBUG) {
                    AbstractC1141j.A("get network access mode e is ", TAG, th);
                }
                UMCrashManager.reportCrash(context, th);
            }
        }
        return strArr;
    }

    public static String getNetworkOperatorName(Context context) {
        return DeviceConfig.getNetworkOperatorName(context);
    }

    public static String getOaidRequiredTime(Context context) {
        if (!FieldManager.allow(b.f25037G)) {
            return null;
        }
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(j.f24922a, 0);
            if (sharedPreferences != null) {
                return sharedPreferences.getString(j.c, "");
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String getOperator(Context context) {
        String registeredOperator = DeviceConfig.getRegisteredOperator(context);
        return TextUtils.isEmpty(registeredOperator) ? "Unknown" : registeredOperator;
    }

    public static String getPuid(Context context) {
        String[] strArrA = c.a(context);
        if (strArrA == null || TextUtils.isEmpty(strArrA[1])) {
            return null;
        }
        return strArrA[1];
    }

    public static String getRegisteredOperator(Context context) {
        return DeviceConfig.getRegisteredOperator(context);
    }

    public static String getSubOSName(Context context) {
        if (context == null) {
            return null;
        }
        try {
            try {
                Properties buildProp = getBuildProp();
                try {
                    String property = buildProp.getProperty(KEY_MIUI_VERSION_NAME);
                    if (!TextUtils.isEmpty(property)) {
                        return "MIUI";
                    }
                    if (isFlyMe()) {
                        return "Flyme";
                    }
                    return !TextUtils.isEmpty(getYunOSVersion(buildProp)) ? "YunOS" : property;
                } catch (Exception e10) {
                    UMCrashManager.reportCrash(context, e10);
                    return null;
                }
            } catch (Throwable th) {
                if (AnalyticsConstants.UM_DEBUG) {
                    AbstractC1141j.A("get sub os name e is ", TAG, th);
                }
                UMCrashManager.reportCrash(context, th);
                return null;
            }
        } catch (Exception e11) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.y("get sub os name e is ", TAG, e11);
            }
            UMCrashManager.reportCrash(context, e11);
            return null;
        }
    }

    public static String getSubOSVersion(Context context) {
        if (context == null) {
            return null;
        }
        try {
            try {
                Properties buildProp = getBuildProp();
                try {
                    String property = buildProp.getProperty(KEY_MIUI_VERSION_NAME);
                    if (TextUtils.isEmpty(property)) {
                        try {
                            return isFlyMe() ? getFlymeVersion(buildProp) : getYunOSVersion(buildProp);
                        } catch (Exception unused) {
                        }
                    }
                    return property;
                } catch (Exception e10) {
                    UMCrashManager.reportCrash(context, e10);
                    return null;
                }
            } catch (Throwable th) {
                if (AnalyticsConstants.UM_DEBUG) {
                    AbstractC1141j.A("get sub os version e is ", TAG, th);
                }
                UMCrashManager.reportCrash(context, th);
                return null;
            }
        } catch (Exception e11) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.y("get sub os version e is ", TAG, e11);
            }
            UMCrashManager.reportCrash(context, e11);
            return null;
        }
    }

    public static String getSystemProperty(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod(TmpConstant.PROPERTY_IDENTIFIER_GET, String.class, String.class).invoke(null, str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public static int getTargetSdkVersion(Context context) {
        try {
            return context.getApplicationInfo().targetSdkVersion;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static String getTrackDomain() {
        String str;
        if (TextUtils.isEmpty(UMServerURL.DEFAULT_URL)) {
            MLog.w(UMLogCommon.SC_10016);
            str = "";
        } else {
            str = UMServerURL.DEFAULT_URL;
        }
        if (!TextUtils.isEmpty(str) || TextUtils.isEmpty(UMServerURL.SECONDARY_URL)) {
            MLog.w(UMLogCommon.SC_10017);
        } else {
            str = UMServerURL.SECONDARY_URL;
        }
        if (!TextUtils.isEmpty(str)) {
            return str.endsWith(File.separator) ? AbstractC1141j.l(1, 0, str) : str;
        }
        MLog.e("SDK主、备上报域名都为null");
        return str;
    }

    public static String getUMId(Context context) {
        String customDeviceId;
        Exception e10;
        if (context == null) {
            return null;
        }
        try {
            customDeviceId = getCustomDeviceId(context);
            try {
                return TextUtils.isEmpty(customDeviceId) ? UMEnvelopeBuild.imprintProperty(context.getApplicationContext(), az.f24057g, null) : customDeviceId;
            } catch (Exception e11) {
                e10 = e11;
                UMCrashManager.reportCrash(context, e10);
                return customDeviceId;
            }
        } catch (Exception e12) {
            customDeviceId = null;
            e10 = e12;
        }
    }

    public static String getUUIDForZid(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(SP_FILE_NAME, 0);
        return sharedPreferences != null ? sharedPreferences.getString("session_id", "") : "";
    }

    public static String getUmengToken(Context context) {
        if (context != null) {
            try {
                return UMEnvelopeBuild.imprintProperty(context.getApplicationContext(), "ztoken", null);
            } catch (Exception e10) {
                UMCrashManager.reportCrash(context, e10);
            }
        }
        return null;
    }

    private static String getYunOSVersion(Properties properties) {
        try {
            String property = properties.getProperty("ro.yunos.version");
            if (TextUtils.isEmpty(property)) {
                return null;
            }
            return property;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String getZid(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (UMConfigure.needSendZcfgEnv(applicationContext)) {
            return null;
        }
        return com.quick.qt.commonsdk.internal.b.a(applicationContext).a().a();
    }

    public static boolean isAppInstalled(Context context, String str) {
        if (context == null) {
            return false;
        }
        try {
            return a.a().a(context, str, 0) != null;
        } catch (Throwable unused) {
        }
    }

    public static boolean isClassExists(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isDebug(Context context) {
        if (context == null) {
            return false;
        }
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception e10) {
            UMCrashManager.reportCrash(context, e10);
            return false;
        }
    }

    private static boolean isFlyMe() {
        try {
            Build.class.getMethod("hasSmartBar", null);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isMainProgress(Context context) {
        try {
            String currentProcessName = UMFrUtils.getCurrentProcessName(context);
            String packageName = context.getApplicationContext().getPackageName();
            return (TextUtils.isEmpty(currentProcessName) || TextUtils.isEmpty(packageName) || !currentProcessName.equals(packageName)) ? false : true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isSdCardWrittenable() {
        try {
            return Environment.getExternalStorageState().equals("mounted");
        } catch (Throwable unused) {
            return false;
        }
    }

    private static boolean isSupportType(Object obj) {
        if (obj != null) {
            return (obj instanceof String) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Short) || (obj instanceof Double);
        }
        return false;
    }

    private static String parseId(String str) {
        if (str == null) {
            return null;
        }
        try {
            Matcher matcher = pattern.matcher(str);
            if (matcher.find()) {
                return matcher.group(1);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static String readStreamToString(InputStream inputStream) throws IOException {
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        char[] cArr = new char[1024];
        StringWriter stringWriter = new StringWriter();
        while (true) {
            int i3 = inputStreamReader.read(cArr);
            if (-1 == i3) {
                return stringWriter.toString();
            }
            stringWriter.write(cArr, 0, i3);
        }
    }

    private static void safeClose(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception unused) {
            }
        }
    }

    public static void saveSDKComponent() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(az.av);
        if (UMConfigure.isDebugLog()) {
            UMLog.mutlInfo(2, "统计SDK版本号: 1.9.2.PX");
        }
        VALUE_ANALYTICS_VERSION = "1.9.2.PX";
        String strB = com.quick.qt.commonsdk.internal.c.b();
        if (!TextUtils.isEmpty(strB)) {
            VALUE_ASMS_VERSION = strB;
            if (UMConfigure.isDebugLog()) {
                UMLog.mutlInfo(2, D0.c.k("ZID SDK版本号: ", strB));
            }
        }
        Class<?> cls = getClass("com.umeng.vt.V");
        if (cls != null) {
            stringBuffer.append(az.aE);
            try {
                String str = (String) cls.getDeclaredField("VERSION").get(cls);
                if (!TextUtils.isEmpty(str)) {
                    VALUE_VISUAL_VERSION = str;
                    if (UMConfigure.isDebugLog()) {
                        UMLog.mutlInfo(2, "可视化埋点SDK版本号: " + str);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        if (getClass("com.umeng.umzid.ZIDManager") != null) {
            stringBuffer.append("z");
        }
        stringBuffer.append(az.aC);
        try {
            Class<?> cls2 = getClass("com.umeng.umcrash.UMCrash");
            if (cls2 != null) {
                stringBuffer.append(az.aF);
                Field declaredField = cls2.getDeclaredField("crashSdkVersion");
                declaredField.setAccessible(true);
                String str2 = (String) declaredField.get(cls2);
                if (!TextUtils.isEmpty(str2)) {
                    VALUE_APM_VERSION = str2;
                    if (UMConfigure.isDebugLog()) {
                        UMLog.mutlInfo(2, "APM SDK版本号: " + str2);
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        try {
            Class<?> cls3 = getClass("com.umeng.umefs.UMEfs");
            if (cls3 != null) {
                stringBuffer.append("r");
                Field declaredField2 = cls3.getDeclaredField("efsSdkVersion");
                declaredField2.setAccessible(true);
                String str3 = (String) declaredField2.get(cls3);
                if (!TextUtils.isEmpty(str3)) {
                    VALUE_EFS_VERSION = str3;
                    if (UMConfigure.isDebugLog()) {
                        UMLog.mutlInfo(2, "EFS SDK版本号: " + str3);
                    }
                }
            }
        } catch (Throwable unused3) {
        }
        if (TextUtils.isEmpty(stringBuffer)) {
            return;
        }
        com.quick.qt.commonsdk.statistics.b.f24846a = stringBuffer.toString();
        Log.i("MobclickAgent", "module init:" + com.quick.qt.commonsdk.statistics.b.f24846a);
    }

    public static void setAppkey(Context context, String str) {
        if (context == null || str == null) {
            return;
        }
        try {
            setMultiProcessSP(context, "appkey", str);
        } catch (Exception e10) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.y("set app key e is ", TAG, e10);
            }
            UMCrashManager.reportCrash(context, e10);
        } catch (Throwable th) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.A("set app key e is ", TAG, th);
            }
            UMCrashManager.reportCrash(context, th);
        }
    }

    public static void setChannel(Context context, String str) {
        if (context == null || str == null) {
            return;
        }
        try {
            setMultiProcessSP(context, "channel", str);
        } catch (Exception e10) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.y("set channel e is ", TAG, e10);
            }
            UMCrashManager.reportCrash(context, e10);
        } catch (Throwable th) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.A("set channel e is ", TAG, th);
            }
            UMCrashManager.reportCrash(context, th);
        }
    }

    public static void setCustomDeviceId(Context context, String str) {
        if (context == null || str == null) {
            return;
        }
        try {
            setMultiProcessSP(context, KEY_CUSTOM_DEVICE_ID, str);
        } catch (Exception e10) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.y("set CustomDeviceId key e is ", TAG, e10);
            }
        } catch (Throwable th) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.A("set CustomDeviceId key e is ", TAG, th);
            }
        }
    }

    public static void setLastAppkey(Context context, String str) {
        if (context == null || str == null) {
            return;
        }
        try {
            setMultiProcessSP(context, KEY_LAST_APP_KEY, str);
        } catch (Exception e10) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.y("set last app key e is ", TAG, e10);
            }
            UMCrashManager.reportCrash(context, e10);
        } catch (Throwable th) {
            if (AnalyticsConstants.UM_DEBUG) {
                AbstractC1141j.A("set last app key e is ", TAG, th);
            }
            UMCrashManager.reportCrash(context, th);
        }
    }

    public static void setMultiProcessSP(Context context, String str, String str2) {
        SharedPreferences sharedPreferences;
        try {
            synchronized (spLock) {
                if (context != null) {
                    try {
                        if (!TextUtils.isEmpty(str) && str2 != null) {
                            if (isMainProgress(context)) {
                                sharedPreferences = context.getApplicationContext().getSharedPreferences(KEY_SHARED_PREFERENCES_NAME, 0);
                            } else {
                                String subProcessName = UMFrUtils.getSubProcessName(context);
                                sharedPreferences = context.getApplicationContext().getSharedPreferences(subProcessName + "_" + KEY_SHARED_PREFERENCES_NAME, 0);
                            }
                            if (sharedPreferences != null) {
                                sharedPreferences.edit().putString(str, str2).commit();
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void setUUIDForZid(Context context) {
        String string;
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(SP_FILE_NAME, 0);
        try {
            string = UUID.randomUUID().toString();
        } catch (Throwable unused) {
            string = "";
        }
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("session_id", string).commit();
        }
    }

    public static void updateDeviceInfo2APM(String str) {
        Method declaredMethod;
        Method declaredMethod2;
        try {
            Class<?> cls = getClass("com.umeng.umcrash.UMCrash");
            if (cls != null && (declaredMethod2 = cls.getDeclaredMethod("updateDeviceInfo", String.class)) != null) {
                declaredMethod2.invoke(null, str);
            }
        } catch (Throwable unused) {
        }
        try {
            Class<?> cls2 = getClass("com.umeng.umefs.UMEfs");
            if (cls2 == null || (declaredMethod = cls2.getDeclaredMethod("updateDeviceInfo", String.class)) == null) {
                return;
            }
            declaredMethod.invoke(null, str);
        } catch (Throwable unused2) {
        }
    }

    public static String getAppVersionName(Context context, String str) {
        if (context != null && str != null) {
            try {
                PackageInfo packageInfoA = a.a().a(context, str, 64);
                if (packageInfoA != null) {
                    return packageInfoA.versionName;
                }
            } catch (Throwable th) {
                if (AnalyticsConstants.UM_DEBUG) {
                    AbstractC1141j.A("get app version name e is ", TAG, th);
                }
                UMCrashManager.reportCrash(context, th);
            }
        }
        return "";
    }
}
