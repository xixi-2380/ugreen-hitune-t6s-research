package com.tencent.bugly.crashreport;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import androidx.appcompat.widget.d1;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.CrashModule;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.h5.H5JavaScriptInterface;
import com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler;
import com.tencent.bugly.proguard.C1422p;
import com.tencent.bugly.proguard.C1424s;
import com.tencent.bugly.proguard.C1428w;
import com.tencent.bugly.proguard.C1429x;
import com.tencent.bugly.proguard.C1430y;
import com.tencent.bugly.proguard.aa;
import com.tencent.bugly.proguard.ac;
import com.tencent.bugly.proguard.ak;
import com.tencent.bugly.proguard.al;
import com.tencent.bugly.proguard.an;
import com.tencent.bugly.proguard.ap;
import com.tencent.bugly.proguard.aq;
import com.tencent.bugly.proguard.at;
import com.tencent.bugly.proguard.au;
import com.tencent.bugly.proguard.bc;
import com.tencent.bugly.proguard.r;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class CrashReport {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f26242a;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class CrashHandleCallback extends BuglyStrategy.a {
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class UserStrategy extends BuglyStrategy {
        CrashHandleCallback c;

        public UserStrategy(Context context) {
        }

        @Override // com.tencent.bugly.BuglyStrategy
        public synchronized int getCallBackType() {
            return this.f26219a;
        }

        @Override // com.tencent.bugly.BuglyStrategy
        public synchronized boolean getCloseErrorCallback() {
            return this.f26220b;
        }

        @Override // com.tencent.bugly.BuglyStrategy
        public synchronized void setCallBackType(int i3) {
            this.f26219a = i3;
        }

        @Override // com.tencent.bugly.BuglyStrategy
        public synchronized void setCloseErrorCallback(boolean z10) {
            this.f26220b = z10;
        }

        public synchronized void setCrashHandleCallback(CrashHandleCallback crashHandleCallback) {
            this.c = crashHandleCallback;
        }

        @Override // com.tencent.bugly.BuglyStrategy
        public synchronized CrashHandleCallback getCrashHandleCallback() {
            return this.c;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface a {
        String a();

        void a(H5JavaScriptInterface h5JavaScriptInterface, String str);

        void a(String str);

        void b();

        CharSequence c();
    }

    public static void closeBugly() {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not close bugly because bugly is disable.");
            return;
        }
        if (!CrashModule.getInstance().hasInitialized()) {
            Log.w(al.f26466b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
            return;
        }
        if (f26242a == null) {
            return;
        }
        aq aqVarA = aq.a();
        if (aqVarA != null) {
            aqVarA.b(f26242a);
        }
        closeCrashReport();
        C1424s.a(f26242a);
        ak akVarA = ak.a();
        if (akVarA != null) {
            akVarA.b();
        }
    }

    public static void closeCrashReport() {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not close crash report because bugly is disable.");
        } else if (CrashModule.getInstance().hasInitialized()) {
            at.a().c();
        } else {
            Log.w(al.f26466b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
        }
    }

    public static void closeNativeReport() {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not close native report because bugly is disable.");
        } else if (CrashModule.getInstance().hasInitialized()) {
            at.a().d();
        } else {
            Log.e(al.f26466b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
        }
    }

    public static void enableBugly(boolean z10) {
        C1422p.f26736a = z10;
    }

    public static void enableObtainId(Context context, boolean z10) {
        setCollectPrivacyInfo(context, z10);
    }

    public static Set<String> getAllUserDataKeys(Context context) {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not get all keys of user data because bugly is disable.");
            return new HashSet();
        }
        if (context != null) {
            return aa.a(context).w();
        }
        Log.e(al.f26466b, "getAllUserDataKeys args context should not be null");
        return new HashSet();
    }

    public static String getAppChannel() {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not get App channel because bugly is disable.");
            return "unknown";
        }
        if (CrashModule.getInstance().hasInitialized()) {
            return aa.a(f26242a).f26408s;
        }
        Log.e(al.f26466b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
        return "unknown";
    }

    public static String getAppID() {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not get App ID because bugly is disable.");
            return "unknown";
        }
        if (CrashModule.getInstance().hasInitialized()) {
            return aa.a(f26242a).e();
        }
        Log.e(al.f26466b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
        return "unknown";
    }

    public static String getAppVer() {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not get app version because bugly is disable.");
            return "unknown";
        }
        if (CrashModule.getInstance().hasInitialized()) {
            return aa.a(f26242a).f26404o;
        }
        Log.e(al.f26466b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
        return "unknown";
    }

    public static String getBuglyVersion(Context context) {
        if (context != null) {
            return aa.a(context).f26399h;
        }
        al.d("Please call with context.", new Object[0]);
        return "unknown";
    }

    public static Context getContext() {
        return f26242a;
    }

    public static String getDeviceID(Context context) {
        return aa.a(context).g();
    }

    public static Proxy getHttpProxy() {
        return an.f26467a;
    }

    public static Map<String, String> getSdkExtraData() {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not get SDK extra data because bugly is disable.");
            return new HashMap();
        }
        if (CrashModule.getInstance().hasInitialized()) {
            return aa.a(f26242a).f26376K;
        }
        Log.e(al.f26466b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
        return null;
    }

    public static String getUserData(Context context, String str) {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not get user data because bugly is disable.");
            return "unknown";
        }
        if (context == null) {
            Log.e(al.f26466b, "getUserDataValue args context should not be null");
            return "unknown";
        }
        if (ap.b(str)) {
            return null;
        }
        return aa.a(context).g(str);
    }

    public static int getUserDatasSize(Context context) {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not get size of user data because bugly is disable.");
            return -1;
        }
        if (context != null) {
            return aa.a(context).v();
        }
        Log.e(al.f26466b, "getUserDatasSize args context should not be null");
        return -1;
    }

    public static String getUserId() {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not get user ID because bugly is disable.");
            return "unknown";
        }
        if (CrashModule.getInstance().hasInitialized()) {
            return aa.a(f26242a).f();
        }
        Log.e(al.f26466b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
        return "unknown";
    }

    public static int getUserSceneTagId(Context context) {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not get user scene tag because bugly is disable.");
            return -1;
        }
        if (context != null) {
            return aa.a(context).z();
        }
        Log.e(al.f26466b, "getUserSceneTagId args context should not be null");
        return -1;
    }

    public static void initCrashReport(Context context) {
        if (context == null) {
            return;
        }
        f26242a = context;
        C1422p.a(CrashModule.getInstance());
        C1422p.a(context);
    }

    public static boolean isLastSessionCrash() {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "The info 'isLastSessionCrash' is not accurate because bugly is disable.");
            return false;
        }
        if (!CrashModule.getInstance().hasInitialized()) {
            Log.e(al.f26466b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
            return false;
        }
        at atVarA = at.a();
        Boolean bool = atVarA.f26521A;
        if (bool != null) {
            return bool.booleanValue();
        }
        String str = aa.b().f26395d;
        List<C1430y> listA = C1428w.a().a(1);
        ArrayList arrayList = new ArrayList();
        if (listA == null || listA.size() <= 0) {
            atVarA.f26521A = Boolean.FALSE;
            return false;
        }
        for (C1430y c1430y : listA) {
            if (str.equals(c1430y.c)) {
                atVarA.f26521A = Boolean.TRUE;
                arrayList.add(c1430y);
            }
        }
        if (arrayList.size() > 0) {
            C1428w.a().a(arrayList);
        }
        return true;
    }

    public static void postCatchedException(Throwable th) {
        postCatchedException(th, Thread.currentThread());
    }

    public static void postException(Thread thread, int i3, String str, String str2, String str3, Map<String, String> map) {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not post crash caught because bugly is disable.");
        } else if (CrashModule.getInstance().hasInitialized()) {
            au.a(thread, i3, str, str2, str3, map);
        } else {
            Log.e(al.f26466b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
        }
    }

    private static void putSdkData(Context context, String str, String str2) {
        if (context == null || ap.b(str) || ap.b(str2)) {
            return;
        }
        String strReplace = str.replace("[a-zA-Z[0-9]]+", "");
        if (strReplace.length() > 100) {
            Log.w(al.f26466b, String.format("putSdkData key length over limit %d, will be cutted.", 50));
            strReplace = strReplace.substring(0, 50);
        }
        if (str2.length() > 500) {
            Log.w(al.f26466b, String.format("putSdkData value length over limit %d, will be cutted!", 200));
            str2 = str2.substring(0, 200);
        }
        aa.a(context).b(strReplace, str2);
        StringBuilder sb2 = new StringBuilder("[param] putSdkData data: ");
        sb2.append(strReplace);
        al.b(d1.p(" - ", str2, sb2), new Object[0]);
    }

    public static void putUserData(Context context, String str, String str2) {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not put user data because bugly is disable.");
            return;
        }
        if (context == null) {
            Log.w(al.f26466b, "putUserData args context should not be null");
            return;
        }
        if (str == null) {
            al.d("putUserData args key should not be null or empty", new Object[0]);
            return;
        }
        if (str2 == null) {
            al.d("putUserData args value should not be null", new Object[0]);
            return;
        }
        if (str2.length() > 200) {
            al.d("user data value length over limit %d, it will be cutted!", 200);
            str2 = str2.substring(0, 200);
        }
        aa aaVarA = aa.a(context);
        if (aaVarA.w().contains(str)) {
            NativeCrashHandler nativeCrashHandler = NativeCrashHandler.getInstance();
            if (nativeCrashHandler != null) {
                nativeCrashHandler.putKeyValueToNative(str, str2);
            }
            aa.a(context).a(str, str2);
            al.c("replace KV %s %s", str, str2);
            return;
        }
        if (aaVarA.v() >= 50) {
            al.d("user data size is over limit %d, it will be cutted!", 50);
            return;
        }
        if (str.length() > 50) {
            al.d("user data key length over limit %d , will drop this new key %s", 50, str);
            str = str.substring(0, 50);
        }
        NativeCrashHandler nativeCrashHandler2 = NativeCrashHandler.getInstance();
        if (nativeCrashHandler2 != null) {
            nativeCrashHandler2.putKeyValueToNative(str, str2);
        }
        aa.a(context).a(str, str2);
        al.b("[param] set user data: %s - %s", str, str2);
    }

    public static String removeUserData(Context context, String str) {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not remove user data because bugly is disable.");
            return "unknown";
        }
        if (context == null) {
            Log.e(al.f26466b, "removeUserData args context should not be null");
            return "unknown";
        }
        if (ap.b(str)) {
            return null;
        }
        al.b("[param] remove user data: %s", str);
        return aa.a(context).f(str);
    }

    public static void setAllThreadStackEnable(Context context, boolean z10, boolean z11) {
        aa aaVarA = aa.a(context);
        aaVarA.f26382Q = z10;
        aaVarA.f26383R = z11;
    }

    public static void setAppChannel(Context context, String str) {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not set App channel because Bugly is disable.");
            return;
        }
        if (context == null) {
            Log.w(al.f26466b, "setAppChannel args context should not be null");
            return;
        }
        if (str == null) {
            Log.w(al.f26466b, "App channel is null, will not set");
            return;
        }
        aa.a(context).f26408s = str;
        NativeCrashHandler nativeCrashHandler = NativeCrashHandler.getInstance();
        if (nativeCrashHandler != null) {
            nativeCrashHandler.setNativeAppChannel(str);
        }
    }

    public static void setAppPackage(Context context, String str) {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not set App package because bugly is disable.");
            return;
        }
        if (context == null) {
            Log.w(al.f26466b, "setAppPackage args context should not be null");
            return;
        }
        if (str == null) {
            Log.w(al.f26466b, "App package is null, will not set");
            return;
        }
        aa.a(context).c = str;
        NativeCrashHandler nativeCrashHandler = NativeCrashHandler.getInstance();
        if (nativeCrashHandler != null) {
            nativeCrashHandler.setNativeAppPackage(str);
        }
    }

    public static void setAppVersion(Context context, String str) {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not set App version because bugly is disable.");
            return;
        }
        if (context == null) {
            Log.w(al.f26466b, "setAppVersion args context should not be null");
            return;
        }
        if (str == null) {
            Log.w(al.f26466b, "App version is null, will not set");
            return;
        }
        aa.a(context).f26404o = str;
        NativeCrashHandler nativeCrashHandler = NativeCrashHandler.getInstance();
        if (nativeCrashHandler != null) {
            nativeCrashHandler.setNativeAppVersion(str);
        }
    }

    public static void setBuglyDbName(String str) {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not set DB name because bugly is disable.");
        } else {
            Log.i(al.f26466b, "Set Bugly DB name: ".concat(String.valueOf(str)));
            C1429x.f26767a = str;
        }
    }

    public static void setCollectPrivacyInfo(Context context, boolean z10) {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not set collect privacy info enable because bugly is disable.");
        } else if (context == null) {
            Log.w(al.f26466b, "setCollectPrivacyInfo args context should not be null");
        } else {
            Log.i(al.f26466b, "setCollectPrivacyInfo: ".concat(String.valueOf(z10)));
            aa.a(context).f26403n = z10;
        }
    }

    public static void setContext(Context context) {
        f26242a = context;
    }

    public static void setCrashFilter(String str) {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not set App package because bugly is disable.");
        } else {
            Log.i(al.f26466b, "Set crash stack filter: ".concat(String.valueOf(str)));
            at.f26519q = str;
        }
    }

    public static void setCrashRegularFilter(String str) {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not set App package because bugly is disable.");
        } else {
            Log.i(al.f26466b, "Set crash stack filter: ".concat(String.valueOf(str)));
            at.f26520r = str;
        }
    }

    public static void setDeviceId(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        aa.a(context).a(str);
    }

    public static void setDeviceModel(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        aa.a(context).b(str);
    }

    public static void setDumpFilePath(Context context, String str) {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not set App version because bugly is disable.");
            return;
        }
        if (context == null) {
            Log.w(al.f26466b, "setTombPath args context should not be null");
        } else if (str == null) {
            Log.w(al.f26466b, "tombstone path is null, will not set");
        } else {
            Log.i(al.f26466b, "user set tombstone path: ".concat(str));
            NativeCrashHandler.setDumpFilePath(str);
        }
    }

    public static void setHandleNativeCrashInJava(boolean z10) {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not set App package because bugly is disable.");
        } else {
            Log.i(al.f26466b, "Should handle native crash in Java profile after handled in native profile: ".concat(String.valueOf(z10)));
            NativeCrashHandler.setShouldHandleInJava(z10);
        }
    }

    public static void setHttpProxy(String str, int i3) {
        if (TextUtils.isEmpty(str)) {
            an.f26467a = null;
        } else {
            an.f26467a = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(str, i3));
        }
    }

    @Deprecated
    public static void setIsAppForeground(Context context, boolean z10) {
        al.a("App fore and back status are no longer supported", new Object[0]);
    }

    public static void setIsDevelopmentDevice(Context context, boolean z10) {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not set 'isDevelopmentDevice' because bugly is disable.");
            return;
        }
        if (context == null) {
            al.d("Context should not be null.", new Object[0]);
            return;
        }
        if (z10) {
            al.c("This is a development device.", new Object[0]);
        } else {
            al.c("This is not a development device.", new Object[0]);
        }
        aa.a(context).f26374I = z10;
    }

    public static boolean setJavascriptMonitor(WebView webView, boolean z10) {
        return setJavascriptMonitor(webView, z10, false);
    }

    public static void setSdkExtraData(Context context, String str, String str2) {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not put SDK extra data because bugly is disable.");
            return;
        }
        if (context == null || ap.b(str) || ap.b(str2)) {
            return;
        }
        aa aaVarA = aa.a(context);
        if (str == null || str2 == null) {
            return;
        }
        synchronized (aaVarA.f26385T) {
            aaVarA.f26376K.put(str, str2);
        }
    }

    public static void setServerUrl(String str) {
        if (ap.b(str) || !ap.d(str)) {
            Log.i(al.f26466b, "URL is invalid.");
            return;
        }
        ac.a(str);
        StrategyBean.f26262a = str;
        StrategyBean.f26263b = str;
    }

    public static void setSessionIntervalMills(long j) {
        if (C1422p.f26736a) {
            C1424s.a(j);
        } else {
            Log.w(al.f26466b, "Can not set 'SessionIntervalMills' because bugly is disable.");
        }
    }

    public static void setUserId(String str) {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not set user ID because bugly is disable.");
        } else if (CrashModule.getInstance().hasInitialized()) {
            setUserId(f26242a, str);
        } else {
            Log.e(al.f26466b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
        }
    }

    public static void setUserSceneTag(Context context, int i3) {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not set tag caught because bugly is disable.");
            return;
        }
        if (context == null) {
            Log.e(al.f26466b, "setTag args context should not be null");
            return;
        }
        if (i3 <= 0) {
            al.d("setTag args tagId should > 0", new Object[0]);
        }
        aa aaVarA = aa.a(context);
        synchronized (aaVarA.f26386U) {
            try {
                int i10 = aaVarA.w;
                if (i10 != i3) {
                    aaVarA.w = i3;
                    al.a("user scene tag %d changed to tag %d", Integer.valueOf(i10), Integer.valueOf(aaVarA.w));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        al.b("[param] set user scene tag: %d", Integer.valueOf(i3));
    }

    public static void startCrashReport() {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not start crash report because bugly is disable.");
        } else if (CrashModule.getInstance().hasInitialized()) {
            at.a().b();
        } else {
            Log.w(al.f26466b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
        }
    }

    public static void testANRCrash() {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not test ANR crash because bugly is disable.");
        } else if (!CrashModule.getInstance().hasInitialized()) {
            Log.e(al.f26466b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
        } else {
            al.a("start to create a anr crash for test!", new Object[0]);
            at.a().h();
        }
    }

    public static void testJavaCrash() {
        int i3;
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not test Java crash because bugly is disable.");
            return;
        }
        if (!CrashModule.getInstance().hasInitialized()) {
            Log.e(al.f26466b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
            return;
        }
        aa aaVarB = aa.b();
        if (aaVarB != null && (i3 = aaVarB.x) != 24096) {
            aaVarB.x = 24096;
            al.a("server scene tag %d changed to tag %d", Integer.valueOf(i3), Integer.valueOf(aaVarB.x));
        }
        throw new RuntimeException("This Crash create for Test! You can go to Bugly see more detail!");
    }

    public static void testNativeCrash() {
        testNativeCrash(true, true, false);
    }

    public static void uploadUserInfo() {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not upload user info because bugly is disable.");
            return;
        }
        r rVar = C1424s.f26745b;
        if (rVar == null) {
            Log.w(al.f26466b, "Can not upload user info because bugly is not init.");
        } else {
            rVar.b();
        }
    }

    public static void postCatchedException(Throwable th, Thread thread) {
        postCatchedException(th, thread, false);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public static boolean setJavascriptMonitor(WebView webView, boolean z10, boolean z11) {
        if (webView == null) {
            Log.w(al.f26466b, "WebView is null.");
            return false;
        }
        webView.getSettings().setSavePassword(false);
        webView.getSettings().setAllowFileAccess(false);
        return setJavascriptMonitor(new com.tencent.bugly.crashreport.a(webView), z10, z11);
    }

    public static void testNativeCrash(boolean z10, boolean z11, boolean z12) {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not test native crash because bugly is disable.");
        } else if (!CrashModule.getInstance().hasInitialized()) {
            Log.e(al.f26466b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
        } else {
            al.a("start to create a native crash for test!", new Object[0]);
            at.a().a(z10, z11, z12);
        }
    }

    public static void postCatchedException(Throwable th, Thread thread, boolean z10) {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not post crash caught because bugly is disable.");
            return;
        }
        if (!CrashModule.getInstance().hasInitialized()) {
            Log.e(al.f26466b, "CrashReport has not been initialed! pls to call method 'initCrashReport' first!");
            return;
        }
        if (th == null) {
            al.d("throwable is null, just return", new Object[0]);
            return;
        }
        if (thread == null) {
            thread = Thread.currentThread();
        }
        at atVarA = at.a();
        atVarA.w.a(new Runnable() { // from class: com.tencent.bugly.proguard.at.3

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Thread f26531b;
            final /* synthetic */ Throwable c;

            /* JADX INFO: renamed from: g */
            final /* synthetic */ boolean f26535g;

            /* JADX INFO: renamed from: a */
            final /* synthetic */ boolean f26530a = false;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ String f26532d = null;

            /* JADX INFO: renamed from: e */
            final /* synthetic */ byte[] f26533e = null;

            /* JADX INFO: renamed from: f */
            final /* synthetic */ boolean f26534f = true;

            public AnonymousClass3() {
                thread = thread;
                th = th;
                z = z10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    al.c("post a throwable %b", Boolean.valueOf(this.f26530a));
                    at.this.f26525t.a(thread, th, false, this.f26532d, this.f26533e, this.f26534f);
                    if (z) {
                        al.a("clear user datas", new Object[0]);
                        aa.a(at.this.c).u();
                    }
                } catch (Throwable th2) {
                    if (!al.b(th2)) {
                        th2.printStackTrace();
                    }
                    al.e("java catch error: %s", th.toString());
                }
            }
        });
    }

    public static void initCrashReport(Context context, UserStrategy userStrategy) {
        if (context == null) {
            return;
        }
        f26242a = context;
        C1422p.a(CrashModule.getInstance());
        C1422p.a(context, userStrategy);
    }

    public static void setHttpProxy(InetAddress inetAddress, int i3) {
        if (inetAddress == null) {
            an.f26467a = null;
        } else {
            an.f26467a = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(inetAddress, i3));
        }
    }

    public static void postException(int i3, String str, String str2, String str3, Map<String, String> map) {
        postException(Thread.currentThread(), i3, str, str2, str3, map);
    }

    public static void setUserId(Context context, String str) {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not set user ID because bugly is disable.");
            return;
        }
        if (context == null) {
            Log.e(al.f26466b, "Context should not be null when bugly has not been initialed!");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            al.d("userId should not be null", new Object[0]);
            return;
        }
        if (str.length() > 100) {
            String strSubstring = str.substring(0, 100);
            al.d("userId %s length is over limit %d substring to %s", str, 100, strSubstring);
            str = strSubstring;
        }
        if (str.equals(aa.a(context).f())) {
            return;
        }
        aa aaVarA = aa.a(context);
        synchronized (aaVarA.V) {
            aaVarA.f26401l = str;
        }
        al.b("[user] set userId : %s", str);
        NativeCrashHandler nativeCrashHandler = NativeCrashHandler.getInstance();
        if (nativeCrashHandler != null) {
            nativeCrashHandler.setNativeUserId(str);
        }
        if (CrashModule.getInstance().hasInitialized()) {
            C1424s.a();
        }
    }

    public static Map<String, String> getSdkExtraData(Context context) {
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not get SDK extra data because bugly is disable.");
            return new HashMap();
        }
        if (context == null) {
            al.d("Context should not be null.", new Object[0]);
            return null;
        }
        return aa.a(context).f26376K;
    }

    public static void initCrashReport(Context context, String str, boolean z10) {
        initCrashReport(context, str, z10, null);
    }

    public static boolean setJavascriptMonitor(a aVar, boolean z10) {
        return setJavascriptMonitor(aVar, z10, false);
    }

    public static void initCrashReport(Context context, String str, boolean z10, UserStrategy userStrategy) {
        if (context == null) {
            return;
        }
        f26242a = context;
        C1422p.a(CrashModule.getInstance());
        C1422p.a(context, str, z10, userStrategy);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public static boolean setJavascriptMonitor(a aVar, boolean z10, boolean z11) {
        if (aVar == null) {
            Log.w(al.f26466b, "WebViewInterface is null.");
            return false;
        }
        if (!CrashModule.getInstance().hasInitialized()) {
            al.e("CrashReport has not been initialed! please to call method 'initCrashReport' first!", new Object[0]);
            return false;
        }
        al.a("Set Javascript exception monitor of webview.", new Object[0]);
        if (!C1422p.f26736a) {
            Log.w(al.f26466b, "Can not set JavaScript monitor because bugly is disable.");
            return false;
        }
        al.c("URL of webview is %s", aVar.a());
        al.a("Enable the javascript needed by webview monitor.", new Object[0]);
        aVar.b();
        H5JavaScriptInterface h5JavaScriptInterface = H5JavaScriptInterface.getInstance(aVar);
        if (h5JavaScriptInterface != null) {
            al.a("Add a secure javascript interface to the webview.", new Object[0]);
            aVar.a(h5JavaScriptInterface, "exceptionUploader");
        }
        if (!z10) {
            return true;
        }
        al.a("Inject bugly.js(v%s) to the webview.", bc.b());
        String strA = bc.a();
        if (strA == null) {
            al.e("Failed to inject Bugly.js.", bc.b());
            return false;
        }
        aVar.a("javascript:".concat(strA));
        return true;
    }
}
