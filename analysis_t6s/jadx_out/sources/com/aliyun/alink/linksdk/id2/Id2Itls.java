package com.aliyun.alink.linksdk.id2;

import D0.c;
import android.text.TextUtils;
import com.aliyun.alink.linksdk.tools.ALog;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class Id2Itls {
    static final String ARM64_SO_PATH = "/system/lib64/";
    static final String ARM_SO_PATH = "/system/lib/";
    static final String TAG = "Id2Itls";
    static final String libName = "android_id2";
    private AtomicBoolean id2ClientInited = new AtomicBoolean(false);

    static {
        try {
            ALog.d(TAG, "id2 sdk version 1.0.2.");
            System.loadLibrary(libName);
        } catch (Exception e10) {
            ALog.e(TAG, e10.toString());
            e10.printStackTrace();
        }
        initItlsSo();
    }

    public static void initItlsSo() {
        try {
            ClassLoader classLoader = Id2ItlsSdk.mContext.getClassLoader();
            Method declaredMethod = Class.forName("java.lang.ClassLoader").getDeclaredMethod("findLibrary", String.class);
            declaredMethod.setAccessible(true);
            String str = (String) declaredMethod.invoke(classLoader, libName);
            ALog.d(TAG, "soPath:" + str + " mSoPath:" + Id2ItlsSdk.mSoPath);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            String strSubstring = str.substring(0, str.lastIndexOf("/") + 1);
            String str2 = Id2ItlsSdk.mSoPath;
            if (TextUtils.isEmpty(str2)) {
                str2 = strSubstring.contains("arm64") ? ARM64_SO_PATH : ARM_SO_PATH;
            }
            nativeInitSo(strSubstring, str2);
        } catch (Exception e10) {
            e10.printStackTrace();
            ALog.d(TAG, e10.toString());
        }
    }

    private native void nativeDestroyItls(long j);

    private native long nativeEstablishItls(String str, int i3, String str2, String str3);

    private native int nativeGetAlertType();

    private native String nativeGetId();

    private native String nativeGetTimestampAuthCode(String str, String str2);

    private native void nativeId2Init();

    private static native void nativeInitSo(String str, String str2);

    private native int nativeRead(long j, byte[] bArr, int i3, int i10);

    private native void nativeSetItlsDebugLevel(int i3);

    private native void nativeSetLogLevel(int i3);

    private native int nativeWrite(long j, byte[] bArr, int i3, int i10);

    public void destroyItls(long j) {
        ALog.d(TAG, "destroyItls handle:" + j);
        this.id2ClientInited.set(false);
        nativeDestroyItls(j);
    }

    public long establishItls(String str, int i3, String str2, String str3) {
        long jNativeEstablishItls = nativeEstablishItls(str, i3, str2, str3);
        StringBuilder sbQ = c.q("establishItls host:", i3, str, " port:", " productKey:");
        sbQ.append(str2);
        sbQ.append(" handle:");
        sbQ.append(jNativeEstablishItls);
        ALog.d(TAG, sbQ.toString());
        return jNativeEstablishItls;
    }

    public int getAlertType() {
        int iNativeGetAlertType = nativeGetAlertType();
        ALog.d(TAG, "getAlertType alertType:" + iNativeGetAlertType);
        return iNativeGetAlertType;
    }

    public String getID2Id() {
        ALog.d(TAG, "getID2Id() called");
        String strNativeGetId = null;
        try {
            if (this.id2ClientInited.compareAndSet(false, true)) {
                ALog.d(TAG, "id2 client init() called.");
                nativeId2Init();
            }
            strNativeGetId = nativeGetId();
            ALog.d(TAG, "id2=" + strNativeGetId);
            return strNativeGetId;
        } catch (Throwable th) {
            ALog.w(TAG, "getID2Id exception=" + th);
            th.printStackTrace();
            return strNativeGetId;
        }
    }

    public String getTimestampAuthCode(String str, String str2) {
        String strNativeGetTimestampAuthCode;
        ALog.d(TAG, "getTimestampAuthCode() called");
        try {
            strNativeGetTimestampAuthCode = nativeGetTimestampAuthCode(str, str2);
            try {
                ALog.d(TAG, "authCode=" + strNativeGetTimestampAuthCode);
                return strNativeGetTimestampAuthCode;
            } catch (Throwable th) {
                th = th;
                ALog.w(TAG, "getTimestampAuthCode exception=" + th);
                th.printStackTrace();
                return strNativeGetTimestampAuthCode;
            }
        } catch (Throwable th2) {
            th = th2;
            strNativeGetTimestampAuthCode = null;
        }
    }

    public int itlsRead(long j, byte[] bArr, int i3, int i10) {
        ALog.d(TAG, "itlsRead handle:" + j + " buf:" + bArr + " len:" + i3 + " timeout_ms:" + i10);
        return nativeRead(j, bArr, i3, i10);
    }

    public int itlsWrite(long j, byte[] bArr, int i3, int i10) {
        ALog.d(TAG, "itlsWrite handle:" + j + " buf:" + bArr + " len:" + i3 + " timeout_ms:" + i10);
        return nativeWrite(j, bArr, i3, i10);
    }

    public void setItlsDebugLevel(int i3) {
        ALog.d(TAG, "setItlsDebugLevel debugLevel:" + i3);
        nativeSetItlsDebugLevel(i3);
    }

    public void setJniDebugLevel(int i3) {
        ALog.d(TAG, "setJniDebugLevel level:" + i3);
        nativeSetLogLevel(i3);
    }
}
