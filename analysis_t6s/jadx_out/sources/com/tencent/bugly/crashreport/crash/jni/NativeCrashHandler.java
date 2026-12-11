package com.tencent.bugly.crashreport.crash.jni;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import androidx.compose.foundation.text.o;
import com.facebook.hermes.intl.Constants;
import com.google.protobuf.DescriptorProtos;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.proguard.InterfaceC1423q;
import com.tencent.bugly.proguard.aa;
import com.tencent.bugly.proguard.ab;
import com.tencent.bugly.proguard.ac;
import com.tencent.bugly.proguard.ak;
import com.tencent.bugly.proguard.al;
import com.tencent.bugly.proguard.ap;
import com.tencent.bugly.proguard.as;
import com.tencent.bugly.proguard.at;
import com.tencent.bugly.proguard.bd;
import com.tencent.bugly.proguard.be;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class NativeCrashHandler implements InterfaceC1423q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f26338a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static NativeCrashHandler f26339b = null;
    private static int c = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static boolean f26340n = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f26341d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final aa f26342e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ak f26343f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private NativeExceptionHandler f26344g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f26345h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f26346i = false;
    private boolean j = false;
    private boolean k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f26347l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private as f26348m;

    @SuppressLint({"SdCardPath"})
    private NativeCrashHandler(Context context, aa aaVar, as asVar, ak akVar, boolean z10, String str) {
        this.f26341d = ap.a(context);
        if (ap.b(f26338a)) {
            try {
                if (ap.b(str)) {
                    str = context.getDir("bugly", 0).getAbsolutePath();
                }
            } catch (Throwable unused) {
                str = o.C("/data/data/", aa.a(context).c, "/app_bugly");
            }
            f26338a = str;
        }
        this.f26348m = asVar;
        this.f26342e = aaVar;
        this.f26343f = akVar;
        this.f26345h = z10;
        this.f26344g = new bd(context, aaVar, asVar, ac.a());
    }

    public static synchronized String getDumpFilePath() {
        return f26338a;
    }

    public static synchronized NativeCrashHandler getInstance(Context context, aa aaVar, as asVar, ac acVar, ak akVar, boolean z10, String str) {
        try {
            if (f26339b == null) {
                f26339b = new NativeCrashHandler(context, aaVar, asVar, akVar, z10, str);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f26339b;
    }

    private native String getProperties(String str);

    private native String getSoCpuAbi();

    public static boolean isShouldHandleInJava() {
        return f26340n;
    }

    public static synchronized void setDumpFilePath(String str) {
        f26338a = str;
    }

    public static void setShouldHandleInJava(boolean z10) {
        f26340n = z10;
        NativeCrashHandler nativeCrashHandler = f26339b;
        if (nativeCrashHandler != null) {
            nativeCrashHandler.a(999, String.valueOf(z10));
        }
    }

    @Override // com.tencent.bugly.proguard.InterfaceC1423q
    public boolean appendLogToNative(String str, String str2, String str3) {
        if ((this.f26346i || this.j) && str != null && str2 != null && str3 != null) {
            try {
                if (this.j) {
                    return appendNativeLog(str, str2, str3);
                }
                Boolean bool = (Boolean) ap.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "appendNativeLog", new Class[]{String.class, String.class, String.class}, new Object[]{str, str2, str3});
                if (bool != null) {
                    return bool.booleanValue();
                }
                return false;
            } catch (UnsatisfiedLinkError unused) {
            } catch (Throwable th) {
                if (!al.a(th)) {
                    th.printStackTrace();
                }
            }
        }
        return false;
    }

    public native boolean appendNativeLog(String str, String str2, String str3);

    public native boolean appendWholeNativeLog(String str);

    public void checkUploadRecordCrash() {
        this.f26343f.a(new a(this));
    }

    public void disableCatchAnrTrace() {
        c = 1;
    }

    public void dumpAnrNativeStack() {
        a(19, "1");
    }

    public void enableCatchAnrTrace() {
        c |= 2;
    }

    public boolean filterSigabrtSysLog() {
        return a(DescriptorProtos.Edition.EDITION_PROTO2_VALUE, "true");
    }

    @Override // com.tencent.bugly.proguard.InterfaceC1423q
    public String getLogFromNative() {
        if (!this.f26346i && !this.j) {
            return null;
        }
        try {
            return this.j ? getNativeLog() : (String) ap.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "getNativeLog", null, null);
        } catch (UnsatisfiedLinkError unused) {
            return null;
        } catch (Throwable th) {
            if (!al.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    public NativeExceptionHandler getNativeExceptionHandler() {
        return this.f26344g;
    }

    public native String getNativeKeyValueList();

    public native String getNativeLog();

    public String getRunningCpuAbi() {
        try {
            return getSoCpuAbi();
        } catch (Throwable unused) {
            al.d("get so cpu abi failed，please upgrade bugly so version", new Object[0]);
            return "";
        }
    }

    public String getSystemProperty(String str) {
        return (this.j || this.f26346i) ? getProperties(str) : "fail";
    }

    public boolean isEnableCatchAnrTrace() {
        return (c & 2) == 2;
    }

    public synchronized boolean isUserOpened() {
        return this.f26347l;
    }

    public synchronized void onStrategyChanged(StrategyBean strategyBean) {
        if (strategyBean != null) {
            try {
                boolean z10 = strategyBean.f26266f;
                if (z10 != this.k) {
                    al.d("server native changed to %b", Boolean.valueOf(z10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        boolean z11 = ac.a().c().f26266f && this.f26347l;
        if (z11 != this.k) {
            al.a("native changed to %b", Boolean.valueOf(z11));
            b(z11);
        }
    }

    public boolean putKeyValueToNative(String str, String str2) {
        if ((this.f26346i || this.j) && str != null && str2 != null) {
            try {
                if (this.j) {
                    return putNativeKeyValue(str, str2);
                }
                Boolean bool = (Boolean) ap.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "putNativeKeyValue", new Class[]{String.class, String.class}, new Object[]{str, str2});
                if (bool != null) {
                    return bool.booleanValue();
                }
                return false;
            } catch (UnsatisfiedLinkError unused) {
            } catch (Throwable th) {
                if (!al.a(th)) {
                    th.printStackTrace();
                }
            }
        }
        return false;
    }

    public native boolean putNativeKeyValue(String str, String str2);

    public native String regist(String str, boolean z10, int i3);

    public void removeEmptyNativeRecordFiles() {
        be.c(f26338a);
    }

    public native String removeNativeKeyValue(String str);

    public void resendSigquit() {
        a(20, "");
    }

    public boolean setNativeAppChannel(String str) {
        return a(12, str);
    }

    public boolean setNativeAppPackage(String str) {
        return a(13, str);
    }

    public boolean setNativeAppVersion(String str) {
        return a(10, str);
    }

    public native void setNativeInfo(int i3, String str);

    @Override // com.tencent.bugly.proguard.InterfaceC1423q
    public boolean setNativeIsAppForeground(boolean z10) {
        return a(14, z10 ? "true" : Constants.CASEFIRST_FALSE);
    }

    public boolean setNativeLaunchTime(long j) {
        try {
            return a(15, String.valueOf(j));
        } catch (NumberFormatException e10) {
            if (al.a(e10)) {
                return false;
            }
            e10.printStackTrace();
            return false;
        }
    }

    public boolean setNativeUserId(String str) {
        return a(11, str);
    }

    public synchronized void setUserOpened(boolean z10) {
        try {
            c(z10);
            boolean zIsUserOpened = isUserOpened();
            ac acVarA = ac.a();
            if (acVarA != null) {
                zIsUserOpened = zIsUserOpened && acVarA.c().f26266f;
            }
            if (zIsUserOpened != this.k) {
                al.a("native changed to %b", Boolean.valueOf(zIsUserOpened));
                b(zIsUserOpened);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void startNativeMonitor() {
        try {
            if (!this.j && !this.f26346i) {
                boolean zB = ap.b(this.f26342e.f26409t);
                boolean z10 = !zB;
                if (at.f26507b) {
                    boolean zA = a(zB ? "Bugly_Native" : this.f26342e.f26409t, z10);
                    this.j = zA;
                    if (!zA && zB) {
                        this.f26346i = a("NativeRQD", false);
                    }
                } else {
                    String str = "Bugly_Native";
                    aa aaVar = this.f26342e;
                    String str2 = aaVar.f26409t;
                    if (zB) {
                        aaVar.getClass();
                    } else {
                        str = str2;
                    }
                    this.j = a(str, z10);
                }
                if (this.j || this.f26346i) {
                    a(this.f26345h);
                    setNativeAppVersion(this.f26342e.f26404o);
                    setNativeAppChannel(this.f26342e.f26408s);
                    setNativeAppPackage(this.f26342e.c);
                    setNativeUserId(this.f26342e.f());
                    setNativeIsAppForeground(this.f26342e.a());
                    setNativeLaunchTime(this.f26342e.f26390a);
                    return;
                }
                return;
            }
            a(this.f26345h);
        } catch (Throwable th) {
            throw th;
        }
    }

    public native void testCrash();

    public void testNativeCrash() {
        if (this.j) {
            testCrash();
        } else {
            al.d("[Native] Bugly SO file has not been load.", new Object[0]);
        }
    }

    public void unBlockSigquit(boolean z10) {
        if (z10) {
            a(21, "true");
        } else {
            a(21, Constants.CASEFIRST_FALSE);
        }
    }

    public native String unregist();

    private synchronized void c() {
        if (!this.k) {
            al.d("[Native] Native crash report has already unregistered.", new Object[0]);
            return;
        }
        try {
            if (unregist() != null) {
                al.a("[Native] Successfully closed native crash report.", new Object[0]);
                this.k = false;
                return;
            }
            try {
                ap.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "enableHandler", new Class[]{Boolean.TYPE}, new Object[]{Boolean.FALSE});
                this.k = false;
                al.a("[Native] Successfully closed native crash report.", new Object[0]);
                return;
            } catch (Throwable unused) {
                al.c("[Native] Failed to close native crash report.", new Object[0]);
                this.j = false;
                this.f26346i = false;
                return;
            }
        } catch (Throwable unused2) {
            al.c("[Native] Failed to close native crash report.", new Object[0]);
        }
        throw th;
    }

    private synchronized void b(boolean z10) {
        try {
            if (z10) {
                startNativeMonitor();
            } else {
                c();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void a(boolean z10) {
        if (this.k) {
            al.d("[Native] Native crash report has already registered.", new Object[0]);
            return;
        }
        int i3 = 1;
        if (this.j) {
            try {
                String strRegist = regist(f26338a, z10, c);
                if (strRegist != null) {
                    al.a("[Native] Native Crash Report enable.", new Object[0]);
                    this.f26342e.f26410u = strRegist;
                    String strConcat = "-".concat(strRegist);
                    if (!at.f26507b && !this.f26342e.f26399h.contains(strConcat)) {
                        aa aaVar = this.f26342e;
                        aaVar.f26399h = aaVar.f26399h.concat("-").concat(this.f26342e.f26410u);
                    }
                    al.a("comInfo.sdkVersion %s", this.f26342e.f26399h);
                    this.k = true;
                    String runningCpuAbi = getRunningCpuAbi();
                    if (!TextUtils.isEmpty(runningCpuAbi)) {
                        this.f26342e.e(runningCpuAbi);
                    }
                    return;
                }
            } catch (Throwable unused) {
                al.c("[Native] Failed to load Bugly SO file.", new Object[0]);
            }
        } else if (this.f26346i) {
            try {
                Class cls = Integer.TYPE;
                String str = (String) ap.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "registNativeExceptionHandler2", new Class[]{String.class, String.class, cls, cls}, new Object[]{f26338a, ab.d(), Integer.valueOf(z10 ? 1 : 5), 1});
                if (str == null) {
                    String str2 = f26338a;
                    String strD = ab.d();
                    aa.b();
                    str = (String) ap.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "registNativeExceptionHandler", new Class[]{String.class, String.class, cls}, new Object[]{str2, strD, Integer.valueOf(aa.B())});
                }
                if (str != null) {
                    this.k = true;
                    this.f26342e.f26410u = str;
                    ap.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "enableHandler", new Class[]{Boolean.TYPE}, new Object[]{Boolean.TRUE});
                    if (!z10) {
                        i3 = 5;
                    }
                    ap.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "setLogMode", new Class[]{cls}, new Object[]{Integer.valueOf(i3)});
                    String runningCpuAbi2 = getRunningCpuAbi();
                    if (!TextUtils.isEmpty(runningCpuAbi2)) {
                        this.f26342e.e(runningCpuAbi2);
                    }
                    return;
                }
            } catch (Throwable unused2) {
            }
        }
        this.j = false;
        this.f26346i = false;
    }

    public static synchronized NativeCrashHandler getInstance() {
        return f26339b;
    }

    public void testNativeCrash(boolean z10, boolean z11, boolean z12) {
        a(16, String.valueOf(z10));
        a(17, String.valueOf(z11));
        a(18, String.valueOf(z12));
        testNativeCrash();
    }

    private synchronized void c(boolean z10) {
        if (this.f26347l != z10) {
            al.a("user change native %b", Boolean.valueOf(z10));
            this.f26347l = z10;
        }
    }

    private static boolean a(String str, boolean z10) {
        boolean z11;
        try {
            al.a("[Native] Trying to load so: %s", str);
            if (z10) {
                System.load(str);
            } else {
                System.loadLibrary(str);
            }
            try {
                al.a("[Native] Successfully loaded SO: %s", str);
                return true;
            } catch (Throwable th) {
                z11 = true;
                th = th;
                al.d(th.getMessage(), new Object[0]);
                al.d("[Native] Failed to load so: %s", str);
                return z11;
            }
        } catch (Throwable th2) {
            th = th2;
            z11 = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(int i3, String str) {
        if (!this.j) {
            return false;
        }
        try {
            setNativeInfo(i3, str);
            return true;
        } catch (UnsatisfiedLinkError unused) {
            return false;
        } catch (Throwable th) {
            if (!al.a(th)) {
                th.printStackTrace();
            }
            return false;
        }
    }
}
