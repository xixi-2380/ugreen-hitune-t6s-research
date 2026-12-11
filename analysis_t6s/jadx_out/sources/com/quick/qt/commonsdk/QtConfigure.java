package com.quick.qt.commonsdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.analytics.pro.bg;
import com.quick.qt.analytics.pro.r;
import com.quick.qt.analytics.process.DBPathAdapter;
import com.quick.qt.commonsdk.debug.UMLogCommon;
import com.quick.qt.commonsdk.listener.OnGetOaidListener;
import com.quick.qt.commonsdk.sm.CryptoProvider;
import com.quick.qt.commonsdk.statistics.TagHelper;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class QtConfigure {
    private static final String[] BUSINESS_TYPE = {"apm", "push", "share", "ulink", "uverify", "usms", "urec", "abtest", "game", az.al};
    public static final int DEVICE_TYPE_BOX = 2;
    public static final int DEVICE_TYPE_PHONE = 1;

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
        UMConfigure.enableLogNeedForward(z10);
    }

    public static void enableSDKMonitor(boolean z10) {
        UMConfigure.enableSDKMonitor(z10);
    }

    public static CryptoProvider getCryptoProvider(Context context) {
        return UMConfigure.getCryptoProvider(context);
    }

    private static String getCurrentActivityName() {
        return r.f24465a;
    }

    public static DBPathAdapter getDBPathAdapter() {
        return UMConfigure.getDBPathAdapter();
    }

    public static IDeviceInfo getDeviceInfo() {
        return UMConfigure.getDeviceInfo();
    }

    public static boolean getInitStatus() {
        return UMConfigure.getInitStatus();
    }

    private static Map<String, String> getModuleTags() {
        try {
            return TagHelper.getModuleTags();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void getOaid(Context context, OnGetOaidListener onGetOaidListener) {
        UMConfigure.getOaid(context, onGetOaidListener);
    }

    public static String[] getTestDeviceInfo(Context context) {
        return UMConfigure.getTestDeviceInfo(context);
    }

    public static String getUMIDString(Context context) {
        return UMConfigure.getUMIDString(context);
    }

    public static String getUmengZID(Context context) {
        return UMConfigure.getUmengZID(context);
    }

    public static void init(Context context, int i3, String str) {
        UMConfigure.init(context, i3, str);
    }

    public static boolean isDebugLog() {
        return UMConfigure.isDebugLog();
    }

    private static boolean isInForeground() {
        return bg.a().b();
    }

    public static boolean needForward() {
        return UMConfigure.needForward();
    }

    public static boolean needSendZcfgEnv(Context context) {
        return UMConfigure.needSendZcfgEnv(context);
    }

    public static void preInit(Context context, String str, String str2) throws SdkDomainUndefined {
        UMConfigure.preInit(context, str, str2);
    }

    public static void registerCryptoProvider(Context context, CryptoProvider cryptoProvider) {
        UMConfigure.registerCryptoProvider(context, cryptoProvider);
    }

    public static void resetStorePath() {
        UMConfigure.resetStorePath();
    }

    public static void resetStorePrefix(String str) {
        UMConfigure.resetStorePrefix(str);
    }

    public static void setAppVersion(String str, int i3) {
        UMConfigure.setAppVersion(str, i3);
    }

    public static void setCustomDeviceId(Context context, String str) {
        UMConfigure.setCustomDeviceId(context, str);
    }

    public static void setCustomDomain(String str, String str2) {
        UMConfigure.setCustomDomain(str, str2);
    }

    public static void setDBPathAdapter(DBPathAdapter dBPathAdapter) {
        UMConfigure.setDBPathAdapter(dBPathAdapter);
    }

    public static void setDebugKey(String str) {
        UMConfigure.setDebugKey(str);
    }

    public static void setDeviceInfo(IDeviceInfo iDeviceInfo) {
        UMConfigure.setDeviceInfo(iDeviceInfo);
    }

    public static void setEncryptEnabled(boolean z10) {
        UMConfigure.setEncryptEnabled(z10);
    }

    public static void setEventTimeInterval(int i3) {
        UMConfigure.setEventTimeInterval(i3);
    }

    public static void setLogEnabled(boolean z10) {
        UMConfigure.setLogEnabled(z10);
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
        UMConfigure.setProcessEvent(z10);
    }

    public static void init(Context context, String str, String str2, int i3, String str3) {
        UMConfigure.init(context, str, str2, i3, str3);
    }
}
