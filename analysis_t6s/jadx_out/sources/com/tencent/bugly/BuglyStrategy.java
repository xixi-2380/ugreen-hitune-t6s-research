package com.tencent.bugly;

import com.tencent.bugly.proguard.aa;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class BuglyStrategy {
    private String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f26221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f26222e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f26223f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f26224g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f26225h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f26226i;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private a f26236u;
    private boolean j = true;
    private boolean k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f26227l = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f26228m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f26229n = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Class<?> f26230o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f26231p = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f26232q = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f26233r = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f26234s = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f26235t = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f26219a = 31;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f26220b = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f26237v = false;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {
        public static final int CRASHTYPE_ANR = 4;
        public static final int CRASHTYPE_BLOCK = 7;
        public static final int CRASHTYPE_COCOS2DX_JS = 5;
        public static final int CRASHTYPE_COCOS2DX_LUA = 6;
        public static final int CRASHTYPE_JAVA_CATCH = 1;
        public static final int CRASHTYPE_JAVA_CRASH = 0;
        public static final int CRASHTYPE_NATIVE = 2;
        public static final int CRASHTYPE_U3D = 3;
        public static final int MAX_USERDATA_KEY_LENGTH = 100;
        public static final int MAX_USERDATA_VALUE_LENGTH = 100000;

        public synchronized Map<String, String> onCrashHandleStart(int i3, String str, String str2, String str3) {
            return null;
        }

        public synchronized byte[] onCrashHandleStart2GetExtraDatas(int i3, String str, String str2, String str3) {
            return null;
        }
    }

    public synchronized String getAppChannel() {
        String str = this.f26221d;
        if (str != null) {
            return str;
        }
        return aa.b().f26408s;
    }

    public synchronized String getAppPackageName() {
        String str = this.f26222e;
        if (str != null) {
            return str;
        }
        return aa.b().c;
    }

    public synchronized long getAppReportDelay() {
        return this.f26223f;
    }

    public synchronized String getAppVersion() {
        String str = this.c;
        if (str != null) {
            return str;
        }
        return aa.b().f26404o;
    }

    public synchronized int getCallBackType() {
        return this.f26219a;
    }

    public synchronized boolean getCloseErrorCallback() {
        return this.f26220b;
    }

    public synchronized a getCrashHandleCallback() {
        return this.f26236u;
    }

    public synchronized String getDeviceID() {
        return this.f26225h;
    }

    public synchronized String getDeviceModel() {
        return this.f26226i;
    }

    public synchronized String getLibBuglySOFilePath() {
        return this.f26224g;
    }

    public synchronized Class<?> getUserInfoActivity() {
        return this.f26230o;
    }

    public synchronized boolean isBuglyLogUpload() {
        return this.f26231p;
    }

    public synchronized boolean isEnableANRCrashMonitor() {
        return this.k;
    }

    public synchronized boolean isEnableCatchAnrTrace() {
        return this.f26227l;
    }

    public synchronized boolean isEnableNativeCrashMonitor() {
        return this.j;
    }

    public boolean isEnableRecordAnrMainStack() {
        return this.f26228m;
    }

    public synchronized boolean isEnableUserInfo() {
        return this.f26229n;
    }

    public boolean isMerged() {
        return this.f26237v;
    }

    public boolean isReplaceOldChannel() {
        return this.f26232q;
    }

    public synchronized boolean isUploadProcess() {
        return this.f26233r;
    }

    public synchronized boolean isUploadSpotCrash() {
        return this.f26234s;
    }

    public synchronized boolean recordUserInfoOnceADay() {
        return this.f26235t;
    }

    public synchronized BuglyStrategy setAppChannel(String str) {
        this.f26221d = str;
        return this;
    }

    public synchronized BuglyStrategy setAppPackageName(String str) {
        this.f26222e = str;
        return this;
    }

    public synchronized BuglyStrategy setAppReportDelay(long j) {
        this.f26223f = j;
        return this;
    }

    public synchronized BuglyStrategy setAppVersion(String str) {
        this.c = str;
        return this;
    }

    public synchronized BuglyStrategy setBuglyLogUpload(boolean z10) {
        this.f26231p = z10;
        return this;
    }

    public synchronized void setCallBackType(int i3) {
        this.f26219a = i3;
    }

    public synchronized void setCloseErrorCallback(boolean z10) {
        this.f26220b = z10;
    }

    public synchronized BuglyStrategy setCrashHandleCallback(a aVar) {
        this.f26236u = aVar;
        return this;
    }

    public synchronized BuglyStrategy setDeviceID(String str) {
        this.f26225h = str;
        return this;
    }

    public synchronized BuglyStrategy setDeviceModel(String str) {
        this.f26226i = str;
        return this;
    }

    public synchronized BuglyStrategy setEnableANRCrashMonitor(boolean z10) {
        this.k = z10;
        return this;
    }

    public void setEnableCatchAnrTrace(boolean z10) {
        this.f26227l = z10;
    }

    public synchronized BuglyStrategy setEnableNativeCrashMonitor(boolean z10) {
        this.j = z10;
        return this;
    }

    public void setEnableRecordAnrMainStack(boolean z10) {
        this.f26228m = z10;
    }

    public synchronized BuglyStrategy setEnableUserInfo(boolean z10) {
        this.f26229n = z10;
        return this;
    }

    public synchronized BuglyStrategy setLibBuglySOFilePath(String str) {
        this.f26224g = str;
        return this;
    }

    @Deprecated
    public void setMerged(boolean z10) {
        this.f26237v = z10;
    }

    public synchronized BuglyStrategy setRecordUserInfoOnceADay(boolean z10) {
        this.f26235t = z10;
        return this;
    }

    public void setReplaceOldChannel(boolean z10) {
        this.f26232q = z10;
    }

    public synchronized BuglyStrategy setUploadProcess(boolean z10) {
        this.f26233r = z10;
        return this;
    }

    public synchronized void setUploadSpotCrash(boolean z10) {
        this.f26234s = z10;
    }

    public synchronized BuglyStrategy setUserInfoActivity(Class<?> cls) {
        this.f26230o = cls;
        return this;
    }
}
