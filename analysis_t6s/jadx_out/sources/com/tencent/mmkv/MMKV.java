package com.tencent.mmkv;

import Aa.a;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.compose.foundation.text.o;
import com.ugreen.iot.base.MyApplication;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class MMKV implements SharedPreferences, SharedPreferences.Editor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumMap f26778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumMap f26779b;
    public static final MMKVLogLevel[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashSet f26780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f26781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f26782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f26783g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f26784h;
    private final long nativeHandle;

    static {
        EnumMap enumMap = new EnumMap(MMKVRecoverStrategic.class);
        f26778a = enumMap;
        enumMap.put(MMKVRecoverStrategic.OnErrorDiscard, 0);
        enumMap.put(MMKVRecoverStrategic.OnErrorRecover, 1);
        EnumMap enumMap2 = new EnumMap(MMKVLogLevel.class);
        f26779b = enumMap2;
        MMKVLogLevel mMKVLogLevel = MMKVLogLevel.LevelDebug;
        enumMap2.put(mMKVLogLevel, 0);
        MMKVLogLevel mMKVLogLevel2 = MMKVLogLevel.LevelInfo;
        enumMap2.put(mMKVLogLevel2, 1);
        MMKVLogLevel mMKVLogLevel3 = MMKVLogLevel.LevelWarning;
        enumMap2.put(mMKVLogLevel3, 2);
        MMKVLogLevel mMKVLogLevel4 = MMKVLogLevel.LevelError;
        enumMap2.put(mMKVLogLevel4, 3);
        MMKVLogLevel mMKVLogLevel5 = MMKVLogLevel.LevelNone;
        enumMap2.put(mMKVLogLevel5, 4);
        c = new MMKVLogLevel[]{mMKVLogLevel, mMKVLogLevel2, mMKVLogLevel3, mMKVLogLevel4, mMKVLogLevel5};
        f26780d = new HashSet();
        f26781e = false;
        f26782f = null;
        f26783g = true;
        new HashMap();
        f26784h = false;
    }

    public MMKV(long j) {
        this.nativeHandle = j;
    }

    private native long actualSize(long j);

    private native String[] allKeys(long j, boolean z10);

    public static native long backupAllToDirectory(String str);

    public static native boolean backupOneToDirectory(String str, String str2, String str3);

    public static MMKV c(int i3, long j, String str) {
        String str2;
        if (j == 0) {
            throw new RuntimeException(o.C("Fail to create an MMKV instance [", str, "] in JNI"));
        }
        if (!f26783g) {
            return new MMKV(j);
        }
        HashSet hashSet = f26780d;
        synchronized (hashSet) {
            try {
                if (!hashSet.contains(Long.valueOf(j))) {
                    if (!checkProcessMode(j)) {
                        if (i3 == 1) {
                            str2 = "Opening a multi-process MMKV instance [" + str + "] with SINGLE_PROCESS_MODE!";
                        } else {
                            str2 = ("Opening an MMKV instance [" + str + "] with MULTI_PROCESS_MODE, ") + "while it's already been opened with SINGLE_PROCESS_MODE by someone somewhere else!";
                        }
                        throw new IllegalArgumentException(str2);
                    }
                    hashSet.add(Long.valueOf(j));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return new MMKV(j);
    }

    public static native boolean checkExist(String str, String str2);

    private static native boolean checkProcessMode(long j);

    private native boolean containsKey(long j, String str);

    private native long count(long j, boolean z10);

    private static native long createNB(int i3);

    private native boolean decodeBool(long j, String str, boolean z10);

    private native byte[] decodeBytes(long j, String str);

    private native double decodeDouble(long j, String str, double d10);

    private native float decodeFloat(long j, String str, float f10);

    private native int decodeInt(long j, String str, int i3);

    private native long decodeLong(long j, String str, long j2);

    private native String decodeString(long j, String str, String str2);

    private native String[] decodeStringSet(long j, String str);

    private static native void destroyNB(long j, int i3);

    private static native void enableDisableProcessMode(boolean z10);

    private native boolean encodeBool(long j, String str, boolean z10);

    private native boolean encodeBool_2(long j, String str, boolean z10, int i3);

    private native boolean encodeBytes(long j, String str, byte[] bArr);

    private native boolean encodeBytes_2(long j, String str, byte[] bArr, int i3);

    private native boolean encodeDouble(long j, String str, double d10);

    private native boolean encodeDouble_2(long j, String str, double d10, int i3);

    private native boolean encodeFloat(long j, String str, float f10);

    private native boolean encodeFloat_2(long j, String str, float f10, int i3);

    private native boolean encodeInt(long j, String str, int i3);

    private native boolean encodeInt_2(long j, String str, int i3, int i10);

    private native boolean encodeLong(long j, String str, long j2);

    private native boolean encodeLong_2(long j, String str, long j2, int i3);

    private native boolean encodeSet(long j, String str, String[] strArr);

    private native boolean encodeSet_2(long j, String str, String[] strArr, int i3);

    private native boolean encodeString(long j, String str, String str2);

    private native boolean encodeString_2(long j, String str, String str2, int i3);

    private static native long getDefaultMMKV(int i3, String str);

    private static native long getMMKVWithAshmemFD(String str, int i3, int i10, String str2);

    public static native long getMMKVWithID(String str, int i3, String str2, String str3, long j);

    private static native long getMMKVWithIDAndSize(String str, int i3, int i10, String str2);

    private static native boolean getNameSpace(String str);

    private native long importFrom(long j, long j2);

    private native boolean isCompareBeforeSetEnabled();

    @a
    private native boolean isEncryptionEnabled();

    @a
    private native boolean isExpirationEnabled();

    public static native boolean isFileValid(String str, String str2);

    private static native void jniInitialize(String str, String str2, int i3, boolean z10, boolean z11, long j);

    public static MMKV k() {
        if (f26782f != null) {
            return c(1, getDefaultMMKV(1, null), "DefaultMMKV");
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    private static void mmkvLogImp(int i3, String str, int i10, String str2, String str3) {
        int i11 = p007a8.a.f7365a[c[i3].ordinal()];
        if (i11 == 1) {
            Log.d("MMKV", str3);
            return;
        }
        if (i11 == 2) {
            Log.w("MMKV", str3);
        } else if (i11 == 3) {
            Log.e("MMKV", str3);
        } else {
            if (i11 != 5) {
                return;
            }
            Log.i("MMKV", str3);
        }
    }

    @a
    private native void nativeEnableCompareBeforeSet();

    public static native void onExit();

    private static int onMMKVCRCCheckFail(String str) {
        MMKVRecoverStrategic mMKVRecoverStrategic = MMKVRecoverStrategic.OnErrorDiscard;
        r(MMKVLogLevel.LevelInfo, "Recover strategic for " + str + " is " + mMKVRecoverStrategic);
        Integer num = (Integer) f26778a.get(mMKVRecoverStrategic);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    private static int onMMKVFileLengthError(String str) {
        MMKVRecoverStrategic mMKVRecoverStrategic = MMKVRecoverStrategic.OnErrorDiscard;
        r(MMKVLogLevel.LevelInfo, "Recover strategic for " + str + " is " + mMKVRecoverStrategic);
        Integer num = (Integer) f26778a.get(mMKVRecoverStrategic);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static void p(MyApplication myApplication) {
        int i3;
        String str = myApplication.getFilesDir().getAbsolutePath() + "/mmkv";
        MMKVLogLevel mMKVLogLevel = MMKVLogLevel.LevelInfo;
        String absolutePath = myApplication.getCacheDir().getAbsolutePath();
        boolean z10 = f26784h;
        if (!f26781e) {
            System.loadLibrary("c++_shared");
            System.loadLibrary("mmkv");
            f26781e = true;
        }
        int i10 = p007a8.a.f7365a[mMKVLogLevel.ordinal()];
        if (i10 == 1) {
            i3 = 0;
        } else if (i10 != 2) {
            i3 = 3;
            if (i10 != 3) {
                i3 = 4;
                if (i10 != 4) {
                    i3 = 1;
                }
            }
        } else {
            i3 = 2;
        }
        jniInitialize(str, absolutePath, i3, z10, false, 0L);
        f26782f = str;
        if ((myApplication.getApplicationInfo().flags & 2) == 0) {
            synchronized (f26780d) {
                f26783g = false;
            }
            enableDisableProcessMode(false);
            Log.i("MMKV", "Disable checkProcessMode()");
            return;
        }
        synchronized (f26780d) {
            f26783g = true;
        }
        enableDisableProcessMode(true);
        Log.i("MMKV", "Enable checkProcessMode()");
    }

    public static native int pageSize();

    public static void r(MMKVLogLevel mMKVLogLevel, String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        StackTraceElement stackTraceElement = stackTrace[stackTrace.length - 1];
        Integer num = (Integer) f26779b.get(mMKVLogLevel);
        mmkvLogImp(num == null ? 0 : num.intValue(), stackTraceElement.getFileName(), stackTraceElement.getLineNumber(), stackTraceElement.getMethodName(), str);
    }

    public static native boolean removeStorage(String str, String str2);

    private native void removeValueForKey(long j, String str);

    public static native long restoreAllFromDirectory(String str);

    public static native boolean restoreOneMMKVFromDirectory(String str, String str2, String str3);

    private static native void setCallbackHandler(boolean z10, boolean z11, long j);

    private static native void setLogLevel(int i3);

    private static native void setWantsContentChangeNotify(boolean z10);

    private native void sync(boolean z10);

    private native long totalSize(long j);

    private native int valueSize(long j, String str, boolean z10);

    public static native String version();

    private native int writeValueToNB(long j, String str, long j2, int i3);

    public final String[] a() {
        return allKeys(this.nativeHandle, false);
    }

    @Override // android.content.SharedPreferences.Editor
    public final void apply() {
        sync(false);
    }

    public native int ashmemFD();

    public native int ashmemMetaFD();

    public final void b() {
        sync(false);
    }

    public native void checkContentChangedByOuterProcess();

    public native void checkReSetCryptKey(String str);

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor clear() {
        clearAll();
        return this;
    }

    public native void clearAll();

    public native void clearAllWithKeepingSpace();

    public native void clearMemoryCache();

    public native void close();

    @Override // android.content.SharedPreferences.Editor
    public final boolean commit() {
        sync(true);
        return true;
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        return containsKey(this.nativeHandle, str);
    }

    public native String cryptKey();

    public final boolean d(String str) {
        return containsKey(this.nativeHandle, str);
    }

    public native boolean disableAutoKeyExpire();

    public native void disableCompareBeforeSet();

    public final boolean e(String str, boolean z10) {
        return decodeBool(this.nativeHandle, str, z10);
    }

    public native boolean enableAutoKeyExpire(int i3);

    public final int f() {
        return decodeInt(this.nativeHandle, "lastMaxLiteTransferSize", 0);
    }

    public final int g(String str) {
        return decodeInt(this.nativeHandle, str, 0);
    }

    @Override // android.content.SharedPreferences
    public final Map getAll() {
        throw new UnsupportedOperationException("Intentionally Not Supported. Use allKeys() instead, getAll() not implement because type-erasure inside mmkv");
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z10) {
        return decodeBool(this.nativeHandle, str, z10);
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f10) {
        return decodeFloat(this.nativeHandle, str, f10);
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i3) {
        return decodeInt(this.nativeHandle, str, i3);
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j) {
        return decodeLong(this.nativeHandle, str, j);
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        return decodeString(this.nativeHandle, str, str2);
    }

    @Override // android.content.SharedPreferences
    public final Set getStringSet(String str, Set set) {
        String[] strArrDecodeStringSet = decodeStringSet(this.nativeHandle, str);
        if (strArrDecodeStringSet != null) {
            try {
                Set set2 = (Set) HashSet.class.newInstance();
                set2.addAll(Arrays.asList(strArrDecodeStringSet));
                return set2;
            } catch (IllegalAccessException | InstantiationException unused) {
            }
        }
        return set;
    }

    public final long h(String str) {
        return decodeLong(this.nativeHandle, str, Long.MIN_VALUE);
    }

    public final String i(String str) {
        return decodeString(this.nativeHandle, str, null);
    }

    public native boolean isMultiProcess();

    public native boolean isReadOnly();

    public final String j(String str, String str2) {
        return decodeString(this.nativeHandle, str, str2);
    }

    public final void l(long j, String str) {
        encodeLong(this.nativeHandle, str, j);
    }

    public native void lock();

    public final void m(String str, String str2) {
        encodeString(this.nativeHandle, str, str2);
    }

    public native String mmapID();

    public final void n(String str, boolean z10) {
        encodeBool(this.nativeHandle, str, z10);
    }

    public final boolean o(int i3, String str) {
        return encodeInt(this.nativeHandle, str, i3);
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putBoolean(String str, boolean z10) {
        encodeBool(this.nativeHandle, str, z10);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putFloat(String str, float f10) {
        encodeFloat(this.nativeHandle, str, f10);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putInt(String str, int i3) {
        encodeInt(this.nativeHandle, str, i3);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putLong(String str, long j) {
        encodeLong(this.nativeHandle, str, j);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putString(String str, String str2) {
        encodeString(this.nativeHandle, str, str2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putStringSet(String str, Set set) {
        encodeSet(this.nativeHandle, str, set == null ? null : (String[]) set.toArray(new String[0]));
        return this;
    }

    public final void q(String str) {
        removeValueForKey(this.nativeHandle, str);
    }

    public native boolean reKey(String str);

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("Intentionally Not implement in MMKV");
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor remove(String str) {
        q(str);
        return this;
    }

    public native void removeValuesForKeys(String[] strArr);

    public native void trim();

    public native boolean tryLock();

    public native void unlock();

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("Intentionally Not implement in MMKV");
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return this;
    }

    private static void onContentChangedByOuterProcess(String str) {
    }
}
