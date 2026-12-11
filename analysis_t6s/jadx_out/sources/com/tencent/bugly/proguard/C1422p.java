package com.tencent.bugly.proguard;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.tencent.bugly.proguard.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1422p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f26736a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static List<AbstractC1421o> f26737b = new ArrayList();
    public static boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static C1428w f26738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f26739e;

    private static boolean a(aa aaVar) {
        List<String> list = aaVar.f26411v;
        return list != null && list.contains("bugly");
    }

    public static synchronized void a(Context context) {
        a(context, null);
    }

    public static synchronized void a(Context context, BuglyStrategy buglyStrategy) {
        if (f26739e) {
            al.d("[init] initial Multi-times, ignore this.", new Object[0]);
            return;
        }
        if (context == null) {
            Log.w(al.f26466b, "[init] context of init() is null, check it.");
            return;
        }
        aa aaVarA = aa.a(context);
        if (a(aaVarA)) {
            f26736a = false;
            return;
        }
        String strE = aaVarA.e();
        if (strE == null) {
            Log.e(al.f26466b, "[init] meta data of BUGLY_APPID in AndroidManifest.xml should be set.");
        } else {
            a(context, strE, aaVarA.f26369D, buglyStrategy);
        }
    }

    public static synchronized void a(AbstractC1421o abstractC1421o) {
        if (!f26737b.contains(abstractC1421o)) {
            f26737b.add(abstractC1421o);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x01e3 A[Catch: all -> 0x01ef, TRY_LEAVE, TryCatch #2 {all -> 0x01ef, blocks: (B:75:0x01d3, B:77:0x01e3), top: B:96:0x01d3, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0201 A[Catch: all -> 0x0017, TryCatch #1 {, blocks: (B:4:0x0009, B:6:0x000e, B:12:0x001c, B:16:0x0027, B:20:0x0031, B:22:0x0035, B:23:0x0071, B:25:0x00b2, B:28:0x00b6, B:30:0x00c8, B:32:0x00d2, B:34:0x00d8, B:35:0x00e6, B:36:0x00f5, B:38:0x00fd, B:40:0x0107, B:42:0x010d, B:45:0x011e, B:51:0x0146, B:56:0x0159, B:58:0x0163, B:60:0x0169, B:61:0x0177, B:62:0x0186, B:64:0x018c, B:66:0x0192, B:67:0x01a0, B:68:0x01ac, B:70:0x01b2, B:71:0x01be, B:46:0x012c, B:48:0x0135, B:50:0x013f, B:53:0x0152, B:55:0x0156, B:73:0x01cb, B:83:0x01f9, B:84:0x01fc, B:86:0x0201, B:88:0x0208, B:80:0x01f0, B:82:0x01f6, B:75:0x01d3, B:77:0x01e3), top: B:95:0x0009, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0206  */
    /* JADX WARN: Code duplicated, block: B:96:0x01d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static synchronized void a(Context context, String str, boolean z10, BuglyStrategy buglyStrategy) {
        int i3;
        long appReportDelay;
        byte[] bArr;
        if (f26739e) {
            al.d("[init] initial Multi-times, ignore this.", new Object[0]);
            return;
        }
        if (context == null) {
            Log.w(al.f26466b, "[init] context is null, check it.");
            return;
        }
        if (str == null) {
            Log.e(al.f26466b, "init arg 'crashReportAppID' should not be null!");
            return;
        }
        f26739e = true;
        if (z10) {
            c = true;
            al.c = true;
            al.d("Bugly debug模式开启，请在发布时把isDebug关闭。 -- Running in debug model for 'isDebug' is enabled. Please disable it when you release.", new Object[0]);
            al.e("--------------------------------------------------------------------------------------------", new Object[0]);
            al.d("Bugly debug模式将有以下行为特性 -- The following list shows the behaviour of debug model: ", new Object[0]);
            al.d("[1] 输出详细的Bugly SDK的Log -- More detailed log of Bugly SDK will be output to logcat;", new Object[0]);
            al.d("[2] 每一条Crash都会被立即上报 -- Every crash caught by Bugly will be uploaded immediately.", new Object[0]);
            al.d("[3] 自定义日志将会在Logcat中输出 -- Custom log will be output to logcat.", new Object[0]);
            al.e("--------------------------------------------------------------------------------------------", new Object[0]);
            al.b("[init] Open debug mode of Bugly.", new Object[0]);
        }
        al.a(" crash report start initializing...", new Object[0]);
        al.b("[init] Bugly start initializing...", new Object[0]);
        al.a("[init] Bugly complete version: v%s", "4.1.9.3");
        Context contextA = ap.a(context);
        aa aaVarA = aa.a(contextA);
        aaVarA.o();
        ao.a(contextA);
        f26738d = C1428w.a(contextA, f26737b);
        ai.a(contextA);
        ac.a(contextA, f26737b);
        C1426u c1426uA = C1426u.a(contextA);
        if (a(aaVarA)) {
            f26736a = false;
            return;
        }
        aaVarA.f26407r = str;
        aaVarA.b("APP_ID", str);
        al.a("[param] Set APP ID:%s", str);
        if (buglyStrategy != null) {
            String appVersion = buglyStrategy.getAppVersion();
            if (!TextUtils.isEmpty(appVersion)) {
                if (appVersion.length() > 100) {
                    String strSubstring = appVersion.substring(0, 100);
                    al.d("appVersion %s length is over limit %d substring to %s", appVersion, 100, strSubstring);
                    appVersion = strSubstring;
                }
                aaVarA.f26404o = appVersion;
                al.a("[param] Set App version: %s", buglyStrategy.getAppVersion());
            }
            try {
                if (buglyStrategy.isReplaceOldChannel()) {
                    String appChannel = buglyStrategy.getAppChannel();
                    if (!TextUtils.isEmpty(appChannel)) {
                        if (appChannel.length() > 100) {
                            String strSubstring2 = appChannel.substring(0, 100);
                            al.d("appChannel %s length is over limit %d substring to %s", appChannel, 100, strSubstring2);
                            appChannel = strSubstring2;
                        }
                        f26738d.a(556, "app_channel", appChannel.getBytes(), false);
                        aaVarA.f26408s = appChannel;
                    }
                } else {
                    Map<String, byte[]> mapA = f26738d.a(556, (InterfaceC1427v) null);
                    if (mapA != null && (bArr = mapA.get("app_channel")) != null) {
                        aaVarA.f26408s = new String(bArr);
                    }
                }
                al.a("[param] Set App channel: %s", aaVarA.f26408s);
            } catch (Exception e10) {
                if (c) {
                    e10.printStackTrace();
                }
            }
            String appPackageName = buglyStrategy.getAppPackageName();
            if (!TextUtils.isEmpty(appPackageName)) {
                if (appPackageName.length() > 100) {
                    String strSubstring3 = appPackageName.substring(0, 100);
                    al.d("appPackageName %s length is over limit %d substring to %s", appPackageName, 100, strSubstring3);
                    appPackageName = strSubstring3;
                }
                aaVarA.c = appPackageName;
                al.a("[param] Set App package: %s", buglyStrategy.getAppPackageName());
            }
            String deviceID = buglyStrategy.getDeviceID();
            if (deviceID != null) {
                if (deviceID.length() > 100) {
                    String strSubstring4 = deviceID.substring(0, 100);
                    al.d("deviceId %s length is over limit %d substring to %s", deviceID, 100, strSubstring4);
                    deviceID = strSubstring4;
                }
                aaVarA.a(deviceID);
                al.a("[param] Set device ID: %s", deviceID);
            }
            String deviceModel = buglyStrategy.getDeviceModel();
            if (deviceModel != null) {
                aaVarA.b(deviceModel);
                al.a("[param] Set device model: %s", deviceModel);
            }
            aaVarA.f26397f = buglyStrategy.isUploadProcess();
            ao.f26469b = buglyStrategy.isBuglyLogUpload();
            for (i3 = 0; i3 < f26737b.size(); i3++) {
                try {
                    if (c1426uA.b(f26737b.get(i3).f26735id)) {
                        f26737b.get(i3).init(contextA, z10, buglyStrategy);
                    }
                } catch (Throwable th) {
                    if (!al.a(th)) {
                        th.printStackTrace();
                    }
                }
            }
            C1424s.a(contextA, buglyStrategy);
            if (buglyStrategy != null) {
                appReportDelay = buglyStrategy.getAppReportDelay();
            } else {
                appReportDelay = 0;
            }
            final ac acVarA = ac.a();
            acVarA.c.a(new Thread() { // from class: com.tencent.bugly.proguard.ac.1
                @Override // java.lang.Thread, java.lang.Runnable
                public final void run() {
                    try {
                        Map<String, byte[]> mapA2 = C1428w.a().a(ac.f26416a, (InterfaceC1427v) null);
                        if (mapA2 != null) {
                            byte[] bArr2 = mapA2.get("device");
                            byte[] bArr3 = mapA2.get("gateway");
                            if (bArr2 != null) {
                                aa.a(ac.this.f26423h).d(new String(bArr2));
                            }
                            if (bArr3 != null) {
                                aa.a(ac.this.f26423h).c(new String(bArr3));
                            }
                        }
                        ac.this.f26422g = ac.d();
                        if (ac.this.f26422g != null) {
                            if (ap.b(ac.f26419i) || !ap.d(ac.f26419i)) {
                                ac.this.f26422g.f26275q = StrategyBean.f26262a;
                                ac.this.f26422g.f26276r = StrategyBean.f26263b;
                            } else {
                                ac.this.f26422g.f26275q = ac.f26419i;
                                ac.this.f26422g.f26276r = ac.f26419i;
                            }
                        }
                    } catch (Throwable th2) {
                        if (!al.a(th2)) {
                            th2.printStackTrace();
                        }
                    }
                    ac acVar = ac.this;
                    acVar.a(acVar.f26422g, false);
                }
            }, appReportDelay);
            al.b("[init] Bugly initialization finished.", new Object[0]);
            return;
        }
        while (i3 < f26737b.size()) {
            if (c1426uA.b(f26737b.get(i3).f26735id)) {
                f26737b.get(i3).init(contextA, z10, buglyStrategy);
            }
        }
        C1424s.a(contextA, buglyStrategy);
        if (buglyStrategy != null) {
            appReportDelay = buglyStrategy.getAppReportDelay();
        } else {
            appReportDelay = 0;
        }
        final ac acVarA2 = ac.a();
        acVarA2.c.a(new Thread() { // from class: com.tencent.bugly.proguard.ac.1
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                try {
                    Map<String, byte[]> mapA2 = C1428w.a().a(ac.f26416a, (InterfaceC1427v) null);
                    if (mapA2 != null) {
                        byte[] bArr2 = mapA2.get("device");
                        byte[] bArr3 = mapA2.get("gateway");
                        if (bArr2 != null) {
                            aa.a(ac.this.f26423h).d(new String(bArr2));
                        }
                        if (bArr3 != null) {
                            aa.a(ac.this.f26423h).c(new String(bArr3));
                        }
                    }
                    ac.this.f26422g = ac.d();
                    if (ac.this.f26422g != null) {
                        if (ap.b(ac.f26419i) || !ap.d(ac.f26419i)) {
                            ac.this.f26422g.f26275q = StrategyBean.f26262a;
                            ac.this.f26422g.f26276r = StrategyBean.f26263b;
                        } else {
                            ac.this.f26422g.f26275q = ac.f26419i;
                            ac.this.f26422g.f26276r = ac.f26419i;
                        }
                    }
                } catch (Throwable th2) {
                    if (!al.a(th2)) {
                        th2.printStackTrace();
                    }
                }
                ac acVar = ac.this;
                acVar.a(acVar.f26422g, false);
            }
        }, appReportDelay);
        al.b("[init] Bugly initialization finished.", new Object[0]);
        return;
        throw th;
    }
}
