package com.tencent.bugly;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.bugly.crashreport.CrashReport;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.proguard.AbstractC1421o;
import com.tencent.bugly.proguard.C1426u;
import com.tencent.bugly.proguard.C1431z;
import com.tencent.bugly.proguard.aa;
import com.tencent.bugly.proguard.al;
import com.tencent.bugly.proguard.aq;
import com.tencent.bugly.proguard.at;
import com.tencent.bugly.proguard.au;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class CrashModule extends AbstractC1421o {
    public static final int MODULE_ID = 1004;
    private static int c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static CrashModule f26238e = new CrashModule();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f26239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BuglyStrategy.a f26240b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f26241d = false;

    private synchronized void a(Context context, BuglyStrategy buglyStrategy) {
        if (buglyStrategy == null) {
            return;
        }
        try {
            String libBuglySOFilePath = buglyStrategy.getLibBuglySOFilePath();
            if (!TextUtils.isEmpty(libBuglySOFilePath)) {
                aa.a(context).f26409t = libBuglySOFilePath;
                al.a("setted libBugly.so file path :%s", libBuglySOFilePath);
            }
            if (buglyStrategy.getCrashHandleCallback() != null) {
                this.f26240b = buglyStrategy.getCrashHandleCallback();
                al.a("setted CrashHanldeCallback", new Object[0]);
            }
            if (buglyStrategy.getAppReportDelay() > 0) {
                long appReportDelay = buglyStrategy.getAppReportDelay();
                this.f26239a = appReportDelay;
                al.a("setted delay: %d", Long.valueOf(appReportDelay));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static CrashModule getInstance() {
        CrashModule crashModule = f26238e;
        crashModule.f26735id = 1004;
        return crashModule;
    }

    @Override // com.tencent.bugly.proguard.AbstractC1421o
    public String[] getTables() {
        return new String[]{"t_cr"};
    }

    public synchronized boolean hasInitialized() {
        return this.f26241d;
    }

    @Override // com.tencent.bugly.proguard.AbstractC1421o
    public synchronized void init(Context context, boolean z10, BuglyStrategy buglyStrategy) {
        if (context != null) {
            try {
                if (!this.f26241d) {
                    al.a("Initializing crash module.", new Object[0]);
                    C1426u c1426uA = C1426u.a();
                    int i3 = c + 1;
                    c = i3;
                    c1426uA.a(i3);
                    this.f26241d = true;
                    CrashReport.setContext(context);
                    a(context, buglyStrategy);
                    at atVarA = at.a(context, z10, this.f26240b);
                    atVarA.f26525t.a();
                    if (buglyStrategy != null) {
                        atVarA.f26522B = buglyStrategy.getCallBackType();
                        atVarA.f26523C = buglyStrategy.getCloseErrorCallback();
                        at.f26517o = buglyStrategy.isUploadSpotCrash();
                        aa.a(context).f26384S = buglyStrategy.isEnableRecordAnrMainStack();
                        if (buglyStrategy.isEnableCatchAnrTrace()) {
                            atVarA.f26526u.enableCatchAnrTrace();
                        } else {
                            atVarA.f26526u.disableCatchAnrTrace();
                        }
                    } else {
                        atVarA.f26526u.enableCatchAnrTrace();
                    }
                    if (aa.b().f26395d.equals(C1431z.a(atVarA.c))) {
                        atVarA.f26526u.removeEmptyNativeRecordFiles();
                    }
                    if (buglyStrategy == null || buglyStrategy.isEnableNativeCrashMonitor()) {
                        atVarA.e();
                    } else {
                        al.a("[crash] Closed native crash monitor!", new Object[0]);
                        atVarA.d();
                    }
                    if (buglyStrategy == null || buglyStrategy.isEnableANRCrashMonitor()) {
                        atVarA.f();
                    } else {
                        al.a("[crash] Closed ANR monitor!", new Object[0]);
                        atVarA.g();
                    }
                    if (buglyStrategy != null) {
                        at.f26509e = buglyStrategy.isMerged();
                    }
                    atVarA.a(buglyStrategy != null ? buglyStrategy.getAppReportDelay() : 0L);
                    atVarA.f26526u.checkUploadRecordCrash();
                    au.a(context);
                    aq aqVarA = aq.a();
                    aqVarA.a("android.net.conn.CONNECTIVITY_CHANGE");
                    aqVarA.a(context);
                    C1426u c1426uA2 = C1426u.a();
                    int i10 = c - 1;
                    c = i10;
                    c1426uA2.a(i10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.tencent.bugly.proguard.AbstractC1421o
    public void onServerStrategyChanged(StrategyBean strategyBean) {
        at atVarA;
        if (strategyBean == null || (atVarA = at.a()) == null) {
            return;
        }
        atVarA.f26525t.a(strategyBean);
        atVarA.f26526u.onStrategyChanged(strategyBean);
        atVarA.x.b();
    }
}
